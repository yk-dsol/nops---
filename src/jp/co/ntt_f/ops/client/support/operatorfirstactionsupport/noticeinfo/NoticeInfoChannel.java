package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.noticeinfo;

/**
 * <p>[概 要] アラーム通知画面表示チャネルクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[履 歴] 2008/01/15 v3_2-35 新規
 *            2008/04/08  CW32-0441SI 修正。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/15 方 頴慧 初版
 * @author 2008/04/08 方 頴慧  CW32-0441SI 修正
 */
public class NoticeInfoChannel {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NoticeInfoChannel.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 最大リクエスト数です。
     */
    private static final int MAX_REQUEST = 100;

    /**
     * リクエストです。
     */
    private final NoticeInfoRequest[] requestQueue;

    /**
     * 次にputRequestする場所です。
     */
    private int tail;

    /**
     * 次にtakeRequestする場所です。
     */
    private int head;

    /**
     *  Requestの数です。
     */
    private int count;

    /**
     *  ワーカースレッドです。
     */
    private final NoticeInfoWorkerThread[] threadPool;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param threads  ワーカースレッド
     */
    public NoticeInfoChannel(int threads) {

        this.requestQueue = new NoticeInfoRequest[MAX_REQUEST];
        this.head = 0;
        this.tail = 0;
        this.count = 0;
        threadPool = new NoticeInfoWorkerThread[threads];
        for (int i = 0; i < threadPool.length; i++) {
            threadPool[i] = new NoticeInfoWorkerThread(this);
        }

    }

    /**
     * <p>[概 要] 実行開始です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void startWorkers() {
        for (int i = 0; i < threadPool.length; i++) {
            threadPool[i].start();
        }
    }

    /**
     * <p>[概 要] リクエストを設定です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param request  リクエスト
     */
    public synchronized void putRequest(NoticeInfoRequest request) {

        try {
            while (count >= requestQueue.length) {
                wait();
            }
        } catch (InterruptedException e) {
        }
        requestQueue[tail] = request;
        tail = (tail + 1) % requestQueue.length;
        count++;
        notifyAll();
    }

    /**
     * <p>[概 要] リクエストを取得です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return request リクエスト
     */
    public synchronized NoticeInfoRequest takeRequest() {

        try {
            while (count <= 0) {
                wait();
            }
        } catch (InterruptedException e) {
        }
        // CW32-0441SI 修正開始
        //NoticeInfoRequest request = requestQueue[head];
        //head = (head + 1) % requestQueue.length;
        //count--;
        // 画面呼び先フラグ
        int flag = NoticeInfoRequest.CONFIRM_DISP;
        NoticeInfoRequest request = null;

        int tempCounter = count;

        for (int i = 0; i < tempCounter; i++) {
            request = requestQueue[head];
            head = (head + 1) % requestQueue.length;
            if (request.getFlag() == NoticeInfoRequest.RECIVE_DISP) {
                flag = NoticeInfoRequest.RECIVE_DISP;
            }
            count--;
        }
        // CW32-0441SI 修正終了
        notifyAll();
        request.setFlag(flag);
        return request;
    }

}
/*
 * $Log: NoticeInfoChannel.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
