package jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.regintmeasdisp;
//CWK2-0126PT 追加開始
import java.util.Calendar;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
//CWK2-0126PT 追加終了
import java.lang.reflect.InvocationTargetException;
import javax.swing.SwingUtilities;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.AbstractEventThread;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.exception.ClientTimeoutException;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.AbstractRegIntMeasDispReqMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.IOptionDiv;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.IReceptEquipInfoGetRsltBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.ListInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.ScrInitInfoGetOtherReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.ScrInitInfoGetOtherReqMsgBO;
//CWK2-0126PT 削除開始
//import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.SystemNumInfoBO;
//CWK2-0126PT 削除終了
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 画面初期表示（他画面起動）のスレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JClass 6.3</p>
 * <p>[履 歴] 2005/11/14 CWK2-0075 PT 対応。
 *            2006/03/15 CWK2-0028 SI4 対応。
 *            2006/03/23 CWK2-0126 PT 対応。
 *            2006/09/12 CWK2-0122 MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2006/03/15 伊藤 正顕 CWK2-0028 SI4 故障改修
 * @author 2006/03/23 伊藤 正顕 CWK2-0126 PT 故障改修
 * @author 2006/09/12 野崎 啓史 CWK2-0122 MA 故障対応
 */
final class ScrInitOtherEventThread extends AbstractEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ScrInitOtherEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
        .getMessageHandlingHelper(ScrInitOtherEventThread.class);

    /**
     * 通信異常（接続異常）の場合のメッセージＩＤです。
     */
    protected static final String MESSAGE_ID_CONNECT_EXCEPTION = "CZ00103";

    /**
     * 通信異常（タイムアウト）の場合のメッセージＩＤです。
     */
    protected static final String MESSAGE_ID_CONNECT_TIMEOUT = "CZ00104";

    /**
     * データベース異常の場合のメッセージＩＤです。
     */
    protected static final String MESSAGE_ID_DB_EXCEPTION = "CZ00101";

    /**
     * システム異常の場合のメッセージＩＤです。
     */
    protected static final String MESSAGE_ID_EXCEPTION = "CZ00102";

    /**
     * 不正電文受信の場合のメッセージＩＤです。
     */
    protected static final String MESSAGE_ID_TELEGRAM_EXCEPTION = "CZ00105";

    /**
     * 接続時タイムアウト、通信異常の時にメッセージに付与するパラメータです。
     */
    protected static final String[] MESSAGE_PARAM = {"端末", "業務サーバ"};

    /**
     * ダイアログです。
     * 処理中に何らかの異常でダイアログを表示するときに設定されます。
     */
    protected BaseDialog dialog;

    /**
     * 定間隔計測表示画面です。
     */
    protected RegIntMeasDispCL regIntMeasDispCL;

    /**
     * 定間隔計測表示受取パラメータです。
     */
    private IRegIntMeasDispCP regIntMeasDispCP = null;

    //CWK2-0126PT 追加開始
    /**
     * 検索処理実行時タイムスタンプです。
     */
    private long srchTimestamp = NullValueConstants.LONG_NULL;
    //CWK2-0126PT 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRegIntMeasDispCL 定間隔計測表示画面
     * @param newRegIntMeasDispCP 定間隔計測表示受取パラメータ
     */
    public ScrInitOtherEventThread(RegIntMeasDispCL newRegIntMeasDispCL,
        IRegIntMeasDispCP newRegIntMeasDispCP) {

        super(newRegIntMeasDispCL);
        regIntMeasDispCL = newRegIntMeasDispCL;
        this.regIntMeasDispCP = newRegIntMeasDispCP;
    }

    /**
     * <p>[概 要] イベント処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void action() {

        try {

            boolean result = this.sendReceive();

            if (result) {
                regIntMeasDispCL.setInitSuccess();
            }
        } catch (ClientTimeoutException e) {
            // システム異常ログを出力
            ErrorLogHelper logHelper = new ErrorLogHelper();
            logHelper.setExecutorName(RegIntMeasDispCL.FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(MESSAGE_ID_CONNECT_TIMEOUT);
            logHelper.setMessageValues(MESSAGE_PARAM);
            logHelper.setException(e);
            logHelper.writeLog();
            // タイムアウトの発生
            this.dialog = BaseDialog.createDialog(regIntMeasDispCL,
                RegIntMeasDispCL.FUNCTION_NAME, (String) null,
                DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_CONNECT_TIMEOUT,
                MESSAGE_PARAM);

        } catch (ConnectException e) {
            // システム異常ログを出力
            ErrorLogHelper logHelper = new ErrorLogHelper();
            logHelper.setExecutorName(RegIntMeasDispCL.FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(MESSAGE_ID_CONNECT_EXCEPTION);
            logHelper.setMessageValues(MESSAGE_PARAM);
            logHelper.setException(e);
            logHelper.writeLog();
            // 通信異常の発生
            this.dialog = BaseDialog.createDialog(regIntMeasDispCL,
                RegIntMeasDispCL.FUNCTION_NAME, (String) null,
                DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_ERROR,
                MESSAGE_ID_CONNECT_EXCEPTION, MESSAGE_PARAM);
        } catch (Exception e) {
            // システム異常ログを出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(RegIntMeasDispCL.FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(MESSAGE_ID_EXCEPTION);
            logHelper.setException(e);
            logHelper.writeLog();

            // 上記以外の異常が発生
            this.dialog = BaseDialog.createDialog(regIntMeasDispCL,
                RegIntMeasDispCL.FUNCTION_NAME, (String) null,
                DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_EXCEPTION);
        }
    }

    /**
     * <p>[概 要] 画面初期表示（他画面起動からの起動）通信処理を行います。</p>
     * <p>[詳 細] この場合、ビルの情報が含まれるので初期起動が正常終了時は
     * タイマーが走り出し画面の情報の更新を行い続けます。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理正常終了時は true
     * @throws ClientTimeoutException 通信異常（タイムアウト）の場合
     * @throws ConnectException 通信異常（接続異常）の場合
     */
    protected boolean sendReceive() throws ClientTimeoutException,
        ConnectException {

        final ScrInitInfoGetOtherReqMsgBO scrInitInfoGetOtherReqMsgBO = new ScrInitInfoGetOtherReqMsgBO();
        // 電文ＩＤの設定
        scrInitInfoGetOtherReqMsgBO
            .setMessageId(AbstractRegIntMeasDispReqMsgBO.MESSAGE_ID);
        // 送信元機能ＩＤの設定
        scrInitInfoGetOtherReqMsgBO
            .setSenderFunctionId(RegIntMeasDispCL.FUNCTION_ID);

        // 送信元機能名の設定
        scrInitInfoGetOtherReqMsgBO
            .setSenderFunctionName(RegIntMeasDispCL.FUNCTION_NAME);

        // 分岐タイプ（画面初期表示処理（他画面起動））の設定
        scrInitInfoGetOtherReqMsgBO
            .setDesisionType(AbstractRegIntMeasDispReqMsgBO.DESISION_TYPE_P_2);

        // オプション区分の設定
        scrInitInfoGetOtherReqMsgBO.setOptionDiv(IOptionDiv.OPTION_OTHER);
        // ビルIDの設定
        scrInitInfoGetOtherReqMsgBO.setBillId(regIntMeasDispCP.getBillId());
        ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();
        int userKbnCd = clientCommonInfo.getUserKbnCd();
        if (userKbnCd == UserDivCdConstants.RESCUE_TERMINAL_USER
                || userKbnCd == UserDivCdConstants.INFO_TERMINAL_USER
                || userKbnCd == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER) {
            // 災害対策用端末、情報表示端末、お客様監視端末 の場合

            // ブロック支店CDの設定
            if (clientCommonInfo.getSitenCd() != null
                && 0 < clientCommonInfo.getSitenCd().length) {
                scrInitInfoGetOtherReqMsgBO.setSitenCd(clientCommonInfo
                    .getSitenCd()[0]);
            }
            // 県域支店CDの設定
            if (clientCommonInfo.getEigyoCd() != null
                && 0 < clientCommonInfo.getEigyoCd().length) {
                scrInitInfoGetOtherReqMsgBO.setEigyoCd(clientCommonInfo
                    .getEigyoCd()[0]);
            }
            // サービスセンタCDの設定
            scrInitInfoGetOtherReqMsgBO.setScCd(clientCommonInfo.getScCd());
        }

        try {
            int opssbtCd = regIntMeasDispCP.getOpssbtCd();
            // 東西識別の設定
            scrInitInfoGetOtherReqMsgBO.setOpcSbtCd(opssbtCd);
        } catch (NumberFormatException e) {
            throw new ConnectException("connOpcKbn is not number ["
                + clientCommonInfo.getConnOpcKbn() + "]");
        } catch (NullPointerException e) {
            throw new ConnectException("connOpcKbn is null");
        }

        //CWK2-0126PT 追加開始
        // システム番号取得処理フラグの設定
        scrInitInfoGetOtherReqMsgBO.setSystemNumGetFlg(false);

        // 検索処理実行時タイムスタンプ取得
        Calendar calendar = Calendar.getInstance();
        srchTimestamp = calendar.getTimeInMillis();
        regIntMeasDispCL.setSrchTimestamp(srchTimestamp);

        // システム番号取得処理
        SystemNumGetEventThread systemNumGetEventThread = new SystemNumGetEventThread(
                regIntMeasDispCL, AbstractRegIntMeasDispReqMsgBO.DESISION_TYPE_P_2, srchTimestamp,
                regIntMeasDispCP.getBillId(), scrInitInfoGetOtherReqMsgBO.getOpcSbtCd());
        systemNumGetEventThread.start();
        //CWK2-0126PT 追加終了

        if (MHH.isDebug()) {
            MHH.debug(String.valueOf(scrInitInfoGetOtherReqMsgBO));
        }

        // 非常中パスの同期処理
        ICsMessage csMessage = CommunicationClient.getInstance()
            .sendReceiveByTempraryPath(scrInitInfoGetOtherReqMsgBO);

        if (MHH.isDebug()) {
            MHH.debug(String.valueOf(csMessage));
        }
        // メッセージIDを判定
        if (AbstractRegIntMeasDispReqMsgBO.MESSAGE_ID.equals(csMessage
            .getMessageId())) {

            // 応答電文を取得
            final ScrInitInfoGetOtherReplyMsgBO scrInitInfoGetOtherReplyMsgBO =
                (ScrInitInfoGetOtherReplyMsgBO) csMessage;
            // メッセージＩＤの設定
            if (scrInitInfoGetOtherReplyMsgBO.isProcessResultNormal()) {
                // 結果が正常のとき

                try {
                    SwingUtilities.invokeAndWait(new Runnable() {
                        public void run() {
                            successableAction(scrInitInfoGetOtherReqMsgBO,
                                scrInitInfoGetOtherReplyMsgBO);
                        }
                    });
                } catch (InterruptedException e1) {
                } catch (InvocationTargetException e1) {
                }
                return true;
            } else if (IReceptEquipInfoGetRsltBO.PROCESS_RESULT_NO_BILL
                .equals(scrInitInfoGetOtherReplyMsgBO.getProcessResult())) {
                // 処理結果が“ビルなし”の場合
                // ダイアログを設定
                dialog = BaseDialog.createDialog(this.regIntMeasDispCL,
                    RegIntMeasDispCL.FUNCTION_NAME,
                    scrInitInfoGetOtherReplyMsgBO.getOccurenceTimeStamp(),
                    DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR,
                    scrInitInfoGetOtherReplyMsgBO.getDialogMessageId(),
                    scrInitInfoGetOtherReplyMsgBO.getDialogMessage());
                return false;
            } else if (IReceptEquipInfoGetRsltBO.PROCESS_RESULT_NO_EQUIP
                .equals(scrInitInfoGetOtherReplyMsgBO.getProcessResult())) {
                // 処理結果が“設備なし”の場合

                try {
                    SwingUtilities.invokeAndWait(new Runnable() {
                        public void run() {
                            successableAction(scrInitInfoGetOtherReqMsgBO,
                                scrInitInfoGetOtherReplyMsgBO);
                            regIntMeasDispCL
                                .setMessageText(scrInitInfoGetOtherReplyMsgBO
                                    .getDialogMessage());
                        }
                    });
                } catch (InterruptedException e1) {
                } catch (InvocationTargetException e1) {
                }
                return true;
            //CWK2-0126PT 削除開始
//            } else if ("0003".equals(scrInitInfoGetOtherReplyMsgBO
//                .getProcessResult())) {
//                // 設備管理ＤＢ接続不可のとき
//                try {
//                    SwingUtilities.invokeAndWait(new Runnable() {
//                        public void run() {
//                            successableAction(scrInitInfoGetOtherReqMsgBO,
//                                scrInitInfoGetOtherReplyMsgBO);
//                            regIntMeasDispCL
//                                .setMessageText(scrInitInfoGetOtherReplyMsgBO
//                                    .getDialogMessage());
//                        }
//                    });
//                } catch (InterruptedException e1) {
//                } catch (InvocationTargetException e1) {
//                }
//                return true;
            //CWK2-0126PT 削除終了
            } else {
                // 結果が正常以外のとき

                // ダイアログを設定
                dialog = BaseDialog.createDialog(this.regIntMeasDispCL,
                    RegIntMeasDispCL.FUNCTION_NAME,
                    scrInitInfoGetOtherReplyMsgBO.getOccurenceTimeStamp(),
                    DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR,
                    scrInitInfoGetOtherReplyMsgBO.getDialogMessageId(),
                    scrInitInfoGetOtherReplyMsgBO.getDialogMessage());
                return false;
            }
        } else {
            throw new ConnectException("no such message id ["
                + csMessage.getMessageId() + "]");
        }
    }

    /**
     * <p>[概 要] 起動可能な場合の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param scrInitInfoGetOtherReqMsgBO 画面初期情報取得（他画面起動）要求電文
     * @param scrInitInfoGetOtherReplyMsgBO 画面初期情報取得（他画面起動）応答電文
     */
    private void successableAction(
        ScrInitInfoGetOtherReqMsgBO scrInitInfoGetOtherReqMsgBO,
        ScrInitInfoGetOtherReplyMsgBO scrInitInfoGetOtherReplyMsgBO) {

        // 定間隔計測取得間隔（秒単位）
        long regIntMeasInterval = scrInitInfoGetOtherReplyMsgBO
            .getRegIntMeasInterval();
        // ビルランクリスト情報
        ListInfoBO[] blrankListInfoBO = scrInitInfoGetOtherReplyMsgBO
            .getBlrankListInfoBO();
        // 監視収容状態リスト情報
        ListInfoBO[] monitorReceptStatListInfoBO = scrInitInfoGetOtherReplyMsgBO
            .getMonitorReceptStatListInfoBO();
        // 設備状態リスト情報
        ListInfoBO[] equipStatListInfoBO = scrInitInfoGetOtherReplyMsgBO
            .getEquipStatListInfoBO();

        // 画面に初期情報を設定
        regIntMeasDispCL.setScrInitInfo(regIntMeasInterval, blrankListInfoBO,
            monitorReceptStatListInfoBO, equipStatListInfoBO);

        //CWK2-0126PT 削除開始
        //// システム番号情報
        //SystemNumInfoBO[] systemNumInfoBO = scrInitInfoGetOtherReplyMsgBO
        //    .getSystemNumInfoBO();

        //// 画面システム番号コンボボックスの更新とシステム番号情報の設定
        //regIntMeasDispCL.updateComboBox(systemNumInfoBO);
        //CWK2-0126PT 削除開始

        // 画面ビルパネルを更新
        regIntMeasDispCL.updateBillInfo(scrInitInfoGetOtherReplyMsgBO
            .getInstBilInfoBO());

        UserInputMemory newUserInputMemory = new UserInputMemory();
        newUserInputMemory.setOptionDiv(IOptionDiv.OPTION_BILL);

        //CWK2-0028SI4 追加開始
        regIntMeasDispCL.setOutputBillId(regIntMeasDispCP.getBillId());
        regIntMeasDispCL.setOutputOpssbtCd(scrInitInfoGetOtherReplyMsgBO
                .getOpcSbtCd());
        //CWK2-0028SI4 追加終了

        newUserInputMemory.setBillId(regIntMeasDispCP.getBillId());
        newUserInputMemory.setOpssbtCd(scrInitInfoGetOtherReplyMsgBO
            .getOpcSbtCd());
        // ブロック支店CDの設定
        newUserInputMemory.setSitenCd(scrInitInfoGetOtherReqMsgBO.getSitenCd());
        // 県域支店CDの設定
        newUserInputMemory.setEigyoCd(scrInitInfoGetOtherReqMsgBO.getEigyoCd());
        // サービスセンタCDの設定
        newUserInputMemory.setScCd(scrInitInfoGetOtherReqMsgBO.getScCd());
        regIntMeasDispCL.setUserInputMemory(newUserInputMemory);

        regIntMeasDispCL.updateRegIntMeas(scrInitInfoGetOtherReplyMsgBO, false);
        //CWK2-0028SI4 追加開始
        regIntMeasDispCL.setOutputFilterObject();
        //CWK2-0028SI4 追加終了

        // ヘッダボタンの活性化制御
        regIntMeasDispCL.setEnabledHeaderButtons(false);
        // 設備状態比較ボタンの活性化制御
        // CWK2-0122MA 修正開始
        // regIntMeasDispCL.setEnabledEquipmentStateComparison(true);
        regIntMeasDispCL.setEnabledEquipmentStateComparison(
                scrInitInfoGetOtherReplyMsgBO.getInstBilInfoBO().isEquipComp());
        // CWK2-0122MA 修正終了

        // フィルタ条件項目の活性化制御
        regIntMeasDispCL.setEnabledTabbedPane(true);

    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] 必要な場合のみ使用します。</p>
     * <p>[備 考] 処理中ダイアログを消去後の処理です。</p>
     */
    protected void terminate() {

        if (this.dialog != null) {
            // ダイアログが存在するとき

            SwingUtilities.invokeLater(new Runnable() {

                public void run() {

                    // ダイアログを表示
                    dialog.showDialog();
                }
            });
        } else {
            ActButtonPushEventThread thread = new ActButtonPushEventThread(
                regIntMeasDispCL);
            thread.start();
        }
    }
}

/*
 * $Log: ScrInitOtherEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */