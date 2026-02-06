package jp.co.ntt_f.ops.mediation.base.services.eis.mure;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IMessage;
import jp.co.nttcom.raspberry.services.clientnotification.ComwareCommunicationManagerException;
import jp.co.nttcom.raspberry.services.clientnotification.DisconnectEvent;

import jp.co.ntt_f.ops.base.message.eis.AbstractMureMessage;
import jp.co.ntt_f.ops.base.services.eis.AbstractMessageReceipt;
//CWK2-0059FC2 削除行
//import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;

//CWK2-0058FC2 追加行
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
//CWK2-0059FC2 追加行
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;

/**
 * <p>[概 要] MURE/IMRE から受信した電文を受け取るリスナです。</p>
 * <p>[詳 細] 受信した電文の業務識別子に関連付けられたビジネスコンポーネントを
 *            実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0039SP  対応。<br>
 *            CWK2-0058FC2 対応。<br>
 *            CWK2-0059FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 * @author 2006/03/28 重井 真 CWK2-0039SP  ログ改善
 * @author 2006/08/01 重井 真 CWK2-0058FC2 メッセージ種別変更
 * @author 2006/08/01 重井 真 CWK2-0059FC2 メッセージ種別変更
 */
public final class MureMessageReceipt extends AbstractMessageReceipt {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MureMessageReceipt.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "MURE/IMRE電文振分処理";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(MureMessageReceipt.class);

    /**
     * 非同期遅延応答電文の業務識別子です。
     */
    private static final String ASYNCRO_LATE_REPLY = "M1050103";

    /**
     * ヘルスチェック応答電文の業務識別子です。
     */
    private static final String HEALTH_CHECK_REPLY = "M1020103";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MureMessageReceipt() {
    }

    /**
     * <p>[概 要] MURE/IMRE から受信した電文を受け取ります。</p>
     * <p>[詳 細] 電文を送信した MURE/IMRE が管理下にあるかどうかをチェックして、
     *            管理下にある場合のみ受信した電文の業務識別子に関連付けられた
     *            ビジネスコンポーネントを実行します。
     *            管理下にない場合は不正な電文の受信とみなし、ログを出力して
     *            電文を破棄します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param clientId クライアント ID
     * @param message 受信した電文
     * @throws ComwareCommunicationManagerException メッセージ ID に関連付けられた
     *         ビジネスコンポーネントが存在しない、またはビジネスコンポーネントの
     *         生成に失敗した場合
     */
    public void notifyReceipt(String clientId, IMessage message)
        throws ComwareCommunicationManagerException
    {

        String messageId = message.getMessageId();

        // 受信した電文に対応する業務処理が存在しないことが明確な場合には即座に破棄する
        if (messageId.equals(ASYNCRO_LATE_REPLY)
            || messageId.equals(HEALTH_CHECK_REPLY)) {
            MHH.debug("Received message (" + messageId + ") was destructed");
            return;
        }

        AbstractMureMessage mureMessage = (AbstractMureMessage)message;

        String ipAddress = mureMessage.getIpAddress();

        MureCommonInfoHolder holder = MureCommonInfoHolder.getInstance();
        MureCommonInfo mureInfo = holder.get(ipAddress);

        if (mureInfo != null) {
            if (!mureInfo.isManaged()) {
                // MURE/IMRE が管理対象外だった場合は受信した電文を破棄する
                //CWK2-0059FC2 修正開始
                //writeMessageDestructionLog("LJ01003", mureMessage);
                InformationLogHelper infoLogHelper = new InformationLogHelper();
                infoLogHelper.setExecutorName(FUNCTION_NAME);
                infoLogHelper.setMessageId("LJ01003");
                infoLogHelper.setMessageValues(new Object[] {ipAddress, message});
                infoLogHelper.writeLog();
                //CWK2-0059FC2 修正終了
                return;
            }
        } else {
            // (まずありえないが) MURE/IMRE との着呼コネクションがすでに
            // 切断されている場合は受信した電文を破棄する
            //CWK2-0058FC2 修正開始
            //writeMessageDestructionLog("LJ01002", mureMessage);
            WarningLogHelper warnLogHelper = new WarningLogHelper();
            warnLogHelper.setExecutorName(FUNCTION_NAME);
            warnLogHelper.setMessageId("LJ01002");
            warnLogHelper.setMessageValues(new Object[] {ipAddress, message});
            warnLogHelper.writeLog();
            //CWK2-0058FC2 修正終了
            return;
        }

        // 高負荷状態判定処理を実行する
        MureUtil.monitorPerformance(mureInfo);

        //CWK2-0039SP 追加開始
        // ログトレースキーを設定する
        StringBuffer sb = new StringBuffer();
        sb.append("EQ-");
        sb.append(ipAddress);
        sb.append('-');
        sb.append(System.currentTimeMillis());
        mureMessage.setLogTraceKey(new String(sb));
        //CWK2-0039SP 追加終了

        // 受信した電文に対応する業務処理を実行する
        executeBusinessComponent(message);

    }

    /**
     * <p>[概 要] MURE/IMRE とのコネクション切断通知を受け取ります。</p>
     * <p>[詳 細] 何もしません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event 切断通知イベント
     */
    public void notifyEisDisconnect(DisconnectEvent event) {
    }

    /**
     * <p>[概 要] このリスナで電文を破棄した場合のログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0059FC2 対応により削除。</p>
     * @param messageId メッセージ ID
     * @param message 受信した電文
     */
    //private void writeMessageDestructionLog(
    //    String messageId,
    //    AbstractMureMessage message
    //) {
    //
    //    ErrorLogHelper logHelper = new ErrorLogHelper();
    //    logHelper.setExecutorName(FUNCTION_NAME);
    //    logHelper.setMessageId(messageId);
    //    logHelper.setMessageValues(
    //        new Object[] {message.getIpAddress(), message.toString()});
    //    logHelper.writeLog();
    //
    //}

}

/*
 * $Log: MureMessageReceipt.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
