package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.taiounoticeinfowiz;

import java.awt.Component;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import javax.swing.ButtonGroup;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseRadioButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
import jp.co.ntt_f.ops.client.base.util.SingleKanaNoinputPlainDocument;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.common.AbstractWizPanel;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.taiounoticeinfowiz.base.AbstractTaiouNoticeInfoWizCL;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.TaioBunruiNoticeInfoCondFlgConstants;

/**
 * <p>[概 要] 対応分類条件名設定のパネルです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/03 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/03 尹 星晋 初版
 */
public class TaiouNoticeInfoWizTaiouJokenNmSetupPanel extends AbstractWizPanel {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TaiouNoticeInfoWizTaiouJokenNmSetupPanel.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";
    /**
     * 機能IDに画面IDを設定します。
     */
    static final String FUNCTION_ID = "M020101";
    /**
     * 画面名称です。
     */
    static final String FUNCTION_NAME = "対応分類条件名設定";
    /**
     * 対応分類条件名設定画面の対応分類条件名ラベルです。
     */
    private BaseLabel jokenNmLabel = null;
    /**
     * 対応分類条件名設定画面の対応分類条件名テキストフィルドです。
     */
    private BaseTextField jokenNmTextField = null;
    /**
     * 全設備または特定の資産管理会社の設備の警報に対して一括で対応分類を設定するの対応分類条件区分ラジオボタンです。
     */
    private BaseRadioButton jokenKbnRadioButton1 = null;
    /**
     * 特定のビルや設備・号器の警報に対して対応分類を設定するの対応分類条件区分ラジオボタンです。
     */
    private BaseRadioButton jokenKbnRadioButton2 = null;
    /**
     * 対応分類条件名設定画面の必須ラベルです。
     */
    private BaseLabel taiouBunruiJyoukenMeiHissu = null;
    /**
     * 全設備または特定の資産管理会社の設備の警報に対して一括で対応分類を設定するの対応分類条件区分ラジオボタンのテキストです。
     */
    private String jokenKbnStr1 = "全設備または特定の資産管理会社の設備の警報に対して一括で対応分類を設定する";
    /**
     * 特定のビルや設備・号器の警報に対して対応分類を設定するの対応分類条件区分ラジオボタンのテキストです。
     */
    private String jokenKbnStr2 = "特定のビルや設備・号器の警報に対して対応分類を設定する";
    /**
     * 入力エリアのDocumentListenerです。
     */
    protected NoticeInfoDocumentListener docListener = new NoticeInfoDocumentListener();
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 最大化不可で、最小化を指定します。</p>
     * <p>[備 考] 対応業務専用のコンストラクタです。</p>
     * @param newWizCL 対応分類・アラーム作成ウィザード画面
     */
    public TaiouNoticeInfoWizTaiouJokenNmSetupPanel(AbstractTaiouNoticeInfoWizCL newWizCL) {
        super(newWizCL);
        initPanel();
    }
    /**
     * <p>[概 要] 画面実装を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void initPanel() {
        this.setBounds(200, 40, 817, 370);
        this.setLayout(null);

        //対応分類条件名
        jokenNmLabel = new BaseLabel();
        jokenNmLabel.setBounds(10, 10, 105, 20);
        jokenNmLabel.setText("対応分類条件名：");
        this.add(jokenNmLabel, null);
        // 対応分類条件名のテキストフィルド
        this.add(getJokenNmTextField(), null);

        //(必須)
        taiouBunruiJyoukenMeiHissu = new BaseLabel();
        taiouBunruiJyoukenMeiHissu.setBounds(10, 30, 50, 20);
        taiouBunruiJyoukenMeiHissu.setText("(必須)");
        this.add(taiouBunruiJyoukenMeiHissu, null);

        //ラジオボタン
        this.add(getJokenKbnRadioButton1(), null);
        this.add(getJokenKbnRadioButton2(), null);
        //ラジオボタンのグループ
        ButtonGroup group = new ButtonGroup();
        group.add(jokenKbnRadioButton1);
        group.add(jokenKbnRadioButton2);
    }

    /**
     * <p>[概 要] ボタンを選択可能を設定。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void chkPanel() {
        //chkFlg
        boolean chkFlg = false;

        //対応分類条件名未入力した場合
        if (jokenNmTextField.getText() != null && jokenNmTextField.getText().length() != 0) {
            //対応分類条件区分のラジオボタンを選択した場合
            if (jokenKbnRadioButton1.isSelected() || jokenKbnRadioButton2.isSelected()) {
                chkFlg = true;
            }
        } else {
            chkFlg = false;
        }
        //「次へ」ボタン設定
        if (chkFlg) {
            wizCL.enableNextButton();
        } else {
            wizCL.disableNextButton();
        }
        //「戻る」は選択可不能を設定
        wizCL.disablePreviewButton();
        //「登録」は選択不可能設定
        wizCL.disableRegisterButton();
    }
    /**
     * <p>[概 要] 対応分類条件名のテキストフィルドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類条件名のテキストフィルド
     */
    private BaseTextField getJokenNmTextField() {
        if (jokenNmTextField == null) {
            jokenNmTextField = new BaseTextField();
            jokenNmTextField.setText("");
            jokenNmTextField.setBounds(106, 10, 190, 20);
            jokenNmTextField.setDocument(new SingleKanaNoinputPlainDocument(30, false));
            //DocumentListenerの追加
            jokenNmTextField.getDocument().addDocumentListener(docListener);
      }
      return jokenNmTextField;
    }
    /**
     * <p>[概 要] 全設備または特定の資産管理会社の設備の警報に対して一括で対応分類を設定のラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 全設備または特定の資産管理会社の設備の警報に対して一括で対応分類を設定のラジオボタン
     */
    private BaseRadioButton getJokenKbnRadioButton1() {
        if (jokenKbnRadioButton1 == null) {
            jokenKbnRadioButton1 =
                new BaseRadioButton(jokenKbnStr1);
            jokenKbnRadioButton1.setBounds(10, 60, 600, 20);
            jokenKbnRadioButton1.addItemListener(new ItemListener() {
                public void itemStateChanged(ItemEvent e) {
                    if (e.getStateChange() == ItemEvent.SELECTED) {
                        chkPanel();
                    }
                }
            });
        }
        return jokenKbnRadioButton1;
    }
    /**
     * <p>[概 要] 特定のビルや設備・号器の警報に対して対応分類を設定のラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 特定のビルや設備・号器の警報に対して対応分類を設定のラジオボタン
     */
    private BaseRadioButton getJokenKbnRadioButton2() {
        if (jokenKbnRadioButton2 == null) {
            jokenKbnRadioButton2 = new BaseRadioButton(jokenKbnStr2);
            jokenKbnRadioButton2.setBounds(10, 90, 600, 20);
            jokenKbnRadioButton2.addItemListener(new ItemListener() {
                public void itemStateChanged(ItemEvent e) {
                    if (e.getStateChange() == ItemEvent.SELECTED) {
                        chkPanel();
                    }
                }
            });
        }
        return jokenKbnRadioButton2;
    }
    /**
     * <p>[概 要] フォーカス移動順序を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setFocusControl() {

        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();

        // 「対応分類条件名テキストフィルド」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(jokenNmTextField);
        // 「全設備または特定の資産管理会社の設備の警報に対して一括で対応分類を設定するの対応分類条件区分ラジオボタン」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(jokenKbnRadioButton1);
        // 「特定のビルや設備・号器の警報に対して対応分類を設定するの対応分類条件区分ラジオボタン」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(jokenKbnRadioButton2);
        //「【キャンセル】ボタン」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(wizCL.getCancelButton());
        // 「【戻る】ボタン」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(wizCL.getPreviewButton());
        // 「【次へ】ボタン」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(wizCL.getNextButton());
        // 「【登録】ボタン」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(wizCL.getRegisterButton());

        wizCL.setFocusTraversalPolicy(order);

        //画面初期フォーカス設定
        jokenNmTextField.requestFocus();
    }
    /**
     * <p>[概 要] 画面の入力情報を画面持ち回りデータに設定する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     */
    private void setCarryData() {
        //対応分類条件名称の設定
        getTaiouSysAlmWizCLBO().getTaioualmBO().setJokenNm(getJokenNmTextField().getText());
        //対応分類条件区分の設定
        if (getJokenKbnRadioButton1().isSelected()) {
            //ラジオボタン１が選択されている場合、共通を設定
            getTaiouSysAlmWizCLBO().getTaioualmBO().setJokenKbn(TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_COMMON);
        } else if (getJokenKbnRadioButton2().isSelected()
                && (getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenKbn()
                        != TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_BILL
                                && getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenKbn()
                                        != TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_SOTI)) {
            //初期値設定
            getTaiouSysAlmWizCLBO().getTaioualmBO().setJokenKbn(NullValueConstants.INT_NULL);
        }
    }
    /**
     * <p>[概 要] 画面持ち回りデータの条件区分を元にラジオボタンを設定します。（２）の場合</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * @param jokenKbn 条件区分
     */
    private void setRadioButton(int jokenKbn) {

        //条件区分が共通の場合、ラジオボタン１をチェックあり
        if (jokenKbn == TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_COMMON) {
            getJokenKbnRadioButton1().setSelected(true);

        //以外の場合、ラジオボタン２をチェックありに設定
        } else {
            getJokenKbnRadioButton2().setSelected(true);
        }
    }
    /**
     * <p>[概 要] テキストフィールド内容変更処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     */
    protected final class NoticeInfoDocumentListener implements DocumentListener {

        /**
         * <p>[概 要] テキストフィールド内容更新処理。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newE マウスイベント
         */
        public void changedUpdate(DocumentEvent newE) {
        }

        /**
         * <p>[概 要] テキストフィールド内容追加処理。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newE マウスイベント
         */
        public void insertUpdate(DocumentEvent newE) {
            chkPanel();
        }

        /**
         * <p>[概 要] テキストフィールド内容削除処理。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newE マウスイベント
         */
        public void removeUpdate(DocumentEvent newE) {
            Component ownerTextField = null;
            //条件名を更新の場合
            if (newE.getDocument().equals(getJokenNmTextField().getDocument())) {
                ownerTextField = getJokenNmTextField();
            }
            if (ownerTextField != null && ownerTextField.isFocusOwner()) {
                chkPanel();
            }
        }
     }
    /**
     * <p>[概 要] テキストフィール内容変更処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     */
    protected final class NoticeInfoKeyListener implements KeyListener {
        /**
         * <p>[概 要] テキストフィール内容更新処理。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newE マウスイベント
         */
        public void keyPressed(KeyEvent newE) {
        }
        /**
         * <p>[概 要] テキストフィール内容更新処理。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newE マウスイベント
         */
        public void keyReleased(KeyEvent newE) {
            //対応分類条件名を追加するの場合
            if (newE.getSource().equals(getJokenNmTextField())) {
                chkPanel();
            }
       }
        /**
         * <p>[概 要] テキストフィール内容更新処理。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newE マウスイベント
         */
        public void keyTyped(KeyEvent newE) {
        }
    }

    /**
     * <p>[概 要] 画面持ち回データを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return TaiouSysAlmWizCLBO を戻します。
     */
    TaiouNoticeInfoWizCLBO getTaiouSysAlmWizCLBO() {
        return ((AbstractTaiouNoticeInfoWizCL)wizCL).getTaiouSysAlmWizCLBO();
    }
    /**
     * <p>[概 要] 「次へ」パタン押下時、画面の項目保存</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void nextBtnActionPerfomced() {
        setCarryData();
    }
    /**
     * <p>[概 要] 他のパネルから、移動してきた、画面処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void dispPanel() {
        //title設定する
        wizCL.getHead1Label().setText("これから作成する対応分類の条件を識別する名前をつけます");
        wizCL.getHead1Label().setForeground(BaseColorConstants.FORE_WIDGETS);

        //変更の場合持ち回りデータの情報を画面に設定
        if (getJokenNmTextField().getText() != null && getJokenNmTextField().getText().length() != 0) {
            initGamenData();
        }
        chkPanel();

        //フォーカス移動順序を設定
        setFocusControl();
    }
    /**
     * <p>[概 要] 「戻る」パタン押下後、画面処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void previewActionPerfomced() {
    }
    /**
     * <p>[概 要]オペレータ初動サポート一覧（新規）以外の場合に画面内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initGamenData() {
        getJokenNmTextField().setText(getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenNm());
        getJokenNmTextField().setCaretPosition(0);
        setRadioButton(getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenKbn());
    }
    /**
     * <p>[概 要] 端末送信処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResMessage CS間メッセージ
     */
    protected void sendMessage(AbstractCsMessage newResMessage) {
        wizCL.sendMessage(newResMessage);
    }
    /**
     * <p>[概 要] コンボ・一覧リスト取得後、画面実装。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResMessage コンボ・一覧リスト取得結果BO
     */
    public void recieveMessage(AbstractCsMessage newResMessage) {
        //起動元はオペレータ初動サポート一覧（変更）場合
        if (getTaiouSysAlmWizCLBO().getStartUpSbt() == TaiouNoticeInfoWizCLBO.STARTUPSBT_TAIOUBUNRUI_CHANGE) {
            initGamenData();
        }
        dispPanel();
    }
}

/*
 * $Log: TaiouNoticeInfoWizTaiouJokenNmSetupPanel.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */