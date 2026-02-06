package jp.co.ntt_f.ops.base.services.eis.stationedpath.client;

/**
 * <p>[概 要] 常駐パスクライアントパラメータを格納するためのヘルパークラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
final class StationedPathParameters {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: StationedPathParameters.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 同時接続数です。
     */
    private int concurrencyLevel;

    /**
     * 再接続間隔です。
     */
    private long reconnectionInterval;

    /**
     * クライアント ID の接頭辞です。
     */
    private String clientIdPrefix;

    /**
     * 常駐パス初期設定要求電文の受信タイムアウト時間です。
     */
    private long initReqTimeout;

    /**
     * 下り接続の有無です。
     */
    private boolean downstreamRequirement;

    /**
     * 下り接続の受信タイムアウト時間です。
     */
    private long downstreamTimeout;

    /**
     * 下り接続で受信した電文を受け取るリスナのクライアント ID です。
     */
    private String downstreamReceiptClientId;

    /**
     * 対向サーバの IP アドレスです。
     */
    private String oppositeServerAddress;

    /**
     * 対向サーバのホスト名です。
     */
    private String oppositeServerName;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] パッケージ外からのインスタンス生成を禁止します。</p>
     */
    StationedPathParameters() {
    }

    /**
     * <p>[概 要] 同時接続数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 同時接続数
     */
    int getConcurrencyLevel() {
        return concurrencyLevel;
    }

    /**
     * <p>[概 要] 再接続間隔を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 再接続間隔
     */
    long getReconnectionInterval() {
        return reconnectionInterval;
    }

    /**
     * <p>[概 要] クライアント ID の接頭辞を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return クライアント ID の接頭辞
     */
    String getClientIdPrefix() {
        return clientIdPrefix;
    }

    /**
     * <p>[概 要] 常駐パス初期設定要求電文の受信タイムアウト時間を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 常駐パス初期設定要求電文の受信タイムアウト時間
     */
    long getInitReqTimeout() {
        return initReqTimeout;
    }

    /**
     * <p>[概 要] 下り接続の有無を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 下り接続が必要な場合は true、そうでなければ false
     */
    boolean requiresDownstream() {
        return downstreamRequirement;
    }

    /**
     * <p>[概 要] 下り接続の受信タイムアウト時間を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 下り接続の受信タイムアウト時間
     */
    long getDownstreamTimeout() {
        return downstreamTimeout;
    }

    /**
     * <p>[概 要] 下り接続で受信した電文を受け取るリスナのクライアント ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 下り接続で受信した電文を受け取るリスナのクライアント ID
     */
    String getDownstreamReceiptClientId() {
        return downstreamReceiptClientId;
    }

    /**
     * <p>[概 要] 対向サーバの IP アドレスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対向サーバの IP アドレス
     */
    String getOppositeServerAddress() {
        return oppositeServerAddress;
    }

    /**
     * <p>[概 要] 対向サーバのホスト名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対向サーバのホスト名
     */
    String getOppositeServerName() {
        return oppositeServerName;
    }

    /**
     * <p>[概 要] 同時接続数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newConcurrencyLevel 同時接続数
     */
    void setConcurrencyLevel(int newConcurrencyLevel) {
        concurrencyLevel = newConcurrencyLevel;
    }

    /**
     * <p>[概 要] 再接続間隔を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReconnectionInterval 再接続間隔
     */
    void setReconnectionInterval(long newReconnectionInterval) {
        reconnectionInterval = newReconnectionInterval;
    }

    /**
     * <p>[概 要] クライアント ID の接頭辞を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newClientIdPrefix クライアント ID の接頭辞
     */
    void setClientIdPrefix(String newClientIdPrefix) {
        clientIdPrefix = newClientIdPrefix;
    }

    /**
     * <p>[概 要] 常駐パス初期設定要求電文の受信タイムアウト時間を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newInitReqTimeout 常駐パス初期設定要求電文の受信タイムアウト時間
     */
    void setInitReqTimeout(long newInitReqTimeout) {
        initReqTimeout = newInitReqTimeout;
    }

    /**
     * <p>[概 要] 下り接続の有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param b 下り接続が必要な場合は true、そうでなければ false
     */
    void setDownstreamRequirement(boolean b) {
        downstreamRequirement = b;
    }

    /**
     * <p>[概 要] 下り接続の受信タイムアウト時間を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDownstreamTimeout 下り接続の受信タイムアウト時間
     */
    void setDownstreamTimeout(long newDownstreamTimeout) {
        downstreamTimeout = newDownstreamTimeout;
    }

    /**
     * <p>[概 要] 下り接続で受信した電文を受け取るリスナのクライアント ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDownstreamReceiptClientId 下り接続で受信した電文を受け取るリスナのクライアント ID
     */
    void setDownstreamReceiptClientId(String newDownstreamReceiptClientId) {
        downstreamReceiptClientId = newDownstreamReceiptClientId;
    }

    /**
     * <p>[概 要] 対向サーバの IP アドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOppositeServerAddress 対向サーバの IP アドレス
     */
    void setOppositeServerAddress(String newOppositeServerAddress) {
        oppositeServerAddress = newOppositeServerAddress;
    }

    /**
     * <p>[概 要] 対向サーバのホスト名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOppositeServerName 対向サーバのホスト名
     */
    void setOppositeServerName(String newOppositeServerName) {
        oppositeServerName = newOppositeServerName;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("concurrencyLevel = ");
        sb.append(concurrencyLevel);
        sb.append(", reconnectionInterval = ");
        sb.append(reconnectionInterval);
        sb.append(", clientIdPrefix = ");
        sb.append(clientIdPrefix);
        sb.append(", initReqTimeout = ");
        sb.append(initReqTimeout);
        sb.append(", downstreamRequirement = ");
        sb.append(downstreamRequirement);
        sb.append(", downstreamTimeout = ");
        sb.append(downstreamTimeout);
        sb.append(", downstreamReceiptClientId = ");
        sb.append(downstreamReceiptClientId);
        sb.append(", oppositeServerAddress = ");
        sb.append(oppositeServerAddress);
        sb.append(", oppositeServerName = ");
        sb.append(oppositeServerName);

        return new String(sb);

    }

}

/*
 * $Log: StationedPathParameters.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
