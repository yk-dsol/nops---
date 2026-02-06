package jp.co.ntt_f.ops.base.services.eis.stationedpath.client;

import jp.co.ntt_f.ops.message.eis.base.items.CommMethodDiv;

/**
 * <p>[概 要] 接続パラメータを格納するためのヘルパークラスです。</p>
 * <p>[詳 細] 上り／下り接続オブジェクトのパラメータを格納します。
 *            このオブジェクトは上り／下り接続オブジェクトの生成時に使用されます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
final class ConnectionParameters {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ConnectionParameters.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * クライアント ID です。
     */
    private String clientId;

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
     * 通信方式区分です。
     */
    private CommMethodDiv commMethodDiv;

    /**
     * エラーハンドラです。
     */
    private IStationedPathErrorHandler errorHandler;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] パッケージ外からのインスタンス生成を禁止します。</p>
     */
    ConnectionParameters() {
    }

    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 常駐パスクライアントパラメータと同じ項目の内容をコピーします。</p>
     * <p>[備 考] パッケージ外からのインスタンス生成を禁止します。</p>
     * @param params 常駐パスクライアントパラメータ
     */
    ConnectionParameters(StationedPathParameters params) {

        initReqTimeout = params.getInitReqTimeout();
        downstreamRequirement = params.requiresDownstream();
        downstreamTimeout = params.getDownstreamTimeout();

    }

    /**
     * <p>[概 要] クライアント ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return クライアント ID
     */
    String getClientId() {
        return clientId;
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
     * <p>[概 要] 通信方式区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通信方式区分
     */
    CommMethodDiv getCommMethodDiv() {
        return commMethodDiv;
    }

    /**
     * <p>[概 要] エラーハンドラを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エラーハンドラ
     */
    IStationedPathErrorHandler getErrorHandler() {
        return errorHandler;
    }

    /**
     * <p>[概 要] クライアント ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newClientId クライアント ID
     */
    void setClientId(String newClientId) {
        clientId = newClientId;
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
     * <p>[概 要] 通信方式区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCommMethodDiv 通信方式区分
     */
    void setCommMethodDiv(CommMethodDiv newCommMethodDiv) {
        commMethodDiv = newCommMethodDiv;
    }

    /**
     * <p>[概 要] エラーハンドラを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newErrorHandler エラーハンドラ
     */
    void setErrorHandler(IStationedPathErrorHandler newErrorHandler) {
        errorHandler = newErrorHandler;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("clientId = ");
        sb.append(clientId);
        sb.append(", initReqTimeout = ");
        sb.append(initReqTimeout);
        sb.append(", downstreamRequirement = ");
        sb.append(downstreamRequirement);
        sb.append(", downstreamTimeout = ");
        sb.append(downstreamTimeout);
        sb.append(", commMethodDiv = ");
        sb.append(commMethodDiv);

        return new String(sb);

    }

}

/*
 * $Log: ConnectionParameters.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
