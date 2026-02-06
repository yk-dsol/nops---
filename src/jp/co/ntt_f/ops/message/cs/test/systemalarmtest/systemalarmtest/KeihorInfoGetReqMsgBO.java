package jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest;

/**
 * <p>[概 要] 警報履歴情報取得要求電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/11/08 v3_1-56 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/11/08 原口 雅則 初版
 */
public class KeihorInfoGetReqMsgBO extends AbstractSystemAlarmTestRequestMsgBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KeihorInfoGetReqMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 情報転送装置ＩＤです。
     */
    private String xferId = null;

    /**
     * 簡易ＲＥＩＤです。
     */
    private String kanniReId = null;

    /**
     * 検索用日付です。
     */
    private String srchDate = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public KeihorInfoGetReqMsgBO() {
    }

    /**
     * <p>[概 要] 情報転送装置ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置ＩＤ
     */
    public String getXferId() {
        return xferId;
    }

    /**
     * <p>[概 要] 情報転送装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newXferId 情報転送装置ＩＤ
     */
    public void setXferId(String newXferId) {
        xferId = newXferId;
    }

    /**
     * <p>[概 要] 簡易ＲＥＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易ＲＥＩＤ
     */
    public String getKanniReId() {
        return kanniReId;
    }

    /**
     * <p>[概 要] 簡易ＲＥＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKanniReId 簡易ＲＥＩＤ
     */
    public void setKanniReId(String newKanniReId) {
        kanniReId = newKanniReId;
    }

    /**
     * <p>[概 要] 検索用日付を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検索用日付
     */
    public String getSrchDate() {
        return srchDate;
    }

    /**
     * <p>[概 要] 検索用日付を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSrchDate 検索用日付
     */
    public void setSrchDate(String newSrchDate) {
        srchDate = newSrchDate;
    }

    /**
     * <p>[概 要] 警報履歴情報取得応答電文のインスタンスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報履歴情報取得応答電文
     */
    public AbstractSystemAlarmTestResponseMsgBO getResponseMessage() {

        return new KeihorInfoGetReplyMsgBO(this);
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
        sb.append(", xferId = ");
        sb.append(xferId);
        sb.append(", kanniReId = ");
        sb.append(kanniReId);
        sb.append(", srchDate = ");
        sb.append(srchDate);

        return sb.toString();
    }
}

/*
 * $Log: KeihorInfoGetReqMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
