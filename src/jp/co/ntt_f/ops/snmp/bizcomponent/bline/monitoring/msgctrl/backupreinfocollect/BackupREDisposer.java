package jp.co.ntt_f.ops.snmp.bizcomponent.bline.monitoring.msgctrl.backupreinfocollect;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.LogUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CWK2-0090FC2 削除行
//import jp.co.ntt_f.ops.base.util.log.ServerExecutionLogHelper;
import jp.co.ntt_f.ops.snmp.base.AbstractSnmpDisposer;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 簡易ＲＥ情報収集処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, Parts 6.3, Westhawk's SNMP stack 4.13</p>
 * <p>[履 歴] 2006/08/30 CWK2-0090FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 兼子 英明
 * @author 2006/08/30 広瀬 直之 CWK2-0090FC2
 */
public class BackupREDisposer extends AbstractSnmpDisposer {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BackupREDisposer.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "簡易ＲＥ情報収集処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(BackupREDisposer.class);

    /**
     * <p>[概 要] コンストラクタ。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BackupREDisposer() {
    }

    /**
     * <p>[概 要] 簡易ＲＥ情報集計処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void execute() {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        if (MHH.isDebug()) {
            MHH.debug("レスポンス電文  " + response.toString());
        }

        BusinessComponentContext context = new BusinessComponentContext();

        context.put(BackupREInfoCollectMessage.RESPONSE_MESSAGE_KEY, response);
        IBusinessComponent bc = new BackupREInfoCollectBT(context);

        String executorName = bc.getFunctionName();
        String userId = AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID);

        // CWK2-0090FC2 削除開始
        //ServerExecutionLogHelper execLogHelper = new ServerExecutionLogHelper();
        //
        //execLogHelper.setRequesterName(FUNCTION_NAME);
        //execLogHelper.setRequestOrResponse(true);
        //execLogHelper.setExecutorName(executorName);
        //execLogHelper.setUserId(userId);
        //execLogHelper.setMessageTrace(bc.getBusinessComponentContext().toString());
        //
        //execLogHelper.writeLog();
        // CWK2-0090FC2 削除終了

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
 * $Log: BackupREDisposer.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
