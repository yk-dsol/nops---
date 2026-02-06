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
 * <p>[概 要] 差分簡易ＲＥ収容テーブルより更新後・削除データを検索する永続化クラスです。</p>
 * <p>[詳 細] ES_KANNISYUUテーブル検索(キー:A_KNNNI_SYUU_ID)クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 前田 淳子
 */
public final class EsKanniSyuuSelectUpdDeleteBilDAO extends AbstractSchemaDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsKanniSyuuSelectUpdDeleteBilDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "差分簡易ＲＥ収容テーブル更新後・削除データ検索機能";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(EsKanniSyuuSelectUpdDeleteBilDAO.class);

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "EsKanniSyuuSelectUpdDeleteBilDAO");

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
    public EsKanniSyuuSelectUpdDeleteBilDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        // 旧新情報をまとめて取得
        bf.append("SELECT ");
        bf.append(HINT + " ");
        bf.append   ("A.A_KNNNI_SYUU_ID A_KNNNI_SYUU_ID_DELETE, ");
        bf.append   ("A.A_BILL_ID A_BILL_ID_DELETE, ");
        bf.append   ("A.A_KANNIRE_ID A_KANNIRE_ID_DELETE, ");
        bf.append   ("A.A_XFER_ID A_XFER_ID_DELETE, ");
        bf.append   ("A.A_SNMP_SOTI_ID A_SNMP_SOTI_ID_DELETE, ");
        bf.append   ("A.A_DATA_TIMESTANP A_DATA_TIMESTANP_DELETE, ");
        bf.append   ("A.A_REC_TIMESTAMP A_REC_TIMESTAMP_DELETE, ");
        bf.append   ("A.A_REC_UPDATE_ID A_REC_UPDATE_ID_DELETE, ");
        bf.append   ("A.A_DATA_SA_ID A_DATA_SA_ID_DELETE, ");
        bf.append   ("A.A_KANSI_IRAI_ID A_KANSI_IRAI_ID_DELETE, ");
        bf.append   ("A.A_DATA_SA_FLG A_DATA_SA_FLG_DELETE, ");
        bf.append   ("B.A_KNNNI_SYUU_ID A_KNNNI_SYUU_ID_UPDATE, ");
        bf.append   ("B.A_BILL_ID A_BILL_ID_UPDATE, ");
        bf.append   ("B.A_KANNIRE_ID A_KANNIRE_ID_UPDATE, ");
        bf.append   ("B.A_XFER_ID A_XFER_ID_UPDATE, ");
        bf.append   ("B.A_SNMP_SOTI_ID A_SNMP_SOTI_ID_UPDATE, ");
        bf.append   ("B.A_DATA_TIMESTANP A_DATA_TIMESTANP_UPDATE, ");
        bf.append   ("B.A_REC_TIMESTAMP A_REC_TIMESTAMP_UPDATE, ");
        bf.append   ("B.A_REC_UPDATE_ID A_REC_UPDATE_ID_UPDATE, ");
        bf.append   ("B.A_DATA_SA_ID A_DATA_SA_ID_UPDATE, ");
        bf.append   ("B.A_KANSI_IRAI_ID A_KANSI_IRAI_ID_UPDATE, ");
        bf.append   ("B.A_DATA_SA_FLG A_DATA_SA_FLG_UPDATE ");
        bf.append("FROM ");
        bf.append   (concatWkSchemaNm("ES_KANNI_SYUU") + " A, ");
        bf.append   ("(SELECT ");
        bf.append       ("A_KNNNI_SYUU_ID, ");
        bf.append       ("A_BILL_ID, ");
        bf.append       ("A_KANNIRE_ID, ");
        bf.append       ("A_XFER_ID, ");
        bf.append       ("A_SNMP_SOTI_ID, ");
        bf.append       ("A_DATA_TIMESTANP, ");
        bf.append       ("A_REC_TIMESTAMP, ");
        bf.append       ("A_REC_UPDATE_ID, ");
        bf.append       ("A_DATA_SAKUSEI_ID, ");
        bf.append       ("A_DATA_SA_ID, ");
        bf.append       ("A_KANSI_IRAI_ID, ");
        bf.append       ("A_DATA_SA_FLG ");
        bf.append   ("FROM ");
        bf.append       (concatWkSchemaNm("ES_KANNI_SYUU "));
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
        bf.append   ("A.A_DATA_SA_FLG = '" + DataSaFlgConstants.DELETE + "' ");
        bf.append   ("AND ");
        bf.append   ("A.A_DATA_SAKUSEI_ID = B.A_DATA_SAKUSEI_ID(+) ");
        bf.append   ("AND ");
        bf.append   ("A.A_BILL_ID = B.A_BILL_ID(+) ");
        bf.append   ("AND ");
        bf.append   ("A.A_KNNNI_SYUU_ID = B.A_KNNNI_SYUU_ID(+) ");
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
                    MonitorDataSelectOldNewEsKanniSyuuBO row = new MonitorDataSelectOldNewEsKanniSyuuBO();
                    EsKanniSyuuBO rowOld = new EsKanniSyuuBO(dataSakuseiBO);    // 旧データ
                    EsKanniSyuuBO rowNew = new EsKanniSyuuBO(dataSakuseiBO);    // 新データ
                    rowOld.setKnnniSyuuId(rsw.getString("A_KNNNI_SYUU_ID_DELETE"));
                    rowOld.setBillId(rsw.getString("A_BILL_ID_DELETE"));
                    rowOld.setKannireId(rsw.getString("A_KANNIRE_ID_DELETE"));
                    rowOld.setXferId(rsw.getString("A_XFER_ID_DELETE"));
                    rowOld.setSnmpSotiId(rsw.getString("A_SNMP_SOTI_ID_DELETE"));
                    rowOld.setDataTimestanp(rsw.getTimestamp("A_DATA_TIMESTANP_DELETE"));
                    rowOld.setRecTimestamp(rsw.getTimestamp("A_REC_TIMESTAMP_DELETE"));
                    rowOld.setRecUpdateId(rsw.getString("A_REC_UPDATE_ID_DELETE"));
                    rowOld.setDataSaId(rsw.getLong("A_DATA_SA_ID_DELETE"));
                    rowOld.setKansiIraiId(rsw.getLong("A_KANSI_IRAI_ID_DELETE"));
                    rowOld.setDataSaFlg(rsw.getInt("A_DATA_SA_FLG_DELETE"));
                    rowNew.setKnnniSyuuId(rsw.getString("A_KNNNI_SYUU_ID_UPDATE"));
                    rowNew.setBillId(rsw.getString("A_BILL_ID_UPDATE"));
                    rowNew.setKannireId(rsw.getString("A_KANNIRE_ID_UPDATE"));
                    rowNew.setXferId(rsw.getString("A_XFER_ID_UPDATE"));
                    rowNew.setSnmpSotiId(rsw.getString("A_SNMP_SOTI_ID_UPDATE"));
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
 * $Log: EsKanniSyuuSelectUpdDeleteBilDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
