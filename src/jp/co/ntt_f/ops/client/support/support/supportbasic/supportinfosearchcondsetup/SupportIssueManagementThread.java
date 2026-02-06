package jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfosearchcondsetup;

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.exception.ClientTimeoutException;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseAnswerlessDialog;
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.AbstractAsyncFrame;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.control.AbstractMonitoringEventThread;
import jp.co.ntt_f.ops.client.support.support.supportbasic.common.SupportEntryCP;
import jp.co.ntt_f.ops.client.support.support.supportbasic.seblexbizmonitortarget.SeBlExbizMonitorTarget1CL;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportEntryBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.supportinfosearchcondsetupinit.SupportIssueManagementReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.supportinfosearchcondsetupinit.SupportIssueManagementResBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 対応発行管理処理を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/08/09 CWK2-0047PT3 対応により追加。
 *            2007/01/24 v2_2-23 変更。
 *            2007/03/21 CW22-0211SI 対応。</p>
 * <p>Copyright(c) 2006,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/08/09 西村 正英 初版
 * @author 2007/01/24 田中 正晃 v2_2-23 変更
 * @author 2007/03/21 松島 寿   CW22-0211SI 対応
 */
public class SupportIssueManagementThread extends AbstractMonitoringEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportIssueManagementThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(SupportIssueManagementThread.class);

    /**
     * 接続に失敗した場合に出力する異常ログのメッセージ ID です。
     */
    private static final String CONNECTION_ERROR_LOG = "LZ00102";

    /**
     * 接続時にタイムアウトが発生した場合に出力する異常ログのメッセージ ID です。
     */
    private static final String TIMEOUT_ERROR_LOG = "LZ00103";

    /**
     * 予期出来ない異常が発生した場合に出力する異常ログのメッセージ ID です。
     */
    private static final String SYSTEM_ERROR_LOG = "LZ00104";

    /**
     * 接続に失敗した場合に出力するダイアログのメッセージ ID です。
     */
    private static final String CONNECTION_ERROR_DIALOG = "CZ00103";

    /**
     * 接続時にタイムアウトが発生した場合に出力するダイアログのメッセージ ID です。
     */
    private static final String TIMEOUT_ERROR_DIALOG = "CZ00104";

    /**
     * 予期出来ない異常が発生した場合に出力するダイアログのメッセージ ID です。
     */
    private static final String SYSTEM_ERROR_DIALOG = "CZ00102";

    // v2_2-23 追加開始
    /**
     * 対応基本有り１のときのダイアログメッセージ ID です。
     */
    private static final String OPC_HYOJI_UPDATE = "CF16019";

    /**
     * 対応基本有り２のときのダイアログメッセージ ID です。
     */
    private static final String ALREADY_HAKKOU = "CF16018";
    // v2_2-23 追加終了

    /**
     * 異常ログのメッセージに使用する埋め込み文字列です。
     */
    private static final String[] ERROR_LOG_MESSAGE_VALUES = new String[]{"端末～業務サーバ"};

    /**
     * エラーダイアログのメッセージに使用する埋め込み文字列です。
     */
    private static final String[] ERROR_DIALOG_MESSAGE_VALUES = new String[]{"端末", "業務サーバ"};

    /**
     * 対応情報登録(ＢＬ・業拡[監視対象])機能の画面間パラメータです。
     */
    private SupportEntryCP parameter = null;

    /**
     * エラーダイアログで使用するダイアログメッセージ ID です。
     */
    private String dialogMessageId = null;

    /**
     * エラーダイアログで使用するダイアログメッセージです。
     */
    private String dialogMessage = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame 処理中ダイアログの親フレーム
     * @param newParameter 対応情報登録(ＢＬ・業拡[監視対象])機能の画面間パラメータ
     */
    public SupportIssueManagementThread(AbstractAsyncFrame newParentFrame, SupportEntryCP newParameter) {
        super(newParentFrame, false);
        this.parameter = newParameter;
    }

    /**
     * <p>[概 要] イベント処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void action() {

        if (MHH.isDebug()) {
            MHH.debug("対応発行管理機能：対応発行管理処理を非同期で行う為のスレッド開始");
        }

        try {

            // 登録／変更データを取得
            SupportEntryBO bo = parameter.getEntryData();

            // 要求電文を生成
            SupportIssueManagementReqBO requestMessage = new SupportIssueManagementReqBO();
            requestMessage.setOpcSbtCd(bo.getOpcSbtCd());
            requestMessage.setKeihoId(bo.getKeihoId());
            if (bo.getHatuDt() != null) {
                requestMessage.setKhafuDt(bo.getHatuDt());
            } else {
                requestMessage.setKhafuDt(bo.getHukuDt());
            }
            requestMessage.setJohoKbn(bo.getJohokbnCd());
            requestMessage.setSitenCd(bo.getSitenCd());
            requestMessage.setEigyoCd(bo.getEigyoCd());
            requestMessage.setScCd(bo.getScCd());
            requestMessage.setBillId(bo.getBillId());
            requestMessage.setFloorCd(bo.getFloorCd());
            requestMessage.setSotiId(bo.getSotiId());
            requestMessage.setSisnkaiCd(bo.getSisnkaiSotaCd());
            requestMessage.setSisnjgshCd(bo.getSisnjgshCd());
            requestMessage.setKeihouSbtCd(bo.getKeihousbtCd());
            requestMessage.setKeihoCd(bo.getKeihouCd());
            requestMessage.setTaioubunruiCd(bo.getTaioubunruiCd());

            // 応答電文を取得
            ICsMessage csMessage = CommunicationClient.getInstance().sendReceiveByTempraryPath(requestMessage);
            SupportIssueManagementResBO responseMessage = (SupportIssueManagementResBO)csMessage;

            // 処理結果が異常の場合
            if (responseMessage.isProcessResultError()) {

                // エラーダイアログで使用するダイアログメッセージ ID を設定
                dialogMessageId = responseMessage.getDialogMessageId();
                // エラーダイアログで使用するダイアログメッセージを設定
                dialogMessage = responseMessage.getDialogMessage();

            } else {

                // 対応基本有無が対応基本無し「0」の場合
                if (responseMessage.getTaiouUmu() == SupportIssueManagementResBO.TAIOU_UMU_NO_DATA) {

                    String[] msgId = SeBlExbizMonitorTarget1CL.getAlarmMessageId();
                    if (msgId[0].length() <= 0) {
                        // 画面間パラメータを譲渡
                        SeBlExbizMonitorTarget1CL frame = SeBlExbizMonitorTarget1CL.getInstance();
                        frame.receiveParameter(parameter);
                        frame.setVisible(true);
                        frame.toFront();
                    }

                // v2_2-23 変更開始
                //}
                // 対応基本有無が対応基本あり「1」の場合
                } else if (responseMessage.getTaiouUmu() == SupportIssueManagementResBO.TAIOU_UMU_FIND) {
                    BaseAnswerlessDialog.showDialog(this.getParentFrame(),
                            this.getParentFrame().getTitle(),
                            null,
                            DialogConstants.BUTTON_KIND_OK,
                            // CW22-0211SI 変更行
                            //DialogConstants.MESSAGE_KIND_ERROR,
                            DialogConstants.MESSAGE_KIND_INFORMATION,
                            OPC_HYOJI_UPDATE);
                // 対応基本有無が対応基本あり「2」の場合
                } else if (responseMessage.getTaiouUmu() == SupportIssueManagementResBO.TAIOU_UMU_FIND_2) {
                    BaseAnswerlessDialog.showDialog(this.getParentFrame(),
                            this.getParentFrame().getTitle(),
                            null,
                            DialogConstants.BUTTON_KIND_OK,
                            // CW22-0211SI 変更行
                            //DialogConstants.MESSAGE_KIND_ERROR,
                            DialogConstants.MESSAGE_KIND_INFORMATION,
                            ALREADY_HAKKOU);
                }
                // v2_2-23 変更終了

            }

        } catch (ConnectException e) {

            // システム異常ログを出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(this.getParentFrame().getTitle());
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(CONNECTION_ERROR_LOG);
            logHelper.setMessageValues(ERROR_LOG_MESSAGE_VALUES);
            logHelper.setException(e);
            logHelper.writeLog();

            // エラーダイアログで使用するダイアログメッセージ ID を設定
            dialogMessageId = CONNECTION_ERROR_DIALOG;

        } catch (ClientTimeoutException e) {

            // システム異常ログを出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(this.getParentFrame().getTitle());
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(TIMEOUT_ERROR_LOG);
            logHelper.setMessageValues(ERROR_LOG_MESSAGE_VALUES);
            logHelper.setException(e);
            logHelper.writeLog();

            // エラーダイアログで使用するダイアログメッセージ ID を設定
            dialogMessageId = TIMEOUT_ERROR_DIALOG;

        } catch (Exception e) {

            // システム異常ログを出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(this.getParentFrame().getTitle());
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(SYSTEM_ERROR_LOG);
            logHelper.setException(e);
            logHelper.writeLog();

            // エラーダイアログで使用するダイアログメッセージ ID を設定
            dialogMessageId = SYSTEM_ERROR_DIALOG;
        }

        if (MHH.isDebug()) {
            MHH.debug("対応発行管理機能：対応発行管理処理を非同期で行う為のスレッド終了");
        }
    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void terminate() {

        // エラーダイアログで使用するダイアログメッセージ ID が存在する場合
        if (dialogMessageId != null) {

            if (dialogMessageId.equals(CONNECTION_ERROR_DIALOG) || dialogMessageId.equals(TIMEOUT_ERROR_DIALOG)) {

                // ボタン押下結果を返さないエラーダイアログを表示
                BaseAnswerlessDialog.showDialog(this.getParentFrame(),
                                                this.getParentFrame().getTitle(),
                                                null,
                                                DialogConstants.BUTTON_KIND_OK,
                                                DialogConstants.MESSAGE_KIND_ERROR,
                                                dialogMessageId,
                                                ERROR_DIALOG_MESSAGE_VALUES);

            } else if (dialogMessageId.equals(SYSTEM_ERROR_DIALOG)) {

                // ボタン押下結果を返さないエラーダイアログを表示
                BaseAnswerlessDialog.showDialog(this.getParentFrame(),
                                                this.getParentFrame().getTitle(),
                                                null,
                                                DialogConstants.BUTTON_KIND_OK,
                                                DialogConstants.MESSAGE_KIND_ERROR,
                                                dialogMessageId);

            } else {

                // ボタン押下結果を返さないエラーダイアログを表示
                BaseAnswerlessDialog.showDialog(this.getParentFrame(),
                                                this.getParentFrame().getTitle(),
                                                null,
                                                DialogConstants.BUTTON_KIND_OK,
                                                DialogConstants.MESSAGE_KIND_ERROR,
                                                dialogMessageId,
                                                dialogMessage);

            }

        }

    }

}

/*
 * $Log: SupportIssueManagementThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */