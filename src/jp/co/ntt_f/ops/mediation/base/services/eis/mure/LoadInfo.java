package jp.co.ntt_f.ops.mediation.base.services.eis.mure;

import jp.co.ntt_f.ops.mediation.base.services.timer.HighLoadReleaseTimerTask;

/**
 * <p>[概 要] MURE/IMRE との通信における負荷に関する情報を保有します。</p>
 * <p>[詳 細] MURE/IMRE の高負荷状態判定／解除処理で必要となる情報を保有します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class LoadInfo {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: LoadInfo.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * この負荷情報が有効かどうかを示します。
     */
    private boolean available = true;

    /**
     * 最大負荷量です。
     */
    private long maxLoadAmount;

    /**
     * 総負荷量です。
     */
    private long totalLoadAmount;

    /**
     * 負荷量の増分値です。
     */
    private long incrementLoadAmount;

    /**
     * 前回の電文受信時間です。
     */
    private long previousReceiptTime;

    /**
     * 高負荷状態解除タイマ設定値です。
     */
    private long releaseTimerDelay;

    /**
     * 高負荷状態解除タイマタスクです。
     */
    private HighLoadReleaseTimerTask releaseTimerTask;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] パッケージ外からのインスタンス生成を禁止します。</p>
     */
    LoadInfo() {
    }

    /**
     * <p>[概 要] この負荷情報が有効かどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] このメソッドは高負荷状態判定／解除の実行が妥当かどうかを判定するために
     *            用意されています。</p>
     * @return 有効なら true、そうでなければ false
     */
    public boolean isAvailable() {
        return available;
    }

    /**
     * <p>[概 要] 高負荷状態かどうかを返します。</p>
     * <p>[詳 細] 総負荷量が最大負荷量以上であるかどうかを返します。</p>
     * <p>[備 考] 最大負荷量がゼロの場合は常に false を返します。</p>
     * @return 高負荷状態なら true、そうでなければ false
     */
    public boolean isHighLoadState() {
        return (totalLoadAmount > maxLoadAmount);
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
     * <p>[概 要] 高負荷状態解除タイマタスクを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 高負荷状態解除タイマタスク
     */
    public HighLoadReleaseTimerTask getReleaseTimerTask() {
        return releaseTimerTask;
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
     * <p>[概 要] 1 電文あたりの負荷量を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newLoadAmount 1 電文あたりの負荷量
     */
    public void setLoadAmount(long newLoadAmount) {
        incrementLoadAmount = newLoadAmount * 2L;
    }

    /**
     * <p>[概 要] 総負荷量を更新します。</p>
     * <p>[詳 細] 以下の仕様に基づいて総負荷量を更新します。</p>
     * <ol type="1">
     * <li>現在の総負荷量から（今回の電文受信時間 - 前回の電文受信時間) で求めた値を
     *     減算します。なお、計算結果が負の値となる場合は現在の総負荷量をゼロとします。</li>
     * <li>現在の総負荷量に (1 電文あたりの負荷量 * 2) を加算します。</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * @param receiptTime 今回の電文受信時間
     */
    public void updateTotalLoadAmount(long receiptTime) {

        totalLoadAmount -= (receiptTime - previousReceiptTime);

        if (totalLoadAmount < 0) {
            totalLoadAmount = 0;
        }

        totalLoadAmount += incrementLoadAmount;
        previousReceiptTime = receiptTime;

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
     * <p>[概 要] 高負荷状態解除タイマタスクを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReleaseTimerTask 高負荷状態解除タイマタスク
     */
    public void setReleaseTimerTask(HighLoadReleaseTimerTask newReleaseTimerTask) {
        releaseTimerTask = newReleaseTimerTask;
    }

    /**
     * <p>[概 要] この負荷情報を無効にします。</p>
     * <p>[詳 細] 内部状態を全てクリアします。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void invalidate() {

        available = false;
        maxLoadAmount = 0L;
        totalLoadAmount = 0L;
        incrementLoadAmount = 0L;
        previousReceiptTime = 0L;
        releaseTimerDelay = 0L;
        releaseTimerTask = null;

    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("available = ");
        sb.append(available);
        sb.append(", maxLoadAmount = ");
        sb.append(maxLoadAmount);
        sb.append(", totalLoadAmount = ");
        sb.append(totalLoadAmount);
        sb.append(", incrementLoadAmount = ");
        sb.append(incrementLoadAmount);
        sb.append(", previousReceiptTime = ");
        sb.append(previousReceiptTime);
        sb.append(", releaseTimerDelay = ");
        sb.append(releaseTimerDelay);
        sb.append(", releaseTimerTask = ");
        sb.append(releaseTimerTask);

        return new String(sb);

    }

}

/*
 * $Log: LoadInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
