package jp.co.ntt_f.ops.base.services.rmi.switchback;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.ServerExecutionLogHelper;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.monitoring.bizcomponent.base.switchback.StationedPathRecoverBC;

/**
 * <p>[概 要] 監視サーバ復旧処理の実行を監視サーバに対して直接要求するための
 *            リモートオブジェクトです。</p>
 * <p>[詳 細] 基本的に監視サーバ復旧処理は通信サーバを介して実行する必要が
 *            ありますが、アプリケーション入替など一部の特殊な状況ではこの
 *            リモートオブジェクトを介して監視サーバ復旧処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] CWK2-0241PT2 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/06/23 重井 真 初版
 */
public class MonitoringRecoveryManagerRMI implements IRecoveryManagerRMI {

    /**
     * 履歴情報格納変数です。
     */
    private String rcsid = "$Id: MonitoringRecoveryManagerRMI.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * サーバ側の実行機能名(処理名)です。
     */
    private static final String FUNCTION_NAME = "サーバ復旧機能（サーバ）";

    /**
     * クライアント側の実行機能名(処理名)です。
     */
    private static final String REQUESTER_NAME = "サーバ復旧機能（クライアント）";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MonitoringRecoveryManagerRMI() {
    }

    /**
     * <p>[概 要] 監視サーバ復旧処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMsg サーバ復旧要求電文
     * @return サーバ復旧応答電文
     */
    public ResRecoveryBO recover(ReqRecoveryBO reqMsg) {

        // 機能実行ログ（依頼）
        ServerExecutionLogHelper execLogHelper = new ServerExecutionLogHelper();
        execLogHelper.setRequestOrResponse(true);
        execLogHelper.setExecutorName(FUNCTION_NAME);
        execLogHelper.setRequesterName(REQUESTER_NAME);
        execLogHelper.setUserId(AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
        execLogHelper.setMessageTrace(reqMsg.toString());
        execLogHelper.writeLog();

        BusinessComponentContext context = new BusinessComponentContext();
        IBusinessComponent bc = new StationedPathRecoverBC(context);
        boolean wasCompleted = true;

        try {
            // 監視サーバ復旧処理を実行する
            bc.action();
        } catch (BusinessComponentException bizEx) {
            // StationedPathRecoverBC は BusinessComponentException をスローしないため、
            // 初版時点ではこのロジックが実際に実行されることはない点に注意。
            // この処理は BusinessComponentException がチェック例外であることに
            // 起因するコンパイルエラーを防ぐために記述している
            writeFatalErrorLog(bizEx);
            wasCompleted = false;
        } catch (EscapeBusinessComponentException escEx) {
            wasCompleted = false;
        }

        ResRecoveryBO resMsg = new ResRecoveryBO();

        // 監視サーバ復旧処理の処理結果に応じて応答電文のステータスを設定する
        if (wasCompleted) {
            // 正常
            resMsg.setStatus(ProcessResultConstants.NORMAL);
        } else {
            // 異常
            resMsg.setStatus(ProcessResultConstants.ERROR);
        }

        // 機能実行ログ（応答）
        execLogHelper.setRequestOrResponse(false);
        execLogHelper.setMessageTrace(resMsg.toString());
        execLogHelper.writeLog();

        return resMsg;

    }

    /**
     * <p>[概 要] システム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param t システム異常ログの出力原因となった例外
     */
    private void writeFatalErrorLog(Throwable t) {

        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();

        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
        logHelper.setMessageId("LZ00104");
        logHelper.setException(t);
        logHelper.writeLog();

    }

}

/*
 * $Log: MonitoringRecoveryManagerRMI.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
