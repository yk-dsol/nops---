package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
// STEP3-2仕様変更対応(連絡-NPSV3-SI-NＦ-010) 削除行
//import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.TokuiFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 停電ビル特異情報有無情報を取得します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2007/12/19 v3_2-365 新規
 *            2008/07/03 STEP3-2仕様変更対応(連絡-NPSV3-SI-NＦ-010) 対応</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/19 山田 直樹 初版
 * @author 2008/07/03 阿部 雄太 STEP3-2仕様変更対応(連絡-NPSV3-SI-NＦ-010) 対応
 */
public final class SelectBilPowerFailSpecialInfoDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectBilPowerFailSpecialInfoDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 使用スキーマ名です。
     */
    private static String useSchemaName = "";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "停電ビル特異情報有無情報取得処理";


    /**
     * 特異情報登録有無情報の停電ビル検索部のヒント句１です。
     */
    private static final String TOKUI_BILL_HINT1 =
        DBUtil.createSelHint("LEADING(BILL) INDEX(BT E_TOKUI_N3) INDEX(BILL E_KIKIBILL_N1) USE_NL(BT)"
                , "SelectBilPowerFailSpecialInfoDAO");

    /**
     * 特異情報登録有無情報の停電ビル検索部のヒント句２です。
     */
    private static final String TOKUI_BILL_HINT2 =
        DBUtil.createSelHint("LEADING(BILL) INDEX(BT E_TOKUI_N2) INDEX(BILL E_KIKIBILL_N1) USE_NL(BT)"
                , "SelectBilPowerFailSpecialInfoDAO");

    /**
     * 特異情報登録有無情報の停電ビル検索部のヒント句３です。
     */
    private static final String TOKUI_BILL_HINT3 =
        DBUtil.createSelHint("INDEX(BT E_TOKUI_N1)", "SelectBilPowerFailSpecialInfoDAO");

    // STEP3-2仕様変更対応(連絡-NPSV3-SI-NＦ-010) 削除開始
    /**
     * 特異情報登録有無情報の停電ビル検索部のヒント句４です。
     */
    //private static final String TOKUI_BILL_HINT4 =
    //    DBUtil.createSelHint("INDEX(BT E_TOKUI_N5)", "SelectBilPowerFailSpecialInfoDAO");
    // STEP3-2仕様変更対応(連絡-NPSV3-SI-NＦ-010) 削除終了


    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SelectBilPowerFailSpecialInfoDAO.class);

    /**
    * <p>[概 要] コンストラクタです。 </p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @param newFunctionName 実行機能名
    * @param newUserId ユーザID
    * @param schemaName スキーマ名
    */
    public SelectBilPowerFailSpecialInfoDAO(String newFunctionName, String newUserId, String schemaName) {

        super(FUNCTION_NAME, newUserId);
        useSchemaName = schemaName;

    }

    /**
     * 件数が０件であることを示す定数です。
     */
    public static final int COUNT_0 = 0;

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        StringBuffer sb = new StringBuffer();

        sb.append("SELECT ");
        sb.append("COUNT(CNT) AS CNT ");
        sb.append("FROM ");
        sb.append("(SELECT ");
        sb.append(TOKUI_BILL_HINT1 + " ");
        sb.append("'X' CNT ");
        sb.append("FROM ");
        sb.append(useSchemaName);
        sb.append("E_KIKIBILL BILL, ");
        sb.append(useSchemaName);
        sb.append("E_TOKUI BT ");
        sb.append("WHERE ");
        sb.append("BILL.A_BILL_ID = ? AND ");
        sb.append("BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("BT.A_LINK_FLG  = " + TokuiFlgConstants.TOKUI_LINK_EIGYO + " AND ");
        sb.append("BT.A_EIGYO_CD  = BILL.A_EIGYO_CD ");

        sb.append("UNION ALL ");

        sb.append("SELECT ");
        sb.append(TOKUI_BILL_HINT2 + " ");
        sb.append("'X' CNT ");
        sb.append("FROM ");
        sb.append(useSchemaName);
        sb.append("E_KIKIBILL BILL, ");
        sb.append(useSchemaName);
        sb.append("E_TOKUI BT ");
        sb.append("WHERE ");
        sb.append("BILL.A_BILL_ID = ? AND ");
        sb.append("BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("BT.A_LINK_FLG  = " + TokuiFlgConstants.TOKUI_LINK_SC + " AND ");
        sb.append("BT.A_SC_CD = BILL.A_SC_CD ");

        sb.append("UNION ALL ");

        sb.append("SELECT ");
        sb.append(TOKUI_BILL_HINT3 + " ");
        sb.append("'X' CNT ");
        sb.append("FROM ");
        sb.append(useSchemaName);
        sb.append("E_TOKUI BT ");
        sb.append("WHERE ");
        sb.append("BT.A_LINK_FLG  = " + TokuiFlgConstants.TOKUI_LINK_BILL + " AND ");
        sb.append("BT.A_BILL_ID = ? ");

        sb.append("UNION ALL ");

        sb.append("SELECT ");
        // STEP3-2仕様変更対応(連絡-NPSV3-SI-NＦ-010) 変更開始
        //sb.append(TOKUI_BILL_HINT4 + " ");
        sb.append(TOKUI_BILL_HINT3 + " ");
        // STEP3-2仕様変更対応(連絡-NPSV3-SI-NＦ-010) 変更終了
        sb.append("'X' CNT ");
        sb.append("FROM ");
        sb.append(useSchemaName);
        sb.append("E_TOKUI BT ");
        sb.append("WHERE ");
        sb.append("BT.A_LINK_FLG  = " + TokuiFlgConstants.TOKUI_LINK_SOTI + " AND ");
        // STEP3-2仕様変更対応(連絡-NPSV3-SI-NＦ-010) 変更開始
        //sb.append("BT.A_SOTI_ID = ? ");
        sb.append("BT.A_BILL_ID = ? ");
        // STEP3-2仕様変更対応(連絡-NPSV3-SI-NＦ-010) 変更終了

        sb.append("UNION ALL ");

        sb.append("SELECT ");
        // STEP3-2仕様変更対応(連絡-NPSV3-SI-NＦ-010) 変更開始
        //sb.append(TOKUI_BILL_HINT4 + " ");
        sb.append(TOKUI_BILL_HINT3 + " ");
        // STEP3-2仕様変更対応(連絡-NPSV3-SI-NＦ-010) 変更終了
        sb.append("'X' CNT ");
        sb.append("FROM ");
        sb.append(useSchemaName);
        sb.append("E_TOKUI BT ");
        sb.append("WHERE ");
        sb.append("BT.A_LINK_FLG  = " + TokuiFlgConstants.TOKUI_LINK_KEIHO + " AND ");
        // STEP3-2仕様変更対応(連絡-NPSV3-SI-NＦ-010) 変更開始
        //sb.append("BT.A_SOTI_ID = ? AND ");
        sb.append("BT.A_BILL_ID = ? )");
        // STEP3-2仕様変更対応(連絡-NPSV3-SI-NＦ-010) 変更終了
        // STEP3-2仕様変更対応(連絡-NPSV3-SI-NＦ-010) 削除行
        //sb.append("BT.A_KEIHOUSBT_CD  = " + KeihouSbtCdConstants.POWER_FAILURE + ")");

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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject ibo) throws SQLException {

        ResultPowerfailDetailBO bo = (ResultPowerfailDetailBO)ibo;

        int index = 1;
        ps.setString(index++, bo.getBillId());
        ps.setString(index++, bo.getBillId());
        ps.setString(index++, bo.getBillId());
        // STEP3-2仕様変更対応(連絡-NPSV3-SI-NＦ-010) 変更開始
        //ps.setString(index++, bo.getKansiId());
        //ps.setString(index++, bo.getKansiId());
        ps.setString(index++, bo.getBillId());
        ps.setString(index++, bo.getBillId());
        // STEP3-2仕様変更対応(連絡-NPSV3-SI-NＦ-010) 変更終了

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

        ResultSetWrap rsWrap = new ResultSetWrap(rs);
        List ret = new ArrayList();

        rsWrap.next();
        ret.add(rsWrap.getIntegerClass("CNT"));

        if (MHH.isDebug()) {
            MHH.debug("ビル停電特異情報有無情報件数 =" + rsWrap.getIntegerClass("CNT"));
        }

        return ret;
    }

}

/*
 * $Log: SelectBilPowerFailSpecialInfoDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
