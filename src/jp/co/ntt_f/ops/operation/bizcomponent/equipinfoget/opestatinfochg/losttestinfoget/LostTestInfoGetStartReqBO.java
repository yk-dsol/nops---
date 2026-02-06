package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.losttestinfoget;

import jp.co.ntt_f.ops.base.message.timer.AbstractTimeoutMessage;


/**
 * <p>[概 要] 劣化試験情報取得開始要求電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/15 CWK2-0109 MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 * @author 2006/08/15 野崎 啓史 CWK2-0109 MA 故障対応
 */
public final class LostTestInfoGetStartReqBO extends AbstractTimeoutMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: LostTestInfoGetStartReqBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * IPアドレスです。
     */
    private String ipAddress;

// CWK2-0109MA 追加開始
     /**
      * 劣化試験情報取得起動開始時刻です。
      */
     private int lostStartTime;
// CWK2-0109MA 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public LostTestInfoGetStartReqBO() {
    }

    /**
     * <p>[概 要] IPアドレスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return IPアドレス
     */
    public String getIpAddress() {
        return ipAddress;
    }

    /**
     * <p>[概 要] IPアドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newIpAddress IPアドレス
     */
    public void setIpAddress(String newIpAddress) {
        ipAddress = newIpAddress;
    }

    /**
     * <p>[概 要] 劣化試験情報取得起動開始時刻を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0109 MA 対応により追加。</p>
     * @return lostStartTime 劣化試験情報取得起動開始時刻
     */
    public int getLostStartTime() {
        return lostStartTime;
    }

    /**
     * <p>[概 要] 劣化試験情報取得起動開始時刻を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0109 MA 対応により追加。</p>
     * @param newLostStartTime 劣化試験情報取得起動開始時刻
     */
    public void setLostStartTime(int newLostStartTime) {
        lostStartTime = newLostStartTime;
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
        sb.append(", ipAddress = ");
        sb.append(ipAddress);
        // CWK2-0109MA 追加開始
        sb.append(", lostStartTime = ");
        sb.append(lostStartTime);
        // CWK2-0109MA 追加終了
        return sb.toString();
    }
}
/*
 * $Log: LostTestInfoGetStartReqBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
