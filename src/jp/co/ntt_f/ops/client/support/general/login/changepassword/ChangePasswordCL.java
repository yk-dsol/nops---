package jp.co.ntt_f.ops.client.support.general.login.changepassword;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.swing.JPasswordField;

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
// IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.util.GraphicsUtil;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
import jp.co.ntt_f.ops.client.base.util.AlphaNumericPlainDocument;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.support.common.IMessageReceiver;
import jp.co.ntt_f.ops.client.support.common.IParameterReceiver;
import jp.co.ntt_f.ops.client.support.general.login.login.LoginCL;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttf.sso.common.SSOConst;
import jp.co.nttf.sso.wrapper.SSOFacade;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
/**
 * <p>[概 要] パスワード変更画面です。</p>
 * <p>[詳 細] 認証ＡＰＩを使用してユーザのパスワードを変更する画面です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2007/06/04 故障管理ID:0000354 対応。
 * <p>[履 歴] 2017/06/01 III-V1-5-1 変更</p>
 * <p>[履 歴] 2026/04/15 IV-V1-2-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.4 $</p>
 * @author 安藤 友一
 * @author 2007/06/04 方頴慧 故障管理ID:0000354 対応 
 * @author 2017/06/01 土屋 裕児  III-V1-5-1 変更
 * @author 2026/04/15 久保田 萌実 IV-V1-2-1 変更
 */
public final class ChangePasswordCL extends AbstractFrame implements IMessageReceiver, IParameterReceiver {

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(ChangePasswordCL.class);

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ChangePasswordCL.java,v 1.4 2017/06/30 02:02:19 y-tuchiya Exp $";

    /**
     * 機能 ID にパスワード変更の画面 ID を設定します。
     */
    private static final String FUNCTION_ID = "I040200";

    // III-V1-5-1 変更開始
    // パスワード変更画面の画面名が、サイト切替機能の追加により変更になるため修正
//    /**
//     * 機能名にパスワード変更の画面名を設定します。
//     */
//    private static final String FUNCTION_NAME = "パスワード変更";
    /**
     * パスワード変更の画面名を設定します。
     */
    private static final String DISPLAY_NAME = "パスワード変更";
    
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
     * ログインＩＤが空白の場合に出力するダイアログのメッセージＩＤです。
     */
    private static final String LOGINID_NULL = "CI00001";

    /**
     * 旧パスワードが空白の場合に出力するダイアログのメッセージＩＤです。
     */
    private static final String OLD_PASSWORD_NULL = "CI00002";

    /**
     * 新パスワードが空白の場合に出力するダイアログのメッセージＩＤです。
     */
    private static final String NEW_PASSWORD_NULL = "CI00003";

    /**
     * 新パスワードが空白の場合に出力するダイアログのメッセージＩＤです。
     */
    private static final String CHANGE_ERROR = "CI00004";

    /**
     * パスワード変更に失敗したときのログ出力メッセージIDです。
     */
    private static final String SSO_PASS_CHANGE_ERROR = "LI03001";

    /**
     * 入力可能最大バイト数です。
     */
    private static final int INPUT_MAX_BYTE = 256;

    /**
     * ログイン画面のインスタンスです。
     */
    private static LoginCL loginCL = null;

    /**
     * メインパネルです。
     */
    private BasePanel mainPanel = null;

    /**
     * パスワードの期限切れと更新を表示するラベル１です。
     */
    private BaseLabel attentionLbl1 = null;

    /**
     * パスワードの期限切れと更新を表示するラベル２です。
     */
    private BaseLabel attentionLbl2 = null;

    /**
     * ログイン ID ラベルです。
     */
    private BaseLabel loginIdLbl = null;

    /**
     * ログイン ID テキストフィールドです。
     */
    private BaseTextField loginIdTxtFld = null;

    /**
     * 旧パスワードラベルです。
     */
    private BaseLabel oldPasswordLbl = null;

    /**
     * 旧パスワードテキストフィールドです。
     */
    private JPasswordField oldPasswordTxtFld = null;

    /**
     * 新パスワードラベルです。
     */
    private BaseLabel newPasswordLbl = null;

    /**
     * 新パスワードテキストフィールドです。
     */
    private JPasswordField newPasswordTxtFld = null;

    /**
     * ＯＫボタンです。
     */
    private BaseButton okBtn;

    /**
     * 閉じるボタンです。
     */
    private BaseButton closeBtn = null;
    // IV-V1-2-1 削除開始
    ///**
    // * この画面がクローズされているかどうかを示します。
    // */
    //private boolean closed = false;
    // IV-V1-2-1 削除終了
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    public ChangePasswordCL() {
        super(true, false, 0);
        initialize();
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 画面の設定及びディスパッチャーにCS間メッセージのリスナーを登録します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {
        //初期設定です。

        // 機能IDを設定します。
        this.setFunctionId(FUNCTION_ID);
        
        // III-V1-5-1 変更開始
        // サイト切替切戻判断フラグをもとに、ログイン画面のタイトルをサイト切替切戻、または通信ビル監視に変更する。
        String functionName;
        if (ClientCommonInfo.getInstance().isSwitchSiteFlg()) {
            functionName = SWITCH_SITE_FUNCTION_NAME;
        } else {
            // III-V1-5-1 修正行
//          functionName = FUNCTION_NAME;
            functionName = SYSTEM_NAME;
        }

//        // タイトルを設定します。
//        this.setTitle(FUNCTION_NAME);
        this.setTitle(functionName + "　" + DISPLAY_NAME);
        // III-V1-5-1 変更終了

        // 実行時及び本番環境ではコメントアウト(VisualEditor編集用)
        //this.setBounds(0, 0, 270, 250);
        // 実行時及び本番環境ではコメント解除(実行時及び本番環境用)
        // III-V1-5-1 変更
        //this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 270, 250));
        // IV-V1-2-1 変更行        
        //this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 350, 250));
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 350 + GraphicsUtil.WINDOW_MARGIN_RIGHT + GraphicsUtil.WINDOW_MARGIN_LEFT, 250 + GraphicsUtil.WINDOW_MARGIN_TOP + GraphicsUtil.WINDOW_MARGIN_BOTTOM));
        // コンテントペインを設定
        this.setContentPane(getMainPanel());

        // フォーカストラヴァーサルポリシーを生成します。
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        // 「ログインIDテキストフィールド」をフォーカスオーダーの最初に設定します。
        order.addOrderComponent(getLoginIdTxtFld());
        // 「旧パスワードテキストフィールド」をフォーカスオーダーの最初に設定します。
        order.addOrderComponent(getOldPasswordTxtFld());
        // 「新パスワードテキストフィールド」をフォーカスオーダーの最初に設定します。
        order.addOrderComponent(getNewPasswordTxtFld());
        // 「ＯＫボタン」をフォーカスオーダー次に設定します。
        order.addOrderComponent(getOkBtn());
        // 「閉じるボタン」をフォーカスオーダー次に設定します。
        order.addOrderComponent(getCloseBtn());
        // フォーカストラヴァーサルポリシーをフレームに設定します。
        this.setFocusTraversalPolicy(order);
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
            mainPanel.add(getOldPasswordLbl(), null);
            mainPanel.add(getOldPasswordTxtFld(), null);
            mainPanel.add(getOkBtn(), null);
            mainPanel.add(getCloseBtn(), null);
            mainPanel.add(getNewPasswordLbl(), null);
            mainPanel.add(getNewPasswordTxtFld(), null);
            mainPanel.add(getAttentionLbl1(), null);
            mainPanel.add(getAttentionLbl2(), null);
        }
        return mainPanel;
    }

    /**
     * <p>[概 要] パスワード期限切れラベル1を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return パスワード期限切れラベル1
     */
    private BaseLabel getAttentionLbl1() {
        if (attentionLbl1 == null) {
            attentionLbl1 = new BaseLabel();
            attentionLbl1.setText("パスワードの有効期限が過ぎています。");
            // III-V1-5-1 変更
            //attentionLbl1.setLocation(10, 9);
            attentionLbl1.setLocation(50, 9);
            attentionLbl1.setSize(244, 21);
        }
        return attentionLbl1;
    }

    /**
     * <p>[概 要] パスワード期限切れラベル2を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return パスワード期限切れラベル2
     */
    private BaseLabel getAttentionLbl2() {
        if (attentionLbl2 == null) {
            attentionLbl2 = new BaseLabel();
            attentionLbl2.setText("新しいパスワードを設定してください。");
            // III-V1-5-1 変更
            //attentionLbl2.setLocation(10, 32);
            attentionLbl2.setLocation(50, 32);
            attentionLbl2.setSize(244, 22);
        }
        return attentionLbl2;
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
            // III-V1-5-1 変更
            //loginIdLbl.setLocation(8, 74);
            loginIdLbl.setLocation(50, 74);
            loginIdLbl.setSize(81, 25);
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
            // III-V1-5-1 変更
            //loginIdTxtFld.setLocation(102, 74);
            loginIdTxtFld.setLocation(142, 74);
            loginIdTxtFld.setSize(155, 25);
            // 最大バイト数の設定
            loginIdTxtFld.setLimitLen(INPUT_MAX_BYTE, false);
            loginIdTxtFld.setText("ログインＩＤ");
            //故障管理ID:0000354 追加行
            loginIdTxtFld.setImeEnabled(false);
            
        }
        return loginIdTxtFld;
    }

    /**
     * <p>[概 要] 旧パスワードラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 旧パスワードラベル
     */
    private BaseLabel getOldPasswordLbl() {
        if (oldPasswordLbl == null) {
            oldPasswordLbl = new BaseLabel();
            // III-V1-5-1 変更
            //oldPasswordLbl.setLocation(8, 103);
            oldPasswordLbl.setLocation(50, 103);
            oldPasswordLbl.setSize(90, 25);
            oldPasswordLbl.setText("旧パスワード：");
        }
        return oldPasswordLbl;
    }

    /**
     * <p>[概 要] 旧パスワードテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 旧パスワードテキストフィールド
     */
    private JPasswordField getOldPasswordTxtFld() {
        if (oldPasswordTxtFld == null) {
            oldPasswordTxtFld = new JPasswordField();
            oldPasswordTxtFld.addFocusListener(new FocusAdapter() {
                public void focusGained(FocusEvent e) {
                    ((JPasswordField) e.getSource()).setCaretPosition(0);
                }
            });
            // III-V1-5-1 変更
            //oldPasswordTxtFld.setLocation(102, 103);
            oldPasswordTxtFld.setLocation(142, 103);
            oldPasswordTxtFld.setSize(155, 25);
            // 最大バイト数の設定
            oldPasswordTxtFld.setDocument(new AlphaNumericPlainDocument(INPUT_MAX_BYTE));
            // 背景色を設定します。
            oldPasswordTxtFld.setBackground(BaseColorConstants.BACK_WIDGETS_FIELD);
            oldPasswordTxtFld.setForeground(BaseColorConstants.FORE_WIDGETS);
        }
        return oldPasswordTxtFld;
    }

    /**
     * <p>[概 要] 新パスワードラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新パスワードラベル
     */
    private BaseLabel getNewPasswordLbl() {
        if (newPasswordLbl == null) {
            newPasswordLbl = new BaseLabel();
            // 基本的にはデフォルトサイズを使用して下さい。
            newPasswordLbl.setText("新パスワード：");
            // III-V1-5-1 変更
            //newPasswordLbl.setBounds(8, 131, 91, 25);
            newPasswordLbl.setBounds(50, 131, 91, 25);
        }
        return newPasswordLbl;
    }

    /**
     * <p>[概 要] 新パスワードテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新パスワードテキストフィールド
     */
    private JPasswordField getNewPasswordTxtFld() {
        if (newPasswordTxtFld == null) {
            newPasswordTxtFld = new JPasswordField();
            newPasswordTxtFld.addFocusListener(new FocusAdapter() {
                public void focusGained(FocusEvent e) {
                    ((JPasswordField) e.getSource()).setCaretPosition(0);
                }
            });
            // III-V1-5-1 変更
            //newPasswordTxtFld.setBounds(102, 132, 155, 25);
            newPasswordTxtFld.setBounds(142, 132, 155, 25);
            // 最大バイト数の設定
            newPasswordTxtFld.setDocument(new AlphaNumericPlainDocument(256));
            // 背景色の設定します。
            newPasswordTxtFld.setBackground(BaseColorConstants.BACK_WIDGETS_FIELD);
            newPasswordTxtFld.setForeground(BaseColorConstants.FORE_WIDGETS);
        }
        return newPasswordTxtFld;
    }

    /**
     * <p>[概 要] ＯＫボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＯＫボタン
     */
    private BaseButton getOkBtn() {
        if (okBtn == null) {
            okBtn = new BaseButton("ＯＫ");
            // III-V1-5-1 変更
            //okBtn.setLocation(15, 190);
            okBtn.setLocation(55, 190);
            okBtn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // ログイン処理を実行します。
                    submitBtnActionPerformed(e);
                }
            });
        }
        return okBtn;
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
            // III-V1-5-1 変更
            //closeBtn.setLocation(140, 190);
            closeBtn.setLocation(180, 190);
            closeBtn.addActionListener(new CloseButtonActionAdapter(this));
        }
        return closeBtn;
    }

    /**
     * <p>[概 要] ＯＫボタンを押下すると呼び出されます。</p>
     * <p>[詳 細] この画面を表示したスレッドの待ち状態を解除した後、画面を破棄します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void submitBtnActionPerformed(ActionEvent e) {
        // 認証APIを取得します。(初回のアクセスチケットはnull)
        SSOFacade ssof = SSOFacade.getInstance(null);
        // 認証APIを判定します。
        if (ssof != null) {
            char[] oldPassword = oldPasswordTxtFld.getPassword();
            char[] newPassword = newPasswordTxtFld.getPassword();
            // パスワード変更した結果を取得します。
            long changeState = ssof.changePassword(loginIdTxtFld.getText(),
                                                    String.valueOf(oldPassword),
                                                    String.valueOf(newPassword));
            if (MHH.isDebug()) {
                MHH.debug("SSOパスワード変更へ引き渡した値 ログインID=" + loginIdTxtFld.getText());
                MHH.debug("SSOパスワード変更へ引き渡した値 旧パスワード=" + String.valueOf(oldPassword));
                MHH.debug("SSOパスワード変更へ引き渡した値 新パスワード=" + String.valueOf(newPassword));
                MHH.debug("SSOパスワード変更から返ってきた戻り値=" + changeState);
            }

            // 日付フォーマットを取得します。
            SimpleDateFormat sdf = ClientUtil.SYSTEM_DATE_FORMAT;
            // ログインした結果が正常の場合です。
            if (changeState == SSOConst.SSO_MSG_GENERAL_SUCCESS) {
                // ログイン画面を活性化させます。
                loginCL.setEnabled(true);
                // フレームを破棄します。
                dispose();
            } else if (changeState == SSOConst.SSO_MSG_GENERAL_NULL_LOGIN_ID) {
                // ログインＩＤに何も設定されていない場合です。
                // ダイアログを生成します。
                // III-V1-5-1 修正行
//                BaseDialog dialog = BaseDialog.createDialog(this, FUNCTION_NAME,
                BaseDialog dialog = BaseDialog.createDialog(this, SYSTEM_NAME,
                                    sdf.format(new Date()), DialogConstants.BUTTON_KIND_OK,
                                    DialogConstants.MESSAGE_KIND_WARNING, LOGINID_NULL);
                dialog.showDialog();
            } else if (changeState == SSOConst.SSO_MSG_GENERAL_NULL_OLD_PASSWORD) {
                // 旧パスワードに何も設定されていない場合です。
                // III-V1-5-1 修正行
//              BaseDialog dialog = BaseDialog.createDialog(this, FUNCTION_NAME,
              BaseDialog dialog = BaseDialog.createDialog(this, SYSTEM_NAME,
                                    sdf.format(new Date()), DialogConstants.BUTTON_KIND_OK,
                                    DialogConstants.MESSAGE_KIND_WARNING, OLD_PASSWORD_NULL);
                dialog.showDialog();
            } else if (changeState == SSOConst.SSO_MSG_GENERAL_NULL_NEW_PASSWORD) {
                // 新パスワードに何も設定されていない場合です。
                // III-V1-5-1 修正行
//              BaseDialog dialog = BaseDialog.createDialog(this, FUNCTION_NAME,
              BaseDialog dialog = BaseDialog.createDialog(this, SYSTEM_NAME,
                                    sdf.format(new Date()), DialogConstants.BUTTON_KIND_OK,
                                    DialogConstants.MESSAGE_KIND_WARNING, NEW_PASSWORD_NULL);
                dialog.showDialog();
            } else {
                // パスワード変更時にエラーが発生した場合です。
                // ダイアログを生成します。
                // III-V1-5-1 修正行
//              BaseDialog dialog = BaseDialog.createDialog(this, FUNCTION_NAME,
              BaseDialog dialog = BaseDialog.createDialog(this, SYSTEM_NAME,
                                    sdf.format(new Date()), DialogConstants.BUTTON_KIND_OK,
                                    DialogConstants.MESSAGE_KIND_WARNING, CHANGE_ERROR);
                dialog.showDialog();
                setErrorLog(SSO_PASS_CHANGE_ERROR);
            }
        }
    }

    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] 何もしません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {
    }

    /**
     * <p>[概 要] 画面終了時に呼ばれます。</p>
     * <p>[詳 細] VM を終了します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {
        // ログイン画面を活性化させます。
        loginCL.setEnabled(true);
        // フレームを破棄します。
        dispose();
    }

    /**
     * <p>[概 要] サーバからレスポンスメッセージを受け取ります。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResponse レスポンスメッセージ前画面から受け取った画面間パラメータ
     */
    public void receiveMessage(ICsMessage newResponse) {
        // 使用しません。
    }

    /**
     * <p>[概 要] 前画面のパラメータを受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParameter 前画面から受け取った画面間パラメータ
     */
    public void receiveParameter(Object newParameter) {
        // 使用しません。
    }

    /**
     * <p>[概 要] エラーログを出力します。</p>
     * <p>[詳 細] ERRログを出します。</p>
     * <p>[備 考] 処理にエラーが起きた時間を出します。</p>
     * @param errId エラーログに出力するID
     */
    private void setErrorLog(String errId) {
        // ログ出力します。
        ErrorLogHelper logHelper = new ErrorLogHelper();
        // III-V1-5-1 修正行
//        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setExecutorName(SYSTEM_NAME);
        logHelper.setMessageId(errId);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 前画面のインスタンスとパラメータを受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame 前画面のインスタンス
     * @param newParameter 前画面から受け取った画面間パラメータ
     */
    public void receiveParameter(AbstractFrame newParentFrame, Object newParameter) {
        // 引き継いできた画面を設定します。
        loginCL = (LoginCL)newParentFrame;
        // ログイン画面で入力したログインＩＤを引き継ぎます。
        loginIdTxtFld.setText(newParameter.toString());
        // ログイン画面を入力不可にします(モーダル化します)。
        loginCL.setEnabled(false);
    }
}

/*
 * $Log: ChangePasswordCL.java,v $
 * Revision 1.4  2017/06/30 02:02:19  y-tuchiya
 * パスワード変更画面の画面サイズ変更
 *
 */