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
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 差分センタ接続装置テーブルより更新後・更新前データを検索する永続化クラスです。</p>
 * <p>[詳 細] ES_CENTER_DIVテーブル検索(キー:A_CENTER_DIV_ID)クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 前田 淳子
 */
public final class EsCenterDivSelectUpdDeleteReDAO extends AbstractSchemaDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsCenterDivSelectUpdDeleteReDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "差分センタ接続装置テーブル更新後・更新前データ検索機能";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(EsCenterDivSelectUpdDeleteReDAO.class);

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "EsCenterDivSelectUpdDeleteReDAO");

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
    public EsCenterDivSelectUpdDeleteReDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        // 旧新情報をまとめて取得
        bf.append("SELECT ");
        bf.append(HINT + " ");
        bf.append   ("A.A_CENTER_DIV_RID A_CENTER_DIV_RID_DELETE, ");
        bf.append   ("A.A_CENTER_DIV_ID A_CENTER_DIV_ID_DELETE, ");
        bf.append   ("A.A_RESBT_CD A_RESBT_CD_DELETE, ");
        bf.append   ("A.A_BILL_ID A_BILL_ID_DELETE, ");
        bf.append   ("A.A_FLOOR_CD A_FLOOR_CD_DELETE, ");
        bf.append   ("A.A_CENTER_DIV_C_NM A_CENTER_DIV_C_NM_DELETE, ");
        bf.append   ("A.A_CENTER_DIV_K_NM A_CENTER_DIV_K_NM_DELETE, ");
        bf.append   ("A.A_GOKI A_GOKI_DELETE, ");
        bf.append   ("A.A_TAIOUBUNRUI_CD A_TAIOUBUNRUI_CD_DELETE, ");
        bf.append   ("A.A_KIKI_CD A_KIKI_CD_DELETE, ");
        bf.append   ("A.A_SISNKAI_CD A_SISNKAI_CD_DELETE, ");
        bf.append   ("A.A_SISNJGHB_CD A_SISNJGHB_CD_DELETE, ");
        bf.append   ("A.A_SISNJGBU_CD A_SISNJGBU_CD_DELETE, ");
        bf.append   ("A.A_SISNJGSH_CD A_SISNJGSH_CD_DELETE, ");
        bf.append   ("A.A_IP_ADDRESS A_IP_ADDRESS_DELETE, ");
        bf.append   ("A.A_SETUBI_ID A_SETUBI_ID_DELETE, ");
        bf.append   ("A.A_GENYOU_FLG A_GENYOU_FLG_DELETE, ");
        bf.append   ("A.A_YUKO_FROM_DT A_YUKO_FROM_DT_DELETE, ");
        bf.append   ("A.A_YUKO_END_DT A_YUKO_END_DT_DELETE, ");
        bf.append   ("A.A_DATA_TIMESTANP A_DATA_TIMESTANP_DELETE, ");
        bf.append   ("A.A_REC_TIMESTAMP A_REC_TIMESTAMP_DELETE, ");
        bf.append   ("A.A_REC_UPDATE_ID A_REC_UPDATE_ID_DELETE, ");
        bf.append   ("A.A_DATA_SA_ID A_DATA_SA_ID_DELETE, ");
        bf.append   ("A.A_KANSI_IRAI_ID A_KANSI_IRAI_ID_DELETE, ");
        bf.append   ("A.A_DATA_SA_FLG A_DATA_SA_FLG_DELETE, ");
        bf.append   ("B.A_CENTER_DIV_RID A_CENTER_DIV_RID_UPDATE, ");
        bf.append   ("B.A_CENTER_DIV_ID A_CENTER_DIV_ID_UPDATE, ");
        bf.append   ("B.A_RESBT_CD A_RESBT_CD_UPDATE, ");
        bf.append   ("B.A_BILL_ID A_BILL_ID_UPDATE, ");
        bf.append   ("B.A_FLOOR_CD A_FLOOR_CD_UPDATE, ");
        bf.append   ("B.A_CENTER_DIV_C_NM A_CENTER_DIV_C_NM_UPDATE, ");
        bf.append   ("B.A_CENTER_DIV_K_NM A_CENTER_DIV_K_NM_UPDATE, ");
        bf.append   ("B.A_GOKI A_GOKI_UPDATE, ");
        bf.append   ("B.A_TAIOUBUNRUI_CD A_TAIOUBUNRUI_CD_UPDATE, ");
        bf.append   ("B.A_KIKI_CD A_KIKI_CD_UPDATE, ");
        bf.append   ("B.A_SISNKAI_CD A_SISNKAI_CD_UPDATE, ");
        bf.append   ("B.A_SISNJGHB_CD A_SISNJGHB_CD_UPDATE, ");
        bf.append   ("B.A_SISNJGBU_CD A_SISNJGBU_CD_UPDATE, ");
        bf.append   ("B.A_SISNJGSH_CD A_SISNJGSH_CD_UPDATE, ");
        bf.append   ("B.A_IP_ADDRESS A_IP_ADDRESS_UPDATE, ");
        bf.append   ("B.A_SETUBI_ID A_SETUBI_ID_UPDATE, ");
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
        bf.append   (concatWkSchemaNm("ES_CENTER_DIV") + " A,");
        bf.append   ("(SELECT ");
        bf.append       ("A_CENTER_DIV_RID, ");
        bf.append       ("A_CENTER_DIV_ID, ");
        bf.append       ("A_RESBT_CD, ");
        bf.append       ("A_BILL_ID, ");
        bf.append       ("A_FLOOR_CD, ");
        bf.append       ("A_CENTER_DIV_C_NM, ");
        bf.append       ("A_CENTER_DIV_K_NM, ");
        bf.append       ("A_GOKI, ");
        bf.append       ("A_TAIOUBUNRUI_CD, ");
        bf.append       ("A_KIKI_CD, ");
        bf.append       ("A_SISNKAI_CD, ");
        bf.append       ("A_SISNJGHB_CD, ");
        bf.append       ("A_SISNJGBU_CD, ");
        bf.append       ("A_SISNJGSH_CD, ");
        bf.append       ("A_IP_ADDRESS, ");
        bf.append       ("A_SETUBI_ID, ");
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
        bf.append       (concatWkSchemaNm("ES_CENTER_DIV "));
        bf.append   ("WHERE ");
        bf.append       ("A_DATA_SAKUSEI_ID = ? ");
        bf.append       ("AND ");
        bf.append       ("A_CENTER_DIV_ID = ? ");
        bf.append       ("AND ");
        bf.append       ("A_DATA_SA_FLG = '" + DataSaFlgConstants.AFTER_UPDATE + "') B ");
        bf.append("WHERE ");
        bf.append   ("A.A_DATA_SAKUSEI_ID = ? ");
        bf.append   ("AND ");
        bf.append   ("A.A_CENTER_DIV_ID = ? ");
        bf.append   ("AND ");
        bf.append   ("A.A_DATA_SA_FLG = '" + DataSaFlgConstants.BEFORE_UPDATE + "' ");
        bf.append   ("AND ");
        bf.append   ("A.A_CENTER_DIV_ID = B.A_CENTER_DIV_ID(+) ");
        bf.append   ("AND ");
        bf.append   ("A.A_DATA_SAKUSEI_ID = B.A_DATA_SAKUSEI_ID(+) ");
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
            if (rs != null) {
                ResultSetWrap rsw = new ResultSetWrap(rs);
                while (rs.next()) {
                    MonitorDataSelectOldNewEsCenterDivBO row = new MonitorDataSelectOldNewEsCenterDivBO();
                    EsCenterDivBO rowOld = new EsCenterDivBO(dataSakuseiBO);    // 旧データ
                    EsCenterDivBO rowNew = new EsCenterDivBO(dataSakuseiBO);    // 新データ
                    // 更新前データを取得します。
                    rowOld.setCenterDivRid(rsw.getBigDecimal("A_CENTER_DIV_RID_DELETE"));
                    rowOld.setCenterDivId(rsw.getString("A_CENTER_DIV_ID_DELETE"));
                    rowOld.setResbtCd(rsw.getBigDecimal("A_RESBT_CD_DELETE"));
                    rowOld.setBillId(rsw.getString("A_BILL_ID_DELETE"));
                    rowOld.setFloorCd(rsw.getBigDecimal("A_FLOOR_CD_DELETE"));
                    rowOld.setCenterDivCNm(rsw.getString("A_CENTER_DIV_C_NM_DELETE"));
                    rowOld.setCenterDivKNm(rsw.getString("A_CENTER_DIV_K_NM_DELETE"));
                    rowOld.setGoki(rsw.getBigDecimal("A_GOKI_DELETE"));
                    rowOld.setTaioubunruiCd(rsw.getBigDecimal("A_TAIOUBUNRUI_CD_DELETE"));
                    rowOld.setKikiCd(rsw.getBigDecimal("A_KIKI_CD_DELETE"));
                    rowOld.setSisnkaiCd(rsw.getBigDecimal("A_SISNKAI_CD_DELETE"));
                    rowOld.setSisnjghbCd(rsw.getBigDecimal("A_SISNJGHB_CD_DELETE"));
                    rowOld.setSisnjgbuCd(rsw.getBigDecimal("A_SISNJGBU_CD_DELETE"));
                    rowOld.setSisnjgshCd(rsw.getBigDecimal("A_SISNJGSH_CD_DELETE"));
                    rowOld.setIpAddress(rsw.getString("A_IP_ADDRESS_DELETE"));
                    rowOld.setSetubiId(rsw.getString("A_SETUBI_ID_DELETE"));
                    rowOld.setGenyouFlg(rsw.getBigDecimal("A_GENYOU_FLG_DELETE"));
                    rowOld.setYukoFromDt(rsw.getTimestamp("A_YUKO_FROM_DT_DELETE"));
                    rowOld.setYukoEndDt(rsw.getTimestamp("A_YUKO_END_DT_DELETE"));
                    rowOld.setDataTimestanp(rsw.getTimestamp("A_DATA_TIMESTANP_DELETE"));
                    rowOld.setRecTimestamp(rsw.getTimestamp("A_REC_TIMESTAMP_DELETE"));
                    rowOld.setRecUpdateId(rsw.getString("A_REC_UPDATE_ID_DELETE"));
                    rowOld.setDataSaId(rsw.getLong("A_DATA_SA_ID_DELETE"));
                    rowOld.setKansiIraiId(rsw.getLong("A_KANSI_IRAI_ID_DELETE"));
                    rowOld.setDataSaFlg(rsw.getInt("A_DATA_SA_FLG_DELETE"));
                    // 更新後データを取得します。(外部結合により取得)
                    rowNew.setCenterDivRid(rsw.getBigDecimal("A_CENTER_DIV_RID_UPDATE"));
                    rowNew.setCenterDivId(rsw.getString("A_CENTER_DIV_ID_UPDATE"));
                    rowNew.setResbtCd(rsw.getBigDecimal("A_RESBT_CD_UPDATE"));
                    rowNew.setBillId(rsw.getString("A_BILL_ID_UPDATE"));
                    rowNew.setFloorCd(rsw.getBigDecimal("A_FLOOR_CD_UPDATE"));
                    rowNew.setCenterDivCNm(rsw.getString("A_CENTER_DIV_C_NM_UPDATE"));
                    rowNew.setCenterDivKNm(rsw.getString("A_CENTER_DIV_K_NM_UPDATE"));
                    rowNew.setGoki(rsw.getBigDecimal("A_GOKI_UPDATE"));
                    rowNew.setTaioubunruiCd(rsw.getBigDecimal("A_TAIOUBUNRUI_CD_UPDATE"));
                    rowNew.setKikiCd(rsw.getBigDecimal("A_KIKI_CD_UPDATE"));
                    rowNew.setSisnkaiCd(rsw.getBigDecimal("A_SISNKAI_CD_UPDATE"));
                    rowNew.setSisnjghbCd(rsw.getBigDecimal("A_SISNJGHB_CD_UPDATE"));
                    rowNew.setSisnjgbuCd(rsw.getBigDecimal("A_SISNJGBU_CD_UPDATE"));
                    rowNew.setSisnjgshCd(rsw.getBigDecimal("A_SISNJGSH_CD_UPDATE"));
                    rowNew.setIpAddress(rsw.getString("A_IP_ADDRESS_UPDATE"));
                    rowNew.setSetubiId(rsw.getString("A_SETUBI_ID_UPDATE"));
                    rowNew.setGenyouFlg(rsw.getBigDecimal("A_GENYOU_FLG_UPDATE"));
                    rowNew.setYukoFromDt(rsw.getTimestamp("A_YUKO_FROM_DT_UPDATE"));
                    rowNew.setYukoEndDt(rsw.getTimestamp("A_YUKO_END_DT_UPDATE"));
                    rowNew.setDataTimestanp(rsw.getTimestamp("A_DATA_TIMESTANP_UPDATE"));
                    rowNew.setRecTimestamp(rsw.getTimestamp("A_REC_TIMESTAMP_UPDATE"));
                    rowNew.setRecUpdateId(rsw.getString("A_REC_UPDATE_ID_UPDATE"));
                    rowNew.setDataSaId(rsw.getLongNull("A_DATA_SA_ID_UPDATE"));
                    rowNew.setKansiIraiId(rsw.getLongNull("A_KANSI_IRAI_ID_UPDATE"));
                    rowNew.setDataSaFlg(rsw.getIntNull("A_DATA_SA_FLG_UPDATE"));
                    row.setOldDataList(rowOld);
                    row.setNewDataList(rowNew);
                    lst.add(row);
                }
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
 * $Log: EsCenterDivSelectUpdDeleteReDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
