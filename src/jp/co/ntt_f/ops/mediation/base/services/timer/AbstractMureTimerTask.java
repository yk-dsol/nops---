package jp.co.ntt_f.ops.mediation.base.services.timer;

import java.util.TimerTask;

import jp.co.nttcom.parts.io.MessageHandlingHelper;

import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.ServerExecutionLogHelper;
import jp.co.ntt_f.ops.mediation.base.services.eis.mure.MureCommonInfo;
import jp.co.ntt_f.ops.mediation.base.services.eis.mure.MureCommonInfoHolder;
import jp.co.ntt_f.ops.mediation.base.services.eis.mure.MureUtil;

/**
 * <p>[概 要] MURE/IMRE 管理タイマで実行されるタイマタスクの骨格実装です。</p>
 * <p>[詳 細] タスクで実行されるアクションのテンプレートを提供します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public abstract class AbstractMureTimerTask extends TimerTask {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractMureTimerTask.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログ出力用の Logger です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(AbstractMureTimerTask.class);

    /**
     * このタスクをスケジュールした機能の実行機能名です。
     */
    private final String requesterName;

    /**
     * このタスクの実行機能名です。
     */
    private final String executorName;

    /**
     * MURE/IMRE の IP アドレスです。
     */
    private final String ipAddress;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRequesterName このタスクをスケジュールした機能の実行機能名
     * @param newExecutorName このタスクの実行機能名
     * @param newIpAddress MURE/IMRE の IP アドレス
     */
    protected AbstractMureTimerTask(
        String newRequesterName,
        String newExecutorName,
        String newIpAddress
    ) {

        super();

        requesterName = newRequesterName;
        executorName = newExecutorName;
        ipAddress = newIpAddress;

    }

    /**
     * <p>[概 要] このタスクをスケジュールした機能の実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このタスクをスケジュールした機能の実行機能名
     */
    public final String getRequesterName() {
        return requesterName;
    }

    /**
     * <p>[概 要] このタスクの実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このタスクの実行機能名
     */
    public final String getExecutorName() {
        return executorName;
    }

    /**
     * <p>[概 要] このタスクによって実行されるアクションです。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>サーバ実行ログを出力します。</li>
     * <li>MURE/IMRE の IP アドレスより MURE/IMRE 共通情報を取得します。
     *     MURE/IMRE 共通情報が存在しない場合は何もせずに処理を終了します。</li>
     * <li>action メソッドを実行します。</li>
     * </ol>
     * <p>[備 考] 通信サーバと MURE/IMRE とのコネクションがすでに切断されていると
     *            判断した場合、このメソッドは何もせずに処理を終了します。</p>
     */
    public final void run() {

        // サーバ実行ログを出力する
        writeExecutionLog();

        // MURE/IMRE 共通情報を取得する
        MureCommonInfo mureInfo = getMureCommonInfo();

        if (mureInfo == null) {
            return;
        }

        try {
            // タスク固有のアクションを実行する
            action(mureInfo);
        } catch (RuntimeException runEx) {
            // 実行時例外が発生した場合はシステム異常ログを出力する
            writeFatalErrorLog("LZ00104", null, runEx);
        }

    }

    /**
     * <p>[概 要] 具象クラスによって実行されるアクションです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param mureInfo MURE/IMRE 共通情報
     */
    protected abstract void action(MureCommonInfo mureInfo);

    /**
     * <p>[概 要] システム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージ ID
     * @param messageValues メッセージのプレースホルダに設定する文字列の配列
     * @param t システム異常ログを出力する原因となった例外
     */
    protected final void writeFatalErrorLog(
        String messageId,
        Object[] messageValues,
        Throwable t
    ) {

        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(executorName);
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(messageValues);
        logHelper.setException(t);
        logHelper.writeLog();

    }

    /**
     * <p>[概 要] サーバ実行ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void writeExecutionLog() {

        StringBuffer sb = new StringBuffer();
        sb.append("ipAddress = ");
        sb.append(ipAddress);
        sb.append(", task = ");
        sb.append(this);

        ServerExecutionLogHelper logHelper = new ServerExecutionLogHelper();
        logHelper.setRequesterName(requesterName);
        logHelper.setRequestOrResponse(true);
        logHelper.setExecutorName(executorName);
        logHelper.setMessageTrace(new String(sb));
        logHelper.writeLog();

    }

    /**
     * <p>[概 要] MURE/IMRE 共通情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] MURE/IMRE 共通情報が存在しない場合は null を返します。</p>
     * @return MURE/IMRE 共通情報
     */
    private MureCommonInfo getMureCommonInfo() {

        MureCommonInfoHolder holder = MureCommonInfoHolder.getInstance();
        MureCommonInfo mureInfo = holder.get(ipAddress);

        if ((mureInfo == null) && MHH.isDebug()) {
            MHH.debug(MureUtil.editTraceLog(
                MureUtil.RUN001, new Object[] {ipAddress, this}));
        }

        return mureInfo;

    }

}

/*
 * $Log: AbstractMureTimerTask.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
