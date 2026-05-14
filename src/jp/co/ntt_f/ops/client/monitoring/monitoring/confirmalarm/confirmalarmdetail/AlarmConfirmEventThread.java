package jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmdetail;
// IV-V1-2-1 削除開始
//import java.awt.Toolkit;
//import java.awt.event.WindowEvent;
// IV-V1-2-1 削除終了
import java.lang.reflect.InvocationTargetException;

import javax.swing.SwingUtilities;

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.exception.ClientTimeoutException;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
// IV-V1-2-1 変更行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.AbstractAsyncFrame;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.MonitoringDialog;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.control.AbstractMonitoringEventThread;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheManager;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.BillConfirmUpdateCacheWriter;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 警報確認機能のイベント処理を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] DBアクセス時に呼ばれます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2005/12/27 CWK2-0328 PT  対応。
 *            2006/03/20 CWK2-0021 SP  対応。
 *            2006/05/29 CWK2-0086 SP  対応。
 *            2006/08/24 CWK2-0083 FC2 対応。
 *            2006/09/08 CWK2-0129 MA  対応。
 *            2006/09/29 CWK2-0043 MA  対応。
 *            2007/11/04 v3_1-23 変更。
 *            2026/02/13 IV-V1-2-1 変更。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 久保 崇
 * @author 2006/03/20 原口 雅則 CWK2-0021 SP バグ修正
 * @author 2006/05/29 梶村 健太 CWK2-0086 SP バグ修正
 * @author 2006/08/24 鈴木 加奈 CWK2-0083 FC2 メッセージ変更
 * @author 2006/09/08 原口 雅則 CWK2-0129 MA バグ修正
 * @author 2006/09/29 梶村 健太 CWK2-0043 MA バグ修正
 * @author 2007/11/04 方 頴慧 v3_1-23 変更
 * @author 2026/02/13 金 スヒョン IV-V1-2-1 変更
 */
public final class AlarmConfirmEventThread extends AbstractMonitoringEventThread  {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmConfirmEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
        .getMessageHandlingHelper(AlarmConfirmEventThread.class);

    /**
     * 送信元機能IDです。
     */
    private static final String FUNCTION_ID = "A010200";

    /**
     * 機能処理名です。
     */
    private static final String FUNCTION_NAME = "警報確認設定スレッド";

    /**
     * 処理例外の場合のメッセージIDです。
     */
    private static final String SYSTEM_ERROR_DIALOG = "CZ00102";

    /**
     * 接続の取得に失敗した場合に出力するダイアログのメッセージIDです。
     */
    private static final String CONNECTION_ERROR_DIALOG = "CZ00103";

    /**
     * 接続時タイムアウトの場合に出力するダイアログのメッセージIDです。
     */
    private static final String TIMEOUT_ERROR_DIALOG = "CZ00104";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージIDです。
     */
    private static final String CONNECTION_ERROR_LOG = "LZ00102";

    /**
     * 接続時タイムアウトの場合に出力する異常ログのメッセージIDです。
     */
    private static final String TIMEOUT_ERROR_LOG = "LZ00103";

    /**
     * システムエラーの場合に出力する異常ログのメッセージIDです。
     */
    private static final String SYSTEM_ERROR_LOG = "LZ00104";

    // CWK2-0043 MA 追加開始
    /**
     * 警報確認の電文をサーバに送信時に出力するログのメッセージIDです。
     */
    private static final String ALARM_CONFIRM_SERVER_START = "LA01019";

    /**
     * 警報確認の応答電文をサーバから受信時に出力するログのメッセージIDです。
     */
    private static final String ALARM_CONFIRM_SERVER_END = "LA01020";
    // CWK2-0043 MA 追加終了

    /**
     * 激甚業務規制中の場合に出力するログのメッセージIDです。
     */
    // CWK2-0083 FC2 修正行
    //private static final String SEVERE_REGULATED_LOG = "CA01010";
    private static final String SEVERE_REGULATED_LOG = "LA01009";

    // CWK2-0129 MA 追加開始
    /**
     * 警報情報が存在しなかった場合に出力するダイアログのメッセージIDです。
     */
    private static final String ALARM_NOT_FOUNT_DIALOG = "CA01018";
    // CWK2-0129 MA 追加終了

    /**
     * 出力ログメッセージ埋め込み文字です。
     */
    private static final String[] PUT_LOG_MESSAGE = {"端末～業務サーバ"};

    /**
     * 出力ダイアログメッセージ埋め込み文字です。
     */
    private static final String[] PUT_DIALOG_MESSAGE = {"端末", "業務サーバ"};

    /**
     * 呼び出し元画面です。
     */
    private ConfirmAlarmDetailCL parentFrame = null;

    /**
     * リクエスト用ビジネスオブジェクトです。
     */
    private ConfirmAlarmBO reqMessage = null;

    /**
     * レスポンス用オブジェクトです。
     */
    private ICsMessage csMessage;

    /**
     * ダイアログです。
     */
    private MonitoringDialog errorDialog = null;

    // CWK2-0086 SP 追加開始
    /**
     * 警報確認タイプ判断フラグです。
     */
    private boolean alarmConfirmTypeFlag;
    // CWK2-0086 SP 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame 処理中ダイアログの親フレーム
     * @param message CS間パラメータ
     * @param alarmConfirmTypeFlag  警報確認タイプ判断フラグ（true:個別確認 false:一括確認）
     */
    // CWK2-0086 SP 修正開始
    //protected AlarmConfirmEventThread(AbstractAsyncFrame newParentFrame, ConfirmAlarmBO message) {
    protected AlarmConfirmEventThread(
            AbstractAsyncFrame newParentFrame
            , ConfirmAlarmBO message
            , boolean alarmConfirmTypeFlag) {
    // CWK2-0086 SP 修正終了

        super(newParentFrame, true);
        parentFrame = (ConfirmAlarmDetailCL)newParentFrame;
        this.reqMessage = message;
        // CWK2-0086 SP 追加行
        this.alarmConfirmTypeFlag = alarmConfirmTypeFlag;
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
                MHH.debug("AlarmConfirmEventThread::action start");
            }
            // CS間パラメータを設定
            // 電文ID
            reqMessage.setMessageId(ConfirmAlarmBO.CONFIRM_MESSAGE_ID);
            // 送信元機能ID
            reqMessage.setSenderFunctionId(FUNCTION_ID);
            // 送信元機能名
            reqMessage.setSenderFunctionName(FUNCTION_NAME);
            // 東西OPC識別CD
            reqMessage.setOpcSbtCd(parentFrame.getEandwOpcDistingCd());

            // 非常駐パスで接続を行う
            // 要求電文送信ログ出力
            writeInformationLog(ALARM_CONFIRM_SERVER_START);
            csMessage = CommunicationClient.getInstance().sendReceiveByTempraryPath(reqMessage);
            // 応答電文送信ログ出力
            writeInformationLog(ALARM_CONFIRM_SERVER_END);
            ConfirmAlarmBO resMessage = (ConfirmAlarmBO) csMessage;

            // 確認設定処理リクエスト結果に応じて、正常、異常時の処理を行う
            if (resMessage.isProcessResultNormal()) {
                // 警報確認処理正常終了の場合

                // 警報キャッシュ更新処理のオブジェクトを生成
                ConfirmAlarmCacheWriter writer = new ConfirmAlarmCacheWriter();
                // 警報キャッシュマネージャを取得
                AlarmCacheManager manager = AlarmCacheManager.getInstance();
                // 警報キャッシュの更新処理を実行
                manager.writeCache(writer, resMessage);

                // 画面表示処理を実行
                // CWK2-0086 SP 修正開始
                //((ConfirmAlarmDetailCL)this.getParentFrame()).executeInfoDisp(csMessage);
                if (alarmConfirmTypeFlag) {
                    // 画面表示処理（通常）実行
                    ((ConfirmAlarmDetailCL)this.getParentFrame()).executeInfoSingleDisp(csMessage);
                } else {
                    // 画面表示処理（ダブルバッファリング）実行
                    ((ConfirmAlarmDetailCL)this.getParentFrame()).executeInfoDoubleDisp(csMessage);
                }
                // CWK2-0086 SP 修正終了
                //v3_1-23 追加開始
                // 表示テーブル取得処理
                BaseTable viewTable = ((ConfirmAlarmDetailCL)this.getParentFrame()).getVisibleTable();
                // 表示対象テーブルの行グループが取得出来ない場合
                if (viewTable.getSnapShotGroupRowList().isEmpty()) {
                   //ビル確認警報更新フラグ変更のオブジェクトを生成
                    BillConfirmUpdateCacheWriter writer2 = new BillConfirmUpdateCacheWriter();
                   //警報キャッシュの更新処理を実行
                    manager.writeCache(writer2, resMessage.getBuildID());
                }
                //v3_1-23 追加終了
                // 警報確認イベント通知
                // CWK2-0021 SP 修正開始
                //AlarmConfirmNoticeEventThread thread =
                //    new AlarmConfirmNoticeEventThread(this, resMessage);
                Thread thread = new Thread(
                        new AlarmConfirmNoticeEventThread(this, resMessage));
                // CWK2-0021 SP 修正終了
                thread.start();

            } else {

                // エラーログ出力
                ErrorLogHelper logHelper = new ErrorLogHelper();
                logHelper.setExecutorName(ConfirmAlarmDetailCL.FUNCTION_ID);
                logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
                logHelper.setMessageId(SYSTEM_ERROR_LOG);
                logHelper.writeLog();

                // ダイアログを生成
                errorDialog = MonitoringDialog.createDialog(getParentFrame(),
                                                 getParentFrame().getTitle(),
                                                 resMessage.getOccurenceTimeStamp(),
                                                 DialogConstants.BUTTON_KIND_OK,
                                                 DialogConstants.MESSAGE_KIND_ERROR,
                                                 resMessage.getDialogMessageId(),
                                                 resMessage.getDialogMessage());
            }
        } catch (ConnectException ex) {
            if (ex.isSevereRegulated()) {
                // 激甚業務規制中
                if (MHH.isDebug()) {
                    MHH.debug("AlarmConfirmEventThread:激甚業務規制中");
                }
                // ログ出力
                writeInfoSevereRegulatedLog();
                try {

                    // 正常終了状態に設定する
                    reqMessage.setProcessResult(ProcessResultConstants.NORMAL);
                    // 警報キャッシュ更新処理のオブジェクトを生成
                    ConfirmAlarmCacheWriter writer = new ConfirmAlarmCacheWriter();
                    // 警報キャッシュマネージャを取得
                    AlarmCacheManager manager = AlarmCacheManager.getInstance();
                    // 警報キャッシュの更新処理を実行
                    manager.writeCache(writer, reqMessage);

                    // 画面表示処理を実行
                    // CWK2-0086 SP 修正開始
                    //((ConfirmAlarmDetailCL)this.getParentFrame()).executeInfoDisp(reqMessage);
                    if (alarmConfirmTypeFlag) {
                        // 画面表示処理（通常）実行
                        ((ConfirmAlarmDetailCL)this.getParentFrame()).executeInfoSingleDisp(reqMessage);
                    } else {
                        // 画面表示処理（ダブルバッファリング）実行
                        ((ConfirmAlarmDetailCL)this.getParentFrame()).executeInfoDoubleDisp(reqMessage);
                    }
                    // CWK2-0086 SP 修正終了
                    //v3_1-23 追加開始
                    // 表示テーブル取得処理
                    BaseTable viewTable = ((ConfirmAlarmDetailCL)this.getParentFrame()).getVisibleTable();
                    // 表示対象テーブルの行グループが取得出来ない場合
                    if (viewTable.getSnapShotGroupRowList().isEmpty()) {
                       //ビル確認警報更新フラグ変更のオブジェクトを生成
                        BillConfirmUpdateCacheWriter writer2 = new BillConfirmUpdateCacheWriter();
                       //警報キャッシュの更新処理を実行
                        manager.writeCache(writer2, reqMessage.getBuildID());
                    }
                    //v3_1-23 追加終了
                    // 警報確認イベント通知
                    // CWK2-0021 SP 修正開始
                    //AlarmConfirmNoticeEventThread thread =
                    //    new AlarmConfirmNoticeEventThread(this, reqMessage);
                    Thread thread = new Thread(
                            new AlarmConfirmNoticeEventThread(this, reqMessage));
                    // CWK2-0021 SP 修正終了
                    thread.start();

                } catch (Exception exc) {

                    // CWK2-0129 MA 追加開始
                    if (exc.getCause() instanceof RuntimeException) {

                        // ダイアログを生成
                        errorDialog = MonitoringDialog.createDialog(getParentFrame(),
                                                         getParentFrame().getTitle(),
                                                         null,
                                                         DialogConstants.BUTTON_KIND_OK,
                                                         DialogConstants.MESSAGE_KIND_WARNING,
                                                         ALARM_NOT_FOUNT_DIALOG);
                    } else {
                    // CWK2-0129 MA 追加終了

                        // エラーログ出力処理
                        writeFatalErrorLog(SYSTEM_ERROR_LOG, null, exc);

                        // ダイアログを生成
                        errorDialog = MonitoringDialog.createDialog(getParentFrame(),
                                                         getParentFrame().getTitle(),
                                                         null,
                                                         DialogConstants.BUTTON_KIND_OK,
                                                         DialogConstants.MESSAGE_KIND_ERROR,
                                                         SYSTEM_ERROR_DIALOG);
                    // CWK2-0129 MA 追加開始
                    }
                    // CWK2-0129 MA 追加終了
                }
            } else {
                // エラーログ出力処理
                writeFatalErrorLog(CONNECTION_ERROR_LOG, PUT_LOG_MESSAGE, ex);

                // ダイアログを生成
                errorDialog = MonitoringDialog.createDialog(getParentFrame(),
                                                 getParentFrame().getTitle(),
                                                 null,
                                                 DialogConstants.BUTTON_KIND_OK,
                                                 DialogConstants.MESSAGE_KIND_ERROR,
                                                 CONNECTION_ERROR_DIALOG,
                                                 PUT_DIALOG_MESSAGE);
            }

        } catch (ClientTimeoutException ex) {

            // エラーログ出力処理
            writeFatalErrorLog(TIMEOUT_ERROR_LOG, PUT_LOG_MESSAGE, ex);

            // ダイアログを生成
            errorDialog = MonitoringDialog.createDialog(getParentFrame(),
                                             getParentFrame().getTitle(),
                                             null,
                                             DialogConstants.BUTTON_KIND_OK,
                                             DialogConstants.MESSAGE_KIND_ERROR,
                                             TIMEOUT_ERROR_DIALOG,
                                             PUT_DIALOG_MESSAGE);

        } catch (Exception ex) {

            // CWK2-0129 MA 追加開始
            if (ex.getCause() instanceof RuntimeException) {

                // ダイアログを生成
                errorDialog = MonitoringDialog.createDialog(getParentFrame(),
                                                 getParentFrame().getTitle(),
                                                 null,
                                                 DialogConstants.BUTTON_KIND_OK,
                                                 DialogConstants.MESSAGE_KIND_WARNING,
                                                 ALARM_NOT_FOUNT_DIALOG);
            } else {
            // CWK2-0129 MA 追加終了

                // エラーログ出力処理
                writeFatalErrorLog(SYSTEM_ERROR_LOG, null, ex);

                // ダイアログを生成
                errorDialog = MonitoringDialog.createDialog(getParentFrame(),
                                                 getParentFrame().getTitle(),
                                                 null,
                                                 DialogConstants.BUTTON_KIND_OK,
                                                 DialogConstants.MESSAGE_KIND_ERROR,
                                                 SYSTEM_ERROR_DIALOG);
            // CWK2-0129 MA 追加開始
            }
            // CWK2-0129 MA 追加終了
        }

        if (MHH.isDebug()) {
            MHH.debug("AlarmConfirmEventThread::action end");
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
     * <p>[概 要] 情報ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/09/29 CWK2-0043 MA修正により追加</p>
     */
    private void writeInformationLog(String messageID) {
        // エラーログ処理
        InformationLogHelper logHelper = new InformationLogHelper();
        logHelper.setExecutorName(ConfirmAlarmDetailCL.FUNCTION_ID);
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        logHelper.setMessageId(messageID);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 情報ログを出力します。</p>
     * <p>[詳 細] 激甚業務規制中であることをログに書き込みます。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void writeInfoSevereRegulatedLog() {
        // エラーログ処理
        InformationLogHelper logHelper = new InformationLogHelper();
        logHelper.setExecutorName(ConfirmAlarmDetailCL.FUNCTION_ID);
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        logHelper.setMessageId(SEVERE_REGULATED_LOG);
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
 * $Log: AlarmConfirmEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
