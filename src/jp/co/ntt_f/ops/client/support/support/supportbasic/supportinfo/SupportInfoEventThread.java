package jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfo;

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
import jp.co.ntt_f.ops.client.support.common.ICsMessageExchange;
import jp.co.ntt_f.ops.client.support.common.IMessageReceiver;
import jp.co.ntt_f.ops.client.support.common.IMsgDialogCallBack;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportInfoResBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] サーバよりデータを取得する処理を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/06/21 CWK2-0108PT2 対応。</p>
 * <p>[履 歴] 2007/02/13 v2_2-50 変更</p>
 * <p>[履 歴] 2007/02/14 CW22-7019SI 対応</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩
 * @author 2006/06/21 西村 正英 CWK2-0108PT2 対応
 * @author 2007/02/13 小西仁志 v2_2-50変更
 * @author 2007/02/14 小西仁志 CW22-7019SI 対応
 */
public class SupportInfoEventThread extends AbstractEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportInfoEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(SupportInfoEventThread.class);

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
     * 結果電文です。
     */
    SupportInfoResBO resBO = null;

    /**
     * 処理結果返却フラグです。 true は返却、false は未返却を示すものとします。
     */
    private boolean reflect = true;

    /**
     * メッセージ表示ダイアログです。
     */
    private BaseDialog dialog = null;

    // CWK2-0108PT2 削除開始
//    /**
//     * 処理中ダイアログを表示するかどうかのフラグです。
//     */
//    private boolean dialogVisibleFlag = true;
    // CWK2-0108PT2 削除終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentFrame 親フレーム
     */
    public SupportInfoEventThread(AbstractFrame parentFrame) {
        this(parentFrame, null, true);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentFrame 親フレーム
     * @param bo 要求電文
     */
    public SupportInfoEventThread(AbstractFrame parentFrame, AbstractCsMessage bo) {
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
    public SupportInfoEventThread(AbstractFrame parentFrame,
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
    public SupportInfoEventThread(AbstractFrame parentFrame,
            AbstractCsMessage bo,
            boolean reflectFlag,
            boolean dialogVisibleFlag) {

        super(parentFrame, dialogVisibleFlag);
        this.request = bo;
        this.reflect = reflectFlag;
        // CWK2-0108PT2 削除開始
//        this.dialogVisibleFlag = dialogVisibleFlag;
        // CWK2-0108PT2 削除終了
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
            logHelper.writeLog();

            // ダイアログを生成
            dialog = BaseDialog.createDialog(this.getParentFrame(),
                    this.getParentFrame().getTitle(),
                    null,
                    DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR,
                    CONNECTION_ERROR_DIALOG,
                    new String[] {"端末", "業務サーバ"});
            resBO = new SupportInfoResBO(request);
            resBO.setProcessResult(ProcessResultConstants.ERROR);
            resBO.setDialogMessageId(CONNECTION_ERROR_DIALOG);
            resBO.setDialogMessage(MessageHandlerUtil.getMessage(
                    CONNECTION_ERROR_DIALOG, new String[] {"端末", "業務サーバ"}));
            // 結果を親フレームへ通知
            ((IMessageReceiver) this.getParentFrame()).receiveMessage(resBO);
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

            resBO = new SupportInfoResBO(request);
            resBO.setProcessResult(ProcessResultConstants.ERROR);
            resBO.setDialogMessageId(TIMEOUT_ERROR_DIALOG);
            resBO.setDialogMessage(MessageHandlerUtil.getMessage(
                    CONNECTION_ERROR_DIALOG, new String[] {"端末", "業務サーバ"}));
            // 結果を親フレームへ通知
            ((IMessageReceiver) this.getParentFrame()).receiveMessage(resBO);
        } finally {
            if (MHH.isDebug()) {
                MHH.debug("SupportInfoEventThread#action end");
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
        // CWK2-0108PT2 修正開始
//        if (dialog != null && dialogVisibleFlag) {
        if (dialog != null) {
        // CWK2-0108PT2 修正終了
            // ダイアログを表示
            dialog.showDialog();
        }
    }
}

/*
 * $Log: SupportInfoEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */