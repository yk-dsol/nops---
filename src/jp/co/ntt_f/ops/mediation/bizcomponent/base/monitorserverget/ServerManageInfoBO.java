package jp.co.ntt_f.ops.mediation.bizcomponent.base.monitorserverget;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.SvrJotaiFlgConstants;

/**
 * <p>[概 要] サーバ管理情報を格納します。</p>
 * <p>[詳 細] サーバ管理テーブルの検索条件、および取得結果を格納します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class ServerManageInfoBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ServerManageInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * サーバ管理 ID です。
     */
    private long servermId = NullValueConstants.LONG_NULL;

    /**
     * IP アドレスです。
     */
    private String ipAddress;

    /**
     * ホスト名称です。
     */
    private String hostNm;

    /**
     * サーバ種別です。
     */
    private String serverSbt;

    /**
     * 代替サーバ管理 ID です。
     */
    private long subId = NullValueConstants.LONG_NULL;

    /**
     * サーバ状態フラグです。
     */
    private int svrJotaiFlg = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ServerManageInfoBO() {
    }

    /**
     * <p>[概 要] サーバ管理 ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サーバ管理 ID
     */
    public long getServermId() {
        return servermId;
    }

    /**
     * <p>[概 要] IP アドレスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return IP アドレス
     */
    public String getIpAddress() {
        return ipAddress;
    }

    /**
     * <p>[概 要] ホスト名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ホスト名称
     */
    public String getHostNm() {
        return hostNm;
    }

    /**
     * <p>[概 要] サーバ種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サーバ種別
     */
    public String getServerSbt() {
        return serverSbt;
    }

    /**
     * <p>[概 要] 代替サーバ管理 ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 代替サーバ管理 ID
     */
    public long getSubId() {
        return subId;
    }

    /**
     * <p>[概 要] サーバ状態フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サーバ状態フラグ
     */
    public int getSvrJotaiFlg() {
        return svrJotaiFlg;
    }

    /**
     * <p>[概 要] サーバ状態フラグが正常かどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 正常なら true、そうでなければ false
     */
    public boolean isSvrJotaiFlgNormal() {
        return (svrJotaiFlg == SvrJotaiFlgConstants.NORMAL);
    }

    /**
     * <p>[概 要] サーバ管理 ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newServermId サーバ管理 ID
     */
    public void setServermId(long newServermId) {
        servermId = newServermId;
    }

    /**
     * <p>[概 要] IP アドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newIpAddress IP アドレス
     */
    public void setIpAddress(String newIpAddress) {
        ipAddress = newIpAddress;
    }

    /**
     * <p>[概 要] ホスト名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHostNm ホスト名称
     */
    public void setHostNm(String newHostNm) {
        hostNm = newHostNm;
    }

    /**
     * <p>[概 要] サーバ種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newServerSbt サーバ種別
     */
    public void setServerSbt(String newServerSbt) {
        serverSbt = newServerSbt;
    }

    /**
     * <p>[概 要] 代替サーバ管理 ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSubId 代替サーバ管理 ID
     */
    public void setSubId(long newSubId) {
        subId = newSubId;
    }

    /**
     * <p>[概 要] サーバ状態フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSvrJotaiFlg サーバ状態フラグ
     */
    public void setSvrJotaiFlg(int newSvrJotaiFlg) {
        svrJotaiFlg = newSvrJotaiFlg;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("servermId = ");
        sb.append(servermId);
        sb.append(", ipAddress = ");
        sb.append(ipAddress);
        sb.append(", hostNm = ");
        sb.append(hostNm);
        sb.append(", serverSbt = ");
        sb.append(serverSbt);
        sb.append(", subId = ");
        sb.append(subId);
        sb.append(", svrJotaiFlg = ");
        sb.append(svrJotaiFlg);

        return new String(sb);

    }

}

/*
 * $Log: ServerManageInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
