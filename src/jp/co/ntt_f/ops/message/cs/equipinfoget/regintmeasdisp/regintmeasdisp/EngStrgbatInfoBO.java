package jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] エンジン・蓄電池情報です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/19 CWK2-0136PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2006/06/19 伊藤正顕 CWK2-0136PT2 故障改修
 */
public class EngStrgbatInfoBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EngStrgbatInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * エンジン･蓄電池CD(上1桁)です。
     */
    private String engbatsbtCd;

    /**
     * 装置状態です。
     */
    private int souchiCond = NullValueConstants.INT_NULL;

    /**
     * 運転可能時間です。
     */
    private long untenTm = NullValueConstants.LONG_NULL;

    /**
     * 減算前時間です。
     */
    private int beforeSubtractTime = NullValueConstants.INT_NULL;

    /**
     * 時間名称です。
     */
    private String timeNm;

    /**
     * 算出不能名称です。
     */
    private String notComputableNm;

    //CWK2-0136PT2 追加開始
    /**
     * 警報IDです。
     */
    private long keihoId = NullValueConstants.LONG_NULL;
    //CWK2-0136PT2 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EngStrgbatInfoBO() {

    }


    /**
     * <p>[概 要] 監視装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ID
     */
    public String getSotiId() {

        return sotiId;
    }


    /**
     * <p>[概 要] 監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ID
     */
    public void setSotiId(String newSotiId) {

        sotiId = newSotiId;
    }


    /**
     * <p>[概 要] エンジン･蓄電池CD(上1桁)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エンジン･蓄電池CD(上1桁)
     */
    public String getEngbatsbtCd() {

        return engbatsbtCd;
    }


    /**
     * <p>[概 要] エンジン･蓄電池CD(上1桁)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEngbatsbtCd エンジン･蓄電池CD(上1桁)
     */
    public void setEngbatsbtCd(String newEngbatsbtCd) {

        engbatsbtCd = newEngbatsbtCd;
    }


    /**
     * <p>[概 要] 装置状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置状態
     */
    public int getSouchiCond() {

        return souchiCond;
    }


    /**
     * <p>[概 要] 装置状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSouchiCond 装置状態
     */
    public void setSouchiCond(int newSouchiCond) {

        souchiCond = newSouchiCond;
    }


    /**
     * <p>[概 要] 運転可能時間を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転可能時間
     */
    public long getUntenTm() {
        return untenTm;
    }


    /**
     * <p>[概 要] 運転可能時間を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUntenTm 運転可能時間
     */
    public void setUntenTm(long newUntenTm) {
        untenTm = newUntenTm;
    }


    /**
     * <p>[概 要] 減算前時間を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 減算前時間
     */
    public int getBeforeSubtractTime() {
        return beforeSubtractTime;
    }


    /**
     * <p>[概 要] 減算前時間を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBeforeSubtractTime 減算前時間
     */
    public void setBeforeSubtractTime(int newBeforeSubtractTime) {

        beforeSubtractTime = newBeforeSubtractTime;

    }


    /**
     * <p>[概 要] 時間名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間名称
     */
    public String getTimeNm() {

        return timeNm;
    }


    /**
     * <p>[概 要] 時間名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTimeNm 時間名称
     */
    public void setTimeNm(String newTimeNm) {

        timeNm = newTimeNm;
    }


    /**
     * <p>[概 要] 算出不能名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 算出不能名称
     */
    public String getNotComputableNm() {

        return notComputableNm;
    }


    /**
     * <p>[概 要] 算出不能名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNotComputableNm 算出不能名称
     */
    public void setNotComputableNm(String newNotComputableNm) {

        notComputableNm = newNotComputableNm;
    }


    /**
     * <p>[概 要] 警報IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <P>[履 歴] CWK2-0136PT2 対応により追加。</p>
     * @return 警報ID
     */
    public long getKeihoId() {

        return keihoId;
    }


    /**
     * <p>[概 要] 警報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。
     * <P>[履 歴] CWK2-0136PT2 対応により追加。</p>
     * @param newKeihoId 警報ID
     */
    public void setKeihoId(long newKeihoId) {

        keihoId = newKeihoId;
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
        sb.append("sotiId = ");
        sb.append(sotiId);
        sb.append(", engbatsbtCd = ");
        sb.append(engbatsbtCd);
        sb.append(", souchiCond = ");
        sb.append(souchiCond);
        sb.append(", untenTm = ");
        sb.append(untenTm);
        sb.append(", beforeSubtractTime = ");
        sb.append(beforeSubtractTime);
        sb.append(", timeNm = ");
        sb.append(timeNm);
        sb.append(", notComputableNm = ");
        sb.append(notComputableNm);
        //CWK2-0136PT2 追加開始
        sb.append(", keihoId = ");
        sb.append(keihoId);
        //CWK2-0136PT2 追加終了

        return sb.toString();

    }
}

/*
 * $Log: EngStrgbatInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */