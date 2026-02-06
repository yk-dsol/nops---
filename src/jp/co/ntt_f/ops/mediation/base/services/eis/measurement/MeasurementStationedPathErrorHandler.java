package jp.co.ntt_f.ops.mediation.base.services.eis.measurement;

import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.services.eis.stationedpath.client.IStationedPathErrorHandler;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;

/**
 * <p>[概 要] 計測情報収集サーバ常駐パスのエラーハンドラです。</p>
 * <p>[詳 細] 計測情報収集サーバ常駐パスによる電文送受信でのエラー発生の通知を受け取ります。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class MeasurementStationedPathErrorHandler implements IStationedPathErrorHandler {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MeasurementStationedPathErrorHandler.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MeasurementStationedPathErrorHandler() {
    }

    /**
     * <p>[概 要] 電文送受信におけるエラー発生の通知を受け取ります。</p>
     * <p>[詳 細] 計測情報収集サーバ常駐パスクライアントマネージャへ常駐パスの
     *            再接続要求を通知します。</p>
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

        // 計測情報収集サーバ常駐パスマネージャへ再接続要求を通知する
        MeasurementStationedPathManager manager
            = MeasurementStationedPathManager.getInstance();
        manager.reconnect();

    }

}

/*
 * $Log: MeasurementStationedPathErrorHandler.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
