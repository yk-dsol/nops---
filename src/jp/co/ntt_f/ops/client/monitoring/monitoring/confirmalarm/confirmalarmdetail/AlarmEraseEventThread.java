package jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmdetail;

import java.lang.reflect.InvocationTargetException;

import javax.swing.SwingUtilities;

import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
// IV-V1-2-1 変更行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.AbstractAsyncFrame;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.MonitoringDialog;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.control.AbstractMonitoringEventThread;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheManager;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.BillConfirmUpdateCacheWriter;
import jp.co.ntt_f.ops.message.cs.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 警報消込機能のイベント処理を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2020/12/25 III-V2-2 新規作成
 *            2021/01/22 III-V2-2 SI故障-001 修正
 *            2026/02/13 IV-V1-2-1 修正</p>
 * <p>Copyright(c) 2021,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 2020/12/25 鈴木 蒼也 III-V2-2 新規追加
 * @author 2021/01/22 鈴木 蒼也 III-V2-2 SI故障-001 修正
 * @author 2026/02/13 金 スヒョン IV-V1-2-1 修正
 */
public final class AlarmEraseEventThread extends AbstractMonitoringEventThread  {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
        .getMessageHandlingHelper(AlarmEraseEventThread.class);

    /**
     * システムエラーの場合に出力する異常ログのメッセージIDです。
     */
    private static final String SYSTEM_ERROR_LOG = "LZ00104";
    
    /**
     * 呼び出し元画面です。
     */
    private ConfirmAlarmDetailCL parentFrame = null;

    /**
     * リクエスト用ビジネスオブジェクトです。
     */
    private ConfirmAlarmBO reqMessage = null;

    /**
     * ダイアログです。
     */
    private MonitoringDialog errorDialog = null;

    /**
     * ダブルバッファ判断フラグです。
     */
    private boolean doubleBufferFlg;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame 処理中ダイアログの親フレーム
     * @param message CS間パラメータ
     * @param flg  ダブルバッファ判断フラグ（true:ダブルバッファ false:通常）
     */
    protected AlarmEraseEventThread(
            AbstractAsyncFrame newParentFrame
            , ConfirmAlarmBO message
            , boolean flg) {

        super(newParentFrame, true);
        parentFrame = (ConfirmAlarmDetailCL)newParentFrame;
        this.reqMessage = message;
        this.doubleBufferFlg = flg;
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

        try {

            if (MHH.isDebug()) {
                MHH.debug("AlarmEraseEventThread::action start");
            }

            // 警報キャッシュ更新処理のオブジェクトを生成
            EraseAlarmCacheWriter writer = new EraseAlarmCacheWriter();
            // 警報キャッシュマネージャを取得
            AlarmCacheManager manager = AlarmCacheManager.getInstance();
            // 警報キャッシュの更新処理を実行
            manager.writeCache(writer, reqMessage);

            // 警報消込対象のビルが現在警報確認詳細画面で表示しているビルと一致しているかを判定
            // III-V2-2 SI故障-001 修正行
            //if (reqMessage.getBuildID() == parentFrame.getBillId()) {
            if (reqMessage.getBuildID() != null && reqMessage.getBuildID().equals(parentFrame.getBillId())) {
                // 画面表示処理を実行
                if (doubleBufferFlg) {
                    // 画面表示処理（ダブルバッファリング）実行
                    ((ConfirmAlarmDetailCL)this.getParentFrame()).executeInfoDoubleDisp(reqMessage);
                } else {
                    // 画面表示処理（通常）実行
                    ((ConfirmAlarmDetailCL)this.getParentFrame()).executeInfoSingleDisp(reqMessage);
                }

                // 表示テーブル取得処理
                BaseTable viewTable = ((ConfirmAlarmDetailCL)this.getParentFrame()).getVisibleTable();
                // 表示対象テーブルの行グループが取得出来ない場合
                if (viewTable.getSnapShotGroupRowList().isEmpty()) {
                    //ビル確認警報更新フラグ変更のオブジェクトを生成
                    BillConfirmUpdateCacheWriter billConfirmUpdateCacheWriter = new BillConfirmUpdateCacheWriter();
                    //警報キャッシュの更新処理を実行
                    manager.writeCache(billConfirmUpdateCacheWriter, reqMessage.getBuildID());
                }
            }
            
            // 警報確認イベント通知
            Thread thread = new Thread(
                    new AlarmConfirmNoticeEventThread(this, reqMessage));
            thread.start();

        } catch (Exception ex) {

            // エラーログ出力処理
            writeFatalErrorLog(SYSTEM_ERROR_LOG, null, ex);
        }

        if (MHH.isDebug()) {
            MHH.debug("AlarmEraseEventThread::action end");
        }
    }

    /**
     * <p>[概 要] システム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageID 表示するメッセージID
     * @param messageParam メッセージのプレースホルダに埋め込む文字列(なければnull)
     * @param ex 発生した例外オブジェクト
     */
    private void writeFatalErrorLog(String messageID, String[] messageParam, Exception ex) {
        // エラーログ処理
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(ConfirmAlarmDetailCL.FUNCTION_ID);
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        logHelper.setMessageId(messageID);
        if (messageParam != null) {
            // nullでなければ置換文字列を設定する。nullでもよいと思われるが、
            // 明示的に文書の記述がないので、nullは渡さないようにする。
            logHelper.setMessageValues(messageParam);
        }
        logHelper.setException(ex);
        logHelper.writeLog();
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
 * $Log$
 */
