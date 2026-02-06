package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.fixedgetinforeflect;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 設備運転状態のビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上野 克彦
 */
public final class EsUntenTmBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsUntenTmBO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     *  レコードIDです。
     */
    private String cRecId;

    /**
     *  ビルIDです。
     */
    private String cBillId;

    /**
     *  監視設備IDです。
     */
    private String cKansiId;

    /**
     *  運転可能時間です。
     */
    private int cRunTm = NullValueConstants.INT_NULL;

    /**
     *  エンジン・蓄電池ＣＤです。
     */
    private String aEngbatsbtCd;

    /**
     *  データ作成要求ＩＤです。
     */
    private String dataSaId;

    /**
     *  監視依頼ＩＤです。
     */
    private String kansiIraiId;

    /**
     *  データ作成フラグです。
     */
    private int dataSaFlg = NullValueConstants.INT_NULL;

    /**
     * データ作成対象ＩＤです。
     */
    private String dataSatblId;

    /**
     * userＩＤです。
     */
    private String userId;

    /**
     * <p>[概 要] 情報転送装置です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EsUntenTmBO() {
    }

    /**
     * <p>[概 要] レコードIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCRecId レコードID
     */
    public void setCRecId(String newCRecId) {
        this.cRecId = newCRecId;
    }

    /**
     * <p>[概 要] レコードIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return レコードID
     */
    public String getCRecId() {
        return this.cRecId;
    }

    /**
     * <p>[概 要] ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCBillId ビルID
     */
    public void setCBillId(String newCBillId) {
        this.cBillId = newCBillId;
    }

    /**
     * <p>[概 要] ビルIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルID
     */
    public String getCBillId() {
        return this.cBillId;
    }

    /**
     * <p>[概 要] 監視設備IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCKansiId 監視設備ID
     */
    public void setCKansiId(String newCKansiId) {
        this.cKansiId = newCKansiId;
    }

    /**
     * <p>[概 要] 監視設備IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視設備ID
     */
    public String getCKansiId() {
        return this.cKansiId;
    }

    /**
     * <p>[概 要] 運転可能時間を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCRunTm 運転可能時間
     */
    public void setCRunTm(int newCRunTm) {
        this.cRunTm = newCRunTm;
    }

    /**
     * <p>[概 要] 運転可能時間を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転可能時間
     */
    public int getCRunTm() {
        return this.cRunTm;
    }

    /**
     * <p>[概 要] エンジン・蓄電池ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAEngbatsbtCd エンジン・蓄電池ＣＤ
     */
    public void setAEngbatsbtCd(String newAEngbatsbtCd) {
        this.aEngbatsbtCd = newAEngbatsbtCd;
    }

    /**
     * <p>[概 要] エンジン・蓄電池ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エンジン・蓄電池ＣＤ
     */
    public String getAEngbatsbtCd() {
        return this.aEngbatsbtCd;
    }

    /**
     * <p>[概 要] データ作成要求ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataSaId データ作成要求ＩＤ
     */
    public void setDataSaId(String newDataSaId) {
        this.dataSaId = newDataSaId;
    }

    /**
     * <p>[概 要] データ作成要求ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データ作成要求ＩＤ
     */
    public String getDataSaId() {
        return this.dataSaId;
    }

    /**
     * <p>[概 要] 監視依頼ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKansiIraiId 監視依頼ＩＤ
     */
    public void setKansiIraiId(String newKansiIraiId) {
        this.kansiIraiId = newKansiIraiId;
    }

    /**
     * <p>[概 要] 監視依頼ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視依頼ＩＤ
     */
    public String getKansiIraiId() {
        return this.kansiIraiId;
    }

    /**
     * <p>[概 要] データ作成フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataSaFlg データ作成フラグ
     */
    public void setDataSaFlg(int newDataSaFlg) {
        this.dataSaFlg = newDataSaFlg;
    }

    /**
     * <p>[概 要] データ作成フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データ作成フラグ
     */
    public int getDataSaFlg() {
        return this.dataSaFlg;
    }

    /**
     * <p>[概 要] データ作成対象ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return dataSatblId
     */
    public String getDataSatblId() {
        return dataSatblId;
    }

    /**
     * <p>[概 要] データ作成対象ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataSatblId データ作成対象ＩＤ
     */
    public void setDataSatblId(String newDataSatblId) {
        this.dataSatblId = newDataSatblId;
    }

    /**
     * <p>[概 要] userＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return dataSatblId
     */
    public String getUserId() {
        return userId;
    }

    /**
     * <p>[概 要] userＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId userＩＤ
     */
    public void setUserId(String newUserId) {
        this.userId = newUserId;
    }

    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {

        StringBuffer sb = new StringBuffer("");

        sb.append("cKansiId= ");
        sb.append(cKansiId);
        sb.append("cRunTm= ");
        sb.append(cRunTm);
        sb.append(", dataSaId = ");
        sb.append(dataSaId);
        sb.append(", kansiIraiId = ");
        sb.append(kansiIraiId);
        sb.append(", dataSaFlg = ");
        sb.append(dataSaFlg);
        sb.append(", dataSatblId = ");
        sb.append(dataSatblId);
        sb.append(", userId = ");
        sb.append(userId);

        return sb.toString();
    }
}

/*
 * $Log: EsUntenTmBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */

