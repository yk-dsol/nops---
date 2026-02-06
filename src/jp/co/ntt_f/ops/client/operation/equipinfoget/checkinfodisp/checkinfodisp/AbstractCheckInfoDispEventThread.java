package jp.co.ntt_f.ops.client.operation.equipinfoget.checkinfodisp.checkinfodisp;

import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.AbstractEventThread;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.exception.ClientTimeoutException;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 診断情報表示機能の抽象イベントスレッドです。</p>
 * <p>[詳 細] このクラスの #run() では初期情報取得処理を行った後に
 *            #sendReceive() のメソッドを呼び出します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JClass 6.3</p>
 * <p>[履 歴] 2007/01/23 v2_2-22 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆 初版
 * @author 2007/01/23 野崎 啓史 v2_2-22 変更
 */
abstract class AbstractCheckInfoDispEventThread extends AbstractEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractCheckInfoDispEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(AbstractCheckInfoDispEventThread.class);

    /**
     * 通信異常の場合のメッセージＩＤです。
     */
    protected static final String MESSAGE_ID_CONNECT_EXCEPTION = "CZ00103";

    /**
     * 接続時タイムアウトの場合のメッセージＩＤです。
     */
    protected static final String MESSAGE_ID_CONNECT_TIMEOUT = "CZ00104";

    /**
     * 処理例外の場合のメッセージＩＤです。
     */
    protected static final String MESSAGE_ID_EXCEPTION = "CZ00102";

    /**
     * 結果が0件のときのメッセージＩＤです。
     */
    protected static final String MESSAGE_ID_CZ00014 = "CZ00014";

    /**
     * 接続時タイムアウト、通信異常の時にメッセージに付与するパラメータです。
     */
    protected static final String[] MESSAGE_PARAM = {"端末", "業務サーバ"};

    /**
     * 処理中のメッセージＩＤです。
     */
    protected static final String MESSAGE_ID_RUNNING = "CZ00107";

    /**
     * 診断情報表示画面です。
     */
    protected CheckInfoDispCL frameCL;

    /**
     * 応答で設定されていたメッセージです。
     */
    protected String dialogMessage;

    /**
     * 応答で設定されていたメッセージＩＤです。
     */
    protected String dialogMessageId;

    //v2_2-22 削除開始
    ///**
    // * 応答で設定されていた発生時刻です。
    // */
    //protected String dialogDate;
    //v2_2-22 削除終了

    //v2_2-22 追加開始
    /**
     * 処理前に設定されていたメッセージです。
     */
    protected String lastMessage = null;
    //v2_2-22 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newframeCL 診断情報表示画面
     */
    public AbstractCheckInfoDispEventThread(CheckInfoDispCL newframeCL) {
        super(newframeCL);
        this.frameCL = newframeCL;
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/02/03 v2_2-22 追加</p>
     * @param newframeCL 診断情報表示画面
     * @param message 処理前に設定されていたメッセージ
     */
    public AbstractCheckInfoDispEventThread(CheckInfoDispCL newframeCL, String message) {
        super(newframeCL);
        this.frameCL = newframeCL;
        this.lastMessage = message;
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

        this.frameCL.setEnabled(false);
        try {
            // 処理中メッセージを取得
            String message = MessageHandlerUtil.getMessage(MESSAGE_ID_RUNNING,
                            null);

            // 画面ステータスパネルへ処理中メッセージを設定
            this.frameCL.setMessage(message);

            // 通信処理
            boolean result = sendReceive();


            if (result) {
                // 結果が正常終了のとき

                this.frameCL.setEnabled(true);
            } else {

                // 画面ステータスパネルへメッセージを設定
                this.frameCL.setMessage(dialogMessage);
                //v2_2-22 削除行
                //this.frameCL.setEnabled(true);
            }

        } catch (ClientTimeoutException e) {
            // タイムアウトが発生した場合

            // システム異常ログを出力
            ErrorLogHelper logHelper = new ErrorLogHelper();
            logHelper.setExecutorName(CheckInfoDispCL.FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(MESSAGE_ID_CONNECT_TIMEOUT);
            logHelper.setMessageValues(MESSAGE_PARAM);
            logHelper.setException(e);
            logHelper.writeLog();

            //v2_2-22 変更開始
            //// メッセージを取得
            //String message = MessageHandlerUtil.getMessage(
            //                MESSAGE_ID_CONNECT_TIMEOUT, MESSAGE_PARAM);

            //// 画面ステータスパネルへメッセージを設定
            //this.frameCL.setMessage(message);
            //this.frameCL.setEnabled(true);
            // ダイアログを作成し表示
            this.frameCL.setMessage(lastMessage);
            BaseDialog dialog = BaseDialog.createDialog(frameCL, CheckInfoDispCL.FUNCTION_NAME,
                    null, DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_CONNECT_TIMEOUT, MESSAGE_PARAM);
            dialog.showDialog();
            //v2_2-22 変更終了
        } catch (ConnectException e) {
            // 接続例外が発生した場合

            // システム異常ログを出力
            ErrorLogHelper logHelper = new ErrorLogHelper();
            logHelper.setExecutorName(CheckInfoDispCL.FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(MESSAGE_ID_CONNECT_EXCEPTION);
            logHelper.setMessageValues(MESSAGE_PARAM);
            logHelper.setException(e);
            logHelper.writeLog();

            //v2_2-22 変更開始
            //// メッセージを取得
            //String message = MessageHandlerUtil.getMessage(
            //                MESSAGE_ID_CONNECT_EXCEPTION, MESSAGE_PARAM);

            //// 画面ステータスパネルへメッセージを設定
            //this.frameCL.setMessage(message);
            //this.frameCL.setEnabled(true);
            // ダイアログを作成し表示
            this.frameCL.setMessage(lastMessage);
            BaseDialog dialog = BaseDialog.createDialog(frameCL, CheckInfoDispCL.FUNCTION_NAME,
                    null, DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_CONNECT_EXCEPTION, MESSAGE_PARAM);
            dialog.showDialog();
            //v2_2-22 変更終了
        } catch (Exception e) {
            // その他の例外が発生した場合

            // システム異常ログを出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(CheckInfoDispCL.FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(MESSAGE_ID_EXCEPTION);
            logHelper.setException(e);
            logHelper.writeLog();

            //v2_2-22 変更開始
            //// メッセージを取得
            //String message = MessageHandlerUtil.getMessage(
            //                MESSAGE_ID_EXCEPTION, null);

            //// 画面ステータスパネルへメッセージを設定
            //this.frameCL.setMessage(message);
            //this.frameCL.setEnabled(true);
            // ダイアログを作成し表示
            this.frameCL.setMessage(lastMessage);
            BaseDialog dialog = BaseDialog.createDialog(frameCL, CheckInfoDispCL.FUNCTION_NAME,
                    null, DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_EXCEPTION);
            dialog.showDialog();
            //v2_2-22 変更終了
        }
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 何も行いません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void initialize() {
    }

    /**
     * <p>[概 要] イベント前処理を実行します。</p>
     * <p>[詳 細] 何も行いません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void preAction() {
    }

    /**
     * <p>[概 要] 終了前処理を実行します。</p>
     * <p>[詳 細] 何も行いません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void preTerminate() {
    }

}

/*
 * $Log: AbstractCheckInfoDispEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */