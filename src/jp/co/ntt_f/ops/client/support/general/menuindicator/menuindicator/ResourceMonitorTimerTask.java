package jp.co.ntt_f.ops.client.support.general.menuindicator.menuindicator;

import java.util.TimerTask;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] Timer によって繰り返し実行するようスケジュールされるタスクです。 </p>
 * <p>[詳 細] メモリ使用率を算出し、メモリ状況通知処理に譲渡します。</p>
 * <p>[備 考] パッケージ外からの使用を禁止します。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/10 CWK2-0002SP 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/04/10 西村 正英 初版
 */
final class ResourceMonitorTimerTask extends TimerTask {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ResourceMonitorTimerTask.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログ出力用の Logger です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(ResourceMonitorTimerTask.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] パッケージ外からのインスタンス生成を禁止します。</p>
     */
    ResourceMonitorTimerTask() {
    }

    /**
     * <p>[概 要] このタイマータスクによって実行されるアクションです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void run() {

        // Java 仮想マシンのメモリ使用率
        int rate;

        // Runtime オブジェクトを取得
        Runtime runtime = Runtime.getRuntime();
        // Java 仮想マシンのメモリの総容量を取得
        float total = runtime.totalMemory();
        // Java 仮想マシン内の空きメモリの量を取得
        float free = runtime.freeMemory();
        // Java 仮想マシンのメモリ使用率を取得
        rate = 100 - Math.round((free / total) * 100);

        if (MHH.isDebug()) {

            MHH.debug("現在の Java 仮想マシンのメモリ使用率は【 " + rate + "% 】です。");
        }

        // 取得したメモリ使用率を、メニュー・インジケーターのメモリ状況通知処理に譲渡
        MenuIndicatorCL.getInstance().memorySituationNotified(rate);
    }
}

/*
 * $Log: ResourceMonitorTimerTask.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */