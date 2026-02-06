package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.fixedgetinforeflect;

import jp.co.ntt_f.ops.base.message.timer.AbstractTimeoutMessage;

/**
 * <p>[概 要] 定期取得情報反映処理のタイムアウト電文クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上野 克彦
 */
public final class GetDataReflectTimeoutMessageBO extends AbstractTimeoutMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GetDataReflectTimeoutMessageBO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 通知メッセージです。
     */
    private String noticeText;

    /**
     * 機能CDです。
     */
    private String kinouCd;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public GetDataReflectTimeoutMessageBO() {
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
     * <p>[概 要] 機能CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機能CD
     */
    public String getKinouCd() {
        return kinouCd;
    }

    /**
     * <p>[概 要] 機能CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKinouCd 機能CD
     */
    public void setKinouCd(String newKinouCd) {
        this.kinouCd = newKinouCd;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        sb.append(", noticeText = ");
        sb.append(noticeText);
        sb.append(", kinouCd = ");
        sb.append(kinouCd);

        return new String(sb);

    }

}

/*
 * $Log: GetDataReflectTimeoutMessageBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
