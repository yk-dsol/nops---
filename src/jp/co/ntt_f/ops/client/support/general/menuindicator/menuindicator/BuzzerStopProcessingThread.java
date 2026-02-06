package jp.co.ntt_f.ops.client.support.general.menuindicator.menuindicator;

import java.lang.reflect.InvocationTargetException;
import javax.swing.SwingUtilities;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.AbstractAsyncFrame;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.control.AbstractMonitoringEventThread;
import jp.co.ntt_f.ops.client.support.common.ComJacob;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] ランプ・ブザーの停止処理を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/07/13 CWK2-0135PT2 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/07/13 西村 正英 初版
 */
final class BuzzerStopProcessingThread extends AbstractMonitoringEventThread  {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BuzzerStopProcessingThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(BuzzerStopProcessingThread.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame 処理中ダイアログの親フレーム
     */
    BuzzerStopProcessingThread(AbstractAsyncFrame newParentFrame) {

        super(newParentFrame, false);
    }

    /**
     * <p>[概 要] run() メソッドから最初に呼び出されます。preAction() の前の処理です。</p>
     * <p>[詳 細] createRunningDialog() で作成したダイアログを runningDialog へ設定し
     *            そのダイアログが null でない場合はそのダイアログを表示します。</p>
     * <p>[備 考] このメソッドでは suspendEventDispatch が true の場合は、
     *            非同期処理画面へ監視イベントの通知を中断していません。</p>
     */
    protected void initialize() {

        // 処理中ダイアログを取得
        runningDialog = createRunningDialog();
        // 処理中ダイアログを画面の中央に設定
        runningDialog.setBounds(ClientUtil.getCenterRectangle(runningDialog.getWidth(), runningDialog.getHeight()));

        // 処理中ダイアログが存在する場合
        if (runningDialog != null) {

            try {

                // AWTイベントディスパッチスレッドで非同期的に実行
                SwingUtilities.invokeAndWait(new Runnable() {
                    public void run() {
                        // 処理中ダイアログを表示
                        runningDialog.showDialog();
                    }
                });
            } catch (InterruptedException e) {

                // 対応する必要はありません
            } catch (InvocationTargetException e) {

                // 対応する必要はありません
            }
        }
    }

    /**
     * <p>[概 要] イベント処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void action() {

        if (MHH.isDebug()) {

            MHH.debug("メニューインジケータ機能：ランプ・ブザーの停止処理を非同期で行う為のスレッド開始");
        }

        String[] result = null;

        try {

            // ランプ・ブザーの制御処理をプライベートロック
            synchronized (TelegramSendStatus.getPatliteControlLock()) {

                TelegramSendStatus.getTimer().cancel();

                result = ComJacob.call("VBControl.clsF11Control", "fncPatliteStop_Main", null);
            }
        } catch (Exception e) {

            // 処理異常ログを出力
            ErrorLogHelper logHelper = new ErrorLogHelper();
            logHelper.setExecutorName(this.getParentFrame().getTitle());
            logHelper.setUserId(ClientCommonInfo.getInstance().getUserId());
            logHelper.setMessageId("LI01002");
            logHelper.setException(e);
            logHelper.writeLog();
        }

        if (MHH.isDebug()) {

            if (result != null) {

                MHH.debug("メニューインジケータ機能：ランプ・ブザーの停止処理の実行結果【 " + result[0].toString() + "】");
            }
            MHH.debug("メニューインジケータ機能：ランプ・ブザーの停止処理を非同期で行う為のスレッド終了");
        }
    }
}

/*
 * $Log: BuzzerStopProcessingThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */