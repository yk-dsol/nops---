package jp.co.ntt_f.ops.base.services.eis;

import jp.co.nttcom.raspberry.services.clientnotification.DisconnectEvent;

/**
 * <p>[概 要] サーバ・EIS 間通信機能で受信した電文を受け取るリスナです。</p>
 * <p>[詳 細] 受信した電文のメッセージ ID に関連付けられたビジネスコンポーネントを
 *            実行します。</p>
 * <p>[備 考] このクラスは AbstractMessageReceipt を一切拡張しない実装です。
 *            また、コネクション切断通知を受け取った場合にも何もしないよう
 *            実装されています。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class SimpleMessageReceipt extends AbstractMessageReceipt {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SimpleMessageReceipt.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SimpleMessageReceipt() {
    }

    /**
     * <p>[概 要] コネクション切断通知を受け取ります。</p>
     * <p>[詳 細] 何もしません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event 切断通知イベント
     */
    public void notifyEisDisconnect(DisconnectEvent event) {
    }

}

/*
 * $Log: SimpleMessageReceipt.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
