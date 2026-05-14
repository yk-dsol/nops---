package jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.entrycustterm;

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
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.entrycustterm.EntryCustTermBO;
//II-V1-5-2 追加行
import jp.co.ntt_f.ops.publishing.common.services.station.TermRequestLimitManager;

/**
 * <p>[概 要] お客様端末登録機能のイベント処理を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] DBアクセス時に呼ばれます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2010/04/15 故障管理ID:0000550 対応。</p>
 * <p>[履 歴] 2012/03/08 II-V1-5-2 変更
 *            2026/03/16 IV-V1-2-1 削除。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 服部 真一
 * @author 2010/04/15 方 頴慧 故障管理ID:0000550 修正
 * @author 林 範そく II-V1-5-2 変更
 * @author 2026/03/16 彭 淮靖 IV-V1-2-1 削除
 */
public final class EntryCustTermEventThread extends AbstractEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EntryCustTermEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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
    private static final String CANCEL_UPD_FOR_DATA_REFLECT = "CB11012";

    /**
     * データ反映中の処理中断時に出力する画面用のメッセージIDです。
     */
    private static final String CANCEL_DEL_FOR_DATA_REFLECT = "CB11013";
    // 故障管理ID:0000550 追加終了

    /**
     * 出力メッセージ埋め込み文字です。
     */
    private static final String[] PUT_MESSAGE = {"端末", "配信サーバ"};

    /**
     * リクエスト用ビジネスオブジェクトです。
     */
    private EntryCustTermBO reqMessage = null;

    /**
     * レスポンス用ビジネスオブジェクトです。
     */
    private EntryCustTermBO resMessage = null;

    /**
     * 監視区域設定画面のオブジェクトです。
     */
    private EntryCustTermCL frame = null;

    /**
     * ダイアログです。
     */
    private BaseDialog dialog = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentFrame 処理中ダイアログの親フレーム
     * @param message message
     */
    public EntryCustTermEventThread(
                                    AbstractFrame parentFrame,
                                    EntryCustTermBO message) {
        super(parentFrame);
        this.frame = (EntryCustTermCL)parentFrame;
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
        // IV-V1-2-1 削除開始
        // try {
        //     //端末共通情報オブジェクト
        //     ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
        //
        //     //自センタの識別フラグを設定
        //     if (Integer.parseInt(clientInfo.getConnOpcKbn()) == OpsSbtCdConstants.EAST) {
        //         //東Ops
        //         reqMessage.setOpcSbtCd(OpsSbtCdConstants.EAST);
        //     } else if (Integer.parseInt(clientInfo.getConnOpcKbn()) == OpsSbtCdConstants.WEST) {
        //         //西Ops
        //         reqMessage.setOpcSbtCd(OpsSbtCdConstants.WEST);
        //     }
        //
        //     //送信元情報を設定する
        //     reqMessage.setSenderFunctionId(EntryCustTermCL.FUNCTION_ID);
        //     reqMessage.setSenderFunctionName(EntryCustTermCL.FUNCTION_NAME);
        //
        //     //常駐パスで接続を行う
        //     ICsMessage csMessage = CommunicationClient.getInstance().sendReceiveByStationedPath(reqMessage);
        //     resMessage = (EntryCustTermBO) csMessage;
        //     // 故障管理ID:0000550 追加開始
        //     if (EntryCustTermCL.MESSAGE_ID.equals(resMessage.getMessageId())
        //             && ProcessResultConstants.NORMAL.equals(resMessage.getProcessResult())
        //             && (CANCEL_UPD_FOR_DATA_REFLECT.equals(resMessage.getDialogMessageId())
        //             || CANCEL_DEL_FOR_DATA_REFLECT.equals(resMessage.getDialogMessageId()))) {
        //         //サーバで発生した案内ダイアログ表示
        //         dialog = BaseDialog.createDialog(
        //                 frame,
        //                 EntryCustTermCL.FUNCTION_NAME,
        //                 null,
        //                 DialogConstants.BUTTON_KIND_OK,
        //                 DialogConstants.MESSAGE_KIND_INFORMATION,
        //                 resMessage.getDialogMessageId(),
        //                 resMessage.getDialogMessage());
        //         return;
        //     }
        //     // 故障管理ID:0000550 追加終了
        //     if (
        //           resMessage.getMessageId().equals(EntryCustTermCL.MESSAGE_ID)
        //        && resMessage.getProcessResult().equals(ProcessResultConstants.NORMAL)
        //        ) {
        //         // ダイアログメッセージ設定
        //         String[] dialogMessage = new String[1];
        //
        //         if (resMessage.getProcessId().equals("ent")) {
        //             dialogMessage[0] = frame.termTextField.getText();
        //             dialog = BaseDialog.createDialog(
        //                     frame,
        //                     EntryCustTermCL.FUNCTION_NAME,
        //                     (String)null,
        //                     DialogConstants.BUTTON_KIND_OK,
        //                     DialogConstants.MESSAGE_KIND_INFORMATION,
        //                     "CB11005",
        //                     dialogMessage
        //                  );
        //
        //         } else if (resMessage.getProcessId().equals("updNm")) {
        //             dialog = BaseDialog.createDialog(
        //                     frame,
        //                     EntryCustTermCL.FUNCTION_NAME,
        //                     (String)null,
        //                     DialogConstants.BUTTON_KIND_OK,
        //                     DialogConstants.MESSAGE_KIND_INFORMATION,
        //                     "CB11007"
        //                  );
        //
        //         } else if (resMessage.getProcessId().equals("del")) {
        //             if (resMessage.getDialogMessageId().equals("CB11003")) {
        //                 dialog = BaseDialog.createDialog(
        //                         frame,
        //                         EntryCustTermCL.FUNCTION_NAME,
        //                         (String)null,
        //                         DialogConstants.BUTTON_KIND_YESNO,
        //                         DialogConstants.MESSAGE_KIND_QUESTION,
        //                         "CB11003"
        //                      );
        //             } else {
        //                 dialogMessage[0] = frame.custTermName;
        //
        //                 dialog = BaseDialog.createDialog(
        //                         frame,
        //                         EntryCustTermCL.FUNCTION_NAME,
        //                         (String)null,
        //                         DialogConstants.BUTTON_KIND_OK,
        //                         DialogConstants.MESSAGE_KIND_INFORMATION,
        //                         "CB11006",
        //                         dialogMessage
        //                      );
        //             }
        //         }
        // 
        //         //自画面宛ての電文かつ正常終了の場合、親画面に反映
        //         frame.executeInfoDisp(resMessage);
        //
        //     // II-V1-5-2 追加開始
        //     } else if (resMessage != null
        //             && TermRequestLimitManager.FAILED_DIALOG_MESSAGE_ID.equals(
        //                                            resMessage.getDialogMessageId())) {
        //         // 配信サーバの端末要求処理同時実行数制限により、
        //         // 処理が受付けられなかった場合の処理です。
        //         dialog = BaseDialog.createDialog(
        //                                         frame,
        //                                         EntryCustTermCL.FUNCTION_NAME,
        //                                         resMessage.getOccurenceTimeStamp(),
        //                                         DialogConstants.BUTTON_KIND_OK,
        //                                         DialogConstants.MESSAGE_KIND_INFORMATION,
        //                                         resMessage.getDialogMessageId(),
        //                                         resMessage.getDialogMessage());
        //
        //         if ("init".equals(resMessage.getProcessId())) {
        //             // 画面の非活性制御を行います。
        //             frame.setComponentEnabled(false);
        //             // 画面情報をクリアします。
        //             frame.frameClear();
        //         } else if ("updNm".equals(resMessage.getProcessId())) {
        //             // 端末名変更ダイアログを表示します。
        //             frame.showTermNameDialog();
        //         }
        //     // II-V1-5-2 追加終了
        //
        //     } else {
        //         //エラーログ出力
        //         writeErrorLog(resMessage, null);
        //
        //         //サーバで発生したエラーダイアログ表示
        //         dialog = BaseDialog.createDialog(
        //                                            frame,
        //                                            EntryCustTermCL.FUNCTION_NAME,
        //                                            (String)null,
        //                                            DialogConstants.BUTTON_KIND_OK,
        //                                            DialogConstants.MESSAGE_KIND_ERROR,
        //                                            resMessage.getDialogMessageId(),
        //                                            resMessage.getDialogMessage()
        //                                         );
        //     }
        //
        // } catch (ConnectException e1) {
        //     //エラーログ出力
        //     resMessage.setDialogMessageId(C_CONNECTION_ERROR);
        //     writeFatalErrorLog(resMessage, e1);
        //     //接続異常エラーダイアログ表示
        //     dialog = BaseDialog.createDialog(
        //                                        frame,
        //                                        EntryCustTermCL.FUNCTION_NAME,
        //                                        (String)null,
        //                                        DialogConstants.BUTTON_KIND_OK,
        //                                        DialogConstants.MESSAGE_KIND_ERROR,
        //                                        C_CONNECTION_ERROR,
        //                                        PUT_MESSAGE
        //                                     );
        //
        // } catch (ClientTimeoutException e2) {
        //     resMessage.setDialogMessageId(C_CONNECTION_TIMEOUT_ERROR);
        //     //エラーログ出力
        //     writeFatalErrorLog(resMessage, e2);
        //     //タイムアウトエラーダイアログ表示
        //     dialog = BaseDialog.createDialog(
        //                                        frame,
        //                                        EntryCustTermCL.FUNCTION_NAME,
        //                                        (String)null,
        //                                        DialogConstants.BUTTON_KIND_OK,
        //                                        DialogConstants.MESSAGE_KIND_ERROR,
        //                                        C_CONNECTION_TIMEOUT_ERROR,
        //                                        PUT_MESSAGE
        //                                     );
        // } catch (Exception e3) {
        //     //エラーログ出力
        //     resMessage.setDialogMessageId(EXCEPTION_ERROR);
        //     writeErrorLog(resMessage, e3);
        //     //その他のエラーダイアログ表示
        //     dialog = BaseDialog.createDialog(
        //                                        frame,
        //                                        EntryCustTermCL.FUNCTION_NAME,
        //                                        null,
        //                                        DialogConstants.BUTTON_KIND_OK,
        //                                        DialogConstants.MESSAGE_KIND_ERROR,
        //                                        EXCEPTION_ERROR
        //                                     );
        // }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] 必要な場合のみ使用します。</p>
     * <p>[備 考] 処理中ダイアログを消去後の処理です。</p>
     */
    protected void terminate() {
        // IV-V1-2-1 削除開始
        // //ダイアログが存在すれば表示
        // if (dialog != null) {
        //     SwingUtilities.invokeLater(new Runnable() {
        //         public void run() {
        //             dialog.showDialog();
        //         }
        //     });
        // }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @param th エラーオブジェクト
     */
    private void writeErrorLog(EntryCustTermBO bo, Throwable th) {
        // IV-V1-2-1 削除開始
        // //エラーログ処理
        // ErrorLogHelper logHelper = new ErrorLogHelper();
        // logHelper.setExecutorName(EntryCustTermCL.FUNCTION_NAME);
        // logHelper.setUserId(bo.getPersonalUserId());
        // logHelper.setMessageValues(PUT_MESSAGE);
        // logHelper.setMessageId(bo.getDialogMessageId());
        // if (th != null) {
        //    logHelper.setException(th);
        // }
        // logHelper.writeLog();
        //
        // frame.setErrorEnabled();     //画面を非活性制御する
        // frame.frameClear();          //画面情報をクリアする
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 異常ログ(Fatal)を出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @param th エラーオブジェクト
     */
    private void writeFatalErrorLog(EntryCustTermBO bo, Throwable th) {
        // IV-V1-2-1 削除開始
        // //エラーログ処理
        // FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        // logHelper.setExecutorName(SetupAlarmConfirmCtrlTermCL.FUNCTION_NAME);
        // logHelper.setUserId(bo.getPersonalUserId());
        // logHelper.setMessageValues(PUT_MESSAGE);
        // logHelper.setMessageId(bo.getDialogMessageId());
        // if (th != null) {
        //  logHelper.setException(th);
        //  }
        // logHelper.writeLog();
        //
        // frame.setErrorEnabled();     //画面を非活性制御する
        // frame.frameClear();          //画面情報をクリアする
        // IV-V1-2-1 削除終了
    }
}

/*
 * $Log: EntryCustTermEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
