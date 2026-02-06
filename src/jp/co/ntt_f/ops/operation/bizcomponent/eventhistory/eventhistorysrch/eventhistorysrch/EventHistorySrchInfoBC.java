package jp.co.ntt_f.ops.operation.bizcomponent.eventhistory.eventhistorysrch.eventhistorysrch;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
// CWK2-0059MA 削除行
//import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.AbstractLogHelper;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
// CWK2-0059MA 削除開始
//import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComDBAccessBO;
//import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComDBAccessDAO;
// CWK2-0059MA 削除終了
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OracleErrCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.TcardUmFlgConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchDataBO;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchReqBO;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchResBO;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchTeisuuBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandler;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] イベント履歴検索条件設定のビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/02/09 CWK2-0069PT  対応。
 *            2006/05/22 CWK2-0109SP  対応。
 *            2006/06/28 CWK2-0175PT2 対応。
 *            2006/07/31 CWK2-0059MA  対応。
 *            2006/09/11 CWK2-0092FC2 対応。
 * 　  　　　 2008/05/21 故障管理ID:0000425 対応。
 * 　  　　　 2012/02/14 故障管理ID:0001405 対応。</p>
 * <p>Copyright(c) 2005,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝 初版
 * @author 2006/02/09 千葉 哲也 CWK2-0069PT  バグ修正
 * @author 2006/05/22 山口 優   CWK2-0109SP  画面表示件数閾値対応
 * @author 2006/06/28 山口 優   CWK2-0175PT2 ＤＢタイムアウト値
 * @author 2006/07/31 山口 優   CWK2-0059MA  5000件随時読込み対応
 * @author 2006/09/11 山口 優   CWK2-0092FC2 対応
 * @author 2008/05/21 阿部 雄太 故障管理ID:0000425 対応
 * @author 2012/02/14 方 頴慧 故障管理ID:0001405 対応
 */
public class EventHistorySrchInfoBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EventHistorySrchInfoBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(EventHistorySrchInfoBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "イベント履歴検索条件設定BC";

    // CWK2-0059MA 削除開始
//    /**
//     * ヒント句です。
//     */
//    private static final String HINT_SEL = DBUtil.createSelHint("", "EventHistorySrchInfoBC");
    // CWK2-0059MA 削除終了

    /**
     * 検索結果データ０件の場合のメッセージIDです。
     */
    private static final String DATA_ZERO_ERROR = "CZ00013";

    // CWK2-0109SP 追加開始
    /**
     * 汎用コードマスタ取得失敗時のメッセージIDです。
     */
    private static final String MULTIPURP_CODE_ERROR_MSG = "LZ00120";
    // CWK2-0109SP 追加終了

    /**
     * 最大検索可能件数です。
     */
    private int allMaxCount = 0;

    /**
     * 残り検索可能件数です。
     */
    private int leftCount = 0;

    /**
     * 合計件数です。
     */
    private int allCount = 0;

    // CWK2-0175PT2 追加開始
    /**
     * タイムアウト時のダイアログメッセージIDです。
     */
    private static final String QUERY_TIMEOUT_MSG = "CZ00128";

    /**
     * タイムアウト時のログメッセージIDです。
     */
    private static final String QUERY_TIMEOUT_LOG = "LZ00121";

    /**
     * コード値です。
     */
    private static final String CODE_PROP = "1";

    /**
     * ＤＢタイムアウト値です。
     */
    private int queryTimeOut = NullValueConstants.INT_NULL;
    // CWK2-0175PT2 追加終了

    // 故障管理ID:0001405 追加開始
    /**
     * 画面表示するために必要なデータの総件数です。
     */
    private int allDetailCount = 0;

    /**
     * 空メモリ不足と判断されたダイアログメッセージIDです(全国端末かつエリア未選択以外の場合用)。
     */
    private static final String FREEMEMORY_OVER_MSG = "CH00012";

    /**
     * 空メモリ不足と判断されたダイアログメッセージIDです(全国端末かつエリア未選択の場合用)。
     */
    private static final String ALLAREA_FREEMEMORY_OVER_MSG = "CH00014";

    /**
     * 空メモリ不足と判断されたログメッセージIDです。
     */
    private static final String FREEMEMORY_OVER_LOG = "LH00002";

    /**
     * 他端末がイベント履歴検索実施中ため、ロック取得できないと判断されたダイアログメッセージIDです。
     */
    private static final String LOCK_MSG = "CH00013";

    /**
     * 他端末がイベント履歴検索実施中ため、ロック取得できないと判断されたログメッセージIDです。
     */
    private static final String LOCK_LOG = "LH00003";

    /**
     * 空メモリチェック判断フラグです。
     */
    private boolean overMemoryFlg = false;
    // 故障管理ID:0001405 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public EventHistorySrchInfoBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        // 電文からリクエストBOを取得します
        EventHistorySrchReqBO req = (EventHistorySrchReqBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // レスポンスBO生成します。
        EventHistorySrchResBO res = new EventHistorySrchResBO(req);

        try {
            //コネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);
            // 合計件数を取得します。
            allCount = 0;

            // 検索方式を取得します。
            int srchKbn = req.getSrchKbn();

            // DB検索制限件数を設定します。
            leftCount = 0;

            // CWK2-0180 PT2, CWK2-0181 PT2, CWK2-0182 PT2, CWK2-0182 PT2 追加開始
            // DBタイムアウト値取得
            try {
                queryTimeOut = Integer.parseInt(MultipurpCodeManager.getMultipurpCode(
                        conn, MultipurpCodeManager.QUERY_TIMEOUT, CODE_PROP, MultipurpCodeManager.CODE_PROP1));
                // 汎用コードマスタから取得した値がマイナス値ならばエラーログを出力し、デフォルト値を代入
                if (queryTimeOut < 0) {
                    // エラーログ出力
                    WarningLogHelper logHelper = new WarningLogHelper();
                    logHelper.setExecutorName(FUNCTION_NAME);
                    logHelper.setUserId(req.getUserId());
                    logHelper.setMessageId(MULTIPURP_CODE_ERROR_MSG);
                    logHelper.setMessageValues(new Object[]{MultipurpCodeManager.QUERY_TIMEOUT});
                    logHelper.writeLog();
                    // デフォルトで0を入れる
                    queryTimeOut = 0;
                }
            } catch (NumberFormatException e) {
                // エラーログ出力
                WarningLogHelper logHelper = new WarningLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setUserId(req.getUserId());
                logHelper.setMessageId(MULTIPURP_CODE_ERROR_MSG);
                logHelper.setMessageValues(new Object[]{MultipurpCodeManager.QUERY_TIMEOUT});
                logHelper.writeLog();
                // デフォルトで0を入れる
                queryTimeOut = 0;
            }
            if (MHH.isDebug()) {
                MHH.debug("ＤＢタイムアウト値：" + queryTimeOut);
            }
            // CWK2-0180 PT2, CWK2-0181 PT2, CWK2-0182 PT2, CWK2-0182 PT2 追加終了

            // 件数カウント時
            if (srchKbn == EventHistorySrchReqBO.SEARCH_KBN_COUNT) {
                // CWK2-0059MA 修正開始
//                int iCntMax = req.getCountDataMax();
//                // 件数制御されていない時
//                if (iCntMax == NullValueConstants.INT_NULL) {
//                    // 汎用コードマスタから検索用の閾値を取得する。
//                    // CWK2-0109SP 修正開始
////                    iCntMax = setMaxSelCount(conn);
//                    iCntMax = setMultiCodeProp(context, conn, MultipurpCodeManager.EVENT_HISTORY_MAXDATA,
//                            EventHistorySrchResBO.SEARCH_DATA_MAX);
//                    // CWK2-0109SP 修正終了
//                    res.setCountDataMax(iCntMax);       // 最大検索件数
//                    if (req.getSrchCount() == 0) {
//                        req.setSrchCount(iCntMax + 1);  // 最大カウント件数
//                    }
//                }
//
//                // CWK2-0109SP 追加開始
//                int iCntLimit = req.getCountDispLimit();
//                // 件数制御されていない時
//                if (iCntLimit == NullValueConstants.INT_NULL) {
//                    // 汎用コードマスタから検索用閾値を取得する。
//                    iCntLimit = setMultiCodeProp(context, conn, MultipurpCodeManager.DISP_LIMIT_COUNT,
//                            EventHistorySrchResBO.DISP_LIMIT_CNT);
//                    res.setCountDispLimit(iCntLimit);
//                }
//                // CWK2-0109SP 追加終了
                //  故障管理ID:0001405 削除開始
                // 画面表示最大件数取得
                //int iCntMax = setMultiCodeProp(context, conn,
                //        MultipurpCodeManager.EVENT_HISTORY_MAXDATA, EventHistorySrchResBO.SEARCH_DATA_MAX);
                //res.setCountDataMax(iCntMax);       // 最大検索件数
                //if (req.getSrchCount() == 0) {
                //    req.setSrchCount(iCntMax + 1);  // 最大カウント件数
                //}
                //  故障管理ID:0001405 削除終了
                // 画面表示閾値取得
                int iCntLimit = setMultiCodeProp(context, conn,
                        MultipurpCodeManager.DISP_LIMIT_COUNT, EventHistorySrchResBO.DISP_LIMIT_CNT);
                res.setCountDispLimit(iCntLimit);
                // CWK2-0059MA 修正終了
                // 故障管理ID:0001405 修正開始
                // 取得件数の設定
                //allMaxCount = req.getSrchCount();
                //leftCount = allMaxCount;
                // 制限件数を設定
                allMaxCount = iCntLimit + 1;
                leftCount = allMaxCount;

                // 表示件数を取得します
                //getEventHistoryListCount(conn, res, req, leftCount, srchKbn);
                boolean isMemoryCheck = !getEventHistoryListCount(conn, res, req, leftCount, srchKbn);
                if (allCount != 0 && isMemoryCheck) {
                    // 画面表示するため、必要なデータ件数を取得する。
                    getEventHistoryListDetailCount(conn, res, req);
                    // 現時点サーバの空メモリチェックする。
                    overMemoryFlg = checkServerFreeMemory(conn, res, req, allDetailCount, context);
                }
                // サーバの空メモリが不足と判断された場合
                if (overMemoryFlg) {
                    // 件数カウント検索処理終了する
                    return;
                }
                // 故障管理ID:0001405 修正終了

            // 検索区分が明細検索の場合は実検索を行う
            } else if (srchKbn == EventHistorySrchReqBO.SEARCH_KBN_DETAIL) {

                // 故障管理ID:0001405 追加開始
                // イベント履歴検索排他処理を行う
                getEventHistorySrchLock(conn, req);
                // 全国端末かつエリア未選択された場合
                if (isAllAreasSrch(req)) {
                   // 空メモリチェック処理用検索件数を取得する
                    if (req.getCountDataMax() != NullValueConstants.INT_NULL) {
                        allDetailCount = req.getCountDataMax();
                    }
                    // 現時点サーバの空メモリチェックする
                    overMemoryFlg = checkServerFreeMemory(conn, res, req, allDetailCount, context);
                    // 空メモリ不足と判断する場合
                    if (overMemoryFlg) {
                        // 明細検索処理終了する
                        return;
                    }
                }
                // 故障管理ID:0001405 追加終了
                // システム警報試験情報の取得
                if (req.getSysAlarmSrchFlg()) {
                    setSysAlarmTestList(conn, res, req, leftCount, srchKbn);
                }

                // 操作履歴情報の取得
                if (req.getEventSrchFlg()) {
                    // 機能起動、データ操作、警報確認
                    setEventHistoryList(conn, res, req, leftCount, srchKbn);
                }

                // 遠隔制御情報の取得
                if (req.getRemoteSrchFlg()) {
                    // 検索タイプ
                    String remoteType = req.getRemoteSrchType();
                    if (remoteType != null && remoteType.length() > 0) {
                        if (remoteType.equals(EventHistorySrchTeisuuBO.GENERAL_CONTROL)) {
                            // 一般遠隔制御情報
                            setGeneralRemoteList(conn, res, req, leftCount, srchKbn);
                        } else if (remoteType.equals(EventHistorySrchTeisuuBO.MACS_CONTROL)) {
                            // MACS制御情報
                            setMACSControlList(conn, res, req, leftCount, srchKbn);
                        }
                    } else {
                        // 一般遠隔制御情報
                        setGeneralRemoteList(conn, res, req, leftCount, srchKbn);

                        // MACS制御情報
                        setMACSControlList(conn, res, req, leftCount, srchKbn);
                    }
                }

                // 連絡・情報配信情報の取得
                if (req.getContactSrchFlg()) {
                    setContactHistoryList(conn, res, req, leftCount, srchKbn);
                }

                // 警報履歴情報の取得
                if (req.getAlarmSrchFlg()) {
                    // 警報履歴情報
                    if (req.getTroubleSrchFlg() || req.getTeiDenSrchFlg() || req.getSikiSrchFlg()
                            || req.getCommErrSrchFlg() || req.getTestSrchFlg()) {
                        setAlarmHistoryList(conn, res, req, leftCount, srchKbn);
                    }
                    // 診断情報が選択されている
                    if (req.getSindanSrchFlg()) {
                        setSindanInfoList(conn, res, req, leftCount, srchKbn);
                    }
                    // 試験情報：試験情報が選択されている
                    if (req.getTestSrchFlg()) {
                        setAlarmMaskRList(conn, res, req, leftCount, srchKbn);
                    }
                }

                // 対応履歴情報の取得
                if (req.getTaiouSrchFlg()) {
                    // 中区分を調べます
                    String taiouMType = req.getTaiouMSrchType();
                    if (taiouMType != null && taiouMType.length() > 0) {

                        // 対応基本情報を検索します。
                        if (taiouMType.equals(EventHistorySrchTeisuuBO.BASIC_AND_HIST)
                                || taiouMType.equals(EventHistorySrchTeisuuBO.SUPPORT_BASIC)) {
                            // 対応基本情報
                            setSupportBasicList(conn, res, req, leftCount, srchKbn);
                        }

                        // 対応履歴情報を検索します。
                        if (taiouMType.equals(EventHistorySrchTeisuuBO.SUPPORT_HIST)) {

                            // 対応履歴情報
                            setSupportHistoryList(conn, res, req, leftCount, srchKbn);
                        }

                        // 対応基本＋対応履歴を検索します。
                        if (taiouMType.equals(EventHistorySrchTeisuuBO.BASIC_AND_HIST)) {
                            // 対応基本＋対応履歴
                            setSupportBasicHistoryList(conn, res, req, leftCount, srchKbn);
                        }

                        // 対応アラーム通知を検索します。
                        if (taiouMType.equals(EventHistorySrchTeisuuBO.ALARM_NOTICE)) {
                            // アラーム通知
                            setAlarmeNotificationList(conn, res, req, leftCount, srchKbn);
                        }
                    } else {
                        // アラーム通知
                        setAlarmeNotificationList(conn, res, req, leftCount, srchKbn);
                        // 対応基本情報
                        setSupportBasicList(conn, res, req, leftCount, srchKbn);
                        // 対応履歴情報
                        setSupportHistoryList(conn, res, req, leftCount, srchKbn);
                    }
                }
            }

            // 合計件数をセットします。
            res.setCount(allCount);

            if (allCount == 0) {
                // 件数０件エラー
                res.setDialogMessageId(DATA_ZERO_ERROR);
                res.setDialogMessage(MessageHandlerUtil.getMessage(DATA_ZERO_ERROR));
                res.setProcessResult(ProcessResultConstants.ERROR);
            } else {
                // 結果正常
                res.setProcessResult(ProcessResultConstants.NORMAL);
            }

        } catch (EscapeBusinessComponentException e) {
            throw e;
        // CWK2-0175PT2 追加開始
        } catch (SQLException sqle) {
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
            // 故障管理ID:0001405 修正開始
            //}
            } else if (sqle.getErrorCode() ==  OracleErrCdConstants.ORA_00054) {
                InformationLogHelper logHelper = new InformationLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setUserId(req.getUserId());
                logHelper.setMessageId(LOCK_LOG);
                logHelper.writeLog();
                // エラー電文
                res.setDialogMessageId(LOCK_MSG);
                res.setDialogMessage(MessageHandlerUtil.getMessage(LOCK_MSG));
                res.setProcessResult(ProcessResultConstants.ERROR);
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
                throw new EscapeBusinessComponentException();
            }
            // 故障管理ID:0001405 修正終了
            throw new BusinessComponentException(sqle.getMessage(), sqle);
        // CWK2-0175PT2 追加完了
        } catch (Exception e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } finally {
            context.put(ICsMessage.REQUEST_MESSAGE_KEY, req);
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
        }
    }

    /**
     * <p>[概 要] イベント履歴一覧画面表示時の件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param req リクエストメッセージオブジェクト
     * @param res 返却用メッセージオブジェクト
     * @param srchMaxCount 検索制限件数
     * @param srchKbn 検索区分
     * @return 件数オーバーの有無
     * @throws SQLException DB操作失敗時
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private boolean getEventHistoryListCount(DBConnection conn, EventHistorySrchResBO res,
            EventHistorySrchReqBO req, int srchMaxCount, int srchKbn)
            throws SQLException, EscapeBusinessComponentException {

        boolean blnCountOver = false;

        // システム警報試験情報の取得
        if (req.getSysAlarmSrchFlg()) {
            setSysAlarmTestList(conn, res, req, leftCount, srchKbn);
            // 件数オーバー時は処理終了
            if (allMaxCount <= allCount) {
                blnCountOver = true;
            }
        }

        // 操作履歴情報の取得
        if (req.getEventSrchFlg()) {
            // 機能起動、データ操作、警報確認
            setEventHistoryList(conn, res, req, leftCount, srchKbn);
        }

        // 遠隔制御情報の取得
        if (req.getRemoteSrchFlg()) {
            // 検索タイプ
            String remoteType = req.getRemoteSrchType();
            if (remoteType != null && remoteType.length() > 0) {
                if (remoteType.equals(EventHistorySrchTeisuuBO.GENERAL_CONTROL)) {
                    // 一般遠隔制御情報
                    setGeneralRemoteList(conn, res, req, leftCount, srchKbn);
                    // 件数オーバー時は処理終了
                    if (allMaxCount <= allCount) {
                        blnCountOver = true;
                    }
                } else if (remoteType.equals(EventHistorySrchTeisuuBO.MACS_CONTROL)) {
                    // MACS制御情報
                    setMACSControlList(conn, res, req, leftCount, srchKbn);
                    // 件数オーバー時は処理終了
                    if (allMaxCount <= allCount) {
                        blnCountOver = true;
                    }
                }
            } else {
                // 一般遠隔制御情報
                setGeneralRemoteList(conn, res, req, leftCount, srchKbn);
                // 件数オーバー時は処理終了
                if (allMaxCount <= allCount) {
                    blnCountOver = true;
                }
                // MACS制御情報
                setMACSControlList(conn, res, req, leftCount, srchKbn);
                // 件数オーバー時は処理終了
                if (allMaxCount <= allCount) {
                    blnCountOver = true;
                }
            }
        }

        // 連絡・情報配信情報の取得
        if (req.getContactSrchFlg()) {
            setContactHistoryList(conn, res, req, leftCount, srchKbn);
            // 件数オーバー時は処理終了
            if (allMaxCount <= allCount) {
                blnCountOver = true;
            }
        }

        // 警報履歴情報の取得
        if (req.getAlarmSrchFlg()) {
            // 警報履歴情報
            if (req.getTroubleSrchFlg() || req.getTeiDenSrchFlg() || req.getSikiSrchFlg()
                    || req.getCommErrSrchFlg() || req.getTestSrchFlg()) {
                setAlarmHistoryList(conn, res, req, leftCount, srchKbn);
                // 件数オーバー時は処理終了
                if (allMaxCount <= allCount) {
                    blnCountOver = true;
                }
            }
            // 診断情報が選択されている
            if (req.getSindanSrchFlg()) {
                setSindanInfoList(conn, res, req, leftCount, srchKbn);
                // 件数オーバー時は処理終了
                if (allMaxCount <= allCount) {
                    blnCountOver = true;
                }
            }
            // 試験情報：試験情報が選択されている
            if (req.getTestSrchFlg()) {
                setAlarmMaskRList(conn, res, req, leftCount, srchKbn);
                // 件数オーバー時は処理終了
                if (allMaxCount <= allCount) {
                    blnCountOver = true;
                }
            }
        }

        // 対応履歴情報の取得
        if (req.getTaiouSrchFlg()) {
            // 中区分を調べます
            String taiouMType = req.getTaiouMSrchType();
            if (taiouMType != null && taiouMType.length() > 0) {

                // 対応基本情報を検索します。
                if (taiouMType.equals(EventHistorySrchTeisuuBO.BASIC_AND_HIST)
                        || taiouMType.equals(EventHistorySrchTeisuuBO.SUPPORT_BASIC)) {
                    // 対応基本情報
                    setSupportBasicList(conn, res, req, leftCount, srchKbn);
                    // 件数オーバー時は処理終了
                    if (allMaxCount <= allCount) {
                        blnCountOver = true;
                    }
                }

                // 対応履歴情報を検索します。
                if (taiouMType.equals(EventHistorySrchTeisuuBO.SUPPORT_HIST)) {
                    // 対応履歴情報
                    setSupportHistoryList(conn, res, req, leftCount, srchKbn);
                    // 件数オーバー時は処理終了
                    if (allMaxCount <= allCount) {
                        blnCountOver = true;
                    }
                }

                // 対応基本＋対応履歴情報を検索します。
                if (taiouMType.equals(EventHistorySrchTeisuuBO.BASIC_AND_HIST)) {
                    // 対応基本＋対応履歴情報
                    setSupportBasicHistoryList(conn, res, req, leftCount, srchKbn);
                    // 件数オーバー時は処理終了
                    if (allMaxCount <= allCount) {
                        blnCountOver = true;
                    }
                }

                // 対応アラーム通知を検索します。
                if (taiouMType.equals(EventHistorySrchTeisuuBO.ALARM_NOTICE)) {
                    // アラーム通知
                    setAlarmeNotificationList(conn, res, req, leftCount, srchKbn);
                    // 件数オーバー時は処理終了
                    if (allMaxCount <= allCount) {
                        blnCountOver = true;
                    }
                }
            } else {
                // アラーム通知
                setAlarmeNotificationList(conn, res, req, leftCount, srchKbn);
                // 件数オーバー時は処理終了
                if (allMaxCount <= allCount) {
                    blnCountOver = true;
                }
                // 対応基本情報
                setSupportBasicList(conn, res, req, leftCount, srchKbn);
                // 件数オーバー時は処理終了
                if (allMaxCount <= allCount) {
                    blnCountOver = true;
                }
                // 対応履歴情報
                setSupportHistoryList(conn, res, req, leftCount, srchKbn);
                // 件数オーバー時は処理終了
                if (allMaxCount <= allCount) {
                    blnCountOver = true;
                }
            }
        }
        return blnCountOver;
    }

    /**
     * <p>[概 要] イベント履歴一覧画面表示必要なデータ総件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 故障管理ID:0001405 新規</p>
     * @param conn コネクションオブジェクト
     * @param req リクエストメッセージオブジェクト
     * @param res 返却用メッセージオブジェクト
     * @throws SQLException DB操作失敗時
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void getEventHistoryListDetailCount(DBConnection conn, EventHistorySrchResBO res,
            EventHistorySrchReqBO req)
            throws SQLException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("画面表示必要なデータ総件数を取得する");
        }
        // 検索用ＤＡＯを生成する。
        EventHistorySrchDataCountForMemoryDAO evtSrhDAO = new EventHistorySrchDataCountForMemoryDAO();
        // DBタイムアウト値を設定する。
        evtSrhDAO.setQueryTimeOut(queryTimeOut);
        if (MHH.isDebug()) {
            MHH.debug("setQueryTimeOut：" + queryTimeOut);
        }
        // システム警報試験情報の取得
        if (req.getSysAlarmSrchFlg()) {
            allDetailCount += evtSrhDAO.getSysAlarmTestListCount(conn, req);
        }

        // 操作履歴情報の取得
        if (req.getEventSrchFlg()) {
            // 機能起動、データ操作、警報確認
            allDetailCount += evtSrhDAO.getEventHistoryListCount(conn, req);
        }

        // 遠隔制御情報の取得
        if (req.getRemoteSrchFlg()) {
            // 検索タイプ
            String remoteType = req.getRemoteSrchType();
            if (remoteType != null && remoteType.length() > 0) {
                if (remoteType.equals(EventHistorySrchTeisuuBO.GENERAL_CONTROL)) {
                    // 一般遠隔制御情報
                    allDetailCount += evtSrhDAO.getGeneralRemoteListCount(conn, req);

                } else if (remoteType.equals(EventHistorySrchTeisuuBO.MACS_CONTROL)) {
                    // MACS制御情報
                    allDetailCount += evtSrhDAO.getMACSControlListCount(conn, req);
                }
            } else {
                // 一般遠隔制御情報
                allDetailCount += evtSrhDAO.getGeneralRemoteListCount(conn, req);
                // MACS制御情報
                allDetailCount += evtSrhDAO.getMACSControlListCount(conn, req);
            }
        }

        // 連絡・情報配信情報の取得
        if (req.getContactSrchFlg()) {
            allDetailCount += evtSrhDAO.getContactHistoryListCount(conn, req);
        }

        // 警報履歴情報の取得
        if (req.getAlarmSrchFlg()) {
            // 警報履歴情報
            if (req.getTroubleSrchFlg() || req.getTeiDenSrchFlg() || req.getSikiSrchFlg()
                    || req.getCommErrSrchFlg() || req.getTestSrchFlg()) {
                allDetailCount += evtSrhDAO.getAlarmHistoryListCount(conn, req);
            }
            // 診断情報が選択されている
            if (req.getSindanSrchFlg()) {
                allDetailCount += evtSrhDAO.getSindanInfoListCount(conn, req);
            }
            // 試験情報：試験情報が選択されている
            if (req.getTestSrchFlg()) {
                allDetailCount += evtSrhDAO.getAlarmMaskRListCount(conn, req);
            }
        }

        // 対応履歴情報の取得
        if (req.getTaiouSrchFlg()) {
            // 中区分を調べます
            String taiouMType = req.getTaiouMSrchType();
            if (taiouMType != null && taiouMType.length() > 0) {

                // 対応基本情報を検索します。
                if (taiouMType.equals(EventHistorySrchTeisuuBO.BASIC_AND_HIST)
                        || taiouMType.equals(EventHistorySrchTeisuuBO.SUPPORT_BASIC)) {
                    // 対応基本情報
                    allDetailCount += evtSrhDAO.getSupportBasicListCount(conn, req);
                }

                // 対応履歴情報を検索します。
                if (taiouMType.equals(EventHistorySrchTeisuuBO.SUPPORT_HIST)) {
                    // 対応履歴情報
                    allDetailCount += evtSrhDAO.getSupportHistoryListCount(conn, req);
                }

                // 対応基本＋対応履歴情報を検索します。
                if (taiouMType.equals(EventHistorySrchTeisuuBO.BASIC_AND_HIST)) {
                    // 対応基本＋対応履歴情報
                    allDetailCount += evtSrhDAO.getSupportBasicHistoryListCount(conn, req);
                }

                // 対応アラーム通知を検索します。
                if (taiouMType.equals(EventHistorySrchTeisuuBO.ALARM_NOTICE)) {
                    // アラーム通知
                    allDetailCount += evtSrhDAO.getAlarmeNotificationListCount(conn, req);
                }
            } else {
                // アラーム通知
                allDetailCount += evtSrhDAO.getAlarmeNotificationListCount(conn, req);

                // 対応基本情報
                allDetailCount += evtSrhDAO.getSupportBasicListCount(conn, req);
                // 対応履歴情報
                allDetailCount += evtSrhDAO.getSupportHistoryListCount(conn, req);
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("画面表示必要なデータ総件数：" + allDetailCount);
        }
        // 画面表示必要なデータ総件数を応答電文に設定する。
        res.setCountDataMax(allDetailCount);
    }

    /**
     * <p>[概 要] システム警報試験リストを返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param req リクエストメッセージオブジェクト
     * @param res 返却用メッセージオブジェクト
     * @param srchMaxCount 検索制限件数
     * @param srchKbn 検索区分
     * @throws SQLException DB操作失敗時
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void setSysAlarmTestList(DBConnection conn, EventHistorySrchResBO res,
            EventHistorySrchReqBO req, int srchMaxCount, int srchKbn)
            throws SQLException, EscapeBusinessComponentException {

        int recCount = 0;
        List resultList = null;
        // CWK2-0175PT2 追加開始
        EventHistorySrchDataGetDAO evtSrhGtDAO = new EventHistorySrchDataGetDAO();
        evtSrhGtDAO.setQueryTimeOut(queryTimeOut);
        if (MHH.isDebug()) {
            MHH.debug("setQueryTimeOut：" + queryTimeOut);
        }
        // CWK2-0175PT2 追加終了
        // 件数取得時
        if (srchKbn == EventHistorySrchReqBO.SEARCH_KBN_COUNT) {
            // 件数を取得します。
            // CWK2-0175PT2 修正行
//            recCount = (new EventHistorySrchDataGetDAO()).getSysAlarmTestListCount(conn, req, srchMaxCount);
            recCount = evtSrhGtDAO.getSysAlarmTestListCount(conn, req, srchMaxCount);
        } else {
            // システム警報試験リストを取得します。
            // CWK2-0175PT2 修正行
//            resultList = (new EventHistorySrchDataGetDAO()).getSysAlarmTestList(conn, req, srchMaxCount);
            resultList = evtSrhGtDAO.getSysAlarmTestList(conn, req, srchMaxCount);
        }

        // 検索可能件数の設定
        setSearchCnt(resultList, recCount, srchKbn);

        res.setSystemAlarmTestList(resultList);
    }

    /**
     * <p>[概 要] 操作履歴情報リストを返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param req リクエストメッセージオブジェクト
     * @param res 返却用メッセージオブジェクト
     * @param srchMaxCount 検索制限件数
     * @param srchKbn 検索区分
     * @throws SQLException DB操作失敗時
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void setEventHistoryList(DBConnection conn, EventHistorySrchResBO res,
            EventHistorySrchReqBO req, int srchMaxCount, int srchKbn)
            throws SQLException, EscapeBusinessComponentException {

        int recCount = 0;
        List resultList = null;
        // CWK2-0175PT2 追加開始
        EventHistorySrchDataGetDAO evtSrhGtDAO = new EventHistorySrchDataGetDAO();
        evtSrhGtDAO.setQueryTimeOut(queryTimeOut);
        if (MHH.isDebug()) {
            MHH.debug("setQueryTimeOut：" + queryTimeOut);
        }
        // CWK2-0175PT2 追加終了
        // 件数取得時
        if (srchKbn == EventHistorySrchReqBO.SEARCH_KBN_COUNT) {
            // 操作履歴情報リストを取得します。
            // CWK2-0175PT2 修正行
//            recCount = (new EventHistorySrchDataGetDAO()).getEventHistoryListCount(conn, req, srchMaxCount);
            recCount = evtSrhGtDAO.getEventHistoryListCount(conn, req, srchMaxCount);
        } else {
            // 操作履歴情報リストを取得します。
            // CWK2-0175PT2 修正行
//            resultList = (new EventHistorySrchDataGetDAO()).getEventHistoryList(conn, req, srchMaxCount);
            resultList = evtSrhGtDAO.getEventHistoryList(conn, req, srchMaxCount);
        }

        // 検索可能件数の設定
        setSearchCnt(resultList, recCount, srchKbn);

        res.setEventHistoryList(resultList);
    }

    /**
     * <p>[概 要] 警報確認情報リストを返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param req リクエストメッセージオブジェクト
     * @param res 返却用メッセージオブジェクト
     * @param srchMaxCount 検索制限件数
     * @param srchKbn 検索区分
     * @throws SQLException DB操作失敗時
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * TODO 警報の性能測定で問題ないようであれば不要なので削除 01/13
     */
    private void setAlarmConfirmEventList(DBConnection conn, EventHistorySrchResBO res,
            EventHistorySrchReqBO req, int srchMaxCount, int srchKbn)
            throws SQLException, EscapeBusinessComponentException {

        int recCount = 0;
        List resultList = null;
        // CWK2-0175PT2 追加開始
        EventHistorySrchDataGetDAO evtSrhGtDAO = new EventHistorySrchDataGetDAO();
        evtSrhGtDAO.setQueryTimeOut(queryTimeOut);
        if (MHH.isDebug()) {
            MHH.debug("setQueryTimeOut：" + queryTimeOut);
        }
        // CWK2-0175PT2 追加終了
        // 件数取得時
        if (srchKbn == EventHistorySrchReqBO.SEARCH_KBN_COUNT) {
            // 件数を取得します。
            // CWK2-0175PT2 修正行
//            recCount = (new EventHistorySrchDataGetDAO()).getAlarmConfirmEventListCount(conn, req, srchMaxCount);
            recCount = evtSrhGtDAO.getAlarmConfirmEventListCount(conn, req, srchMaxCount);
        } else {
            // 警報確認情報リストを取得します。
            // CWK2-0175PT2 修正行
//            resultList = (new EventHistorySrchDataGetDAO()).getAlarmConfirmEventList(conn, req, srchMaxCount);
            resultList = evtSrhGtDAO.getAlarmConfirmEventList(conn, req, srchMaxCount);
        }

        // 検索可能件数の設定
        setSearchCnt(resultList, recCount, srchKbn);

        res.setEventHistoryAlarmGetList(resultList);
    }

    /**
     * <p>[概 要] 一般遠隔制御情報リストを返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param req リクエストメッセージオブジェクト
     * @param res 返却用メッセージオブジェクト
     * @param srchMaxCount 検索制限件数
     * @param srchKbn 検索区分
     * @throws SQLException DB操作失敗時
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void setGeneralRemoteList(DBConnection conn, EventHistorySrchResBO res,
            EventHistorySrchReqBO req, int srchMaxCount, int srchKbn)
            throws SQLException, EscapeBusinessComponentException {

        int recCount = 0;
        List resultList = null;
        // CWK2-0175PT2 追加開始
        EventHistorySrchDataGetDAO evtSrhGtDAO = new EventHistorySrchDataGetDAO();
        evtSrhGtDAO.setQueryTimeOut(queryTimeOut);
        if (MHH.isDebug()) {
            MHH.debug("setQueryTimeOut：" + queryTimeOut);
        }
        // CWK2-0175PT2 追加終了
        // 件数取得時
        if (srchKbn == EventHistorySrchReqBO.SEARCH_KBN_COUNT) {
            // 件数を取得します。
            // CWK2-0175PT2 修正行
//            recCount = (new EventHistorySrchDataGetDAO()).getGeneralRemoteListCount(conn, req, srchMaxCount);
            recCount = evtSrhGtDAO.getGeneralRemoteListCount(conn, req, srchMaxCount);
        } else {
            // 一般遠隔制御情報リストを取得します。
            // CWK2-0175PT2 修正行
//            resultList = (new EventHistorySrchDataGetDAO()).getGeneralRemoteList(conn, req, srchMaxCount);
            resultList = evtSrhGtDAO.getGeneralRemoteList(conn, req, srchMaxCount);
        }

        // 検索可能件数の設定
        setSearchCnt(resultList, recCount, srchKbn);

        res.setGeneralRemoteOperaList(resultList);
    }

    /**
     * <p>[概 要] MACS制御情報リストを返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param req リクエストメッセージオブジェクト
     * @param res 返却用メッセージオブジェクト
     * @param srchMaxCount 検索制限件数
     * @param srchKbn 検索区分
     * @throws SQLException DB操作失敗時
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void setMACSControlList(DBConnection conn, EventHistorySrchResBO res,
            EventHistorySrchReqBO req, int srchMaxCount, int srchKbn)
            throws SQLException, EscapeBusinessComponentException {

        int recCount = 0;
        List resultList = null;
        // CWK2-0175PT2 追加開始
        EventHistorySrchDataGetDAO evtSrhGtDAO = new EventHistorySrchDataGetDAO();
        evtSrhGtDAO.setQueryTimeOut(queryTimeOut);
        if (MHH.isDebug()) {
            MHH.debug("setQueryTimeOut：" + queryTimeOut);
        }
        // CWK2-0175PT2 追加終了
        // 件数取得時
        if (srchKbn == EventHistorySrchReqBO.SEARCH_KBN_COUNT) {
            // 件数を取得します。
            // CWK2-0175PT2 修正行
//            recCount = (new EventHistorySrchDataGetDAO()).getMACSControlListCount(conn, req, srchMaxCount);
            recCount = evtSrhGtDAO.getMACSControlListCount(conn, req, srchMaxCount);
        } else {
            // MACS制御情報リストを取得します。
            // CWK2-0175PT2 修正行
//            resultList = (new EventHistorySrchDataGetDAO()).getMACSControlList(conn, req, srchMaxCount);
            resultList = evtSrhGtDAO.getMACSControlList(conn, req, srchMaxCount);
        }

        // 検索可能件数の設定
        setSearchCnt(resultList, recCount, srchKbn);

        res.setMACSEqipOperaList(resultList);
    }

    /**
     * <p>[概 要] 連絡・情報配信情報リストを返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param req リクエストメッセージオブジェクト
     * @param res 返却用メッセージオブジェクト
     * @param srchMaxCount 検索制限件数
     * @param srchKbn 検索区分
     * @throws SQLException DB操作失敗時
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void setContactHistoryList(DBConnection conn, EventHistorySrchResBO res,
            EventHistorySrchReqBO req, int srchMaxCount, int srchKbn)
            throws SQLException, EscapeBusinessComponentException {

        int recCount = 0;
        List resultList = null;
        EventHistorySrchDataGetDAO evtSrhGtDAO = new EventHistorySrchDataGetDAO();
        // CWK2-0175PT2 追加開始
        evtSrhGtDAO.setQueryTimeOut(queryTimeOut);
        if (MHH.isDebug()) {
            MHH.debug("setQueryTimeOut：" + queryTimeOut);
        }
        // CWK2-0175PT2 追加終了

        // 件数取得時
        if (srchKbn == EventHistorySrchReqBO.SEARCH_KBN_COUNT) {
            // 件数を取得します。
            recCount = evtSrhGtDAO.getContactHistoryListCount(conn, req, srchMaxCount);
        } else {
            // 連絡・情報配信情報リストを取得します。
            resultList = evtSrhGtDAO.getContactHistoryList(conn, req, srchMaxCount);
        }

        // 検索可能件数の設定
        setSearchCnt(resultList, recCount, srchKbn);

        // 関連ファイル情報をセットします。
        if (resultList != null && resultList.size() > 0
                && srchKbn == EventHistorySrchReqBO.SEARCH_KBN_DETAIL) {
            Map mapfileList = evtSrhGtDAO.getContactFileMap(conn, req);

            if (mapfileList != null && mapfileList.size() > 0) {
                for (int i = 0; i < resultList.size(); i++) {
                    EventHistorySrchDataBO dataBO = (EventHistorySrchDataBO) resultList.get(i);
                    if (dataBO.getRenHaisnSId() != NullValueConstants.LONG_NULL
                            && dataBO.getRenHaisnSId() != NullValueConstants.LONG_NULL) {
                        dataBO.setRelatedFileList((List)mapfileList.get(BigDecimal.valueOf(dataBO.getRenHaisnSId())));
                    }
                }
            }
        }
        res.setContactInfoPublishList(resultList);
    }

    /**
     * <p>[概 要] 対応基本情報リストを返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param req リクエストメッセージオブジェクト
     * @param res 返却用メッセージオブジェクト
     * @param srchMaxCount 検索制限件数
     * @param srchKbn 検索区分
     * @throws SQLException DB操作失敗時
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void setSupportBasicList(DBConnection conn, EventHistorySrchResBO res,
            EventHistorySrchReqBO req, int srchMaxCount, int srchKbn)
            throws SQLException, EscapeBusinessComponentException {

        int recCount = 0;
        List resultList = null;
        EventHistorySrchDataGetDAO evtSrhGtDAO = new EventHistorySrchDataGetDAO();
        // CWK2-0175PT2 追加開始
        evtSrhGtDAO.setQueryTimeOut(queryTimeOut);
        if (MHH.isDebug()) {
            MHH.debug("setQueryTimeOut：" + queryTimeOut);
        }
        // CWK2-0175PT2 追加終了

        // 件数取得時
        if (srchKbn == EventHistorySrchReqBO.SEARCH_KBN_COUNT) {
            // 件数を取得します。
            recCount = evtSrhGtDAO.getSupportBasicListCount(conn, req, srchMaxCount);
        } else {
            // 対応基本情報リストを取得します。
            resultList = evtSrhGtDAO.getSupportBasicList(conn, req, srchMaxCount);
        }

        // 検索可能件数の設定
        setSearchCnt(resultList, recCount, srchKbn);

        // 対応基本情報が存在している場合
        if (resultList != null && resultList.size() > 0
                && srchKbn == EventHistorySrchReqBO.SEARCH_KBN_DETAIL) {
            Map mapfileList = evtSrhGtDAO.getErrCardMap(conn, req);
            if (mapfileList != null && mapfileList.size() > 0) {
                for (int i = 0; i < resultList.size(); i++) {
                    EventHistorySrchDataBO dataBO = (EventHistorySrchDataBO) resultList.get(i);
                    if (dataBO.getTcardUmFlg() == TcardUmFlgConstants.FLAG_ON) {
                        if (dataBO.getTaiouId() != NullValueConstants.LONG_NULL) {
                            dataBO.setTcardUmList((List)mapfileList.get(BigDecimal.valueOf(dataBO.getTaiouId())));
                        }
                    }
                }
            }
        }
        res.setSupportBasicList(resultList);
    }

    /**
     * <p>[概 要] 対応履歴情報リストを返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param req リクエストメッセージオブジェクト
     * @param res 返却用メッセージオブジェクト
     * @param srchMaxCount 検索制限件数
     * @param srchKbn 検索区分
     * @throws SQLException DB操作失敗時
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void setSupportHistoryList(DBConnection conn, EventHistorySrchResBO res,
            EventHistorySrchReqBO req, int srchMaxCount, int srchKbn)
            throws SQLException, EscapeBusinessComponentException {

        int recCount = 0;
        List resultList = null;
        EventHistorySrchDataGetDAO evtSrhGtDAO = new EventHistorySrchDataGetDAO();
        // CWK2-0175PT2 追加開始
        evtSrhGtDAO.setQueryTimeOut(queryTimeOut);
        if (MHH.isDebug()) {
            MHH.debug("setQueryTimeOut：" + queryTimeOut);
        }
        // CWK2-0175PT2 追加終了

        // 件数取得時
        if (srchKbn == EventHistorySrchReqBO.SEARCH_KBN_COUNT) {
            // 件数を取得します。
            recCount = evtSrhGtDAO.getSupportHistoryListCount(conn, req, srchMaxCount);
        } else {
            // 対応履歴情報リストを取得します。
            resultList = evtSrhGtDAO.getSupportHistoryList(conn, req, srchMaxCount);
        }

        // 検索可能件数の設定
        setSearchCnt(resultList, recCount, srchKbn);

        // 関連ファイル情報を取得します。
        if (resultList != null && resultList.size() > 0
            && srchKbn == EventHistorySrchReqBO.SEARCH_KBN_DETAIL) {

            Map mapfileList = evtSrhGtDAO.getSupportFileMap(conn, req);
            if (mapfileList != null && mapfileList.size() > 0) {
                for (int i = 0; i < resultList.size(); i++) {
                    EventHistorySrchDataBO dataBO = (EventHistorySrchDataBO) resultList.get(i);
                    if (dataBO.getTaiouRid() != NullValueConstants.LONG_NULL) {
                        dataBO.setRelatedFileList((List)mapfileList.get(BigDecimal.valueOf(dataBO.getTaiouRid())));
                    }
                }
            }
        }
        res.setSupportHistoryList(resultList);
    }

    /**
     * <p>[概 要] 対応基本＋対応履歴情報リストを返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param req リクエストメッセージオブジェクト
     * @param res 返却用メッセージオブジェクト
     * @param srchMaxCount 検索制限件数
     * @param srchKbn 検索区分
     * @throws SQLException DB操作失敗時
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void setSupportBasicHistoryList(DBConnection conn, EventHistorySrchResBO res,
            EventHistorySrchReqBO req, int srchMaxCount, int srchKbn)
            throws SQLException, EscapeBusinessComponentException {

        int recCount = 0;
        List resultList = null;
        EventHistorySrchDataGetDAO evtSrhGtDAO = new EventHistorySrchDataGetDAO();
        // CWK2-0175PT2 追加開始
        evtSrhGtDAO.setQueryTimeOut(queryTimeOut);
        if (MHH.isDebug()) {
            MHH.debug("setQueryTimeOut：" + queryTimeOut);
        }
        // CWK2-0175PT2 追加終了

        // 件数取得時
        if (srchKbn == EventHistorySrchReqBO.SEARCH_KBN_COUNT) {
            // 件数を取得します。
            recCount = evtSrhGtDAO.getSupportBasicHistoryListCount(conn, req, srchMaxCount);

        } else {
            // 対応履歴情報リストを取得します。
            resultList = evtSrhGtDAO.getSupportBasicHistoryList(conn, req, srchMaxCount);

        }

        // 検索可能件数の設定
        setSearchCnt(resultList, recCount, srchKbn);

        // 関連ファイル情報を取得します。
        if (resultList != null && resultList.size() > 0
            && srchKbn == EventHistorySrchReqBO.SEARCH_KBN_DETAIL) {

            Map mapfileList = evtSrhGtDAO.getSupportBasicFileMap(conn, req);
            if (mapfileList != null && mapfileList.size() > 0) {
                for (int i = 0; i < resultList.size(); i++) {
                    EventHistorySrchDataBO dataBO = (EventHistorySrchDataBO) resultList.get(i);
                    if (dataBO.getTaiouRid() != NullValueConstants.LONG_NULL) {
                        dataBO.setRelatedFileList((List)mapfileList.get(BigDecimal.valueOf(dataBO.getTaiouRid())));
                    }
                }
            }
        }
        res.setSupportHistoryList(resultList);
    }

    /**
     * <p>[概 要] アラーム通知情報リストを返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param req リクエストメッセージオブジェクト
     * @param res 返却用メッセージオブジェクト
     * @param srchMaxCount 検索制限件数
     * @param srchKbn 検索区分
     * @throws SQLException DB操作失敗時
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void setAlarmeNotificationList(DBConnection conn, EventHistorySrchResBO res,
            EventHistorySrchReqBO req, int srchMaxCount, int srchKbn)
            throws SQLException, EscapeBusinessComponentException {

        int recCount = 0;
        List resultList = null;
        // CWK2-0175PT2 追加開始
        EventHistorySrchDataGetDAO evtSrhGtDAO = new EventHistorySrchDataGetDAO();
        evtSrhGtDAO.setQueryTimeOut(queryTimeOut);
        if (MHH.isDebug()) {
            MHH.debug("setQueryTimeOut：" + queryTimeOut);
        }
        // CWK2-0175PT2 追加終了
        // 件数取得時
        if (srchKbn == EventHistorySrchReqBO.SEARCH_KBN_COUNT) {
            // 件数を取得します。
            // CWK2-0175PT2 修正行
//            recCount = (new EventHistorySrchDataGetDAO()).getAlarmeNotificationListCount(conn, req, srchMaxCount);
            recCount = evtSrhGtDAO.getAlarmeNotificationListCount(conn, req, srchMaxCount);
        } else {
            // アラーム通知情報リストを取得します。
            // CWK2-0175PT2 修正行
//            resultList = (new EventHistorySrchDataGetDAO()).getAlarmeNotificationList(conn, req, srchMaxCount);
            resultList = evtSrhGtDAO.getAlarmeNotificationList(conn, req, srchMaxCount);
        }

        // 検索可能件数の設定
        setSearchCnt(resultList, recCount, srchKbn);

        res.setAlarmeNotificationGetList(resultList);
    }

    /**
     * <p>[概 要] 警報マスク履歴情報リストを返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param req リクエストメッセージオブジェクト
     * @param res 返却用メッセージオブジェクト
     * @param srchMaxCount 検索制限件数
     * @param srchKbn 検索区分
     * @throws SQLException DB操作失敗時
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void setAlarmMaskRList(DBConnection conn, EventHistorySrchResBO res,
            EventHistorySrchReqBO req, int srchMaxCount, int srchKbn)
            throws SQLException, EscapeBusinessComponentException {

        int recCount = 0;
        List resultList = null;
        // CWK2-0175PT2 追加開始
        EventHistorySrchDataGetDAO evtSrhGtDAO = new EventHistorySrchDataGetDAO();
        evtSrhGtDAO.setQueryTimeOut(queryTimeOut);
        if (MHH.isDebug()) {
            MHH.debug("setQueryTimeOut：" + queryTimeOut);
        }
        // CWK2-0175PT2 追加終了
        // 件数取得時
        if (srchKbn == EventHistorySrchReqBO.SEARCH_KBN_COUNT) {
            // 件数を取得します。
            // CWK2-0175PT2 修正行
//            recCount = (new EventHistorySrchDataGetDAO()).getAlarmMaskRListCount(conn, req, srchMaxCount);
            recCount = evtSrhGtDAO.getAlarmMaskRListCount(conn, req, srchMaxCount);
        } else {
            // 警報マスク履歴情報リストを取得します。
            // CWK2-0175PT2 修正行
//            resultList = (new EventHistorySrchDataGetDAO()).getAlarmMaskRList(conn, req, srchMaxCount);
            resultList = evtSrhGtDAO.getAlarmMaskRList(conn, req, srchMaxCount);
        }

        // 検索可能件数の設定
        setSearchCnt(resultList, recCount, srchKbn);

        res.setAlarmMaskGetList(resultList);
    }

    /**
     * <p>[概 要] 警報履歴情報リストを返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param req リクエストメッセージオブジェクト
     * @param res 返却用メッセージオブジェクト
     * @param srchMaxCount 検索制限件数
     * @param srchKbn 検索区分
     * @throws SQLException DB操作失敗時
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void setAlarmHistoryList(DBConnection conn, EventHistorySrchResBO res,
            EventHistorySrchReqBO req, int srchMaxCount, int srchKbn)
            throws SQLException, EscapeBusinessComponentException {

        int recCount = 0;
        List resultList = null;
        EventHistorySrchDataGetDAO evtSrhGtDAO = new EventHistorySrchDataGetDAO();
        // CWK2-0175PT2 追加開始
        evtSrhGtDAO.setQueryTimeOut(queryTimeOut);
        if (MHH.isDebug()) {
            MHH.debug("setQueryTimeOut：" + queryTimeOut);
        }
        // CWK2-0175PT2 追加終了

        // 件数取得時
        if (srchKbn == EventHistorySrchReqBO.SEARCH_KBN_COUNT) {

            // 件数を取得します。
            recCount = evtSrhGtDAO.getAlarmHistoryListCount(conn, req, srchMaxCount);
        } else {
            // 警報履歴情報リストを取得します。
            // 警報フォーマットか
            boolean alarmFlg = false;
            if (!(req.getTaiouSrchFlg() || req.getContactSrchFlg()
                    || req.getRemoteSrchFlg() || req.getEventSrchFlg() || req.getSysAlarmSrchFlg())) {
                alarmFlg = true;
            }

            // 警報履歴のデータ取得
            resultList = evtSrhGtDAO.getAlarmHistoryList(conn, req, srchMaxCount, alarmFlg);
        }

        // 検索可能件数の設定
        setSearchCnt(resultList, recCount, srchKbn);

        res.setAlamHistoryList(resultList);
    }

    /**
     * <p>[概 要] 診断情報(警報履歴用)リストを返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param req リクエストメッセージオブジェクト
     * @param res 返却用メッセージオブジェクト
     * @param srchMaxCount 検索制限件数
     * @param srchKbn 検索区分
     * @throws SQLException DB操作失敗時
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void setSindanInfoList(DBConnection conn, EventHistorySrchResBO res,
            EventHistorySrchReqBO req, int srchMaxCount, int srchKbn)
            throws SQLException, EscapeBusinessComponentException {

        int recCount = 0;
        List resultList = null;
        // CWK2-0175PT2 追加開始
        EventHistorySrchDataGetDAO evtSrhGtDAO = new EventHistorySrchDataGetDAO();
        evtSrhGtDAO.setQueryTimeOut(queryTimeOut);
        if (MHH.isDebug()) {
            MHH.debug("setQueryTimeOut：" + queryTimeOut);
        }
        // CWK2-0175PT2 追加終了
        // 件数取得時
        if (srchKbn == EventHistorySrchReqBO.SEARCH_KBN_COUNT) {
            // 件数を取得します。
            // CWK2-0175PT2 修正行
//            recCount = (new EventHistorySrchDataGetDAO()).getSindanInfoListCount(conn, req, srchMaxCount);
            recCount = evtSrhGtDAO.getSindanInfoListCount(conn, req, srchMaxCount);
        } else {
            // 診断情報(警報履歴用)リストを取得します。
            // CWK2-0175PT2 修正行
//            resultList = (new EventHistorySrchDataGetDAO()).getSindanInfoList(conn, req, srchMaxCount);
            resultList = evtSrhGtDAO.getSindanInfoList(conn, req, srchMaxCount);
        }

        // 検索可能件数の設定
        setSearchCnt(resultList, recCount, srchKbn);

        res.setSindanInfoList(resultList);
    }

    /**
     * <p>[概 要] 検索できる残りの件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param resultList 検索したリスト
     * @param recCount 検索件数
     * @param srchKbn 検索区分
     */
    private void setSearchCnt(List resultList, int recCount, int srchKbn) {
        // 検索結果件数>=検索目標件数
        if (resultList != null && resultList.size() > 0 || recCount != 0) {
            if (srchKbn == EventHistorySrchReqBO.SEARCH_KBN_DETAIL) {
                // 合計件数を加算します。
                allCount = allCount + resultList.size();
            } else {
                // 合計件数を加算します。
                allCount = allCount + recCount;
            }
            // 次の検索可能件数
            if (allMaxCount > 0) {
                leftCount = allMaxCount - allCount;
            }
        }
    }
    /**
     * <p>[概 要] イベント履歴検索できるようにメモリチェックする。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 故障管理ID:0001405 新規</p>
     * @param conn コネクションオブジェクト
     * @param req リクエストメッセージオブジェクト
     * @param res 返却用メッセージオブジェクト
     * @param srchDataCount 画面表示必要なデータ件数
     * @param context 共有オブジェクト格納オブジェクト
     * @return メモリオーバーの有無
     * @throws SQLException DB操作失敗時
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private boolean checkServerFreeMemory(DBConnection conn, EventHistorySrchResBO res,
            EventHistorySrchReqBO req, int srchDataCount, BusinessComponentContext context)
            throws SQLException, EscapeBusinessComponentException {

        //空メモリチェック判断結果
        boolean memoryOver = false;

        // 汎用コードマスタから空メモリチェック基準値を取得。
        Iterator multiIt =
            MultipurpCodeManager.getMultipurpCodeIt(conn, MultipurpCodeManager.EVENT_HIST_MEMORY_CHK_VALUE, CODE_PROP);
        // 1レコードのメモリ量（デフォルト値：0バイト）
        float oneRecMemory = 0;
        // 予備メモリ量（デフォルト値：0バイト）
        float preMemory = 0;
        try {
            if (multiIt != null) {

                HashMap data = (HashMap) multiIt.next();
                oneRecMemory = Float.parseFloat((String)data.get(MultipurpCodeManager.CODE_PROP1));
                preMemory = Float.parseFloat((String)data.get(MultipurpCodeManager.CODE_PROP2));
            }
        } catch (NumberFormatException e) {
            // エラーログ出力
            WarningLogHelper logHelper = new WarningLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId(req.getUserId());
            logHelper.setMessageId(MULTIPURP_CODE_ERROR_MSG);
            logHelper.setMessageValues(new Object[]{MultipurpCodeManager.EVENT_HIST_MEMORY_CHK_VALUE});
            logHelper.writeLog();
            // デフォルトで0を入れる
            oneRecMemory = 0;
            preMemory = 0;
        }

        // Runtime オブジェクトを取得
        Runtime runtime = Runtime.getRuntime();

        // Java 仮想マシン内の空きメモリの量を取得
        float free = runtime.freeMemory();

        if (MHH.isDebug()) {
            MHH.debug("現在の Java 仮想マシン内の空きメモリの量：" + free);
        }
        //使用メモリ計算する
        float useMemory = oneRecMemory * srchDataCount + preMemory;
        //イベント履歴検索結果使用量による、サーバ空メモリが確保できるか判断する
        if (free < useMemory) {
            // メモリ不足と判断された。
            memoryOver = true;
            // エラーダイアログメッセージＩＤを設定する。
            String messageId = null;
            if (isAllAreasSrch(req)) {
                messageId = ALLAREA_FREEMEMORY_OVER_MSG;
            } else {
                messageId = FREEMEMORY_OVER_MSG;
            }

            // INFOログ出力する
            writeLog(context, MessageHandler.INFO, FREEMEMORY_OVER_LOG,
                    new Object[] {new Float(free), new Integer(srchDataCount)});
            // エラー電文
            res.setDialogMessageId(messageId);
            res.setDialogMessage(MessageHandlerUtil.getMessage(messageId));
            res.setProcessResult(ProcessResultConstants.ERROR);
            return memoryOver;
        }
        return memoryOver;
    }

    /**
     * <p>[概 要] イベント履歴検索排他ロック取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 故障管理ID:0001405 新規</p>
     * @param conn コネクションオブジェクト
     * @param req リクエストメッセージオブジェクト
     * @throws SQLException DB操作失敗時
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void getEventHistorySrchLock(DBConnection conn,  EventHistorySrchReqBO req)
            throws SQLException, EscapeBusinessComponentException {

        List resultList = null;
        EventHistorySrchLockGetNoWaitDAO lockGetNowaitDAO = new EventHistorySrchLockGetNoWaitDAO(req.getUserId());
        resultList = (List) lockGetNowaitDAO.select(conn, null);
        if (resultList != null && resultList.size() == 0) {
            if (MHH.isDebug()) {
                MHH.debug("【汎用コードマスタにデータがない為 排他制御が出来ません。】");
            }
        }
    }
    /**
     * <p>[概 要] 東西ＯＰＣ両方検索端末かどうかチェックする。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 故障管理ID:0001405 新規</p>
     * @param req リクエストメッセージオブジェクト
     * @return 両ＯＰＣ検索端末か返す
     */
    private boolean isAllAreasSrch(EventHistorySrchReqBO req) {

        // 全国端末かつエリア未選択する場合、両ＯＰＣ検索と判断し、ＴＲＵＥを返す
        if (req.getAllAreasClient() && req.getSitenCd() == NullValueConstants.INT_NULL) {
            return true;
        }
        return false;
    }

    /**
     * <p>[概 要] ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param logLevel ログレベル
     * @param msgId ログ出力メッセージID
     * @param msgValues ログ出力編集パラメータ
     */
    private void writeLog(BusinessComponentContext context, int logLevel, String msgId, Object[] msgValues) {
        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        AbstractLogHelper logHelper = null;
        if (logLevel == MessageHandler.FATAL) {
            logHelper = new FatalErrorLogHelper();
        } else if (logLevel == MessageHandler.ERROR) {
            logHelper = new ErrorLogHelper();
        } else if (logLevel == MessageHandler.WARNING) {
            logHelper = new WarningLogHelper();
        } else if (logLevel == MessageHandler.INFO) {
            logHelper = new InformationLogHelper();
        } else {
            return;
        }
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(msgId);
        if (msgValues != null) {
            logHelper.setMessageValues(msgValues);
        }
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {
        if (MHH.isDebug()) {
            MHH.debug(getFunctionName() + " ###### 処理開始 #####");
            MHH.debug("req:" + context.get(ICsMessage.REQUEST_MESSAGE_KEY));
        }
    }

    /**
     * <p>[概 要] 入力チェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 入力チェック実行に失敗した場合
     * @throws EscapeBusinessComponentException 入力チェック実行に失敗した場合
     */
    protected void validate(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {
        if (MHH.isDebug()) {
            MHH.debug(getFunctionName() + " ###### 入力チェック #####");
        }
    }

    // CWK2-0092FC2 削除開始
//    /**
//     * <p>[概 要] 例外発生時の処理を実行します。</p>
//     * <p>[詳 細] 例外発生時の処理を行います。</p>
//     * <p>[備 考] CWK2-0092FC2 対応により削除。</p>
//     * @param context 共有オブジェクト格納オブジェクト
//     * @param e Exceptionから派生した例外
//     * @throws BusinessComponentException 例外発生時処理の実行に失敗した場合
//     * @throws EscapeBusinessComponentException 例外発生時処理の実行に失敗した場合
//     */
//    protected void doCatch(BusinessComponentContext context, Exception e)
//            throws BusinessComponentException, EscapeBusinessComponentException {
//        // CWK2-0175PT2 追加開始
//        if (e != null && e instanceof EscapeBusinessComponentException) {
//            return;
//        }
//        // CWK2-0175PT2 追加終了
//        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
//        ErrorLogHelper logHelper = new ErrorLogHelper();
//        logHelper.setExecutorName(FUNCTION_NAME);
//        logHelper.setUserId(req.getUserId());
//        logHelper.setException(e);
//        logHelper.writeLog();
//    }
    // CWK2-0092FC2 削除終了

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {
        if (MHH.isDebug()) {
            MHH.debug("res:" + context.get(ICsMessage.RESPONSE_MESSAGE_KEY));
            MHH.debug(getFunctionName() + " ###### 処理終了 #####");
        }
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

    /**
     * <p>[概 要] 検索結果の閾値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] CWK2-0109SP対応により削除。</p>
     * @param conn コネクションオブジェクト
     * @return 取得した閾値
     * @throws SQLException DB操作失敗時
     */
//    private int setMaxSelCount(DBConnection conn) throws SQLException {
//
//        StringBuffer sbSql = new StringBuffer();
//        sbSql.append("SELECT ").append(HINT_SEL);
//        sbSql.append(" A_CODE_PROP1 As MAX_COUNT ");
//        sbSql.append(" FROM E_MULTIPURP_CODE ");
//        sbSql.append(" WHERE A_MULTCODE_ID = ");
//        sbSql.append("'").append(MultipurpCodeManager.EVENT_HISTORY_MAXDATA).append("'");
//
//        SComDBAccessDAO dao = new SComDBAccessDAO();
//        SComDBAccessBO bo = new SComDBAccessBO();
//        bo.setSql(sbSql.toString());
//        sbSql = null;
//
//        // 定数1000の値を設定します。
//        int rtnInt = EventHistorySrchResBO.SEARCH_DATA_MAX;
//        // 検索処理実行
//        dao.select(conn, bo);
//        List rsltList = bo.getResultList();
//        if (rsltList != null && rsltList.size() > 0) {
//            Map wkMap = (Map) rsltList.get(0);
//            if (wkMap != null && wkMap.get("MAX_COUNT") != null) {
//                rtnInt = Integer.parseInt((String)wkMap.get("MAX_COUNT"));
//            }
//        }
//        if (MHH.isDebug()) {
//            MHH.debug("イベント履歴検索閾値 ＝ [" + rtnInt + "]");
//        }
//        return rtnInt;
//    }

    /**
     * <p>[概 要] 検索結果の閾値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] CWK2-0109SP対応により追加。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param conn コネクションオブジェクト
     * @param multiCodeId 汎用コードID
     * @param defaultMultiCodeProp 閾値(デフォルト値)
     * @return 取得した閾値
     * @throws SQLException DB操作失敗時
     */
    private int setMultiCodeProp(BusinessComponentContext context, DBConnection conn,
            String multiCodeId, int defaultMultiCodeProp) throws SQLException {

        // デフォルト値を設定します。
        int rtnInt = defaultMultiCodeProp;

        // コード値
        String codeProp = "1";

        boolean blnErrFlg = false;
        try {
            // 汎用コードマスタクラスを使用して閾値を取得します。
            String rtnStr = MultipurpCodeManager.getMultipurpCode(conn, multiCodeId, codeProp,
                    MultipurpCodeManager.CODE_PROP1);

            if (rtnStr != null) {
                rtnInt = Integer.parseInt(rtnStr);
            } else {
                blnErrFlg = true;
            }
            if (rtnInt <= 0) {
                rtnInt = defaultMultiCodeProp;
                blnErrFlg = true;
            }

        } catch (SQLException se) {
            throw se;

        } catch (Exception e) {
            blnErrFlg = true;

        }
        // ワーニングログ出力判断
        if (blnErrFlg) {
            writeLog(context, MessageHandler.WARNING, MULTIPURP_CODE_ERROR_MSG, new String[] {multiCodeId});
        }

        if (MHH.isDebug()) {
            // CWK2-0059MA 修正開始
//            MHH.debug("イベント履歴検索閾値 ＝ [" + rtnInt + "]");
            String debug;
            if (multiCodeId.equals(MultipurpCodeManager.EVENT_HISTORY_MAXDATA)) {
                debug = "検索閾値";
            } else {
                debug = "画面表示閾値";
            }
            MHH.debug("イベント履歴" + debug + " ＝ [" + rtnInt + "]");
            // CWK2-0059MA 修正終了
        }
        return rtnInt;
    }
}
/*
 * $Log: EventHistorySrchInfoBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */