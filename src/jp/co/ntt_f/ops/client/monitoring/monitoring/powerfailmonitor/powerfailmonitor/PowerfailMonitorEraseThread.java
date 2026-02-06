package jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.powerfailmonitor;

import java.lang.reflect.InvocationTargetException;
import java.util.List;

import javax.swing.SwingUtilities;

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.exception.ClientTimeoutException;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.AbstractAsyncFrame;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.MonitoringDialog;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.control.AbstractMonitoringEventThread;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.CommonOpcInfoMap;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheException;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheManager;
import jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.powerfailmonitorupdbillist.PowerfailMonitorUpdBilListCL;
import jp.co.ntt_f.ops.common.constants.KeihoDtSbtFlgConstants;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorymanage.eventhistorymanage.MoniterinigEventHistoryBO;
import jp.co.ntt_f.ops.message.cs.monitoring.powerfailmonitor.powerfailerase.PowerfailEraseDetailBO;
import jp.co.ntt_f.ops.message.cs.monitoring.powerfailmonitor.powerfailerase.PowerfailEraseReqMsgBO;
import jp.co.ntt_f.ops.message.cs.monitoring.powerfailmonitor.powerfailerase.PowerfailEraseRsltMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 停電消去のイベント処理を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/16 v2_2-18 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/16 原口 雅則 初版
 */
final class PowerfailMonitorEraseThread extends AbstractMonitoringEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailMonitorEraseThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
    .getMessageHandlingHelper(PowerfailMonitorEraseThread.class);

    /**
     * 送信元機能IDです。
     */
    private static final String FUNCTION_ID = "A280100";

    /**
     * 機能処理名です。
     */
    private static final String FUNCTION_NAME = "停電消去設定スレッド";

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

    /**
     * 激甚業務規制中の場合に出力するログのメッセージIDです。
     */
    private static final String SEVERE_REGULATED_LOG = "LA01009";

    /**
     * 出力ログメッセージ埋め込み文字です。
     */
    private static final String[] PUT_LOG_MESSAGE = {"端末～業務サーバ"};

    /**
     * 出力ダイアログメッセージ埋め込み文字です。
     */
    private static final String[] PUT_DIALOG_MESSAGE = {"端末", "業務サーバ"};

    /**
     * 停電消去で使用するイベント内容です。
     */
    private static final String EVENT_CONTENT = "停電管理情報消去";

    /**
     * 警報情報です。
     */
    private PowerfailMonitorAlarmInfo alarmInfo = null;

    /**
     * ダイアログです。
     */
    private MonitoringDialog errorDialog = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame 処理中ダイアログの親フレーム
     * @param newAlarmInfo 停電消去処理対象の警報情報
     */
    PowerfailMonitorEraseThread(
            AbstractAsyncFrame newParentFrame,
            PowerfailMonitorAlarmInfo newAlarmInfo) {

        super(newParentFrame, true);
        this.alarmInfo = newAlarmInfo;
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

        PowerfailEraseReqMsgBO requestMessage = null;

        try {

            if (MHH.isDebug()) {
                MHH.debug("停電監視消去スレッド開始");
            }

            // 停電消去要求パラメータ設定
            requestMessage = setParameter();

            // 停電消去要求
            requestPowerfailErase(requestMessage);

        } catch (ConnectException ex) {

            if (ex.isSevereRegulated()) {
                // 激甚業務規制中

                if (MHH.isDebug()) {
                    MHH.debug("停電監視消去スレッド：激甚業務規制中");
                }

                // ログ出力
                writeInfoSevereRegulatedLog();

                try {

                    // 警報キャッシュの更新処理
                    writeAlarmCache(requestMessage.getPowerfailEraseDetailList());

                    // 画面表示処理実行
                    ((PowerfailMonitorCL) this.getParentFrame()).executeEraseDisp(
                            (PowerfailEraseDetailBO) requestMessage.getPowerfailEraseDetailList().get(0));

                } catch (Exception exc) {

                    // エラーログ出力処理
                    writeFatalErrorLog(SYSTEM_ERROR_LOG, null, exc);

                    // ダイアログを生成
                    errorDialog = MonitoringDialog.createDialog(
                            getParentFrame(),
                            getParentFrame().getTitle(),
                            null,
                            DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_ERROR,
                            SYSTEM_ERROR_DIALOG);
                }
            } else {

                // 停電監視画面の画面終了フラグを未終了に設定
                ((PowerfailMonitorCL) this.getParentFrame()).setFrameEndFlag(false);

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

            // 停電監視画面の画面終了フラグを未終了に設定
            ((PowerfailMonitorCL) this.getParentFrame()).setFrameEndFlag(false);

            // エラーログ出力処理
            writeFatalErrorLog(TIMEOUT_ERROR_LOG, PUT_LOG_MESSAGE, ex);

            // ダイアログを生成
            errorDialog = MonitoringDialog.createDialog(
                    getParentFrame(),
                    getParentFrame().getTitle(),
                    null,
                    DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR,
                    TIMEOUT_ERROR_DIALOG,
                    PUT_DIALOG_MESSAGE);

        } catch (Exception ex) {

            // エラーログ出力処理
            writeFatalErrorLog(SYSTEM_ERROR_LOG, null, ex);

            // ダイアログを生成
            errorDialog = MonitoringDialog.createDialog(
                    getParentFrame(),
                    getParentFrame().getTitle(),
                    null,
                    DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR,
                    SYSTEM_ERROR_DIALOG);
        }

        if (MHH.isDebug()) {
            MHH.debug("停電監視消去スレッド終了");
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

    /**
     * <p>[概 要] 停電消去要求電文の設定を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電消去要求電文
     */
    private PowerfailEraseReqMsgBO setParameter() {

        //メッセージを生成
        PowerfailEraseReqMsgBO requestMessage = new PowerfailEraseReqMsgBO();

        // 停電消去情報を生成
        PowerfailEraseDetailBO detailBo = new PowerfailEraseDetailBO();
        // 東西ＯＰＣ識別ＣＤ
        requestMessage.setOpcSbtCd(
                CommonOpcInfoMap.getInstance().getOpssbtCd(alarmInfo.getSitenCd()));
        // 送信元機能ＩＤ
        requestMessage.setSenderFunctionId(FUNCTION_ID);
        // 送信元機能名
        requestMessage.setSenderFunctionName(FUNCTION_NAME);
        // ビルＩＤ
        detailBo.setBillId(alarmInfo.getBillId());
        // 監視装置ＩＤ
        detailBo.setSotiId(alarmInfo.getSotiId());
        // 最新発生警報ＩＤ
        detailBo.setSaiTkeihoHatId(alarmInfo.getLatestGenId());

        requestMessage.getPowerfailEraseDetailList().add(detailBo);

        // イベント履歴登録情報を設定
        MoniterinigEventHistoryBO eventBo = new MoniterinigEventHistoryBO();
        // イベント内容
        eventBo.setEventNaiyo(EVENT_CONTENT);
        // 項番ID
        eventBo.setItemNumId(MoniterinigEventHistoryBO.ITEMNUMID_SELECT);
        // ブロック支店CD
        eventBo.setSitenCd(alarmInfo.getSitenCd());
        // 県域支店CD
        eventBo.setEigyoCd(alarmInfo.getEigyoCd());
        // サービスセンタCD
        eventBo.setScCd(alarmInfo.getScCd());
        // ビルID
        eventBo.setBillId(alarmInfo.getBillId());
        // 資産管理会社CD(ビル)
        eventBo.setSisnkaiBiCd(alarmInfo.getKSisnkaiCd());
        // 内容置換文字列
        String[] contentsValues = new String[3];
        // 初回発生日時
        StringBuffer sb = new StringBuffer(PowerfailMonitorFormatUtil.formatDayTime(alarmInfo.getFirstGenDate()));
        if (alarmInfo.getFirstGenDateSbt() == KeihoDtSbtFlgConstants.INIT_INFO) {
            sb.insert(0, "(").append(")");
        }
        contentsValues[0] = sb.toString();
        // 回数
        contentsValues[1] = alarmInfo.getTableTeidenNum();
        // 累積経過時間
        contentsValues[2] = alarmInfo.getTableTotalSec();
        eventBo.setEventContentsValues(contentsValues);

        requestMessage.getEventHistoryEntryList().add(eventBo);

        if (MHH.isDebug()) {
            MHH.debug("停電消去要求電文：" + requestMessage.toString());
        }

        return requestMessage;
    }

    /**
     * <p>[概 要] 停電消去処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 停電消去要求電文
     * @throws ClientTimeoutException 応答タイムアウトの場合
     * @throws ConnectException 接続例外の場合
     */
    private void requestPowerfailErase(PowerfailEraseReqMsgBO requestMessage)
    throws ClientTimeoutException, ConnectException {

        if (MHH.isDebug()) {
            MHH.debug("停電消去要求電文：" + requestMessage.toString());
        }

        // 非常駐パスの同期処理
        ICsMessage csMessage = CommunicationClient.getInstance()
                        .sendReceiveByTempraryPath(requestMessage);

        // 停電消去結果電文を取得
        final PowerfailEraseRsltMsgBO responseMessage =
                            (PowerfailEraseRsltMsgBO) csMessage;

        if (MHH.isDebug()) {
            MHH.debug("停電消去結果電文：" + responseMessage.toString());
        }

        if (responseMessage.isProcessResultError()) {
            // 結果が正常以外のとき

            // 停電監視画面の画面終了フラグを未終了に設定
            ((PowerfailMonitorCL) this.getParentFrame()).setFrameEndFlag(false);

            // ダイアログを生成
            errorDialog = MonitoringDialog.createDialog(
                    getParentFrame(),
                    getParentFrame().getTitle(),
                    responseMessage.getOccurenceTimeStamp(),
                    DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR,
                    responseMessage.getDialogMessageId(),
                    responseMessage.getDialogMessage());

            return;
        }

        try {

            // 警報キャッシュの更新処理
            writeAlarmCache(requestMessage.getPowerfailEraseDetailList());

            // 画面表示処理実行
            ((PowerfailMonitorCL) this.getParentFrame()).executeEraseDisp(
                    (PowerfailEraseDetailBO) requestMessage.getPowerfailEraseDetailList().get(0));

        } catch (AlarmCacheException e) {

            // エラーログ出力処理
            writeFatalErrorLog(SYSTEM_ERROR_LOG, null, e);

            // ダイアログを生成
            errorDialog = MonitoringDialog.createDialog(
                    getParentFrame(),
                    getParentFrame().getTitle(),
                    null,
                    DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR,
                    SYSTEM_ERROR_DIALOG);
        }
    }

    /**
     * <p>[概 要] 警報キャッシュの更新処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param powerfailEraseList 停電消去リスト
     * @throws AlarmCacheException 警報キャッシュの更新に失敗した場合
     */
    private void writeAlarmCache(List powerfailEraseList)
    throws AlarmCacheException {

        // 警報キャッシュ更新処理のオブジェクトを生成
        PowerfailEraseCacheWriter writer = new PowerfailEraseCacheWriter();
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();
        // 警報キャッシュの更新処理を実行
        manager.writeCache(writer, powerfailEraseList);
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
        logHelper.setExecutorName(PowerfailMonitorUpdBilListCL.FUNCTION_ID);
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
     * <p>[詳 細] 激甚業務規制中であることをログに書き込みます。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void writeInfoSevereRegulatedLog() {
        // エラーログ処理
        InformationLogHelper logHelper = new InformationLogHelper();
        logHelper.setExecutorName(PowerfailMonitorUpdBilListCL.FUNCTION_ID);
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        logHelper.setMessageId(SEVERE_REGULATED_LOG);
        logHelper.writeLog();
    }
}

/*
 * $Log: PowerfailMonitorEraseThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
