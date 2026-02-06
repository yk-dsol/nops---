package jp.co.ntt_f.ops.operation.notification.remotectrl.remotectrlsetup.macsairconremotectrl;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.NotificationDataImpl;
import jp.co.nttcom.raspberry.services.clientnotification.AbstractNotificationResponseHandler;
import jp.co.nttcom.raspberry.services.clientnotification.ComwareCommunicationManagerException;


/**
 * <p>[概 要] NotificationBD0401ResponseHandler クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 自動生成されたソースです。NotificationMessage01ResponseHandler</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author NTTコムウェア RaspberryAutoCreate
 * @author NTTコムウェア
 */
public class NotificationBD0401ResponseHandler
        extends AbstractNotificationResponseHandler {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NotificationBD0401ResponseHandler.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(NotificationBD0401ResponseHandler.class);

    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] handle メソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param clientId クライアントID
     * @param notificationData NotificationDataImpl
     * @throws ComwareCommunicationManagerException  ビジネスシナリオ起動後に発生した異常
     */
    public void handle(String clientId, NotificationDataImpl notificationData)
            throws ComwareCommunicationManagerException {

        if (MHH.isDebug()) {
            MHH.debug("「ＭＡＣＳ空調遠隔制御画面」レスポンスハンドラ開始");
        }

        //クライアントに返信
        notificationData.setNotification(true);

        if (MHH.isDebug()) {
            MHH.debug("「ＭＡＣＳ空調遠隔制御画面」レスポンスハンドラ終了");
        }
    }
}
/*
 * $Log: NotificationBD0401ResponseHandler.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
