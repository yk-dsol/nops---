package jp.co.ntt_f.ops.base.message.rmi;

/**
 * <p>[概 要] RMI で使用される応答パラメータオブジェクトの骨格実装です。</p>
 * <p>[詳 細] このクラスでは、システム内部で使用するコールバックメソッドの
 *            宣言のみを実装します。</p>
 * <p>[備 考] 応答パラメータオブジェクトは全てこのクラスを継承したサブクラスとして
 *            実装されなければなりません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 */
public abstract class AbstractRmiResponseMessage implements IRmiMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractRmiResponseMessage.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AbstractRmiResponseMessage() {
    }

    /**
     * <p>[概 要] この応答電文の内容がシステム異常発生を示すよう編集します。</p>
     * <p>[詳 細] リモートオブジェクトで予期しない例外が発生した場合にリモート
     *            オブジェクトによって呼び出されます。
     *            サブクラスはこのメソッドをオーバーライドして、応答電文がシステム
     *            異常発生を示すように編集して下さい。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public abstract void editAsFatalErrorMessage();

}

/*
 * $Log: AbstractRmiResponseMessage.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
