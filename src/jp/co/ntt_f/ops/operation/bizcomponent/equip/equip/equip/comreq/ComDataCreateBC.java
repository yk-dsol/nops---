package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.comreq;

import javax.jms.JMSException;
import javax.naming.NamingException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.soap.ISoapMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.JmsConnectionFactoryConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.mdb.equip.equip.equip.comreq.ComDataCreateMdbMessageBO;
import jp.co.ntt_f.ops.operation.soap.equip.ComDataCreateRequestBO;
import jp.co.ntt_f.ops.operation.soap.equip.ComDataCreateResponseBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 全国共通データ変更要求の応答（SORP）を行うビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 松田 哲郎
 */
public final class ComDataCreateBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ComDataCreateBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(ComDataCreateBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "全国共通データ変更要求応答機能";

    /**
     * 応答のステータスは０：正常です。
     */

    private static final String STATUS_0 = "0";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public ComDataCreateBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("Start " + this.getClass().getName());
        }

        ComDataCreateRequestBO req = (ComDataCreateRequestBO) context.get(ISoapMessage.REQUEST_MESSAGE_KEY);
        ComDataCreateResponseBO res = (ComDataCreateResponseBO) context.get(ISoapMessage.RESPONSE_MESSAGE_KEY);

        ComDataCreateMdbMessageBO mdbMessageBO = new  ComDataCreateMdbMessageBO();
                    mdbMessageBO.setSenderFunctionId(FUNCTION_NAME);

        // 全国共通データ変更要求応答送信（SORP）する。
        try {
            mdbMessageBO.setUserId(req.getUserId());
            mdbMessageBO.setOpcSbtCd(Integer.parseInt(req.getOpcSbtCd()));
            if (MHH.isDebug()) {
                MHH.debug("全国共通データ変更要求送信");
            }

            sendJmsQueueMessage(
                    JmsConnectionFactoryConstants.JMS_CONNECTION_FACTORY,
                    ComDataCreateMdbMessageBO.COM_QUEUE,
                    mdbMessageBO
            );

            res.setReturnCd(STATUS_0);

            if (MHH.isDebug()) {
                MHH.debug("全国共通データ変更要求送信AFTER");
                MHH.debug("ComDataCreateMdbMessageBO====>step3東西OPC識別CD->" + mdbMessageBO.getOpcSbtCd());
            }

        } catch (NamingException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (JMSException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug("End " + this.getClass().getName());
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
 * $Log: ComDataCreateBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */

