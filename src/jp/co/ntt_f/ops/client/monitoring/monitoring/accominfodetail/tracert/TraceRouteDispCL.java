package jp.co.ntt_f.ops.client.monitoring.monitoring.accominfodetail.tracert;

import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextArea;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.monitoring.base.AbstractMonitoringFrame;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 通信状況確認クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 安田 貴彦
 */
public final class TraceRouteDispCL extends AbstractMonitoringFrame {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TraceRouteDispCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能IDに通信状況確認の画面IDを設定します。
     */
    static final String FUNCTION_ID = "A050101";

    /**
     * 機能名に通信状況確認の画面名を設定します。
     */
    private static final String EXECUTOR_NAME = "通信状況確認";

    /**
     * システムエラーの場合に出力する異常ダイアログのメッセージＩＤです。
     */
    private static final String SYSTEM_ERROR_DIALOG = "CZ00102";

    /**
     * システムエラーの場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String SYSTEM_ERROR_LOG = "LZ00104";

    /**
     * メインパネルです。
     */
    private BasePanel panelMain = null;

    /**
     * メッセージ表示ダイアログです。
     */
    private BaseDialog dialog = null;

    /**
     * 閉じるボタンです。
     */
    private BaseButton buttonClose = null;

    /**
     * 通信状況確認メッセージテキストエリアです。
     */
    private BaseTextArea messageTxtArea = null;

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(TraceRouteDispCL.class);

    /**
     * 通信状況確認画面受取パラメータです。
     */
    private ITraceRouteDispCP traceRouteDispReqCP = null;

    /**
     * 通信状況確認要求電文項目です。
     */
    private String ipAddress = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TraceRouteDispCL () {
        // 最小化可能で画面を生成
        super(true);
        initialize();
    }

    /**
     * <p>[概 要] 初期処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {
        // 処理IDを設定する
        this.setFunctionId(FUNCTION_ID);
        // 位置とサイズを設定
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 875, 613));
        // 画面コンポーネントを生成
        this.setContentPane(getPanelMain());
        this.setTitle(EXECUTOR_NAME);

        // 編集不可にする
        messageTxtArea.setEditable(false);

        // フォーカスオーダーの設定
        this.setFocusOrder();
    }

    /**
     * <p>[概 要] エラーダイアログを出します。</p>
     * <p>[詳 細] Exceptionを受け取りエラーダイアログを出します。</p>
     * <p>[備 考] タイトルにエラーが起きた時間を出します。</p>
     * @param e Exception（エラー）
     * @param messageId ダイアログメッセージ ID
     * @param logMessageId ログメッセージ ID
     */
    private void setErrorMsgDlg(Exception e,
            String messageId,
            String logMessageId) {
        if (MHH.isDebug()) {
            MHH.error(e);
        }
        // ダイアログを生成
        dialog = BaseDialog.createDialog(this,
                EXECUTOR_NAME,
                null,
                DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_ERROR,
                messageId);
        // ダイアログを表示
        dialog.showDialog();
        // ログ出力
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(EXECUTOR_NAME);
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        logHelper.setMessageId(logMessageId);
        logHelper.setException(e);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 親画面から遷移パラメータ受け取ります。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTraceCP 遷移パラメータ情報
     */
    public void receiveParentParameter(ITraceRouteDispCP newTraceCP) {
        // 通信状況確認要求電文項目
        try {
            // 画面間パラメータ受け取り
            this.traceRouteDispReqCP = newTraceCP;
            if (traceRouteDispReqCP == null) {
                setErrorMsgDlg(new Exception("画面間パラメータ受け取りエラー"), SYSTEM_ERROR_DIALOG, SYSTEM_ERROR_LOG);
                return;
            }
            // IPアドレスを取得
            ipAddress = traceRouteDispReqCP.getA050101ipAddress();
            // 画面タイトルにIPアドレスを付加
            this.setTitle(EXECUTOR_NAME + " " + ipAddress);
            // 通信状況確認メッセージテキストエリアにIPアドレスを表示
            messageTxtArea.setText(ipAddress + "までの通信経路を検査しています。");
            if (MHH.isDebug()) {
                MHH.debug("initialize 初期処理 コンストラクタで受け取った変数の確認：" + traceRouteDispReqCP.toString());
            }
        } catch (Exception e) {
            setErrorMsgDlg(e, SYSTEM_ERROR_DIALOG, SYSTEM_ERROR_LOG);
        }
    }

    /**
     * <p>[概 要] 通信状況確認機能の初期情報表示を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void displayTraceRouteDisp() {
        // 通信状況確認機能の初期情報表示を非同期で行う為のスレッドを生成
        TraceRouteDispEventThread thread = new TraceRouteDispEventThread(this, ipAddress);
        // デバック出力の場合
        if (MHH.isDebug()) {
            MHH.debug("イベントスレッド開始");
        }
        // 通信状況確認機能の初期情報表示を非同期で行う為のスレッド開始
        thread.start();
    }

    /**
     * <p>[概 要] 結果電文取得情報の表示処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param buffer 画面表示情報
     */
    public void executeInfoDisp(StringBuffer buffer) {
        // デバック出力の場合
        if (MHH.isDebug()) {
            MHH.debug("イベントスレッド終了");
        }
        // 画面のテキストエリアに情報を設定し表示する
        messageTxtArea.setText(buffer.toString());
    }

    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {
    }

    /**
     * <p>[概 要] 画面を閉じるための処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {
        // フレームを破棄
        dispose();
    }

    /**
     * <p>[概 要] メインパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メインパネル
     */
    private BasePanel getPanelMain() {
        if (panelMain == null) {
            // パネルクラス メイン
            panelMain = new BasePanel();
            panelMain.setLayout(null);

            // パネルクラス コンポーネント追加
            panelMain.add(getMessageTxtArea(), null);
            panelMain.add(getButtonClose(), null);
        }
        return panelMain;
    }

    /**
     * <p>[概 要] 通信状況確認メッセージテキストエリアを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ダイアログメッセージテキストエリア
     */
    private BaseTextArea getMessageTxtArea() {
        if (messageTxtArea == null) {
            messageTxtArea = new BaseTextArea();
            messageTxtArea.setLocation(10, 10);
            messageTxtArea.setSize(850, 530);
            messageTxtArea.setLimitLen(102400);
        }
        return messageTxtArea;
    }

    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 閉じるボタン
     */
    private BaseButton getButtonClose() {
        if (buttonClose == null) {
            buttonClose = new BaseButton();
            buttonClose.setLocation(734, 546);
            buttonClose.setSize(110, 25);
            buttonClose.setText("閉じる");
            buttonClose.addActionListener(new CloseButtonActionAdapter(this));
        }
        return buttonClose;
    }

    /**
     * <p>[概 要] フォーカスオーダを設定します。</p>
     * <p>[詳 細] フォーカストラヴァーサルポリシーにてタブ移動を制御します。</p>
     * <p>[備 考] タブ移動順を決定します。</p>
     */
    private void setFocusOrder() {
        // フォーカストラヴァーサルポリシー生成
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        order.addOrderComponent(buttonClose);  // 閉じるボタン
        super.setFocusTraversalPolicy(order);
    }
}


/*
 * $Log: TraceRouteDispCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
