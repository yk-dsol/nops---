package jp.co.ntt_f.ops.client.support.general.login.login;

import java.lang.reflect.InvocationTargetException;
import javax.swing.SwingUtilities;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.AbstractEventThread;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.support.general.login.changepassword.ChangePasswordCL;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttf.sso.common.SSOConst;
import jp.co.nttf.sso.wrapper.SSOFacade;

/**
 * <p>[概 要] ログイン処理を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] ログイン処理の際に処理中ダイアログを生成し、表示します。
 *            ユーザーの認証結果が正常の場合は、待機中の全てのスレッドを再開します。
 *            ユーザーの認証結果が異常の場合は、処理中ダイアログを消去後に生成した警告ダイアログを表示します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/2/14 CWK2-0260 PT 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/2/14 西村 正英 初版
 */
public final class LoginProcessThread extends AbstractEventThread  {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: LoginProcessThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(LoginProcessThread.class);

    /**
     * ログイン ID です。
     */
    private String loginId;

    /**
     * パスワードです。
     */
    private String password;

    /**
     * 警告ダイアログです。
     */
    private BaseDialog warningDialog;

    /**
     * ログインが成功したかどうかを示します。
     */
    private boolean succeeded = false;

    /**
     * パスワードの有効期限が切れたかどうかを示します。
     */
    private boolean expired = false;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame 処理中ダイアログの親フレーム
     * @param newLoginId     ログイン ID
     * @param newPassword    パスワード
     */
    public LoginProcessThread(AbstractFrame newParentFrame, String newLoginId, String newPassword) {

        super(newParentFrame, false);
        this.loginId = newLoginId;
        this.password = newPassword;
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 処理中ダイアログを生成します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void initialize() {

        // 処理中ダイアログを生成
        LoginProcessDialogHelper.getInstance().createProcessDialog(getParentFrame());
    }

    /**
     * <p>[概 要] イベント前処理を実行します。</p>
     * <p>[詳 細] 処理中ダイアログを表示します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void preAction() {

        // 処理中ダイアログを表示
        LoginProcessDialogHelper.getInstance().showProcessDialog();
    }

    /**
     * <p>[概 要] イベント処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void action() {

        // デバック出力の場合
        if (MHH.isDebug()) {

            MHH.debug("ログイン機能：ログイン処理を非同期で行う為のスレッド開始");
        }

        // アクセスチケットの格納領域を生成
        StringBuffer ticketBuffer = new StringBuffer();
        // 認証 API を取得（初回のアクセスチケットは null）
        SSOFacade ssof = SSOFacade.getInstance(null);

        // 認証 API の取得に成功した場合
        if (ssof != null) {

            // ログイン結果を取得
            int result = ssof.login(loginId, password, ticketBuffer);

            // デバック出力の場合
            if (MHH.isDebug()) {

                MHH.debug("ログインする際に使用するログインID       ：【" + loginId + "】");
                MHH.debug("ログインする際に使用するパスワード       ：【" + password + "】");
                MHH.debug("ログインする際に使用するアクセスチケット ：【" + ticketBuffer + "】");
                MHH.debug("ログイン結果                             ：【" + result + "】");
            }

            // ログインした結果が正常の場合
            if (result == SSOConst.SSO_MSG_GENERAL_SUCCESS) {

                // 端末共通情報を取得
                ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
                // ユーザ ID を設定
                clientInfo.setUserId(loginId);
                // アクセスチケットを設定
                clientInfo.setAccessTicket(ticketBuffer.toString());

                succeeded = true;

                // ログイン画面にログインが完了したことを通知
                ((LoginCL)getParentFrame()).loginCompletion();
            // ログイン ID が null の場合
            } else if (result == SSOConst.SSO_MSG_GENERAL_NULL_LOGIN_ID) {

                // 警告ダイアログを生成
                warningDialog = BaseDialog.createDialog(this.getParentFrame(),
                                                        this.getParentFrame().getTitle(),
                                                        null,
                                                        DialogConstants.BUTTON_KIND_OK,
                                                        DialogConstants.MESSAGE_KIND_WARNING,
                                                        "CI04002");
            // パスワード が null の場合
            } else if (result == SSOConst.SSO_MSG_GENERAL_NULL_PASSWORD) {

                // 警告ダイアログを生成
                warningDialog = BaseDialog.createDialog(this.getParentFrame(),
                                                        this.getParentFrame().getTitle(),
                                                        null,
                                                        DialogConstants.BUTTON_KIND_OK,
                                                        DialogConstants.MESSAGE_KIND_WARNING,
                                                        "CI04003");
            // パスワードが期限切れの場合
            } else if (result == SSOConst.SSO_MSG_LOGIN_WARN_EXPIRED) {

                expired = true;
            // 上記以外の場合（認証に失敗）
            } else {

                // 処理異常ログを出力
                ErrorLogHelper logHelper = new ErrorLogHelper();
                logHelper.setExecutorName(this.getParentFrame().getTitle());
                logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
                logHelper.setMessageId("LI02001");
                logHelper.writeLog();

                // 警告ダイアログを生成
                warningDialog = BaseDialog.createDialog(this.getParentFrame(),
                                                        this.getParentFrame().getTitle(),
                                                        null,
                                                        DialogConstants.BUTTON_KIND_OK,
                                                        DialogConstants.MESSAGE_KIND_WARNING,
                                                        "CI04001");
            }
        // 上記以外の場合（認証 API の取得に失敗した場合）
        } else {

            // 警告ダイアログを生成
            warningDialog = BaseDialog.createDialog(this.getParentFrame(),
                                                    this.getParentFrame().getTitle(),
                                                    null,
                                                    DialogConstants.BUTTON_KIND_OK,
                                                    DialogConstants.MESSAGE_KIND_WARNING,
                                                    "CI04001");
        }

        // デバック出力の場合
        if (MHH.isDebug()) {

            MHH.debug("ログイン機能：ログイン処理を非同期で行う為のスレッド終了");
        }
    }

    /**
     * <p>[概 要] 終了前処理を実行します。</p>
     * <p>[詳 細] 処理中ダイアログを消去します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void preTerminate() {

        // ログインに失敗した場合
        if (!succeeded) {

            // 処理中ダイアログを終了
            LoginProcessDialogHelper.getInstance().closeProcessDialog(false);
        }
    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 処理中ダイアログを消去後の処理です。</p>
     */
    protected void terminate() {

        // 警告ダイアログが存在する場合
        if (warningDialog != null) {

            try {

                // AWTイベントディスパッチスレッドで非同期的に実行
                SwingUtilities.invokeAndWait(new Runnable() {
                    public void run() {
                        // 警告ダイアログを表示
                        warningDialog.showDialog();
                    }
                });
            } catch (InterruptedException e) {

                // 対応する必要はありません
            } catch (InvocationTargetException e) {

                // 対応する必要はありません
            }
        } else {

            // パスワードが期限切れの場合
            if (expired) {

                // パスワード変更画面を表示
                ChangePasswordCL changePasswordCL = new ChangePasswordCL();
                changePasswordCL.receiveParameter(this.getParentFrame(), loginId);
                changePasswordCL.setVisible(true);
            }
        }
    }
}

/*
 * $Log: LoginProcessThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */