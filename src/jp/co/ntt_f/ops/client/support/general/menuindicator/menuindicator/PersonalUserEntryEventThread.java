package jp.co.ntt_f.ops.client.support.general.menuindicator.menuindicator;

// CWK2-0027FC,CWK2-0039FC 追加行
import java.lang.reflect.InvocationTargetException;
import javax.swing.SwingUtilities;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
// CWK2-0252PT2 削除行
//import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.exception.ClientTimeoutException;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
// CWK2-0252PT2 削除行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
// CWK2-0027FC,CWK2-0039FC 追加行
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
// CWK2-0252PT2 追加行
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.MonitoringDialog;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.control.AbstractMonitoringEventThread;
// CWK2-0252PT2 削除行
//import jp.co.ntt_f.ops.client.monitoring.termmanage.setuptarget.setupalarmconfirmctrlterm.SetupAlarmConfirmCtrlTermCL;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.general.menuindicator.menuindicator.MenuIndicatorBO;
// II-V1-5-2 追加行
import jp.co.ntt_f.ops.publishing.common.services.station.TermRequestLimitManager;

/**
 * <p>[概 要] メニューインジケータで指定された個人ユーザ登録を行ないます。</p>
 * <p>[詳 細] DBアクセス時に呼ばれます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/01 CWK2-0027FC,CWK2-0039FC 対応。
 *            2006/07/25 CWK2-0252PT2 対応。</p>
 *            2012/03/08 II-V1-5-2 変更</p>
 * <p>Copyright(c) 2005,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩
 * @author 2006/05/01 西村 正英 CWK2-0027FC,CWK2-0039FC 対応
 * @author 2006/07/25 西村 正英 CWK2-0252PT2 対応
 * @author 林 範そく II-V1-5-2 変更
 */
public class PersonalUserEntryEventThread extends AbstractMonitoringEventThread  {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PersonalUserEntryEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 処理例外の場合のメッセージIDです。
     */
    private static final String EXCEPTION_ERROR = "CZ00102";

    /**
     * 接続に失敗した場合に出力する画面用のメッセージ ID です。
     */
    private static final String C_CONNECTION_ERROR = "CZ00103";

    /**
     * 接続に失敗した場合に出力する画面用のメッセージ ID です。
     */
    private static final String C_CONNECTION_TIMEOUT_ERROR = "CZ00104";

    // CWK2-0252PT2 削除開始
//    /**
//     * 出力メッセージ埋め込み文字です。
//     */
//    private final String[] putMessage = {"端末", "配信"};
    // CWK2-0252PT2 削除終了

    /**
     * リクエスト用ビジネスオブジェクトです。
     */
    private MenuIndicatorBO reqMessage = null;

    /**
     * レスポンス用ビジネスオブジェクトです。
     */
    private MenuIndicatorBO resMessage = null;

    /**
     * エラーダイアログです。
     */
    // CWK2-0252PT2 修正開始
//    private BaseDialog dialog = null;
    private MonitoringDialog dialog;
    // CWK2-0252PT2 修正終了

    // CWK2-0252PT2 削除開始
//    /**
//     * 親フレームです。
//     */
//    private MenuIndicatorCL frame = null;
    // CWK2-0252PT2 削除終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentFrame 処理中ダイアログの親フレーム
     * @param message ビジネスオブジェクト
     */
    protected PersonalUserEntryEventThread(MenuIndicatorCL parentFrame, MenuIndicatorBO message) {
        super(parentFrame, false);
        // CWK2-0252PT2 削除開始
//        this.frame = parentFrame;
        // CWK2-0252PT2 削除終了
        this.reqMessage = message;
        this.resMessage = message;
    }

    /**
     * <p>[概 要] run() メソッドから最初に呼び出されます。preAction() の前の処理です。</p>
     * <p>[詳 細] createRunningDialog() で作成したダイアログを runningDialog へ設定し
     *            そのダイアログが null でない場合はそのダイアログを表示します。</p>
     * <p>[備 考] このメソッドでは suspendEventDispatch が true の場合は
     *            非同期処理画面へ監視イベントの通知を中断していません。</p>
     * <p>[履 歴] CWK2-0027FC,CWK2-0039FC 対応により追加。</p>
     */
    protected void initialize() {

        runningDialog = createRunningDialog();
        runningDialog.setBounds(ClientUtil.getCenterRectangle(runningDialog.getWidth(), runningDialog.getHeight()));
        if (runningDialog != null) {
            try {

                SwingUtilities.invokeAndWait(new Runnable() {

                    public void run() {

                        runningDialog.showDialog();
                    }
                });
            } catch (InterruptedException e) {
            } catch (InvocationTargetException e) {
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

        // CWK2-0252PT2 追加開始
        // 端末共通情報を取得
        ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
        // CWK2-0252PT2 追加終了

        try {
            // CWK2-0252PT2 削除開始
//            //端末共通情報オブジェクト
//            ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
            // CWK2-0252PT2 削除終了

            //自サイトの識別フラグを設定
            if (Integer.parseInt(clientInfo.getConnOpcKbn()) == OpsSbtCdConstants.EAST) {
                //東Ops
                reqMessage.setOpcSbtCd(OpsSbtCdConstants.EAST);
            } else if (Integer.parseInt(clientInfo.getConnOpcKbn()) == OpsSbtCdConstants.WEST) {
                //西Ops
                reqMessage.setOpcSbtCd(OpsSbtCdConstants.WEST);
            }

            //常駐パスで接続を行う
            ICsMessage csMessage = CommunicationClient.getInstance().sendReceiveByStationedPath(reqMessage);
            resMessage = (MenuIndicatorBO) csMessage;

            // II-V1-5-2 追加開始
            if (resMessage != null
                    && TermRequestLimitManager.FAILED_DIALOG_MESSAGE_ID.equals(
                                                    resMessage.getDialogMessageId())) {
                // 配信サーバの端末要求処理同時実行数制限により、
                // 処理が受付けられなかった場合の処理です。
                dialog = MonitoringDialog.createDialog(
                                            this.getParentFrame(),
                                            this.getParentFrame().getTitle(),
                                            resMessage.getOccurenceTimeStamp(),
                                            DialogConstants.BUTTON_KIND_OK,
                                            DialogConstants.MESSAGE_KIND_INFORMATION,
                                            resMessage.getDialogMessageId(),
                                            resMessage.getDialogMessage());
                return;
            }
            // II-V1-5-2 追加終了

            if (!resMessage.getProcessResult().equals(ProcessResultConstants.NORMAL)) {
                // CWK2-0252PT2 修正開始
//                //エラーログ出力
//                writeErrorLog(resMessage, null);
//                //サーバで発生したエラーダイアログ表示
//                dialog = BaseDialog.createDialog(frame,
//                                                 MenuIndicatorCL.FUNCTION_NAME,
//                                                 null,
//                                                 DialogConstants.BUTTON_KIND_OK,
//                                                 DialogConstants.MESSAGE_KIND_ERROR,
//                                                 resMessage.getDialogMessageId(),
//                                                 resMessage.getDialogMessage());
                // エラーダイアログを生成
                dialog = MonitoringDialog.createDialog(this.getParentFrame(),
                                                       this.getParentFrame().getTitle(),
                                                       null,
                                                       DialogConstants.BUTTON_KIND_OK,
                                                       DialogConstants.MESSAGE_KIND_ERROR,
                                                       resMessage.getDialogMessageId(),
                                                       resMessage.getDialogMessage());
                // CWK2-0252PT2 修正終了
            }
        } catch (ConnectException e1) {
            // CWK2-0252PT2 修正開始
//            //エラーログ出力
//            resMessage.setDialogMessageId(C_CONNECTION_ERROR);
//            writeFatalErrorLog(resMessage, e1);
//            //接続異常エラーダイアログ表示
//            dialog = BaseDialog.createDialog(frame,
//                                             MenuIndicatorCL.FUNCTION_NAME,
//                                             null,
//                                             DialogConstants.BUTTON_KIND_OK,
//                                             DialogConstants.MESSAGE_KIND_ERROR,
//                                             C_CONNECTION_ERROR,
//                                             putMessage);
            // システム異常ログを出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(this.getParentFrame().getTitle());
            logHelper.setUserId(clientInfo.getUserId());
            logHelper.setMessageId(C_CONNECTION_ERROR);
            logHelper.setMessageValues(new String[]{"端末", "配信"});
            logHelper.setException(e1);
            logHelper.writeLog();

            // エラーダイアログを生成
            dialog = MonitoringDialog.createDialog(this.getParentFrame(),
                                                   this.getParentFrame().getTitle(),
                                                   null,
                                                   DialogConstants.BUTTON_KIND_OK,
                                                   DialogConstants.MESSAGE_KIND_ERROR,
                                                   C_CONNECTION_ERROR,
                                                   new String[]{"端末", "配信"});
            // CWK2-0252PT2 修正終了
        } catch (ClientTimeoutException e2) {
            // CWK2-0252PT2 修正開始
//            //エラーログ出力
//            resMessage.setDialogMessageId(C_CONNECTION_TIMEOUT_ERROR);
//            writeFatalErrorLog(resMessage, e2);
//            //タイムアウトエラーダイアログ表示
//            dialog = BaseDialog.createDialog(frame,
//                                             MenuIndicatorCL.FUNCTION_NAME,
//                                             null,
//                                             DialogConstants.BUTTON_KIND_OK,
//                                             DialogConstants.MESSAGE_KIND_ERROR,
//                                             C_CONNECTION_TIMEOUT_ERROR,
//                                             putMessage);
            // システム異常ログを出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(this.getParentFrame().getTitle());
            logHelper.setUserId(clientInfo.getUserId());
            logHelper.setMessageId(C_CONNECTION_TIMEOUT_ERROR);
            logHelper.setMessageValues(new String[]{"端末", "配信"});
            logHelper.setException(e2);
            logHelper.writeLog();

            // エラーダイアログを生成
            dialog = MonitoringDialog.createDialog(this.getParentFrame(),
                                                   this.getParentFrame().getTitle(),
                                                   null,
                                                   DialogConstants.BUTTON_KIND_OK,
                                                   DialogConstants.MESSAGE_KIND_ERROR,
                                                   C_CONNECTION_TIMEOUT_ERROR,
                                                   new String[]{"端末", "配信"});
            // CWK2-0252PT2 修正終了
        } catch (Exception e3) {
            // CWK2-0252PT2 修正開始
//            //エラーログ出力
//            resMessage.setDialogMessageId(EXCEPTION_ERROR);
//            writeErrorLog(resMessage, e3);
//            //その他のエラーダイアログ表示
//            dialog = BaseDialog.createDialog(frame,
//                                             MenuIndicatorCL.FUNCTION_NAME,
//                                             null,
//                                             DialogConstants.BUTTON_KIND_OK,
//                                             DialogConstants.MESSAGE_KIND_ERROR,
//                                             EXCEPTION_ERROR);
            // システム異常ログを出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(this.getParentFrame().getTitle());
            logHelper.setUserId(clientInfo.getUserId());
            logHelper.setMessageId(EXCEPTION_ERROR);
            logHelper.setException(e3);
            logHelper.writeLog();

            // エラーダイアログを生成
            dialog = MonitoringDialog.createDialog(this.getParentFrame(),
                                                   this.getParentFrame().getTitle(),
                                                   null,
                                                   DialogConstants.BUTTON_KIND_OK,
                                                   DialogConstants.MESSAGE_KIND_ERROR,
                                                   EXCEPTION_ERROR);
            // CWK2-0252PT2 修正終了
        }
    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] 必要な場合のみ使用します。</p>
     * <p>[備 考] 処理中ダイアログを消去後の処理です。</p>
     */
    protected void terminate() {
        //ダイアログが存在すれば表示
        if (dialog != null) {
            // CWK2-0027FC,CWK2-0039FC 追加開始
            // 画面の中央に移動
            dialog.setBounds(ClientUtil.getCenterRectangle(dialog.getWidth(), dialog.getHeight()));
            // CWK2-0027FC,CWK2-0039FC 追加終了
            SwingUtilities.invokeLater(new Runnable() {
                public void run() {
                    dialog.showDialog();
                }
            });
        }
    }

    /**
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0252PT2 対応により削除。</p>
     * @param bo ビジネスオブジェクト
     * @param th エラーオブジェクト
     */
//    private void writeErrorLog(MenuIndicatorBO bo, Throwable th) {
//
//        //エラーログ処理
//        ErrorLogHelper logHelper = new ErrorLogHelper();
//        logHelper.setExecutorName(MenuIndicatorCL.FUNCTION_NAME);
//        logHelper.setUserId(bo.getUserId());
//        logHelper.setMessageValues(putMessage);
//        logHelper.setMessageId(bo.getDialogMessageId());
//        if (th != null) {
//            logHelper.setException(th);
//        }
//        logHelper.writeLog();
//    }

    /**
     * <p>[概 要] 異常ログ(Fatal)を出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0252PT2 対応により削除。</p>
     * @param bo ビジネスオブジェクト
     * @param th エラーオブジェクト
     */
//    private void writeFatalErrorLog(MenuIndicatorBO bo, Throwable th) {
//        //エラーログ処理
//        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
//        logHelper.setExecutorName(SetupAlarmConfirmCtrlTermCL.FUNCTION_NAME);
//        logHelper.setUserId(bo.getUserId());
//        logHelper.setMessageValues(putMessage);
//        logHelper.setMessageId(bo.getDialogMessageId());
//        if (th != null) {
//            logHelper.setException(th);
//        }
//        logHelper.writeLog();
//    }
}

/*
 * $Log: PersonalUserEntryEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */