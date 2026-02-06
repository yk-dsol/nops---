package jp.co.ntt_f.ops.client.support.general.menuindicator.menuindicator;

import java.lang.reflect.InvocationTargetException;
import java.util.Map;
import javax.swing.SwingUtilities;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.exception.ClientTimeoutException;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.AbstractAsyncFrame;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.MonitoringDialog;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.control.AbstractMonitoringEventThread;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.message.cs.general.menuindicator.menuindicator.MenuIndicatorBO;
// II-V1-5-2 追加行
import jp.co.ntt_f.ops.publishing.common.services.station.TermRequestLimitManager;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttf.sso.wrapper.SSOFacade;

/**
 * <p>[概 要] 個人ユーザ設定処理を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] 認証 API より取得したユーザ情報を端末共通情報に設定し、DB 更新を実行します。
 *            また、取得したユーザ情報は直近ユーザとして設定されます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/04 CWK2-0084MA 対応により追加。</p>
 * <p>        2012/03/08 II-V1-5-2 変更</p>
 * <p>Copyright(c) 2006, 2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/08/04 西村 正英 初版
 * @author 林 範そく II-V1-5-2 変更
 */
final class UserPersonalizationThread extends AbstractMonitoringEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UserPersonalizationThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(UserPersonalizationThread.class);

    /**
     * ユーザ選択ダイアログで選択されたユーザ ID です。
     */
    private String selectedUserId;

    /**
     * ユーザ選択ダイアログで選択されたユーザ名称（ふりがな）です。
     */
    private String selectedUserFurigana = null;

    /**
     * エラーダイアログです。
     */
    private MonitoringDialog errorDialog;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame 処理中ダイアログの親フレーム
     * @param newSelectedUserId 選択されたユーザ ID
     * @param newSelectedUserFurigana 選択されたユーザ名称（ふりがな）
     */
    UserPersonalizationThread(AbstractAsyncFrame newParentFrame,
                              String newSelectedUserId,
                              String newSelectedUserFurigana) {

        super(newParentFrame, false);
        this.selectedUserId = newSelectedUserId;
        this.selectedUserFurigana = newSelectedUserFurigana;
    }

    /**
     * <p>[概 要] run() メソッドから最初に呼び出されます。preAction() の前の処理です。</p>
     * <p>[詳 細] createRunningDialog() で作成したダイアログを runningDialog へ設定し
     *            そのダイアログが null でない場合はそのダイアログを表示します。</p>
     * <p>[備 考] このメソッドでは suspendEventDispatch が true の場合は、
     *            非同期処理画面へ監視イベントの通知を中断していません。</p>
     */
    protected void initialize() {

        // 処理中ダイアログを取得
        runningDialog = createRunningDialog();
        // 処理中ダイアログを画面の中央に設定
        runningDialog.setBounds(ClientUtil.getCenterRectangle(runningDialog.getWidth(), runningDialog.getHeight()));

        // 処理中ダイアログが存在する場合
        if (runningDialog != null) {

            try {

                // AWTイベントディスパッチスレッドで非同期的に実行
                SwingUtilities.invokeAndWait(new Runnable() {
                    public void run() {
                        // 処理中ダイアログを表示
                        runningDialog.showDialog();
                    }
                });
            } catch (InterruptedException e) {

                // 対応する必要はありません
            } catch (InvocationTargetException e) {

                // 対応する必要はありません
            }
        }
    }

    /**
     * <p>[概 要] イベント処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[履 歴] 2012/03/08 II-V1-5-2 変更</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void action() {

        if (MHH.isDebug()) {

            MHH.debug("メニューインジケータ機能：個人ユーザ設定処理を非同期で行う為のスレッド開始");
        }

        // 選択されたユーザ ID が存在する場合
        if (selectedUserId != null) {

            // 端末共通情報を取得
            ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
            // 認証 API を取得
            SSOFacade sso = SSOFacade.getInstance(clientInfo.getAccessTicket());

            // 認証 API が存在する場合
            if (sso != null) {

                // 属性情報を取得
                Map ssofMap = sso.getAttribute(selectedUserId, clientInfo.getAccessTicket());

                // 属性情報が存在する場合
                if (ssofMap != null) {

                    // 個人ユーザ設定処理を実行
                    ((MenuIndicatorCL)this.getParentFrame()).userPersonalizationProcess(ssofMap);

                    // 要求電文を生成
                    MenuIndicatorBO requestMessage = new MenuIndicatorBO();
                    // 個人ユーザ読み仮名を設定
                    requestMessage.setPersonalUserKm(selectedUserFurigana);
                    // 送信元機能 ID を設定
                    requestMessage.setSenderFunctionId(MenuIndicatorCL.FUNCTION_ID);
                    // 送信元機能名を設定
                    requestMessage.setSenderFunctionName(MenuIndicatorCL.FUNCTION_NAME);

                    if (Integer.parseInt(clientInfo.getConnOpcKbn()) == OpsSbtCdConstants.EAST) {

                        // 東西 OPC 識別 CD を設定
                        requestMessage.setOpcSbtCd(OpsSbtCdConstants.EAST);
                    } else if (Integer.parseInt(clientInfo.getConnOpcKbn()) == OpsSbtCdConstants.WEST) {

                        // 東西 OPC 識別 CD を設定
                        requestMessage.setOpcSbtCd(OpsSbtCdConstants.WEST);
                    }

                    try {

                        // 応答電文を取得
                        ICsMessage message;
                        message = CommunicationClient.getInstance().sendReceiveByStationedPath(requestMessage);
                        MenuIndicatorBO responseMessage = (MenuIndicatorBO) message;

                        // II-V1-5-2 追加開始
                        if (message != null
                            && TermRequestLimitManager.FAILED_DIALOG_MESSAGE_ID.equals(
                                                responseMessage.getDialogMessageId())) {
                            // 配信サーバの端末要求処理同時実行数制限により、
                            // 処理が受付けられなかった場合の処理です。
                            errorDialog = MonitoringDialog.createDialog(
                                                this.getParentFrame(),
                                                this.getParentFrame().getTitle(),
                                                responseMessage.getOccurenceTimeStamp(),
                                                DialogConstants.BUTTON_KIND_OK,
                                                DialogConstants.MESSAGE_KIND_INFORMATION,
                                                responseMessage.getDialogMessageId(),
                                                responseMessage.getDialogMessage());
                            return;
                        }
                        // II-V1-5-2 追加終了

                        if (responseMessage.isProcessResultError()) {

                            // エラーダイアログを生成
                            errorDialog = MonitoringDialog.createDialog(this.getParentFrame(),
                                                                        this.getParentFrame().getTitle(),
                                                                        null,
                                                                        DialogConstants.BUTTON_KIND_OK,
                                                                        DialogConstants.MESSAGE_KIND_ERROR,
                                                                        responseMessage.getDialogMessageId(),
                                                                        responseMessage.getDialogMessage());
                        }
                    } catch (ConnectException e) {

                        // システム異常ログを出力
                        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                        logHelper.setExecutorName(this.getParentFrame().getTitle());
                        logHelper.setUserId(selectedUserId);
                        logHelper.setMessageId("CZ00103");
                        logHelper.setMessageValues(new String[]{"端末", "配信"});
                        logHelper.setException(e);
                        logHelper.writeLog();

                        // エラーダイアログを生成
                        errorDialog = MonitoringDialog.createDialog(this.getParentFrame(),
                                                                    this.getParentFrame().getTitle(),
                                                                    null,
                                                                    DialogConstants.BUTTON_KIND_OK,
                                                                    DialogConstants.MESSAGE_KIND_ERROR,
                                                                    "CZ00103",
                                                                    new String[]{"端末", "配信"});
                    } catch (ClientTimeoutException e) {

                        // システム異常ログを出力
                        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                        logHelper.setExecutorName(this.getParentFrame().getTitle());
                        logHelper.setUserId(selectedUserId);
                        logHelper.setMessageId("CZ00104");
                        logHelper.setMessageValues(new String[]{"端末", "配信"});
                        logHelper.setException(e);
                        logHelper.writeLog();

                        // エラーダイアログを生成
                        errorDialog = MonitoringDialog.createDialog(this.getParentFrame(),
                                                                    this.getParentFrame().getTitle(),
                                                                    null,
                                                                    DialogConstants.BUTTON_KIND_OK,
                                                                    DialogConstants.MESSAGE_KIND_ERROR,
                                                                    "CZ00104",
                                                                    new String[]{"端末", "配信"});
                    } catch (Exception e) {

                        // システム異常ログを出力
                        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                        logHelper.setExecutorName(this.getParentFrame().getTitle());
                        logHelper.setUserId(selectedUserId);
                        logHelper.setMessageId("CZ00102");
                        logHelper.setException(e);
                        logHelper.writeLog();

                        // エラーダイアログを生成
                        errorDialog = MonitoringDialog.createDialog(this.getParentFrame(),
                                                                    this.getParentFrame().getTitle(),
                                                                    null,
                                                                    DialogConstants.BUTTON_KIND_OK,
                                                                    DialogConstants.MESSAGE_KIND_ERROR,
                                                                    "CZ00102");
                    }
                } else {

                    // 処理異常ログを出力
                    ErrorLogHelper logHelper = new ErrorLogHelper();
                    logHelper.setExecutorName(this.getParentFrame().getTitle());
                    logHelper.setUserId(clientInfo.getUserId());
                    logHelper.setMessageId("LI01007");
                    logHelper.writeLog();

                    // エラーダイアログを生成
                    errorDialog = MonitoringDialog.createDialog(this.getParentFrame(),
                                                                this.getParentFrame().getTitle(),
                                                                null,
                                                                DialogConstants.BUTTON_KIND_OK,
                                                                DialogConstants.MESSAGE_KIND_WARNING,
                                                                "CI01005");

                    // ダイアログ識別用の文字列を設定
                    ((MenuIndicatorCL)this.getParentFrame()).setDialogType("apiAttribute");
                }
            } else {

                // 処理異常ログを出力
                ErrorLogHelper logHelper = new ErrorLogHelper();
                logHelper.setExecutorName(this.getParentFrame().getTitle());
                logHelper.setUserId(clientInfo.getUserId());
                logHelper.setMessageId("LI01006");
                logHelper.writeLog();

                // エラーダイアログを生成
                errorDialog = MonitoringDialog.createDialog(this.getParentFrame(),
                                                            this.getParentFrame().getTitle(),
                                                            null,
                                                            DialogConstants.BUTTON_KIND_OK,
                                                            DialogConstants.MESSAGE_KIND_WARNING,
                                                            "CI01001");

                // ダイアログ識別用の文字列を設定
                ((MenuIndicatorCL)this.getParentFrame()).setDialogType("apiInfomation");
            }
        }

        if (MHH.isDebug()) {

            MHH.debug("メニューインジケータ機能：個人ユーザ設定処理を非同期で行う為のスレッド終了");
        }
    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] エラーダイアログが存在する場合は表示します。</p>
     * <p>[備 考] このメソッドでは非同期処理画面へ監視イベントの通知を中断しています。</p>
     */
    protected void terminate() {

        // エラーダイアログが存在する場合
        if (errorDialog != null) {

            // エラーダイアログを画面の中央に移動
            errorDialog.setBounds(ClientUtil.getCenterRectangle(errorDialog.getWidth(), errorDialog.getHeight()));

            try {

                // AWTイベントディスパッチスレッドで非同期的に実行
                SwingUtilities.invokeAndWait(new Runnable() {
                    public void run() {
                        // エラーダイアログを表示
                        errorDialog.showDialog();
                    }
                });
            } catch (InterruptedException e) {

                // 対応する必要はありません
            } catch (InvocationTargetException e) {

                // 対応する必要はありません
            }
        }

        ((MenuIndicatorCL)this.getParentFrame()).closeUserDistingDialog();
    }
}

/*
 * $Log: UserPersonalizationThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */