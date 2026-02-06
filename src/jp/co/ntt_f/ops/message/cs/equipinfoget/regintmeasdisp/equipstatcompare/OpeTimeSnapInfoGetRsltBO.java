package jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.equipstatcompare;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 運転時間スナップ情報取得条件格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 */
public final class OpeTimeSnapInfoGetRsltBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeTimeSnapInfoGetRsltBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * 比較元･エンジン･蓄電池CDです。
     */
    private String motEngbatsbtCd;

    /**
     * 比較元･装置状態です。
     */
    private int motSouchiCond = NullValueConstants.INT_NULL;

    /**
     * 比較元･運転可能時間です。
     */
    private int motUntenTm = NullValueConstants.INT_NULL;

    /**
     * 比較元･運転可能初期時間(分)です。
     */
    private int motUntenImTm = NullValueConstants.INT_NULL;

    /**
     * 比較元･運転時間名称です。
     */
    private String motUntenTmNm;

    /**
     * 比較元･算出不能名称です。
     */
    private String motCalcFunoNm;

    /**
     * 比較先･エンジン･蓄電池CDです。
     */
    private String sakEngbatsbtCd;

    /**
     * 比較先･装置状態です。
     */
    private int sakSouchiCond = NullValueConstants.INT_NULL;

    /**
     * 比較先･運転可能時間です。
     */
    private int sakUntenTm = NullValueConstants.INT_NULL;

    /**
     * 比較先･運転可能初期時間(分)です。
     */
    private int sakUntenImTm = NullValueConstants.INT_NULL;

    /**
     * 比較先･運転時間名称です。
     */
    private String sakUntenTmNm;

    /**
     * 比較先･算出不能名称です。
     */
    private String sakCalcFunoNm;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpeTimeSnapInfoGetRsltBO() {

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
     * <p>[概 要] 比較元･エンジン･蓄電池CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較元･エンジン･蓄電池CD
     */
    public String getMotEngbatsbtCd() {
        return motEngbatsbtCd;
    }

    /**
     * <p>[概 要] 比較元･エンジン･蓄電池CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMotEngbatsbtCd 比較元･エンジン･蓄電池CD
     */
    public void setMotEngbatsbtCd(String newMotEngbatsbtCd) {
        motEngbatsbtCd = newMotEngbatsbtCd;
    }

    /**
     * <p>[概 要] 比較元･装置状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較元･装置状態
     */
    public int getMotSouchiCond() {
        return motSouchiCond;
    }

    /**
     * <p>[概 要] 比較元･装置状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMotSouchiCond 比較元･装置状態
     */
    public void setMotSouchiCond(int newMotSouchiCond) {
        motSouchiCond = newMotSouchiCond;
    }

    /**
     * <p>[概 要] 比較元･運転可能時間を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較元･運転可能時間
     */
    public int getMotUntenTm() {
        return motUntenTm;
    }

    /**
     * <p>[概 要] 比較元･運転可能時間を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMotUntenTm 比較元･運転可能時間
     */
    public void setMotUntenTm(int newMotUntenTm) {
        motUntenTm = newMotUntenTm;
    }

    /**
     * <p>[概 要] 比較元･運転可能初期時間(分)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較元･運転可能初期時間(分)
     */
    public int getMotUntenImTm() {
        return motUntenImTm;
    }

    /**
     * <p>[概 要] 比較元･運転可能初期時間(分)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMotUntenImTm 比較元･運転可能初期時間(分)
     */
    public void setMotUntenImTm(int newMotUntenImTm) {
        motUntenImTm = newMotUntenImTm;
    }

    /**
     * <p>[概 要] 比較元･運転時間名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較元･運転時間名称
     */
    public String getMotUntenTmNm() {
        return motUntenTmNm;
    }

    /**
     * <p>[概 要] 比較元･運転時間名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMotUntenTmNm 比較元･運転時間名称
     */
    public void setMotUntenTmNm(String newMotUntenTmNm) {
        motUntenTmNm = newMotUntenTmNm;
    }

    /**
     * <p>[概 要] 比較元･算出不能名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較元･算出不能名称
     */
    public String getMotCalcFunoNm() {
        return motCalcFunoNm;
    }

    /**
     * <p>[概 要] 比較元･算出不能名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMotCalcFunoNm 比較元･算出不能名称
     */
    public void setMotCalcFunoNm(String newMotCalcFunoNm) {
        motCalcFunoNm = newMotCalcFunoNm;
    }

    /**
     * <p>[概 要] 比較先･エンジン･蓄電池CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較先･エンジン･蓄電池CD
     */
    public String getSakEngbatsbtCd() {
        return sakEngbatsbtCd;
    }

    /**
     * <p>[概 要] 比較先･エンジン･蓄電池CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSakEngbatsbtCd 比較先･エンジン･蓄電池CD
     */
    public void setSakEngbatsbtCd(String newSakEngbatsbtCd) {
        sakEngbatsbtCd = newSakEngbatsbtCd;
    }

    /**
     * <p>[概 要] 比較先･装置状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較先･装置状態
     */
    public int getSakSouchiCond() {
        return sakSouchiCond;
    }

    /**
     * <p>[概 要] 比較先･装置状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSakSouchiCond 比較先･装置状態
     */
    public void setSakSouchiCond(int newSakSouchiCond) {
        sakSouchiCond = newSakSouchiCond;
    }

    /**
     * <p>[概 要] 比較先･運転可能時間を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較先･運転可能時間
     */
    public int getSakUntenTm() {
        return sakUntenTm;
    }

    /**
     * <p>[概 要] 比較先･運転可能時間を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSakUntenTm 比較先･運転可能時間
     */
    public void setSakUntenTm(int newSakUntenTm) {
        sakUntenTm = newSakUntenTm;
    }

    /**
     * <p>[概 要] 比較先･運転可能初期時間(分)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較先･運転可能初期時間(分)
     */
    public int getSakUntenImTm() {
        return sakUntenImTm;
    }

    /**
     * <p>[概 要] 比較先･運転可能初期時間(分)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSakUntenImTm 比較先･運転可能初期時間(分)
     */
    public void setSakUntenImTm(int newSakUntenImTm) {
        sakUntenImTm = newSakUntenImTm;
    }

    /**
     * <p>[概 要] 比較先･運転時間名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較先･運転時間名称
     */
    public String getSakUntenTmNm() {
        return sakUntenTmNm;
    }

    /**
     * <p>[概 要] 比較先･運転時間名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSakUntenTmNm 比較先･運転時間名称
     */
    public void setSakUntenTmNm(String newSakUntenTmNm) {
        sakUntenTmNm = newSakUntenTmNm;
    }

    /**
     * <p>[概 要] 比較先･算出不能名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較先･算出不能名称
     */
    public String getSakCalcFunoNm() {
        return sakCalcFunoNm;
    }

    /**
     * <p>[概 要] 比較先･算出不能名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSakCalcFunoNm 比較先･算出不能名称
     */
    public void setSakCalcFunoNm(String newSakCalcFunoNm) {
        sakCalcFunoNm = newSakCalcFunoNm;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("{");
        sb.append("sotiId = ");
        sb.append(sotiId);
        sb.append(", motEngbatsbtCd = ");
        sb.append(motEngbatsbtCd);
        sb.append(", motSouchiCond = ");
        sb.append(motSouchiCond);
        sb.append(", motUntenTm = ");
        sb.append(motUntenTm);
        sb.append(", motUntenImTm = ");
        sb.append(motUntenImTm);
        sb.append(", motUntenTmNm = ");
        sb.append(motUntenTmNm);
        sb.append(", motCalcFunoNm = ");
        sb.append(motCalcFunoNm);
        sb.append(", sakEngbatsbtCd = ");
        sb.append(sakEngbatsbtCd);
        sb.append(", sakSouchiCond = ");
        sb.append(sakSouchiCond);
        sb.append(", sakUntenTm = ");
        sb.append(sakUntenTm);
        sb.append(", sakUntenImTm = ");
        sb.append(sakUntenImTm);
        sb.append(", sakUntenTmNm = ");
        sb.append(sakUntenTmNm);
        sb.append(", sakCalcFunoNm = ");
        sb.append(sakCalcFunoNm);
        sb.append("}");

        return sb.toString();
    }
}

/*
 * $Log: OpeTimeSnapInfoGetRsltBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
