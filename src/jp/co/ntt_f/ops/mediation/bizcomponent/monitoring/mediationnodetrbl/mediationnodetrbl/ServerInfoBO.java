package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.mediationnodetrbl.mediationnodetrbl;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] サーバ管理情報のビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伴 宏瑛
 */
final class ServerInfoBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ServerInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * サーバ管理IDです。
     */
    private long servermId;

    /**
     * 通信サーバのIPアドレスです。
     */
    private String ipAddress;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ServerInfoBO() {
        super();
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
        this.servermId = newServermId;
    }

    /**
     * <p>[概 要] 通信サーバのIPアドレスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通信サーバのIPアドレス
     */
    public String getIpAddress() {
        return ipAddress;
    }

    /**
     * <p>[概 要] 通信サーバのIPアドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newIpAddress 通信サーバのIPアドレス
     */
    public void setIpAddress(String newIpAddress) {
        ipAddress = newIpAddress;
    }

    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("servermId = ");
        sb.append(servermId);
        sb.append(", ipAddress = ");
        sb.append(ipAddress);

        return sb.toString();
    }

}

/*
 * $Log: ServerInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
