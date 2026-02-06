package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.healthcheck;

import java.util.TimerTask;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.LogUtil;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;

/**
 * <p>[概 要] 端末異常監視ヘルスチェックタイマータスククラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 笹本 雅也
 */
public final class DeleteTermInfoTimerTask extends TimerTask {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DeleteTermInfoTimerTask.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヘルスチェック管理機能からタイマー間のパラメータコンテキストです。
     */
    private BusinessComponentContext context;

    /**
     * タイマー処理対象端末管理IDです。
     */
    private String targetTermID;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] クライアントIDを設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContext パラメータコンテキストです。
     */
    public DeleteTermInfoTimerTask(BusinessComponentContext newContext) {
        context = newContext;
    }

    /**
     * <p>[概 要] 実行するタスクです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void run() {
        //ビジネストランザクションの実行
        HealthCheckManagerTroubleBT bt = new HealthCheckManagerTroubleBT(context);
        try {
            bt.action();
        } catch (EscapeBusinessComponentException escEx) {

        } catch (BusinessComponentException bizEx) {
            String executorName = bt.getFunctionName();
            FatalErrorLogHelper logHelper = LogUtil.createFatalErrorLogHelper(executorName, null, bizEx);
            logHelper.writeLog();

        } catch (Exception ex) {
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();

            String executorName = bt.getFunctionName();
            logHelper.setExecutorName(executorName);
            logHelper.setMessageId("LZ00104");
            logHelper.setException(ex);
            logHelper.writeLog();
        }
    }
}

/*
 * $Log: DeleteTermInfoTimerTask.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */