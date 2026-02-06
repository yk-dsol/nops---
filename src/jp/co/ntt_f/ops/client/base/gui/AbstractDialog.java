package jp.co.ntt_f.ops.client.base.gui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
// CWK2-0143PT2 削除行
//import java.awt.event.KeyEvent;
// CWK2-0143PT2 削除行
//import java.awt.event.KeyListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;
import javax.swing.ImageIcon;
import javax.swing.JDialog;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.ClientCommonPathConstants;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] ダイアログの骨格実装です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/29 CWK2-0143PT2 対応。</p>
 * <p>[履 歴] 2006/12/20 v2_2-02 変更。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西村 正英
 * @author 2006/06/29 西村 正英 CWK2-0143PT2 対応
 * @author 2006/12/20 方 頴慧 v2_2-02 変更
 */
public abstract class AbstractDialog extends JDialog {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractDialog.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(AbstractDialog.class);

    /**
     * ダイアログの親フレームです。
     */
    private AbstractFrame parentFrame;
    //v2_2-02 追加開始   
    /**
     * ダイアログの親ダイアログです。
     */
    private AbstractDialog parentDialog;   
    //v2_2-02 追加終了   

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません</p>
     * @param newParentFrame ダイアログの親フレーム
     */
    protected AbstractDialog(AbstractFrame newParentFrame) {

        super(newParentFrame);
        this.parentFrame = newParentFrame;
        this.setResizable(false);
        this.getContentPane().setBackground(BaseColorConstants.BACK_WIDGETS);
    }
    //v2_2-02 追加開始
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません</p>
     * @param newParentDialog ダイアログの親ダイアログ
     */
    protected AbstractDialog(AbstractDialog newParentDialog) {

        super(newParentDialog);
        this.parentDialog = newParentDialog;
        this.setResizable(false);
        this.getContentPane().setBackground(BaseColorConstants.BACK_WIDGETS);
    }
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません</p>
     * 
     */
    protected AbstractDialog() {
        super();      
    }

    //v2_2-02 追加終了    

    /**
     * <p>[概 要] ダイアログのタイトルを生成して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageKind  メッセージ種別
     * @param functionName 機能名
     * @param genDate      発生時刻
     * @return 生成されたダイアログのタイトル
     */
    protected static String getDialogTitle(int messageKind, String functionName, String genDate) {

        // ダイアログのタイトル
        String strTitle;

        // メッセージ種別を判定
        if (messageKind == DialogConstants.MESSAGE_KIND_ERROR
            || messageKind == DialogConstants.MESSAGE_KIND_INFORMATION
            || messageKind == DialogConstants.MESSAGE_KIND_WARNING) {

            // 発生時刻を判定
            if (genDate == null) {

                // ヘッダ文字列 + 機能名 + 発生時刻を設定
                strTitle = DialogConstants.TITLE_HEAD + " " + functionName + " " + ClientUtil.getSystemDate();
            } else {

                // ヘッダ文字列 + 機能名 + 発生時刻を設定
                strTitle = DialogConstants.TITLE_HEAD + " " + functionName + " " + genDate;
            }
        } else {

            // タイトルを設定
            strTitle = functionName;
        }

        return strTitle;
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
     * <p>[概 要] ダイアログの親フレームを返します。</p>
     * <p>[詳 細] 必要な場合のみ使用します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ダイアログの親フレーム
     */
    protected AbstractFrame getParentFrame() {

        return parentFrame;
    }
    //v2_2-02 追加開始
    /**
     * <p>[概 要] ダイアログの親フレームを返します。</p>
     * <p>[詳 細] 必要な場合のみ使用します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ダイアログの親フレーム
     */
    protected AbstractDialog getParentDialog() {

        return parentDialog;
    }
    //v2_2-02 追加終了   

    /**
     * <p>[概 要] ダイアログを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 親フレームを使用不可能に設定します。</p>
     */
    public void showDialog() {

        // 親フレームを判定
        if (parentFrame != null) {

            // 親フレームを使用不可能に設定
            parentFrame.setEnabled(false);
        }
        //v2_2-02 追加開始
        if (parentDialog != null){
            
            //親ダイアログを使用可能に設定
            parentDialog.setEnabled(false);
        }
        //v2_2-02 追加終了

        // ダイアログを表示
        setVisible(true);
    }

    /**
     * <p>[概 要] ダイアログを終了します。</p>
     * <p>[詳 細] ダイアログを破棄します。</p>
     * <p>[備 考] 親フレームを使用可能に設定して最前面に移動します。</p>
     */
    public void closeDialog() {

        // 親フレームを判定
        if (parentFrame != null) {

            // 親フレームを使用可能に設定
            parentFrame.setEnabled(true);
            // 親フレームを最前面に移動
            parentFrame.toFront();
        }
        //v2_2-02 追加開始
        if (parentDialog != null){
            
            //親ダイアログを使用可能に設定
            parentDialog.setEnabled(true);
            //親ダイアログを最前面に移動
            parentDialog.toFront();   
        }
        //v2_2-02 追加終了

        // ダイアログを破棄
        dispose();
    }

    /**
     * <p>[概 要] ダイアログのボタンを押下すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 親フレームに押下結果を返してダイアログを破棄します。</p>
     * @param e アクションイベント
     */
    protected abstract void buttonActionPerformed(ActionEvent e);

    /**
     * <p>[概 要] ダイアログでキーを離したときに呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 親フレームにキーを離された結果を返してダイアログを破棄します。</p>
     * <p>[履 歴] CWK2-0143PT2 対応により削除。</p>
     * @param e キーイベント
     */
//    protected abstract void dialogKeyReleased(KeyEvent e);

    /**
     * <p>[概 要] ダイアログ終了時に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e ウインドウイベント
     */
    protected abstract void closeActionPerformed(WindowEvent e);

    /**
     * <p>[概 要] ダイアログのアクション及びキーイベントを受け取るためのアダプターです。</p>
     * <p>[詳 細] ダイアログのアクション及びキーイベントを通知します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 西村 正英
     */
    protected static class DialogButtonAdapter extends KeyAdapter implements ActionListener {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: AbstractDialog.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * ダイアログです。
         */
        private AbstractDialog dialog;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newDialog ダイアログ
         */
        public DialogButtonAdapter(AbstractDialog newDialog) {

            this.dialog = newDialog;
        }

        /**
         * <p>[概 要] ダイアログボタンのアクションが発生すると呼び出されます。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param e アクションイベント
         */
        public void actionPerformed(ActionEvent e) {

            // ダイアログのボタン押下処理を実行
            dialog.buttonActionPerformed(e);
        }

        /**
         * <p>[概 要] キーを離したときに呼び出されます。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * <p>[履 歴] CWK2-0143PT2 対応により削除。</p>
         * @param e キーイベント
         */
//        public void keyReleased(KeyEvent e) {
//
//            // 離されたキーコードを判定
//            if (e.getKeyCode() == KeyEvent.KEY_PRESSED
//                && (e.getKeyCode() == KeyEvent.VK_ENTER) || (e.getKeyCode() == KeyEvent.VK_SPACE)) {
//
//                // ダイアログのキーを離したときの処理を実行
//                dialog.dialogKeyReleased(e);
//            }
//        }
    }

    /**
     * <p>[概 要] ダイアログのウインドウイベントを受け取るためのアダプターです。</p>
     * <p>[詳 細] ダイアログのクローズ及び可視処理に対応しています。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 西村 正英
     */
    protected static class DialogWindowAdapter extends WindowAdapter {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: AbstractDialog.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        public DialogWindowAdapter() {
        }

        /**
         * <p>[概 要] ダイアログがクローズ処理中である時に呼び出されます。</p>
         * <p>[詳 細] ダイアログクローズ時に、クローズ処理を中断します。</p>
         * <p>[備 考] 特にありません。</p>
         * @param e ウインドウイベント
         */
        public void windowClosing(WindowEvent e) {

            // ダイアログ終了時の処理を実行
            ((AbstractDialog)e.getComponent()).closeActionPerformed(e);
        }
    }
}

/*
 * $Log: AbstractDialog.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */