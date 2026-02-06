package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.termmanageupdate;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IChangeableStmtCachePolicy;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
//III-V1-5-1 削除行
//import jp.co.ntt_f.ops.common.util.db.AbstractDeleteDAO;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.common.util.db.AbstractWKDeleteDAO;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.CustTerminalBO;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.common.constants.DataCreateConstants;

/**
 * <p>[概 要] 処理対象の端末管理ＩＤ、ユーザ区分コード、サービスセンタＣＤを条件として、
 *            警報配信先Ｅｎから対象ビルの監視区域情報を削除する。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2012/03/19 II-V1-5(mantis530,1099) 新規<br>
 *            2017/06/14 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2012,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.4 $</p>
 * @author 2012/03/19 京谷 和浩 初版
 * @author 2017/06/14 陳 ろ III-V1-5-1 変更
 * @see AbstractWKDeleteDAO
 */
// III-V1-5-1 変更行
//public final class DeleteDataRefHaisinsakiCustTermDAO extends AbstractDeleteDAO {
public final class DeleteDataRefHaisinsakiCustTermDAO extends AbstractWKDeleteDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DeleteDataRefHaisinsakiCustTermDAO.java,v 1.4 2017/06/23 05:38:47 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報配信先削除処理（お客様端末）";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
     private static final String SUB_RELEASE_ERROR = "LZ00110";

    /**
     * ログに出力するユーザIDです。
     */
     private String subUserId;

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "DeleteDataRefHaisinsakiCustTermDAO";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createDelHint("INDEX(HAISINSAKI E_HAISINSAKI_N1)",
                                           CLASS_NAME);

    /**
     * ヒント句です。
     */
    private static final String HINT2 = DBUtil.createDelHint("INDEX(TEMP TEMP_E_OK_KOAREA_TERM_LIST_P)",
                                           CLASS_NAME);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
     public DeleteDataRefHaisinsakiCustTermDAO(String newUserId) {
         super(FUNCTION_NAME, newUserId);
         subUserId = newUserId;
     }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/14 III-V1-5-1 変更。</p>
     * @param ibo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject ibo) {

        CustTerminalBO param = (CustTerminalBO)ibo;

        StringBuffer sb = new StringBuffer();

        sb.append("DELETE");
        sb.append("  " + HINT);
        sb.append("  FROM");
        sb.append("    E_HAISINSAKI " + param.getDbLinkNm() + " HAISINSAKI");
        sb.append("  WHERE");
        sb.append("    HAISINSAKI.A_USERKBN_CD = 21");
        sb.append("    AND HAISINSAKI.A_SC_CD = ?");  // サービスセンタCD
        sb.append("    AND");
        sb.append("    EXISTS (");
        sb.append("        SELECT");
        sb.append("            " + HINT2);
        sb.append("            'x'");
        sb.append("          FROM");
        // III-V1-5-1 変更行
        //sb.append("            " + DataCreateConstants.WK_SCHEMA_NM
                               //+ ".TEMP_E_OK_KOAREA_TERM_LIST TEMP");
        sb.append("            " + wkSchemaNm + ".TEMP_E_OK_KOAREA_TERM_LIST TEMP");
        sb.append("          WHERE");
        sb.append("            HAISINSAKI.A_TERM_ID = TEMP.A_TERM_ID");
        sb.append("    )");

        return sb.toString();
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param ibo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps,
            IBusinessObject ibo) throws SQLException {

        CustTerminalBO param = (CustTerminalBO)ibo;

        int index = 1;
        ps.setInt(index++, param.getScCd());              //サービスセンタCD

        return ps;
    }
    /**
     * <p>[概 要] 削除処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/14 III-V1-5-1 変更。</p>
     * @param conn コネクション
     * @param ibo   ビジネスオブジェクト
     * @return 登録件数
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public int delete(DBConnection conn, IBusinessObject ibo) throws SQLException {
        PreparedStatement ps = null;
        int count = 0;

        // III-V1-5-1 追加行
        // WK差分スキーマ名を取得する
        getWKSchemaName(conn);

        String sql = createSql(ibo);

        try {
            ps = conn.prepareStatement(sql);

            setParameter(ps, ibo);

            count = ps.executeUpdate();

        } finally {
            if (ps != null) {
                if (isDBLinkTable(ibo) && (ps instanceof IChangeableStmtCachePolicy)) {
                    ((IChangeableStmtCachePolicy)ps).disableStatementCaching();
                }
                try {
                    ps.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
        }
        return count;
    }

    /**
     * <p>[概 要] 処理対象のテーブルがデータベースリンクによって参照される
     *            テーブルかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  ibo パラメータ
     * @return 処理対象のテーブルがデータベースリンクによって参照される
     *          テーブルであれば true、そうでなければ false
     */
    private static boolean isDBLinkTable(IBusinessObject ibo) {

        boolean isDBLinkTableflg = false;

        CustTerminalBO param = (CustTerminalBO)ibo;
        String dbLinkNm = param.getDbLinkNm();

        if ((dbLinkNm != null) && (dbLinkNm.length() > 0)) {

            isDBLinkTableflg = dbLinkNm.startsWith("@");
        }

        return isDBLinkTableflg;
    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e 警告ログの出力原因となった例外
     */
    private void writeWarningLog(Exception e) {
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(subUserId);
        logHelper.setMessageId(SUB_RELEASE_ERROR);
        logHelper.setException(e);
        logHelper.writeLog();
    }

}

/*
 * $Log: DeleteDataRefHaisinsakiCustTermDAO.java,v $
 * Revision 1.4  2017/06/23 05:38:47  chin
 * III-V1-5-1 変更 コーディング完了(DBLink復元)
 *
 */