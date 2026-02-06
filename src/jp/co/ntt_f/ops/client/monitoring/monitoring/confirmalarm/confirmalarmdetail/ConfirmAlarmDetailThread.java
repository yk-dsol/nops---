package jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmdetail;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 初期ロード時に画面を閉じる為のスレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/03/20 CWK2-0021 SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 * @author 2006/03/20 原口 雅則 CWK2-0021 SP バグ修正
 */
//CWK2-0021 SP 修正行
//final class ConfirmAlarmDetailThread extends Thread {
final class ConfirmAlarmDetailThread implements Runnable {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ConfirmAlarmDetailThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
        .getMessageHandlingHelper(ConfirmAlarmDetailThread.class);

    /**
     * 親スレッドです。
     */
    private final Thread parentThread;

    /**
     * 画面です。
     */
    private final AbstractFrame parentFrame;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newThread 親スレッド
     * @param newFrame 起動元画面
     */
    public ConfirmAlarmDetailThread(Thread newThread, AbstractFrame newFrame) {
        this.parentThread = newThread;
        this.parentFrame = newFrame;
    }

    /**
     * <p>[概 要] スレッド処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public final void run() {

        if (MHH.isDebug()) {
            MHH.debug("ConfirmAlarmDetailEventThread::action start");
        }

        try {
            // 親スレッドの終了まで待つ
            parentThread.join();
        } catch (InterruptedException e) {
            // 特に何もしない
        }

        // 画面終了処理
        ((ConfirmAlarmDetailCL) parentFrame).checkWindowClose();

        if (MHH.isDebug()) {
            MHH.debug("ConfirmAlarmDetailEventThread::action end");
        }
    }
}

/*
 * $Log: ConfirmAlarmDetailThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
