package jp.co.ntt_f.ops.mediation.base.services.eis.mure;

import jp.co.nttcom.raspberry.integration.systemconnection.inbound.IInboundConnectionPathInfo;

//CWK2-0135 SI3 削除行
//import jp.co.ntt_f.ops.common.constants.PathFlgConstants;

/**
 * <p>[概 要] MURE/IMRE 共通情報です。</p>
 * <p>[詳 細] (以下を参照)</p>
 * <ol type="1">
 * <li>通信サーバ内部での MURE/IMRE に関する処理で必要となる情報を保有します。</li>
 * <li>このオブジェクトは MURE/IMRE からの接続時に生成された後、MureCommonInfoHolder に
 *     キャッシュされます。</li>
 * <li>上記のため、このクラスで保有する情報は基本的に MURE/IMRE 接続時点で取得できる
 *     情報となります (限定されます)。</li>
 * </ol>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 * @author 2006/03/01 重井 真 CWK2-0135 SI3 バグ修正
 */
public final class MureCommonInfo {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MureCommonInfo.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * このオブジェクトをコンテキストやマップに格納する際のキーです。
     */
    public static final String BINDING_KEY = "MURE_COMMON_INFO";

    /**
     * MURE/IMRE の接続パス情報です。
     */
    private IInboundConnectionPathInfo pathInfo;

    /**
     * MURE/IMRE の IP アドレスです。
     */
    private String ipAddress;

    /**
     * MURE/IMRE のポート番号です。
     */
    private int port;

    /**
     * センタ接続装置 ID です。
     */
    private String centerDivId;

    /**
     * 東西 OPC 識別コードです。
     */
    private int opcSbtCd;

    /**
     * パス状態フラグです。
     */
    //CWK2-0135 SI3 削除行
    //private int pathFlg = PathFlgConstants.DISCONNECT;

    /**
     * 監視サーバとの常駐パスのクライアント ID です。
     */
    private String monitoringClientId;

    /**
     * 計測情報収集サーバとの常駐パスのクライアント ID です。
     */
    private String measurementClientId;

    /**
     * 負荷情報です。
     */
    private final LoadInfo loadInfo = new LoadInfo();

    /**
     * ヘルスチェック情報です。
     */
    private final HealthCheckInfo healthCheckInfo = new HealthCheckInfo();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MureCommonInfo() {
    }

    /**
     * <p>[概 要] MURE/IMRE の接続パス情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return MURE/IMRE の接続パス情報
     */
    public IInboundConnectionPathInfo getPathInfo() {
        return pathInfo;
    }

    /**
     * <p>[概 要] MURE/IMRE の IP アドレスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return MURE/IMRE の IP アドレス
     */
    public String getIpAddress() {
        return ipAddress;
    }

    /**
     * <p>[概 要] MURE/IMRE のポート番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return MURE/IMRE のポート番号
     */
    public int getPort() {
        return port;
    }

    /**
     * <p>[概 要] センタ接続装置 ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return センタ接続装置 ID
     */
    public String getCenterDivId() {
        return centerDivId;
    }

    /**
     * <p>[概 要] 東西 OPC 識別コードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西 OPC 識別コード
     */
    public int getOpcSbtCd() {
        return opcSbtCd;
    }

    /**
     * <p>[概 要] 監視サーバとの常駐パスのクライアント ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視サーバとの常駐パスのクライアント ID
     */
    public String getMonitoringClientId() {
        return monitoringClientId;
    }

    /**
     * <p>[概 要] 計測情報収集サーバとの常駐パスのクライアント ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測情報収集サーバとの常駐パスのクライアント ID
     */
    public String getMeasurementClientId() {
        return measurementClientId;
    }

    /**
     * <p>[概 要] 負荷情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 負荷情報
     */
    public LoadInfo getLoadInfo() {
        return loadInfo;
    }

    /**
     * <p>[概 要] ヘルスチェック情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ヘルスチェック情報
     */
    public HealthCheckInfo getHealthCheckInfo() {
        return healthCheckInfo;
    }

    /**
     * <p>[概 要] この MURE/IMRE が設備監視システムの管理対象かどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 管理対象なら true、そうでなければ false
     */
    public boolean isManaged() {
        return (centerDivId != null);
    }

    /**
     * <p>[概 要] パス状態フラグが接続中かどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0135 SI3 修正により削除
     * @return 接続中なら true、そうでなければ false
     */
    //public boolean isConnected() {
    //    return (pathFlg == PathFlgConstants.CONNECT);
    //}

    /**
     * <p>[概 要] MURE/IMRE の接続パス情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPathInfo MURE/IMRE の接続パス情報
     */
    public void setPathInfo(IInboundConnectionPathInfo newPathInfo) {
        pathInfo = newPathInfo;
    }

    /**
     * <p>[概 要] MURE/IMRE の IP アドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newIpAddress MURE/IMRE の IP アドレス
     */
    public void setIpAddress(String newIpAddress) {
        ipAddress = newIpAddress;
    }

    /**
     * <p>[概 要] MURE/IMRE のポート番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] パッケージ外からの設定は禁止します。</p>
     * @param newPort MURE/IMRE のポート番号
     */
    void setPort(int newPort) {
        port = newPort;
    }

    /**
     * <p>[概 要] センタ接続装置 ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCenterDivId センタ接続装置 ID
     */
    public void setCenterDivId(String newCenterDivId) {
        centerDivId = newCenterDivId;
    }

    /**
     * <p>[概 要] 東西 OPC 識別コードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpcSbtCd 東西 OPC 識別コード
     */
    public void setOpcSbtCd(int newOpcSbtCd) {
        opcSbtCd = newOpcSbtCd;
    }

    /**
     * <p>[概 要] パス状態フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0135 SI3 修正により削除
     * @param newPathFlg パス状態フラグ
     */
    //public void setPathFlg(int newPathFlg) {
    //    pathFlg = newPathFlg;
    //}

    /**
     * <p>[概 要] 監視サーバとの常駐パスのクライアント ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMonitoringClientId 監視サーバとの常駐パスのクライアント ID
     */
    public void setMonitoringClientId(String newMonitoringClientId) {
        monitoringClientId = newMonitoringClientId;
    }

    /**
     * <p>[概 要] 計測情報収集サーバとの常駐パスのクライアント ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMeasurementClientId 計測情報収集サーバとの常駐パスのクライアント ID
     */
    public void setMeasurementClientId(String newMeasurementClientId) {
        measurementClientId = newMeasurementClientId;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("pathInfo = ");

        if (pathInfo != null) {
            sb.append(pathInfo.toString());
        } else {
            sb.append("null");
        }

        sb.append(", ipAddress = ");
        sb.append(ipAddress);
        sb.append(", port = ");
        sb.append(port);
        sb.append(", centerDivId = ");
        sb.append(centerDivId);
        sb.append(", opcSbtCd = ");
        sb.append(opcSbtCd);
        //CWK2-0135 SI3 削除開始
        //sb.append(", pathFlg = ");
        //sb.append(pathFlg);
        //CWK2-0135 SI3 削除終了
        sb.append(", monitoringClientId = ");
        sb.append(monitoringClientId);
        sb.append(", measurementClientId = ");
        sb.append(measurementClientId);
        sb.append(", healthCheckInfo = [");
        sb.append(healthCheckInfo);
        sb.append("], loadInfo = [");
        sb.append(loadInfo);
        sb.append("]");

        return new String(sb);

    }

}

/*
 * $Log: MureCommonInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
