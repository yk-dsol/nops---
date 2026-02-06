package jp.co.ntt_f.ops.publishing.notification.termmanage.alarmpublishing.healthcheckreply;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.NotificationDataImpl;
import jp.co.nttcom.raspberry.services.clientnotification.AbstractNotificationResponseHandler;
import jp.co.nttcom.raspberry.services.clientnotification.ComwareCommunicationManagerException;


/**
 * <p>[概 要] NotificationAB0027ResponseHandler クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 自動生成されたソースです。NotificationMessage27ResponseHandler</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author NTTコムウェア RaspberryAutoCreate
 * @author NTTコムウェア
 */
public class NotificationAB0027ResponseHandler
                                    extends AbstractNotificationResponseHandler {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NotificationAB0027ResponseHandler.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(NotificationAB0027ResponseHandler.class);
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

        //クライアントに返信
        notificationData.setNotification(true);
    }
}

/*
 * $Log: NotificationAB0027ResponseHandler.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
