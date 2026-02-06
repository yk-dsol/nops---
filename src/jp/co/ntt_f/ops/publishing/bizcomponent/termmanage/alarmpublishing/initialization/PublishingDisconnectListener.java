package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialization;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.publishing.common.services.station.NotificationManager;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.services.clientnotification.DisconnectEvent;
import jp.co.nttcom.raspberry.services.clientnotification.ICsDisconnectListener;

/**
 * <p>[概 要] 監視サーバ切断リスナです。</p>
 * <p>[詳 細] 監視サーバとのコネクションが切断された場合に呼び出され、
 *            切断監視サーバとの通信クライアントを削除します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大藪 有理
 */
public final class PublishingDisconnectListener implements ICsDisconnectListener {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PublishingDisconnectListener.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(PublishingDisconnectListener.class);

    /**
     * 監視サーバのIPアドレスです。
     */
    private String monitoringIpAddress;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public PublishingDisconnectListener() {
    }

    /**
     * <p>[概 要] 監視サーバのIPアドレスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視サーバのIPアドレス
     */
    public String getMonitoringIpAddress() {
        return monitoringIpAddress;
    }

    /**
     * <p>[概 要] 監視サーバのIPアドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMonitoringIpAddress 監視サーバのIPアドレス
     */
    public void setMonitoringIpAddress(String newMonitoringIpAddress) {
        monitoringIpAddress = newMonitoringIpAddress;
    }

    /**
     * <p>[機 能] コネクション切断時に起動されます。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event 切断時に通知されるイベント
     */
    public void csDisconnected(DisconnectEvent event) {
        if (MHH.isDebug()) {
            MHH.debug("監視サーバ" + monitoringIpAddress + "とのコネクションが切断されました");
        }
        NotificationManager manager = NotificationManager.getInstance();
        manager.removeScc(monitoringIpAddress);

    }

}

/*
 * $Log: PublishingDisconnectListener.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */