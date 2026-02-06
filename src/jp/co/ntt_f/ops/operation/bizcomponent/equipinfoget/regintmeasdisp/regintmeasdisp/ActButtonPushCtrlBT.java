package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdisp;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.bizcomponent.eventhistory.EventHistoryManageBO;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.util.db.EventHistoryUtil;
//CWK2-0023SP 追加開始
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.ActButtonPushReplyMsgBO;
//CWK2-0023SP 追加終了
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.ActButtonPushReqMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 実行ボタン押下制御処理ビジネストランザクションです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/25 伊藤正顕 CWK2-0023SP 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2006/04/25 伊藤正顕 CWK2-0023SP 故障改修
 */
public class ActButtonPushCtrlBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ActButtonPushCtrlBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "実行ボタン押下制御処理ビジネストランザクション";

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
     * イベント履歴で使用される定間隔計測表示(開始)の項番IDです。
     */
    private static final String EVENT_ITEM_ID = "1";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(ActButtonPushCtrlBT.class);

    /**
     * リトライポイントです。
     */
    private int retryPoint = 0;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext ビジネスコンポネントコンテキスト
     */
    public ActButtonPushCtrlBT(BusinessComponentContext componentContext) {

        super(componentContext);

    }


    /**
     * <p>[概 要] 実行ボタン押下制御処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException,
                    EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        // データソースコントローラの取得
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        DBConnection conn = null;

        // 実行ボタン押下要求電文取得
        ActButtonPushReqMsgBO requestBO = (ActButtonPushReqMsgBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        if (retryPoint == 0) {

            try {
                conn = dscProxy.getDBConnection(requestBO.getOpcSbtCd());
                if (conn == null) {
                    writeFatalLog(context);
                    // 電文にエラーメッセージをセット
                    // エラー情報を結果電文へ格納
                    AbstractCsMessage responseMessage = (AbstractCsMessage) context
                                    .get(ICsMessage.RESPONSE_MESSAGE_KEY);
                    responseMessage.setDialogMessageId(C_CONNECTION_TIMEOUT_ERROR);
                    responseMessage.setDialogMessage(MessageHandlerUtil
                                    .getMessage(C_CONNECTION_TIMEOUT_ERROR));
                    responseMessage.setProcessResult(ProcessResultConstants.ERROR);
                    // 結果電文をコンポーネントコンテキストに格納
                    context.put(ICsMessage.RESPONSE_MESSAGE_KEY, responseMessage);
                    throw new EscapeBusinessComponentException();

                }
                context.put(DB_CONNECTION_KEY, conn);

                // 定間隔計測管理ＩＤ取得処理結果を作成
                RegIntMeasManageIDGetRsltBO regIntMeasManageIDGetRsltBO = new RegIntMeasManageIDGetRsltBO();
                // コンテキストに処理結果を設定
                context.put(RegIntMeasManageIDGetBC.RESPONSE_BO_KEY, regIntMeasManageIDGetRsltBO);

                // 定間隔計測管理ＩＤ取得処理ビジネスコンポネント実行
                RegIntMeasManageIDGetBC regIntMeasManageIDGetBC = new RegIntMeasManageIDGetBC(context);
                regIntMeasManageIDGetBC.action();

                // コミット
                conn.commit();

            } catch (SQLException e) {
                if (conn != null) {
                    try {
                        // ロールバック
                        conn.rollback();
                    } catch (SQLException es) {
                        throw new BusinessComponentException(es.getMessage(), es);
                    }
                }
                throw new BusinessComponentException(e.getMessage(), e);
            } catch (EscapeBusinessComponentException e) {
                if (conn != null) {
                    try {
                        // ロールバック
                        conn.rollback();
                    } catch (SQLException es) {
                        throw new BusinessComponentException(es.getMessage(), es);
                    }
                }
                throw e;
            } catch (BusinessComponentException e) {
                if (conn != null) {
                    try {
                        // ロールバック
                        conn.rollback();
                    } catch (SQLException es) {
                        throw new BusinessComponentException(es.getMessage(), es);
                    }
                }
                throw e;
            } finally {
                if (conn != null) {
                    try {
                        conn.close();
                    } catch (SQLException e) {
                        writeWarningLog(context, e);
                    }
                }
            }
        }

        if (!dbProblemRetryFlg) {
            // リトライポイント設定
            retryPoint = 1;
            //ビジネスコンポーネントコンテキスト退避
            businessComponentContextStock = (BusinessComponentContext) context.clone();
        }
        if (MHH.isDebug()) {
            MHH.debug("リトライポイント：" + retryPoint);
        }

        //CWK2-0023SP 修正開始
        //if (retryPoint == 1) {
        if (retryPoint <= 1) {

            // 実行ボタン押下応答電文取得
            ActButtonPushReplyMsgBO resMsg = (ActButtonPushReplyMsgBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
            // ステータスが「異常」の場合
            if ((resMsg.getProcessResult()).equals(ProcessResultConstants.ERROR)) {
                // 処理結果が「異常」の場合
                // 処理終了
                return;
            }
        //CWK2-0023SP 修正終了

            try {

                conn = dscProxy.getDBConnection(requestBO.getOpcSbtCd());
                if (conn == null) {
                    writeFatalLog(context);
                    // 電文にエラーメッセージをセット
                    // エラー情報を結果電文へ格納
                    AbstractCsMessage responseMessage = (AbstractCsMessage) context
                                    .get(ICsMessage.RESPONSE_MESSAGE_KEY);
                    responseMessage.setDialogMessageId(C_CONNECTION_TIMEOUT_ERROR);
                    responseMessage.setDialogMessage(MessageHandlerUtil
                                    .getMessage(C_CONNECTION_TIMEOUT_ERROR));
                    responseMessage.setProcessResult(ProcessResultConstants.ERROR);
                    // 結果電文をコンポーネントコンテキストに格納
                    context.put(ICsMessage.RESPONSE_MESSAGE_KEY, responseMessage);
                    throw new EscapeBusinessComponentException();
                }
                context.put(DB_CONNECTION_KEY, conn);

                // 定間隔計測開始処理実行パラメータを作成
                RegIntMeasManageStartBO regIntMeasManageStartBO = new RegIntMeasManageStartBO(requestBO);
                // 実行パラメータに値を設定
                regIntMeasManageStartBO.setBillId(requestBO.getBillId());
                // コンテキストに実行パラメータを設定
                context.put(RegIntMeasStartBC.REQUEST_BO_KEY, regIntMeasManageStartBO);

                // 定間隔計測開始処理実行結果は無いので設定しない

                // 定間隔計測開始処理ビジネスコンポネント
                RegIntMeasStartBC regIntMeasManageStartBC = new RegIntMeasStartBC(context);
                regIntMeasManageStartBC.action();

                // コミット
                conn.commit();

                // 操作履歴登録
                EventHistoryManageBO eventBO = new EventHistoryManageBO(requestBO);
                eventBO.setItemNumId(EVENT_ITEM_ID);
                eventBO.setUserkbnNm(requestBO.getUserkbnNm());
                eventBO.setSitenCd(requestBO.getSitenCd());
                eventBO.setEigyoCd(requestBO.getEigyoCd());
                eventBO.setScCd(requestBO.getScCd());
                eventBO.setBillId(requestBO.getBillId());
                eventBO.setBillTaNm(requestBO.getBillNm());
                eventBO.setSisnkaiBiCd(requestBO.getSisnkaiBiCd());

                EventHistoryUtil.addEventHistory(eventBO);

            } catch (SQLException e) {
                if (conn != null) {
                    try {
                        // ロールバック
                        conn.rollback();
                    } catch (SQLException es) {
                        throw new BusinessComponentException(es.getMessage(), es);
                    }
                }
                throw new BusinessComponentException(e.getMessage(), e);
            } catch (EscapeBusinessComponentException e) {
                if (conn != null) {
                    try {
                        // ロールバック
                        conn.rollback();
                    } catch (SQLException es) {
                        throw new BusinessComponentException(es.getMessage(), es);
                    }
                }
                throw e;
            } catch (BusinessComponentException e) {
                if (conn != null) {
                    try {
                        // ロールバック
                        conn.rollback();
                    } catch (SQLException es) {
                        throw new BusinessComponentException(es.getMessage(), es);
                    }
                }
                throw e;
            } finally {
                if (conn != null) {
                    try {
                        conn.close();
                    } catch (SQLException e) {
                        writeWarningLog(context, e);
                    }
                }
            }
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "終了");
        }
    }


    /**
     * <p>[概 要] 機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機能名
     */
    public String getFunctionName() {

        return FUNCTION_NAME;
    }


    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @param e 警告ログの出力原因となった例外
     */
    private void writeWarningLog(BusinessComponentContext context, Exception e) {

        AbstractCsMessage req = (AbstractCsMessage) context
                        .get(ICsMessage.REQUEST_MESSAGE_KEY);
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(RELEASE_ERROR);
        logHelper.setException(e);
        logHelper.writeLog();
    }


    /**
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    private void writeFatalLog(BusinessComponentContext context) {

        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        AbstractCsMessage req = (AbstractCsMessage) context
                        .get(ICsMessage.REQUEST_MESSAGE_KEY);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(CONNECTION_TIMEOUT_ERROR);
        logHelper.writeLog();
    }

}

/*
 * $Log: ActButtonPushCtrlBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */