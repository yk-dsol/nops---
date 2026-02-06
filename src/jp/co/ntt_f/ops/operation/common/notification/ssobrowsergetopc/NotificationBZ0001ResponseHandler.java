package jp.co.ntt_f.ops.operation.common.notification.ssobrowsergetopc;

import jp.co.nttcom.raspberry.common.connection.NotificationDataImpl;
import jp.co.nttcom.raspberry.services.clientnotification.AbstractNotificationResponseHandler;
import jp.co.nttcom.raspberry.services.clientnotification.ComwareCommunicationManagerException;


/**
 * <p>[概 要] NotificationBZ0001ResponseHandler クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 自動生成されたソースです。</p>
 * <p>[環 境] JavaSE8</p>
 * <p>Copyright(c) 2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author NTTコムウェア RaspberryAutoCreate
 * @author NTTコムウェア
 */
public class NotificationBZ0001ResponseHandler
        extends AbstractNotificationResponseHandler {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * <p>[概 要] handle メソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param clientId クライアントID
     * @param notificationData NotificationDataImpl
     * @throws ComwareCommunicationManagerException ビジネスシナリオ起動後に発生した異常
     */
    public void handle(String clientId, NotificationDataImpl notificationData) 
            throws ComwareCommunicationManagerException {

        //クライアントに返信
        notificationData.setNotification(true);
    }
}

/*
 * $Log$
 */