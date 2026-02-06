package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.kannithrhldwiz;

import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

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
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseScrollPane;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
import jp.co.ntt_f.ops.client.base.util.SingleKanaNoinputPlainDocument;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.common.AbstractWizPanel;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.common.AbstractWizardFrame;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.common.OperatorfirstactionsupportTable;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComBillListBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComComboListGetReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComComboListGetResBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComEigyoComboBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComScComboBO;

/**
 * <p>[概 要] ビルの特定画面の画面実装</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] </p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/12/18 v3_2-35 新規</p>
 * <p>[履 歴] 2008/04/21 CW32-0495 SI修正</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/18 胡 佳平 初版
 * @author 2008/04/18 胡 佳平 CW32-0495 SI修正
 */
public class KanniThrhldWizBillSetupPanel extends AbstractWizPanel {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KanniThrhldWizBillSetupPanel.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";
    /**
     * 機能IDに画面IDを設定します。
     */
    static final String FUNCTION_ID = "M020202";
    /**
     * 画面名称です。
     */
    static final String FUNCTION_NAME = "ビルの特定";
    /**
     * 県域のラベルです。
     */
    private BaseLabel kenikiLabel = null;
    /**
     * 県域のコンボボックスです。
     */
    private BaseComboBox kenikiComboBox = null;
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
    private BaseLabel billmojiLabel = null;
    /**
     * ビル絞り込みのテキストフィールドです。
     */
    private BaseTextField billmojiTextField = null;
    /**
     * フィルタのボタンです。
     */
    private BaseButton fiterButton = null;
    /**
     * ビルのテーブルです。
     */
    private OperatorfirstactionsupportTable billTable = null;
    /**
     * ビルのScrollパネルです。
     */
    private BaseScrollPane billScrollPane = null;
    /**
     * ビル (必須)のラベルです。
     */
    private BaseLabel billhisuLabel = null;
    /**
     * ビル名のテキストフィールドです。
     */
    private BaseTextField billNmTextField = null;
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
     * 初期表示flagです。
     */
    protected boolean initFlg = true;



    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 最大化不可で、最小化を指定します。</p>
     * <p>[備 考] 対応業務専用のコンストラクタです。</p>
     * @param newWizCL　簡易しきい値作成ウィザード画面
     */
    public KanniThrhldWizBillSetupPanel(AbstractWizardFrame newWizCL) {
        super(newWizCL);
        //画面実装
        initPanel();
    }
    /**
     * <p>[概 要] 画面実装を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void initPanel() {
        this.setBounds(200, 40, 6017, 540 - 180);
        this.setLayout(null);
        this.add(getJlkeniki(), null);
        this.add(getKenikiComboBox(), null);
        this.add(getScLabel(), null);
        this.add(getScComboBox(), null);
        this.add(getjlbuildingmoji(), null);
        this.add(getFiterButton(), null);
        this.add(getBillmojiTextField(), null);
        this.add(getBillScrollPane(), null);
        this.add(getHisuLabel(), null);
        this.add(getBillNmTextField(), null);
    }

    /**
     * <p>[概 要] ビル (必須)のラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル (必須)のラベル
     */
    private BaseLabel getHisuLabel() {
        if (billhisuLabel == null) {
            billhisuLabel = new BaseLabel("ビル (必須）：");
            billhisuLabel.setBounds(10, 283, 95, 20);
        }
        return billhisuLabel;
    }
    /**
     * <p>[概 要] フィルタのボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フィルタのボタン
     */
    private BaseButton getFiterButton() {
        if (fiterButton == null) {
            fiterButton = new BaseButton("フィルタ");
            fiterButton.setBounds(480, 58, 100, 25);
            fiterButton.setEnabled(false);
            fiterButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent newE) {
                    fiterBill();
                }
            });
        }
        return fiterButton;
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

            billTable.setEnabled(false);

            //ビルのモデル取得
            ListSelectionModel billListSelectionModel = billTable.getSelectionModel();

            BillListSelectionListener listener = new BillListSelectionListener();
            //モデルの内容変更listener追加
            billListSelectionModel.addListSelectionListener(listener);

        }
        return billTable;
    }
    /**
     * <p>[概 要] ビル絞り込みのテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseTextField ビル絞り込みのテキストフィールド
     */
    private BaseTextField getBillmojiTextField() {
        if (billmojiTextField == null) {
            billmojiTextField = new BaseTextField();
            billmojiTextField.setBounds(106, 60, 369, 20);
            billmojiTextField.setDocument(new SingleKanaNoinputPlainDocument(60, false));
            billmojiTextField.setEnabled(false);
        }
        return billmojiTextField;
    }

    /**
     * <p>[概 要] ビル絞込み文字のラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル絞込み文字のラベル
     */
    private Component getjlbuildingmoji() {
        if (billmojiLabel == null) {
            billmojiLabel = new BaseLabel("ビル絞込み文字：");
            billmojiLabel.setBounds(10, 60, 369, 20);
        }
        return billmojiLabel;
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
            scComboBox.setBounds(106, 35, 145, 20);
            scComboBox.setEnabled(false);
            scComboBox.setMaximumRowCount(20);
        }
        return scComboBox;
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
     * <p>[概 要] 県域のコンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域のコンボボックス
     */
    private BaseComboBox getKenikiComboBox() {
        if (kenikiComboBox == null) {
            kenikiComboBox = new BaseComboBox();
            kenikiComboBox.setBounds(106, 10, 85, 20);
            kenikiComboBox.setMaximumRowCount(20);
        }
        return kenikiComboBox;
    }

    /**
     * <p>[概 要] 県域のラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域のラベル
     */
    private BaseLabel getJlkeniki() {
        if (kenikiLabel == null) {
            kenikiLabel = new BaseLabel("県域：");
            kenikiLabel.setBounds(10, 10, 50, 20);
        }
        return kenikiLabel;
    }
    /**
     * <p>[概 要] ビル名のテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseTextField ビル名のテキストフィールド
     */
    private BaseTextField getBillNmTextField() {
        if (billNmTextField == null) {
            billNmTextField = new BaseTextField();
            billNmTextField.setBounds(106, 283, 164, 20);
            billNmTextField.setLimitLen(26, false);
            billNmTextField.setEditable(false);
        }
        return billNmTextField;
    }
    /**
     * <p>[概 要] コンボボックス内容変更処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     */
    private final class BillListDataListener implements ListDataListener {

        /**
         * <p>[概 要] コンボボックス内容更新処理。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newE マウスイベント
         */
        public void contentsChanged(ListDataEvent newE) {
            //県域のコンボボックスを更新するの場合
            if (newE.getSource().equals(getKenikiComboBox().getModel())) {
                //県域支店ＣＤが空白以外の場合（空白以外に変更の場合）
                if (!"".equals(getKenikiComboBox().getSelectedCode())) {
                    //県域支店CDを取得する。
                    int eigyoCd = Integer.valueOf(getKenikiComboBox().getSelectedCode()).intValue();
                    getKanniThrhldWizCLBO().setEigyoCd(eigyoCd);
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
                    listGetReqBO.setSelectOpcSbtCd(getKanniThrhldWizCLBO().getSelectOpcSbtCd());
                    listGetReqBO.setOpcSbtCd(getKanniThrhldWizCLBO().getSelectOpcSbtCd());
                    // 県域支店ＣＤ
                    listGetReqBO.setEigyoCd(getKanniThrhldWizCLBO().getEigyoCd());
                    // 個別監視／基本監視区分
                    listGetReqBO.setKansiFlg(getKanniThrhldWizCLBO().getKansiFlg());
                    //DB処理
                    listGetReqBO.setMessageId("BM0206");
                    sendMessage(listGetReqBO);

                } else {
                    // 県域支店ＣＤが空白の場合（空白に変更の場合）
                    // 以下の画面持ち回りデータをクリアし、画面項目を再表示する.
                    // サービスセンタコンボボックス
                    // ビルスプレッドシート
                    // コンボボックスのモデルです。
                    ComboBoxModel cbm = new DefaultComboBoxModel();
                    getScComboBox().setModel(cbm);
                    billList = null;
                    shiboriBillList = null;

                    getBillTable().delAllValue();


                    // 以下の画面項目を選択不可状態(disable)にする。。
                    // ・   フィルタボタン
                    getFiterButton().setEnabled(false);
                    // ビル絞込み文字
                    getBillmojiTextField().setEnabled(false);
                    // サービスセンタコンボボックス
                    getScComboBox().setEnabled(false);
                    // ビルのテーブル
                    getBillTable().setEnabled(false);
                }

            }
            // サービスセンタのコンボボックスを更新するの場合
            if (newE.getSource().equals(getScComboBox().getModel())) {
                // フィルタ処理
                fiterBill();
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
    private final class BillListSelectionListener implements ListSelectionListener {

        /**
         * <p>[概 要] テキストフィール内容更新処理。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newE マウスイベント
         */
        public void valueChanged(ListSelectionEvent newE) {
            if (getBillTable().getSelectedRow() != -1) {
                //  選択内容取得する。
                String selectString = String.valueOf(getBillTable().getValueAt(getBillTable()
                      .getSelectedRow(), 0));
                // 選択番号取得する
                int index = getBillTable().getSelectedRow();
                billListBO = (OpeFstActSptComBillListBO) shiboriBillList.get(index);
                // 内容設定する。
                getBillNmTextField().setText(selectString);
                // 画面の入力情報を画面持ち回りデータに設定する
                setCarryData();
                chkPanel();
            }
        }
    }
    /**
     * <p>[概 要] 県域のコンボボックスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoList 県域コンボリスト
     */
    private void setEigyoComBo(final List newEigyoList) {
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
        item = new BaseComboBoxItem("", "");
        comVector.add(item);
        for (int i = 0; newEigyoList != null && i < newEigyoList.size(); i++) {
            OpeFstActSptComEigyoComboBO eiqyoComboBo = (OpeFstActSptComEigyoComboBO) newEigyoList
                    .get(i);
            // コードを設定です。
            eigyoCd = String.valueOf(eiqyoComboBo.getEigyoCd());
            // 表示文字列を設定です。
            eigyoNm = eiqyoComboBo.getEigyoNm();
            item = new BaseComboBoxItem(eigyoNm, eigyoCd);
            comVector.add(item);
        }
        cbm = new DefaultComboBoxModel(comVector);
        getKenikiComboBox().setModel(cbm);
        getKenikiComboBox().setSelectedIndex(0);
        BillListDataListener listener = new BillListDataListener();
        if (newEigyoList.size() == 1) {
            getKenikiComboBox().setSelectedIndex(1);
        }
        cbm.addListDataListener(listener);
    }
    /**
     * <p>[概 要] サービスセンタのコンボボックスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScList サービスセンタのコンボボックス
     */
    private void setScComBo(List newScList) {
        // コンボの内容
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
        item = new BaseComboBoxItem("", "");
        comVector.add(item);
        for (int i = 0; newScList != null && i < newScList.size(); i++) {
            OpeFstActSptComScComboBO comboBO = (OpeFstActSptComScComboBO) newScList
                    .get(i);
            scCd = String.valueOf(comboBO.getScCd());
            scNm = comboBO.getScNm();
            item = new BaseComboBoxItem(scNm, scCd);
            comVector.add(item);
        }
        BillListDataListener listener = new BillListDataListener();
        cbm = new DefaultComboBoxModel(comVector);
        // サービスセンタのコンボボックス変更の処理追加
        cbm.addListDataListener(listener);
        getScComboBox().setModel(cbm);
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
        for (int i = 0; newBillList != null && i < newBillList.size(); i++) {
            OpeFstActSptComBillListBO billBO = (OpeFstActSptComBillListBO) newBillList
                    .get(i);
            Vector row = new Vector();
            // ビル名タイトル
            row.add(billBO.getDispBillNm());
            // 読み仮名タイトル
            row.add(billBO.getBillKnm());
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
    private void fiterBill() {
        // 操作を無効とし、マウスカーソルを砂時計表示start
        startProcessData();
        // ビル絞り込みのテキストフィールドの内容取得
        String fiterString = getBillmojiTextField().getText();
        // サービスセンタＣＤです。
        int scCd = 0;
        // サービスセンタＣＤ選択フラグ
        boolean scCdFlg = true;

        // サービスセンタＣＤ選択内容は空白の場合、絞込み条件に追加しない
        if ("".equals(getScComboBox().getSelectedCode())) {
            scCdFlg = false;
        } else {
            scCd = Integer
            .valueOf(getScComboBox().getSelectedCode()).intValue();
        }
        // 半角スペースを削除し
        fiterString = fiterString.replaceAll(" ", "");
        // 全角スペースを削除し
        fiterString = fiterString.replaceAll("　", "");
        // アルファベット小文字を大文字に、英数字半角を全角に変換
        fiterString = StringUtil.toFullWidthChar(fiterString);

        getBillTable().delAllValue();
        DefaultTableModel tableModel = (DefaultTableModel) getBillTable().getModel();

        ArrayList newbillList = new ArrayList();
        for (int i = 0; i < billList.size(); i++) {
            OpeFstActSptComBillListBO billBO = (OpeFstActSptComBillListBO) billList
                .get(i);
            // サービスセンタＣＤ選択内容は空白の場合または
            // サービスセンタＣＤは、ビル一覧リストのサービスセンタＣＤと完全一致で絞込む
            if (!scCdFlg || scCd == billBO.getScCd()) {
                // ビル絞り込みのテキストフィールドの内容はＮＵＬＬの場合
                if (fiterString.length() == 0) {
                    newbillList.add(billBO);
                    Vector row = new Vector();
                    // ビル名タイトル
                    row.add(billBO.getDispBillNm());
                    // 読み仮名タイトル
                    row.add(billBO.getBillKnm());
                    tableModel.addRow(row);
                } else {
                    // ビル絞り込みのテキストフィールドの内容あるの場合
                    // ビル名称（絞込み用）含むの場合
                    if (billBO.getFilterBillNm().indexOf(fiterString) != -1) {
                        newbillList.add(billBO);
                        Vector row = new Vector();
                        // ビル名タイトル
                        row.add(billBO.getDispBillNm());
                        // 読み仮名タイトル
                        row.add(billBO.getBillKnm());
                        tableModel.addRow(row);
                    }
                }
            }
        }

        shiboriBillList = newbillList;
        // 絞込みした結果をビルスプレッドシートに再表示する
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
     * <p>[概 要] 「ビルの特定」画面に遷移することにより起動されるを実行します。県域コンボリスト取得</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void getEigyoComBoList() {
        // コンボ・一覧リスト取得要求BO作成
        OpeFstActSptComComboListGetReqBO listGetReqBO = new OpeFstActSptComComboListGetReqBO();
        // 要求種別   １：コンボリスト取得を設定
        listGetReqBO.setReqSbt(OpeFstActSptComComboListGetReqBO.REQSBT_COMBOGET);
        // コンボリスト種別   １：県域コンボリストを設定
        int []comboSbtList = new int[1];
        comboSbtList[0] = OpeFstActSptComComboListGetReqBO.COMBOSBT_EIGYO;
        listGetReqBO.setComboSbt(comboSbtList);
        // 一覧リスト種別      NULL：なしを設定
        listGetReqBO.setListSbt(null);
        // 選択OPC
        listGetReqBO.setSelectOpcSbtCd(getKanniThrhldWizCLBO().getSelectOpcSbtCd());
        listGetReqBO.setOpcSbtCd(getKanniThrhldWizCLBO().getSelectOpcSbtCd());
        // DB処理
        listGetReqBO.setMessageId("BM0206");
        sendMessage(listGetReqBO);
    }
    /**
     * <p>[概 要] ボタンを選択可能を設定。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void chkPanel() {
        //chkFlgです。
        boolean chkFlg = true;
        //ビル名
        String biludingmei;

        //ビル名チェック
        biludingmei = getBillNmTextField().getText();
        if (biludingmei == null || biludingmei.length() == 0) {
            chkFlg = false;
        }
        //「次へ」設定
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
     * <p>[概 要] 画面の入力情報を画面持ち回りデータに設定する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void setCarryData() {
        // 県域名称
        getKanniThrhldWizCLBO().setEigyoNm(getKenikiComboBox().getSelectedItem().toString());
        // サービスセンタ名称
        getKanniThrhldWizCLBO().setScNm(billListBO.getScNm());
        // ビル名称
        getKanniThrhldWizCLBO().setBillNm(billListBO.getBillNm());
        // ビルＩＤ
        getKanniThrhldWizCLBO().getEnData().setBillId(billListBO.getBillId());
        // ビルランク名称
        getKanniThrhldWizCLBO().setBlrankNm(billListBO.getBlrankNm());
    }
    /**
     * <p>[概 要] 「次へ」ボタン押下時、画面の項目保存</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void nextBtnActionPerfomced() {
        getKanniThrhldWizCLBO().setTransitionEvent(true);
    }

    /**
     * <p>[概 要] コンボ・一覧リスト取得後、画面実装。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResMessage コンボ・一覧リスト取得結果BO
     */
    public void recieveMessage(AbstractCsMessage newResMessage) {
        OpeFstActSptComComboListGetResBO listGetResBO = (OpeFstActSptComComboListGetResBO) newResMessage;
        //コンボリスト種別
        int []comboSbtList = listGetResBO.getComboSbt();
        //処理結果正常の場合
        if (OpeFstActSptComComboListGetResBO.PROCRESULT_OK == listGetResBO.getProcResult()) {
            for (int i = 0; comboSbtList != null && i < comboSbtList.length; i++) {
                // 県域コンボリスト
                if (comboSbtList[i] == OpeFstActSptComComboListGetReqBO.COMBOSBT_EIGYO) {
                    List eigyoList = listGetResBO.getEigyoComboList();
                    setEigyoComBo(eigyoList);
                    int kansiFlg = listGetResBO.getKansiFlg();
                    //個別監視／基本監視区分を設定です。
                    getKanniThrhldWizCLBO().setKansiFlg(kansiFlg);
                }
                // サービスセンタコンボリスト
                if (comboSbtList[i] == OpeFstActSptComComboListGetReqBO.COMBOSBT_SC) {
                    List scList = listGetResBO.getScComboList();
                    setScComBo(scList);
                }
            }
            // 一覧リスト種別
            int []listSbt = listGetResBO.getListSbt();
            for (int i = 0; listSbt != null && i < listSbt.length; i++) {
                // ビル一覧リスト
                if (listSbt[i] == OpeFstActSptComComboListGetReqBO.LISTSBT_BILL) {
                    List billSbtList = listGetResBO.getBillList();
                    setListbtBill(billSbtList);
                    //フィルタ処理
                    fiterBill();
                    // 以下の項目を選択可能状態(enable)にする。
                    // ・   サービスセンタコンボボックス
                    // ・   ビル絞込み文字
                    // ・   フィルタボタン
                    getScComboBox().setEnabled(true);
                    getFiterButton().setEnabled(true);
                    getBillmojiTextField().setEnabled(true);
                    getBillTable().setEnabled(true);
                }
            }
        } else {
            wizCL.setDialogType(AbstractWizardFrame.DIALOG_DO_NOTHING);
            for (int i = 0; comboSbtList != null && i < comboSbtList.length; i++) {
                if (comboSbtList[i] == OpeFstActSptComComboListGetReqBO.COMBOSBT_EIGYO) {
                    wizCL.setDialogType(AbstractWizardFrame.DIALOG_RETURN);
                    break;
                }
           }
            //処理結果異常（正常以外）の場合
            BaseDialog dialog = null;
            //返却されたメッセージＩＤをもとに、ダイアログを画面中央にモーダル表示する。
            dialog = wizCL.createDialog(DialogConstants.BUTTON_KIND_OK, listGetResBO);
            dialog.showDialog();
        }


    }

    /**
     * <p>[概 要] フォーカス移動順序を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void setFocusControl() {
        // フォーカストラヴァーサルポリシーを生成
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        // 県域のコンボボックス
        order.addOrderComponent(getKenikiComboBox());
        // サービスセンタのコンボボックス
        order.addOrderComponent(getScComboBox());
        // ビル絞込み文字
        order.addOrderComponent(getBillmojiTextField());
        // フィルタのボタン
        order.addOrderComponent(getFiterButton());
        // ビルのテーブル
        order.addOrderComponent(getBillTable());
        // キャンセル
        order.addOrderComponent(wizCL.getCancelButton());
        // 戻るボタン
        order.addOrderComponent(wizCL.getPreviewButton());
        // 次へボタン
        order.addOrderComponent(wizCL.getNextButton());
        // 登録ボタン
        order.addOrderComponent(wizCL.getRegisterButton());
        wizCL.setFocusTraversalPolicy(order);
        // デフォルトフォーカス設定
        getKenikiComboBox().requestFocus();
    }
    /**
     * <p>[概 要] パネル表示の場合、ボタン選択可能を設定する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void dispPanel() {
        // title設定する
        // CW32-0495 SI修正開始
        // wizCL.getHead1Label().setText("簡易しきい値を設定するビルを持定して下さい");
        wizCL.getHead1Label().setText("簡易しきい値を設定するビルを特定して下さい");
        // CW32-0495 SI修正終了
        wizCL.getHead1Label().setForeground(ScreenColorConstants.CHAR_BASE);
        wizCL.getHead2Label().setText("");
        setFocusControl();
        // 初期表示時、県域コンボ設定する。
        if (getKenikiComboBox().getModel().getSize() == 0) {
            // 県域コンボリスト取得
            getEigyoComBoList();
        }
        chkPanel();
        initFlg = false;
    }
    /**
     * <p>[概 要] 画面持ち回りデータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return kanniThrhldWizCLBO を戻します。
     */
    protected KanniThrhldWizCLBO getKanniThrhldWizCLBO() {
        return ((KanniThrhldWizCL)wizCL).getKanniThrhldWizCLBO();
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
     * <p>[概 要] 「戻る」ボタン押下後、画面処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void previewActionPerfomced() {
        getKanniThrhldWizCLBO().setTransitionEvent(false);
    }
}

/*
 * $Log: KanniThrhldWizBillSetupPanel.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
