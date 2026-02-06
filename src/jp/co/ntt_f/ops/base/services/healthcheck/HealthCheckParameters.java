package jp.co.ntt_f.ops.base.services.healthcheck;

/**
 * <p>[概 要] サーバ間ヘルスチェックマネージャに与えられたパラメータを
 *            格納するためのヘルパークラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
final class HealthCheckParameters {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: HealthCheckParameters.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * サーバ引継処理のイベント ID です。
     */
    private String eventId;

    /**
     * コネクションファクトリ名の接頭辞です。
     */
    private String connectionFactoryPrefix;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] パッケージ外からのインスタンス生成を禁止します。</p>
     */
    HealthCheckParameters() {
    }

    /**
     * <p>[概 要] サーバ引継処理のイベント ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サーバ引継処理のイベント ID
     */
    String getEventId() {
        return eventId;
    }

    /**
     * <p>[概 要] コネクションファクトリ名の接頭辞を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return コネクションファクトリ名の接頭辞
     */
    String getConnectionFactoryPrefix() {
        return connectionFactoryPrefix;
    }

    /**
     * <p>[概 要] サーバ引継処理のイベント ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEventId サーバ引継処理のイベント ID
     */
    void setEventId(String newEventId) {
        eventId = newEventId;
    }

    /**
     * <p>[概 要] コネクションファクトリ名の接頭辞を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newConnectionFactoryPrefix コネクションファクトリ名の接頭辞
     */
    void setConnectionFactoryPrefix(String newConnectionFactoryPrefix) {
        connectionFactoryPrefix = newConnectionFactoryPrefix;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("eventId = ");
        sb.append(eventId);
        sb.append(", connectionFactoryPrefix = ");
        sb.append(connectionFactoryPrefix);

        return new String(sb);

    }

}

/*
 * $Log: HealthCheckParameters.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
