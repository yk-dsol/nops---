package jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage;

/**
 * <p>[概 要] 警報キャッシュの I/O に失敗したことを示す例外です。</p>
 * <p>[詳 細] 警報キャッシュの読み取り、または書き込みが何らかの理由によって
 *            失敗した場合は、この例外がスローされます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class AlarmCacheException extends Exception {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmCacheException.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された詳細メッセージを使用して新規例外を構築します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message 詳細メッセージ
     */
    public AlarmCacheException(String message) {
        super(message);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された詳細メッセージおよび原因を使用して新規例外を構築します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message 詳細メッセージ
     * @param cause 原因
     */
    public AlarmCacheException(String message, Throwable cause) {
        super(message, cause);
    }

}

/*
 * $Log: AlarmCacheException.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
