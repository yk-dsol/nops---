package jp.co.ntt_f.ops.base.util.log;

/**
 * <p>[概 要] ログトレースキーをスレッドに関連付けてキャッシュするためのクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスは static メソッドのみ提供しますが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0039SP 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/03/23 重井 真 初版
 */
public final class LogTraceKeyHolder {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: LogTraceKeyHolder.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ログトレースキーをキャッシュするスレッドローカル変数です。
     */
    private static final ThreadLocal CACHE = new ThreadLocal();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private LogTraceKeyHolder() {
    }

    /**
     * <p>[概 要] 現在のスレッドに関連付けられているログトレースキーを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ログトレースキー
     */
    public static String get() {
        return (String)CACHE.get();
    }

    /**
     * <p>[概 要] ログトレースキーを現在のスレッドに関連付けてキャッシュします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param logTraceKey ログトレースキー
     */
    public static void set(String logTraceKey) {
        CACHE.set(logTraceKey);
    }

}

/*
 * $Log: LogTraceKeyHolder.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
