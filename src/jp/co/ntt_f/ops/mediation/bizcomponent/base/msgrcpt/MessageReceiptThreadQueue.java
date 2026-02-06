package jp.co.ntt_f.ops.mediation.bizcomponent.base.msgrcpt;

import java.util.concurrent.LinkedBlockingQueue;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.eis.AbstractMureMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// III-V1-5-8 追加開始
import jp.co.ntt_f.ops.snmp.base.InfoRequestBO;
import jp.co.ntt_f.ops.snmp.bizcomponent.mline.monitoring.msgctrl.snmpinfocollect.SNMPInfoCollectMessage;
// III-V1-5-8 追加終了
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 受信電文管理機能の業務処理を実行します。</p>
 * <p>[詳 細] (以下を参照)</p>
 * <ol type="1">
 * <li>スレッド専用のキューを保持します。</li>
 * <li>スレッド状態を管理します。</li>
 * </ol>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[履 歴] 2012/02/10 II-V1-5-2 新規<br>
 *            2017/07/10 III-V1-5-8 変更。</p>
 * <p>Copyright(c) 2012,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.6 $</p>
 * @author 2012/02/10 林 範そく 初版
 * @author 2017/07/10 陳 ろ III-V1-5-8 変更
 */
public class MessageReceiptThreadQueue {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MessageReceiptThreadQueue.java,v 1.6 2017/07/19 10:13:21 chin Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(MessageReceiptThreadQueue.class);

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "A1863";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "電文業務呼出し処理";

    /**
     * 電文格納のキューです。
     */
    private LinkedBlockingQueue queue = new LinkedBlockingQueue();

    /**
     * 登録されているセンタ接続装置IDの数です。
     */
    private int entryCenterDivIdCount = 0;

    /**
     * スレッド中断状態フラグです。
     */
    private boolean shutdownRequested = false;

    /**
     * スレッド終了状態フラグです。
     */
    private boolean isStopping = false;

    /**
     * 電文業務呼出しを行うスレッドです。
     */
    private Thread workThread;

    /**
     * <p>[概 要] 受信電文管理機能の業務処理を実行します。</p>
     * <p>[詳 細] キューから電文を取得し、実行すべき業務処理を実行します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     *            使用するためには外部での同期が必要になります。</p>
     * <p>[履 歴] 2012/02/10 II-V1-5-2 新規</p>
     * <p>Copyright(c) 2012,2017 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.6 $</p>
     * @author 2012/02/10 林 範そく 初版
     */
    private class WorkThread implements Runnable {

        /**
         * <p>[概 要] 業務処理を実行します。</p>
         * <p>[詳 細] クラス説明を参照して下さい。</p>
         * <p>[備 考] 特にありません。</p>
         */
        public void run() {

            BusinessComponentContext context = null;

            while (true) {

                context = (BusinessComponentContext) queue.poll();
                // 自サーバの終了処理実行済みの判定をします。
                if (shutdownRequested) {
                    // 終了処理実行済みの場合の処理です。
                    if (context == null) {
                        // キューに格納されている電文が存在しない場合、
                        // スレッドを終了します。
                        isStopping = true;

                        if (MHH.isDebug()) {
                            MHH.debug(FUNCTION_NAME + " "
                                    + Thread.currentThread().getName() + " 終了");
                        }
                        break;
                    }
                } else {
                    // 終了処理実行未済の場合の処理です。
                    if (context == null) {
                        // キューに格納されている電文が存在しない場合、
                        // 電文が入るまで待ち合わせます。
                        try {
                            context = (BusinessComponentContext) queue.take();
                        } catch (InterruptedException e) {
                            // 自サーバの終了処理が実行された場合
                            continue;
                        }
                    }
                }

                AbstractMureMessage recvMsg =
                    (AbstractMureMessage) context.get(IEisMessage.RECEIVED_MESSAGE_KEY);
                String messageId = recvMsg.getMessageId();

                MessageReceiptManagerCache msgRcptManager =
                                                MessageReceiptManagerCache.getInstance();
                // ビジネストランザクションクラスを取得します。
                Class btClazz = msgRcptManager.getBusinessTransaction(messageId);

                if (MHH.isDebug()) {
                    MHH.debug(FUNCTION_NAME + " " + Thread.currentThread().getName()
                            + " 電文ID : " + messageId + " BT = " + btClazz);
                }

                if (btClazz != null) {
                    // 業務処理が取得できた場合の処理です。
                    IBusinessComponent bc = null;
                    try {
                        bc = (IBusinessComponent) btClazz.newInstance();
                    } catch (InstantiationException insEx) {
                        // 何もする必要ありません。
                    } catch (IllegalAccessException iaEx) {
                        // 何もする必要ありません。
                    }

                    bc.setBusinessComponentContext(context);
                    try {
                        // 取得した業務処理を実行します。
                        bc.action();
                    } catch (BusinessComponentException e) {
                        // 何もする必要ありません。
                    } catch (EscapeBusinessComponentException e) {
                        // 何もする必要ありません。
                    } catch (RuntimeException e) {
                        // RuntimeExceptionにより当該スレッドが
                        // 破棄されることを防止するためのキャッチ句です。
                        if (MHH.isDebug()) {
                            MHH.debug(FUNCTION_NAME + " 例外発生 : " + e);
                        }
                    }

                } else {
                    // 業務処理が取得できなかった場合は情報ログを出力します。
                    InformationLogHelper logHelper = new InformationLogHelper();
                    logHelper.setExecutorName(FUNCTION_NAME);
                    logHelper.setUserId(recvMsg.getUserId());
                    logHelper.setMessageId("LA02041");
                    logHelper.setMessageValues(new Object[]{messageId});
                    logHelper.writeLog();
                }
            }
        }
    }

    /**
     * <p>[概 要] SNMP受信電文管理機能の業務処理を実行します。</p>
     * <p>[詳 細] キューから電文を取得し、実行すべき業務処理を実行します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     *            使用するためには外部での同期が必要になります。</p>
     * <p>[履 歴] 2017/07/10 III-V1-5-8 新規。</p>
     * <p>Copyright(c) 2017 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.6 $</p>
     * @author 2017/07/10 陳 ろ 初版
     */
    private class SnmpWorkThread implements Runnable {

        /**
         * <p>[概 要] 業務処理を実行します。</p>
         * <p>[詳 細] クラス説明を参照して下さい。</p>
         * <p>[備 考] 特にありません。</p>
         */
        public void run() {

            BusinessComponentContext context = null;

            while (true) {

                context = (BusinessComponentContext) queue.poll();
                // 自サーバの終了処理実行済みの判定をします。
                if (shutdownRequested) {
                    // 終了処理実行済みの場合、スレッドを終了します。
                    if (MHH.isDebug()) {
                        MHH.debug(FUNCTION_NAME + " "
                                + Thread.currentThread().getName() + " 終了");
                    }
                    break;
                } else {
                    // 終了処理実行未済の場合の処理です。
                    if (context == null) {
                        // キューに格納されている電文が存在しない場合、
                        // 電文が入るまで待ち合わせます。
                        try {
                            context = (BusinessComponentContext) queue.take();
                        } catch (InterruptedException e) {
                            // 自サーバの終了処理が実行された場合
                            continue;
                        }
                    }
                }

                // ＳＮＭＰ装置接続要求電文の電文ＩＤを取得する。
                InfoRequestBO rq = (InfoRequestBO) context
                        .get(SNMPInfoCollectMessage.REQUEST_MESSAGE_KEY);
                String messageId = rq.getMessageId();

                MessageReceiptManagerCache msgRcptManager =
                                                MessageReceiptManagerCache.getInstance();
                // ビジネストランザクションクラスを取得します。
                Class btClazz = msgRcptManager.getBusinessTransaction(messageId);

                if (MHH.isDebug()) {
                    MHH.debug(FUNCTION_NAME + " " + Thread.currentThread().getName()
                            + " SNMP電文ID : " + messageId + " BT = " + btClazz);
                }

                if (btClazz != null) {
                    // 業務処理が取得できた場合の処理です。
                    IBusinessComponent bc = null;
                    try {
                        bc = (IBusinessComponent) btClazz.newInstance();
                    } catch (InstantiationException insEx) {
                        // 何もする必要ありません。
                    } catch (IllegalAccessException iaEx) {
                        // 何もする必要ありません。
                    }

                    bc.setBusinessComponentContext(context);
                    try {
                        // 取得した業務処理を実行します。
                        bc.action();
                    } catch (BusinessComponentException e) {
                        // 何もする必要ありません。
                    } catch (EscapeBusinessComponentException e) {
                        // 何もする必要ありません。
                    } catch (RuntimeException e) {
                        // RuntimeExceptionにより当該スレッドが
                        // 破棄されることを防止するためのキャッチ句です。
                        if (MHH.isDebug()) {
                            MHH.debug(FUNCTION_NAME + " 例外発生 : " + e);
                        }
                    }

                } else {
                    // 業務処理が取得できなかった場合は情報ログを出力します。
                    InformationLogHelper logHelper = new InformationLogHelper();
                    logHelper.setExecutorName(FUNCTION_NAME);
                    logHelper.setUserId(rq.getUserId());
                    logHelper.setMessageId("LA02041");
                    logHelper.setMessageValues(new Object[]{messageId});
                    logHelper.writeLog();
                }
            }
        }
    }

    /**
     * <p>[概 要] スレッドを生成し、開始状態にします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/07/10 III-V1-5-8 変更。</p>
     * @param threadName スレッド名
     */
    public void startThread(String threadName) {

        // III-V1-5-8 変更開始
        //this.isStopping = false;
        //workThread = new Thread(new WorkThread());
        //workThread.setName(threadName);
        //workThread.start();
        String groupId = threadName.substring(15, 21);
        if (groupId.equals("Group2")) {
            // Group2の場合、サーバ終了時、終了処理実行済みかどうかに関わらず、スレッドを終了する。
            this.isStopping = true;
            workThread = new Thread(new SnmpWorkThread());
            workThread.setName(threadName);
            workThread.start();
        } else {
            this.isStopping = false;
            workThread = new Thread(new WorkThread());
            workThread.setName(threadName);
            workThread.start();
        }
        // III-V1-5-8 変更終了

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " " + threadName + " 開始");
        }
    }

    /**
     * <p>[概 要] スレッドを中断状態にします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void shutdownRequest() {

        this.shutdownRequested = true;
        workThread.interrupt();

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " "
                    + Thread.currentThread().getName() + " 中断通知");
        }
    }

    /**
     * <p>[概 要] キューに電文を格納します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public void addToQueue(BusinessComponentContext context) {

        this.queue.add(context);

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " "
                    + Thread.currentThread().getName() + " 電文格納");
        }
    }

    /**
     * <p>[概 要] センタ接続装置IDの数を増加します。</p>
     * <p>[詳 細] キューに登録しているセンタ接続装置IDの数を増加します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void addCenterDivId() {

        this.entryCenterDivIdCount++;
    }

    /**
     * <p>[概 要] キューに格納している電文数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 格納している電文数
     */
    public int getQueueSize() {

        return this.queue.size();
    }

    /**
     * <p>[概 要] センタ接続装置IDの数を返します。</p>
     * <p>[詳 細] 登録されているセンタ接続装置IDの数を取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 登録されているセンタ接続装置IDの数
     */
    public int getEntryCenterDivIdCount() {

        return this.entryCenterDivIdCount;
    }

    /**
     * <p>[概 要] スレッドの終了状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return スレッド終了フラグ true:終了状態 false:起動状態
     */
    public boolean isStopping() {

        return this.isStopping;
    }
}

/*
 * $Log: MessageReceiptThreadQueue.java,v $
 * Revision 1.6  2017/07/19 10:13:21  chin
 * III-V1-5-8 変更 CDレビュー反映（デバッグ出力内容の修正）
 *
 */
