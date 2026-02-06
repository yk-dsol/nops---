package jp.co.ntt_f.ops.client.operation.remotectrl.remotectrlsetup.generalequipremotectrl;

//CWK2-0087MA 追加開始
import java.sql.Timestamp;
//CWK2-0087MA 追加終了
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
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.AbstractGeneralEquipRemoteCtrlReqMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.GeneralEquipRemoteCtrlDialogMsgSetter;
//CWK2-0151 SP 追加開始
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.GeneralEquipRemoteCtrlRsltGroup;
//CWK2-0151 SP 追加終了
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.IReplyScrInitInfoGetParamBO;


/**
 * <p>[概 要] 一般設備遠隔制御のタイマータスククラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] J2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2005/11/16 CWK2-0101PT 対応。
              2006/05/26 CWK2-0151 SP 対応。
              2006/08/19 CWK2-0087 MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 * @author 2006/05/26 梅崎 聡 CWK2-0151 SP 故障対応
 * @author 2006/08/19 瀧宮 善正 CWK2-0087 MA 故障対応
 */
final class GeneralEquipRemoteCtrlTimerTask extends TimerTask {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GeneralEquipRemoteCtrlTimerTask.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 接続の取得に失敗した場合に出力するダイアログのメッセージＩＤです。
     */
    private static final String CONNECTION_ERROR_DIALOG = "CZ00103";

    /**
     * 接続時タイムアウトの場合に出力するダイアログのメッセージＩＤです。
     */
    private static final String TIMEOUT_ERROR_DIALOG = "CZ00104";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String CONNECTION_ERROR_LOG = "LZ00102";

    /**
     * 接続時タイムアウトの場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String TIMEOUT_ERROR_LOG = "LZ00103";

    /**
     * 一般設備遠隔制御のタイマーフラグ（初期状態）です。
     */
    static final int GENERALEQUIPREMOTECTRL_TIMERFLG_INIT = 0;

    /**
     * 一般設備遠隔制御のタイマーフラグ（起動中）です。
     */
    static final int GENERALEQUIPREMOTECTRL_TIMERFLG_START = 1;

    /**
     * 一般設備遠隔制御のタイマーフラグ（停止中）です。
     */
    static final int GENERALEQUIPREMOTECTRL_TIMERFLG_STOP = 2;

    /**
     * 一般設備遠隔制御画面です。
     */
    private GeneralEquipRemoteCtrlCL frame = null;

    /**
     * 要求電文です。
     */
    private AbstractGeneralEquipRemoteCtrlReqMsgBO req = null;

    /**
     * 応答電文です。
     */
    private AbstractCsMessage reply = null;

    /**
     * サーバ側エラー時の応答電文です。
     */
    private AbstractCsMessage errReply = null;

    /**
     * Ｃ/Ｓ間接続時の例外です。
     */
    private AbstractClientException csException = null;

    /**
     * イベント種別ＣＤです。
     */
    private int eventSbtCd = GeneralEquipRemoteCtrlCL.EVENTSBTCD_INITVALUE;

    /**
     * メッセージ表示ダイアログです。
     */
    private GeneralEquipRemoteCtrlDialog dialog = null;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFrame 呼び出し元画面
     * @param newEventSbtCd イベント種別ＣＤ
     */
    GeneralEquipRemoteCtrlTimerTask(GeneralEquipRemoteCtrlCL newFrame, int newEventSbtCd) {

        this.frame = newFrame;
        this.eventSbtCd = newEventSbtCd;
    }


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

            // 要求電文の取得
            if (eventSbtCd == GeneralEquipRemoteCtrlCL.EVENTSBTCD_REGINTMEAS_TIMERTASK) {
                // 定間隔計測取得の場合
                req = frame.getRegIntMeasGetStationReqMsg();
            } else if (eventSbtCd == GeneralEquipRemoteCtrlCL.EVENTSBTCD_ALARMHISTORY_TIMERTASK) {
                // ビル警報表示取得の場合
                req = frame.getAlarmHistoryGetStationReqMsg();
            }

            // スクロールバーの位置を保持
            frame.setScrollBarValue();

            // 非常中パス接続
            final CommunicationClient connection = CommunicationClient.getInstance();
            // 応答電文の取得
            reply = (AbstractCsMessage) connection.sendReceiveByTempraryPath(req);

            if (reply.isProcessResultNormal()) {
                // 処理結果が正常の場合

                try {
                    // 排他の獲得
                    frame.getLock().acquire();
                    // 画面反映処理
                    frame.replyMsgDistribution(reply);
                } catch (InterruptedException e) {
                } finally {
                    // 排他の開放
                    frame.getLock().release();
                }

            } else if (reply.isProcessResultError()) {
                // 処理結果が異常の場合

                this.errReply = reply;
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

                // 同一タイマ処理で表示したステータスバーの内容であればクリアする
                if (eventSbtCd == GeneralEquipRemoteCtrlCL.EVENTSBTCD_REGINTMEAS_TIMERTASK) {
                    if ("".equals(frame.getTmpMessageId())
                            && frame.getTextFieldMessageKbn()
                            != GeneralEquipRemoteCtrlCL.EVENTSBTCD_ALARMHISTORY_TIMERTASK) {
                        // ステータスバー(メッセージ表示欄)を初期化
                        frame.dispMessageTxtFld(null, GeneralEquipRemoteCtrlCL.EVENTSBTCD_INITVALUE);
                    }
                } else if (eventSbtCd == GeneralEquipRemoteCtrlCL.EVENTSBTCD_ALARMHISTORY_TIMERTASK) {
                    if ("".equals(frame.getTmpMessageId())
                            && frame.getTextFieldMessageKbn()
                            != GeneralEquipRemoteCtrlCL.EVENTSBTCD_REGINTMEAS_TIMERTASK) {
                        // ステータスバー(メッセージ表示欄)を初期化
                        frame.dispMessageTxtFld(null, GeneralEquipRemoteCtrlCL.EVENTSBTCD_INITVALUE);
                    }
                }
                // ステータスバー用メッセージＩＤ(一時エリア)が空でなければ設定する
                if (!"".equals(frame.getTmpMessageId())) {
                    frame.dispMessageTxtFld(frame.getTmpMessageId(), eventSbtCd);
                }

                if (csException != null) {
                    // 例外が発生している場合

                    if (csException instanceof ConnectException) {
                        // 通信異常
                        // ログ出力
                        writeErrorLog(CONNECTION_ERROR_LOG);
                        // ダイアログ表示
                        dispDialog(CONNECTION_ERROR_DIALOG);
                    } else if (csException instanceof ClientTimeoutException) {
                        // 接続タイムアウト
                        // ログ出力
                        writeErrorLog(TIMEOUT_ERROR_LOG);
                        // ダイアログ表示
                        dispDialog(TIMEOUT_ERROR_DIALOG);
                    }
                } else if (errReply != null) {
                    // サーバ側エラーが発生している場合

                    String dialogMessageId = errReply.getDialogMessageId();
                    if (dialogMessageId != null) {
                        if (dialogMessageId.equals(
                                        GeneralEquipRemoteCtrlDialogMsgSetter.BILLEQUIPRELINFO_NODATA_ERROR2)) {
                            // ビル・関連情報の該当データが無い場合(CD03016)

                            // メッセージテキストフィールド表示欄への反映
                            frame.dispMessageTxtFld(dialogMessageId, eventSbtCd);
                            // メッセージダイアログの表示
                            dispDialog();

                        } else {
                            // メッセージダイアログの表示
                            dispDialog();
                        }
                    }
                } else {
                    // 上記以外の場合

                    if (eventSbtCd == GeneralEquipRemoteCtrlCL.EVENTSBTCD_REGINTMEAS_TIMERTASK) {
                        // 定間隔計測取得の場合

                        // 一般設備制御結果を表示
                        // CWK2-0151 SP 修正開始
//                      String ctrlRslt = ((IReplyScrInitInfoGetParamBO) reply).getCtrlRslt();
//                      String ctrlErrorNaiyo = ((IReplyScrInitInfoGetParamBO) reply).getCtrlErrorNaiyo();
//                      if (ctrlRslt != null) {
//                          if (ctrlRslt.equals(ErrorCdConstants.SERIAL_CONTROL_IMPOSSIBLE)) {
//                              // エラーＣＤが"シリアル制御不可"
//
//                              // 一般設備制御結果メッセージダイアログの表示
//                              dispCtrlRsltMessage(GeneralEquipRemoteCtrlDialogMsgSetter.REQEQUIP_UNCTRL_ERROR,
//                                      ctrlErrorNaiyo);
//
//                          } else if (ctrlRslt.equals(ErrorCdConstants.MURE_RES_NONE)) {
//                              // エラーＣＤが"ＭＵＲＥ無応答"
//
//                              // 一般設備制御結果メッセージダイアログの表示
//                              dispCtrlRsltMessage(GeneralEquipRemoteCtrlDialogMsgSetter.SOTI_ABNORMAl_ERROR,
//                                      ctrlErrorNaiyo);
//
//                          } else {
//                              // エラーＣＤが上記以外
//
//                              // ステータスバーへのメッセージ表示
//                              frame.dispMessageTxtFld(
//                                              GeneralEquipRemoteCtrlDialogMsgSetter.REQEQUIP_ERROR,
//                                              ctrlErrorNaiyo, eventSbtCd);
//                          }
//                      }

                        GeneralEquipRemoteCtrlRsltGroup[] rsltGroup =
                            ((IReplyScrInitInfoGetParamBO) reply).getGeneralEquipRemoteCtrlRsltGroup();

                        if (rsltGroup != null) {
                            for (int i = 0; i < rsltGroup.length; i++) {

                                String ctrlRslt = rsltGroup[i].getCtrlRslt();
                                String ctrlErrorNaiyo = rsltGroup[i].getCtrlErrorNaiyo();
                                //CWK2-0087MA 追加開始
                                Timestamp ctrlTime = rsltGroup[i].getTime();
                                //CWK2-0087MA 追加開始

                                if (ctrlRslt != null) {
                                    if (ctrlRslt.equals(ErrorCdConstants.SERIAL_CONTROL_IMPOSSIBLE)) {
                                        // エラーＣＤが"シリアル制御不可"

                                        //CWK2-0087MA 修正開始
                                        // 一般設備制御結果メッセージダイアログの表示
//                                        dispCtrlRsltMessage(
//                                        GeneralEquipRemoteCtrlDialogMsgSetter.REQEQUIP_UNCTRL_ERROR, ctrlErrorNaiyo);
                                        dispCtrlRsltMessage(GeneralEquipRemoteCtrlDialogMsgSetter.REQEQUIP_UNCTRL_ERROR,
                                                ctrlErrorNaiyo, ctrlTime);
                                        //CWK2-0087MA 修正終了

                                    } else if (ctrlRslt.equals(ErrorCdConstants.MURE_RES_NONE)) {
                                        // エラーＣＤが"ＭＵＲＥ無応答"

                                        //CWK2-0087MA 修正開始
                                        // 一般設備制御結果メッセージダイアログの表示
//                                        dispCtrlRsltMessage(GeneralEquipRemoteCtrlDialogMsgSetter.SOTI_ABNORMAl_ERROR,
//                                                ctrlErrorNaiyo);
                                        //CWK2-0087MA 修正終了
                                        dispCtrlRsltMessage(GeneralEquipRemoteCtrlDialogMsgSetter.SOTI_ABNORMAl_ERROR,
                                                ctrlErrorNaiyo, ctrlTime);
                                    } else {
                                        // エラーＣＤが上記以外

                                        // ステータスバーへのメッセージ表示
                                        frame.dispMessageTxtFld(
                                                        GeneralEquipRemoteCtrlDialogMsgSetter.REQEQUIP_ERROR,
                                                        ctrlErrorNaiyo, eventSbtCd);
                                    }
                                }
                            }
                        }
                        // CWK2-0151 SP 修正終了
                    }
                }
            }
        });
    }


    /**
     * <p>[概 要] ＣＳ間異常のログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージＩＤ
     */
    private void writeErrorLog(String messageId) {

        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(GeneralEquipRemoteCtrlCL.FUNCTION_NAME);
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(new String[] {"端末～業務サーバ"});
        logHelper.writeLog();
    }


    /**
     * <p>[概 要] ＣＳ間異常のダイアログを表示します。</p>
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
            dialog = new GeneralEquipRemoteCtrlDialog(frame, null,
                            DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_ERROR, messageId, message,
                            eventSbtCd);
            // ダイアログを表示
            dialog.showDialog();

            // 表示ダイアログ数を加算
            frame.increaseDispDialog();
        }
    }


    /**
     * <p>[概 要] サーバ側異常のダイアログを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void dispDialog() {

        String message = errReply.getDialogMessage();
        String messageId = errReply.getDialogMessageId();
        if (!frame.checkDispDialogMsg(message)) {

            // ダイアログを生成
            dialog = new GeneralEquipRemoteCtrlDialog(frame,
                            reply.getOccurenceTimeStamp(),
                            DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_ERROR, messageId, message,
                            eventSbtCd);
            // ダイアログを表示
            dialog.showDialog();

            // 表示ダイアログ数を加算
            frame.increaseDispDialog();
        }
    }


    /**
     * <p>[概 要] 一般設備制御結果メッセージを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージID
     * @param message 表示メッセージ
     * @param time 時計情報
     */
    //CWK2-0087MA 修正開始
//    private void dispCtrlRsltMessage(String messageId, String message) {
    private void dispCtrlRsltMessage(String messageId, String message, Timestamp time) {
    //CWK2-0087MA 修正終了

        //CWK2-0087MA 修正開始
//        if (!frame.checkDispDialogMsg(message)) {
        if (!frame.checkDispDialogMsgTime(message, time)) {
        //CWK2-0087MA 修正終了

            // ダイアログを生成
            dialog = new GeneralEquipRemoteCtrlDialog(frame,
                            null,
                            DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_ERROR,
                            messageId, message, eventSbtCd);
            // ダイアログを表示
            dialog.showDialog();

            // 表示ダイアログ数を加算
            frame.increaseDispDialog();
        }
    }

}

/*
 * $Log: GeneralEquipRemoteCtrlTimerTask.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */