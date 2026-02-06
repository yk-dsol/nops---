package jp.co.ntt_f.ops.message.cs.common;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;

/**
 * <p>[概 要] 配信SVメッセージ通知電文クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 笹本 雅也
 * @see AbstractCsMessage
 */
public final class MessageNoticeCsBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MessageNoticeCsBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 配信SVメッセージ通知電文IDです。
     */
    public static final String MESSAGE_ID = "AB0026";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MessageNoticeCsBO() {
        setMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage  コピーの基になるメッセージ
     */
    public MessageNoticeCsBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] このオブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return オブジェクトの文字列表現
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        return new String(sb);
    }
}

/*
 * $Log: MessageNoticeCsBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
