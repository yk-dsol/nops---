package jp.co.ntt_f.ops.client.operation.remotectrl.remotectrlsetup.macsairconremotectrl;

//CWK2-0042MA 追加開始
import java.sql.Timestamp;
//CWK2-0042MA 追加終了
import java.util.TimerTask;
import javax.swing.SwingUtilities;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.exception.AbstractClientException;
import jp.co.ntt_f.ops.client.base.exception.ClientTimeoutException;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.AbstractMACSAirconRemoteCtrlRequestMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.MACSAirconCtrlRsltGroup;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.MACSAirconOpeStatGetStationReplyMsgBO;
// CWK2-0168 SI4 追加開始
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.MACSAirconOpeStatGetStationReqMsgBO;
// CWK2-0168 SI4 追加終了
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 「ＭＡＣＳ空調遠隔制御画面」運転状態取得処理タイマータスククラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/09 CWK2-0168 SI4 対応。
 *            2006/05/19 CWK2-0083 SP 対応。
 *            2006/08/08 CWK2-0042MA 対応。
 *            2006/09/01 CWK2-0174PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 * @author 2006/05/09 梅崎 聡 CWK2-0168 SI4 故障対応
 * @author 2006/05/19 梅崎 聡 CWK2-0083 SP 故障対応
 * @author 2006/08/08 伊藤 正顕 CWK2-0042MA修正
 * @author 2006/09/01 瀧宮 善正 CWK2-0174PT2 故障対応
 */
final class MACSAirconOpeStatGetTimerTask extends TimerTask {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MACSAirconOpeStatGetTimerTask.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 通信異常が発生した場合に出力するエラーログのメッセージＩＤです。
     */
    private static final String CONNECTION_ERROR_LOG = "LZ00102";

    /**
     * 接続タイムアウトが発生した場合に出力するエラーログのメッセージＩＤです。
     */
    private static final String TIMEOUT_ERROR_LOG = "LZ00103";

    /**
     * 初期値を表す固定値です。
     */
    private static final int INIT_INT = 0;

    /**
     * 運転状態タイマ処理を表す固定値です。
     */
    private static final int OPE_STAT_GET = 1;

    /**
     * 温度取得タイマ処理を表す固定値です。
     */
    private static final int AIRCON_TEMPT_GET = 2;

    /**
     * 「ＭＡＣＳ空調遠隔制御」画面
     */
    private MACSAirconRemoteCtrlCL frame = null;

    /**
     * 要求電文
     */
    private AbstractMACSAirconRemoteCtrlRequestMsgBO requestBO = null;

    // CWK2-0168 SI4 追加開始
    /**
     * 要求電文
     */
    private MACSAirconOpeStatGetStationReqMsgBO reqBO = null;
    // CWK2-0168 SI4 追加終了

    /**
     * 応答電文
     */
    private MACSAirconOpeStatGetStationReplyMsgBO replyBO = null;

    /**
     * Ｃ/Ｓ間接続時の例外です。
     */
    private AbstractClientException csException = null;

    /**
     * サーバ側エラー時の応答電文です。
     */
    private AbstractCsMessage errReply = null;

    /**
     * メッセージ表示ダイアログです。
     */
    private MACSAirconRemoteCtrlDialog messageDialog = null;

    // CWK2-0083 SP 追加開始
    /**
     * 制御要求状態です。
     */
    private boolean ctrlReqStat = false;
    // CWK2-0083 SP 追加終了

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(MACSAirconOpeStatGetTimerTask.class);


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFrame 「ＭＡＣＳ空調遠隔制御」画面
     * @param newRequstBO 要求電文
     */
    MACSAirconOpeStatGetTimerTask(MACSAirconRemoteCtrlCL newFrame,
                    AbstractMACSAirconRemoteCtrlRequestMsgBO newRequstBO) {

        // 「ＭＡＣＳ空調遠隔制御」画面
        this.frame = newFrame;
        // 要求電文
        this.requestBO = newRequstBO;
        // CWK2-0168 SI4 追加開始
        this.reqBO = (MACSAirconOpeStatGetStationReqMsgBO)newRequstBO;
        // CWK2-0168 SI4 追加終了
    }


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] タイマータスクを実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void run() {

        try {
            // サーバ側エラー時の応答電文の初期化
            errReply = null;
            // Ｃ/Ｓ間接続時の例外の初期化
            csException = null;

            //CWK2-0174PT2 削除開始
//            // 取得常駐処理前の遠隔制御設定情報(画面情報)をクライアントで保持
//            frame.setRemoteCtrlSetupInfoGetStation();
            //CWK2-0174PT2 削除終了

            // スクロールバーの位置を保持
            frame.setScrollBarValue();

            // CWK2-0083 SP 追加開始
            // 処理前の制御要求状態を保持
            ctrlReqStat = frame.getCtrlReqStat();
            // CWK2-0083 SP 追加終了

            // 非常中パス接続
            final CommunicationClient connection = CommunicationClient.getInstance();
            // 運転状態取得常駐応答電文の取得
            replyBO = (MACSAirconOpeStatGetStationReplyMsgBO) connection.sendReceiveByTempraryPath(requestBO);
            if (replyBO.isProcessResultNormal()) {
                // 処理結果が正常の場合

                //CWK2-0174PT2 追加開始
                // 取得常駐処理前の遠隔制御設定情報(画面情報)をクライアントで保持
                frame.setRemoteCtrlSetupInfoGetStation();
                //CWK2-0174PT2 追加終了

                // AWTイベントディスパッチスレッドで非同期的に実行
                SwingUtilities.invokeLater(new Runnable() {

                    public void run() {

                        // CWK2-0168 SI4 追加開始
                        // 前回取得日時を保持
                        frame.setBeforeGetTime(replyBO.getBeforeGetTime());
                        reqBO.setBeforeGetTime(replyBO.getBeforeGetTime());
                        // CWK2-0168 SI4 追加終了

                        // CWK2-0083 SP 削除開始
//                      // ビル・設備関連情報を表示
//                      frame.dispBilEquipRelInfo(replyBO);
                        // CWK2-0083 SP 削除終了

                        // MACS空調制御結果（運転状態）をクライアントに保持
                        frame.setMacsAirconCtrlOpeRsltGroup(
                                replyBO.getMacsAirconCtrlOpeRsltGroup());

                        // 「遠隔制御設定」テーブル情報を表示
                        frame.dispRemoteCtrlSetupTableInfo(replyBO, null);

                        //CWK2-0174PT2 追加開始
                        if (ctrlReqStat || frame.getCtrlReqStat()) {
                            // 遠隔制御要求が要求中の場合
                            // 実行ボタンを非活性
                            frame.setEnabledButtonExecution(false);
                            frame.setExecutionBtnPushFlg(false);
                        }
                        //CWK2-0174PT2 追加終了

                        // 遠隔制御対象装置情報を表示
                        frame.dispRemoteCtrlTargetEquipInfo();

                        // 実行ボタン押下時の変更判定用画面情報をクライアントに保持
                        // (温度の変更情報は保持しない)
                        frame.setRemoteCtrlSetupInfoActBtnPush(false, false);

                        //CWK2-0174PT2 追加開始
                        if (frame.getExecutionBtnPushFlg()) {
                            // 実行ボタンを非活性
                            frame.setEnabledButtonExecution(false);
                        }
                        //CWK2-0174PT2 追加終了
                    }
                });
            } else if (replyBO.isProcessResultError()) {
                // 処理結果が異常の場合
                this.errReply = replyBO;
            }
        } catch (ConnectException e) {
            // 通信異常
            csException = e;
        } catch (ClientTimeoutException e) {
            // 接続タイムアウト
            csException = e;
        }
        // 終了処理の実行
        this.terminate();
    }


    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void terminate() {

        // AWTイベントディスパッチスレッドで非同期的に実行
        SwingUtilities.invokeLater(new Runnable() {

            public void run() {

                //CWK2-1074PT2 削除開始
//                // CWK2-0083 SP 追加開始
//                if (ctrlReqStat || frame.getCtrlReqStat()) {
//                    frame.setEnabledButtonExecution(false);
//                }
//                // CWK2-0083 SP 追加終了
                //CWK2-0174PT2 削除終了

                // 前回の運転情報取得処理で表示したステータスバーの内容であればクリアする
                if (frame.getTextFieldMessageKbn() != AIRCON_TEMPT_GET) {
                    // ステータスバー(メッセージ表示欄)を初期化
                    frame.dispMessageTxtFld(null, INIT_INT);
                }

                if (csException != null) {
                    // 例外が発生している場合
                    if (csException instanceof ConnectException) {
                        // 通信異常
                        // ログ出力
                        writeLog(CONNECTION_ERROR_LOG);
                        // ダイアログ表示
                        dispDialog(MACSAirconRemoteCtrlDialog.CONNECTION_ERROR);
                    } else if (csException instanceof ClientTimeoutException) {
                        // 接続タイムアウト
                        // ログ出力
                        writeLog(TIMEOUT_ERROR_LOG);
                        // ダイアログ表示
                        dispDialog(MACSAirconRemoteCtrlDialog.TIMEOUT_ERROR);
                    }
                } else if (errReply != null) {
                    // サーバ側エラーが発生している場合
                    dispErrDialog();
                } else {
                    // 上記以外の場合
                    // MACS空調制御結果を表示
                    int ctrlRsltGroupNum = replyBO.getMacsAirconCtrlRsltGroupNum();
                    if (ctrlRsltGroupNum > 0) {
                        MACSAirconCtrlRsltGroup[] ctrlRsltGroup = replyBO.getMacsAirconCtrlRsltGroup();
                        for (int i = 0; i < ctrlRsltGroupNum; i++) {
                            String macdSeigyokekka = ctrlRsltGroup[i].getMacsSeigyok();
                            String macdSeigyoErrorNaiyo = ctrlRsltGroup[i].getMacsSeigyoErrorNaiyo();
                            //CWK2-0042MA 追加開始
                            Timestamp macdSeigyoTime = ctrlRsltGroup[i].getTime();
                            //CWK2-0042MA 追加終了
                            if (macdSeigyokekka != null) {
                                if (macdSeigyokekka.equals(ErrorCdConstants.SERIAL_CONTROL_IMPOSSIBLE)) {
                                    // エラーＣＤが"シリアル制御不可"
                                    //CWK2-0042MA 修正開始
//                                    dispMacsAirconCtrlRsltMessage(macdSeigyoErrorNaiyo);
                                    dispMacsAirconCtrlRsltMessage(macdSeigyoErrorNaiyo, macdSeigyoTime);
                                    //CWK2-0042MA 修正終了
                                } else if (macdSeigyokekka.equals(ErrorCdConstants.MURE_RES_NONE)) {
                                    // エラーＣＤが"ＭＵＲＥ無応答"
                                    //CWK2-0042MA 修正開始
//                                    dispMacsAirconCtrlRsltMessage(macdSeigyoErrorNaiyo);
                                    dispMacsAirconCtrlRsltMessage(macdSeigyoErrorNaiyo, macdSeigyoTime);
                                    //CWK2-0042MA 修正終了
                                //CWK2-0042MA 追加開始
                                } else if (macdSeigyokekka.equals(ErrorCdConstants.NORMAL)) {
                                    // エラーＣＤが"正常"
                                    frame.dispMessageTxtFld(null, OPE_STAT_GET);
                                //CWK2-0042MA 追加終了
                                } else {
                                    // エラーＣＤが"シリアル制御不可"・"ＭＵＲＥ無応答"以外
                                    // ステータスバーへのメッセージ表示
                                    //CWK2-0042MA 修正開始
//                                    frame.dispMessageTxtFld(
//                                            MACSAirconRemoteCtrlDialog.REQUEST_EQUIPCTRL_WARNING, OPE_STAT_GET);
                                    frame.dispMessageTxtFld(
                                            MACSAirconRemoteCtrlDialog.REQUEST_EQUIPCTRL_WARNING,
                                            macdSeigyoErrorNaiyo,
                                            OPE_STAT_GET);
                                    //CWK2-0042MA 修正終了

                                }
                            }
                        }
                    }

                    String untnJyokyo = replyBO.getUntnJyokyo();
                    if (untnJyokyo != null) {
                        if (untnJyokyo.equals(MACSAirconRemoteCtrlDialog.UPDATETIME_OVER_INFOMATION)
                                || untnJyokyo.equals(MACSAirconRemoteCtrlDialog.OPESTAT_INVALID_MESSAGE)) {
                            // 更新時間超過(CD04009)
                            // 表示形式の違う運転状態受信(CD04013)
                            // ステータスバーへのメッセージ表示
                            frame.dispMessageTxtFld(untnJyokyo, OPE_STAT_GET);

                        } else if (untnJyokyo.equals(MACSAirconRemoteCtrlDialog.CTRL_WARNING)
                                || untnJyokyo.equals(MACSAirconRemoteCtrlDialog.REQUEST_EQUIPCTRL_WARNING)) {
                            // その他エラー(CD04012,CD04018)
                            // ステータスバーへのメッセージ表示
                            frame.dispMessageTxtFld(untnJyokyo, replyBO.getUntnJyokyoMsg(), OPE_STAT_GET);

                        }
                    }
                }
            }
        });
    }


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージＩＤ
     */
    private void writeLog(String messageId) {

        // ログハンドラー
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(MACSAirconRemoteCtrlCL.FUNCTION_NAME);
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(new String[] {"端末～業務サーバ"});
        logHelper.writeLog();
    }


    /**
     * <p>[概 要] ダイアログを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージＩＤ
     */
    private void dispDialog(final String messageId) {

        // メッセージを作成
        String message = MessageHandlerUtil.getMessage(messageId, new String[] {"端末",
                        "業務サーバ"});
        if (!frame.checkDispDialogMsg(message)) {

            // ダイアログを生成
            messageDialog = new MACSAirconRemoteCtrlDialog(frame, null,
                            DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_ERROR, messageId, message,
                            MACSAirconRemoteCtrlDialog.EVENTSBTCD_OPESTATGET_TIMERTASK);
            // ダイアログを表示
            messageDialog.showDialog();
            // 表示ダイアログ数を加算
            frame.increaseDispDialog();

        }
    }


    /**
     * <p>[概 要] ダイアログを表示します。</p>
     * <p>[詳 細] サーバ側エラー時の応答電文を元にダイアログを表示します。</p>
     * <p>[備 考] ステータスバー表示メッセージについてはステータスバーに表示します。</p>
     */
    private void dispErrDialog() {

        String messageId = errReply.getDialogMessageId();
        if (messageId.equals(MACSAirconRemoteCtrlDialog.DATA_DELETE_ERROR)) {
            // データ削除(CD04019)
            // ステータスバーへのメッセージ表示
            frame.dispMessageTxtFld(messageId, OPE_STAT_GET);

        }
        if (!frame.checkDispDialogMsg(errReply.getDialogMessage())) {

            // ダイアログを生成
            messageDialog = new MACSAirconRemoteCtrlDialog(frame,
                            errReply.getOccurenceTimeStamp(),
                            DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_ERROR, messageId,
                            errReply.getDialogMessage(),
                            MACSAirconRemoteCtrlDialog.EVENTSBTCD_OPESTATGET_TIMERTASK);
            messageDialog.showDialog();
            // 表示ダイアログ数を加算
            frame.increaseDispDialog();

        }
    }


    /**
     * <p>[概 要] MACS空調制御結果メッセージを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message 表示メッセージ
     * @param time 時計情報です。
     */
    //CWK2-0042MA 修正開始
//    private void dispMacsAirconCtrlRsltMessage(String message) {
    private void dispMacsAirconCtrlRsltMessage(String message, Timestamp time) {
    //CWK2-0042MA 修正終了

        //CWK2-0042MA 修正開始
//        if (!frame.checkDispDialogMsg(message)) {
        if (!frame.checkDispDialogMsgTime(message, time)) {
        //CWK2-0042MA 修正開始

            // ダイアログを生成
            messageDialog = new MACSAirconRemoteCtrlDialog(frame, null,
                            DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_ERROR,
                            MACSAirconRemoteCtrlDialog.CTRTSETUP_IMPPOSIBLE_ERROR,
                            message, MACSAirconRemoteCtrlDialog.EVENTSBTCD_ACTBUTTONPUSH);
            messageDialog.showDialog();
            // 表示ダイアログ数を加算
            frame.increaseDispDialog();
        }
    }
}
/*
 * $Log: MACSAirconOpeStatGetTimerTask.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */