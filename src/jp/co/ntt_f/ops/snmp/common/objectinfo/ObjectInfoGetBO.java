package jp.co.ntt_f.ops.snmp.common.objectinfo;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] オブジェクト情報検索用のビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 兼子 英明
 */
public class ObjectInfoGetBO implements IBusinessObject {


    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ObjectInfoGetBO.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * OIDです。
     */
    private String oid;

    /**
     * MIB種別です。
     */
    private int mibType;

    /**
     * OID種別です。
     */
    private String oidType;

    /**
     * <p>[概 要] 監視装置IDを取得します。</p>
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
     * <p>[概 要] OIDを取得します。</p>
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
     * <p>[概 要] MIB種別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return MIB種別
     */
    public int getMibType() {
        return mibType;
    }

    /**
     * <p>[概 要] MIB種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMibType MIB種別
     */
    public void setMibType(int newMibType) {
        mibType = newMibType;
    }

    /**
     * <p>[概 要] OID種別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return OID種別
     */
    public String getOidType() {
        return oidType;
    }

    /**
     * <p>[概 要] OID種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOidType OID種別
     */
    public void setOidType(String newOidType) {
        oidType = newOidType;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("objectInfoGetBO = [");
        sb.append("sotiId = ");
        sb.append(sotiId);
        sb.append(", oid = ");
        sb.append(oid);
        sb.append(", mibType = ");
        sb.append(mibType);
        sb.append(", oidType = ");
        sb.append(oidType);
        sb.append("]");

        return sb.toString();

    }
}

/*
 * $Log: ObjectInfoGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
