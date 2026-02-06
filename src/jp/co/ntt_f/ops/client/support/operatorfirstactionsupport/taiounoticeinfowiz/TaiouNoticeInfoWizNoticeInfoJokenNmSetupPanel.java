package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.taiounoticeinfowiz;

import java.awt.Component;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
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
 * <p>[概 要] アラーム条件名設定のパネルです。</p>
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
public class TaiouNoticeInfoWizNoticeInfoJokenNmSetupPanel extends AbstractWizPanel {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TaiouNoticeInfoWizNoticeInfoJokenNmSetupPanel.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";
    /**
     * 機能IDに画面IDを設定します。
     */
    static final String FUNCTION_ID = "M020102";
    /**
     * 画面名称です。
     */
    static final String FUNCTION_NAME = "アラーム条件名設定";
    /**
     * アラーム条件名のラベルです。
     */
    protected BaseLabel almJokenNm = null;
    /**
     * 「必須」のラベルです。
     */
    protected BaseLabel almJokenNmHissu = null;
    /**
     * アラーム条件名のテキストフィルドです。
     */
    protected BaseTextField alarmJyoukenMeiTextField = null;
    /**
     * アラーム条件区分選択のラジオボタンです。
     */
    protected BaseRadioButton taioubunruiRadioBtn = null;
    /**
     * アラーム条件区分選択のラジオボタンです。
     */
    protected BaseRadioButton commonRadiobtn = null;
    /**
     * アラーム条件区分選択のラジオボタンです。
     */
    protected BaseRadioButton setBillradioBtn = null;
    /**
     *  アラーム条件区分１（ラジオボタン）のテキストです。
     */
    private String taiouJokenKbnStr = "対応分類でアラームを設定する";
    /**
     *  アラーム条件区分２（ラジオボタン）のテキストです。
     */
    private String commonJokenKbnStr = "全設備または特定の資産管理会社の設備の警報に対して一括でアラームを設定する";
    /**
     *  アラーム条件区分２（ラジオボタン）のテキストです。
     */
    private String setBillJokenKbnStr = "特定のビルや設備・号器の警報に対してアラームを設定する";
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
    public TaiouNoticeInfoWizNoticeInfoJokenNmSetupPanel(AbstractTaiouNoticeInfoWizCL newWizCL) {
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

       // 対応分類条件名
       almJokenNm = new BaseLabel();
       almJokenNm.setBounds(10, 10, 105, 20);
       almJokenNm.setText("アラーム条件名：");
       this.add(almJokenNm, null);
       // 対応分類条件名のテキストフィルド
       this.add(getAlmJokenNmTextField(), null);

       // (必須)
       almJokenNmHissu = new BaseLabel();
       almJokenNmHissu.setBounds(10, 30, 50, 20);
       almJokenNmHissu.setText("(必須)");
       this.add(almJokenNmHissu, null);

       // ラジオボタン
       this.add(getTaioubunruiRadioBtn(), null);
       this.add(getCommonRadiobtn(), null);
       this.add(getSetBillradioBtn(), null);
       // ラジオボタンのグループ
       ButtonGroup group = new ButtonGroup();
       group.add(taioubunruiRadioBtn);
       group.add(commonRadiobtn);
       group.add(setBillradioBtn);
    }
    /**
    * <p>[概 要] 対応分類でアラームを設定するのラジオボタンを返します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @return 対応分類でアラームを設定するのラジオボタン
    */
    private BaseRadioButton getTaioubunruiRadioBtn() {
       if (taioubunruiRadioBtn == null) {
         taioubunruiRadioBtn = new BaseRadioButton(taiouJokenKbnStr);
         taioubunruiRadioBtn.setBounds(10, 60, 600, 20);
         taioubunruiRadioBtn.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent e) {
              if (e.getStateChange() == ItemEvent.SELECTED) {
                  chkPanel();
              }
            }
         });
       }
       return taioubunruiRadioBtn;
    }
    /**
    * <p>[概 要] 全設備または特定の資産管理会社の設備の警報に対して一括でアラームを設定するのラジオボタンを返します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @return 全設備または特定の資産管理会社の設備の警報に対して一括でアラームを設定するのラジオボタン
    */
    private BaseRadioButton getCommonRadiobtn() {
       if (commonRadiobtn == null) {
         commonRadiobtn = new BaseRadioButton(commonJokenKbnStr);
         commonRadiobtn.setBounds(10, 90, 600, 20);
         commonRadiobtn.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent e) {
              if (e.getStateChange() == ItemEvent.SELECTED) {
                  chkPanel();
              }
            }
         });
       }
       return commonRadiobtn;
    }
    /**
    * <p>[概 要] 特定のビルや設備・号器の警報に対してアラームを設定するのラジオボタンを返します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @return 特定のビルや設備・号器の警報に対してアラームを設定するのラジオボタン
    */
    private BaseRadioButton getSetBillradioBtn() {
       if (setBillradioBtn == null) {
         setBillradioBtn = new BaseRadioButton(setBillJokenKbnStr);
         setBillradioBtn.setBounds(10, 120, 600, 20);
         setBillradioBtn.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent e) {
              if (e.getStateChange() == ItemEvent.SELECTED) {
                  chkPanel();
              }
            }
         });
       }
       return setBillradioBtn;
    }
    /**
    * <p>[概 要] アラーム条件名のテキストフィルドを返します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @return アラーム条件名のテキストフィルド
    */
    private BaseTextField getAlmJokenNmTextField() {
       if (alarmJyoukenMeiTextField == null) {
         alarmJyoukenMeiTextField = new BaseTextField();
         alarmJyoukenMeiTextField.setText("");
         alarmJyoukenMeiTextField.setBounds(106, 10, 190, 20);
         alarmJyoukenMeiTextField.setDocument(new SingleKanaNoinputPlainDocument(30, false));
         //DocumentListenerの追加
         alarmJyoukenMeiTextField.getDocument().addDocumentListener(docListener);
     }
     return alarmJyoukenMeiTextField;
    }

    /**
     * <p>[概 要] ボタンを選択可能を設定。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void chkPanel() {
       //chkFlgです。
       boolean chkFlg = false;

       if (alarmJyoukenMeiTextField.getText() != null && alarmJyoukenMeiTextField.getText().length() != 0) {
         //対応分類条件名未入力の場合;
         if (taioubunruiRadioBtn.isSelected() || commonRadiobtn.isSelected() || setBillradioBtn.isSelected()) {
            chkFlg = true;
         }
       } else {
         chkFlg = false;
       }
       //「次へ」ボタン設定する。
       if (chkFlg) {
        wizCL.enableNextButton();
       } else {
        wizCL.disableNextButton();
       }
       //「戻る」は選択不可能を設定
       wizCL.disablePreviewButton();
       //「登録」は選択不可能設定
       wizCL.disableRegisterButton();
    }
    /**
    * <p>[概 要] フォーカス移動順序を設定します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    */
    private void setFocusControl() {

       BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();

       // 「アラーム条件名」をフォーカスオーダーの次に設定します。
       order.addOrderComponent(alarmJyoukenMeiTextField);
       // 「アラーム条件区分選択ラジオボタン１」をフォーカスオーダーの次に設定します。
       order.addOrderComponent(taioubunruiRadioBtn);
       // 「アラーム条件区分選択ラジオボタン２」をフォーカスオーダーの次に設定します。
       order.addOrderComponent(commonRadiobtn);
       // 「アラーム条件区分選択ラジオボタン３」をフォーカスオーダーの次に設定します。
       order.addOrderComponent(setBillradioBtn);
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
       alarmJyoukenMeiTextField.requestFocus();
    }
    /**
    * <p>[概 要] 画面の入力情報を画面持ち回りデータに設定する。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
    */
    private void setCarryData() {

       //条件名称の設定
       getTaiouSysAlmWizCLBO().getTaioualmBO().setJokenNm(getAlmJokenNmTextField().getText());
       //条件区分の設定
       if (getTaioubunruiRadioBtn().isSelected()) {
         //条件区分が対応分類の場合
         getTaiouSysAlmWizCLBO().getTaioualmBO().setJokenKbn(TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_SUPPORT);
       } else if (getCommonRadiobtn().isSelected()) {
         //条件区分が共通に設定
         getTaiouSysAlmWizCLBO().getTaioualmBO().setJokenKbn(TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_COMMON);
         //対応分類CDをＮＵＬＬに設定
         getTaiouSysAlmWizCLBO().getTaioualmBO().setTaioubunruiCdw(
                 TaioBunruiNoticeInfoCondFlgConstants.WIZ_TAIOUBUNRUI_CDW);
       } else if (getSetBillradioBtn().isSelected()
               && (getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenKbn()
                       == TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_BILL
                               || getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenKbn()
                                       == TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_SOTI)) {
           //対応分類CDをＮＵＬＬに設定
           getTaiouSysAlmWizCLBO().getTaioualmBO().setTaioubunruiCdw(
                   TaioBunruiNoticeInfoCondFlgConstants.WIZ_TAIOUBUNRUI_CDW);
       } else {
           getTaiouSysAlmWizCLBO().getTaioualmBO().setJokenKbn(NullValueConstants.INT_NULL);
           //対応分類CDをＮＵＬＬに設定
           getTaiouSysAlmWizCLBO().getTaioualmBO().setTaioubunruiCdw(
                   TaioBunruiNoticeInfoCondFlgConstants.WIZ_TAIOUBUNRUI_CDW);
       }
    }
    /**
    * <p>[概 要] 画面持ち回りデータの条件区分を元にラジオボタンを設定します。（４）の場合</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
    * @param jokenKbn 条件区分
    */
    private void setRadioButton(int jokenKbn) {

       //条件区分が対応分類の場合、ラジオボタン１をチェックあり
       if (jokenKbn == TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_SUPPORT) {
         getTaioubunruiRadioBtn().setSelected(true);

       //条件区分が共通の場合、ラジオボタン２をチェックあり
       } else if (jokenKbn == TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_COMMON) {
         getCommonRadiobtn().setSelected(true);

       //以外の場合、ラジオボタン３をチェックありに設定
       } else {
        getSetBillradioBtn().setSelected(true);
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
            if (newE.getDocument().equals(getAlmJokenNmTextField().getDocument())) {
                ownerTextField = getAlmJokenNmTextField();
            }
            if (ownerTextField != null && ownerTextField.isFocusOwner()) {
                chkPanel();
            }
        }
     }
    /**
     * <p>[概 要] 画面持ち回データを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return TaiouSysAlmWizCLBO を戻します。
     */
    private TaiouNoticeInfoWizCLBO getTaiouSysAlmWizCLBO() {
        return ((AbstractTaiouNoticeInfoWizCL)wizCL).getTaiouSysAlmWizCLBO();
    }
    /**
     * <p>[概 要] 「次へ」ボタン押下時、画面の項目保存</p>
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
        wizCL.getHead1Label().setText("これから作成するアラームの条件を識別する名前をつけます");
        wizCL.getHead1Label().setForeground(BaseColorConstants.FORE_WIDGETS);

        //変更の場合持ち回りデータの情報を画面に設定
        if (alarmJyoukenMeiTextField.getText() != null && alarmJyoukenMeiTextField.getText().length() != 0) {
            initGamenData();
        }
        chkPanel();
        //フォーカス移動順序を設定
        setFocusControl();
    }
    /**
     * <p>[概 要] 「戻る」ボタン押下後、画面処理</p>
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
        getAlmJokenNmTextField().setText(getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenNm());
        getAlmJokenNmTextField().setCaretPosition(0);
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
        if (getTaiouSysAlmWizCLBO().getStartUpSbt() == TaiouNoticeInfoWizCLBO.STARTUPSBT_ARAMU_CHANGE) {
            initGamenData();
        }
        dispPanel();
    }
}

/*
 * $Log: TaiouNoticeInfoWizNoticeInfoJokenNmSetupPanel.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */