package jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch;

import javax.swing.SwingUtilities;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.AbstractEventThread;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.exception.ClientTimeoutException;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
//CWK2-0004FC2 追加開始
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
//CWK2-0004FC2 追加終了
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] ビル一覧情報検索を非同期で行う為のイベントスレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/08/04 CWK2-0004FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 * @author 2006/08/04 伊藤正顕 CWK2-0004FC2 故障改修
 */
public class BilSrchEventThread extends AbstractEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BilSrchEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(BilSrchEventThread.class);

    /**
     * 接続の取得に失敗した場合に出力するダイアログのメッセージ ID です。
     */
    private static final String CONNECTION_ERROR_DIALOG = "CZ00103";

    /**
     * 接続時タイムアウトの場合に出力するダイアログのメッセージ ID です。
     */
    private static final String TIMEOUT_ERROR_DIALOG = "CZ00104";

    // CWK2-0004FC2 追加開始
    /**
     * 該当データ無しの場合に出力するダイアログのメッセージ ID です。
     */
    private static final String NODATA_WARNING_DIALOG = "CZ00013";
    // CWK2-0004FC2 追加終了

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージ ID です。
     */
    private static final String CONNECTION_ERROR_LOG = "LZ00102";

    /**
     * 接続時タイムアウトの場合に出力する異常ログのメッセージ ID です。
     */
    private static final String TIMEOUT_ERROR_LOG = "LZ00103";

    /**
     * ダイアログ出力メッセージに埋め込む値です。
     */
    private static final String[] DIALOG_MESSAGE_VALUES = {"端末", "業務サーバ"};

    /**
     * ログ出力メッセージに埋め込む値です。
     */
    private static final String[] LOG_MESSAGE_VALUES = {"端末～業務サーバ"};

    /**
     * 呼出元親画面(アラーム設定一覧)です。
     */
    private BilSrchCL frame = null;

    /**
     * 要求電文です。
     */
    private AbstractCsMessage request = null;

    /**
     * 応答電文です。
     */
    private AbstractCsMessage response = null;

    /**
     * メッセージ表示ダイアログです。
     */
    private BaseDialog dialog = null;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFrame 呼出元親画面
     * @param bo 要求電文
     */
    public BilSrchEventThread(BilSrchCL newFrame,
                               AbstractCsMessage bo) {
        super(newFrame);
        this.frame = newFrame;
        this.request = bo;
    }


    /**
     * <p>[概 要] イベント処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void action() {

        try {

            // 非常中パスでのサーバ通信(削除処理)
            response = (AbstractCsMessage)(
                    CommunicationClient.getInstance()).sendReceiveByTempraryPath(request);

            if (response.isProcessResultNormal()) {
                // 処理結果が正常の場合

                // ビル検索一覧表示テーブルの更新
                frame.receiveMessage(response);

            } else {
                // 処理結果が正常以外の場合

                String messageId = response.getDialogMessageId();
                String message = response.getDialogMessage();

                if (messageId != null) {
                    // メッセージIDが存在する場合

                    if (response.getDialogMessage() != null) {
                        // メッセージが編集されている場合 → ダイアログを生成
                        //CWK2-0004FC2 修正開始
//                        dialog = BaseDialog.createDialog(frame,
//                                frame.getTitle(),
//                                response.getOccurenceTimeStamp(),
//                                DialogConstants.BUTTON_KIND_OK,
//                                DialogConstants.MESSAGE_KIND_ERROR,
//                                messageId,
//                                message);
                        int msgKind = NullValueConstants.INT_NULL;
                        if (messageId.equals(NODATA_WARNING_DIALOG)) {
                            msgKind = DialogConstants.MESSAGE_KIND_WARNING;
                        } else {
                            msgKind = DialogConstants.MESSAGE_KIND_ERROR;
                        }
                        dialog = BaseDialog.createDialog(frame,
                                frame.getTitle(),
                                response.getOccurenceTimeStamp(),
                                DialogConstants.BUTTON_KIND_OK,
                                msgKind,
                                messageId,
                                message);
                        //CWK2-0004FC2 修正終了
                    } else {
                        // メッセージが未設定の場合 → ダイアログを生成
                        dialog = BaseDialog.createDialog(frame,
                                                         frame.getTitle(),
                                                         response.getOccurenceTimeStamp(),
                                                         DialogConstants.BUTTON_KIND_OK,
                                                         DialogConstants.MESSAGE_KIND_ERROR,
                                                         messageId);
                    }
                }
            }
        } catch (ConnectException e) {

            // システム異常ログを出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(frame.getTitle());
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(CONNECTION_ERROR_LOG);
            logHelper.setMessageValues(LOG_MESSAGE_VALUES);
            logHelper.setException(e);
            logHelper.writeLog();

            // ダイアログを生成
            dialog = BaseDialog.createDialog(frame,
                                             frame.getTitle(),
                                             null,
                                             DialogConstants.BUTTON_KIND_OK,
                                             DialogConstants.MESSAGE_KIND_ERROR,
                                             CONNECTION_ERROR_DIALOG,
                                             DIALOG_MESSAGE_VALUES);
        } catch (ClientTimeoutException e) {

            // システム異常ログを出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(frame.getTitle());
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(TIMEOUT_ERROR_LOG);
            logHelper.setMessageValues(LOG_MESSAGE_VALUES);
            logHelper.setException(e);
            logHelper.writeLog();

            // ダイアログを生成
            dialog = BaseDialog.createDialog(frame,
                                             frame.getTitle(),
                                             null,
                                             DialogConstants.BUTTON_KIND_OK,
                                             DialogConstants.MESSAGE_KIND_ERROR,
                                             TIMEOUT_ERROR_DIALOG,
                                             DIALOG_MESSAGE_VALUES);
        }
    }


    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] ダイアログが存在する場合は、ダイアログを表示します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void terminate() {

        if (dialog != null) {
            // ダイアログが存在する場合

            // AWTイベントディスパッチスレッドで非同期的に実行
            SwingUtilities.invokeLater(new Runnable() {
                public void run() {
                    // ダイアログを表示
                    dialog.showDialog();
                }
            });
        }
    }
}

/*
 * $Log: BilSrchEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */