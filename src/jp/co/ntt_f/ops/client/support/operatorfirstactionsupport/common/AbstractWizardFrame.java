package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.common;


import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] オペレータ初動サポート業務で使用するウィザードの骨格実装です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/12/04 v3_2-35 新規</p>
 * <p>[履 歴] 2008/04/15 CW32-0475 SI修正</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/04 胡 佳平 初版
 * @author 2008/04/15 胡 佳平 CW32-0475 SI修正
 */
public abstract class AbstractWizardFrame extends AbstractFrame {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractWizardFrame.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";
    /**
     * dialogの種別です。
     */
    protected int dialogType = NullValueConstants.INT_NULL;
    /**
     * 画面閉じる確認の場合
     */
    public static final int DIALOG_GAMEN_CLOSE_CONFIRM = 0;
    /**
     * 処理結果に削除済みエラーの場合
     */
    public static final int DIALOG_PROCRESULT_EXISTERR = 1;
    /**
     * 処理結果に異常の場合
     */
    public static final int DIALOG_PROCRESULT_ERR = 2;
    /**
     * 画面戻るの場合
     */
    public static final int DIALOG_RETURN = 3;
    /**
     * 画面閉じないの場合
     */
    public static final int DIALOG_DO_NOTHING = 4;
    /**
     * 処理結果に削除済みエラー（条件）の場合
     */
    public static final int DIALOG_PROCRESULT_EXISTERR_JOKEN = 5;
    // CW32-0475 SI追加開始
    /**
     * 設定確認画面エラーの場合
     */
    public static final int DIALOG_CONFIRM_ERR = 6;
    // CW32-0475 SI追加終了
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 最大化不可で、最小化を指定します。</p>
     * <p>[備 考] 特にありません</p>
     */
    protected AbstractWizardFrame() {
        super(true, false, 0);
    }

    /**
     * <p>[概 要] 端末送信処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReqMessage CS間メッセージ
     */
    public final void sendMessage(AbstractCsMessage newReqMessage) {
        WizardComExecThread thread = new WizardComExecThread(this, newReqMessage);
        thread.start();
    }


    /**
     * <p>[概 要] サーバからの応答受信時の処理を行います。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 特にありません</p>
     * @param newResMessage サーバへの要求の結果
     */
    public final void receiveMessage(AbstractCsMessage newResMessage) {
        // 画面ロック解除
        this.unLockFrame();
        processAfterReceiveMessage(newResMessage);
    }
    /**
     * <p>[概 要] ダイアログを生成して返します。</p>
     * <p>[詳 細] メッセージを取得する際に MessageHandlerUtil クラスを使用します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param btnKind     ボタン種別
     * @param messageId   メッセージID
     * @return 生成されたダイアログ
     */
    public final BaseDialog createDialog(int btnKind,
                                           String messageId) {
        int messageKind = 0;
        if (messageId == null) {
            messageKind = DialogConstants.MESSAGE_KIND_WARNING;
        } else {
            if (messageId.equals("CZ00101")) {
                messageKind = DialogConstants.MESSAGE_KIND_ERROR;
            } else if (messageId.equals("CM07006")
                    || messageId.equals("CM06003")
                    || messageId.equals("CM06004")) {
                messageKind = DialogConstants.MESSAGE_KIND_QUESTION;
            } else {
                messageKind = DialogConstants.MESSAGE_KIND_WARNING;
            }
        }
        return BaseDialog.createDialog(this,
                                        getFunctionName(),
                                        null,
                                        btnKind,
                                        messageKind,
                                        messageId);
    }
    /**
     * <p>[概 要] ダイアログを生成して返します。</p>
     * <p>[詳 細] メッセージを取得する際に MessageHandlerUtil クラスを使用します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param btnKind     ボタン種別
     * @param resMessage   電文BO
     * @return 生成されたダイアログ
     */
    public final BaseDialog createDialog(int btnKind,
                                           AbstractCsMessage resMessage) {
        int messageKind = 0;
        String dialogMessageId = resMessage.getDialogMessageId();
        if (dialogMessageId == null) {
            messageKind = DialogConstants.MESSAGE_KIND_ERROR;
        } else {
            if (dialogMessageId.equals("CZ00101")
                    || dialogMessageId.equals("CZ00102")) {
                messageKind = DialogConstants.MESSAGE_KIND_ERROR;
                return BaseDialog.createDialog(this,
                        getFunctionName(),
                        null,
                        btnKind,
                        messageKind,
                        dialogMessageId,
                        resMessage.getDialogMessage());
            } else if (dialogMessageId.equals("CM07006")
                    || dialogMessageId.equals("CM06003")
                    || dialogMessageId.equals("CM06004")) {
                messageKind = DialogConstants.MESSAGE_KIND_QUESTION;
            } else {
                messageKind = DialogConstants.MESSAGE_KIND_WARNING;
            }
        }
        return BaseDialog.createDialog(this,
                                        getFunctionName(),
                                        null,
                                        btnKind,
                                        messageKind,
                                        dialogMessageId);
    }

    /**
     * <p>[概 要] 結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResMessage CS間メッセージ(レスポンス)
     */
    public abstract void processAfterReceiveMessage(AbstractCsMessage newResMessage);

    /**
     * ウィザードで現在表示中のSTEPを示す。
     */
    protected int stepIndex = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] 登録ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 登録ボタン
     */
    public abstract BaseButton getRegisterButton();

    /**
     * <p>[概 要] 次へボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 次へボタン
     */
    public abstract BaseButton getNextButton();

    /**
     * <p>[概 要] 戻るボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 戻るボタン
     */
    public abstract BaseButton getPreviewButton();

    /**
     * <p>[概 要] キャンセルボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return キャンセルボタン
     */
    public abstract BaseButton getCancelButton();

    /**
     * <p>[概 要]  画面名称を返しする/p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  画面名称
     */
    public abstract String getFunctionName();

    /**
     * <p>[概 要] rightパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param index stepindex
     * @return rightトパネル
     */
    protected abstract AbstractWizPanel getRightPanel(int index);
    /**
     * <p>[概 要] 「次へ」ボタンを選択可能状態する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public final void enableNextButton() {
        if (!getNextButton().isEnabled()) {
            getNextButton().setEnabled(true);
        }
    }
    /**
     * <p>[概 要] 「次へ」ボタンを選択不可能状態する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public final void disableNextButton() {
        if (getNextButton().isEnabled()) {
            getNextButton().setEnabled(false);
        }
    }
    /**
     * <p>[概 要] 「戻る」ボタンを選択可能状態する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public final void enablePreviewButton() {
        if (!getPreviewButton().isEnabled()) {
            getPreviewButton().setEnabled(true);
        }
    }
    /**
     * <p>[概 要] 「戻る」ボタンを選択不可能状態する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public final void disablePreviewButton() {
        if (getPreviewButton().isEnabled()) {
            getPreviewButton().setEnabled(false);
        }
    }
    /**
     * <p>[概 要] 「登録」ボタンを選択可能状態する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public final void enableRegisterButton() {
        if (!getRegisterButton().isEnabled()) {
            getRegisterButton().setEnabled(true);
        }
    }
    /**
     * <p>[概 要] 「登録」ボタンを選択不可能状態する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public final void disableRegisterButton() {
        if (getRegisterButton().isEnabled()) {
            getRegisterButton().setEnabled(false);
        }

    }
    /**
     * <p>[概 要] headlabel１行目を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return headlabel
     */
    public abstract BaseLabel getHead1Label();
    /**
     * <p>[概 要] headlabel２行目を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return headlabel
     */
    public abstract BaseLabel getHead2Label();
    /**
     * <p>[概 要] dialogTypeの種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDialogType dialogの種別
     */
    public void setDialogType(int newDialogType) {
        dialogType = newDialogType;
    }
}


/*
 * $Log: AbstractWizardFrame.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */