package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.monitornodetrbl.monitornodetrbl;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 障害ノード情報です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
final class TrblNodeInfoBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TrblNodeInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * このBOをコンテキストにマッピングする際のキーです。
     */
    static final String NODE_BO_KEY = "TRBL_NODE_INFO_BO_KEY";

    /**
     * このBOをリストにしてコンテキストにマッピングする際のキーです。
     */
    static final String NODE_BO_LIST_KEY = "TRBL_NODE_INFO_BO_LIST_KEY";

    /**
     * 代替(復旧)サーバのIPアドレスです。
     */
    private String ipAddress;

    /**
     * 代替(復旧)サーバのサーバ種別です。
     */
    private String serverSbt;

    /**
     * 代替(復旧)サーバの東西OPC識別CDです。
     */
    private int opcSbtCd = NullValueConstants.INT_NULL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TrblNodeInfoBO() {
    }


    /**
     * <p>[概 要] IPアドレスを返します。</p>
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
     * <p>[概 要] サーバ種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サーバ種別
     */
    public String getServerSbt() {
        return serverSbt;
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
     * <p>[概 要] 東西OPC識別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西OPC識別CD
     */
    public int getOpcSbtCd() {
        return opcSbtCd;
    }

    /**
     * <p>[概 要] 東西OPC識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpcSbtCd 東西OPC識別CD
     */
    public void setOpcSbtCd(int newOpcSbtCd) {
        opcSbtCd = newOpcSbtCd;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("TrblNodeInfoBO = [");
        sb.append("ipAddress = ");
        sb.append(ipAddress);
        sb.append(", serverSbt = ");
        sb.append(serverSbt);
        sb.append(", opcSbtCd = ");
        sb.append(opcSbtCd);
        sb.append("]");

        return new String(sb);
    }

}

/*
 * $Log: TrblNodeInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
