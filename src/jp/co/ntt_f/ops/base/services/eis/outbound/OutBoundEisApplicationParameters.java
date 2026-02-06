package jp.co.ntt_f.ops.base.services.eis.outbound;

/**
 * <p>[概 要] Eis発呼の初期処理終了処理マネージャに与えられたパラメータを
 *            格納するためのヘルパークラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 */
public final class OutBoundEisApplicationParameters {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OutBoundEisApplicationParameters.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * サーバ種別です。
     */
    private String serverSbt;

    /**
     * EISアプリケーション名の接頭辞です。
     */
    private String eisApplicationPrefix;

    /**
     * コネクションファクトリ名の接頭辞です。
     */
    private String connectionFactoryPrefix;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] パッケージ外からのインスタンス生成を禁止します。</p>
     */
    public OutBoundEisApplicationParameters() {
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
     * <p>[概 要] EISアプリケーション名の接頭辞を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return EISアプリケーション名の接頭辞
     */
    String getEisApplicationPrefix() {
        return eisApplicationPrefix;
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
     * <p>[概 要] サーバ種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newServerSbt サーバ種別
     */
    public void setServerSbt(String newServerSbt) {
        this.serverSbt = newServerSbt;
    }

    /**
     * <p>[概 要] EISアプリケーション名の接頭辞を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEisApplicationPrefix EISアプリケーション名の接頭辞
     */
    public void setEisApplicationPrefix(String newEisApplicationPrefix) {
        this.eisApplicationPrefix = newEisApplicationPrefix;
    }

    /**
     * <p>[概 要] コネクションファクトリ名の接頭辞を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newConnectionFactoryPrefix コネクションファクトリ名の接頭辞
     */
    public void setConnectionFactoryPrefix(String newConnectionFactoryPrefix) {
        this.connectionFactoryPrefix = newConnectionFactoryPrefix;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("serverSbt = ");
        sb.append(serverSbt);
        sb.append(", eisApplicationPrefix = ");
        sb.append(eisApplicationPrefix);
        sb.append(", connectionFactoryPrefix = ");
        sb.append(connectionFactoryPrefix);

        return new String(sb);

    }

}

/*
 * $Log: OutBoundEisApplicationParameters.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
