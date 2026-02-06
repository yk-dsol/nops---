package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.termmanageupdate;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IChangeableStmtCachePolicy;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.common.util.db.AbstractDeleteDAO;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.common.util.db.AbstractWKDeleteDAO;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.CustTerminalBO;
// III-V1-5-1 削除行
//// II-V1-5(mantis530,1099) 追加行
//import jp.co.ntt_f.ops.common.constants.DataCreateConstants;

/**
 * <p>[概 要] データ反映にて、お客様用個別区域からデータを削除します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 自センタアクセス時と対向センタアクセス時で文キャッシュの有効／無効の切り替えを行うため、
 *            deleteメソッドをＤＡＯ内に実装します。
 *            自センタアクセス時には文キャッシュを有効とし、
 *            対向センタアクセス時には文キャッシュを無効とします。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2009/10/05 故障管理ID:0000634 新規<br>
 *            2012/03/21 II-V1-5(mantis530,1099) 変更<br>
 *            2017/06/14 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2009,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.4 $</p>
 * @author 2009/10/05 阿部 雄太 初版
 * @author 2012/03/21 京谷 和浩 II-V1-5(mantis530,1099) 変更
 * @author 2017/06/14 陳 ろ III-V1-5-1 変更
 * @see AbstractWKDeleteDAO
 */
// III-V1-5-1 変更行
//public final class DeleteOkKoareaDataDAO extends AbstractDeleteDAO {
public final class DeleteOkKoareaDataDAO extends AbstractWKDeleteDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DeleteOkKoareaDataDAO.java,v 1.4 2017/06/23 05:40:53 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "お客様用個別区域データ削除処理(データ反映)";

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
    private static final String CLASS_NAME = "DeleteOkKoareaDataDAO";

    /**
     * ヒント句です。
     */
    // II-V1-5(mantis530,1099) 変更開始
    //private static final String HINT = DBUtil.createDelHint("INDEX(KOAREA E_OK_KOAREA_N1)",
    //                                                            CLASS_NAME);
    private static final String HINT = DBUtil.createDelHint("INDEX(KOAREA E_OK_KOAREA_N2)",
                                                                CLASS_NAME);
    // II-V1-5(mantis530,1099) 変更終了

    /**
     * ヒント句です。(SELECT文後のINDEX)
     */
    private static final String HINT_TEMP =
        // II-V1-5(mantis530,1099) 変更開始
        //DBUtil.createDelHint("INDEX(BILL E_KIKIBILL_N6) "
        //                     + "USE_NL(BILL KOAREA) "
        //                     , CLASS_NAME);
        DBUtil.createDelHint("INDEX(TEMP TEMP_E_OK_KOAREA_TERM_LIST_P)", CLASS_NAME);
        // II-V1-5(mantis530,1099) 変更終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
     public DeleteOkKoareaDataDAO(String newUserId) {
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

        // II-V1-5(mantis530,1099) 変更開始
        sb.append("DELETE");
        sb.append("  " + HINT);
        sb.append("  FROM");
        sb.append("    E_OK_KOAREA " + param.getDbLinkNm() + " KOAREA");
        sb.append("  WHERE");
        //sb.append("     KOAREA.A_TERM_ID = ? ");
        //sb.append("     AND  KOAREA.A_SC_CD =  ? ");
        //sb.append("     AND EXISTS ");
        //sb.append("     (SELECT " + HINT2);
        //sb.append("          'x' ");
        //sb.append("      FROM ");
        //sb.append("          E_KIKIBILL BILL ");
        //sb.append("      WHERE ");
        //sb.append("          BILL.A_SC_CD =  ? ");
        //sb.append("          AND BILL.A_BILL_ID = KOAREA.A_BILL_ID");
        //sb.append("      )");
        sb.append("    KOAREA.A_SC_CD = ?");
        sb.append("    AND EXISTS (");
        sb.append("        SELECT");
        sb.append("            " + HINT_TEMP);
        sb.append("            'x'");
        sb.append("          FROM");
        //III-V1-5-1 変更行
        //sb.append("            " + DataCreateConstants.WK_SCHEMA_NM
                               //+ ".TEMP_E_OK_KOAREA_TERM_LIST TEMP");
        sb.append("            " + wkSchemaNm + ".TEMP_E_OK_KOAREA_TERM_LIST TEMP");
        sb.append("          WHERE");
        sb.append("            KOAREA.A_TERM_ID = TEMP.A_TERM_ID");
        sb.append("    )");
        // II-V1-5(mantis530,1099) 変更終了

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

        // II-V1-5(mantis530,1099) 削除開始
        //ps.setString(index++, param.getTermId());         //端末ID
        //ps.setInt(index++, param.getScCd());              //サービスセンタCD
        // II-V1-5(mantis530,1099) 削除終了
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
 * $Log: DeleteOkKoareaDataDAO.java,v $
 * Revision 1.4  2017/06/23 05:40:53  chin
 * III-V1-5-1 変更 コーディング完了(DBLink復元)
 *
 */