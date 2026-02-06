package jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.setupnewequipmonitor;

import javax.swing.SwingUtilities;

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.AbstractEventThread;
import jp.co.ntt_f.ops.client.base.exception.ClientTimeoutException;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.monitoring.common.termmanage.util.TermManageUtil;
import jp.co.ntt_f.ops.client.monitoring.termmanage.setuptarget.setupalarmconfirmctrlterm.SetupAlarmConfirmCtrlTermCL;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupnewequipmonitor.SetupNewEquipMonitorBO;
// II-V1-5-2 追加行
import jp.co.ntt_f.ops.publishing.common.services.station.TermRequestLimitManager;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 新設中設備監視設定のイベント処理を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] DBアクセス時に呼ばれます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/04/04 CW22-0236SI 修正。
 *            2010/04/15 故障管理ID:0000550 対応。</p>
 *            2012/03/08 II-V1-5-2 変更</p>
 * <p>Copyright(c) 2005,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 後藤 正樹
 * @author 2007/04/04 寺下 真理子 CW22-0236SI 修正
 * @author 2010/04/15 方 頴慧 故障管理ID:0000550 修正
 * @author 林 範そく II-V1-5-2 変更
 */
public final class SetupNewEquipMonitorEventThread extends AbstractEventThread  {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupNewEquipMonitorEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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

    // 故障管理ID:0000550 追加開始
    /**
     * データ反映中の処理中断時に出力する画面用のメッセージIDです。
     */
    private static final String CANCEL_FOR_DATA_REFLECT = "CB08006";
    // 故障管理ID:0000550 追加終了

    /**
     * 出力メッセージ埋め込み文字です。
     */
    private static final String[] PUT_MESSAGE = {"端末", "配信サーバ"};

    /**
     * リクエスト用ビジネスオブジェクトです。
     */
    private SetupNewEquipMonitorBO reqMessage = null;

    /**
     * レスポンス用ビジネスオブジェクトです。
     */
    private SetupNewEquipMonitorBO resMessage = null;

    /**
     * ピンポイント設定画面のオブジェクトです。
     */
    private SetupNewEquipMonitorCL frame = null;

    /**
     * ダイアログです。
     */
    private BaseDialog dialog = null;

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SetupNewEquipMonitorEventThread.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentFrame 処理中ダイアログの親フレーム
     * @param message CS間メッセージ(ビジネスオブジェクト)
     */
    protected SetupNewEquipMonitorEventThread(AbstractFrame parentFrame,
                                         SetupNewEquipMonitorBO message
                                         ) {
        super(parentFrame);
        this.frame = (SetupNewEquipMonitorCL)parentFrame;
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
            int reverseFlg      = NullValueConstants.INT_NULL;

            //自センタの識別フラグを設定
            if (Integer.parseInt(clientInfo.getConnOpcKbn()) == OpsSbtCdConstants.EAST) {
                //東Ops
                reqMessage.setOpcSbtCd(OpsSbtCdConstants.EAST);
                reverseFlg = OpsSbtCdConstants.WEST;
            } else if (Integer.parseInt(clientInfo.getConnOpcKbn()) == OpsSbtCdConstants.WEST) {
                //西Ops
                reqMessage.setOpcSbtCd(OpsSbtCdConstants.WEST);
                reverseFlg = OpsSbtCdConstants.EAST;
            }

            //送信元情報を設定する
            reqMessage.setSenderFunctionId(SetupNewEquipMonitorCL.FUNCTION_ID);
            reqMessage.setSenderFunctionName(SetupNewEquipMonitorCL.FUNCTION_NAME);

            //常駐パスで接続を行う
            ICsMessage csMessage = CommunicationClient.getInstance().sendReceiveByStationedPath(reqMessage);
            resMessage = (SetupNewEquipMonitorBO) csMessage;

            // 故障管理ID:0000550 追加開始
            if (SetupNewEquipMonitorCL.MESSAGE_ID.equals(resMessage.getMessageId())
                    && ProcessResultConstants.NORMAL.equals(resMessage.getProcessResult())
                    && CANCEL_FOR_DATA_REFLECT.equals(resMessage.getDialogMessageId())) {
                //サーバで発生した案内ダイアログ表示
                dialog = BaseDialog.createDialog(
                        frame,
                        SetupNewEquipMonitorCL.FUNCTION_NAME,
                        null,
                        DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_INFORMATION,
                        resMessage.getDialogMessageId(),
                        resMessage.getDialogMessage());
                return;
            }
            // 故障管理ID:0000550 追加終了

            if (
                //初期ロードの投げ直しを行う
                    resMessage.getProcessResult().equals(ProcessResultConstants.NORMAL)
                 && resMessage.getProcessId().equals("ent")
                 && resMessage.getMessageId().equals(SetupNewEquipMonitorCL.MESSAGE_ID)
                 && clientInfo.isAllAreasClient()
                 && resMessage.getCalledProcessId() != SetupNewEquipMonitorBO.STTN_MONITOR_TERM
                 && TermManageUtil.getUpdOperation(clientInfo.getUserKbnCd())
                     == GekijinFlgConstants.USUALLY_OPERATION
                 ) {
                //通常運用時に対向センタに初期ロードを起動
                resMessage.setProcessId("initLoad");
                resMessage.setOpcSbtCd(reverseFlg);
                csMessage  = CommunicationClient.getInstance().sendReceiveByTempraryPathToPublishing(resMessage);
                resMessage = (SetupNewEquipMonitorBO) csMessage;
                resMessage.setProcessId("ent");

              }
            if (
                  resMessage.getMessageId().equals(SetupNewEquipMonitorCL.MESSAGE_ID)
                  && resMessage.getProcessResult().equals(ProcessResultConstants.NORMAL)
               ) {
                if (resMessage.getProcessId().equals("ent")) {
                    dialog = BaseDialog.createDialog(
                            frame,
                            SetupNewEquipMonitorCL.FUNCTION_NAME,
                            (String)null,
                            DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_INFORMATION,
                            "CB08002"
                         );
                }

                //自画面宛ての電文かつ正常終了の場合、親画面に反映
                //CW22-0236SI 修正開始
                //frame.executeInfoDisp(resMessage);
                String dialogMessageId = frame.executeInfoDisp(resMessage);
                if (dialogMessageId != null) {
                    String[]  dialogMessage = null;
                    dialog = BaseDialog.createDialog(
                            frame,
                            SetupNewEquipMonitorCL.FUNCTION_NAME,
                            (String)null,
                            DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_INFORMATION,
                            dialogMessageId,
                            dialogMessage
                         );
                }
                //CW22-0236SI 修正終了

            // II-V1-5-2 追加開始
            } else if (resMessage != null
                    && TermRequestLimitManager.FAILED_DIALOG_MESSAGE_ID.equals(
                                                    resMessage.getDialogMessageId())) {
                // 配信サーバの端末要求処理同時実行数制限により、
                // 処理が受付けられなかった場合の処理です。
                dialog = BaseDialog.createDialog(
                                                frame,
                                                SetupNewEquipMonitorCL.FUNCTION_NAME,
                                                resMessage.getOccurenceTimeStamp(),
                                                DialogConstants.BUTTON_KIND_OK,
                                                DialogConstants.MESSAGE_KIND_INFORMATION,
                                                resMessage.getDialogMessageId(),
                                                resMessage.getDialogMessage());

                if ("init".equals(resMessage.getProcessId())) {
                    // 画面の非活性制御を行います。
                    frame.setErrorEnabled();
                    // 画面情報をクリアします。
                    frame.frameClear();
                }
            // II-V1-5-2 追加終了

            } else {
                //エラーログ出力
                writeErrorLog(resMessage, null);

                //サーバで発生したエラーダイアログ表示
                dialog = BaseDialog.createDialog(
                                                   frame,
                                                   SetupNewEquipMonitorCL.FUNCTION_NAME,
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
                                               SetupNewEquipMonitorCL.FUNCTION_NAME,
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
                                               SetupNewEquipMonitorCL.FUNCTION_NAME,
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
                                               SetupNewEquipMonitorCL.FUNCTION_NAME,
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
    private void writeErrorLog(SetupNewEquipMonitorBO bo, Throwable th) {
        //エラーログ処理
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(SetupNewEquipMonitorCL.FUNCTION_ID);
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
     private void writeFatalErrorLog(SetupNewEquipMonitorBO bo, Throwable th) {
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
 * $Log: SetupNewEquipMonitorEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */