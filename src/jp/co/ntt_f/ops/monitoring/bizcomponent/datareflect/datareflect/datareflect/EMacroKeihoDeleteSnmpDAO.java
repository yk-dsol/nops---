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
 * <p>[概 要] 監視のマクロ警報テーブルを削除するクラスです。</p>
 * <p>[詳 細] E_MACRO_KEIHOテーブル削除クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/02/21 CWK2-0089 SI3 対応。
 *            2006/08/09 CWK2-0046 MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 * @author 2006/02/21 前田 淳子 CWK2-0089 SI3 JTEST改善対応
 * @author 2006/08/09 鈴木 加奈 CWK2-0046 MA 故障対応
 */
public final class EMacroKeihoDeleteSnmpDAO extends AbstractSchemaDAO implements IDeleteDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EMacroKeihoDeleteSnmpDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視マクロ警報テーブル削除機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createDelHint("", "EMacroKeihoDeleteSnmpDAO");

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
    public EMacroKeihoDeleteSnmpDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("DELETE ");
        bf.append(HINT).append(" ");
        // CWK2-0046 MA 修正行
        //bf.append   (concatKanshiSchemaNm("E_MACRO_KEIHO "));
        bf.append   (concatKanshiSchemaNm("E_MACRO_KEIHO MACRO "));
        bf.append("WHERE ");
        bf.append   ("A_MACRO_KEIHO_ID IN ( ");
        bf.append       ("SELECT ");
        bf.append           ("A_MACRO_KEIHO_ID ");                 // マクロ警報ＩＤ
        bf.append       ("FROM ");
        bf.append           (concatWkSchemaNm("ES_MACRO_KEIHO ")); // マクロ警報
        bf.append       ("WHERE ");
        bf.append           ("A_DATA_SAKUSEI_ID = ? ");            // データ作成要求管理ＩＤ
        bf.append           ("AND ");
        bf.append           ("A_DATA_SA_FLG = ").append(DataSaFlgConstants.DELETE); // データ作成フラグ
        // CWK2-0046 MA 追加開始
        bf.append           (" AND ");
        bf.append           ("A_SOTI_ID = MACRO.A_SOTI_ID ");
        // CWK2-0046 MA 追加終了
        bf.append   (" )");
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
 * $Log: EMacroKeihoDeleteSnmpDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
