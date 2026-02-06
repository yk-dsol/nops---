package jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.NoticeInfoTimerManage.NoticeInfoTimerManage;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.TaioBunruiNoticeInfoCondFlgConstants;
import jp.co.ntt_f.ops.common.constants.OracleDataFormatConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.common.ResultNoticeInfoSetupCondBO;

/**
 * <p>[概 要] アラーム設定条件（条件区分が共通）に一致するアラーム対象警報を取得します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2008/01/10 v3_2-35 新規
 *            2008/04/05 CW32-0438 SIバグ修正。</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/10 山田 直樹 初版
 * @author 2008/04/05 山田 直樹 CW32-0438 SIバグ修正
 */
public final class SelectCommonNoticeInfoSetupCondDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectCommonNoticeInfoSetupCondDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "アラーム対象警報（条件区分共通）検索処理";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "SelectCommonNoticeInfoSetupCondDAO";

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
     * アラーム条件に警報の指定なしを表す定数です。
     */
    private static final int NO_COND_ALARM = 5;

    /**
     * 機器品名ＣＤから、装置群ＣＤと装置種別群ＣＤ取得の計算式に使用する定数です。
     */
    private static final int SOTIGN1 = 100000000;

    /**
     * 機器品名ＣＤから、装置群ＣＤと装置種別群ＣＤ取得の計算式に使用する定数です。
     */
    private static final int SOTIGN2 = 100000;

    /**
     * ヒント句です。
     */
    private static final String HINT_SOTI = DBUtil.createSelHint("INDEX(SOTI E_SOTI_N1)", CLASS_NAME);

    /**
     * ヒント句です。
     */
    private static final String HINT_XFER = DBUtil.createSelHint("INDEX(XFER E_XFER_N7)", CLASS_NAME);

    /**
     * ヒント句です。
     */
    private static final String HINT_XFERUNIT = DBUtil.createSelHint("INDEX(UNIT E_XFERUNIT_N1)", CLASS_NAME);

    /**
     * ヒント句です。
     */
    private static final String HINT_CENTER = DBUtil.createSelHint("INDEX(CENTER E_CENTER_DIV_N1)", CLASS_NAME);

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SelectCommonNoticeInfoSetupCondDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
     public SelectCommonNoticeInfoSetupCondDAO(String newUserId) {
         super(FUNCTION_NAME, newUserId);
     }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        ResultNoticeInfoSetupCondBO setupCondBO = (ResultNoticeInfoSetupCondBO)bo;

        String hint = "";
        hint = createHintSql(setupCondBO.getSrhPtnFlg(), setupCondBO.getJokenKbn());

        StringBuffer sb = new StringBuffer();

        sb.append("SELECT ");
        sb.append(hint + " ");
        sb.append("  KEIHOR.A_KEIHO_ID ");

        sb.append("FROM ");
        sb.append("  E_KEIHOR KEIHOR, ");
        // 条件区分が共通の場合
        if (setupCondBO.getJokenKbn() == TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_COMMON) {
            sb.append("  E_KIKIBILL BILL, ");
        }
        sb.append("  E_ALM_TAISYO_MGT TAISYO ");

        // パターンごとによるＦＲＯＭ句追加
        sb = createFromSql(sb, setupCondBO.getSrhPtnFlg());

        sb.append("WHERE ");
        sb.append("  TAISYO.A_ALM_ID = ? AND ");
        sb.append("  KEIHOR.A_KEIHO_ID = TAISYO.A_KEIHO_ID AND ");
        // 処理対象区分がアラームタイマタイムアウト警報の場合
        if (setupCondBO.getProcKbnFlg() == ResultNoticeInfoSetupCondBO.TIMEOUT_NOTICE_INFO) {
            // CW32-0438 SI変更開始
            //sb.append("  TAISYO.A_ALM_THCHI_TIME  <  TO_DATE(? , '"
            //        + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "') AND ");
            sb.append("  TAISYO.A_ALM_THCHI_TIME  <=  TO_DATE(? , '"
                    + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "') AND ");
            // CW32-0438 SI変更終了
        // 処理対象区分が配信先アラームまとめ警報の場合
        } else {
            sb.append("  TAISYO.A_ENT_TIME  <  TO_DATE(? , '"
                    + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "') AND ");
        }

        // 条件区分が共通の場合
        if (setupCondBO.getJokenKbn() == TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_COMMON) {
            sb.append("  BILL.A_BILL_ID = KEIHOR.A_BILL_ID AND ");
            sb.append("  BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");

            // ビル資産管理会社ＣＤが条件として指定されている場合
            if (setupCondBO.isBSisnkaiCd()) {
                sb.append(" AND BILL.A_SISNKAI_CD  = ? ");
            }
        // 条件区分がビル別の場合
        } else {
            sb.append(" KEIHOR.A_BILL_ID = ? ");
        }

        // 装置資産管理会社ＣＤが条件として指定されている場合
        if (setupCondBO.isSSisnkaiCd()) {
            sb.append(" AND KEIHOR.A_SISNKAI_SO_CD = ? ");
        }

        // 警報種別ＣＤが条件として指定されている場合
        if (setupCondBO.isKeihousbtCd()) {
            sb.append(" AND KEIHOR.A_KEIHOUSBT_CD = ? ");
        }

        // 警報内容ＣＤが条件として指定されている場合
        if (setupCondBO.isKeihouCd()) {
            sb.append(" AND KEIHOR.A_KEIHOU_CD = ? ");
        }

        // 警報識別ＣＤが条件として指定されている場合
        if (setupCondBO.isKeihoSibtCd()) {
            sb.append(" AND KEIHOR.A_KEIHO_SIBT_CD = ? ");
        }

        // 警報識別詳細ＣＤが条件として指定されている場合
        if (setupCondBO.isKeihoSistCd()) {
            sb.append(" AND KEIHOR.A_KEIHO_SIST_CD = ? ");
        }

        // パターンごとによるＷＨＥＲＥ条件追加
        sb = createWhereSql(sb, setupCondBO);

        return sb.toString();
    }

    /**
     * <p>[概 要] 検索条件パターンごとのＨＩＮＴ句を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ptnFlg 検索パターンフラグ
     * @param jokenKbn 条件区分
     * @return ＨＩＮＴ句ＳＱＬ
     */
    protected String createHintSql(int ptnFlg, int jokenKbn) {

        StringBuffer hintBr = new StringBuffer();

        hintBr.append("LEADING(TAISYO) ");
        hintBr.append("INDEX(TAISYO E_ALM_TAISYO_MGT_N1) ");

        // 検索パターンフラグが１（監視装置）の場合
        if (ptnFlg == E_SOTI) {
            hintBr.append(" INDEX(SOTI E_SOTI_N1) ");
        }
        // 検索パターンフラグが２（情報転送装置）の場合
        if (ptnFlg == E_XFER) {
            hintBr.append(" INDEX(XFER E_XFER_N7) ");
        }
        // 検索パターンフラグが３（情報転送装置ユニット）の場合
        if (ptnFlg == E_XFERUNIT) {
            hintBr.append(" INDEX(UNIT E_XFERUNIT_N1) ");
        }
        // 検索パターンフラグが４（センタ接続装置）の場合
        if (ptnFlg == E_CENTER_DIV) {
            hintBr.append(" INDEX(CENTER E_CENTER_DIV_N1) ");
        }

        hintBr.append(" INDEX(KEIHOR E_KEIHOR_P) ");

        // 条件区分が共通の場合
        if (jokenKbn == TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_COMMON) {
            hintBr.append(" INDEX(BILL E_KIKIBILL_N1) ");
        }

        hintBr.append("USE_NL( ");
        // 検索パターンフラグが１（監視装置）の場合
        if (ptnFlg == E_SOTI) {
            hintBr.append(" SOTI ");
        }
        // 検索パターンフラグが２（情報転送装置）の場合
        if (ptnFlg == E_XFER) {
            hintBr.append(" XFER ");
        }
        // 検索パターンフラグが３（情報転送装置ユニット）の場合
        if (ptnFlg == E_XFERUNIT) {
            hintBr.append(" UNIT ");
        }
        // 検索パターンフラグが４（センタ接続装置）の場合
        if (ptnFlg == E_CENTER_DIV) {
            hintBr.append(" CENTER ");
        }

        // 条件区分が共通の場合
        if (jokenKbn == TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_COMMON) {
            hintBr.append(" BILL ");
        }

        hintBr.append(" KEIHOR) ");

        if (MHH.isDebug()) {
            MHH.debug("作成ＨＩＮＴ句【" + hintBr.toString() + "】");
        }

        return DBUtil.createSelHint(hintBr.toString(), CLASS_NAME);
    }

    /**
     * <p>[概 要] 検索条件パターンごとのＦＲＯＭ句を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param br 作成ＳＱＬ
     * @param ptnFlg 検索パターンフラグ
     * @return ＦＲＯＭ句追加後作成ＳＱＬ
     */
    protected StringBuffer createFromSql(StringBuffer br, int ptnFlg) {

        // 検索パターンフラグが１（監視装置）の場合
        if (ptnFlg == E_SOTI) {
            br.append("  ,E_SOTI SOTI ");
        }
        // 検索パターンフラグが２（情報転送装置）の場合
        if (ptnFlg == E_XFER) {
            br.append("  ,E_XFER XFER ");
        }
        // 検索パターンフラグが３（情報転送装置ユニット）の場合
        if (ptnFlg == E_XFERUNIT) {
            br.append("  ,E_XFERUNIT UNIT ");
        }
        // 検索パターンフラグが４（センタ接続装置）の場合
        if (ptnFlg == E_CENTER_DIV) {
            br.append("  ,E_CENTER_DIV CENTER ");
        }

        return br;
    }

    /**
     * <p>[概 要] 検索条件パターンごとのＷＨＥＲＥ条件を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param br 作成ＳＱＬ
     * @param setupCondBO 入力情報ＢＯ
     * @return ＷＨＥＲＥ条件追加後作成ＳＱＬ
     */
    protected StringBuffer createWhereSql(StringBuffer br, ResultNoticeInfoSetupCondBO setupCondBO) {

        br.append(" AND ");

        int ptnFlg = setupCondBO.getSrhPtnFlg();

        // 検索パターンフラグが１（監視装置）の場合
        if (ptnFlg == E_SOTI) {
            br.append(" SOTI.A_SOTI_ID = KEIHOR.A_SOTI_ID AND ");
            br.append(" SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            // 装置群ＣＤが条件として指定されている場合
            if (setupCondBO.isSotignCd()) {
                br.append(" AND SOTI.A_SOTIGN_CD = ? ");
            }
            // 装置種別群ＣＤが条件として指定されている場合
            if (setupCondBO.isSotisbtCd()) {
                br.append(" AND SOTI.A_SOTISBT_CD = ? ");
            }
        }
        // 検索パターンフラグが２（情報転送装置）の場合
        if (ptnFlg == E_XFER) {
            br.append(" XFER.A_XFER_ID = KEIHOR.A_SOTI_ID AND ");
            br.append(" XFER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            // 装置群ＣＤが条件として指定されている場合
            if (setupCondBO.isSotignCd()) {
                br.append(" AND TRUNC(XFER.A_KIKI_CD/" + SOTIGN1 + ") = ? ");
            }
            // 装置種別群ＣＤが条件として指定されている場合
            if (setupCondBO.isSotisbtCd()) {
                br.append(" AND TRUNC(MOD(XFER.A_KIKI_CD," + SOTIGN1 + " )/" + SOTIGN2 + ") = ? ");
            }
        }
        // 検索パターンフラグが３（情報転送装置ユニット）の場合
        if (ptnFlg == E_XFERUNIT) {
            br.append(" UNIT.A_XFERUNIT_ID = KEIHOR.A_SOTI_ID AND ");
            br.append(" UNIT.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            // 装置群ＣＤが条件として指定されている場合
            if (setupCondBO.isSotignCd()) {
                br.append(" AND TRUNC(UNIT.A_KIKI_CD/" + SOTIGN1 + ") = ? ");
            }
            // 装置種別群ＣＤが条件として指定されている場合
            if (setupCondBO.isSotisbtCd()) {
                br.append(" AND TRUNC(MOD(UNIT.A_KIKI_CD," + SOTIGN1 + " )/" + SOTIGN2 + ") = ? ");
            }
        }
        // 検索パターンフラグが４（センタ接続装置）の場合
        if (ptnFlg == E_CENTER_DIV) {
            br.append(" CENTER.A_CENTER_DIV_ID = KEIHOR.A_SOTI_ID AND ");
            br.append(" CENTER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            // 装置群ＣＤが条件として指定されている場合
            if (setupCondBO.isSotignCd()) {
                br.append(" AND TRUNC(CENTER.A_KIKI_CD/" + SOTIGN1 + ") = ? ");
            }
            // 装置種別群ＣＤが条件として指定されている場合
            if (setupCondBO.isSotisbtCd()) {
                br.append(" AND TRUNC(MOD(CENTER.A_KIKI_CD," + SOTIGN1 + " )/" + SOTIGN2 + ") = ? ");
            }
        }
        // 検索パターンフラグが５（警報の指定なし）の場合
        if (ptnFlg == NO_COND_ALARM) {
            br.append(" EXISTS( ");
            br.append("  SELECT ");
            br.append(HINT_SOTI);
            br.append("   'X' ");
            br.append("  FROM ");
            br.append("   E_SOTI SOTI ");
            br.append("  WHERE ");
            br.append("   SOTI.A_SOTI_ID = KEIHOR.A_SOTI_ID AND ");
            br.append("   SOTI.A_SOTI_ID = KEIHOR.A_SOTI_ID AND ");
            br.append("   SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            // 装置群ＣＤが条件として指定されている場合
            if (setupCondBO.isSotignCd()) {
                br.append(" AND SOTI.A_SOTIGN_CD = ? ");
            }
            // 装置種別群ＣＤが条件として指定されている場合
            if (setupCondBO.isSotisbtCd()) {
                br.append(" AND SOTI.A_SOTISBT_CD = ? ");
            }

            br.append(" UNION ALL  ");

            br.append("  SELECT ");
            br.append(HINT_XFER);
            br.append("   'X' ");
            br.append("  FROM ");
            br.append("   E_XFER XFER ");
            br.append("  WHERE ");
            br.append("   XFER.A_XFER_ID = KEIHOR.A_SOTI_ID AND ");
            br.append("   XFER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            // 装置群ＣＤが条件として指定されている場合
            if (setupCondBO.isSotignCd()) {
                br.append(" AND TRUNC(XFER.A_KIKI_CD/" + SOTIGN1 + ") = ? ");
            }
            // 装置種別群ＣＤが条件として指定されている場合
            if (setupCondBO.isSotisbtCd()) {
                br.append(" AND TRUNC(MOD(XFER.A_KIKI_CD," + SOTIGN1 + " )/" + SOTIGN2 + ") = ? ");
            }

            br.append(" UNION ALL  ");

            br.append("  SELECT ");
            br.append(HINT_XFERUNIT);
            br.append("   'X' ");
            br.append("  FROM ");
            br.append("   E_XFERUNIT UNIT ");
            br.append("  WHERE ");
            br.append("   UNIT.A_XFERUNIT_ID = KEIHOR.A_SOTI_ID AND ");
            br.append("   UNIT.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            // 装置群ＣＤが条件として指定されている場合
            if (setupCondBO.isSotignCd()) {
                br.append(" AND TRUNC(UNIT.A_KIKI_CD/" + SOTIGN1 + ") = ? ");
            }
            // 装置種別群ＣＤが条件として指定されている場合
            if (setupCondBO.isSotisbtCd()) {
                br.append(" AND TRUNC(MOD(UNIT.A_KIKI_CD," + SOTIGN1 + " )/" + SOTIGN2 + ") = ? ");
            }

            br.append(" UNION ALL  ");

            br.append("  SELECT ");
            br.append(HINT_CENTER);
            br.append("   'X' ");
            br.append("  FROM ");
            br.append("   E_CENTER_DIV CENTER ");
            br.append("  WHERE ");
            br.append("   CENTER.A_CENTER_DIV_ID = KEIHOR.A_SOTI_ID AND ");
            br.append("   CENTER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            // 装置群ＣＤが条件として指定されている場合
            if (setupCondBO.isSotignCd()) {
                br.append(" AND TRUNC(CENTER.A_KIKI_CD/" + SOTIGN1 + ") = ? ");
            }
            // 装置種別群ＣＤが条件として指定されている場合
            if (setupCondBO.isSotisbtCd()) {
                br.append(" AND TRUNC(MOD(CENTER.A_KIKI_CD," + SOTIGN1 + " )/" + SOTIGN2 + ") = ? ");
            }
            br.append(" ) ");
        }

        return br;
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

        ResultNoticeInfoSetupCondBO param = (ResultNoticeInfoSetupCondBO)ibo;

        int index = 1;
        ps.setLong(index++, param.getNoticeInfoId());
        ps.setString(index++, new SimpleDateFormat("yyyyMMddHHmmss").format(param.getStartDt()));

        // 条件区分がビル別の場合
        if (param.getJokenKbn() == TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_BILL) {
            ps.setString(index++, param.getBillId());
        }

        // 条件区分が共通の場合
        if (param.getJokenKbn() == TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_COMMON) {
            // ビル資産管理会社ＣＤが条件として指定されている場合
            if (param.isBSisnkaiCd()) {
                ps.setInt(index++, param.getBSisnkaiCd());
            }
        }

        // 装置資産管理会社ＣＤが条件として指定されている場合
        if (param.isSSisnkaiCd()) {
            ps.setInt(index++, param.getSSisnkaiCd());
        }

        // 警報種別ＣＤが条件として指定されている場合
        if (param.isKeihousbtCd()) {
            ps.setInt(index++, param.getKeihousbtCd());
        }

        // 警報内容ＣＤが条件として指定されている場合
        if (param.isKeihouCd()) {
            ps.setInt(index++, param.getKeihouCd());
        }

        // 警報識別ＣＤが条件として指定されている場合
        if (param.isKeihoSibtCd()) {
            ps.setInt(index++, param.getKeihoSibtCd());
        }

        // 警報識別詳細ＣＤが条件として指定されている場合
        if (param.isKeihoSistCd()) {
            ps.setInt(index++, param.getKeihoSistCd());
        }

        // 検索パターンフラグが５（警報の指定なし）の場合
        if (param.getSrhPtnFlg() == NO_COND_ALARM) {
            // 装置群ＣＤが条件として指定されている場合
            if (param.isSotignCd()) {
                ps.setBigDecimal(index++, param.getSotignCd());
            }
            // 装置種別群ＣＤが条件として指定されている場合
            if (param.isSotisbtCd()) {
                ps.setBigDecimal(index++, param.getSotisbtCd());
            }
            // 装置群ＣＤが条件として指定されている場合
            if (param.isSotignCd()) {
                ps.setBigDecimal(index++, param.getSotignCd());
            }
            // 装置種別群ＣＤが条件として指定されている場合
            if (param.isSotisbtCd()) {
                ps.setBigDecimal(index++, param.getSotisbtCd());
            }
            // 装置群ＣＤが条件として指定されている場合
            if (param.isSotignCd()) {
                ps.setBigDecimal(index++, param.getSotignCd());
            }
            // 装置種別群ＣＤが条件として指定されている場合
            if (param.isSotisbtCd()) {
                ps.setBigDecimal(index++, param.getSotisbtCd());
            }
            // 装置群ＣＤが条件として指定されている場合
            if (param.isSotignCd()) {
                ps.setBigDecimal(index++, param.getSotignCd());
            }
            // 装置種別群ＣＤが条件として指定されている場合
            if (param.isSotisbtCd()) {
                ps.setBigDecimal(index++, param.getSotisbtCd());
            }
        } else {
        // 検索パターンフラグが５（警報の指定なし）以外の場合
            // 装置群ＣＤが条件として指定されている場合
            if (param.isSotignCd()) {
                ps.setBigDecimal(index++, param.getSotignCd());
            }
            // 装置種別群ＣＤが条件として指定されている場合
            if (param.isSotisbtCd()) {
                ps.setBigDecimal(index++, param.getSotisbtCd());
            }
        }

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
        ResultSetWrap wrap = new ResultSetWrap(rs);

        while (wrap.next()) {
            Map rsMap = new HashMap();
            String keihoId = String.valueOf(wrap.getLongClass("A_KEIHO_ID"));
            rsMap.put(keihoId, wrap.getLongClass("A_KEIHO_ID"));  // 警報ＩＤ
            list.add(rsMap);
        }
        return list;
    }
}

/*
 * $Log: SelectCommonNoticeInfoSetupCondDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */