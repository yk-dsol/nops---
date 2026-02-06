package jp.co.ntt_f.ops.client.support.common;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;
import java.util.StringTokenizer;
import javax.swing.ImageIcon;
import javax.swing.JDialog;
import javax.swing.WindowConstants;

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
 * <p>[概 要] 非同期メッセージ表示用のダイアログです。</p>
 * <p>[詳 細] 所有者(親フレーム)の活性及び非活性制御を行ないません。
 *            呼び出し時に与えたダイアログ情報を返却します。
 *            結果返却先はIDialogCallBackを実装してください。
 *            結果返却先が所有者である必要はありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/03 CWK2-0084MA 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/08/03 藤本 勇人 初版
 */
public class SComCallBackDialog extends JDialog {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComCallBackDialog.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SComCallBackDialog.class);

    /**
     * タイトルの最低基準の幅です。
     */
    private static final int TITLE_STANDARD_WIDTH = 230;

    /**
     * タイトルの１バイト辺りの幅です。
     */
    private static final int TITLE_BYTE_WIDTH = 8;

    /**
     * 親フレームです。
     */
    protected AbstractFrame parentFrame;

    /**
     * 結果返却先オブジェクトです。
     */
    protected IDialogCallBack callBack;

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
     * YES ボタンです。
     */
    protected BaseButton yesButton;

    /**
     * NO ボタンです。
     */
    protected BaseButton noButton;

    /**
     * ダイアログ情報です。
     */
    protected Object dialogInfo;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     * @param newParentFrame 親フレーム
     */
    protected SComCallBackDialog(AbstractFrame newParentFrame) {

        super(newParentFrame);
    }

    /**
     * <p>[概 要] ダイアログを表示します。</p>
     * <p>[詳 細] メッセージを取得する際に MessageHandlerUtil クラスを使用します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame 親フレーム
     * @param newCallBack    結果返却先
     * @param newDialogInfo  ダイアログ情報
     * @param newTitle       タイトル
     * @param newGenDate     発生時刻
     * @param newBtnKind     ボタン種別
     * @param newMessageKind メッセージ種別
     * @param newMessageId   メッセージID
     * @return 生成されたダイアログ
     */
    public static SComCallBackDialog createDialog(AbstractFrame newParentFrame,
                                  IDialogCallBack newCallBack,
                                  Object newDialogInfo,
                                  String newTitle,
                                  String newGenDate,
                                  int newBtnKind,
                                  int newMessageKind,
                                  String newMessageId) {

        // メッセージを取得
        String message = MessageHandlerUtil.getMessage(newMessageId, null);

        return createDialog(newParentFrame, newCallBack, newDialogInfo, newTitle, newGenDate, newBtnKind, newMessageKind, newMessageId, message);
    }

    /**
     * <p>[概 要] ダイアログを表示します。</p>
     * <p>[詳 細] メッセージを取得する際に MessageHandlerUtil クラスを使用します。</p>
     * <p>[備 考] 引数 strArgs には、決して null を使用しないで下さい。</p>
     * @param newParentFrame   親フレーム
     * @param newCallBack    結果返却先
     * @param newDialogInfo  ダイアログ情報
     * @param newTitle         タイトル
     * @param newGenDate       発生時刻
     * @param newBtnKind       ボタン種別
     * @param newMessageKind   メッセージ種別
     * @param newMessageId     メッセージID
     * @param newMessageValues メッセージに埋め込む文字列
     * @return 生成されたダイアログ
     */
    public static SComCallBackDialog createDialog(AbstractFrame newParentFrame,
                                  IDialogCallBack newCallBack,
                                  Object newDialogInfo,
                                  String newTitle,
                                  String newGenDate,
                                  int newBtnKind,
                                  int newMessageKind,
                                  String newMessageId,
                                  String[] newMessageValues) {

        // メッセージを取得
        String message = MessageHandlerUtil.getMessage(newMessageId, newMessageValues);

        return createDialog(newParentFrame, newCallBack, newDialogInfo, newTitle, newGenDate, newBtnKind, newMessageKind, newMessageId, message);
    }

    /**
     * <p>[概 要] ダイアログを表示します。</p>
     * <p>[詳 細] ボタン押下結果を返さないダイアログです。</p>
     * <p>[備 考] 所有者(親フレーム)の活性及び非活性制御を行ないません。</p>
     * @param newParentFrame   親フレーム
     * @param newCallBack    結果返却先
     * @param newDialogInfo  ダイアログ情報
     * @param newTitle         タイトル
     * @param newGenDate       発生時刻
     * @param newBtnKind       ボタン種別
     * @param newMessageKind   メッセージ種別
     * @param newMessageId     メッセージID
     * @param newMessage       メッセージ
     * @return 生成されたダイアログ
     */
    public static SComCallBackDialog createDialog(AbstractFrame newParentFrame,
                                  IDialogCallBack newCallBack,
                                  Object newDialogInfo,
                                  String newTitle,
                                  String newGenDate,
                                  int newBtnKind,
                                  int newMessageKind,
                                  String newMessageId,
                                  String newMessage) {

        // ダイアログを生成
        SComCallBackDialog base = new SComCallBackDialog(newParentFrame);

        // メッセージ種別を判定
        if (newMessageKind == DialogConstants.MESSAGE_KIND_ERROR
            || newMessageKind == DialogConstants.MESSAGE_KIND_INFORMATION
            || newMessageKind == DialogConstants.MESSAGE_KIND_WARNING) {

            // 発生時刻を判定
            if (newGenDate == null) {

                // タイトル及び発生時刻を設定
                base.setTitle(DialogConstants.TITLE_HEAD + " " + newTitle + " " + ClientUtil.getSystemDate());
            } else {

                // タイトル及び発生時刻を設定
                base.setTitle(DialogConstants.TITLE_HEAD + " " + newTitle + " " + newGenDate);
            }
        } else {

            // タイトルを設定
            base.setTitle(DialogConstants.TITLE_HEAD + " " + newTitle);
        }

        // サイズ変更を不可に設定
        base.setResizable(false);
        // 親フレームを設定
        base.parentFrame = newParentFrame;
        // 結果返却先を設定
        base.callBack = newCallBack;
        // ダイアログ情報を設定
        base.dialogInfo = newDialogInfo;

        // ダイアログレイアウトの配置制約生成及び設定
        base.dialogPanelLayout = new GridBagLayout();
        base.dialogArrangeRestriction = new GridBagConstraints();
        base.dialogArrangeRestriction.gridwidth = GridBagConstraints.REMAINDER;
        base.dialogArrangeRestriction.fill = GridBagConstraints.HORIZONTAL;

        // メッセージレイアウトの配置制約生成及び設定
        base.messagePanelLayout = new GridBagLayout();
        base.messageArrangeRestriction = new GridBagConstraints();

        // メッセージ種別を判定
        if (newMessageKind == DialogConstants.MESSAGE_KIND_ERROR) {

            base.icon = getImageIcon(DialogConstants.ICON_ERROR);
        } else if (newMessageKind == DialogConstants.MESSAGE_KIND_INFORMATION) {

            base.icon = getImageIcon(DialogConstants.ICON_INFORMATION);
        } else if (newMessageKind == DialogConstants.MESSAGE_KIND_WARNING) {

            base.icon = getImageIcon(DialogConstants.ICON_WARNING);
        } else if (newMessageKind == DialogConstants.MESSAGE_KIND_QUESTION) {

            base.icon = getImageIcon(DialogConstants.ICON_QUESTION);
        } else if (newMessageKind == DialogConstants.MESSAGE_KIND_PROCESS) {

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
        BaseLabel msgIDLbl = new BaseLabel(newMessageId);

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
        StringTokenizer strTknMsg = new StringTokenizer(newMessage,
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

        // ボタン種別を判定
        if (newBtnKind == DialogConstants.BUTTON_KIND_OK) {

            // OKボタンを生成
            base.okButton = new BaseButton(DialogConstants.BUTTON_TEXT_OK);
            base.okButton.addActionListener(new SComCallBackDialogButtonActionAdapter(base));

            // OKボタンの設定とパネルへの追加
            base.buttonPanel.add(base.okButton);
            base.buttonPanel.setSize(base.buttonPanel.getPreferredSize());

            // ウィンドウリスナーを登録
            base.addWindowListener(new SComCallBackDialogWindowAdapter(newBtnKind));

            // フォーカストラヴァーサルポリシーを生成
            BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
            // 「OK ボタン」をフォーカスオーダーの最初に設定
            order.addOrderComponent(base.okButton);
            // フォーカストラヴァーサルポリシーをダイアログに設定
            base.setFocusTraversalPolicy(order);

        } else if (newBtnKind == DialogConstants.BUTTON_KIND_YESNO) {

            // YESボタンを生成
            base.yesButton = new BaseButton(DialogConstants.BUTTON_TEXT_YES);
            base.yesButton.addActionListener(new SComCallBackDialogButtonActionAdapter(base));

            // NOボタンを生成
            base.noButton = new BaseButton(DialogConstants.BUTTON_TEXT_NO);
            base.noButton.addActionListener(new SComCallBackDialogButtonActionAdapter(base));

            // YES/NOボタンの設定とパネルへの追加
            base.buttonPanel.add(base.yesButton);
            base.buttonPanel.add(base.noButton);
            base.buttonPanel.setSize(base.buttonPanel.getPreferredSize());

            // ウィンドウリスナーを追加
            base.addWindowListener(new SComCallBackDialogWindowAdapter(newBtnKind));

            // フォーカストラヴァーサルポリシーを生成
            BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
            // 「YES ボタン」をフォーカスオーダーの最初に設定
            order.addOrderComponent(base.yesButton);
            // 「NO ボタン」をフォーカスオーダー次に設定
            order.addOrderComponent(base.noButton);
            // フォーカストラヴァーサルポリシーをダイアログに設定
            base.setFocusTraversalPolicy(order);

        } else {

            // ウィンドウリスナーを追加
            base.addWindowListener(new SComCallBackDialogWindowAdapter(newBtnKind));

        }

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
        int maxWidth = (newTitle.getBytes().length * TITLE_BYTE_WIDTH) + TITLE_STANDARD_WIDTH;

        // タイトルの幅が大きい場合
        if ((int)base.getPreferredSize().getWidth() <= maxWidth) {

            // ダイアログの幅をタイトルに合わせる
            base.setSize(maxWidth, (int)base.getPreferredSize().getHeight());
        } else {

            // ダイアログの幅をメッセージに合わせる
            base.setSize(base.getPreferredSize());
        }

        // 親フレームの中心に表示位置を設定
        base.setLocationRelativeTo(newParentFrame);
        // 背景色を設定
        base.getContentPane().setBackground(BaseColorConstants.BACK_WIDGETS);

        base.validate();
        base.invalidate();

        return base;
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
     * <p>[概 要] イメージアイコンを生成して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFileName イメージアイコンのファイル名
     * @return 生成されたイメージアイコン
     */
    protected static ImageIcon getImageIcon(String newFileName) {

        // イメージディレクトリのパスを取得
        String imagePath = ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR;
        // イメージファイルを生成
        File file = new File(imagePath + newFileName);

        // イメージファイルがある場合
        if (file.exists()) {

            return new ImageIcon(file.getPath());
        } else {

            // デバック出力の場合
            if (MHH.isDebug()) {

                MHH.debug("Couldn't find file: " + imagePath + newFileName);
            }
            return null;
        }
    }

    /**
     * <p>[概 要] ダイアログボタンのアクションイベントを受け取るためのアダプターです。</p>
     * <p>[詳 細] ダイアログボタンのアクションイベントを通知します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>[履 歴] 2006/08/03 CWK2-0084MA 対応により追加。</p>
     * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 2006/08/03 藤本 勇人 初版
     */
    private static final class SComCallBackDialogButtonActionAdapter implements ActionListener {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: SComCallBackDialog.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * ダイアログです。
         */
        private SComCallBackDialog modalDialog;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newModalDialog ダイアログ
         */
        private SComCallBackDialogButtonActionAdapter(SComCallBackDialog newModalDialog) {

            this.modalDialog = newModalDialog;
        }

        /**
         * <p>[概 要] ダイアログボタンのアクションが発生すると呼び出されます。</p>
         * <p>[詳 細] 親フレームにボタン押下結果を返しません。</p>
         * <p>[備 考] ダイアログを破棄します。</p>
         * @param e アクションイベント
         */
        public void actionPerformed(ActionEvent e) {

            // 押下結果
            int answer;

            // 押下されたダイアログボタンを判定
            if (e.getSource() == modalDialog.yesButton) {

                // 押下結果にYESを設定
                answer = DialogConstants.YES_OPTION;
            } else if (e.getSource() == modalDialog.noButton) {

                // 押下結果にNOを設定
                answer = DialogConstants.NO_OPTION;
            } else {

                // 押下結果にOKを設定
                answer = DialogConstants.OK_OPTION;
            }

            // 結果返却先を判定
            if (modalDialog.callBack != null) {
                // 結果返却先に押下結果、ダイアログ情報を返す
                modalDialog.callBack.receiveDialogAnswer(answer, modalDialog.dialogInfo);
            }

            // ダイアログを破棄
            modalDialog.dispose();
        }
    }

    /**
     * <p>[概 要] ダイアログのウインドウイベントを受け取るためのアダプターです。</p>
     * <p>[詳 細] ダイアログのウインドウイベントを通知します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>[履 歴] 2006/08/03 CWK2-0084MA 対応により追加。</p>
     * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 2006/08/03 藤本 勇人 初版
     */
    private static final class SComCallBackDialogWindowAdapter extends WindowAdapter {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: SComCallBackDialog.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * デフォルトのウィンドウクローズ操作値です。
         */
        private static final int CONSTANTS = WindowConstants.DO_NOTHING_ON_CLOSE;

        /**
         * ボタン種別です。
         */
        private int btnKind;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newBtnKind ボタン種別
         */
        private SComCallBackDialogWindowAdapter(int newBtnKind) {

            this.btnKind = newBtnKind;
        }

        /**
         * <p>[概 要] ダイアログがクローズ処理中である時に呼び出されます。</p>
         * <p>[詳 細] ダイアログを破棄します。</p>
         * <p>[備 考] 特にありません。</p>
         * @param e ウインドウイベント
         */
        public void windowClosing(WindowEvent e) {

            // ボタン種別を判定
            if (btnKind == DialogConstants.BUTTON_KIND_OK) {

                // 結果返却先を判定
                if (((SComCallBackDialog)e.getComponent()).callBack != null) {

                    // 結果返却先に戻り値OK、ダイアログ情報を返す
                    ((SComCallBackDialog)e.getComponent()).callBack.receiveDialogAnswer(DialogConstants.OK_OPTION,
                            ((SComCallBackDialog)e.getComponent()).dialogInfo);
                }

                // ダイアログを破棄
                ((SComCallBackDialog)e.getComponent()).dispose();
            } else if (btnKind == DialogConstants.BUTTON_KIND_YESNO) {

                // 結果返却先を判定
                if (((SComCallBackDialog)e.getComponent()).callBack != null) {

                    // 結果返却先に戻り値NO、ダイアログ情報を返す
                    ((SComCallBackDialog)e.getComponent()).callBack.receiveDialogAnswer(DialogConstants.NO_OPTION,
                            ((SComCallBackDialog)e.getComponent()).dialogInfo);
                }

                // ダイアログを破棄
                ((SComCallBackDialog)e.getComponent()).dispose();
            } else {

                // ダイアログを終了させない
                ((SComCallBackDialog)e.getComponent()).setDefaultCloseOperation(CONSTANTS);
            }

        }
    }
}

/*
 * $Log: SComCallBackDialog.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */