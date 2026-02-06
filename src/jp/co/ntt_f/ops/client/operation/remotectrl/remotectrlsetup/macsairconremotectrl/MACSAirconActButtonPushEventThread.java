package jp.co.ntt_f.ops.client.operation.remotectrl.remotectrlsetup.macsairconremotectrl;

//CWK2-0042MA 追加開始
import java.sql.Timestamp;
//CWK2-0042MA 追加終了
import javax.swing.SwingUtilities;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.AbstractEventThread;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.exception.AbstractClientException;
import jp.co.ntt_f.ops.client.base.exception.ClientTimeoutException;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.AbstractMACSAirconRemoteCtrlRequestMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.MACSAirconActButtonPushReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.MACSAirconCtrlRsltGroup;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 「ＭＡＣＳ空調遠隔制御画面」実行ボタン押下処理イベントスレッドクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/07 CWK2-0064 SI4 対応。
 *            2006/05/09 CWK2-0168 SI4 対応。
 *            2006/05/19 CWK2-0083 SP 対応。
 *            2006/08/04 CWK2-0008 MA 対応。
 *            2006/08/19 CWK2-0042 MA 対応。
 *            2006/09/04 CWK2-0174 PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 * @author 2006/04/07 梅崎 聡 CWK2-0064 SI4 バグ修正
 * @author 2006/05/09 梅崎 聡 CWK2-0168 SI4 故障対応
 * @author 2006/05/19 梅崎 聡 CWK2-0083 SP 故障対応
 * @author 2006/08/04 梅崎 聡 CWK2-0008 MA 故障対応
 * @author 2006/08/19 瀧宮 善正 CWK2-0042 MA 故障対応
 * @author 2006/09/04 瀧宮 善正 CWK2-0174 PT2 故障対応
 */
final class MACSAirconActButtonPushEventThread extends AbstractEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MACSAirconActButtonPushEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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
     * 実行ボタン押下処理を表す固定値です。
     */
    private static final int ACT_BUTTON = 3;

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
    private MACSAirconActButtonPushReplyMsgBO replyBO = null;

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
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(MACSAirconActButtonPushEventThread.class);


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFrame 「ＭＡＣＳ空調遠隔制御」画面
     * @param newRequstBO 要求電文
     */
    MACSAirconActButtonPushEventThread(MACSAirconRemoteCtrlCL newFrame,
                    AbstractMACSAirconRemoteCtrlRequestMsgBO newRequstBO) {

        super(newFrame);
        // 「ＭＡＣＳ空調遠隔制御」画面
        this.frame = newFrame;
        // 要求電文
        this.requestBO = newRequstBO;
    }


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 処理中ダイアログを生成して表示します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void initialize() {

        // AWTイベントディスパッチスレッドで非同期的に実行
        SwingUtilities.invokeLater(new Runnable() {

            public void run() {

                // ステータスバーへ処理中メッセージを表示
                frame.dispMessageTxtFld(MACSAirconRemoteCtrlDialog.ON_PROCESS_INFOMATION, INIT_INT);
                // ボタンの非活性制御
                frame.setEnabledButtonSort(false);
                frame.setEnabledButtonFileOutput(false);
                frame.setEnabledButtonExecution(false);
                frame.setEnabledButtonClose(false);
                // 画面の非活性化
                frame.setEnabled(false);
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
            // 実行ボタン押下処理前の遠隔制御設定情報(画面情報)をクライアントで保持
            frame.setRemoteCtrlSetupInfoGetStation();

            // 非常中パス接続
            final CommunicationClient connection = CommunicationClient.getInstance();
            // 実行ボタン押下応答電文の取得
            replyBO = (MACSAirconActButtonPushReplyMsgBO) connection.sendReceiveByTempraryPath(requestBO);
            if (replyBO.isProcessResultNormal()) {
                // 処理結果が正常の場合
                // AWTイベントディスパッチスレッドで非同期的に実行
                SwingUtilities.invokeLater(new Runnable() {

                    public void run() {

                        // CWK2-0168 SI4 追加開始
                        // 前回取得日時を保持
                        frame.setBeforeGetTime(replyBO.getBeforeGetTime());
                        // CWK2-0168 SI4 追加終了

                        // ビル・設備関連情報を表示
                        frame.dispBilEquipRelInfo(replyBO);

                        // 「遠隔制御設定」テーブル情報を表示
                        frame.dispRemoteCtrlSetupTableInfo(replyBO, replyBO);

                        // 実行ボタン押下直後のテーブル情報をクライアントに保持
                        clientTableInfo();

                        // 遠隔制御対象装置情報を表示
                        frame.dispRemoteCtrlTargetEquipInfo();

                        // 代表点温度情報を表示
                        frame.dispTemptInfo();

                        // 遠隔制御開始応答パラメータを設定
                        frame.setRemoteCtrlStarReplyParam(replyBO);
                    }
                });
            } else if (replyBO.isProcessResultError()) {
                // 処理結果が異常の場合
                this.errReply = replyBO;
            }

            // CWK2-0083 SP 追加開始
            if (replyBO.getCtrlReqStatGroup() != null) {
                if (replyBO.getCtrlReqStatGroup().length > 0) {
                    // 制御要求状態が存在する場合
                    ctrlReqStat = true;
                }
            }
            // CWK2-0083 SP 追加終了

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

                // ステータスバーの処理中メッセージを削除
                frame.dispMessageTxtFld(null, INIT_INT);
                // ボタンの活性制御
                if (errReply != null || csException != null) {
                    // 処理結果が正常以外の場合
                    frame.setEnabledButtonSort(true);
                    frame.setEnabledButtonFileOutput(true);
                }
                // CWK2-0083 SP 修正開始
//              frame.setEnabledButtonExecution(true);
                if (!ctrlReqStat) {
                    frame.setEnabledButtonExecution(true);
                    //CWK2-0174PT2 追加開始
                    frame.setExecutionBtnPushFlg(false);
                    //CWK2-0174PT2 追加終了
                }
                // CWK2-0083 SP 修正終了
                frame.setEnabledButtonClose(true);
                // 画面の活性化
                frame.setEnabled(true);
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
                        for (int i = 0; i < ctrlRsltGroupNum && i < ctrlRsltGroup.length; i++) {
                            String macdSeigyokekka = ctrlRsltGroup[i].getMacsSeigyok();
                            String macdSeigyoErrorNaiyo = ctrlRsltGroup[i].getMacsSeigyoErrorNaiyo();
                            //CWK2-0042MA 追加開始
                            Timestamp macdSeigyoTime = ctrlRsltGroup[i].getTime();
                            //CWK2-0042MA 追加終了
                            if (macdSeigyokekka != null) {
                                if (macdSeigyokekka.equals(ErrorCdConstants.SERIAL_CONTROL_IMPOSSIBLE)) {
                                    // エラーＣＤ（再実行）が設定されていない場合
                                    //CWK2-0042MA 修正開始
//                                    dispDialog(MACSAirconRemoteCtrlDialog.CTRTSETUP_IMPPOSIBLE_ERROR,
//                                            macdSeigyoErrorNaiyo);
                                    dispDialog(MACSAirconRemoteCtrlDialog.CTRTSETUP_IMPPOSIBLE_ERROR,
                                            macdSeigyoErrorNaiyo, macdSeigyoTime);
                                    //CWK2-0042MA 修正終了
                                }
                                if (macdSeigyokekka.equals(ProcessResultConstants.ERROR)) {
                                    // 運転状態変更 制御項目なしエラー
                                    //CWK2-0042MA 修正開始
//                                    dispDialog(MACSAirconRemoteCtrlDialog.SELECT_CTRL_WARNING,
//                                            macdSeigyoErrorNaiyo);
                                    dispDialog(MACSAirconRemoteCtrlDialog.SELECT_CTRL_WARNING,
                                            macdSeigyoErrorNaiyo, macdSeigyoTime);
                                    //CWK2-0042MA 修正終了
                                }
                            }
                        }
                    }

                    String messageId = replyBO.getDialogMessageId();
                    String message = replyBO.getDialogMessage();
                    if (messageId != null) {
                        if (messageId.equals(MACSAirconRemoteCtrlDialog.TEMPT_GET_INFOMATION)) {
                            // 代表点温度取得不可(CD04008)
                            // ステータスバーへのメッセージ表示
                            frame.dispMessageTxtFld(messageId, ACT_BUTTON);
                        } else if (messageId.equals(MACSAirconRemoteCtrlDialog.TEMPT_NODATA_INFOMATION)) {
                            // 温度情報取得不可(CD00019)
                            // ステータスバーへのメッセージ表示
                            frame.dispMessageTxtFld(messageId, message, ACT_BUTTON);
                        } else if (messageId.equals(MACSAirconRemoteCtrlDialog.CTRL_WARNING)) {
                            // 制御不可(CD04012)
                            // ダイアログ表示
                            //CWK2-0042MA 修正開始
//                            dispDialog(messageId, message);
                            dispDialog(messageId, message, null);
                            //CWK2-0042MA 修正終了
                        } else if (messageId.equals(MACSAirconRemoteCtrlDialog.REQUEST_EQUIPCTRL_WARNING)) {
                            // 制御不可(CD04018)
                            // CWK2-0064 SI4 修正開始
//                          // ダイアログ表示
//                          dispDialog(messageId, message);
                            // ステータスバーへのメッセージ表示
                            frame.dispMessageTxtFld(messageId, message, ACT_BUTTON);
                            // CWK2-0064 SI4 修正終了
                        }
                    }
                    String untnJyokyo = replyBO.getUntnJyokyo();
                    if (untnJyokyo != null) {
                        if (untnJyokyo.equals(MACSAirconRemoteCtrlDialog.UPDATETIME_OVER_INFOMATION)
                                || untnJyokyo.equals(MACSAirconRemoteCtrlDialog.OPESTAT_INVALID_MESSAGE)) {
                            // 更新時間超過(CD04009)
                            // 表示形式の違う運転状態受信(CD04013)
                            // ステータスバーへのメッセージ表示
                            frame.dispMessageTxtFld(untnJyokyo, ACT_BUTTON);

                        } else if (untnJyokyo.equals(MACSAirconRemoteCtrlDialog.CTRL_WARNING)
                                || untnJyokyo.equals(MACSAirconRemoteCtrlDialog.REQUEST_EQUIPCTRL_WARNING)) {
                            // その他エラー(CD04012,CD04018)
                            // ステータスバーへのメッセージ表示
                            frame.dispMessageTxtFld(untnJyokyo, replyBO.getUntnJyokyoMsg(), ACT_BUTTON);

                        }
                    }
                }

                String dialogMessageId = replyBO.getDialogMessageId();
                if (!(MACSAirconRemoteCtrlDialog.COMPULACT_CONFIRM).equals(dialogMessageId)) {
                    // 強制実行確認(CD04002)以外の場合

                    //CWK2-0174PT2 追加開始
                    // 実行ボタンを非活性
                    frame.setEnabledButtonExecution(false);
                    //CWK2-0174PT2 追加終了

                    // タイマーの起動
                    //CWK2-0008MA 修正開始
                    //frame.startOpeStatGetTimer();
                    //frame.startTemptSetupValGetTimer();
                    frame.startOpeStatGetTimer(0);
                    frame.startTemptSetupValGetTimer(0);
                    //CWK2-0008MA 修正終了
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
        //CWK2-0042MA 修正開始
//        dispDialog(messageId, message);
        dispDialog(messageId, message, null);
        //CWK2-0042MA 修正終了
    }

    /**
     * <p>[概 要] ダイアログを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージＩＤ
     * @param message 表示メッセージ
     * @param time 時計情報
     */
    //CWK2-0042MA 修正開始
//    private void dispDialog(String messageId, String message) {
    private void dispDialog(String messageId, String message, Timestamp time) {
    //CWK2-0042MA 修正終了

        //CWK2-0042MA 修正開始
//        if (!frame.checkDispDialogMsg(message)) {
        if (!frame.checkDispDialogMsgTime(message, time)) {
        //CWK2-0042MA 修正終了

            // ダイアログを生成
            messageDialog = new MACSAirconRemoteCtrlDialog(frame, null,
                            DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_ERROR, messageId, message,
                            MACSAirconRemoteCtrlDialog.EVENTSBTCD_ACTBUTTONPUSH);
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

        int messgeKind;
        int messagButtonKind;
        String messageId = errReply.getDialogMessageId();
        // ダイアログメッセージＩＤより、「ボタン種別」、「メッセージ種別」を決定
        if (messageId.equals(MACSAirconRemoteCtrlDialog.CTRL_WARNING)) {
            // 制御実行不可能(CD04012)
            messagButtonKind = DialogConstants.BUTTON_KIND_OK;
            messgeKind = DialogConstants.MESSAGE_KIND_WARNING;
        } else if (messageId.equals(MACSAirconRemoteCtrlDialog.LOCAL_TEST_INFOMATION)) {
            // 手元試験中(CD04011)
            messagButtonKind = DialogConstants.BUTTON_KIND_OK;
            messgeKind = DialogConstants.MESSAGE_KIND_INFORMATION;
        } else if (messageId.equals(MACSAirconRemoteCtrlDialog.COMPULACT_CONFIRM)) {
            // 強制実行確認(CD04002)
            messagButtonKind = DialogConstants.BUTTON_KIND_YESNO;
            messgeKind = DialogConstants.MESSAGE_KIND_QUESTION;
        } else if (messageId.equals(MACSAirconRemoteCtrlDialog.DATA_DELETE_ERROR)) {
            // データ削除(CD04019)
            messagButtonKind = DialogConstants.BUTTON_KIND_OK;
            messgeKind = DialogConstants.MESSAGE_KIND_ERROR;
            // ステータスバーへのメッセージ表示
            frame.dispMessageTxtFld(messageId, ACT_BUTTON);
        } else {
            // 上記以外
            messagButtonKind = DialogConstants.BUTTON_KIND_OK;
            messgeKind = DialogConstants.MESSAGE_KIND_ERROR;
        }

        // MACS空調制御結果エラーを表示
        int ctrlRsltGroupNum = replyBO.getMacsAirconCtrlRsltGroupNum();
        if (ctrlRsltGroupNum > 0) {
            MACSAirconCtrlRsltGroup[] ctrlRsltGroup = replyBO.getMacsAirconCtrlRsltGroup();
            for (int i = 0; i < ctrlRsltGroupNum && i < ctrlRsltGroup.length; i++) {
                String macdSeigyokekka = ctrlRsltGroup[i].getMacsSeigyok();
                String macdSeigyoErrorNaiyo = ctrlRsltGroup[i].getMacsSeigyoErrorNaiyo();
                //CWK2-0042MA 追加開始
                Timestamp macdSeigyoTime = ctrlRsltGroup[i].getTime();
                //CWK2-0042MA 追加終了
                if (macdSeigyokekka != null) {
                    if (macdSeigyokekka.equals(ProcessResultConstants.ERROR)) {
                        // 運転状態変更 制御項目なしエラー
                        //CWK2-0042MA 修正開始
//                        dispDialog(MACSAirconRemoteCtrlDialog.SELECT_CTRL_WARNING,
//                                macdSeigyoErrorNaiyo);
                        dispDialog(MACSAirconRemoteCtrlDialog.SELECT_CTRL_WARNING,
                                macdSeigyoErrorNaiyo, macdSeigyoTime);
                        //CWK2-0042MA 修正終了
                    }
                }
            }
        }

        if (!frame.checkDispDialogMsg(errReply.getDialogMessage())) {
            // ダイアログを生成
            messageDialog = new MACSAirconRemoteCtrlDialog(frame,
                            errReply.getOccurenceTimeStamp(), messagButtonKind,
                            messgeKind, messageId, errReply.getDialogMessage(),
                            MACSAirconRemoteCtrlDialog.EVENTSBTCD_ACTBUTTONPUSH);
            messageDialog.showDialog();
            // 表示ダイアログ数を加算
            frame.increaseDispDialog();
        }
    }

    /**
     * <p>[概 要] テーブル情報をクライアントに保持します。</p>
     * <p>[詳 細] 運転状態変更で制御項目なしエラー以外の場合に更新します。</p>
     * <p>[備 考] 設定温度の変更状態を持ちます。</p>
     */
    private void clientTableInfo() {
        // MACS空調制御結果を表示
        int ctrlRsltGroupNum = replyBO.getMacsAirconCtrlRsltGroupNum();
        if (ctrlRsltGroupNum > 0) {
            MACSAirconCtrlRsltGroup[] ctrlRsltGroup = replyBO.getMacsAirconCtrlRsltGroup();
            for (int i = 0; i < ctrlRsltGroupNum && i < ctrlRsltGroup.length; i++) {
                String macdSeigyokekka = ctrlRsltGroup[i].getMacsSeigyok();
                if (macdSeigyokekka != null) {
                    if (macdSeigyokekka.equals(ProcessResultConstants.ERROR)) {
                        // 運転状態変更 制御項目なしエラー
                        frame.setRemoteCtrlSetupInfoActBtnPush(true, true);
                        return;
                    }
                }
            }
        }
        frame.setRemoteCtrlSetupInfoActBtnPush(true, false);
        return;
    }
}
/*
 * $Log: MACSAirconActButtonPushEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */