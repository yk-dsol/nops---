package jp.co.ntt_f.ops.snmp.bizcomponent.mline.monitoring.msgctrl.snmpinfocollect;

import java.math.BigDecimal;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ＳＮＭＰ日報情報一時記録のビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 兼子 英明
 */
public class SNMPDayReptInfoBO implements IBusinessObject {


    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SNMPDayReptInfoBO.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * SNMP日報情報一時記録IDです。
     */
    private long snmpNippotmpId;

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * OIDです。
     */
    private String oid;

    /**
     * 最大値です。
     */
    private BigDecimal max;

    /**
     * 最大値時分です。
     */
    private String maxHm;

    /**
     * 最小値です。
     */
    private BigDecimal min;

    /**
     * 最小値時分です。
     */
    private String minHm;

    /**
     * レコード更新者です。
     */
    private String recUpdateId;



    /**
     * <p>[概 要] SNMP日報情報一時記録IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SNMP日報情報一時記録ID
     */
    public long getSnmpNippotmpId() {
        return snmpNippotmpId;
    }

    /**
     * <p>[概 要] SNMP日報情報一時記録IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSnmpNippotmpId SNMP日報情報一時記録ID
     */
    public void setSnmpNippotmpId(long newSnmpNippotmpId) {
        snmpNippotmpId = newSnmpNippotmpId;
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
     * <p>[概 要] OIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return OID
     */
    public String getOid() {
        return oid;
    }

    /**
     * <p>[概 要] OIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOid OID
     */
    public void setOid(String newOid) {
        oid = newOid;
    }

    /**
     * <p>[概 要] 最大値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最大値
     */
    public BigDecimal getMax() {
        return max;
    }

    /**
     * <p>[概 要] 最大値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMax 最大値
     */
    public void setMax(BigDecimal newMax) {
        max = newMax;
    }

    /**
     * <p>[概 要] 最大値時分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最大値時分
     */
    public String getMaxHm() {
        return maxHm;
    }

    /**
     * <p>[概 要] 最大値時分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMaxHm 最大値時分
     */
    public void setMaxHm(String newMaxHm) {
        maxHm = newMaxHm;
    }

    /**
     * <p>[概 要] 最小値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最小値
     */
    public BigDecimal getMin() {
        return min;
    }

    /**
     * <p>[概 要] 最小値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMin 最小値
     */
    public void setMin(BigDecimal newMin) {
        min = newMin;
    }

    /**
     * <p>[概 要] 最小値時分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最小値時分
     */
    public String getMinHm() {
        return minHm;
    }

    /**
     * <p>[概 要] 最小値時分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMinHm 最小値時分
     */
    public void setMinHm(String newMinHm) {
        minHm = newMinHm;
    }

    /**
     * <p>[概 要] レコード更新者を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return レコード更新者
     */
    public String getRecUpdateId() {
        return recUpdateId;
    }

    /**
     * <p>[概 要] レコード更新者を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRecUpdateId レコード更新者
     */
    public void setRecUpdateId(String newRecUpdateId) {
        recUpdateId = newRecUpdateId;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("snmpDayReptInfoBO = [");
        sb.append("snmpNippotmpId = ");
        sb.append(snmpNippotmpId);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", oid = ");
        sb.append(oid);
        sb.append(", max = ");
        sb.append(max);
        sb.append(", maxHm = ");
        sb.append(maxHm);
        sb.append(", min = ");
        sb.append(min);
        sb.append(", minHm = ");
        sb.append(minHm);
        sb.append(", recUpdateId = ");
        sb.append(recUpdateId);
        sb.append("]");

        return sb.toString();

    }
}

/*
 * $Log: SNMPDayReptInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
