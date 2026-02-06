package jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCheckBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTitledBorder;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;


/**
 * <p>[概 要] 警報種別選択ダイアログです。</p>
 * <p>[詳 細] 警報種別の選択ダイアログです。
 *            親フレームの receiveDialogAnswer メソッドに、ボタン押下結果を返します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/01/05 v2_2-33 新規。</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/05 松島 寿 初版
 */
public class EventHistorySelectAlarmKindDialogCL extends BaseDialog {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EventHistorySelectAlarmKindDialogCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 画面名です。
     */
    private static final String DISP_NM = "警報種別選択";

    /**
     * 項目名「警報種別」です。
     */
    private static final String ALARM_KIND_NM = "警報種別";

    /**
     * 項目名「ＳＭＪ」です。
     */
    private static final String ALARM_KIND_SMJ = "ＳＭＪ";

    /**
     * 項目名「ＭＪ」です。
     */
    private static final String ALARM_KIND_MJ = "ＭＪ";

    /**
     * 項目名「ＭＮ」です。
     */
    private static final String ALARM_KIND_MN = "ＭＮ";

    /**
     * 項目名「ＳＴ」です。
     */
    private static final String ALARM_KIND_ST = "ＳＴ";

    /**
     * 項目名「ＵＳ」です。
     */
    private static final String ALARM_KIND_US = "ＵＳ";

    /**
     * 警報種別ＳＭＪです。
     */
    protected static final int SRCH_TYPE_SMJ = 1;

    /**
     * 警報種別ＭＪです。
     */
    protected static final int SRCH_TYPE_MJ = 2;

    /**
     * 警報種別ＭＮです。
     */
    protected static final int SRCH_TYPE_MN = 4;

    /**
     * 警報種別ＳＴです。
     */
    protected static final int SRCH_TYPE_ST = 8;

    /**
     * 警報種別ＵＳです。
     */
    protected static final int SRCH_TYPE_US = 16;

    /**
     * 親フレームです。
     */
    protected EventHistorySrchCL parentFrame = null;

    /**
     * チェックボックスパネルです。
     */
    protected BasePanel checkBoxPanel = null;

    /**
     * ボタンパネルです。
     */
    protected BasePanel buttonPanel = null;

    /**
     * ダイアログレイアウトマネージャです。
     */
    protected GridBagLayout dialogPanelLayout = null;

    /**
     * ダイアログコンポーネント配置制約です。
     */
    protected GridBagConstraints dialogArrangeRestriction = null;

    /**
     * メッセージレイアウトマネージャです。
     */
    protected GridBagLayout messagePanelLayout = null;

    /**
     * メッセージコンポーネント配置制約です。
     */
    protected GridBagConstraints messageArrangeRestriction = null;

    /**
     * ＯＫボタンです。
     */
    protected BaseButton okButton = null;

    /**
     * キャンセルボタンです。
     */
    protected BaseButton cancelButton = null;

    /**
     * ＳＭＪチェックボックスです。
     */
    protected BaseCheckBox checkBoxSMJ = null;

    /**
     * ＭＪチェックボックスです。
     */
    protected BaseCheckBox checkBoxMJ = null;

    /**
     * ＭＮチェックボックスです。
     */
    protected BaseCheckBox checkBoxMN = null;

    /**
     * ＳＴチェックボックスです。
     */
    protected BaseCheckBox checkBoxST = null;

    /**
     * ＵＳチェックボックスです。
     */
    protected BaseCheckBox checkBoxUS = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     * @param parentFrame 親フレーム
     */
    protected EventHistorySelectAlarmKindDialogCL(AbstractFrame parentFrame) {
        super(parentFrame);
    }

    /**
     * <p>[概 要] ダイアログを生成して返します。</p>
     * <p>[詳 細] 特にありません。
     * <p>[備 考] 特にありません。
     * @param parentFrame 親フレーム
     * @param srchType 警報種別検索タイプ
     * @return 生成されたダイアログ
     */
    public static EventHistorySelectAlarmKindDialogCL createDialog(EventHistorySrchCL parentFrame, int srchType) {
        // ダイアログを生成
        EventHistorySelectAlarmKindDialogCL base = new EventHistorySelectAlarmKindDialogCL(parentFrame);

        // タイトルを設定
        base.setTitle(DISP_NM);

        // サイズ変更を不可に設定
        base.setResizable(false);
        // 親フレームを設定
        base.parentFrame = parentFrame;

        // 親フレームを不活性に設定
        base.parentFrame.setEnabled(false);

        // ダイアログレイアウトの配置制約生成および設定
        base.dialogPanelLayout = new GridBagLayout();
        base.dialogArrangeRestriction = new GridBagConstraints();

        // チェックボックスパネルを生成
        base.checkBoxPanel = new BasePanel();
        base.checkBoxPanel.setBounds(10, 10, 220, 130);
        base.checkBoxPanel.setLayout(null);
        // ボタンパネルを生成
        base.buttonPanel = new BasePanel();
        base.buttonPanel.setLayout(null);

        // チェックボックスパネルのタイトルボーダーを生成、設定
        BaseTitledBorder tb = new BaseTitledBorder(ALARM_KIND_NM);
        base.checkBoxPanel.setBorder(tb);

        // ＳＭＪチェックボックスを生成
        base.checkBoxSMJ = new BaseCheckBox(ALARM_KIND_SMJ);
        base.checkBoxSMJ.setBounds(25, 20, 150, 20);
        base.checkBoxSMJ.addActionListener(new DialogCheckBoxAdapter(base));
        // ＭＪチェックボックスを生成
        base.checkBoxMJ = new BaseCheckBox(ALARM_KIND_MJ);
        base.checkBoxMJ.setBounds(25, 40, 150, 20);
        base.checkBoxMJ.addActionListener(new DialogCheckBoxAdapter(base));
        // ＭＮチェックボックスを生成
        base.checkBoxMN = new BaseCheckBox(ALARM_KIND_MN);
        base.checkBoxMN.setBounds(25, 60, 150, 20);
        base.checkBoxMN.addActionListener(new DialogCheckBoxAdapter(base));
        // ＳＴチェックボックスを生成
        base.checkBoxST = new BaseCheckBox(ALARM_KIND_ST);
        base.checkBoxST.setBounds(25, 80, 150, 20);
        base.checkBoxST.addActionListener(new DialogCheckBoxAdapter(base));
        // ＵＳチェックボックスを生成
        base.checkBoxUS = new BaseCheckBox(ALARM_KIND_US);
        base.checkBoxUS.setBounds(25, 100, 150, 20);
        base.checkBoxUS.addActionListener(new DialogCheckBoxAdapter(base));

        // ＯＫボタンを生成
        base.okButton = new BaseButton("ＯＫ");
        base.okButton.setBounds(15, 155, 100, 30);
        base.okButton.addActionListener(new DialogButtonAdapter(base));
        base.okButton.addKeyListener(new DialogButtonAdapter(base));
        // キャンセルボタンを生成
        base.cancelButton = new BaseButton("キャンセル");
        base.cancelButton.setBounds(120, 155, 100, 30);
        base.cancelButton.addActionListener(new DialogButtonAdapter(base));
        base.cancelButton.addKeyListener(new DialogButtonAdapter(base));

        // チェックボックスの設定とパネルへの追加
        base.checkBoxPanel.add(base.checkBoxSMJ);
        base.checkBoxPanel.add(base.checkBoxMJ);
        base.checkBoxPanel.add(base.checkBoxMN);
        base.checkBoxPanel.add(base.checkBoxST);
        base.checkBoxPanel.add(base.checkBoxUS);
        base.checkBoxPanel.setSize(base.checkBoxPanel.getPreferredSize());

        // ボタンの設定とパネルへの追加
        base.buttonPanel.add(base.okButton);
        base.buttonPanel.add(base.cancelButton);
        base.buttonPanel.setSize(base.buttonPanel.getPreferredSize());

        // ウィンドウリスナーを追加
        base.addWindowListener(new DialogWindowAdapter(base));

        // フォーカストラヴァーサルポリシーを生成
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        // 「ＳＭＪチェックボックス」をフォーカスオーダーの最初に設定
        order.addOrderComponent(base.checkBoxSMJ);
        // 「ＭＪチェックボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(base.checkBoxMJ);
        // 「ＭＮチェックボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(base.checkBoxMN);
        // 「ＳＴチェックボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(base.checkBoxST);
        // 「ＵＳチェックボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(base.checkBoxUS);
        // 「ＯＫボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(base.okButton);
        // 「キャンセルボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(base.cancelButton);
        // フォーカストラヴァーサルポリシーをダイアログに設定
        base.setFocusTraversalPolicy(order);

        // パネルをダイアログに登録
        base.getContentPane().add(base.checkBoxPanel);
        base.getContentPane().add(base.buttonPanel);

        //ダイアログの幅を設定する
        base.setSize(244, 230);

        // 親フレームの中心に表示位置を設定
        base.setLocationRelativeTo(parentFrame);

        base.validate();
        base.invalidate();

        // 警報種別にチェックを付ける
        base.checkBoxSMJ.setSelected((srchType & SRCH_TYPE_SMJ) == SRCH_TYPE_SMJ);
        base.checkBoxMJ.setSelected((srchType & SRCH_TYPE_MJ) == SRCH_TYPE_MJ);
        base.checkBoxMN.setSelected((srchType & SRCH_TYPE_MN) == SRCH_TYPE_MN);
        base.checkBoxST.setSelected((srchType & SRCH_TYPE_ST) == SRCH_TYPE_ST);
        base.checkBoxUS.setSelected((srchType & SRCH_TYPE_US) == SRCH_TYPE_US);

        return base;
    }

    /**
     * <p>[概 要] ダイアログボタンのアクションイベントを受け取るためのアダプターです。</p>
     * <p>[詳 細] ダイアログのボタンのアクションイベント及びキーイベントを通知します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
     * <p>[履 歴] 2007/01/05 v2_2-33 新規。</p>
     * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 2007/01/05 松島 寿 初版
     */
    private static final class DialogButtonAdapter extends KeyAdapter implements ActionListener {
        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: EventHistorySelectAlarmKindDialogCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";
        /**
         * ダイアログです。
         */
        private EventHistorySelectAlarmKindDialogCL dialog;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param dialog ダイアログ
         */
        private DialogButtonAdapter(EventHistorySelectAlarmKindDialogCL dialog) {
            this.dialog = dialog;
        }

        /**
         * <p>[概 要] ダイアログボタンのアクションが発生すると呼び出されます。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>{備 考] 親フレームに押下結果を返してダイアログを破棄します。</p>
         * @param e アクションイベント
         */
        public void actionPerformed(ActionEvent e) {

            // 押下結果
            int answer;

            // 検索条件設定結果
            int srchType = 0;

            // 押下されたダイアログボタンを判定
            if (e.getSource().equals(dialog.okButton)) {
                // 検索条件を設定
                if (dialog.checkBoxSMJ.isSelected()) {
                    srchType |= SRCH_TYPE_SMJ;
                }
                if (dialog.checkBoxMJ.isSelected()) {
                    srchType |= SRCH_TYPE_MJ;
                }
                if (dialog.checkBoxMN.isSelected()) {
                    srchType |= SRCH_TYPE_MN;
                }
                if (dialog.checkBoxST.isSelected()) {
                    srchType |= SRCH_TYPE_ST;
                }
                if (dialog.checkBoxUS.isSelected()) {
                    srchType |= SRCH_TYPE_US;
                }

                // 押下結果にＯＫを設定
                answer = DialogConstants.OK_OPTION;
            } else {
                // 押下結果にキャンセルを設定
                answer = DialogConstants.CANCEL_OPTION;
            }

            // 親フレームを判定
            if (dialog.parentFrame != null) {
                // 親フレームに押下結果を返す
                dialog.parentFrame.receiveAlarmKindDialogAnswer(answer, srchType);
                // 親フレームを使用可能に設定
                dialog.parentFrame.setEnabled(true);
            }

            // ダイアログを破棄
            dialog.dispose();

        }
    }

    /**
     * <p>[概 要] ダイアログチェックボックスのアクションイベントを受け取るためのアダプターです。</p>
     * <p>[詳 細] ダイアログのチェックボックスのアクションイベント及びキーイベントを通知します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDk 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
     * <p>[履 歴] 2007/01/05 v2_2-33 新規。</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
     * @author 2007/01/05 松島 寿 初版
     */
    private static final class DialogCheckBoxAdapter implements ActionListener {
        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: EventHistorySelectAlarmKindDialogCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * ダイアログです。
         */
        private EventHistorySelectAlarmKindDialogCL dialog;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param dialog ダイアログ
         */
        private DialogCheckBoxAdapter(EventHistorySelectAlarmKindDialogCL dialog) {
            this.dialog = dialog;
        }

        /**
         * <p>[概 要] ダイアログボタンのアクションが発生すると呼び出されます。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param e アクションイベント
         */
        public void actionPerformed(ActionEvent e) {
            // どれか一つでもチェックされていない場合 ＯＫボタンを不活性にする。
            if (!dialog.checkBoxSMJ.isSelected()
                    && !dialog.checkBoxMJ.isSelected()
                    && !dialog.checkBoxMN.isSelected()
                    && !dialog.checkBoxST.isSelected()
                    && !dialog.checkBoxUS.isSelected()) {
                dialog.okButton.setEnabled(false);
            } else {
                dialog.okButton.setEnabled(true);
            }
        }
    }

    /**
     * <p>[概 要] ダイアログのウインドウイベントを受け取るためのアダプターです。</p>
     * <p>[詳 細] ダイアログのクローズ及び可視処理に対応しています。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 唐 俊輝
     */
    private static final class DialogWindowAdapter extends WindowAdapter {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: EventHistorySelectAlarmKindDialogCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * ダイアログです。
         */
        private EventHistorySelectAlarmKindDialogCL dialog;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        private DialogWindowAdapter(EventHistorySelectAlarmKindDialogCL dialog) {
            this.dialog = dialog;
        }

        /**
         * <p>[概 要] ダイアログがクローズ処理中である時に呼び出されます。</p>
         * <p>[詳 細] ダイアログクローズ時に、クローズ処理を中断します。</p>
         * <p>[備 考] 特にありません。</p>
         * @param e ウインドウイベント
         */
        public void windowClosing(WindowEvent e) {
            // 親フレームを判定
            if (dialog.parentFrame != null) {
                // 親フレームに戻り値再検索を返す
                dialog.parentFrame.receiveAlarmKindDialogAnswer(DialogConstants.CANCEL_OPTION, 0);
                // 親フレームを使用可能に設定
                dialog.parentFrame.setEnabled(true);
            }

            // ダイアログを破棄
            dialog.dispose();
        }

    }
}

/*
 * $Log: EventHistorySelectAlarmKindDialogCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */