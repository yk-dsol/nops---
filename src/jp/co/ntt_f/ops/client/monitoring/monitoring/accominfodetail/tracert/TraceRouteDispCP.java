package jp.co.ntt_f.ops.client.monitoring.monitoring.accominfodetail.tracert;

/**
 * <p>[概 要] 通信状況確認画面への画面間パラメータクラスです。</p>
 * <p>[詳 細] 通信状況確認画面へ値を渡すためのクラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 安田 貴彦
 */
public class TraceRouteDispCP implements ITraceRouteDispCP {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TraceRouteDispCP.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * IPアドレスです。
     */
    private String ipAddress;

    /**
     * <p>[概 要] IPアドレスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return IPアドレス
     */
    public String getA050101ipAddress() {
        return ipAddress;
    }

    /**
     * <p>[概 要] IPアドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newipAddress IPアドレス
     */
    public void setipAddress(String newipAddress) {
        ipAddress = newipAddress;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();

        sb.append("ipAddress = ");
        sb.append(ipAddress);

        return sb.toString();
    }
}

/*
 * $Log: TraceRouteDispCP.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
