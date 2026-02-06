package jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.equipstatsel;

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
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.equipstatsel.AbstractEquipStatSelRequestMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.equipstatsel.DelTaishoFlgUpdReqMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.equipstatsel.DelTaishoFlgUpdRsltMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.equipstatsel.InitInfoGetRsltMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 削除対象フラグ更新処理を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JClass 6.3</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 */
public final class DelTaishoFlgUpdEventThread extends AbstractEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DelTaishoFlgUpdEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(DelTaishoFlgUpdEventThread.class);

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
     * ダイアログです。
     * 処理中に何らかの異常でダイアログを表示するときに設定されます。
     */
    private BaseDialog dialog;

    /**
     * 設備状態選択画面です。
     */
    private EquipStatSelCL frameCL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newframeCL 設備状態選択画面
     */
    public DelTaishoFlgUpdEventThread(EquipStatSelCL newframeCL) {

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

            this.requestDelTaishoFlgUpd();

        } catch (ClientTimeoutException e) {
            // システム異常ログを出力
            ErrorLogHelper logHelper = new ErrorLogHelper();
            logHelper.setExecutorName(EquipStatSelCL.FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(LOG_MESSAGE_ID_CONNECT_TIMEOUT);
            logHelper.setMessageValues(new String[]{"端末～業務サーバ"});
            logHelper.setException(e);
            logHelper.writeLog();
            // タイムアウトの発生
            this.dialog = BaseDialog.createDialog(frameCL, EquipStatSelCL.FUNCTION_NAME,
                            (String) null, DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_CONNECT_TIMEOUT,
                            new String[]{"端末", "業務サーバ"});

        } catch (ConnectException e) {
            // システム異常ログを出力
            ErrorLogHelper logHelper = new ErrorLogHelper();
            logHelper.setExecutorName(EquipStatSelCL.FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(LOG_MESSAGE_ID_CONNECT_EXCEPTION);
            logHelper.setMessageValues(new String[]{"端末～業務サーバ"});
            logHelper.setException(e);
            logHelper.writeLog();
            // 通信異常の発生
            this.dialog = BaseDialog.createDialog(frameCL, EquipStatSelCL.FUNCTION_NAME,
                            (String) null, DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_CONNECT_EXCEPTION,
                            new String[]{"端末", "業務サーバ"});
        } catch (Exception e) {
            // システム異常ログを出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(EquipStatSelCL.FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(LOG_MESSAGE_ID_EXCEPTION);
            logHelper.setException(e);
            logHelper.writeLog();

            // 上記以外の異常が発生
            this.dialog = BaseDialog.createDialog(frameCL, EquipStatSelCL.FUNCTION_NAME,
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
     * <p>[概 要] 削除対象フラグ更新処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 結果
     * @throws ClientTimeoutException 応答タイムアウトの場合
     * @throws ConnectException 接続例外の場合
     */
    private boolean requestDelTaishoFlgUpd()
                    throws ClientTimeoutException, ConnectException {

        // 削除対象フラグ更新要求電文を生成
        DelTaishoFlgUpdReqMsgBO requestMessage = new DelTaishoFlgUpdReqMsgBO();

        // メッセージＩＤを設定
        requestMessage.setMessageId(DelTaishoFlgUpdReqMsgBO.MESSAGE_ID);

        EquipStatSelCP cp = frameCL.getCp();
        InitInfoGetRsltMsgBO initInfo = frameCL.getInitInfoGetRsltMsg();
        // 押下された保護トグルボタンの行インデックスを取得
        int selectedIdx = frameCL.getSelectedIdxHogo();

        // 東西ＯＰＣ識別ＣＤを設定
        requestMessage.setOpcSbtCd(cp.getOpcSbtCd());

        // 送信元機能ＩＤを設定
        requestMessage.setSenderFunctionId(EquipStatSelCL.FUNCTION_ID);

        // 送信元機能名を設定
        requestMessage.setSenderFunctionName(EquipStatSelCL.FUNCTION_NAME);

        // デシジョンポイントの分岐を設定
        requestMessage.setDesisionType(AbstractEquipStatSelRequestMsgBO.DESISION_TYPE_P_2);

        // ビルＩＤを設定
        requestMessage.setBillId(cp.getBillId());

        // スナップグループ管理ＩＤを設定
        requestMessage.setSnapGId(initInfo.getSetubiStateSnapGId()[selectedIdx]);

        // 保護区分を設定
        requestMessage.setHogoKbn(frameCL.getHogoKbn());

        // スナップ種別を設定
        requestMessage.setSnapSbt(initInfo.getSetubiStateSnapSbt()[selectedIdx]);

        if (MHH.isDebug()) {
            MHH.debug("削除対象フラグ更新要求電文 [" + requestMessage.toString() + "]");
        }

        // 非常駐パスの同期処理
        ICsMessage csMessage = CommunicationClient.getInstance()
                        .sendReceiveByTempraryPath(requestMessage);

        // 削除対象フラグ更新結果電文を取得
        DelTaishoFlgUpdRsltMsgBO rsltMessage = (DelTaishoFlgUpdRsltMsgBO) csMessage;

        if (MHH.isDebug()) {
            MHH.debug("削除対象フラグ更新結果電文 [" + rsltMessage.toString() + "]");
        }

        // メッセージIDを判定
        if (rsltMessage.getMessageId().equals(
                DelTaishoFlgUpdReqMsgBO.MESSAGE_ID)) {

            if (rsltMessage.isProcessResultNormal()) {
                // 結果が正常の場合

                // ダイアログを設定
                this.dialog = BaseDialog.createDialog(frameCL, EquipStatSelCL.FUNCTION_NAME,
                        rsltMessage.getOccurenceTimeStamp(), DialogConstants.BUTTON_KIND_OK,
                                DialogConstants.MESSAGE_KIND_INFORMATION, rsltMessage.getDialogMessageId(),
                                rsltMessage.getDialogMessage());
                return true;
            } else {
                // 結果が正常以外の場合

                // 保護トグルボタンを押下前の状態に設定する
                frameCL.setSelectedToggleBtn();

                // ダイアログを設定
                this.dialog = BaseDialog.createDialog(frameCL, EquipStatSelCL.FUNCTION_NAME,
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
 * $Log: DelTaishoFlgUpdEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */