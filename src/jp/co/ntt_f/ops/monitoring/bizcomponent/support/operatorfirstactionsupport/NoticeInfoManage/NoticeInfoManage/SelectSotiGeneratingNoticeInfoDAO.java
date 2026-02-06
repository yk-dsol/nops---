package jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.NoticeInfoManage.NoticeInfoManage;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.TaioBunruiNoticeInfoCondFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.common.ResultNoticeInfoSetupCondBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 監視装置Ｅｎ発生アラーム取得DAOです。</p>
 * <p>[詳 細] 監視装置Ｅｎよりの発生アラームの取得する。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/12/28 v3_2-35 新規
 *            2008/03/31 CW32-0405 SI修正</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/28 井堀 亮佑 初版
 * @author 2008/03/31 井堀 亮佑 CW32-0405 SI修正
 */
public final class SelectSotiGeneratingNoticeInfoDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectSotiGeneratingNoticeInfoDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視装置Ｅｎ発生アラーム取得DAO";

    /**
     * 監視装置を表す定数です。
     */
    private static final int E_SOTI = 1;

    /**
     * 情報転送装置を表す定数です。
     */
    private static final int E_XFER = 2;

    /**
     * 情報転送装置ユニットを表す定数です。
     */
    private static final int E_XFERUNIT = 3;

    /**
     * センタ接続装置を表す定数です。
     */
    private static final int E_CENTER_DIV = 4;

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(SelectSotiGeneratingNoticeInfoDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public SelectSotiGeneratingNoticeInfoDAO(String newUserId) {
        super(FUNCTION_NAME, newUserId);
    }

    /**
     * ヒント句１です。
     */
    private static final String HINT1 =
        DBUtil.createSelHint("INDEX(SYALM E_SYALM_P)", "SelectSotiGeneratingNoticeInfoDAO");


    /**
     * ヒント句２です。（装置Ｅｎ用）
     */
    private static final String HINT21 =
        // CW32-0405 変更開始
        // DBUtil.createSelHint("USE_NL(SOTI)  LEADING(JOKEN) INDEX(SYALM E_SYALM_SET_JO_TEST2) INDEX(SOTI E_SOTI_N13)",
        //         "");
        DBUtil.createSelHint("USE_NL(SOTI)  LEADING(JOKEN) INDEX(SYALM E_SYALM_SET_JO_N4) INDEX(SOTI E_SOTI_N13)",
                "");
        // CW32-0405 変更終了

    /**
     * ヒント句２です。（情報転送装置用）
     */
    private static final String HINT22 =
        // CW32-0405 変更開始
        // DBUtil.createSelHint("USE_NL(SOTI) LEADING(JOKEN) INDEX(SYALM E_SYALM_SET_JO_TEST2) INDEX(SOTI E_XFER_N2)",
        //         "");
        DBUtil.createSelHint("USE_NL(SOTI) LEADING(JOKEN) INDEX(SYALM E_SYALM_SET_JO_N4) INDEX(SOTI E_XFER_N2)",
                "");
        // CW32-0405 変更終了

    /**
     * ヒント句２です。（情報転送装置ユニット用）
     */
    private static final String HINT23 =
        // CW32-0405 変更開始
        // DBUtil.createSelHint("USE_NL(SOTI) LEADING(JOKEN) INDEX(SYALM E_SYALM_SET_JO_TEST2) INDEX(SOTI E_XFERUNIT_N1)",
        //         "");
        DBUtil.createSelHint("USE_NL(SOTI) LEADING(JOKEN) INDEX(SYALM E_SYALM_SET_JO_N4) INDEX(SOTI E_XFERUNIT_N1)",
        "");
        // CW32-0405 変更終了

    /**
     * ヒント句２です。（センタ接続装置用）
     */
    private static final String HINT24 =
        // CW32-0405 変更開始
        // DBUtil.createSelHint("USE_NL(SOTI) LEADING(JOKEN) INDEX(SYALM E_SYALM_SET_JO_TEST2) "
        //        + "INDEX(SOTI E_CENTER_DIV_N1)", "");
        DBUtil.createSelHint("USE_NL(SOTI) LEADING(JOKEN) INDEX(SYALM E_SYALM_SET_JO_N4) "
                + "INDEX(SOTI E_CENTER_DIV_N1)", "");
        // CW32-0405 変更終了

    /**
     * ヒント句３です。（装置Ｅｎ用）
     */
    private static final String HINT31 =
        // CW32-0405 変更開始
        // DBUtil.createSelHint("USE_NL(SOTI)  LEADING(JOKEN) INDEX(SYALM E_SYALM_SET_JO_TEST2) INDEX(SOTI E_SOTI_N13)",
        //         "");
        DBUtil.createSelHint("USE_NL(SOTI)  LEADING(JOKEN) INDEX(SYALM E_SYALM_SET_JO_N4) INDEX(SOTI E_SOTI_N13)",
                "");
        // CW32-0405 変更終了

    /**
     * ヒント句３です。（情報転送装置用）
     */
    private static final String HINT32 =
        // CW32-0405 変更開始
        // DBUtil.createSelHint("USE_NL(SOTI) LEADING(JOKEN) INDEX(SYALM E_SYALM_SET_JO_TEST2) INDEX(SOTI E_XFER_N2)",
        //         "");
        DBUtil.createSelHint("USE_NL(SOTI) LEADING(JOKEN) INDEX(SYALM E_SYALM_SET_JO_N4) INDEX(SOTI E_XFER_N2)",
                "");
        // CW32-0405 変更終了

    /**
     * ヒント句３です。（情報転送装置ユニット用）
     */
    private static final String HINT33 =
        // CW32-0405 変更開始
        // DBUtil.createSelHint("USE_NL(SOTI) LEADING(JOKEN) INDEX(SYALM E_SYALM_SET_JO_TEST2) INDEX(SOTI E_XFERUNIT_N1)",
        //         "");
        DBUtil.createSelHint("USE_NL(SOTI) LEADING(JOKEN) INDEX(SYALM E_SYALM_SET_JO_N4) INDEX(SOTI E_XFERUNIT_N1)",
                "");
        // CW32-0405 変更終了

    /**
     * ヒント句３です。（センタ接続装置用）
     */
    private static final String HINT34 =
        // CW32-0405 変更開始
        // DBUtil.createSelHint("USE_NL(SOTI) LEADING(JOKEN) INDEX(SYALM E_SYALM_SET_JO_TEST2) "
        //         + "INDEX(SOTI E_CENTER_DIV_N1)", "");
        DBUtil.createSelHint("USE_NL(SOTI) LEADING(JOKEN) INDEX(SYALM E_SYALM_SET_JO_N4) "
                + "INDEX(SOTI E_CENTER_DIV_N1)", "");
        // CW32-0405 変更終了

    /**
     * ヒント句４です。
     */
    private static final String HINT4 =
        // CW32-0405 変更開始
        // DBUtil.createSelHint("INDEX(SYALM E_SYALM_SET_JO_TEST2)", "");
        DBUtil.createSelHint("INDEX(SYALM E_SYALM_SET_JO_N4)", "");
        // CW32-0405 変更終了

    /**
     * ヒント句５です。
     */
    private static final String HINT5 =
        // CW32-0405 変更開始
        // DBUtil.createSelHint("INDEX(JOKEN E_SYALM_SET_JO_TEST3)", "");
        DBUtil.createSelHint("INDEX(JOKEN E_SYALM_SET_JO_N5)", "");
        // CW32-0405 変更終了


    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ibo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject ibo) {
        ResultNoticeInfoSetupCondBO alarmBo = (ResultNoticeInfoSetupCondBO)ibo;
        String hint2 = null;    // HINT指定
        String hint3 = null;    // HINT指定
        String enName = null;   // En名
        String colName = null;  // 項目名
        String sotiGn = null;
        String sotiSbt = null;

        if (alarmBo.getProcKbnFlg() == E_SOTI) {
            hint2 = HINT21;
            hint3 = HINT31;
            enName = "E_SOTI";
            colName = "A_SOTI_ID";
            sotiGn = "SOTI.A_SOTIGN_CD";
            sotiSbt = "SOTI.A_SOTISBT_CD";
        } else if (alarmBo.getProcKbnFlg() == E_XFER) {
            hint2 = HINT22;
            hint3 = HINT32;
            enName = "E_XFER";
            colName = "A_XFER_ID";
            sotiGn = "TRUNC(SOTI.A_KIKI_CD/100000000)";
            sotiSbt = "TRUNC(MOD(SOTI.A_KIKI_CD,100000000 )/100000)";
        } else if (alarmBo.getProcKbnFlg() == E_XFERUNIT) {
            hint2 = HINT23;
            hint3 = HINT33;
            enName = "E_XFERUNIT";
            colName = "A_XFERUNIT_ID";
            sotiGn = "TRUNC(SOTI.A_KIKI_CD/100000000)";
            sotiSbt = "TRUNC(MOD(SOTI.A_KIKI_CD,100000000 )/100000)";
        } else if (alarmBo.getProcKbnFlg() == E_CENTER_DIV) {
            hint2 = HINT24;
            hint3 = HINT34;
            enName = "E_CENTER_DIV";
            colName = "A_CENTER_DIV_ID";
            sotiGn = "TRUNC(SOTI.A_KIKI_CD/100000000)";
            sotiSbt = "TRUNC(MOD(SOTI.A_KIKI_CD,100000000 )/100000)";
        }

        String selectSql =
            "SELECT "
            + HINT1 + " "
                + "SYALM.A_ALM_ID,"             //アラームＩＤ
                + "SYALM.A_ALM_NM,"             //アラーム名称
                + "SYALM.A_RENRAKU_NM,"         //連絡先
                + "SYALM.A_ALM_NAIYO,"          //アラーム内容
                + "SYALM.A_ALM_YUSEN,"          //アラーム優先度
                + "SYALM.A_ALM_TUCHI_TIME,"     //通知開始時間
                + "SYALM.A_TUCHI_INTV,"         //繰り返し通知間隔
                + "SYALM.A_TUCHI_KAIJO,"        //通知解除条件
                + "SYALM.A_TERM_TUCHI "         //通知端末種別ＣＤ
            + "FROM "
                + "E_SYALM SYALM "
            + "WHERE "
                + "SYALM.A_ALM_ID IN ( "
                // 条件区分が０：共通で一致する条件の抽出
                + "(SELECT "
                + hint2 + " "
                    + "JOKEN.A_ALM_ID "
                + "FROM "
                    + "E_SYALM_SET_JO JOKEN, "
                    + enName + " SOTI "
                + "WHERE "
                    + "JOKEN.A_JOKEN_KBN = " + TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_COMMON + " AND "
                    + "SOTI." + colName + " = ? AND "  //:v1
                    + "SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND "
                    + "(JOKEN.A_SISNKAI_BILL_CDW = ? OR "  //:v2
                    + " JOKEN.A_SISNKAI_BILL_CDW = " + TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_BILL_CDW + ") AND "
                    + "(JOKEN.A_SISNKAI_SOT_CDW = ? OR "  //:v3
                    + " JOKEN.A_SISNKAI_SOT_CDW = " + TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW + ") AND "
                    + "(JOKEN.A_SOTIGN_CDW = " + sotiGn + " OR "
                    + " JOKEN.A_SOTIGN_CDW = " + TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW + ") AND "
                    + "(JOKEN.A_SOTISBT_CDW = " + sotiSbt + " OR "
                    + " JOKEN.A_SOTISBT_CDW = " + TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW + ") AND "
                    + "(JOKEN.A_KEIHOUSBT_CDW  = ? OR "  //:v4
                    + " JOKEN.A_KEIHOUSBT_CDW  = " + TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOUSBT_CDW + ") AND "
                    + "(JOKEN.A_KEIHOU_CDW = ? OR "  //:v5
                    + " JOKEN.A_KEIHOU_CDW = " + TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOU_CDW + ") AND "
                    + "(JOKEN.A_KEIHO_SIBT_CDW = ? OR "  //:v6
                    + " JOKEN.A_KEIHO_SIBT_CDW = " + TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHO_SIBT_CDW + ") AND "
                    + "(JOKEN.A_KEIHO_SIST_CDW = ? OR "  //:v7
                    + " JOKEN.A_KEIHO_SIST_CDW = " + TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHO_SIST_CDW + ")"
                + ")  "
                + "UNION "
                // 条件区分が１：ビル別で一致する条件の抽出
                + "(SELECT "
                + hint3 + " "
                    + "JOKEN.A_ALM_ID "
                + "FROM "
                    + "E_SYALM_SET_JO JOKEN, "
                    + enName + " SOTI "
                + "WHERE "
                    + "JOKEN.A_JOKEN_KBN = " + TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_BILL + " AND "
                    + "SOTI." + colName + " = ? AND "  //:v8
                    + "SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND "
                    + "(JOKEN.A_SISNKAI_SOT_CDW = ? OR "  //:v9
                    + " JOKEN.A_SISNKAI_SOT_CDW =" + TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW + ") AND "
                    + "(JOKEN.A_SOTIGN_CDW = " + sotiGn + " OR "
                    + " JOKEN.A_SOTIGN_CDW = " + TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW + ") AND "
                    + "(JOKEN.A_SOTISBT_CDW = " + sotiSbt + " OR "
                    + " JOKEN.A_SOTISBT_CDW = " + TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW + ") AND "
                    + "JOKEN.A_BILL_IDW =  ? AND "  //:v10
                    + "(JOKEN.A_KEIHOUSBT_CDW = ? OR "  //:v11
                    + " JOKEN.A_KEIHOUSBT_CDW = " + TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOUSBT_CDW + ") AND "
                    + "(JOKEN.A_KEIHOU_CDW = ? OR "  //:v12
                    + " JOKEN.A_KEIHOU_CDW = " + TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOU_CDW + ") AND "
                    + "(JOKEN.A_KEIHO_SIBT_CDW = ? OR "  //:v13
                    + " JOKEN.A_KEIHO_SIBT_CDW = " + TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHO_SIBT_CDW + ") AND "
                    + "(JOKEN.A_KEIHO_SIST_CDW = ? OR "  //:v14
                    + " JOKEN.A_KEIHO_SIST_CDW = " + TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHO_SIST_CDW + ")"
                + ")  "
                + "UNION "
                // 条件区分が２：装置別で一致する条件の抽出
                + "(SELECT "
                + HINT4 + " "
                    + "JOKEN.A_ALM_ID "
                + "FROM "
                    + "E_SYALM_SET_JO JOKEN "
                + "WHERE "
                    + "JOKEN.A_JOKEN_KBN = " + TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_SOTI + " AND "
                    + "JOKEN.A_BILL_IDW = ? AND "  //:v15
                    + "JOKEN.A_SOTI_IDW = ? AND "  //:v16
                    + "(JOKEN.A_KEIHOUSBT_CDW  = ? OR "  //:v17
                    + " JOKEN.A_KEIHOUSBT_CDW  = " + TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOUSBT_CDW + ") AND "
                    + "(JOKEN.A_KEIHOU_CDW = ? OR "  //:v18
                    + " JOKEN.A_KEIHOU_CDW = " + TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOU_CDW + ") AND "
                    + "(JOKEN.A_KEIHO_SIBT_CDW = ? OR "  //:v19
                    + " JOKEN.A_KEIHO_SIBT_CDW = " + TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHO_SIBT_CDW + ") AND "
                    + "(JOKEN.A_KEIHO_SIST_CDW = ? OR "  //:v20
                    + " JOKEN.A_KEIHO_SIST_CDW = " + TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHO_SIST_CDW + ")"
                + ")  "
                + "UNION "
                // 条件区分が３：対応分類指定で一致する条件の抽出
                + "(SELECT "
                + HINT5 + " "
                    + "JOKEN.A_ALM_ID "
                + "FROM "
                    + "E_SYALM_SET_JO JOKEN "
                + "WHERE "
                    + "JOKEN.A_JOKEN_KBN = " + TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_SUPPORT + " AND "
                    + "JOKEN.A_TAIOUBUNRUI_CDW = ? ) "  //:v21
                + ")  "
            + "ORDER BY "
                + "SYALM.A_ALM_TUCHI_TIME,"
                + "SYALM.A_TUCHI_INTV,"
                + "SYALM.A_TUCHI_KAIJO,"
                + "SYALM.A_ALM_YUSEN";
        return selectSql;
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

        ResultNoticeInfoSetupCondBO alarmBo = (ResultNoticeInfoSetupCondBO)ibo;
        ps.setString(1, alarmBo.getSotiId());
        ps.setLong(2, alarmBo.getBSisnkaiCd());
        ps.setLong(3, alarmBo.getSSisnkaiCd());
        ps.setLong(4, alarmBo.getKeihousbtCd());
        ps.setLong(5, alarmBo.getKeihouCd());
        ps.setLong(6, alarmBo.getKeihoSibtCd());
        ps.setLong(7, alarmBo.getKeihoSistCd());

        ps.setString(8, alarmBo.getSotiId());
        ps.setLong(9, alarmBo.getSSisnkaiCd());
        ps.setString(10, alarmBo.getBillId());
        ps.setLong(11, alarmBo.getKeihousbtCd());
        ps.setLong(12, alarmBo.getKeihouCd());
        ps.setLong(13, alarmBo.getKeihoSibtCd());
        ps.setLong(14, alarmBo.getKeihoSistCd());

        ps.setString(15, alarmBo.getBillId());
        ps.setString(16, alarmBo.getSotiId());
        ps.setLong(17, alarmBo.getKeihousbtCd());
        ps.setLong(18, alarmBo.getKeihouCd());
        ps.setLong(19, alarmBo.getKeihoSibtCd());
        ps.setLong(20, alarmBo.getKeihoSistCd());
        ps.setLong(21, alarmBo.getTaioubunruiCd());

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
        ArrayList list = new ArrayList();
        ResultSetWrap wrap = new ResultSetWrap(rs);

        while (wrap.next()) {
            GeneratingNoticeInfoGetResultBO row = new GeneratingNoticeInfoGetResultBO();
            row.setAlarmId(rs.getLong("A_ALM_ID"));
            row.setAlarmNm(rs.getString("A_ALM_NM"));
            row.setRenrakuNm(rs.getString("A_RENRAKU_NM"));
            row.setAlmNaiyo(rs.getString("A_ALM_NAIYO"));
            row.setAlmYusen(rs.getLong("A_ALM_YUSEN"));
            row.setAlmTuchitime(rs.getInt("A_ALM_TUCHI_TIME"));
            row.setAlmTuchintv(rs.getInt("A_TUCHI_INTV"));
            row.setAlmTuchikaijo(rs.getInt("A_TUCHI_KAIJO"));
            row.setTermTuchi(rs.getInt("A_TERM_TUCHI"));
            list.add(row);
        }
        return list;
    }
}
