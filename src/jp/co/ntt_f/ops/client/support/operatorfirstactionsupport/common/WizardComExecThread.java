package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.common;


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
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.kannithrhldwiz.KanniThrhldWizCL;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.taiounoticeinfowiz.base.AbstractTaiouNoticeInfoWizCL;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComComboListGetReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.kannithrhldwiz.KanniThrhldWizReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.taiounoticeinfowiz.TaiouNoticeInfoWizReqBO;
/**
 * <p>[概 要] ウィザード共通のイベント処理を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/21 v3_2-35 新規</p>
 * <p>[履 歴] 2008/04/15 CW32-0475 SI修正</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/21 尹 星晋 初版
 * @author 2008/04/15 胡 佳平 CW32-0475 SI修正
 */
public class WizardComExecThread extends AbstractEventThread {

    /**
     * 履歴情報格納変数です。
     */
    protected static final String rcsid = "$Id: WizardComExecThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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
    protected AbstractCsMessage reqMessage = null;

    /**
     * レスポンス用ビジネスオブジェクトです。
     */
    protected AbstractCsMessage resMessage = null;

    /**
     * 簡易しきい値作成ウィザード画面のオブジェクトです。
     */
    protected AbstractWizardFrame parentFrame = null;

    /**
     * ダイアログです。
     */
    protected BaseDialog popupDialog = null;
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param frame 処理中ダイアログの親フレーム
     * @param message message
     */
    public WizardComExecThread(AbstractWizardFrame frame,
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
            SwingUtilities.invokeLater(new Runnable() {
                public void run() {
                    parentFrame.setEnabled(true);
                    parentFrame.lockFrame();
                }
            });

            //送信元情報を設定する
            reqMessage.setSenderFunctionId(parentFrame.getFunctionId());
            reqMessage.setSenderFunctionName(parentFrame.getFunctionName());

            // 非常中パス
            ICsMessage response = (AbstractCsMessage)(
                    CommunicationClient.getInstance()).sendReceiveByTempraryPath(reqMessage);

            resMessage = (AbstractCsMessage) response;

            final AbstractCsMessage finalresMessage = resMessage;

            SwingUtilities.invokeLater(new Runnable() {
               public void run() {
                    parentFrame.receiveMessage(finalresMessage);
                }
            });


        } catch (ConnectException e1) {
            // システム異常ログを出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(parentFrame.getFunctionName());
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(CONNECTION_ERROR_LOG);
            logHelper.setMessageValues(new String[] {"端末～業務・配信サーバ"});
            logHelper.writeLog();
            //接続異常エラーダイアログ表示
            popupDialog = BaseDialog.createDialog(
                                                parentFrame,
                                                parentFrame.getFunctionName(),
                                               (String)null,
                                               DialogConstants.BUTTON_KIND_OK,
                                               DialogConstants.MESSAGE_KIND_ERROR,
                                               C_CONNECTION_ERROR,
                                               new String[] {"端末", "業務サーバ"}
                                            );

        } catch (ClientTimeoutException e2) {
            // システム異常ログを出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(parentFrame.getFunctionName());
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(TIMEOUT_ERROR_LOG);
            logHelper.setMessageValues(new String[] {"端末～業務・配信サーバ"});
            logHelper.writeLog();
            //タイムアウトエラーダイアログ表示
            popupDialog = BaseDialog.createDialog(
                                               parentFrame,
                                               parentFrame.getFunctionName(),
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
                    parentFrame.getFunctionName(), ClientCommonInfo
                            .getInstance().getUserId(),
                    new BusinessComponentException(e3.getMessage(), e3));
            logHelper.writeLog();

            //その他のエラーダイアログ表示
            popupDialog = BaseDialog.createDialog(
                                               parentFrame,
                                               parentFrame.getFunctionName(),
                                               null,
                                               DialogConstants.BUTTON_KIND_OK,
                                               DialogConstants.MESSAGE_KIND_ERROR,
                                               EXCEPTION_ERROR
                                            );
        } finally {
            if (popupDialog != null) {
                // 普通表示
                parentFrame.unLockFrame();
                dialogAtoShoriSetting();
            }
        }
    }
    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] ダイアログが存在する場合は、ダイアログを表示します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void terminate() {

        if (popupDialog != null) {
            // ダイアログが存在する場合

            // AWTイベントディスパッチスレッドで非同期的に実行
            SwingUtilities.invokeLater(new Runnable() {
                public void run() {
                    // ダイアログを表示
                    popupDialog.showDialog();
                }
            });
        }
    }
    /**
     * <p>[概 要] ダイアログ後処理設定</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void dialogAtoShoriSetting() {
        parentFrame.setDialogType(AbstractWizardFrame.DIALOG_DO_NOTHING);
        // 簡易しきい値
        if (parentFrame instanceof KanniThrhldWizCL) {
            if (reqMessage instanceof KanniThrhldWizReqBO) {
                // 簡易しきい値初期表示の場合
                if (((KanniThrhldWizReqBO)reqMessage).getReqSbt() == KanniThrhldWizReqBO.REQSBT_INIT) {
                    parentFrame.setDialogType(AbstractWizardFrame.DIALOG_PROCRESULT_ERR);
                    return;
                }
                if (((KanniThrhldWizReqBO)reqMessage).getReqSbt() == KanniThrhldWizReqBO.REQSBT_GENYOCHK) {
                    // 現用チェックの場合
                    parentFrame.setDialogType(AbstractWizardFrame.DIALOG_RETURN);
                    return;
                }
                // CW32-0475 SI追加開始
                // 重複チェックの場合、またはDB更新要求の場合
                if (((KanniThrhldWizReqBO)reqMessage).getReqSbt() == KanniThrhldWizReqBO.REQSBT_REPEATCHK
                        || ((KanniThrhldWizReqBO)reqMessage).getReqSbt() == KanniThrhldWizReqBO.REQSBT_DBUPD) {
                    parentFrame.setDialogType(AbstractWizardFrame.DIALOG_CONFIRM_ERR);
                    return;
                }
                // CW32-0475 SI追加終了
            }
            // コンボ・一覧リスト取得の場合
            if (reqMessage instanceof OpeFstActSptComComboListGetReqBO) {
                OpeFstActSptComComboListGetReqBO listGetResBO =
                    (OpeFstActSptComComboListGetReqBO) reqMessage;
                // コンボリスト種別取得
                int []comboSbtList = listGetResBO.getComboSbt();
                // 一覧リスト種別
                int []listSbt = listGetResBO.getListSbt();
                for (int i = 0; comboSbtList != null && i < comboSbtList.length; i++) {
                    // 県域取得の場合
                    if (comboSbtList[i] == OpeFstActSptComComboListGetReqBO.COMBOSBT_EIGYO) {
                        parentFrame
                                .setDialogType(AbstractWizardFrame.DIALOG_RETURN);
                        return;
                    }
                    // フロア取得の場合
                    if (comboSbtList[i] == OpeFstActSptComComboListGetReqBO.COMBOSBT_FLOOR) {
                        parentFrame
                                .setDialogType(AbstractWizardFrame.DIALOG_RETURN);
                        return;
                    }
                }
                for (int i = 0; listSbt != null && i < listSbt.length; i++) {
                    // 計測内容
                    if (listSbt[i] == OpeFstActSptComComboListGetReqBO.LISTSBT_KEISOKU) {
                        parentFrame
                                .setDialogType(AbstractWizardFrame.DIALOG_RETURN);
                        return;
                    }
                }
            }
        }
        //対応分類・アラーム
        if (parentFrame instanceof AbstractTaiouNoticeInfoWizCL) {
            if (reqMessage instanceof TaiouNoticeInfoWizReqBO) {
                // 対応分類・アラム初期表示の場合
                if (((TaiouNoticeInfoWizReqBO)reqMessage).getReqSbt() == TaiouNoticeInfoWizReqBO.REQSBT_INIT) {
                    parentFrame.setDialogType(AbstractWizardFrame.DIALOG_PROCRESULT_ERR);
                    return;
                }
                if (((TaiouNoticeInfoWizReqBO)reqMessage).getReqSbt() == TaiouNoticeInfoWizReqBO.REQSBT_GENYOCHK) {
                    parentFrame.setDialogType(AbstractWizardFrame.DIALOG_RETURN);
                    return;
                }
                // CW32-0475 SI追加開始
                // 重複チェックの場合、またはDB更新要求の場合
                if (((TaiouNoticeInfoWizReqBO)reqMessage).getReqSbt() == TaiouNoticeInfoWizReqBO.REQSBT_REPEATCHK
                        || ((TaiouNoticeInfoWizReqBO)reqMessage).getReqSbt() == TaiouNoticeInfoWizReqBO.REQSBT_DBUPD) {
                    parentFrame.setDialogType(AbstractWizardFrame.DIALOG_CONFIRM_ERR);
                    return;
                }
                // CW32-0475 SI追加終了
            }
                //コンボ・一覧リスト取得の場合
            if (reqMessage instanceof OpeFstActSptComComboListGetReqBO) {
                OpeFstActSptComComboListGetReqBO listGetResBO =
                    (OpeFstActSptComComboListGetReqBO) reqMessage;
                // コンボリスト種別取得
                int []comboSbtList = listGetResBO.getComboSbt();

                for (int i = 0; comboSbtList != null && i < comboSbtList.length; i++) {
                    // 県域取得の場合
                    if (comboSbtList[i] == OpeFstActSptComComboListGetReqBO.COMBOSBT_TAIOUBUNRUI
                            || comboSbtList[i] == OpeFstActSptComComboListGetReqBO.COMBOSBT_SISNKAI
                            || comboSbtList[i] == OpeFstActSptComComboListGetReqBO.COMBOSBT_SOTIGN_SOTISBT
                            || comboSbtList[i] == OpeFstActSptComComboListGetReqBO.COMBOSBT_EIGYO
                            || comboSbtList[i] == OpeFstActSptComComboListGetReqBO.COMBOSBT_FLOOR
                            || comboSbtList[i] == OpeFstActSptComComboListGetReqBO.COMBOSBT_KEIHOUSBT) {
                        parentFrame
                                .setDialogType(AbstractWizardFrame.DIALOG_RETURN);
                        return;
                    }
                }
            }
        }
    }
}

/*
 * $Log: WizardComExecThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
