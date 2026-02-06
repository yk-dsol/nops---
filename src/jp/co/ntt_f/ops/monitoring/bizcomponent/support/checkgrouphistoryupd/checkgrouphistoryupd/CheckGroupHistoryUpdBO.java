package jp.co.ntt_f.ops.monitoring.bizcomponent.support.checkgrouphistoryupd.checkgrouphistoryupd;

import jp.co.ntt_f.ops.message.eis.node.CheckInfoHitorySetBO;

/**
 * <p>[概 要] ＤＩ完了通知（診断グループＩＤ）通知情報です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 武正 貴嗣
 */
public class CheckGroupHistoryUpdBO extends CheckInfoHitorySetBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CheckGroupHistoryUpdBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 警報括り付け時間（分）
     */
    private String alarmBoundTime = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] this(<code>null</code>) へ処理を委譲します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CheckGroupHistoryUpdBO() {
    }

    /**
     * <p>[概 要] 警報括り付け時間（分）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報括り付け時間（分）
     */
    public String getAlarmBoundTime() {
        return alarmBoundTime;
    }

    /**
     * <p>[概 要] 警報括り付け時間（分）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmBoundTime 警報括り付け時間（分）
     */
    public void setAlarmBoundTime(String newAlarmBoundTime) {
        alarmBoundTime = newAlarmBoundTime;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        sb.append(", alarmBoundTime = ");
        sb.append(alarmBoundTime);
        return new String(sb);
    }
}

/*
 * $Log: CheckGroupHistoryUpdBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */