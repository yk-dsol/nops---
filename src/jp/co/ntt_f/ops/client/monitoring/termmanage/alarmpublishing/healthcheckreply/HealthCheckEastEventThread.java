package jp.co.ntt_f.ops.client.monitoring.termmanage.alarmpublishing.healthcheckreply;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.client.base.control.AbstractEventThread;
import jp.co.ntt_f.ops.client.base.exception.ClientTimeoutException;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.healthcheckreply.HealthCheckReplyBO;

/**
 * <p>[概 要] 東配信ＳＶのヘルスチェック応答のイベント処理を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 処理中ダイアログの表示は行いません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 笹本 雅也
 */
public final class HealthCheckEastEventThread extends AbstractEventThread  {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: HealthCheckEastEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能IDです。
     */
    public static final String FUNCTION_ID = "B012800";

    /**
     * 画面名称です。
     */
    public static final String FUNCTION_NAME = "東配信ＳＶヘルスチェック応答機能";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected HealthCheckEastEventThread() {
        super(null);
    }

    /**
     * <p>[概 要] 東配信ＳＶヘルスチェック応答機能イベント処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void action() {

        AbstractCsMessage replyMessage = new HealthCheckReplyBO();
        try {

            // 送信電文情報設定
            replyMessage.setOpcSbtCd(OpsSbtCdConstants.EAST);
            replyMessage.setSenderFunctionId(FUNCTION_ID);
            replyMessage.setSenderFunctionName(FUNCTION_NAME);

            // 常駐パスで接続を行う
            CommunicationClient.getInstance().sendReceiveByStationedPath(replyMessage);

        } catch (ConnectException e1) {

            replyMessage.setDialogMessageId("CZ00103");
            writeErrorLog(replyMessage, e1);

        } catch (ClientTimeoutException e2) {

            replyMessage.setDialogMessageId("CZ00104");
            writeErrorLog(replyMessage, e2);

        }

    }

    /**
     * <p>[概 要] スレッド処理における初期処理をオーバーライドします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void initialize() {
    }

    /**
     * <p>[概 要] スレッド処理におけるイベント前処理をオーバーライドします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void preAction() {
    }

    /**
     * <p>[概 要] スレッド処理における終了前処理をオーバーライドします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void preTerminate() {
    }

    /**
     * <p>[概 要] スレッド処理における終了処理をオーバーライドします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void terminate() {
    }

    /**
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message CSメッセージ
     * @param t 発生例外
     */
    private void writeErrorLog(AbstractCsMessage message, Throwable t) {

        //エラーログ処理
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(message.getPersonalUserId());
        logHelper.setMessageValues(new String[]{"端末", "配信サーバ"});
        logHelper.setMessageId(message.getDialogMessageId());
        logHelper.setException(t);
        logHelper.writeLog();

    }

}

/*
 * $Log: HealthCheckEastEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
