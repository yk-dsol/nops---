package jp.co.ntt_f.ops.snmp.common.bizcomponent.monitoring.snmpconnect.snmptrap;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.LogUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.ServerExecutionLogHelper;
import jp.co.ntt_f.ops.snmp.base.AbstractTrapInitFin;
import jp.co.ntt_f.ops.snmp.base.InfoResponseBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
/**
 * <p>[概 要] Ｔｒａｐ受信クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, Parts 6.3, Westhawk's SNMP stack 4.13</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 兼子 英明
 */
public class TrapRequester extends AbstractTrapInitFin {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TrapRequester.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "Ｔｒａｐ受信";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(TrapRequester.class);

    /**
     * <p>[概 要] 受け取ったTrap結果から、集計処理もしくは送受信処理を要求します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param response SNMP送受信情報
     */
    public void trapReceipt(InfoResponseBO response) {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        BusinessComponentContext context = new BusinessComponentContext();

        context.put(SNMPTrapMessage.RESPONSE_MESSAGE_KEY, response);
        IBusinessComponent bc = new SNMPEquipTrapRecvFuncBT(context);

        String executorName = bc.getFunctionName();
        String userId = AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID);

        ServerExecutionLogHelper execLogHelper = new ServerExecutionLogHelper();

        execLogHelper.setRequesterName(FUNCTION_NAME);
        execLogHelper.setRequestOrResponse(true);
        execLogHelper.setExecutorName(executorName);
        execLogHelper.setUserId(userId);
        execLogHelper.setMessageTrace(bc.getBusinessComponentContext().toString());

        execLogHelper.writeLog();

        try {
            bc.action();
        } catch (EscapeBusinessComponentException escEx) {
            // 何もする必要がない
        } catch (BusinessComponentException bizEx) {
            FatalErrorLogHelper logHelper
                = LogUtil.createFatalErrorLogHelper(executorName, userId, bizEx);
            logHelper.writeLog();
        } catch (Exception ex) {
            writeFatalErrorLog(executorName, ex);
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "終了");
        }
    }

    /**
     * <p>[概 要] システム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param t システム異常ログの出力原因となった例外
     */
    private void writeFatalErrorLog(String functionName, Throwable t) {

        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();

        logHelper.setExecutorName(functionName);
        logHelper.setUserId(AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
        logHelper.setMessageId("LZ00104");
        logHelper.setException(t);

        logHelper.writeLog();

    }
}

/*
 * $Log: TrapRequester.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
