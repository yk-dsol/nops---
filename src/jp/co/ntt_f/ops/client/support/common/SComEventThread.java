package jp.co.ntt_f.ops.client.support.common;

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
// CW22-0211SI 追加行
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;
// CW22-0211SI 追加行
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportEntryResBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportInfoResBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] サーバよりデータを取得する処理を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して 使用するためには外部での同期が必要になります。</p>
 * <p>[履 歴] 2007/03/21 CW22-0211SI  対応。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩
 * @author 2007/03/21 松島 寿 CW22-0211S 対応
 */
public class SComEventThread
        extends AbstractEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(SComEventThread.class);

    /**
     * 実行機能名称です。
     */
    private static final String FUNCTION_NAME = "データ取得処理実行非同期スレッド";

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
     * 処理中ダイアログを表示するかどうかのフラグです。
     */
    private boolean dialogVisibleFlag = true;

    /**
     * 処理結果ダイアログを表示するかどうかのフラグです。
     */
    private boolean resultDialogVisibleFlag = true;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 処理中ダイアログ及び処理結果ダイアログは表示され、処理結果は呼び元に通知されます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentFrame 親フレーム
     */
    public SComEventThread(AbstractFrame parentFrame) {
        this(parentFrame, null, true);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 処理中ダイアログ及び処理結果ダイアログは表示され、処理結果は呼び元に通知されます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentFrame 親フレーム
     * @param bo 要求電文
     */
    public SComEventThread(AbstractFrame parentFrame, AbstractCsMessage bo) {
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
    public SComEventThread(AbstractFrame parentFrame,
            AbstractCsMessage bo,
            boolean reflectFlag) {

        super(parentFrame);
        this.request = bo;
        this.reflect = reflectFlag;
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentFrame 親フレーム
     * @param bo 要求電文
     * @param reflectFlag 処理結果返却フラグ
     * @param dialogVisibleFlag 処理中ダイアログを表示するかどうかのフラグ
     */
    public SComEventThread(AbstractFrame parentFrame,
            AbstractCsMessage bo,
            boolean reflectFlag,
            boolean dialogVisibleFlag) {

        super(parentFrame, dialogVisibleFlag);
        this.request = bo;
        this.reflect = reflectFlag;
        this.dialogVisibleFlag = dialogVisibleFlag;
        this.resultDialogVisibleFlag = this.dialogVisibleFlag;
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentFrame 親フレーム
     * @param bo 要求電文
     * @param reflectFlag 処理結果返却フラグ
     * @param dialogVisibleFlag 処理中ダイアログを表示するかどうかのフラグ
     * @param resultDialogVisibleFlag 処理中結果ダイアログを表示するかどうかのフラグ
     */
    public SComEventThread(AbstractFrame parentFrame,
            AbstractCsMessage bo,
            boolean reflectFlag,
            boolean dialogVisibleFlag,
            boolean resultDialogVisibleFlag) {

        super(parentFrame, dialogVisibleFlag);
        this.request = bo;
        this.reflect = reflectFlag;
        this.dialogVisibleFlag = dialogVisibleFlag;
        this.resultDialogVisibleFlag = resultDialogVisibleFlag;
    }

    /**
     * <p>[概 要] イベント処理を実行します。</p>
     * <p>[詳 細] 例外の場合はシステム異常ログを出力し、ダイアログを生成します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void action() {

        try {

            if (request == null && this.getParentFrame() instanceof ICsMessageExchange) {
                request = ((ICsMessageExchange) this.getParentFrame()).requestMessage();
            }

            while (request != null) {
                // ダイアログ初期化
                dialog = null;

                // 非常中パスの同期処理
                csMessage = (CommunicationClient.getInstance()).sendReceiveByTempraryPath(request);

                // 処理結果が異常の場合
                if (csMessage != null) {

                    // 対応の電文の抽象クラスの場合です。
                    if (csMessage instanceof AbstractSupportRequestMsgBO) {
                        // ダイアログメッセージIDが存在する場合
                        if (((AbstractSupportRequestMsgBO) csMessage).getDialogMessageId() != null) {

                            // ダイアログメッセージが編集されている場合
                            if (((AbstractSupportRequestMsgBO) csMessage).getDialogMessage() != null) {
                                // CW22-0211SI 変更開始
                                int dialogMessageKind = ((AbstractSupportRequestMsgBO) csMessage).getMessageKind();

                                // 対応登録の場合
                                if (csMessage instanceof SupportInfoResBO) {
                                    if (((SupportInfoResBO)csMessage).getDialogMessageKind()
                                            != NullValueConstants.INT_NULL) {
                                        dialogMessageKind = ((SupportInfoResBO)csMessage).getDialogMessageKind();
                                    }
                                }
                                // ダイアログを生成
                                //dialog = BaseDialog.createDialog(this.getParentFrame(),
                                //        this.getParentFrame().getTitle(),
                                //        ((AbstractSupportRequestMsgBO) csMessage).getOccurenceTimeStamp(),
                                //        ((AbstractSupportRequestMsgBO) csMessage).getButtonKind(),
                                //        ((AbstractSupportRequestMsgBO) csMessage).getMessageKind(),
                                //        ((AbstractSupportRequestMsgBO) csMessage).getDialogMessageId(),
                                //        ((AbstractSupportRequestMsgBO) csMessage).getDialogMessage());
                                // ダイアログを生成
                                dialog = BaseDialog.createDialog(this.getParentFrame(),
                                        this.getParentFrame().getTitle(),
                                        ((AbstractSupportRequestMsgBO) csMessage).getOccurenceTimeStamp(),
                                        ((AbstractSupportRequestMsgBO) csMessage).getButtonKind(),
                                        dialogMessageKind,
                                        ((AbstractSupportRequestMsgBO) csMessage).getDialogMessageId(),
                                        ((AbstractSupportRequestMsgBO) csMessage).getDialogMessage());
                            } else {

                                // ダイアログを生成
                                dialog = BaseDialog.createDialog(this.getParentFrame(),
                                        this.getParentFrame().getTitle(),
                                        ((AbstractSupportRequestMsgBO) csMessage).getOccurenceTimeStamp(),
                                        ((AbstractSupportRequestMsgBO) csMessage).getButtonKind(),
                                        ((AbstractSupportRequestMsgBO) csMessage).getMessageKind(),
                                        ((AbstractSupportRequestMsgBO) csMessage).getDialogMessageId());
                            }
                        }
                    } else {
                        // ダイアログメッセージIDが存在する場合
                        if (((AbstractCsMessage) csMessage).getDialogMessageId() != null) {

                            // ダイアログメッセージが編集されている場合
                            if (((AbstractCsMessage) csMessage).getDialogMessage() != null) {
                                // CW22-0211SI 変更開始
                                int dialogMessageKind = DialogConstants.MESSAGE_KIND_ERROR;

                                // 対応登録の場合
                                if (csMessage instanceof SupportEntryResBO) {
                                    if (((SupportEntryResBO)csMessage).getDialogMessageKind()
                                            != NullValueConstants.INT_NULL) {
                                        dialogMessageKind = ((SupportEntryResBO)csMessage).getDialogMessageKind();
                                    }
                                }
                                // ダイアログを生成
                                //dialog = BaseDialog.createDialog(this.getParentFrame(),
                                //        this.getParentFrame().getTitle(),
                                //        ((AbstractCsMessage) csMessage).getOccurenceTimeStamp(),
                                //        DialogConstants.BUTTON_KIND_OK,
                                //        DialogConstants.MESSAGE_KIND_ERROR,
                                //        ((AbstractCsMessage) csMessage).getDialogMessageId(),
                                //        ((AbstractCsMessage) csMessage).getDialogMessage());
                                dialog = BaseDialog.createDialog(this.getParentFrame(),
                                        this.getParentFrame().getTitle(),
                                        ((AbstractCsMessage) csMessage).getOccurenceTimeStamp(),
                                        DialogConstants.BUTTON_KIND_OK,
                                        dialogMessageKind,
                                        ((AbstractCsMessage) csMessage).getDialogMessageId(),
                                        ((AbstractCsMessage) csMessage).getDialogMessage());
                                // CW22-0211SI 変更終了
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
                }

                // 結果返却フラグが返却及び親フレームがメッセージ受信用インターフェースを実装している場合
                if (reflect
                        && this.getParentFrame() instanceof IMessageReceiver) {

                    // 結果を親フレームへ通知
                    ((IMessageReceiver) this.getParentFrame()).receiveMessage(csMessage);
                    request = null;

                } else if (reflect
                        && this.getParentFrame() instanceof ICsMessageExchange) {

                    // 結果を親フレームへ通知
                    ((ICsMessageExchange) this.getParentFrame()).receiveMessage(csMessage);
                    // リクエストBOを取得
                    request = ((ICsMessageExchange) this.getParentFrame()).requestMessage();

                }
            }

            // カスタマダイアログ表示
            if (dialog == null && this.getParentFrame() instanceof IMsgDialogCallBack) {
                dialog = ((IMsgDialogCallBack) this.getParentFrame()).resultDialog();
            }

        } catch (ConnectException e) {

            // システム異常ログを出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(CONNECTION_ERROR_LOG);
            logHelper.setMessageValues(new String[] {"端末～業務・配信サーバ"});
            logHelper.setException(e);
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
            logHelper.setException(e);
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
            if (MHH.isDebug()) {
                MHH.debug("SComEventThread#action end");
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
        if (dialog != null && resultDialogVisibleFlag) {

            // ダイアログを表示
            dialog.showDialog();
        }
    }
}

/*
 * $Log: SComEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */