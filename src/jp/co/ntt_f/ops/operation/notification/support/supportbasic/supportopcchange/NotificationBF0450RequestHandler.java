package jp.co.ntt_f.ops.operation.notification.support.supportbasic.supportopcchange;

import jp.co.ntt_f.ops.message.cs.support.common.SupportOpcChangeListBO;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.nttcom.raspberry.common.connection.IMessage;
import jp.co.nttcom.raspberry.common.connection.RequestImpl;
import jp.co.nttcom.raspberry.services.clientnotification.AbstractNotificationRequestHandler;
import jp.co.nttcom.raspberry.services.clientnotification.ComwareCommunicationManagerException;


/**
 * <p>[概 要] NotificationBF0450RequestHandler クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 自動生成されたソースです。NotificationBF0450RequestHandler</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author NTTコムウェア RaspberryAutoCreate
 * @author NTTコムウェア
 */
public class NotificationBF0450RequestHandler
                                    extends AbstractNotificationRequestHandler {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NotificationBF0450RequestHandler.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";


    /**
     * <p>[概 要] handle メソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param clientId クライアントID
     * @param msg IMessage
     * @param reqObj RequestImpl
     * @throws ComwareCommunicationManagerException  ビジネスシナリオ起動前に発生した異常
     */
    public void handle(String clientId, IMessage msg, RequestImpl reqObj)
        throws ComwareCommunicationManagerException {

        // 受信電文を設定 ⇒ これで自動的にScenarioContent に設定される。
        reqObj.setBusinessObjects(SupportOpcChangeListBO.REQUEST_MESSAGE_KEY, (IBusinessObject) msg);
    }
}

/*
 * $Log: NotificationBF0450RequestHandler.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */

