package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.datareflect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IDeleteDataAccessObject;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 監視のＳＮＭＰ装置運転状態テーブルを削除するクラスです。</p>
 * <p>[詳 細] E_SNMP_OPEテーブル削除クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/02/21 CWK2-0089 SI3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 * @author 2006/02/21 前田 淳子 CWK2-0089 SI3 JTEST改善対応
 */
public final class ESnmpOpeDeleteSnmpDAO extends AbstractSchemaDAO implements IDeleteDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ESnmpOpeDeleteSnmpDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視ＳＮＭＰ装置運転状態テーブル削除機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createDelHint("", "ESnmpOpeDeleteSnmpDAO");

    /**
     * 削除用の SQL 文です。
     */
// CWK2-0089 SI3 削除行
//    private static  String deleteSql;
// CWK2-0089 SI3 追加行
    private String deleteSql;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param userId ユーザID
     */
    public ESnmpOpeDeleteSnmpDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("DELETE ");
        bf.append(HINT + " ");
        bf.append   (concatKanshiSchemaNm("E_SNMP_OPE A "));
        bf.append("WHERE ");
        bf.append   ("A.A_BILL_ID IN ( ");
        bf.append       ("SELECT ");
        bf.append           ("A_BILL_ID ");
        bf.append       ("FROM ");
        bf.append           (concatWkSchemaNm("ES_SNMP_OPE "));
        bf.append       ("WHERE ");
        bf.append           ("A_DATA_SAKUSEI_ID = ? ");      // データ作成要求管理ＩＤ
        bf.append           ("AND ");
        bf.append           ("A_DATA_SA_FLG = 7 ) ");        // データ作成フラグ
        bf.append   ("AND ");
        bf.append   ("A.A_SOTI_ID IN ( ");
        bf.append       ("SELECT ");
        bf.append           ("A_SOTI_ID ");
        bf.append       ("FROM ");
        bf.append           (concatWkSchemaNm("ES_SNMP_OPE "));
        bf.append       ("WHERE ");
        bf.append           ("A_DATA_SAKUSEI_ID = ? ");      // データ作成要求管理ＩＤ
        bf.append           ("AND ");
        bf.append           ("A_DATA_SA_FLG = 7 ) ");        // データ作成フラグ
        bf.append   ("AND ");
        bf.append   ("A.A_OID IN ( ");
        bf.append       ("SELECT ");
        bf.append           ("A_OID ");
        bf.append       ("FROM ");
        bf.append           (concatWkSchemaNm("ES_SNMP_OPE "));
        bf.append       ("WHERE ");
        bf.append           ("A_DATA_SAKUSEI_ID = ? ");      // データ作成要求管理ＩＤ
        bf.append           ("AND ");
        bf.append           ("A_DATA_SA_FLG = 7 ) ");        // データ作成フラグ
        bf.append   ("AND ");
        bf.append   ("A.A_DATA_TIMESTANP IN ( ");
        bf.append       ("SELECT ");
        bf.append           ("A_DATA_TIMESTANP ");
        bf.append       ("FROM ");
        bf.append           (concatWkSchemaNm("ES_SNMP_OPE "));
        bf.append       ("WHERE ");
        bf.append           ("A_DATA_SAKUSEI_ID = ? ");      // データ作成要求管理ＩＤ
        bf.append           ("AND ");
        bf.append           ("A_DATA_SA_FLG = 7 ) ");        // データ作成フラグ
        deleteSql = bf.toString();
    }

    /**
     * <p>[概 要] 削除処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 削除件数
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int delete(DBConnection conn, IBusinessObject bo)
            throws SQLException {
        PreparedStatement pstmt = null;
        int count = 0;

        DataSakuseiBO reqBo = (DataSakuseiBO)bo;

        try {
            pstmt = conn.prepareStatement(deleteSql);
            pstmt.setLong(1, reqBo.getDataSakuseiId()); // データ作成要求管理ＩＤ
            pstmt.setLong(2, reqBo.getDataSakuseiId()); // データ作成要求管理ＩＤ
            pstmt.setLong(3, reqBo.getDataSakuseiId()); // データ作成要求管理ＩＤ
            pstmt.setLong(4, reqBo.getDataSakuseiId()); // データ作成要求管理ＩＤ

            // 処理実行
            count = pstmt.executeUpdate();
        } finally {
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
        }
        return count;
    }

}

/*
 * $Log: ESnmpOpeDeleteSnmpDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
