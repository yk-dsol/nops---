package jp.co.ntt_f.ops.snmp.common.bizcomponent.monitoring.snmpconnect.snmptrap;

import java.sql.Timestamp;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ＳＮＭＰ装置・通信サーバ管理のビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 兼子 英明
 */
public class SNMPEquipCommServerManageBO implements IBusinessObject {


    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SNMPEquipCommServerManageBO.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * SNMP装置・通信サーバ管理IDです。
     */
    private long snmpMedId;

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * サーバ管理IDです。
     */
    private long servermId;

    /**
     * レコード更新日時です。
     */
    private Timestamp recTimestamp;

    /**
     * レコード更新者です。
     */
    private String recUpdateId;

   /**
     * <p>[概 要] SNMP装置・通信サーバ管理IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SNMP装置・通信サーバ管理ID
     */
    public long getSnmpMedId() {
        return snmpMedId;
    }

    /**
     * <p>[概 要] SNMP装置・通信サーバ管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSnmpMedId SNMP装置・通信サーバ管理ID
     */
    public void setSnmpMedId(long newSnmpMedId) {
        snmpMedId = newSnmpMedId;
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
     * <p>[概 要] サーバ管理IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サーバ管理ID
     */
    public long getServermId() {
        return servermId;
    }

    /**
     * <p>[概 要] サーバ管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newServermId サーバ管理ID
     */
    public void setServermId(long newServermId) {
        servermId = newServermId;
    }

    /**
     * <p>[概 要] レコード更新日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return レコード更新日時
     */
    public Timestamp getRecTimestamp() {
        return recTimestamp;
    }

    /**
     * <p>[概 要] レコード更新日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRecTimestamp レコード更新日時
     */
    public void setRecTimestamp(Timestamp newRecTimestamp) {
        recTimestamp = newRecTimestamp;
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
        sb.append("snmpEquipCommServerManageBO = [");
        sb.append(", snmpMedId = ");
        sb.append(snmpMedId);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", servermId = ");
        sb.append(servermId);
        sb.append(", recTimestamp = ");
        sb.append(recTimestamp);
        sb.append(", recUpdateId = ");
        sb.append(recUpdateId);
        sb.append("]");

        return sb.toString();

    }
}

/*
 * $Log: SNMPEquipCommServerManageBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
