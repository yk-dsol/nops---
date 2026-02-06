/**
 * Generated from schema type t=ResRemoteTestStart@java:jp.co.ntt_f.ops.operation.soap.remotetestcollect
 */
package jp.co.ntt_f.ops.operation.soap.remotetestcollect;

/**
 * <p>[概 要] 遠隔試験開始応答電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] wscldのAntタスクで自動生成後に修正。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] CWIII-0225 対応。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 藤本 薫
 * @author 2017/10/21 土屋 裕児 CWIII-0225 対応
 */
public class ResRemoteTestStart extends jp.co.ntt_f.ops.base.message.soap.AbstractSoapResponseMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 正常時のステータスです。
     */
    public static final String STAT_NORMAL = "0";

    /**
     * DI発生中のステータスです。
     */
    public static final String STAT_DI = "1";

    /**
     * 運転状態情報採取中のステータスです。
     */
    public static final String STAT_EXTRACTING = "2";

    /**
     * 手動遠隔試験中のステータスです。
     */
    public static final String STAT_HAND_REMOTE_TEST = "3";

    /**
     * 手元試験中のステータスです。
     */
    public static final String STAT_HAND_TEST = "4";

    /**
     * 自動遠隔試験中のステータスです。
     */
    public static final String STAT_AUTO_REMOTE_TEST = "5";

    /**
     * 遠隔試験中のステータスです。
     */
    public static final String STAT_REMOTE_TEST = "6";

    /**
     * 対象試験項目なしの時のステータスです。
     */
    public static final String STAT_NO_TEST_ITEM = "7";

    /**
     * システム異常のステータスです。
     */
    public static final String STAT_ABORTED = "8";

    /**
     * 対象監視装置なしの時のステータスです。
     */
    public static final String STAT_NO_TARGET = "9";

    private java.lang.String ensknId;

    public java.lang.String getEnsknId() {
        return this.ensknId;
    }

    public void setEnsknId(java.lang.String ensknId) {
        this.ensknId = ensknId;
    }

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
        sb.append(", ensknId = ").append(ensknId);

        return sb.toString();
    }

}

/*
 * $Log$
 */
