package jp.co.ntt_f.ops.message.cs.support.supportcontact.telcontactepc;

import java.sql.Timestamp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 電話連絡（電力会社）の詳細データBOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/05/20 CWK2-0145 SI4 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 柳 立川
 * @author 2006/05/20 辻本 雅章 CWK2-0145 SI4
 */
public class TelContactEPCDataBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TelContactEPCDataBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    // CWK2-0145 SI4 修正開始（追加）
    /**
     * コンテキスト情報にこのリクエスト情報を格納する時のキー値です。
     */
    public static final String CONTEXT_KEY = "TelContactEPCDataBO";
    // CWK2-0145 SI4 修正終了

    /**
     * 警報IDです。
     */
    private long keihoId = NullValueConstants.LONG_NULL;

    /**
     * 対応基本IDです。
     */
    private long taiouId = NullValueConstants.LONG_NULL;

    /**
     * ビルIDです。
     */
    private String billId = null;

    /**
     * ビル名称です。
     */
    private String billNm = null;

    /**
     * ビル名称（混在）です。
     */
    private String billTaNm = null;

    /**
     * ビルランクCDです。
     */
    private int blRankCd = NullValueConstants.INT_NULL;

    /**
     * ビルランク名称です。
     */
    private String blRankNm = null;

    /**
     * 停電原因コードです。
     */
    private int tidenGeinCd = NullValueConstants.INT_NULL;

    /**
     * 停電原因です。
     */
    private String tidenGein = null;

    /**
     * 連絡結果です。
     */
    private String renrakuKeka = null;

    /**
     * 連絡結果コードです。
     */
    private int renrakuKekaCd = NullValueConstants.INT_NULL;

    /**
     * NG要因です。
     */
    private String ngYouin = null;

    /**
     * NG要因名称です。
     */
    private String ngYouinNm = null;

    /**
     * 連絡日時です。
     */
    private Timestamp renrakuDt;

    /**
     * 連絡内容です。
     */
    private String renrakuNaiyo = null;

    /**
     * 連絡者です。
     */
    private String renRakuSya = null;

    /**
     * 連絡相手先です。
     */
    private String renRakuAiteNm = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TelContactEPCDataBO() {
        super();
    }

    /**
     * <p>[概 要] 対応基本IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応基本ID
     */
    public long getTaiouId() {
        return taiouId;
    }

    /**
     * <p>[概 要] 対応基本IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouId 対応基本ID
     */
    public void setTaiouId(long newTaiouId) {
        taiouId = newTaiouId;
    }

    /**
     * <p>[概 要] 警報IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報ID
     */
    public long getKeihoId() {
        return keihoId;
    }

    /**
     * <p>[概 要] 警報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoId 警報ID
     */
    public void setKeihoId(long newKeihoId) {
        keihoId = newKeihoId;
    }

    /**
     * <p>[概 要] ビルIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルID
     */
    public String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルID
     */
    public void setBillId(String newBillId) {
        billId = newBillId;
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
     * <p>[概 要] ビル名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillNm ビル名称
     */
    public void setBillNm(String newBillNm) {
        billNm = newBillNm;
    }

    /**
     * <p>[概 要] ビル名称（混在）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル名称（混在）
     */
    public String getBillTaNm() {
        return billTaNm;
    }

    /**
     * <p>[概 要] ビル名称（混在）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillTaNm ビル名称（混在）
     */
    public void setBillTaNm(String newBillTaNm) {
        billTaNm = newBillTaNm;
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
     * <p>[概 要] ビルランクCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBlRankCd ビルランクCD
     */
    public void setBlRankCd(int newBlRankCd) {
        blRankCd = newBlRankCd;
    }

    /**
     * <p>[概 要] ビルランク名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランク名称
     */
    public String getBlRankNm() {
        return blRankNm;
    }

    /**
     * <p>[概 要] ビルランク名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBlRankNm ビルランク名称
     */
    public void setBlRankNm(String newBlRankNm) {
        blRankNm = newBlRankNm;
    }

    /**
     * <p>[概 要] 停電原因を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電原因
     */
    public String getTidenGein() {
        return tidenGein;
    }

    /**
     * <p>[概 要] 停電原因を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTidenGein 停電原因
     */
    public void setTidenGein(String newTidenGein) {
        tidenGein = newTidenGein;
    }

    /**
     * <p>[概 要] 停電原因コードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電原因コード
     */
    public int getTidenGeinCd() {
        return tidenGeinCd;
    }

    /**
     * <p>[概 要] 停電原因コードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTidenGeinCd 停電原因コード
     */
    public void setTidenGeinCd(int newTidenGeinCd) {
        tidenGeinCd = newTidenGeinCd;
    }

    /**
     * <p>[概 要] 連絡結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡結果
     */
    public String getRenrakuKeka() {
        return renrakuKeka;
    }

    /**
     * <p>[概 要] 連絡結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newgetRenrakuKeka 連絡結果
     */
    public void setRenrakuKeka(String newgetRenrakuKeka) {
        renrakuKeka = newgetRenrakuKeka;
    }

    /**
     * <p>[概 要] 連絡結果コードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡結果コード
     */
    public int getRenrakuKekaCd() {
        return renrakuKekaCd;
    }

    /**
     * <p>[概 要] 連絡結果コードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newgetRenrakuKekaCd 連絡結果コード
     */
    public void setRenrakuKekaCd(int newgetRenrakuKekaCd) {
        renrakuKekaCd = newgetRenrakuKekaCd;
    }

    /**
     * <p>[概 要] NG要因を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return NG要因
     */
    public String getNgYouin() {
        return ngYouin;
    }

    /**
     * <p>[概 要] NG要因を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNgYouin NG要因
     */
    public void setNgYouin(String newNgYouin) {
        ngYouin = newNgYouin;
    }

    /**
     * <p>[概 要] NG要因名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return NG要因名称
     */
    public String getNgYouinNm() {
        return ngYouinNm;
    }

    /**
     * <p>[概 要] NG要因名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNgYouinNm NG要因名称
     */
    public void setNgYouinNm(String newNgYouinNm) {
        ngYouinNm = newNgYouinNm;
    }

    /**
     * <p>[概 要] 連絡日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡日時
     */
    public Timestamp getRenrakuDt() {
        return renrakuDt;
    }

    /**
     * <p>[概 要] 連絡日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakuDt 連絡日時
     */
    public void setRenrakuDt(Timestamp newRenrakuDt) {
        renrakuDt = newRenrakuDt;
    }

    /**
     * <p>[概 要] 連絡内容を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡内容
     */
    public String getRenrakuNaiyo() {
        return renrakuNaiyo;
    }

    /**
     * <p>[概 要] 連絡内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakuNaiyo 連絡内容
     */
    public void setRenrakuNaiyo(String newRenrakuNaiyo) {
        renrakuNaiyo = newRenrakuNaiyo;
    }

    /**
     * <p>[概 要] 連絡者を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡者
     */
    public String getRenrakuSya() {
        return renRakuSya;
    }

    /**
     * <p>[概 要] 連絡者を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakuSya 連絡者
     */
    public void setRenrakuSya(String newRenrakuSya) {
        renRakuSya = newRenrakuSya;
    }

    /**
     * <p>[概 要] 連絡相手先を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡相手先
     */
    public String getRenrakuAiteNm() {
        return renRakuAiteNm;
    }

    /**
     * <p>[概 要] 連絡相手先を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakuAiteNm 連絡相手先
     */
    public void setRenrakuAiteNm(String newRenrakuAiteNm) {
        renRakuAiteNm = newRenrakuAiteNm;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        sb.append(", taiouId = ");
        sb.append(taiouId);
        sb.append(", keihoId = ");
        sb.append(keihoId);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", billNm = ");
        sb.append(billNm);
        sb.append(", tidenGein = ");
        sb.append(tidenGein);
        sb.append(", tidenGeinCd = ");
        sb.append(tidenGeinCd);
        sb.append(", renrakuKeka = ");
        sb.append(renrakuKeka);
        sb.append(", renrakuKekaCd = ");
        sb.append(renrakuKekaCd);
        sb.append(", renrakuNaiyo = ");
        sb.append(renrakuNaiyo);
        sb.append(", renrakuDt = ");
        sb.append(renrakuDt);
        return sb.toString();
    }
}

/*
 * $Log: TelContactEPCDataBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
