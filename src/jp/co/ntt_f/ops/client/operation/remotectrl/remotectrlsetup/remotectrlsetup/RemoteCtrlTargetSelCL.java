package jp.co.ntt_f.ops.client.operation.remotectrl.remotectrlsetup.remotectrlsetup;

import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.awt.event.WindowEvent;

import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.AbstractDialog;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.nttcom.parts.io.ComwareConfigAccessException;


/**
 * <p>[概 要] 遠隔制御対象選択ダイアログです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JClass 6.3</p>
 * <p>[履 歴] 2006/05/01 CWK2-0006 FC 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2006/05/01 梅崎 聡 CWK2-0006 FC 故障対応
 */
final class RemoteCtrlTargetSelCL extends AbstractDialog {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemoteCtrlTargetSelCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * キャンセルボタンのテキストです。
     */
    private static final String BUTTON_TEXT_CANCEL = "ｷｬﾝｾﾙ";

    // CWK2-0006 FC 修正開始
//  /**
//   * 温度設定変更ボタンのテキストです。
//   */
//  private static final String BUTTON_TEXT_GENERAL = "温度設定変更";
    /**
     * 温度設定値変更ボタンのテキストです。
     */
    private static final String BUTTON_TEXT_GENERAL = "温度設定値変更";
    // CWK2-0006 FC 修正終了

    /**
     * 実行機能名です。
     */
    private static final String BUTTON_TEXT_MACS = "運転状態制御";

    /**
     * ダイアログ名です。
     */
    private static final String DIALOG_TITLE = "ＭＡＣＳⅢ制御選択";

    /**
     * 画面の表示領域の高さです。
     */
    public static final int VIEW_HEIGHT = 124;

    /**
     * 画面の表示領域の幅です。
     */
    public static final int VIEW_WIDTH = 450;

    /**
     * ボタンパネルです。
     */
    private BasePanel buttonPanel = null;

    /**
     * キャンセルボタンです。
     */
    private BaseButton cancelButton = null;

    /**
     * 遠隔制御設定画面です。
     */
    private RemoteCtrlSetupCL frameCL = null;

    /**
     * アイコンラベルです。
     */
    private BaseLabel iconLbl = null;

    /**
     * メッセージヘッダパネルです。
     */
    private BasePanel messageHeadPanel = null;

    /**
     * メッセージパネルです。
     */
    private BasePanel messagePanel = null;

    /**
     * メッセージ ID ラベルです。
     */
    private BaseLabel msgIdLbl = null;

    /**
     * メッセージラベルです。
     */
    private BaseLabel msgLbl = null;

    /**
     * 引継ぎパラメータです。
     */
    private RemoteCtrlSetupDelivParamCP nextFrameCP = null;

    /**
     * 温度設定変更 ボタンです。
     */
    private BaseButton noButton = null;

    /**
     * 運転状態制御 ボタンです。
     */
    private BaseButton yesButton = null;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param frame       起動元フレーム
     * @param strMsgID    メッセージID
     * @param strArgs     メッセージに埋め込む文字列
     * @param nextFrameCP 引継ぎパラメータ
     */
    public RemoteCtrlTargetSelCL(AbstractFrame frame, String strMsgID,
                    String[] strArgs, RemoteCtrlSetupDelivParamCP nextFrameCP) {

        super(frame);
        frameCL = (RemoteCtrlSetupCL) frame;
        this.nextFrameCP = nextFrameCP;
        initialize(strMsgID, strArgs);
        // 画面のサイズを設定

        // 画面の Insets を取得
        Insets insets = frame.getInsets();

        int width = VIEW_WIDTH + insets.left + insets.right;

        int height = VIEW_HEIGHT + insets.top + insets.bottom;

        this.setSize(width, height);

        // 親フレームの中心に表示位置を設定
        this.setLocationRelativeTo(frame);
    }


    /**
     * <p>[概 要] ダイアログのボタンを押下すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 起動元フレームに押下結果を返してダイアログを破棄します。</p>
     * @param e アクションイベント
     */
    protected void buttonActionPerformed(ActionEvent e) {

        // 押下結果
        if (frameCL != null) {

            try {
                // 押下されたダイアログボタンを判定
                if (e.getSource() == yesButton) {
                    // 押下されたボタンが「運転状態制御」の場合

                    // エラー時ダイアログ表示用に遷移先フラグセット
                    frameCL.setNextFlameFlg("0");
                    // 入力履歴ファイル書き込み
                    frameCL.outFile(nextFrameCP);
                    // 実行ボタンの非活性化
                    frameCL.setButtonExecutionEnable(false);
                    // 遷移先画面フラグのクリア
                    frameCL.setNextFlameFlg(null);
                    // 一般設備遠隔制御画面を表示
                    frameCL.showGeneralEquipRemoteCtrlScrCL(nextFrameCP);
                    // 親画面を活性化する
                    frameCL.setEnabled(true);

                } else if (e.getSource() == noButton) {
                    // 押下されたボタンが「温度設定変更」の場合

                    // エラー時ダイアログ表示用に遷移先フラグセット
                    frameCL.setNextFlameFlg("4");
                    // 入力履歴ファイル書き込み
                    frameCL.outFile(nextFrameCP);
                    // 実行ボタンの非活性化
                    frameCL.setButtonExecutionEnable(false);
                    // 遷移先画面フラグのクリア
                    frameCL.setNextFlameFlg(null);
                    // ＭＡＣＳ空調遠隔制御画面を表示
                    frameCL.showMACSAirconRemoteCtrlScrCL(nextFrameCP);
                    // 親画面を活性化する
                    frameCL.setEnabled(true);
                } else {
                    // 押下されたボタンが「キャンセル」の場合
                    frameCL.setEnabled(true);
                }
            } catch (ComwareConfigAccessException ae) {
                // エラーログを出力
                ErrorLogHelper logHelper = new ErrorLogHelper();
                logHelper.setExecutorName(frameCL.getFunctionName());
                logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
                logHelper.setMessageId("CZ00112");
                logHelper.setException(ae);
                logHelper.writeLog();

                frameCL.setNextFrameCP(nextFrameCP);
            }
        }

        // ダイアログを破棄
        super.dispose();
    }


    /**
     * <p>[概 要] ダイアログ終了時に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e ウインドウイベント
     */
    protected void closeActionPerformed(WindowEvent e) {

        // 起動元フレームを判定
        if (frameCL != null) {
            // 押下結果にキャンセルを設定
            frameCL.setEnabled(true);
        }
        // ダイアログを破棄
        dispose();
    }


    /**
     * <p>[概 要] ダイアログでキーを離したときに呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 起動元フレームにキーを離された結果を返してダイアログを破棄します。</p>
     * @param e キーイベント
     */
    protected void dialogKeyReleased(KeyEvent e) {

        // 離されたキーコードを判定
        if ((e.getKeyCode() == KeyEvent.VK_ENTER)
                        || (e.getKeyCode() == KeyEvent.VK_ESCAPE)) {

            // 押下結果
            if (frameCL != null) {

                try {
                    // 押下されたダイアログボタンを判定
                    if (e.getSource() == yesButton) {
                        // 押下されたボタンが「運転状態制御」の場合

                        // エラー時ダイアログ表示用に遷移先フラグセット
                        frameCL.setNextFlameFlg("0");
                        // 入力履歴ファイル書き込み
                        frameCL.outFile(nextFrameCP);
                        // 実行ボタンの非活性化
                        frameCL.setButtonExecutionEnable(false);
                        // 遷移先画面フラグのクリア
                        frameCL.setNextFlameFlg(null);
                        // 一般設備遠隔制御画面を表示
                        frameCL.showGeneralEquipRemoteCtrlScrCL(nextFrameCP);
                        // 親画面を活性化する
                        frameCL.setEnabled(true);

                    } else if (e.getSource() == noButton) {
                        // 押下されたボタンが「温度設定変更」の場合

                        // エラー時ダイアログ表示用に遷移先フラグセット
                        frameCL.setNextFlameFlg("4");
                        // 入力履歴ファイル書き込み
                        frameCL.outFile(nextFrameCP);
                        // 実行ボタンの非活性化
                        frameCL.setButtonExecutionEnable(false);
                        // 遷移先画面フラグのクリア
                        frameCL.setNextFlameFlg(null);
                        // ＭＡＣＳ空調遠隔制御画面を表示
                        frameCL.showMACSAirconRemoteCtrlScrCL(nextFrameCP);
                        // 親画面を活性化する
                        frameCL.setEnabled(true);
                    } else {
                        // 押下されたボタンが「キャンセル」の場合
                        frameCL.setEnabled(true);
                    }
                } catch (ComwareConfigAccessException ae) {
                    // エラーログを出力
                    ErrorLogHelper logHelper = new ErrorLogHelper();
                    logHelper.setExecutorName(frameCL.getFunctionName());
                    logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
                    logHelper.setMessageId("CZ00112");
                    logHelper.setException(ae);
                    logHelper.writeLog();

                    frameCL.setNextFrameCP(nextFrameCP);
                }
            }

            // ダイアログを破棄
            dispose();
        }
    }


    /**
     * <p>[概 要] ボタンパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ボタンパネル
     */
    private BasePanel getButtonPanel() {

        if (buttonPanel == null) {
            buttonPanel = new BasePanel();
            buttonPanel.add(getYesButton());
            buttonPanel.add(getNoButton());
            buttonPanel.add(getCancelButton());
            buttonPanel.setLocation(76, 62);
            buttonPanel.setSize(buttonPanel.getPreferredSize());
        }
        return buttonPanel;
    }


    /**
     * <p>[概 要] キャンセル ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return キャンセル ボタン
     */
    private BaseButton getCancelButton() {

        if (cancelButton == null) {
            cancelButton = new BaseButton(BUTTON_TEXT_CANCEL);
            cancelButton.addActionListener(new DialogButtonAdapter(this));
            cancelButton.addKeyListener(new DialogButtonAdapter(this));
        }
        return cancelButton;
    }


    /**
     * <p>[概 要] アイコンラベルを返します。</p>
     * <p>[詳 細] getImageIcon メソッドを使用して、アイコンを設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アイコンラベル
     */
    private BaseLabel getIconLbl() {

        if (iconLbl == null) {
            iconLbl = new BaseLabel();
            iconLbl.setIcon(getImageIcon(DialogConstants.ICON_INFORMATION));
        }
        return iconLbl;
    }


    /**
     * <p>[概 要] メッセージヘッダパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param strMsgID メッセージID
     * @return メッセージヘッダパネル
     */
    private BasePanel getMessageHeadPanel(String strMsgID) {

        if (messageHeadPanel == null) {
            messageHeadPanel = new BasePanel();
            messageHeadPanel.add(getIconLbl());
            messageHeadPanel.add(getMsgIdLbl(strMsgID));
            messageHeadPanel.setLocation(37, 0);
            messageHeadPanel.setSize(144, 39);
        }
        return messageHeadPanel;
    }


    /**
     * <p>[概 要] メッセージパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param strMsgID メッセージID
     * @param strArgs  メッセージに埋め込む文字列
     * @return メッセージパネル
     */
    private BasePanel getMessagePanel(String strMsgID, String[] strArgs) {

        if (messagePanel == null) {
            messagePanel = new BasePanel();
            messagePanel.add(getMsgLbl(strMsgID, strArgs));
            messagePanel.setLocation(76, 38);
            messagePanel.setSize(messagePanel.getPreferredSize());
        }
        return messagePanel;
    }


    /**
     * <p>[概 要] メッセージ ID ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param strMsgID メッセージID
     * @return メッセージ ID ラベル
     */
    private BaseLabel getMsgIdLbl(String strMsgID) {

        if (msgIdLbl == null) {
            msgIdLbl = new BaseLabel(strMsgID);
        }
        return msgIdLbl;
    }


    /**
     * <p>[概 要] メッセージラベルを返します。</p>
     * <p>[詳 細] メッセージ設定時には、必ず MessageHandlerUtil クラスの
     *            getMessage メソッドを使用して下さい。</p>
     * <p>[備 考] 特にありません。</p>
     * @param strMsgID メッセージID
     * @param strArgs  メッセージに埋め込む文字列
     * @return メッセージラベル
     */
    private BaseLabel getMsgLbl(String strMsgID, String[] strArgs) {

        if (msgLbl == null) {
            // メッセージ設定
            String strMsg = MessageHandlerUtil.getMessage(strMsgID, strArgs);

            msgLbl = new BaseLabel(strMsg);
        }
        return msgLbl;
    }


    /**
     * <p>[概 要] 温度設定変更 ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 温度設定変更 ボタン
     */
    private BaseButton getNoButton() {

        if (noButton == null) {
            noButton = new BaseButton(BUTTON_TEXT_GENERAL);
            noButton.addActionListener(new DialogButtonAdapter(this));
            noButton.addKeyListener(new DialogButtonAdapter(this));
        }
        return noButton;
    }


    /**
     * <p>[概 要] 運転状態制御 ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態制御 ボタン
     */
    private BaseButton getYesButton() {

        if (yesButton == null) {
            yesButton = new BaseButton(BUTTON_TEXT_MACS);
            yesButton.addActionListener(new DialogButtonAdapter(this));
            yesButton.addKeyListener(new DialogButtonAdapter(this));
        }
        return yesButton;
    }


    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] ダイアログを生成します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param strMsgID    メッセージID
     * @param strArgs     メッセージに埋め込む文字列
     */
    private void initialize(String strMsgID, String[] strArgs) {

        // タイトルを設定(必ず getDialogTitle メソッドを使用して下さい。)
        this.setTitle(DIALOG_TITLE);
        // ウィンドウリスナーを登録(必ず DialogWindowAdapter クラスを使用して下さい。)
        this.addWindowListener(new DialogWindowAdapter());
        // 起動元フレームの中心に表示位置を設定
        this.setLocationRelativeTo(frameCL);

        // パネルをダイアログに登録
        this.getContentPane().setLayout(null);
        this.getContentPane().add(getMessageHeadPanel(strMsgID));
        this.getContentPane().add(getMessagePanel(strMsgID, strArgs));
        this.getContentPane().add(getButtonPanel());

        // フォーカストラヴァーサルポリシーを生成
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        // 「キャンセル ボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(cancelButton);
        // 「運転状態制御 ボタン」をフォーカスオーダーの最初に設定
        order.addOrderComponent(yesButton);
        // 「温度設定変更 ボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(noButton);

        // フォーカストラヴァーサルポリシーをダイアログに設定
        this.setFocusTraversalPolicy(order);
    }
}

/*
 * $Log: RemoteCtrlTargetSelCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */