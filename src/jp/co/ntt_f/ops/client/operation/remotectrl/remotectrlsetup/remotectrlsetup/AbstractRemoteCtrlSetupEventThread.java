package jp.co.ntt_f.ops.client.operation.remotectrl.remotectrlsetup.remotectrlsetup;

import javax.swing.SwingUtilities;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.AbstractEventThread;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.exception.ClientTimeoutException;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 遠隔制御設定機能の抽象イベントスレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JClass 6.3</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
abstract class AbstractRemoteCtrlSetupEventThread extends AbstractEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractRemoteCtrlSetupEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(AbstractRemoteCtrlSetupEventThread.class);

    /**
     * 接続の取得に失敗した場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_CONNECT_EXCEPTION = "CZ00103";

    /**
     * 接続時タイムアウトの場合のメッセージＩＤです。
     */
    protected static final String MESSAGE_ID_CONNECT_TIMEOUT = "CZ00104";

    /**
     * 処理例外の場合のメッセージＩＤです。
     */
    protected static final String MESSAGE_ID_EXCEPTION = "CZ00102";

    /**
     * 接続時タイムアウト、通信異常の時にメッセージに付与するパラメータです。
     */
    protected static final String[] MESSAGE_PARAM = {"端末", "業務・配信サーバ"};

    /**
     * ダイアログです。
     * 処理中に何らかの異常でダイアログを表示するときに設定されます。
     */
    protected BaseDialog dialog;

    /**
     * 遠隔制御設定画面です。
     */
    protected RemoteCtrlSetupCL remoteCtrlSetupCL;

    /**
     * 選択状態だった監視装置IDです。
     */
    protected String selectedSotiId;

    /**
     * 選択されていたフロアコンボボックスアイテムです。
     */
    protected int selectedItemFloor = NullValueConstants.INT_NULL;

    /**
     * 選択されていた資産管理会社コンボボックスアイテムです。
     */
    protected int selectedItemSisnkai = NullValueConstants.INT_NULL;

    /**
     * 選択されていた設備群コンボボックスアイテムです。
     */
    protected int selectedItemSotign = NullValueConstants.INT_NULL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRemoteCtrlSetupCL 遠隔制御設定画面
     */
    protected AbstractRemoteCtrlSetupEventThread(
                    RemoteCtrlSetupCL newRemoteCtrlSetupCL) {

        super(newRemoteCtrlSetupCL);
        remoteCtrlSetupCL = newRemoteCtrlSetupCL;

    }


    /**
     * <p>[概 要] 通信処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 正常終了時は true
     * @throws ClientTimeoutException 応答タイムアウトの場合
     * @throws ConnectException 接続例外の場合
     */
    protected abstract boolean sendReceive() throws ClientTimeoutException,
                    ConnectException;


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
            logHelper.setExecutorName(RemoteCtrlSetupCL.FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(MESSAGE_ID_CONNECT_TIMEOUT);
            logHelper.setMessageValues(MESSAGE_PARAM);
            logHelper.setException(e);
            logHelper.writeLog();
            // タイムアウトの発生
            this.dialog = BaseDialog.createDialog(remoteCtrlSetupCL,
                            RemoteCtrlSetupCL.FUNCTION_NAME, (String) null,
                            DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_ERROR,
                            MESSAGE_ID_CONNECT_TIMEOUT, MESSAGE_PARAM);

        } catch (ConnectException e) {
            // システム異常ログを出力
            ErrorLogHelper logHelper = new ErrorLogHelper();
            logHelper.setExecutorName(RemoteCtrlSetupCL.FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(MESSAGE_ID_CONNECT_EXCEPTION);
            logHelper.setMessageValues(MESSAGE_PARAM);
            logHelper.setException(e);
            logHelper.writeLog();
            // 通信異常の発生
            this.dialog = BaseDialog.createDialog(remoteCtrlSetupCL,
                            RemoteCtrlSetupCL.FUNCTION_NAME, (String) null,
                            DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_ERROR,
                            MESSAGE_ID_CONNECT_EXCEPTION, MESSAGE_PARAM);
        } catch (Exception e) {
            // システム異常ログを出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(RemoteCtrlSetupCL.FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(MESSAGE_ID_EXCEPTION);
            logHelper.setException(e);
            logHelper.writeLog();

            // 上記以外の異常が発生
            this.dialog = BaseDialog.createDialog(remoteCtrlSetupCL,
                            RemoteCtrlSetupCL.FUNCTION_NAME, (String) null,
                            DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_ERROR,
                            MESSAGE_ID_EXCEPTION);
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
 * $Log: AbstractRemoteCtrlSetupEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */