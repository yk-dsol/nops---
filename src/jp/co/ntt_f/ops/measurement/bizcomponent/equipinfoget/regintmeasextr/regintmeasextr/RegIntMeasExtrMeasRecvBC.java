package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.regintmeasextr.regintmeasextr;

import javax.jms.JMSException;
import javax.naming.NamingException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.JmsConnectionFactoryConstants;
import jp.co.ntt_f.ops.measurement.bizcomponent.base.AbstractMeasurementBusinessComponent;
import jp.co.ntt_f.ops.measurement.mdb.equipinfoget.regintmeasextr.regintmeasextr.RegIntMeasExtrMeasAcceptMDB;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 定間隔計測採取計測受信処理を実行するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
public final class RegIntMeasExtrMeasRecvBC extends AbstractMeasurementBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasExtrMeasRecvBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = RegIntMeasExtrConstants.FUNCTION_NAME_RECV;

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(RegIntMeasExtrMeasRecvBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public RegIntMeasExtrMeasRecvBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] 定間隔計測採取計測受信処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // 電文取得
        IEisMessage msg = (IEisMessage)context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        try {
            // JMS Queue にメッセージを送信
            sendJmsQueueMessage(JmsConnectionFactoryConstants.JMS_CONNECTION_FACTORY,
                                RegIntMeasExtrMeasAcceptMDB.QUEUE, msg);
        } catch (NamingException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (JMSException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }

}

/*
 * $Log: RegIntMeasExtrMeasRecvBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
