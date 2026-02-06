package jp.co.ntt_f.ops.client.monitoring.termmanage.setuptarget.setupmonitorareamesrinfocustterm;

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
import jp.co.ntt_f.ops.common.constants.SetteiCdConstants;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.setuptarget.setupmonitorareamesrinfocustterm.SetupMonitorAreaMesrInfoCustTermBO;
// II-V1-5-2 追加行
import jp.co.ntt_f.ops.publishing.common.services.station.TermRequestLimitManager;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 監視区域設定(災対・情報表示・お客様監視)のイベント処理を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] DBアクセス時に呼ばれます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/9/7 CWK2-0166MA 機能改善。</p>
 * <p>[履 歴] 2012/03/08 II-V1-5-2 変更</p>
 * <p>Copyright(c) 2005,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 木下 章子
 * @author 2006/9/7 西田 淳 CWK2-0166MA 機能改善
 * @author 林 範そく II-V1-5-2 変更
 */
public final class SetupMonitorAreaMesrInfoCustTermEventThread extends AbstractEventThread  {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupMonitorAreaMesrInfoCustTermEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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

// CWK2-0166MA 追加開始
    /**
     * データ反映中の処理中断時に出力する画面用のメッセージです。
     */
    private static final String CALCEL_FOR_DATA_REFLECT = "CB17009";
// CWK2-0166MA 追加終了

    /**
     * 出力メッセージ埋め込み文字です。
     */
    private static final String[] PUT_MESSAGE = {"端末", "配信サーバ"};

    /**
     * リクエスト用ビジネスオブジェクトです。
     */
    private SetupMonitorAreaMesrInfoCustTermBO reqMessage = null;

    /**
     * レスポンス用ビジネスオブジェクトです。
     */
    private SetupMonitorAreaMesrInfoCustTermBO resMessage = null;

    /**
     * 監視区域設定画面のオブジェクトです。
     */
    private SetupMonitorAreaMesrInfoCustTermCL frame = null;

    /**
     * ダイアログです。
     */
    private BaseDialog dialog = null;

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
    = MessageHandlerUtil.getMessageHandlingHelper(SetupMonitorAreaMesrInfoCustTermCL.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentFrame 処理中ダイアログの親フレーム
     * @param message CS間メッセージ(ビジネスオブジェクト)
     */
    protected SetupMonitorAreaMesrInfoCustTermEventThread(AbstractFrame parentFrame,
            SetupMonitorAreaMesrInfoCustTermBO message
                                         ) {
        super(parentFrame);
        this.frame = (SetupMonitorAreaMesrInfoCustTermCL)parentFrame;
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
            int reverseFlg   = NullValueConstants.INT_NULL;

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
            reqMessage.setSenderFunctionId(SetupMonitorAreaMesrInfoCustTermCL.FUNCTION_ID);
            reqMessage.setSenderFunctionName(SetupMonitorAreaMesrInfoCustTermCL.FUNCTION_NAME);

            //常駐パスで接続を行う
            ICsMessage csMessage = CommunicationClient.getInstance().sendReceiveByStationedPath(reqMessage);
            resMessage = (SetupMonitorAreaMesrInfoCustTermBO) csMessage;

// CWK2-0166MA 追加開始
            if (SetupMonitorAreaMesrInfoCustTermCL.MESSAGE_ID.equals(resMessage.getMessageId())
                    && ProcessResultConstants.NORMAL.equals(resMessage.getProcessResult())
                    && CALCEL_FOR_DATA_REFLECT.equals(resMessage.getDialogMessageId())) {
                //サーバで発生したエラーダイアログ表示
                dialog = BaseDialog.createDialog(
                        frame,
                        SetupMonitorAreaMesrInfoCustTermCL.FUNCTION_NAME,
                        null,
                        DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_INFORMATION,
                        resMessage.getDialogMessageId(),
                        resMessage.getDialogMessage());
                return;
            }
// CWK2-0166MA 追加終了

            //初期ロードの投げ直しを行う
            if (
                        resMessage.getProcessResult().equals(ProcessResultConstants.NORMAL)
                     && resMessage.getMessageId().equals(SetupMonitorAreaMesrInfoCustTermBO.MESSAGE_ID)
                     && resMessage.getProcessId().equals("ent")
                     && clientInfo.isAllAreasClient()
                     && TermManageUtil.getUpdOperation(clientInfo.getUserKbnCd())
                        == GekijinFlgConstants.USUALLY_OPERATION
                     ) {
                //通常運用時に対向センタに初期ロードを起動
                resMessage.setProcessId("initLoad");
                resMessage.setOpcSbtCd(reverseFlg);
                csMessage  = CommunicationClient.getInstance().sendReceiveByTempraryPathToPublishing(resMessage);
                resMessage = (SetupMonitorAreaMesrInfoCustTermBO) csMessage;
                resMessage.setProcessId("ent");
            }

            if (
                  resMessage.getMessageId().equals(SetupMonitorAreaMesrInfoCustTermCL.MESSAGE_ID)
                  && resMessage.getProcessResult().equals(ProcessResultConstants.NORMAL)
               ) {
                if (resMessage.getProcessId().equals("ent")) {
                    //登録完了ダイアログを表示する。
                    dialog = BaseDialog.createDialog(
                            frame,
                            SetupMonitorAreaMesrInfoCustTermCL.FUNCTION_NAME,
                            (String)null,
                            DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_INFORMATION,
                            "CB17004"
                         );
                } else if (resMessage.getProcessId().equals("chkEnt")) {
                    //警報確認設定が登録されている、かつ新設中設定が個別で登録されている
                    //または警報確認設定が登録されている、かつ新設中設定が全設定で登録されているかつ基本監視に戻る場合
                    if ((resMessage.isTsKakuAreaEntryFlg()
                            && resMessage.getSinSetKanFlg() == SetteiCdConstants.INDIVIDUAL)
                        || (resMessage.isTsKakuAreaEntryFlg()
                                && resMessage.getSinSetKanFlg() == SetteiCdConstants.ALL
                                && resMessage.getDetail().isEmpty()
                                && resMessage.getBilKodetail().isEmpty())) {
                        frame.setDialogKind("entKeihoSinSet");
                        dialog = BaseDialog.createDialog(
                                frame,
                                SetupMonitorAreaMesrInfoCustTermCL.FUNCTION_NAME,
                                (String)null,
                                DialogConstants.BUTTON_KIND_YESNO,
                                DialogConstants.MESSAGE_KIND_QUESTION,
                                "CB17006"
                             );
                    } else if (resMessage.isTsKakuAreaEntryFlg()) {
                        //警報確認設定のみ登録されている場合
                        frame.setDialogKind("entKeiho");
                        dialog = BaseDialog.createDialog(
                                frame,
                                SetupMonitorAreaMesrInfoCustTermCL.FUNCTION_NAME,
                                (String)null,
                                DialogConstants.BUTTON_KIND_YESNO,
                                DialogConstants.MESSAGE_KIND_QUESTION,
                                "CB17007"
                             );
                    //新設中が個別で登録されている、
                    //または新設中が全監視で登録されているかつ基本監視に戻る場合
                    } else if (resMessage.getSinSetKanFlg() == SetteiCdConstants.INDIVIDUAL
                            || (resMessage.getSinSetKanFlg() == SetteiCdConstants.ALL
                                          && resMessage.getDetail().isEmpty()
                                          && resMessage.getBilKodetail().isEmpty())) {
                        frame.setDialogKind("entKeihoSinSet");
                        dialog = BaseDialog.createDialog(
                                frame,
                                SetupMonitorAreaMesrInfoCustTermCL.FUNCTION_NAME,
                                (String)null,
                                DialogConstants.BUTTON_KIND_YESNO,
                                DialogConstants.MESSAGE_KIND_QUESTION,
                                "CB17008"
                             );

                    } else {
                        frame.setDialogKind("entNml");
                        dialog = BaseDialog.createDialog(
                                frame,
                                SetupMonitorAreaMesrInfoCustTermCL.FUNCTION_NAME,
                                (String)null,
                                DialogConstants.BUTTON_KIND_YESNO,
                                DialogConstants.MESSAGE_KIND_QUESTION,
                                "CB17003"
                             );
                    }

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
                                        SetupMonitorAreaMesrInfoCustTermCL.FUNCTION_NAME,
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
                                                   SetupMonitorAreaMesrInfoCustTermCL.FUNCTION_NAME,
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
                                               SetupMonitorAreaMesrInfoCustTermCL.FUNCTION_NAME,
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
                                               SetupMonitorAreaMesrInfoCustTermCL.FUNCTION_NAME,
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
                                               SetupMonitorAreaMesrInfoCustTermCL.FUNCTION_NAME,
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
     private void writeErrorLog(SetupMonitorAreaMesrInfoCustTermBO bo, Throwable th) {
         //エラーログ処理
         ErrorLogHelper logHelper = new ErrorLogHelper();
         logHelper.setExecutorName(SetupMonitorAreaMesrInfoCustTermCL.FUNCTION_ID);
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
     private void writeFatalErrorLog(SetupMonitorAreaMesrInfoCustTermBO bo, Throwable th) {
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
 * $Log: SetupMonitorAreaMesrInfoCustTermEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
