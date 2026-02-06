package jp.co.ntt_f.ops.base.services.eis.outbound.bizcomponent;

import java.util.List;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 指定サーバ種別のIPアドレス取得処理情報を格納します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 */
public final class DestinationAddressInfoBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DestinationAddressInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * このオブジェクトをコレクションにマッピングする際のキーです。
     */
    public static final String MAPPING_KEY = "DestinationAddressInfoBO";

    /**
     * 東西 OPC 識別 CD です。
     */
    private int opcSbtCd;

    /**
     * サーバ種別です。
     */
    private String serverSbt;

    /**
     * IPアドレスのリストです。
     */
    private List ipList;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public DestinationAddressInfoBO() {
    }

    /**
     * <p>[概 要] 東西 OPC 識別 CD を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西 OPC 識別 CD
     */
    public int getOpcSbtCd() {
        return this.opcSbtCd;
    }

    /**
     * <p>[概 要] サーバ種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サーバ種別
     */
    public String getServerSbt() {
        return this.serverSbt;
    }

    /**
     * <p>[概 要] IPアドレスのリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return IPアドレスのリスト
     */
    public List getIpList() {
        return this.ipList;
    }

    /**
     * <p>[概 要] 東西 OPC 識別 CD を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpcSbtCd 東西 OPC 識別 CD
     */
    public void setOpcSbtCd(int newOpcSbtCd) {
        this.opcSbtCd = newOpcSbtCd;
    }

    /**
     * <p>[概 要] サーバ種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newServerSbt サーバ種別
     */
    public void setServerSbt(String newServerSbt) {
        this.serverSbt = newServerSbt;
    }

    /**
     * <p>[概 要] IPアドレスのリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newIpList IPアドレスのリスト
     */
    public void setIpList(List newIpList) {
        this.ipList = newIpList;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("opcSbtCd = ");
        sb.append(this.opcSbtCd);
        sb.append(", serverSbt = ");
        sb.append(this.serverSbt);
        sb.append(", ipList = ");
        sb.append(this.ipList);

        return new String(sb);

    }

}

/*
 * $Log: DestinationAddressInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
