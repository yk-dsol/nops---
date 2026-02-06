package jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.entrymonitorterm;

import javax.swing.SwingUtilities;

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.client.base.control.AbstractEventThread;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.exception.ClientTimeoutException;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.monitoring.termmanage.setuptarget.setupalarmconfirmctrlterm.SetupAlarmConfirmCtrlTermCL;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.entrymonitorterm.EntryMonitorTermBO;
//II-V1-5-2 追加行
import jp.co.ntt_f.ops.publishing.common.services.station.TermRequestLimitManager;

/**
 * <p>[概 要] 監視端末登録機能のイベント処理を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] DBアクセス時に呼ばれます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <p>[履 歴] 2012/03/08 II-V1-5-2 変更</p>
 * <p>Copyright(c) 2005, 2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 服部 真一
 * @author 林 範そく II-V1-5-2 変更
 */
public final class EntryMonitorTermEventThread extends AbstractEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EntryMonitorTermEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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
    private EntryMonitorTermBO reqMessage = null;

    /**
     * レスポンス用ビジネスオブジェクトです。
     */
    private EntryMonitorTermBO resMessage = null;

    /**
     * 監視区域設定画面のオブジェクトです。
     */
    private EntryMonitorTermCL frame = null;

    /**
     * ダイアログです。
     */
    private BaseDialog dialog = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentFrame 処理中ダイアログの親フレーム
     * @param message ビジネスオブジェクト
     */
    protected EntryMonitorTermEventThread(
                                            AbstractFrame parentFrame,
                                            EntryMonitorTermBO message
                                           ) {
        super(parentFrame);
        this.frame = (EntryMonitorTermCL)parentFrame;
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
            //端末共通情報オブジェクト
            ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();

            //自センタの識別フラグを設定
            if (Integer.parseInt(clientInfo.getConnOpcKbn()) == OpsSbtCdConstants.EAST) {
                //東Ops
                reqMessage.setOpcSbtCd(OpsSbtCdConstants.EAST);
            } else if (Integer.parseInt(clientInfo.getConnOpcKbn()) == OpsSbtCdConstants.WEST) {
                //西Ops
                reqMessage.setOpcSbtCd(OpsSbtCdConstants.WEST);
            }

            //送信元情報を設定する
            reqMessage.setSenderFunctionId(EntryMonitorTermCL.FUNCTION_ID);
            reqMessage.setSenderFunctionName(EntryMonitorTermCL.FUNCTION_NAME);

            //常駐パスで接続を行う
            ICsMessage csMessage = CommunicationClient.getInstance().sendReceiveByStationedPath(reqMessage);
            resMessage = (EntryMonitorTermBO) csMessage;

            if (
                  resMessage.getMessageId().equals(EntryMonitorTermCL.MESSAGE_ID)
               && resMessage.getProcessResult().equals(ProcessResultConstants.NORMAL)
               ) {
                // ダイアログメッセージ設定
                String[] dialogMessage = new String[1];

                if (resMessage.getProcessId().equals("ent")) {
                    dialogMessage[0] = frame.termTextField.getText();
                    dialog = BaseDialog.createDialog(
                            frame,
                            EntryMonitorTermCL.FUNCTION_NAME,
                            (String)null,
                            DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_INFORMATION,
                            "CB03010",
                            dialogMessage
                         );
                } else if (resMessage.getProcessId().equals("updKd")
                                 && resMessage.getCheckAreaFlg() == EntryMonitorTermBO.SET_CHECK_AERA_OFF) {
                    dialog = BaseDialog.createDialog(
                            frame,
                            EntryMonitorTermCL.FUNCTION_NAME,
                            (String)null,
                            DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_INFORMATION,
                            "CB03009"
                         );
                } else if (resMessage.getProcessId().equals("updNm")) {
                    dialog = BaseDialog.createDialog(
                            frame,
                            EntryMonitorTermCL.FUNCTION_NAME,
                            (String)null,
                            DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_INFORMATION,
                            "CB03008"
                         );
                } else if (resMessage.getProcessId().equals("del")
                            && (resMessage.getCheckAreaFlg() == EntryMonitorTermBO.SET_CHECK_AERA_OFF
                            ||  resMessage.getCheckAreaFlg() == EntryMonitorTermBO.SET_CHECK_AERA_ON
                            &&  resMessage.getAreaListCount() == 0)) {
                    dialogMessage[0] = frame.termName;

                    dialog = BaseDialog.createDialog(
                            frame,
                            EntryMonitorTermCL.FUNCTION_NAME,
                            (String)null,
                            DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_INFORMATION,
                            "CB03007",
                            dialogMessage
                         );
                } else if (resMessage.getProcessId().equals("updKd")
                        && EntryMonitorTermBO.SET_CHECK_AERA_ON == resMessage.getCheckAreaFlg()
                        && resMessage.getAreaListCount() != 0) {
                    frame.dialogProcessKind = "updKdChk";
                    dialog = BaseDialog.createDialog(
                            frame,
                            EntryMonitorTermCL.FUNCTION_NAME,
                            (String)null,
                            DialogConstants.BUTTON_KIND_YESNO,
                            DialogConstants.MESSAGE_KIND_WARNING,
                            resMessage.getChkMessageId()
                         );
                } else if (resMessage.getProcessId().equals("del")
                        && EntryMonitorTermBO.SET_CHECK_AERA_ON == resMessage.getCheckAreaFlg()
                        && resMessage.getAreaListCount() != 0) {
                    frame.dialogProcessKind = "delChk";
                    dialog = BaseDialog.createDialog(
                            frame,
                            EntryMonitorTermCL.FUNCTION_NAME,
                            (String)null,
                            DialogConstants.BUTTON_KIND_YESNO,
                            DialogConstants.MESSAGE_KIND_WARNING,
                            resMessage.getChkMessageId()
                         );
                }

                //自画面宛ての電文かつ正常終了の場合、親画面に反映
                frame.executeInfoDisp(resMessage);

            // II-V1-5-2 追加開始
            } else if (resMessage != null
                    && TermRequestLimitManager.FAILED_DIALOG_MESSAGE_ID.equals(
                                                    resMessage.getDialogMessageId())) {
                // 配信サーバの端末要求処理同時実行数制限により、
                // 処理が受付けられなかった場合の処理です。
                dialog = BaseDialog.createDialog(
                                                frame,
                                                EntryMonitorTermCL.FUNCTION_NAME,
                                                resMessage.getOccurenceTimeStamp(),
                                                DialogConstants.BUTTON_KIND_OK,
                                                DialogConstants.MESSAGE_KIND_INFORMATION,
                                                resMessage.getDialogMessageId(),
                                                resMessage.getDialogMessage());

                if ("init".equals(resMessage.getProcessId())) {
                    // 画面の非活性制御を行います。
                    frame.setComponentEnabled(false);
                    // 画面情報をクリアします。
                    frame.frameClear();
                } else if ("updKd".equals(resMessage.getProcessId())) {
                    // 監視端末種別変更ダイアログを表示します。
                    frame.showMonitorDialog();
                } else if ("updNm".equals(resMessage.getProcessId())) {
                    // 端末名変更ダイアログを表示します。
                    frame.showTermNameDialog();
                }
            // II-V1-5-2 追加終了

            } else {
                // メッセージ種別
                int massageKind = DialogConstants.MESSAGE_KIND_ERROR;

                if (resMessage.getDialogMessageId().equals("CB03002")
                        || resMessage.getDialogMessageId().equals("CB03003")
                        || resMessage.getDialogMessageId().equals("CB03017")) {
                    massageKind = DialogConstants.MESSAGE_KIND_WARNING;
                } else {
                    //エラーログ出力
                    writeErrorLog(resMessage, null);
                }

                //サーバで発生したエラーダイアログ表示
                dialog = BaseDialog.createDialog(
                                                   frame,
                                                   EntryMonitorTermCL.FUNCTION_NAME,
                                                   (String)null,
                                                   DialogConstants.BUTTON_KIND_OK,
                                                   massageKind,
                                                   resMessage.getDialogMessageId(),
                                                   resMessage.getDialogMessage()
                                                );
            }

        } catch (ConnectException e1) {
            //エラーログ出力
            resMessage.setDialogMessageId(C_CONNECTION_ERROR);
            writeFatalErrorLog(resMessage, e1);
            //接続異常エラーダイアログ表示
            dialog = BaseDialog.createDialog(
                                               frame,
                                               EntryMonitorTermCL.FUNCTION_NAME,
                                               (String)null,
                                               DialogConstants.BUTTON_KIND_OK,
                                               DialogConstants.MESSAGE_KIND_ERROR,
                                               C_CONNECTION_ERROR,
                                               PUT_MESSAGE
                                            );

        } catch (ClientTimeoutException e2) {
            resMessage.setDialogMessageId(C_CONNECTION_TIMEOUT_ERROR);
            //エラーログ出力
            writeFatalErrorLog(resMessage, e2);
            //タイムアウトエラーダイアログ表示
            dialog = BaseDialog.createDialog(
                                               frame,
                                               EntryMonitorTermCL.FUNCTION_NAME,
                                               (String)null,
                                               DialogConstants.BUTTON_KIND_OK,
                                               DialogConstants.MESSAGE_KIND_ERROR,
                                               C_CONNECTION_TIMEOUT_ERROR,
                                               PUT_MESSAGE
                                            );
        } catch (Exception e3) {
            //エラーログ出力
            writeErrorLog(resMessage, e3);
            resMessage.setDialogMessageId(EXCEPTION_ERROR);
            //その他のエラーダイアログ表示
            dialog = BaseDialog.createDialog(
                                               frame,
                                               EntryMonitorTermCL.FUNCTION_NAME,
                                               null,
                                               DialogConstants.BUTTON_KIND_OK,
                                               DialogConstants.MESSAGE_KIND_ERROR,
                                               EXCEPTION_ERROR
                                            );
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
    private void writeErrorLog(EntryMonitorTermBO bo, Throwable th) {
        //エラーログ処理
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(EntryMonitorTermCL.FUNCTION_NAME);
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
    private void writeFatalErrorLog(EntryMonitorTermBO bo, Throwable th) {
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
}

/*
 * $Log: EntryMonitorTermEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
