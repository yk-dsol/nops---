package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.powerfailmonitor.powerfailconfirm;

import javax.jms.JMSException;
import javax.naming.NamingException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.JmsConnectionFactoryConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.monitoring.powerfailmonitor.powerfailconfirm.PowerfailConfirmReqMsgBO;
import jp.co.ntt_f.ops.message.cs.monitoring.powerfailmonitor.powerfailconfirm.PowerfailConfirmRsltMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 停電確認非同期処理の呼び出しコンポーネントです。</p>
 * <p>[詳 細] 停電確認非同期処理の呼び出しを担うクラスです。
 *            非同期処理(Message-Driven Bean)クラスを呼び出し、登録・更新処理を行います。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/22 v2_2-18 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/22 松宮 亜希 初版
 */
public final class PowerfailConfirmEntryOrUpdBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailConfirmEntryOrUpdBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "停電確認処理";

    /**
     * JMS キュー名です。
     */
    private static final String JMS_QUEUE_NAME = "jms/PowerfailConfirmEntryOrUpdMDBQueue";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
        .getMessageHandlingHelper(PowerfailConfirmEntryOrUpdBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public PowerfailConfirmEntryOrUpdBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        try {

            // 画面からの要求
            PowerfailConfirmReqMsgBO request = (PowerfailConfirmReqMsgBO ) context
                .get(ICsMessage.REQUEST_MESSAGE_KEY);

            // 結果電文を生成
            PowerfailConfirmRsltMsgBO response = new PowerfailConfirmRsltMsgBO(request);

            if (MHH.isDebug()) {
                MHH.debug("PowerfailConfirmEntryOrUpdBC sendJmsQueueMessage Start");
            }

            // 停電確認非同期処理実行
            sendJmsQueueMessage(JmsConnectionFactoryConstants.JMS_CONNECTION_FACTORY,
                    JMS_QUEUE_NAME, request);

            if (MHH.isDebug()) {
                MHH.debug("PowerfailConfirmEntryOrUpdBC sendJmsQueueMessage End");
            }

            // 処理結果に「正常」を設定する
            response.setProcessResult(ProcessResultConstants.NORMAL);

            // 結果電文をコンポーネントコンテキストに格納
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, response);

        } catch (NamingException nex) {
            throw new BusinessComponentException(nex.getMessage(), nex);
        } catch (JMSException jmsex) {
            throw new BusinessComponentException(jmsex.getMessage(), jmsex);
        } catch (Exception e) {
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
 * $Log: PowerfailConfirmEntryOrUpdBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
