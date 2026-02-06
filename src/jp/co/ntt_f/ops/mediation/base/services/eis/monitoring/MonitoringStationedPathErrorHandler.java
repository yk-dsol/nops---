package jp.co.ntt_f.ops.mediation.base.services.eis.monitoring;

import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.services.eis.stationedpath.client.IStationedPathErrorHandler;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;

/**
 * <p>[概 要] 監視サーバ常駐パスのエラーハンドラです。</p>
 * <p>[詳 細] 監視サーバ常駐パスによる電文送受信でのエラー発生の通知を受け取ります。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class MonitoringStationedPathErrorHandler implements IStationedPathErrorHandler {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitoringStationedPathErrorHandler.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MonitoringStationedPathErrorHandler() {
    }

    /**
     * <p>[概 要] 電文送受信におけるエラー発生の通知を受け取ります。</p>
     * <p>[詳 細] 監視サーバ常駐パスクライアントマネージャへ常駐パスの再接続要求を
     *            通知します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param clientId 常駐パスのクライアント ID
     * @param e 常駐パスによる電文送受信で発生した例外
     */
    public void handleError(String clientId, Exception e) {

        // 電文送受信で例外が発生したことを警告ログとして記録する
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(
            AdhocConfigMap.get(AdhocConfigMapKeys.BASE_FUNCTION_NAME));
        logHelper.setUserId(
            AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
        logHelper.setMessageId("LJ01011");
        logHelper.setMessageValues(new String[] {clientId});
        logHelper.setException(e);
        logHelper.writeLog();

        // 監視サーバ常駐パスクライアントマネージャへ再接続要求を通知する
        MonitoringStationedPathManager manager
            = MonitoringStationedPathManager.getInstance();
        manager.reconnect();

    }

}

/*
 * $Log: MonitoringStationedPathErrorHandler.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
