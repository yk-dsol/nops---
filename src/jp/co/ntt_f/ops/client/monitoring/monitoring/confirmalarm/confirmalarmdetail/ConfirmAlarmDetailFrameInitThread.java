package jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmdetail;

import java.lang.reflect.InvocationTargetException;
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
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheManager;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.BillConfirmUpdateCacheWriter;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.BillInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.MonitoringScreenManager;
import jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmlist.ConfirmAlarmListAlarmInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmlist.ConfirmAlarmListCL;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 警報確認詳細画面表示のためのデータを取得します。
 *            そのため、警報確認詳細画面とは別スレッドで動作します。</p>
 * <p>[備 考] そのため、警報確認詳細画面とは別スレッドで動作します。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/XX/XX  初版。
 *            2007/01/10  v2_2-02 変更
 *            2007/11/04  v3_1-23 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 久保 崇
 * @author 2007/01/10 方 頴慧 v2_2-02 変更
 * @author 2007/11/04 方 頴慧 v3_1-23 変更
 */
final class ConfirmAlarmDetailFrameInitThread extends AbstractFrameInitThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ConfirmAlarmDetailFrameInitThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * システムエラーの場合に場合に出力する異常ログのメッセージIDです。
     */
    private static final String SYSTEM_ERROR_DIALOG = "CZ00102";

    /**
     * システムエラーの場合に出力する異常ログのメッセージIDです。
     */
    private static final String SYSTEM_ERROR_LOG = "LZ00104";

    /**
     * 呼び出し元画面です。
     */
    private ConfirmAlarmDetailCL parentFrame = null;

    /**
     * エラーダイアログです。
     */
    private MonitoringDialog errorDialog = null;

    /**
     * 画面引渡パラメータです。
     */
    ConfirmAlarmDetailCpIF cp = null;

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
        .getMessageHandlingHelper(ConfirmAlarmDetailFrameInitThread.class);


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame 呼び出し元画面
     * @param newCp 画面遷移パラメータ
     */
    protected ConfirmAlarmDetailFrameInitThread(AbstractAsyncFrame newParentFrame,
            ConfirmAlarmDetailCpIF newCp) {
        super(newParentFrame);
        this.cp = newCp;
        this.parentFrame = (ConfirmAlarmDetailCL) newParentFrame;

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

        // 警報確認詳細画面を監視画面管理情報に登録
        Object[] param = {getParentFrame().getMonitoringEventHook(), null};
        MonitoringScreenManager.getInstance().putAlarmListener(ConfirmAlarmDetailCL.FUNCTION_ID, param);
    }

    /**
     * <p>[概 要] 実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] @see jp.co.ntt_f.ops.client.base.control.AbstractEventThread#action()</p>
     */
    protected void action() {

        // 画面にパラメータをセット
        parentFrame.receiveParentParameter(cp);

        // 警報確認詳細機能で使用する警報情報リスト
        List confirmAlarmDetailList = null;

        // 警報確認詳細機能で使用する警報キャッシュの参照処理のオブジェクトを生成
        ConfirmAlarmDetailCacheReader reader = new ConfirmAlarmDetailCacheReader();
        //v3_1-23 追加開始
        //警報キャッシュ更新処理のオブジェクトを生成
        BillConfirmUpdateCacheWriter writer = new BillConfirmUpdateCacheWriter();
        //v3_1-23 追加終了
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();

        try {

            if (MHH.isDebug()) {
                MHH.debug("ConfirmAlarmDetailFrameInitThread.action :Start");
            }

            // 警報キャッシュの参照処理を実行
            confirmAlarmDetailList = (List) manager.readCache(reader, this.parentFrame.getBillId());
            //v3_1-23 追加開始
            // 警報キャッシュの更新処理を実行
            manager.writeCache(writer, this.parentFrame.getBillId());
            if (ConfirmAlarmListCL.getInstance().getCurrentBillId() != null) {
                //警報確認詳細画面ビルＩＤと警報確認一覧表示中ビルＩＤ不一致場合
                if (!ConfirmAlarmListCL.getInstance().getCurrentBillId().equals(this.parentFrame.getBillId())) {
                    //警報確認一覧表示中ビルの確認更新フラグを２に設定
                    manager.writeCache(writer, ConfirmAlarmListCL.getInstance().getCurrentBillId());
                }
            }
            //v3_1-23 追加終了
            // 警報キャッシュからビルIDに該当する警報情報を取得し、
            // その後、親画面にて初期表示処理を実行
            this.parentFrame.executeInitDisp(confirmAlarmDetailList, true);
            // ボタン非活性判別処理
            this.parentFrame.setEnabledButtons(null);
            //v2_2-02 追加開始
            if (this.parentFrame.getBillId() != null) {
                //v3_1-23 変更開始
                //if (!this.parentFrame.getBillId().equals(ConfirmAlarmListCL.getInstance().getCurrentBillId())) {

                //    ConfirmAlarmListCL.getInstance().displayConfirmAlarmListDetailNM(this.parentFrame.getBillId());
                //}
                //警報確認一覧詳細表示中ビルを更新
                ConfirmAlarmListCL.getInstance().displayConfirmAlarmListDetailNM(this.parentFrame.getBillId());
                //v3_1-23 変更終了
            }

            //v2_2-02 追加終了
            if (MHH.isDebug()) {
                MHH.debug("ConfirmAlarmDetailFrameInitThread.action: End");
            }


        } catch (Exception ex) {
            // エラーログ出力処理
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(getParentFrame().getFunctionId());
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(SYSTEM_ERROR_LOG);
            logHelper.setException(ex);
            logHelper.writeLog();

            // ダイアログを生成
            this.errorDialog = MonitoringDialog.createDialog(getParentFrame(),
                                                   getParentFrame().getTitle(),
                                                   null,
                                                   DialogConstants.BUTTON_KIND_OK,
                                                   DialogConstants.MESSAGE_KIND_ERROR,
                                                   SYSTEM_ERROR_DIALOG);

        }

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
 * $Log: ConfirmAlarmDetailFrameInitThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
