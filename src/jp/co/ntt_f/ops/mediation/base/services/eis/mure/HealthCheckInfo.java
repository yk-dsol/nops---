package jp.co.ntt_f.ops.mediation.base.services.eis.mure;

import jp.co.ntt_f.ops.mediation.base.services.timer.HchkReplyTimerTask;
import jp.co.ntt_f.ops.mediation.base.services.timer.HchkReqTimerTask;

/**
 * <p>[概 要] MURE/IMRE ヘルスチェックに関する情報を保有します。</p>
 * <p>[詳 細] MURE/IMRE ヘルスチェック処理で必要となる情報を保有します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class HealthCheckInfo {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: HealthCheckInfo.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * このヘルスチェック情報が有効かどうかを示します。
     */
    private boolean available = true;

    /**
     * ヘルスチェック要求タイマタスクです。
     */
    private HchkReqTimerTask requestTimerTask;

    /**
     * ヘルスチェック応答タイマタスクです。
     */
    private HchkReplyTimerTask replyTimerTask;

    /**
     * ヘルスチェック応答タイムアウト回数です。
     */
    private int replyTimeOutCount;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] パッケージ外からのインスタンス生成を禁止します。</p>
     */
    HealthCheckInfo() {
    }

    /**
     * <p>[概 要] このヘルスチェック情報が有効かどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] このメソッドはヘルスチェックの実行が妥当かどうかを判定するために
     *            用意されています。</p>
     * @return 有効なら true、そうでなければ false
     */
    public boolean isAvailable() {
        return available;
    }

    /**
     * <p>[概 要] ヘルスチェック要求タイマタスクを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ヘルスチェック要求タイマタスク
     */
    public HchkReqTimerTask getRequestTimerTask() {
        return requestTimerTask;
    }

    /**
     * <p>[概 要] ヘルスチェック応答タイマタスクを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ヘルスチェック応答タイマタスク
     */
    public HchkReplyTimerTask getReplyTimerTask() {
        return replyTimerTask;
    }

    /**
     * <p>[概 要] ヘルスチェック応答タイムアウト回数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ヘルスチェック応答タイムアウト回数
     */
    public int getReplyTimeOutCount() {
        return replyTimeOutCount;
    }

    /**
     * <p>[概 要] ヘルスチェック要求タイマタスクを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRequestTimerTask ヘルスチェック要求タイマタスク
     */
    public void setRequestTimerTask(HchkReqTimerTask newRequestTimerTask) {
        requestTimerTask = newRequestTimerTask;
    }

    /**
     * <p>[概 要] ヘルスチェック応答タイマのタスク ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReplyTimerTask ヘルスチェック応答タイマタスクのタスク ID
     */
    public void setReplyTimerTask(HchkReplyTimerTask newReplyTimerTask) {
        replyTimerTask = newReplyTimerTask;
    }

    /**
     * <p>[概 要] ヘルスチェック応答タイムアウト回数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReplyTimeOutCount ヘルスチェック応答タイムアウト回数
     */
    public void setReplyTimeOutCount(int newReplyTimeOutCount) {
        replyTimeOutCount = newReplyTimeOutCount;
    }

    /**
     * <p>[概 要] ヘルスチェック応答タイムアウト回数に 1 を加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 加算後のヘルスチェック応答タイムアウト回数
     */
    public int increaseReplyTimeOutCount() {
        replyTimeOutCount++;
        return replyTimeOutCount;
    }

    /**
     * <p>[概 要] このヘルスチェック情報を無効にします。</p>
     * <p>[詳 細] 内部状態を全てクリアします。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void invalidate() {

        available = false;
        requestTimerTask = null;
        replyTimerTask = null;
        replyTimeOutCount = 0;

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
        sb.append(", requestTimerTask = ");
        sb.append(requestTimerTask);
        sb.append(", replyTimerTask = ");
        sb.append(replyTimerTask);
        sb.append(", replyTimeOutCount = ");
        sb.append(replyTimeOutCount);

        return new String(sb);

    }

}

/*
 * $Log: HealthCheckInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
