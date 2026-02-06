package jp.co.ntt_f.ops.snmp.base;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 装置ごとのSNMP送受信のOIDごとの情報の要求を格納するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, Parts 6.3</p>
 * <p>[履 歴] CWK2-0039SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 * @author 2006/03/31 重井 真 CWK2-0039SP ログ改善
 */
public class InfoRequestDetailBO implements IBusinessObject  {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InfoRequestDetailBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * SNMP警報IDです。
     */
    private String snmpId;

    /**
     * OID種別です。
     */
    private String oidType;

    /**
     * OIDです。
     */
    private String oid;

    /**
     * PDUタイプです。
     */
    private String pduType;

    /**
     * <p>[概 要] SNMP警報IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SNMP警報ID
     */
    public String getSnmpId() {
        return snmpId;
    }

    /**
     * <p>[概 要] OID種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return OID種別
     */
    public String getOidType() {
        return oidType;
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
     * <p>[概 要] PDUタイプを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return PDUタイプ
     */
    public String getPduType() {
        return pduType;
    }

    /**
     * <p>[概 要] SNMP警報IDをセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param string SNMP警報ID
     */
    public void setSnmpId(String string) {
        snmpId = string;
    }

    /**
     * <p>[概 要] OID種別をセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param string OID種別
     */
    public void setOidType(String string) {
        oidType = string;
    }

    /**
     * <p>[概 要] OIDをセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param string OID
     */
    public void setOid(String string) {
        oid = string;
    }

    /**
     * <p>[概 要] PDUタイプをセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param string PDUタイプ
     */
    public void setPduType(String string) {
        pduType = string;
    }

    /**
     * <p>[概 要] このオブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {
        //CWK2-0039SP 修正開始
        //StringBuffer buffer = new StringBuffer(getClass().getName());
        //buffer.append("[");
        //buffer.append("SNMP警報ID = ").append(snmpId);
        //buffer.append(", OID種別 = ").append(oidType);
        //buffer.append(", OID = ").append(oid);
        //buffer.append(", PDUタイプ = ").append(pduType);
        //buffer.append("]");
        //return buffer.toString();
        StringBuffer sb = new StringBuffer();

        sb.append("snmpId = ");
        sb.append(snmpId);
        sb.append(", oidType = ");
        sb.append(oidType);
        sb.append(", oid = ");
        sb.append(oid);
        sb.append(", pduType = ");
        sb.append(pduType);

        return new String(sb);
        //CWK2-0039SP 修正終了
    }

}

/*
 * $Log: InfoRequestDetailBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
