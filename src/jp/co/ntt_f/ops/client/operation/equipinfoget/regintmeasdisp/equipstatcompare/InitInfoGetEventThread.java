package jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.equipstatcompare;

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
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.equipstatcompare.EquipStatCompareInitInfoGetReqMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.equipstatcompare.EquipStatCompareInitInfoGetRsltMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 初期情報取得イベントスレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JClass 6.3</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 */
final class InitInfoGetEventThread extends AbstractEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InitInfoGetEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * ダイアログです。
     * 処理中に何らかの異常でダイアログを表示するときに設定されます。
     */
    protected BaseDialog dialog;

    /**
     * 設備状態選択画面です。
     */
    private EquipStatCompareCL frameCL;

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(InitInfoGetEventThread.class);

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
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEquipStatCompareCL 設備状態選択画面
     */
    public InitInfoGetEventThread(EquipStatCompareCL newEquipStatCompareCL) {

        super(newEquipStatCompareCL);
        this.frameCL = newEquipStatCompareCL;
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
            // システム異常ログを出力
            ErrorLogHelper logHelper = new ErrorLogHelper();
            logHelper.setExecutorName(EquipStatCompareCL.FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(LOG_MESSAGE_ID_CONNECT_TIMEOUT);
            logHelper.setMessageValues(new String[]{"端末～業務サーバ"});
            logHelper.setException(e);
            logHelper.writeLog();
            // タイムアウトの発生
            this.dialog = BaseDialog.createDialog(frameCL, EquipStatCompareCL.FUNCTION_NAME,
                            (String) null, DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_CONNECT_TIMEOUT,
                            new String[]{"端末", "業務サーバ"});

        } catch (ConnectException e) {
            // システム異常ログを出力
            ErrorLogHelper logHelper = new ErrorLogHelper();
            logHelper.setExecutorName(EquipStatCompareCL.FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(LOG_MESSAGE_ID_CONNECT_EXCEPTION);
            logHelper.setMessageValues(new String[]{"端末～業務サーバ"});
            logHelper.setException(e);
            logHelper.writeLog();
            // 通信異常の発生
            this.dialog = BaseDialog.createDialog(frameCL, EquipStatCompareCL.FUNCTION_NAME,
                            (String) null, DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_CONNECT_EXCEPTION,
                            new String[]{"端末", "業務サーバ"});
        } catch (Exception e) {
            // システム異常ログを出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(EquipStatCompareCL.FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(LOG_MESSAGE_ID_EXCEPTION);
            logHelper.setException(e);
            logHelper.writeLog();

            // 上記以外の異常が発生
            this.dialog = BaseDialog.createDialog(frameCL, EquipStatCompareCL.FUNCTION_NAME,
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

        // ダイアログが存在するとき
        if (dialog != null) {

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
        EquipStatCompareInitInfoGetReqMsgBO requestMessage = new EquipStatCompareInitInfoGetReqMsgBO();

        // 設備状態比較画面受取パラメータ
        EquipStatCompareCP cp = frameCL.getEquipStatCompareCP();

        // 東西ＯＰＣ識別ＣＤを設定
        requestMessage.setOpcSbtCd(cp.getOpcSbtCd());

        // 送信元機能ＩＤを設定
        requestMessage.setSenderFunctionId(EquipStatCompareCL.FUNCTION_ID);

        // 送信元機能名を設定
        requestMessage.setSenderFunctionName(EquipStatCompareCL.FUNCTION_NAME);

        // ビルＩＤを設定
        requestMessage.setBillId(cp.getBillId());

        // スナップグループ管理ＩＤ１を設定
        requestMessage.setSnapGid1(cp.getSnapGId1());

        // スナップ種別１を設定
        requestMessage.setSnapSbt1(cp.getSnapSbt1());

        // 記録日時１を設定
        requestMessage.setKirokuMdt1(cp.getKirokuMdt1());

        // スナップグループ管理ＩＤ２を設定
        requestMessage.setSnapGid2(cp.getSnapGId2());

        // スナップ種別２を設定
        requestMessage.setSnapSbt2(cp.getSnapSbt2());

        // 記録日時２を設定
        requestMessage.setKirokuMdt2(cp.getKirokuMdt2());

        if (MHH.isDebug()) {
            MHH.debug("初期情報要求電文：" + requestMessage.toString());
        }

        // 一時パスで送受信
        ICsMessage csMessage = CommunicationClient.getInstance()
                        .sendReceiveByTempraryPath(requestMessage);

        if (MHH.isDebug()) {
            MHH.debug(String.valueOf(csMessage));
        }

        // 診断情報取得応答電文を取得
        final EquipStatCompareInitInfoGetRsltMsgBO responseMessage =
                            (EquipStatCompareInitInfoGetRsltMsgBO) csMessage;

        // メッセージIDを判定
        if (EquipStatCompareInitInfoGetReqMsgBO.MESSAGE_ID.equals(responseMessage
                        .getMessageId())) {

            // 結果が正常のとき
            if (responseMessage.isProcessResultNormal()) {

                // 取得結果を画面に反映
                frameCL.updateByDoubleBuffering(responseMessage);

                return true;

            // 結果が正常以外のとき
            } else {
                // ダイアログを設定
                dialog = BaseDialog.createDialog(frameCL,
                                                EquipStatCompareCL.FUNCTION_NAME,
                                                responseMessage.getOccurenceTimeStamp(),
                                                DialogConstants.BUTTON_KIND_OK,
                                                DialogConstants.MESSAGE_KIND_ERROR,
                                                responseMessage.getDialogMessageId(),
                                                responseMessage.getDialogMessage());
                return false;
            }
        } else {

            throw new ConnectException("no such message id ["
                            + csMessage.getMessageId() + "]");
        }
    }
}

/*
 * $Log: InitInfoGetEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
