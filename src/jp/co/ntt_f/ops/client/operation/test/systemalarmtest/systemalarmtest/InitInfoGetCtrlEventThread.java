package jp.co.ntt_f.ops.client.operation.test.systemalarmtest.systemalarmtest;

import javax.swing.SwingUtilities;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.AbstractEventThread;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.exception.ClientTimeoutException;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest.AbstractSystemAlarmTestRequestMsgBO;
import jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest.SystemAlarmTestInitInfoGetReqMsgBO;
import jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest.SystemAlarmTestInitInfoGetReplyMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 画面初期表示処理を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JClass 6.3</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 */
public final class InitInfoGetCtrlEventThread extends AbstractEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InitInfoGetCtrlEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(InitInfoGetCtrlEventThread.class);

    /**
     * 接続の取得に失敗した場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_CONNECT_EXCEPTION = "CZ00103";

    /**
     * 接続時タイムアウトの場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_CONNECT_TIMEOUT = "CZ00104";

    /**
     * 処理例外の場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_EXCEPTION = "CZ00102";

    /**
     * メッセージに埋め込む値です。
     */
    private static final String[] MESSAGE_VALUES = {"端末", "業務サーバ"};

    /**
     * 接続の取得に失敗した場合のログ出力用メッセージＩＤです。
     */
    private static final String LOG_MESSAGE_ID_CONNECT_EXCEPTION = "LZ00102";

    /**
     * 接続時タイムアウトの場合のログ出力用メッセージＩＤです。
     */
    private static final String LOG_MESSAGE_ID_CONNECT_TIMEOUT = "LZ00103";

    /**
     * 処理例外の場合のログ出力用メッセージＩＤです。
     */
    private static final String LOG_MESSAGE_ID_EXCEPTION = "LZ00104";

    /**
     * ログ出力メッセージに埋め込む値です。
     */
    private static final String[] LOG_MESSAGE_VALUES = {"端末～業務サーバ"};

    /**
     * ダイアログです。
     * 処理中に何らかの異常でダイアログを表示するときに設定されます。
     */
    private BaseDialog dialog;

    /**
     * システム警報試験画面です。
     */
    private SystemAlarmTestCL frameCL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newframeCL システム警報試験画面
     */
    public InitInfoGetCtrlEventThread(SystemAlarmTestCL newframeCL) {

        super(newframeCL);
        this.frameCL = newframeCL;
    }


    /**
     * <p>[概 要] イベント処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void action() {

        try {

            this.requestInitInfoGet();

        } catch (ClientTimeoutException e) {
            // タイムアウトの発生

            // システム異常ログを出力
            ErrorLogHelper logHelper = new ErrorLogHelper();
            logHelper.setExecutorName(SystemAlarmTestCL.FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(LOG_MESSAGE_ID_CONNECT_TIMEOUT);
            logHelper.setMessageValues(LOG_MESSAGE_VALUES);
            logHelper.setException(e);
            logHelper.writeLog();

            this.dialog = BaseDialog.createDialog(frameCL, SystemAlarmTestCL.FUNCTION_NAME,
                    (String) null, DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_CONNECT_TIMEOUT,
                    MESSAGE_VALUES);

        } catch (ConnectException e) {
            // 通信異常の発生

            // システム異常ログを出力
            ErrorLogHelper logHelper = new ErrorLogHelper();
            logHelper.setExecutorName(SystemAlarmTestCL.FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(LOG_MESSAGE_ID_CONNECT_EXCEPTION);
            logHelper.setMessageValues(LOG_MESSAGE_VALUES);
            logHelper.setException(e);
            logHelper.writeLog();

            this.dialog = BaseDialog.createDialog(frameCL, SystemAlarmTestCL.FUNCTION_NAME,
                    (String) null, DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_CONNECT_EXCEPTION,
                    MESSAGE_VALUES);

        } catch (Exception e) {
            // 上記以外の異常が発生

            // システム異常ログを出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(SystemAlarmTestCL.FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(LOG_MESSAGE_ID_EXCEPTION);
            logHelper.setException(e);
            logHelper.writeLog();

            this.dialog = BaseDialog.createDialog(frameCL, SystemAlarmTestCL.FUNCTION_NAME,
                    (String) null, DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_EXCEPTION);
        }
    }


    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] 必要な場合のみ使用します。</p>
     * <p>[備 考] 処理中ダイアログを消去後の処理です。</p>
     */
    protected void terminate() {

        if (this.dialog != null) {
            // ダイアログが存在するとき
            // AWTイベントディスパッチスレッドで非同期的に実行
            SwingUtilities.invokeLater(new Runnable() {
                public void run() {
                    // ダイアログを表示
                    dialog.showDialog();
                }
            });
        }
    }


    /**
     * <p>[概 要] 初期情報取得処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 結果
     * @throws ClientTimeoutException 応答タイムアウトの場合
     * @throws ConnectException 接続例外の場合
     */
    private boolean requestInitInfoGet()
                    throws ClientTimeoutException, ConnectException {

        // 初期情報取得要求電文を生成
        SystemAlarmTestInitInfoGetReqMsgBO requestMessage
                = new SystemAlarmTestInitInfoGetReqMsgBO();

        // メッセージＩＤを設定
        requestMessage.setMessageId(SystemAlarmTestInitInfoGetReqMsgBO.MESSAGE_ID);

        // 端末共通情報を取得
        ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();

        // 東西ＯＰＣ識別ＣＤを設定（端末共通情報・接続先 OPC 区分）
        requestMessage.setOpcSbtCd(Integer.parseInt(clientInfo.getConnOpcKbn()));

        // 送信元機能ＩＤを設定
        requestMessage.setSenderFunctionId(SystemAlarmTestCL.FUNCTION_ID);

        // 送信元機能名を設定
        requestMessage.setSenderFunctionName(SystemAlarmTestCL.FUNCTION_NAME);

        // デシジョンポイントの分岐を設定
        requestMessage.setDesisionType(AbstractSystemAlarmTestRequestMsgBO.DESISION_TYPE_P_1);

        if (MHH.isDebug()) {
            MHH.debug("初期情報取得要求電文 [" + requestMessage.toString() + "]");
        }

        // 非常駐パスの同期処理
        ICsMessage csMessage = CommunicationClient.getInstance()
                        .sendReceiveByTempraryPath(requestMessage);

        // 初期情報取得応答電文を取得
        final SystemAlarmTestInitInfoGetReplyMsgBO rsltMessage
                = (SystemAlarmTestInitInfoGetReplyMsgBO) csMessage;

        // メッセージIDを判定
        if (rsltMessage.getMessageId().equals(
                SystemAlarmTestInitInfoGetReqMsgBO.MESSAGE_ID)) {

            if (rsltMessage.isProcessResultNormal()) {
                // 結果が正常のとき

                // 初期情報を設定
                frameCL.setInitInfo(rsltMessage);

                return true;

            } else {
                // 結果が正常以外のとき
                MHH.debug("初期情報取得結果が異常です");

                // ダイアログを設定
                this.dialog = BaseDialog.createDialog(frameCL, SystemAlarmTestCL.FUNCTION_NAME,
                        rsltMessage.getOccurenceTimeStamp(), DialogConstants.BUTTON_KIND_OK,
                                DialogConstants.MESSAGE_KIND_ERROR, rsltMessage.getDialogMessageId(),
                                rsltMessage.getDialogMessage());
                return false;
            }
        } else {
            throw new ConnectException("no such message id ["
                            + rsltMessage.getMessageId() + "]");
        }
    }

}


/*
 * $Log: InitInfoGetCtrlEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */