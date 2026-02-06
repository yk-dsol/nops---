package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.datareflect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IDeleteDataAccessObject;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSaFlgConstants;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 計測を削除するクラスです。</p>
 * <p>[詳 細] テーブル削除クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6, Raspberry1.3.7</p>
 * <p>[履 歴] 2006/02/21 CWK2-0089 SI3 対応。
 *                  2006/04/14 CWK2-0139 SI4 対応。
 *                  2006/07/24 CWK2-0272 PT2 対応
 *                  2012/09/25 CWII-1600 SIバグ修正</p>
 * <p>Copyright(c) 2005, 2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 * @author 2006/02/21 前田 淳子 CWK2-0089 SI3 JTEST改善対応
 * @author 2006/04/14 鈴木 加奈 CWK2-0139 SI4 故障対応
 * @author 2006/07/24 鈴木 加奈 CWK2-0272 PT2 故障対応
 * @author 2012/09/25 尹 喜眞 CWII-1600 SIバグ修正
 */
public final class EKeiSokuDeleteReDAO extends AbstractSchemaDAO implements IDeleteDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EKeiSokuDeleteReDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "計測削除機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createDelHint("", "EKeiSokuDeleteReDAO");

    /**
     * 削除用の SQL 文(UNION上）です。
     */
// CWK2-0089 SI3 削除行
//    private static String deleteSql;
// CWK2-0089 SI3 追加行
    // CWII-1600 SI 変更開始
    // private String deleteSql;
    private String deleteSql1;
    /**
     * 削除用の SQL 文(UNION下）です。
     */
    private String deleteSql2;
    // CWII-1600 SI 変更終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param userId ユーザID
     */
    // CWII-1600 SI 変更開始
     public EKeiSokuDeleteReDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

    //    StringBuffer bf = new StringBuffer();
    //    bf.append("DELETE ");
    //    bf.append(HINT + " ");
    //    bf.append   (concatKanshiSchemaNm("E_KEISOKU KEISOKU "));
    //    bf.append("WHERE ");
    //    bf.append   ("A_KEISOKU_ID IN ( ");
    //    bf.append       ("SELECT ");
    //    bf.append           ("A_KEISOKU_ID ");                                          // 計測ＩＤ
    //    bf.append       ("FROM ");
    //    bf.append           (concatWkSchemaNm("ES_KEISOKU "));
    //    bf.append       ("WHERE ");
    //    bf.append           ("A_DATA_SAKUSEI_ID = ? AND ");                             // データ作成要求管理ＩＤ
        // CWK2-0139 SI4 修正開始
//        bf.append           ("A_DATA_SA_FLG = " + DataSaFlgConstants.DELETE + " ) ");   // データ作成フラグ
    //    bf.append           ("A_DATA_SA_FLG = " + DataSaFlgConstants.DELETE + " AND ");
        // CWK2-0272 PT2 修正行
//        bf.append           ("KEISOKU.A_XFER_ID = ? ");
    //    bf.append           ("A_XFER_ID = KEISOKU.A_XFER_ID ");
    //    bf.append       ("UNION ");
    //    bf.append       ("SELECT ");
    //    bf.append           ("A_KEISOKU_ID ");
    //    bf.append       ("FROM ");
    //    bf.append           (concatWkSchemaNm("ES_KEISOKU "));
    //    bf.append       ("WHERE ");
    //    bf.append           ("A_DATA_SAKUSEI_ID = ? AND ");
    //    bf.append           ("A_DATA_SA_FLG = " + DataSaFlgConstants.BEFORE_UPDATE + " ) ");
        // CWK2-0139 SI4 修正終了
    //    deleteSql = bf.toString();

        // UNION(上）
        StringBuffer bf1 = new StringBuffer();
        bf1.append("DELETE ");
        bf1.append(HINT + " ");
        bf1.append   (concatKanshiSchemaNm("E_KEISOKU KEISOKU "));
        bf1.append("WHERE ");
        bf1.append   ("A_KEISOKU_ID IN ( ");
        bf1.append       ("SELECT ");
        bf1.append           ("A_KEISOKU_ID ");
        bf1.append       ("FROM ");
        bf1.append           (concatWkSchemaNm("ES_KEISOKU "));
        bf1.append       ("WHERE ");
        bf1.append           ("A_DATA_SAKUSEI_ID = ? AND ");
        bf1.append           ("A_DATA_SA_FLG = " + DataSaFlgConstants.DELETE  + " AND ");
        bf1.append           ("A_XFER_ID = KEISOKU.A_XFER_ID) ");
        deleteSql1 = bf1.toString();

        // UNION(下）
        StringBuffer bf2 = new StringBuffer();
        bf2.append("DELETE ");
        bf2.append(HINT + " ");
        bf2.append   (concatKanshiSchemaNm("E_KEISOKU KEISOKU "));
        bf2.append("WHERE ");
        bf2.append   ("A_KEISOKU_ID IN ( ");
        bf2.append       ("SELECT ");
        bf2.append           ("A_KEISOKU_ID ");                                          // 計測ＩＤ
        bf2.append       ("FROM ");
        bf2.append           (concatWkSchemaNm("ES_KEISOKU "));
        bf2.append       ("WHERE ");
        bf2.append           ("A_DATA_SAKUSEI_ID = ? AND ");                             // データ作成要求管理ＩＤ
        bf2.append           ("A_DATA_SA_FLG = " + DataSaFlgConstants.BEFORE_UPDATE + " ) ");
        deleteSql2 = bf2.toString();

    }
    // CWII-1600 SI 変更終了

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
        // CWII-1600 SI 変更開始
        // PreparedStatement pstmt = null;
        PreparedStatement pstmt1 = null;
        PreparedStatement pstmt2 = null;
        // CWII-1600 SI 変更終了
        int count = 0;
        // CWK2-0139 SI4 追加行
        // CWII-1600 SI 変更行
        // int index = 0;
        int index = 1;

        DataSakuseiBO reqBo = (DataSakuseiBO)bo;

        // CWII-1600 SI 変更開始
        //try {
        //    pstmt = conn.prepareStatement(deleteSql);

          // CWK2-0139 SI4 修正開始
//          pstmt.setLong(1, reqBo.getDataSakuseiId());     // データ作成要求管理ＩＤ
        //  pstmt.setLong(++index, reqBo.getDataSakuseiId());     // データ作成要求管理ＩＤ
          // CWK2-0272 PT2 削除行
//          pstmt.setString(++index, reqBo.getDataSatblId());     // データ作成対象ＩＤ
        //  pstmt.setLong(++index, reqBo.getDataSakuseiId());     // データ作成要求管理ＩＤ
          // CWK2-0139 SI4 修正終了

            // 処理実行
        //    count = pstmt.executeUpdate();
        //} finally {
        //    if (pstmt != null) {
        //        try {
        //            pstmt.close();
        //        } catch (SQLException e) {
        //            writeWarningLog(e);
        //        }
        //    }
        //}
        //return count;
        //}

        try {
            // deleteSql1の場合
            pstmt1 = conn.prepareStatement(deleteSql1);
            pstmt1.setLong(index, reqBo.getDataSakuseiId());     // データ作成要求管理ＩＤ
            count = pstmt1.executeUpdate();

            // deleteSql2の場合
            pstmt2 = conn.prepareStatement(deleteSql2);
            pstmt2.setLong(index, reqBo.getDataSakuseiId());     // データ作成要求管理ＩＤ
            count += pstmt2.executeUpdate();

        } finally {
            // deleteSql1の場合
            if (pstmt1 != null) {
                try {
                    pstmt1.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
             // deleteSql2の場合
            if (pstmt2 != null) {
                try {
                     pstmt2.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
        }
            return count;
        }
        //CWII-1600 SI 変更終了
    }
/*
 * $Log: EKeiSokuDeleteReDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
