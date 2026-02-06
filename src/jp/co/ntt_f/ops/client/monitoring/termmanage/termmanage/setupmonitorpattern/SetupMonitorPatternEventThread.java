package jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.setupmonitorpattern;

import javax.swing.SwingUtilities;

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.client.base.control.AbstractEventThread;
import jp.co.ntt_f.ops.client.base.exception.ClientTimeoutException;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.monitoring.termmanage.setuptarget.setupalarmconfirmctrlterm.SetupAlarmConfirmCtrlTermCL;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupmonitorpattern.SetupMonitorPatternBO;
//II-V1-5-2 追加行
import jp.co.ntt_f.ops.publishing.common.services.station.TermRequestLimitManager;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;


/**
 * <p>[概 要] 監視パターン設定のイベント処理を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] DBアクセス時に呼ばれます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/20 CWK2-0094FC 対応。</p>
 * <p>[履 歴] 2012/03/08 II-V1-5-2 変更</p>
 * <p>Copyright(c) 2005,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 木下 章子
 * @author 2006/04/20 上間 祐芳 CWK2-0094FC 初期表示時に運用中のパターンを選択状態にして表示。
 * @author 林 範そく II-V1-5-2 変更
 */
public final class SetupMonitorPatternEventThread extends AbstractEventThread  {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupMonitorPatternEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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
    private SetupMonitorPatternBO reqMessage = null;

    /**
     * レスポンス用ビジネスオブジェクトです。
     */
    private SetupMonitorPatternBO resMessage = null;

    /**
     * 監視区域設定画面のオブジェクトです。
     */
    private SetupMonitorPatternCL frame = null;

    /**
     * ダイアログです。
     */
    private BaseDialog dialog = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentFrame 処理中ダイアログの親フレーム
     * @param message 電文メッセージ
     */
    protected SetupMonitorPatternEventThread(AbstractFrame parentFrame,
                                             SetupMonitorPatternBO message
                                             ) {
        super(parentFrame);
        this.frame = (SetupMonitorPatternCL)parentFrame;
        this.reqMessage = message;
        this.resMessage = message;
    }

    // CWK2-0094FC 追加開始
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentFrame 処理中ダイアログの親フレーム
     * @param message 電文メッセージ
     * @param newDialogVisibleFlag 処理中ダイアログを表示するかどうかのフラグ
     */
    protected SetupMonitorPatternEventThread(AbstractFrame parentFrame,
                                             SetupMonitorPatternBO message,
                                             boolean newDialogVisibleFlag) {
        super(parentFrame, newDialogVisibleFlag);
        this.frame = (SetupMonitorPatternCL)parentFrame;
        this.reqMessage = message;
        this.resMessage = message;
    }
    // CWK2-0094FC 追加終了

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
            reqMessage.setSenderFunctionId(SetupMonitorPatternCL.FUNCTION_ID);
            reqMessage.setSenderFunctionName(SetupMonitorPatternCL.FUNCTION_NAME);

            //常駐パスで接続を行う
            ICsMessage csMessage = CommunicationClient.getInstance().sendReceiveByStationedPath(reqMessage);
            resMessage = (SetupMonitorPatternBO) csMessage;

            if (
                  resMessage.getMessageId().equals(SetupMonitorPatternCL.MESSAGE_ID)
                  && resMessage.getProcessResult().equals(ProcessResultConstants.NORMAL)
               ) {
                if (resMessage.getProcessId().equals("del")) {
                    dialog = BaseDialog.createDialog(
                            frame,
                            SetupMonitorPatternCL.FUNCTION_NAME,
                            (String)null,
                            DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_INFORMATION,
                            "CB09005"
                         );
                } else if (resMessage.getProcessId().equals("updNm")) {
                    dialog = BaseDialog.createDialog(
                            frame,
                            SetupMonitorPatternCL.FUNCTION_NAME,
                            (String)null,
                            DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_INFORMATION,
                            "CB09006"
                         );
                } else if (resMessage.getProcessId().equals("cngPtn")) {
                    dialog = BaseDialog.createDialog(
                            frame,
                            SetupMonitorPatternCL.FUNCTION_NAME,
                            (String)null,
                            DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_INFORMATION,
                            "CB09008"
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
                                                SetupMonitorPatternCL.FUNCTION_NAME,
                                                resMessage.getOccurenceTimeStamp(),
                                                DialogConstants.BUTTON_KIND_OK,
                                                DialogConstants.MESSAGE_KIND_INFORMATION,
                                                resMessage.getDialogMessageId(),
                                                resMessage.getDialogMessage());

                if ("init".equals(resMessage.getProcessId())) {
                    // 画面情報をクリアします。
                    frame.frameClear();
                } else if ("updNm".equals(resMessage.getProcessId())) {
                    // パターン名変更ダイアログを表示します。
                    frame.showPatternNameDialog();
                }
            // II-V1-5-2 追加終了

            } else {
                //エラーログ出力
                writeErrorLog(resMessage, null);
                //サーバで発生したエラーダイアログ表示
                dialog = BaseDialog.createDialog(
                                                   frame,
                                                   SetupMonitorPatternCL.FUNCTION_NAME,
                                                   (String)null,
                                                   DialogConstants.BUTTON_KIND_OK,
                                                   DialogConstants.MESSAGE_KIND_ERROR,
                                                   resMessage.getDialogMessageId(),
                                                   resMessage.getDialogMessage()
                                                );
            }

        } catch (ConnectException e1) {
            resMessage.setDialogMessageId(C_CONNECTION_ERROR);
            //エラーログ出力
            writeFatalErrorLog(resMessage, e1);
            //接続異常エラーダイアログ表示
            dialog = BaseDialog.createDialog(
                                               frame,
                                               SetupMonitorPatternCL.FUNCTION_NAME,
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
                                               SetupMonitorPatternCL.FUNCTION_NAME,
                                               (String)null,
                                               DialogConstants.BUTTON_KIND_OK,
                                               DialogConstants.MESSAGE_KIND_ERROR,
                                               C_CONNECTION_TIMEOUT_ERROR,
                                               PUT_MESSAGE
                                            );

        } catch (Exception e3) {
            resMessage.setDialogMessageId(EXCEPTION_ERROR);
            //エラーログ出力
            writeErrorLog(resMessage, e3);
            //その他のエラーダイアログ表示
            dialog = BaseDialog.createDialog(
                                               frame,
                                               SetupMonitorPatternCL.FUNCTION_NAME,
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
    private void writeErrorLog(SetupMonitorPatternBO bo, Throwable th) {
        //エラーログ処理
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(SetupMonitorPatternCL.FUNCTION_ID);
        logHelper.setUserId(bo.getPersonalUserId());
        logHelper.setMessageValues(PUT_MESSAGE);
        logHelper.setMessageId(bo.getMessageId());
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
    private void writeFatalErrorLog(SetupMonitorPatternBO bo, Throwable th) {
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
 * $Log: SetupMonitorPatternEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
