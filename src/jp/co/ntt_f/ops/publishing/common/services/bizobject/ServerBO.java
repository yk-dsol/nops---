package jp.co.ntt_f.ops.publishing.common.services.bizobject;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] サーバ管理の項目を保持するビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大藪 有理
 * @see IBusinessObject
 */
public final class ServerBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ServerBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * IPアドレスです。
     */
    private String ipAdress;

    /**
     * 東西OPC識別CDです。
     */
    private int opcSbtCd;

    /**
     * ホスト名称です。
     */
    private String hostNm;

    /**
     * サーバ種別です。
     */
    private String serverKind;

    /**
     * サーバ状態フラグです。
     */
    private int serverStatusFlag;

    /**
     * <p>[概 要] IPアドレスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return IPアドレス
     */
    public String getIpAdress() {
        return ipAdress;
    }

    /**
     * <p>[概 要] IPアドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newIpAdress IPアドレス
     */
    public void setIpAdress(String newIpAdress) {
        this.ipAdress = newIpAdress;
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
        this.opcSbtCd = newOpcSbtCd;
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
     * <p>[概 要] ホスト名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHostNm ホスト名称
     */
    public void setHostNm(String newHostNm) {
        this.hostNm = newHostNm;
    }

    /**
     * <p>[概 要] サーバ種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サーバ種別
     */
    public String getServerKind() {
        return serverKind;
    }

    /**
     * <p>[概 要] サーバ種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newServerKind サーバ種別
     */
    public void setServerKind(String newServerKind) {
        this.serverKind = newServerKind;
    }

    /**
     * <p>[概 要] サーバ状態フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サーバ状態フラグ
     */
    public int getServerStatusFlag() {
        return serverStatusFlag;
    }

    /**
     * <p>[概 要] サーバ状態フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newServerStatusFlag サーバ状態フラグ
     */
    public void setServerStatusFlag(int newServerStatusFlag) {
        this.serverStatusFlag = newServerStatusFlag;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("ipAdress = ");
        sb.append(ipAdress);
        sb.append(", opcSbtCd = ");
        sb.append(opcSbtCd);
        sb.append(", hostNm = ");
        sb.append(hostNm);
        sb.append(", serverKind = ");
        sb.append(serverKind);
        sb.append(", serverStatusFlag = ");
        sb.append(serverStatusFlag);

        return sb.toString();
    }

}

/*
 * $Log: ServerBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */