package jp.co.ntt_f.ops.client.support.support.supportcontact.telcancel;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.control.ICsMessageListener;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.support.base.AbstractSupportFrame;
import jp.co.ntt_f.ops.client.support.common.IMessageReceiver;
import jp.co.ntt_f.ops.client.support.common.IParameterReceiver;
import jp.co.ntt_f.ops.client.support.common.ReadComboValueManager;
import jp.co.ntt_f.ops.client.support.control.SupportCsMessageDispatcher;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.telcancel.TelCancelReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.telcancel.TelCancelResBO;
import jp.co.nttcom.parts.io.ComwareConfigAccessException;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 電話キャンセル画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田尻 秀信
 */
public class TelCancelCL extends AbstractSupportFrame
        implements ICsMessageListener, IParameterReceiver, IMessageReceiver {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TelCancelCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能IDに画面IDを設定します。
     */
    private static final String FUNCTION_ID = "F020608";

    /**
     * 機能名に画面名を設定します。
     */
    private static final String FUNCTION_NAME = "電話キャンセル";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(TelCancelCL.class);

    /**
     * 内線番号取得時のExceptionが発生した時のメッセージＩＤです。
     */
    private static final String EXTENSION_EXCEPTION_MESSAGE = "CY00004";

    /**
     * 内線番号のXMLファイル名です。
     */
    private static final String XMLNAME = "extensionNum.xml";

    /**
     * パネルです。
     */
    private BasePanel jContentPane = null;

    /**
     * ラベルです。
     */
    /**
     * メッセージです。
     */
    private BaseLabel messageLabel = null;

    /**
     * ボタンです。
     */
    /**
     * キャンセルボタンです。
     */
    private BaseButton cancelBtn = null;

    /**
     * 親画面です。
     */
    private AbstractFrame parentFrame = null;

    /**
     * 東西OPC識別CDです。
     */
    private int opcSbtCd = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TelCancelCL() {
        super(false);
        initialize();
    }

    /**
     * <p>[概 要] 画面間パラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame 親画面
     * @param newParameter 画面間パラメータ
     */
    public void receiveParameter(AbstractFrame newParentFrame,
            Object newParameter) {
        this.parentFrame = newParentFrame;
        // 親画面を使用不可にします。
        parentFrame.setEnabled(false);
        // 親フレームの中心に表示位置を設定
        this.setLocationRelativeTo(parentFrame);

        // パラメータが設定されている場合、値を取得します。
        if (newParameter != null) {
            AbstractSupportRequestMsgBO param = (AbstractSupportRequestMsgBO)newParameter;
            // 東西OPC識別CDを設定します。
            if (param.getOpcSbtCd() != NullValueConstants.INT_NULL) {
                opcSbtCd = param.getOpcSbtCd();
            }
        }
    }

    /**
     * <p>[概 要] 画面間パラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParameter 画面間パラメータ
     */
    public void receiveParameter(Object newParameter) {
        // 特に何もしません。
    }

    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {
        // 特に何もしません。
    }

    /**
     * <p>[概要]画面終了時に呼ばれます。</p>
     * <p>[詳細]特にありません。</p>
     * <p>[備考]特にありません。</p>
     */
    public void closeActionPerformed() {
        // 親画面を使用可にします。
        parentFrame.setEnabled(true);
        SupportCsMessageDispatcher.getInstance().removeCsMessageListener(this);
        dispose();
    }

    /**
     * <p>[概要]サーバからのメッセージ受信通知を受けます。</p>
     * <p>[詳細]特にありません。</p>
     * <p>[備考]特にありません。</p>
     * @param message メッセージ受信通知
     */
    public void csMessageArrived(ICsMessage message) {
        // 特に何もしません。
    }

    /**
     * <p>[概 要] サーバからのレスポンスメッセージを受信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message レスポンスメッセージ
     */
    public void receiveMessage(ICsMessage message) {
        // レスポンスメッセージを取得します。
        TelCancelResBO res = (TelCancelResBO)message;
        // 結果を親フレームへ通知
        ((IMessageReceiver) parentFrame).receiveMessage(res);
    }

    /**
     * <p>[概要]初期処理を実行します。</p>
     * <p>[詳細]特にありません。</p>
     * <p>[備考]特にありません。</p>
     */
    public void initialize() {
        // ダイアログサイズ
        this.setSize(450, 105);
        // 機能IDを設定します。
        super.setFunctionId(FUNCTION_ID);
        // タイトルを設定します。
        this.setTitle(FUNCTION_NAME);
        // CS間メッセージのリスナーを登録します。
        SupportCsMessageDispatcher.getInstance().addCsMessageListener(this);

        // 東西OPC識別CDを設定します。
        // デフォルトは共通端末情報から取得します。
        opcSbtCd = Integer.parseInt(ClientCommonInfo.getInstance().getConnOpcKbn());

        this.setContentPane(getJContentPane());
        // フォーカストラヴァーサルポリシーを生成します。
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        // フォーカスオーダーを設定します。
        order.addOrderComponent(cancelBtn);
        this.setFocusTraversalPolicy(order);
    }

    /**
     * <p>[概 要] メインパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  BasePanel メインパネル
     */
    private BasePanel getJContentPane() {
        if (jContentPane == null) {
            // メインパネル
            jContentPane = new BasePanel();
            jContentPane.setLayout(null);
            // ラベル
            jContentPane.add(getMessageLabel(), null);
            // ボタン
            jContentPane.add(getCancelBtn(), null);
        }
        return jContentPane;
    }

    /**
     * <p>[概 要] メッセージラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メッセージラベル
     */
    private BaseLabel getMessageLabel() {
        if (messageLabel == null) {
            messageLabel = new BaseLabel();
            messageLabel.setBounds(12, 12, 420, 25);
            messageLabel.setText("発呼処理中です。キャンセルする場合はキャンセルボタンを押してください。");
        }
        return messageLabel;
    }

    /**
     * <p>[概 要] キャンセルボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton キャンセルボタン
     */
    private BaseButton getCancelBtn() {
        if (cancelBtn == null) {
            cancelBtn = new BaseButton();
            cancelBtn.setText("キャンセル");
            cancelBtn.setSize(100, 25);
            cancelBtn.setLocation(170, 43);
            cancelBtn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    cancelBtnActionPerformed(e);
                }
            });
        }
        return cancelBtn;
    }

    /**
     * <p>[概 要] キャンセルボタン押下時の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    protected void cancelBtnActionPerformed(ActionEvent e) {
        // リクエストBOを取得します。
        TelCancelReqBO req = new TelCancelReqBO();
        // 東西ＯＰＣ区分を設定します。
        req.setOpcSbtCd(opcSbtCd);
        // 送信元機能名をセットします。
        req.setSenderFunctionName(FUNCTION_NAME);
        // 内線番号を設定します。
        req.setExtensionNum(getExtensionNum());
        // サーバ処理実行します。
        TelCallEventThread thrd = new TelCallEventThread(this, req);
        thrd.start();
        // キャンセルボタンを押下できなくします。
        cancelBtn.setEnabled(false);
    }

    /**
     * <p>[概 要] 内線番号を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 内線番号
     */
    private String getExtensionNum() {
        // 返却値格納用です。
        String extensionNum = null;
        // XMLファイルを管理するクラスからの戻り値です。
        String[][] strs = null;
        try {
            strs = ReadComboValueManager.getComboValues(this, XMLNAME);
        } catch (ComwareConfigAccessException e) {
//            MHH.error(e);
            writeErrorLog(e, EXTENSION_EXCEPTION_MESSAGE);
        }

        // 内線番号は現状1件しか返しません。
        extensionNum = strs[0][1];
        if (MHH.isDebug()) {
            MHH.debug("内線番号：" + extensionNum);
        }

        return extensionNum;
    }
    
    /**
     * <p>[概 要] Errorログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e エラーログの出力原因となった例外
     * @param messageId メッセージID
     */
    public void writeErrorLog(Exception e, String messageId) {
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(this.getTitle());
        logHelper.setMessageId(messageId);
        logHelper.setException(e);
        logHelper.writeLog();
    }
}


/*
 * $Log: TelCancelCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */