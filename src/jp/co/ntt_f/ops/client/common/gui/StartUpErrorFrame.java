// CWK2-0260 PT 修正開始
//package jp.co.ntt_f.ops.client.base.control;
package jp.co.ntt_f.ops.client.common.gui;
// CWK2-0260 PT 修正終了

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
// II-V1-5-2 追加行
import jp.co.ntt_f.ops.publishing.common.services.station.TermRequestLimitManager;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] クライアントのシステム起動に失敗した事を通知する画面です。</p>
 * <p>[詳 細] クライアントの初期処理で例外が発生した場合に、その旨をユーザに通知する
 *            ための画面です。</p>
 * <p>[備 考] この画面はメインスレッドから表示されることを想定しており、この画面が
 *            表示されてから閉じられるまでの間、この画面を表示しようとしたスレッドは
 *            待ち状態に突入する点に注意して下さい。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/2/14 CWK2-0260 PT 対応。
 *            2012/03/08 II-V1-5-2 変更</p>
 * <p>Copyright(c) 2005,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西村 正英
 * @author 2006/2/14 西村 正英 CWK2-0260 PT 対応
 * @author 林 範そく II-V1-5-2 変更
 */
public class StartUpErrorFrame extends AbstractFrame {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: StartUpErrorFrame.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(StartUpErrorFrame.class);

    /**
     * タイトルの最低基準の幅です。
     */
    private static final int TITLE_STANDARD_WIDTH = 300;

    /**
     * タイトルの１バイト辺りの幅です。
     */
    private static final int TITLE_BYTE_WIDTH = 8;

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
     * この画面がクローズされているかどうかを示します。
     */
    protected boolean closed;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    protected StartUpErrorFrame() {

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
     * <p>[履 歴] 2012/03/08 II-V1-5-2 変更</p>
     * <p>[備 考] 外部からの呼び出しを禁止します。</p>
     * @param title     タイトル
     * @param messageId メッセージ ID
     * @param message   メッセージ
     */
    public static void showFrame(String title, String messageId, String message) {

        // フレームを生成
        StartUpErrorFrame frame = new StartUpErrorFrame();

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
        // II-V1-5-2 変更開始
        // frame.icon = getImageIcon(DialogConstants.ICON_ERROR);
        if (TermRequestLimitManager.FAILED_DIALOG_MESSAGE_ID.equals(messageId)) {
            // 配信サーバの端末要求処理同時実行数制限によるダイアログの場合は
            // 情報ダイアログとして表示します。
            frame.icon = getImageIcon(DialogConstants.ICON_INFORMATION);
        } else {
            frame.icon = getImageIcon(DialogConstants.ICON_ERROR);
        }
        // II-V1-5-2 変更開始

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
        StringTokenizer strTknmessage = new StringTokenizer(message, ClientUtil.LINE_SEPARATOR, false);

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

        // このメソッドを呼び出したスレッドを画面が閉じられるまで待ち状態にする
        frame.waitForClosing();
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
     * <p>[詳 細] この画面を表示したスレッドの待ち状態を解除した後、画面を破棄します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {

        // 画面をプライベートロック
        synchronized (this) {

            closed = true;
            // 待機中の全てのスレッドを再開
            notifyAll();
        }
        // フレームを破棄
        dispose();
    }

    /**
     * <p>[概 要] この画面が閉じられるのを待ちます。</p>
     * <p>[詳 細] この画面を表示したスレッドを待ち状態にします。待ち状態はこの画面が
     *            閉じられるまで継続します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void waitForClosing() {

        // 画面をプライベートロック
        synchronized (this) {

            try {

                // 画面がクローズされていない場合
                while (!closed) {

                    // 画面を表示したスレッドを待ち状態に設定
                    wait();
                }
            } catch (InterruptedException irEx) {

                // スレッド割り込みに対して何か対応する必要はない
            }
        }
    }
}

/*
 * $Log: StartUpErrorFrame.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */