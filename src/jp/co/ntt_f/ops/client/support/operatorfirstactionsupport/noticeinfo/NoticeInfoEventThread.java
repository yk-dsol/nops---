package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.noticeinfo;

import java.awt.Cursor;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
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
import jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmDetailCL;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.KanniThrhldDelReqBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] サーバよりデータを取得する処理を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して 使用するためには外部での同期が必要になります。</p>
 * <p>[履 歴] 2008/01/24 v3_2-35 新規
 *            2008/04/05 CW32-0432SI 修正</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/24 方 頴慧 初版
 * @author 2008/04/05 方 頴慧  CW32-0432SI 修正
 */
public class NoticeInfoEventThread extends AbstractEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NoticeInfoEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(NoticeInfoEventThread.class);

    /**
     * 実行機能名称です。
     */
    private static final String FUNCTION_NAME = "確認、解除処理実行非同期スレッド";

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
     * システムエラーの場合に出力する異常ログのメッセージIDです。
     */
    private static final String SYSTEM_ERROR_LOG = "LZ00104";

    /**
     * 結果電文です。
     */
    private ICsMessage csMessage = null;

    /**
     * 要求電文です。
     */
    private AbstractCsMessage reqMessage = null;

    /**
     * メッセージ表示ダイアログです。
     */
    private BaseDialog dialog = null;

    /**
     * 呼び出し元画面です。
     */
    private NoticeInfoCL parentFrame = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 処理中ダイアログ及び処理結果ダイアログは表示され、処理結果は呼び元に通知されます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame 親フレーム
     * @param message 要求電文
     */
    public NoticeInfoEventThread(AbstractFrame newParentFrame, AbstractCsMessage message) {
        super(newParentFrame, false);
        parentFrame = (NoticeInfoCL)newParentFrame;
        this.reqMessage = message;
    }

    /**
     * <p>[概 要] run() メソッドから最初に呼び出されます。preAction() の前の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void initialize() {
        parentFrame.lockFrame();
    }
    // CW32-0432SI 追加開始
    /**
     * <p>[概 要] イベント前処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void preAction() {
    }
    // CW32-0432SI 追加終了
    /**
     * <p>[概 要] イベント処理を実行します。</p>
     * <p>[詳 細] 例外の場合はシステム異常ログを出力し、ダイアログを生成します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void action() {

        try {
            if (MHH.isDebug()) {
                MHH.debug("NoticeInfoEventThread::action start");
            }
            // ダイアログ初期化
            dialog = null;
            // 非常中パスの同期処理
            csMessage = (CommunicationClient.getInstance()).sendReceiveByTempraryPath(reqMessage);

            // 処理結果が正常の場合
            if (csMessage != null) {
                if (csMessage.isProcessResultNormal()) {
                    // 簡易しきい値削除の場合です。
                    if (csMessage instanceof KanniThrhldDelReqBO) {
                        // 削除簡易しきい値管理ＩＤ編集
                        // アラーム通知情報格納ＭＡＰから表示中情報を削除処理
                        NoticeInfoManage.getInstance().delConfirmNoticeInfo(parentFrame.getDispInfoMapKey());
                        // アラーム通知画面を再表示
                        NoticeInfoManage.getInstance().putConfirmRequest();

                    }
                } else {

                    // エラーログ出力
                    ErrorLogHelper logHelper = new ErrorLogHelper();
                    logHelper.setExecutorName(ConfirmAlarmDetailCL.FUNCTION_ID);
                    logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
                    logHelper.setMessageId(SYSTEM_ERROR_LOG);
                    logHelper.writeLog();

                    // ダイアログを生成
                    dialog = BaseDialog.createDialog(this.getParentFrame(),
                                                     getParentFrame().getTitle(),
                                                     ((AbstractCsMessage) csMessage).getOccurenceTimeStamp(),
                                                     DialogConstants.BUTTON_KIND_OK,
                                                     DialogConstants.MESSAGE_KIND_ERROR,
                                                     ((AbstractCsMessage) csMessage).getDialogMessageId(),
                                                     ((AbstractCsMessage) csMessage).getDialogMessage());
                }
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
                MHH.debug("NoticeInfoEventThread#action end");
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
        parentFrame.unLockFrame();
    }
}

/*
 * $Log: NoticeInfoEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */