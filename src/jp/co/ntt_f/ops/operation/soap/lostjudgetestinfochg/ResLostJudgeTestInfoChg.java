/**
 * Generated from schema type t=ResLostJudgeTestInfoChg@java:jp.co.ntt_f.ops.operation.soap.lostjudgetestinfochg
 */
package jp.co.ntt_f.ops.operation.soap.lostjudgetestinfochg;

/**
 * <p>[概 要] 劣化判定試験情報変更応答電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] wscldのAntタスクで自動生成後に修正。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] CWIII-0225 対応。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 藤本 薫
 * @author 2017/10/21 土屋 裕児 CWIII-0225 対応
 */
public class ResLostJudgeTestInfoChg extends jp.co.ntt_f.ops.base.message.soap.AbstractSoapResponseMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";
    
    /**
     * 正常時のステータスです。
     */
    public static final String STAT_NORMAL = "0";

    /**
     * システム異常時のステータスです。
     */
    public static final String STAT_ABORTED = "7";

    /**
     * 劣化判定試験情報取得対象外の監視装置の時のステータスです。
     */
    public static final String STAT_NOT_LOST_JUDGE = "8";

    /**
     * 対象監視装置なしの時のステータスです。
     */
    public static final String STAT_NO_TARGET = "9";

    private java.lang.String stat;

    public java.lang.String getStat() {
        return this.stat;
    }

    public void setStat(java.lang.String stat) {
        this.stat = stat;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("stat = ").append(stat);

        return sb.toString();
    }

    /**
     * <p>[概 要] この応答電文の内容がシステム異常発生を示すよう編集します。</p>
     * <p>[詳 細] ステータスにシステム異常を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void editAsFatalErrorMessage() {

        stat = STAT_ABORTED;

    }

}

/*
 * $Log$
 */
