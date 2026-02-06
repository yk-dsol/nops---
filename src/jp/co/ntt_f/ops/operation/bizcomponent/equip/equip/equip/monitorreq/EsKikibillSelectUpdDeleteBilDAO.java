package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSaFlgConstants;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 差分ビルテーブルより更新後・削除データを検索する永続化クラスです。</p>
 * <p>[詳 細] ES_KIKIBILLテーブル検索(キー:A_BILL_ID)クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 前田 淳子
 */
public final class EsKikibillSelectUpdDeleteBilDAO extends AbstractSchemaDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsKikibillSelectUpdDeleteBilDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "差分ビルテーブル更新後・削除データ検索機能";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(EsKikibillSelectUpdDeleteBilDAO.class);

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "EsKikibillSelectUpdDeleteBilDAO");

    /**
     * 検索用の SQL 文です。
     */
    private String selectSql;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param userId ユーザID
     */
    public EsKikibillSelectUpdDeleteBilDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        // 旧新情報をまとめて取得
        bf.append("SELECT ");
        bf.append(HINT + " ");
        bf.append   ("A.A_BILL_RID A_BILL_RID_DELETE, ");
        bf.append   ("A.A_BILL_ID A_BILL_ID_DELETE, ");
        bf.append   ("A.A_SITEN_CD A_SITEN_CD_DELETE, ");
        bf.append   ("A.A_EIGYO_CD A_EIGYO_CD_DELETE, ");
        bf.append   ("A.A_SC_CD A_SC_CD_DELETE, ");
        bf.append   ("A.A_BILL_NM A_BILL_NM_DELETE, ");
        bf.append   ("A.A_BILL_KNM A_BILL_KNM_DELETE, ");
        bf.append   ("A.A_SYOZAI_NM A_SYOZAI_NM_DELETE, ");
        bf.append   ("A.A_SYOZAI_KNM A_SYOZAI_KNM_DELETE, ");
        bf.append   ("A.A_SISNKAI_CD A_SISNKAI_CD_DELETE, ");
        bf.append   ("A.A_SISNJGSH_CD A_SISNJGSH_CD_DELETE, ");
        bf.append   ("A.A_BLRANK_CD A_BLRANK_CD_DELETE, ");
        bf.append   ("A.A_LAT A_LAT_DELETE, ");
        bf.append   ("A.A_LNG A_LNG_DELETE, ");
        bf.append   ("A.A_GYOUKAKU_FLG A_GYOUKAKU_FLG_DELETE, ");
        bf.append   ("A.A_TOKUTEI_ON_FLG A_TOKUTEI_ON_FLG_DELETE, ");
        bf.append   ("A.A_ENGINE_FLG A_ENGINE_FLG_DELETE, ");
        bf.append   ("A.A_GENYOU_FLG A_GENYOU_FLG_DELETE, ");
        bf.append   ("A.A_YUKO_FROM_DT A_YUKO_FROM_DT_DELETE, ");
        bf.append   ("A.A_YUKO_END_DT A_YUKO_END_DT_DELETE, ");
        bf.append   ("A.A_DATA_TIMESTANP A_DATA_TIMESTANP_DELETE, ");
        bf.append   ("A.A_REC_TIMESTAMP A_REC_TIMESTAMP_DELETE, ");
        bf.append   ("A.A_REC_UPDATE_ID A_REC_UPDATE_ID_DELETE, ");
        bf.append   ("A.A_DATA_SA_ID A_DATA_SA_ID_DELETE, ");
        bf.append   ("A.A_KANSI_IRAI_ID A_KANSI_IRAI_ID_DELETE, ");
        bf.append   ("A.A_DATA_SA_FLG A_DATA_SA_FLG_DELETE, ");
        bf.append   ("B.A_BILL_RID A_BILL_RID_UPDATE, ");
        bf.append   ("B.A_BILL_ID A_BILL_ID_UPDATE, ");
        bf.append   ("B.A_SITEN_CD A_SITEN_CD_UPDATE, ");
        bf.append   ("B.A_EIGYO_CD A_EIGYO_CD_UPDATE, ");
        bf.append   ("B.A_SC_CD A_SC_CD_UPDATE, ");
        bf.append   ("B.A_BILL_NM A_BILL_NM_UPDATE, ");
        bf.append   ("B.A_BILL_KNM A_BILL_KNM_UPDATE, ");
        bf.append   ("B.A_SYOZAI_NM A_SYOZAI_NM_UPDATE, ");
        bf.append   ("B.A_SYOZAI_KNM A_SYOZAI_KNM_UPDATE, ");
        bf.append   ("B.A_SISNKAI_CD A_SISNKAI_CD_UPDATE, ");
        bf.append   ("B.A_SISNJGSH_CD A_SISNJGSH_CD_UPDATE, ");
        bf.append   ("B.A_BLRANK_CD A_BLRANK_CD_UPDATE, ");
        bf.append   ("B.A_LAT A_LAT_UPDATE, ");
        bf.append   ("B.A_LNG A_LNG_UPDATE, ");
        bf.append   ("B.A_GYOUKAKU_FLG A_GYOUKAKU_FLG_UPDATE, ");
        bf.append   ("B.A_TOKUTEI_ON_FLG A_TOKUTEI_ON_FLG_UPDATE, ");
        bf.append   ("B.A_ENGINE_FLG A_ENGINE_FLG_UPDATE, ");
        bf.append   ("B.A_GENYOU_FLG A_GENYOU_FLG_UPDATE, ");
        bf.append   ("B.A_YUKO_FROM_DT A_YUKO_FROM_DT_UPDATE, ");
        bf.append   ("B.A_YUKO_END_DT A_YUKO_END_DT_UPDATE, ");
        bf.append   ("B.A_DATA_TIMESTANP A_DATA_TIMESTANP_UPDATE, ");
        bf.append   ("B.A_REC_TIMESTAMP A_REC_TIMESTAMP_UPDATE, ");
        bf.append   ("B.A_REC_UPDATE_ID A_REC_UPDATE_ID_UPDATE, ");
        bf.append   ("B.A_DATA_SA_ID A_DATA_SA_ID_UPDATE, ");
        bf.append   ("B.A_KANSI_IRAI_ID A_KANSI_IRAI_ID_UPDATE, ");
        bf.append   ("B.A_DATA_SA_FLG A_DATA_SA_FLG_UPDATE ");
        bf.append("FROM ");
        bf.append   (concatWkSchemaNm("ES_KIKIBILL_KS") + " A, ");
        bf.append   ("(SELECT ");
        bf.append       ("A_BILL_RID, ");
        bf.append       ("A_BILL_ID, ");
        bf.append       ("A_SITEN_CD, ");
        bf.append       ("A_EIGYO_CD, ");
        bf.append       ("A_SC_CD, ");
        bf.append       ("A_BILL_NM, ");
        bf.append       ("A_BILL_KNM, ");
        bf.append       ("A_SYOZAI_NM, ");
        bf.append       ("A_SYOZAI_KNM, ");
        bf.append       ("A_SISNKAI_CD, ");
        bf.append       ("A_SISNJGSH_CD, ");
        bf.append       ("A_BLRANK_CD, ");
        bf.append       ("A_LAT, ");
        bf.append       ("A_LNG, ");
        bf.append       ("A_GYOUKAKU_FLG, ");
        bf.append       ("A_TOKUTEI_ON_FLG, ");
        bf.append       ("A_ENGINE_FLG, ");
        bf.append       ("A_GENYOU_FLG, ");
        bf.append       ("A_YUKO_FROM_DT, ");
        bf.append       ("A_YUKO_END_DT, ");
        bf.append       ("A_DATA_TIMESTANP, ");
        bf.append       ("A_REC_TIMESTAMP, ");
        bf.append       ("A_REC_UPDATE_ID, ");
        bf.append       ("A_DATA_SAKUSEI_ID, ");
        bf.append       ("A_DATA_SA_ID, ");
        bf.append       ("A_KANSI_IRAI_ID, ");
        bf.append       ("A_DATA_SA_FLG ");
        bf.append   ("FROM ");
        bf.append       (concatWkSchemaNm("ES_KIKIBILL_KS "));
        bf.append   ("WHERE ");
        bf.append       ("A_DATA_SAKUSEI_ID = ? ");
        bf.append       ("AND ");
        bf.append       ("A_BILL_ID = ? ");
        bf.append       ("AND ");
        bf.append       ("A_DATA_SA_FLG = '" + DataSaFlgConstants.AFTER_UPDATE + "') B ");
        bf.append("WHERE ");
        bf.append   ("A.A_DATA_SAKUSEI_ID = ? ");
        bf.append   ("AND ");
        bf.append   ("A.A_BILL_ID = ? ");
        bf.append   ("AND ");
        bf.append   ("A.A_DATA_SA_FLG = '" + DataSaFlgConstants.BEFORE_UPDATE + "' ");
        bf.append   ("AND ");
        bf.append   ("A.A_DATA_SAKUSEI_ID = B.A_DATA_SAKUSEI_ID(+) ");
        bf.append   ("AND ");
        bf.append   ("A.A_BILL_ID = B.A_BILL_ID(+) ");
        selectSql = bf.toString();
    }

    /**
     * <p>[概 要] 検索処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public Collection select(DBConnection conn, IBusinessObject bo)
            throws SQLException {
        if (MHH.isDebug()) {
            MHH.debug("Start " + this.getClass().getName());
        }

        PreparedStatement pstmt = null;
        ResultSet rs = null;
        ArrayList lst = new ArrayList();

        DataSakuseiBO dataSakuseiBO = (DataSakuseiBO)bo;
        try {
            pstmt = conn.prepareStatement(selectSql);
            pstmt.setLong(1, dataSakuseiBO.getDataSakuseiId());
            pstmt.setString(2, dataSakuseiBO.getDataSatblId());
            pstmt.setLong(3, dataSakuseiBO.getDataSakuseiId());
            pstmt.setString(4, dataSakuseiBO.getDataSatblId());
            rs = pstmt.executeQuery();
            while (rs.next()) {
                MonitorDataSelectOldNewEsKikibillBO row = new MonitorDataSelectOldNewEsKikibillBO();
                EsKikibillBO rowOld = new EsKikibillBO(dataSakuseiBO);    // 旧データ
                EsKikibillBO rowNew = new EsKikibillBO(dataSakuseiBO);    // 新データ
                // 更新前データを取得します。
                rowOld.setBillRid(rs.getBigDecimal("A_BILL_RID_DELETE"));
                rowOld.setBillId(rs.getString("A_BILL_ID_DELETE"));
                rowOld.setSitenCd(rs.getBigDecimal("A_SITEN_CD_DELETE"));
                rowOld.setEigyoCd(rs.getBigDecimal("A_EIGYO_CD_DELETE"));
                rowOld.setScCd(rs.getBigDecimal("A_SC_CD_DELETE"));
                rowOld.setBillNm(rs.getString("A_BILL_NM_DELETE"));
                rowOld.setBillKnm(rs.getString("A_BILL_KNM_DELETE"));
                rowOld.setSyozaiNm(rs.getString("A_SYOZAI_NM_DELETE"));
                rowOld.setSyozaiKnm(rs.getString("A_SYOZAI_KNM_DELETE"));
                rowOld.setSisnkaiCd(rs.getBigDecimal("A_SISNKAI_CD_DELETE"));
                rowOld.setSisnjgshCd(rs.getBigDecimal("A_SISNJGSH_CD_DELETE"));
                rowOld.setBlrankCd(rs.getBigDecimal("A_BLRANK_CD_DELETE"));
                rowOld.setLat(rs.getBigDecimal("A_LAT_DELETE"));
                rowOld.setLng(rs.getBigDecimal("A_LNG_DELETE"));
                rowOld.setGyoukakuFlg(rs.getBigDecimal("A_GYOUKAKU_FLG_DELETE"));
                rowOld.setTokuteiOnFlg(rs.getBigDecimal("A_TOKUTEI_ON_FLG_DELETE"));
                rowOld.setEngineFlg(rs.getBigDecimal("A_ENGINE_FLG_DELETE"));
                rowOld.setGenyouFlg(rs.getBigDecimal("A_GENYOU_FLG_DELETE"));
                rowOld.setYukoFromDt(rs.getTimestamp("A_YUKO_FROM_DT_DELETE"));
                rowOld.setYukoEndDt(rs.getTimestamp("A_YUKO_END_DT_DELETE"));
                rowOld.setDataTimestanp(rs.getTimestamp("A_DATA_TIMESTANP_DELETE"));
                rowOld.setRecTimestamp(rs.getTimestamp("A_REC_TIMESTAMP_DELETE"));
                rowOld.setRecUpdateId(rs.getString("A_REC_UPDATE_ID_DELETE"));
                rowOld.setDataSaId(rs.getLong("A_DATA_SA_ID_DELETE"));
                rowOld.setKansiIraiId(rs.getLong("A_KANSI_IRAI_ID_DELETE"));
                rowOld.setDataSaFlg(rs.getInt("A_DATA_SA_FLG_DELETE"));
                // 更新後データを取得します。
                rowNew.setBillRid(rs.getBigDecimal("A_BILL_RID_UPDATE"));
                rowNew.setBillId(rs.getString("A_BILL_ID_UPDATE"));
                rowNew.setSitenCd(rs.getBigDecimal("A_SITEN_CD_UPDATE"));
                rowNew.setEigyoCd(rs.getBigDecimal("A_EIGYO_CD_UPDATE"));
                rowNew.setScCd(rs.getBigDecimal("A_SC_CD_UPDATE"));
                rowNew.setBillNm(rs.getString("A_BILL_NM_UPDATE"));
                rowNew.setBillKnm(rs.getString("A_BILL_KNM_UPDATE"));
                rowNew.setSyozaiNm(rs.getString("A_SYOZAI_NM_UPDATE"));
                rowNew.setSyozaiKnm(rs.getString("A_SYOZAI_KNM_UPDATE"));
                rowNew.setSisnkaiCd(rs.getBigDecimal("A_SISNKAI_CD_UPDATE"));
                rowNew.setSisnjgshCd(rs.getBigDecimal("A_SISNJGSH_CD_UPDATE"));
                rowNew.setBlrankCd(rs.getBigDecimal("A_BLRANK_CD_UPDATE"));
                rowNew.setLat(rs.getBigDecimal("A_LAT_UPDATE"));
                rowNew.setLng(rs.getBigDecimal("A_LNG_UPDATE"));
                rowNew.setGyoukakuFlg(rs.getBigDecimal("A_GYOUKAKU_FLG_UPDATE"));
                rowNew.setTokuteiOnFlg(rs.getBigDecimal("A_TOKUTEI_ON_FLG_UPDATE"));
                rowNew.setEngineFlg(rs.getBigDecimal("A_ENGINE_FLG_UPDATE"));
                rowNew.setGenyouFlg(rs.getBigDecimal("A_GENYOU_FLG_UPDATE"));
                rowNew.setYukoFromDt(rs.getTimestamp("A_YUKO_FROM_DT_UPDATE"));
                rowNew.setYukoEndDt(rs.getTimestamp("A_YUKO_END_DT_UPDATE"));
                rowNew.setDataTimestanp(rs.getTimestamp("A_DATA_TIMESTANP_UPDATE"));
                rowNew.setRecTimestamp(rs.getTimestamp("A_REC_TIMESTAMP_UPDATE"));
                rowNew.setRecUpdateId(rs.getString("A_REC_UPDATE_ID_UPDATE"));
                rowNew.setDataSaId(rs.getLong("A_DATA_SA_ID_UPDATE"));
                rowNew.setKansiIraiId(rs.getLong("A_KANSI_IRAI_ID_UPDATE"));
                rowNew.setDataSaFlg(rs.getInt("A_DATA_SA_FLG_UPDATE"));
                row.setOldDataList(rowOld);
                row.setNewDataList(rowNew);
                lst.add(row);
            }
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("End " + this.getClass().getName());
        }

        return lst;
    }
}

/*
 * $Log: EsKikibillSelectUpdDeleteBilDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
