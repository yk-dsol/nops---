package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 保守支援Ｗｅｂ接続項目の取得格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 */
public final class MainteSupportTemptInfoGetBO
        implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MainteSupportTemptInfoGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 温度情報グループIDです。
     */
    private long ondgId = NullValueConstants.LONG_NULL;

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * ゾーン番号です。
     */
    private String condZoneNo;

    //--------------------------------------------------------------------------
    /**
     * エラーCDです。
     */
    private String errorCd;

    /**
     * ゾーン番号です。
     */
    private String zoneNo;

    /**
     * MACS空調ユニット番号です。
     */
    private String unitNo;

    /**
     * 運転モードCDです。
     */
    private int untnCd = NullValueConstants.INT_NULL;

    /**
     * 状態情報CDです。
     */
    private int jyotaiCd = NullValueConstants.INT_NULL;

    /**
     * 吸込み温度設定値です。
     */
    private String ondoSetS;

    /**
     * 吹出し温度設定値です。
     */
    private String ondoSetH;

    /**
     * 受付コードです。
     */
    private int uketukeCd;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MainteSupportTemptInfoGetBO() {
        super();
    }

    /**
     * <p>[概 要] 温度情報グループIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 温度情報グループID
     */
    public long getOndgId() {

        return ondgId;
    }

    /**
     * <p>[概 要] 温度情報グループIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOndgId 温度情報グループID
     */
    public void setOndgId(long newOndgId) {

        ondgId = newOndgId;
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
     * <p>[概 要] ゾーン番号（検索条件）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ゾーン番号（検索条件）
     */
    public String getCondZoneNo() {
        return condZoneNo;
    }

    /**
     * <p>[概 要] ゾーン番号（検索条件）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCondZoneNo ゾーン番号（検索条件）
     */
    public void setCondZoneNo(String newCondZoneNo) {
        condZoneNo = newCondZoneNo;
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
     * <p>[概 要] エラーCDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エラーCD
     */
    public String getErrorCd() {
        return errorCd;
    }

    /**
     * <p>[概 要] エラーCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newErrorCd エラーCD
     */
    public void setErrorCd(String newErrorCd) {
        errorCd = newErrorCd;
    }

    /**
     * <p>[概 要] ゾーン番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ゾーン番号
     */
    public String getZoneNo() {
        return zoneNo;
    }

    /**
     * <p>[概 要] ゾーン番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newZoneNo ゾーン番号
     */
    public void setZoneNo(String newZoneNo) {
        zoneNo = newZoneNo;
    }

    /**
     * <p>[概 要] MACS空調ユニット番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return MACS空調ユニット番号
     */
    public String getUnitNo() {
        return unitNo;
    }

    /**
     * <p>[概 要] MACS空調ユニット番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUnitNo MACS空調ユニット番号
     */
    public void setUnitNo(String newUnitNo) {
        unitNo = newUnitNo;
    }

    /**
     * <p>[概 要] 運転モードCDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転モードCD
     */
    public int getUntnCd() {
        return untnCd;
    }

    /**
     * <p>[概 要] 運転モードCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUntnCd 運転モードCD
     */
    public void setUntnCd(int newUntnCd) {
        untnCd = newUntnCd;
    }

    /**
     * <p>[概 要] 状態情報CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 状態情報CD
     */
    public int getJyotaiCd() {

        return jyotaiCd;
    }


    /**
     * <p>[概 要] 状態情報CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newJyotaiCd 状態情報CD
     */
    public void setJyotaiCd(int newJyotaiCd) {

        jyotaiCd = newJyotaiCd;
    }

    /**
     * <p>[概 要] 吸込み温度設定値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 吸込み温度設定値
     */
    public String getOndoSetS() {
        return ondoSetS;
    }

    /**
     * <p>[概 要] 吸込み温度設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOndoSetS 吸込み温度設定値
     */
    public void setOndoSetS(String newOndoSetS) {
        ondoSetS = newOndoSetS;
    }

    /**
     * <p>[概 要] 吹出し温度設定値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 吹出し温度設定値
     */
    public String getOndoSetH() {
        return ondoSetH;
    }

    /**
     * <p>[概 要] 吹出し温度設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOndoSetH 吹出し温度設定値
     */
    public void setOndoSetH(String newOndoSetH) {
        ondoSetH = newOndoSetH;
    }

    /**
     * <p>[概 要] 受付コードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受付コード
     */
    public int getUketukeCd() {
        return uketukeCd;
    }

    /**
     * <p>[概 要] 受付コードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUketukeCd 受付コード
     */
    public void setUketukeCd(int newUketukeCd) {
        uketukeCd = newUketukeCd;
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
        sb.append(", ondgId = ");
        sb.append(ondgId);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", condZoneNo = ");
        sb.append(condZoneNo);
        sb.append(", errorCd = ");
        sb.append(errorCd);
        sb.append(", zoneNo = ");
        sb.append(zoneNo);
        sb.append(", unitNo = ");
        sb.append(unitNo);
        sb.append(", untnCd = ");
        sb.append(untnCd);
        sb.append(", jyotaiCd = ");
        sb.append(jyotaiCd);
        sb.append(", ondoSetS = ");
        sb.append(ondoSetS);
        sb.append(", ondoSetH = ");
        sb.append(ondoSetH);
        sb.append(", uketukeCd = ");
        sb.append(uketukeCd);

        return sb.toString();

    }
}
/*
 * $Log: MainteSupportTemptInfoGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
