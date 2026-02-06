package jp.co.ntt_f.ops.operation.notification.equipinfoget.opestatinfodisp.opestatinfodisp;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.NotificationDataImpl;
import jp.co.nttcom.raspberry.services.clientnotification.AbstractNotificationResponseHandler;
import jp.co.nttcom.raspberry.services.clientnotification.ComwareCommunicationManagerException;


/**
 * <p>[概 要] NotificationBC0501ResponseHandler クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 自動生成されたソースです。NotificationBC0501ResponseHandler</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author NTTコムウェア RaspberryAutoCreate
 * @author NTTコムウェア
 */
public class NotificationBC0501ResponseHandler
                                    extends AbstractNotificationResponseHandler {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NotificationBC0501ResponseHandler.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(NotificationBC0501ResponseHandler.class);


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

        MHH.debug("運転状態情報表示レスポンスハンドラ開始");
        //クライアントに返信
        notificationData.setNotification(true);
        MHH.debug("運転状態情報表示レスポンスハンドラ終了");
    }
}

/*
 * $Log: NotificationBC0501ResponseHandler.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
