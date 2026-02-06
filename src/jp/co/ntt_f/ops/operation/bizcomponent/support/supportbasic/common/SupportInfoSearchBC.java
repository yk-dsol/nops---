package jp.co.ntt_f.ops.operation.bizcomponent.support.supportbasic.common;

import java.sql.SQLException;
// CWK2-0105 SP, CWK2-0107 SP, CWK2-0108 SP 追加開始
import java.util.Collection;
import java.util.Iterator;
// CWK2-0105 SP, CWK2-0107 SP, CWK2-0108 SP 追加終了
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
// CWK2-0180 PT2 追加行
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CWK2-0105 SP, CWK2-0107 SP, CWK2-0108 SP 追加行
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComDBAccessBO;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComDBAccessDAO;
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
// CWK2-0105 SP, CWK2-0107 SP, CWK2-0108 SP 追加開始
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OpcHyoujiFlgConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
// CWK2-0105 SP, CWK2-0107 SP, CWK2-0108 SP 追加終了
import jp.co.ntt_f.ops.common.constants.TaiouJyoutaiCdConstants;
import jp.co.ntt_f.ops.common.constants.TaiouYusenCdConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
// CWK2-0105 SP, CWK2-0107 SP, CWK2-0108 SP 追加開始
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.common.util.db.OpcStateManager;
// CWK2-0105 SP, CWK2-0107 SP, CWK2-0108 SP 追加終了
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportInfoReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportInfoResBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportInfoSearchBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 対応情報検索のビジネスコンポーネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/03 CWK2-0146 SI3 SQL改善対応。
 *            2006/04/26 CWK2-0051 FC バグ対応。
 *            2006/04/28 CWK2-0016 SP バグ対応。
 *            2006/05/03 CWK2-0143 SP バグ対応。
 *            2006/05/15 CWK2-0105 SP, CWK2-0107 SP, CWK2-0108 SP 対応。
 *            2006/05/24 CWK2-0282 SI3 対応。
 *            2006/06/15 CWK2-0104 PT2 対応。
 *            2006/06/15 CWK2-0180 PT2 対応。
 *            2006/06/29 CWK2-0263 PT2 対応。
 *            2007/01/10 v2_2-32 変更。
 * 　  　　　 2008/05/21 故障管理ID:0000425 対応。
 *            2012/08/28 CWII-1547 SIバグ修正</p>
 * <p>Copyright(c) 2005,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝
 * @author 2006/04/03 中村 哲也 CWK2-0146 SI3 SQL改善対応
 * @author 2006/04/26 山中 泉 CWK2-0051 FC バグ対応
 * @author 2006/04/28 山中 泉 CWK2-0016 SP バグ対応
 * @author 2006/05/03 山中 泉 CWK2-0143 SP バグ対応
 * @author 2006/05/15 山中 泉 CWK2-0105 SP, CWK2-0107 SP, CWK2-0108 SP 対応
 * @author 2006/05/24 山中 泉 CWK2-0282 SI3 SQL改善
 * @author 2006/06/15 山口 優 CWK2-0104 PT2 SQL改善
 * @author 2006/06/29 山口 優 CWK2-0180 PT2 ＤＢタイムアウト値
 * @author 2006/06/29 武正 貴嗣 CWK2-0263 PT2 SQL改善
 * @author 2007/01/10 田中 正晃 v2_2-32 変更。
 * @author 2008/05/21 阿部 雄太 故障管理ID:0000425 対応
 * @author 2012/08/28 尹 喜眞 CWII-1547 SIバグ修正
 */
public class SupportInfoSearchBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportInfoSearchBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "対応情報取得共通処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SupportInfoSearchBC.class);

    // CWK2-0146 SI3 追加開始
    /**
     * ヒント句（INDEX:E_KTERM_KOAREA）です。
     */
    private static final String HINT_INDEX =
    // CWII-1547 SI 修正開始
                   //  "/*+ INDEX( E_KTERM_KOAREA E_KTERM_KOAREA_N1) */";
                    "/*+ NO_MARGE(E_KTERM_KOAREA) INDEX( E_KTERM_KOAREA E_KTERM_KOAREA_N1) */";
    // CWII-1547 SI 修正終了
    // CWK2-0146 SI3 追加終了

    // CWK2-0105 SP, CWK2-0107 SP, CWK2-0108 SP 追加開始
    /**
     * コード値です。
     */
    private static final String CODE_PROP = "1";

    /**
     * 汎用コードマスタが不正のエラーです。
     */
    private static final String MULTI_ERROR = "LZ00120";

    /**
     * デフォルト件数制限値です。
     */
    private static final int DEFAULT_LIMIT = 5000;
    // CWK2-0105 SP, CWK2-0107 SP, CWK2-0108 SP 追加終了

    // CWK2-0180 PT2 追加開始
    /**
     * タイムアウト時のダイアログメッセージIDです。
     */
    private static final String QUERY_TIMEOUT_MSG = "CZ00128";

    /**
     * タイムアウト時のログメッセージIDです。
     */
    private static final String QUERY_TIMEOUT_LOG = "LZ00121";

    /**
     * クエリタイムアウト取得キーです。
     */
    private static final String QUERY_TIMEOUT_KEY = "QUERY_TIMEOUT";
    // CWK2-0180 PT2 追加終了

    // CWK2-0104 PT2 追加開始
    /**
     * 資産管理会社個別設定の有無です。
     */
    private boolean sisnkaiKansiFlg = false;
    // CWK2-0104 PT2 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SupportInfoSearchBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
    throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("=> 対応情報検索処理 start");
        }

        // リクエストBOです。
        SupportInfoReqBO req = (SupportInfoReqBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        // レスポンスBOです。
        SupportInfoResBO res = new SupportInfoResBO(req);

        // Connection
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // CWK2-0180 PT2 追加開始
        // QueryTimeOut
        int queryTimeOut = ((Integer)context.get(QUERY_TIMEOUT_KEY)).intValue();
        // CWK2-0180 PT2 追加終了

        try {

            // CWK2-0105 SP, CWK2-0107 SP, CWK2-0108 SP 追加開始
            // 激甚フラグを取得する
            int gekijinFlg = OpcStateManager.getGekijinFlg(conn, req.getOpcSbtCd());
            // 激甚フラグが取得できなかった場合
            if (gekijinFlg == NullValueConstants.INT_NULL) {
                // 激甚フラグが取得できなかった場合のエラーメッセージの設定
                req.setDialogMessageId("CZ00102");
                req.setDialogMessage(MessageHandlerUtil.getMessage("CZ00102"));
                req.setProcessResult(ProcessResultConstants.ERROR);
                // レスポンスをコンテキストに登録
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, req);
                throw new EscapeBusinessComponentException();
            }
            // CWK2-0105 SP, CWK2-0107 SP, CWK2-0108 SP 追加終了

            // 個別監視フラグ未設定の場合、自動取得
            if (req.getKansiFlg() == NullValueConstants.INT_NULL) {

                SComDBAccessDAO dao = new SComDBAccessDAO();
                SComDBAccessBO bo = new SComDBAccessBO();

                // 個別監視フラグ検索用SQL文
                String sql = "SELECT A_KANSI_FLG "
                    + "FROM E_TERM WHERE "
                    + "A_TERM_ID = '" + req.getTermId() + "' "
                    + "AND A_USERKBN_CD = " + req.getUserKbnCd();

                bo.setSql(sql);

                // 検索処理実行
                dao.select(conn, bo);
                List tempResult = bo.getResultList();
                if (tempResult != null && !tempResult.isEmpty()) {
                    req.setKansiFlg(Integer.parseInt(((Map)tempResult.get(0)).get("A_KANSI_FLG").toString()));
                }

            }
            // 個別監視エリアの場合、ビルマスタとの結合の関係で、東西分けて検索します。
            if (req.getKansiFlg() != KansiFlagConstants.INDIVIDUAL) {
                req.setKansiFlg(KansiFlagConstants.BASIC);
            }

            // CWK2-0104 PT2 追加開始
            // 個別監視エリアの場合、資産管理会社個別設定の有無を取得します。
            if (req.getKansiFlg() == KansiFlagConstants.INDIVIDUAL) {
                // 資産管理会社個別設定の有無を取得します。
                StringBuffer sqlBuff = new StringBuffer();
                sqlBuff.append("SELECT COUNT(1) AS COUNT ");
                sqlBuff.append("  FROM E_TS_KAN_SET_SISN ");
                sqlBuff.append(" WHERE A_TERM_ID = '").append(req.getTermId()).append("' ");
                sqlBuff.append("   AND A_USERKBN_CD = ").append(req.getUserKbnCd()).append(" ");
                sqlBuff.append("   AND A_SETTEI_CD = 7");

                SComDBAccessBO bo = new SComDBAccessBO();
                bo.setSql(sqlBuff.toString());

                SComDBAccessDAO dao = new SComDBAccessDAO();

                // 検索処理実行
                dao.select(conn, bo);
                List result = bo.getResultList();
                if (result != null && !result.isEmpty()
                        && Integer.parseInt(((Map)result.get(0)).get("COUNT").toString()) > 0) {
                    sisnkaiKansiFlg = true;
                }
            }
            // CWK2-0104 PT2 追加終了

            // CWK2-0105SP, CWK2-0107SP, CWK2-0108SP 追加開始
            // 検索モードから件数取得かデータ取得か判断する
            if (req.getSearchMode() >= SupportInfoReqBO.SEARCH_COUNT_BASIC
                    && req.getSearchMode() <= SupportInfoReqBO.SEARCH_COUNT_SERACH) {

                // 汎用コードマスタから画面表示制限件数取得
                int limitCount = NullValueConstants.INT_NULL;
                try {
                    limitCount = Integer.parseInt(MultipurpCodeManager.getMultipurpCode(conn,
                            MultipurpCodeManager.DISP_LIMIT_COUNT,
                            CODE_PROP, MultipurpCodeManager.CODE_PROP1));
                    // 汎用コードマスタから取得した値が0以下ならばエラーログを出力し、デフォルト値を代入
                    if (limitCount <= 0) {
                        // エラーログ出力
                        WarningLogHelper logHelper = new WarningLogHelper();
                        logHelper.setExecutorName(FUNCTION_NAME);
                        logHelper.setUserId(req.getUserId());
                        logHelper.setMessageId(MULTI_ERROR);
                        logHelper.setMessageValues(new Object[]{MultipurpCodeManager.DISP_LIMIT_COUNT});
                        logHelper.writeLog();
                        // デフォルトで5000を入れる
                        limitCount = DEFAULT_LIMIT;
                    }
                } catch (NumberFormatException e) {
                    // エラーログ出力
                    WarningLogHelper logHelper = new WarningLogHelper();
                    logHelper.setExecutorName(FUNCTION_NAME);
                    logHelper.setUserId(req.getUserId());
                    logHelper.setMessageId(MULTI_ERROR);
                    logHelper.setMessageValues(new Object[]{MultipurpCodeManager.DISP_LIMIT_COUNT});
                    logHelper.writeLog();
                    // デフォルトで5000を入れる
                    limitCount = DEFAULT_LIMIT;
                }

                // 検索実行
                SupportBasicListDAO dao = new SupportBasicListDAO();
                // Where句をセットします
                setupWhere(dao, req);

                // CWK2-0180 PT2 追加開始
                // DBタイムアウト値をセットします
                dao.setQueryTimeOut(queryTimeOut);
                // CWK2-0180 PT2 追加終了

                // 情報一覧の件数を取得
                int count = dao.selectCount(conn, req);
                // 取得件数を設定
                res.setInfoListCount(count);
                res.setLimitCount(limitCount);

                // 対応情報一覧のカウントの場合
                if (req.getSearchMode() == SupportInfoReqBO.SEARCH_COUNT_BASIC
                        || req.getSearchMode() == SupportInfoReqBO.SEARCH_COUNT_OUTAREA) {

                    // 以下のどの条件にもあてはまらない場合はエリア取得処理は飛ばす
                    boolean areaFlg = false;
                    //監視エリア条件追加（基本監視エリア）
                    if (req.getKansiFlg() == KansiFlagConstants.BASIC) {
                        if ((req.getUserKbnCd() == UserDivCdConstants.RESCUE_TERMINAL_USER
                                || req.getUserKbnCd() == UserDivCdConstants.INFO_TERMINAL_USER
                                || req.getUserKbnCd() == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER)
                                && req.getSitenFlg() == 1) {
                            areaFlg = true;
                        }
                    } else {
                        if (req.getUserKbnCd() == UserDivCdConstants.MONITORING_TERMINAL_USER
                                || req.getUserKbnCd() == UserDivCdConstants.REGULATION_TERMINAL_USER) {
                            areaFlg = true;
                        } else if (req.getUserKbnCd() == UserDivCdConstants.RESCUE_TERMINAL_USER
                                || req.getUserKbnCd() == UserDivCdConstants.INFO_TERMINAL_USER
                                || req.getUserKbnCd() == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER) {
                            areaFlg = true;
                        } else if (req.getUserKbnCd() == UserDivCdConstants.CUSTOMER_USER) {
                            areaFlg = true;
                        }
                    }

                    if (areaFlg) {
                        // 対応基本情報エリア取得
                        SupportBasicAreaBO param = new SupportBasicAreaBO();
                        SupportBasicAreaDAO areaDao = new SupportBasicAreaDAO(req.getUserId());
                        param.setKansiFlg(req.getKansiFlg());
                        param.setUserKbnCd(req.getUserKbnCd());
                        param.setSitenFlg(req.getSitenFlg());
                        param.setTermId(req.getTermId());
                        param.setSearchMode(req.getSearchMode());
                        param.setGekijinFlg(gekijinFlg);
                        param.setOpcSbtCd(req.getOpcSbtCd());
                        Collection result = areaDao.select(conn, param);
                        Iterator it = result.iterator();
                        // ブロック支店CD
                        int sitenCd = NullValueConstants.INT_NULL;
                        boolean sitenFlg = true;
                        int eigyoCd = NullValueConstants.INT_NULL;
                        boolean eigyoFlg = true;
                        int scCd = NullValueConstants.INT_NULL;
                        boolean scFlg = true;

                        while (it.hasNext()) {
                            SupportBasicAreaBO row = (SupportBasicAreaBO) it.next();
                            if (sitenCd == NullValueConstants.INT_NULL) {
                                sitenCd = row.getSitenCd();
                            }
                            if (sitenCd != row.getSitenCd()) {
                                sitenFlg = false;
                            }
                            if (eigyoCd == NullValueConstants.INT_NULL) {
                                eigyoCd = row.getEigyoCd();
                            }
                            if (eigyoCd != row.getEigyoCd()) {
                                eigyoFlg = false;
                            }
                            if (scCd == NullValueConstants.INT_NULL) {
                                scCd = row.getScCd();
                            }
                            if (scCd != row.getScCd()) {
                                scFlg = false;
                            }
                        }
                        if (sitenFlg) {
                            res.setSitenCd(sitenCd);
                        }
                        if (eigyoFlg) {
                            res.setEigyoCd(eigyoCd);
                        }
                        if (scFlg) {
                            res.setScCd(scCd);
                        }
                    }
                }

                if (MHH.isDebug()) {
                    MHH.debug("エリア情報のうち一意のもののみ摘出");
                    MHH.debug("ブロック支店CD：" + res.getSitenCd());
                    MHH.debug("県域支店CD：" + res.getEigyoCd());
                    MHH.debug("サービスセンタCD：" + res.getScCd());
                }

                // 正常
                res.setProcessResult(ProcessResultConstants.NORMAL);
                if (MHH.isDebug()) {
                    MHH.debug("検索モード：" + req.getSearchMode());
                    MHH.debug("画面表示制限件数取得：" + res.getLimitCount());
                    MHH.debug("取得件数：" + res.getInfoListCount());
                }
                // コンテキストに登録します。
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
                return;
            }
            // CWK2-0105SP, CWK2-0107SP, CWK2-0108SP 追加終了

            // 検索実行
            SupportBasicListDAO dao = new SupportBasicListDAO();
            // Where句をセットします
            setupWhere(dao, req);
            // 暫定対応（⇒クライアント側でソートする方向）
            setupOrder(dao);

            // CWK2-0180 PT2 追加開始
            // DBタイムアウト値をセットします
            dao.setQueryTimeOut(queryTimeOut);
            // CWK2-0180 PT2 追加終了

            List result = (List) dao.select(conn, req);
            res.setBasicResultList(result);

            // 正常
            res.setProcessResult(ProcessResultConstants.NORMAL);
            // コンテキストに登録します。
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);

        } catch (SQLException sqle) {
            // CWK2-0180 PT2 追加開始
            if (sqle.getErrorCode() == 1013) {
                // エラーログ出力
                // 故障管理ID:0000425 変更開始
                //ErrorLogHelper logHelper = new ErrorLogHelper();
                WarningLogHelper logHelper = new WarningLogHelper();
                // 故障管理ID:0000425 変更終了
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setUserId(req.getUserId());
                logHelper.setMessageId(QUERY_TIMEOUT_LOG);
                logHelper.writeLog();
                // エラー電文
                res.setDialogMessageId(QUERY_TIMEOUT_MSG);
                res.setDialogMessage(MessageHandlerUtil.getMessage(QUERY_TIMEOUT_MSG));
                res.setProcessResult(ProcessResultConstants.ERROR);
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
                throw new EscapeBusinessComponentException();
            }
            // CWK2-0180 PT2 追加完了
            throw new BusinessComponentException(sqle.getMessage(), sqle);
        }

        if (MHH.isDebug()) {
            MHH.debug("=> 対応情報検索処理 end");
        }
    }

    /**
     * <p>[概 要] OR条件を追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param buf OR句を格納するStringBuffer
     * @param columnName 条件をセットするカラム名
     * @param str OR句に追加するString
     */
    private void appendOrCondition(StringBuffer buf, String columnName, String str) {
        if (str != null && str.length() > 0) {
            if (buf != null && buf.length() > 0) {
                buf.append(" OR ");
            }
            buf.append(columnName + " = '" + str + "'");
        }
    }

    /**
     * <p>[概 要] OR条件を追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param buf OR句を格納するStringBuffer
     * @param columnName 条件をセットするカラム名
     * @param val OR句に追加するint
     */
    private void appendOrCondition(StringBuffer buf, String columnName, int val) {
        if (val != NullValueConstants.INT_NULL) {
            if (buf != null && buf.length() > 0) {
                buf.append(" OR ");
            }
            buf.append(columnName + " = " + val);
        }
    }

    /**
     * <p>[概 要] パラメータvalを検査して検索条件が設定有無を返します。</p>
     * <p>[詳 細] 検索条件として何かがセットされていればtrueを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param val 対応情報検索条件
     * @return 検索条件設定有無フラグ
     */
    private boolean isSet(String val) {
        boolean result = false;
        if (val != null && val.trim().length() > 0) {
            result = true;
        }
        return result;
    }

    /**
     * <p>[概 要] パラメータvalを検査して検索条件が設定有無を返します。</p>
     * <p>[詳 細] 検索条件にNullValueConstants.INT_NULL以外が設定してある場合trueを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param val 対応情報検索条件
     * @return 検索条件設定有無フラグ
     */
    private boolean isSet(int val) {
        boolean result = false;
        if (val != NullValueConstants.INT_NULL) {
            result = true;
        }
        return result;
    }

    /**
     * <p>[概 要] 対応情報検索DAOにWHERE条件を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dao 対応情報検索データアクセスオブジェクト
     * @param reqBO 対応情報検索条件ビジネスオブジェクト
     */
    private void setupWhere(SupportBasicListDAO dao,
            SupportInfoReqBO reqBO) {

        // 検索条件ＢＯ
        SupportInfoSearchBO condition = reqBO.getSearchBO();

        // 東西OPC区分
        dao.addWhereAND("A.A_SITEN_CD IN "
                    + "(SELECT A_SITEN_CD FROM E_SITEN "
                    + "WHERE A_OPSSBT_CD = " + reqBO.getOpcSbtCd() + ")");

        // 検索モードにより、各条件を追加
        if (reqBO.getSearchMode() == SupportInfoReqBO.SEARCH_MODE_DETAIL) {

            long taiouId = (reqBO.getTaiouIdList())[0];
            dao.addWhereAND("A.A_TAIOU_ID = " + taiouId);
            // CWK2-0282 SI3 追加行
            condition.setTaiouId(taiouId);
            return;

        // CWK2-0105 SP, CWK2-0107 SP, CWK2-0108 SP 修正開始
//        } else if (reqBO.getSearchMode() == SupportInfoReqBO.SEARCH_MODE_BASIC) {
        } else if (reqBO.getSearchMode() == SupportInfoReqBO.SEARCH_MODE_BASIC
                || reqBO.getSearchMode() == SupportInfoReqBO.SEARCH_COUNT_BASIC) {
        // CWK2-0105 SP, CWK2-0107 SP, CWK2-0108 SP 修正終了
            // 検索モードが"対応情報一覧"の場合

            // 対応状態フラグに"未完了"を設定
            // CWK2-0263 PT2 修正開始
//          dao.addWhereAND("A.A_TAIOU_JYOUTAI <> " + TaiouJyoutaiCdConstants.FIN);
            dao.addWhereAND("A.A_TAIOU_JYOUTAI = " + TaiouJyoutaiCdConstants.YET
                  + " OR A.A_TAIOU_JYOUTAI = " + TaiouJyoutaiCdConstants.EXECUTING);
            // CWK2-0263 PT2 修正終了
            // CWK2-0016 SP 追加行
            dao.addWhereAND("A.A_OPC_HYOUJI_FLG = " + OpcHyoujiFlgConstants.HYOUJI);

            //監視エリア条件追加（基本監視エリア）
            if (reqBO.getKansiFlg() == KansiFlagConstants.BASIC) {
                if ((reqBO.getUserKbnCd() == UserDivCdConstants.RESCUE_TERMINAL_USER
                        || reqBO.getUserKbnCd() == UserDivCdConstants.INFO_TERMINAL_USER
                        || reqBO.getUserKbnCd() == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER)
                        && reqBO.getSitenFlg() == 1) {

                    dao.addWhereAND("(A.A_SITEN_CD IN "
                        + "(SELECT A_SITEN_CD FROM E_USER "
                        + "WHERE A_TERM_ID = '" + reqBO.getTermId() + "' "
                        + "AND A_USERKBN_CD = " + reqBO.getUserKbnCd() + " "
                        + "AND A_EIGYO_CD = 0 "
                        + "AND A_SC_CD = 0) "
                        + "OR A.A_EIGYO_CD IN "
                        + "(SELECT A_EIGYO_CD FROM E_USER "
                        + "WHERE A_TERM_ID = '" + reqBO.getTermId() + "' "
                        + "AND A_USERKBN_CD = " + reqBO.getUserKbnCd() + " "
                        + "AND A_EIGYO_CD > 0 "
                        + "AND A_SC_CD = 0) "
                        + "OR (A.A_SC_CD IS NULL AND A.A_EIGYO_CD IN "
                        + "(SELECT A_EIGYO_CD FROM E_USER "
                        + "WHERE A_TERM_ID = '" + reqBO.getTermId() + "' "
                        + "AND A_USERKBN_CD = " + reqBO.getUserKbnCd() + " "
                        + "AND A_EIGYO_CD > 0 "
                        + "AND A_SC_CD > 0)) "
                        + "OR A.A_SC_CD IN "
                        + "(SELECT A_SC_CD FROM E_USER "
                        + "WHERE A_TERM_ID = '" + reqBO.getTermId() + "' "
                        + "AND A_USERKBN_CD = " + reqBO.getUserKbnCd() + " "
                        + "AND A_EIGYO_CD > 0 "
                        + "AND A_SC_CD > 0))");
                }

            //監視エリア条件追加（個別監視エリア）
            } else {

                if (reqBO.getUserKbnCd() == UserDivCdConstants.MONITORING_TERMINAL_USER
                        || reqBO.getUserKbnCd() == UserDivCdConstants.REGULATION_TERMINAL_USER) {
                    // CWK2-0146 SI3 修正開始
//                    dao.addWhereAND("((A.A_SITEN_CD,A.A_EIGYO_CD,A.A_SC_CD,A.A_BILL_ID) IN "
//                            + "(SELECT A_SITEN_CD,A_EIGYO_CD,A_SC_CD,A_BILL_ID FROM E_KTERM_KOAREA "
//                            + "WHERE A_TERM_ID = '" + reqBO.getTermId() + "') "
//                            + "OR (A.A_SC_CD IS NULL AND (A.A_SITEN_CD,A.A_EIGYO_CD) IN "
//                            + "(SELECT A_SITEN_CD,A_EIGYO_CD FROM E_KTERM_KOAREA "
//                            + "WHERE A_TERM_ID = '" + reqBO.getTermId() + "')) "
//                            + "OR (A.A_BILL_ID IS NULL AND (A.A_SITEN_CD,A.A_EIGYO_CD,A.A_SC_CD) IN "
//                            + "(SELECT A_SITEN_CD,A_EIGYO_CD,A_SC_CD FROM E_KTERM_KOAREA "
//                            + "WHERE A_TERM_ID = '" + reqBO.getTermId() + "')))");

                    dao.addWhereAND("((A.A_SITEN_CD,A.A_EIGYO_CD,A.A_SC_CD,A.A_BILL_ID) IN "
                            + "(SELECT "
                            + HINT_INDEX
                            + " A_SITEN_CD,A_EIGYO_CD,A_SC_CD,A_BILL_ID FROM E_KTERM_KOAREA "
                            + "WHERE A_TERM_ID = '" + reqBO.getTermId() + "') "
                            + "OR (A.A_SC_CD IS NULL AND (A.A_SITEN_CD,A.A_EIGYO_CD) IN "
                            + "(SELECT "
                            + HINT_INDEX
                            + " A_SITEN_CD,A_EIGYO_CD FROM E_KTERM_KOAREA "
                            + "WHERE A_TERM_ID = '" + reqBO.getTermId() + "')) "
                            + "OR (A.A_BILL_ID IS NULL AND (A.A_SITEN_CD,A.A_EIGYO_CD,A.A_SC_CD) IN "
                            + "(SELECT "
                            + HINT_INDEX
                            + " A_SITEN_CD,A_EIGYO_CD,A_SC_CD FROM E_KTERM_KOAREA "
                            + "WHERE A_TERM_ID = '" + reqBO.getTermId() + "')))");
                    // CWK2-0146 SI3 修正終了

                } else if (reqBO.getUserKbnCd() == UserDivCdConstants.RESCUE_TERMINAL_USER
                        || reqBO.getUserKbnCd() == UserDivCdConstants.INFO_TERMINAL_USER
                        || reqBO.getUserKbnCd() == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER) {

                    dao.addWhereAND("((A.A_SITEN_CD,A.A_EIGYO_CD,A.A_SC_CD,A.A_BILL_ID) IN "
                            + "(SELECT A_SITEN_CD,A_EIGYO_CD,A_SC_CD,A_BILL_ID FROM E_TS_KOAREA "
                            + "WHERE A_TERM_ID = '" + reqBO.getTermId() + "' "
                            + "AND A_USERKBN_CD = " + reqBO.getUserKbnCd() + ") "
                            + "OR (A.A_SC_CD IS NULL AND (A.A_SITEN_CD,A.A_EIGYO_CD) IN "
                            + "(SELECT A_SITEN_CD,A_EIGYO_CD FROM E_TS_KOAREA "
                            + "WHERE A_TERM_ID = '" + reqBO.getTermId() + "' "
                            + "AND A_USERKBN_CD = " + reqBO.getUserKbnCd() + ")) "
                            + "OR (A.A_BILL_ID IS NULL AND (A.A_SITEN_CD,A.A_EIGYO_CD,A.A_SC_CD) IN "
                            + "(SELECT A_SITEN_CD,A_EIGYO_CD,A_SC_CD FROM E_TS_KOAREA "
                            + "WHERE A_TERM_ID = '" + reqBO.getTermId() + "' "
                            + "AND A_USERKBN_CD = " + reqBO.getUserKbnCd() + ")))");

                    // CWK2-0104 PT2 追加開始
                    if (sisnkaiKansiFlg) {
                        dao.addWhereAND("A.A_SISNKAI_SOTA_CD IN ("
                                + "SELECT A_SISNKAI_CD "
                                + "FROM E_TS_KAN_SET_SISN "
                                + "WHERE A_TERM_ID = '" + reqBO.getTermId() + "' "
                                + "AND A_USERKBN_CD = " + reqBO.getUserKbnCd() + " "
                                + "AND A_SETTEI_CD = 7)");
                        dao.addWhereAND("A.A_JOHOKBN_CD NOT IN (2, 4)");
                    }
                    // CWK2-0104 PT2 追加終了
                    // CWK2-0105 SP, CWK2-0107 SP, CWK2-0108 SP 削除開始
//                    dao.addWhereAND("(NOT EXISTS "
//                            + "(SELECT A_SISNKAI_CD FROM E_TS_KAKU_SET_SISN "
//                            + "WHERE A_TERM_ID = '" + reqBO.getTermId() + "' "
//                            + "AND A_USERKBN_CD = " + reqBO.getUserKbnCd() + " "
//                            + "AND A_SETTEI_CD = " + SetteiCdConstants.INDIVIDUAL + ") "
//                            + "OR A.A_KEIHO_SIBT_CD = " + KeihouSbtCdConstants.POWER_FAILURE + " "
//                            + "OR A.A_SISNKAI_SOTA_CD IS NULL "
//                            + "OR A.A_SISNKAI_SOTA_CD IN "
//                            + "(SELECT A_SISNKAI_CD FROM E_TS_KAKU_SET_SISN "
//                            + "WHERE A_TERM_ID = '" + reqBO.getTermId() + "' "
//                            + "AND A_USERKBN_CD = " + reqBO.getUserKbnCd() + " "
//                            + "AND A_SETTEI_CD = " + SetteiCdConstants.INDIVIDUAL + "))");
                    // CWK2-0105 SP, CWK2-0107 SP, CWK2-0108 SP 削除終了

                // CWK2-0105 SP, CWK2-0107 SP, CWK2-0108 SP 削除開始
//                } else if (reqBO.getUserKbnCd() == UserDivCdConstants.CUSTOMER_USER) {
//                    dao.addWhereAND("((A.A_SITEN_CD,A.A_EIGYO_CD,A.A_SC_CD,A.A_BILL_ID) IN "
//                            + "(SELECT A_SITEN_CD,A_EIGYO_CD,A_SC_CD,A_BILL_ID FROM E_OK_KOAREA "
//                            + "WHERE A_TERM_ID = '" + reqBO.getTermId() + "') "
//                            + "OR (A.A_SC_CD IS NULL AND (A.A_SITEN_CD,A.A_EIGYO_CD) IN "
//                            + "(SELECT A_SITEN_CD,A_EIGYO_CD FROM E_OK_KOAREA "
//                            + "WHERE A_TERM_ID = '" + reqBO.getTermId() + "')) "
//                            + "OR (A.A_BILL_ID IS NULL AND (A.A_SITEN_CD,A.A_EIGYO_CD,A.A_SC_CD) IN "
//                            + "(SELECT A_SITEN_CD,A_EIGYO_CD,A_SC_CD FROM E_OK_KOAREA "
//                            + "WHERE A_TERM_ID = '" + reqBO.getTermId() + "')))");
//
//                    dao.addWhereAND("(NOT EXISTS "
//                            + "(SELECT A_SISNKAI_CD FROM E_OK_KAN_SET_SISN "
//                            + "WHERE A_TERM_ID = '" + reqBO.getTermId() + "' "
//                            + "AND A_SETTEI_CD = " + SetteiCdConstants.INDIVIDUAL + ") "
//                            + "OR A.A_KEIHO_SIBT_CD = " + KeihouSbtCdConstants.POWER_FAILURE + " "
//                            + "OR A.A_SISNKAI_SOTA_CD IS NULL "
//                            + "OR A.A_SISNKAI_SOTA_CD IN "
//                            + "(SELECT A_SISNKAI_CD FROM E_OK_KAN_SET_SISN "
//                            + "WHERE A_TERM_ID = '" + reqBO.getTermId() + "' "
//                            + "AND A_SETTEI_CD = " + SetteiCdConstants.INDIVIDUAL + "))");
                // CWK2-0105 SP, CWK2-0107 SP, CWK2-0108 SP 削除終了
                }
            }

        // CWK2-0105 SP, CWK2-0107 SP, CWK2-0108 SP 修正開始
//        } else if (reqBO.getSearchMode() == SupportInfoReqBO.SEARCH_MODE_OUTAREA) {
        } else if (reqBO.getSearchMode() == SupportInfoReqBO.SEARCH_MODE_OUTAREA
                || reqBO.getSearchMode() == SupportInfoReqBO.SEARCH_COUNT_OUTAREA) {
        // CWK2-0105 SP, CWK2-0107 SP, CWK2-0108 SP 修正開始
            // 検索モードが"対応監視エリア外一覧"の場合は

            // 対応優先ＣＤに"重要"を設定
            dao.addWhereAND("A.A_TAIOU_YUSEN_CD = " + TaiouYusenCdConstants.IMPORTANT);
            // 対応状態フラグに"未完了"を設定
            // CWK2-0263 PT2 修正開始
//          dao.addWhereAND("A.A_TAIOU_JYOUTAI <> " + TaiouJyoutaiCdConstants.FIN);
            dao.addWhereAND("A.A_TAIOU_JYOUTAI = " + TaiouJyoutaiCdConstants.YET
                  + " OR A.A_TAIOU_JYOUTAI = " + TaiouJyoutaiCdConstants.EXECUTING);
            // CWK2-0263 PT2 修正終了

            //監視エリア条件追加（基本監視エリア）
            if ((reqBO.getUserKbnCd() == UserDivCdConstants.RESCUE_TERMINAL_USER
                    || reqBO.getUserKbnCd() == UserDivCdConstants.INFO_TERMINAL_USER
                    || reqBO.getUserKbnCd() == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER)
                    && reqBO.getSitenFlg() == 1) {

                dao.addWhereAND("(A.A_SITEN_CD IN "
                        + "(SELECT A_SITEN_CD FROM E_USER "
                        + "WHERE A_TERM_ID = '" + reqBO.getTermId() + "' "
                        + "AND A_USERKBN_CD = " + reqBO.getUserKbnCd() + " "
                        + "AND A_EIGYO_CD = 0 "
                        + "AND A_SC_CD = 0) "
                        + "OR A.A_EIGYO_CD IN "
                        + "(SELECT A_EIGYO_CD FROM E_USER "
                        + "WHERE A_TERM_ID = '" + reqBO.getTermId() + "' "
                        + "AND A_USERKBN_CD = " + reqBO.getUserKbnCd() + " "
                        + "AND A_EIGYO_CD > 0 "
                        + "AND A_SC_CD = 0) "
                        + "OR (A.A_SC_CD IS NULL AND A.A_EIGYO_CD IN "
                        + "(SELECT A_EIGYO_CD FROM E_USER "
                        + "WHERE A_TERM_ID = '" + reqBO.getTermId() + "' "
                        + "AND A_USERKBN_CD = " + reqBO.getUserKbnCd() + " "
                        + "AND A_EIGYO_CD > 0 "
                        + "AND A_SC_CD > 0)) "
                        + "OR A.A_SC_CD IN "
                        + "(SELECT A_SC_CD FROM E_USER "
                        + "WHERE A_TERM_ID = '" + reqBO.getTermId() + "' "
                        + "AND A_USERKBN_CD = " + reqBO.getUserKbnCd() + " "
                        + "AND A_EIGYO_CD > 0 "
                        + "AND A_SC_CD > 0))");
            }

            //監視エリア条件追加（個別監視エリア）
            if (reqBO.getKansiFlg() == KansiFlagConstants.INDIVIDUAL) {

                if (reqBO.getUserKbnCd() == UserDivCdConstants.MONITORING_TERMINAL_USER
                        || reqBO.getUserKbnCd() == UserDivCdConstants.REGULATION_TERMINAL_USER) {

                    // CWK2-0146 SI3 修正開始
//                    dao.addWhereAND("((A.A_SITEN_CD,A.A_EIGYO_CD,A.A_SC_CD,A.A_BILL_ID) NOT IN "
//                            + "(SELECT A_SITEN_CD,A_EIGYO_CD,A_SC_CD,A_BILL_ID FROM E_KTERM_KOAREA "
//                            + "WHERE A_TERM_ID = '" + reqBO.getTermId() + "'))");

                    dao.addWhereAND("((A.A_SITEN_CD,A.A_EIGYO_CD,A.A_SC_CD,A.A_BILL_ID) NOT IN "
                            + "(SELECT "
                            + HINT_INDEX
                            + " A_SITEN_CD,A_EIGYO_CD,A_SC_CD,A_BILL_ID FROM E_KTERM_KOAREA "
                            + "WHERE A_TERM_ID = '" + reqBO.getTermId() + "'))");
                    // CWK2-0146 SI3 修正終了

                } else if (reqBO.getUserKbnCd() == UserDivCdConstants.RESCUE_TERMINAL_USER
                        || reqBO.getUserKbnCd() == UserDivCdConstants.INFO_TERMINAL_USER
                        || reqBO.getUserKbnCd() == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER) {

                    // CWK2-0104 PT2 修正開始
//                    dao.addWhereAND("((A.A_SITEN_CD,A.A_EIGYO_CD,A.A_SC_CD,A.A_BILL_ID) NOT IN "
//                            + "(SELECT A_SITEN_CD,A_EIGYO_CD,A_SC_CD,A_BILL_ID FROM E_TS_KOAREA "
//                            + "WHERE A_TERM_ID = '" + reqBO.getTermId() + "' "
//                            + "AND A_USERKBN_CD = " + reqBO.getUserKbnCd() + "))");
                    if (sisnkaiKansiFlg) {
                        dao.addWhereAND("((A.A_SITEN_CD, A.A_EIGYO_CD, A.A_SC_CD, A.A_BILL_ID, A.A_SISNKAI_SOTA_CD) NOT IN ("
                                + "SELECT A.A_SITEN_CD, A.A_EIGYO_CD, A.A_SC_CD, A.A_BILL_ID, B.A_SISNKAI_CD "
                                + "FROM E_TS_KOAREA A, E_TS_KAN_SET_SISN B "
                                + "WHERE A.A_TERM_ID = B.A_TERM_ID AND A.A_USERKBN_CD = B.A_USERKBN_CD "
                                + "AND A.A_TERM_ID = '" + reqBO.getTermId() + "' "
                                + "AND A.A_USERKBN_CD = " + reqBO.getUserKbnCd() + " "
                                + "AND B.A_SETTEI_CD = 7)) OR A.A_JOHOKBN_CD NOT IN (1, 3)");
                    } else {
                        dao.addWhereAND("((A.A_SITEN_CD,A.A_EIGYO_CD,A.A_SC_CD,A.A_BILL_ID) NOT IN "
                                + "(SELECT A_SITEN_CD,A_EIGYO_CD,A_SC_CD,A_BILL_ID FROM E_TS_KOAREA "
                                + "WHERE A_TERM_ID = '" + reqBO.getTermId() + "' "
                                + "AND A_USERKBN_CD = " + reqBO.getUserKbnCd() + "))");
                    }
                    // CWK2-0104 PT2 修正終了

                    // CWK2-0105 SP, CWK2-0107 SP, CWK2-0108 SP 修正開始
//                    dao.addWhereAND("(NOT EXISTS "
//                            + "(SELECT A_SISNKAI_CD FROM E_TS_KAKU_SET_SISN "
//                            + "WHERE A_TERM_ID = '" + reqBO.getTermId() + "' "
//                            + "AND A_USERKBN_CD = " + reqBO.getUserKbnCd() + " "
//                            + "AND A_SETTEI_CD = " + SetteiCdConstants.INDIVIDUAL + ") "
//                            + "OR A.A_KEIHO_SIBT_CD = " + KeihouSbtCdConstants.POWER_FAILURE + " "
//                            + "OR A.A_SISNKAI_SOTA_CD IS NULL "
//                            + "OR A.A_SISNKAI_SOTA_CD IN "
//                            + "(SELECT A_SISNKAI_CD FROM E_TS_KAKU_SET_SISN "
//                            + "WHERE A_TERM_ID = '" + reqBO.getTermId() + "' "
//                            + "AND A_USERKBN_CD = " + reqBO.getUserKbnCd() + " "
//                            + "AND A_SETTEI_CD = " + SetteiCdConstants.INDIVIDUAL + "))");
//
//                } else if (reqBO.getUserKbnCd() == UserDivCdConstants.CUSTOMER_USER) {
//                    dao.addWhereAND("((A.A_SITEN_CD,A.A_EIGYO_CD,A.A_SC_CD,A.A_BILL_ID) NOT IN "
//                            + "(SELECT A_SITEN_CD,A_EIGYO_CD,A_SC_CD,A_BILL_ID FROM E_OK_KOAREA "
//                            + "WHERE A_TERM_ID = '" + reqBO.getTermId() + "'))");
//
//                    dao.addWhereAND("(NOT EXISTS "
//                            + "(SELECT A_SISNKAI_CD FROM E_OK_KAN_SET_SISN "
//                            + "WHERE A_TERM_ID = '" + reqBO.getTermId() + "' "
//                            + "AND A_SETTEI_CD = " + SetteiCdConstants.INDIVIDUAL + ") "
//                            + "OR A.A_KEIHO_SIBT_CD = " + KeihouSbtCdConstants.POWER_FAILURE + " "
//                            + "OR A.A_SISNKAI_SOTA_CD IS NULL "
//                            + "OR A.A_SISNKAI_SOTA_CD IN "
//                            + "(SELECT A_SISNKAI_CD FROM E_OK_KAN_SET_SISN "
//                            + "WHERE A_TERM_ID = '" + reqBO.getTermId() + "' "
//                            + "AND A_SETTEI_CD = " + SetteiCdConstants.INDIVIDUAL + "))");
                    // CWK2-0105 SP, CWK2-0107 SP, CWK2-0108 SP 修正終了
                }
            }

        // CWK2-0105 SP, CWK2-0107 SP, CWK2-0108 SP 修正開始
//        } else if (reqBO.getSearchMode() == SupportInfoReqBO.SEARCH_MODE_SERACH) {
        } else if (reqBO.getSearchMode() == SupportInfoReqBO.SEARCH_MODE_SERACH
                || reqBO.getSearchMode() == SupportInfoReqBO.SEARCH_COUNT_SERACH) {
        // CWK2-0105 SP, CWK2-0107 SP, CWK2-0108 SP 修正終了
            // 検索モードが"対応検索一覧"の場合は

            //監視エリア条件追加（基本監視エリア固定）
            if ((reqBO.getUserKbnCd() == UserDivCdConstants.RESCUE_TERMINAL_USER
                    || reqBO.getUserKbnCd() == UserDivCdConstants.INFO_TERMINAL_USER
                    || reqBO.getUserKbnCd() == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER)
                    && reqBO.getSitenFlg() == 1) {
                dao.addWhereAND("(A.A_SITEN_CD IN "
                        + "(SELECT A_SITEN_CD FROM E_USER "
                        + "WHERE A_TERM_ID = '" + reqBO.getTermId() + "' "
                        + "AND A_USERKBN_CD = " + reqBO.getUserKbnCd() + " "
                        + "AND A_EIGYO_CD = 0 "
                        + "AND A_SC_CD = 0) "
                        + "OR A.A_EIGYO_CD IN "
                        + "(SELECT A_EIGYO_CD FROM E_USER "
                        + "WHERE A_TERM_ID = '" + reqBO.getTermId() + "' "
                        + "AND A_USERKBN_CD = " + reqBO.getUserKbnCd() + " "
                        + "AND A_EIGYO_CD > 0 "
                        + "AND A_SC_CD = 0) "
                        + "OR (A.A_SC_CD IS NULL AND A.A_EIGYO_CD IN "
                        + "(SELECT A_EIGYO_CD FROM E_USER "
                        + "WHERE A_TERM_ID = '" + reqBO.getTermId() + "' "
                        + "AND A_USERKBN_CD = " + reqBO.getUserKbnCd() + " "
                        + "AND A_EIGYO_CD > 0 "
                        + "AND A_SC_CD > 0)) "
                        + "OR A.A_SC_CD IN "
                        + "(SELECT A_SC_CD FROM E_USER "
                        + "WHERE A_TERM_ID = '" + reqBO.getTermId() + "' "
                        + "AND A_USERKBN_CD = " + reqBO.getUserKbnCd() + " "
                        + "AND A_EIGYO_CD > 0 "
                        + "AND A_SC_CD > 0))");
            }

        }

        //１．対応番号
        // CWK2-0143 SP 修正開始
//        if (condition.getTaiouNo() != null && !condition.getTaiouNo().equals("")) {
//            dao.addWhereAND("A.A_TAIOU_NO LIKE '%" + condition.getTaiouNo() + "%'");
//        }
        if (condition.getTaiouNo() != null && !condition.getTaiouNo().equals("")) {
            if (condition.getTaiouNo().length() == 11) {
                dao.addWhereAND("A.A_TAIOU_NO = '" + condition.getTaiouNo() + "' ");
            } else {
                dao.addWhereAND("A.A_TAIOU_NO LIKE '%" + condition.getTaiouNo() + "%'");
            }
        }
        // CWK2-0143 SP 修正終了

        //２．情報種別コード
        StringBuffer taiouSbtCds = new StringBuffer();

        appendOrCondition(taiouSbtCds, "A.A_JOHOSBT_CD", condition.getTaiouSbtCd1());
        appendOrCondition(taiouSbtCds, "A.A_JOHOSBT_CD", condition.getTaiouSbtCd2());
        appendOrCondition(taiouSbtCds, "A.A_JOHOSBT_CD", condition.getTaiouSbtCd3());
        appendOrCondition(taiouSbtCds, "A.A_JOHOSBT_CD", condition.getTaiouSbtCd4());

        dao.addWhereAND(taiouSbtCds.toString());

        //３．対応状態コード
        StringBuffer taiouJotaiCds = new StringBuffer();

        appendOrCondition(taiouJotaiCds, "A.A_TAIOU_JYOUTAI", condition.getTaiouJotaiCd1());
        appendOrCondition(taiouJotaiCds, "A.A_TAIOU_JYOUTAI", condition.getTaiouJotaiCd2());
        appendOrCondition(taiouJotaiCds, "A.A_TAIOU_JYOUTAI", condition.getTaiouJotaiCd3());

        dao.addWhereAND(taiouJotaiCds.toString());

        //４．対応優先コード
        StringBuffer taiouYusenCds = new StringBuffer();

        appendOrCondition(taiouYusenCds, "A.A_TAIOU_YUSEN_CD", condition.getTaiouYusenCd1());
        appendOrCondition(taiouYusenCds, "A.A_TAIOU_YUSEN_CD", condition.getTaiouYusenCd2());
        appendOrCondition(taiouYusenCds, "A.A_TAIOU_YUSEN_CD", condition.getTaiouYusenCd3());

        dao.addWhereAND(taiouYusenCds.toString());

        //５．情報区分コード
        if (isSet(condition.getJohokbnCd())) {
            dao.addWhereAND("A.A_JOHOKBN_CD = " + condition.getJohokbnCd());
        }

        //６．ＳＣ引継フラグ
        if (isSet(condition.getScHikitugiFlg())) {
            dao.addWhereAND("A.A_SC_HIKITUGI_FLG = " + condition.getScHikitugiFlg());
        }

        //７．ブロック支店ＣＤ
        if (isSet(condition.getSitenCd())) {
            dao.addWhereAND("A.A_SITEN_CD = " + condition.getSitenCd());
        }

        //８．県域支店ＣＤ
        if (isSet(condition.getEigyoCd())) {
            dao.addWhereAND("A.A_EIGYO_CD = " + condition.getEigyoCd());
        }

        //９．サービスセンタＣＤ
        if (isSet(condition.getScCd())) {
            dao.addWhereAND("A.A_SC_CD = " + condition.getScCd());
        }

        //10．ビルＩＤ
        if (isSet(condition.getBillId())) {
            dao.addWhereAND("A.A_BILL_ID = '" + condition.getBillId() + "'");
        } else if (StringUtil.toNull(condition.getBillTaNm()) != null) {
            dao.addWhereAND("A.A_BILL_TA_NM like '%" + condition.getBillTaNm() + "%'");
        }

        //11．設置フロアＣＤ
        if (isSet(condition.getFloorCd())) {
            dao.addWhereAND("A.A_FLOOR_CD = " + condition.getFloorCd());
        } else if (StringUtil.toNull(condition.getFloorTaNm()) != null) {
            dao.addWhereAND("A.A_FLOOR_TA_NM like '%" + condition.getFloorTaNm() + "%'");
        }

        //12．監視装置ＩＤ
        if (isSet(condition.getSotiId())) {
            dao.addWhereAND("A.A_SOTI_ID = '" + condition.getSotiId() + "'");
        } else if (StringUtil.toNull(condition.getSotNm()) != null) {
            StringBuffer sotiNmWhere = new StringBuffer();

            appendOrCondition(sotiNmWhere, "A.A_TAIOU_SOT_NM like '%", condition.getSotNm() + "%'");
            appendOrCondition(sotiNmWhere, "A.A_SOT_NM2 like '%", condition.getSotNm() + '%');

            dao.addWhereAND(sotiNmWhere.toString());
        }

        //13．資産管理会社ＣＤ
        if (isSet(condition.getSisnkaiCd())) {
            dao.addWhereAND("A.A_SISNKAI_SOTA_CD = " + condition.getSisnkaiCd());
        } else if (StringUtil.toNull(condition.getSisnkaiTaNm()) != null) {
            // 資産管理会社ＣＤがNULLの場合は資産管理会社名称で検索する
            dao.addWhereAND("A.A_SISNKAI_TA_NM like '%" + condition.getSisnkaiTaNm() + "%'");
        }

        //14．資産管理事業者ＣＤ
        if (isSet(condition.getSisnjgshCd())) {
            dao.addWhereAND("A.A_SISNJGSH_CD = " + condition.getSisnjgshCd());
        } else if (StringUtil.toNull(condition.getSisnjgshNm()) != null) {
            // 資産管理事業者ＣＤがNULLの場合は資産管理事業所名称で検索する
            dao.addWhereAND("A.A_SISNJGSH_NM like '%" + condition.getSisnjgshNm() + "%'");
        }

        //15．警報種別ＣＤ
        StringBuffer seihoSbtCds = new StringBuffer();

        appendOrCondition(seihoSbtCds, "A.A_KEIHOUSBT_CD", condition.getKeihoSbtCd1());
        appendOrCondition(seihoSbtCds, "A.A_KEIHOUSBT_CD", condition.getKeihoSbtCd2());
        appendOrCondition(seihoSbtCds, "A.A_KEIHOUSBT_CD", condition.getKeihoSbtCd3());
        appendOrCondition(seihoSbtCds, "A.A_KEIHOUSBT_CD", condition.getKeihoSbtCd4());
        appendOrCondition(seihoSbtCds, "A.A_KEIHOUSBT_CD", condition.getKeihoSbtCd5());
        appendOrCondition(seihoSbtCds, "A.A_KEIHOUSBT_CD", condition.getKeihoSbtCd6());
        appendOrCondition(seihoSbtCds, "A.A_KEIHOUSBT_CD", condition.getKeihoSbtCd7());
        appendOrCondition(seihoSbtCds, "A.A_KEIHOUSBT_CD", condition.getKeihoSbtCd8());
        appendOrCondition(seihoSbtCds, "A.A_KEIHOUSBT_CD", condition.getKeihoSbtCd9());

        dao.addWhereAND(seihoSbtCds.toString());

        //16．対応分類コード
        if (isSet(condition.getTaioubunruiCd())) {
            dao.addWhereAND("A.A_TAIOUBUNRUI_CD =" + condition.getTaioubunruiCd());
        }

        //17．停電原因ＣＤ
        if (isSet(condition.getTidenGeinCd())) {
            dao.addWhereAND("A.A_TIDEN_GEIN_CD = " + condition.getTidenGeinCd());
        }

        //18．集計区分
        if (isSet(condition.getSyukeiKbn())) {
            dao.addWhereAND("A.A_SYUKEI_KBN = '" + condition.getSyukeiKbn() + "'");
        }

        //19．０報連絡状態ＣＤ
        if (isSet(condition.getZerohouCd())) {
            dao.addWhereAND("A.A_ZEROHOU_CD = " + condition.getZerohouCd());
        }

        //20．電力会社連絡状態ＣＤ
        if (isSet(condition.getRenDenCd())) {
            dao.addWhereAND("A.A_REN_DEN_CD = " + condition.getRenDenCd());
        }

        //21．駆付要請状態ＣＤ
        if (isSet(condition.getKaketukeReCd())) {
            dao.addWhereAND("A.A_KAKETUKE_RE_CD = " + condition.getKaketukeReCd());
        }

        //22．駆付状態ＣＤ
        if (isSet(condition.getKaketukeCd())) {
            dao.addWhereAND("A.A_KAKETUKE_CD = " + condition.getKaketukeCd());
        }

        //23．修理措置状態ＣＤ
        if (isSet(condition.getSyuuriCd())) {
            dao.addWhereAND("A.A_SYUURI_CD = " + condition.getSyuuriCd());
        }

        //24．終報連絡状態ＣＤ
        if (isSet(condition.getRenEndCd())) {
            dao.addWhereAND("A.A_REN_END_CD = " + condition.getRenEndCd());
        }

        //25．最終検査状態ＣＤ
        if (isSet(condition.getEknsaCd())) {
            dao.addWhereAND("A.A_EKNSA_CD = " + condition.getEknsaCd());
        }

        //26．警報発生日時
        if (condition.getKeihoHasseiDtSt() != null && !condition.getKeihoHasseiDtSt().equals(" 0:0")) {
            dao.addWhereAND("A.A_HATU_DT >= TO_DATE('"
                    + condition.getKeihoHasseiDtSt() + "','yyyy/mm/dd hh24:mi')");
        }
        if (condition.getKeihoHasseiDtEn() != null && !condition.getKeihoHasseiDtEn().equals(" 0:0")) {
            dao.addWhereAND("A.A_HATU_DT <= TO_DATE('"
                    + condition.getKeihoHasseiDtEn() + "','yyyy/mm/dd hh24:mi')");
        }

        //27．警報復旧日時
        if (condition.getKeihoHukkyuDtSt() != null && !condition.getKeihoHukkyuDtSt().equals(" 0:0")) {
            dao.addWhereAND("A.A_HUKU_DT >= TO_DATE('"
                    + condition.getKeihoHukkyuDtSt() + "','yyyy/mm/dd hh24:mi')");
        }
        if (condition.getKeihoHukkyuDtEd() != null && !condition.getKeihoHukkyuDtEd().equals(" 0:0")) {
            dao.addWhereAND("A.A_HUKU_DT <= TO_DATE('"
                    + condition.getKeihoHukkyuDtEd() + "','yyyy/mm/dd hh24:mi')");
        }
        // v2_2-32追加開始
        //28．ＯＰＣ表示フラグ
        if (isSet(condition.getOpcHyoji())) {
            dao.addWhereAND("A.A_OPC_HYOUJI_FLG = " + condition.getOpcHyoji());
        }
        // v2_2-32追加終了
    }

    /**
     * <p>[概 要] 昇順・降順を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dao データアクセスオブジェクト
     */
    private void setupOrder(SupportBasicListDAO dao) {

        StringBuffer order = new StringBuffer();

        /*
         * 対応情報一覧から呼ばれた場合
         * ＳＣ引継ぎ（昇順）、優先度（昇順）、発生日時（降順）、対応番号（降順）
         */
        // CWK2-0048 FC 削除行
//        order.append("A.A_SC_HIKITUGI_FLG ASC,");
        order.append("A.A_TAIOU_YUSEN_CD ASC,");
        order.append("A.A_HATU_DT DESC,");
        order.append("A.A_TAIOU_NO DESC ");

        dao.setOrderBy(order.toString());
    }

    /**
     * <p>[概 要] リストで渡って来た条件をIN句の中に追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName 条件をセットするカラム名
     * @param list 追加する条件
     * @return リストに追加する条件
     */
    private String appendListCondition(String columnName, String[] list) {

        if (list == null || list.length < 1) {
            return "";
        }

        // リストの内容が250件以上あった場合はORでつなぎます。
        StringBuffer buf = new StringBuffer();
        buf.append(columnName + " IN (");

        for (int i = 0; i < list.length; i++) {

            buf.append("'" + list[i] + "'");

            if (i != 0 && i % 248 == 0 && i != (list.length - 1)) {
                buf.append(") OR " + columnName + " IN (");
            } else if (i == (list.length - 1)) {
                buf.append(")");
            } else {
                buf.append(", ");
            }
        }

        return buf.toString();
    }

    /**
     * <p>[概 要] リストで渡って来た条件をNOTIN句の中に追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName 条件をセットするカラム名
     * @param list 追加する条件
     * @return リストに追加する条件
     */
    private String notAppendListCondition(String columnName, String[] list) {

        if (list == null || list.length < 1) {
            return "";
        }

        // リストの内容が250件以上あった場合はORでつなぎます。
        StringBuffer buf = new StringBuffer();
        buf.append(columnName + " NOT IN (");

        for (int i = 0; i < list.length; i++) {

            buf.append("'" + list[i] + "'");

            if (i != 0 && i % 248 == 0 && i != (list.length - 1)) {
                buf.append(") AND " + columnName + " NOT IN (");
            } else if (i == (list.length - 1)) {
                buf.append(")");
            } else {
                buf.append(", ");
            }
        }

        return buf.toString();
    }

    /**
     * <p>[概 要] リストで渡って来た条件をIN句の中に追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName 条件をセットするカラム名
     * @param list 追加する条件
     * @return リストに追加する条件
     */
    private String appendListCondition(String columnName, int[] list) {

        if (list == null || list.length < 1) {
            return "";
        }

        // リストの内容が250件以上あった場合はORでつなぎます。
        StringBuffer buf = new StringBuffer();
        buf.append(columnName + " IN (");

        for (int i = 0; i < list.length; i++) {

            buf.append(list[i]);

            if (i != 0 && i % 248 == 0 && i != (list.length - 1)) {
                buf.append(") OR " + columnName + " IN (");
            } else if (i == (list.length - 1)) {
                buf.append(")");
            } else {
                buf.append(", ");
            }
        }

        return buf.toString();
    }

    /**
     * <p>[概 要] リストで渡って来た条件をNOTIN句の中に追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName 条件をセットするカラム名
     * @param list 追加する条件
     * @return リストに追加する条件
     */
    private String notAppendListCondition(String columnName, int[] list) {

        if (list == null || list.length < 1) {
            return "";
        }

        // リストの内容が250件以上あった場合はORでつなぎます。
        StringBuffer buf = new StringBuffer();
        buf.append(columnName + " NOT IN (");

        for (int i = 0; i < list.length; i++) {

            buf.append(list[i]);

            if (i != 0 && i % 248 == 0 && i != (list.length - 1)) {
                buf.append(") AND " + columnName + " NOT IN (");
            } else if (i == (list.length - 1)) {
                buf.append(")");
            } else {
                buf.append(", ");
            }
        }

        return buf.toString();
    }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }
}

/*
 * $Log: SupportInfoSearchBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */