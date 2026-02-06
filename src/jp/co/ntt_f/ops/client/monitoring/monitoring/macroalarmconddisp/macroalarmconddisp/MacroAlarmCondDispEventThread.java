package jp.co.ntt_f.ops.client.monitoring.monitoring.macroalarmconddisp.macroalarmconddisp;

import java.util.List;
import javax.swing.SwingUtilities;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.AbstractEventThread;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.exception.ClientTimeoutException;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
import jp.co.ntt_f.ops.message.cs.monitoring.macroalarmconddisp.macroalarmconddisp.MacroAlarmReqMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;

/**
 * <p>[概 要] サーバへのデータ取得を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] マクロ警報条件表示のためのデータをＤＢサーバから取得するためにＣＳ間通信を行います。
 *            そのため、マクロ警報条件表示の画面とは別スレッドで動作します。</p>
 * <p>[備 考] スレッド（AbstractEventThread）クラスを継承していますので、AbstractEventThreadクラスも確認してください。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/30 CWK2-0242 PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 久保 崇
 * @author 2006/06/30 原口 雅則 CWK2-0242 PT2 バグ修正
 */
public class MacroAlarmCondDispEventThread extends AbstractEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MacroAlarmCondDispEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "マクロ警報条件表示スレッド";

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
     * 呼び出し元画面です。
     */
    private AbstractFrame frame = null;

    /**
     * 結果電文です。
     */
    private ICsMessage csMessage = null;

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
                    .getMessageHandlingHelper(MacroAlarmCondDispEventThread.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFrame 呼び出し元フレーム
     * @param newMessageId メッセージＩＤ
     * @param newList 要求電文リスト
     */
    public MacroAlarmCondDispEventThread(AbstractFrame newFrame, String newMessageId, List newList) {
        super(newFrame);
        this.frame = newFrame;
        this.messageId = newMessageId;
        this.list = newList;
    }


    /**
     * <p>[概 要] イベント処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void action() {

        try {

            MacroAlarmReqMsgBO macroAlarmReqMsgBO = new MacroAlarmReqMsgBO();

            // 送信元機能名をセット
            macroAlarmReqMsgBO.setSenderFunctionName(FUNCTION_NAME);

            // 電文ＩＤをセット
            macroAlarmReqMsgBO.setMessageId(messageId);

            // 送信元機能ID
            macroAlarmReqMsgBO.setSenderFunctionId(MacroAlarmCondDispCL.FUNCTION_ID);

            // 東西ＯＰＣ識別ＣＤをセット
            macroAlarmReqMsgBO.setOpcSbtCd(((Integer) list.get(0)).intValue());

            // 警報履歴ＩＤ
            macroAlarmReqMsgBO.setAlarmHistoryID(((Long) list.get(1)).longValue());

            // ビルＩＤをセット
            macroAlarmReqMsgBO.setBuillID((String) list.get(2));

            // 非常駐パスの同期処理
            csMessage = (CommunicationClient.getInstance()).sendReceiveByTempraryPath(macroAlarmReqMsgBO);

            // 正常電文の場合
            if (csMessage.isProcessResultNormal()) {
                if (MHH.isDebug()) {
                    MHH.debug("MacroAlarmCondDispEventThread マクロ警報条件表示画面へ反映 start");
                }

                try {

                    // 画面表示処理を実行
                    ((MacroAlarmCondDispCL) frame).executeInfoDisp(csMessage);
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
                    MHH.debug("MacroAlarmCondDispEventThread マクロ警報条件表示画面へ反映 end");
                }

            // エラー電文の場合
            } else {

                // CWK2-0242 PT2 削除開始
                //// ログ出力
                //FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                //logHelper.setExecutorName(FUNCTION_NAME);
                //logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
                //logHelper.setMessageId(SYSTEM_ERROR_LOG);
                //logHelper.writeLog();
                // CWK2-0242 PT2 削除終了

                // ダイアログを生成
                dialog = BaseDialog.createDialog(frame,
                        frame.getTitle(),
                        ((AbstractCsMessage) csMessage).getOccurenceTimeStamp(),
                        DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_ERROR,
                        ((AbstractCsMessage) csMessage).getDialogMessageId(),
                        ((AbstractCsMessage) csMessage).getDialogMessage());
            }

        } catch (ConnectException e) {

            // ログ出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(CONNECTION_ERROR_LOG);
            logHelper.setMessageValues(new String[] {"端末～業務サーバ"});
            logHelper.setException(e);
            logHelper.writeLog();

            // ダイアログを生成
            dialog = BaseDialog.createDialog(frame,
                    frame.getTitle(),
                    null,
                    DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR,
                    CONNECTION_ERROR_DIALOG,
                    new String[] {"端末", "業務サーバ"});
        } catch (ClientTimeoutException e) {

            // ログ出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(TIMEOUT_ERROR_LOG);
            logHelper.setMessageValues(new String[] {"端末～業務サーバ"});
            logHelper.setException(e);
            logHelper.writeLog();

            // ダイアログを生成
            dialog = BaseDialog.createDialog(frame,
                    frame.getTitle(),
                    null,
                    DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR,
                    TIMEOUT_ERROR_DIALOG,
                    new String[] {"端末", "業務サーバ"});
        } catch (Exception e) {

            // ログ出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(SYSTEM_ERROR_LOG);
            logHelper.setException(e);
            logHelper.writeLog();

            // ダイアログを生成
            dialog = BaseDialog.createDialog(frame,
                    frame.getTitle(),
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

        // ダイアログが存在すれば表示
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
 * $Log: MacroAlarmCondDispEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */