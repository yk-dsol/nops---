package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.synchroctrl.synchroctrl;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 障害対応区分情報です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 津崎 真一
 */
public class TrblSupportSynchroCtrlBO implements IBusinessObject {
    
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TrblSupportSynchroCtrlBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * このBOをコンテキストにマッピングする際のキーです。
     */
    public static final String TRBL_SUPPORT_BO_KEY = "TRBL_SUPPORT_BO_KEY";

    /**
     * サーバの障害対応区分です。
     */
    private int trblSupportCD;
    
    /**
     * 代替(復旧)サーバのIPアドレスです。
     */
    private String ipAddress;

    /**
     * 代替(復旧)サーバのサーバ種別です。
     */
    private String serverSbt;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TrblSupportSynchroCtrlBO() {
    }
    
    /**
     * <p>[概 要] 障害対応区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 障害対応区分
     */
    public int getTrblSupportCD() {
        return trblSupportCD;
    }

    /**
     * <p>[概 要] 障害対応区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTrblSupportCD 障害対応区分
     */
    public void setTrblSupportCD(int newTrblSupportCD) {
        trblSupportCD = newTrblSupportCD;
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
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("TrblSupportDivInfo = [");
        sb.append("trblSupportCD = ");
        sb.append(trblSupportCD);
        sb.append(", ipAddress = ");
        sb.append(ipAddress);
        sb.append(", serverSbt = ");
        sb.append(serverSbt);
        sb.append("]");

        return new String(sb);
    }
    
}

/*
 * $Log: TrblSupportSynchroCtrlBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
