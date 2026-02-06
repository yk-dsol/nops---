package jp.co.ntt_f.ops.mediation.base.services.timer;

import java.util.TimerTask;

import jp.co.nttcom.parts.io.MessageHandlingHelper;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.mediation.base.services.eis.mure.HealthCheckInfo;
import jp.co.ntt_f.ops.mediation.base.services.eis.mure.MureCommonInfo;
import jp.co.ntt_f.ops.mediation.base.services.eis.mure.MureUtil;

/**
 * <p>[概 要] ヘルスチェック要求タイマタスクです。</p>
 * <p>[詳 細] (以下を参照)</p>
 * <ol type="1">
 * <li>MURE/IMRE に対してヘルスチェック要求電文を送信します。</li>
 * <li>ヘルスチェック要求電文の送信に成功した場合は以下の処理を実行します。</li>
 * <ul>
 * <li>ヘルスチェック応答タイマタスクをスケジュールします。</li>
 * <li>次回分のヘルスチェック要求タイマタスクをスケジュールします。</li>
 * </ul>
 * <li>ヘルスチェック要求電文の送信に失敗した場合は以下の処理を実行します。</li>
 * <ul>
 * <li>通信異常発生のためヘルスチェックを終了することを示すシステム異常ログを
 *     出力します。</li>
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
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class HchkReqTimerTask extends AbstractHchkTimerTask {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: HchkReqTimerTask.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * このタスクの実行機能名です。
     */
    private static final String FUNCTION_NAME = "ヘルスチェック要求タイマタスク処理";

    /**
     * デバッグログ出力用の Logger です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(HchkReqTimerTask.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRequesterName このタスクをスケジュールした機能の実行機能名
     * @param newIpAddress MURE/IMRE の IP アドレス
     */
    public HchkReqTimerTask(
        String newRequesterName,
        String newIpAddress
    ) {
        super(newRequesterName, FUNCTION_NAME, newIpAddress);
    }

    /**
     * <p>[概 要] ヘルスチェック要求タイマタスク処理を実行します。</p>
     * <p>[詳 細] クラス説明を参照して下さい。</p>
     * <p>[備 考] 特にありません。</p>
     * @param mureInfo MURE/IMRE 共通情報
     */
    protected void action(MureCommonInfo mureInfo) {

        String ipAddress = mureInfo.getIpAddress();
        HealthCheckInfo hchkInfo = mureInfo.getHealthCheckInfo();

        synchronized (hchkInfo) {
            // すでに MURE/IMRE との着呼コネクションが切断されている場合は
            // 何もせずに処理を終了する
            if (!hchkInfo.isAvailable()) {
                if (MHH.isDebug()) {
                    MHH.debug(MureUtil.editTraceLog(
                        MureUtil.REQ004, new Object[] {ipAddress, this}));
                }
                return;
            }

            // 2010.08.04 正式に処理追加(start)
            // ヘルスチェック応答待ちの状態であれば、ヘルスチェック要求タイマ登録
            // を実行し処理を終了する
            if (hchkInfo.getReplyTimerTask() != null) {

                // 次回分のヘルスチェック要求タイマタスクをスケジュールする
                HchkReqTimer reqTimer = HchkReqTimer.getInstance(); 
                HchkReqTimerTask newRequestTimerTask = reqTimer.schedule(ipAddress);

                // 今回スケジュールしたヘルスチェック要求タイマタスクを
                // ヘルスチェック情報に格納する
                hchkInfo.setRequestTimerTask(newRequestTimerTask);
                return;
            }
            // 2010.08.04 正式に処理追加(end)

            // ヘルスチェック要求電文を送信する
            if (!sendHealthCheckRequestMessage(mureInfo)) {
                return;
            }

			// 2010.08.04 ヘルスチェック応答タイマを削除する必要が無いため削除
			// ---------------------- 削除開始
            // ヘルスチェック応答タイムアウト時間をヘルスチェック要求間隔以上に
            // 設定しているために、ヘルスチェック応答タイマタスクが実行待ちのまま
            // 残っている場合は、実行待ちのヘルスチェック応答タイマタスクを
            // キャンセルしてヘルスチェック応答タイマタスクの二重起動を防止する
            //cancelReplyTimerTask(ipAddress, hchkInfo.getReplyTimerTask());
			// --------------------- 削除終了

            // ヘルスチェック応答タイマタスクをスケジュールする
            HchkReplyTimer replyTimer = HchkReplyTimer.getInstance();
            HchkReplyTimerTask newReplyTimerTask = replyTimer.schedule(ipAddress);

            // 次回分のヘルスチェック要求タイマタスクをスケジュールする
            HchkReqTimer reqTimer = HchkReqTimer.getInstance();
            HchkReqTimerTask newRequestTimerTask = reqTimer.schedule(ipAddress);

            // 今回スケジュールしたタスクをヘルスチェック情報に格納する。
            // タスク実行前に MURE/IMRE との着呼コネクションが切断された場合は
            // 切断処理のほうでこれらのタスクが全てキャンセルされる
            hchkInfo.setRequestTimerTask(newRequestTimerTask);
            hchkInfo.setReplyTimerTask(newReplyTimerTask);

            // この時点でヘルスチェック応答タイムアウト回数のカウントは
            // 一からやり直しとなる
            hchkInfo.setReplyTimeOutCount(0);
        }

    }

    /**
     * <p>[概 要] ヘルスチェック応答タイマタスクをキャンセルします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ipAddress MURE/IMRE の IP アドレス
     * @param replyTimerTask ヘルスチェック応答タイマタスク
     */
    private void cancelReplyTimerTask(String ipAddress, TimerTask replyTimerTask) {

        if (replyTimerTask == null) {
            if (MHH.isDebug()) {
                MHH.debug(MureUtil.editTraceLog(
                    MureUtil.REP003, new Object[] {ipAddress}));
            }
            return;
        }

        boolean cancelled = replyTimerTask.cancel();

        if (cancelled && MHH.isDebug()) {
            MHH.debug(MureUtil.editTraceLog(
                MureUtil.REP002, new Object[] {ipAddress, replyTimerTask}));
        }

    }

}

/*
 * $Log: HchkReqTimerTask.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
