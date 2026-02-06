package jp.co.ntt_f.ops.base.services.eis.stationedpath.client;

/**
 * <p>[概 要] 接続先サーバ情報を格納するためのヘルパークラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class ServerInfo {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ServerInfo.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * IP アドレスです。
     */
    private String ipAddress;

    /**
     * ホスト名です。
     */
    private String hostName;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ServerInfo() {
    }

    /**
     * <p>[概 要] IP アドレスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return IP アドレス
     */
    public String getIpAddress() {
        return ipAddress;
    }

    /**
     * <p>[概 要] ホスト名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ホスト名
     */
    public String getHostName() {
        return hostName;
    }

    /**
     * <p>[概 要] IP アドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newIpAddress IP アドレス
     */
    public void setIpAddress(String newIpAddress) {
        ipAddress = newIpAddress;
    }

    /**
     * <p>[概 要] ホスト名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHostName ホスト名
     */
    public void setHostName(String newHostName) {
        hostName = newHostName;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("ipAddress = ");
        sb.append(ipAddress);
        sb.append(", hostName = ");
        sb.append(hostName);

        return new String(sb);

    }

}

/*
 * $Log: ServerInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
