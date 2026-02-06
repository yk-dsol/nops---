package jp.co.ntt_f.ops.mediation.base.services.timer;

import jp.co.nttcom.parts.io.MessageHandlingHelper;

import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.mediation.base.services.eis.mure.LoadInfo;
import jp.co.ntt_f.ops.mediation.base.services.eis.mure.MureCommonInfo;
import jp.co.ntt_f.ops.mediation.base.services.eis.mure.MureUtil;
import jp.co.ntt_f.ops.message.eis.mure.AsynchroLateReqBO;
import jp.co.ntt_f.ops.message.eis.mure.items.Kind;

/**
 * <p>[概 要] 高負荷状態解除タイマタスクです。</p>
 * <p>[詳 細] MURE/IMRE に非同期遅延要求（解除）電文を送信します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class HighLoadReleaseTimerTask extends AbstractMureTimerTask {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: HighLoadReleaseTimerTask.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * このタスクの実行機能名です。
     */
    private static final String FUNCTION_NAME = "高負荷状態解除タイマタスク処理";

    /**
     * デバッグログ出力用の Logger です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(HighLoadReleaseTimerTask.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRequesterName このタスクをスケジュールした機能の実行機能名
     * @param newIpAddress MURE/IMRE の IP アドレス
     */
    public HighLoadReleaseTimerTask(
        String newRequesterName,
        String newIpAddress
    ) {
        super(newRequesterName, FUNCTION_NAME, newIpAddress);
    }

    /**
     * <p>[概 要] 高負荷状態解除タイマタスク処理を実行します。</p>
     * <p>[詳 細] クラス説明を参照して下さい。</p>
     * <p>[備 考] 特にありません。</p>
     * @param mureInfo MURE/IMRE 共通情報
     */
    protected void action(MureCommonInfo mureInfo) {

        LoadInfo loadInfo = mureInfo.getLoadInfo();

        synchronized (loadInfo) {
            // すでに MURE/IMRE との着呼コネクションが切断されている場合は
            // 何もせずに処理を終了する
            if (!loadInfo.isAvailable()) {
                if (MHH.isDebug()) {
                    MHH.debug(MureUtil.editTraceLog(MureUtil.RLS004,
                        new Object[] {mureInfo.getIpAddress(), "1", this}));
                }
                return;
            }

            // すでにこのタスクがキャンセルされている場合は何もせずに処理を終了する
            if (loadInfo.getReleaseTimerTask() != this) {
                if (MHH.isDebug()) {
                    MHH.debug(MureUtil.editTraceLog(MureUtil.RLS004,
                        new Object[] {mureInfo.getIpAddress(), "2", this}));
                }
                return;
            }

            // 負荷情報に格納されているこのタスクへの参照をクリアする
            loadInfo.setReleaseTimerTask(null);

            AsynchroLateReqBO message = new AsynchroLateReqBO();
            message.setKind(Kind.RELEASE);

            // MURE/IMRE に非同期遅延要求 (解除) 電文を送信する
            if (!MureUtil.sendMessage(FUNCTION_NAME, mureInfo, message)) {
                return;
            }

            // 非同期遅延要求 (解除) 電文を送信したことを示す情報ログを出力する
            InformationLogHelper logHelper = new InformationLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setMessageId("LJ01023");
            logHelper.setMessageValues(new Object[] {mureInfo.getPathInfo()});
            logHelper.writeLog();
        }

    }

}

/*
 * $Log: HighLoadReleaseTimerTask.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
