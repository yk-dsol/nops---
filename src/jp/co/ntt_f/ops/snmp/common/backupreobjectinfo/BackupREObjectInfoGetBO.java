package jp.co.ntt_f.ops.snmp.common.backupreobjectinfo;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 簡易ＲＥオブジェクト情報検索用のビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 兼子 英明
 */
public class BackupREObjectInfoGetBO implements IBusinessObject {


    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BackupREObjectInfoGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * OIDです。
     */
    private String oid;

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
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("BackupREObjectInfoGetBO = [");
        sb.append(", oid = ");
        sb.append("]");

        return sb.toString();

    }
}

/*
 * $Log: BackupREObjectInfoGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
