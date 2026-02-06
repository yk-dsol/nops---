package jp.co.ntt_f.ops.mediation.bizcomponent.base.msgrcpt;


import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 受信電文管理機能のスレッドプールを管理します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[履 歴] 2012/02/10 II-V1-5-2 新規</p>
 * <p>Copyright(c) 2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2012/02/10 林 範そく 初版
 */
public final class MessageReceiptThreadPoolManager {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MessageReceiptThreadPoolManager.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(
                                                MessageReceiptThreadPoolManager.class);

    /**
     * 電文実行スレッドキュー識別管理マップです。
     * <table border="1">
     *     <tr>
     *         <th>キー</th>
     *         <th>値</th>
     *     <tr>
     *         <td>センタ接続装置ID</td>
     *         <td>実行スレッドキュー識別</td>
     *     </tr>
     * </table>
     */
    private Map discernQueueMap = new HashMap();

    /**
     * キュー名とキューインスタンスをマッピングするためのマップです。
     * <table border="1">
     *     <tr>
     *         <th>キー</th>
     *         <th>値</th>
     *     <tr>
     *         <td>実行スレッドキュー識別</td>
     *         <td>実行スレッドキューインスタンス</td>
     *     </tr>
     * </table>
     */
    private Map threadMatchingMap = new HashMap();

    /**
     * <p>[概 要] スレッド・キューを生成します。</p>
     * <p>[詳 細] スレッド・キューを生成し、各スレッドは開始状態にします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param groupId グループID
     * @param threadCount スレッド数
     */
    public void makeQueue(String groupId, int threadCount) {

        for (int i = 0; i < threadCount; i++) {
            StringBuffer threadNameBuf = new StringBuffer();
            threadNameBuf.append("MessageReceipt-");
            threadNameBuf.append(groupId);
            threadNameBuf.append("-Thread-");
            threadNameBuf.append(i);

            MessageReceiptThreadQueue threadQueue = new MessageReceiptThreadQueue();
            threadQueue.startThread(threadNameBuf.toString());

            StringBuffer queueBuf = new StringBuffer();
            queueBuf.append("Queue");
            queueBuf.append(i);
            this.threadMatchingMap.put(queueBuf.toString(), threadQueue);
        }
    }

    /**
     * <p>[概 要] スレッドキューを特定し、電文を格納します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param queueId キューID
     * @param context コンテキスト
     */
    public void addToQueue(String queueId, BusinessComponentContext context) {

        MessageReceiptThreadQueue threadQueue =
                        (MessageReceiptThreadQueue) this.threadMatchingMap.get(queueId);
        threadQueue.addToQueue(context);
    }

    /**
     * <p>[概 要] 実行スレッドキュー識別を返します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>受信経歴のあるMUREからの電文受信時は、登録スレッドキュー識別を取得します。</li>
     * <li>受信経歴のないMUREからの電文受信時は、一番少ないセンタ接続装置が登録されている
     *     実行スレッドキュー識別を取得します。</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * @param souchiId センタ接続装置ID
     * @return 実行スレッドキュー識別
     */
    public String getQueueId(String souchiId) {

        String queueId;
        if (this.discernQueueMap.containsKey(souchiId)) {
            // 前回受信した経歴があるMUREからの電文の場合、
            // 登録されているキュー識別を取得します。
            queueId = (String) this.discernQueueMap.get(souchiId);
        } else {
            // 上記以外の場合の処理です。
            SortedMap sortMap = new TreeMap();
            Iterator iter = this.threadMatchingMap.keySet().iterator();
            while (iter.hasNext()) {
                String key = (String) iter.next();
                MessageReceiptThreadQueue msgRcptQueue =
                            (MessageReceiptThreadQueue) this.threadMatchingMap.get(key);
                sortMap.put(new Integer(msgRcptQueue.getEntryCenterDivIdCount()), key);
            }
            queueId = (String) sortMap.get(sortMap.firstKey());
            MessageReceiptThreadQueue msgRcptQueue =
                        (MessageReceiptThreadQueue) this.threadMatchingMap.get(queueId);
            msgRcptQueue.addCenterDivId();

            discernQueueMap.put(souchiId, queueId);
        }

        return queueId;
    }

    /**
     * <p>[概 要] キューに格納されている電文数を返します。</p>
     * <p>[詳 細] 管理下にある全てのキューに格納されている電文数を取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 格納している電文数
     */
    public int getQueueSize() {

        int groupQueueSize = 0;
        Iterator iter = this.threadMatchingMap.keySet().iterator();
        while (iter.hasNext()) {
            String key = (String) iter.next();
            MessageReceiptThreadQueue threadQueue =
                            (MessageReceiptThreadQueue) this.threadMatchingMap.get(key);
            groupQueueSize = groupQueueSize + threadQueue.getQueueSize();
        }

        return groupQueueSize;
    }

    /**
     * <p>[概 要] 管理下にあるスレッドを中断状態にします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void shutdownRequest() {

        Iterator iter = this.threadMatchingMap.keySet().iterator();
        while (iter.hasNext()) {
            String key = (String) iter.next();
            MessageReceiptThreadQueue threadQueue =
                            (MessageReceiptThreadQueue) this.threadMatchingMap.get(key);
            threadQueue.shutdownRequest();
        }
    }

    /**
     * <p>[概 要] スレッドの終了状態を返します。</p>
     * <p>[詳 細] 管理下にあるスレッドの終了状態を取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return スレッド終了状態
     *         true:すべてのスレッドが終了状態 false:終了未済のスレッドがある状態
     */
    public boolean isStopping() {

        Iterator iter = this.threadMatchingMap.keySet().iterator();
        while (iter.hasNext()) {
            String key = (String) iter.next();
            MessageReceiptThreadQueue threadQueue =
                            (MessageReceiptThreadQueue) this.threadMatchingMap.get(key);
            if (!threadQueue.isStopping()) {
                return false;
            }
        }

        return true;
    }
}

/*
 * $Log: MessageReceiptThreadPoolManager.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
