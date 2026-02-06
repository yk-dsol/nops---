package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.mureimreconnect.mureimreconnect;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ＭＵＲＥ接続設定電文送信可否フラグビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <P>[履 歴] 2006/07/20 CWK2-0187 PT2 対応のため追加。
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 津崎 真一 初版
 */
public class MURESendBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MURESendBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * コンテキストにマッピングする際のキーです。
     */
    public static final String MESSAGE_KEY = "MURESendBO";

    /**
     * ＭＵＲＥ接続設定電文送信可否フラグです。
     */
    private MURESendFlg mureSendFlg = MURESendFlg.NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MURESendBO() {
    }

    /**
     * <p>[概 要]ＭＵＲＥ接続設定電文送信可否フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＭＵＲＥ接続設定電文送信可否フラグ。
     */
    public MURESendFlg getSendFlg() {
        return mureSendFlg;
    }

    /**
     * <p>[概 要]ＭＵＲＥ接続設定電文送信可否フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSendFlg ＭＵＲＥ接続設定電文送信可否フラグ
     */
    public void setSendFlg(MURESendFlg newSendFlg) {
        this.mureSendFlg = newSendFlg;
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
        sb.append("ＭＵＲＥ接続設定電文送信可否フラグ = [");
        sb.append(mureSendFlg);
        sb.append("]");

        return new String(sb);

    }
}
