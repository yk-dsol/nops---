package jp.co.ntt_f.ops.client.support.general.menuindicator.menuindicator;

import java.lang.reflect.InvocationTargetException;
import javax.swing.SwingUtilities;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.AbstractAsyncFrame;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.MonitoringDialog;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.control.AbstractMonitoringEventThread;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] ユーザ識別ポップアップメニューの生成を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] 認証 API による属性情報取得に成功した場合にのみ、
 *            ユーザ識別ポップアップメニューの生成及び表示を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/04 CWK2-0084MA 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/08/04 西村 正英 初版
 */
final class CreateUserDistingPopupMenuThread extends AbstractMonitoringEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CreateUserDistingPopupMenuThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(CreateUserDistingPopupMenuThread.class);

    /**
     * 認証 API の認証に成功したかどうかを示します。
     */
    private boolean isAttestationSuccess = false;

    /**
     * エラーダイアログです。
     */
    private MonitoringDialog errorDialog;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame 処理中ダイアログの親フレーム
     */
    CreateUserDistingPopupMenuThread(AbstractAsyncFrame newParentFrame) {

        super(newParentFrame, false);
    }

    /**
     * <p>[概 要] run() メソッドから最初に呼び出されます。preAction() の前の処理です。</p>
     * <p>[詳 細] createRunningDialog() で作成したダイアログを runningDialog へ設定し
     *            そのダイアログが null でない場合はそのダイアログを表示します。</p>
     * <p>[備 考] このメソッドでは suspendEventDispatch が true の場合は、
     *            非同期処理画面へ監視イベントの通知を中断していません。</p>
     */
    protected void initialize() {
    }

    /**
     * <p>[概 要] イベント処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void action() {

        if (MHH.isDebug()) {

            MHH.debug("メニューインジケータ機能：ユーザ識別ポップアップメニューの生成を非同期で行う為のスレッド開始");
        }

        // 端末共通情報を取得
        ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
        // 認証 API の認証に成功したかどうかを示すフラグを取得
        isAttestationSuccess = ((MenuIndicatorCL)this.getParentFrame()).setCyokkinUser();

        // 認証に成功した場合
        if (isAttestationSuccess) {

            // ユーザ識別ポップアップメニューを生成
            ((MenuIndicatorCL)this.getParentFrame()).createUserDistingPopupMenu();
        } else {

            // 処理異常ログを出力
            ErrorLogHelper logHelper = new ErrorLogHelper();
            logHelper.setExecutorName(this.getParentFrame().getTitle());
            logHelper.setUserId(clientInfo.getUserId());
            logHelper.setMessageId("LI01006");
            logHelper.writeLog();

            // エラーダイアログを生成
            errorDialog = MonitoringDialog.createDialog(this.getParentFrame(),
                                                        this.getParentFrame().getTitle(),
                                                        null,
                                                        DialogConstants.BUTTON_KIND_OK,
                                                        DialogConstants.MESSAGE_KIND_WARNING,
                                                        "CI01001");

            // ダイアログ識別用の文字列を設定
            ((MenuIndicatorCL)this.getParentFrame()).setDialogType("apiInfomation");
        }

        if (MHH.isDebug()) {

            MHH.debug("メニューインジケータ機能：ユーザ識別ポップアップメニューの生成を非同期で行う為のスレッド終了");
        }
    }

    /**
     * <p>[概 要] action() の後の terminate() 前の処理です。</p>
     * <p>[詳 細] runningDialog が null で無い場合は runningDialog のダイアログを破棄します。</p>
     * <p>[備 考] このメソッドでは suspendEventDispatch が true の場合は
     *            非同期処理画面へ監視イベントの通知を中断しています。</p>
     */
    protected void preTerminate() {
    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] エラーダイアログが存在する場合は表示します。</p>
     * <p>[備 考] このメソッドでは非同期処理画面へ監視イベントの通知を中断しています。</p>
     */
    protected void terminate() {

        // 認証に成功した場合
        if (isAttestationSuccess) {

            // ユーザ識別ポップアップメニューを表示
            ((MenuIndicatorCL)this.getParentFrame()).showUserDistingPopupMenu();
        } else {

            // エラーダイアログを画面の中央に移動
            errorDialog.setBounds(ClientUtil.getCenterRectangle(errorDialog.getWidth(), errorDialog.getHeight()));

            try {

                // AWTイベントディスパッチスレッドで非同期的に実行
                SwingUtilities.invokeAndWait(new Runnable() {
                    public void run() {
                        // エラーダイアログを表示
                        errorDialog.showDialog();
                    }
                });
            } catch (InterruptedException e) {

                // 対応する必要はありません
            } catch (InvocationTargetException e) {

                // 対応する必要はありません
            }
        }
    }
}

/*
 * $Log: CreateUserDistingPopupMenuThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */