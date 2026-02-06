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
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;
import jp.co.ntt_f.ops.message.cs.monitoring.accominfodetail.accominfodetail.AccomInfoDetailBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] センタ接続装置Enからセンタ接続装置情報を取得する永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 情報転送装置EnのＲＥ種別ＣＤが0の時にも起動します。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田島 邦彦
 */
public class AccomInfoDetailCenterDivDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AccomInfoDetailCenterDivDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "センタ接続装置（仮想ＲＥ含）情報取得処理";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "AccomInfoDetailCenterDivDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
        "SELECT "
        + HINT
        + " DISTINCT "
        + " CENT.A_KIKI_CD, " //機器品名ＣＤ
        + " NVL(CENT.A_CENTER_DIV_C_NM, '" //センタ接続装置名称(共有)
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 30) + "'), "
        + " NVL(CENT.A_CENTER_DIV_K_NM, '" + PaddingCharConstants.DOUBLE_HYPHEN + "'), " //センタ接続装置名称(個別）
        + " CENT.A_GOKI, " //号器
        + " NVL(FOOR.A_FLOOR_NM, '" //設置フロア名称
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 10) + "'), "
        + " NVL(BILL.A_BILL_NM, '" //ビル名称
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 24) + "'), "
        + " BILL.A_BLRANK_CD, " //                    ビルランクＣＤ
        + " NVL(SISN.A_SISNKAI_NM, '" //資産管理会社名称(設備)
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 40) + "'), "
        + " NVL(SISN2.A_SISNKAI_NM, '" // 資産管理会社名称(ビル)
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 40) + "'), "
        + " CENT.A_IP_ADDRESS " // IPアドレス
        + " FROM "
        + " E_CENTER_DIV CENT, E_STFOOR FOOR, E_KIKIBILL BILL, E_SISNKAI SISN, E_SISNKAI SISN2 "
            //  センタ接続装置En, 設置フロアEn, ビルEn, 資産管理会社En, 資産管理会社En
        + " WHERE "
        + " CENT.A_FLOOR_CD = FOOR.A_FLOOR_CD (+) " //フロアＣＤ
        + " AND CENT.A_BILL_ID = BILL.A_BILL_ID (+) " //ビルＩＤ
        + " AND CENT.A_SISNKAI_CD = SISN.A_SISNKAI_CD (+) " //資産管理会社ＣＤ
        + " AND BILL.A_SISNKAI_CD = SISN2.A_SISNKAI_CD (+) " // 資産管理会社ＣＤ
        + " AND CENT.A_CENTER_DIV_ID = ? " //センタ接続装置ＩＤ
        + " AND CENT.A_GENYOU_FLG = BILL.A_GENYOU_FLG (+) " // 現用フラグ
        + " AND CENT.A_GENYOU_FLG = SISN.A_GENYOU_FLG (+) " // 現用フラグ
        + " AND BILL.A_GENYOU_FLG = SISN2.A_GENYOU_FLG (+) " // 現用フラグ
        + " AND CENT.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON; // 現用フラグ

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AccomInfoDetailCenterDivDAO() {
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

        //引継ぎ検索条件
        ReceptInfoBO infoEquipBO = (ReceptInfoBO) bo;

        //センタ接続装置ＩＤを取得
        String strCenterConEquipId = infoEquipBO.getCenterConEquipId();
        String userId = infoEquipBO.getUserId();

        // 結果格納(返信)用Collection
        List list = new ArrayList();

        try {
            // SQLのプリコンパイル
            pstmt = conn.prepareStatement(SELECT_SQL);
            // SQLのパラメータ設定
            pstmt.setString(1, strCenterConEquipId);
            // 処理実行
            rs = pstmt.executeQuery();
            //結果格納ＢＯ
            AccomInfoDetailBO centConEquipSet = new AccomInfoDetailBO();
            if (rs.next()) {
                // 機器品名ＣＤ
                centConEquipSet.setMachineNmCd(rs.getBigDecimal(1).intValue());
                // 監視装置名称(共有)
                centConEquipSet.setMonitorEquipNm1(rs.getString(2));
                // 監視装置名称(個別）
                centConEquipSet.setMonitorEquipNm2(rs.getString(3));
                // 号器
                centConEquipSet.setNum(rs.getBigDecimal(4).intValue());
                // 設置フロア名称
                centConEquipSet.setFloorNm(rs.getString(5));
                // ビル名称
                centConEquipSet.setBilNm(rs.getString(6));
                // ビルランクＣＤ
                if (rs.getBigDecimal(7) == null) {
                    centConEquipSet.setBilRankCd(NullValueConstants.INT_NULL);
                } else {
                    centConEquipSet.setBilRankCd(rs.getBigDecimal(7).intValue());
                }
                // 資産管理会社名称(設備)
                centConEquipSet.setAsstManageNmEquip(rs.getString(8));
                // 資産管理会社名称(ビル)
                centConEquipSet.setAsstManageNmBill(rs.getString(9));
                // IPアドレス
                centConEquipSet.setIpAddress(rs.getString(10));
                // 結果格納用CollectionにＤＢ検索結果オブジェクトを格納
                list.add(centConEquipSet);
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
 * $Log: AccomInfoDetailCenterDivDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
