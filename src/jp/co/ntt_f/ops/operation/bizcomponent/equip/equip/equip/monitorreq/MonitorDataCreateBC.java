package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.util.ArrayList;

import javax.jms.JMSException;
import javax.naming.NamingException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.soap.AbstractSoapRequestMessage;
import jp.co.ntt_f.ops.base.message.soap.ISoapMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.MonitorDataCreateBilMdbMessageBO;
import jp.co.ntt_f.ops.common.bizcomponent.data.MonitorDataCreateReMdbMessageBO;
import jp.co.ntt_f.ops.common.bizcomponent.data.MonitorDataCreateSnmpMdbMessageBO;
import jp.co.ntt_f.ops.common.constants.JmsConnectionFactoryConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.EquipFunctionConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 監視依頼要求応答として送信（SOAP）するビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class MonitorDataCreateBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorDataCreateBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(MonitorDataCreateBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視依頼要求応答送信機能";

    /**
     * コンテキストから要求電文を取得するためのキーです。
     */
    private static final String REQUEST_TABLE_DATA_KEY = "REQUEST_TABLE_DATA_KEY";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MonitorDataCreateBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 監視依頼要求応答として送信（SOAP)する処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("＿▲" + FUNCTION_NAME + " 開始▲＿");
        }

        if (MHH.isDebug()) {
            MHH.debug("監視依頼要求のデータ " + context.get(REQUEST_TABLE_DATA_KEY).toString());
        }

        AbstractSoapRequestMessage req = (AbstractSoapRequestMessage) context.get(ISoapMessage.REQUEST_MESSAGE_KEY);
        int opcSbtCd = Integer.parseInt(req.getOpcSbtCd());

        // bil messageBo
        MonitorDataCreateBilMdbMessageBO mdbBilMessageBO = new  MonitorDataCreateBilMdbMessageBO();
        mdbBilMessageBO.setSenderFunctionId(EquipFunctionConstants.FUNCTION_ID);
        mdbBilMessageBO.setSenderFunctionName(FUNCTION_NAME);
        mdbBilMessageBO.setOpcSbtCd(opcSbtCd);
        // re messageBo
        MonitorDataCreateReMdbMessageBO mdbReMessageBO = new  MonitorDataCreateReMdbMessageBO();
        mdbReMessageBO.setSenderFunctionId(EquipFunctionConstants.FUNCTION_ID);
        mdbReMessageBO.setSenderFunctionName(FUNCTION_NAME);
        mdbReMessageBO.setOpcSbtCd(opcSbtCd);
        // snmp messageBo
        MonitorDataCreateSnmpMdbMessageBO mdbSnmpMessageBO = new  MonitorDataCreateSnmpMdbMessageBO();
        mdbSnmpMessageBO.setSenderFunctionId(EquipFunctionConstants.FUNCTION_ID);
        mdbSnmpMessageBO.setSenderFunctionName(FUNCTION_NAME);
        mdbSnmpMessageBO.setOpcSbtCd(opcSbtCd);

        ArrayList list = ((ArrayList)context.get(REQUEST_TABLE_DATA_KEY));

        // 監視依頼要求応答として送信（SOAP）する。
        try {

            ArrayList lstBil = (ArrayList) list.get(0);     // ビルのデータ
            if (!lstBil.isEmpty()) {
                // send jmsMessage to Bil
                if (MHH.isDebug()) {
                    MHH.debug("監視依頼要求応答として送信 Bil >>" + lstBil.toString());
                }
                mdbBilMessageBO.setListBil(lstBil);
                sendJmsQueueMessage(
                        JmsConnectionFactoryConstants.JMS_CONNECTION_FACTORY,
                        MonitorDataCreateBilMdbMessageBO.BIL_QUEUE,
                        mdbBilMessageBO
                );
            }

            ArrayList lstRe = (ArrayList) list.get(1);       // ＲＥのデータ
            if (!lstRe.isEmpty()) {
                // send jmsMessage to Re
                if (MHH.isDebug()) {
                    MHH.debug("監視依頼要求応答として送信 Re >>" + lstRe.toString());
                }
                mdbReMessageBO.setListRe(lstRe);
                sendJmsQueueMessage(
                        JmsConnectionFactoryConstants.JMS_CONNECTION_FACTORY,
                        MonitorDataCreateReMdbMessageBO.RE_QUEUE,
                        mdbReMessageBO
                );
            }

            ArrayList lstSnmp = (ArrayList) list.get(2);    // ＳＮＭＰのデータ
            if (!lstSnmp.isEmpty()) {
                // send jmsMessage to Snmp
                if (MHH.isDebug()) {
                    MHH.debug("監視依頼要求応答として送信 Snmp >>" + lstSnmp.toString());
                }
                mdbSnmpMessageBO.setListSnmp(lstSnmp);
                sendJmsQueueMessage(
                        JmsConnectionFactoryConstants.JMS_CONNECTION_FACTORY,
                        MonitorDataCreateSnmpMdbMessageBO.SNMP_QUEUE,
                        mdbSnmpMessageBO
                );
            }
        } catch (NamingException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (JMSException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug("＿▼" + FUNCTION_NAME + " 終了▼＿");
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
 * $Log: MonitorDataCreateBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */

