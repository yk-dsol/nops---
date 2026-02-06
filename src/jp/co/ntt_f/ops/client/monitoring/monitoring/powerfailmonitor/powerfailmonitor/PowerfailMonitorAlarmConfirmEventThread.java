package jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.powerfailmonitor;

import java.lang.reflect.InvocationTargetException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import javax.swing.SwingUtilities;

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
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
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.MonitoringEvent;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.PowerfailConfirmedEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.PowerfailConfirmedItem;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.control.AbstractMonitoringEventThread;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.CommonOpcInfoMap;
// CW22-0126SI 追加開始
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.ConfirmedFlgConstants;
// CW22-0126SI 削除行
//import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.GenRestDistingConstants;
// CW22-0126SI 追加終了
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheException;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheManager;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.FireEventTask;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.MonitoringScreenManager;
import jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.common.PowerfailConfirmCacheWriter;
// CW22-0126SI 追加行
import jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.common.PowerfailUnconfirmAlarmInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.powerfailmonitorupdbillist.PowerfailMonitorUpdBilListCL;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
// CW22-0126SI 削除行
//import jp.co.ntt_f.ops.common.constants.KeihoKakuninFlgConstants;
// CW22-0126SI 追加行
import jp.co.ntt_f.ops.common.constants.MikakuFlgConstants;
import jp.co.ntt_f.ops.message.cs.monitoring.powerfailmonitor.powerfailconfirm.PowerfailConfirmBO;
import jp.co.ntt_f.ops.message.cs.monitoring.powerfailmonitor.powerfailconfirm.PowerfailConfirmDetailBO;
import jp.co.ntt_f.ops.message.cs.monitoring.powerfailmonitor.powerfailconfirm.PowerfailConfirmReqMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 停電確認機能のイベント処理を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] DBアクセス時に呼ばれます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/25 v2_2-18 新規</p>
 * <p>[履 歴] 2007/03/07 CW22-0126 SI 修正</p>
 * <p>[履 歴] 2007/03/15 CW22-0126 SI 修正</p>
 * <p>[履 歴] 2007/04/03 CW22-0269 SI 修正</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/25 松宮 亜希 初版
 * @author 2007/03/07 浅野 智博 CW22-0126 SI バグ修正
 * @author 2007/03/15 浅野 智博 CW22-0126 SI バグ修正
 * @author 2007/04/03 原口 雅則 CW22-0269 SI バグ修正
 */
final class PowerfailMonitorAlarmConfirmEventThread extends AbstractMonitoringEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailMonitorAlarmConfirmEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
        .getMessageHandlingHelper(PowerfailMonitorAlarmConfirmEventThread.class);

    /**
     * 送信元機能IDです。
     */
    private static final String FUNCTION_ID = "A280100";

    /**
     * 機能処理名です。
     */
    private static final String FUNCTION_NAME = "停電確認設定スレッド";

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
     * 警報確認の電文をサーバに送信時に出力するログのメッセージIDです。
     */
    private static final String ALARM_CONFIRM_SERVER_START = "LA01019";

    /**
     * 警報確認の応答電文をサーバから受信時に出力するログのメッセージIDです。
     */
    private static final String ALARM_CONFIRM_SERVER_END = "LA01020";

    /**
     * 激甚業務規制中の場合に出力するログのメッセージIDです。
     */
    private static final String SEVERE_REGULATED_LOG = "LA01009";

    /**
     * 警報情報が存在しなかった場合に出力するダイアログのメッセージIDです。
     */
    private static final String ALARM_NOT_FOUND_DIALOG = "CA01018";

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
    private PowerfailMonitorCL parentFrame = null;

    /**
     * 停電監視機能で使用する警報情報です。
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
     * @param newAlarmInfo 送信電文
     */
    public PowerfailMonitorAlarmConfirmEventThread(
            AbstractAsyncFrame newParentFrame,
            PowerfailMonitorAlarmInfo newAlarmInfo) {

        super(newParentFrame, true);
        parentFrame = (PowerfailMonitorCL) newParentFrame;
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

        PowerfailConfirmReqMsgBO csMessage = null;

        try {
            if (MHH.isDebug()) {
                MHH.debug("停電確認設定スレッド開始");
            }
            // C/S間パラメータを設定
            csMessage = setCsParameter();

            // 非常駐パスで接続を行う
            // 要求電文送信ログ出力
            writeInformationLog(ALARM_CONFIRM_SERVER_START);
            ICsMessage iCsMessage = CommunicationClient.getInstance().sendReceiveByTempraryPath(csMessage);
            // 応答電文受信ログ出力
            writeInformationLog(ALARM_CONFIRM_SERVER_END);

            // 処理結果が正常の場合
            if (iCsMessage.isProcessResultNormal()) {
                // 正常終了時処理を行う
                processResultNormal(csMessage);
            // 処理結果が異常の場合
            } else {
                // エラーログ出力
                ErrorLogHelper logHelper = new ErrorLogHelper();
                logHelper.setExecutorName(PowerfailMonitorUpdBilListCL.FUNCTION_ID);
                logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
                logHelper.setMessageId(SYSTEM_ERROR_LOG);
                logHelper.writeLog();
                // ダイアログを生成
                errorDialog = MonitoringDialog.createDialog(
                        getParentFrame(),
                        getParentFrame().getTitle(),
                        csMessage.getOccurenceTimeStamp(),
                        DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_ERROR,
                        csMessage.getDialogMessageId(),
                        csMessage.getDialogMessage());
            }
        // 接続異常
        } catch (ConnectException ex) {
            // 激甚業務規制中の場合
            if (ex.isSevereRegulated()) {
                if (MHH.isDebug()) {
                    MHH.debug("停電確認設定スレッド:激甚業務規制中");
                }
                // ログ出力
                writeInfoSevereRegulatedLog();
                try {
                    // 正常終了時処理を行う
                    processResultNormal(csMessage);
                } catch (Exception exc) {
                    if (exc.getCause() instanceof RuntimeException) {
                        // ダイアログを生成
                        createWarningDialog(ALARM_NOT_FOUND_DIALOG);
                    } else {
                        // エラーログ出力処理
                        writeFatalErrorLog(SYSTEM_ERROR_LOG, null, exc);
                        // ダイアログを生成
                        createErrorDialog(SYSTEM_ERROR_DIALOG, null);
                    }
                }
            // 激甚業務規制中以外の場合
            } else {
                // エラーログ出力処理
                writeFatalErrorLog(CONNECTION_ERROR_LOG, PUT_LOG_MESSAGE, ex);
                // ダイアログを生成
                createErrorDialog(CONNECTION_ERROR_DIALOG,
                        PUT_DIALOG_MESSAGE);
            }
        // 接続タイムアウト
        } catch (ClientTimeoutException ex) {
            // エラーログ出力処理
            writeFatalErrorLog(TIMEOUT_ERROR_LOG, PUT_LOG_MESSAGE, ex);
            // ダイアログを生成
            createErrorDialog(TIMEOUT_ERROR_DIALOG,
                    PUT_DIALOG_MESSAGE);
        } catch (Exception ex) {
            if (ex.getCause() instanceof RuntimeException) {
                // ダイアログを生成
                createWarningDialog(ALARM_NOT_FOUND_DIALOG);
            } else {
                // エラーログ出力処理
                writeFatalErrorLog(SYSTEM_ERROR_LOG, null, ex);
                // ダイアログを生成
                createErrorDialog(SYSTEM_ERROR_DIALOG, null);
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("停電確認設定スレッド終了");
        }
    }

    /**
     * <p>[概 要] C/S間メッセージを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電確認要求電文
     */
    private PowerfailConfirmReqMsgBO setCsParameter() {

        List confirmList = new ArrayList();
        // CW22-0126SI 削除行
        //List detailList = new ArrayList();

        //メッセージを生成
        PowerfailConfirmReqMsgBO csMessage = new PowerfailConfirmReqMsgBO();

        // 送信元機能ＩＤ
        csMessage.setSenderFunctionId(FUNCTION_ID);
        // 送信元機能名
        csMessage.setSenderFunctionName(FUNCTION_NAME);
        // 東西ＯＰＣ識別ＣＤ
        csMessage.setOpcSbtCd(CommonOpcInfoMap.getInstance().getOpssbtCd(alarmInfo.getSitenCd()));
        // システム日付
        csMessage.setSysdate(new Timestamp(System.currentTimeMillis()));

        // 停電確認情報
        PowerfailConfirmBO confirmBo = new PowerfailConfirmBO();
        // ビルＩＤ
        confirmBo.setBillId(alarmInfo.getBillId());
        // 監視装置ＩＤ
        confirmBo.setSotiId(alarmInfo.getSotiId());

        // 停電確認詳細情報
        PowerfailConfirmDetailBO detailBo = null;

        // CW22-0126SI 修正開始
        //// 初回発生確認フラグが未確認の場合
        //if (alarmInfo.getFirstGenKakuninFlg() == KeihoKakuninFlgConstants.FLAG_OFF) {
        //    // 初回発生警報ＩＤを設定
        //    confirmBo.setSyoTkeihoHatId(alarmInfo.getFirstGenId());
        //    // 停電確認詳細情報を生成
        //    detailBo = new PowerfailConfirmDetailBO();
        //    // 発生警報ＩＤへ初回発生警報ＩＤを設定
        //    detailBo.setGenId(alarmInfo.getFirstGenId());
        //    // 警報ＩＤへ初回発生警報ＩＤを設定
        //    detailBo.setAlarmID(alarmInfo.getFirstGenId());
        //    // 発生・復旧フラグへ「発生」を設定
        //    detailBo.setGenRestFlg(HeHuFlgConstants.GENERATING);
        //    detailList.add(detailBo);
        //}
        //// 初回復旧確認フラグが未確認の場合
        //if (alarmInfo.getFirstRestKakuninFlg() == KeihoKakuninFlgConstants.FLAG_OFF) {
        //    // 初回復旧警報ＩＤを設定
        //    confirmBo.setSyoTkeihoFukId(alarmInfo.getFirstRestId());
        //    // 停電確認詳細情報を生成
        //    detailBo = new PowerfailConfirmDetailBO();
        //    // 発生警報ＩＤへ初回発生警報ＩＤを設定
        //    detailBo.setGenId(alarmInfo.getFirstGenId());
        //    // 警報ＩＤへ初回復旧警報ＩＤを設定
        //    detailBo.setAlarmID(alarmInfo.getFirstRestId());
        //    // 発生・復旧フラグへ「復旧」を設定
        //    detailBo.setGenRestFlg(HeHuFlgConstants.RESTORATION);
        //    detailList.add(detailBo);
        //}
        //// 最新発生確認フラグが未確認の場合
        //if (alarmInfo.getLatestGenKakuninFlg() == KeihoKakuninFlgConstants.FLAG_OFF) {
        //    // 最新発生警報ＩＤを設定
        //    confirmBo.setSaiTkeihoHatId(alarmInfo.getLatestGenId());
        //    // 初回発生警報ＩＤと最新発生警報ＩＤが一致しない場合
        //    if (alarmInfo.getFirstGenId() != alarmInfo.getLatestGenId()) {
        //        // 停電確認詳細情報を生成
        //        detailBo = new PowerfailConfirmDetailBO();
        //        // 発生警報ＩＤへ最新発生警報ＩＤを設定
        //        detailBo.setGenId(alarmInfo.getLatestGenId());
        //        // 警報ＩＤへ最新発生警報ＩＤを設定
        //        detailBo.setAlarmID(alarmInfo.getLatestGenId());
        //        // 発生・復旧フラグへ「発生」を設定
        //        detailBo.setGenRestFlg(HeHuFlgConstants.GENERATING);
        //        detailList.add(detailBo);
        //    }
        //}
        //// 最新復旧確認フラグが未確認の場合
        //if (alarmInfo.getLatestRestKakuninFlg() == KeihoKakuninFlgConstants.FLAG_OFF) {
        //    // 最新復旧警報ＩＤを設定
        //    confirmBo.setSaiTkeihoFukId(alarmInfo.getLatestRestId());
        //    // 初回復旧警報ＩＤと最新復旧警報ＩＤが一致しない場合
        //    if (alarmInfo.getFirstRestId() != alarmInfo.getLatestRestId()) {
        //        // 停電確認詳細情報を生成
        //        detailBo = new PowerfailConfirmDetailBO();
        //        // 発生警報ＩＤへ最新発生警報ＩＤを設定
        //        detailBo.setGenId(alarmInfo.getLatestGenId());
        //        // 警報ＩＤへ最新復旧警報ＩＤを設定
        //        detailBo.setAlarmID(alarmInfo.getLatestRestId());
        //        // 発生・復旧フラグへ「復旧」を設定
        //        detailBo.setGenRestFlg(HeHuFlgConstants.RESTORATION);
        //        detailList.add(detailBo);
        //    }
        //}

        //confirmBo.setPowerfailConfirmDetailList(detailList);

        // 初回発生確認フラグが未確認の場合
        if (alarmInfo.getFirstGenKakuninFlg() == MikakuFlgConstants.NOT_CONFIRMED) {
            // 初回発生警報ＩＤを設定
            confirmBo.setSyoTkeihoHatId(alarmInfo.getFirstGenId());
        }
        // 初回復旧確認フラグが未確認の場合
        if (alarmInfo.getFirstRestKakuninFlg() == MikakuFlgConstants.NOT_CONFIRMED) {
            // 初回復旧警報ＩＤを設定
            confirmBo.setSyoTkeihoFukId(alarmInfo.getFirstRestId());
        }
        // 最新発生確認フラグが未確認の場合
        if (alarmInfo.getLatestGenKakuninFlg() == MikakuFlgConstants.NOT_CONFIRMED) {
            // 最新発生警報ＩＤを設定
            confirmBo.setSaiTkeihoHatId(alarmInfo.getLatestGenId());
        }
        // 最新復旧確認フラグが未確認の場合
        if (alarmInfo.getLatestRestKakuninFlg() == MikakuFlgConstants.NOT_CONFIRMED) {
            // 最新復旧警報ＩＤを設定
            confirmBo.setSaiTkeihoFukId(alarmInfo.getLatestRestId());
        }
        // 未確認停電警報情報を取得
        List unconfirmAlarmList = alarmInfo.getUnconfirmAlarmInfoList();
        int unconfirmAlarmCount = unconfirmAlarmList.size();

        // 未確認停電警報情報の件数分繰り返す
        for (int i = 0; i < unconfirmAlarmCount; i++) {

            PowerfailUnconfirmAlarmInfo powerfailUnconfirmAlarmInfo =
                (PowerfailUnconfirmAlarmInfo) unconfirmAlarmList.get(i);

            // CW22-0126SI 削除開始
            //// 停電確認詳細情報を生成
            //detailBo = new PowerfailConfirmDetailBO();
            //if (powerfailUnconfirmAlarmInfo.getGenRestDisting() == GenRestDistingConstants.GENERATING) {
            //    // 発生・復旧識別が「発生」の場合
            // CW22-0126SI 削除終了

                if (powerfailUnconfirmAlarmInfo.getGenConfirmedFlg() == ConfirmedFlgConstants.UNCONFIRMED) {
                    // 確認済みフラグ(発生)が「未確認」の場合

                    // CW22-0126SI 追加開始
                    // 停電確認詳細情報を生成
                    detailBo = new PowerfailConfirmDetailBO();
                    // CW22-0126SI 追加終了

                    // 発生警報ＩＤへ発生警報ＩＤを設定
                    detailBo.setGenId(powerfailUnconfirmAlarmInfo.getGenId());
                    // 警報ＩＤへ発生警報ＩＤを設定
                    detailBo.setAlarmID(powerfailUnconfirmAlarmInfo.getGenId());
                    // 発生・復旧フラグへ「発生」を設定
                    detailBo.setGenRestFlg(HeHuFlgConstants.GENERATING);
                    confirmBo.getPowerfailConfirmDetailList().add(detailBo);
                }
            // CW22-0126SI 削除開始
            //} else {
            //    // 上記以外
            // CW22-0126SI 削除終了

                // CW22-0269SI 修正開始
                //if (powerfailUnconfirmAlarmInfo.getRestConfirmedFlg() == ConfirmedFlgConstants.UNCONFIRMED) {
                //    // 確認済みフラグ(復旧)が「未確認」の場合
                if ((powerfailUnconfirmAlarmInfo.getRestConfirmedFlg() == ConfirmedFlgConstants.UNCONFIRMED)
                        && (powerfailUnconfirmAlarmInfo.getRestId() > 0)) {
                    // 確認済みフラグ(復旧)が「未確認」で、かつ
                    // 復旧警報ＩＤが擬似復旧のＩＤでない場合
                // CW22-00269SI 修正終了

                    // CW22-0126SI 追加開始
                    // 停電確認詳細情報を生成
                    detailBo = new PowerfailConfirmDetailBO();
                    // CW22-0126SI 追加終了

                    // 発生警報ＩＤへ発生警報ＩＤを設定
                    detailBo.setGenId(powerfailUnconfirmAlarmInfo.getGenId());
                    // 警報ＩＤへ復旧発生警報ＩＤを設定
                    detailBo.setAlarmID(powerfailUnconfirmAlarmInfo.getRestId());
                    // 発生・復旧フラグへ「復旧」を設定
                    detailBo.setGenRestFlg(HeHuFlgConstants.RESTORATION);
                    confirmBo.getPowerfailConfirmDetailList().add(detailBo);
                }
            // CW22-0126SI 削除行
            //}
        }
        // CW22-0126SI 修正終了

        confirmList.add(confirmBo);
        csMessage.setPowerfailConfirmList(confirmList);

        return csMessage;
    }

    /**
     * <p>[概 要] 正常終了時処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param csMessage 停電確認要求電文
     * @throws AlarmCacheException 警報キャッシュの書き込みに失敗した場合
     */
    private void processResultNormal(PowerfailConfirmReqMsgBO csMessage) throws AlarmCacheException {

        // 停電確認情報
        List confirmList = new ArrayList();
        confirmList = csMessage.getPowerfailConfirmList();

        // 警報キャッシュ更新処理のオブジェクトを生成
        PowerfailConfirmCacheWriter writer = new PowerfailConfirmCacheWriter();
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();
        // 警報キャッシュの更新処理を実行
        manager.writeCache(writer, confirmList);

        PowerfailConfirmBO confirmBo = (PowerfailConfirmBO)confirmList.get(0);
        // 停電確認イベントの確認単位（ビルＩＤ,装置ＩＤ）を設定
        PowerfailConfirmedItem item = new PowerfailConfirmedItem();
        item.setBillId(confirmBo.getBillId());
        item.setSotiId(confirmBo.getSotiId());
        PowerfailConfirmedItem[] itemList = {item};

        // イベントパラメータ生成処理
        PowerfailConfirmedEventParameters params = new PowerfailConfirmedEventParameters();
        // 停電確認パラメータを設定
        params.setItemList(itemList);
        // イベントオブジェクト構築
        MonitoringEvent event = new MonitoringEvent(
                this, MonitoringEvent.POWERFAIL_CONFIRMED, params);
        // イベント処理依頼オブジェクト生成
        FireEventTask task = new FireEventTask(event);
        // リスナーへのイベント処理依頼
        MonitoringScreenManager.getInstance().requestTask(task);
    }

    /**
     * <p>[概 要] エラーダイアログを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId 表示するメッセージID
     * @param messageParam メッセージのプレースホルダに埋め込む文字列(なければnull)
     */
    private void createErrorDialog(String messageId, String[] messageParam) {

        if (messageParam == null) {
            // ダイアログを生成
            errorDialog = MonitoringDialog.createDialog(
                    getParentFrame(),
                    getParentFrame().getTitle(),
                    null,
                    DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR,
                    messageId);
        } else {
            // ダイアログを生成
            errorDialog = MonitoringDialog.createDialog(
                    getParentFrame(),
                    getParentFrame().getTitle(),
                    null,
                    DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR,
                    messageId,
                    messageParam);
        }
    }

    /**
     * <p>[概 要] 警告ダイアログを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId 表示するメッセージID
     */
    private void createWarningDialog(String messageId) {

        // ダイアログを生成
        errorDialog = MonitoringDialog.createDialog(
                getParentFrame(),
                getParentFrame().getTitle(),
                null,
                DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_WARNING,
                messageId);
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
        logHelper.setExecutorName(PowerfailMonitorCL.FUNCTION_ID);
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
     * @param messageID メッセージＩＤ
     */
    private void writeInformationLog(String messageID) {
        // エラーログ処理
        InformationLogHelper logHelper = new InformationLogHelper();
        logHelper.setExecutorName(PowerfailMonitorCL.FUNCTION_ID);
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
        logHelper.setExecutorName(PowerfailMonitorCL.FUNCTION_ID);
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
                // falls through
            } catch (InvocationTargetException e) {
                // falls through
            }
        }
    }
}

/*
 * $Log: PowerfailMonitorAlarmConfirmEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */