package jp.co.ntt_f.ops.client.operation.remotectrl.remotectrlsetup.generalequipremotectrl;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.awt.event.WindowEvent;
import java.util.StringTokenizer;
import javax.swing.ImageIcon;
import jp.co.ntt_f.ops.client.base.gui.AbstractDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.GeneralEquipRemoteCtrlDialogMsgSetter;


/**
 * <p>[概 要] 一般設備遠隔制御ダイアログです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JClass 6.3</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
final class GeneralEquipRemoteCtrlDialog extends AbstractDialog {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GeneralEquipRemoteCtrlDialog.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * タイトルの最低基準の幅です。
     */
    private static final int TITLE_STANDARD_WIDTH = 230;

    /**
     * タイトルの１バイト辺りの幅です。
     */
    private static final int TITLE_BYTE_WIDTH = 7;

    /**
     * イベント種別ＣＤです。
     */
    private int eventSbtCd = 0;

    /**
     * 一般遠隔制御画面です。
     */
    private GeneralEquipRemoteCtrlCL parentFrame = null;

    /**
     * 表示ダイアログメッセージＩＤです。
     */
    private String dispDialogMsgId = null;

    /**
     * 表示ダイアログメッセージです。
     */
    private String dispDialogMsg = null;

    /**
     * メッセージパネルです。
     */
    private BasePanel messagePanel = null;

    /**
     * ダイアログレイアウトマネージャです。
     */
    protected GridBagLayout dialogPanelLayout = null;

    /**
     * ダイアログコンポーネント配置制約です。
     */
    protected GridBagConstraints dialogArrangeRestriction = null;

    /**
     * メッセージレイアウトマネージャです。
     */
    protected GridBagLayout messagePanelLayout = null;

    /**
     * メッセージコンポーネント配置制約です。
     */
    protected GridBagConstraints messageArrangeRestriction = null;

    /**
     * ボタンパネルです。
     */
    private BasePanel buttonPanel = null;

    /**
     * イメージアイコンです。
     */
    protected ImageIcon icon = null;

    /**
     * アイコンラベルです。
     */
    private BaseLabel iconLbl = null;

    /**
     * メッセージ ID ラベルです。
     */
    private BaseLabel messageIdLbl = null;

    /**
     * OK ボタンです。
     */
    private BaseButton okButton = null;

    /**
     * YES ボタンです。
     */
    private BaseButton yesButton = null;

    /**
     * NO ボタンです。
     */
    private BaseButton noButton = null;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame 親フレーム
     * @param genDate 発生時刻
     * @param btnKind ボタン種別
     * @param messageKind メッセージ種別
     * @param messageId メッセージID
     * @param message メッセージ
     * @param newEventSbtCd イベント種別ＣＤ
     */
    GeneralEquipRemoteCtrlDialog(GeneralEquipRemoteCtrlCL newParentFrame, String genDate,
                    int btnKind, int messageKind, String messageId, String message,
                    int newEventSbtCd) {

        super(newParentFrame);
        this.parentFrame = newParentFrame;
        this.dispDialogMsgId = messageId;
        this.dispDialogMsg = message;
        this.eventSbtCd = newEventSbtCd;
        this.initialize(genDate, btnKind, messageKind, messageId, message);
    }


    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] ダイアログを生成します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param genDate 発生時刻
     * @param btnKind ボタン種別
     * @param messageKind メッセージ種別
     * @param messageId メッセージID
     * @param message メッセージ
     */
    private void initialize(String genDate, int btnKind, int messageKind,
                    String messageId, String message) {

        // タイトルを設定
        this.setTitle(getDialogTitle(messageKind, GeneralEquipRemoteCtrlCL.FUNCTION_NAME,
                        genDate));
        // ウィンドウリスナーを登録
        this.addWindowListener(new DialogWindowAdapter());
        // ダイアログレイアウトの配置制約生成
        this.dialogPanelLayout = new GridBagLayout();
        this.dialogArrangeRestriction = new GridBagConstraints();
        // メッセージレイアウトの配置制約生成
        this.messagePanelLayout = new GridBagLayout();
        this.messageArrangeRestriction = new GridBagConstraints();
        // パネルをダイアログに登録
        this.getContentPane().add(getMessagePanel(messageKind, messageId, message));
        this.getContentPane().add(getButtonPanel(btnKind));
        this.getContentPane().setLayout(dialogPanelLayout);

        // タイトルの幅を算出
        int maxWidth = ((GeneralEquipRemoteCtrlCL.FUNCTION_NAME).getBytes().length * TITLE_BYTE_WIDTH)
                        + TITLE_STANDARD_WIDTH;
        // タイトルの幅が大きい場合
        if ((int) getPreferredSize().getWidth() <= maxWidth) {
            // ダイアログの幅をタイトルに合わせる
            setSize(maxWidth, (int) getPreferredSize().getHeight());
        } else {
            // ダイアログの幅をメッセージに合わせる
            setSize(getPreferredSize());
        }
        // 親フレームの中心に表示位置を設定
        this.setLocationRelativeTo(parentFrame);

    }


    /**
     * <p>[概 要] メッセージパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageKind メッセージ種別
     * @param messageId メッセージID
     * @param message メッセージ
     * @return メッセージパネル
     */
    private BasePanel getMessagePanel(int messageKind, String messageId, String message) {

        if (messagePanel == null) {

            // メッセージレイアウトの配置制約にアイコンラベルを設定
            messageArrangeRestriction.gridx = 0;
            messageArrangeRestriction.gridy = 0;
            messageArrangeRestriction.insets = new Insets(0, 0, 0, 5);
            messagePanelLayout.setConstraints(getIconLbl(messageKind),
                            messageArrangeRestriction);

            // メッセージレイアウトの配置制約にメッセージIDラベルを設定
            messageArrangeRestriction.gridx = 1;
            messageArrangeRestriction.fill = GridBagConstraints.HORIZONTAL;
            messagePanelLayout.setConstraints(getMessageIdLbl(messageId),
                            messageArrangeRestriction);

            // メッセージパネルを生成
            messagePanel = new BasePanel();
            messagePanel.setLayout(messagePanelLayout);

            // y軸
            int y = 1;

            // 取得したメッセージを設定(メッセージ・改行文字列・改行文字列の表示属性)
            StringTokenizer strTknMsg = new StringTokenizer(message,
                            ClientUtil.LINE_SEPARATOR, false);

            while (strTknMsg.hasMoreTokens()) {
                // メッセージラベルを作成する
                BaseLabel msgLbl = new BaseLabel(strTknMsg.nextToken().trim());

                // メッセージレイアウトの配置制約にメッセージラベルを設定
                messageArrangeRestriction.gridx = 1;
                messageArrangeRestriction.gridy = y;
                messagePanelLayout.setConstraints(msgLbl, messageArrangeRestriction);

                // メッセージパネルに追加
                messagePanel.add(msgLbl);

                // y軸インプリメント
                y++;
            }

            // メッセージパネルに追加
            messagePanel.add(getIconLbl(messageKind));
            messagePanel.add(getMessageIdLbl(messageId));

            // メッセージパネルのサイズを設定
            messagePanel.setSize(messagePanel.getPreferredSize());
        }
        return messagePanel;
    }


    /**
     * <p>[概 要] ボタンパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param btnKind ボタン種別
     * @return ボタンパネル
     */
    private BasePanel getButtonPanel(int btnKind) {

        if (buttonPanel == null) {
            buttonPanel = new BasePanel();

            // ボタン種別を判定
            if (btnKind == DialogConstants.BUTTON_KIND_OK) {

                // OKボタンの設定とパネルへの追加
                buttonPanel.add(getOkButton());
                buttonPanel.setSize(buttonPanel.getPreferredSize());

                // フォーカストラヴァーサルポリシーを生成
                BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
                // 「OK ボタン」をフォーカスオーダーの最初に設定
                order.addOrderComponent(okButton);
                // フォーカストラヴァーサルポリシーをダイアログに設定
                setFocusTraversalPolicy(order);

            } else if (btnKind == DialogConstants.BUTTON_KIND_YESNO) {

                // YES/NOボタンの設定とパネルへの追加
                buttonPanel.add(getYesButton());
                buttonPanel.add(getNoButton());
                buttonPanel.setSize(buttonPanel.getPreferredSize());

                // フォーカストラヴァーサルポリシーを生成
                BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
                // 「YES ボタン」をフォーカスオーダーの最初に設定
                order.addOrderComponent(yesButton);
                // 「NO ボタン」をフォーカスオーダー次に設定
                order.addOrderComponent(noButton);
                // フォーカストラヴァーサルポリシーをダイアログに設定
                setFocusTraversalPolicy(order);
            }

            // ダイアログレイアウトの配置制約設定
            dialogArrangeRestriction.gridwidth = GridBagConstraints.REMAINDER;
            dialogArrangeRestriction.fill = GridBagConstraints.HORIZONTAL;

            // パネルに配置制約を適用
            dialogArrangeRestriction.insets = new Insets(20, 15, 5, 15);
            dialogPanelLayout.setConstraints(messagePanel, dialogArrangeRestriction);
            dialogArrangeRestriction.insets = new Insets(0, 15, 15, 15);
            dialogPanelLayout.setConstraints(buttonPanel, dialogArrangeRestriction);

        }
        return buttonPanel;
    }


    /**
     * <p>[概 要] アイコンラベルを返します。</p>
     * <p>[詳 細] getImageIcon メソッドを使用して、アイコンを設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageKind メッセージ種別
     * @return アイコンラベル
     */
    private BaseLabel getIconLbl(int messageKind) {

        if (iconLbl == null) {
            iconLbl = new BaseLabel();
            // メッセージ種別を判定
            if (messageKind == DialogConstants.MESSAGE_KIND_ERROR) {
                icon = getImageIcon(DialogConstants.ICON_ERROR);
            } else if (messageKind == DialogConstants.MESSAGE_KIND_INFORMATION) {
                icon = getImageIcon(DialogConstants.ICON_INFORMATION);
            } else if (messageKind == DialogConstants.MESSAGE_KIND_WARNING) {
                icon = getImageIcon(DialogConstants.ICON_WARNING);
            } else if (messageKind == DialogConstants.MESSAGE_KIND_QUESTION) {
                icon = getImageIcon(DialogConstants.ICON_QUESTION);
            } else if (messageKind == DialogConstants.MESSAGE_KIND_PROCESS) {
                icon = getImageIcon(DialogConstants.ICON_PROCESS);
            } else {
                icon = null;
            }
            iconLbl.setIcon(icon);
        }
        return iconLbl;
    }


    /**
     * <p>[概 要] メッセージ ID ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージ ID
     * @return メッセージ ID ラベル
     */
    private BaseLabel getMessageIdLbl(String messageId) {

        if (messageIdLbl == null) {
            messageIdLbl = new BaseLabel(messageId);
        }
        return messageIdLbl;
    }


    /**
     * <p>[概 要] OK ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return OK ボタン
     */
    private BaseButton getOkButton() {

        if (okButton == null) {
            okButton = new BaseButton(DialogConstants.BUTTON_TEXT_OK);
            okButton.addActionListener(new DialogButtonAdapter(this));
            okButton.addKeyListener(new DialogButtonAdapter(this));
        }
        return okButton;
    }


    /**
     * <p>[概 要] YES ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return YES ボタン
     */
    private BaseButton getYesButton() {

        if (yesButton == null) {
            yesButton = new BaseButton(DialogConstants.BUTTON_TEXT_YES);
            yesButton.addActionListener(new DialogButtonAdapter(this));
            yesButton.addKeyListener(new DialogButtonAdapter(this));
        }
        return yesButton;
    }


    /**
     * <p>[概 要] NO ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return NO ボタン
     */
    private BaseButton getNoButton() {

        if (noButton == null) {
            noButton = new BaseButton(DialogConstants.BUTTON_TEXT_NO);
            noButton.addActionListener(new DialogButtonAdapter(this));
            noButton.addKeyListener(new DialogButtonAdapter(this));
        }
        return noButton;
    }


    /**
     * <p>[概 要] ダイアログのボタンを押下すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 親フレームに押下結果を返してダイアログを破棄します。</p>
     * @param e アクションイベント
     */
    protected void buttonActionPerformed(ActionEvent e) {

        // 押下結果
        int answer;

        // 押下されたダイアログボタンを判定
        if (e.getSource() == yesButton) {

            // 押下結果にYESを設定
            answer = DialogConstants.YES_OPTION;
        } else if (e.getSource() == noButton) {

            // 押下結果にNOを設定
            answer = DialogConstants.NO_OPTION;
        } else {

            // 押下結果にOKを設定
            answer = DialogConstants.OK_OPTION;
        }

        // 親フレームを判定
        if (parentFrame != null) {
            // 表示ダイアログメッセージを消去
            parentFrame.removeDispDialogMsg(dispDialogMsg);

            // 表示ダイアログ数を減算し、その結果を取得
            int dispDialogCnt = parentFrame.decreaseDispDialog();

            if (dispDialogCnt == 0) {
                // 表示ダイアログ数が０の場合
                // 親フレームを使用可能に設定
                parentFrame.setEnabled(true);
            }
            // 親フレームに離された結果を返す
            parentFrame.replyDialogAnswer(answer, eventSbtCd);
        }

        // ダイアログを破棄
        dispose();
    }


    /**
     * <p>[概 要] ダイアログでキーを離したときに呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 親フレームにキーを離された結果を返してダイアログを破棄します。</p>
     * @param e キーイベント
     */
    protected void dialogKeyReleased(KeyEvent e) {

        // 離されたキーコードを判定
        if ((e.getKeyCode() == KeyEvent.VK_ENTER)
                        || (e.getKeyCode() == KeyEvent.VK_ESCAPE)) {
            // 押下結果
            int answer;

            // 押下されたダイアログボタンを判定
            if (e.getSource() == yesButton) {

                // 押下結果にYESを設定
                answer = DialogConstants.YES_OPTION;
            } else if (e.getSource() == noButton) {

                // 押下結果にNOを設定
                answer = DialogConstants.NO_OPTION;
            } else {

                // 押下結果にOKを設定
                answer = DialogConstants.OK_OPTION;
            }

            // 親フレームを判定
            if (parentFrame != null) {
                // 表示ダイアログメッセージを消去
                parentFrame.removeDispDialogMsg(dispDialogMsg);

                // 表示ダイアログ数を減算し、その結果を取得
                int dispDialogCnt = parentFrame.decreaseDispDialog();

                if (dispDialogCnt == 0) {
                    // 表示ダイアログ数が０の場合
                    // 親フレームを使用可能に設定
                    parentFrame.setEnabled(true);
                }
                // 親フレームに離された結果を返す
                parentFrame.replyDialogAnswer(answer, eventSbtCd);
            }
            // ダイアログを破棄
            dispose();
        }
    }


    /**
     * <p>[概 要] ダイアログ終了時に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e ウインドウイベント
     */
    protected void closeActionPerformed(WindowEvent e) {

        // 親フレームを判定
        if (parentFrame != null) {
            // 表示ダイアログメッセージを消去
            parentFrame.removeDispDialogMsg(dispDialogMsg);

            // 表示ダイアログ数を減算し、その結果を取得
            int dispDialogCnt = parentFrame.decreaseDispDialog();

            if (dispDialogCnt == 0) {
                // 表示ダイアログ数が０の場合
                // 親フレームを使用可能に設定
                parentFrame.setEnabled(true);
            }
            // 親フレームに離された結果を返す

            // 押下結果
            int answer;
            if (dispDialogMsgId.equals(GeneralEquipRemoteCtrlDialogMsgSetter.COMPUL_ACT_CONFIRM)
                            || dispDialogMsgId.equals(GeneralEquipRemoteCtrlDialogMsgSetter.INFO_REMAIN_ERROR)) {
                answer = DialogConstants.NO_OPTION;
            } else {
                answer = DialogConstants.OK_OPTION;
            }
            parentFrame.replyDialogAnswer(answer, eventSbtCd);
        }
        // ダイアログを破棄
        dispose();
    }
}

/*
 * $Log: GeneralEquipRemoteCtrlDialog.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */