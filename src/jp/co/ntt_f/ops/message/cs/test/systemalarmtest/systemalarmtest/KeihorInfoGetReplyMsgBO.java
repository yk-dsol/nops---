package jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;

/**
 * <p>[概 要] 警報履歴情報取得応答電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/11/08 v3_1-56 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/11/08 原口 雅則 初版
 */
public class KeihorInfoGetReplyMsgBO extends AbstractSystemAlarmTestResponseMsgBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KeihorInfoGetReplyMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * Ｍ系警報履歴情報です。
     */
    private KeihorInfoBO keihorInfoMKei = null;

    /**
     * Ｂ系警報履歴情報です。
     */
    private KeihorInfoBO keihorInfoBKei = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 要求電文
     */
    public KeihorInfoGetReplyMsgBO(AbstractCsMessage requestMessage) {

        super(requestMessage);
    }

    /**
     * <p>[概 要] Ｍ系警報履歴情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Ｍ系警報履歴情報
     */
    public KeihorInfoBO getKeihorInfoMKei() {
        return keihorInfoMKei;
    }

    /**
     * <p>[概 要] Ｍ系警報履歴情報 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihorInfoMKei Ｍ系警報履歴情報
     */
    public void setKeihorInfoMKei(KeihorInfoBO newKeihorInfoMKei) {
        keihorInfoMKei = newKeihorInfoMKei;
    }

    /**
     * <p>[概 要] Ｂ系警報履歴情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Ｂ系警報履歴情報
     */
    public KeihorInfoBO getKeihorInfoBKei() {
        return keihorInfoBKei;
    }

    /**
     * <p>[概 要] Ｂ系警報履歴情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihorInfoBKei Ｂ系警報履歴情報
     */
    public void setKeihorInfoBKei(KeihorInfoBO newKeihorInfoBKei) {
        keihorInfoBKei = newKeihorInfoBKei;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] "name = value, name = value, ..." の書式で全てのパラメータの内容を
     *            書式編集した文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append(super.toString());
        // Ｍ系警報履歴情報
        sb.append(", keihorInfoMKei = {");
        sb.append(keihorInfoMKei);
        sb.append("}");
        // Ｂ系警報履歴情報
        sb.append(", keihorInfoBKei = {");
        sb.append(keihorInfoBKei);
        sb.append("}");

        return sb.toString();
    }
}

/*
 * $Log: KeihorInfoGetReplyMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
