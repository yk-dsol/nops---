package jp.co.ntt_f.ops.client.operation.remotectrl.remotectrlsetup.generalequipremotectrl;

//CWK2-0087MA 追加開始
import java.sql.Timestamp;
//CWK2-0087MA 追加終了
import javax.swing.SwingUtilities;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.AbstractEventThread;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.exception.AbstractClientException;
import jp.co.ntt_f.ops.client.base.exception.ClientTimeoutException;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.AbstractGeneralEquipRemoteCtrlReqMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.GeneralEquipRemoteCtrlDialogMsgSetter;
// CWK2-0151 SP 追加開始
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.GeneralEquipRemoteCtrlRsltGroup;
// CWK2-0151 SP 追加終了
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.IReplyGeneralEquipRemoteCtrlParamBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.IReplyRemoteCtrlEndParamBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.IReplyScrInitInfoGetParamBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 一般設備遠隔制御の非同期スレッドクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/16 CWK2-0101PT 対応。
              2006/05/26 CWK2-0151 SP 対応。
              2006/08/19 CWK2-0087 MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 * @author 2006/05/26 梅崎 聡 CWK2-0151 SP 故障対応
 * @author 2006/08/19 瀧宮 善正 CWK2-0087 MA 故障対応
 */
final class GeneralEquipRemoteCtrlEventThread extends AbstractEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GeneralEquipRemoteCtrlEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(GeneralEquipRemoteCtrlEventThread.class);

    /**
     * 接続の取得に失敗した場合に出力するダイアログのメッセージＩＤです。
     */
    private static final String CONNECTION_ERROR_DIALOG = "CZ00103";

    /**
     * 接続時タイムアウトの場合に出力するダイアログのメッセージＩＤです。
     */
    private static final String TIMEOUT_ERROR_DIALOG = "CZ00104";

    /**
     * 処理中の場合に出力するダイアログのメッセージＩＤです。
     */
    private static final String ON_PROCESS_DIALOG = "CZ00107";

    /**
     * 処理中の場合に出力するテキストフィールドのメッセージＩＤです。
     */
    private static final String ON_REQUEST_TXTFIELD = "CD03007";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String CONNECTION_ERROR_LOG = "LZ00102";

    /**
     * 接続時タイムアウトの場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String TIMEOUT_ERROR_LOG = "LZ00103";

    /**
     * メッセージ表示ダイアログです。
     */
    private GeneralEquipRemoteCtrlDialog dialog = null;

    /**
     * 処理中ダイアログです。
     */
    private BaseDialog onProcessDialog = null;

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
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFrame 一般設備遠隔制御画面
     * @param newReq 一般設備遠隔制御受取パラメータ
     * @param newEventSbtCd イベント種別ＣＤ
     */
    GeneralEquipRemoteCtrlEventThread(GeneralEquipRemoteCtrlCL newFrame,
                    AbstractGeneralEquipRemoteCtrlReqMsgBO newReq, int newEventSbtCd) {

        super(newFrame);
        this.frame = newFrame;
        this.req = newReq;
        this.eventSbtCd = newEventSbtCd;

        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("***** " + GeneralEquipRemoteCtrlCL.FUNCTION_NAME + "(要求電文) ***** [" + req.toString() + "]");
        }
    }


    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 処理中ダイアログを生成して表示します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void initialize() {

        // AWTイベントディスパッチスレッドで非同期的に実行
        SwingUtilities.invokeLater(new Runnable() {

            public void run() {

                if (eventSbtCd == GeneralEquipRemoteCtrlCL.EVENTSBTCD_SCRINITDISP) {
                    // 画面初期表示処理の場合

                    // 処理中ダイアログを生成
                    onProcessDialog = BaseDialog.createDialog(
                                    frame,
                                    GeneralEquipRemoteCtrlCL.FUNCTION_NAME,
                                    null,
                                    DialogConstants.BUTTON_KIND_NOTHING,
                                    DialogConstants.MESSAGE_KIND_PROCESS,
                                    ON_PROCESS_DIALOG);

                    // 処理中ダイアログを表示
                    onProcessDialog.showDialog();

                } else if (eventSbtCd == GeneralEquipRemoteCtrlCL.EVENTSBTCD_ACTBUTTONPUSH) {
                    // 実行ボタン押下処理の場合

                    // 画面の非活性化
                    frame.setEnabled(false);
                    // 処理中メッセージの表示
                    frame.dispMessageTxtFld(ON_REQUEST_TXTFIELD, eventSbtCd);

                } else if (eventSbtCd == GeneralEquipRemoteCtrlCL.EVENTSBTCD_SCRDISPEND) {
                    // 画面終了処理の場合

                    // 画面の非活性化
                    frame.setEnabled(false);
                }
            }
        });
    }


    /**
     * <p>[概 要] イベント処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void action() {

        try {
            // 非常中パス接続
            final CommunicationClient connection = CommunicationClient.getInstance();
            // 応答電文の取得
            reply = (AbstractCsMessage) connection.sendReceiveByTempraryPath(req);

            // ログ出力
            if (MHH.isDebug()) {
                MHH.debug("***** " + GeneralEquipRemoteCtrlCL.FUNCTION_NAME + "(応答電文) ***** ["
                                + reply.toString() + "]");
            }

            if (reply.isProcessResultNormal()) {
                // 処理結果正常の場合

                if (eventSbtCd != GeneralEquipRemoteCtrlCL.EVENTSBTCD_SCRDISPEND) {
                    // 画面表示終了処理以外の場合
                    try {
                        // 排他の獲得
                        frame.getLock().acquire();
                        // 応答電文を画面に反映
                        frame.replyMsgDistribution(reply);
                    } catch (InterruptedException e) {
                    } finally {
                        // 排他の開放
                        frame.getLock().release();
                    }
                }
            } else if (reply.isProcessResultError()) {
                // 処理結果異常の場合

                errReply = reply;
            }
        } catch (ConnectException e) {
            // 通信異常
            csException = e;
        } catch (ClientTimeoutException e) {
            // 接続タイムアウト
            csException = e;
        }
    }


    /**
     * <p>[概 要] 終了前処理を実行します。</p>
     * <p>[詳 細] 処理中ダイアログを消去します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void preTerminate() {

        // AWTイベントディスパッチスレッドで非同期的に実行
        SwingUtilities.invokeLater(new Runnable() {

            public void run() {

                if (eventSbtCd == GeneralEquipRemoteCtrlCL.EVENTSBTCD_SCRINITDISP) {
                    // 画面初期表示処理の場合
                    // 処理中ダイアログを終了
                    onProcessDialog.closeDialog();

                } else if (eventSbtCd == GeneralEquipRemoteCtrlCL.EVENTSBTCD_ACTBUTTONPUSH) {
                    // 実行ボタン押下処理の場合

                    // 画面の活性化
                    frame.setEnabled(true);
                    // 処理中メッセージを消去
                    frame.dispMessageTxtFld(null, GeneralEquipRemoteCtrlCL.EVENTSBTCD_SCRINITDISP);
                } else if (eventSbtCd == GeneralEquipRemoteCtrlCL.EVENTSBTCD_SCRDISPEND) {
                    // 画面終了処理の場合

                    // 画面の活性化
                    frame.setEnabled(true);
                }
            }
        });
    }


    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void terminate() {

        // AWTイベントディスパッチスレッドで非同期的に実行
        SwingUtilities.invokeLater(new Runnable() {

            public void run() {

                // ステータスバー用メッセージＩＤ(一時エリア)が空でなければ設定する
                if (!"".equals(frame.getTmpMessageId())) {
                    frame.dispMessageTxtFld(frame.getTmpMessageId(), eventSbtCd);
                } else {
                    frame.dispMessageTxtFld(null, GeneralEquipRemoteCtrlCL.EVENTSBTCD_INITVALUE);
                }
                // ステータスバー用メッセージＩＤ(一時エリア)が空でなければ設定する
                if (!"".equals(frame.getTmpMessageId())) {
                    frame.dispMessageTxtFld(frame.getTmpMessageId(), eventSbtCd);
                }

                if (eventSbtCd == GeneralEquipRemoteCtrlCL.EVENTSBTCD_SCRINITDISP) {
                    /* 1. 画面初期表示処理の場合 */

                    if (csException != null) {
                        // (1) 例外が発生している場合 ⇒ 例外発生時処理
                        exceptionOccuredDispose();

                    } else if (errReply != null) {
                        // (2) サーバ側エラーが発生している場合 ⇒ メッセージダイアログの表示
                        dispDialog();

                    } else {
                        // (3) 上記以外(正常)の場合

                        // メッセージ表示欄への表示
                        String dialogMessageId = reply.getDialogMessageId();
                        if (dialogMessageId != null) {
                            if (dialogMessageId.equals(GeneralEquipRemoteCtrlDialogMsgSetter.SOTI_NODATA_ERROR)) {
                                // 計測対象の装置が存在しない(CD03006)

                                // メッセージテキストフィールド表示欄への反映
                                frame.dispMessageTxtFld(dialogMessageId, eventSbtCd);
                            }
                        }
                        // 定間隔計測取得タイマーの開始
                        frame.regIntMeasGetTimerStart();
                    }
                } else if (eventSbtCd == GeneralEquipRemoteCtrlCL.EVENTSBTCD_ACTBUTTONPUSH) {
                    /* 2. 実行ボタン押下処理の場合 */

                    // 強制実行確認フラグ
                    int compulActFlg = IReplyGeneralEquipRemoteCtrlParamBO.COMPULACTFLAG_NORMAL;

                    if (csException != null) {
                        // (1) 例外が発生している場合 ⇒ 例外発生時処理
                        exceptionOccuredDispose();

                    } else if (errReply != null) {
                        // (2) サーバ側エラーが発生している場合 ⇒ メッセージダイアログの表示

                        // 強制実行確認フラグ取得
                        compulActFlg = ((IReplyGeneralEquipRemoteCtrlParamBO) errReply).getCompulActFlg();
                        if (compulActFlg == IReplyGeneralEquipRemoteCtrlParamBO.COMPULACTFLAG_COMPUL) {
                            // 強制実行選択ダイアログ表示
                            dispSelectDialog();
                        } else {
                            String dialogMessageId = errReply.getDialogMessageId();
                            if (dialogMessageId != null) {
                                if (dialogMessageId.equals(
                                                GeneralEquipRemoteCtrlDialogMsgSetter.BILLEQUIPRELINFO_NODATA_ERROR2)) {
                                    // ビル・関連情報の該当データが無い場合(CD03016)

                                    // メッセージ表示欄の表示
                                    frame.dispMessageTxtFld(dialogMessageId, eventSbtCd);
                                    // メッセージダイアログの表示
                                    dispDialog();
                                } else {
                                    // 上記以外の場合

                                    // メッセージダイアログの表示
                                    dispDialog();
                                }
                            }
                        }
                    } else {
                        // (3) 上記以外(正常)の場合 ⇒ 一般設備制御結果を表示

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
//                              // メッセージテキストフィールド表示欄への反映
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
//                                      dispCtrlRsltMessage(
//                                      GeneralEquipRemoteCtrlDialogMsgSetter.REQEQUIP_UNCTRL_ERROR, ctrlErrorNaiyo);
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

                                        // メッセージテキストフィールド表示欄への反映
                                        frame.dispMessageTxtFld(
                                                        GeneralEquipRemoteCtrlDialogMsgSetter.REQEQUIP_ERROR,
                                                        ctrlErrorNaiyo, eventSbtCd);
                                    }
                                }
                            }
                        }
                        // CWK2-0151 SP 修正終了
                    }

                    // 実行ボタン押下前のタイマー状態を取得
                    int regIntMeasGetTimerFlgBeforeActBtnPush = frame.getRegIntMeasGetTimerFlgBeforeActBtnPush();
                    int alarmHistoryGetTimerFlgBeforeActBtnPush = frame.getAlarmHistoryGetTimerFlgBeforeActBtnPush();
                    // ログ出力
                    if (MHH.isDebug()) {
                        MHH.debug("実行ボタン押下前の定間隔計測取得タイマー状態 [" + regIntMeasGetTimerFlgBeforeActBtnPush + "]");
                        MHH.debug("実行ボタン押下前の警報履歴取得タイマー状態 [" + alarmHistoryGetTimerFlgBeforeActBtnPush + "]");
                    }

                    if (csException != null || (errReply != null
                                    && compulActFlg != IReplyGeneralEquipRemoteCtrlParamBO.COMPULACTFLAG_COMPUL)) {
                        // Ｃ/Ｓ間異常 又は (サーバ側異常 且つ 強制実行以外) の場合
                        // ログ出力
                        if (MHH.isDebug()) {
                            MHH.debug("実行ボタン押下処理結果 ==> 異常");
                        }

                        if (regIntMeasGetTimerFlgBeforeActBtnPush
                                        == GeneralEquipRemoteCtrlTimerTask.GENERALEQUIPREMOTECTRL_TIMERFLG_START) {
                            // 実行ボタン押下前に起動している場合、定間隔計測取得タイマーの起動
                            frame.regIntMeasGetTimerStart();
                        }
                        if (alarmHistoryGetTimerFlgBeforeActBtnPush
                                        == GeneralEquipRemoteCtrlTimerTask.GENERALEQUIPREMOTECTRL_TIMERFLG_START) {
                            // 実行ボタン押下前に起動している場合、警報履歴取得タイマーを起動
                            frame.alarmHistoryGetTimerStart();
                        }
                    } else if ((errReply != null
                                    && compulActFlg == IReplyGeneralEquipRemoteCtrlParamBO.COMPULACTFLAG_COMPUL)) {
                        // (サーバ側異常 且つ 強制実行) の場合
                        // ログ出力
                        if (MHH.isDebug()) {
                            MHH.debug("実行ボタン押下処理結果 ==> 強制実行");
                        }
                    } else {
                        // 上記以外(正常)の場合
                        // ログ出力
                        if (MHH.isDebug()) {
                            MHH.debug("実行ボタン押下処理結果 ==> 正常");
                        }

                        if ((frame.getOneStopBtn().getText()).equals("一時停止")) {
                            // 一時停止ボタンの表示が『一時停止』(タイマー起動可能状態)である場合
                            // 警報履歴取得タイマーを起動
                            frame.alarmHistoryGetTimerStart();
                        }
                        if (regIntMeasGetTimerFlgBeforeActBtnPush
                                        == GeneralEquipRemoteCtrlTimerTask.GENERALEQUIPREMOTECTRL_TIMERFLG_START) {
                            // 実行ボタン押下前に起動しる場合、定間隔計測取得タイマーを起動
                            frame.regIntMeasGetTimerStart();
                        }
                    }
                } else if (eventSbtCd == GeneralEquipRemoteCtrlCL.EVENTSBTCD_SCRDISPEND) {
                    /* 3. 画面表示終了処理の場合 */

                    if (csException != null) {
                        // (1) 例外が発生している場合 ⇒ 例外発生時処理
                        exceptionOccuredDispose();

                    } else if (errReply != null) {
                        // (2) サーバ側エラーが発生している場合

                        // 閉じる確認フラグ取得
                        int closeFlg = ((IReplyRemoteCtrlEndParamBO) errReply).getCloseFlg();
                        if (closeFlg == IReplyRemoteCtrlEndParamBO.CLOSEFLG_ON) {
                            // 閉じる確認の場合

                            // 応答電文を画面に反映
                            frame.replyMsgDistribution(reply);
                            // 閉じる選択ダイアログ表示
                            dispSelectDialog();
                        } else {
                            // メッセージダイアログの表示
                            dispDialog();
                        }
                    } else {
                        // (3) 上記以外(正常)の場合

                        // タイマーを破棄
                        frame.timerDispose();
                        // 親画面の活性制御
                        frame.setCtrlParentCL();
                        // 画面を破棄
                        frame.dispose();
                    }
                }
            }
        });
    }


    /**
     * <p>[概 要] 例外発生時の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void exceptionOccuredDispose() {

        if (csException instanceof ConnectException) {
            // 通信異常

            // ログ出力
            writeErrorLog(CONNECTION_ERROR_LOG);
            // メッセージダイアログの表示
            dispDialog(CONNECTION_ERROR_DIALOG);

        } else if (csException instanceof ClientTimeoutException) {
            // 接続タイムアウト

            // ログ出力
            writeErrorLog(TIMEOUT_ERROR_LOG);
            // メッセージダイアログの表示
            dispDialog(TIMEOUT_ERROR_DIALOG);
        }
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
     * <p>[概 要] ＣＳ間異常のダイアログを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージＩＤ
     */
    private void dispDialog(String messageId) {

        // メッセージを作成
        String message = MessageHandlerUtil.getMessage(messageId, new String[] {"端末",
                        "業務サーバ"});
        if (!frame.checkDispDialogMsg(message)) {
            // ダイアログを生成
            dialog = new GeneralEquipRemoteCtrlDialog(frame, null, DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_ERROR, messageId, message, eventSbtCd);
            // ダイアログを表示
            dialog.showDialog();

            // 表示ダイアログ数を加算
            frame.increaseDispDialog();
        }
    }


    /**
     * <p>[概 要] サーバ側異常のダイアログを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void dispDialog() {

        // メッセージ種別の判定
        int messgeKind;
        String message = errReply.getDialogMessage();
        String messageId = errReply.getDialogMessageId();
        if (messageId == null) {
            return;
        }
        if (messageId.equals(GeneralEquipRemoteCtrlDialogMsgSetter.LOCAL_TEST_ERROR)
                        || messageId.equals(GeneralEquipRemoteCtrlDialogMsgSetter.SOTI_ABNORMAl_ERROR)) {
            // 手元試験中(CD03009) or 選択設備異常による制御が実行不可(CD03012)

            // メッセージ種別に警告を設定
            messgeKind = DialogConstants.MESSAGE_KIND_WARNING;
        } else {

            // メッセージ種別に異常を設定
            messgeKind = DialogConstants.MESSAGE_KIND_ERROR;
        }
        if (!frame.checkDispDialogMsg(message)) {
            // ダイアログを生成
            dialog = new GeneralEquipRemoteCtrlDialog(frame, errReply.getOccurenceTimeStamp(),
                            DialogConstants.BUTTON_KIND_OK, messgeKind, messageId, message, eventSbtCd);
            // ダイアログを表示
            dialog.showDialog();

            // 表示ダイアログ数を加算
            frame.increaseDispDialog();
        }
    }


    /**
     * <p>[概 要] 選択ダイアログを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void dispSelectDialog() {

        String message = errReply.getDialogMessage();
        String messageId = errReply.getDialogMessageId();
        if (!frame.checkDispDialogMsg(message)) {
            // ダイアログを生成
            dialog = new GeneralEquipRemoteCtrlDialog(frame, null, DialogConstants.BUTTON_KIND_YESNO,
                            DialogConstants.MESSAGE_KIND_QUESTION, messageId, message, eventSbtCd);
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
//  private void dispCtrlRsltMessage(String messageId, String message) {
  private void dispCtrlRsltMessage(String messageId, String message, Timestamp time) {
  //CWK2-0087MA 修正終了

      //CWK2-0087MA 修正開始
//    if (!frame.checkDispDialogMsg(message)) {
      if (!frame.checkDispDialogMsgTime(message, time)) {
      //CWK2-0087MA 修正終了

            // ダイアログを生成
            dialog = new GeneralEquipRemoteCtrlDialog(frame, null, DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_ERROR, messageId, message, eventSbtCd);
            // ダイアログを表示
            dialog.showDialog();

            // 表示ダイアログ数を加算
            frame.increaseDispDialog();
        }
    }
}

/*
 * $Log: GeneralEquipRemoteCtrlEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */