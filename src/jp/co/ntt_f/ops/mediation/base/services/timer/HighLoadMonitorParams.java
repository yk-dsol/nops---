package jp.co.ntt_f.ops.mediation.base.services.timer;

/**
 * <p>[概 要] 高負荷状態判定処理で使用する設定値を格納するバリューオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class HighLoadMonitorParams implements IParticularParameters {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: HighLoadMonitorParams.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 最大負荷量のデフォルト値です。
     */
    public static final long DEFAULT_MAX_LOAD_AMOUNT = 10000L;

    /**
     * 1 電文あたりの負荷量のデフォルト値です。
     */
    public static final long DEFAULT_LOAD_AMOUNT = 100L;

    /**
     * 高負荷状態解除タイマ設定値のデフォルト値です。
     */
    public static final long DEFAULT_RELEASE_TIMER_DELAY = 2000L;

    /**
     * 最大負荷量です。
     */
    private long maxLoadAmount = DEFAULT_MAX_LOAD_AMOUNT;

    /**
     * 1 電文あたりの負荷量です。
     */
    private long loadAmount = DEFAULT_LOAD_AMOUNT;

    /**
     * 高負荷状態解除タイマ設定値です。
     */
    private long releaseTimerDelay = DEFAULT_RELEASE_TIMER_DELAY;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public HighLoadMonitorParams() {
    }

    /**
     * <p>[概 要] 最大負荷量を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最大負荷量
     */
    public long getMaxLoadAmount() {
        return maxLoadAmount;
    }

    /**
     * <p>[概 要] 最大負荷量を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMaxLoadAmount 最大負荷量
     */
    public void setMaxLoadAmount(long newMaxLoadAmount) {
        maxLoadAmount = newMaxLoadAmount;
    }

    /**
     * <p>[概 要] 1 電文あたりの負荷量を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 1 電文あたりの負荷量
     */
    public long getLoadAmount() {
        return loadAmount;
    }

    /**
     * <p>[概 要] 1 電文あたりの負荷量を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newLoadAmount 1 電文あたりの負荷量
     */
    public void setLoadAmount(long newLoadAmount) {
        loadAmount = newLoadAmount;
    }

    /**
     * <p>[概 要] 高負荷状態解除タイマ設定値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 高負荷状態解除タイマ設定値
     */
    public long getReleaseTimerDelay() {
        return releaseTimerDelay;
    }

    /**
     * <p>[概 要] 高負荷状態解除タイマ設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReleaseTimerDelay 高負荷状態解除タイマ設定値
     */
    public void setReleaseTimerDelay(long newReleaseTimerDelay) {
        releaseTimerDelay = newReleaseTimerDelay;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("maxLoadAmount = ");
        sb.append(maxLoadAmount);
        sb.append(", loadAmount = ");
        sb.append(loadAmount);
        sb.append(", releaseTimerDelay = ");
        sb.append(releaseTimerDelay);

        return new String(sb);

    }

}

/*
 * $Log: HighLoadMonitorParams.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
