package jp.co.ntt_f.ops.client.monitoring.monitoring.base;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
// CWK2-0143PT2 削除行
//import java.awt.event.KeyEvent;
import java.awt.event.WindowEvent;
import java.util.StringTokenizer;
import javax.swing.ImageIcon;
import javax.swing.WindowConstants;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;

/**
 * <p>[概 要] 監視業務で使用するダイアログです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/29 CWK2-0143PT2 対応。</p>
 * <p>[履 歴] 2006/12/20 v2_2-02 変更。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2006/06/29 西村 正英 CWK2-0143PT2 対応
 * @author 2006/12/20 方 頴慧 v2_2-02 変更
 */
public class MonitoringDialog extends AbstractMonitoringDialog {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitoringDialog.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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
     * YES ボタンです。
     */
    protected BaseButton yesButton;

    /**
     * NO ボタンです。
     */
    protected BaseButton noButton;

    /**
     * ダイアログのボタン押下結果リスナです。
     */
    protected IMonitoringDialogAnswerListener listener;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame このダイアログを表示する画面
     */
    protected MonitoringDialog(AbstractAsyncFrame newParentFrame) {

        this(newParentFrame, newParentFrame);
    }
    //v2_2-02 追加開始
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentDialog このダイアログを表示する画面
     */
    protected MonitoringDialog(AbstractAsyncDialog newParentDialog) {

        this(newParentDialog, newParentDialog);
    }
    //v2_2-02 追加終了  

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame このダイアログを表示する画面
     * @param newListener このダイアログのボタン押下結果リスナ
     */
    protected MonitoringDialog(AbstractAsyncFrame newParentFrame,
        IMonitoringDialogAnswerListener newListener) {

        super(newParentFrame);
        this.listener = newListener;
    }
    //v2_2-02 追加開始    
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentDialog このダイアログを表示する画面
     * @param newListener このダイアログのボタン押下結果リスナ
     */
    protected MonitoringDialog(AbstractAsyncDialog newParentDialog,
        IMonitoringDialogAnswerListener newListener) {

        super(newParentDialog);
        this.listener = newListener;
    }
    //v2_2-02 追加終了    

    /**
     * <p>[概 要] ダイアログを生成して返します。</p>
     * <p>[詳 細] メッセージを取得する際に MessageHandlerUtil クラスを使用します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentFrame ダイアログを表示する画面
     * @param title       タイトル
     * @param genDate     発生時刻
     * @param btnKind     ボタン種別
     * @param messageKind メッセージ種別
     * @param messageId   メッセージID
     * @return 生成されたダイアログ
     */
    public static MonitoringDialog createDialog(AbstractAsyncFrame parentFrame,
        String title, String genDate, int btnKind, int messageKind,
        String messageId) {

        // メッセージを取得
        String message = MessageHandlerUtil.getMessage(messageId, null);

        return createDialog(parentFrame, title, genDate, btnKind, messageKind,
            messageId, message);

    }
    //v2_2-02 追加開始  
    /**
     * <p>[概 要] ダイアログを生成して返します。</p>
     * <p>[詳 細] メッセージを取得する際に MessageHandlerUtil クラスを使用します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentDialog ダイアログを表示する画面
     * @param title       タイトル
     * @param genDate     発生時刻
     * @param btnKind     ボタン種別
     * @param messageKind メッセージ種別
     * @param messageId   メッセージID
     * @return 生成されたダイアログ
     */
    public static MonitoringDialog createDialog(AbstractAsyncDialog parentDialog,
        String title, String genDate, int btnKind, int messageKind,
        String messageId) {

        // メッセージを取得
        String message = MessageHandlerUtil.getMessage(messageId, null);
        AbstractAsyncFrame parentFrame = null;

        return createDialog(parentFrame, parentDialog,parentFrame, title, genDate, btnKind, messageKind,
            messageId, message);

    }
    //v2_2-02 追加終了  

    /**
     * <p>[概 要] ダイアログを生成して返します。</p>
     * <p>[詳 細] メッセージを取得する際に MessageHandlerUtil クラスを使用します。</p>
     * <p>[備 考] 引数 strArgs には、決して null を使用しないで下さい。</p>
     * @param parentFrame   ダイアログを表示する画面
     * @param title         タイトル
     * @param genDate       発生時刻
     * @param btnKind       ボタン種別
     * @param messageKind   メッセージ種別
     * @param messageId     メッセージID
     * @param messageValues メッセージに埋め込む文字列
     * @return 生成されたダイアログ
     */
    public static MonitoringDialog createDialog(AbstractAsyncFrame parentFrame,
        String title, String genDate, int btnKind, int messageKind,
        String messageId, String[] messageValues) {

        // メッセージを取得
        String message = MessageHandlerUtil
            .getMessage(messageId, messageValues);

        return createDialog(parentFrame, title, genDate, btnKind, messageKind,
            messageId, message);

    }

    /**
     * <p>[概 要] ダイアログを生成して返します。</p>
     * <p>[詳 細] メッセージを取得する際に MessageHandlerUtil クラスを使用します。</p>
     * <p>[備 考] 引数 strArgs には、決して null を使用しないで下さい。</p>
     * @param parentFrame ダイアログを表示する画面
     * @param newListener ダイアログのボタン押下結果リスナ
     * @param title         タイトル
     * @param genDate       発生時刻
     * @param btnKind       ボタン種別
     * @param messageKind   メッセージ種別
     * @param messageId     メッセージID
     * @param messageValues メッセージに埋め込む文字列
     * @return 生成されたダイアログ
     */
    public static MonitoringDialog createDialog(AbstractAsyncFrame parentFrame,
        IMonitoringDialogAnswerListener newListener, String title,
        String genDate, int btnKind, int messageKind, String messageId,
        String[] messageValues) {

        // メッセージを取得
        String message = MessageHandlerUtil
            .getMessage(messageId, messageValues);

        return createDialog(parentFrame, title, genDate, btnKind, messageKind,
            messageId, message);

    }

    /**
     * <p>[概 要] ダイアログを生成して返します。</p>
     * <p>[詳 細] OK ボタン又は YES/NO ボタン又はボタン無し専用のダイアログです。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentFrame ダイアログを表示する画面
     * @param title       タイトル
     * @param genDate     発生時刻
     * @param btnKind     ボタン種別
     * @param messageKind メッセージ種別
     * @param messageId   メッセージID
     * @param message     メッセージ
     * @return 生成されたダイアログ
     */
    public static MonitoringDialog createDialog(AbstractAsyncFrame parentFrame,
        String title, String genDate, int btnKind, int messageKind,
        String messageId, String message) {

        return createDialog(parentFrame, parentFrame, title, genDate, btnKind,
            messageKind, messageId, message);
    }
    //v2_2-02 追加開始    
    /**
     * <p>[概 要] ダイアログを生成して返します。</p>
     * <p>[詳 細] OK ボタン又は YES/NO ボタン又はボタン無し専用のダイアログです。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentDialog ダイアログを表示する画面
     * @param title       タイトル
     * @param genDate     発生時刻
     * @param btnKind     ボタン種別
     * @param messageKind メッセージ種別
     * @param messageId   メッセージID
     * @param message     メッセージ
     * @return 生成されたダイアログ
     */
    public static MonitoringDialog createDialog(AbstractAsyncDialog parentDialog,
        String title, String genDate, int btnKind, int messageKind,
        String messageId, String message) {

        AbstractAsyncFrame parentFrame = null;

        return createDialog(parentFrame, parentDialog, parentFrame, title, genDate, btnKind,
            messageKind, messageId, message);
    }
    //v2_2-02 追加終了    
    //v2_2-02 更新開始
    /**
     * <p>[概 要] ダイアログを生成して返します。</p>
     * <p>[詳 細] OK ボタン又は YES/NO ボタン又はボタン無し専用のダイアログです。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentFrame ダイアログを表示する画面
     * @param newListener ダイアログのボタン押下結果リスナ
     * @param title       タイトル
     * @param genDate     発生時刻
     * @param btnKind     ボタン種別
     * @param messageKind メッセージ種別
     * @param messageId   メッセージID
     * @param message     メッセージ
     * @return 生成されたダイアログ
     */
    public static MonitoringDialog createDialog(AbstractAsyncFrame parentFrame,
        IMonitoringDialogAnswerListener newListener, String title,
        String genDate, int btnKind, int messageKind, String messageId,
        String message) {

        AbstractAsyncDialog parentDialog = null;

        return createDialog(parentFrame, parentDialog, newListener, title, genDate, btnKind,
                messageKind, messageId, message);

    }
    
    /**
     * <p>[概 要] ダイアログを生成して返します。</p>
     * <p>[詳 細] OK ボタン又は YES/NO ボタン又はボタン無し専用のダイアログです。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentDialog ダイアログを表示する画面
     * @param parentFrame ダイアログを表示する画面
     * @param newListener ダイアログのボタン押下結果リスナ
     * @param title       タイトル
     * @param genDate     発生時刻
     * @param btnKind     ボタン種別
     * @param messageKind メッセージ種別
     * @param messageId   メッセージID
     * @param message     メッセージ
     * @return 生成されたダイアログ
     */
    //public static MonitoringDialog createDialog(AbstractAsyncFrame parentFrame, AbstractAsyncDialog parentDialog,
    private static MonitoringDialog createDialog(AbstractAsyncFrame parentFrame, AbstractAsyncDialog parentDialog,
        IMonitoringDialogAnswerListener newListener, String title,
        String genDate, int btnKind, int messageKind, String messageId,
        String message) {
        
        // ダイアログを生成
        MonitoringDialog base;
        
        if (parentFrame != null) {
            
            base = new MonitoringDialog(parentFrame);
        } else {
            
            base = new MonitoringDialog(parentDialog); 
        }
        
        // タイトルを設定
        base.setTitle(getDialogTitle(messageKind, title, genDate));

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
        base.messagePanelLayout.setConstraints(iconLbl,
            base.messageArrangeRestriction);

        // メッセージIDラベルを作成する
        BaseLabel msgIDLbl = new BaseLabel(messageId);

        // メッセージレイアウトの配置制約にメッセージIDラベルを設定
        base.messageArrangeRestriction.gridx = 1;
        base.messageArrangeRestriction.fill = GridBagConstraints.HORIZONTAL;
        base.messagePanelLayout.setConstraints(msgIDLbl,
            base.messageArrangeRestriction);

        // メッセージパネルを生成
        base.messagePanel = new BasePanel();
        base.messagePanel.setLayout(base.messagePanelLayout);

        // y軸
        int y = 1;

        // 取得したメッセージを設定(メッセージ・改行文字列・改行文字列の表示属性)
        StringTokenizer strTknMsg = new StringTokenizer(message,
            ClientUtil.LINE_SEPARATOR, false);

        while (strTknMsg.hasMoreTokens()) {
            // メッセージラベルを作成する
            BaseLabel msgLbl = new BaseLabel(strTknMsg.nextToken().trim());

            // メッセージレイアウトの配置制約にメッセージラベルを設定
            base.messageArrangeRestriction.gridx = 1;
            base.messageArrangeRestriction.gridy = y;
            base.messagePanelLayout.setConstraints(msgLbl,
                base.messageArrangeRestriction);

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
        if (btnKind == DialogConstants.BUTTON_KIND_OK) {

            // OKボタンを生成
            base.okButton = new BaseButton(DialogConstants.BUTTON_TEXT_OK);
            base.okButton.addActionListener(new DialogButtonAdapter(base));
            // CWK2-0143PT2 削除行
            //base.okButton.addKeyListener(new DialogButtonAdapter(base));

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

        } else if (btnKind == DialogConstants.BUTTON_KIND_YESNO) {

            // YESボタンを生成
            base.yesButton = new BaseButton(DialogConstants.BUTTON_TEXT_YES);
            base.yesButton.addActionListener(new DialogButtonAdapter(base));
            // CWK2-0143PT2 削除行
            //base.yesButton.addKeyListener(new DialogButtonAdapter(base));

            // NOボタンを生成
            base.noButton = new BaseButton(DialogConstants.BUTTON_TEXT_NO);
            base.noButton.addActionListener(new DialogButtonAdapter(base));
            // CWK2-0143PT2 削除行
            //base.noButton.addKeyListener(new DialogButtonAdapter(base));

            // YES/NOボタンの設定とパネルへの追加
            base.buttonPanel.add(base.yesButton);
            base.buttonPanel.add(base.noButton);
            base.buttonPanel.setSize(base.buttonPanel.getPreferredSize());

            // ウィンドウリスナーを追加
            base.addWindowListener(new DialogWindowAdapter());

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
            base.addWindowListener(new DialogWindowAdapter());

        }

        // パネルに配置制約を適用
        base.dialogArrangeRestriction.insets = new Insets(20, 15, 5, 15);
        base.dialogPanelLayout.setConstraints(base.messagePanel,
            base.dialogArrangeRestriction);
        base.dialogArrangeRestriction.insets = new Insets(0, 15, 15, 15);
        base.dialogPanelLayout.setConstraints(base.buttonPanel,
            base.dialogArrangeRestriction);

        // パネルをダイアログに登録
        base.getContentPane().setLayout(base.dialogPanelLayout);
        base.getContentPane().add(base.messagePanel);
        base.getContentPane().add(base.buttonPanel);

        // タイトルの幅を算出
        int maxWidth = (title.getBytes().length * TITLE_BYTE_WIDTH)
            + TITLE_STANDARD_WIDTH;

        // タイトルの幅が大きい場合
        if ((int) base.getPreferredSize().getWidth() <= maxWidth) {
            // ダイアログの幅をタイトルに合わせる
            base.setSize(maxWidth, (int) base.getPreferredSize().getHeight());
        } else {
            // ダイアログの幅をメッセージに合わせる
            base.setSize(base.getPreferredSize());
        }
        if (parentFrame != null) {
		    //親フレームの中心に表示位置を設定
            base.setLocationRelativeTo(parentFrame);
		    
        } else {
		    
		    //親フレームの中心に表示位置を設定
		    base.setLocationRelativeTo(parentDialog);
		}
        
        // 背景色を設定
        base.getContentPane().setBackground(BaseColorConstants.BACK_WIDGETS);

        base.validate();
        base.invalidate();

        return base;
    }
    //v2_2-02 更新終了   

    /**
     * <p>[概 要] ダイアログボタンのアクションが発生すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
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

        // リスナを判定
        if (listener != null) {
            // リスナに離された結果を通知
            listener.receiveDialogAnswer(answer);
        }
        // ダイアログを破棄
        dispose();
    }

    /**
     * <p>[概 要] キーイベントのアクションを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0143PT2 対応により削除。</p>
     * @param e キーイベント
     */
//    protected void dialogKeyReleased(KeyEvent e) {
//
//        // 離された結果
//        int answer;
//
//        // 離されたダイアログボタンを判定
//        if (e.getSource() == yesButton) {
//
//            // 離された結果にYESを設定
//            answer = DialogConstants.YES_OPTION;
//
//        } else if (e.getSource() == noButton) {
//
//            // 離された結果にNOを設定
//            answer = DialogConstants.NO_OPTION;
//
//        } else {
//
//            // 離された結果にOKを設定
//            answer = DialogConstants.OK_OPTION;
//
//        }
//
//        // リスナを判定
//        if (listener != null) {
//            // リスナに離された結果を通知
//            listener.receiveDialogAnswer(answer);
//        }
//
//        // ダイアログを破棄
//        dispose();
//    }

    /**
     * <p>[概 要] ウインドイベントのアクションを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e ウインドイベント
     */
    protected void closeActionPerformed(WindowEvent e) {

        // ボタン種別を判定
        if (okButton != null) {

            // リスナを判定
            if (listener != null) {
                // CWK2-0143PT2 修正開始
//                // リスナにNOを通知
//                listener.receiveDialogAnswer(DialogConstants.NO_OPTION);
                // リスナにOKを通知
                listener.receiveDialogAnswer(DialogConstants.OK_OPTION);
                // CWK2-0143PT2 修正終了
            }

            // ダイアログを破棄
            dispose();
        } else if (yesButton != null && noButton != null) {

            // リスナを判定
            if (listener != null) {
                // リスナにNOを通知
                listener.receiveDialogAnswer(DialogConstants.NO_OPTION);
            }

            // ダイアログを破棄
            dispose();

        } else {
            // ダイアログを終了させない
            setDefaultCloseOperation(WindowConstants.DO_NOTHING_ON_CLOSE);
        }
    }
}

/*
 * $Log: MonitoringDialog.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */