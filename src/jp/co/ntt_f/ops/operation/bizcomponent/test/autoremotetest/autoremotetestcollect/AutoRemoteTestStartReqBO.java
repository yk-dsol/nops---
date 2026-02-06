package jp.co.ntt_f.ops.operation.bizcomponent.test.autoremotetest.autoremotetestcollect;

import jp.co.ntt_f.ops.base.message.timer.AbstractTimeoutMessage;

/**
 * <p>[概 要] 自動遠隔試験起動要求電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長野 初美
 */
public final class AutoRemoteTestStartReqBO extends AbstractTimeoutMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AutoRemoteTestStartReqBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 起動開始時刻です。
     */
    private String startTime;

    /**
     * 自ホストの IP アドレスです。
     */
    private String ipAddress;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AutoRemoteTestStartReqBO() {
    }

    /**
     * <p>[概 要] 起動開始時刻を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 起動開始時刻
     */
    public String getStartTime() {
        return startTime;
    }

    /**
     * <p>[概 要] 起動開始時刻を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStartTime 起動時間
     */
    public void setStartTime(String newStartTime) {
        startTime = newStartTime;
    }

    /**
     * <p>[概 要] 自ホストの IP アドレスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自ホストの IP アドレス
     */
    public String getIpAddress() {

        return ipAddress;
    }
    /**
     * <p>[概 要] 自ホストの IP アドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newIpAddress 自ホストの IP アドレス
     */
    public void setIpAddress(String newIpAddress) {

        ipAddress = newIpAddress;
    }
    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列表現
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        sb.append(", startTime = ");
        sb.append(startTime);
        sb.append(", ipAddress = ");
        sb.append(ipAddress);
        return sb.toString();
    }
}

/*
 * $Log: AutoRemoteTestStartReqBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
