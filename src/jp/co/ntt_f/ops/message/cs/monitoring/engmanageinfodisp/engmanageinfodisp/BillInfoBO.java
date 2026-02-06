package jp.co.ntt_f.ops.message.cs.monitoring.engmanageinfodisp.engmanageinfodisp;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ＥＮＧ管理情報結果電文のためのクラスです。</p>
 * <p>[詳 細] ＥＮＧ管理情報の結果のメインとなる検索をアシストするクラスです。
 *            ＥＮＧ管理情報の結果がこのクラスを通じてクライアント側へ返されます。</p>
 * <p>[備 考] ＣＳ送信、受信クラスから呼び出されます。
 *            ＢＣ、ＤＡＯクラスから呼び出されます。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 */
public class BillInfoBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BillInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ビル名称です。
     */
    private String billNm;

    /**
     * ビル読み仮名です。
     */
    private String billNmKana;

    /**
     * ビルランクCDです。
     */
    private int blRankCd;

    /**
     * ビルランクです。
     */
    private String sBlRankCd;

    /**
     * 資産管理会社CDです。
     */
    private int sisnkaiCd;

    /**
     * 資産管理会社名称です。
     */
    private String sisnKaiCdBill;

    /**
     * エンジン有無です。
     */
    private int enginFlg;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BillInfoBO() {
    }

    /**
     * <p>[概 要] ビル名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillNm ビル名称
     */
    public void setBillNm(String newBillNm) {
        billNm = newBillNm;
    }

    /**
     * <p>[概 要] ビル読み仮名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillNmKana ビル読み仮名
     */
    public void setBillNmKana(String newBillNmKana) {
        billNmKana = newBillNmKana;
    }

    /**
     * <p>[概 要] ビルランクCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBlRankCd ビルランクCD
     */
    public void setBlRankCd(int newBlRankCd) {
        blRankCd = newBlRankCd;
    }

    /**
     * <p>[概 要] ビルランクを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSBlRankCd ビルランク
     */
    public void setSBlRankCd(String newSBlRankCd) {
        sBlRankCd = newSBlRankCd;
    }

    /**
     * <p>[概 要] 資産管理会社CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiCd 資産管理会社CD
     */
    public void setSisnkaiCd(int newSisnkaiCd) {
        sisnkaiCd = newSisnkaiCd;
    }

    /**
     * <p>[概 要] 資産管理会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnKaiCdBill 資産管理会社名称（ビル）
     */
    public void setSisnKaiCdBill(String newSisnKaiCdBill) {
        sisnKaiCdBill = newSisnKaiCdBill;
    }

    /**
     * <p>[概 要] エンジン有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEnginFlg エンジン有無
     */
    public void setEnginFlg(int newEnginFlg) {
        enginFlg = newEnginFlg;
    }

    /**
     * <p>[概 要] ビル名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル名称
     */
    public String getBillNm() {
        return billNm;
    }

    /**
     * <p>[概 要] ビル読み仮名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル読み仮名
     */
    public String getBillNmKana() {
        return billNmKana;
    }

    /**
     * <p>[概 要] ビルランクCDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランクCD
     */
    public int getBlRankCd() {
        return blRankCd;
    }

    /**
     * <p>[概 要] ビルランクを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランク
     */
    public String getSBlRankCd() {
        return sBlRankCd;
    }

    /**
     * <p>[概 要] 資産管理会社CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社CD
     */
    public int getSisnkaiCd() {
        return sisnkaiCd;
    }

    /**
     * <p>[概 要] 資産管理会社名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社名称（ビル）
     */
    public String getSisnKaiCdBill() {
        return sisnKaiCdBill;
    }

    /**
     * <p>[概 要] エンジン有無を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エンジン有無
     */
    public int getEnginFlg() {
        return enginFlg;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("billNm = ");
        sb.append(billNm);
        sb.append(", billNmKana = ");
        sb.append(billNmKana);
        sb.append(", blRankCd = ");
        sb.append(blRankCd);
        sb.append(", sBlRankCd = ");
        sb.append(sBlRankCd);
        sb.append(", sisnkaiCd = ");
        sb.append(sisnkaiCd);
        sb.append(", sisnKaiCdBill = ");
        sb.append(sisnKaiCdBill);
        sb.append(", enginFlg = ");
        sb.append(enginFlg);

        return sb.toString();
    }
}

/*
 * $Log: BillInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
