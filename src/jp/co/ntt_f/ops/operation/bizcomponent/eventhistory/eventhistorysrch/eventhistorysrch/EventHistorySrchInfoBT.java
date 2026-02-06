package jp.co.ntt_f.ops.operation.bizcomponent.eventhistory.eventhistorysrch.eventhistorysrch;

import java.sql.SQLException;
import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
// CWK2-0092FC2 削除行
//import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.bizcomponent.eventhistory.EventHistoryManageBO;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.util.db.EventHistoryUtil;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchReqBO;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchResBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] イベント履歴検索条件設定のビジネストランザクションです。</p>
 * <p>[詳 細] EventHistorySrchInfoBCを呼び出すBTです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/03/12 CWK2-0065SI4 バグ対応。
 *            2006/09/11 CWK2-0092FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝
 * @author 2006/04/12 山中 泉 CWK2-0065SI4 バグ修正
 * @author 2006/09/11 山口 優 CWK2-0092FC2 対応
 */
public class EventHistorySrchInfoBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EventHistorySrchInfoBT.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "EventHistorySrchInfoBT";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "イベント履歴検索条件設定ビジネストランザクション";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
    = MessageHandlerUtil.getMessageHandlingHelper(EventHistorySrchInfoBT.class);

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージＩＤです。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";

   /**
     * 接続の取得に失敗した場合に出力する画面用のメッセージ ID です。
     */
    private static final String C_CONNECTION_TIMEOUT_ERROR = "CZ00108";

    /**
     * 開始ログのメッセージ ID です。
     */
    private static final String START_MESSAGE = "LZ00106";

    /**
     * 終了ログのメッセージ ID です。
     */
    private static final String END_MESSAGE = "LZ00107";

    /**
     * 機能のメッセージ ID です。
     */
    private static final String MESSAGEID = "BH0001";

    /**
     * ログ出力用の処理区分 です。
     */
    private int iSyoriKbn = 0;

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
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EventHistorySrchInfoBT() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public EventHistorySrchInfoBT(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] トランザクションのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        // 開始ログを出力する
//        writeLog(context, START_MESSAGE, new String[]{FUNCTION_NAME});

        if (MHH.isInfo()) {
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
            MHH.debug("req:" + context.get(ICsMessage.REQUEST_MESSAGE_KEY));
        }

        // データソースコントローラの取得
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();

        // データコネクション
        DBConnection conn = null;

        // 要求電文の取得
        EventHistorySrchReqBO req = (EventHistorySrchReqBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        iSyoriKbn = req.getSrchKbn();
        // 件数カウント時
        if (iSyoriKbn == EventHistorySrchReqBO.SEARCH_KBN_COUNT) {
            writeLog(context, START_MESSAGE, new String[]{CLASS_NAME + "：件数カウントサーバー処理"});
        } else {
            writeLog(context, START_MESSAGE, new String[]{CLASS_NAME + "：データ検索サーバー処理"});
        }
        try {
            // コネクションの取得
            conn = dscProxy.getDBConnection(req.getOpcSbtCd());

            if (conn == null) {
                writeFatalLog(context, CONNECTION_TIMEOUT_ERROR, null);

                // CWK2-0092FC2 修正開始
//                // エラー情報を結果電文へ格納
//                req.setDialogMessageId(C_CONNECTION_TIMEOUT_ERROR);
//                req.setDialogMessage(MessageHandlerUtil
//                                .getMessage(C_CONNECTION_TIMEOUT_ERROR));
//                req.setProcessResult(ProcessResultConstants.ERROR);
//                // 結果電文をコンポーネントコンテキストに格納
//                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, req);
                EventHistorySrchResBO res = new EventHistorySrchResBO(req);
                // エラー情報を結果電文へ格納
                res.setDialogMessageId(C_CONNECTION_TIMEOUT_ERROR);
                res.setDialogMessage(MessageHandlerUtil
                                .getMessage(C_CONNECTION_TIMEOUT_ERROR));
                res.setProcessResult(ProcessResultConstants.ERROR);
                // 結果電文をコンポーネントコンテキストに格納
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
                // CWK2-0092FC2 修正終了
                throw new EscapeBusinessComponentException();

           }
            // コネクションの格納
            context.put(DB_CONNECTION_KEY, conn);
            // 検索処理実行
            EventHistorySrchInfoBC bc = new EventHistorySrchInfoBC(context);
            bc.action();
            // コミット
            conn.commit();

            EventHistorySrchResBO resBo = (EventHistorySrchResBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

            // CWK2-0065 SI4 修正開始
            // JTESTエラーを修正
//            if (resBo.getProcessResult() != ProcessResultConstants.ERROR) {
            if (!ProcessResultConstants.ERROR.equals(resBo.getProcessResult())) {
            // CWK2-0065 SI4 修正終了
                if    (req.getSrchKbn() == EventHistorySrchReqBO.SEARCH_KBN_DETAIL) {
                    conn.close();
                    conn = null;

                    // イベント履歴管理機能実行
                    EventHistoryManageBO bo = new EventHistoryManageBO(req);
                    bo.setMessageId(MESSAGEID);
                    bo.setItemNumId(EventHistoryManageBO.ITEMNUMID_SELECT);
                    bo.setSitenCd(req.getSitenCd());
                    bo.setEigyoCd(req.getEigyoCd());
                    bo.setScCd(req.getScCd());
                    bo.setBillId(req.getBillId());
                    if (req.getBillId() != null) {
                        bo.setBillTaNm(req.getBillTaNm());
                    }
                    bo.setFloorCd(req.getFloorCd());
                    if (req.getFloorCd() != NullValueConstants.INT_NULL) {
                        bo.setFloorNm(req.getFloorNm());
                    }
                    bo.setSisnkaiSotaCd(req.getSisnkaiCd());
                    if (req.getSisnkaiCd() != NullValueConstants.INT_NULL) {
                        bo.setSisnkaiTaNm(req.getSisnkaiTaNm());
                    }
                    bo.setSisnjgshCd(req.getSisnjgshCd());
                    // CWK2-0065 SI4 追加開始
                    bo.setSotiId(req.getSotiId());
                    // CWK2-0065 SI4 追加終了
                    EventHistoryUtil.addEventHistory(bo);
                }
            }
        } catch (EscapeBusinessComponentException e) {
            throw e;
        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (BusinessComponentException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            throw e;
        } catch (Exception e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            throw new BusinessComponentException(e.getMessage(), e);
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    writeWarningLog(context, RELEASE_ERROR, e);
                }
            }

            if (MHH.isInfo()) {
                MHH.debug("res:" + context.get(ICsMessage.RESPONSE_MESSAGE_KEY));
                MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
            }

            // 終了ログを出力する
//            writeLog(context, END_MESSAGE, new String[]{FUNCTION_NAME});
            // 件数カウント時
            if (iSyoriKbn == EventHistorySrchReqBO.SEARCH_KBN_COUNT) {
                writeLog(context, END_MESSAGE, new String[]{CLASS_NAME + "：件数カウントサーバー処理"});
            } else {
                writeLog(context, END_MESSAGE, new String[]{CLASS_NAME + "：データ検索サーバー処理"});
            }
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
//    protected void doCatch(BusinessComponentContext context, Exception e) throws BusinessComponentException,
//            EscapeBusinessComponentException {
//        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
//        ErrorLogHelper logHelper = new ErrorLogHelper();
//        logHelper.setExecutorName(FUNCTION_NAME);
//        logHelper.setUserId(req.getUserId());
//        logHelper.setException(e);
//        logHelper.writeLog();
//    }
    // CWK2-0092FC2 削除終了

    /**
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param msgId ログ出力メッセージID
     * @param e 警告ログの出力原因となった例外
     */
    private void writeFatalLog(BusinessComponentContext context, String msgId, Exception e) {
        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(msgId);
        logHelper.setException(e);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param msgId ログ出力メッセージID
     * @param e 警告ログの出力原因となった例外
     */
    private void writeWarningLog(BusinessComponentContext context, String msgId, Exception e) {
        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(msgId);
        logHelper.setException(e);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 情報ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param msgId ログ出力メッセージID
     * @param msgValues メッセージ編集パラメータ
     */
    public void writeLog(BusinessComponentContext context, String msgId, Object[] msgValues) {
        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        InformationLogHelper logHelper = new InformationLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(msgId);
        logHelper.setMessageValues(msgValues);
        logHelper.writeLog();
    }
}

/*
 * $Log: EventHistorySrchInfoBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
