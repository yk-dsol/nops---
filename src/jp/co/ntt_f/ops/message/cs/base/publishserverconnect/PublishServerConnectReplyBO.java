package jp.co.ntt_f.ops.message.cs.base.publishserverconnect;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;

/**
 * <p>[概 要] 配信サーバ接続応答電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class PublishServerConnectReplyBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PublishServerConnectReplyBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ ID です。
     */
    public static final String MESSAGE_ID = "JC0002";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public PublishServerConnectReplyBO() {
        super();
        setMessageId(MESSAGE_ID);
    }

}

/*
 * $Log: PublishServerConnectReplyBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
