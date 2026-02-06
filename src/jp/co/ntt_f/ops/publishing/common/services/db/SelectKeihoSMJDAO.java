package jp.co.ntt_f.ops.publishing.common.services.db;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
//CWIII-0561SI 削除行
////CWK2-0136SI3 修正開始
//import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
////CWK2-0136SI3 修正終了
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalBO;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
//CWK2-0055PT3 追加開始
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.GyoukakuFlgConstants;
// CWIII-0561SI 削除行
//import jp.co.ntt_f.ops.common.constants.SetteiCdConstants;
import jp.co.ntt_f.ops.common.constants.SinsetuFlgConstants;
//CWK2-0055PT3 追加終了
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 個別区域内に発生中のＳＭＪ警報が存在するかを検索します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2006/02/27 CWK2-0136SI3 対応。
 *            2006/08/14 CWK2-0055PT3 対応。
 *            2006/12/21 v2_2-20 変更
 *            2007/04/25 CW22-0340 SIバグ修正
 *            2017/12/26 CWIII-0561SI 修正</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 大藪 有理
 * @author 2006/2/27 大藪 有理 CWK2-0136SI3 バグ修正
 * @author 2006/8/14 瀧宮 善正 CWK2-0055PT3 バグ修正
 * @author 2006/12/21 山田 直樹 v2_2-20変更
 * @author 2007/04/25 山田 直樹 CW22-0340 SIバグ修正
 * @author 2017/12/26 田頭 翼 CWIII-0561SI 修正
 * @see AbstractSelectDAO
 */
public final class SelectKeihoSMJDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectKeihoSMJDAO.java,v 1.3 2017/06/19 10:00:41 t.tagashira Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SMJ警報検索処理";

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(SelectKeihoSMJDAO.class);

    //CWK2-0055PT3 追加開始
    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "SelectKeihoSMJDAO");

    //v2_2-20削除開始
    ///**
    // * ヒント句です。
    // */
    //private static final String HINT_ALL =
    //    DBUtil.createSelHint("LEADING(KOAREA) INDEX(KOAREA E_KTERM_KOAREA_N1) INDEX(KEIHO E_KEIHO_N5)"
    //            + " INDEX(SOTI E_SOTI_N2) INDEX(SISN E_SISNKAI_N1) USE_NL(KEIHO SOTI SISN)",
    //            "SelectKeihoSMJDAO");
    //v2_2-20削除終了

    /**
     * ヒント句です。
     */
    //v2_2-20変更開始
    //private static final String HINT_INDIVIDUAL =
    //    DBUtil.createSelHint("LEADING(KOAREA) INDEX(KOAREA E_KTERM_KOAREA_N1) INDEX(KEIHO E_KEIHO_N5)"
    //           + " INDEX(SOTI E_SOTI_N2) INDEX(SISN E_SISNKAI_N1) USE_NL(KEIHO SOTI SISN)",
    //           "SelectKeihoSMJDAO");

    private static final String HINT_INDIVIDUAL =
        DBUtil.createSelHint("LEADING(KOAREA) INDEX(KOAREA E_KTERM_KOAREA_N1) INDEX(SISN E_SISNKAI_N1)"
               + " INDEX(SOTI E_SOTI_N2)  USE_NL(KEIHO SOTI SISN)",
               "SelectKeihoSMJDAO");
    //v2_2-20変更終了

    /**
     * ヒント句です。
     */
    private static final String HINT_SOTI =
        //v2_2-20変更開始
        //DBUtil.createSelHint("LEADING(KOAREA) INDEX(SKANSI E_SINSETU_KANSI_N2) INDEX(KOAREA E_KTERM_KOAREA_N1)"
        //       + " INDEX(KEIHO E_KEIHO_N5) INDEX(SOTI E_SOTI_N1) INDEX(SISN E_SISNKAI_N2) USE_NL(KEIHO SOTI SISN)",
        //       "SelectKeihoSMJDAO");
        DBUtil.createSelHint("LEADING(KOAREA) INDEX(KOAREA E_KTERM_KOAREA_N1)"
            + " INDEX(KEIHO E_KEIHO_N5) INDEX(SOTI E_SOTI_N1) INDEX(SISN E_SISNKAI_N2) USE_NL(KEIHO SOTI SISN)",
            "SelectKeihoSMJDAO");
        //v2_2-20変更終了
    //CWK2-0055PT3 追加終了

    //v2_2-20追加開始
    /**
     * ヒント句です。
     */
    private static final String HINT_KEIHO =
        DBUtil.createSelHint("INDEX(KEIHO E_KEIHO_N5) ", "SelectKeihoSMJDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT_SINSETU =
        DBUtil.createSelHint("INDEX(SKANSI E_SINSETU_KANSIS22_N1)", "SelectKeihoSMJDAO");
    //v2_2-20追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
    public SelectKeihoSMJDAO(String newFunctionName, String newUserId) {
        super(newFunctionName, newUserId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        // CWIII-0561SI 削除開始
        ////CWK2-0136SI3 修正開始
        //TerminalBO termBO = (TerminalBO)bo;
        //DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        //String useSchemaName;

        //if (termBO.getReverseOpcAccessFlg()) {
            //useSchemaName = dscProxy.getSecondarySchema() + ".";
        //} else {
            //useSchemaName = dscProxy.getPrimarySchema() + ".";
        //}
        ////CWK2-0136SI3 修正終了
        // CWIII-0561SI 削除終了

        StringBuffer sb = new StringBuffer();

        //CWK2-0055PT3 修正開始
//        sb.append("SELECT ");
//        sb.append(DBUtil.createSelHint("", "SelectKeihoSMJDAO"));
//
//        sb.append("COUNT(KEIHO.A_KEIHO_ID) COUNT ");
//
//        sb.append("FROM ");
//        //CWK2-0136SI3 修正開始
//        sb.append(useSchemaName);
//        //CWK2-0136SI3 修正終了
//        sb.append("E_KEIHO KEIHO, ");
//        sb.append("E_KTERM_KOAREA KOAREA ");
//
//        sb.append("WHERE ");
//        sb.append("KEIHO.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.SMJ + " AND ");
//        sb.append("KEIHO.A_BILL_ID = KOAREA.A_BILL_ID AND ");
//        sb.append("KOAREA.A_TERM_ID = ? ");

        sb.append("SELECT ");
        sb.append(HINT);

        sb.append("COUNT(ALLKEIHO.A_KEIHO_ID) COUNT ");

        sb.append("FROM ( ");
        //v2_2-20削除開始
        //sb.append("SELECT ");
        //sb.append(HINT_ALL);

        //sb.append("KEIHO.A_KEIHO_ID ");

        //sb.append("FROM ");
        //sb.append(useSchemaName);
        //sb.append("E_KEIHO KEIHO, ");
        //sb.append("E_KTERM_KOAREA KOAREA, ");
        //sb.append("E_SOTI SOTI,");
        //sb.append("E_SISNKAI SISN, ");
        //sb.append("E_SINSETU_KANSI SKANSI ");

        //sb.append("WHERE ");
        //sb.append("KEIHO.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.SMJ + " AND ");
        //sb.append("KEIHO.A_BILL_ID = KOAREA.A_BILL_ID AND ");
        //sb.append("KEIHO.A_SOTI_ID = SOTI.A_SOTI_ID AND ");
        //sb.append("KOAREA.A_BILL_ID = SOTI.A_BILL_ID AND ");
        //sb.append("KOAREA.A_TERM_ID = ? AND ");
        //sb.append("SOTI.A_SISNKAI_CD = SISN.A_SISNKAI_CD AND ");
        //sb.append("SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        //sb.append("SISN.A_GYK_FLG = " + GyoukakuFlgConstants.FLAG_OFF + " AND ");
        //sb.append("SISN.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        //sb.append("SKANSI.A_SETTEI_CD = " + SetteiCdConstants.ALL + " ");

        //sb.append("UNION ");
        //v2_2-20削除終了

        sb.append("SELECT ");
        sb.append(HINT_INDIVIDUAL);

        sb.append("KEIHO.A_KEIHO_ID ");

        sb.append("FROM ");
        //v2_2-20変更開始
        //sb.append(useSchemaName);
        //sb.append("E_KEIHO KEIHO, ");
        //sb.append("E_KTERM_KOAREA KOAREA, ");
        //sb.append("E_SOTI SOTI,");
        //sb.append("E_SISNKAI SISN, ");
        //sb.append("E_SINSETU_KANSI SKANSI ");
        sb.append("E_KTERM_KOAREA KOAREA, ");
        // CWIII-0561SI 削除行
        ////CW22-0340 SI追加行
        //sb.append(useSchemaName);
        sb.append("E_SOTI SOTI,");
        sb.append("( SELECT ");
        sb.append(HINT_KEIHO + " ");
        sb.append("KEIHO.A_KEIHO_ID,");
        sb.append("KEIHO.A_BILL_ID,");
        sb.append("KEIHO.A_SOTI_ID ");
        sb.append("FROM ");
        // CWIII-0561SI 削除行
        ////CW22-0340 SI追加行
        //sb.append(useSchemaName);
        sb.append("E_KEIHO KEIHO ");
        sb.append("WHERE ");
        sb.append("KEIHO.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.SMJ + " AND ");
        sb.append("NOT EXISTS ");
        sb.append("( SELECT ");
        sb.append(HINT_SINSETU + " ");
        sb.append("'X' ");
        sb.append("FROM ");
        sb.append("E_SINSETU_KANSIS22 SKANSI ");
        sb.append("WHERE ");
        sb.append("SKANSI.A_SOTI_ID = KEIHO.A_SOTI_ID ) ");
        sb.append(" ) KEIHO, ");
        sb.append("E_SISNKAI SISN ");
        //v2_2-20変更終了


        sb.append("WHERE ");
        //v2_2-20削除行
        //sb.append("KEIHO.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.SMJ + " AND ");
        sb.append("KEIHO.A_BILL_ID = KOAREA.A_BILL_ID AND ");
        sb.append("KEIHO.A_SOTI_ID = SOTI.A_SOTI_ID AND ");
        sb.append("KOAREA.A_BILL_ID = SOTI.A_BILL_ID AND ");
        sb.append("KOAREA.A_TERM_ID = ? AND ");
        sb.append("SOTI.A_SISNKAI_CD = SISN.A_SISNKAI_CD AND ");
        sb.append("SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        //v2_2-20変更開始
        //sb.append("SISN.A_GYK_FLG = " + GyoukakuFlgConstants.FLAG_OFF + " AND ");
        //sb.append("SISN.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        //sb.append("SOTI.A_SINSETU_FLG = " + SinsetuFlgConstants.FLAG_ON + " AND ");
        //sb.append("SKANSI.A_SETTEI_CD = " + SetteiCdConstants.INDIVIDUAL + " AND ");
        //sb.append("SKANSI.A_SOTI_ID = SOTI.A_SOTI_ID AND ");
        //sb.append("SKANSI.A_BILL_ID = KOAREA.A_BILL_ID ");
        sb.append("SOTI.A_SINSETU_FLG = " + SinsetuFlgConstants.FLAG_ON + " AND ");
        sb.append("SISN.A_GYK_FLG = " + GyoukakuFlgConstants.FLAG_OFF + " AND ");
        sb.append("SISN.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //v2_2-20変更終了

        sb.append("UNION ");

        sb.append("SELECT ");
        sb.append(HINT_SOTI);

        sb.append("KEIHO.A_KEIHO_ID ");

        sb.append("FROM ");
        // CWIII-0561SI 削除行
        //sb.append(useSchemaName);
        sb.append("E_KEIHO KEIHO, ");
        sb.append("E_KTERM_KOAREA KOAREA, ");
        // CWIII-0561SI 削除行
        ////CW22-0340 SI追加行
        //sb.append(useSchemaName);
        sb.append("E_SOTI SOTI,");
        sb.append("E_SISNKAI SISN ");

        sb.append("WHERE ");
        sb.append("KEIHO.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.SMJ + " AND ");
        sb.append("KEIHO.A_BILL_ID = KOAREA.A_BILL_ID AND ");
        sb.append("KEIHO.A_SOTI_ID = SOTI.A_SOTI_ID AND ");
        sb.append("KOAREA.A_BILL_ID = SOTI.A_BILL_ID AND ");
        sb.append("KOAREA.A_TERM_ID = ? AND ");
        sb.append("SOTI.A_SISNKAI_CD = SISN.A_SISNKAI_CD AND ");
        sb.append("SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("SOTI.A_SINSETU_FLG = " + SinsetuFlgConstants.FLAG_OFF + " AND ");
        sb.append("SISN.A_GYK_FLG = " + GyoukakuFlgConstants.FLAG_OFF + " AND ");
        sb.append("SISN.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append(") ALLKEIHO ");

        //CWK2-0055PT3 修正終了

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

        TerminalBO param = (TerminalBO)ibo;

        int index = 1;
        ps.setString(index++, param.getTermId());
        //CWK2-0055PT3 追加開始
        ps.setString(index++, param.getTermId());
        //v2_2-20削除開始
        //ps.setString(index++, param.getTermId());
        //v2_2-20削除終了
        //CWK2-0055PT3 追加終了

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        List list = new ArrayList();

        while (rs.next()) {
            list.add(new Integer(rs.getInt("COUNT")));

            if (MHH.isDebug()) {
                MHH.debug("個別監視区域内ＳＭＪ件数＝" + rs.getInt("COUNT"));
            }
        }
        return list;
    }

}

/*
 * $Log: SelectKeihoSMJDAO.java,v $
 * Revision 1.3  2017/06/19 10:00:41  t.tagashira
 * コーディング完了
 * DBLinkを使用する対応に変更となったためもとの状態へ戻す
 *
 */