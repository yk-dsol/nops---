package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.noticeinfo;

/**
 * <p>[概 要] アラーム通知画面表示ワーカースレッドクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[履 歴] 2008/01/15 v3_2-35 新規
 *            2008/04/10 CW32-0441SI 修正</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/15 方 頴慧 初版
 * @author 2008/04/10 米谷 幸城 CW32-0441SI 修正
 */
public class NoticeInfoWorkerThread extends Thread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NoticeInfoWorkerThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * アラーム通知画面表示チャネルです。
     */
    private final NoticeInfoChannel channel;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param channel 画面表示チャネル
     */
    public NoticeInfoWorkerThread(NoticeInfoChannel channel) {
        // CW32-0441SI 修正開始
        // super();
        // this.channel = channel;
        super("NoticeInfoWorkerThread");
        this.channel = channel;
        super.setDaemon(true);
        super.setPriority(Thread.NORM_PRIORITY - 1);
        // CW32-0441SI 修正終了
    }

    /**
     * <p>[概 要] 画面表示リクエスト実行です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void run() {
        while (true) {
            NoticeInfoRequest request = channel.takeRequest();
            request.execute();
        }
    }

}
/*
 * $Log: NoticeInfoWorkerThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */