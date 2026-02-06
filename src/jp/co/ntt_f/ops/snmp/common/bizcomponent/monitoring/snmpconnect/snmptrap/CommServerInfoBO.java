package jp.co.ntt_f.ops.snmp.common.bizcomponent.monitoring.snmpconnect.snmptrap;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 通信サーバ情報検索のビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/07/31 CWK2-0006 PT3 対応。</p>
 * <p>Copyright(c) 2005, 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 兼子 英明
 * @author 2006/07/31 鈴木 加奈 CWK2-0006 PT3 故障対応
 */
public class CommServerInfoBO implements IBusinessObject {


    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CommServerInfoBO.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * IPアドレスです。
     */
    private String ipAddress;

    /**
     * サーバ管理IDです。
     */
    private long servermId;

    /**
     * 接続先サーバ管理IDです。
     */
    private long setuzokuId;

    // CWK2-0006 PT3 追加開始
    /**
     * 接続装置識別です。
     */
    private String conctFlg;
    // CWK2-0006 PT3 追加終了

    /**
     * <p>[概 要] IPアドレスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return IPアドレス
     */
    public String getIpAddress() {
        return ipAddress;
    }

    /**
     * <p>[概 要] IPアドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newIpAddress IPアドレス
     */
    public void setIpAddress(String newIpAddress) {
        ipAddress = newIpAddress;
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


    // CWK2-0006 PT3 追加開始
    /**
     * <p>[概 要] 接続装置識別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 接続装置識別
     */
    public String getConctFlg() {
        return conctFlg;
    }

    /**
     * <p>[概 要] 接続装置識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newConctFlg 接続装置識別
     */
    public void setConctFlg(String newConctFlg) {
        conctFlg = newConctFlg;
    }
    // CWK2-0006 PT3 追加終了

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("commServerInfoBO = [");
        sb.append("ipAddress = ");
        sb.append(ipAddress);
        sb.append(", servermId = ");
        sb.append(servermId);
        sb.append(", setuzokuId = ");
        sb.append(setuzokuId);
        // CWK2-0006 PT3 追加開始
        sb.append(", conctFlg = ");
        sb.append(conctFlg);
        // CWK2-0006 PT3 追加終了
        sb.append("]");

        return sb.toString();

    }
}

/*
 * $Log: CommServerInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
