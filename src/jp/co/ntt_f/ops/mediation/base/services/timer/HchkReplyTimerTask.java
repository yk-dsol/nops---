package jp.co.ntt_f.ops.mediation.base.services.timer;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;
import jp.co.nttcom.raspberry.integration.systemconnection.inbound.IInboundConnectionPathInfo;
import jp.co.nttcom.raspberry.integration.systemconnection.inbound.simple.ISimpleEisInboundConnection;

import jp.co.ntt_f.ops.base.services.eis.CommonEisManager;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
//CWK2-0067FC2 削除行
//import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.mediation.base.constants.MediationServerConstants;
import jp.co.ntt_f.ops.mediation.base.services.eis.mure.HealthCheckInfo;
import jp.co.ntt_f.ops.mediation.base.services.eis.mure.MureCommonInfo;
import jp.co.ntt_f.ops.mediation.base.services.eis.mure.MureUtil;

/**
 * <p>[概 要] ヘルスチェック応答タイマタスクです。</p>
 * <p>[詳 細] (以下を参照)</p>
 * <ol type="1">
 * <li>ヘルスチェック応答タイムアウト回数が規定回数未満の場合</li>
 * <ul>
 * <li>MURE/IMRE にヘルスチェック要求電文を再送信します。</li>
 * <li>ヘルスチェック要求電文の送信に成功した場合は以下の処理を実行します。</li>
 * <ul>
 * <li>ヘルスチェック応答タイマタスクをスケジュールします。</li>
 * </ul>
 * <li>ヘルスチェック要求電文の送信に失敗した場合は以下の処理を実行します。</li>
 * <ul>
 * <li>通信異常発生のためヘルスチェックを終了することを示すシステム異常ログを
 *     出力します。</li>
 * </ul>
 * <li>ヘルスチェック応答タイムアウト回数が規定回数以上の場合</li>
 * <ul>
 * <li>ヘルスチェック応答タイムアウトのため MURE/IMRE との着呼コネクションを
 *     切断することを示す情報ログを出力します。</li>
 * <li>MURE/IMRE との着呼コネクションを切断します。</li>
 * </ul>
 * </ol>
 * <p>[備 考] ヘルスチェック要求電文の送信に失敗したということは「切断処理を
 *            今まさに実行しようとしている」か「切断処理の実行待ち」かの
 *            いずれかの状態であるとします。このため、ヘルスチェック要求電文の
 *            送信に失敗した場合はその時点でヘルスチェックを終了します。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0091PT  対応。<br>
 *            CWK2-0067FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 * @author 2006/08/03 重井 真 CWK2-0067FC2 メッセージ種別変更
 */
public final class HchkReplyTimerTask extends AbstractHchkTimerTask {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: HchkReplyTimerTask.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * このタスクの実行機能名です。
     */
    private static final String FUNCTION_NAME = "ヘルスチェック応答タイマタスク処理";

    /**
     * ヘルスチェック応答タイムアウト回数の最大値です。
     */
    //private static final int MAX_REPLY_TIMEOUT_COUNT = 2;
    private static final int MAX_REPLY_TIMEOUT_COUNT = 1;    //2010.8.4 正式に変更

    /**
     * デバッグログ出力用の Logger です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(HchkReplyTimerTask.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRequesterName このタスクをスケジュールした機能の実行機能名
     * @param newIpAddress MURE/IMRE の IP アドレス
     */
    public HchkReplyTimerTask(
        String newRequesterName,
        String newIpAddress
    ) {
        super(newRequesterName, FUNCTION_NAME, newIpAddress);
    }

    /**
     * <p>[概 要] ヘルスチェック応答タイマタスク処理を実行します。</p>
     * <p>[詳 細] クラス説明を参照して下さい。</p>
     * <p>[備 考] 特にありません。</p>
     * @param mureInfo MURE/IMRE 共通情報
     */
    protected void action(MureCommonInfo mureInfo) {

        String ipAddress = mureInfo.getIpAddress();
        HealthCheckInfo hchkInfo = mureInfo.getHealthCheckInfo();
        boolean doDisconnection = false;

        synchronized (hchkInfo) {
            // すでに MURE/IMRE との着呼コネクションが切断されている場合は
            // 何もせずに処理を終了する
            if (!hchkInfo.isAvailable()) {
                if (MHH.isDebug()) {
                    MHH.debug(MureUtil.editTraceLog(
                        MureUtil.REP004, new Object[] {ipAddress, "1", this}));
                }
                return;
            }

            // すでにこのタスクがキャンセルされている場合は何もせずに処理を終了する
            if (hchkInfo.getReplyTimerTask() != this) {
                if (MHH.isDebug()) {
                    MHH.debug(MureUtil.editTraceLog(
                        MureUtil.REP004, new Object[] {ipAddress, "2", this}));
                }
                return;
            }

            // ヘルスチェック応答タイムアウト回数をカウントアップする
            int replyTimeOutCount = hchkInfo.increaseReplyTimeOutCount();

            if (replyTimeOutCount < MAX_REPLY_TIMEOUT_COUNT) {
                // ヘルスチェック応答タイムアウト回数が規定回数未満なら
                // MURE/IMRE にヘルスチェック要求電文を再送信する
                if (!sendHealthCheckRequestMessage(mureInfo)) {
                    return;
                }

                // ヘルスチェック応答タイマタスクをスケジュールする
                HchkReplyTimer replyTimer = HchkReplyTimer.getInstance();
                HchkReplyTimerTask newReplyTimerTask = replyTimer.schedule(ipAddress);

                // 今回スケジュールしたタスクをヘルスチェック情報に格納する
                hchkInfo.setReplyTimerTask(newReplyTimerTask);
            } else {
                // ヘルスチェック応答タイムアウト回数が規定回数以上なら
                // MURE/IMRE との着呼コネクションを切断する。
                // ただし、切断処理で再帰的にヘルスチェック情報のロックを
                // 獲得しないように synchronized ブロックの外で切断する
                doDisconnection = true;

                // ヘルスチェック情報に格納されているこのタスクへの参照をクリアする
                hchkInfo.setReplyTimerTask(null);
            }
        }

        if (doDisconnection) {
            disconnectEisConnection(mureInfo);
        }

    }

    /**
     * <p>[概 要] MURE/IMRE との着呼コネクションを切断します。</p>
     * <p>[詳 細] ヘルスチェック応答タイムアウト回数が規定回数以上の場合の処理です。
     *            詳細はクラス説明を参照して下さい。</p>
     * <p>[備 考] 特にありません。</p>
     * @param mureInfo MURE/IMRE 共通情報
     */
    private void disconnectEisConnection(MureCommonInfo mureInfo) {

        CommonEisManager em = CommonEisManager.getInstance();
        IInboundConnectionPathInfo pathInfo = mureInfo.getPathInfo();
        ISimpleEisInboundConnection simpleConn = null;

        try {
            // MURE/IMRE との着呼コネクションを取得する
            simpleConn = em.getInboundConnection(
                MediationServerConstants.INBOUND_MURE, pathInfo);
        } catch (ComwareEisConnectionException connEx) {
            //CWK2-0067FC2 修正開始
            // MURE/IMRE との着呼コネクションを取得できない場合はすでに
            // 着呼コネクションが切断されているので情報ログを出力して
            // 処理を終了する
            //WarningLogHelper warnLogHelper = new WarningLogHelper();
            //warnLogHelper.setExecutorName(FUNCTION_NAME);
            //warnLogHelper.setMessageId("LJ01025");
            //warnLogHelper.setMessageValues(new Object[] {pathInfo});
            //warnLogHelper.setException(connEx);
            //warnLogHelper.writeLog();
            InformationLogHelper infoLogHelper = new InformationLogHelper();
            infoLogHelper.setExecutorName(FUNCTION_NAME);
            infoLogHelper.setMessageId("LJ01025");
            infoLogHelper.setMessageValues(new Object[] {pathInfo});
            infoLogHelper.writeLog();
            //CWK2-0067FC2 修正終了
            return;
        }

        // MURE/IMRE との着呼コネクションを切断する
        try {
            simpleConn.disconnectAsync();

            // MURE/IMRE との着呼コネクションを切断したことを示す情報ログを出力する
            InformationLogHelper infoLogHelper = new InformationLogHelper();
            infoLogHelper.setExecutorName(FUNCTION_NAME);
            infoLogHelper.setMessageId("LJ01020");
            infoLogHelper.setMessageValues(new Object[] {pathInfo});
            infoLogHelper.writeLog();
        } catch (ComwareEisConnectionException connEx) {
            FatalErrorLogHelper fatalLogHelper = new FatalErrorLogHelper();
            fatalLogHelper.setExecutorName(FUNCTION_NAME);
            fatalLogHelper.setMessageId("LZ00104");
            fatalLogHelper.setException(connEx);
            fatalLogHelper.writeLog();
        }

    }

}

/*
 * $Log: HchkReplyTimerTask.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
