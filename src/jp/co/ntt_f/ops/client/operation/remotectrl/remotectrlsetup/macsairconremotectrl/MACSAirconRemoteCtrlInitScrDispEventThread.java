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
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.AbstractMACSAirconRemoteCtrlRequestMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.MACSAirconRemoteCtrlInitScrDispReplyMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 「ＭＡＣＳ空調遠隔制御画面」初期表示処理イベントスレッドクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/10 伊藤 正顕 CWK2-0011 SP 対応。</p>
 *            2006/08/04 CWK2-0008MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 * @author 2006/04/10 伊藤 正顕 CWK2-0011 SP 故障対応
 * @author 2006/08/04 伊藤 正顕 CWK2-0008MA 故障対応
 */
final class MACSAirconRemoteCtrlInitScrDispEventThread extends AbstractEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MACSAirconRemoteCtrlInitScrDispEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 通信異常が発生した場合に出力するエラーログのメッセージＩＤです。
     */
    private static final String CONNECTION_ERROR_LOG = "LZ00102";

    /**
     * 接続タイムアウトが発生した場合に出力するエラーログのメッセージＩＤです。
     */
    private static final String TIMEOUT_ERROR_LOG = "LZ00103";

    /**
     * 画面初期表示処理を表す固定値です。
     */
    private static final int INIT_SCR = 4;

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
    private MACSAirconRemoteCtrlInitScrDispReplyMsgBO replyBO = null;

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
     * 処理中ダイアログです。
     */
    private BaseDialog onProcessDialog = null;

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(MACSAirconRemoteCtrlInitScrDispEventThread.class);


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFrame 「ＭＡＣＳ空調遠隔制御」画面
     * @param newRequstBO 要求電文
     */
    MACSAirconRemoteCtrlInitScrDispEventThread(MACSAirconRemoteCtrlCL newFrame,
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

                // 処理中ダイアログを生成
                onProcessDialog = BaseDialog.createDialog(frame,
                                MACSAirconRemoteCtrlCL.FUNCTION_NAME, null,
                                DialogConstants.BUTTON_KIND_NOTHING,
                                DialogConstants.MESSAGE_KIND_PROCESS,
                                MACSAirconRemoteCtrlDialog.ON_PROCESS_INFORMATION);

                // 処理中ダイアログを表示
                onProcessDialog.showDialog();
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
            // 画面初期表示応答電文の取得
            replyBO =
                (MACSAirconRemoteCtrlInitScrDispReplyMsgBO) connection.sendReceiveByTempraryPath(requestBO);
            if (replyBO.isProcessResultNormal()) {
                // 処理結果が正常の場合
                // AWTイベントディスパッチスレッドで非同期的に実行
                SwingUtilities.invokeLater(new Runnable() {

                    public void run() {

                        // ボタンの活性制御
                        frame.setEnabledButtonClose(true);

                        // 画面初期表示応答電文情報を設定
                        frame.setRemoteCtrlInitScrDispReplyMsgBO(replyBO);

                        // ビル・設備関連情報を表示
                        frame.dispBilEquipRelInfo(replyBO);

                        //CWK2-0011SP 追加開始
                        if (replyBO.isRequestLimitFlg()) {
                            // 装置要求数制限オーバーの場合
                            frame.setRequestLimitFlg(true);
                        }
                        //CWK2-0011SP 追加終了

                        // 「遠隔制御設定」テーブル情報を表示
                        frame.dispRemoteCtrlSetupTableInfo(replyBO, replyBO);

                        // 画面初期表示時のテーブル情報をクライアントに保持
                        // (温度の変更情報は保持しない)
                        frame.setRemoteCtrlSetupInfoActBtnPush(false, false);

                        // 遠隔制御対象装置情報を表示
                        frame.dispRemoteCtrlTargetEquipInfo();

                        // 代表点温度情報を表示
                        frame.dispTemptInfo();

                        // 遠隔制御開始応答パラメータを設定
                        frame.setRemoteCtrlStarReplyParam(replyBO);

                        // ボタンの活性制御
                        frame.setEnabledButtonExecution(false);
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

        // AWTイベントディスパッチスレッドで非同期的に実行
        SwingUtilities.invokeLater(new Runnable() {

            public void run() {

                // 処理中ダイアログを終了
                onProcessDialog.closeDialog();
            }
        });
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
                    dispErrDialog();
                } else {
                    // 上記以外の場合
                    String messageId = replyBO.getDialogMessageId();
                    String message = replyBO.getDialogMessage();
                    if (messageId != null) {
                        if (messageId.equals(MACSAirconRemoteCtrlDialog.TEMPT_GET_INFOMATION)) {
                            // 代表点温度取得不可(CD04008)
                            // ステータスバーへのメッセージ表示
                            frame.dispMessageTxtFld(messageId, INIT_SCR);
                        } else if (messageId.equals(MACSAirconRemoteCtrlDialog.TEMPT_NODATA_INFOMATION)) {
                            // 温度情報取得不可(CD00019)
                            // ステータスバーへのメッセージ表示
                            frame.dispMessageTxtFld(messageId, message, INIT_SCR);
                        }
                    }
                    String untnJyokyo = replyBO.getUntnJyokyo();
                    if (untnJyokyo != null) {
                        if (untnJyokyo.equals(MACSAirconRemoteCtrlDialog.UPDATETIME_OVER_INFOMATION)
                                || untnJyokyo.equals(MACSAirconRemoteCtrlDialog.OPESTAT_INVALID_MESSAGE)) {
                            // 更新時間超過(CD04009)
                            // 表示形式の違う運転状態受信(CD04013)
                            // ステータスバーへのメッセージ表示
                            frame.dispMessageTxtFld(untnJyokyo, INIT_SCR);

                        } else if (untnJyokyo.equals(MACSAirconRemoteCtrlDialog.CTRL_WARNING)
                                || untnJyokyo.equals(MACSAirconRemoteCtrlDialog.REQUEST_EQUIPCTRL_WARNING)) {
                            // その他エラー(CD04012,CD04018)
                            // ステータスバーへのメッセージ表示
                            frame.dispMessageTxtFld(untnJyokyo, replyBO.getUntnJyokyoMsg(), INIT_SCR);

                        }
                    }
                    // タイマーの起動
                    //CWK2-0008MA 修正開始
                    //frame.startOpeStatGetTimer();
                    //frame.startTemptSetupValGetTimer();
                    frame.startOpeStatGetTimer(0);
                    frame.startTemptSetupValGetTimer(0);
                    //CWK2-0008MA 修正終了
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
                            MACSAirconRemoteCtrlDialog.EVENTSBTCD_INITSCRDISP);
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
        String messageId = errReply.getDialogMessageId();
        if (messageId.equals(MACSAirconRemoteCtrlDialog.CTRL_WARNING)) {
            // 制御実行不可能(CD04012)
            messgeKind = DialogConstants.MESSAGE_KIND_WARNING;
        } else {
            // 上記以外
            messgeKind = DialogConstants.MESSAGE_KIND_ERROR;
        }

        if (!frame.checkDispDialogMsg(errReply.getDialogMessage())) {
            // ダイアログを生成
            messageDialog = new MACSAirconRemoteCtrlDialog(frame,
                            errReply.getOccurenceTimeStamp(),
                            DialogConstants.BUTTON_KIND_OK, messgeKind, messageId,
                            errReply.getDialogMessage(),
                            MACSAirconRemoteCtrlDialog.EVENTSBTCD_INITSCRDISP);
            messageDialog.showDialog();
            // 表示ダイアログ数を加算
            frame.increaseDispDialog();
        }
    }
}
/*
 * $Log: MACSAirconRemoteCtrlInitScrDispEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */