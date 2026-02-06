package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.taiounoticeinfowiz;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

import javax.swing.ButtonGroup;
import javax.swing.ComboBoxModel;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ListSelectionModel;
import javax.swing.ScrollPaneConstants;
import javax.swing.event.ListDataEvent;
import javax.swing.event.ListDataListener;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumnModel;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBoxItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseRadioButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseScrollPane;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
import jp.co.ntt_f.ops.client.base.util.SingleKanaNoinputPlainDocument;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.common.AbstractWizPanel;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.common.OperatorfirstactionsupportTable;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.taiounoticeinfowiz.base.AbstractTaiouNoticeInfoWizCL;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.taiounoticeinfowiz.base.IGetSecondReqMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.TaioBunruiNoticeInfoCondFlgConstants;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComBillListBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComComboListGetReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComComboListGetResBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComEigyoComboBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComScComboBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.taiounoticeinfowiz.TaiouNoticeInfoWizReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.taiounoticeinfowiz.TaiouNoticeInfoWizResBO;
/**
 * <p>[概 要] ビルの特定画面のパネルです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/03 v3_2-35 新規</p>
 * <p>[履 歴] 2008/04/08 CW32-0456 SI修正。</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/03 尹 星晋 初版
 * @author 2008/04/08 胡 佳平 CW32-0456 SI修正
 */
public class TaiouNoticeInfoBillSetupPanel extends AbstractWizPanel implements IGetSecondReqMessage {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TaiouNoticeInfoBillSetupPanel.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";
    /**
     * 機能IDに画面IDを設定します。
     */
    static final String FUNCTION_ID = "M020106";
    /**
     * 画面名称です。
     */
    static final String FUNCTION_NAME = "ビルの特定";
    /**
     * 県域のラベルです。
     */
    private BaseLabel eigyoLabel = null;
    /**
    * 県域のコンボボックスです。
    */
    private BaseComboBox eigyoComboBox = null;
    /**
     * サービスセンタのラベルです。
     */
    private BaseLabel scLabel = null;
    /**
     * サービスセンタのコンボボックスです。
     */
    private BaseComboBox scComboBox = null;
    /**
     * ビル絞込み文字のラベルです。
     */
    private BaseLabel billSiboriLabel = null;
    /**
     * フィルタのボタンです。
     */
    private BaseButton filterButton = null;
    /**
    * ビル絞り込みのテキストフィールドです。
    */
    private BaseTextField billSiboriTextField = null;
    /**
     * ビル名のテキストフィールドです。
     */
    private BaseTextField billNmTextField = null;
    /**
     * 次に設備・号器のラジオボタンです。
     */
    private BaseRadioButton setubiGokiRadiobutton = null;
    /**
     * 次にビル内の警報のラジオボタンです。
     */
    private BaseRadioButton billRadiobutton = null;
    /**
     * ビルのテーブルです。
     */
    private OperatorfirstactionsupportTable billTable = null;
    /**
     * ビルのScrollパネルです。
     */
    private BaseScrollPane billScrollPane = null;
    /**
     * ビル一覧リスト
     */
    private List billList = null;
    /**
     * 絞り込み後ビル一覧リスト
     */
    private List shiboriBillList = null;
    /**
     * 選択ビルの情報
     */
    private OpeFstActSptComBillListBO billListBO = null;
    /**
     * 条件区分の変数です。
     */
    private int jokenSelect = NullValueConstants.INT_NULL;
    /**
     * 初期表示flagです。
     */
    protected boolean initFlg = true;
    /**
     * 現用チェックflagです。
     */
    protected boolean genyoFlg = true;
    // CW32-0456 SI追加開始
    /**
     * 選択したビルＩＤ
     */
    private String selectedBillId = null;
    // CW32-0456 SI追加終了
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 最大化不可で、最小化を指定します。</p>
     * <p>[備 考] 対応業務専用のコンストラクタです。</p>
     * @param newWizCL 対応分類・アラーム作成ウィザード画面
     */
    public TaiouNoticeInfoBillSetupPanel(AbstractTaiouNoticeInfoWizCL newWizCL) {
        super(newWizCL);
        initPanel();
    }
    /**
     * <p>[概 要] 画面持ち回データを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return getTaiouSysAlmWizCLBO を戻します。
     */
    protected TaiouNoticeInfoWizCLBO getTaiouSysAlmWizCLBO() {
        return ((AbstractTaiouNoticeInfoWizCL)wizCL).getTaiouSysAlmWizCLBO();
    }
    /**
     * <p>[概 要] 画面実装を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void initPanel() {

        this.setBounds(200, 40, 817, 370);
        this.setLayout(null);
        this.add(getEigyoLabel(), null);
        this.add(getEigyoComboBox(), null);
        this.add(getScLabel(), null);
        this.add(getScComboBox(), null);
        this.add(getBillSiboriLabel(), null);
        this.add(getFilterButton(), null);
        this.add(getBillSiboriTextField(), null);
        this.add(getBillScrollPane(), null);
        BaseLabel temp = new BaseLabel("ビル (必須)：");
        temp.setBounds(10, 285, 95, 20);
        this.add(temp, null);
        this.add(getBillNmTextField(), null);
        this.add(getSetubiGokiRadiobutton(), null);
        this.add(getBillRadiobutton(), null);

        ButtonGroup group = new ButtonGroup();
        group.add(getSetubiGokiRadiobutton());
        group.add(getBillRadiobutton());
    }
    /**
     * <p>[概 要] 次に設備・号器のラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 次に設備・号器のラジオボタンのラベル
     */
    private BaseRadioButton getSetubiGokiRadiobutton() {
        if (setubiGokiRadiobutton == null) {
            setubiGokiRadiobutton = new BaseRadioButton("次に設備・号器を設定する");
            setubiGokiRadiobutton.setBounds(286, 285, 170, 20);
            setubiGokiRadiobutton.setEnabled(false);
            setubiGokiRadiobutton.addItemListener(new ItemListener() {
                public void itemStateChanged(ItemEvent e) {
                    if (e.getStateChange() == ItemEvent.SELECTED) {
                        chkPanel();
                        jokenSelect = TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_SOTI;
                    }
                }
            });

        }
        return setubiGokiRadiobutton;
    }
    /**
     * <p>[概 要] 次にビル内の警報のラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 次にビル内の警報のラジオボタン
     */
    private BaseRadioButton getBillRadiobutton() {
        if (billRadiobutton == null) {
            billRadiobutton = new BaseRadioButton("次にビル内の警報を設定する");
            billRadiobutton.setBounds(455, 285, 200, 20);
            billRadiobutton.setEnabled(false);
            billRadiobutton.addItemListener(new ItemListener() {
                public void itemStateChanged(ItemEvent e) {
                    if (e.getStateChange() == ItemEvent.SELECTED) {
                        chkPanel();
                        jokenSelect = TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_BILL;
                    }
                }
            });

        }
        return billRadiobutton;
    }
    /**
     * <p>[概 要] 県域のラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域のラベル
     */
    private BaseLabel getEigyoLabel() {
        if (eigyoLabel == null) {
            eigyoLabel = new BaseLabel("県域：");
            eigyoLabel.setBounds(10, 10, 50, 20);
        }
        return eigyoLabel;
    }
    /**
     * <p>[概 要] 県域のコンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域のコンボボックス
     */
    private BaseComboBox getEigyoComboBox() {
        if (eigyoComboBox == null) {
            eigyoComboBox = new BaseComboBox();
            eigyoComboBox.setBounds(106, 10, 90, 20);
            eigyoComboBox.setMaximumRowCount(20);
        }
        return eigyoComboBox;
    }
    /**
     * <p>[概 要] サービスセンタのラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタのラベル
     */
    private BaseLabel getScLabel() {
        if (scLabel == null) {
            scLabel = new BaseLabel("サービスセンタ：");
            scLabel.setBounds(10, 35, 105, 20);
        }
        return scLabel;
    }
    /**
     * <p>[概 要] サービスセンタのコンボボックスですを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタのコンボボックスです
     */
    private BaseComboBox getScComboBox() {
        if (scComboBox == null) {
            scComboBox = new BaseComboBox();
            scComboBox.setBounds(106, 35, 150, 20);
            scComboBox.setEnabled(false);
            scComboBox.setMaximumRowCount(20);
        }
        return scComboBox;
    }
    /**
     * <p>[概 要] ビル絞込み文字のラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル絞込み文字のラベル
     */
    private BaseLabel getBillSiboriLabel() {
        if (billSiboriLabel == null) {
            billSiboriLabel = new BaseLabel("ビル絞込み文字：");
            billSiboriLabel.setBounds(10, 60, 369, 20);
        }
        return billSiboriLabel;
    }
    /**
     * <p>[概 要] フィルタのボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フィルタのボタン
     */
    private BaseButton getFilterButton() {
        if (filterButton == null) {
            filterButton = new BaseButton("フィルタ");
            filterButton.setBounds(480, 58, 110, 25);
            filterButton.setEnabled(false);
            filterButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent newE) {
                    executeFilterBill();
                }
            });
        }
        return filterButton;
    }
    /**
     * <p>[概 要] ビル絞り込みのテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル絞り込みのテキストフィールド
     */
    private BaseTextField getBillSiboriTextField() {
        if (billSiboriTextField == null) {
            billSiboriTextField = new BaseTextField();
            billSiboriTextField.setBounds(106, 60, 369, 20);
            billSiboriTextField.setLimitLen(60, false);
            billSiboriTextField.setDocument(new SingleKanaNoinputPlainDocument(60, false));
            billSiboriTextField.setEnabled(false);
        }
        return billSiboriTextField;
    }
    /**
     * <p>[概 要] ビルのテーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルのScrollパネル
     */
    private BaseScrollPane getBillScrollPane() {
        if (billScrollPane == null) {
            billScrollPane = new BaseScrollPane();
            billScrollPane.setBounds(10, 90, 555, 183);
            billScrollPane.setViewportView(getBillTable());
            billScrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
            billScrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
            billScrollPane.setBackground(BaseColorConstants.BACK_WIDGETS);
            billScrollPane.getViewport().setBackground(ScreenColorConstants.BACK_TABLE_AREA);
        }
        return billScrollPane;
    }
    /**
     * <p>[概 要] ビル名のテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル名のテキストフィールド
     */
    private BaseTextField getBillNmTextField() {
        if (billNmTextField == null) {
            billNmTextField = new BaseTextField();
            billNmTextField.setBounds(106, 285, 170, 20);
            billNmTextField.setLimitLen(26, false);
            billNmTextField.setEditable(false);
        }
        return billNmTextField;
    }
    /**
     * <p>[概 要] ビルのテーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルのテーブル
     */
    private OperatorfirstactionsupportTable getBillTable() {
        if (billTable == null) {
            String[] columnNames = {"ビル", "読み仮名"};
            DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);

            billTable = new OperatorfirstactionsupportTable(tableModel);
            TableColumnModel tcm = billTable.getColumnModel();
            tcm.getColumn(0).setMinWidth(164);
            tcm.getColumn(0).setMaxWidth(164);
            tcm.getColumn(1).setMinWidth(370);
            tcm.getColumn(1).setMaxWidth(370);

            billTable.setFocusable(true);
            billTable.setEnabled(false);

            //ビルのモデル取得
            ListSelectionModel billListSelectionModel = billTable.getSelectionModel();

            BillListSelectionListener listener = new BillListSelectionListener();
            //モデルの内容変更事件追加
            billListSelectionModel.addListSelectionListener(listener);

        }
        return billTable;
    }
    /**
     * <p>[概 要] ボタンを選択可能を設定。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void chkPanel() {
        //chkFlgです。
        boolean chkFlg = false;

        //ビル名チェック、かつビル現用チェック
        if (getBillNmTextField().getText().length() != 0 && genyoFlg) {
            if (setubiGokiRadiobutton.isSelected() || billRadiobutton.isSelected()) {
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
        //「戻る」は選択可能を設定
        wizCL.enablePreviewButton();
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
        order = new BaseFocusTraversalPolicy();
        // 「県域コンボボックス」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(eigyoComboBox);
        // 「サービスセンタコンボボックス」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(scComboBox);
        // 「ビル絞込み文字入力フィールド」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(billSiboriTextField);
        // 「【フィルタ】ボタン」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(filterButton);
        // 「ビルスプレッドシート」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(billTable);
        // 「次のステップ選択ラジオボタン１」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(setubiGokiRadiobutton);
        // 「次のステップ選択ラジオボタン２」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(billRadiobutton);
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
        eigyoComboBox.requestFocus();

    }
    /**
     * <p>[概 要] 「ビルの特定」画面に遷移することにより起動されるを実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void callRequest() {

        //対応分類作成ウィザード要求BOです.
        TaiouNoticeInfoWizReqBO taiouSysAlmWizReqBO = new TaiouNoticeInfoWizReqBO();

        //起動元種別
        taiouSysAlmWizReqBO.setStartUpSbt(getTaiouSysAlmWizCLBO().getStartUpSbt());

        //要求種別
        taiouSysAlmWizReqBO.setReqSbt(TaiouNoticeInfoWizReqBO.REQSBT_GENYOCHK); //4：現用チェック

        //チェック種別
        taiouSysAlmWizReqBO.setChkSbt(TaiouNoticeInfoWizReqBO.CHKSBT_BILL); //2：ビルを設定

        //選択ＯＰＣ
        taiouSysAlmWizReqBO.setSelectOpcSbtCd(getTaiouSysAlmWizCLBO().getSelectOpcSbtCd());
        taiouSysAlmWizReqBO.setOpcSbtCd(getTaiouSysAlmWizCLBO().getSelectOpcSbtCd());

        //ビルＩＤ（ウィザード条件設定）
        taiouSysAlmWizReqBO.getKeyData().setBillIdw(getTaiouSysAlmWizCLBO().getTaioualmBO().getBillIdw());

        taiouSysAlmWizReqBO.setMessageId("BM0201");

        sendMessage(this, taiouSysAlmWizReqBO);
    }
    /**
     * <p>[概 要] 「ビルの特定」画面に遷移することにより起動されるを実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void getEigyoComBoList() {

        //コンボ・一覧リスト取得要求BO作成
        OpeFstActSptComComboListGetReqBO listGetReqBO = new OpeFstActSptComComboListGetReqBO();

        // 要求種別   １：コンボリスト取得を設定
        listGetReqBO.setReqSbt(OpeFstActSptComComboListGetReqBO.REQSBT_COMBOGET);
        // コンボリスト種別   １：県域コンボリストを設定
        int []comboSbtList = new int[1];
        comboSbtList[0] = OpeFstActSptComComboListGetReqBO.COMBOSBT_EIGYO;
        listGetReqBO.setComboSbt(comboSbtList);
        // 一覧リスト種別      NULL：なしを設定
        listGetReqBO.setListSbt(null);

        //選択ＯＰＣ
        listGetReqBO.setSelectOpcSbtCd(getTaiouSysAlmWizCLBO().getSelectOpcSbtCd());
        listGetReqBO.setOpcSbtCd(getTaiouSysAlmWizCLBO().getSelectOpcSbtCd());

        // DB処理
        listGetReqBO.setMessageId("BM0203");
        sendMessage(listGetReqBO);

    }
    /**
     * <p>[概 要] 現用チェックが終わってよりサバにコンボ・一覧リストを要求します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResMessage　コピーの基になるメッセージ
     * @return listGetReqBO コンボ・一覧リスト取得要求BO
     */
    public OpeFstActSptComComboListGetReqBO getSecondReqMessage(AbstractCsMessage newResMessage) {

        TaiouNoticeInfoWizResBO resBO = (TaiouNoticeInfoWizResBO) newResMessage;

        //県域支店ＣＤ
        getTaiouSysAlmWizCLBO().setEigyoCd(resBO.getEigyoCd());
        //県域支店名称
        getTaiouSysAlmWizCLBO().setEigyoNm(resBO.getEigyoNm());
        //サービスセンタＣＤ
        getTaiouSysAlmWizCLBO().setScCd(resBO.getScCd());
        //サービスセンタ名称
        getTaiouSysAlmWizCLBO().setScNm(resBO.getScNm());
        //ビル名称
        getTaiouSysAlmWizCLBO().setBillNm(resBO.getBillNm());
        //ビルランク
        getTaiouSysAlmWizCLBO().setBlrankNm(resBO.getBlrankNm());

        //コンボ・一覧リスト取得要求BO作成
        OpeFstActSptComComboListGetReqBO listGetReqBO = new OpeFstActSptComComboListGetReqBO();

        //要求種別   ３：コンボ・リスト取得
        listGetReqBO.setReqSbt(OpeFstActSptComComboListGetReqBO.REQSBT_COMBO_LISTGET);

        // コンボリスト種別   １：県域コンボリストを設定
        //                    ２：サービスセンタコンボリスト
        int []comboSbtList = new int[2];
        comboSbtList[0] = OpeFstActSptComComboListGetReqBO.COMBOSBT_EIGYO;
        comboSbtList[1] = OpeFstActSptComComboListGetReqBO.COMBOSBT_SC;
        listGetReqBO.setComboSbt(comboSbtList);

        //一覧リスト種別      １：ビル一覧リスト
        int []listSbt = new int[1];
        listSbt[0] = OpeFstActSptComComboListGetReqBO.LISTSBT_BILL;
        listGetReqBO.setListSbt(listSbt);

        //県域支店CD
        listGetReqBO.setEigyoCd(getTaiouSysAlmWizCLBO().getEigyoCd());

        //選択ＯＰＣ
        listGetReqBO.setSelectOpcSbtCd(getTaiouSysAlmWizCLBO().getSelectOpcSbtCd());
        listGetReqBO.setOpcSbtCd(getTaiouSysAlmWizCLBO().getSelectOpcSbtCd());

        // DB処理
        listGetReqBO.setMessageId("BM0203");

        return listGetReqBO;
    }
    /**
     * <p>[概 要] ビル一覧のテーブルを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillList ビル一覧リスト
     */
    private void setListbtBill(List newBillList) {
        getBillTable().delAllValue();
        DefaultTableModel tableModel = (DefaultTableModel) getBillTable().getModel();

        for (int i = 0; i < newBillList.size(); i++) {
            //ビル名タイトル
            StringBuffer billNM = new StringBuffer();
            //読み仮名タイトル
            StringBuffer yomikana = new StringBuffer();

            OpeFstActSptComBillListBO billBO = (OpeFstActSptComBillListBO) newBillList
                    .get(i);
            billNM.append(billBO.getDispBillNm());
            yomikana.append(billBO.getBillKnm());
            Vector row = new Vector();
            row.add(billNM.toString());
            row.add(yomikana.toString());
            tableModel.addRow(row);
        }
        tableModel.fireTableDataChanged();
        billList = newBillList;
        shiboriBillList = newBillList;
    }
    /**
     * <p>[概 要] テーブルの内容をフィルタします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void executeFilterBill() {
        //操作を無効とし、マウスカーソルを砂時計表示start
        startProcessData();

        //ビル絞り込みのテキストフィールドの内容取得
        String fiterString = getBillSiboriTextField().getText();

        // サービスセンタＣＤです。
        int scCd = 0;

        //サービスセンタＣＤ選択フラグ
        boolean scCdFlg = true;

        //サービスセンタＣＤ選択内容は空白の場合、絞込み条件に追加しない
        if ("".equals(getScComboBox().getSelectedItem().toString())) {
            scCdFlg = false;
        } else {
            scCd = Integer.parseInt(getScComboBox().getSelectedCode());
        }
        //半角スペースを削除し
        fiterString = fiterString.replaceAll(" ", "");
        //全角スペースを削除し
        fiterString = fiterString.replaceAll("　", "");
        //アルファベット小文字を大文字に、英数字半角を全角に変換
        fiterString = StringUtil.toFullWidthChar(fiterString);

        getBillTable().delAllValue();
        DefaultTableModel tableModel = (DefaultTableModel) getBillTable().getModel();

        ArrayList newbillList = new ArrayList();
        for (int i = 0; i < billList.size(); i++) {

            // ビル名タイトル
            StringBuffer billNM = new StringBuffer();
            //読み仮名タイトル
            StringBuffer yomikana = new StringBuffer();

            OpeFstActSptComBillListBO billBO
                                    = (OpeFstActSptComBillListBO) billList.get(i);

            //サービスセンタＣＤ選択内容は空白の場合または
            //サービスセンタＣＤは、ビル一覧リストのサービスセンタＣＤと完全一致で絞込む
            if (!scCdFlg || scCd == billBO.getScCd()) {
                //ビル絞り込みのテキストフィールドの内容はＮＵＬＬの場合
                if (fiterString.length() == 0) {
                    newbillList.add(billBO);
                    billNM.append(billBO.getDispBillNm());
                    yomikana.append(billBO.getBillKnm());
                    Vector row = new Vector();
                    row.add(billNM.toString());
                    row.add(yomikana.toString());
                    tableModel.addRow(row);
                } else {
                    //ビル絞り込みのテキストフィールドの内容あるの場合
                    //ビル名称（絞込み用）含むの場合
                    if (billBO.getFilterBillNm().indexOf(fiterString) != -1) {
                        newbillList.add(billBO);
                        billNM.append(billBO.getDispBillNm());
                        yomikana.append(billBO.getBillKnm());
                        Vector row = new Vector();
                        row.add(billNM.toString());
                        row.add(yomikana.toString());
                        tableModel.addRow(row);

                    }
                }
            }
        }

        shiboriBillList = newbillList;

        //絞込みした結果をビルスプレッドシートに再表示する
        tableModel.fireTableDataChanged();
        if (shiboriBillList.size() == 0) {
            getBillTable().setEnabled(false);
        } else {
            getBillTable().setEnabled(true);
        }
        //砂時計表示end
        endProcessData();
    }
    /**
     * <p>[概 要] 県域のコンボボックスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoList 県域コンボリスト
     */
    private void setEigyoComBo(List newEigyoList) {
        // コンボの内容
        Vector comVector = new Vector();
        // コンボボックスアイテム
        BaseComboBoxItem item = null;
        // 県域支店ＣＤです。
        String eigyoCd = null;
        // 県域支店名称です。
        String eigyoNm = null;
        // コンボボックスのモデルです。
        ComboBoxModel cbm = null;
        // 先頭に空白行
        item = new BaseComboBoxItem("", "0");
        comVector.add(item);

        for (int i = 0; i < newEigyoList.size(); i++) {
            OpeFstActSptComEigyoComboBO eiqyoComboBo = (OpeFstActSptComEigyoComboBO) newEigyoList
                    .get(i);
            // コードを取得
            eigyoCd = String.valueOf(eiqyoComboBo.getEigyoCd());
            // 表示文字列を取得です。
            eigyoNm = eiqyoComboBo.getEigyoNm();
            item = new BaseComboBoxItem(eigyoNm, eigyoCd);
            comVector.add(item);
        }
        BillListDataListener listener = new BillListDataListener();
        cbm = new DefaultComboBoxModel(comVector);

        // 県域のコンボボックス変更の処理追加
        getEigyoComboBox().setModel(cbm);

        cbm.addListDataListener(listener);
    }
    /**
     * <p>[概 要] サービスセンタのコンボボックスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScList サービスセンタのコンボボックス
     */
    private void setScComBo(List newScList) {
        //コンボの内容
        Vector comVector = new Vector();
        // コンボボックスアイテム
        BaseComboBoxItem item = null;
        // サービスセンタＣＤです。
        String scCd = null;
        // サービスセンタ名称です。
        String scNm = null;
        //コンボボックスのモデルです。
        ComboBoxModel cbm = null;
        // 先頭に空白行
        item = new BaseComboBoxItem("", "0");
        comVector.add(item);

        for (int i = 0; i < newScList.size(); i++) {
            OpeFstActSptComScComboBO comboBO = (OpeFstActSptComScComboBO) newScList
                    .get(i);
            scCd = String.valueOf(comboBO.getScCd());
            scNm = comboBO.getScNm();
            item = new BaseComboBoxItem(scNm, scCd);
            comVector.add(item);
        }
        cbm = new DefaultComboBoxModel(comVector);

        //サービスセンタコンボボックスリスト追加
        getScComboBox().setModel(cbm);
        BillListDataListener listener = new BillListDataListener();
        // サービスセンタのコンボボックス変更の処理追加
        cbm.addListDataListener(listener);
    }
    /**
     * <p>[概 要] コンボボックス内容変更処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     */
    protected final class BillListDataListener implements ListDataListener {

        /**
         * <p>[概 要] コンボボックス内容更新処理。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newE マウスイベント
         */
        public void contentsChanged(ListDataEvent newE) {
            //県域のコンボボックスを更新するの場合
            if (!initFlg && newE.getSource().equals(getEigyoComboBox().getModel())) {

                //県域支店ＣＤが空白以外の場合（空白以外に変更の場合）
                if (!"".equals(getEigyoComboBox().getSelectedItem().toString())) {

                    // コンボ・一覧リスト取得要求BO作成
                    OpeFstActSptComComboListGetReqBO listGetReqBO = new OpeFstActSptComComboListGetReqBO();

                    // 要求種別   ３：コンボ＋一覧リスト取得を設定
                    listGetReqBO.setReqSbt(OpeFstActSptComComboListGetReqBO.REQSBT_COMBO_LISTGET);

                    // コンボリスト種別   ２：サービスセンタコンボリストを設定
                    int []comboSbtList = new int[1];
                    comboSbtList[0] = OpeFstActSptComComboListGetReqBO.COMBOSBT_SC;
                    listGetReqBO.setComboSbt(comboSbtList);

                    // 一覧リスト種別      １：ビル一覧リスト
                    int []listSbt = new int[1];
                    listSbt[0] = OpeFstActSptComComboListGetReqBO.LISTSBT_BILL;
                    listGetReqBO.setListSbt(listSbt);

                    // 選択OPC
                    listGetReqBO.setSelectOpcSbtCd(getTaiouSysAlmWizCLBO().getSelectOpcSbtCd());
                    listGetReqBO.setOpcSbtCd(getTaiouSysAlmWizCLBO().getSelectOpcSbtCd());

                    // 県域支店ＣＤ
                    int eigyoCd = Integer.valueOf(getEigyoComboBox().getSelectedCode()).intValue();
                    listGetReqBO.setEigyoCd(eigyoCd);

                    //DB処理
                    listGetReqBO.setMessageId("BM0203");
                    sendMessage(listGetReqBO);

                } else {
                    //県域支店ＣＤが空白の場合（空白に変更の場合）
                    //以下の画面持ち回りデータをクリアし、画面項目を再表示する.

                    //サービスセンタコンボボックス
                    //コンボボックスのモデルです。
                    ComboBoxModel cbm = new DefaultComboBoxModel();
                    getScComboBox().setModel(cbm);
                    billList = new ArrayList();
                    shiboriBillList = new ArrayList();
                    //ビルスプレッドシート
                    getBillTable().delAllValue();
                    DefaultTableModel tableModel = (DefaultTableModel) getBillTable().getModel();

                    getBillTable().setModel(tableModel);

                    //以下の画面項目を選択不可状態(disable)
                    //サービスセンタコンボボックス
                    getScComboBox().setEnabled(false);
                    //ビル絞込み文字
                    getBillSiboriTextField().setEnabled(false);
                    //フィルタボタン
                    getFilterButton().setEnabled(false);

                }

            }
            // サービスセンタのコンボボックスを更新するの場合
            if (!initFlg && newE.getSource().equals(getScComboBox().getModel())) {
                // フィルタ処理
                executeFilterBill();
            }
        }
        /**
         * <p>[概 要] コンボボックス内容更新処理。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newE マウスイベント
         */
        public void intervalAdded(ListDataEvent newE) {
        }
        /**
         * <p>[概 要] コンボボックス内容更新処理。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newE マウスイベント
         */
        public void intervalRemoved(ListDataEvent newE) {
        }
    }
    /**
     * <p>[概 要] ビルのテーブル内容変更処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     */
    protected final class BillListSelectionListener implements ListSelectionListener {

        /**
         * <p>[概 要] テキストフィール内容更新処理。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newE マウスイベント
         */
        public void valueChanged(ListSelectionEvent newE) {
            //テキストフィールドの文字を黒に設定
            getBillNmTextField().setForeground(ScreenColorConstants.CHAR_BASE);

            if (getBillTable().getSelectedRow() != -1) {
                //選択内容取得
                String selectString;

                billListBO = (OpeFstActSptComBillListBO) shiboriBillList.get(billTable.getSelectedRow());
                selectString = String.valueOf(billTable.getValueAt(billTable
                        .getSelectedRow(), 0));

                // 内容設定
                getBillNmTextField().setText(selectString);

                // CW32-0456 SI追加開始
                // 選択したビルIDを保持
                selectedBillId = billListBO.getBillId();
                // CW32-0456 SI追加終了

                // 画面の入力情報を画面持ち回りデータに設定
                setCarryData();
                //ラジオボタン
                getBillRadiobutton().setEnabled(true);
                getSetubiGokiRadiobutton().setEnabled(true);
                genyoFlg = true;
                chkPanel();
            }
        }
    }
    /**
     * <p>[概 要] 画面の入力情報を画面持ち回りデータに設定する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void setCarryData() {

        //県域支店名称
        getTaiouSysAlmWizCLBO().setEigyoNm(getEigyoComboBox().getSelectedItem().toString());
        //県域支店CD
        getTaiouSysAlmWizCLBO().setEigyoCd(Integer.parseInt(getEigyoComboBox().getSelectedCode()));
        //ビルＩＤ（ウィザード条件設定）
        getTaiouSysAlmWizCLBO().getTaioualmBO().setBillIdw(billListBO.getBillId());
        //ビルランク名称
        getTaiouSysAlmWizCLBO().setBlrankNm(billListBO.getBlrankNm());
        //ビル名称
        getTaiouSysAlmWizCLBO().setBillNm(billListBO.getBillNm());
        //サービスセンタ名称
        getTaiouSysAlmWizCLBO().setScNm(billListBO.getScNm());
        //サービスセンタCD
        getTaiouSysAlmWizCLBO().setScCd(billListBO.getScCd());
    }
    /**
    * <p>[概 要] 「次へ」ボタン押下時、画面の項目保存</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    */
    public void nextBtnActionPerfomced() {
        //条件区分設定
        getTaiouSysAlmWizCLBO().getTaioualmBO().setJokenKbn(jokenSelect);
        //ビルの特定ステップの設定
        getTaiouSysAlmWizCLBO().setBillstep(jokenSelect);

        if (jokenSelect == TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_BILL) {
            //監視装置ＩＤ（ウィザード条件設定）
            getTaiouSysAlmWizCLBO().getTaioualmBO().setSotiIdw(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTI_IDW);
        }
        // CW32-0456 SI追加開始
        // 保持している選択したビルIDを画面持ち回りデータに設定
        getTaiouSysAlmWizCLBO().getTaioualmBO().setBillIdw(selectedBillId);
        // CW32-0456 SI追加終了
    }
    /**
    * <p>[概 要] 他のパネルから、移動してきた、画面処理です。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    */
    public void dispPanel() {
        //title設定する
        if (getTaiouSysAlmWizCLBO().getStartUpSbt() == TaiouNoticeInfoWizCLBO.STARTUPSBT_TAIOUBUNRUI_ADD
                || getTaiouSysAlmWizCLBO().getStartUpSbt() == TaiouNoticeInfoWizCLBO.STARTUPSBT_TAIOUBUNRUI_CHANGE) {
            wizCL.getHead1Label().setText("対応分類を設定するビルを特定して下さい");
        } else {
            wizCL.getHead1Label().setText("アラームを設定するビルを特定して下さい");
        }

        //フォーカス移動順序を設定
        setFocusControl();

        wizCL.getHead1Label().setForeground(BaseColorConstants.FORE_WIDGETS);

        if (initFlg) {
            //画面持ち回りデータの起動元種別が変更（２または４）の場合、かつ
            //画面持ち回りデータのビルIDが未設定(ALL9)以外の場合
            //（条件区分が対応分類、共通に変更された場合、未設定(ALL9)になる）
            //画面持ち回りデータを元にリクエストパラメータの設定を行う。
            if ((getTaiouSysAlmWizCLBO().getStartUpSbt() == TaiouNoticeInfoWizCLBO.STARTUPSBT_TAIOUBUNRUI_CHANGE
                    || getTaiouSysAlmWizCLBO().getStartUpSbt() == TaiouNoticeInfoWizCLBO.STARTUPSBT_ARAMU_CHANGE)
            // CW32-0456 SI修正開始
            //    && getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenKbn()
            //        == getTaiouSysAlmWizCLBO().getBeforejoken()) {
                && !getTaiouSysAlmWizCLBO().getTaioualmBO().getBillIdw().equals(
                            TaioBunruiNoticeInfoCondFlgConstants.WIZ_BILL_IDW)) {
            // CW32-0456 SI修正終了
                //現用チェックを行う。
                callRequest();
            } else {
                //県域コンボリスト取得
                getEigyoComBoList();
            }
        }

        chkPanel();

    }
    /**
    * <p>[概 要] 「戻る」ボタン押下後、画面処理</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    */
    public void previewActionPerfomced() {
    }
    /**
    * <p>[概 要] オペレータ初動サポート一覧（新規）以外の場合に画面内容を設定します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    */
    private void initGamenData() {
        //ビル名称を設定
        if (!genyoFlg && getTaiouSysAlmWizCLBO().getBillNm() != null) {
            String billNm = getTaiouSysAlmWizCLBO().getBlrankNm() + getTaiouSysAlmWizCLBO().getBillNm();
            getBillNmTextField().setText(billNm);
            // CW32-0456 SI追加開始
            // ビルの表示時に画面持ち回りデータのビルIDを選択したビルIDに保持
            selectedBillId = getTaiouSysAlmWizCLBO().getTaioualmBO().getBillIdw();
            // CW32-0456 SI追加終了
        }

        //県域支店コンボボックスを設定
        if (getTaiouSysAlmWizCLBO().getEigyoCd() != 999 && getTaiouSysAlmWizCLBO().getEigyoNm() != null) {

            //検索用インデックス
            int index = 0;

            String eigyoCd = String.valueOf(getTaiouSysAlmWizCLBO().getEigyoCd());
            index = 0;
            for (int i = 0; i < getEigyoComboBox().getItemCount(); i++) {
                if (eigyoCd.equals(getEigyoComboBox().getBaseComboBoxItemAt(i).getCode())) {
                    index = i;
                    break;
                }
            }
            getEigyoComboBox().setSelectedIndex(index);

            index = 0;
            //サービスセンタコンボボックスを設定
            if (getTaiouSysAlmWizCLBO().getScCd() != 0 && getTaiouSysAlmWizCLBO().getScNm() != null) {
                String scCd = String.valueOf(getTaiouSysAlmWizCLBO().getScCd());
                for (int i = 0; i < getScComboBox().getItemCount(); i++) {
                    if (scCd.equals(getScComboBox().getBaseComboBoxItemAt(i).getCode())) {
                        index = i;
                        break;
                    }
                }
                getScComboBox().setSelectedIndex(index);
            }
            //フィルタを実行
            executeFilterBill();

            //テーブルに選択状態を設定
            if (genyoFlg) {
                index = -1;
                for (int i = 0; i < shiboriBillList.size(); i++) {
                    OpeFstActSptComBillListBO billBO = (OpeFstActSptComBillListBO) shiboriBillList.get(i);
                    if (getTaiouSysAlmWizCLBO().getTaioualmBO().getBillIdw().equals(billBO.getBillId())) {
                        index = i;
                        break;
                    }
                }
                getBillTable().getSelectionModel().setSelectionInterval(index, index);
            }
        }
        //条件区分の設定
        if (getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenKbn()
                != TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_COMMON) {
            if (getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenKbn()
                    == TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_BILL) {
                getBillRadiobutton().setSelected(true);
            }
            if (getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenKbn()
                    == TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_SOTI) {
                getSetubiGokiRadiobutton().setSelected(true);
            }
        }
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
     * <p>[概 要] 端末送信処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResMessage CS間メッセージ
     * @param newPanel パネル
     */
    protected void sendMessage(AbstractWizPanel newPanel, AbstractCsMessage newResMessage) {
        ((AbstractTaiouNoticeInfoWizCL)wizCL).sendMessage(newPanel, newResMessage);
    }
    /**
    * <p>[概 要] コンボ・一覧リスト取得後、画面実装。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @param newResMessage コンボ・一覧リスト取得結果BO
    */
   public void recieveMessage(AbstractCsMessage newResMessage) {

        if (newResMessage instanceof OpeFstActSptComComboListGetResBO) {
            OpeFstActSptComComboListGetResBO listGetResBO = (OpeFstActSptComComboListGetResBO) newResMessage;
            //コンボリスト種別
            int []comboSbtList = listGetResBO.getComboSbt();

            for (int i = 0; comboSbtList != null && i < comboSbtList.length; i++) {

                // 県域コンボリスト
                if (comboSbtList[i] == OpeFstActSptComComboListGetReqBO.COMBOSBT_EIGYO) {
                    List eigyoList = listGetResBO.getEigyoComboList();
                    setEigyoComBo(eigyoList);
                }
                // サービスセンタコンボリスト
                if (comboSbtList[i] == OpeFstActSptComComboListGetReqBO.COMBOSBT_SC) {

                    List scList = listGetResBO.getScComboList();
                    setScComBo(scList);
                }
            }

            //一覧リスト種別
            int []listSbt = listGetResBO.getListSbt();
            for (int i = 0; listSbt != null && i < listSbt.length; i++) {
                // ビル一覧リスト
                if (listSbt[i] == OpeFstActSptComComboListGetReqBO.LISTSBT_BILL) {
                    List billSbtList = listGetResBO.getBillList();
                    setListbtBill(billSbtList);

                    // 以下の項目を選択可能状態(enable)にする。
                    // ・   サービスセンタコンボボックス
                    // ・   ビル絞込み文字
                    // ・   フィルタボタン
                    getScComboBox().setEnabled(true);
                    getFilterButton().setEnabled(true);
                    getBillSiboriTextField().setEnabled(true);
                    getBillTable().setEnabled(true);
                }
            }
            //初期表示以外の場合、一回表示
            if (initFlg) {
                //持ち回りデータ元に画面設定
                initGamenData();
                chkPanel();
                initFlg = false;
            } else {
                //フィルタ処理
                executeFilterBill();
            }

        }


        //結果現用チェックエラーの場合
        if (newResMessage instanceof TaiouNoticeInfoWizResBO) {

            TaiouNoticeInfoWizResBO resBO = (TaiouNoticeInfoWizResBO) newResMessage;

            if (resBO.getProcResult() == TaiouNoticeInfoWizResBO.PROC_RESULT_GENYOCHKERR) {
                //画面項目のビルを赤文字表示
                getBillNmTextField().setForeground(ScreenColorConstants.CHAR_ERR_GENYOU);
                genyoFlg = false;
            }
        }
   }
}

/*
 * $Log: TaiouNoticeInfoBillSetupPanel.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */