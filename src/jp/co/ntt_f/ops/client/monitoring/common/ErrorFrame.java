package jp.co.ntt_f.ops.client.monitoring.common;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.io.File;
import java.util.StringTokenizer;
import javax.swing.ImageIcon;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.ClientCommonPathConstants;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 画面起動に失敗した事を通知する画面です。</p>
 * <p>[詳 細] エラーが起こった際、エラーが起きたことをダイアログとして通知します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 */
public class ErrorFrame extends AbstractFrame {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ErrorFrame.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(ErrorFrame.class);

    /**
     * タイトルの最低基準の幅です。
     */
    private static final int TITLE_STANDARD_WIDTH = 300;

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
     * フレームレイアウトマネージャです。
     */
    protected GridBagLayout framePanelLayout;

    /**
     * フレームコンポーネント配置制約です。
     */
    protected GridBagConstraints frameArrangeRestriction;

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
     */
    protected ErrorFrame() {
        super(false, false, 0);
    }


    /**
     * <p>[概 要] フレームを生成して表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param title     タイトル
     * @param messageId メッセージ ID
     */
    public static void showFrame(String title, String messageId) {

        // メッセージを取得
        String message = MessageHandlerUtil.getMessage(messageId, null);

        showFrame(title, messageId, message);

    }


    /**
     * <p>[概 要] フレームを生成して表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param title         タイトル
     * @param messageId     メッセージ ID
     * @param messageValues メッセージに埋め込む文字列
     */
    public static void showFrame(String title, String messageId, String[] messageValues) {

        // メッセージを取得
        String message = MessageHandlerUtil.getMessage(messageId, messageValues);

        showFrame(title, messageId, message);

    }


    /**
     * <p>[概 要] フレームを生成して表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param title     タイトル
     * @param messageId メッセージ ID
     * @param message   メッセージ
     */
    private static void showFrame(String title, String messageId, String message) {

        // フレームを生成
        ErrorFrame frame = new ErrorFrame();

        // タイトル及び発生時刻を設定
        frame.setTitle(DialogConstants.TITLE_HEAD + " " + title + " " + ClientUtil.getSystemDate());

        // フレームレイアウトの配置制約生成及び設定
        frame.framePanelLayout = new GridBagLayout();
        frame.frameArrangeRestriction = new GridBagConstraints();
        frame.frameArrangeRestriction.gridwidth = GridBagConstraints.REMAINDER;
        frame.frameArrangeRestriction.fill = GridBagConstraints.HORIZONTAL;

        // メッセージレイアウトの配置制約生成及び設定
        frame.messagePanelLayout = new GridBagLayout();
        frame.messageArrangeRestriction = new GridBagConstraints();

        // メッセージ種別を判定
        frame.icon = getImageIcon(DialogConstants.ICON_ERROR);

        // アイコンラベルを作成する
        BaseLabel iconLbl = new BaseLabel();
        iconLbl.setIcon(frame.icon);

        // メッセージレイアウトの配置制約にアイコンラベルを設定
        frame.messageArrangeRestriction.gridx = 0;
        frame.messageArrangeRestriction.gridy = 0;
        frame.messageArrangeRestriction.insets = new Insets(0, 0, 0, 5);
        frame.messagePanelLayout.setConstraints(iconLbl, frame.messageArrangeRestriction);

        // メッセージIDラベルを作成する
        BaseLabel messageIdLbl = new BaseLabel(messageId);

        // メッセージレイアウトの配置制約にメッセージIDラベルを設定
        frame.messageArrangeRestriction.gridx = 1;
        frame.messageArrangeRestriction.fill = GridBagConstraints.HORIZONTAL;
        frame.messagePanelLayout.setConstraints(messageIdLbl, frame.messageArrangeRestriction);

        // メッセージパネルを生成
        frame.messagePanel = new BasePanel();
        frame.messagePanel.setLayout(frame.messagePanelLayout);

        // y軸
        int y = 1;

        // 取得したメッセージを設定(メッセージ・改行文字列・改行文字列の表示属性)
        StringTokenizer strTknmessage = new StringTokenizer(message,
                                                        ClientUtil.LINE_SEPARATOR,
                                                        false);

        while (strTknmessage.hasMoreTokens()) {
            // メッセージラベルを作成する
            BaseLabel messageLbl = new BaseLabel(strTknmessage.nextToken().trim());

            // メッセージレイアウトの配置制約にメッセージラベルを設定
            frame.messageArrangeRestriction.gridx = 1;
            frame.messageArrangeRestriction.gridy = y;
            frame.messagePanelLayout.setConstraints(messageLbl, frame.messageArrangeRestriction);

            // メッセージパネルに追加
            frame.messagePanel.add(messageLbl);
            // y軸インプリメント
            y++;
        }

        // メッセージパネルに追加
        frame.messagePanel.add(iconLbl);
        frame.messagePanel.add(messageIdLbl);
        // メッセージパネルのサイズを設定
        frame.messagePanel.setSize(frame.messagePanel.getPreferredSize());

        // ボタンパネルを生成
        frame.buttonPanel = new BasePanel();

        // OKボタンを生成
        frame.okButton = new BaseButton(DialogConstants.BUTTON_TEXT_OK);
        frame.okButton.addActionListener(new CloseButtonActionAdapter(frame));

        // OKボタンの設定とパネルへの追加
        frame.buttonPanel.add(frame.okButton);
        frame.buttonPanel.setSize(frame.buttonPanel.getPreferredSize());

        // フォーカストラヴァーサルポリシーを生成
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        // 「OK ボタン」をフォーカスオーダーの最初に設定
        order.addOrderComponent(frame.okButton);
        // フォーカストラヴァーサルポリシーをフレームに設定
        frame.setFocusTraversalPolicy(order);

        // パネルに配置制約を適用
        frame.frameArrangeRestriction.insets = new Insets(20, 15, 5, 15);
        frame.framePanelLayout.setConstraints(frame.messagePanel, frame.frameArrangeRestriction);
        frame.frameArrangeRestriction.insets = new Insets(0, 15, 15, 15);
        frame.framePanelLayout.setConstraints(frame.buttonPanel, frame.frameArrangeRestriction);

        // パネルをフレームに登録
        frame.getContentPane().setLayout(frame.framePanelLayout);
        frame.getContentPane().add(frame.messagePanel);
        frame.getContentPane().add(frame.buttonPanel);

        // タイトルの幅を算出
        int maxWidth = (title.getBytes().length * TITLE_BYTE_WIDTH) + TITLE_STANDARD_WIDTH;

        // タイトルの幅が大きい場合
        if ((int)frame.getPreferredSize().getWidth() <= maxWidth) {
            // ダイアログの幅をタイトルに合わせる
            frame.setSize(maxWidth, (int)frame.getPreferredSize().getHeight());
        } else {
            // ダイアログの幅をメッセージに合わせる
            frame.setSize(frame.getPreferredSize());
        }

        // 画面の中心に表示位置を設定
        frame.setBounds(ClientUtil.getCenterRectangle(frame.getWidth(), frame.getHeight()));
        frame.validate();
        frame.invalidate();

        // フレームを表示
        frame.setVisible(true);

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
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] 何もしません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {
    }


    /**
     * <p>[概 要] 画面終了時に呼ばれます。</p>
     * <p>[詳 細] OK ボタン押下時にも呼ばれます。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {
        // フレームを破棄
        dispose();
    }

}


/*
 * $Log: ErrorFrame.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */