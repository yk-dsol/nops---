package jp.co.ntt_f.ops.base.bizcomponent;

/**
 * <p>[概 要] コンポーネント実行例外です。各自でエラー処理した後にスローします。</p>
 * <p>[詳 細] コンポーネント実行時に発生した例外をラップするクラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 */
public class EscapeBusinessComponentException extends Exception {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EscapeBusinessComponentException.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EscapeBusinessComponentException() {
        super();
    }

}

/*
 * $Log: EscapeBusinessComponentException.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
