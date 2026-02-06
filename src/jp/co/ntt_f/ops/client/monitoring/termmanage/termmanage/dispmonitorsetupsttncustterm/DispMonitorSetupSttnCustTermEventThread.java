
package jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.dispmonitorsetupsttncustterm;

import javax.swing.SwingUtilities;

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.AbstractEventThread;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.exception.ClientTimeoutException;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.monitoring.termmanage.alarmpublishing.publishingconnect.PublishingConnect;
import jp.co.ntt_f.ops.client.monitoring.termmanage.setuptarget.setupalarmconfirmctrlterm.SetupAlarmConfirmCtrlTermCL;
import jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.dispmonitorsttnmonitorterm.DispMonitorSttnMonitorTermCL;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.dispmonitorsetupsttncustterm.DispMonitorSetupSttnCustTermBO;
//II-VI-5-2 追加行
import jp.co.ntt_f.ops.publishing.common.services.station.TermRequestLimitManager;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 監視設定状況表示（お客様端末）機能のイベント処理を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] DBアクセス時に呼ばれます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <p>[履 歴] 2012/03/08 II-V1-5-2 変更</p>
 * <p>Copyright(c) 2005, 2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 八木橋 学
 * @author 2012/03/08 林 範そく II-V1-5-2 変更
 * @see AbstractEventThread
 */
public final class DispMonitorSetupSttnCustTermEventThread extends
        AbstractEventThread {


    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DispMonitorSetupSttnCustTermEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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

    /**
     * 出力メッセージ埋め込み文字です。
     */
    private static final String[] PUT_MESSAGE = {"端末", "配信サーバ"};

    /**
     * リクエスト用ビジネスオブジェクトです。
     */
    private DispMonitorSetupSttnCustTermBO reqMessage = null;

    /**
     * レスポンス用ビジネスオブジェクトです。
     */
    private DispMonitorSetupSttnCustTermBO resMessage = null;

    /**
     * 監視区域設定画面のオブジェクトです。
     */
    private DispMonitorSetupSttnCustTermCL frame = null;

    /**
     * ダイアログです。
     */
    private BaseDialog dialog = null;

    /**
     * 統制排他制御開放エラー時のダイアログです。
     */
    private BaseDialog dialogEx = null;

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(DispMonitorSetupSttnCustTermEventThread.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentFrame 処理中ダイアログの親フレームです。
     * @param message 処理IDとCS間パラメータを保持したデータです。
     */
    public DispMonitorSetupSttnCustTermEventThread(AbstractFrame parentFrame,
                                                    DispMonitorSetupSttnCustTermBO message) {
        super(parentFrame);
        this.frame = (DispMonitorSetupSttnCustTermCL)parentFrame;
        this.reqMessage = message;
        this.resMessage = message;
    }

    /**
     * <p>[概 要] イベント処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[履 歴] 2012/03/08 II-V1-5-2 変更</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void action() {

        try {
            //常駐パスで接続を行う
            //端末共通情報オブジェクト
            ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();

            //自センタの識別フラグを電文に設定
            if (Integer.parseInt(clientInfo.getConnOpcKbn()) == OpsSbtCdConstants.EAST) {
                //東Ops
                reqMessage.setOpcSbtCd(OpsSbtCdConstants.EAST);
            } else if (Integer.parseInt(clientInfo.getConnOpcKbn()) == OpsSbtCdConstants.WEST) {
                //西Ops
                reqMessage.setOpcSbtCd(OpsSbtCdConstants.WEST);
            }

            // 送信元情報を設定する
            reqMessage.setSenderFunctionId(DispMonitorSetupSttnCustTermCL.FUNCTION_ID);
            reqMessage.setSenderFunctionName(DispMonitorSetupSttnCustTermCL.FUNCTION_NAME);

            // 常駐パスを使用して接続する
            ICsMessage csMessage = CommunicationClient.getInstance().sendReceiveByStationedPath(reqMessage);
            this.resMessage = (DispMonitorSetupSttnCustTermBO) csMessage;

            if (resMessage.getMessageId().equals(DispMonitorSetupSttnCustTermCL.MESSAGE_ID)
                    && resMessage.getProcessResult().equals(ProcessResultConstants.NORMAL)) {
                if (resMessage.isExclusiveFlg()
                        && resMessage.getProcessId().equals(DispMonitorSetupSttnCustTermCL.INIT_PROCESS_ID)) {
                    //他の統制排他機能が利用している旨を表示するダイアログを表示する
                    dialog = BaseDialog.createDialog(
                            frame,
                            DispMonitorSetupSttnCustTermCL.FUNCTION_NAME,
                            (String)null,
                            DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_WARNING,
                            "CB01002"
                         );
                }

                if (resMessage.getProcessId().equals(DispMonitorSetupSttnCustTermCL.UPD_FLG)) {
                    //終了処理の場合は処理中ダイアログが消去されてから親画面を破棄する
                    SwingUtilities.invokeLater(new Runnable() {
                        public void run() {
                            frame.frameDispose();
                        }
                    });
                } else {
                    //自画面宛ての電文かつ正常終了の場合、親画面に反映
                    frame.executeInfoDisp(resMessage);
                }

            // II-V1-5-2 追加開始
            } else if (resMessage != null
                    && TermRequestLimitManager.FAILED_DIALOG_MESSAGE_ID.equals(
                                                    resMessage.getDialogMessageId())) {
                // 配信接続要求処理よりインスタンスを破棄する。
                PublishingConnect.getInstance().setDispMonitorSetupSttnCustTermCL(null);

                // 配信サーバの端末要求処理同時実行数制限により、
                // 処理が受付けられなかった場合の処理です。
                dialog = BaseDialog.createDialog(
                                            frame,
                                            DispMonitorSetupSttnCustTermCL.FUNCTION_NAME,
                                            resMessage.getOccurenceTimeStamp(),
                                            DialogConstants.BUTTON_KIND_OK,
                                            DialogConstants.MESSAGE_KIND_INFORMATION,
                                            resMessage.getDialogMessageId(),
                                            resMessage.getDialogMessage());

                if (DispMonitorSetupSttnCustTermCL.INIT_PROCESS_ID.equals(
                                                        resMessage.getProcessId())) {
                    // 画面の非活性制御を行います。
                    frame.setErrorEnabled();
                    // 画面情報をクリアします。
                    frame.frameClear();
                }
            // II-V1-5-2 追加終了

            } else {
                //配信接続要求処理よりインスタンスを破棄する。
                PublishingConnect.getInstance().setDispMonitorSetupSttnCustTermCL(null);

                //サーバで発生したエラーダイアログ表示
                frame.setBtnDisable();
                dialog = BaseDialog.createDialog(
                                                   frame,
                                                   DispMonitorSetupSttnCustTermCL.FUNCTION_NAME,
                                                   (String)null,
                                                   DialogConstants.BUTTON_KIND_OK,
                                                   DialogConstants.MESSAGE_KIND_ERROR,
                                                   resMessage.getDialogMessageId(),
                                                   resMessage.getDialogMessage()
                                                );

                //エラーログ出力
                writeErrorLog(resMessage, null);
            }
        } catch (ConnectException e1) {
            //エラーログ出力
            resMessage.setDialogMessageId(C_CONNECTION_ERROR);
            writeFatalErrorLog(resMessage, e1);
            //配信接続要求処理よりインスタンスを破棄する。
            PublishingConnect.getInstance().setDispMonitorSetupSttnCustTermCL(null);

            //接続異常エラーダイアログ表示
            frame.setBtnDisable();
            dialog = BaseDialog.createDialog(
                                               frame,
                                               DispMonitorSetupSttnCustTermCL.FUNCTION_NAME,
                                               (String)null,
                                               DialogConstants.BUTTON_KIND_OK,
                                               DialogConstants.MESSAGE_KIND_ERROR,
                                               C_CONNECTION_ERROR,
                                               PUT_MESSAGE
                                            );

            if (reqMessage.getProcessId().equals(DispMonitorSetupSttnCustTermCL.UPD_FLG)) {
                //統制排他開放エラーだった場合のダイアログを生成
                dialogEx = BaseDialog.createDialog(
                        frame,
                        DispMonitorSttnMonitorTermCL.FUNCTION_NAME,
                        (String)null,
                        DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_WARNING,
                        "CB10002"
                );
            }
        } catch (ClientTimeoutException e2) {
            //エラーログ出力
            resMessage.setDialogMessageId(C_CONNECTION_TIMEOUT_ERROR);
            writeFatalErrorLog(resMessage, e2);
            //配信接続要求処理よりインスタンスを破棄する。
            PublishingConnect.getInstance().setDispMonitorSetupSttnCustTermCL(null);

            //タイムアウトエラーダイアログ表示
            frame.setBtnDisable();
            dialog = BaseDialog.createDialog(
                                               frame,
                                               DispMonitorSetupSttnCustTermCL.FUNCTION_NAME,
                                               (String)null,
                                               DialogConstants.BUTTON_KIND_OK,
                                               DialogConstants.MESSAGE_KIND_ERROR,
                                               C_CONNECTION_TIMEOUT_ERROR,
                                               PUT_MESSAGE
                                            );


            if (reqMessage.getProcessId().equals(DispMonitorSetupSttnCustTermCL.UPD_FLG)) {
                //統制排他開放エラーだった場合のダイアログを生成
                dialogEx = BaseDialog.createDialog(
                        frame,
                        DispMonitorSttnMonitorTermCL.FUNCTION_NAME,
                        (String)null,
                        DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_WARNING,
                        "CB10002"
                );
            }
        } catch (Exception e3) {
            //エラーログ出力
            resMessage.setDialogMessageId(EXCEPTION_ERROR);
            writeErrorLog(resMessage, e3);
            //配信接続要求処理よりインスタンスを破棄する。
            PublishingConnect.getInstance().setDispMonitorSetupSttnCustTermCL(null);

            //その他のエラーダイアログ表示
            frame.setBtnDisable();
            dialog = BaseDialog.createDialog(
                                               frame,
                                               DispMonitorSetupSttnCustTermCL.FUNCTION_NAME,
                                               null,
                                               DialogConstants.BUTTON_KIND_OK,
                                               DialogConstants.MESSAGE_KIND_ERROR,
                                               EXCEPTION_ERROR
                                            );

            if (reqMessage.getProcessId().equals(DispMonitorSetupSttnCustTermCL.UPD_FLG)) {
                //統制排他開放エラーだった場合のダイアログを生成
                dialogEx = BaseDialog.createDialog(
                        frame,
                        DispMonitorSttnMonitorTermCL.FUNCTION_NAME,
                        (String)null,
                        DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_WARNING,
                        "CB10002"
                );
            }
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
     * @param bo ビジネスオブジェクト
     * @param th エラーオブジェクト
     */
    private void writeErrorLog(DispMonitorSetupSttnCustTermBO bo, Throwable th) {

        //エラーログ処理
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(DispMonitorSetupSttnCustTermCL.FUNCTION_ID);
        logHelper.setUserId(bo.getPersonalUserId());
        logHelper.setMessageValues(PUT_MESSAGE);
        logHelper.setMessageId(bo.getDialogMessageId());
        if (th != null) {
           logHelper.setException(th);
        }
        logHelper.writeLog();

        frame.setErrorEnabled();     //画面を非活性制御する
        frame.frameClear();          //画面情報をクリアする
    }

     /**
      * <p>[概 要] 異常ログ(Fatal)を出力します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @param bo ビジネスオブジェクト
      * @param th エラーオブジェクト
      */
     private void writeFatalErrorLog(DispMonitorSetupSttnCustTermBO bo, Throwable th) {
         //エラーログ処理
         FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
         logHelper.setExecutorName(SetupAlarmConfirmCtrlTermCL.FUNCTION_NAME);
         logHelper.setUserId(bo.getPersonalUserId());
         logHelper.setMessageValues(PUT_MESSAGE);
         logHelper.setMessageId(bo.getDialogMessageId());
         if (th != null) {
             logHelper.setException(th);
         }
         logHelper.writeLog();

         frame.setErrorEnabled();     //画面を非活性制御する
         frame.frameClear();          //画面情報をクリアする
     }

    /**
     * <p>[概 要] ダイアログのボタン押下結果を受け取るメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void receiveDialogExAns() {
        if (dialogEx != null) {
            //統制排他制御開放エラーのダイアログ表示
            if (dialogEx.isShowing()) {
                frame.frameDispose();
            } else {
                SwingUtilities.invokeLater(new Runnable() {
                    public void run() {
                        dialogEx.setModal(true);
                        dialogEx.showDialog();
                    }
                });
            }
        }
    }
}

/*
 * $Log: DispMonitorSetupSttnCustTermEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */