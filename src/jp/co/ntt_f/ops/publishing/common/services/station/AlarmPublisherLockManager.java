package jp.co.ntt_f.ops.publishing.common.services.station;

import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 端末配信機能ロッククラスです。</p>
 * <p>[詳 細] 各機能から端末配信機能へのアクセスを制御します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/02/15 CWK2-0089SI3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大藪 有理
 * @author 2006/2/15 大藪 有理 CWK2-0089SI3 リソース改善
 */
public final class AlarmPublisherLockManager {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmPublisherLockManager.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(AlarmPublisherLockManager.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "端末配信機能ロック処理";

    /**
     * 実行中スレッドです。
     */
    private Thread activeThread;

    /**
     * 待機スレッド数です。
     */
    private int waitThread = 0;

    /**
     * <p>[概 要] 待機スレッド数をインクリメントします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void addWaitThread() {
        waitThread++;
    }

    /**
     * <p>[概 要] 待機スレッド数をデクリメントします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void discountWaitThread() {
        waitThread--;
    }

    /**
     * <p>[概 要] ロック可否を確認します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ロック可否
     */
    private boolean isLock() {
        // 実行中スレッドが存在しない場合
        if (activeThread == null) {
            activeThread = Thread.currentThread();
            return true;
        // 実行中スレッドが存在する場合
        } else {
            return false;
        }
    }

    /**
     * <p>[概 要] 端末配信機能ロックを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 無限ループは偽りの目覚め対応です。</p>
     * @throws InterruptedException 割り込み例外が発生した場合
     */
    public synchronized void acquire() throws InterruptedException {
        // 実行中スレッドが存在する場合
        if (!isLock()) {
            addWaitThread();
            for (;;) {
                try {
                    this.wait();
                    // ロックが開放された場合
                    if (isLock()) {
                        discountWaitThread();
                        return;
                    }
                // 割り込みが発生した場合
                } catch (InterruptedException e) {
                    discountWaitThread();
                    ErrorLogHelper logHelper = new ErrorLogHelper();
                    logHelper.setExecutorName(FUNCTION_NAME);
                    logHelper.setMessageId("LB04001");
                    logHelper.setException(e);
                    logHelper.writeLog();
                    throw e;
                }
            }
        }
    }

    /**
     * <p>[概 要] 端末配信機能ロックを開放します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public synchronized void release() {
        if (activeThread.equals(Thread.currentThread())) {
            activeThread = null;
            // 待機スレッドが存在する場合
            if (waitThread > 0) {
                //CWK2-0089SI3 修正開始
                //this.notify();
                this.notifyAll();
                //CWK2-0089SI3 修正終了
            }
        }
    }
}

/*
 * $Log: AlarmPublisherLockManager.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */