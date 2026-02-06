package jp.co.ntt_f.ops.base.services.timer;

/**
 * <p>[概 要] タイマ管理機能の動作パラメータを格納するためのヘルパークラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
final class TimerServiceParameters {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TimerServiceParameters.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * スケジューラが同時に使用するタイマの個数です。
     */
    private int concurrencyLevel;

    /**
     * タスク実行スレッドプールのスレッド数です。
     */
    private int threadPoolSize;

    /**
     * サーバ種別です。
     */
    private String serverSbt;

    /**
     * プライマリの東西 OPC 識別 CD です。
     */
    private int primaryOpcSbtCd;

    /**
     * セカンダリの東西 OPC 識別 CD です。
     */
    private int secondaryOpcSbtCd;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] パッケージ外からのインスタンス生成を禁止します。</p>
     */
    TimerServiceParameters() {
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
     * <p>[概 要] タスク実行スレッドプールのスレッド数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return タスク実行スレッドプールのスレッド数
     */
    int getThreadPoolSize() {
        return threadPoolSize;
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
     * <p>[概 要] プライマリの東西 OPC 識別 CD を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return プライマリの東西 OPC 識別 CD
     */
    int getPrimaryOpcSbtCd() {
        return primaryOpcSbtCd;
    }

    /**
     * <p>[概 要] セカンダリの東西 OPC 識別 CD を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return セカンダリの東西 OPC 識別 CD
     */
    int getSecondaryOpcSbtCd() {
        return secondaryOpcSbtCd;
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
     * <p>[概 要] タスク実行スレッドプールのスレッド数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newThreadPoolSize タスク実行スレッドプールのスレッド数
     */
    void setThreadPoolSize(int newThreadPoolSize) {
        threadPoolSize = newThreadPoolSize;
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
     * <p>[概 要] プライマリの東西 OPC 識別 CD を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPrimaryOpcSbtCd プライマリの東西 OPC 識別 CD
     */
    void setPrimaryOpcSbtCd(int newPrimaryOpcSbtCd) {
        primaryOpcSbtCd = newPrimaryOpcSbtCd;
    }

    /**
     * <p>[概 要] セカンダリの東西 OPC 識別 CD を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSecondaryOpcSbtCd セカンダリの東西 OPC 識別 CD
     */
    void setSecondaryOpcSbtCd(int newSecondaryOpcSbtCd) {
        secondaryOpcSbtCd = newSecondaryOpcSbtCd;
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
        sb.append(", threadPoolSize = ");
        sb.append(threadPoolSize);
        sb.append(", serverSbt = ");
        sb.append(serverSbt);
        sb.append(", primaryOpcSbtCd = ");
        sb.append(primaryOpcSbtCd);
        sb.append(", secondaryOpcSbtCd = ");
        sb.append(secondaryOpcSbtCd);

        return new String(sb);

    }

}

/*
 * $Log: TimerServiceParameters.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
