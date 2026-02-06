package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.mureimreconnect.mureimreconnect;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 代替通信サーバＩＰアドレス取得ビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <P>[履 歴] 2006/06/22 CWK2-0187 PT2 対応により追加。
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/06/22 鈴木 加奈 初版
 */
final class SubMediationServerIpGetBO  implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SubMediationServerIpGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 通信サーバＩＰアドレスです。
     */
    private String ipAddress;

    /**
     * サーバ管理ＩＤです。
     */
    private long servermId = NullValueConstants.LONG_NULL;

    /**
     * サーバ種別です。
     */
    private String serverSbt;

    /**
     * サーバグループ番号です。
     */
    private int serverGrpNo = NullValueConstants.INT_NULL;

    /**
     * 代替サーバ管理ＩＤです。
     */
    private long subServermId = NullValueConstants.LONG_NULL;

    /**
     * 代替通信サーバＩＰアドレスです。
     */
    private String subIpAdress;

    /**
     * 代替サーバ種別です。
     */
    private String subServerSbt;

    /**
     * 代替サーバグループ番号です。
     */
    private int subServerGrpNo = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SubMediationServerIpGetBO() {
    }

    /**
     * <p>[概 要] 通信サーバＩＰアドレスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通信サーバＩＰアドレス
     */
    public String getIpAddress() {
        return ipAddress;
    }

    /**
     * <p>[概 要] 通信サーバＩＰアドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newIpAddress 通信サーバＩＰアドレス
     */
    public void setIpAddress(String newIpAddress) {
        ipAddress = newIpAddress;
    }

    /**
     * <p>[概 要] サーバ管理ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サーバ管理ＩＤ
     */
    public long getServermId() {
        return servermId;
    }

    /**
     * <p>[概 要] サーバ管理ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newServermId サーバ管理ＩＤ
     */
    public void setServermId(long newServermId) {
        servermId = newServermId;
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
     * <p>[概 要] サーバグループ番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サーバグループ番号
     */
    public int getServerGrpNo() {
        return serverGrpNo;
    }

    /**
     * <p>[概 要] サーバグループ番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newServerGrpNo サーバグループ番号
     */
    public void setServerGrpNo(int newServerGrpNo) {
        serverGrpNo = newServerGrpNo;
    }

    /**
     * <p>[概 要] 代替サーバ管理ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 代替サーバ管理ＩＤ
     */
    public long getSubServermId() {
        return subServermId;
    }

    /**
     * <p>[概 要] 代替サーバ管理ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSubServermId 代替サーバ管理ＩＤ
     */
    public void setSubServermId(long newSubServermId) {
        subServermId = newSubServermId;
    }

    /**
     * <p>[概 要] 代替通信サーバＩＰアドレスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 代替通信サーバＩＰアドレス
     */
    public String getSubIpAdress() {
        return subIpAdress;
    }

    /**
     * <p>[概 要] 代替通信サーバＩＰアドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSubIpAdress 代替通信サーバＩＰアドレス
     */
    public void setSubIpAdress(String newSubIpAdress) {
        subIpAdress = newSubIpAdress;
    }

    /**
     * <p>[概 要] 代替サーバ種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 代替サーバ種別
     */
    public String getSubServerSbt() {
        return subServerSbt;
    }

    /**
     * <p>[概 要] 代替サーバ種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSubServerSbt 代替サーバ種別
     */
    public void setSubServerSbt(String newSubServerSbt) {
        subServerSbt = newSubServerSbt;
    }

    /**
     * <p>[概 要] 代替サーバグループ番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 代替サーバグループ番号
     */
    public int getSubServerGrpNo() {
        return subServerGrpNo;
    }

    /**
     * <p>[概 要] 代替サーバグループ番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSubServerGrpNo 代替サーバグループ番号
     */
    public void setSubServerGrpNo(int newSubServerGrpNo) {
        subServerGrpNo = newSubServerGrpNo;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("ipAddress = [");
        sb.append(ipAddress);
        sb.append("]");
        sb.append("servermId = [");
        sb.append(servermId);
        sb.append("]");
        sb.append("serverSbt = [");
        sb.append(serverSbt);
        sb.append("]");
        sb.append("serverGrpNo = [");
        sb.append(serverGrpNo);
        sb.append("]");
        sb.append("subServermId = [");
        sb.append(subServermId);
        sb.append("]");
        sb.append("subIpAdress = [");
        sb.append(subIpAdress);
        sb.append("]");
        sb.append("subServerSbt = [");
        sb.append(subServerSbt);
        sb.append("]");
        sb.append("subServerGrpNo = [");
        sb.append(subServerGrpNo);
        sb.append("]");

        return new String(sb);

    }

}

/*
 * $Log: SubMediationServerIpGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
