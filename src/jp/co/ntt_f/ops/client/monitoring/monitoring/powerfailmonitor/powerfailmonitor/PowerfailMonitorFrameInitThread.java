package jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.powerfailmonitor;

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
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.MonitoringEventDispatchThread;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.control.AbstractFrameInitThread;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.EventHistoryEntryThread;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheException;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheManager;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.MonitoringScreenManager;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorymanage.eventhistorymanage.MoniterinigEventHistoryBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 監視画面管理へ監視イベントリスナ（監視イベントフック）を登録し
 *            登録に成功した場合に警報キャッシュへ初期読み込みを行うスレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/25 v2_2-18 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/25 松宮 亜希 初版
 */
final class PowerfailMonitorFrameInitThread extends AbstractFrameInitThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailMonitorFrameInitThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
    .getMessageHandlingHelper(PowerfailMonitorFrameInitThread.class);

    /**
     * システムエラーの場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String SYSTEM_ERROR_LOG = "LZ00104";

    /**
     * システムエラーの場合に出力する異常ダイアログのメッセージＩＤです。
     */
    private static final String SYSTEM_ERROR_DIALOG = "CZ00102";

    /**
     * 停電監視機能で使用するイベント内容です。
     */
    private static final String EVENT_CONTENT = "停電監視表示";

    /**
     * 停電監視機能で使用するイベント履歴登録要求電文の電文 ID です。
     */
    private static final String REQUEST_MESSAGE_ID = "BA21001";

    /**
     * エラーダイアログです。
     */
    private MonitoringDialog errorDialog = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentFrame 親フレーム
     */
    public PowerfailMonitorFrameInitThread(AbstractAsyncFrame parentFrame) {

        super(parentFrame);
    }

    /**
     * <p>[概 要] 監視イベント通知リスナの管理へ監視イベントリスナ（監視イベントフック）を登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws Exception 何らかの例外が発生した場合
     */
    protected void registerMonitoringEventListener() throws Exception {

        // 監視イベントディスパッチスレッドへこの画面のフックを登録
        MonitoringEventDispatchThread.getInstance()
            .registerMonitoringEventHook(super.parentFrame.getMonitoringEventHook());

        // 停電監視画面を監視画面管理情報に登録
        Object[] param = {getParentFrame().getMonitoringEventHook(), null};
        MonitoringScreenManager.getInstance().putAlarmListener(PowerfailMonitorCL.FUNCTION_ID, param);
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
     * <p>[概 要] 画面初期処理を行います。
     *            preAction() の後の preTerminate() 前の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] このメソッドでは非同期処理画面へ監視イベントの通知を中断しています。</p>
     */
    protected void action() {

        if (MHH.isDebug()) {
            MHH.debug("停電監視機能：初期情報表示を非同期で行う為のスレッド開始");
        }

        // 停電監視機能で使用する行グループリスト
        List rowGroupList = new ArrayList();
        // 停電監視機能で使用する警報情報リスト
        List alarmInfoList = null;

        // 停電監視機能で使用する警報キャッシュの参照処理のオブジェクトを生成
        PowerfailMonitorCacheReader reader = new PowerfailMonitorCacheReader();
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();

        try {

            // 警報キャッシュの参照処理を実行
            alarmInfoList = (List) manager.readCache(reader, null);

            // 警報情報リストより行グループリストを作成
            int alarmInfoListCount = alarmInfoList.size();
            for (int i = 0; i < alarmInfoListCount; i++) {
                PowerfailMonitorAlarmInfo alarmInfo = (PowerfailMonitorAlarmInfo) alarmInfoList.get(i);
                rowGroupList.add(new PowerfailMonitorRowGroup(alarmInfo));
            }

            PowerfailMonitorCL frame = (PowerfailMonitorCL) this.getParentFrame();

            // 並べ替え処理を実行
            PowerfailMonitorSortCondition sortCondition = PowerfailMonitorSortCondition.getInstance();
            Collections.sort(rowGroupList, new PowerfailMonitorComparator(
                    sortCondition.getPriorityCode(), sortCondition.getPriorityOrder()));

            // 停電監視テーブルを更新
            frame.updateTable(rowGroupList);

        } catch (AlarmCacheException e) {

            // システム異常ログを出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(this.getParentFrame().getFunctionId());
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(SYSTEM_ERROR_LOG);
            logHelper.setException(e);
            logHelper.writeLog();

            // ダイアログを生成
            this.errorDialog = MonitoringDialog.createDialog(
                        this.getParentFrame(),
                        this.getParentFrame().getTitle(),
                        null,
                        DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_ERROR,
                        SYSTEM_ERROR_DIALOG);
        }

        if (MHH.isDebug()) {
            MHH.debug("停電監視機能：初期情報表示を非同期で行う為のスレッド終了");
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
                // falls through
            } catch (InvocationTargetException e) {
                // falls through
            }
        } else {

            // メニューインジケータからの起動の場合のみイベント履歴を登録する
            if (((PowerfailMonitorCL)this.getParentFrame()).getCp().getType() == PowerfailMonitorCP.TYPE_MENU) {

                // イベント履歴登録要求電文を生成
                MoniterinigEventHistoryBO requestMessage = new MoniterinigEventHistoryBO();

                // 電文IDをセット
                requestMessage.setMessageId(REQUEST_MESSAGE_ID);
                // 東西OPC識別CDをセット
                requestMessage.setOpcSbtCd(Integer.parseInt(ClientCommonInfo.getInstance().getConnOpcKbn()));
                // 項番ID
                requestMessage.setItemNumId(MoniterinigEventHistoryBO.ITEMNUMID_SELECT);
                // イベント内容
                requestMessage.setEventNaiyo(EVENT_CONTENT);

                // イベント履歴を非同期で登録する為のスレッド開始
                new EventHistoryEntryThread(requestMessage).start();
            }
        }
    }
}

/*
 * $Log: PowerfailMonitorFrameInitThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
