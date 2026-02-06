package jp.co.ntt_f.ops.client.operation.equipinfoget.opestatinfodisp.opestatinfosetup;

import java.util.List;
import javax.swing.SwingUtilities;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.client.base.control.AbstractEventThread;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.exception.ClientTimeoutException;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.message.cs.common.utihonkoseisrch.UtiHonKoseiInfoReqMsgBO;
import jp.co.ntt_f.ops.message.cs.common.utihonkoseisrch.UtiHonKoseiInfoRsltMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfosetup.BarcdEquipInfoReqMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfosetup.BillEquipInfoReqMsgBO;


/**
 * <p>[概 要] サーバへのデータ取得を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] J2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2005/11/14 CWK2-0075PT 対応。
 *            2006/03/23 伊藤正顕 CWK2-0126 PT対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 * @author 2006/03/23 伊藤正顕 CWK2-0126 PT 故障改修
 */
public class OpeStatInfoSetupEventThread extends AbstractEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatInfoSetupEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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

    //CWK2-126PT 追加開始
    /**
     * 設備管理データ取得エラーの処理結果です。
     */
    private static final String SOPHIA_ERROR_PROCESS_RESULT = "0003";
    //CWK2-126PT 追加終了

    /**
     * エラーフラグ(正常(0))です。
     */
    private static final int ERRORFLG_NORMAL = 0;

    /**
     * エラーフラグ(接続エラー(1))です。
     */
    private static final int ERRORFLG_CONNECT_ERROR = 1;

    /**
     * エラーフラグ(タイムアウトエラー(2))です。
     */
    private static final int ERRORFLG_TIMEOUT_ERROR = 2;

    /**
     * エラーフラグ(その他のエラー(3))です。
     */
    private static final int ERRORFLG_OTHER_ERROR = 3;

    /**
     * イベントＩＤ(ビル検索ボタン押下(1))です。
     */
    static final int EVENTID_BILLSRCHBTNPUSH = 1;

    /**
     * イベントＩＤ(入力履歴ボタン押下(2))です。
     */
    static final int EVENTID_INPUTHISTORYBTNPUSH = 2;

    /**
     * イベントＩＤ(バーコードボタン押下(3))です。
     */
    static final int EVENTID_BARCODENUMSRCHBTNPUSH = 3;

    /**
     * イベントＩＤ(他画面起動(4))です。
     */
    static final int EVENTID_OTHERSCRSTART = 4;

    /**
     * 呼び出し元画面です。
     */
    private OpeStatInfoSetupCL frame = null;

    /**
     * 結果電文です。
     */
    private AbstractCsMessage csMessage = null;

    /**
     * 要求電文リストです。
     */
    private List list = null;

    /**
     * イベントＩＤです。
     */
    private int eventId = 0;

    /**
     * エラーフラグです。
     */
    private int errorFlg = 0;

    /**
     * メッセージ表示ダイアログです。
     */
    private BaseDialog dialog = null;

    //CWK2-0126PT 追加開始
    /**
     * Exception です。
     */
    private Exception exception = null;
    //CWK2-0126PT 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param frame 運転状態情報設定画面
     * @param list 要求電文リスト
     * @param eventId イベントＩＤ(1:ビル検索ボタン押下、他画面起動）、2:入力履歴ボタン押下、3:バーコードボタン押下、4:他画面起動)
     */
    public OpeStatInfoSetupEventThread(OpeStatInfoSetupCL frame, List list, int eventId) {

        super(frame);
        this.frame = frame;
        this.list = list;
        this.eventId = eventId;
    }


    /**
     * <p>[概 要] イベント処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void action() {

        try {
            // ビル設備情報取得処理（ビル検索ボタン押下、入力履歴ボタン押下、他画面起動）
            if (eventId == EVENTID_BILLSRCHBTNPUSH
                            || eventId == EVENTID_INPUTHISTORYBTNPUSH
                            || eventId == EVENTID_OTHERSCRSTART) {

                BillEquipInfoReqMsgBO billEquipInfoReqMsgBO = new BillEquipInfoReqMsgBO();
                // 電文ＩＤをセット
                billEquipInfoReqMsgBO.setMessageId(BillEquipInfoReqMsgBO.MESSAGE_ID);
                // 東西ＯＰＣ識別ＣＤをセット
                billEquipInfoReqMsgBO.setOpcSbtCd(((Integer) list.get(0)).intValue());
                // 送信元機能ＩＤをセット
                billEquipInfoReqMsgBO.setSenderFunctionId(OpeStatInfoSetupCL.FUNCTION_ID);
                // 送信元機能名をセット
                billEquipInfoReqMsgBO.setSenderFunctionName(OpeStatInfoSetupCL.FUNCTION_NAME);
                // デシジョンポイントの分岐を設定
                billEquipInfoReqMsgBO.setDesisionType(BillEquipInfoReqMsgBO.DESISION_TYPE_P_1);
                // ビルＩＤをセット
                billEquipInfoReqMsgBO.setBillId((String) list.get(1));

                // 端末共通情報を取得
                ClientCommonInfo commonInfo = ClientCommonInfo.getInstance();

                int userKbnCd = commonInfo.getUserKbnCd();
                if (userKbnCd == UserDivCdConstants.RESCUE_TERMINAL_USER
                        || userKbnCd == UserDivCdConstants.INFO_TERMINAL_USER
                        || userKbnCd == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER) {
                    // 災害対策用端末、情報表示端末、お客様監視端末 の場合

                    // ブロック支店ＣＤをセット
                    if (commonInfo.getSitenCd() != null) {
                        billEquipInfoReqMsgBO.setSitenCd(commonInfo.getSitenCd());
                    }
                    // 県域支店ＣＤをセット
                    if (commonInfo.getEigyoCd() != null) {
                        billEquipInfoReqMsgBO.setEigyoCd(commonInfo.getEigyoCd());
                    }
                    // サービスセンタＣＤをセット
                    if (commonInfo.getScCd() != null) {
                        billEquipInfoReqMsgBO.setScCd(commonInfo.getScCd());
                    }
                }

                // 非常中パスの同期処理
                csMessage = (AbstractCsMessage)(
                                CommunicationClient.getInstance()).sendReceiveByTempraryPath(billEquipInfoReqMsgBO);

                // 正常電文の場合
                if (csMessage.isProcessResultNormal()) {
                    // 運転状態情報設定画面へ反映
                    frame.updateByDoubleBuffering(csMessage,
                                    eventId);
                    // エラー電文の場合
                } else {
                    errorFlg = ERRORFLG_OTHER_ERROR;
                }

                // 内訳本体／構成品情報取得処理 → バーコード設備情報取得処理（バーコードボタン押下）
            } else if (eventId == EVENTID_BARCODENUMSRCHBTNPUSH) {

                // 内訳本体／構成品情報取得処理
                UtiHonKoseiInfoReqMsgBO utiHonKoseiInfoReqMsgBO = new UtiHonKoseiInfoReqMsgBO();
                // 電文ＩＤをセット
                utiHonKoseiInfoReqMsgBO.setMessageId(UtiHonKoseiInfoReqMsgBO.MESSAGE_ID);
                // 東西ＯＰＣ識別ＣＤをセット
                utiHonKoseiInfoReqMsgBO.setOpcSbtCd(((Integer) list.get(0)).intValue());
                // 送信元機能ＩＤをセット
                utiHonKoseiInfoReqMsgBO.setSenderFunctionId(OpeStatInfoSetupCL.FUNCTION_ID);
                // 送信元機能名をセット
                utiHonKoseiInfoReqMsgBO.setSenderFunctionName(OpeStatInfoSetupCL.FUNCTION_NAME);
                // バーコード番号をセット
                utiHonKoseiInfoReqMsgBO.setBarcode((String) list.get(1));

                // 非常中パスの同期処理
                csMessage = (AbstractCsMessage)(
                                CommunicationClient.getInstance()).sendReceiveByTempraryPath(utiHonKoseiInfoReqMsgBO);

                // 正常電文の場合
                if (csMessage.isProcessResultNormal()) {
                    UtiHonKoseiInfoRsltMsgBO utiHonKoseiInfoRsltMsgBO = (UtiHonKoseiInfoRsltMsgBO) csMessage;

                    // バーコード設備情報取得処理
                    BarcdEquipInfoReqMsgBO barcdEquipInfoReqMsgBO = new BarcdEquipInfoReqMsgBO();
                    // 電文ＩＤをセット
                    barcdEquipInfoReqMsgBO.setMessageId(BarcdEquipInfoReqMsgBO.MESSAGE_ID);
                    // 東西ＯＰＣ識別ＣＤをセット

                    // 端末共通情報を取得
                    ClientCommonInfo commonInfo = ClientCommonInfo.getInstance();

                    // 端末属性が”全国監視端末”の場合、またはユーザ区分が”お客様端末”の場合
                    if (commonInfo.isAllAreasClient() || commonInfo.isCustomerUser()) {

                        barcdEquipInfoReqMsgBO.setOpcSbtCd(utiHonKoseiInfoRsltMsgBO.getOpcSbtCd());

                    } else {

                        barcdEquipInfoReqMsgBO.setOpcSbtCd(
                                        Integer.parseInt(commonInfo.getConnOpcKbn()));
                    }
                    // 送信元機能ＩＤをセット
                    barcdEquipInfoReqMsgBO.setSenderFunctionId(OpeStatInfoSetupCL.FUNCTION_ID);
                    // 送信元機能名をセット
                    barcdEquipInfoReqMsgBO.setSenderFunctionName(OpeStatInfoSetupCL.FUNCTION_NAME);
                    // デシジョンポイントの分岐を設定
                    barcdEquipInfoReqMsgBO.setDesisionType(BarcdEquipInfoReqMsgBO.DESISION_TYPE_P_3);

                    int userKbnCd = commonInfo.getUserKbnCd();
                    if (userKbnCd == UserDivCdConstants.RESCUE_TERMINAL_USER
                            || userKbnCd == UserDivCdConstants.INFO_TERMINAL_USER
                            || userKbnCd == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER) {
                        // 災害対策用端末、情報表示端末、お客様監視端末 の場合

                        // ブロック支店ＣＤをセット
                        if (commonInfo.getSitenCd() != null) {
                            barcdEquipInfoReqMsgBO.setSitenCd(commonInfo.getSitenCd());
                        }
                        // 県域支店ＣＤをセット
                        if (commonInfo.getEigyoCd() != null) {
                            barcdEquipInfoReqMsgBO.setEigyoCd(commonInfo.getEigyoCd());
                        }
                        // サービスセンタＣＤをセット
                        if (commonInfo.getScCd() != null) {
                            barcdEquipInfoReqMsgBO.setScCd(commonInfo.getScCd());
                        }
                    }

                    // 監視装置ＩＤ件数をセット
                    barcdEquipInfoReqMsgBO.setSotiIdCnt(utiHonKoseiInfoRsltMsgBO.getSotiIdCnt());
                    // 監視装置ＩＤをセット
                    barcdEquipInfoReqMsgBO.setSotiId(utiHonKoseiInfoRsltMsgBO.getSotiId());

                    // 非常中パスの同期処理
                    csMessage = (AbstractCsMessage)(
                                  CommunicationClient.getInstance()).sendReceiveByTempraryPath(barcdEquipInfoReqMsgBO);

                    // 正常電文の場合
                    if (csMessage.isProcessResultNormal()) {
                        // 運転状態情報設定画面へ反映
                        frame.updateByDoubleBuffering(csMessage,
                            eventId);
                        // エラー電文の場合
                    } else if (csMessage.isProcessResultError()) {
                        errorFlg = ERRORFLG_OTHER_ERROR;
                    }

                    // エラー電文の場合
                //CWK2-0126PT 修正開始
                //} else if (csMessage.isProcessResultError()) {
                } else if (csMessage.isProcessResultError()
                        || csMessage.getProcessResult().equals(SOPHIA_ERROR_PROCESS_RESULT)) {
                //CWK2-0126PT 修正終了
                    errorFlg = ERRORFLG_OTHER_ERROR;
                }
            }
        } catch (ConnectException e) {
            errorFlg = ERRORFLG_CONNECT_ERROR;
            //CWK2-0126PT 行追加
            exception = e;
        } catch (ClientTimeoutException e) {
            errorFlg = ERRORFLG_TIMEOUT_ERROR;
            //CWK2-0126PT 行追加
            exception = e;
        } finally {

            // 他画面起動で、かつエラーの場合
            if (eventId == EVENTID_OTHERSCRSTART && errorFlg != ERRORFLG_NORMAL) {
                 frame.setScrFlg(true);
            }
        }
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

                if (errorFlg == ERRORFLG_CONNECT_ERROR) {
                    // 接続の取得に失敗した場合

                    // ダイアログを表示
                    dispDialog(CONNECTION_ERROR_DIALOG);

                    // ログ出力
                    writeErrorLog(CONNECTION_ERROR_LOG);
                } else if (errorFlg == ERRORFLG_TIMEOUT_ERROR) {
                    // 接続時タイムアウトの場合

                    // ダイアログを表示
                    dispDialog(TIMEOUT_ERROR_DIALOG);

                    // ログ出力
                    writeErrorLog(TIMEOUT_ERROR_LOG);
                } else if (errorFlg == ERRORFLG_OTHER_ERROR) {
                    // その他のエラーの場合
                    String messageId = csMessage.getDialogMessageId();
                    //  ダイアログを表示
                    if ((messageId.substring(0, 2)).equals("CC")) {
                        // 機能固有メッセージ
                        dispDialog(DialogConstants.MESSAGE_KIND_WARNING);
                    } else {
                        // 業務共通メッセージ
                        dispDialog(DialogConstants.MESSAGE_KIND_ERROR);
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
        logHelper.setExecutorName(OpeStatInfoSetupCL.FUNCTION_NAME);
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(new String[] {"端末～業務サーバ"});
        //CWK2-0126PT 行追加
        logHelper.setException(exception);
        logHelper.writeLog();
    }


    /**
     * <p>[概 要] サーバ側異常のダイアログを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageKind メッセージ種別
     */
    private void dispDialog(int messageKind) {

        // ダイアログを生成
        dialog = BaseDialog.createDialog(frame, frame.getTitle(),
                         csMessage.getOccurenceTimeStamp(),
                         DialogConstants.BUTTON_KIND_OK, messageKind,
                         csMessage.getDialogMessageId(),
                         csMessage.getDialogMessage());

        // ダイアログを表示
        dialog.showDialog();
    }


    /**
     * <p>[概 要] ＣＳ間異常のダイアログを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージＩＤ
     */
    private void dispDialog(String messageId) {

        // ダイアログを生成
        dialog = BaseDialog.createDialog(frame, frame.getTitle(), null,
                        DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_ERROR, messageId, new String[] {
                                        "端末", "業務サーバ"});

        // ダイアログを表示
        dialog.showDialog();
    }
}

/*
 * $Log: OpeStatInfoSetupEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */