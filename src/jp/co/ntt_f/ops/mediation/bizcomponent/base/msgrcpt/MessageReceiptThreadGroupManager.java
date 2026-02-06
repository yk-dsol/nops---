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
 * <p>[概 要] 受信電文管理機能のスレッドグループを管理します。</p>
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
public final class MessageReceiptThreadGroupManager {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MessageReceiptThreadGroupManager.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(
                                                MessageReceiptThreadGroupManager.class);

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static MessageReceiptThreadGroupManager instance =
                                                new MessageReceiptThreadGroupManager();

    /**
     * キュー電文最大数です。
     */
    private int maxMessageNum = 0;

    /**
     * スレッドグループ名とスレッドプールマネジャーインスタンスを格納するマップです。
     * <table border="1">
     *     <tr>
     *         <th>キー</th>
     *         <th>値</th>
     *     <tr>
     *         <td>グループID</td>
     *         <td>スレッドプール管理インスタンス</td>
     *     </tr>
     * </table>
     */
    private Map groupThreadPoolMap = new HashMap();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private MessageReceiptThreadGroupManager() {
    }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    public static MessageReceiptThreadGroupManager getInstance() {

        return instance;
    }

    /**
     * <p>[概 要] スレッドプールを生成します。</p>
     * <p>[詳 細] 指定したスレッドの数を持つスレッドプールを生成します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param groupId グループID
     * @param threadCount グループに属するスレッドの数
     */
    public void createThreadGroup(String groupId, int threadCount) {

        MessageReceiptThreadPoolManager threadPoolMng =
                                                new MessageReceiptThreadPoolManager();
        threadPoolMng.makeQueue(groupId, threadCount);
        this.groupThreadPoolMap.put(groupId, threadPoolMng);
    }

    /**
     * <p>[概 要] 実行スレッドキュー識別を返します。</p>
     * <p>[詳 細] グループID、センタ接続装置IDで実行スレッドキュー識別を取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param groupId グループID
     * @param souchiId センタ接続装置ID
     * @return 実行スレッドキュー
     */
    public String getQueueId(String groupId, String souchiId) {

        MessageReceiptThreadPoolManager threadPoolMng = this.getThreadGroup(groupId);

        return threadPoolMng.getQueueId(souchiId);
    }

    /**
     * <p>[概 要] キューグループ毎に滞留している電文数を格納したマップを返します。</p>
     * <p>[詳 細] キューグループ単位にキューに滞留している電文数を取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return キューグループ毎に滞留している電文数を格納したマップ
     */
    public Map getGroupMessageCount() {

        SortedMap sortedGroupMap = new TreeMap();
        Iterator iter = this.groupThreadPoolMap.keySet().iterator();
        while (iter.hasNext()) {
            String key = (String) iter.next();
            MessageReceiptThreadPoolManager threadPoolMng =
                (MessageReceiptThreadPoolManager) this.groupThreadPoolMap.get(key);
            sortedGroupMap.put(key, new Integer(threadPoolMng.getQueueSize()));
        }

        return sortedGroupMap;
    }

    /**
     * <p>[概 要] キュー電文最大数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param maxNum キュー電文最大数
     */
    public void setMaxMessageNum(int maxNum) {

        this.maxMessageNum = maxNum;
    }

    /**
     * <p>[概 要] スレッドプールを特定し、電文を格納します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param groupId グループID
     * @param queueId キューID
     * @param context コンテキスト
     * @return true:格納成功 false:格納失敗
     */
    public boolean addToQueue(
            String groupId,
            String queueId,
            BusinessComponentContext context
    ) {

        // 格納可否を判定します。
        if (this.isOvered()) {
            // 格納不可の場合です。
            return false;
        }

        MessageReceiptThreadPoolManager threadPoolMng = this.getThreadGroup(groupId);
        threadPoolMng.addToQueue(queueId, context);

        return true;
    }

    /**
     * <p>[概 要] 管理下にあるスレッドプールのスレッドを中断状態にします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void shutdownRequest() {

        Iterator iter = this.groupThreadPoolMap.keySet().iterator();
        while (iter.hasNext()) {
            String key = (String) iter.next();
            MessageReceiptThreadPoolManager threadPoolMng =
                (MessageReceiptThreadPoolManager) this.groupThreadPoolMap.get(key);
            threadPoolMng.shutdownRequest();
        }
    }

    /**
     * <p>[概 要] スレッドの終了状態を返します。</p>
     * <p>[詳 細] 管理下にあるスレッドプールのスレッドの終了状態を取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return スレッド終了状態
     *         true:すべてのスレッドが終了状態 false:終了未済のスレッドがある状態
     */
    public boolean isStopping() {

        Iterator iter = this.groupThreadPoolMap.keySet().iterator();
        while (iter.hasNext()) {
            String key = (String) iter.next();
            MessageReceiptThreadPoolManager threadPoolMng =
                (MessageReceiptThreadPoolManager) this.groupThreadPoolMap.get(key);
            if (!threadPoolMng.isStopping()) {
                return false;
            }
        }

        return true;
    }

    /**
     * <p>[概 要] スレッドプールインスタンスを返します。</p>
     * <p>[詳 細] グループIDを持つスレッドプールインスタンスを取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param groupId グループID
     * @return スレッドプールインスタンス
     */
    private MessageReceiptThreadPoolManager getThreadGroup(String groupId) {

        return (MessageReceiptThreadPoolManager) this.groupThreadPoolMap.get(groupId);
    }

    /**
     * <p>[概 要] 格納可否を判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 格納可否 true:格納不可 false:格納可能
     */
    private boolean isOvered() {

        int currentMessageCount = 0;
        Iterator iter = this.groupThreadPoolMap.keySet().iterator();
        while (iter.hasNext()) {
            String key = (String) iter.next();
            MessageReceiptThreadPoolManager threadPoolMng =
                (MessageReceiptThreadPoolManager) this.groupThreadPoolMap.get(key);
            currentMessageCount = currentMessageCount + threadPoolMng.getQueueSize();
        }

        // 格納可否を判定します。
        if (currentMessageCount >= maxMessageNum) {
            // 格納不可の場合です。
            return true;
        }

        return false;
    }
}

/*
 * $Log: MessageReceiptThreadGroupManager.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
