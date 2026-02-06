package jp.co.ntt_f.ops.operation.notification.eventhistory.eventhistorymanage.eventhistorymanage;

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.nttcom.raspberry.common.connection.IMessage;
import jp.co.nttcom.raspberry.common.connection.RequestImpl;
import jp.co.nttcom.raspberry.services.clientnotification.AbstractNotificationRequestHandler;
import jp.co.nttcom.raspberry.services.clientnotification.ComwareCommunicationManagerException;


/**
 * <p>[概 要] NotificationIB0002RequestHandler クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 自動生成されたソースです。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>Copyright(c) 2017 NTT FACILITIES. All rights reserved.</p>
 * @author NTTコムウェア RaspberryAutoCreate
 * @author 2017/07/28 飯島 健一 III-V1-5-1 新規。
 */
public class NotificationIB0002RequestHandler
        extends AbstractNotificationRequestHandler {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NotificationIB0002RequestHandler.java,v 1.2 2017/08/18 01:47:31 k-iijima Exp $";

    /**
     * <p>[概 要] handle メソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param clientId クライアントID
     * @param msg IMessage
     * @param reqObj RequestImpl
     * @throws ComwareCommunicationManagerException ビジネスシナリオ起動前に発生した異常
     */
    public void handle(String clientId, IMessage msg, RequestImpl reqObj) 
            throws ComwareCommunicationManagerException {

        // 受信電文を設定 ⇒ これで自動的にScenarioContent に設定される。
        reqObj.setBusinessObjects(ICsMessage.REQUEST_MESSAGE_KEY, (IBusinessObject) msg);
    }
}

/*
 * $Log: NotificationIB0002RequestHandler.java,v $
 * Revision 1.2  2017/08/18 01:47:31  k-iijima
 * コメント修正
 *
 */
