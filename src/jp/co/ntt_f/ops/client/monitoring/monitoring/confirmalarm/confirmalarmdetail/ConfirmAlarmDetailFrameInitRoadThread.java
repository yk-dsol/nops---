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
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.control.AbstractMonitoringEventThread;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheManager;
import jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmlist.ConfirmAlarmListCL;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 警報確認詳細機能で使用する警報キャッシュの参照処理です。</p>
 * <p>[詳 細] 初期ロードイベント実行時に使用します。</p>
 * <p>[備 考] 警報確認詳細画面とは別スレッドで動作します。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/03/20 CWK2-0021 SP  対応。
 *            2007/01/18 CWK2-0031 S後 対応。
 *            2007/04/12 CW22-0280 対応</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 久保 崇
 * @author 2006/03/20 原口 雅則 CWK2-0021 SP  バグ修正
 * @author 2007/01/18 梶村 健太 CWK2-0031 S後 バグ修正
 * @author 2007/04/12 方頴慧  CW22-0280 修正
 */
final class ConfirmAlarmDetailFrameInitRoadThread extends AbstractMonitoringEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ConfirmAlarmDetailFrameInitRoadThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =MessageHandlerUtil
        .getMessageHandlingHelper(ConfirmAlarmDetailFrameInitRoadThread.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame 呼び出し元画面
     */
    protected ConfirmAlarmDetailFrameInitRoadThread(AbstractAsyncFrame newParentFrame) {
        super(newParentFrame, true);
        this.parentFrame = (ConfirmAlarmDetailCL) newParentFrame;
    }

    /**
     * <p>[概 要] run() メソッドから最初に呼び出されます。preAction() の前の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 画面を非活性化する為オーバーライドしています。</p>
     * <P>[履 歴] CWK2-0031 S後 バグ修正により追加
     */
    protected void initialize() {

        // 自画面を非活性化
        parentFrame.setEnabled(false);
        if (MHH.isDebug()) {
            MHH.debug("初期ロード情報表示処理開始：画面非活性化");
        }
    }

    /**
     * <p>[概 要] 実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void action() {

        // 警報確認詳細機能で使用する警報情報リスト
        List confirmAlarmDetailList = null;

        // 警報確認詳細機能で使用する警報キャッシュの参照処理のオブジェクトを生成
        ConfirmAlarmDetailCacheReader reader = new ConfirmAlarmDetailCacheReader();
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();

        try {

            if (MHH.isDebug()) {
                MHH.debug("ConfirmAlarmDetailFrameInitRoadThread.action :Start");
            }

            // 警報キャッシュの参照処理を実行
            confirmAlarmDetailList = (List) manager.readCache(reader, this.parentFrame.getBillId());

            // 警報キャッシュからビルIDに該当する警報情報の取得し、
            // その後、親画面にて初期表示処理を実行
            this.parentFrame.executeInitDisp(confirmAlarmDetailList, false);

            // 初期ロード時にレコードが存在しない場合は画面を閉じる
            // CWK2-0021 SP 修正行
            //ConfirmAlarmDetailThread thread = new ConfirmAlarmDetailThread(this, parentFrame);
            Thread thread = new Thread(new ConfirmAlarmDetailThread(this, parentFrame));
            thread.start();
            //CW22-0280 追加開始
            if(this.parentFrame.getBillId() != null) {
                
                if (!this.parentFrame.getBillId().equals(ConfirmAlarmListCL.getInstance().getCurrentBillId())) {

                    ConfirmAlarmListCL.getInstance().displayConfirmAlarmListDetailNM(this.parentFrame.getBillId());  
                } 
            }
            
            //CW22-0280 追加終了

            if (MHH.isDebug()) {
                MHH.debug("ConfirmAlarmDetailFrameInitRoadThread.action: End");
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
     * <p>[概 要] action() の後の terminate() 前の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 画面を活性化する為オーバーライドしています。</p>
     * <P>[履 歴] CWK2-0031 S後 バグ修正により追加
     */
    protected void preTerminate() {

        // 自画面を活性化
        parentFrame.setEnabled(true);
        if (MHH.isDebug()) {
            MHH.debug("初期ロード情報表示処理終了：画面活性化");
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
 * $Log: ConfirmAlarmDetailFrameInitRoadThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
