package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.mediationnodetrbl.mediationnodetrbl;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 通信サーバ切替情報のビジネスオブジェクトです。</p>
 * <p>[詳 細] 通信サーバ障害の切替・切戻しのため、
 *            ＤＢの値を更新する条件を渡します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伴 宏瑛
 */
final class MediationServerSwitchBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MediationServerSwitchBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 情報の発信元通信サーバのIPアドレスです。
     */
    private String fromIpAddress;

    /**
     * 情報の発信先通信サーバのIPアドレスです。
     */
    private String toIpAddress;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MediationServerSwitchBO() {
        super();
    }

    /**
     * <p>[概 要] 情報の発信元通信サーバのIPアドレスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通信サーバのIPアドレス
     */
    public String getFromIpAddress() {
        return fromIpAddress;
    }

    /**
     * <p>[概 要] 情報の発信元通信サーバのIPアドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFromIpAddress 通信サーバのIPアドレス
     */
    public void setFromIpAddress(String newFromIpAddress) {
        fromIpAddress = newFromIpAddress;
    }

    /**
     * <p>[概 要] 情報の発信先通信サーバのIPアドレスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通信サーバのIPアドレス
     */
    public String getToIpAddress() {
        return toIpAddress;
    }

    /**
     * <p>[概 要] 情報の発信先通信サーバのIPアドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newToIpAddress 通信サーバのIPアドレス
     */
    public void setToIpAddress(String newToIpAddress) {
        toIpAddress = newToIpAddress;
    }

    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("fromIpAddress = ");
        sb.append(fromIpAddress);
        sb.append("toIpAddress = ");
        sb.append(toIpAddress);

        return sb.toString();
    }

}

/*
 * $Log: MediationServerSwitchBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
