package jp.co.ntt_f.ops.base.services.event;

/**
 * <p>[概 要] 指定されたイベントが存在しない場合にシステムイベントマネージャによって
 *            スローされる例外です。</p>
 * <p>[詳 細] システムイベントマネージャに対して設定ファイルに定義されていない
 *            イベントを実行するよう要求した場合、システムイベントマネージャは
 *            この例外をスローします。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class NoSuchEventException extends Exception {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NoSuchEventException.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 詳細メッセージに null を使用して、新規例外を構築します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public NoSuchEventException() {
    }

}

/*
 * $Log: NoSuchEventException.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
