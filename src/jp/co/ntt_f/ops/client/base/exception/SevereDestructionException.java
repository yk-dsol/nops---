package jp.co.ntt_f.ops.client.base.exception;


/**
 * <p>[概 要] 激甚フラグに起因した例外を格納します。</p>
 * <p>[詳 細] 激甚切替処理中のログイン又は激甚フラグが不正時に発生します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西村 正英
 */
public class SevereDestructionException extends AbstractClientException {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SevereDestructionException.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param exceptionMessage 例外メッセージ
     */
    public SevereDestructionException(String exceptionMessage) {

        super(exceptionMessage);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cause 例外の原因
     */
    public SevereDestructionException(Throwable cause) {

        super(cause);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param exceptionMessage 例外メッセージ
     * @param cause            例外の原因
     */
    public SevereDestructionException(String exceptionMessage, Throwable cause) {

        super(exceptionMessage, cause);
    }
}

/*
 * $Log: SevereDestructionException.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */