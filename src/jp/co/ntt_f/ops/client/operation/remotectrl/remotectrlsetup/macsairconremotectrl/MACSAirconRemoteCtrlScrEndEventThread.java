package jp.co.ntt_f.ops.client.operation.remotectrl.remotectrlsetup.macsairconremotectrl;

import javax.swing.SwingUtilities;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.AbstractEventThread;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.exception.AbstractClientException;
import jp.co.ntt_f.ops.client.base.exception.ClientTimeoutException;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.AbstractMACSAirconRemoteCtrlRequestMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.MACSAirconRemoteCtrlScrEndReplyMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 「ＭＡＣＳ空調遠隔制御画面」画面終了処理イベントスレッドクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 */
final class MACSAirconRemoteCtrlScrEndEventThread extends AbstractEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MACSAirconRemoteCtrlScrEndEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 通信異常が発生した場合に出力するエラーログのメッセージＩＤです。
     */
    private static final String CONNECTION_ERROR_LOG = "LZ00102";

    /**
     * 接続タイムアウトが発生した場合に出力するエラーログのメッセージＩＤです。
     */
    private static final String TIMEOUT_ERROR_LOG = "LZ00103";

    /**
     * 「ＭＡＣＳ空調遠隔制御」画面
     */
    private MACSAirconRemoteCtrlCL frame = null;

    /**
     * 要求電文
     */
    private AbstractMACSAirconRemoteCtrlRequestMsgBO requestBO = null;

    /**
     * 応答電文
     */
    private MACSAirconRemoteCtrlScrEndReplyMsgBO replyBO = null;

    /**
     * Ｃ/Ｓ間接続時の例外です。
     */
    private AbstractClientException csException = null;

    /**
     * サーバ側エラー時の応答電文です。
     */
    private AbstractCsMessage errReply = null;

    /**
     * メッセージ表示ダイアログです。
     */
    private MACSAirconRemoteCtrlDialog messageDialog = null;

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(MACSAirconRemoteCtrlScrEndEventThread.class);


    //--------------------------------------------------------------------------

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFrame 「ＭＡＣＳ空調遠隔制御」画面
     * @param newRequstBO 要求電文
     */
    MACSAirconRemoteCtrlScrEndEventThread(MACSAirconRemoteCtrlCL newFrame,
                    AbstractMACSAirconRemoteCtrlRequestMsgBO newRequstBO) {

        super(newFrame);
        // 「ＭＡＣＳ空調遠隔制御」画面
        this.frame = newFrame;
        // 要求電文
        this.requestBO = newRequstBO;
    }


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 処理中ダイアログを生成して表示します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void initialize() {

        // AWTイベントディスパッチスレッドで非同期的に実行
        SwingUtilities.invokeLater(new Runnable() {

            public void run() {

                // ボタンの非活性制御
                frame.setEnabledButtonSort(false);
                frame.setEnabledButtonFileOutput(false);
                frame.setEnabledButtonExecution(false);
                frame.setEnabledButtonClose(false);

            }
        });
    }


    /**
     * <p>[概 要] イベント処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void action() {

        try {
            // 非常中パス接続
            final CommunicationClient connection = CommunicationClient.getInstance();
            replyBO = (MACSAirconRemoteCtrlScrEndReplyMsgBO) connection.sendReceiveByTempraryPath(requestBO);
            if (replyBO.isProcessResultNormal()) {
                // 処理結果が正常の場合
                // AWTイベントディスパッチスレッドで非同期的に実行
                SwingUtilities.invokeLater(new Runnable() {

                    public void run() {

                        // タイマーを破棄
                        frame.timerDispose();
                        // 呼び出し元画面に制御を戻す
                        frame.setEnabledParentCL();
                        // 画面を破棄
                        frame.dispose();
                    }
                });
            } else if (replyBO.isProcessResultError()) {
                // 処理結果が異常の場合
                this.errReply = replyBO;
            }
        } catch (ConnectException e) {
            // 通信異常
            csException = e;
        } catch (ClientTimeoutException e) {
            // 接続タイムアウト
            csException = e;
        }
    }


    /**
     * <p>[概 要] 終了前処理を実行します。</p>
     * <p>[詳 細] 処理中ダイアログを消去します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void preTerminate() {

        // nothing to do
    }


    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void terminate() {

        // AWTイベントディスパッチスレッドで非同期的に実行
        SwingUtilities.invokeLater(new Runnable() {

            public void run() {

                if (csException != null) {
                    // 例外が発生している場合
                    if (csException instanceof ConnectException) {
                        // 通信異常
                        // ログ出力
                        writeLog(CONNECTION_ERROR_LOG);
                        // ダイアログ表示
                        dispDialog(MACSAirconRemoteCtrlDialog.CONNECTION_ERROR);
                    } else if (csException instanceof ClientTimeoutException) {
                        // 接続タイムアウト
                        // ログ出力
                        writeLog(TIMEOUT_ERROR_LOG);
                        // ダイアログ表示
                        dispDialog(MACSAirconRemoteCtrlDialog.TIMEOUT_ERROR);
                    }
                } else if (errReply != null) {
                    // サーバ側エラーが発生している場合
                    frame.setRemoteCtrlEndScrDispReplyMsgBO(replyBO);
                    dispErrDialog();
                }
            }
        });
    }


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージＩＤ
     */
    private void writeLog(String messageId) {

        // ログハンドラー
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(MACSAirconRemoteCtrlCL.FUNCTION_NAME);
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(new String[] {"端末～業務サーバ"});
        logHelper.writeLog();
    }


    /**
     * <p>[概 要] ダイアログを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージＩＤ
     */
    private void dispDialog(String messageId) {

        // メッセージを作成
        String message = MessageHandlerUtil.getMessage(messageId, new String[] {"端末",
                        "業務サーバ"});
        if (!frame.checkDispDialogMsg(message)) {
            // ダイアログを生成
            messageDialog = new MACSAirconRemoteCtrlDialog(frame, null,
                            DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_ERROR, messageId, message,
                            MACSAirconRemoteCtrlDialog.EVENTSBTCD_SCREND);
            messageDialog.showDialog();
            // 表示ダイアログ数を加算
            frame.increaseDispDialog();
        }
    }


    /**
     * <p>[概 要] ダイアログを表示します。</p>
     * <p>[詳 細] サーバ側エラー時の応答電文を元にダイアログを表示します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void dispErrDialog() {

        int messgeKind;
        int messagButtonKind;
        String messageId = errReply.getDialogMessageId();
        if (messageId == null) {
            return;
        }
        // ダイアログメッセージＩＤより、「ボタン種別」、「メッセージ種別」を決定
        if (messageId.equals(MACSAirconRemoteCtrlDialog.CLOSE_CONFIRM)) {
            // 閉じる確認(CD04014)
            messagButtonKind = DialogConstants.BUTTON_KIND_YESNO;
            messgeKind = DialogConstants.MESSAGE_KIND_QUESTION;
        } else {
            // 上記以外
            messagButtonKind = DialogConstants.BUTTON_KIND_OK;
            messgeKind = DialogConstants.MESSAGE_KIND_ERROR;
        }
        if (!frame.checkDispDialogMsg(errReply.getDialogMessage())) {
            // ダイアログを生成
            messageDialog = new MACSAirconRemoteCtrlDialog(frame,
                            errReply.getOccurenceTimeStamp(), messagButtonKind,
                            messgeKind, messageId, errReply.getDialogMessage(),
                            MACSAirconRemoteCtrlDialog.EVENTSBTCD_SCREND);
            messageDialog.showDialog();
            // 表示ダイアログ数を加算
            frame.increaseDispDialog();
        }
    }
}
/*
 * $Log: MACSAirconRemoteCtrlScrEndEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */