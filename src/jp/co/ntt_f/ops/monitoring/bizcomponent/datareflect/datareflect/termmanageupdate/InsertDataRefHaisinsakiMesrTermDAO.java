package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.termmanageupdate;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IChangeableStmtCachePolicy;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
// III-V1-5-1 変更行
//import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.ntt_f.ops.common.util.db.AbstractWKInsertDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.MesrTerminalBO;
// II-V1-5(mantis530,1099) 削除行
//import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
// III-V1-5-1 削除行
//// II-V1-5(mantis530,1099) 追加行
//import jp.co.ntt_f.ops.common.constants.DataCreateConstants;

/**
 * <p>[概 要] データ反映にて、災対・情報表示・お客様監視端末の警報配信先を登録する処理を行います。</p>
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
 *            2012/09/03 CWII-1560 SIバグ修正<br>
 *            2017/06/14 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2009,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.6 $</p>
 * @author 2009/10/05 阿部 雄太 初版
 * @author 2012/03/21 京谷 和浩 II-V1-5(mantis530,1099) 変更
 * @author 2012/09/03 山田 直樹 CWII-1560 SIバグ修正
 * @author 2017/06/14 陳 ろ III-V1-5-1 変更
 * @see AbstractWKInsertDAO
 */
// III-V1-5-1 変更行
//public final class InsertDataRefHaisinsakiMesrTermDAO extends AbstractInsertDAO {
public final class InsertDataRefHaisinsakiMesrTermDAO extends AbstractWKInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InsertDataRefHaisinsakiMesrTermDAO.java,v 1.6 2017/06/23 06:09:41 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "INSERT_DATAREF_HAISINSAKI_DAO";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。(サブクラス用)
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ログに出力するユーザIDです。(サブクラス用)
     */
    private String subUserId;

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "InsertDataRefHaisinsakiMesrTermDAO";

    /**
     * ヒント句です。(INSERT句直後)
     */
    private static final String HINT1
        // II-V1-5(mantis530,1099) 変更開始
        //= DBUtil.createInsHint(" INDEX(SC E_SC_N1)"
        //                      , CLASS_NAME);
        = DBUtil.createInsHint("" , CLASS_NAME);
        // II-V1-5(mantis530,1099) 変更終了

    /**
     * ヒント句です。(INSERT句の後のSELECT部分)
     */
   private static final String HINT2
        // II-V1-5(mantis530,1099) 変更開始
        //= DBUtil.createInsHint(" INDEX(BILL E_KIKIBILL_N6)"
        //                     + " INDEX(KO E_TS_KOAREA_U2)"
        //                     + " USE_NL(KO BILL) "
        //                     , CLASS_NAME);
        = DBUtil.createInsHint("LEADING(TEMP) USE_NL(SC) INDEX(TEMP TEMP_E_TS_KOAREA_TERM_LIST_P)"
                               + " INDEX(SC E_SC_N1)", CLASS_NAME);
        // II-V1-5(mantis530,1099) 変更終了

    // II-V1-5(mantis530,1099) 追加開始
    /**
     * ヒント句です。(WHERE句の後のSELECT部分)
     */
   private static final String HINT3
        = DBUtil.createInsHint("LEADING(BILL) USE_NL(KO) INDEX(KO E_TS_KOAREA_U2)"
                               + " INDEX(BILL E_KIKIBILL_N6)", CLASS_NAME);
    // II-V1-5(mantis530,1099) 追加終了

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(InsertDataRefHaisinsakiMesrTermDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
     public InsertDataRefHaisinsakiMesrTermDAO(String newFunctionName, String newUserId) {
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

        MesrTerminalBO param = (MesrTerminalBO)bo;
        StringBuffer sb = new StringBuffer();

        // II-V1-5(mantis530,1099) 変更開始
        //sb.append("INSERT  " + HINT1);
        //sb.append("INTO E_HAISINSAKI ");
        //sb.append(param.getDbLinkNmInsert() + " ");
        //sb.append("SELECT  (A_HAISINSAKI_ID_SEQ.NEXTVAL  " + param.getDbLinkNmInsert() + " )");
        //sb.append("       ,SC.A_SITEN_CD                  ");
        //sb.append("       ,SC.A_EIGYO_CD                  ");
        //sb.append("       ,?                              ");  //サービスセンタCD(A_SC_CD)
        //sb.append("       ,?                              ");  //端末管理ID(A_TERM_ID)
        //sb.append("       ,?                              ");  //ユーザ区分CD(A_USERKBN_CD)
        //sb.append("       ,SYSDATE                        ");  //レコード更新日時(SYSDATE)
        //sb.append("       ,?                              ");  //レコード更新者
        //sb.append("  FROM  E_SC SC                        ");
        //sb.append("  WHERE SC.A_SC_CD = ?                 ");  //サービスセンタCD
        //sb.append("    AND SC.A_GENYOU_FLG = " +   GenyouFlgConstants.FLAG_ON);
        //sb.append("    AND  EXISTS (                      ");
        //sb.append("SELECT " + HINT2);
        //sb.append("'x'");
        //sb.append("FROM");
        //sb.append("   E_TS_KOAREA KO                      ");
        //sb.append("  ,E_KIKIBILL BILL                     ");
        //sb.append("WHERE");
        //sb.append("       KO.A_TERM_ID      = ?           ");  //端末管理ID(A_TERM_ID)
        //sb.append(" AND   KO.A_USERKBN_CD   = ?           ");  //ユーザ区分CD(A_USERKBN_CD)
        //sb.append(" AND   BILL.A_SC_CD      = ?           ");  //サービスセンタCD(A_SC_CD)
        //sb.append(" AND   BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON); //
        //sb.append(" AND   BILL.A_BILL_ID = KO.A_BILL_ID   ");
        //sb.append(")");
        sb.append("INSERT");
        sb.append("  " + HINT1);
        sb.append("  INTO");
        sb.append("    E_HAISINSAKI ");
        sb.append(param.getDbLinkNmInsert());
        // 端末管理ＩＤ、ユーザ区分コード、サービスセンタＣＤを条件として警報配信先（対象設定用）情報を抽出
        sb.append("      SELECT");
        sb.append("          " + HINT2);
        // CWII-1560 SI 修正行
        //sb.append("          (A_HAISINSAKI_ID_SEQ.NEXTVAL)");
        sb.append("          (A_HAISINSAKI_ID_SEQ.NEXTVAL  " + param.getDbLinkNmInsert() + " )");
        sb.append("          ,SC.A_SITEN_CD");
        sb.append("          ,SC.A_EIGYO_CD");
        sb.append("          ,?");  //サービスセンタCD
        sb.append("          ,TEMP.A_TERM_ID");
        sb.append("          ,TEMP.A_USERKBN_CD");
        sb.append("          ,SYSDATE");
        sb.append("          ,?");  //レコード更新者
        sb.append("        FROM");
        sb.append("          E_SC SC");
        // III-V1-5-1 変更行
        //sb.append("          ," + DataCreateConstants.WK_SCHEMA_NM
                             //+ ".TEMP_E_TS_KOAREA_TERM_LIST TEMP");
        sb.append("          ," + wkSchemaNm + ".TEMP_E_TS_KOAREA_TERM_LIST TEMP");
        sb.append("        WHERE");
        sb.append("          SC.A_SC_CD = ?");  //サービスセンタCD
        sb.append("          AND SC.A_GENYOU_FLG = 1");
        sb.append("          AND EXISTS (");
        sb.append("            SELECT");
        sb.append("                " + HINT3);
        sb.append("                'x'");
        sb.append("              FROM");
        sb.append("                E_TS_KOAREA KO");
        sb.append("                ,E_KIKIBILL BILL");
        sb.append("              WHERE");
        sb.append("                KO.A_TERM_ID = TEMP.A_TERM_ID");
        sb.append("                AND KO.A_USERKBN_CD = TEMP.A_USERKBN_CD");
        sb.append("                AND BILL.A_SC_CD = ?");  //サービスセンタCD
        sb.append("                AND BILL.A_GENYOU_FLG = 1");
        sb.append("                AND BILL.A_BILL_ID = KO.A_BILL_ID");
        sb.append("          )");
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

        MesrTerminalBO bo = (MesrTerminalBO)ibo;

        int index = 1;
        // II-V1-5(mantis530,1099) 変更開始
        //ps.setInt(index++, bo.getScCd());            //サービスセンタCD
        //ps.setString(index++, bo.getTermId());       //端末管理ID
        //ps.setInt(index++, bo.getUserKbnCd());       //ユーザ区分CD
        //ps.setString(index++, bo.getRecUpdateId());  //レコード更新者
        //ps.setInt(index++, bo.getScCd());            //サービスセンタCD
        //ps.setString(index++, bo.getTermId());       //端末管理ID
        //ps.setInt(index++, bo.getUserKbnCd());       //ユーザ区分CD
        //ps.setInt(index++, bo.getScCd());            //サービスセンタCD
        ps.setInt(index++, bo.getScCd());            //サービスセンタCD
        ps.setString(index++, bo.getRecUpdateId());  //レコード更新者
        ps.setInt(index++, bo.getScCd());            //サービスセンタCD
        ps.setInt(index++, bo.getScCd());            //サービスセンタCD
        // II-V1-5(mantis530,1099) 変更終了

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

       MesrTerminalBO param = (MesrTerminalBO)bo;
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
 * $Log: InsertDataRefHaisinsakiMesrTermDAO.java,v $
 * Revision 1.6  2017/06/23 06:09:41  chin
 * III-V1-5-1 変更 コーディング完了(DBLink復元)
 *
 */