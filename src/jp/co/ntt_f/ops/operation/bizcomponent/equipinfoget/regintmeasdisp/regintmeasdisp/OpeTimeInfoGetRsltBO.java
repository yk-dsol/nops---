package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdisp;

import java.sql.Timestamp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 運転時間情報取得結果格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/19 CWK2-0136PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/06/19 伊藤正顕 CWK2-0136PT2 故障改修
 */
public class OpeTimeInfoGetRsltBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeTimeInfoGetRsltBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * エンジン･蓄電池CDです。
     */
    private String engbatsbtCd;

    /**
     * 装置状態です。
     */
    private int souchiCond = NullValueConstants.INT_NULL;

    /**
     * 運転可能日時です。
     */
    private Timestamp untenDt;

    /**
     * 運転可能初期時間(分)です。
     */
    private int untenImTm = NullValueConstants.INT_NULL;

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
    public OpeTimeInfoGetRsltBO() {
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
     * <p>[概 要] 運転可能日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転可能日時
     */
    public Timestamp getUntenDt() {
        return untenDt;
    }

    /**
     * <p>[概 要] 運転可能日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUntenDt 運転可能日時
     */
    public void setUntenDt(Timestamp newUntenDt) {
        untenDt = newUntenDt;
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
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("sotiId = ");
        sb.append(sotiId);
        sb.append(", engbatsbtCd = ");
        sb.append(engbatsbtCd);
        sb.append(", souchiCond = ");
        sb.append(souchiCond);
        sb.append(", untenDt = ");
        sb.append(untenDt);
        sb.append(", untenImTm = ");
        sb.append(untenImTm);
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
 * $Log: OpeTimeInfoGetRsltBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */