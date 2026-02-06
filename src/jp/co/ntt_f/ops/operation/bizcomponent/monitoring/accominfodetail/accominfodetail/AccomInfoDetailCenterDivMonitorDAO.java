package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.accominfodetail.accominfodetail;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;
import jp.co.ntt_f.ops.message.cs.monitoring.accominfodetail.accominfodetail.AccomInfoDetailBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 監視装置Enに対する永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田島 邦彦
 */
public class AccomInfoDetailCenterDivMonitorDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AccomInfoDetailCenterDivMonitorDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視装置En情報取得処理";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(AccomInfoDetailCenterDivMonitorDAO.class);

    /**
     * セルの背景色を識別するフラグです。
     */
    private static final int CELL_YELLOW = 1;

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "AccomInfoDetailCenterDivMonitorDAO");

    /**
     * 監視装置En検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
        "SELECT "
        + HINT
        + " SOTI.A_KIKI_CD, " // 機器品名ＣＤ
        + " NVL(SOTI.A_SOT_NM1, '" // 監視装置名称(共有)
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 30) + "'), "
        + " NVL(SOTI.A_SOT_NM2, '" + PaddingCharConstants.DOUBLE_HYPHEN + "'), " // 監視装置名称(個別)
        + " SOTI.A_GOKI, " // 号器
        + " NVL(SOTI.A_SOTI_ID, '" + PaddingCharConstants.DOUBLE_QUEST + "'), " // 監視装置ＩＤ
        + " NVL(FOOR.A_FLOOR_NM, '" // 設置フロア名称
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 10) + "'), "
        + " NVL(BILL.A_BILL_NM, '" // ビル名称
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 24) + "'), "
        + " BILL.A_BLRANK_CD, " // ビルランクＣＤ
        + " NVL(SISN.A_SISNKAI_NM, '" // 資産管理会社名称(設備)
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 40) + "'), "
        + " NVL(SISN2.A_SISNKAI_NM, '" // 資産管理会社名称(ビル)
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 40) + "'), "
        + " SOTI.A_BILL_ID, "  // ビルＩＤ
        + " SOTI.A_FLOOR_CD, " // 設置フロアＣＤ
        + " NVL(SOTI.A_XFER_ID, '" + PaddingCharConstants.DOUBLE_QUEST + "') " // 情報転送装置ＩＤ
        + " FROM E_SOTI SOTI, E_STFOOR FOOR, E_KIKIBILL BILL, E_SISNKAI SISN, E_SISNKAI SISN2 "
        + " WHERE " // 監視装置En, 設置フロアEn, ビルEn, 資産管理会社En
        + " SOTI.A_FLOOR_CD = FOOR.A_FLOOR_CD (+) " // 設置フロアＣＤ
        + " AND SOTI.A_BILL_ID = BILL.A_BILL_ID (+) " // ビルＩＤ
        + " AND SOTI.A_SISNKAI_CD = SISN.A_SISNKAI_CD (+) " // 資産管理会社ＣＤ
        + " AND BILL.A_SISNKAI_CD = SISN2.A_SISNKAI_CD (+) "; // 資産管理会社ＣＤ

    /**
     * 監視装置En検索用の SQL 文(情報転送装置の場合)です。
     */
    private static final String SELECT_XFER_SQL =
        " AND SOTI.A_XFER_ID = ? " // 情報転送装置ID
        + " AND  SOTI.A_XFERUNIT_ID IS NULL "; // 情報転送装置ユニットID

    /**
     * 監視装置En検索用の SQL 文(情報転送装置ユニットの場合)です。
     */
    private static final String SELECT_XFERUNIT_SQL =
        " AND  SOTI.A_XFERUNIT_ID = ? "; // 情報転送装置ユニットID

    /**
     * 監視装置En検索用の SQL 文(監視装置の場合)です。
     */
    private static final String SELECT_SOTI_SQL =
        " AND  SOTI.A_SOTI_ID = ? "; // 監視装置ID

    /**
     * 監視装置En検索用の SQL 文(検索付加情報)です。
     */
    private static final String SELECT_ADD_SQL =
        " AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON // 現用フラグ
        + " AND SOTI.A_GENYOU_FLG = BILL.A_GENYOU_FLG (+) " // 現用フラグ
        + " AND SOTI.A_GENYOU_FLG = SISN.A_GENYOU_FLG (+) " // 現用フラグ
        + " AND BILL.A_GENYOU_FLG = SISN2.A_GENYOU_FLG (+) " // 現用フラグ
        + " ORDER BY SOTI.A_BILL_ID, SOTI.A_FLOOR_CD, SOTI.A_KIKI_CD, SOTI.A_SOT_NM2, SOTI.A_GOKI ";
        // ソート順(ビルID，設置フロアCD，機器品名CD, 監視装置名称（個別）, 号器)


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AccomInfoDetailCenterDivMonitorDAO() {
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクション
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     * @throws SQLException SQL実行異常
     */
    public Collection select(DBConnection conn, IBusinessObject bo) throws SQLException {
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        // 引継ぎ検索条件
        ReceptInfoBO infoEquipBO = (ReceptInfoBO) bo;
        // 引継ぎ情報を取得
        String selectKey = "";
        String userId = infoEquipBO.getUserId();
        int sotiDistingId = infoEquipBO.getSotiDistingId();

        // 結果格納（DB結果格納）用Collection
        List list = new ArrayList();

        try {
            StringBuffer sbSqlMonitor = new StringBuffer(SELECT_SQL);
            // 装置識別IDで判定
            if (sotiDistingId == ReceptInfoBO.ID_XFER) {
                // 情報転送装置IDを取得
                selectKey = infoEquipBO.getInfoTransEquipId();
                sbSqlMonitor.append(SELECT_XFER_SQL);
                if (MHH.isDebug()) {
                    MHH.debug("情報転送装置ID:selectKey =" + selectKey);
                }
            } else if (sotiDistingId == ReceptInfoBO.ID_XFERUNIT) {
                // 情報転送装置ユニットIDを取得
                selectKey = infoEquipBO.getInfoTransEquipUnitId();
                sbSqlMonitor.append(SELECT_XFERUNIT_SQL);
                if (MHH.isDebug()) {
                    MHH.debug("情報転送装置ユニットID:selectKey =" + selectKey);
                }
            } else if (sotiDistingId == ReceptInfoBO.ID_MONITOR) {
                // 監視装置IDを取得
                selectKey = infoEquipBO.getSotiId();
                sbSqlMonitor.append(SELECT_SOTI_SQL);
                if (MHH.isDebug()) {
                    MHH.debug("監視装置ID:selectKey =" + selectKey);
                }
            } else {
                return list;
            }
            sbSqlMonitor.append(SELECT_ADD_SQL);

            // SQLのプリコンパイル
            pstmt = conn.prepareStatement(sbSqlMonitor.toString());

            // SQLのパラメータ設定
            pstmt.setString(1, selectKey);

            // 処理実行
            rs = pstmt.executeQuery();

            while (rs.next()) {
                // ＢＯに結果を格納
                AccomInfoDetailBO monEquipSet = new AccomInfoDetailBO();
                // 機器品名ＣＤ
                if (rs.getBigDecimal(1) == null) {
                    monEquipSet.setMachineNmCd(NullValueConstants.INT_NULL);
                } else {
                    monEquipSet.setMachineNmCd(rs.getBigDecimal(1).intValue());
                }
                // 監視装置名称(共有)
                monEquipSet.setMonitorEquipNm1(rs.getString(2));
                // 監視装置名称(個別）
                monEquipSet.setMonitorEquipNm2(rs.getString(3));
                // 号器
                monEquipSet.setNum(rs.getBigDecimal(4).intValue());
                // 監視装置ＩＤ
                monEquipSet.setMonitorEquipId(rs.getString(5));
                // データ編集キー装置ＩＤとして設定
                monEquipSet.setKeySotiId(StringUtil.rtrim(rs.getString(5)));
                // 設置フロア名称
                monEquipSet.setFloorNm(rs.getString(6));
                // ビル名称
                monEquipSet.setBilNm(rs.getString(7));
                // ビルランクＣＤ
                if (rs.getBigDecimal(8) == null) {
                    monEquipSet.setBilRankCd(NullValueConstants.INT_NULL);
                } else {
                    monEquipSet.setBilRankCd(rs.getBigDecimal(8).intValue());
                }
                // 資産管理会社名称(設備)
                monEquipSet.setAsstManageNmEquip(rs.getString(9));
                // 資産管理会社名称(ビル)
                monEquipSet.setAsstManageNmBill(rs.getString(10));
                // ビルＩＤ
                monEquipSet.setBillId(rs.getString(11));
                // セルの背景色識別
                monEquipSet.setCellColor(CELL_YELLOW);
                // 情報転送装置ＩＤ
                monEquipSet.setInfoTransEquipId(rs.getString(13));
                // 配下Ｂ系装置情報付加判定
                if (infoEquipBO.getEnDistingIdBkup()) {
                    monEquipSet.setEnDistingIdBkup(true);
                }
                list.add(monEquipSet);
            }
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(userId, e);
                    throw e;
                }
            }
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(userId, e);
                    throw e;
                }
            }
        }
        return list;
    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザーＩＤ
     * @param e 警告ログの出力原因となった例外
     */
    private void writeWarningLog(String userId, Exception e) {
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setMessageId(RELEASE_ERROR);
        logHelper.setUserId(userId);
        logHelper.setException(e);
        logHelper.writeLog();
    }
}

/*
 * $Log: AccomInfoDetailCenterDivMonitorDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
