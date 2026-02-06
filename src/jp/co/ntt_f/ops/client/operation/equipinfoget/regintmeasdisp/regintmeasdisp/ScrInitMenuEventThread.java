package jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.regintmeasdisp;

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
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.AbstractRegIntMeasDispReqMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.ListInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.ScrInitInfoGetMenuReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.ScrInitInfoGetMenuReqMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 画面初期表示（メニューインジケータからの起動）のスレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JClass 6.3</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
final class ScrInitMenuEventThread extends AbstractEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ScrInitMenuEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
        .getMessageHandlingHelper(ScrInitOtherEventThread.class);

    /**
     * 通信異常（接続異常）の場合のメッセージＩＤです。
     */
    protected static final String MESSAGE_ID_CONNECT_EXCEPTION = "CZ00103";

    /**
     * 通信異常（タイムアウト）の場合のメッセージＩＤです。
     */
    protected static final String MESSAGE_ID_CONNECT_TIMEOUT = "CZ00104";

    /**
     * データベース異常の場合のメッセージＩＤです。
     */
    protected static final String MESSAGE_ID_DB_EXCEPTION = "CZ00101";

    /**
     * システム異常の場合のメッセージＩＤです。
     */
    protected static final String MESSAGE_ID_EXCEPTION = "CZ00102";

    /**
     * 不正電文受信の場合のメッセージＩＤです。
     */
    protected static final String MESSAGE_ID_TELEGRAM_EXCEPTION = "CZ00105";

    /**
     * 接続時タイムアウト、通信異常の時にメッセージに付与するパラメータです。
     */
    protected static final String[] MESSAGE_PARAM = {"端末", "業務サーバ"};

    /**
     * ダイアログです。
     * 処理中に何らかの異常でダイアログを表示するときに設定されます。
     */
    protected BaseDialog dialog;

    /**
     * 定間隔計測表示画面です。
     */
    protected RegIntMeasDispCL regIntMeasDispCL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFrameCL 定間隔計測表示画面
     */
    public ScrInitMenuEventThread(RegIntMeasDispCL newFrameCL) {

        super(newFrameCL);
        regIntMeasDispCL = newFrameCL;
    }

    /**
     * <p>[概 要] イベント処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void action() {

        try {

            this.sendReceive();

        } catch (ClientTimeoutException e) {
            // システム異常ログを出力
            ErrorLogHelper logHelper = new ErrorLogHelper();
            logHelper.setExecutorName(RegIntMeasDispCL.FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(MESSAGE_ID_CONNECT_TIMEOUT);
            logHelper.setMessageValues(MESSAGE_PARAM);
            logHelper.setException(e);
            logHelper.writeLog();
            // タイムアウトの発生
            this.dialog = BaseDialog.createDialog(regIntMeasDispCL,
                RegIntMeasDispCL.FUNCTION_NAME, (String) null,
                DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_CONNECT_TIMEOUT,
                MESSAGE_PARAM);

        } catch (ConnectException e) {
            // システム異常ログを出力
            ErrorLogHelper logHelper = new ErrorLogHelper();
            logHelper.setExecutorName(RegIntMeasDispCL.FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(MESSAGE_ID_CONNECT_EXCEPTION);
            logHelper.setMessageValues(MESSAGE_PARAM);
            logHelper.setException(e);
            logHelper.writeLog();
            // 通信異常の発生
            this.dialog = BaseDialog.createDialog(regIntMeasDispCL,
                RegIntMeasDispCL.FUNCTION_NAME, (String) null,
                DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_ERROR,
                MESSAGE_ID_CONNECT_EXCEPTION, MESSAGE_PARAM);
        } catch (Exception e) {
            // システム異常ログを出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(RegIntMeasDispCL.FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(MESSAGE_ID_EXCEPTION);
            logHelper.setException(e);
            logHelper.writeLog();

            // 上記以外の異常が発生
            this.dialog = BaseDialog.createDialog(regIntMeasDispCL,
                RegIntMeasDispCL.FUNCTION_NAME, (String) null,
                DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_EXCEPTION);
        }
    }

    /**
     * <p>[概 要] 画面初期表示（メニューインジケータからの起動）通信処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理正常終了時は true
     * @throws ClientTimeoutException 通信異常（タイムアウト）の場合
     * @throws ConnectException 通信異常（接続異常）の場合
     */
    protected boolean sendReceive() throws ClientTimeoutException,
        ConnectException {

        // 画面情報をクリア
        this.regIntMeasDispCL.clearDisplayInfo(true);

        ScrInitInfoGetMenuReqMsgBO scrInitInfoGetMenuReqMsgBO = new ScrInitInfoGetMenuReqMsgBO();

        // 電文ＩＤの設定
        scrInitInfoGetMenuReqMsgBO
            .setMessageId(AbstractRegIntMeasDispReqMsgBO.MESSAGE_ID);

        ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();
        try {
            int connOpcKbn = Integer.parseInt(clientCommonInfo
                .getConnOpcKbn());
            // 東西OPC識別CDの設定
            scrInitInfoGetMenuReqMsgBO.setOpcSbtCd(connOpcKbn);
        } catch (NumberFormatException e) {
            throw new ConnectException("connOpcKbn is not number ["
                + clientCommonInfo.getConnOpcKbn() + "]");
        } catch (NullPointerException e) {
            throw new ConnectException("nconnOpcKbn is null");
        }

        // 送信元機能ＩＤの設定
        scrInitInfoGetMenuReqMsgBO
            .setSenderFunctionId(RegIntMeasDispCL.FUNCTION_ID);

        // 送信元機能名の設定
        scrInitInfoGetMenuReqMsgBO
            .setSenderFunctionName(RegIntMeasDispCL.FUNCTION_NAME);

        // 分岐タイプ（画面初期表示処理（メニュー起動））の設定
        scrInitInfoGetMenuReqMsgBO
            .setDesisionType(AbstractRegIntMeasDispReqMsgBO.DESISION_TYPE_P_1);

        if (MHH.isDebug()) {
            MHH.debug(String.valueOf(scrInitInfoGetMenuReqMsgBO));
        }

        // 非常中パスの同期処理
        ICsMessage csMessage = CommunicationClient.getInstance()
            .sendReceiveByTempraryPath(scrInitInfoGetMenuReqMsgBO);

        if (MHH.isDebug()) {
            MHH.debug(String.valueOf(csMessage));
        }

        // メッセージIDを判定
        if (AbstractRegIntMeasDispReqMsgBO.MESSAGE_ID.equals(csMessage
            .getMessageId())) {

            // 応答電文を取得
            ScrInitInfoGetMenuReplyMsgBO scrInitInfoGetMenuReplyMsgBO = (ScrInitInfoGetMenuReplyMsgBO) csMessage;
            // メッセージＩＤの設定
            if (scrInitInfoGetMenuReplyMsgBO.isProcessResultNormal()) {
                // 結果が正常のとき

                // 定間隔計測取得間隔（秒単位）
                long regIntMeasInterval = scrInitInfoGetMenuReplyMsgBO
                    .getRegIntMeasInterval();
                // ビルランクリスト情報
                ListInfoBO[] blrankListInfoBO = scrInitInfoGetMenuReplyMsgBO
                    .getBlrankListInfoBO();
                // 監視収容状態リスト情報
                ListInfoBO[] monitorReceptStatListInfoBO = scrInitInfoGetMenuReplyMsgBO
                    .getMonitorReceptStatListInfoBO();
                // 設備状態リスト情報
                ListInfoBO[] equipStatListInfoBO = scrInitInfoGetMenuReplyMsgBO
                    .getEquipStatListInfoBO();

                // 画面に初期情報を設定
                this.regIntMeasDispCL.setScrInitInfo(regIntMeasInterval,
                    blrankListInfoBO, monitorReceptStatListInfoBO,
                    equipStatListInfoBO);

                this.regIntMeasDispCL.setInitSuccess();

                return true;
            } else {
                // 結果が正常以外のとき

                // ダイアログを設定
                this.dialog = BaseDialog.createDialog(this.regIntMeasDispCL,
                    RegIntMeasDispCL.FUNCTION_NAME,
                    scrInitInfoGetMenuReplyMsgBO.getOccurenceTimeStamp(),
                    DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR,
                    scrInitInfoGetMenuReplyMsgBO.getDialogMessageId(),
                    scrInitInfoGetMenuReplyMsgBO.getDialogMessage());
                return false;
            }
        } else {
            throw new ConnectException("no such message id ["
                + csMessage.getMessageId() + "]");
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

            SwingUtilities.invokeLater(new Runnable() {

                public void run() {

                    // ダイアログを表示
                    dialog.showDialog();
                }
            });

        }
    }

}

/*
 * $Log: ScrInitMenuEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */