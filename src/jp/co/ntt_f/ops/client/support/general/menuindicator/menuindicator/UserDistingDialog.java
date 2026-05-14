package jp.co.ntt_f.ops.client.support.general.menuindicator.menuindicator;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.WindowEvent;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.gui.AbstractDialog;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
// IV-V1-2-1 修正行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] ユーザ選択ダイアログを作成します。</p>
 * <p>[詳 細] ダイアログのアクション及びキーイベントを通知します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
 * <p>[履 歴] 2006/07/25 CWK2-0252PT2 対応。</p>
 * <p>[履 歴] 2026/03/16 IV-V1-2-1 対応</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩
 * @author 2006/07/25 西村 正英 CWK2-0252PT2 対応
 * @author 2026/03/16 久保田 萌実 IV-V1-2-1 対応
 */
public class UserDistingDialog extends AbstractDialog {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UserDistingDialog.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(UserDistingDialog.class);

    /**
     * ユーザ該当なしラベルです。
     */
    private BaseLabel userNotExistLbl = null;

    /**
     *  閉じるボタンです。
     */
    private BaseButton dialogCloseButton = null;

    /**
     *  ユーザー情報一覧表示用テーブルです。
     */
    private BaseTable userListTable = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません</p>
     * @param newParentFrame ダイアログの親フレーム
     */
    UserDistingDialog(AbstractFrame newParentFrame) {
        super(newParentFrame);
        initialize();
    }

    /**
     * <p>[概 要] ユーザ選択ダイアログの初期処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {
        // 位置を設定
        this.setLocation(400, 250);
        // タイトルを設定
        super.setTitle("ユーザ一覧");

        // 表示位置設定
        setLocation(400, 250);
        // ×ボタン無効化
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        // レイアウトを指定
        getContentPane().setLayout(null);
        // 閉じるボタン配置
        getContentPane().add(getDialogCloseButton(), null);
    }

    /**
     * <p>[概 要] ユーザ一覧テーブルを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param table ユーザ一覧テーブル
     */
    public void setUserListTable(BaseTable table) {
        if (table != null) {
            if (MHH.isDebug()) {
                MHH.debug("ユーザ一覧表示");
            }
            userListTable = table;
            getContentPane().add(userListTable, null);
            // ダイアログのサイズを設定
            setSize(300, 320);
            getDialogCloseButton().setLocation(95, 250);

        } else {
            if (MHH.isDebug()) {
                MHH.debug("該当ユーザなし");
            }
            // ユーザ該当なしラベル配置
            getContentPane().add(getUserNotExistLbl(), null);
            // ダイアログのサイズを設定
            setSize(200, 112);
            getDialogCloseButton().setLocation(45, 45);
        }
    }

    /**
     * <p>[概 要] ユーザ該当なしラベルを返します。</p>
     * <p>[詳 細] 選択した頭文字のユーザが存在しないときにダイアログに表示します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ該当なしラベル
     */
    private BaseLabel getUserNotExistLbl() {
        if (userNotExistLbl == null) {
            userNotExistLbl = new BaseLabel();
            userNotExistLbl.setText("該当するユーザは存在しません");
            userNotExistLbl.setBounds(13, 15, 180, 20);
        }
        return userNotExistLbl;
    }

    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] ダイアログを閉じます。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 閉じるボタン
     */
    private BaseButton getDialogCloseButton() {
        if (dialogCloseButton == null) {
            dialogCloseButton = new BaseButton("閉じる");
            dialogCloseButton.setBounds(45, 195, 110, 25);
            dialogCloseButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // ユーザ選択ダイアログクローズ
                    closeProcess();
                }
            });
        }
        return dialogCloseButton;
    }

    /**
     * <p>[概 要] ダイアログのボタンを押下すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 親フレームに押下結果を返してダイアログを破棄します。</p>
     * @param e アクションイベント
     */
    protected void buttonActionPerformed(ActionEvent e) {
    }

    /**
     * <p>[概 要] ダイアログでキーを離したときに呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 親フレームにキーを離された結果を返してダイアログを破棄します。</p>
     * @param e キーイベント
     */
    protected void dialogKeyReleased(KeyEvent e) {
    }

    /**
     * <p>[概 要] ダイアログ終了時に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e ウインドウイベント
     */
    protected void closeActionPerformed(WindowEvent e) {
    }

    /**
     * <p>[概 要] ダイアログ終了処理です。</p>
     * <p>[詳 細] このダイアログを終了する際には必ずこのメソッドを用いてください。</p>
     * <p>[備 考] 特にありません。</p>
     */
    void closeProcess() {
        if (MHH.isDebug()) {
            MHH.debug("ユーザ識別ダイアログ終了");
        }
        // CWK2-0252PT2 修正開始
//        closeDialog();
//        ((MenuIndicatorCL)getParentFrame()).closeUserDistingDialog();
        ((MenuIndicatorCL)getParentFrame()).closeUserDistingDialog();
        closeDialog();
        // CWK2-0252PT2 修正終了
    }
}

/*
 * $Log: UserDistingDialog.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */