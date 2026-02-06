package jp.co.ntt_f.ops.snmp.bizcomponent.bline.monitoring.msgctrl.backupreinforeq;

import jp.co.ntt_f.ops.base.message.timer.AbstractTimeoutMessage;

/**
 * <p>[概 要] 簡易ＲＥ情報要求タイムアウト電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 兼子 英明
 */
public final class BackupREInfoReqTimeoutBO extends AbstractTimeoutMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BackupREInfoReqTimeoutBO.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 通知メッセージです。
     */
    private String noticeText;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BackupREInfoReqTimeoutBO() {
    }

    /**
     * <p>[概 要] 通知メッセージを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知メッセージ
     */
    public String getNoticeText() {
        return noticeText;
    }

    /**
     * <p>[概 要] 通知メッセージを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNoticeText 通知メッセージ
     */
    public void setNoticeText(String newNoticeText) {
        noticeText = newNoticeText;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("BackupREInfoReqTimeoutBO = [");
        sb.append("noticeText = ");
        sb.append(noticeText);
        sb.append("]");

        return new String(sb);

    }

}

/*
 * $Log: BackupREInfoReqTimeoutBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
