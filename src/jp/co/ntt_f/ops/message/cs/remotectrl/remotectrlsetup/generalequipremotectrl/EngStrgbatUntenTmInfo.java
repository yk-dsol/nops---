package jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] エンジン・蓄電池運転時間情報です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>[履 歴] 2006/06/19 CWK2-0184PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 * @author 2006/06/19 伊藤正顕 CWK2-0184 PT2 故障改修
 */
public final class EngStrgbatUntenTmInfo implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EngStrgbatUntenTmInfo.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * エンジン･蓄電池CDです。
     */
    private String engbatsbtCd = null;

    /**
     * 装置状態です。
     */
    private int souchiCond = NullValueConstants.INT_NULL;

    /**
     * 運転時間（残時間）(ミリ秒)です。
     */
    private long dateDiff = NullValueConstants.LONG_NULL;

    /**
     * 運転可能初期時間(分)です。
     */
    private int untenImTm = NullValueConstants.INT_NULL;

    /**
     * 時間名称です。
     */
    private String timeNm = null;

    /**
     * 算出不能名称です。
     */
    private String calculateImpNm = null;

    //CWK2-0184PT2 追加開始
    /**
     * 警報IDです。
     */
    private long keihoId = NullValueConstants.LONG_NULL;
    //CWK2-0184PT2 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EngStrgbatUntenTmInfo() {

    }


    /**
     * <p>[概 要] エンジン･蓄電池CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エンジン･蓄電池CD
     */
    public String getEngbatsbtCd() {

        return engbatsbtCd;
    }


    /**
     * <p>[概 要] エンジン･蓄電池CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEngbatsbtCd エンジン･蓄電池CD
     */
    public void setEngbatsbtCd(String newEngbatsbtCd) {

        engbatsbtCd = newEngbatsbtCd;
    }


    /**
     * <p>[概 要] 運転可能初期時間(分)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転可能初期時間(分)
     */
    public int getUntenImTm() {

        return untenImTm;
    }


    /**
     * <p>[概 要] 運転可能初期時間(分)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUntenImTm 運転可能初期時間(分)
     */
    public void setUntenImTm(int newUntenImTm) {

        untenImTm = newUntenImTm;
    }


    /**
     * <p>[概 要] 運転時間（残時間）(ミリ秒)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転時間（残時間）(ミリ秒)
     */
    public long getDateDiff() {

        return dateDiff;
    }


    /**
     * <p>[概 要] 運転時間（残時間）(ミリ秒)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDateDiff 運転時間（残時間）(ミリ秒)
     */
    public void setDateDiff(long newDateDiff) {

        dateDiff = newDateDiff;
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
    public String getCalculateImpNm() {

        return calculateImpNm;
    }


    /**
     * <p>[概 要] 算出不能名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCalculateImpNm 算出不能名称
     */
    public void setCalculateImpNm(String newCalculateImpNm) {

        calculateImpNm = newCalculateImpNm;
    }


    /**
     * <p>[概 要] 警報IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <P>[履 歴] CWK2-0184PT2 対応により追加。</p>
     * @return 警報ID
     */
    public long getKeihoId() {

        return keihoId;
    }


    /**
     * <p>[概 要] 警報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。
     * <P>[履 歴] CWK2-0184PT2 対応により追加。</p>
     * @param newKeihoId 警報ID
     */
    public void setKeihoId(long newKeihoId) {

        keihoId = newKeihoId;
    }


    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param index インデックス
     * @return 文字列
     */
    public String toString(int index) {

        StringBuffer sb = new StringBuffer();
        sb.append("engbatsbtCd[" + index + "] = ");
        sb.append(engbatsbtCd);
        sb.append(", souchiCond[" + index + "] = ");
        sb.append(souchiCond);
        sb.append(", dateDiff[" + index + "] = ");
        sb.append(dateDiff);
        sb.append(", untenImTm[" + index + "] = ");
        sb.append(untenImTm);
        sb.append(", timeNm[" + index + "] = ");
        sb.append(timeNm);
        sb.append(", calculateImpNm[" + index + "] = ");
        sb.append(calculateImpNm);
        //CWK2-0184PT2 追加開始
        sb.append(", keihoId[" + index + "] = ");
        sb.append(keihoId);
        //CWK2-0184PT2 追加終了
        return sb.toString();
    }

}

/*
 * $Log: EngStrgbatUntenTmInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

