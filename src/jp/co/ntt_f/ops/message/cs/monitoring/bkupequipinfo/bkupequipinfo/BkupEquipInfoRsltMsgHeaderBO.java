package jp.co.ntt_f.ops.message.cs.monitoring.bkupequipinfo.bkupequipinfo;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;

/**
 * <p>[概 要] Ｂ系装置情報要求電文処理のためのクラスです。</p>
 * <p>[詳 細] Ｂ系装置情報のメインとなる検索をアシストするクラスです。</p>
 * <p>[備 考] ＣＳ送信、受信クラスから呼び出されます。
 *            ＢＣ、ＤＡＯクラスから呼び出されます。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 */
public class BkupEquipInfoRsltMsgHeaderBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BkupEquipInfoRsltMsgHeaderBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 設置フロア名称です。
     */
    private String floorNm;

    /**
     * 機器品名CDです。
     */
    private String kikiCd;

    /**
     * 監視装置名称（共有）です。
     */
    private String kanniReCnm;

    /**
     * 監視装置名称（個別）です。
     */
    private String kanniReKnm;

    /**
     * 号器です。
     */
    private String goki;

    /**
     * ビルＩＤです。
     */
    private String billId;

    /**
     * ビル名称です。
     */
    private String billNm;

    /**
     * ビルランクCDです。
     */
    private int blRankCd;

    /**
     * ビルランクです。
     */
    private String sBlRankCd;

    /**
     * 資産管理会社名称（ビル）です。
     */
    private String sisnKaiCdBill;

    /**
     * 資産管理会社名称（設備）です。
     */
    private String sisnKaiCdSetu;

    /**
     * 資産管理会社CDです。
     */
    private int sisnkaiCd;

    /**
     * 情報転送装置ＩＤです。
     */
    private String xferId;

    /**
     * 情報転送装置ユニットＩＤです。
     */
    private String xferUnitId;

    /**
     * ＳＮＭＰ監視装置ＩＤです。
     */
    private String snmpSotiId;

    /**
     * 画面での配色フラグです。
     */
    private String colorFlag;

    /**
     * データ編集キー装置ＩＤです。
     */
    private String keySotiId;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BkupEquipInfoRsltMsgHeaderBO() {
    }

    /**
     * <p>[概 要] 設置フロア名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorNm 設置フロア名称
     */
    public void setFloorNm(String newFloorNm) {
        floorNm = newFloorNm;
    }

    /**
     * <p>[概 要] 機器品名CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKikiCd 機器品名CD
     */
    public void setKikiCd(String newKikiCd) {
        kikiCd = newKikiCd;
    }

    /**
     * <p>[概 要] 監視装置名称（共有）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKanniReCnm 監視装置名称（共有）
     */
    public void setKanniReCnm(String newKanniReCnm) {
        kanniReCnm = newKanniReCnm;
    }

    /**
     * <p>[概 要] 監視装置名称（個別）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKanniReKnm 監視装置名称（個別）
     */
    public void setKanniReKnm(String newKanniReKnm) {
        kanniReKnm = newKanniReKnm;
    }

    /**
     * <p>[概 要] 号器を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGoki 号器
     */
    public void setGoki(String newGoki) {
        goki = newGoki;
    }

    /**
     * <p>[概 要] ビルＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルＩＤ
     */
    public void setBillId(String newBillId) {
        billId = newBillId;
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
     * <p>[概 要] 資産管理会社名称（ビル）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnKaiCdBill 資産管理会社名称（ビル）
     */
    public void setSisnKaiCdBill(String newSisnKaiCdBill) {
        sisnKaiCdBill = newSisnKaiCdBill;
    }

    /**
     * <p>[概 要] 資産管理会社名称（設備）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnKaiCdSetu 資産管理会社名称（設備）
     */
    public void setSisnKaiCdSetu(String newSisnKaiCdSetu) {
        sisnKaiCdSetu = newSisnKaiCdSetu;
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
     * <p>[概 要] 情報転送装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newXferId 情報転送装置ＩＤ
     */
    public void setXferId(String newXferId) {
        xferId = newXferId;
    }

    /**
     * <p>[概 要] 情報転送装置ユニットＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newXferUnitId 情報転送装置ユニットＩＤ
     */
    public void setXferUnitId(String newXferUnitId) {
        xferUnitId = newXferUnitId;
    }

    /**
     * <p>[概 要] ＳＮＭＰ監視装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSnmpSotiId ＳＮＭＰ監視装置ＩＤ
     */
    public void setSnmpSotiId(String newSnmpSotiId) {
        snmpSotiId = newSnmpSotiId;
    }

    /**
     * <p>[概 要] 画面での配色フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newColorFlag 画面での配色フラグ
     */
    public void setColorFlag(String newColorFlag) {
        colorFlag = newColorFlag;
    }

    /**
     * <p>[概 要] 設置フロア名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロア名称
     */
    public String getFloorNm() {
        return floorNm;
    }

    /**
     * <p>[概 要] 機器品名CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機器品名CD
     */
    public String getKikiCd() {
        return kikiCd;
    }

    /**
     * <p>[概 要] 監視装置名称（共有）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置名称（共有）
     */
    public String getKanniReCnm() {
        return kanniReCnm;
    }

    /**
     * <p>[概 要] 監視装置名称（個別）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置名称（個別）
     */
    public String getKanniReKnm() {
        return kanniReKnm;
    }

    /**
     * <p>[概 要] 号器を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 号器
     */
    public String getGoki() {
        return goki;
    }

    /**
     * <p>[概 要] ビルＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ
     */
    public String getBillId() {
        return billId;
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
     * <p>[概 要] ビルランクCDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランクCD
     */
    public int getBlRankCd() {
        return blRankCd;
    }

    /**
     * <p>[概 要] ビルランクを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランク
     */
    public String getSBlRankCd() {
        return sBlRankCd;
    }

    /**
     * <p>[概 要] 資産管理会社名称（ビル）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社名称（ビル）
     */
    public String getSisnKaiCdBill() {
        return sisnKaiCdBill;
    }

    /**
     * <p>[概 要] 資産管理会社名称（設備）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社名称（設備）
     */
    public String getSisnKaiCdSetu() {
        return sisnKaiCdSetu;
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
     * <p>[概 要] 情報転送装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置ＩＤ
     */
    public String getXferId() {
        return xferId;
    }

    /**
     * <p>[概 要] 情報転送装置ユニットＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置ユニットＩＤ
     */
    public String getXferUnitId() {
        return xferUnitId;
    }

    /**
     * <p>[概 要] ＳＮＭＰ監視装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＳＮＭＰ監視装置ＩＤ
     */
    public String getSnmpSotiId() {
        return snmpSotiId;
    }

    /**
     * <p>[概 要] 画面での配色フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 画面での配色フラグ
     */
    public String getColorFlag() {
        return colorFlag;
    }

    /**
     * <p>[機 能] データ編集キー装置ＩＤを取得します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データ編集キー装置ＩＤ
     */
    public String getKeySotiId() {
        return keySotiId;
    }

    /**
     * <p>[機 能] データ編集キー装置ＩＤを設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeySotiId データ編集キー装置ＩＤ
     */
    public void setKeySotiId(String newKeySotiId) {
        keySotiId = newKeySotiId;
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
        sb.append(", floorNm = ");
        sb.append(floorNm);
        sb.append(", kikiCd = ");
        sb.append(kikiCd);
        sb.append(", kanniReCnm = ");
        sb.append(kanniReCnm);
        sb.append(", kanniReKnm = ");
        sb.append(kanniReKnm);
        sb.append(", goki = ");
        sb.append(goki);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", billNm = ");
        sb.append(billNm);
        sb.append(", blRankCd = ");
        sb.append(blRankCd);
        sb.append(", sBlRankCd = ");
        sb.append(sBlRankCd);
        sb.append(", sisnKaiCdBill = ");
        sb.append(sisnKaiCdBill);
        sb.append(", sisnKaiCdSetu = ");
        sb.append(sisnKaiCdSetu);
        sb.append(", sisnkaiCd = ");
        sb.append(sisnkaiCd);
        sb.append(", xferId = ");
        sb.append(xferId);
        sb.append(", xferUnitId = ");
        sb.append(xferUnitId);
        sb.append(", snmpSotiId = ");
        sb.append(snmpSotiId);
        sb.append(", colorFlag = ");
        sb.append(colorFlag);
        sb.append(", keySotiId = ");
        sb.append(keySotiId);

        return sb.toString();
    }

}

/*
 * $Log: BkupEquipInfoRsltMsgHeaderBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */