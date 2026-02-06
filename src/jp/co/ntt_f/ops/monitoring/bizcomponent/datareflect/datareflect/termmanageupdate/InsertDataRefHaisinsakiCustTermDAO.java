package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.termmanageupdate;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IChangeableStmtCachePolicy;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.CustTerminalBO;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
// III-V1-5-1 変更行
//import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.ntt_f.ops.common.util.db.AbstractWKInsertDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
// III-V1-5-1 削除行
//// II-V1-5(mantis530,1099) 追加行
//import jp.co.ntt_f.ops.common.constants.DataCreateConstants;

/**
 * <p>[概 要] データ反映にて、お客様端末の警報配信先を登録する処理を行います。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2009/10/05 故障管理ID:0000634 新規<br>
 *            2012/03/21 II-V1-5(mantis530,1099) 変更<br>
 *            2017/06/14 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2009,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.5 $</p>
 * @author 2009/10/05 山田 直樹 初版
 * @author 2012/03/21 京谷 和浩 II-V1-5(mantis530,1099) 変更
 * @author 2017/06/14 陳 ろ III-V1-5-1 変更
 * @see AbstractWKInsertDAO
 */
//public final class InsertDataRefHaisinsakiCustTermDAO extends AbstractInsertDAO {
public final class InsertDataRefHaisinsakiCustTermDAO extends AbstractWKInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InsertDataRefHaisinsakiCustTermDAO.java,v 1.5 2017/06/23 06:02:28 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "INSERT_DATAREF_HAISINSAKI_CUST_TERM_DAO";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ログに出力するユーザIDです。
     */
    private String subUserId;

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "InsertDataRefHaisinsakiCustTermDAO";

    /**
     * ヒント句です。
     */
    private static final String HINT =
        DBUtil.createInsHint("", CLASS_NAME);

    // II-V1-5(mantis530,1099) 追加開始
    /**
     * ヒント句です。
     */
    private static final String HINT1 =
        DBUtil.createInsHint("LEADING(TEMP) USE_NL(SC) INDEX(TEMP TEMP_E_OK_KOAREA_TERM_LIST_P)"
                             + " INDEX(SC E_SC_N1)", CLASS_NAME);
    // II-V1-5(mantis530,1099) 追加終了

    /**
     * ヒント句です。
     */
    private static final String HINT2 =
        DBUtil.createInsHint("LEADING(BILL) INDEX(BILL E_KIKIBILL_N6) "
                + "INDEX(KO E_OK_KOAREA_N1) USE_NL(KO)", CLASS_NAME);

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(InsertDataRefHaisinsakiCustTermDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
    public InsertDataRefHaisinsakiCustTermDAO(String newFunctionName, String newUserId) {
        super(newFunctionName, newUserId);
        subUserId = newUserId;
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/14 III-V1-5-1 変更。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        CustTerminalBO param = (CustTerminalBO)bo;

        StringBuffer sb = new StringBuffer();

        sb.append("INSERT  ");
        sb.append(HINT);

        sb.append("INTO         ");
        sb.append("E_HAISINSAKI  " + param.getDbLinkNmInsert() + " ");
        // 端末管理ＩＤ、サービスセンタＣＤを条件として、お客様用個別区域情報から警報配信先（お客様用）情報を抽出
        sb.append("SELECT ");
        // II-V1-5(mantis530,1099) 追加開始
        sb.append(HINT1);
        // II-V1-5(mantis530,1099) 追加終了
        sb.append("(A_HAISINSAKI_ID_SEQ.NEXTVAL " + param.getDbLinkNmInsert() + " ) ");
        sb.append(",SC.A_SITEN_CD");
        sb.append(",SC.A_EIGYO_CD");
        sb.append(",? "); //サービスセンタCD
        // II-V1-5(mantis530,1099) 変更開始
        //sb.append(",? "); //端末管理ID
        sb.append(",TEMP.A_TERM_ID "); //端末管理ID
        // II-V1-5(mantis530,1099) 変更開始
        sb.append(",? "); //ユーザ区分CD
        sb.append(",SYSDATE ");
        sb.append(",? "); //レコード更新者
        sb.append("FROM ");
        sb.append("   E_SC SC ");
        // II-V1-5(mantis530,1099) 追加開始
        // III-V1-5-1 変更行
        //sb.append("   ," + DataCreateConstants.WK_SCHEMA_NM
                      //+ ".TEMP_E_OK_KOAREA_TERM_LIST TEMP ");
        sb.append("   ," + wkSchemaNm + ".TEMP_E_OK_KOAREA_TERM_LIST TEMP ");
        // II-V1-5(mantis530,1099) 追加終了
        sb.append("WHERE ");
        sb.append("   SC.A_SC_CD = ? ");
        sb.append("   AND SC.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("   AND EXISTS ( ");
        sb.append("     SELECT ");
        sb.append(HINT2);
        sb.append("       'x' ");
        sb.append("     FROM ");
        sb.append("       E_OK_KOAREA KO , ");
        sb.append("       E_KIKIBILL BILL ");
        sb.append("     WHERE ");
        // II-V1-5(mantis530,1099) 変更開始
        //sb.append("       KO.A_TERM_ID = ? ");
        sb.append("KO.A_TERM_ID = TEMP.A_TERM_ID ");
        // II-V1-5(mantis530,1099) 変更終了
        sb.append("       AND BILL.A_SC_CD = ? ");
        sb.append("       AND BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("       AND BILL.A_BILL_ID = KO.A_BILL_ID ");
        sb.append("   ) ");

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

        CustTerminalBO bo = (CustTerminalBO)ibo;

        int index = 1;

        ps.setInt(index++, bo.getScCd());           //サービスセンタCD
        // II-V1-5(mantis530,1099) 削除開始
        //ps.setString(index++, bo.getTermId());      //端末管理ID
        // II-V1-5(mantis530,1099) 削除終了
        ps.setInt(index++, bo.getUserKbnCd());         //ユーザ区分CD
        ps.setString(index++, bo.getRecUpdateId()); //レコード更新者
        ps.setInt(index++, bo.getScCd());           //サービスセンタCD
        // II-V1-5(mantis530,1099) 削除開始
        //ps.setString(index++, bo.getTermId());      //端末管理ID
        // II-V1-5(mantis530,1099) 削除終了
        ps.setInt(index++, bo.getScCd());           //サービスセンタCD

        return ps;
    }
    /**
     * <p>[概 要] 登録処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/14 III-V1-5-1 変更。</p>
     * @param conn コネクション
     * @param bo   ビジネスオブジェクト
     * @return 登録件数
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
     public int insert(DBConnection conn, IBusinessObject bo) throws SQLException {

         PreparedStatement ps = null;
         int count = 0;

         // III-V1-5-1 追加行
         // WK差分スキーマ名を取得する
         getWKSchemaName(conn);

         String sql = createSql(bo);

         try {
            ps = conn.prepareStatement(sql);

            setParameter(ps, bo);

            count = ps.executeUpdate();

         } finally {
             if (ps != null) {
                 if (isDBLinkTable(bo) && (ps instanceof IChangeableStmtCachePolicy)) {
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
     * @param  bo パラメータ
     * @return 処理対象のテーブルがデータベースリンクによって参照される
     *          テーブルであれば true、そうでなければ false
     */
     private static boolean isDBLinkTable(IBusinessObject bo) {

        boolean isDBLinkTableflg = false;

        CustTerminalBO param = (CustTerminalBO)bo;
        String getDbLinkNmInsert = param.getDbLinkNmInsert();

        if ((getDbLinkNmInsert != null) && (getDbLinkNmInsert.length() > 0)) {

            isDBLinkTableflg = getDbLinkNmInsert.startsWith("@");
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
        logHelper.setMessageId(RELEASE_ERROR);
        logHelper.setException(e);
        logHelper.writeLog();
    }
}

/*
 * $Log: InsertDataRefHaisinsakiCustTermDAO.java,v $
 * Revision 1.5  2017/06/23 06:02:28  chin
 * III-V1-5-1 変更 コーディング完了(DBLink復元)
 *
 */