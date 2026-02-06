package jp.co.ntt_f.ops.base.services.rmi.client.stationedpath;
import jp.co.ntt_f.ops.mediation.base.services.rmi.stationedpath.IStationedPathManagerRMI;

/**
 * <p>[概 要] 通信～監視常駐パス中断(ノード切り戻しに伴う)のRMIのクライアント。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 */
public final class MonitoringStationedPathSuspendForRecoveryRmiClient
                    extends AbstractStationedPathSuspendForRecoveryRmiClient {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitoringStationedPathSuspendForRecoveryRmiClient.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "通信・監視間常駐パス送信中断機能（クライアント）";

    /**
     * RMIのバインド名です。
     */
    private static final String RMI_BIND_NAME = "MonitoringStationedPathManager";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private MonitoringStationedPathSuspendForRecoveryRmiClient() {
    }

    /**
     * <p>[概 要] 常駐パス中断再開RMIオブジェクトを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ip IPアドレス
     * @param port ポート番号
     * @return 常駐パス中断再開RRMIオブジェクト
     * @throws Exception ネーミング例外
     */
    protected IStationedPathManagerRMI getServerRmiObject(String ip, String port) throws Exception {
        System.setSecurityManager(new java.rmi.RMISecurityManager());
        String name = "rmi://" + ip + ":" + port + "/" + RMI_BIND_NAME;
        return (IStationedPathManagerRMI)java.rmi.Naming.lookup(name);
    }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    protected String getFunctionName() {
        return FUNCTION_NAME;
    }

    /**
     * <p>[概 要] 本クラスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return クラス
     */
    protected Class getClazz() {
        return this.getClass();
    }

    /**
     * <p>[概 要] 通信～監視常駐パス中断(ノード切り戻しに伴う)のリモートオブジェクトの実行。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param argv コマンドライン引数を格納した配列
     * @throws Exception 例外
     */
    public static void main(String[] argv) throws Exception {
        MonitoringStationedPathSuspendForRecoveryRmiClient client = new MonitoringStationedPathSuspendForRecoveryRmiClient();
        client.doMain(argv);
    }
}

/*
 * $Log: MonitoringStationedPathSuspendForRecoveryRmiClient.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
