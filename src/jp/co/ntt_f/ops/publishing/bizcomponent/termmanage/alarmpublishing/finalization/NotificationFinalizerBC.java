package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.finalization;

import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.ntt_f.ops.publishing.common.services.station.AlarmPublisherManager;
import jp.co.ntt_f.ops.publishing.common.services.station.InitialLoadingManager;
import jp.co.ntt_f.ops.publishing.common.services.station.NotificationManager;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.services.clientnotification.socket.SocketCommunicationClient;
import jp.co.nttcom.raspberry.services.clientnotification.socket.SocketCommunicationManagerController;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.healthcheck.HealthCheckManager;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialization.PublishingDisconnectListener;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing.InitLoadBilAlarmAccumulaterManager;
/**
 * <p>[概 要] 配信SVのC/S間通信終了処理コンポーネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大藪 有理
 * @see AbstractPublishingBC
 */
public final class NotificationFinalizerBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NotificationFinalizerBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 履歴情報格納変数です。
     */
    private static final String FUNCTION_NAME = "終了処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(NotificationFinalizerBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public NotificationFinalizerBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 親クラスのコンストラクタを実行します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public NotificationFinalizerBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 配信SVのC/S間通信の終了処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     */
    protected void doMain(BusinessComponentContext context) throws BusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(getFunctionName() + "開始");
        }

        SocketCommunicationManagerController socketManager = new SocketCommunicationManagerController();
        socketManager.disconnectAll();
        NotificationManager notiManager = NotificationManager.getInstance();
        Iterator it = notiManager.getSccValues().iterator();

        while (it.hasNext()) {
            SocketCommunicationClient scc = (SocketCommunicationClient)it.next();
            PublishingDisconnectListener disconnListener = notiManager.getDisconnectListener(scc);
            String monitoringIpAddress = disconnListener.getMonitoringIpAddress();
            scc.removeCsDisconnectListener(disconnListener);
            scc.close();
            if (MHH.isDebug()) {
                MHH.debug("監視サーバ" + monitoringIpAddress + "とのコネクションを終了処理により切断しました。");
            }
        }
        notiManager.clear();

        if (MHH.isDebug()) {
            MHH.debug("C/S間接続を切断しました。");
        }

        AlarmPublisherManager publisherManager = AlarmPublisherManager.getInstance();
        publisherManager.allClear();

        if (MHH.isDebug()) {
            MHH.debug("端末配信管理機能を削除しました。");
        }

        InitialLoadingManager loadManager = InitialLoadingManager.getInstance();
        loadManager.clear();

        if (MHH.isDebug()) {
            MHH.debug("初期ロード管理機能を削除しました。");
        }

        InitLoadBilAlarmAccumulaterManager accumulater = InitLoadBilAlarmAccumulaterManager.getInstance();
        accumulater.clear();

        if (MHH.isDebug()) {
            MHH.debug("警報蓄積管理機能を削除しました。");
        }

        HealthCheckManager healthManager = HealthCheckManager.getInstance();
        healthManager.allClear();

        if (MHH.isDebug()) {
            MHH.debug("ヘルスチェック管理機能を削除しました。");
        }

        if (MHH.isDebug()) {
            MHH.debug(getFunctionName() + "終了");
        }

    }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }

}

/*
 * $Log: NotificationFinalizerBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */