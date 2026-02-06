package jp.co.ntt_f.ops.snmp.common.bizcomponent.monitoring.snmpconnect.snmptrap;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ＳＮＭＰ収容情報検索のビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 兼子 英明
 */
public class SNMPColectInfoSrchBO implements IBusinessObject {




    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SNMPColectInfoSrchBO.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * サーバ管理IDです。
     */
    private long servermId;

    /**
     * 接続先サーバ管理IDです。
     */
    private long setuzokuId;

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
     * <p>[概 要] サーバ管理IDを取得します。</p>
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
     * <p>[概 要] 接続先サーバ管理IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 接続先サーバ管理ID
     */
    public long getSetuzokuId() {
        return setuzokuId;
    }

    /**
     * <p>[概 要] 接続先サーバ管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetuzokuId 接続先サーバ管理ID
     */
    public void setSetuzokuId(long newSetuzokuId) {
        setuzokuId = newSetuzokuId;
    }


    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("snmpColectInfoSrchBO = [");
        sb.append("sotiId = ");
        sb.append(sotiId);
        sb.append(", servermId = ");
        sb.append(servermId);
        sb.append(", setuzokuId = ");
        sb.append(setuzokuId);
        sb.append("]");

        return sb.toString();

    }
}

/*
 * $Log: SNMPColectInfoSrchBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
