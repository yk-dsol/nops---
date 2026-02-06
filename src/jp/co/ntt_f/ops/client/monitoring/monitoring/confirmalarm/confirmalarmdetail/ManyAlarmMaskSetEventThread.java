package jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmdetail;

import java.lang.reflect.InvocationTargetException;

import javax.swing.SwingUtilities;

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.exception.ClientTimeoutException;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.AbstractAsyncFrame;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.ManyAlrmMskSetEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.MonitoringDialog;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.MonitoringEvent;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.control.AbstractMonitoringEventThread;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheManager;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.MonitoringScreenManager;
import jp.co.ntt_f.ops.common.constants.ManyMaskFlgConstants;
import jp.co.ntt_f.ops.common.constants.MonitoringProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.monitoring.confirmalarm.confirmalarmdetail.ManyAlarmMaskBO;

/**
 * <p>[概 要] 多発警報マスク設定機能のイベント処理を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] DBアクセス時に呼ばれます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/09/08 CWK2-0129 MA  対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 久保 崇
 * @author 2006/09/08 原口 雅則 CWK2-0129 MA バグ修正
 */
public final class ManyAlarmMaskSetEventThread extends AbstractMonitoringEventThread {

    /**
     * 警報情報格納変数です。
     */
    private static final String rcsid = "$Id: ManyAlarmMaskSetEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 処理IDです。
     */
    public static final String FUNCTION_ID = "A010200";

    /**
     * 機能処理名です。
     */
    public static final String FUNCTION_NAME = "多発警報マスク設定スレッド";

    /**
     * 既に同類の警報が多発警報マスク設定されている際に出力するダイアログのメッセージIDです。
     */
    private static final String ALREADY_SET_DIALOG = "CA01002";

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
     * 処理正常終了時に出力するダイアログのメッセージIDです。
     */
    private static final String NORMAL_RETURN_DIALOG = "CZ00015";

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

    // CWK2-0129 MA 追加開始
    /**
     * 警報情報が存在しなかった場合に出力するダイアログのメッセージIDです。
     */
    private static final String ALARM_NOT_FOUNT_DIALOG = "CA01017";
    // CWK2-0129 MA 追加終了

    /**
     * 出力メッセージ埋め込み文字です。
     */
    private static final String[] PUT_LOG_MESSAGE = {"端末～業務サーバ"};

    /**
     * 出力メッセージ埋め込み文字です。
     */
    private static final String[] PUT_DIALOG_MESSAGE = {"端末", "業務サーバ"};

    /**
     * 呼び出し元画面です。
     */
    private ConfirmAlarmDetailCL parentFrame = null;

    /**
     * リクエスト用ビジネスオブジェクトです。
     */
    private ManyAlarmMaskBO reqMessage = null;

    /**
     * ダイアログです。
     */
    private MonitoringDialog dialog = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame 処理中ダイアログの親フレーム
     * @param message CS間メッセージ
     */
    protected ManyAlarmMaskSetEventThread(AbstractAsyncFrame newParentFrame, ManyAlarmMaskBO message) {
        super(newParentFrame, true);
        parentFrame = (ConfirmAlarmDetailCL)newParentFrame;
        reqMessage = message;
    }

    /**
     * <p>[概 要] イベント処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void action() {
        try {
            // CS間パラメータを設定
            // 電文ID
            this.reqMessage.setMessageId(ManyAlarmMaskBO.MASK_SET_MESSAGE_ID);
            // 送信元機能ID
            this.reqMessage.setSenderFunctionId(ConfirmAlarmDetailCL.FUNCTION_ID);
            // 送信元機能名
            this.reqMessage.setSenderFunctionName(FUNCTION_NAME);
            // 東西OPC識別CD
            this.reqMessage.setOpcSbtCd(parentFrame.getEandwOpcDistingCd());

            // 非常駐パスで接続を行う
            ICsMessage csMessage
                = CommunicationClient.getInstance().sendReceiveByTempraryPath(reqMessage);
            // 結果BOにキャスト (以降の処理でif else内で複数回必要になるのでこの時点でキャストしておく)
            ManyAlarmMaskBO resMessage = (ManyAlarmMaskBO) csMessage;

            // マスク設定処理リクエスト結果に応じて、正常、異常時の処理を行う
            if (resMessage.isProcessResultNormal()) {
                // 多発警報マスク設定処理正常終了の場合

                // 警報確認詳細機能で使用する警報キャッシュの更新処理オブジェクトを生成
                ManyAlrmMskLockCacheWriter writer = new ManyAlrmMskLockCacheWriter();
                // 警報キャッシュマネージャを取得
                AlarmCacheManager manager = AlarmCacheManager.getInstance();
                // 警報キャッシュの更新処理を実行
                manager.writeCache(writer, resMessage);

                // イベントパラメータ生成処理
                ManyAlrmMskSetEventParameters params = new ManyAlrmMskSetEventParameters();
                // ビルID設定
                params.setBillId(resMessage.getBuildID());
                // 発生警報ID設定
                params.setGenIdList(new long[] {resMessage.getGenID()});
                // イベントオブジェクト構築
                MonitoringEvent event = new MonitoringEvent(this,
                                                            MonitoringEvent.MASK_ON,
                                                            params);

                // 多発警報マスク設定イベント通知
                MonitoringScreenManager.getInstance().fireBillAlarmEvent(event);

                // 対象行を多発マスク中に設定します。
                ((ConfirmAlarmDetailCL)this.getParentFrame())
                    .getTargetMaskAlarmInfo().setNewestManyMaskFlg(ManyMaskFlgConstants.MANY_MASK);

                // 正常結果ダイアログを生成
                this.dialog = MonitoringDialog.createDialog(getParentFrame(),
                                                        getParentFrame().getTitle(),
                                                        resMessage.getOccurenceTimeStamp(),
                                                        DialogConstants.BUTTON_KIND_OK,
                                                        DialogConstants.MESSAGE_KIND_INFORMATION,
                                                        NORMAL_RETURN_DIALOG,
                                                        new String[] {"多発警報マスク設定"});

            } else if (resMessage.getProcessResult().equals(MonitoringProcessResultConstants.ALREADY_SET)) {
                // 既に多発警報マスク設定が行われている場合

                // ダイアログを生成
                this.dialog = MonitoringDialog.createDialog(getParentFrame(),
                                                        getParentFrame().getTitle(),
                                                        null,
                                                        DialogConstants.BUTTON_KIND_OK,
                                                        DialogConstants.MESSAGE_KIND_WARNING,
                                                        ALREADY_SET_DIALOG);
            } else {
                // エラーログ出力
                ErrorLogHelper logHelper = new ErrorLogHelper();
                logHelper.setExecutorName(ConfirmAlarmDetailCL.FUNCTION_ID);
                logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
                logHelper.setMessageId(SYSTEM_ERROR_LOG);
                logHelper.writeLog();

                // ダイアログを生成
                this.dialog = MonitoringDialog.createDialog(getParentFrame(),
                                                        getParentFrame().getTitle(),
                                                        resMessage.getOccurenceTimeStamp(),
                                                        DialogConstants.BUTTON_KIND_OK,
                                                        DialogConstants.MESSAGE_KIND_ERROR,
                                                        resMessage.getDialogMessageId(),
                                                        resMessage.getDialogMessage());
            }
        } catch (ConnectException ex) {
            // エラーログ出力処理
            writeFatalErrorLog(CONNECTION_ERROR_LOG, PUT_LOG_MESSAGE, ex);

            // ダイアログを生成
            this.dialog = MonitoringDialog.createDialog(getParentFrame(),
                                                    getParentFrame().getTitle(),
                                                    null,
                                                    DialogConstants.BUTTON_KIND_OK,
                                                    DialogConstants.MESSAGE_KIND_ERROR,
                                                    CONNECTION_ERROR_DIALOG,
                                                    PUT_DIALOG_MESSAGE);

        } catch (ClientTimeoutException ex) {
            // エラーログ出力処理
            writeFatalErrorLog(TIMEOUT_ERROR_LOG, PUT_LOG_MESSAGE, ex);

            // ダイアログを生成
            this.dialog = MonitoringDialog.createDialog(getParentFrame(),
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
                this.dialog = MonitoringDialog.createDialog(getParentFrame(),
                                                 getParentFrame().getTitle(),
                                                 null,
                                                 DialogConstants.BUTTON_KIND_OK,
                                                 DialogConstants.MESSAGE_KIND_INFORMATION,
                                                 ALARM_NOT_FOUNT_DIALOG);
            } else {
            // CWK2-0129 MA 追加終了

                // エラーログ出力処理
                writeFatalErrorLog(SYSTEM_ERROR_LOG, null, ex);

                // ダイアログを生成
                this.dialog = MonitoringDialog.createDialog(getParentFrame(),
                                                        getParentFrame().getTitle(),
                                                        null,
                                                        DialogConstants.BUTTON_KIND_OK,
                                                        DialogConstants.MESSAGE_KIND_ERROR,
                                                        SYSTEM_ERROR_DIALOG);
            // CWK2-0129 MA 追加開始
            }
            // CWK2-0129 MA 追加終了
        }
    }


    /**
     * <p>[概 要] 処理異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageID 表示するメッセージID
     * @param messageParam メッセージのプレースホルダに埋め込む文字列(なければnull)
     * @param ex 発生した例外オブジェクト
     */
    private void writeFatalErrorLog(String messageID, String[] messageParam, Exception ex) {
        // エラーログ処理
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(getParentFrame().getFunctionId());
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
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] エラーダイアログが存在する場合は表示します。</p>
     * <p>[備 考] このメソッドでは非同期処理画面へ監視イベントの通知を中断しています。</p>
     */
    protected void terminate() {

        // エラーダイアログが存在する場合
        if (dialog != null) {

            try {

                // AWTイベントディスパッチスレッドで非同期的に実行
                SwingUtilities.invokeAndWait(new Runnable() {
                    public void run() {
                        // エラーダイアログを表示
                        dialog.showDialog();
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
 * $Log: ManyAlarmMaskSetEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
