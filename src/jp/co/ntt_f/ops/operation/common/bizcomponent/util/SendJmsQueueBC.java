package jp.co.ntt_f.ops.operation.common.bizcomponent.util;

import javax.jms.JMSException;
import javax.naming.NamingException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 共通JMSQueueメッセージ送信処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] JMS Queue にメッセージを送信して、
 *            Message-Driven Bean に非同期処理を委託します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/19 梅崎 聡 CWK2-0011 SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 平田 幸士
 * @author 2006/04/19 梅崎 聡 CWK2-0011 SP 故障対応
 */
public class SendJmsQueueBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SendJmsQueueBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static String functionName = "共通JMSQueueメッセージ送信処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    // CWK2-0011SP 修正開始
//  private static final MessageHandlingHelper MHH = MessageHandlerUtil
//                  .getMessageHandlingHelper(MessageSendBC.class);
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(SendJmsQueueBC.class);
    // CWK2-0011SP 修正終了

    /**
     * 各処理の開始時に出力するログのメッセージIDです。
     */
    public static final String INFO_START = "LZ00106";

    /**
     * 各処理の終了時に出力するログのメッセージIDです。
     */
    public static final String INFO_END = "LZ00107";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "SendJmsQueueBC";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SendJmsQueueBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SendJmsQueueBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 開始ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {
        SendJmsQueueBO msgBO = (SendJmsQueueBO) context.get(SendJmsQueueBO.PARAM_KEY);

        // 開始ログ
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(functionName);
        infoLogHelper.setUserId(msgBO.getUserId());
        infoLogHelper.setMessageId(INFO_START);
        infoLogHelper.setMessageValues
            (new Object[] {functionName + "(" + msgBO.getMessage().getSenderFunctionName() + ")"});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] 共通JMSQueueメッセージ送信処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 共通電文送信処理に失敗した場合
     * @throws EscapeBusinessComponentException 共通電文送信処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        // 共通JMSQueueメッセージ送信用電文の取得
        SendJmsQueueBO msgBO = (SendJmsQueueBO) context.get(SendJmsQueueBO.PARAM_KEY);

        try {

            if (MHH.isDebug()) {
                MHH.debug("共通JMSQueueメッセージ送信用電文：" + msgBO.toString());
            }

            // 共通JMSQueueメッセージの送信
            sendJmsQueueMessage(msgBO.getConnectionFactory(), msgBO.getQueueName(), msgBO.getMessage());

        } catch (NamingException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (JMSException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        SendJmsQueueBO msgBO = (SendJmsQueueBO) context.get(SendJmsQueueBO.PARAM_KEY);

        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(functionName);
        infoLogHelper.setMessageId(INFO_END);
        infoLogHelper.setMessageValues
            (new Object[] {functionName + "(" + msgBO.getMessage().getSenderFunctionName() + ")"});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return functionName;
    }
}

/*
 * $Log: SendJmsQueueBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */