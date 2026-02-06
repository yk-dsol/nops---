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
 * <p>[概 要] 差分ビル階層テーブルより更新後・削除データを検索する永続化クラスです。</p>
 * <p>[詳 細] ES_BILL_TREEテーブル検索(キー:A_BILLTREE_ID)クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 前田 淳子
 */
public final class EsBillTreeSelectUpdDeleteBilDAO extends AbstractSchemaDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsBillTreeSelectUpdDeleteBilDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "差分ビル階層テーブル更新後・削除データ検索機能";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(EsBillTreeSelectUpdDeleteBilDAO.class);

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "EsBillTreeSelectUpdDeleteBilDAO");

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
    public EsBillTreeSelectUpdDeleteBilDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        // 旧新情報をまとめて取得
        bf.append("SELECT ");
        bf.append(HINT + " ");
        bf.append    ("A.A_BILLTREE_ID A_BILLTREE_ID_DELETE, ");
        bf.append    ("A.A_BILL_OYA_ID A_BILL_OYA_ID_DELETE, ");
        bf.append    ("A.A_SITEN_KO_CD A_SITEN_KO_CD_DELETE, ");
        bf.append    ("A.A_EIGYO_KO_CD A_EIGYO_KO_CD_DELETE, ");
        bf.append    ("A.A_SC_KO_CD A_SC_KO_CD_DELETE, ");
        bf.append    ("A.A_BILL_KO_ID A_BILL_KO_ID_DELETE, ");
        bf.append    ("A.A_MOKTKI_KBN A_MOKTKI_KBN_DELETE, ");
        bf.append    ("A.A_DATA_TIMESTANP A_DATA_TIMESTANP_DELETE, ");
        bf.append    ("A.A_REC_TIMESTAMP A_REC_TIMESTAMP_DELETE, ");
        bf.append    ("A.A_REC_UPDATE_ID A_REC_UPDATE_ID_DELETE, ");
        bf.append    ("A.A_DATA_SA_ID A_DATA_SA_ID_DELETE, ");
        bf.append    ("A.A_KANSI_IRAI_ID A_KANSI_IRAI_ID_DELETE, ");
        bf.append    ("A.A_DATA_SA_FLG A_DATA_SA_FLG_DELETE, ");
        bf.append    ("A.A_DATA_SAKUSEI_ID A_DATA_SAKUSEI_ID_DELETE, ");
        bf.append    ("B.A_BILLTREE_ID A_BILLTREE_ID_UPDATE, ");
        bf.append    ("B.A_BILL_OYA_ID A_BILL_OYA_ID_UPDATE, ");
        bf.append    ("B.A_SITEN_KO_CD A_SITEN_KO_CD_UPDATE, ");
        bf.append    ("B.A_EIGYO_KO_CD A_EIGYO_KO_CD_UPDATE, ");
        bf.append    ("B.A_SC_KO_CD A_SC_KO_CD_UPDATE, ");
        bf.append    ("B.A_BILL_KO_ID A_BILL_KO_ID_UPDATE, ");
        bf.append    ("B.A_MOKTKI_KBN A_MOKTKI_KBN_UPDATE, ");
        bf.append    ("B.A_DATA_TIMESTANP A_DATA_TIMESTANP_UPDATE, ");
        bf.append    ("B.A_REC_TIMESTAMP A_REC_TIMESTAMP_UPDATE, ");
        bf.append    ("B.A_REC_UPDATE_ID A_REC_UPDATE_ID_UPDATE, ");
        bf.append    ("B.A_DATA_SA_ID A_DATA_SA_ID_UPDATE, ");
        bf.append    ("B.A_KANSI_IRAI_ID A_KANSI_IRAI_ID_UPDATE, ");
        bf.append    ("B.A_DATA_SA_FLG A_DATA_SA_FLG_UPDATE, ");
        bf.append    ("B.A_DATA_SAKUSEI_ID A_DATA_SAKUSEI_ID_UPDATE ");
        bf.append("FROM ");
        bf.append    (concatWkSchemaNm("ES_BILL_TREE") + " A, ");
        bf.append    ("(SELECT ");
        bf.append        ("A_BILLTREE_ID, ");
        bf.append        ("A_BILL_OYA_ID, ");
        bf.append        ("A_SITEN_KO_CD, ");
        bf.append        ("A_EIGYO_KO_CD, ");
        bf.append        ("A_SC_KO_CD, ");
        bf.append        ("A_BILL_KO_ID, ");
        bf.append        ("A_MOKTKI_KBN, ");
        bf.append        ("A_DATA_TIMESTANP, ");
        bf.append        ("A_REC_TIMESTAMP, ");
        bf.append        ("A_REC_UPDATE_ID, ");
        bf.append        ("A_DATA_SA_ID, ");
        bf.append        ("A_KANSI_IRAI_ID, ");
        bf.append        ("A_DATA_SA_FLG, ");
        bf.append        ("A_DATA_SAKUSEI_ID ");
        bf.append    ("FROM ");
        bf.append        (concatWkSchemaNm("ES_BILL_TREE "));
        bf.append    ("WHERE ");
        bf.append        ("A_DATA_SAKUSEI_ID = ? ");
        bf.append        ("AND ");
        bf.append        ("A_DATA_SA_FLG = '" + DataSaFlgConstants.AFTER_UPDATE + "') B ");
        bf.append("WHERE ");
        bf.append    ("A.A_DATA_SAKUSEI_ID = ? ");
        bf.append    ("AND ");
        bf.append    ("A.A_DATA_SA_FLG = '" + DataSaFlgConstants.DELETE + "' ");
        bf.append    ("AND ");
        bf.append    ("A.A_BILLTREE_ID = B.A_BILLTREE_ID(+) ");
        bf.append    ("AND ");
        bf.append    ("A.A_DATA_SAKUSEI_ID = B.A_DATA_SAKUSEI_ID(+) ");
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
            pstmt.setLong(2, dataSakuseiBO.getDataSakuseiId());
            rs = pstmt.executeQuery();
            if (rs != null) {
                ResultSetWrap rsw = new ResultSetWrap(rs);
                while (rs.next()) {
                    MonitorDataSelectOldNewEsBillTreeBO row = new MonitorDataSelectOldNewEsBillTreeBO();
                    EsBillTreeBO rowOld = new EsBillTreeBO(dataSakuseiBO);    // 旧データ
                    EsBillTreeBO rowNew = new EsBillTreeBO(dataSakuseiBO);    // 新データ
                    // 更新前データを取得します。
                    rowOld.setBilltreeId(rsw.getString("A_BILLTREE_ID_DELETE"));
                    rowOld.setBillOyaId(rsw.getString("A_BILL_OYA_ID_DELETE"));
                    rowOld.setSitenKoCd(rsw.getIntNull("A_SITEN_KO_CD_DELETE"));
                    rowOld.setEigyoKoCd(rsw.getIntNull("A_EIGYO_KO_CD_DELETE"));
                    rowOld.setScKoCd(rsw.getIntNull("A_SC_KO_CD_DELETE"));
                    rowOld.setBillKoId(rsw.getString("A_BILL_KO_ID_DELETE"));
                    rowOld.setMoktkiKbn(rsw.getIntNull("A_MOKTKI_KBN_DELETE"));
                    rowOld.setDataTimestanp(rsw.getTimestamp("A_DATA_TIMESTANP_DELETE"));
                    rowOld.setRecTimestamp(rsw.getTimestamp("A_REC_TIMESTAMP_DELETE"));
                    rowOld.setRecUpdateId(rsw.getString("A_REC_UPDATE_ID_DELETE"));
                    rowOld.setDataSaId(rsw.getLongNull("A_DATA_SA_ID_DELETE"));
                    rowOld.setKansiIraiId(rsw.getLongNull("A_KANSI_IRAI_ID_DELETE"));
                    rowOld.setDataSaFlg(rsw.getIntNull("A_DATA_SA_FLG_DELETE"));
                    // 更新後データを取得します。(外部結合により取得)
                    rowNew.setBilltreeId(rsw.getString("A_BILLTREE_ID_UPDATE"));
                    rowNew.setBillOyaId(rsw.getString("A_BILL_OYA_ID_UPDATE"));
                    rowNew.setSitenKoCd(rsw.getIntNull("A_SITEN_KO_CD_UPDATE"));
                    rowNew.setEigyoKoCd(rsw.getIntNull("A_EIGYO_KO_CD_UPDATE"));
                    rowNew.setScKoCd(rsw.getIntNull("A_SC_KO_CD_UPDATE"));
                    rowNew.setBillKoId(rsw.getString("A_BILL_KO_ID_UPDATE"));
                    rowNew.setMoktkiKbn(rsw.getIntNull("A_MOKTKI_KBN_UPDATE"));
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
 * $Log: EsBillTreeSelectUpdDeleteBilDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
