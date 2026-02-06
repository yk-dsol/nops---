package jp.co.ntt_f.ops.mediation.base.services.eis.monitoring;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.services.eis.stationedpath.client.AbstractStationedPathManager;
import jp.co.ntt_f.ops.base.services.eis.stationedpath.client.IStationedPathErrorHandler;
import jp.co.ntt_f.ops.base.services.eis.stationedpath.client.ServerInfo;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.LogUtil;
import jp.co.ntt_f.ops.mediation.base.constants.MediationServerConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.monitorserverget.MonitorServerGetBC;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.monitorserverget.MonitorServerGetBT;

/**
 * <p>[概 要] 監視サーバ常駐パスクライアントマネージャです。</p>
 * <p>[詳 細] 監視サーバとの常駐パスを管理します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class MonitoringStationedPathManager extends AbstractStationedPathManager {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitoringStationedPathManager.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static MonitoringStationedPathManager instance
        = new MonitoringStationedPathManager();

    /**
     * 常駐パス再接続トリガーイベントのイベント ID です。
     */
    private static final String TRIGGER_EVENT_ID = "ETSN14";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private MonitoringStationedPathManager() {
    }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * @return このクラスのインスタンス
     */
    public static MonitoringStationedPathManager getInstance() {
        return instance;
    }

    /**
     * <p>[概 要] 常駐パスエラーハンドラを返します。</p>
     * <p>[詳 細] 監視サーバ常駐パスエラーハンドラの新しいインスタンスを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視サーバ常駐パスエラーハンドラの新しいインスタンス
     */
    protected IStationedPathErrorHandler getErrorHandler() {
        return new MonitoringStationedPathErrorHandler();
    }

    /**
     * <p>[概 要] 接続先サーバ情報を返します。</p>
     * <p>[詳 細] 接続先監視サーバ取得処理を実行し、サーバ管理テーブルから取得した
     *            接続先監視サーバの情報を返します。</p>
     * <p>[備 考] 接続先監視サーバの情報を取得できなかった場合は null を返します。</p>
     * @return 接続先監視サーバ情報
     */
    protected ServerInfo getServerInfo() {

        BusinessComponentContext context = new BusinessComponentContext();
        IBusinessComponent bc = new MonitorServerGetBT(context);
        ServerInfo serverInfo = null;

        try {
            // 接続先監視サーバ取得処理を実行する
            bc.action();

            // コンテキストに設定されている接続先監視サーバ情報を取得する
            serverInfo = (ServerInfo)context.get(MonitorServerGetBC.SERVER_INFO);
        } catch (EscapeBusinessComponentException escEx) {
            // 何もしない
        } catch (BusinessComponentException bizEx) {
            FatalErrorLogHelper logHelper
                = LogUtil.createFatalErrorLogHelper(bc.getFunctionName(), null, bizEx);
            logHelper.writeLog();
        }

        return serverInfo;

    }

    /**
     * <p>[概 要] コネクションファクトリ名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param serverInfo 接続先サーバ情報
     * @return コネクションファクトリ名
     */
    protected String getConnectionFactoryName(ServerInfo serverInfo) {

        StringBuffer sb = new StringBuffer();
        sb.append(MediationServerConstants.OUTBOUND_MONITORING_SERVER);
        sb.append(serverInfo.getIpAddress());

        return new String(sb);

    }

    /**
     * <p>[概 要] 常駐パス再接続トリガーイベントのイベント ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return イベント ID
     */
    protected String getTriggerEventId() {
        return TRIGGER_EVENT_ID;
    }

}

/*
 * $Log: MonitoringStationedPathManager.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
