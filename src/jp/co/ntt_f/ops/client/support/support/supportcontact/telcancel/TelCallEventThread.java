package jp.co.ntt_f.ops.client.support.support.supportcontact.telcancel;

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
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.support.common.IMessageReceiver;
import jp.co.ntt_f.ops.client.support.common.SComEventThread;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 電話（発信、継続、切断）処理のイベント処理を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田尻 秀信
 */
public final class TelCallEventThread extends AbstractEventThread  {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TelCallEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(SComEventThread.class);

    /**
     * 実行機能名称です。
     */
    private static final String FUNCTION_NAME = "電話（発信、継続、切断）処理実行非同期スレッド";

    /**
     * 接続の取得に失敗した場合に出力するダイアログのメッセージ ID です。
     */
    private static final String CONNECTION_ERROR_DIALOG = "CZ00103";

    /**
     * 接続時タイムアウトの場合に出力するダイアログのメッセージ ID です。
     */
    private static final String TIMEOUT_ERROR_DIALOG = "CZ00104";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージ ID です。
     */
    private static final String CONNECTION_ERROR_LOG = "LZ00102";

    /**
     * 接続時タイムアウトの場合に出力する異常ログのメッセージ ID です。
     */
    private static final String TIMEOUT_ERROR_LOG = "LZ00103";

    /**
     * 結果電文です。
     */
    private ICsMessage csMessage = null;

    /**
     * 要求電文です。
     */
    private AbstractCsMessage request = null;

    /**
     * 処理結果返却フラグです。 true は返却、false は未返却を示すものとします。
     */
    private boolean reflect = true;

    /**
     * メッセージ表示ダイアログです。
     */
    private BaseDialog dialog = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentFrame 親フレーム
     * @param bo 要求電文
     */
    public TelCallEventThread(AbstractFrame parentFrame, AbstractCsMessage bo) {
        this(parentFrame, bo, true);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentFrame 親フレーム
     * @param bo 要求電文
     * @param reflectFlag 処理結果返却フラグ
     */
    public TelCallEventThread(AbstractFrame parentFrame,
            AbstractCsMessage bo,
            boolean reflectFlag) {

        super(parentFrame);
        this.request = bo;
        this.reflect = reflectFlag;
    }

    /**
     * <p>[概 要] イベント処理を実行します。</p>
     * <p>[詳 細] 例外の場合はシステム異常ログを出力し、ダイアログを生成します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void action() {

        try {

            // 非常中パスの同期処理
            csMessage = (CommunicationClient.getInstance()).sendReceiveByTempraryPath(request);

            // 処理結果が異常の場合
            if (csMessage != null) {

                // ダイアログメッセージIDが存在する場合
                if (((AbstractCsMessage) csMessage).getDialogMessageId() != null) {

                    // ダイアログメッセージが編集されている場合
                    if (((AbstractCsMessage) csMessage).getDialogMessage() != null) {

                        // ダイアログを生成
                        dialog = BaseDialog.createDialog(this.getParentFrame(),
                                this.getParentFrame().getTitle(),
                                ((AbstractCsMessage) csMessage).getOccurenceTimeStamp(),
                                DialogConstants.BUTTON_KIND_OK,
                                DialogConstants.MESSAGE_KIND_ERROR,
                                ((AbstractCsMessage) csMessage).getDialogMessageId(),
                                ((AbstractCsMessage) csMessage).getDialogMessage());
                    } else {

                        // ダイアログを生成
                        dialog = BaseDialog.createDialog(this.getParentFrame(),
                                this.getParentFrame().getTitle(),
                                ((AbstractCsMessage) csMessage).getOccurenceTimeStamp(),
                                DialogConstants.BUTTON_KIND_OK,
                                DialogConstants.MESSAGE_KIND_ERROR,
                                ((AbstractCsMessage) csMessage).getDialogMessageId());
                    }
                }
            }
        } catch (ConnectException e) {

            // システム異常ログを出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(CONNECTION_ERROR_LOG);
            logHelper.setMessageValues(new String[] {"端末～業務・配信サーバ"});
            logHelper.writeLog();

            // ダイアログを生成
            dialog = BaseDialog.createDialog(this.getParentFrame(),
                    this.getParentFrame().getTitle(),
                    null,
                    DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR,
                    CONNECTION_ERROR_DIALOG,
                    new String[] {"端末", "業務サーバ"});
        } catch (ClientTimeoutException e) {

            // システム異常ログを出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(TIMEOUT_ERROR_LOG);
            logHelper.setMessageValues(new String[] {"端末～業務・配信サーバ"});
            logHelper.writeLog();

            // ダイアログを生成
            dialog = BaseDialog.createDialog(this.getParentFrame(),
                    this.getParentFrame().getTitle(),
                    null,
                    DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR,
                    TIMEOUT_ERROR_DIALOG,
                    new String[] {"端末", "業務サーバ"});
        } finally {
            // 結果返却フラグが返却及び親フレームがメッセージ受信用インターフェースを実装している場合
            if (reflect && this.getParentFrame() instanceof IMessageReceiver) {
                // 結果を親フレームへ通知
                ((IMessageReceiver) this.getParentFrame()).receiveMessage(csMessage);
            }
        }
    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] ダイアログが存在する場合は、ダイアログを表示します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void terminate() {

        // ダイアログが存在する場合
        if (dialog != null) {

            // ダイアログを表示
            dialog.showDialog();
        }
    }

    /**
     * <p>[概 要] スレッド処理における初期化をオーバーライドします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void initialize() {
    }
    /**
     * <p>[概 要] スレッド処理における初期化をオーバーライドします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void preTerminate() {
    }
}

/*
 * $Log: TelCallEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
