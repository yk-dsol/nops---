package jp.co.ntt_f.ops.mediation.common.bizcomponent.seigyoreq;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 制御依頼情報の格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 平田 幸士
 */
public final class SeigyoReqGetBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SeigyoReqGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 制御依頼日時です。
     */
    private String seigyoMdt;

    /**
     * 制御依頼グループIDです。
     */
    private long seigyoGid = NullValueConstants.LONG_NULL;

    /**
     * 遠隔制御設定IDです。
     */
    private long enkseId = NullValueConstants.LONG_NULL;

    /**
     * 制御区分です。
     */
    private int contlKbn = NullValueConstants.INT_NULL;

    /**
     * MACS空調遠隔制御設定IDです。
     */
    private long macsSeigyosId = NullValueConstants.LONG_NULL;

    /**
     * ゾーン番号です。
     */
    private String zoneNo;

    /**
     * MACS空調ユニット番号です。
     */
    private String unitNo;

    /**
     * 温度情報グループIDです。
     */
    private long ondgId = NullValueConstants.LONG_NULL;

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * 処理番号です。
     */
    private String shoriNo;

    /**
     * シリアルチャネル番号です。
     */
    private int serialChNo = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SeigyoReqGetBO() {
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
     * <p>[概 要] 遠隔制御設定IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔制御設定ID
     */
    public long getEnkseId() {
        return enkseId;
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
     * <p>[概 要] 監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ID
     */
    public void setSotiId(String newSotiId) {
        sotiId = newSotiId;
    }

    /**
     * <p>[概 要] 処理番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理番号
     */
    public String getShoriNo() {
        return shoriNo;
    }

    /**
     * <p>[概 要] 処理番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newShoriNo 処理番号
     */
    public void setShoriNo(String newShoriNo) {
        shoriNo = newShoriNo;
    }

    /**
     * <p>[概 要] シリアルチャネル番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return シリアルチャネル番号
     */
    public int getSerialChNo() {
        return serialChNo;
    }

    /**
     * <p>[概 要] シリアルチャネル番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSerialChNo シリアルチャネル番号
     */
    public void setSerialChNo(int newSerialChNo) {
        serialChNo = newSerialChNo;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append(", seigyoMdt = ");
        sb.append(seigyoMdt);
        sb.append(", seigyoGid = ");
        sb.append(seigyoGid);
        sb.append(", enkseId = ");
        sb.append(enkseId);
        sb.append(", contlKbn = ");
        sb.append(contlKbn);
        sb.append(", macsSeigyosId = ");
        sb.append(macsSeigyosId);
        sb.append(", zoneNo = ");
        sb.append(zoneNo);
        sb.append(", unitNo = ");
        sb.append(unitNo);
        sb.append(", ondgId = ");
        sb.append(ondgId);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", shoriNo = ");
        sb.append(shoriNo);
        sb.append(", serialChNo = ");
        sb.append(serialChNo);
        return sb.toString();
    }
}

/*
 * $Log: SeigyoReqGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
