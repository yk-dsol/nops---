package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.aircontemptsetup;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 通信異常設定対象情報の取得格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 */
public final class CommTrblSetupTargetInfoGetBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CommTrblSetupTargetInfoGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * センタ接続装置IDです。
     */
    private String centerDivId;

    /**
     * 設置I/F種別です。
     */
    private int sotiIfCd = NullValueConstants.INT_NULL;

    /**
     * 制御依頼日時です。
     */
    private String seigyoMdt;

    /**
     * 制御依頼グループIDです。
     */
    private long seigyoGid = NullValueConstants.LONG_NULL;

    /**
     * MACS空調遠隔制御設定IDです。
     */
    private long macsSeigyosId = NullValueConstants.LONG_NULL;

    /**
     * 制御区分です。
     */
    private int contlKbn = NullValueConstants.INT_NULL;

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * 温度情報グループIDです。
     */
    private long ondgId = NullValueConstants.LONG_NULL;

    /**
     * ゾーン番号です。
     */
    private String zoneNo = null;

    /**
     * 温度設定値です。
     */
    private String ondoSet;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CommTrblSetupTargetInfoGetBO() {

    }

    /**
     * <p>[概 要] センタ接続装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return センタ接続装置ID
     */
    public String getCenterDivId() {
        return centerDivId;
    }

    /**
     * <p>[概 要] センタ接続装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCenterDivId センタ接続装置ID
     */
    public void setCenterDivId(String newCenterDivId) {
        centerDivId = newCenterDivId;
    }

    /**
     * <p>[概 要] 設置I/F種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置I/F種別
     */
    public int getSotiIfCd() {
        return sotiIfCd;
    }

    /**
     * <p>[概 要] 設置I/F種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiIfCd 設置I/F種別
     */
    public void setSotiIfCd(int newSotiIfCd) {
        sotiIfCd = newSotiIfCd;
    }

    /**
     * <p>[概 要] 制御依頼グループIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 制御依頼グループID
     */
    public long getSeigyoGid() {
        return seigyoGid;
    }

    /**
     * <p>[概 要] 制御依頼グループIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSeigyoGid 制御依頼グループID
     */
    public void setSeigyoGid(long newSeigyoGid) {
        seigyoGid = newSeigyoGid;
    }

    /**
     * <p>[概 要] 制御依頼日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 制御依頼日時
     */
    public String getSeigyoMdt() {
        return seigyoMdt;
    }

    /**
     * <p>[概 要] 制御依頼日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSeigyoMdt 制御依頼日時
     */
    public void setSeigyoMdt(String newSeigyoMdt) {
        seigyoMdt = newSeigyoMdt;
    }

    /**
     * <p>[概 要] MACS空調遠隔制御設定IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return MACS空調遠隔制御設定ID
     */
    public long getMacsSeigyosId() {
        return macsSeigyosId;
    }

    /**
     * <p>[概 要] MACS空調遠隔制御設定IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMacsSeigyosId MACS空調遠隔制御設定ID
     */
    public void setMacsSeigyosId(long newMacsSeigyosId) {
        macsSeigyosId = newMacsSeigyosId;
    }

    /**
     * <p>[概 要] 制御区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 制御区分
     */
    public int getContlKbn() {
        return contlKbn;
    }

    /**
     * <p>[概 要] 制御区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContlKbn 制御区分
     */
    public void setContlKbn(int newContlKbn) {
        contlKbn = newContlKbn;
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
     * <p>[概 要] 温度設定値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 温度設定値
     */
    public String getOndoSet() {
        return ondoSet;
    }

    /**
     * <p>[概 要] 温度設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOndoSet 温度設定値
     */
    public void setOndoSet(String newOndoSet) {
        ondoSet = newOndoSet;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("centerDivId = ");
        sb.append(centerDivId);
        sb.append(", sotiIfCd = ");
        sb.append(sotiIfCd);
        sb.append(", seigyoGid = ");
        sb.append(seigyoGid);
        sb.append(", seigyoMdt = ");
        sb.append(seigyoMdt);
        sb.append(", macsSeigyosId =");
        sb.append(macsSeigyosId);
        sb.append(", contlKbn = ");
        sb.append(contlKbn);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", ondgId = ");
        sb.append(ondgId);
        sb.append(", zoneNo = ");
        sb.append(zoneNo);
        sb.append(", ondoSet = ");
        sb.append(ondoSet);
        return sb.toString();

    }
}

/*
 * $Log: CommTrblSetupTargetInfoGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
