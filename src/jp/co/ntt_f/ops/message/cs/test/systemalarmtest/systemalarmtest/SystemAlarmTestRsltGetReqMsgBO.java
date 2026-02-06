package jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest;

import java.sql.Timestamp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;


/**
 * <p>[概 要] システム警報試験結果取得要求電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/4/7 CWK2-0084 SI4 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 * @author 2006/4/7 藤本 薫 CWK2-0084 SI4 項目追加
 */
public final class SystemAlarmTestRsltGetReqMsgBO extends AbstractSystemAlarmTestRequestMsgBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SystemAlarmTestRsltGetReqMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 情報転送装置ＩＤです。
     */
    private String xferId = null;

    /**
     * 試験要求開始日時です。
     */
    private Timestamp sikenYokyuDt = null;

    /**
     * 起動タイミングです。
     */
    private int kidoTiming = NullValueConstants.INT_NULL;

    /**
     * 新Ｂ系接続有無です。
     */
    private int nblineFlg = NullValueConstants.INT_NULL;

    /**
     * 試験結果Ｂ系ＣＤです。
     */
    private int sikenkbCd = NullValueConstants.INT_NULL;

    // CWK2-0084 SI4 追加開始
    /**
     * システム警報試験管理IDです。
     */
    private long sytskId = NullValueConstants.LONG_NULL;
    // CWK2-0084 SI4 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     */
    public SystemAlarmTestRsltGetReqMsgBO() {

    }


    /**
     * <p>[概 要] 情報転送装置ＩＤを返します。</p>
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
     * <p>[概 要] 試験要求開始日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 試験要求開始日時
     */
    public Timestamp getSikenYokyuDt() {
        return sikenYokyuDt;
    }


    /**
     * <p>[概 要] 試験要求開始日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSikenYokyuDt 試験要求開始日時
     */
    public void setSikenYokyuDt(Timestamp newSikenYokyuDt) {
        sikenYokyuDt = newSikenYokyuDt;
    }


    /**
     * <p>[概 要] 起動タイミングを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 起動タイミング
     */
    public int getKidoTiming() {
        return kidoTiming;
    }


    /**
     * <p>[概 要] 起動タイミングを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKidoTiming 起動タイミング
     */
    public void setKidoTiming(int newKidoTiming) {

        kidoTiming = newKidoTiming;
    }


    /**
     * <p>[概 要] 新Ｂ系接続有無を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新Ｂ系接続有無
     */
    public int getNblineFlg() {
        return nblineFlg;
    }


    /**
     * <p>[概 要] 新Ｂ系接続有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNblineFlg 新Ｂ系接続有無
     */
    public void setNblineFlg(int newNblineFlg) {
        nblineFlg = newNblineFlg;
    }


    /**
     * <p>[概 要] 試験結果Ｂ系ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 試験結果Ｂ系ＣＤ
     */
    public int getSikenkbCd() {
        return sikenkbCd;
    }


    /**
     * <p>[概 要] 試験結果Ｂ系ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSikenkbCd 試験結果Ｂ系ＣＤ
     */
    public void setSikenkbCd(int newSikenkbCd) {
        sikenkbCd = newSikenkbCd;
    }


    /**
     * <p>[概 要] システム警報試験管理IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0084 SI4対応により追加。</p>
     * @return システム警報試験管理ID
     */
    public long getSytskId() {
        return sytskId;
    }


    /**
     * <p>[概 要] システム警報試験管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0084 SI4対応により追加。</p>
     * @param newSytskId システム警報試験管理ID
     */
    public void setSytskId(long newSytskId) {
        sytskId = newSytskId;
    }

    /**
     * <p>[概 要] システム警報試験結果取得応答電文のインスタンスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return システム警報試験結果取得応答電文
     */
    public AbstractSystemAlarmTestResponseMsgBO getResponseMessage() {

        return new SystemAlarmTestRsltGetReplyMsgBO(this);
    }


    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] "name = value, name = value, ..." の書式で全てのパラメータの内容を
     *            書式編集した文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer(super.toString());
        sb.append(", xferId = ");
        sb.append(xferId);
        sb.append(", sikenYokyuDt = ");
        sb.append(sikenYokyuDt);
        sb.append(", kidoTiming = ");
        sb.append(kidoTiming);
        sb.append(", nblineFlg = ");
        sb.append(nblineFlg);
        sb.append(", sikenkbCd = ");
        sb.append(sikenkbCd);
        // CWK2-0084 SI4 追加開始
        sb.append(", sytskId = ");
        sb.append(sytskId);
        // CWK2-0084 SI4 追加終了

        return sb.toString();
    }

}

/*
 * $Log: SystemAlarmTestRsltGetReqMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */