package jp.co.ntt_f.ops.client.monitoring.common.termmanage.gui.widgets;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.awt.event.WindowEvent;
import java.util.StringTokenizer;

import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.gui.AbstractDialog;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseRadioButton;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;

/**
 * <p>[概 要] 端末管理画面で使用する特殊ダイアログです。</p>
 * <p>[詳 細] テキストフィールドかラジオボタンを実装します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/03/23 CWK2-0036SP
 *            2006/03/23 CWK2-0037SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 直樹
 * @author 2006/03/23 瀧宮 善正 CWK2-0036SP バグ修正
 * @author 2006/03/23 瀧宮 善正 CWK2-0037SP バグ修正
 */
public final class TermManageDialog extends AbstractDialog {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TermManageDialog.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * ダイアログのメッセージ種別で使用するテキストフィールド追加タイプを示します。
     */
    public static final int MESSAGE_TYPE_TEXT = 0;

    /**
     * ダイアログのメッセージ種別で使用するラジオボタン追加タイプを示します。
     */
    public static final int MESSAGE_TYPE_RADIO = 1;

    /**
     * タイトルの最低基準の幅です。
     */
    private static final int TITLE_STANDARD_WIDTH = 230;

    /**
     * タイトルの１バイト辺りの幅です。
     */
    private static final int TITLE_BYTE_WIDTH = 5;

    /**
     * テキストフィールド１バイト辺りの幅です。
     */
    private static final int TEXT_BYTE_WIDTH = 6;

    /**
     * テキストフィールド調整用の幅です。
     */
    private static final int TEXT_FIELD_REG_WIDTH = 20;

    /**
     * メインパネルです。
     */
    // CWK2-0036SP,CWK2-0037SP 修正開始
    protected BasePanel mainPanel = null;
//    private static BasePanel mainPanel = null;
    // CWK2-0036SP,CWK2-0037SP 修正終了

    /**
     * メッセージパネルです。
     */
    protected BasePanel messagePanel;

    /**
     * ダイアログ拡張用パネルです。
     */
    protected BasePanel customPanel;

    /**
     * ボタンパネルです。
     */
    protected BasePanel buttonPanel;

    /**
     * ダイアログレイアウトマネージャです。
     */
    protected GridBagLayout dialogPanelLayout;

    /**
     * ダイアログコンポーネント配置制約です。
     */
    protected GridBagConstraints dialogArrangeRestriction;

    /**
     * メッセージレイアウトマネージャです。
     */
    protected GridBagLayout messagePanelLayout;

    /**
     * メッセージコンポーネント配置制約です。
     */
    protected GridBagConstraints messageArrangeRestriction;

    /**
     * OK ボタンです。
     */
    protected BaseButton okButton;

    /**
     * CANCEL ボタンです。
     */
    protected BaseButton cancelButton;

    /**
     * 特殊ダイアログテキストフィールドです。
     */
    protected TermManageTextField textField;

    /**
     * 特殊ダイアログラジオボタングループです。
     */
    protected ButtonGroup group;

    /**
     * 特殊ダイアログで入力された値です。
     */
    private String inputAnswer;

    /**
     * イメージアイコンです。
     */
    protected ImageIcon icon;


    /**
     * <p>[概 要] ダイアログを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  frame        起動元フレーム
     * @param  strTitle     タイトル
     * @param  strDate      発生日時
     * @param  strMsgID     メッセージID
     * @param  dialogType   特殊ダイアログタイプ
     * @param  values       特殊ダイアログの値
     * @return TermManageDialog 端末管理画面用ダイアログ
     */
    public static TermManageDialog createDialog(
                                                    AbstractFrame frame,
                                                    String strTitle,
                                                    String strDate,
                                                    String strMsgID,
                                                    int dialogType,
                                                    String[] values
                                                 ) {

        //メッセージを取得し、文字列を埋め込む
        String message = MessageHandlerUtil.getMessage(strMsgID, null);
        return createDialog(frame, strTitle, strDate, strMsgID, message, dialogType, values);
    }

    /**
     * <p>[概 要] ダイアログを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  frame        起動元フレーム
     * @param  strTitle     タイトル
     * @param  strDate      発生日時
     * @param  strMsgID     メッセージID
     * @param  strArgs      埋め込み文字列
     * @param  dialogType   特殊ダイアログタイプ
     * @param  values       特殊ダイアログの値
     * @return TermManageDialog 端末管理画面用ダイアログ
     */
    public static TermManageDialog createDialog(
                                                    AbstractFrame frame,
                                                    String strTitle,
                                                    String strDate,
                                                    String strMsgID,
                                                    String[] strArgs,
                                                    int dialogType,
                                                    String[] values
                                                 ) {

        //メッセージを取得し、文字列を埋め込む
        String message = MessageHandlerUtil.getMessage(strMsgID, strArgs);
        return createDialog(frame, strTitle, strDate, strMsgID, message, dialogType, values);
    }

    /**
     * <p>[概 要] ダイアログを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  frame        起動元フレーム
     * @param  strTitle     タイトル
     * @param  strDate      発生日時
     * @param  strMsgID     メッセージID
     * @param  message      表示文字列
     * @param  dialogType   特殊ダイアログタイプ
     * @param  values       特殊ダイアログの値
     * @return TermManageDialog 端末管理画面用ダイアログ
     */
    public static TermManageDialog createDialog(
                                                    AbstractFrame frame,
                                                    String strTitle,
                                                    String strDate,
                                                    String strMsgID,
                                                    String message,
                                                    int dialogType,
                                                    String[] values
                                                 ) {

        //ダイアログの生成
        TermManageDialog dialog = new TermManageDialog(frame);

        dialog.setTitle(getDialogTitle(DialogConstants.MESSAGE_KIND_NOTHING, strTitle, strDate));
        dialog.setResizable(false);

        //ダイアログパネルレイアウトの配置制約生成及び設定
        dialog.dialogPanelLayout = new GridBagLayout();
        dialog.dialogArrangeRestriction = new GridBagConstraints();
        dialog.dialogArrangeRestriction.gridwidth = GridBagConstraints.REMAINDER;
        dialog.dialogArrangeRestriction.fill = GridBagConstraints.HORIZONTAL;

        // メッセージレイアウトの配置制約生成及び設定
        dialog.messagePanelLayout = new GridBagLayout();
        dialog.messageArrangeRestriction = new GridBagConstraints();

        //アイコンラベル
        BaseLabel iconLbl = new BaseLabel();
        //メッセージラベル
        BaseLabel msgIDLbl = new BaseLabel(strMsgID);

        // アイコンラベルを作成する
        setIconImage(DialogConstants.MESSAGE_KIND_NOTHING, dialog);
        iconLbl.setIcon(dialog.icon);

        // メッセージレイアウトの配置制約にアイコンラベルを設定
        dialog.messageArrangeRestriction.gridx = 0;
        dialog.messageArrangeRestriction.gridy = 0;
        dialog.messageArrangeRestriction.insets = new Insets(0, 0, 0, 5);
        dialog.messagePanelLayout.setConstraints(iconLbl, dialog.messageArrangeRestriction);

        // メッセージレイアウトの配置制約にメッセージIDラベルを設定
        dialog.messageArrangeRestriction.gridx = 1;
        dialog.messageArrangeRestriction.anchor = GridBagConstraints.WEST;
        dialog.messagePanelLayout.setConstraints(msgIDLbl, dialog.messageArrangeRestriction);

        // メッセージパネルを生成
        dialog.messagePanel = new BasePanel();
        dialog.messagePanel.setLayout(dialog.messagePanelLayout);

        // y軸
        int y = 1;

        // 取得したメッセージを設定(メッセージ・改行文字列・改行文字列の表示属性)
        StringTokenizer strTknMsg = new StringTokenizer(message,
                                                        ClientUtil.LINE_SEPARATOR,
                                                        false);

        while (strTknMsg.hasMoreTokens()) {
            // メッセージラベルを作成する
            BaseLabel msgLbl = new BaseLabel(strTknMsg.nextToken().trim());

            // メッセージレイアウトの配置制約にメッセージラベルを設定
            dialog.messageArrangeRestriction.gridx = 1;
            dialog.messageArrangeRestriction.gridy = y;
            dialog.messagePanelLayout.setConstraints(msgLbl, dialog.messageArrangeRestriction);

            // メッセージパネルに追加
            dialog.messagePanel.add(msgLbl);
            // y軸インプリメント
            y++;
        }

        // メッセージパネルに追加
        dialog.messagePanel.add(iconLbl);
        dialog.messagePanel.add(msgIDLbl);

        // メッセージパネルのサイズを設定
        dialog.messagePanel.setSize(dialog.messagePanel.getPreferredSize());

        // ボタンパネルを生成
        dialog.buttonPanel = new BasePanel();

        // OKボタンを生成
        dialog.okButton = new BaseButton("ＯＫ");
        dialog.okButton.addActionListener(new DialogButtonAdapter(dialog));
        dialog.okButton.addKeyListener(new DialogButtonAdapter(dialog));
        // CANCELボタンを生成
        dialog.cancelButton = new BaseButton("キャンセル");
        dialog.cancelButton.addActionListener(new DialogButtonAdapter(dialog));
        dialog.cancelButton.addKeyListener(new DialogButtonAdapter(dialog));

        // OKボタンの設定とパネルへの追加
        dialog.buttonPanel.add(dialog.okButton);
        dialog.buttonPanel.setSize(dialog.buttonPanel.getPreferredSize());
        // CANCELボタンの設定とパネルへの追加
        dialog.buttonPanel.add(dialog.cancelButton);
        dialog.buttonPanel.setSize(dialog.buttonPanel.getPreferredSize());

        // フォーカストラヴァーサルポリシーを生成
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        // OK ボタンをフォーカスオーダーの最初に設定
        order.addOrderComponent(dialog.okButton);
        // フォーカストラヴァーサルポリシーをダイアログに設定
        dialog.setFocusTraversalPolicy(order);

        // ウィンドウリスナーを登録
        dialog.addWindowListener(new DialogWindowAdapter());

        // パネルに配置制約を適用
        dialog.dialogArrangeRestriction.insets = new Insets(20, 15, 5, 15);
        dialog.dialogPanelLayout.setConstraints(dialog.messagePanel, dialog.dialogArrangeRestriction);
        dialog.dialogArrangeRestriction.insets = new Insets(0, 15, 15, 15);
        dialog.dialogPanelLayout.setConstraints(dialog.buttonPanel, dialog.dialogArrangeRestriction);

        // 起動元フレームの中心に表示位置を設定
        dialog.setLocationRelativeTo(frame);

        // パネルをダイアログに登録
        // CWK2-0036SP,CWK2-0037SP 修正開始
//        mainPanel = new BasePanel();
//        mainPanel.setLayout(dialog.dialogPanelLayout);
//        mainPanel.add(dialog.messagePanel);
        dialog.mainPanel = new BasePanel();
        dialog.mainPanel.setLayout(dialog.dialogPanelLayout);
        dialog.mainPanel.add(dialog.messagePanel);
        // CWK2-0036SP,CWK2-0037SP 修正終了

        //テキストフィールドダイアログ
        if (dialogType == MESSAGE_TYPE_TEXT) {

            dialog.textField = new TermManageTextField();
            dialog.textField.setLimitLen(Integer.parseInt(values[0]), false);
            dialog.textField.setEditable(true);
            dialog.textField.setText(values[1]);

            dialog.dialogArrangeRestriction.insets = new Insets(5, 5, 5, 5);
            dialog.dialogArrangeRestriction.fill = GridBagConstraints.NONE;
            dialog.dialogArrangeRestriction.ipadx = TEXT_BYTE_WIDTH * (Integer.parseInt(values[0]));
            dialog.dialogPanelLayout.setConstraints(dialog.textField, dialog.dialogArrangeRestriction);

            // CWK2-0036SP,CWK2-0037SP 修正開始
//            mainPanel.add(dialog.textField);
            dialog.mainPanel.add(dialog.textField);
            // CWK2-0036SP,CWK2-0037SP 修正終了
        //ラジオボタンダイアログ
        } else if (dialogType == MESSAGE_TYPE_RADIO) {
            dialog.group = new ButtonGroup();
            dialog.customPanel = new BasePanel();
            dialog.customPanel.setLayout(new GridLayout(values.length / 2, 1));

            for (int radioLoop = 0; radioLoop < values.length; radioLoop += 2) {
                BaseRadioButton radioButton = new BaseRadioButton(values[radioLoop]);
                radioButton.setActionCommand(values[radioLoop]);
                if (Integer.parseInt(values[radioLoop + 1]) == 1) {
                    radioButton.setSelected(true);
                }
                dialog.group.add(radioButton);
                dialog.customPanel.add(radioButton);

            }

            dialog.dialogArrangeRestriction.insets = new Insets(5, 50, 5, 5);
            dialog.dialogPanelLayout.setConstraints(dialog.customPanel, dialog.dialogArrangeRestriction);

            // CWK2-0036SP,CWK2-0037SP 修正開始
//            mainPanel.add(dialog.customPanel);
            dialog.mainPanel.add(dialog.customPanel);
            // CWK2-0036SP,CWK2-0037SP 修正終了
        }

        // CWK2-0036SP,CWK2-0037SP 修正開始
//        mainPanel.add(dialog.buttonPanel);
        dialog.mainPanel.add(dialog.buttonPanel);
        // CWK2-0036SP,CWK2-0037SP 修正終了

        // タイトルの幅を算出
        int maxWidth = (strTitle.getBytes().length * TITLE_BYTE_WIDTH) + TITLE_STANDARD_WIDTH;

        // CWK2-0036SP,CWK2-0037SP 修正開始
//        dialog.setContentPane(mainPanel);
        dialog.setContentPane(dialog.mainPanel);
        // CWK2-0036SP,CWK2-0037SP 修正終了

        // タイトルの幅が大きい場合
        if ((int)dialog.getPreferredSize().getWidth() <= maxWidth) {
            // ダイアログの幅をタイトルに合わせる
            dialog.setSize(maxWidth, (int)dialog.getPreferredSize().getHeight());
        } else {
            // ダイアログの幅をメッセージに合わせる
            dialog.setSize(dialog.getPreferredSize());
        }


        dialog.setLocationRelativeTo(frame);
        return dialog;

    }

    /**
     * <p>[概 要] コンストラクタ。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param frame 画面オブジェクト
     */
    protected TermManageDialog(AbstractFrame frame) {
        super(frame);
    }

    /**
     * <p>[概 要] ダイアログのアイコンを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param msgType メッセージタイプ
     * @param  dialog  ダイアログ
     */
    protected static void setIconImage(int msgType, TermManageDialog dialog) {

        switch (msgType) {
            case DialogConstants.MESSAGE_KIND_ERROR:
                dialog.icon = getImageIcon(DialogConstants.ICON_ERROR);
                break;
            case DialogConstants.MESSAGE_KIND_INFORMATION:
                dialog.icon = getImageIcon(DialogConstants.ICON_INFORMATION);
                break;
            case DialogConstants.MESSAGE_KIND_WARNING:
                dialog.icon = getImageIcon(DialogConstants.ICON_WARNING);
                break;
            case DialogConstants.MESSAGE_KIND_QUESTION:
                dialog.icon = getImageIcon(DialogConstants.ICON_QUESTION);
                break;
            case DialogConstants.MESSAGE_KIND_PROCESS:
                dialog.icon = getImageIcon(DialogConstants.ICON_PROCESS);
                break;
            default:
                dialog.icon = null;
        }
    }


    /**
     * <p>[概 要] ダイアログのボタンを押下すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  e アクションイベント
     */
    protected void buttonActionPerformed(ActionEvent e) {

        // 押下結果
        int answer;

        //CANCELボタン押下時
        if (e.getSource() == cancelButton) {
            answer = DialogConstants.NO_OPTION;
        //OKボタン押下時
        } else {
            answer = DialogConstants.OK_OPTION;
        }

        //テキストフィールドの値を設定
        if (textField != null) {
            inputAnswer = textField.getText();
        }
        //ラジオボタンの選択項目の値を設定
        if (group != null) {
            inputAnswer = group.getSelection().getActionCommand();
        }

        // 起動元フレームを判定
        if (getParentFrame() != null) {
            // 起動元フレームに押下結果を返す
            getParentFrame().receiveDialogAnswer(answer);
            // 起動元フレームを使用可能に設定
            getParentFrame().setEnabled(true);
        }

        // ダイアログを破棄
        dispose();

    }

    /**
     * <p>[概 要] ダイアログでキーを離したときに呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  e キーイベント
     */
    protected void dialogKeyReleased(KeyEvent e) {

        // 押下結果
        int answer;

        //CANCELボタン押下時
        if (e.getSource() == cancelButton) {
            answer = DialogConstants.NO_OPTION;
        //OKボタン押下時
        } else {
            answer = DialogConstants.OK_OPTION;
        }

        //テキストフィールドの値を設定
        if (textField != null) {
            inputAnswer = textField.getText();
        }
        //ラジオボタンの選択項目の値を設定
        if (group != null) {
            inputAnswer = group.getSelection().getActionCommand();
        }

        // 起動元フレームを判定
        if (getParentFrame() != null) {
            // 起動元フレームに押下結果を返す
            getParentFrame().receiveDialogAnswer(answer);
            // 起動元フレームを使用可能に設定
            getParentFrame().setEnabled(true);
        }
        // ダイアログを破棄
        dispose();
    }

    /**
     * <p>[概 要] ダイアログ終了時に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  e ウィンドウイベント
     */
    protected void closeActionPerformed(WindowEvent e) {
        closeDialog();
    }

    /**
     * <p>[概 要] ダイアログで入力された値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return String 入力結果
     */
    public String getInputAnswer() {
        return inputAnswer;
    }
}

/*
 * $Log: TermManageDialog.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
