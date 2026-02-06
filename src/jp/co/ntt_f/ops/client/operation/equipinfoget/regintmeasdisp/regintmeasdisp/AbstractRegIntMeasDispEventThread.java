package jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.regintmeasdisp;

import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.AbstractEventThread;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.exception.ClientTimeoutException;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 定間隔計測表示の通信処理を行う場合のイベント処理を非同期で行う抽象スレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JClass 6.3</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public abstract class AbstractRegIntMeasDispEventThread extends AbstractEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractRegIntMeasDispEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
        .getMessageHandlingHelper(AbstractRegIntMeasDispEventThread.class);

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
     * 定間隔計測表示画面です。
     */
    protected RegIntMeasDispCL regIntMeasDispCL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRegIntMeasDispCL 定間隔計測表示画面
     */
    public AbstractRegIntMeasDispEventThread(
        RegIntMeasDispCL newRegIntMeasDispCL) {
        super(newRegIntMeasDispCL);
        this.regIntMeasDispCL = newRegIntMeasDispCL;
    }

    /**
     * <p>[概 要] 通信処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理正常終了時は true
     * @throws ClientTimeoutException 通信異常（タイムアウト）の場合
     * @throws ConnectException 通信異常（接続異常）の場合
     */
    protected abstract boolean sendReceive() throws ClientTimeoutException,
        ConnectException;

    /**
     * <p>[概 要] このスレッドが処理中にステータスラベルへ表示させるメッセージの ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メッセージの ID
     */
    protected String getRunnningMessageId() {

        return "CZ00107";
    }

    /**
     * <p>[概 要] このスレッドが処理中にステータスラベルへ表示させるメッセージのパラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メッセージのパラメータ
     */
    protected String[] getRunnningMessageParameter() {

        return null;
    }

    /**
     * <p>[概 要] イベント処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void action() {

        regIntMeasDispCL.setEnabled(false);

        // メッセージを取得
        String running = MessageHandlerUtil.getMessage(getRunnningMessageId(),
            getRunnningMessageParameter());
        regIntMeasDispCL.setMessageText(running);
        try {

            boolean result = sendReceive();
            if (result) {
                regIntMeasDispCL.setMessageText(null);
            }

        } catch (ClientTimeoutException e) {
            // システム異常ログを出力
            ErrorLogHelper logHelper = new ErrorLogHelper();
            logHelper.setExecutorName(RegIntMeasDispCL.FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(MESSAGE_ID_CONNECT_TIMEOUT);
            logHelper.setMessageValues(MESSAGE_PARAM);
            logHelper.setException(e);
            logHelper.writeLog();

            // メッセージを取得
            String message = MessageHandlerUtil.getMessage(
                MESSAGE_ID_CONNECT_TIMEOUT, MESSAGE_PARAM);
            // タイムアウトの発生
            regIntMeasDispCL.setMessageText(message);
        } catch (ConnectException e) {
            // システム異常ログを出力
            ErrorLogHelper logHelper = new ErrorLogHelper();
            logHelper.setExecutorName(RegIntMeasDispCL.FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(MESSAGE_ID_CONNECT_EXCEPTION);
            logHelper.setMessageValues(MESSAGE_PARAM);
            logHelper.setException(e);
            logHelper.writeLog();

            // メッセージを取得
            String message = MessageHandlerUtil.getMessage(
                MESSAGE_ID_CONNECT_EXCEPTION, MESSAGE_PARAM);
            // タイムアウトの発生
            regIntMeasDispCL.setMessageText(message);
        } catch (Exception e) {
            // システム異常ログを出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(RegIntMeasDispCL.FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(MESSAGE_ID_EXCEPTION);
            logHelper.setException(e);
            logHelper.writeLog();

            // 上記以外の異常が発生
            // メッセージを取得
            String message = MessageHandlerUtil
                .getMessage(MESSAGE_ID_EXCEPTION);
            // タイムアウトの発生
            regIntMeasDispCL.setMessageText(message);
        }
        regIntMeasDispCL.setEnabled(true);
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
 * $Log: AbstractRegIntMeasDispEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */