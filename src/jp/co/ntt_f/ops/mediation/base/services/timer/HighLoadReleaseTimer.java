package jp.co.ntt_f.ops.mediation.base.services.timer;

import java.util.Map;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.parts.string.ComwarePrimitiveCheckException;
import jp.co.nttcom.parts.string.PrimitiveChecker;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.mediation.base.services.eis.mure.MureUtil;

/**
 * <p>[概 要] 高負荷状態解除タイマです。</p>
 * <p>[詳 細] 高負荷状態解除タイマタスクのみをスケジュールするタイマです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class HighLoadReleaseTimer extends AbstractMureTimer {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: HighLoadReleaseTimer.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * このタイマの実行機能名です。
     */
    private static final String FUNCTION_NAME = "高負荷状態解除タイマ管理機能";

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static final HighLoadReleaseTimer instance = new HighLoadReleaseTimer();

    /**
     * 高負荷しきい値（秒）をコレクションから取得するためのキーです。
     */
    private static final String TIME_THRESHOLD = "HighLoadMonitor.TimeThreshold";

    /**
     * 高負荷しきい値（電文数）をコレクションから取得するためのキーです。
     */
    private static final String MESSAGE_THRESHOLD = "HighLoadMonitor.MessageThreshold";

    /**
     * 高負荷状態解除タイマ設定値をコレクションから取得するためのキーです。
     */
    private static final String RELEASE_TIMER_DELAY = "HighLoadMonitor.ReleaseTimerDelay";

    /**
     * 高負荷しきい値（秒）の最小値です。
     */
    private static final int MIN_TIME_THRESHOLD = 1;

    /**
     * 高負荷しきい値（秒）の最大値です。
     */
    private static final int MAX_TIME_THRESHOLD = Integer.MAX_VALUE;

    /**
     * 高負荷しきい値（電文数）の最小値です。
     */
    private static final int MIN_MESSAGE_THRESHOLD = 1;

    /**
     * 高負荷しきい値（電文数）の最大値です。
     */
    private static final int MAX_MESSAGE_THRESHOLD = Integer.MAX_VALUE;

    /**
     * 高負荷状態解除タイマ設定値の最小値です。
     */
    private static final int MIN_RELEASE_TIMER_DELAY = 1;

    /**
     * 高負荷状態解除タイマ設定値の最大値です。
     */
    private static final int MAX_RELEASE_TIMER_DELAY = Integer.MAX_VALUE;

    /**
     * 1 電文あたりの負荷量の最大値です。
     */
    private static final long MAX_LOAD_AMOUNT = 500L;

    /**
     * デバッグログ出力用の Logger です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(HighLoadReleaseTimer.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private HighLoadReleaseTimer() {
    }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * @return このクラスのインスタンス
     */
    public static HighLoadReleaseTimer getInstance() {
        return instance;
    }

    /**
     * <p>[概 要] 高負荷状態解除タイマタスクをスケジュールします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ipAddress MURE/IMRE の IP アドレス
     * @param delay タスクが実行される前のミリ秒単位の遅延
     * @return スケジュールしたヘルスチェック応答タイマタスク
     */
    public HighLoadReleaseTimerTask schedule(String ipAddress, long delay) {

        // 高負荷状態解除タイマタスクを生成する
        HighLoadReleaseTimerTask newTask
            = new HighLoadReleaseTimerTask(FUNCTION_NAME, ipAddress);

        // 高負荷状態解除タイマタスクをスケジュールする
        scheduleTask(newTask, delay);

        if (MHH.isDebug()) {
            MHH.debug(MureUtil.editTraceLog(
                MureUtil.RLS001, new Object[] {ipAddress, newTask}));
        }

        return newTask;

    }

    /**
     * <p>[概 要] このクラス固有の設定値の妥当性を検証します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>高負荷しきい値（秒）</li>
     * <ul>
     * <li>数値であること</li>
     * <li>値が 1 ～ 2^31 - 1 であること</li>
     * </ul>
     * <li>高負荷しきい値（電文数）</li>
     * <ul>
     * <li>数値であること</li>
     * <li>値が 1 ～ 2^31 - 1 であること</li>
     * </ul>
     * <li>高負荷状態解除タイマ設定値</li>
     * <ul>
     * <li>数値であること</li>
     * <li>値が 1 ～ 2^31 - 1 であること</li>
     * </ul>
     * <li>高負荷しきい値（秒）× 1,000 ÷高負荷しきい値（電文数）が最大値以下であること</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * @param configMap 設定値を格納したマップ
     * @throws ComwarePrimitiveCheckException 不正な設定値を検出した場合
     */
    protected void validateParticularParameters(Map configMap)
        throws ComwarePrimitiveCheckException
    {

        String textTimeThreshold = (String)configMap.get(TIME_THRESHOLD);
        String textMessageThreshold = (String)configMap.get(MESSAGE_THRESHOLD);
        String textReleaseTimerDelay = (String)configMap.get(RELEASE_TIMER_DELAY);

        // 高負荷しきい値（秒）を検証する
        PrimitiveChecker.checkInteger(
            textTimeThreshold, MIN_TIME_THRESHOLD, MAX_TIME_THRESHOLD);

        // 高負荷しきい値（電文数）を検証する
        PrimitiveChecker.checkInteger(
            textMessageThreshold, MIN_MESSAGE_THRESHOLD, MAX_MESSAGE_THRESHOLD);

        // 高負荷状態解除タイマ設定値を検証する
        PrimitiveChecker.checkInteger(
            textReleaseTimerDelay, MIN_RELEASE_TIMER_DELAY, MAX_RELEASE_TIMER_DELAY);

        long newMaxLoadAmount = Long.parseLong(textTimeThreshold) * 1000L;
        long newMessageThreshold = Long.parseLong(textMessageThreshold);
        long newLoadAmount = newMaxLoadAmount / newMessageThreshold;

        // 1 電文あたりの負荷量が最大値以下であることを検証する
        if (newLoadAmount > MAX_LOAD_AMOUNT) {
            String message = MessageHandlerUtil.getMessage("LJ01021");
            throw new ComwarePrimitiveCheckException(message);
        }

    }

    /**
     * <p>[概 要] このクラス固有の設定値を格納したバリューオブジェクトを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param configMap 設定値を格納したマップ
     * @return このクラス固有の設定値を格納したバリューオブジェクト
     */
    protected IParticularParameters createParticularParameters(Map configMap) {

        long newMaxLoadAmount
            = Long.parseLong((String)configMap.get(TIME_THRESHOLD)) * 1000L;
        long newMessageThreshold
            = Long.parseLong((String)configMap.get(MESSAGE_THRESHOLD));
        long newReleaseTimerDelay
            = Long.parseLong((String)configMap.get(RELEASE_TIMER_DELAY)) * 1000L;

        long newLoadAmount = newMaxLoadAmount / newMessageThreshold;

        HighLoadMonitorParams params = new HighLoadMonitorParams();
        params.setLoadAmount(newLoadAmount);
        params.setMaxLoadAmount(newMaxLoadAmount);
        params.setReleaseTimerDelay(newReleaseTimerDelay);

        return params;

    }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    protected String getFunctionName() {
        return FUNCTION_NAME;
    }

}

/*
 * $Log: HighLoadReleaseTimer.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
