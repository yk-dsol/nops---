package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.opefstactsptlist;

import javax.swing.SwingUtilities;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.LogUtil;
import jp.co.ntt_f.ops.client.base.control.AbstractEventThread;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.exception.ClientTimeoutException;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListJokenMoveResBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListSrchReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListUpdResBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListYusenChgResBO;

/**
 * <p>[概 要] オペレータ初動サポート一覧画面のイベント処理を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] DBアクセス時に呼ばれます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/12/13 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/13 胡　佳平  初版
 */
public class OpeFstActSptListExecThread  extends AbstractEventThread {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeFstActSptListExecThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 処理例外の場合のメッセージIDです。
     */
    protected static final String EXCEPTION_ERROR = "CZ00102";

    /**
     * 接続に失敗した場合に出力する画面用のメッセージ ID です。
     */
    protected static final String C_CONNECTION_ERROR = "CZ00103";

    /**
     * 接続に失敗した場合に出力する画面用のメッセージ ID です。
     */
    protected static final String C_CONNECTION_TIMEOUT_ERROR = "CZ00104";
    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージ ID です。
     */
    protected static final String CONNECTION_ERROR_LOG = "LZ00102";

    /**
     * 接続時タイムアウトの場合に出力する異常ログのメッセージ ID です。
     */
    protected static final String TIMEOUT_ERROR_LOG = "LZ00103";

    /**
     * リクエスト用ビジネスオブジェクトです。
     */
    private AbstractCsMessage reqMessage = null;

    /**
     * レスポンス用ビジネスオブジェクトです。
     */
    private AbstractCsMessage resMessage = null;

    /**
     * 簡易しきい値作成ウィザード画面のオブジェクトです。
     */
    private AbstractFrame parentFrame = null;

    /**
     * ダイアログです。
     */
    private BaseDialog popupDialog = null;
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param frame 処理中ダイアログの親フレーム
     * @param message message
     */
    public OpeFstActSptListExecThread(AbstractFrame frame,
                                    AbstractCsMessage message) {
        super(frame, false);
        this.parentFrame = frame;
        this.reqMessage = message;
    }
    /**
     * <p>[概 要] イベント処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void action() {

        try {
            parentFrame.setEnabled(true);
            parentFrame.lockFrame();
            //送信元情報を設定する
            reqMessage.setSenderFunctionId(parentFrame.getFunctionId());
            reqMessage.setSenderFunctionName(parentFrame.getTitle());

            // 非常中パス
            ICsMessage response = (AbstractCsMessage)(
                    CommunicationClient.getInstance()).sendReceiveByTempraryPath(reqMessage);

            resMessage = (AbstractCsMessage) response;
            final AbstractCsMessage finalresMessage = resMessage;

            SwingUtilities.invokeLater(new Runnable() {
                public void run() {
                    if (parentFrame instanceof OpeFstActSptListCL) {
                        ((OpeFstActSptListCL)parentFrame).receiveMessage(finalresMessage);
                    } else {
                        // 更新
                        if (finalresMessage instanceof OpeFstActSptListUpdResBO) {
                            OpeFstActSptListUpdResBO resBO = (OpeFstActSptListUpdResBO) finalresMessage;
                            // 対応分類
                            if (parentFrame instanceof OpeFstActSptListTaiouEntryChgCL) {
                                OpeFstActSptListTaiouEntryChgCL opefstactsptListTaiouEntryChgCL =
                                    (OpeFstActSptListTaiouEntryChgCL) parentFrame;
                                opefstactsptListTaiouEntryChgCL
                                        .recieveMessage(resBO);
                                // アラーム
                            } else if (parentFrame instanceof OpeFstActSptListNoticeInfoEntryChgCL) {
                                OpeFstActSptListNoticeInfoEntryChgCL opefstactsptListSysalmEntryChgCL =
                                    (OpeFstActSptListNoticeInfoEntryChgCL) parentFrame;
                                opefstactsptListSysalmEntryChgCL
                                        .recieveMessage(resBO);
                            }
                        }
                        // 移動
                        if (finalresMessage instanceof OpeFstActSptListJokenMoveResBO) {
                            OpeFstActSptListJokenMoveResBO resBO = (OpeFstActSptListJokenMoveResBO) finalresMessage;
                            OpeFstActSptListJokenMoveCL opefstactsptListJoukenMoveCL =
                                (OpeFstActSptListJokenMoveCL) parentFrame;
                            opefstactsptListJoukenMoveCL.recieveMessage(resBO);
                        }
                        // 優先順位変更
                        if (finalresMessage instanceof OpeFstActSptListYusenChgResBO) {
                            OpeFstActSptListYusenChgResBO resBO = (OpeFstActSptListYusenChgResBO) finalresMessage;
                            OpeFstActSptListYusenChgCL opefstactsptListYusenChgCL =
                                (OpeFstActSptListYusenChgCL) parentFrame;
                            opefstactsptListYusenChgCL.recieveMessage(resBO);
                        }
                    }
                 }
             });

        } catch (ConnectException e1) {
            // システム異常ログを出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(parentFrame.getTitle());
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(CONNECTION_ERROR_LOG);
            logHelper.setMessageValues(new String[] {"端末～業務・配信サーバ"});
            logHelper.writeLog();
            //接続異常エラーダイアログ表示
            popupDialog = BaseDialog.createDialog(
                                                parentFrame,
                                                parentFrame.getTitle(),
                                               (String)null,
                                               DialogConstants.BUTTON_KIND_OK,
                                               DialogConstants.MESSAGE_KIND_ERROR,
                                               C_CONNECTION_ERROR,
                                               new String[] {"端末", "業務サーバ"}
                                            );

        } catch (ClientTimeoutException e2) {
            // システム異常ログを出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(parentFrame.getTitle());
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(TIMEOUT_ERROR_LOG);
            logHelper.setMessageValues(new String[] {"端末～業務・配信サーバ"});
            logHelper.writeLog();
            //タイムアウトエラーダイアログ表示
            popupDialog = BaseDialog.createDialog(
                                               parentFrame,
                                               parentFrame.getTitle(),
                                               (String)null,
                                               DialogConstants.BUTTON_KIND_OK,
                                               DialogConstants.MESSAGE_KIND_ERROR,
                                               C_CONNECTION_TIMEOUT_ERROR,
                                               new String[] {"端末", "業務サーバ"}
                                            );
        } catch (Exception e3) {
            //エラーログ出力
            //エラーログ
            FatalErrorLogHelper logHelper = LogUtil.createFatalErrorLogHelper(
                    parentFrame.getTitle(), ClientCommonInfo
                            .getInstance().getUserId(),
                    new BusinessComponentException(e3.getMessage(), e3));
            logHelper.writeLog();

            //その他のエラーダイアログ表示
            popupDialog = BaseDialog.createDialog(
                                               parentFrame,
                                               parentFrame.getTitle(),
                                               null,
                                               DialogConstants.BUTTON_KIND_OK,
                                               DialogConstants.MESSAGE_KIND_ERROR,
                                               EXCEPTION_ERROR
                                            );
        } finally {
            // 画面操作を有効
            if (parentFrame != null) {
                parentFrame.unLockFrame();
            }
            if (popupDialog != null) {
                if (parentFrame instanceof OpeFstActSptListCL) {
                    if (reqMessage instanceof OpeFstActSptListSrchReqBO) {
                        if (((OpeFstActSptListCL)parentFrame).isInit()) {
                            ((OpeFstActSptListCL)parentFrame).dialogStat = OpeFstActSptListConstants.DIALOG_GAME_CLOSE;
                            ((OpeFstActSptListCL)parentFrame).dialog = popupDialog;
                        } else {
                            ((OpeFstActSptListCL)parentFrame).dialogStat = OpeFstActSptListConstants.DIALOG_LIST_RETURN;
                        }
                    }
                }
                popupDialog.showDialog();
            }
        }
    }
    /**
     * <p>[概 要] 終了前処理を実行します。</p>
     * <p>[詳 細] 処理中ダイアログを消去します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void preTerminate() {
    }
    /**
     * <p>[概 要] スレッド処理結果返さない設定する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void disable() {
        parentFrame = null;
    }
}
