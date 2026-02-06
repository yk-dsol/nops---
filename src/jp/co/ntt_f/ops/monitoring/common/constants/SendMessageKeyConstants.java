package jp.co.ntt_f.ops.monitoring.common.constants;

/**
 * <p>[概 要] 監視ＳＶから通信/配信ＳＶへの送信電文のキーの定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
public final class SendMessageKeyConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SendMessageKeyConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 監視ＳＶから通信ＳＶへ送信する電文のキーです。
     */
    public static final String MEDIATION_SEND_MSG_KEY = "MEDIATION_SEND_MSG_KEY";

    /**
     * 監視ＳＶから配信ＳＶへ送信する電文のキーです。
     */
    public static final String PUBLISHING_SEND_MSG_KEY = "PUBLISHING_SEND_MSG_KEY";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] インスタンス生成不可です。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private SendMessageKeyConstants() {
    }

}

/*
 * $Log: SendMessageKeyConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
