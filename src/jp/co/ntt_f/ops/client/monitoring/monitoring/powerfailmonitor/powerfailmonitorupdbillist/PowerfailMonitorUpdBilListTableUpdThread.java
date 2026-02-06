package jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.powerfailmonitorupdbillist;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import javax.swing.SwingUtilities;

import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.AbstractAsyncFrame;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.MonitoringDialog;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.control.AbstractMonitoringEventThread;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheException;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheManager;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 停電監視更新ビル一覧テーブルの更新を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/16 v2_2-18 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/16 原口 雅則 初版
 */
final class PowerfailMonitorUpdBilListTableUpdThread extends AbstractMonitoringEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailMonitorUpdBilListTableUpdThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
    .getMessageHandlingHelper(PowerfailMonitorUpdBilListTableUpdThread.class);

    /**
     * システムエラーの場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String ID_SYSTEM_ERROR_LOG = "LZ00104";

    /**
     * システムエラーの場合に出力する異常ダイアログログのメッセージＩＤです。
     */
    private static final String ID_SYSTEM_ERROR_DIALOG = "CZ00102";

    /**
     * エラーダイアログです。
     */
    private MonitoringDialog errorDialog = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 初期表示の場合に使用されます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentFrame 処理中ダイアログの親フレーム
     */
    public PowerfailMonitorUpdBilListTableUpdThread(AbstractAsyncFrame parentFrame) {

        super(parentFrame, true);
    }

    /**
     * <p>[概 要] run() メソッドから最初に呼び出されます。preAction() の前の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 処理中ダイアログを出力しないためにオーバーライドしています。</p>
     */
    protected void initialize() {

        // 自画面を非活性化
        parentFrame.setEnabled(false);
    }

    /**
     * <p>[概 要] イベント処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void action() {

        if (MHH.isDebug()) {
            MHH.debug("停電監視更新ビル一覧機能：テーブルの更新処理を非同期で行う為のスレッド開始");
        }

        // 停電監視更新ビル一覧機能で使用する警報キャッシュの参照処理のオブジェクトを生成
        PowerfailMonitorUpdBilListCacheReader reader = new PowerfailMonitorUpdBilListCacheReader();
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();

        try {

            // 警報キャッシュの参照処理を実行
            List billInfoList = (List) manager.readCache(reader, null);

            // ビル状況一覧（フィルタ）機能で使用する行グループリストを生成
            List rowGroupList = new ArrayList();

            // 警報情報リストより行グループリストを作成
            int alarmInfoListCount = billInfoList.size();
            if (alarmInfoListCount > 0) {

                for (int i = 0; i < alarmInfoListCount; i++) {

                    // 行グループリストに行グループを追加
                    rowGroupList.add(new PowerfailMonitorUpdBilListRowGroup(
                            (PowerfailMonitorUpdBilListBillInfo) billInfoList.get(i)));
                }

                // 並べ替え処理を実行
                Collections.sort(rowGroupList, new PowerfailMonitorUpdBilListComparator());

            } else {
                // データ無しの場合
                rowGroupList.add(PowerfailMonitorUpdBilListRowGroup.createNoDataRowGroup());
            }

            // 停電監視更新ビル一覧テーブルを更新
            ((PowerfailMonitorUpdBilListCL) this.getParentFrame()).updateTable(rowGroupList);

        } catch (AlarmCacheException e) {

            // システム異常ログを出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(this.getParentFrame().getTitle());
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(ID_SYSTEM_ERROR_LOG);
            logHelper.setException(e);
            logHelper.writeLog();

            // エラーダイアログを生成
            errorDialog = MonitoringDialog.createDialog(
                    this.getParentFrame(),
                    this.getParentFrame().getTitle(),
                    null,
                    DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR,
                    ID_SYSTEM_ERROR_DIALOG);
        }

        if (MHH.isDebug()) {
            MHH.debug("停電監視更新ビル一覧機能：テーブルの更新処理を非同期で行う為のスレッド終了");
        }
    }

    /**
     * <p>[概 要] action() の後の terminate() 前の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void preTerminate() {

        // 自画面を活性化
        parentFrame.setEnabled(true);
    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] エラーダイアログが存在する場合は表示します。</p>
     * <p>[備 考] このメソッドでは非同期処理画面へ監視イベントの通知を中断しています。</p>
     */
    protected void terminate() {

        // エラーダイアログが存在する場合
        if (errorDialog != null) {

            try {

                // AWTイベントディスパッチスレッドで非同期的に実行
                SwingUtilities.invokeAndWait(new Runnable() {
                    public void run() {
                        // エラーダイアログを表示
                        errorDialog.showDialog();
                    }
                });
            } catch (InterruptedException e) {

                // 対応する必要はありません
            } catch (InvocationTargetException e) {

                // 対応する必要はありません
            }
        }
    }
}

/*
 * $Log: PowerfailMonitorUpdBilListTableUpdThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
