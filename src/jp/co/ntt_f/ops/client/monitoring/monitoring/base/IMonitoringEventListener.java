package jp.co.ntt_f.ops.client.monitoring.monitoring.base;

/**
 * <p>[概 要] 監視業務で発生したイベントの通知を受け取るリスナです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public interface IMonitoringEventListener {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IMonitoringEventListener.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] 発生した監視イベントの通知を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event 監視イベント
     */
    void monitoringEventDispatched(MonitoringEvent event);
}

/*
 * $Log: IMonitoringEventListener.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */