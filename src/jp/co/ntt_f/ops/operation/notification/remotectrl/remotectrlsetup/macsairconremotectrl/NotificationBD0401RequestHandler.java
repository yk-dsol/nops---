package jp.co.ntt_f.ops.operation.notification.remotectrl.remotectrlsetup.macsairconremotectrl;

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.nttcom.raspberry.common.connection.IMessage;
import jp.co.nttcom.raspberry.common.connection.RequestImpl;
import jp.co.nttcom.raspberry.services.clientnotification.AbstractNotificationRequestHandler;
import jp.co.nttcom.raspberry.services.clientnotification.ComwareCommunicationManagerException;


/**
 * <p>[概 要] NotificationBD0401RequestHandler クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 自動生成されたソースです。NotificationMessage01RequestHandler</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author NTTコムウェア RaspberryAutoCreate
 * @author NTTコムウェア
 */
public class NotificationBD0401RequestHandler
        extends AbstractNotificationRequestHandler {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NotificationBD0401RequestHandler.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(NotificationBD0401RequestHandler.class);


    //--------------------------------------------------------------------------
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

        if (MHH.isDebug()) {
            MHH.debug("「ＭＡＣＳ空調遠隔制御画面」リクエストハンドラ開始");
        }

        // 受信電文を設定 ⇒ これで自動的にScenarioContent に設定される
        reqObj.setBusinessObjects(ICsMessage.REQUEST_MESSAGE_KEY, (IBusinessObject) msg);

        if (MHH.isDebug()) {
            MHH.debug("「ＭＡＣＳ空調遠隔制御画面」リクエストハンドラ終了");
        }
    }
}
/*
 * $Log: NotificationBD0401RequestHandler.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
