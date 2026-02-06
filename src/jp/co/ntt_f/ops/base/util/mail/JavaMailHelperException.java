package jp.co.ntt_f.ops.base.util.mail;

/**
 * <p>[概 要] JavaMailHelperクラスが返す例外クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 */
public class JavaMailHelperException extends Exception {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: JavaMailHelperException.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e 例外クラス
     * @param message メッセージ
     */
    protected JavaMailHelperException(String message, Exception e) {
        super(message, e);
    }
}

/*
 * $Log: JavaMailHelperException.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
