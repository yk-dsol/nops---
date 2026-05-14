package jp.co.ntt_f.ops.client.support.general.login.login;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
// CWK2-0260 PT 対応により削除
//import java.text.SimpleDateFormat;
// CWK2-0260 PT 対応により削除
//import java.util.Date;
import javax.swing.JPasswordField;
// CWK2-0260 PT 対応により削除
//import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
//III-V1-5-1 追加行
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
// IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.util.GraphicsUtil;
// CWK2-0260 PT 対応により削除
//import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
// CWK2-0260 PT 対応により追加
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
// CWK2-0260 PT 対応により削除
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
import jp.co.ntt_f.ops.client.base.util.AlphaNumericPlainDocument;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
// CWK2-0260 PT 対応により削除
//import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
// CWK2-0260 PT 対応により削除
//import jp.co.ntt_f.ops.client.support.general.login.changepassword.ChangePasswordCL;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
// CWK2-0260 PT 対応により削除
//import jp.co.nttf.sso.common.SSOConst;
// CWK2-0260 PT 対応により削除
//import jp.co.nttf.sso.wrapper.SSOFacade;

/**
 * <p>[概 要] ログイン画面です。</p>
 * <p>[詳 細] 認証 API を取得し、ユーザ認証を行います。</p>
 * <p>[備 考] この画面はメインスレッドから表示されることを想定しており、この画面が
 *            表示されてから閉じられるまでの間、この画面を表示しようとしたスレッドは
 *            待ち状態に突入する点に注意して下さい。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2006/2/14 CWK2-0260 PT 対応。
 *            2007/06/04 故障管理ID:0000354 対応
 *            2017/08/07 III-V1-5-1 変更</p>
 *            2026/04/15 IV-V1-2-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.5 $</p>
 * @author 安藤 友一
 * @author 2006/2/14 西村 正英 CWK2-0260 PT 対応
 * @author 2007/06/04 方頴慧 故障管理ID:0000354 対応
 * @author 2017/08/07 土屋 裕児  III-V1-5-1 変更
 * @author 2026/04/15 久保田 萌実 IV-V1-2-1 変更
 */
public final class LoginCL extends AbstractFrame {

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(LoginCL.class);

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: LoginCL.java,v 1.5 2017/08/07 08:43:24 k-iijima Exp $";

    /**
     * 機能 ID にログインの画面 ID を設定します。
     */
    private static final String FUNCTION_ID = "I040100";

    // III-V1-5-1 変更開始
    // ログイン画面の画面名が、サイト切替機能の追加により変更になるため修正
//    /**
//     * 機能名にログインの画面名を設定します。
//     */
//    private static final String FUNCTION_NAME = "ログイン";
    /**
     * ログインの画面名を設定します。
     */
    private static final String DISPLAY_NAME = "ログイン";
    
    /**
     * システム名を設定します。
     */
    private static final String SYSTEM_NAME = "通信ビル監視システム";
    
    /**
     * 機能名を設定します。
     */
    private static final String SWITCH_SITE_FUNCTION_NAME = "サイト切替切戻";
    // III-V1-5-1 変更終了
    
    /**
     * 認証に失敗した場合に出力するダイアログのメッセージＩＤです。
     * CWK2-0260 PT 対応により削除
     */
//    private static final String LOGIN_ERROR = "CI04001";

    /**
     * 認証に失敗した場合に出力するダイアログのメッセージＩＤです。
     * CWK2-0260 PT 対応により削除
     */
//    private static final String LOGINID_NULL_ERROR = "CI04002";

    /**
     * 認証に失敗した場合に出力するダイアログのメッセージＩＤです。
     * CWK2-0260 PT 対応により削除
     */
//    private static final String PASSWORD_NULL_ERROR = "CI04003";

    /**
     * 認証に失敗した場合に出力するログメッセージIDです。
     * CWK2-0260 PT 対応により削除
     */
//    private static final String SSO_LOGIN_ERROR = "LI02001";

    /**
     * 入力可能最大バイト数です。
     */
    private static final int INPUT_MAX_BYTE = 256;

    /**
     * メインパネルです。
     */
    private BasePanel mainPanel = null;

    /**
     * ログイン ID ラベルです。
     */
    private BaseLabel loginIdLbl = null;

    /**
     * ログイン ID テキストフィールドです。
     */
    private BaseTextField loginIdTxtFld = null;

    /**
     * パスワードラベルです。
     */
    private BaseLabel passwordLbl = null;

    /**
     * パスワードテキストフィールドです。
     */
    private JPasswordField passwordTxtFld = null;

    /**
     * ログインボタンです。
     */
    private BaseButton loginBtn = null;

    /**
     * 閉じるボタンです。
     */
    private BaseButton closeBtn = null;

    /**
     * この画面がクローズされているかどうかを示します。
     */
    private boolean closed = false;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public LoginCL() {
        super(true, false, 0);
        initialize();
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 画面の設定及びディスパッチャーにCS間メッセージのリスナーを登録します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {
        // 初期設定です。

        // 機能IDを設定します。
        this.setFunctionId(FUNCTION_ID);
        
        // III-V1-5-1 変更開始
        // サイト切替切戻判断フラグをもとに、ログイン画面のタイトルをサイト切替切戻、または通信ビル監視に変更する。
        String functionName;
        if (ClientCommonInfo.getInstance().isSwitchSiteFlg()) {
            functionName = SWITCH_SITE_FUNCTION_NAME;
        } else {
            // III-V1-5-1 修正行
//            functionName = FUNCTION_NAME;
            functionName = SYSTEM_NAME;
        }
        // III-V1-5-1 変更終了

        // III-V1-5-1 変更開始
//        // タイトルを設定します。
//        this.setTitle(FUNCTION_NAME);
        // タイトルを設定します。
        this.setTitle(functionName + "　" + DISPLAY_NAME);
        // III-V1-5-1 変更終了

        // 実行時及び本番環境ではコメントアウト(VisualEditor編集用)
        //this.setBounds(0, 0, 270, 250);
        // 実行時及び本番環境ではコメント解除(実行時及び本番環境用)
        // III-V1-5-1 修正行
//        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 270, 250));
        // IV-V1-2-1 変更行
        // this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 320, 250));
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 320 + GraphicsUtil.WINDOW_MARGIN_RIGHT + GraphicsUtil.WINDOW_MARGIN_LEFT, 250 + GraphicsUtil.WINDOW_MARGIN_TOP + GraphicsUtil.WINDOW_MARGIN_BOTTOM));
        
        this.setContentPane(getMainPanel());

        // フォーカストラヴァーサルポリシーを生成します。
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        // 「ログインIDテキストフィールド」をフォーカスオーダーの最初に設定します。
        order.addOrderComponent(getLoginIdTxtFld());
        // 「パスワードテキストフィールド」をフォーカスオーダーの最初に設定します。
        order.addOrderComponent(getPasswordTxtFld());
        // 「ログインボタン」をフォーカスオーダー次に設定します。
        order.addOrderComponent(getLoginBtn());
        // 「閉じるボタン」をフォーカスオーダー次に設定します。
        order.addOrderComponent(getCloseBtn());
        // フォーカストラヴァーサルポリシーをフレームに設定します。
        this.setFocusTraversalPolicy(order);
        // デフォルトボタンを「ログイン」ボタンに設定します。
        this.rootPane.setDefaultButton(getLoginBtn());

        // フレームを表示します。
        this.setVisible(true);
        // このメソッドを呼び出したスレッドを画面が閉じられるまで待ち状態にします。
        this.waitForClosing();
    }

    /**
     * <p>[概 要] メインパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メインパネル
     */
    private BasePanel getMainPanel() {
        if (mainPanel == null) {
            mainPanel = new BasePanel();
            mainPanel.setLayout(null);
            mainPanel.add(getLoginIdLbl(), null);
            mainPanel.add(getLoginIdTxtFld(), null);
            mainPanel.add(getPasswordLbl(), null);
            mainPanel.add(getPasswordTxtFld(), null);
            mainPanel.add(getLoginBtn(), null);
            mainPanel.add(getCloseBtn(), null);
        }
        return mainPanel;
    }

    /**
     * <p>[概 要] ログイン ID ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ログイン ID ラベル
     */
    private BaseLabel getLoginIdLbl() {
        if (loginIdLbl == null) {
            loginIdLbl = new BaseLabel();
            // III-V1-5-1 修正行
            // 画面サイズの変更に伴う修正
//            loginIdLbl.setLocation(10, 40);
            loginIdLbl.setLocation(35, 40);
            loginIdLbl.setSize(80, 25);
            loginIdLbl.setText("ログインID：");
        }
        return loginIdLbl;
    }

    /**
     * <p>[概 要] ログイン ID テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ログイン ID テキストフィールド
     */
    private BaseTextField getLoginIdTxtFld() {
        if (loginIdTxtFld == null) {
            loginIdTxtFld = new BaseTextField();
            // III-V1-5-1 修正行
            // 画面サイズの変更に伴う修正
//            loginIdTxtFld.setLocation(90, 40);
            loginIdTxtFld.setLocation(115, 40);
            loginIdTxtFld.setSize(159, 25);
            // 最大バイト数の設定
            loginIdTxtFld.setLimitLen(INPUT_MAX_BYTE, false);
            //故障管理ID:0000354 追加行
            loginIdTxtFld.setImeEnabled(false);
        }
        return loginIdTxtFld;
    }

    /**
     * <p>[概 要] パスワードラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return パスワードラベル
     */
    private BaseLabel getPasswordLbl() {
        if (passwordLbl == null) {
            passwordLbl = new BaseLabel();
            // III-V1-5-1 修正行
            // 画面サイズの変更に伴う修正
//            passwordLbl.setLocation(10, 87);
            passwordLbl.setLocation(35, 87);
            passwordLbl.setSize(81, 25);
            passwordLbl.setText("パスワード：");
        }
        return passwordLbl;
    }

    /**
     * <p>[概 要] パスワードテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return パスワードテキストフィールド
     */
    private JPasswordField getPasswordTxtFld() {
        if (passwordTxtFld == null) {
            passwordTxtFld = new JPasswordField();
            passwordTxtFld.addFocusListener(new FocusAdapter() {
                public void focusGained(FocusEvent e) {
                    ((JPasswordField) e.getSource()).setCaretPosition(0);
                }
            });
            // III-V1-5-1 修正行
            // 画面サイズの変更に伴う修正
//            passwordTxtFld.setLocation(90, 87);
            passwordTxtFld.setLocation(115, 87);
            passwordTxtFld.setSize(159, 25);
            // 最大バイト数の設定
            passwordTxtFld.setDocument(new AlphaNumericPlainDocument(INPUT_MAX_BYTE));
            // 背景色を設定します。
            passwordTxtFld.setBackground(BaseColorConstants.BACK_WIDGETS_FIELD);
            passwordTxtFld.setForeground(BaseColorConstants.FORE_WIDGETS);
        }
        return passwordTxtFld;
    }

    /**
     * <p>[概 要] ログインボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ログインボタン
     */
    private BaseButton getLoginBtn() {
        if (loginBtn == null) {
            loginBtn = new BaseButton("ログイン");
            // III-V1-5-1 修正行
            // 画面サイズの変更に伴う修正
//            loginBtn.setLocation(15, 180);
            loginBtn.setLocation(40, 180);
            loginBtn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // ログイン処理を実行します。
                    loginBtnActionPerformed(e);
                }
            });
        }
        return loginBtn;
    }

    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 閉じるボタン専用のアクションリスナーを登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 閉じるボタン
     */
    private BaseButton getCloseBtn() {
        if (closeBtn == null) {
            closeBtn = new BaseButton("閉じる");
            // III-V1-5-1 修正行
            // 画面サイズの変更に伴う修正
//            closeBtn.setLocation(140, 180);
            closeBtn.setLocation(165, 180);
            closeBtn.addActionListener(new CloseButtonActionAdapter(this));
        }
        return closeBtn;
    }

    /**
     * <p>[概 要] ログイン確認ボタンを押下すると呼び出されます。</p>
     * <p>[詳 細] この画面を表示したスレッドの待ち状態を解除した後、画面を破棄します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void loginBtnActionPerformed(ActionEvent e) {
        // CWK2-0260 PT 修正開始
//        // アクセスチケットです。
//        StringBuffer ticketBuffer = new StringBuffer();
//        // 認証APIを取得します(初回のアクセスチケットはnull)。
//        SSOFacade ssof = SSOFacade.getInstance(null);
//        // 日付フォーマットを取得します。
//        SimpleDateFormat sdf = ClientUtil.SYSTEM_DATE_FORMAT;
//        // 認証APIを判定します。
//        if (ssof != null) {
//            char[] password = getPasswordTxtFld().getPassword();
//            // ログインした結果を取得します。
//            int loginState = ssof.login(getLoginIdTxtFld().getText(), String.valueOf(password), ticketBuffer);
//
//            if (MHH.isDebug()) {
//                MHH.debug("SSOログインへ引き渡した値 ログインID=" + getLoginIdTxtFld().getText());
//                MHH.debug("SSOログインへ引き渡した値 パスワード=" + String.valueOf(password));
//                MHH.debug("SSOログインへ引き渡した値 アクセスチケット=" + ticketBuffer);
//                MHH.debug("SSOログインから返ってきた戻り値=" + loginState);
//            }
//
//            // ログインした結果が正常の場合です。
//            if (loginState == SSOConst.SSO_MSG_GENERAL_SUCCESS) {
//                // 端末共通情報を取得します。
//                ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
//                // ユーザIDを設定します。
//                clientInfo.setUserId(getLoginIdTxtFld().getText());
//                // アクセスチケットを設定します。
//                clientInfo.setAccessTicket(ticketBuffer.toString());
//                synchronized (this) {
//                    closed = true;
//                    notifyAll();
//                }
//                // フレームを破棄します。
//                dispose();
//            } else if (loginState == SSOConst.SSO_MSG_GENERAL_NULL_LOGIN_ID) {
//                // ログインＩＤに何も設定されていない場合に表示します。
//                // ダイアログを生成します。
//                BaseDialog dialog = BaseDialog.createDialog(this, FUNCTION_NAME,
//                                    sdf.format(new Date()), DialogConstants.BUTTON_KIND_OK,
//                                    DialogConstants.MESSAGE_KIND_WARNING, LOGINID_NULL_ERROR);
//                // ダイアログを表示します。
//                dialog.showDialog();
//            } else if (loginState == SSOConst.SSO_MSG_GENERAL_NULL_PASSWORD) {
//                // パスワードに何も設定されていない場合に表示します。
//                // ダイアログを生成します。
//                BaseDialog dialog = BaseDialog.createDialog(this, FUNCTION_NAME,
//                                    sdf.format(new Date()), DialogConstants.BUTTON_KIND_OK,
//                                    DialogConstants.MESSAGE_KIND_WARNING, PASSWORD_NULL_ERROR);
//                // ダイアログを表示します。
//                dialog.showDialog();
//            } else if (loginState == SSOConst.SSO_MSG_LOGIN_WARN_EXPIRED) {
//                // パスワードの期限が切れているのでパスワード変更画面を起動します。
//                ChangePasswordCL chngFrame = new ChangePasswordCL();
//                chngFrame.receiveParameter(this, getLoginIdTxtFld().getText());
//                // パスワード変更画面を表示します。
//                chngFrame.setVisible(true);
//            } else {
//                // 認証に失敗した場合です。
//                // ダイアログを生成します。
//                BaseDialog dialog = BaseDialog.createDialog(this, FUNCTION_NAME,
//                                    sdf.format(new Date()), DialogConstants.BUTTON_KIND_OK,
//                                    DialogConstants.MESSAGE_KIND_WARNING, LOGIN_ERROR);
//                setErrorLog(SSO_LOGIN_ERROR);
//                // ダイアログを表示します。
//                dialog.showDialog();
//            }
//        } else {
//            // 認証に失敗しましたダイアログを生成します。
//            BaseDialog dialog = BaseDialog.createDialog(this, FUNCTION_NAME,
//                                sdf.format(new Date()), DialogConstants.BUTTON_KIND_OK,
//                                DialogConstants.MESSAGE_KIND_WARNING, LOGIN_ERROR);
//            // ダイアログを表示します。
//            dialog.showDialog();
//        }
        // ログイン処理を非同期で行う為のスレッドを生成
        LoginProcessThread thread = new LoginProcessThread(this,
                                                           getLoginIdTxtFld().getText(),
                                                           String.valueOf(getPasswordTxtFld().getPassword()));
        // ログイン処理を非同期で行う為のスレッドをを開始
        thread.start();
        // CWK2-0260 PT 修正終了
    }

    /**
     * <p>[概 要] 画面終了時に呼ばれます。</p>
     * <p>[詳 細] VM を終了します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {
        // CWK2-0260 PT 修正開始
//        MessageHandlerUtil.getMessageHandlingHelper(LoginCL.class).debug("システム終了");
        if (MHH.isDebug()) {

            MHH.debug("システム終了");
        }
        // CWK2-0260 PT 修正終了
        System.exit(1);
    }

    /**
     * <p>[概 要] この画面が閉じられるのを待ちます。</p>
     * <p>[詳 細] この画面を表示したスレッドを待ち状態にします。待ち状態はこの画面が
     *            閉じられるまで継続します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void waitForClosing() {
        synchronized (this) {
            try {
                while (!closed) {
                    wait();
                }
            } catch (InterruptedException irEx) {
                // スレッド割り込みに対して何か対応する必要はありません。
            }
        }
    }

    /**
     * <p>[概 要] ログインが完了した際に呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * CWK2-0260 PT 対応により追加
     */
    public void loginCompletion() {

        // 画面をプライベートロック
        synchronized (this) {

            closed = true;
            // 待機中の全てのスレッドを再開
            notifyAll();
        }
    }

    /**
     * <p>[概 要] エラーログを出力します。</p>
     * <p>[詳 細] ERRログを出します。</p>
     * <p>[備 考] 処理にエラーが起きた時間を出します。</p>
     * CWK2-0260 PT 対応により削除
     * @param errId エラーログに出力するID
     */
//    private void setErrorLog(String errId) {
//        // ログ出力をします。
//        ErrorLogHelper logHelper = new ErrorLogHelper();
//        logHelper.setExecutorName(FUNCTION_NAME);
//        logHelper.setMessageId(errId);
//        logHelper.writeLog();
//    }

    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] 何もしません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAnswer ボタン押下結果
     */
    public void receiveDialogAnswer(int newAnswer) {
        // 使用しません。
    }
    
    /**
     * <p>[概 要] 当機能の画面名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/08/07 III-V1-5-1 新規</p>
     * @return ログインの画面名
     */
    public String getDisplayName() {
        return DISPLAY_NAME;
    }

}

/*
 * $Log: LoginCL.java,v $
 * Revision 1.5  2017/08/07 08:43:24  k-iijima
 * 穴あけ試験故障027（ログイン時のダイアログのタイトルバーに「通信ビル監視」が2回表示される）修正
 *
 */