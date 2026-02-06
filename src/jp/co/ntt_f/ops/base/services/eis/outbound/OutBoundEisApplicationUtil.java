package jp.co.ntt_f.ops.base.services.eis.outbound;


/**
 * <p>[概 要] Eis発呼の初期処理終了処理管理機能のサポートクラスです。</p>
 * <p>[詳 細] ヘッダに対する加工機能を提供します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスは static メソッドのみ提供しますが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 */
public final class OutBoundEisApplicationUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OutBoundEisApplicationUtil.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 履歴情報格納変数です。
     */
    private static final String SERVER = "Server";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 外部からのインスタンス生成の抑止。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private OutBoundEisApplicationUtil() {
    }

    /**
     * <p>[概 要] 発呼先サーバ名とIPアドレスから発呼のEisアプリケーション名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ipAddress     IPアドレス
     * @param eisApplicationPrefix EISアプリケーション名の接頭辞
     * @return Eisアプリケーション名
     */
    protected static String getEisApplicationName(
                                     String ipAddress,
                                     String eisApplicationPrefix) {
        String s = eisApplicationPrefix + ipAddress;
        return s;
    }

}

/*
 * $Log: OutBoundEisApplicationUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
