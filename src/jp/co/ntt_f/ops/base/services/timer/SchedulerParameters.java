package jp.co.ntt_f.ops.base.services.timer;

/**
 * <p>[概 要] スケジューラの動作パラメータを格納するためのヘルパークラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
final class SchedulerParameters {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SchedulerParameters.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 東西 OPC 識別 CD です。
     */
    private int opcSbtCd;

    /**
     * IP アドレスです。
     */
    private String ipAddress;

    /**
     * ホスト名です。
     */
    private String hostName;

    /**
     * サーバ種別です。
     */
    private String serverSbt;

    /**
     * スケジューラが同時に使用するタイマの個数です。
     */
    private int concurrencyLevel;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] パッケージ外からのインスタンス生成を禁止します。</p>
     */
    SchedulerParameters() {
    }

    /**
     * <p>[概 要] 東西 OPC 識別 CD を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西 OPC 識別 CD
     */
    int getOpcSbtCd() {
        return opcSbtCd;
    }

    /**
     * <p>[概 要] IP アドレスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return IP アドレス
     */
    String getIpAddress() {
        return ipAddress;
    }

    /**
     * <p>[概 要] ホスト名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ホスト名
     */
    String getHostName() {
        return hostName;
    }

    /**
     * <p>[概 要] サーバ種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サーバ種別
     */
    String getServerSbt() {
        return serverSbt;
    }

    /**
     * <p>[概 要] スケジューラが同時に使用するタイマの個数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return スケジューラが同時に使用するタイマの個数
     */
    int getConcurrencyLevel() {
        return concurrencyLevel;
    }

    /**
     * <p>[概 要] 東西 OPC 識別 CD を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpcSbtCd 東西 OPC 識別 CD
     */
    void setOpcSbtCd(int newOpcSbtCd) {
        opcSbtCd = newOpcSbtCd;
    }

    /**
     * <p>[概 要] IP アドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newIpAddress IP アドレス
     */
    void setIpAddress(String newIpAddress) {
        ipAddress = newIpAddress;
    }

    /**
     * <p>[概 要] ホスト名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHostName ホスト名
     */
    void setHostName(String newHostName) {
        hostName = newHostName;
    }

    /**
     * <p>[概 要] サーバ種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newServerSbt サーバ種別
     */
    void setServerSbt(String newServerSbt) {
        serverSbt = newServerSbt;
    }

    /**
     * <p>[概 要] スケジューラが同時に使用するタイマの個数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newConcurrencyLevel スケジューラが同時に使用するタイマの個数
     */
    void setConcurrencyLevel(int newConcurrencyLevel) {
        concurrencyLevel = newConcurrencyLevel;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("opcSbtCd = ");
        sb.append(opcSbtCd);
        sb.append(", ipAddress = ");
        sb.append(ipAddress);
        sb.append(", hostName = ");
        sb.append(hostName);
        sb.append(", serverSbt = ");
        sb.append(serverSbt);
        sb.append(", concurrencyLevel = ");
        sb.append(concurrencyLevel);

        return new String(sb);

    }

}

/*
 * $Log: SchedulerParameters.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
