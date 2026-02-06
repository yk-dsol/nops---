package jp.co.ntt_f.ops.operation.rest.exception;

/**
 * <p>[概 要] RESTのExceptionをラップするクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, WebLogic 12.2.1</p>
 * <p>Copyright(c) 2021 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * 
 * @author 陳 ろ
 */
public class RestException extends Exception {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RestException() {
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message 処理対象となる例外のメッセージ
     */
    public RestException(String message) {
        super(message);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message 処理対象となる例外のメッセージ
     * @param cause 処理対象となる例外
     */
    public RestException(String message, Throwable cause) {
        super(message, cause);
    }
}

/*
 * $Log$
 */