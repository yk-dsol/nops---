package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.taiounoticeinfowiz.base;

import java.util.ArrayList;
import java.util.List;

import javax.swing.SwingUtilities;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.LogUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.exception.ClientTimeoutException;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.common.AbstractWizPanel;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.common.AbstractWizardFrame;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.common.WizardComExecThread;

/**
 * <p>[概 要] 複数のリクエストイベント処理をリストで行う為のスレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2008/2/18 v3_2-35 新規</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/2/18 尹 星晋 初版
 */
public class PluralRequestExecThread extends WizardComExecThread {

    /**
     * 履歴情報格納変数です。
     */
    protected static final String rcsid = "$Id: PluralRequestExecThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";
    /**
     * 対応分類・アラーム作成ウィザード画面のオブジェクトです。
     */
    private AbstractWizPanel parentPanel = null;
    /**
     * 対応分類・アラーム作成ウィザードの親フレームです。
     */
    private AbstractTaiouNoticeInfoWizCL parentFrame = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFrame 処理中ダイアログの親フレーム
     * @param newMessage message
     */
    public PluralRequestExecThread(AbstractWizardFrame newFrame, AbstractCsMessage newMessage) {
        super(newFrame, newMessage);
    }
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFrame 処理中ダイアログの親フレーム
     * @param newMessage message
     * @param newPanel 親パネル
     */
    public PluralRequestExecThread(AbstractTaiouNoticeInfoWizCL newFrame, AbstractWizPanel newPanel,
                                    AbstractCsMessage newMessage) {
        super(newFrame, newMessage);
        parentFrame = newFrame;
        parentPanel = newPanel;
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

            List resMessageList = new ArrayList();

            //送信元情報を設定する
            reqMessage.setSenderFunctionId(parentFrame.getFunctionId());
            reqMessage.setSenderFunctionName(parentFrame.getFunctionName());

            //非常中パス
            ICsMessage response = (AbstractCsMessage)(
                    CommunicationClient.getInstance()).sendReceiveByTempraryPath(reqMessage);

            resMessage = (AbstractCsMessage) response;
            resMessageList.add(resMessage);


            //送信元情報を設定する
            reqMessage = ((IGetSecondReqMessage) parentPanel).getSecondReqMessage(resMessage);
            reqMessage.setSenderFunctionId(parentFrame.getFunctionId());
            reqMessage.setSenderFunctionName(parentFrame.getFunctionName());

            //非常中パス
            response = (AbstractCsMessage)(
                    CommunicationClient.getInstance()).sendReceiveByTempraryPath(reqMessage);

            resMessage = (AbstractCsMessage) response;
            resMessageList.add(resMessage);

            final List finalresMessageList = resMessageList;

            SwingUtilities.invokeLater(new Runnable() {
                public void run() {
                     parentFrame.receiveMessage(finalresMessageList);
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

}

/*
 * $Log: PluralRequestExecThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
