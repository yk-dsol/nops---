package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.messagenotice;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 通知メッセージの格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 * @see IBusinessObject
 */
public final class MessageNoticeBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MessageNoticeBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 当オブジェクトを取得するキーです。
     */
    public static final String NOTICE_MESSAGE_KEY = "MESSAGE_NOTICE_KEY";

    /**
     * 通知メッセージIDです。
     */
    private String noticeMessageId;

    /**
     * 通知メッセージ置換文字列です。
     */
    private String[] noticeMessageValues;


    /**
     * <p>[概 要] 通知メッセージIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知メッセージID
     */
    public String getNoticeMessageId() {
        return noticeMessageId;
    }

    /**
     * <p>[概 要] 通知メッセージIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNoticeMessageId 通知メッセージID
     */
    public void setNoticeMessageId(String newNoticeMessageId) {
        noticeMessageId = newNoticeMessageId;
    }

    /**
     * <p>[概 要] 通知メッセージ置換文字列を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知メッセージ置換文字列
     */
    public String[] getNoticeMessageValues() {
        return noticeMessageValues;
    }

    /**
     * <p>[概 要] 通知メッセージ置換文字列を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNoticeMessageValues 通知メッセージ置換文字列
     */
    public void setNoticeMessageValues(String[] newNoticeMessageValues) {
        noticeMessageValues = newNoticeMessageValues;
    }


    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("noticeMessageId = ");
        sb.append(noticeMessageId);
        sb.append(", noticeMessageValues = {");

        if (noticeMessageValues == null) {
            sb.append(noticeMessageValues);

        } else {
            int len = noticeMessageValues.length;
            for (int i = 0; i < len; i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(i);
                sb.append("] = ");
                sb.append(noticeMessageValues[i]);
            }
        }
        sb.append("}");

        return sb.toString();
    }
}

/*
 * $Log: MessageNoticeBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */