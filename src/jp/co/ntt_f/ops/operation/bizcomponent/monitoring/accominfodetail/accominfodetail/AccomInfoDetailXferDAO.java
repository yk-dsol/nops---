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
 * <p>[概 要] 情報転送装置Enから区間情報（自）を取得する永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田島 邦彦
 */
public class AccomInfoDetailXferDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AccomInfoDetailXferDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "情報転送装置区間情報（自）取得処理";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "AccomInfoDetailXferDAO");

    /**
     * 情報転送装置En検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
        "SELECT "
        + HINT
        + " DISTINCT "
        + " XF.A_KIKI_CD, " // 機器品名ＣＤ
        + " NVL(XF.A_XFER_CNM, '" // 情報転送装置名称(共有)
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 30) + "'), "
        + " NVL(XF.A_XFER_KNM, '" + PaddingCharConstants.DOUBLE_HYPHEN + "'), " // 情報転送装置名称(個別）
        + " XF.A_GOKI, " // 号器
        + " NVL(XF.A_CENTER_DIV_ID, '" + PaddingCharConstants.DOUBLE_QUEST + "'), " // センタ接続装置ＩＤ
        + " XF.A_RESBT_CD, " //ＲＥ種別ＣＤ
        + " NVL(FOOR.A_FLOOR_NM, '" // 設置フロア名称
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 10) + "'), "
        + " NVL(BILL.A_BILL_NM, '" // ビル名称
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 24) + "'), "
        + " BILL.A_BLRANK_CD, " // ビルランクＣＤ
        + " NVL(SISN.A_SISNKAI_NM, '" // 資産管理会社名称(設備)
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 40) + "'), "
        + " NVL(SISN2.A_SISNKAI_NM, '" // 資産管理会社名称(ビル)
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 40) + "') "
        + " FROM "
        + " E_XFER XF, E_STFOOR FOOR, E_KIKIBILL BILL, E_SISNKAI SISN, E_SISNKAI SISN2 "
                // 情報転送装置En, 設置フロアEn, ビルEn, 資産管理会社En
        + " WHERE "
        + " XF.A_FLOOR_CD = FOOR.A_FLOOR_CD (+) " // フロアＣＤ
        + " AND XF.A_BILL_ID = BILL.A_BILL_ID (+) " // ビルＩＤ
        + " AND XF.A_SISNKAI_CD = SISN.A_SISNKAI_CD (+) " // 資産管理会社ＣＤ
        + " AND BILL.A_SISNKAI_CD = SISN2.A_SISNKAI_CD (+) " // 資産管理会社ＣＤ
        + " AND XF.A_XFER_ID = ? " // 情報転送装置ＩＤ
        + " AND XF.A_GENYOU_FLG = BILL.A_GENYOU_FLG (+) " // 現用フラグ
        + " AND XF.A_GENYOU_FLG = SISN.A_GENYOU_FLG (+) " // 現用フラグ
        + " AND BILL.A_GENYOU_FLG = SISN2.A_GENYOU_FLG (+) " // 現用フラグ
        + " AND XF.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON; // 現用フラグ

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AccomInfoDetailXferDAO() {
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
        ReceptInfoBO monEquipBO = (ReceptInfoBO) bo;
        //情報転送装置ＩＤを取得
        String moniEquId = monEquipBO.getInfoTransEquipId();
        String userId = monEquipBO.getUserId();
        // 結果格納(返信)用Collection
        List list = new ArrayList();

        try {
            // SQLのプリコンパイル
            pstmt = conn.prepareStatement(SELECT_SQL);
             // SQLのパラメータ設定
            pstmt.setString(1, moniEquId);
            // 処理実行
            rs = pstmt.executeQuery();
            int rowCnt = 0;
            //ＢＯに結果を格納
            AccomInfoDetailBO infoTrEquipUnitSet = new AccomInfoDetailBO();

            if (rs.next()) {

                // 機器品名ＣＤ
                infoTrEquipUnitSet.setMachineNmCd(rs.getBigDecimal(1).intValue());
                // 監視装置名称(共有)
                infoTrEquipUnitSet.setMonitorEquipNm1(rs.getString(2));
                // 監視装置名称称(個別）
                infoTrEquipUnitSet.setMonitorEquipNm2(rs.getString(3));
                // 号器
                infoTrEquipUnitSet.setNum(rs.getBigDecimal(4).intValue());
                // センタ接続装置ＩＤ
                infoTrEquipUnitSet.setCenterConEquipId(rs.getString(5));
                // ＲＥ種別ＣＤ
                infoTrEquipUnitSet.setReKindCd(rs.getBigDecimal(6).intValue());
                // 設置フロア名称
                infoTrEquipUnitSet.setFloorNm(rs.getString(7));
                // ビル名称
                infoTrEquipUnitSet.setBilNm(rs.getString(8));
                // ビルランクＣＤ
                if (rs.getBigDecimal(9) == null) {
                    infoTrEquipUnitSet.setBilRankCd(NullValueConstants.INT_NULL);
                } else {
                    infoTrEquipUnitSet.setBilRankCd(rs.getBigDecimal(9).intValue());
                }
                // 資産管理会社名称(設備)
                infoTrEquipUnitSet.setAsstManageNmEquip(rs.getString(10));
                // 資産管理会社名称(ビル)
                infoTrEquipUnitSet.setAsstManageNmBill(rs.getString(11));

                rowCnt++;
            }
            // データがなかった場合の処理
            if (rowCnt < 1) {

                // 監視装置名称(共有)
                infoTrEquipUnitSet.setMonitorEquipNm1(StringUtil.rightPadding(
                        PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 30));
                // 監視装置名称(個別)
                infoTrEquipUnitSet.setMonitorEquipNm2(PaddingCharConstants.DOUBLE_HYPHEN);
                // 号器
                infoTrEquipUnitSet.setNum(NullValueConstants.INT_NULL);
                // ＲＥ種別ＣＤ
                infoTrEquipUnitSet.setReKindCd(NullValueConstants.INT_NULL);
                // 設置フロア名称
                infoTrEquipUnitSet.setFloorNm(StringUtil.rightPadding(
                        PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 10));
                // ビル名称
                infoTrEquipUnitSet.setBilNm(StringUtil.rightPadding(
                        PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 24));
                // ビルランクＣＤ
                infoTrEquipUnitSet.setBilRankCd(NullValueConstants.INT_NULL);
                // ビルランク
                infoTrEquipUnitSet.setBilRank(PaddingCharConstants.DOUBLE_QUEST);
                // 資産管理会社名称(設備)
                infoTrEquipUnitSet.setAsstManageNmEquip(StringUtil.rightPadding(
                        PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 40));
                // 資産管理会社名称(ビル)
                infoTrEquipUnitSet.setAsstManageNmBill(StringUtil.rightPadding(
                        PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 40));

            }
            // 結果格納用CollectionにＤＢ検索結果オブジェクトを格納
            list.add(infoTrEquipUnitSet);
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
 * $Log: AccomInfoDetailXferDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
