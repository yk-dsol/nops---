package jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.dispmonitorsttnmonitorterm;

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
import jp.co.ntt_f.ops.client.monitoring.common.OpcDefaultSort;
import jp.co.ntt_f.ops.client.monitoring.common.OpcSortParameters;
import jp.co.ntt_f.ops.client.monitoring.termmanage.alarmpublishing.publishingconnect.PublishingConnect;
import jp.co.ntt_f.ops.client.monitoring.termmanage.setuptarget.setupalarmconfirmctrlterm.SetupAlarmConfirmCtrlTermCL;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.dispmonitorsttnmonitorterm.DispMonitorSttnMonitorTermBO;
// II-VI-5-2 追加行
import jp.co.ntt_f.ops.publishing.common.services.station.TermRequestLimitManager;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 監視状況表示機能のイベント処理を非同期で行う為のスレッドです。</p>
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
public final class DispMonitorSttnMonitorTermEventThread extends AbstractEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DispMonitorSttnMonitorTermEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 初期情報取得に失敗した場合に出力する画面用のメッセージIDです。
     */
    private static final String GET_INIT_INFO_ERROR = "CB01001";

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
     * 属性情報よりソートキーを取得する為のキーです。
     */
    private static String[] opcKey = {"key1", "key2", "key3", "key4"};

    /**
     * 属性情報より並べ替え順を取得する為のキーです。
     */
    private static String[] opcOrder = {"order1", "order2", "order3", "order4"};

    /**
     * 統制排他権限取得できなかった場合のダイアログを生成したかどうかのフラグ
     */
    private boolean exDialogFlg = false;

    /**
     * リクエスト用ビジネスオブジェクトです。
     */
    private DispMonitorSttnMonitorTermBO reqMessage = null;

    /**
     * レスポンス用ビジネスオブジェクトです。
     */
    private DispMonitorSttnMonitorTermBO resMessage = null;

    /**
     * 監視区域設定画面のオブジェクトです。
     */
    private DispMonitorSttnMonitorTermCL frame = null;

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
        = MessageHandlerUtil.getMessageHandlingHelper(DispMonitorSttnMonitorTermEventThread.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentFrame 処理中ダイアログの親フレームです。
     * @param message 処理IDとCS間パラメータを保持したデータです。
     */
    protected DispMonitorSttnMonitorTermEventThread(AbstractFrame parentFrame,
                                                       DispMonitorSttnMonitorTermBO message) {
        super(parentFrame);
        this.frame = (DispMonitorSttnMonitorTermCL)parentFrame;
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
            //OPCソート設定
            OpcDefaultSort sort = OpcDefaultSort.getInstance();
            if (sort.getAttribute(OpcDefaultSort.GYOUMU_ID_TERMMANAGE)) {
                String[] key = OpcSortParameters.getInstance().getKey();
                boolean[] order = OpcSortParameters.getInstance().getOrder();
                for (int i = 0; i < key.length; i++) {
                    if (MHH.isDebug()) {
                        MHH.debug("key" + i + ":" + key[i]);
                        MHH.debug("order" + i + ":" + order[i]);
                    }
                }
                reqMessage.setOpcKey(key);
                reqMessage.setOpcOrder(order);
            } else {
                //ソート設定がされていない場合、
                //端末グループ名(ASC)→端末名(ASC)→監視端末種別CD(ASC)→端末管理ID(ASC)でソート
                String[] key = {"1", "2", "3", "4"};
                boolean[] order = {true, true, true, true};

                reqMessage.setOpcKey(key);
                reqMessage.setOpcOrder(order);
            }

            //常駐パスで接続を行う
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

            reqMessage.setSenderFunctionId(DispMonitorSttnMonitorTermCL.FUNCTION_ID);
            reqMessage.setSenderFunctionName(DispMonitorSttnMonitorTermCL.FUNCTION_NAME);

            ICsMessage csMessage = CommunicationClient.getInstance().sendReceiveByStationedPath(reqMessage);
            this.resMessage = (DispMonitorSttnMonitorTermBO) csMessage;

            if (resMessage.getMessageId().equals(DispMonitorSttnMonitorTermCL.MESSAGE_ID)
                    && resMessage.getProcessResult().equals(ProcessResultConstants.NORMAL)) {

                if (resMessage.isExclusiveFlg()
                        && resMessage.getProcessId().equals(DispMonitorSttnMonitorTermCL.INIT_PROCESS_ID)) {
                    //他の統制排他機能が利用している旨を表示するダイアログを表示する
                    dialog = BaseDialog.createDialog(
                            frame,
                            DispMonitorSttnMonitorTermCL.FUNCTION_NAME,
                            (String)null,
                            DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_WARNING,
                            "CB01002"
                         );
                    //統制排他権限が取得できなかった旨のダイアログを生成した場合のフラグをtrueにする
                    exDialogFlg = true;
                }

                if (resMessage.getProcessId().equals(DispMonitorSttnMonitorTermCL.UPD_FLG)) {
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
                // 配信接続要求処理よりインスタンスを破棄します。
                PublishingConnect.getInstance().setDispMonitorSttnMonitorTermCL(null);

                // 配信サーバの端末要求処理同時実行数制限により、
                // 処理が受付けられなかった場合の処理です。
                dialog = BaseDialog.createDialog(
                                            frame,
                                            DispMonitorSttnMonitorTermCL.FUNCTION_NAME,
                                            resMessage.getOccurenceTimeStamp(),
                                            DialogConstants.BUTTON_KIND_OK,
                                            DialogConstants.MESSAGE_KIND_INFORMATION,
                                            resMessage.getDialogMessageId(),
                                            resMessage.getDialogMessage());

                if (DispMonitorSttnMonitorTermCL.INIT_PROCESS_ID.equals(
                                                        resMessage.getProcessId())) {
                    // 画面の非活性制御を行います。
                    frame.setErrorEnabled();
                    // 画面情報をクリアします。
                    frame.frameClear();
                }
            // II-V1-5-2 追加終了

            } else {
                //配信接続要求処理よりインスタンスを破棄する。
                PublishingConnect.getInstance().setDispMonitorSttnMonitorTermCL(null);

                //初期情報取得エラー
                resMessage.setProcessResult(ProcessResultConstants.ERROR);
                resMessage.setDialogMessageId(GET_INIT_INFO_ERROR);
                dialog = BaseDialog.createDialog(
                                                    frame,
                                                    DispMonitorSttnMonitorTermCL.FUNCTION_NAME,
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
            resMessage.setDialogMessageId(C_CONNECTION_ERROR);
            //エラーログ出力
            writeFatalErrorLog(resMessage, e1);
            //配信接続要求処理よりインスタンスを破棄する。
            PublishingConnect.getInstance().setDispMonitorSttnMonitorTermCL(null);

            //接続異常エラーダイアログ表示
            frame.setBtnDisable();
            dialog = BaseDialog.createDialog(
                                               frame,
                                               DispMonitorSttnMonitorTermCL.FUNCTION_NAME,
                                               (String)null,
                                               DialogConstants.BUTTON_KIND_OK,
                                               DialogConstants.MESSAGE_KIND_ERROR,
                                               C_CONNECTION_ERROR,
                                               PUT_MESSAGE
                                            );
            //統制排他開放エラーだった場合に統制排他開放エラーダイアログを生成
            newExDialog();

        } catch (ClientTimeoutException e2) {
            resMessage.setDialogMessageId(C_CONNECTION_TIMEOUT_ERROR);
            //エラーログ出力
            writeFatalErrorLog(resMessage, e2);
            //配信接続要求処理よりインスタンスを破棄する。
            PublishingConnect.getInstance().setDispMonitorSttnMonitorTermCL(null);

            //タイムアウトエラーダイアログ表示
            frame.setBtnDisable();
            dialog = BaseDialog.createDialog(
                                               frame,
                                               DispMonitorSttnMonitorTermCL.FUNCTION_NAME,
                                               (String)null,
                                               DialogConstants.BUTTON_KIND_OK,
                                               DialogConstants.MESSAGE_KIND_ERROR,
                                               C_CONNECTION_TIMEOUT_ERROR,
                                               PUT_MESSAGE
                                            );
            //統制排他開放エラーだった場合に統制排他開放エラーダイアログを生成
            newExDialog();

        } catch (Exception e3) {
            resMessage.setDialogMessageId(EXCEPTION_ERROR);
            //エラーログ出力
            writeErrorLog(resMessage, e3);
            //配信接続要求処理よりインスタンスを破棄する。
            PublishingConnect.getInstance().setDispMonitorSttnMonitorTermCL(null);

            //その他のエラーダイアログ表示
            frame.setBtnDisable();
            dialog = BaseDialog.createDialog(
                                               frame,
                                               DispMonitorSttnMonitorTermCL.FUNCTION_NAME,
                                               null,
                                               DialogConstants.BUTTON_KIND_OK,
                                               DialogConstants.MESSAGE_KIND_ERROR,
                                               resMessage.getDialogMessageId()
                                            );
            //統制排他開放エラーだった場合に統制排他開放エラーダイアログを生成
            newExDialog();
        }
    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] 必要な場合のみ使用します。</p>
     * <p>[履 歴] 2012/03/08 II-V1-5-2 変更</p>
     * <p>[備 考] 処理中ダイアログを消去後の処理です。</p>
     */
    protected void terminate() {
        //ダイアログが存在すれば表示
        if (dialog != null) {
            SwingUtilities.invokeLater(new Runnable() {
                public void run() {
                    // II-V1-5-2 削除行
                    // frame.setBtnDisable();
                    dialog.showDialog();
                    if (exDialogFlg) {
                        // II-V1-5-2 追加行
                        frame.setBtnDisable();
                        frame.setAgainBtnEnabled();
                    }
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
    private void writeErrorLog(DispMonitorSttnMonitorTermBO bo, Throwable th) {

        //エラーログ処理
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(DispMonitorSttnMonitorTermCL.FUNCTION_ID);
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
    private void writeFatalErrorLog(DispMonitorSttnMonitorTermBO bo, Throwable th) {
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
     * <p>[概 要] 統制排他開放エラーだった場合に統制排他開放エラーダイアログを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 統制排他開放エラーではなかった場合はnullが返ります。</p>
     * @return 統制排他開放エラーダイアログ
     */
    private BaseDialog newExDialog() {
        if (reqMessage.getProcessId().equals(DispMonitorSttnMonitorTermCL.UPD_FLG)) {
            //統制排他開放エラーだった場合のダイアログを生成
            dialogEx = BaseDialog.createDialog(
                    frame,
                    DispMonitorSttnMonitorTermCL.FUNCTION_NAME,
                    (String)null,
                    DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_WARNING,
                    "CB01003"
            );
        }
        return dialogEx;
    }

     /**
     * <p>[概 要] ダイアログのボタン押下結果を受け取るメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void receiveDialogExAns() {
        if (dialogEx != null) {
            //統制排他制御開放エラーのダイアログ表示
            if (dialogEx.isShowing()) {
                frame.frameDispose();
            } else {
                SwingUtilities.invokeLater(new Runnable() {
                    public void run() {
                        dialogEx.showDialog();
                    }
                });
            }
        }
    }
}

/*
 * $Log: DispMonitorSttnMonitorTermEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */