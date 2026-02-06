package jp.co.ntt_f.ops.client.monitoring.termmanage.setuptarget.dispmonitorareamesrinfocustterm;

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
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.setuptarget.dispmonitorareamesrinfocustterm.DispMonitorAreaMesrInfoCustTermBO;
// II-V1-5-2 追加行
import jp.co.ntt_f.ops.publishing.common.services.station.TermRequestLimitManager;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 監視区域表示(災対・情報表示・お客様監視)機能のイベント処理を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] DBアクセス時に呼ばれます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <p>[履 歴] 2012/03/08 II-V1-5-2 変更</p>
 * <p>Copyright(c) 2005, 2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 八木橋 学
 * @author 林 範そく II-V1-5-2 変更
 * @see AbstractEventThread
 */
public final class DispMonitorAreaMesrInfoCustTermEventThread extends
        AbstractEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DispMonitorAreaMesrInfoCustTermEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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
    private DispMonitorAreaMesrInfoCustTermBO reqMessage = null;

    /**
     * レスポンス用ビジネスオブジェクトです。
     */
    private DispMonitorAreaMesrInfoCustTermBO resMessage = null;

    /**
     * 監視区域表示画面のオブジェクトです。
     */
    private DispMonitorAreaMesrInfoCustTermCL frame = null;

    /**
     * ダイアログです。
     */
    private BaseDialog dialog = null;

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(DispMonitorAreaMesrInfoCustTermEventThread.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentFrame 処理中ダイアログの親フレーム
     * @param message ビジネスオブジェクト
     */
    protected DispMonitorAreaMesrInfoCustTermEventThread(
                                          AbstractFrame parentFrame,
                                          DispMonitorAreaMesrInfoCustTermBO message
                                         ) {
        super(parentFrame);
        this.frame = (DispMonitorAreaMesrInfoCustTermCL)parentFrame;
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
            reqMessage.setOpcSbtCd(Integer.parseInt(clientInfo.getConnOpcKbn()));

            reqMessage.setSenderFunctionId(DispMonitorAreaMesrInfoCustTermCL.FUNCTION_ID);
            reqMessage.setSenderFunctionName(DispMonitorAreaMesrInfoCustTermCL.FUNCTION_NAME);

            //常駐パスで接続を行う
            ICsMessage csMessage = CommunicationClient.getInstance().sendReceiveByStationedPath(reqMessage);
            resMessage = (DispMonitorAreaMesrInfoCustTermBO) csMessage;

            if (
                  resMessage.getMessageId().equals(DispMonitorAreaMesrInfoCustTermCL.MESSAGE_ID)
                  && resMessage.getProcessResult().equals(ProcessResultConstants.NORMAL)
               ) {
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
                                        DispMonitorAreaMesrInfoCustTermCL.FUNCTION_NAME,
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
                if (MHH.isDebug()) {
                    MHH.debug("サーバで発生したエラーダイアログ表示");
                }
                //サーバで発生したエラーダイアログ表示
                dialog = BaseDialog.createDialog(
                                                   frame,
                                                   DispMonitorAreaMesrInfoCustTermCL.FUNCTION_NAME,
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
            if (MHH.isDebug()) {
                MHH.debug("接続異常エラーダイアログ表示");
            }
            //エラーログ出力
            resMessage.setDialogMessageId(C_CONNECTION_ERROR);
            writeFatalErrorLog(resMessage, e1);
            frame.setErrorEnabled();
            //接続異常エラーダイアログ表示
            dialog = BaseDialog.createDialog(
                                               frame,
                                               DispMonitorAreaMesrInfoCustTermCL.FUNCTION_NAME,
                                               (String)null,
                                               DialogConstants.BUTTON_KIND_OK,
                                               DialogConstants.MESSAGE_KIND_ERROR,
                                               C_CONNECTION_ERROR,
                                               PUT_MESSAGE
                                            );
        } catch (ClientTimeoutException e2) {
            if (MHH.isDebug()) {
                MHH.debug("タイムアウトエラーダイアログ表示");
            }
            //エラーログ出力
            resMessage.setDialogMessageId(C_CONNECTION_TIMEOUT_ERROR);
            writeFatalErrorLog(resMessage, e2);
            frame.setErrorEnabled();
            //タイムアウトエラーダイアログ表示
            dialog = BaseDialog.createDialog(
                                               frame,
                                               DispMonitorAreaMesrInfoCustTermCL.FUNCTION_NAME,
                                               (String)null,
                                               DialogConstants.BUTTON_KIND_OK,
                                               DialogConstants.MESSAGE_KIND_ERROR,
                                               C_CONNECTION_TIMEOUT_ERROR,
                                               PUT_MESSAGE
                                            );
        } catch (Exception e3) {
            if (MHH.isDebug()) {
                MHH.debug("その他のエラーダイアログ表示");
            }
            //エラーログ出力
            resMessage.setDialogMessageId(EXCEPTION_ERROR);
            writeErrorLog(resMessage, e3);
            frame.setErrorEnabled();
            //その他のエラーダイアログ表示
            dialog = BaseDialog.createDialog(
                                               frame,
                                               DispMonitorAreaMesrInfoCustTermCL.FUNCTION_NAME,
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
     * <p>[概 要] 異常ログ(通常)を出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @param th エラーオブジェクト
     */
    private void writeErrorLog(DispMonitorAreaMesrInfoCustTermBO bo, Throwable th) {

        //エラーログ処理
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(DispMonitorAreaMesrInfoCustTermCL.FUNCTION_ID);
        logHelper.setUserId(bo.getPersonalUserId());
        logHelper.setMessageValues(PUT_MESSAGE);
        logHelper.setMessageId(bo.getDialogMessageId());
        if (th != null) {
            logHelper.setException(th);
        }
        logHelper.writeLog();

        frame.frameClear();          //画面情報をクリアする
        frame.setErrorEnabled();     //画面を非活性制御する
    }

    /**
     * <p>[概 要] 異常ログ(Fatal)を出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @param th エラーオブジェクト
     */
    private void writeFatalErrorLog(DispMonitorAreaMesrInfoCustTermBO bo, Throwable th) {

        //エラーログ処理
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(DispMonitorAreaMesrInfoCustTermCL.FUNCTION_ID);
        logHelper.setUserId(bo.getPersonalUserId());
        logHelper.setMessageValues(PUT_MESSAGE);
        logHelper.setMessageId(bo.getDialogMessageId());
        if (th != null) {
            logHelper.setException(th);
        }
        logHelper.writeLog();

        frame.frameClear();          //画面情報をクリアする
        frame.setErrorEnabled();     //画面を非活性制御する
    }
}

/*
 * $Log: DispMonitorAreaMesrInfoCustTermEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */