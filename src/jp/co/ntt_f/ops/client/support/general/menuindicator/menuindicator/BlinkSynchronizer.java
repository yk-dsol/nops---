package jp.co.ntt_f.ops.client.support.general.menuindicator.menuindicator;

import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 点滅可能オブジェクトの点滅処理を実行するためのクラスです。</p>
 * <p>[詳 細] 点滅可能オブジェクトの点滅処理を行ないます。非同期的に発生する点滅可能オブジェクトの状態変化に対応し、各点滅可能オブジェクトの点滅動作を同期化します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩
 */
public class BlinkSynchronizer extends TimerTask {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BlinkSynchronizer.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";


    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(BlinkSynchronizer.class);

    /**
     * タイマーイベントの点滅間隔です。
     */
    private long blinkInterval = NullValueConstants.LONG_NULL;

    /**
     * タイマーイベントの点滅遅延値です。
     */
    private long blinkDelay = NullValueConstants.LONG_NULL;

    /**
     * このタスクの実行を管理するタイマーです。
     */
    private Timer thisTimer = null;

    /**
     * このタスクが現在実行中であるかを表します。
     */
    private boolean isAlive = false;

    /**
     * 点滅状態区分です。
     */
    private int state = IBlinkObject.STATE_LIGHTUP;

    /**
     * 登録されている点滅可能オブジェクトを保持するリストです。
     */
    private List targetList = new ArrayList();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param delay タイマータスク実行遅延時間
     * @param interval タイマータスク実行間隔
     */
    public BlinkSynchronizer(long delay, long interval) {
        blinkDelay = delay;
        blinkInterval = interval;
    }

    /**
     * <p>[概 要] 同期化対象点滅可能オブジェクトを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param blinkObject 同期化対象点滅可能オブジェクト
     */
    public void addBlinkObject(IBlinkObject blinkObject) {
        targetList.add(blinkObject);
    }

    /**
     * <p>[概 要] 点滅可能オブジェクトの点滅を開始します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void startBlinking() {
        if (!isAlive) {
            isAlive = true;
            getThisTimer().schedule(this, blinkDelay, blinkInterval);
            if (MHH.isDebug()) {
                MHH.debug("点滅処理開始");
            }
        }
    }

    /**
     * <p>[概 要] 点滅可能オブジェクトの点滅を終了します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return タイマータスクのキャンセル実行フラグ
     */
    public boolean stopBlinking() {
        if (MHH.isDebug()) {
            MHH.debug("点滅処理終了");
        }
        isAlive = false;
        return cancel();
    }

    /**
     * <p>[概 要] 点滅可能な全ての点滅可能オブジェクトの状態を変更します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void run() {

        if (isAlive) {
            for (int i = 0; i < targetList.size(); i++) {
                // 点滅可能オブジェクトの点灯状態を変更
                ((IBlinkObject)targetList.get(i)).blink(state);
            }
            // 点灯中フラグを変更反転
            state = state == IBlinkObject.STATE_LIGHTUP
                            ? IBlinkObject.STATE_BLACKOUT
                            : IBlinkObject.STATE_LIGHTUP;
        }
    }

    /**
     * <p>[概 要] このタスクを管理するタイマーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return タイマー
     */
    private Timer getThisTimer() {
        if (thisTimer == null) {
            thisTimer = new Timer();
        }
        return thisTimer;
    }
}

/*
 * $Log: BlinkSynchronizer.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
