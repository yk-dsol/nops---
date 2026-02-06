package jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.regintmeasdisp;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 閉じるボタン押下処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JClass 6.3</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public class CloseButtonPushEventThread extends Thread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CloseButtonPushEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(CloseButtonPushEventThread.class);

    /**
     * 定間隔計測表示画面です。
     */
    private RegIntMeasDispCL regIntMeasDispCL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFrameCL 定間隔計測表示画面
     */
    public CloseButtonPushEventThread(RegIntMeasDispCL newFrameCL) {

        regIntMeasDispCL = newFrameCL;
    }

    /**
     * <p>[概 要] 定間隔計測終了処理（Ｓ）を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void run() {

        UserInputMemory userInputMemory = regIntMeasDispCL.getUserInputMemory();
        if (userInputMemory != null && regIntMeasDispCL.isTimerAlived()) {

            // タイマーをキャンセル
            regIntMeasDispCL.cancelTimer();
        }
        regIntMeasDispCL.dispose();
        // 既に画面は閉じられているのでエラーであろうが何も行わない（行えない）
    }
}

/*
 * $Log: CloseButtonPushEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */