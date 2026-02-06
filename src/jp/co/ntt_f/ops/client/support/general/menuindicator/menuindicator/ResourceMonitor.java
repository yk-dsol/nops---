package jp.co.ntt_f.ops.client.support.general.menuindicator.menuindicator;

import java.util.Timer;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] リソースを監視します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] パッケージ外からの使用を禁止します。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/10 CWK2-0002SP 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/04/10 西村 正英 初版
 */
final class ResourceMonitor {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ResourceMonitor.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログ出力用の Logger です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(ResourceMonitor.class);

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static final ResourceMonitor instance = new ResourceMonitor();

    /**
     * タスクが実行される前のミリ秒単位の遅延時間が「0」ミリ秒であることを示します。
     */
    private static final int DELAY_TIME = 0;

    /**
     * リソースを監視するタイマーです。
     */
    private Timer timer = new Timer();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private ResourceMonitor() {
    }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] このクラスのインスタンスは、このメソッドでのみ取得可能です。</p>
     * <p>[備 考] パッケージ外からの使用を禁止します。</p>
     * @return このクラスのインスタンス
     */
    static ResourceMonitor getInstance() {

        return instance;
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] パッケージ外からの使用を禁止します。</p>
     * @param periodTime ミリ秒単位のリソース監視間隔
     */
    final void initialize(long periodTime) {

        if (MHH.isDebug()) {

            MHH.debug("リソースを監視するタイマーを開始します。");
        }

        ResourceMonitorTimerTask timerTask = new ResourceMonitorTimerTask();
        this.timer.schedule(timerTask, DELAY_TIME, periodTime);
    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] パッケージ外からの使用を禁止します。</p>
     */
    final void terminate() {

        if (MHH.isDebug()) {

            MHH.debug("リソースを監視するタイマーを停止します。");
        }

        this.timer.cancel();
        this.timer = null;
    }
}

/*
 * $Log: ResourceMonitor.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */