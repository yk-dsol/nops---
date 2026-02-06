package jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.powerfailmonitorupdbillist;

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
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
// CW22-0126SI 削除行
//import jp.co.ntt_f.ops.common.constants.KeihoKakuninFlgConstants;
// CW22-0126SI 追加行
import jp.co.ntt_f.ops.common.constants.MikakuFlgConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.message.cs.monitoring.powerfailmonitor.powerfailconfirm.PowerfailConfirmBO;
import jp.co.ntt_f.ops.message.cs.monitoring.powerfailmonitor.powerfailconfirm.PowerfailConfirmDetailBO;
import jp.co.ntt_f.ops.message.cs.monitoring.powerfailmonitor.powerfailconfirm.PowerfailConfirmReqMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 更新ビル一覧停電確認機能のイベント処理を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] DBアクセス時に呼ばれます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/29 v2_2-18 新規</p>
 * <p>[履 歴] 2007/03/07 CW22-0126 SI 修正</p>
 * <p>[履 歴] 2007/03/15 CW22-0126 SI 修正</p>
 * <p>[履 歴] 2007/04/03 CW22-0269 SI 修正</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/29 松宮 亜希 初版
 * @author 2007/03/07 浅野 智博 CW22-0126 SI バグ修正
 * @author 2007/03/15 浅野 智博 CW22-0126 SI バグ修正
 * @author 2007/04/03 原口 雅則 CW22-0269 SI バグ修正
 */
final class PowerfailMonitorUpdBilListAlarmConfirmEventThread extends AbstractMonitoringEventThread  {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailMonitorUpdBilListAlarmConfirmEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
        .getMessageHandlingHelper(PowerfailMonitorUpdBilListAlarmConfirmEventThread.class);

    /**
     * 送信元機能IDです。
     */
    private static final String FUNCTION_ID = "A280101";

    /**
     * 機能処理名です。
     */
    private static final String FUNCTION_NAME = "更新ビル一覧停電確認設定スレッド";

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
    private static final String ALARM_NOT_FOUNT_DIALOG = "CA01018";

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
    private PowerfailMonitorUpdBilListCL parentFrame = null;

    /**
     * ダイアログです。
     */
    private MonitoringDialog errorDialog = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame 処理中ダイアログの親フレーム
     */
    protected PowerfailMonitorUpdBilListAlarmConfirmEventThread(
            AbstractAsyncFrame newParentFrame) {

        super(newParentFrame, true);
        parentFrame = (PowerfailMonitorUpdBilListCL)newParentFrame;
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

        // C/S間パラメータを設定
        // 初期情報取得要求電文を生成し共通情報を設定
        PowerfailConfirmReqMsgBO requestMessageEast = setCsParameterCommonItem(OpsSbtCdConstants.EAST);
        PowerfailConfirmReqMsgBO requestMessageWest = setCsParameterCommonItem(OpsSbtCdConstants.WEST);

        // 画面のスプレッドシートより東西ビルに分けてパラメータを設定
        // 表示されているテーブルより行グループリストを取得
        List snapShotRowGroupList = parentFrame.getVisibleTable().getSnapShotGroupRowList();
        int rowGroupCount = snapShotRowGroupList.size();

        for (int i = 0; i < rowGroupCount; i++) {
            // 停電監視更新ビル一覧機能で使用するビル情報を取得
            PowerfailMonitorUpdBilListBillInfo billInfo =
                ((PowerfailMonitorUpdBilListRowGroup)snapShotRowGroupList.get(i)).getBillInfo();

            // 東西ＯＰＣ識別ＣＤ
            int opcSbtCd = CommonOpcInfoMap.getInstance().getOpssbtCd(billInfo.getSitenCd());
            // 東ＯＰＣビルの場合
            if (opcSbtCd == OpsSbtCdConstants.EAST) {
                // 停電確認情報リストを設定
                requestMessageEast.getPowerfailConfirmList().addAll(createPowerfailConfirmList(billInfo));
            // 西ＯＰＣビルの場合
            } else if (opcSbtCd == OpsSbtCdConstants.WEST) {
                // 停電確認情報リストを設定
                requestMessageWest.getPowerfailConfirmList().addAll(createPowerfailConfirmList(billInfo));
            }
        }

        // 東ＯＰＣビルが存在する場合
        if (!requestMessageEast.getPowerfailConfirmList().isEmpty()) {
            if (MHH.isDebug()) {
                MHH.debug("東ＯＰＣビル停電確認処理開始");
            }
            // 停電確認処理実行
            requestConfirm(requestMessageEast);
        }
        // 西ＯＰＣビルが存在する場合
        if (!requestMessageWest.getPowerfailConfirmList().isEmpty()) {
            if (MHH.isDebug()) {
                MHH.debug("西ＯＰＣビル停電確認処理開始");
            }
            // 停電確認処理実行
            requestConfirm(requestMessageWest);
        }
    }

    /**
     * <p>[概 要] 停電確認処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMessage ビル情報
     */
    private void requestConfirm(PowerfailConfirmReqMsgBO reqMessage) {

        ICsMessage csMessage = null;

        try {
            if (MHH.isDebug()) {
                MHH.debug("更新ビル一覧停電確認設定スレッド開始");
            }
            // 要求電文送信ログ出力
            writeInformationLog(ALARM_CONFIRM_SERVER_START);
            // 非常駐パスの同期処理
            csMessage = CommunicationClient.getInstance().sendReceiveByTempraryPath(reqMessage);
            // 応答電文受信ログ出力
            writeInformationLog(ALARM_CONFIRM_SERVER_END);

            // 処理結果が正常の場合
            if (csMessage.isProcessResultNormal()) {
                // 正常終了時処理を行う
                executeResultNormal(reqMessage);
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
                        reqMessage.getOccurenceTimeStamp(),
                        DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_ERROR,
                        reqMessage.getDialogMessageId(),
                        reqMessage.getDialogMessage());
            }
        // 接続異常
        } catch (ConnectException ex) {
            // 激甚業務規制中の場合
            if (ex.isSevereRegulated()) {
                if (MHH.isDebug()) {
                    MHH.debug("更新ビル一覧停電確認設定スレッド:激甚業務規制中");
                }
                // ログ出力
                writeInfoSevereRegulatedLog();
                try {
                    // 正常終了時処理を行う
                    executeResultNormal(reqMessage);
                } catch (Exception exc) {
                    if (exc.getCause() instanceof RuntimeException) {
                        // ダイアログを生成
                        createWarningDialog(ALARM_NOT_FOUNT_DIALOG);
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
                createWarningDialog(ALARM_NOT_FOUNT_DIALOG);
            } else {
                // エラーログ出力処理
                writeFatalErrorLog(SYSTEM_ERROR_LOG, null, ex);
                // ダイアログを生成
                createErrorDialog(SYSTEM_ERROR_DIALOG, null);
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("更新ビル一覧停電確認設定スレッド終了");
        }
    }

    /**
     * <p>[概 要] C/S間メッセージの共通部分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param opcSbtCd 東西OPC識別CD
     * @return 停電確認要求電文
     */
    private PowerfailConfirmReqMsgBO setCsParameterCommonItem(int opcSbtCd) {

        PowerfailConfirmReqMsgBO csMessage = new PowerfailConfirmReqMsgBO();

        // 送信元機能ID
        csMessage.setSenderFunctionId(FUNCTION_ID);
        // 送信元機能名
        csMessage.setSenderFunctionName(FUNCTION_NAME);
        // 東西OPC識別CD
        csMessage.setOpcSbtCd(opcSbtCd);
        // システム日時
        csMessage.setSysdate(new Timestamp(System.currentTimeMillis()));

        return csMessage;
    }

    /**
     * <p>[概 要] 停電確認情報リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param powerfailBillInfo ビル情報
     * @return 停電確認情報リスト
     */
    private List createPowerfailConfirmList(PowerfailMonitorUpdBilListBillInfo powerfailBillInfo) {

        // 停電確認情報
        List confirmList = new ArrayList();
        // 停電情報
        List powerfailInfoList = powerfailBillInfo.getPowerfailInfoList();

        // 停電情報の件数分繰り返す
        int powerfailInfoCount = powerfailInfoList.size();
        for (int i = 0; i < powerfailInfoCount; i++) {
            // 警報情報
            PowerfailMonitorUpdBilListAlarmInfo alarmInfo =
                (PowerfailMonitorUpdBilListAlarmInfo) powerfailInfoList.get(i);

            // 停電確認情報
            PowerfailConfirmBO confirmBo = new PowerfailConfirmBO();
            // 停電確認詳細情報
            PowerfailConfirmDetailBO detailBo = null;

            // ビルＩＤ
            confirmBo.setBillId(powerfailBillInfo.getBillId());
            // 監視装置ＩＤ
            confirmBo.setSotiId(alarmInfo.getSotiId());

            // CW22-0126SI 修正開始
            //// 初回発生確認フラグが未確認の場合
            //if (alarmInfo.getFirstGenFlg() == KeihoKakuninFlgConstants.FLAG_OFF) {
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
            //    confirmBo.getPowerfailConfirmDetailList().add(detailBo);
            //}
            //// 初回復旧確認フラグが未確認の場合
            //if (alarmInfo.getFirstRestFlg() == KeihoKakuninFlgConstants.FLAG_OFF) {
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
            //    confirmBo.getPowerfailConfirmDetailList().add(detailBo);
            //}
            //// 最新発生確認フラグが未確認の場合
            //if (alarmInfo.getLatestGenFlg() == KeihoKakuninFlgConstants.FLAG_OFF) {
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
            //        confirmBo.getPowerfailConfirmDetailList().add(detailBo);
            //    }
            //}
            //// 最新復旧確認フラグが未確認の場合
            //if (alarmInfo.getLatestRestFlg() == KeihoKakuninFlgConstants.FLAG_OFF) {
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
            //        confirmBo.getPowerfailConfirmDetailList().add(detailBo);
            //    }
            //}
            // 初回発生確認フラグが未確認の場合
            if (alarmInfo.getFirstGenFlg() == MikakuFlgConstants.NOT_CONFIRMED) {
                // 初回発生警報ＩＤを設定
                confirmBo.setSyoTkeihoHatId(alarmInfo.getFirstGenId());
            }
            // 初回復旧確認フラグが未確認の場合
            if (alarmInfo.getFirstRestFlg() == MikakuFlgConstants.NOT_CONFIRMED) {
                // 初回復旧警報ＩＤを設定
                confirmBo.setSyoTkeihoFukId(alarmInfo.getFirstRestId());
            }
            // 最新発生確認フラグが未確認の場合
            if (alarmInfo.getLatestGenFlg() == MikakuFlgConstants.NOT_CONFIRMED) {
                // 最新発生警報ＩＤを設定
                confirmBo.setSaiTkeihoHatId(alarmInfo.getLatestGenId());
            }
            // 最新復旧確認フラグが未確認の場合
            if (alarmInfo.getLatestRestFlg() == MikakuFlgConstants.NOT_CONFIRMED) {
                // 最新復旧警報ＩＤを設定
                confirmBo.setSaiTkeihoFukId(alarmInfo.getLatestRestId());
            }
            // 未確認停電警報情報を取得
            List unconfirmAlarmList = alarmInfo.getUnconfirmAlarmInfoList();
            int unconfirmAlarmCount = unconfirmAlarmList.size();

            // 未確認停電警報情報の件数分繰り返す
            for (int j = 0; j < unconfirmAlarmCount; j++) {

                PowerfailUnconfirmAlarmInfo powerfailUnconfirmAlarmInfo =
                    (PowerfailUnconfirmAlarmInfo) unconfirmAlarmList.get(j);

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
                    // CW22-0269SI 修正終了

                        // CW22-0126SI 追加開始
                        // 停電確認詳細情報を生成
                        detailBo = new PowerfailConfirmDetailBO();
                        // CW22-0126SI 追加終了

                        // 発生警報ＩＤへ発生警報ＩＤを設定
                        detailBo.setGenId(powerfailUnconfirmAlarmInfo.getGenId());
                        // 警報ＩＤへ復旧警報ＩＤを設定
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
        }
        return confirmList;
    }

    /**
     * <p>[概 要] 正常終了時処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMessage 停電確認要求電文
     * @throws AlarmCacheException 警報キャッシュの書き込みに失敗した場合
     */
    private void executeResultNormal(PowerfailConfirmReqMsgBO reqMessage) throws AlarmCacheException {

        // 停電確認情報
        List confirmList = new ArrayList();
        confirmList = reqMessage.getPowerfailConfirmList();

        // 警報キャッシュ更新処理のオブジェクトを生成
        PowerfailConfirmCacheWriter writer = new PowerfailConfirmCacheWriter();
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();
        // 警報キャッシュの更新処理を実行
        manager.writeCache(writer, confirmList);

        PowerfailConfirmBO confirmBo = null;

        // 停電確認情報の件数分繰り返す
        int confirmListCount = confirmList.size();
        PowerfailConfirmedItem[] itemList = new PowerfailConfirmedItem[confirmListCount];
        for (int i = 0; i < confirmListCount; i++) {
            confirmBo = new PowerfailConfirmBO();
            confirmBo = (PowerfailConfirmBO)confirmList.get(i);
            // 停電確認イベントの確認単位（ビルＩＤ,装置ＩＤ）を設定
            itemList[i] = new PowerfailConfirmedItem();
            itemList[i].setBillId(confirmBo.getBillId());
            itemList[i].setSotiId(confirmBo.getSotiId());
        }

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

        if (errorDialog == null) {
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
    }

    /**
     * <p>[概 要] 警告ダイアログを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId 表示するメッセージID
     */
    private void createWarningDialog(String messageId) {

        if (errorDialog == null) {
            // ダイアログを生成
            errorDialog = MonitoringDialog.createDialog(
                    getParentFrame(),
                    getParentFrame().getTitle(),
                    null,
                    DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_WARNING,
                    messageId);
        }
    }

    /**
     * <p>[概 要] システム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageID 表示するメッセージＩＤ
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
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージＩＤ
     */
    private void writeInformationLog(String messageId) {
        // エラーログ処理
        InformationLogHelper logHelper = new InformationLogHelper();
        logHelper.setExecutorName(PowerfailMonitorUpdBilListCL.FUNCTION_ID);
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        logHelper.setMessageId(messageId);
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
 * $Log: PowerfailMonitorUpdBilListAlarmConfirmEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
