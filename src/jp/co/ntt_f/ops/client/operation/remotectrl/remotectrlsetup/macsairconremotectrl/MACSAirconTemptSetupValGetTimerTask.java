package jp.co.ntt_f.ops.client.operation.remotectrl.remotectrlsetup.macsairconremotectrl;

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
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.AbstractMACSAirconRemoteCtrlRequestMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.MACSAirconTemptSetupValGetStationReplyMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 「ＭＡＣＳ空調遠隔制御画面」温度設定値取得処理タイマータスククラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/07 CWK2-0064 SI4 対応。
              2006/05/19 CWK2-0083 SP 対応。
              2006/09/01 CWK2-0174 PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 * @author 2006/04/07 梅崎 聡 CWK2-0064 SI4 バグ修正
 * @author 2006/05/19 梅崎 聡 CWK2-0083 SP 故障対応
 * @author 2006/09/01 瀧宮 善正 CWK2-0174 PT2 故障対応
 */
final class MACSAirconTemptSetupValGetTimerTask extends TimerTask {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MACSAirconTemptSetupValGetTimerTask.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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

    /**
     * 応答電文
     */
    private MACSAirconTemptSetupValGetStationReplyMsgBO replyBO = null;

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
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(MACSAirconTemptSetupValGetTimerTask.class);


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFrame 「ＭＡＣＳ空調遠隔制御」画面
     * @param newRequstBO 要求電文
     */
    MACSAirconTemptSetupValGetTimerTask(MACSAirconRemoteCtrlCL newFrame,
                    AbstractMACSAirconRemoteCtrlRequestMsgBO newRequstBO) {

        // 「ＭＡＣＳ空調遠隔制御」画面
        this.frame = newFrame;
        // 要求電文
        this.requestBO = newRequstBO;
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
            // 温度設定設定値取得常駐応答電文の取得
            replyBO = (MACSAirconTemptSetupValGetStationReplyMsgBO) connection.sendReceiveByTempraryPath(requestBO);
            if (replyBO.isProcessResultNormal()) {
                // 処理結果が正常の場合

                //CWK2-0174PT2 追加開始
                // 取得常駐処理前の遠隔制御設定情報(画面情報)をクライアントで保持
                frame.setRemoteCtrlSetupInfoGetStation();
                //CWK2-0174PT2 追加終了

                // AWTイベントディスパッチスレッドで非同期的に実行
                SwingUtilities.invokeLater(new Runnable() {

                    public void run() {

                        // CWK2-0083 SP 追加開始
                        // ビル・設備関連情報を表示
                        frame.dispBilEquipRelInfo(replyBO);
                        // CWK2-0083 SP 追加終了

                        // CWK2-0083 SP 追加開始
                        // MACS空調制御結果（温度設定値）をクライアントに保持
                        frame.setMacsAirconCtrlTemptRsltGroup(
                                replyBO.getMacsAirconCtrlTemptRsltGroup());
                        // CWK2-0083 SP 追加終了

                        // 「遠隔制御設定」テーブル情報を表示
                        frame.dispRemoteCtrlSetupTableInfo(null, replyBO);

                        //CWK2-0174PT2 追加開始
                        if (ctrlReqStat || frame.getCtrlReqStat()) {
                            // 遠隔制御要求が要求中の場合
                            // 実行ボタンを非活性
                            frame.setEnabledButtonExecution(false);
                            frame.setExecutionBtnPushFlg(false);
                        }
                        //CWK2-0174PT2 追加終了

                        // CWK2-0083 SP 削除開始
//                      // MACS空調制御結果（温度設定値）をクライアントに保持
//                      frame.setMacsAirconCtrlTemptRsltGroup(
//                              replyBO.getMacsAirconCtrlTemptRsltGroup());
                        // CWK2-0083 SP 削除終了

                        // CWK2-0083 SP 追加開始
                        // ユニット設定値情報をクライアントに保持
                        frame.setUnitSetupStatGroup(replyBO.getUnitSetupStatGroup());
                        // CWK2-0083 SP 追加終了

                        // 代表点温度情報を表示
                        frame.dispTemptInfo();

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
                if (frame.getTextFieldMessageKbn() != OPE_STAT_GET) {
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
                    String messageId = replyBO.getDialogMessageId();
                    String message = replyBO.getDialogMessage();
                    if (messageId != null) {
                        if (messageId.equals(MACSAirconRemoteCtrlDialog.TEMPT_GET_INFOMATION)) {
                            // 代表点温度取得不可(CD04008)
                            // ステータスバーへのメッセージ表示
                            frame.dispMessageTxtFld(messageId, AIRCON_TEMPT_GET);
                        } else if (messageId.equals(MACSAirconRemoteCtrlDialog.TEMPT_NODATA_INFOMATION)) {
                            // 温度情報取得不可(CD00019)
                            // ステータスバーへのメッセージ表示
                            frame.dispMessageTxtFld(messageId, message, AIRCON_TEMPT_GET);
                        } else if (messageId.equals(MACSAirconRemoteCtrlDialog.CTRL_WARNING)) {
                            // 制御不可(CD04012)
                            // ダイアログ表示
                            dispDialog(messageId, message);
                        } else if (messageId.equals(MACSAirconRemoteCtrlDialog.REQUEST_EQUIPCTRL_WARNING)) {
                            // 制御不可(CD04018)
                            // CWK2-0064 SI4 修正開始
//                          // ダイアログ表示
//                          dispDialog(messageId, message);
                            // ステータスバーへのメッセージ表示
                            frame.dispMessageTxtFld(messageId, message, AIRCON_TEMPT_GET);
                            // CWK2-0064 SI4 修正終了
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
    private void dispDialog(String messageId) {

        // メッセージを作成
        String message = MessageHandlerUtil.getMessage(messageId, new String[] {"端末",
                        "業務サーバ"});

        dispDialog(messageId, message);
    }

    /**
     * <p>[概 要] ダイアログを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージＩＤ
     * @param message 表示メッセージ
     */
    private void dispDialog(String messageId, String message) {

        if (!frame.checkDispDialogMsg(message)) {
            // ダイアログを生成
            messageDialog = new MACSAirconRemoteCtrlDialog(
                            frame,
                            null,
                            DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_ERROR,
                            messageId,
                            message,
                            MACSAirconRemoteCtrlDialog.EVENTSBTCD_TEMPTSETUPVALGET_TIMERTASK);
            // ダイアログを表示
            messageDialog.showDialog();
            // 表示ダイアログ数を加算
            frame.increaseDispDialog();
        }
    }

    /**
     * <p>[概 要] ダイアログを表示します。</p>
     * <p>[詳 細] サーバ側エラー時の応答電文を元にダイアログを表示します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void dispErrDialog() {

        if (!frame.checkDispDialogMsg(errReply.getDialogMessage())) {
            // ダイアログを生成
            messageDialog = new MACSAirconRemoteCtrlDialog(
                            frame,
                            errReply.getOccurenceTimeStamp(),
                            DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_ERROR,
                            errReply.getDialogMessageId(),
                            errReply.getDialogMessage(),
                            MACSAirconRemoteCtrlDialog.EVENTSBTCD_TEMPTSETUPVALGET_TIMERTASK);
            messageDialog.showDialog();
            // 表示ダイアログ数を加算
            frame.increaseDispDialog();
        }

    }
}
/*
 * $Log: MACSAirconTemptSetupValGetTimerTask.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */