package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.confirmalarm.confirmalarmdetail;

import javax.jms.JMSException;
import javax.naming.NamingException;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.JmsConnectionFactoryConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 警報確認、及び警報履歴に登録・更新呼び出しコンポーネントです。</p>
 * <p>[詳 細] 警報確認、及び警報履歴に登録・更新呼び出しを担うクラスです。
 *            非同期処理(Message-Driven Bean)クラスを呼び出し、登録・更新処理を行います。</p>
 * <p>[備 考] 警報確認、及び警報履歴に挿入・更新呼び出しトランザクションクラスから呼び出されます。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 久保 崇
 */
public class ConfirmAlarmEntryOrUpdBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ConfirmAlarmEntryOrUpdBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報確認非同期処理呼出し処理";

    /**
     * システムエラーの場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String SYSTEM_ERROR_LOG = "LZ00104";

    /**
     * JMS キュー名です。
     */
    private static final String JMS_QUEUE_NAME = "jms/ConfirmAlarmEntryOrUpdMDBQueue";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(ConfirmAlarmEntryOrUpdBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public ConfirmAlarmEntryOrUpdBC(BusinessComponentContext context) {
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
            ConfirmAlarmBO req = (ConfirmAlarmBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
            if (MHH.isDebug()) {
                MHH.debug("ConfirmAlarmEntryOrUpdBC sendJmsQueueMessage Start");
            }
            // 警報確認非同期処理実行
            sendJmsQueueMessage(JmsConnectionFactoryConstants.JMS_CONNECTION_FACTORY,
                    JMS_QUEUE_NAME,
                    req);
            if (MHH.isDebug()) {
                MHH.debug("ConfirmAlarmEntryOrUpdBC sendJmsQueueMessage End");
            }
            // 処理ステータスを結果電文へ格納
            req.setProcessResult(ProcessResultConstants.NORMAL);
            // 結果電文をコンポーネントコンテキストに格納
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, req);

        } catch (NamingException nex) {
            writeErrorLog(context, nex);
            throw new BusinessComponentException(nex.getMessage(), nex);
        } catch (JMSException jmsex) {
            writeErrorLog(context, jmsex);
            throw new BusinessComponentException(jmsex.getMessage(), jmsex);
        } catch (Exception e) {
            writeErrorLog(context, e);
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

    /**
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @param ex 異常ログの出力原因となった例外
     */
    private void writeErrorLog(BusinessComponentContext context,
            Exception ex) {
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setMessageId(SYSTEM_ERROR_LOG);
        AbstractCsMessage req = (AbstractCsMessage) context
                        .get(ICsMessage.REQUEST_MESSAGE_KEY);
        logHelper.setUserId(req.getUserId());
        logHelper.setException(ex);
        logHelper.writeLog();
    }

}

/*
 * $Log: ConfirmAlarmEntryOrUpdBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */