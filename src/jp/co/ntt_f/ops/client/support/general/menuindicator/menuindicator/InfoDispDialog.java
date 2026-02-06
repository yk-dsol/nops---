package jp.co.ntt_f.ops.client.support.general.menuindicator.menuindicator;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;
import java.util.StringTokenizer;

import javax.swing.ImageIcon;
import javax.swing.JDialog;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.ClientCommonPathConstants;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 情報表示用のダイアログです。</p>
 * <p>[詳 細] ユーザに情報を通知するだけのシンプルなダイアログです。
 * OKボタン専用で、アクションは親画面に通知されません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩
 */
public class InfoDispDialog extends JDialog {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InfoDispDialog.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(InfoDispDialog.class);

    /**
     * タイトルの最低基準の幅です。
     */
    private static final int TITLE_STANDARD_WIDTH = 230;

    /**
     * タイトルの１バイト辺りの幅です。
     */
    private static final int TITLE_BYTE_WIDTH = 7;

    /**
     * メッセージパネルです。
     */
    protected BasePanel messagePanel;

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
     * イメージアイコンです。
     */
    protected ImageIcon icon;

    /**
     * OK ボタンです。
     */
    protected BaseButton okButton;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     * @param newParentFrame 親フレーム
     */
    protected InfoDispDialog(AbstractFrame newParentFrame) {
        super(newParentFrame);
    }

    /**
     * <p>[概 要] ダイアログを生成して返します。</p>
     * <p>[詳 細] メッセージを取得する際に MessageHandlerUtil クラスを使用します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentFrame 親フレーム
     * @param title       タイトル
     * @param genDate     発生時刻
     * @param messageKind メッセージ種別
     * @param messageId   メッセージID
     * @return 生成されたダイアログ
     */
    public static InfoDispDialog createDialog(AbstractFrame parentFrame,
                                          String title,
                                          String genDate,
                                          int messageKind,
                                          String messageId) {

        // メッセージを取得
        String message = MessageHandlerUtil.getMessage(messageId, null);

        return createDialog(parentFrame, title, genDate, messageKind, messageId, message);
    }

    /**
     * <p>[概 要] ダイアログを生成して返します。</p>
     * <p>[詳 細] メッセージを取得する際に MessageHandlerUtil クラスを使用します。</p>
     * <p>[備 考] 引数 strArgs には、決して null を使用しないで下さい。</p>
     * @param parentFrame   親フレーム
     * @param title         タイトル
     * @param genDate       発生時刻
     * @param messageKind   メッセージ種別
     * @param messageId     メッセージID
     * @param messageValues メッセージに埋め込む文字列
     * @return 生成されたダイアログ
     */
    public static InfoDispDialog createDialog(AbstractFrame parentFrame,
                                          String title,
                                          String genDate,
                                          int messageKind,
                                          String messageId,
                                          String[] messageValues) {

        // メッセージを取得
        String message = MessageHandlerUtil.getMessage(messageId, messageValues);

        return createDialog(parentFrame, title, genDate, messageKind, messageId, message);
    }

    /**
     * <p>[概 要] ダイアログを生成して返します。</p>
     * <p>[詳 細] OK ボタン又は YES/NO ボタン又はボタン無し専用のダイアログです。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentFrame 親フレーム
     * @param title       タイトル
     * @param genDate     発生時刻
     * @param messageKind メッセージ種別
     * @param messageId   メッセージID
     * @param message     メッセージ
     * @return 生成されたダイアログ
     */
    public static InfoDispDialog createDialog(AbstractFrame parentFrame,
                                          String title,
                                          String genDate,
                                          int messageKind,
                                          String messageId,
                                          String message) {

        // ダイアログを生成
        InfoDispDialog base = new InfoDispDialog(parentFrame);

        // メッセージ種別を判定
        if (messageKind == DialogConstants.MESSAGE_KIND_ERROR
            || messageKind == DialogConstants.MESSAGE_KIND_INFORMATION
            || messageKind == DialogConstants.MESSAGE_KIND_WARNING) {

            // 発生時刻を判定
            if (genDate == null) {

                // タイトル及び発生時刻を設定
                base.setTitle(DialogConstants.TITLE_HEAD + " " + title + " " + ClientUtil.getSystemDate());
            } else {

                // タイトル及び発生時刻を設定
                base.setTitle(DialogConstants.TITLE_HEAD + " " + title + " " + genDate);
            }
        } else {

            // タイトルを設定
            base.setTitle(DialogConstants.TITLE_HEAD + " " + title);
        }

        // サイズ変更を不可に設定
        base.setResizable(false);

        // ダイアログレイアウトの配置制約生成及び設定
        base.dialogPanelLayout = new GridBagLayout();
        base.dialogArrangeRestriction = new GridBagConstraints();
        base.dialogArrangeRestriction.gridwidth = GridBagConstraints.REMAINDER;
        base.dialogArrangeRestriction.fill = GridBagConstraints.HORIZONTAL;

        // メッセージレイアウトの配置制約生成及び設定
        base.messagePanelLayout = new GridBagLayout();
        base.messageArrangeRestriction = new GridBagConstraints();

        // メッセージ種別を判定
        if (messageKind == DialogConstants.MESSAGE_KIND_ERROR) {

            base.icon = getImageIcon(DialogConstants.ICON_ERROR);
        } else if (messageKind == DialogConstants.MESSAGE_KIND_INFORMATION) {

            base.icon = getImageIcon(DialogConstants.ICON_INFORMATION);
        } else if (messageKind == DialogConstants.MESSAGE_KIND_WARNING) {

            base.icon = getImageIcon(DialogConstants.ICON_WARNING);
        } else if (messageKind == DialogConstants.MESSAGE_KIND_QUESTION) {

            base.icon = getImageIcon(DialogConstants.ICON_QUESTION);
        } else if (messageKind == DialogConstants.MESSAGE_KIND_PROCESS) {

            base.icon = getImageIcon(DialogConstants.ICON_PROCESS);
        } else {

            base.icon = null;
        }

        // アイコンラベルを作成する
        BaseLabel iconLbl = new BaseLabel();
        iconLbl.setIcon(base.icon);

        // メッセージレイアウトの配置制約にアイコンラベルを設定
        base.messageArrangeRestriction.gridx = 0;
        base.messageArrangeRestriction.gridy = 0;
        base.messageArrangeRestriction.insets = new Insets(0, 0, 0, 5);
        base.messagePanelLayout.setConstraints(iconLbl, base.messageArrangeRestriction);

        // メッセージIDラベルを作成する
        BaseLabel msgIDLbl = new BaseLabel(messageId);

        // メッセージレイアウトの配置制約にメッセージIDラベルを設定
        base.messageArrangeRestriction.gridx = 1;
        base.messageArrangeRestriction.fill = GridBagConstraints.HORIZONTAL;
        base.messagePanelLayout.setConstraints(msgIDLbl, base.messageArrangeRestriction);

        // メッセージパネルを生成
        base.messagePanel = new BasePanel();
        base.messagePanel.setLayout(base.messagePanelLayout);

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
            base.messageArrangeRestriction.gridx = 1;
            base.messageArrangeRestriction.gridy = y;
            base.messagePanelLayout.setConstraints(msgLbl, base.messageArrangeRestriction);

            // メッセージパネルに追加
            base.messagePanel.add(msgLbl);
            // y軸インプリメント
            y++;
        }

        // メッセージパネルに追加
        base.messagePanel.add(iconLbl);
        base.messagePanel.add(msgIDLbl);
        // メッセージパネルのサイズを設定
        base.messagePanel.setSize(base.messagePanel.getPreferredSize());

        // ボタンパネルを生成
        base.buttonPanel = new BasePanel();


        // OKボタンを生成
        base.okButton = new BaseButton(DialogConstants.BUTTON_TEXT_OK);
        base.okButton.addActionListener(new DialogButtonAdapter(base));
        base.okButton.addKeyListener(new DialogButtonAdapter(base));

        // OKボタンの設定とパネルへの追加
        base.buttonPanel.add(base.okButton);
        base.buttonPanel.setSize(base.buttonPanel.getPreferredSize());

        // ウィンドウリスナーを登録
        base.addWindowListener(new DialogWindowAdapter());

        // フォーカストラヴァーサルポリシーを生成
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        // 「OK ボタン」をフォーカスオーダーの最初に設定
        order.addOrderComponent(base.okButton);
        // フォーカストラヴァーサルポリシーをダイアログに設定
        base.setFocusTraversalPolicy(order);


        // パネルに配置制約を適用
        base.dialogArrangeRestriction.insets = new Insets(20, 15, 5, 15);
        base.dialogPanelLayout.setConstraints(base.messagePanel, base.dialogArrangeRestriction);
        base.dialogArrangeRestriction.insets = new Insets(0, 15, 15, 15);
        base.dialogPanelLayout.setConstraints(base.buttonPanel, base.dialogArrangeRestriction);

        // パネルをダイアログに登録
        base.getContentPane().setLayout(base.dialogPanelLayout);
        base.getContentPane().add(base.messagePanel);
        base.getContentPane().add(base.buttonPanel);

        // タイトルの幅を算出
        int maxWidth = (title.getBytes().length * TITLE_BYTE_WIDTH) + TITLE_STANDARD_WIDTH;

        // タイトルの幅が大きい場合
        if ((int)base.getPreferredSize().getWidth() <= maxWidth) {

            // ダイアログの幅をタイトルに合わせる
            base.setSize(maxWidth, (int)base.getPreferredSize().getHeight());
        } else {

            // ダイアログの幅をメッセージに合わせる
            base.setSize(base.getPreferredSize());
        }

        // 親フレームの中心に表示位置を設定
        base.setLocationRelativeTo(parentFrame);
        // 背景色を設定
        base.getContentPane().setBackground(BaseColorConstants.BACK_WIDGETS);

        base.validate();
        base.invalidate();

        return base;
    }

    /**
     * <p>[概 要] イメージアイコンを生成して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param fileName イメージアイコンのファイル名
     * @return 生成されたイメージアイコン
     */
    protected static ImageIcon getImageIcon(String fileName) {

        // イメージディレクトリのパスを取得
        String imagePath = ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR;
        // イメージファイルを生成
        File file = new File(imagePath + fileName);

        // イメージファイルがある場合
        if (file.exists()) {

            return new ImageIcon(file.getPath());
        } else {

            // デバック出力の場合
            if (MHH.isDebug()) {

                MHH.debug("Couldn't find file: " + imagePath + fileName);
            }
            return null;
        }
    }

    /**
     * <p>[概 要] ダイアログを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 親フレームを使用不可能に設定します。</p>
     */
    public void showDialog() {
        // ダイアログを表示
        setVisible(true);
    }

    /**
     * <p>[概 要] ダイアログを終了します。</p>
     * <p>[詳 細] ダイアログを破棄します。</p>
     * <p>[備 考] 親フレームを使用可能に設定して最前面に移動します。</p>
     */
    public void closeDialog() {
        // ダイアログを破棄
        dispose();
    }

    /**
     * <p>[概 要] ダイアログボタンのアクションイベントを受け取るためのアダプターです。</p>
     * <p>[詳 細] ダイアログを破棄します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 遠藤 充浩
     */
    private static final class DialogButtonAdapter extends KeyAdapter implements ActionListener {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: InfoDispDialog.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * ダイアログです。
         */
        private InfoDispDialog dialog;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newDialog ダイアログ
         */
        private DialogButtonAdapter(InfoDispDialog newDialog) {

            this.dialog = newDialog;
        }

        /**
         * <p>[概 要] ダイアログボタンのアクションが発生すると呼び出されます。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 親フレームに押下結果を返してダイアログを破棄します。</p>
         * @param e アクションイベント
         */
        public void actionPerformed(ActionEvent e) {

            // ダイアログを破棄
            dialog.dispose();
        }

        /**
         * <p>[概 要] キーを離したときに呼び出されます。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 親フレームにキーを離された結果を返してダイアログを破棄します。</p>
         * @param e キーイベント
         */
        public void keyReleased(KeyEvent e) {

            // 離されたキーコードを判定
            if (e.getKeyCode() == KeyEvent.KEY_PRESSED
                && (e.getKeyCode() == KeyEvent.VK_ENTER) || (e.getKeyCode() == KeyEvent.VK_SPACE)) {
                // ダイアログを破棄
                dialog.dispose();
            }
        }
    }

    /**
     * <p>[概 要] ダイアログのウインドウイベントを受け取るためのアダプターです。</p>
     * <p>[詳 細] ダイアログのクローズ及び可視処理に対応しています。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 遠藤 充浩
     */
    private static final class DialogWindowAdapter extends WindowAdapter {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: InfoDispDialog.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        private DialogWindowAdapter() {
        }

        /**
         * <p>[概 要] ダイアログがクローズ処理中である時に呼び出されます。</p>
         * <p>[詳 細] ダイアログクローズ時に、クローズ処理を中断します。</p>
         * <p>[備 考] 特にありません。</p>
         * @param e ウインドウイベント
         */
        public void windowClosing(WindowEvent e) {
            // ダイアログを破棄
            ((InfoDispDialog)e.getComponent()).dispose();
        }
    }
}

/*
 * $Log: InfoDispDialog.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */