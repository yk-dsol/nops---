package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.datareflect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IDeleteDataAccessObject;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 監視の監視装置状態管理テーブルの削除クラスです。</p>
 * <p>[詳 細] E_SOTI_POS_MNGテーブル削除クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/03/09 CWK2-0174 対応。
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坪井 誠
 */
public final class ESotiPosMngDeleteReDAO extends AbstractSchemaDAO implements IDeleteDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ESotiPosMngDeleteReDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視装置状態管理テーブル削除機能";

    /**
     * ヒント句です。
     */
    private static final String HINT =
        // CWK2-0174 SI3修正 開始
        DBUtil.createDelHint("INDEX(E_SOTI_POS_MNG E_SOTI_POS_MNG_P)", "ESotiPosMngDeleteReDAO");
        // CWK2-0174 SI3修正 終了

    /**
     * 削除用の SQL 文です。
     */
    private String deleteSQL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param userId ユーザID
     */
    public ESotiPosMngDeleteReDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("DELETE ");
        bf.append(HINT + " ");
        bf.append   (concatKanshiSchemaNm("E_SOTI_POS_MNG "));
        bf.append("WHERE ");
        bf.append   ("A_SOTI_ID IN ( ");
        bf.append       ("SELECT ");
        // CWK2-0174 SI3修正 開始
        bf.append           ("/*+ INDEX(E_SOTI_POS_MNG E_SOTI_POS_MNG_P) */ ");
        // CWK2-0174 SI3修正 終了
        bf.append           ("A_SOTI_ID ");
        bf.append       ("FROM ");
        bf.append           (concatKanshiSchemaNm("E_SOTI_POS_MNG "));
        bf.append       ("MINUS ");
        bf.append       ("SELECT ");
        // CWK2-0174 SI3修正 開始
        bf.append           ("/*+ INDEX(E_SOTI E_SOTI_N13) */ ");
        // CWK2-0174 SI3修正 終了
        bf.append           ("A_SOTI_ID ");
        bf.append       ("FROM ");
        bf.append           (concatKanshiSchemaNm("E_SOTI "));
        bf.append       ("WHERE ");
        bf.append           ("A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ) ");
        deleteSQL = bf.toString();
    }

    /**
     * <p>[概 要] 削除処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 登録件数
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int delete(DBConnection conn, IBusinessObject bo)
            throws SQLException {
        PreparedStatement pstmt = null;
        int count = 0;

        try {
            pstmt = conn.prepareStatement(deleteSQL);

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
 * $Log: ESotiPosMngDeleteReDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
