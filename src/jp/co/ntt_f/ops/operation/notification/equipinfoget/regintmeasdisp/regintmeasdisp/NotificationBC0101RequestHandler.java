package jp.co.ntt_f.ops.operation.notification.equipinfoget.regintmeasdisp.regintmeasdisp;

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.nttcom.raspberry.common.connection.IMessage;
import jp.co.nttcom.raspberry.common.connection.RequestImpl;
import jp.co.nttcom.raspberry.services.clientnotification.AbstractNotificationRequestHandler;
import jp.co.nttcom.raspberry.services.clientnotification.ComwareCommunicationManagerException;


/**
 * <p>[概 要] NotificationBC0101RequestHandler クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 自動生成されたソースです。NotificationBC0101RequestHandler</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author NTTコムウェア RaspberryAutoCreate
 * @author NTTコムウェア
 */
public class NotificationBC0101RequestHandler extends
                AbstractNotificationRequestHandler {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NotificationBC0101RequestHandler.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(NotificationBC0101RequestHandler.class);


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

        MHH.debug("定間隔計測表示リクエストハンドラ開始");
        // 受信電文を設定 ⇒ これで自動的にScenarioContent に設定される。
        reqObj.setBusinessObjects(ICsMessage.REQUEST_MESSAGE_KEY,
                        (IBusinessObject) msg);
        MHH.debug("定間隔計測表示リクエストハンドラ終了");
    }
}

/*
 * $Log: NotificationBC0101RequestHandler.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
