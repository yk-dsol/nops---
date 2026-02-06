package jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailinfodisp.powerfailinfodisp;

import java.util.List;

import javax.swing.SwingUtilities;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.client.base.control.AbstractEventThread;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.exception.ClientTimeoutException;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.common.constants.MonitoringProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.monitoring.powerfailinfodisp.powerfailinfodisp.PowerfailInfoDispReqMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] サーバへのデータ取得を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] 停電情報表示のためのデータをＤＢサーバから取得するためにＣＳ間通信を行います。
 *            そのため、停電情報表示の画面とは別スレッドで動作します。</p>
 * <p>[備 考] スレッド（AbstractEventThread）クラスを継承していますので、AbstractEventThreadクラスも確認してください。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/23 CWK2-0082 FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田島 邦彦
 * @author 2006/08/23 鈴木 加奈 CWK2-0082 FC2 メッセージ変更
 */
public class PowerfailInfoDispEventThread extends AbstractEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailInfoDispEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * システムエラーの場合に場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String SYSTEM_ERROR_DIALOG = "CZ00102";

    /**
     * 接続の取得に失敗した場合に出力するダイアログのメッセージＩＤです。
     */
    private static final String CONNECTION_ERROR_DIALOG = "CZ00103";

    /**
     * 接続時タイムアウトの場合に出力するダイアログのメッセージＩＤです。
     */
    private static final String TIMEOUT_ERROR_DIALOG = "CZ00104";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String CONNECTION_ERROR_LOG = "LZ00102";

    /**
     * 接続時タイムアウトの場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String TIMEOUT_ERROR_LOG = "LZ00103";

    /**
     * システムエラーの場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String SYSTEM_ERROR_LOG = "LZ00104";

    /**
     * ログ用のエラーメッセージＩＤ（該当ビルでは停電警報が既に復旧し、停電情報が取得できない状態）です。
     */
    // CWK2-0082 FC2 修正行
    //private static final String POWER_NO_DATA_FOUND_LOG = "CA01004";
    private static final String POWER_NO_DATA_FOUND_LOG = "LA01004";

    /**
     * 呼び出し元画面です。
     */
    private AbstractFrame frame = null;

    /**
     * 結果電文です。
     */
    private AbstractCsMessage csMessage = null;

    /**
     * メッセージＩＤです。
     */
    private String messageId = null;

    /**
     * 要求電文リストです。
     */
    private List list = null;

    /**
     * メッセージ表示ダイアログです。
     */
    private BaseDialog dialog = null;

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(PowerfailInfoDispEventThread.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param frame 呼び出し元フレーム
     * @param messageId メッセージＩＤ
     * @param list 要求電文リスト
     */
    public PowerfailInfoDispEventThread(AbstractFrame frame, String messageId, List list) {

        super(frame);
        this.frame = frame;
        this.messageId = messageId;
        this.list = list;
    }


    /**
     * <p>[概 要] イベント処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void action() {

        try {
            PowerfailInfoDispReqMsgBO powerfailInfoDispReqMsgBO = new PowerfailInfoDispReqMsgBO();
            // 送信元機能名をセット
            powerfailInfoDispReqMsgBO.setSenderFunctionName(frame.getTitle());
            // 電文ＩＤをセット
            powerfailInfoDispReqMsgBO.setMessageId(messageId);
            // 送信元機能ID
            powerfailInfoDispReqMsgBO.setSenderFunctionId(PowerfailInfoDispCL.FUNCTION_ID);
            // 東西ＯＰＣ識別ＣＤをセット
            powerfailInfoDispReqMsgBO.setOpcSbtCd(((Integer) list.get(0)).intValue());
            // ビルＩＤをセット
            powerfailInfoDispReqMsgBO.setBillId(list.get(4).toString());
            if (MHH.isDebug()) {
                MHH.debug("非常駐パスの同期処理 powerfailInfoDispReqMsgBO = "
                        + powerfailInfoDispReqMsgBO.toString());
                MHH.debug("非常駐パスの同期処理 開始");
            }
            // 非常駐パスの同期処理
            csMessage = (AbstractCsMessage)
                            (CommunicationClient.getInstance()).sendReceiveByTempraryPath(powerfailInfoDispReqMsgBO);
            if (MHH.isDebug()) {
                MHH.debug("非常駐パスの同期処理 終了");
            }
            // 正常電文の場合
            if (csMessage.isProcessResultNormal()) {
                if (MHH.isDebug()) {
                    MHH.debug("停電情報表示画面へ反映 start");
                }
                try {
                    // 画面表示処理を実行
                    ((PowerfailInfoDispCL) frame).executeInfoDisp(csMessage);
                } catch (Exception e) {
                    if (MHH.isDebug()) {
                        MHH.debug("画面表示処理:Exception");
                        MHH.error(e);
                    }
                    // ログ出力
                    FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                    logHelper.setExecutorName(frame.getTitle());
                    logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
                    logHelper.setMessageId(SYSTEM_ERROR_LOG);
                    logHelper.setException(e);
                    logHelper.writeLog();

                    // ダイアログを生成
                    dialog = BaseDialog.createDialog(frame, frame.getTitle(),
                                    null,
                                    DialogConstants.BUTTON_KIND_OK,
                                    DialogConstants.MESSAGE_KIND_ERROR,
                                    SYSTEM_ERROR_DIALOG);
                }

                if (MHH.isDebug()) {
                    MHH.debug("停電情報表示画面へ反映 end");
                }
            } else if (csMessage.getProcessResult().equals(MonitoringProcessResultConstants.POWER_NO_DATA_FOUND)) {
                // 該当ビルでは停電警報が既に復旧している場合
                // エラー時のメッセージ
                String [] strErrMessageValues = new String[1];
                strErrMessageValues[0] = list.get(4).toString();
                // ログ出力
                InformationLogHelper logHelper = new InformationLogHelper();
                logHelper.setExecutorName(frame.getTitle());
                logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
                logHelper.setMessageId(POWER_NO_DATA_FOUND_LOG);
                logHelper.setMessageValues(strErrMessageValues);
                logHelper.writeLog();

                // ダイアログを生成
                dialog = BaseDialog.createDialog(frame, frame.getTitle(),
                        csMessage.getOccurenceTimeStamp(),
                        DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_INFORMATION,
                        csMessage.getDialogMessageId(),
                        csMessage.getDialogMessage());

            // エラー電文の場合
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("停電情報表示画面へ反映 エラー電文の場合");
                }
                // ログ出力
                FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                logHelper.setExecutorName(frame.getTitle());
                logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
                logHelper.setMessageId(SYSTEM_ERROR_LOG);
                logHelper.writeLog();

                // ダイアログを生成
                dialog = BaseDialog.createDialog(frame, frame.getTitle(),
                                csMessage.getOccurenceTimeStamp(),
                                DialogConstants.BUTTON_KIND_OK,
                                DialogConstants.MESSAGE_KIND_ERROR,
                                csMessage.getDialogMessageId(),
                                csMessage.getDialogMessage());

            }

        } catch (ConnectException e) {
            // 接続異常
            if (MHH.isDebug()) {
                MHH.debug("ConnectException");
            }
            // ログ出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(frame.getTitle());
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(CONNECTION_ERROR_LOG);
            logHelper.setMessageValues(new String[] {"端末～業務サーバ"});
            logHelper.setException(e);
            logHelper.writeLog();

            // ダイアログを生成
            dialog = BaseDialog.createDialog(frame, frame.getTitle(),
                            null,
                            DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_ERROR, CONNECTION_ERROR_DIALOG,
                            new String[] {"端末", "業務サーバ"});

        } catch (ClientTimeoutException e) {
            // タイムアウト
            if (MHH.isDebug()) {
                MHH.debug("ClientTimeoutException");
            }
            // ログ出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(frame.getTitle());
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(TIMEOUT_ERROR_LOG);
            logHelper.setMessageValues(new String[] {"端末～業務サーバ"});
            logHelper.setException(e);
            logHelper.writeLog();

            // ダイアログを生成
            dialog = BaseDialog.createDialog(frame, frame.getTitle(),
                            null,
                            DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_ERROR, TIMEOUT_ERROR_DIALOG,
                            new String[] {"端末", "業務サーバ"});

        } catch (Exception e) {
            if (MHH.isDebug()) {
                MHH.debug("Exception");
                MHH.error(e);
            }
            // ログ出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(frame.getTitle());
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(SYSTEM_ERROR_LOG);
            logHelper.setException(e);
            logHelper.writeLog();

            // ダイアログを生成
            dialog = BaseDialog.createDialog(frame, frame.getTitle(),
                            null,
                            DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_ERROR,
                            SYSTEM_ERROR_DIALOG);
        }
    }


    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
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

}

/*
 * $Log: PowerfailInfoDispEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */