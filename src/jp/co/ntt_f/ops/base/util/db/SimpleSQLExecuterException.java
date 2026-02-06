package jp.co.ntt_f.ops.base.util.db;

/**
 * <p>[概 要] テーブル名、項目名のエラーに関する情報を提供する例外です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 */
public final class SimpleSQLExecuterException extends RuntimeException {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SimpleSQLExecuterException.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message 詳細メッセージ
     */
    public SimpleSQLExecuterException(String message) {
        super(message);
    }

}

/*
 * $Log: SimpleSQLExecuterException.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
