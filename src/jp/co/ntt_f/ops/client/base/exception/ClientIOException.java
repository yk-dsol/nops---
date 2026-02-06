package jp.co.ntt_f.ops.client.base.exception;


/**
 * <p>[概 要] クライアントの入出力の例外を格納します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西村 正英
 */
public class ClientIOException extends AbstractClientException {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ClientIOException.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param exceptionMessage 例外メッセージ
     */
    public ClientIOException(String exceptionMessage) {

        super(exceptionMessage);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cause 例外の原因
     */
    public ClientIOException(Throwable cause) {

        super(cause);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param exceptionMessage 例外メッセージ
     * @param cause            例外の原因
     */
    public ClientIOException(String exceptionMessage, Throwable cause) {

        super(exceptionMessage, cause);
    }
}

/*
 * $Log: ClientIOException.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */