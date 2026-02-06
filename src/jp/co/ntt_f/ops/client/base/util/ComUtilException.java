package jp.co.ntt_f.ops.client.base.util;


/**
 * <p>[概 要] COMコンポーネントユーティリティクラスが返す例外クラスです。</p>
 * <p>[詳 細] なし。</p>
 * <p>[備 考] なし。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
public class ComUtilException extends Exception {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ComUtilException.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * VB側のエラーナンバーです。
     */
    private String vbErrorNumber;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message メッセージ
     * @param e 例外クラス
     */
    public ComUtilException(String message, Exception e) {
        super(message, e);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message メッセージ
     * @param e 例外クラス
     * @param hResult ComFailExceptionから取得したHResult
     */
    public ComUtilException(String message, Exception e, int hResult) {
        this(message, e);
        this.vbErrorNumber = String.valueOf(hResult + 2146828288);
    }

    /**
     * <p>[概 要] VB側のエラーナンバーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return VB側のエラーナンバー
     */
    public String getVbErrorNumber() {
        return vbErrorNumber;
    }
}


/*
 * $Log: ComUtilException.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */