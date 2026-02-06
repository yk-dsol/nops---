package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.kannithrhldwiz;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

import javax.swing.ComboBoxModel;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JScrollPane;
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
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
import jp.co.ntt_f.ops.client.base.util.SingleKanaNoinputPlainDocument;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.common.AbstractWizPanel;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.common.AbstractWizardFrame;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.common.OperatorfirstactionsupportTable;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComComboListGetReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComComboListGetResBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComFloorComboBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComSetubiGokiListBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComSotignComboBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComSotisbtComboBO;

/**
 * <p>[概 要] 設備・号器の特定画面の画面実装</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] </p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/12/18 v3_2-35 新規</p>
 * <p>[履 歴] 2008/03/27 CW32-0409 SI修正。</p>
 * <p>[履 歴] 2008/04/23 CW32-0482 SI修正。</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/18 胡　佳平  初版
 * @author 2008/03/27 胡　佳平  CW32-0409 SI修正
 * @author 2008/04/23 胡　佳平  CW32-0482 SI修正
 */
public class KanniThrhldWizSetubiGokiSetupPanel extends AbstractWizPanel {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KanniThrhldWizSetubiGokiSetupPanel.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";
    /**
     * フロアのラベルです。
     */
    protected BaseLabel floorLabel = null;
    /**
     * フロアのコンボボックスです。
     */
    protected BaseComboBox floorComboBox = null;
    /**
     * 設備群のラベルです。
     */
    protected BaseLabel setsubigunLabel = null;
    /**
     * 設備群のコンボボックスです。
     */
    protected BaseComboBox setsubigunComboBox = null;
    /**
     * 設備種別群のラベルです。
     */
    protected BaseLabel setsubibetsugunLabel = null;
    /**
     * 設備種別群のコンボボックスです。
     */
    protected BaseComboBox setsubibetsugunComboBox = null;
    /**
     * 設備絞込みのテキストフィールドです。
     */
    protected BaseTextField subishiborikomiTextField = null;
    /**
     * 設備号器のテーブルです。
     */
    protected OperatorfirstactionsupportTable setsubigoukiTable = null;
    /**
     * 設備号器のscrollパネルです。
     */
    protected JScrollPane setsubigoukiScrollPane = null;
    /**
     * 設備号器フィルタのボタンです。
     */
    protected BaseButton subigoukiFilterButton = null;
    /**
     * 設備号器のテキストフィールドです。
     */
    protected BaseTextField setsubigoukiTextField = null;

    /**
     * 設備・号器一覧リストです。
     */
    protected List setubiGokiList = null;
    /**
     * 絞り込み後設備・号器一覧リスト
     */
    private List shiboriSetubiGokiList = null;
    /**
     *  設備・号器一覧です。
     */
    protected OpeFstActSptComSetubiGokiListBO setubiGokiListBO = null;
    /**
     * コンボ・一覧リスト取得要求BO作成
     */
    private OpeFstActSptComComboListGetReqBO listGetReqBO = null;
    /**
     * 退避用ビルID
     */
    private String billId = null;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 最大化不可で、最小化を指定します。</p>
     * <p>[備 考] 対応業務専用のコンストラクタです。</p>
     * @param newWizCL　簡易しきい値作成ウィザード画面
     */
    public KanniThrhldWizSetubiGokiSetupPanel(AbstractWizardFrame newWizCL) {
        super(newWizCL);
        //画面実装
        initPanel();
        listGetReqBO = new OpeFstActSptComComboListGetReqBO();
    }
    /**
     * <p>[概 要] 画面実装を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void initPanel() {
        this.setBounds(200, 40, 6017, 540 - 180);
        this.setLayout(null);
        this.add(getJlfloor(), null);
        this.add(getFloorComboBox(), null);
        this.add(getJLsetsugun(), null);
        this.add(getSetsubigunComboBox(), null);
        BaseLabel temp = new BaseLabel("ここでのフロア・設備群・設備種別群は設備・号器を選択しやすくする為の絞込み情報です");
        temp.setBounds(206 + 24, 10, 500, 20);
        this.add(temp, null);
        this.add(getJlsetsubibetsugun(), null);
        this.add(getSetsubibetsugunComboBox(), null);
        temp = new BaseLabel("設備絞込み文字：");
        temp.setBounds(10, 85, 98, 20);
        this.add(temp, null);
        this.add(getSubishiborikomiTextField(), null);
        this.add(getSubigoukiFilterButton(), null);
        this.add(getSetsubigoukiScrollPane(), null);
        temp = new BaseLabel("設備・号器 (必須）：");
        temp.setBounds(10, 308, 123, 20);
        this.add(temp, null);
        this.add(getSetsubigoukiTextField(), null);
    }
    /**
     * <p>[概 要] 設備種別群のコンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseComboBox 設備種別群のコンボボックス
     */
    protected BaseComboBox getSetsubibetsugunComboBox() {
        if (setsubibetsugunComboBox == null) {
            setsubibetsugunComboBox = new BaseComboBox();
            setsubibetsugunComboBox.setBounds(106 + 24, 60, 325, 20);
            setsubibetsugunComboBox.setEnabled(false);
            setsubibetsugunComboBox.setMaximumRowCount(20);
        }
        return setsubibetsugunComboBox;
    }

    /**
     * <p>[概 要] 設備種別群のラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseLabel　設備種別群のラベル
     */
    protected BaseLabel getJlsetsubibetsugun() {
        if (setsubibetsugunLabel == null) {
            setsubibetsugunLabel = new BaseLabel("設備種別群：");
            setsubibetsugunLabel.setBounds(10, 60, 80, 20);

        }
        return setsubibetsugunLabel;
    }

    /**
     * <p>[概 要] 設備群のコンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備群のコンボボックス
     */
    protected BaseComboBox getSetsubigunComboBox() {
        if (setsubigunComboBox == null) {
            setsubigunComboBox = new BaseComboBox();
            setsubigunComboBox.setBounds(106 + 24, 35, 177, 20);
            setsubigunComboBox.setMaximumRowCount(20);
        }
        return setsubigunComboBox;
    }

    /**
     * <p>[概 要] 設備群のラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備群のラベル
     */
    protected BaseLabel getJLsetsugun() {
        if (setsubigunLabel == null) {
            setsubigunLabel = new BaseLabel("設備群：");
            setsubigunLabel.setBounds(10, 35, 60, 20);
        }
        return setsubigunLabel;
    }

    /**
     * <p>[概 要] フロアのコンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フロアのコンボボックス
     */
    protected BaseComboBox getFloorComboBox() {
        if (floorComboBox == null) {
            floorComboBox = new BaseComboBox();
            floorComboBox.setBounds(106 + 24, 10, 91, 20);
            floorComboBox.setMaximumRowCount(20);
        }
        return floorComboBox;
    }

    /**
     * <p>[概 要] フロアのラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseLabel フロアのラベル
     */
    protected BaseLabel getJlfloor() {
        if (floorLabel == null) {
            floorLabel = new BaseLabel("フロア：");
            floorLabel.setBounds(10, 10, 60, 20);
        }
        return floorLabel;
    }
    /**
     * <p>[概 要] 設備号器のテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseTextField 設備号器のテキストフィールド;
     */
    protected BaseTextField getSetsubigoukiTextField() {
        if (setsubigoukiTextField == null) {
            setsubigoukiTextField = new BaseTextField();
            setsubigoukiTextField.setBounds(130, 308, 405, 20);
            setsubigoukiTextField.setLimitLen(66, false);
            setsubigoukiTextField.setEditable(false);
        }
        return setsubigoukiTextField;
    }


    /**
     * <p>[概 要] フィルタのボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton フィルタのボタンです。
     */
    protected BaseButton getSubigoukiFilterButton() {
        if (subigoukiFilterButton == null) {
            subigoukiFilterButton = new BaseButton("フィルタ");
            subigoukiFilterButton.setBounds(480 + 24, 83, 100, 25);
            subigoukiFilterButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent newE) {
                    filterSubigouki();
                }
            });
        }
        return subigoukiFilterButton;
    }



    /**
     * <p>[概 要] フィルタのボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Component フィルタのボタン
     */
    protected JScrollPane getSetsubigoukiScrollPane() {
        if (setsubigoukiScrollPane == null) {
            setsubigoukiScrollPane = new JScrollPane();
            setsubigoukiScrollPane.setBounds(10, 115, 426, 183);
            setsubigoukiScrollPane.setViewportView(getSetsubigoukiTable());
            setsubigoukiScrollPane.getViewport().setBackground(Color.GRAY);
            setsubigoukiScrollPane.setBackground(BaseColorConstants.BACK_WIDGETS);
            setsubigoukiScrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
            setsubigoukiScrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        }
        return setsubigoukiScrollPane;
    }


    /**
     * <p>[概 要] 設備号器のテーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseTable 設備号器のテーブル
     */
    protected OperatorfirstactionsupportTable getSetsubigoukiTable() {
        if (setsubigoukiTable == null) {
            String[] columnNames = {"設備・号器"};
            DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);

            setsubigoukiTable = new OperatorfirstactionsupportTable(tableModel);
            TableColumnModel tcm = setsubigoukiTable.getColumnModel();
            tcm.getColumn(0).setMinWidth(405);
            tcm.getColumn(0).setMaxWidth(405);

            // テーブルのモデル取得
            ListSelectionModel setsubigoukiListSelectionModel = setsubigoukiTable.getSelectionModel();
            SetsubigoukiSelectionListener listener = new SetsubigoukiSelectionListener();
            //モデルの内容変更事件追加
            setsubigoukiListSelectionModel.addListSelectionListener(listener);

        }
        return setsubigoukiTable;
    }

    /**
     * <p>[概 要] 設備絞込みのテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。 </p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseTextField 設備絞込みのテキストフィールド
     */
    protected BaseTextField getSubishiborikomiTextField() {
        if (subishiborikomiTextField == null) {
            subishiborikomiTextField = new BaseTextField();
            subishiborikomiTextField.setBounds(106 + 24, 85, 369, 20);
            subishiborikomiTextField.setDocument(new SingleKanaNoinputPlainDocument(60, false));
        }
        return subishiborikomiTextField;
    }
    /**
     * <p>[概 要] コンボボックス内容変更処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     */
    protected final class SetsubigoukiListDataListener implements ListDataListener {

        /**
         * <p>[概 要] コンボボックス選択更新処理。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newE マウスイベント
         */
        public void contentsChanged(ListDataEvent newE) {
            // フロアのコンボボックスを更新するの場合
            if (newE.getSource().equals(getFloorComboBox().getModel())) {
                filterSubigouki();
            }
            // 設備群のコンボボックスを更新するの場合
            if (newE.getSource().equals(getSetsubigunComboBox().getModel())) {
                // 空白選択以外の場合
                if (!getSetsubigunComboBox().getSelectedCode().equals("")) {
                    String setsubigunCD = getSetsubigunComboBox().getSelectedCode();
                    // コンボ・一覧リスト取得要求BO作成
                    listGetReqBO = new OpeFstActSptComComboListGetReqBO();
                    // 要求種別   １：コンボリスト取得を設定
                    listGetReqBO.setReqSbt(OpeFstActSptComComboListGetReqBO.REQSBT_COMBOGET);
                    // コンボリスト種別   ５：設備種別群コンボリストを設定
                    int []comboSbtList = new int[1];
                    comboSbtList[0] = OpeFstActSptComComboListGetReqBO.COMBOSBT_SOTISBT;
                    listGetReqBO.setComboSbt(comboSbtList);
                    // 一覧リスト種別   NULL：なし
                    listGetReqBO.setListSbt(null);
                    //選択OPC
                    listGetReqBO.setSelectOpcSbtCd(getKanniThrhldWizCLBO().getSelectOpcSbtCd());
                    listGetReqBO.setOpcSbtCd(getKanniThrhldWizCLBO().getSelectOpcSbtCd());
                    // 装置群CD
                    int sotignCd = Integer.valueOf(setsubigunCD).intValue();
                    listGetReqBO.setSotignCd(sotignCd);
                    listGetReqBO.setMessageId("BM0206");
                    sendMessage(listGetReqBO);
                    filterSubigouki();
                } else {
                    getSetsubibetsugunComboBox().setModel(new DefaultComboBoxModel());
                    getSetsubibetsugunComboBox().setEnabled(false);
                    filterSubigouki();
                }
            }
            // 設備種別群のコンボボックスを更新するの場合
            if (newE.getSource().equals(getSetsubibetsugunComboBox().getModel())) {
                filterSubigouki();
            }
            // フロアのコンボボックスを更新するの場合
            if (newE.getSource().equals(getFloorComboBox().getModel())) {
                filterSubigouki();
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
    protected final class SetsubigoukiSelectionListener implements ListSelectionListener {

        /**
         * <p>[概 要] テキストフィール内容更新処理。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newE マウスイベント
         */
        public void valueChanged(ListSelectionEvent newE) {
            // 選択番号取得する
            int index = setsubigoukiTable.getSelectedRow();
            if (index != -1) {
                setubiGokiListBO = (OpeFstActSptComSetubiGokiListBO) shiboriSetubiGokiList.get(index);
                // 選択内容取得する。
                String setsubigoukNm = setsubigoukiTable.getValueAt(index, 0)
                    .toString();
                // 内容設定する。
                getSetsubigoukiTextField().setText(setsubigoukNm);
                // 画面の入力情報を画面持ち回りデータに設定する
                setCarryData();
                chkPanel();
            }
        }
    }
    /**
     * <p>[概 要] フロアのコンボボックスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorList サービスセンタのコンボボックス
     */
    public void setFloorList(List newFloorList) {
        // コンボの内容
        Vector comVector = new Vector();
        // コンボボックスアイテム
        BaseComboBoxItem item = null;
        // フロアＣＤです。
        String floorCd = null;
        // フロア名称です。
        String floorNm = null;
        //コンボボックスのモデルです。
        ComboBoxModel cbm = null;
        // 先頭に空白行
        item = new BaseComboBoxItem("", "");
        comVector.add(item);
        for (int i = 0; newFloorList != null && i < newFloorList.size(); i++) {
            OpeFstActSptComFloorComboBO comboBO = (OpeFstActSptComFloorComboBO) newFloorList
                    .get(i);
            floorCd = String.valueOf(comboBO.getFloorCd());
            floorNm = comboBO.getFloorNm();
            item = new BaseComboBoxItem(floorNm, floorCd);
            comVector.add(item);
        }
        cbm = new DefaultComboBoxModel(comVector);
        SetsubigoukiListDataListener listener = new SetsubigoukiListDataListener();
        cbm.addListDataListener(listener);
        getFloorComboBox().setModel(cbm);
    }
    /**
     * <p>[概 要] 設備群のコンボボックスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorList 設備群のコンボボックス
     */
    public void setSotignList(List newFloorList) {
        //コンボの内容
        Vector comVector = new Vector();
        //コンボボックスアイテム
        BaseComboBoxItem item = null;
         // 装置群ＣＤです。
        String sotignCD = null;
         // 装置群名称です。
        String sotignNm = null;
        // コンボボックスのモデルです。
        ComboBoxModel cbm = null;
        // 先頭に空白行
        item = new BaseComboBoxItem("", "");
        comVector.add(item);
        for (int i = 0; newFloorList != null && i < newFloorList.size(); i++) {
            OpeFstActSptComSotignComboBO comboBO = (OpeFstActSptComSotignComboBO) newFloorList
                    .get(i);
            sotignCD = String.valueOf(comboBO.getSotignCD());
            sotignNm = comboBO.getSotignNm();
            item = new BaseComboBoxItem(sotignNm, sotignCD);
            comVector.add(item);
        }
        cbm = new DefaultComboBoxModel(comVector);
        SetsubigoukiListDataListener listener = new SetsubigoukiListDataListener();
        cbm.addListDataListener(listener);
        getSetsubigunComboBox().setModel(cbm);
    }
    /**
     * <p>[概 要] 設備種別群のコンボボックスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotisbtList 設備種別群のコンボボックス
     */
    public void setSotisbtList(List newSotisbtList) {
        //コンボの内容
        Vector comVector = new Vector();
        //コンボボックスアイテム
        BaseComboBoxItem item = null;
        // 装置種別群ＣＤです。
        String sotisbtCD;
         // 装置種別群名称です。
        String sotisbtNm;
        // コンボボックスのモデルです。
        ComboBoxModel cbm = null;
        // 先頭に空白行
        item = new BaseComboBoxItem("", "");
        comVector.add(item);
        for (int i = 0; newSotisbtList != null && i < newSotisbtList.size(); i++) {
            OpeFstActSptComSotisbtComboBO comboBO = (OpeFstActSptComSotisbtComboBO) newSotisbtList
                    .get(i);
            sotisbtCD = String.valueOf(comboBO.getSotisbtCd());
            sotisbtNm = comboBO.getSotisbtNm();
            item = new BaseComboBoxItem(sotisbtNm, sotisbtCD);
            comVector.add(item);
        }
        cbm = new DefaultComboBoxModel(comVector);
        SetsubigoukiListDataListener listener = new SetsubigoukiListDataListener();
        cbm.addListDataListener(listener);
        getSetsubibetsugunComboBox().setModel(cbm);
        getSetsubibetsugunComboBox().setEnabled(true);
    }
    /**
     * <p>[概 要]  設備・号器一覧のテーブルを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetubiGokiList  設備・号器一覧リスト
     */
    public void setSetubiGokiList(List newSetubiGokiList) {
        getSetsubigoukiTable().delAllValue();
        DefaultTableModel tableModel = (DefaultTableModel) getSetsubigoukiTable().getModel();
        for (int i = 0; newSetubiGokiList != null && i < newSetubiGokiList.size(); i++) {
            StringBuffer setubiGoki = new StringBuffer();
            OpeFstActSptComSetubiGokiListBO setubiGokiBO = (OpeFstActSptComSetubiGokiListBO) newSetubiGokiList
                    .get(i);
            setubiGoki.append(setubiGokiBO.getDispSetubiGoki());
            Vector row = new Vector();
            row.add(setubiGoki.toString());
            tableModel.addRow(row);
        }
        tableModel.fireTableDataChanged();
        setubiGokiList = newSetubiGokiList;
        shiboriSetubiGokiList = newSetubiGokiList;
        // ビルIDの退避
        billId = listGetReqBO.getBillId();
    }
    /**
     * <p>[概 要] テーブルの内容をフィルタします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void filterSubigouki() {
        // 砂時計表示start
        startProcessData();
        // ビル絞り込みのテキストフィールドの内容取得
        String fiterString = getSubishiborikomiTextField().getText();
        // フロア
        String floor = null;
        // フロア選択フラグ
        boolean floorFlg = true;
        // 設備群ＣＤ
        String setsubigun = null;
        // 設備群ＣＤ選択フラグ
        boolean setsubigunFlg = true;
        // 設備種別群ＣＤ
        String subibetsugun = null;
        // 設備種別群ＣＤ選択フラグ
        boolean subibetsugunFlg = true;

        // 半角スペースを削除し
        fiterString = fiterString.replaceAll(" ", "");
        // 全角スペースを削除し
        fiterString = fiterString.replaceAll("　", "");
        // アルファベット小文字を大文字に、英数字半角を全角に変換
        fiterString = StringUtil.toFullWidthChar(fiterString);

        // フロア
        if ("".equals(getFloorComboBox().getSelectedCode())) {
            floorFlg = false;
        } else {
            floor = getFloorComboBox().getSelectedCode();
        }

        // 設備群ＣＤを取得する。
        if ("".equals(getSetsubigunComboBox().getSelectedCode())) {
            setsubigunFlg = false;
        } else {
            setsubigun = getSetsubigunComboBox().getSelectedCode();
        }
        // 設備種別群ＣＤを取得する。
        if (getSetsubibetsugunComboBox().getSelectedCode() == null
                || "".equals(getSetsubibetsugunComboBox().getSelectedCode())) {
            subibetsugunFlg = false;
        } else {
            subibetsugun = getSetsubibetsugunComboBox().getSelectedCode();
        }
        ArrayList newSetubiGokiList = new ArrayList();
        getSetsubigoukiTable().delAllValue();
        DefaultTableModel tableModel = (DefaultTableModel) getSetsubigoukiTable().getModel();

        for (int i = 0; i < setubiGokiList.size(); i++) {
            OpeFstActSptComSetubiGokiListBO setubiGokiBO = (OpeFstActSptComSetubiGokiListBO) setubiGokiList
            .get(i);
            StringBuffer setubiGoki = new StringBuffer();
            if (!setsubigunFlg || setsubigun.equals(String.valueOf(setubiGokiBO.getSotignCd()))) {
                if (!subibetsugunFlg || subibetsugun.equals(String.valueOf(setubiGokiBO.getSotisbtCd()))) {
                    if (!floorFlg || floor.equals(String.valueOf(setubiGokiBO.getFloorCd()))) {
                        if (fiterString.length() == 0) {
                            newSetubiGokiList.add(setubiGokiBO);
                            setubiGoki.append(setubiGokiBO.getDispSetubiGoki());
                            Vector row = new Vector();
                            row.add(setubiGoki.toString());
                            tableModel.addRow(row);
                        } else {
                            if (setubiGokiBO.getFilterSetubiGoki().indexOf(fiterString) != -1) {
                                newSetubiGokiList.add(setubiGokiBO);
                                setubiGoki.append(setubiGokiBO.getDispSetubiGoki());
                                Vector row = new Vector();
                                row.add(setubiGoki.toString());
                                tableModel.addRow(row);
                            }
                        }
                    }
               }
            }
        }
        shiboriSetubiGokiList = newSetubiGokiList;

        // 絞込みした結果をビルスプレッドシートに再表示する
        // getSetsubigoukiTable().setModel(tableModel);
        tableModel.fireTableDataChanged();

        if (shiboriSetubiGokiList.size() == 0) {
            getSetsubigoukiTable().setEnabled(false);
        } else {
            getSetsubigoukiTable().setEnabled(true);
        }
        // 砂時計表示end
        endProcessData();
    }
    /**
     * <p>[概 要] 「次へ」ボタン押下時、画面処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void nextBtnActionPerfomced() {
        getKanniThrhldWizCLBO().setTransitionEvent(true);
    }
    /**
     * <p>[概 要] 画面の入力情報を画面持ち回りデータに設定する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void setCarryData() {
        // フロア
        String floor = setubiGokiListBO.getFloorNm();
        // 監視装置ＩＤ
        String sotiID = setubiGokiListBO.getSotiID();
        // 監視装置名称（共有＋個別）
        String sotNm = setubiGokiListBO.getSotNm();
        // 号器
        int goki = setubiGokiListBO.getGoki();

        getKanniThrhldWizCLBO().setFloorNm(floor);

        getKanniThrhldWizCLBO().getEnData().setSotiId(sotiID);

        getKanniThrhldWizCLBO().setSotNm(sotNm);

        getKanniThrhldWizCLBO().setGoKi(goki);
    }
    /**
     * <p>[概 要] パネル表示の場合、ボタン選択可能を設定する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void dispPanel() {
        // title設定する

        // CW32-0409 SI修正開始
        // wizCL.getHead1Label().setText("簡易しきい値を設定する設備・号器を特定下さい");
        wizCL.getHead1Label().setText("簡易しきい値を設定する設備・号器を特定して下さい");
        // CW32-0409 SI修正終了

        wizCL.getHead1Label().setForeground(ScreenColorConstants.CHAR_BASE);
        wizCL.getHead2Label().setText("");
        setFocusControl();
        // 画面持ち回りデータのビルＩＤと変更前ビルＩＤが異なる、かつ、遷移イベントが次への場合
        if (getSetsubigunComboBox().getModel().getSize() != 0) {
            if (!getKanniThrhldWizCLBO().getEnData().getBillId().equals(billId)
                    && getKanniThrhldWizCLBO().isTransitionEvent()) {

                // CW32-0482 SI削除開始
                //// 設置フロアコンボボックス 選択を解除し、空白表示
                // getFloorComboBox().setModel(new DefaultComboBoxModel());
                //// 設備群コンボボックス 選択を解除し、空白表示
                // getSetsubigunComboBox().setModel(new DefaultComboBoxModel());
                //// 設備種別群コンボボックス 選択を解除し、空白表示（設備群コンボ選択時に再取得）
                // getSetsubibetsugunComboBox().setModel(new DefaultComboBoxModel());
                //// 設備名絞込み文字
                // getSubishiborikomiTextField().setText("");
                //// 設備・号器
                // getSetsubigoukiTextField().setText("");
                //// 画面持ち回りデータ
                //// 設備種別群コンボリスト
                // getKanniThrhldWizCLBO().setSotisbtComboList(null);
                //// 設備・号器
                // getKanniThrhldWizCLBO().setGoKi(NullValueConstants.INT_NULL);
                // CW32-0482 SI削除終了

                // フロアコンボリストと設備群コンボリスト取得する。
                initSetubiGokiList();
            }
        } else {
            // フロアコンボリストと設備群コンボリスト取得する。
            initSetubiGokiList();
        }
        initFlg = false;
        chkPanel();
    }
    /**
     * <p>[概 要] 「戻る」ボタン押下後、画面処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void previewActionPerfomced() {
        getKanniThrhldWizCLBO().setTransitionEvent(false);
    }
    /**
     * <p>[概 要] フォーカス移動順序を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void setFocusControl() {
        // フォーカストラヴァーサルポリシーを生成
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        // フロアのコンボボックス
        order.addOrderComponent(getFloorComboBox());
        // 設備群のコンボボックス
        order.addOrderComponent(getSetsubigunComboBox());
        // 設備種別群のコンボボックス
        order.addOrderComponent(getSetsubibetsugunComboBox());
        // 設備絞込みのテキストフィールド
        order.addOrderComponent(getSubishiborikomiTextField());
        // フィルタのボタン
        order.addOrderComponent(getSubigoukiFilterButton());
        // 設備号器のテーブル
        order.addOrderComponent(getSetsubigoukiTable());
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
        getFloorComboBox().requestFocus();
    }
    /**
     * <p>[概 要] ボタンを選択可能を設定。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void chkPanel() {
        // chkFlgです。
        boolean chkFlg = true;
        // 設備号器
        String setsubigouki;

        // 設備号器
        setsubigouki = getSetsubigoukiTextField().getText();
        if (setsubigouki == null || setsubigouki.length() == 0) {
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
     * <p>[概 要] コンボ・一覧リスト取得後、画面実装。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResMessage コンボ・一覧リスト取得結果BO
     */
    public void recieveMessage(AbstractCsMessage newResMessage) {
        OpeFstActSptComComboListGetResBO listGetResBO = (OpeFstActSptComComboListGetResBO) newResMessage;
        // コンボリスト種別
        int []comboSbtList = listGetResBO.getComboSbt();
        //処理結果正常の場合
        if (OpeFstActSptComComboListGetResBO.PROCRESULT_OK == listGetResBO.getProcResult()) {

            // CW32-0482 SI追加開始
            // 画面持ち回りデータのビルＩＤと変更前ビルＩＤが異なる場合
            if (getSetsubigunComboBox().getModel().getSize() != 0
                    && !getKanniThrhldWizCLBO().getEnData().getBillId().equals(billId)) {
                // 設置フロアコンボボックス 選択を解除し、空白表示
                getFloorComboBox().setModel(new DefaultComboBoxModel());
                // 設備群コンボボックス 選択を解除し、空白表示
                getSetsubigunComboBox().setModel(new DefaultComboBoxModel());
                // 設備種別群コンボボックス 選択を解除し、空白表示（設備群コンボ選択時に再取得）
                getSetsubibetsugunComboBox().setModel(new DefaultComboBoxModel());
                // 設備種別群コンボボックス非活性
                getSetsubibetsugunComboBox().setEnabled(false);
                // 設備名絞込み文字
                getSubishiborikomiTextField().setText("");
                // 設備・号器
                getSetsubigoukiTextField().setText("");
                // ボタンの選択可能を設定
                chkPanel();
            }
            // CW32-0482 SI追加終了

            for (int i = 0; comboSbtList != null && i < comboSbtList.length; i++) {
                // フロア
                if (comboSbtList[i] == OpeFstActSptComComboListGetReqBO.COMBOSBT_FLOOR) {
                    List floorList = listGetResBO.getFloorComboList();
                    setFloorList(floorList);
                }
                // 設備群
                if (comboSbtList[i] == OpeFstActSptComComboListGetReqBO.COMBOSBT_SOTIGN) {
                    List sotignList = listGetResBO.getSotignComboList();
                    setSotignList(sotignList);
                }
                // 設備種別群
                if (comboSbtList[i] == OpeFstActSptComComboListGetReqBO.COMBOSBT_SOTISBT) {
                    List sotisbtList = listGetResBO.getSothisbtComboList();
                    setSotisbtList(sotisbtList);
                }
            }
            // 一覧リスト種別
            int []listSbt = listGetResBO.getListSbt();
            for (int i = 0; listSbt != null && i < listSbt.length; i++) {
                // 設備・号器一覧リスト
                if (listSbt[i] == OpeFstActSptComComboListGetReqBO.LISTSBT_SETUBIGOKI) {
                    List setubiGokiTableList = listGetResBO.getSetubiGokiList();
                    setSetubiGokiList(setubiGokiTableList);
                    filterSubigouki();
                }
            }
        } else {
            wizCL.setDialogType(AbstractWizardFrame.DIALOG_DO_NOTHING);
            for (int i = 0; comboSbtList != null && i < comboSbtList.length; i++) {
                if (comboSbtList[i] == OpeFstActSptComComboListGetReqBO.COMBOSBT_FLOOR) {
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
     * <p>[概 要] 端末送信処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResMessage CS間メッセージ
     */
    protected void sendMessage(AbstractCsMessage newResMessage) {
        ((KanniThrhldWizCL)wizCL).sendMessage(newResMessage);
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
     * <p>[概 要] 「設備・号器」画面に遷移することにより起動されるを実行します。フロアコンボリストと設備群コンボリスト取得</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void initSetubiGokiList() {
        // コンボ・一覧リスト取得要求BO作成
         listGetReqBO = new OpeFstActSptComComboListGetReqBO();
        // 要求種別   ３：コンボ＋一覧リスト取得を設定
        listGetReqBO.setReqSbt(OpeFstActSptComComboListGetReqBO.REQSBT_COMBO_LISTGET);
        // コンボリスト種別 ３：フロアコンボリスト
        //                  ４：設備群コンボリスト（新規・初回表示時のみ）を設定
        int []comboSbtList = new int[2];
        comboSbtList[0] = OpeFstActSptComComboListGetReqBO.COMBOSBT_FLOOR;
        comboSbtList[1] = OpeFstActSptComComboListGetReqBO.COMBOSBT_SOTIGN;
        listGetReqBO.setComboSbt(comboSbtList);
        //一覧リスト種別    ２：設備・号器一覧リスト
        int []listSbt = new int[1];
        listSbt[0] = OpeFstActSptComComboListGetReqBO.LISTSBT_SETUBIGOKI;
        listGetReqBO.setListSbt(listSbt);

        // 選択OPC
        listGetReqBO.setSelectOpcSbtCd(getKanniThrhldWizCLBO().getSelectOpcSbtCd());
        listGetReqBO.setOpcSbtCd(getKanniThrhldWizCLBO().getSelectOpcSbtCd());
        // ビルID
        String billid = getKanniThrhldWizCLBO().getEnData().getBillId();
        listGetReqBO.setBillId(billid);

        listGetReqBO.setMessageId("BM0206");
        // DB処理
        sendMessage(listGetReqBO);
    }
}

/*
 * $Log: KanniThrhldWizSetubiGokiSetupPanel.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
