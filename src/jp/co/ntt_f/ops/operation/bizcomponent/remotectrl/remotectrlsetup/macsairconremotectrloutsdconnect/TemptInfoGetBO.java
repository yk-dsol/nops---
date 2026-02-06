package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrloutsdconnect;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 温度情報取得格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 */
public class TemptInfoGetBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TemptInfoGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 遠隔制御設定IDです。
     */
    private long enkseId = NullValueConstants.LONG_NULL;

    /**
     * 要求管理IDです。
     */
    private long youkyukId = NullValueConstants.LONG_NULL;

    /**
     * 要求種別CDです。
     */
    private int youkyuSbt = NullValueConstants.INT_NULL;

    /**
     * ゾーン番号です。
     */
    private String zoneNo;

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * MACS空調ユニット番号です。
     */
    private String unitNo;

    /**
     * 運転モードCDです。
     */
    private int untnCd = NullValueConstants.INT_NULL;

    /**
     * 室内温度（制御実施前）です。
     */
    private String ondo;

    /**
     * 吸込み温度設定値です。
     */
    private String ondoSetS;

    /**
     * 吹出し温度設定値です。
     */
    private String ondoSetH;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TemptInfoGetBO() {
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
     * <p>[概 要] 遠隔制御設定IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔制御設定ID
     */
    public long getEnkseId() {
        return enkseId;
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
     * <p>[概 要] 要求管理IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 要求管理ID
     */
    public long getYoukyukId() {
        return youkyukId;
    }

    /**
     * <p>[概 要] 要求種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 要求種別CD
     */
    public int getYoukyuSbt() {
        return youkyuSbt;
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
     * <p>[概 要] 室内温度（制御実施前）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 室内温度（制御実施前）
     */
    public String getOndo() {
        return ondo;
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
     * <p>[概 要] 吸込み温度設定値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 吸込み温度設定値
     */
    public String getOndoSetS() {
        return ondoSetS;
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
     * <p>[概 要] 監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ID
     */
    public void setSotiId(String newSotiId) {
        sotiId = newSotiId;
    }

    /**
     * <p>[概 要] 遠隔制御設定IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEnkseId 遠隔制御設定ID
     */
    public void setEnkseId(long newEnkseId) {
        enkseId = newEnkseId;
    }

    /**
     * <p>[概 要] 室内温度（制御実施前）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOndo 室内温度（制御実施前）
     */
    public void setOndo(String newOndo) {
        ondo = newOndo;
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
     * <p>[概 要] 吸込み温度設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOndoSetS 吸込み温度設定値
     */
    public void setOndoSetS(String newOndoSetS) {
        ondoSetS = newOndoSetS;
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
     * <p>[概 要] MACS空調ユニット番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUnitNo MACS空調ユニット番号
     */
    public void setUnitNo(String newUnitNo) {
        unitNo = newUnitNo;
    }

    /**
     * <p>[概 要] 要求管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYoukyukId 要求管理ID
     */
    public void setYoukyukId(long newYoukyukId) {
        youkyukId = newYoukyukId;
    }

    /**
     * <p>[概 要] 要求種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYoukyuSbt 要求種別CD
     */
    public void setYoukyuSbt(int newYoukyuSbt) {
        youkyuSbt = newYoukyuSbt;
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
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列表現
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append("enkseId = ");
        sb.append(enkseId);
        sb.append(", youkyukId = ");
        sb.append(youkyukId);
        sb.append(", youkyuSbt = ");
        sb.append(youkyuSbt);
        sb.append(", zoneNo = ");
        sb.append(zoneNo);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", unitNo = ");
        sb.append(unitNo);
        sb.append(", untnCd = ");
        sb.append(untnCd);
        sb.append(", ondo = ");
        sb.append(ondo);
        sb.append(", ondoSetS = ");
        sb.append(ondoSetS);
        sb.append(", ondoSetH = ");
        sb.append(ondoSetH);
        return sb.toString();
    }
}
/*
 * $Log: TemptInfoGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */