package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.common.monitorserverget;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 代替サーバＩＰアドレス取得情報クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 貞祥
 */
final class CondSotiIdGetSubServerIpBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CondSotiIdGetSubServerIpBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CondSotiIdGetSubServerIpBO() {
        super();
    }

    /**
     * IPアドレス（接続先監視サーバー）。
     */
    private String connectIpAddress;

    /**
     * IPアドレス（代替用監視サーバー）。
     */
    private String trblIpAddress;

    /**
     * サーバー状態フラグ（代替用監視サーバー）。
     */
    private int trblSvrJotaiFlg;

    /**
     * <p>[概 要] IPアドレス（接続先監視サーバー）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return IPアドレス（接続先監視サーバー）
     */
    public String getConnectIpAddress() {
        return connectIpAddress;
    }

    /**
     * <p>[概 要] IPアドレス（接続先監視サーバー）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newConnectIpAddress IPアドレス（接続先監視サーバー）
     */
    public void setConnectIpAddress(String newConnectIpAddress) {
        this.connectIpAddress = newConnectIpAddress;
    }

    /**
     * <p>[概 要] IPアドレス（代替用監視サーバー）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return IPアドレス（代替用監視サーバー）
     */
    public String getTrblIpAddress() {
        return trblIpAddress;
    }

    /**
     * <p>[概 要] IPアドレス（代替用監視サーバー）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTrblIpAddress IPアドレス（代替用監視サーバー）
     */
    public void setTrblIpAddress(String newTrblIpAddress) {
        this.trblIpAddress = newTrblIpAddress;
    }

    /**
     * <p>[概 要] サーバー状態フラグ（代替用監視サーバー）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サーバー状態フラグ（代替用監視サーバー）
     */
    public int getTrblSvrJotaiFlg() {
        return trblSvrJotaiFlg;
    }

    /**
     * <p>[概 要] サーバー状態フラグ（代替用監視サーバー）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTrblSvrJotaiFlg サーバー状態フラグ（代替用監視サーバー）
     */
    public void setTrblSvrJotaiFlg(int newTrblSvrJotaiFlg) {
        this.trblSvrJotaiFlg = newTrblSvrJotaiFlg;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer(1024);

        // 共通項目系ダンプ
        sb.append("connectIpAddress = ");
        sb.append(connectIpAddress);
        sb.append("trblIpAddress = ");
        sb.append(trblIpAddress);
        sb.append("trblSvrJotaiFlg = ");
        sb.append(trblSvrJotaiFlg);

        return sb.toString();
    }
}

/*
 * $Log: CondSotiIdGetSubServerIpBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
