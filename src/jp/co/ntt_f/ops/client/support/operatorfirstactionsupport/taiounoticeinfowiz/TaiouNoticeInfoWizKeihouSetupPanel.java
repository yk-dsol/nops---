package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.taiounoticeinfowiz;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

import javax.swing.BorderFactory;
import javax.swing.ComboBoxModel;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ListSelectionModel;
import javax.swing.ScrollPaneConstants;
import javax.swing.border.TitledBorder;
import javax.swing.event.ListDataEvent;
import javax.swing.event.ListDataListener;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumnModel;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCheckBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBoxItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseScrollPane;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
import jp.co.ntt_f.ops.client.base.util.SingleKanaNoinputPlainDocument;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.common.AbstractWizPanel;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.common.OperatorfirstactionsupportTable;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.taiounoticeinfowiz.base.AbstractTaiouNoticeInfoWizCL;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.taiounoticeinfowiz.base.ColorCellRenderer;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.taiounoticeinfowiz.base.IGetSecondReqMessage;
// CW32-0442 SI追加開始
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
//CW32-0442 SI追加終了
import jp.co.ntt_f.ops.common.constants.TaioBunruiNoticeInfoCondFlgConstants;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComComboListGetReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComComboListGetResBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComKeihoSbtListBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComKeihouNaiyoListBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.taiounoticeinfowiz.TaiouNoticeInfoWizReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.taiounoticeinfowiz.TaiouNoticeInfoWizResBO;
/**
 * <p>[概 要] 警報特定画面のパネルです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/03 v3_2-35 新規</p>
 * <p>[履 歴] 2008/04/04 CW32-0442 SI修正</p>
 * <p>[履 歴] 2008/04/11 CW32-0457 SI修正</p>
 * <p>[履 歴] 2008/04/14 CW32-0475 SI修正</p>
 * <p>[履 歴] 2008/04/18 CW32-0481 SI修正</p>
 * <p>[履 歴] 2008/04/22 CW32-0488 SI修正</p>
 * <p>[履 歴] 2008/04/22 CW32-0487 SI修正</p>
 * <p>[履 歴] 2008/04/23 CW32-0482 SI修正</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/03 尹 星晋 初版
 * @author 2008/04/04 胡 佳平 CW32-0442 SI修正
 * @author 2008/04/11 胡 佳平 CW32-0457 SI修正
 * @author 2008/04/14 胡 佳平 CW32-0475 SI修正
 * @author 2008/04/18 胡 佳平 CW32-0481 SI修正
 * @author 2008/04/22 胡 佳平 CW32-0488 SI修正
 * @author 2008/04/22 胡 佳平 CW32-0487 SI修正
 * @author 2008/04/23 胡 佳平 CW32-0482 SI修正
 */
public class TaiouNoticeInfoWizKeihouSetupPanel extends AbstractWizPanel implements ItemListener, IGetSecondReqMessage {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TaiouNoticeInfoWizKeihouSetupPanel.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";
    /**
     * 機能IDに画面IDを設定します。
     */
    static final String FUNCTION_ID = "M020208";
    /**
     * 画面名称です。
     */
    static final String FUNCTION_NAME = "警報特定";
    /**
     * ボックス部分のパネルです。
     */
    private BasePanel boxPanel = null;
    /**
     * 警報内容のテーブルです。
     */
    private OperatorfirstactionsupportTable keihouTable = null;
    /**
     * アラームを設定する警報内容のテーブルです。
     */
    private OperatorfirstactionsupportTable almKeihouTable = null;
    /**
     * 追加のボタンです。
     */
    private BaseButton addButton = null;
    /**
     * 削除のボタンです。
     */
    private BaseButton delButton = null;
    /**
     * 警報種別ののコンボボックスです。
     */
    private BaseComboBox keihousbtComboBox = null;
    /**
     * 地気の警報内容のチェックボックスです。
     */
    private BaseCheckBox chikiCheckBox = null;
    /**
     *　二次のチェックボックスです。。
     */
    private BaseCheckBox niCheckBox = null;
    /**
     * 時間しきい値の警報内容ののコンボボックスです。
     */
    private BaseCheckBox tmCheckBox = null;
    /**
     * 一次ののチェックボックスです。
     */
    private BaseCheckBox itiCheckBox = null;
    /**
     * 計測しきい値の警報内容のチェックボックスです。
     */
    private BaseCheckBox keisokuCheckBox = null;
    /**
     * 上限のチェックボックスです。
     */
    private BaseCheckBox upCheckBox = null;
    /**
     * 下限ののチェックボックスです。
     */
    private BaseCheckBox downCheckBox = null;
    /**
     * マクロの警報内容のチェックボックスです。
     */
    private BaseCheckBox macroCheckBox = null;
    /**
     * 警報内容絞込み文字のテキストフィールドです。
     */
    private BaseTextField keihouTextField = null;
    /**
     * フィルタのボタンです。
     */
    private BaseButton filterButton = null;
    /**
     * 警報内容テーブルを付くパネルです。
     */
    private BaseScrollPane keihouScrollPane = null;
    /**
     * アラームを設定する警報内容テーブルを付くパンネールです。
     */
    private BaseScrollPane almKeihouScrollPane = null;
    /**
     * 警報内容一覧リストです。
     */
    private List keihouList = null;
    /**
     * 設定警報内容一覧リストです。
     */
    private List setAlmkeihouList = null;
    /**
     * 絞り込み後ビル一覧リストです。
     */
    private List shiborikeihouList = null;
    /**
     * コンボ・一覧リスト要求ＢＯです。
     */
    private OpeFstActSptComComboListGetReqBO listGetReqBO = null;
    /**
     * 初期表示flagです。
     */
    protected boolean initFlg = true;
    // CW32-0475 SI追加開始
    /**
     * コンボ・一覧取得したビルIDです。
     */
    private String listGetBillId = null;
    /**
     * コンボ・一覧取得した装置IDです。
     */
    private String listGetSotiId = null;
    // CW32-0475 SI追加終了
    // CW32-0482 SI追加開始
    /**
     * コンボ・一覧取得した条件区分です。
     */
    private int listGetJokenKbn = NullValueConstants.INT_NULL;
    // CW32-0482 SI追加終了
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 最大化不可で、最小化を指定します。</p>
     * <p>[備 考] 対応業務専用のコンストラクタです。</p>
     * @param newWizCL 対応分類・アラーム作成ウィザード画面
     */
    public TaiouNoticeInfoWizKeihouSetupPanel(AbstractTaiouNoticeInfoWizCL newWizCL) {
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

        BaseLabel temp = new BaseLabel();
        temp = new BaseLabel("警報内容絞込み文字：");
        temp.setBounds(10, 10, 120, 20);
        this.add(temp, null);
        this.add(getKeihouTextField());
        this.add(getFilterButton());

        this.add(getTitleBox());

        temp = new BaseLabel("警報種別：");
        temp.setBounds(10, 105, 80, 20);
        this.add(temp, null);

        this.add(getKeihousbtComboBox());

        this.add(getKeihouScrollPane());

        this.add(getAddButton());
        this.add(getDelButton());

        this.add(getAlmKeihouScrollPane());

        temp = new BaseLabel("※警報種別や警報内容だけで追加することができます。両方設定することもできます");
        temp.setBounds(10, 330, 800, 20);
        this.add(temp, null);

    }
    /**
     * <p>[概 要] 警報内容絞込み文字のテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容絞込み文字のテキストフィールド;
     */
    private BaseTextField getKeihouTextField() {
        if (keihouTextField == null) {
            keihouTextField = new BaseTextField();
            keihouTextField.setBounds(130, 10, 195, 20);
            keihouTextField.setLimitLen(30, false);
            keihouTextField.setDocument(new SingleKanaNoinputPlainDocument(30, false));
        }
        return keihouTextField;
    }
    /**
     * <p>[概 要] フィルタのボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フィルタのボタンです。
     */
    private BaseButton getFilterButton() {
        if (filterButton == null) {
            filterButton = new BaseButton("フィルタ");
            filterButton.setBounds(330, 8, 110, 25);
            filterButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent newE) {
                    executeFiterKeihou();
                }
            });
        }
        return filterButton;
    }    /**
     * <p>[概 要] 削除のボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 削除のボタンです。
     */
    private BaseButton getDelButton() {

        if (delButton == null) {
               delButton = new BaseButton("削除");
               delButton.setBounds(237, 280, 58, 25);
               delButton.setEnabled(false);
               delButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {

                    //アラームを設定する警報内容テーブルのデータモデルを取得
                    DefaultTableModel tableModel = (DefaultTableModel) getAlmKeihouTable().getModel();

                    //選択されたアラームを設定する警報内容
                    int selectRow = getAlmKeihouTable().getSelectedRow();

                    //アラームを設定する警報内容削除
                    tableModel.removeRow(selectRow);
                    //設定警報内容一覧リスト
                    setAlmkeihouList.remove(selectRow);

                    tableModel.fireTableDataChanged();

                    //削除ボタン選択可能状態
                    delButton.setEnabled(false);

                    //現用チェックエラー赤色表示設定
                    getGenyoLine();
                    chkPanel();
                }
            });
       }
       return delButton;
    }
    /**
     * <p>[概 要] 追加のボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 追加のボタンです。
     */
    private BaseButton getAddButton() {
         if (addButton == null) {
               addButton = new BaseButton("追加");
               addButton.setBounds(237, 155, 58, 25);
               addButton.setEnabled(false);
               addButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {

                    if (chkAddButton()) {
                        //選択番号取得
                        int index = getKeihouTable().getSelectedRow();
                        OpeFstActSptComKeihouNaiyoListBO selectKeihouList
                                    = new OpeFstActSptComKeihouNaiyoListBO();

                        if (index > 0) {
                            //選択警報内容取得
                            selectKeihouList = (OpeFstActSptComKeihouNaiyoListBO) shiborikeihouList.get(index);
                        } else {
                            //警報種別ＣＤ
                            selectKeihouList.setKeihousbtCd(
                                    TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOUSBT_CDW);
                            //警報内容ＣＤ
                            selectKeihouList.setKeihouCd(TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOU_CDW);
                            //警報識別ＣＤ
                            selectKeihouList.setKeihouSibtCd(
                                    TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHO_SIBT_CDW);
                            //警報識別詳細ＣＤ
                            selectKeihouList.setKeihouSistCd(
                                    TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHO_SIST_CDW);
                        }
                        //警報種別取得
                        OpeFstActSptComKeihoSbtListBO selectKeihouCombo = new OpeFstActSptComKeihoSbtListBO();

                        if (getKeihousbtComboBox().getSelectedIndex() > 0) {
                            selectKeihouCombo.setKeihousbtCd(
                                    Integer.parseInt(getKeihousbtComboBox().getSelectedCode()));
                            selectKeihouCombo.setKeihousbtNm(getKeihousbtComboBox().getSelectedItem().toString());
                        } else {
                            selectKeihouCombo.setKeihousbtCd(
                                    TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOUSBT_CDW);
                            selectKeihouCombo.setKeihousbtNm("");
                        }

                        //アラームを設定する警報内容テーブルに追加
                        addAlmKeihouTable(selectKeihouCombo, selectKeihouList);

                        //選択状態解除
                        getKeihouTable().getSelectionModel().clearSelection();

                        chkPanel();
                    }
                }
            });
       }
       return addButton;
    }
    /**
     * <p>[概 要] 警報種別のコンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別のコンボボックス
     */
    private BaseComboBox getKeihousbtComboBox() {
        if (keihousbtComboBox == null) {
            keihousbtComboBox = new BaseComboBox();
            keihousbtComboBox.setBounds(70, 105, 100, 20);
            keihousbtComboBox.setMaximumRowCount(20);
        }
        return keihousbtComboBox;
    }
    /**
     * <p>[概 要] 警報内容のテーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルのScrollパネル
     */
    private BaseScrollPane getKeihouScrollPane() {
        if (keihouScrollPane == null) {
            keihouScrollPane = new BaseScrollPane();
            keihouScrollPane.setBounds(10, 135, 207, 183);
            keihouScrollPane.setViewportView(getKeihouTable());
            keihouScrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
            keihouScrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
            keihouScrollPane.setBackground(BaseColorConstants.BACK_WIDGETS);
            keihouScrollPane.getViewport().setBackground(ScreenColorConstants.BACK_TABLE_AREA);
        }
        return keihouScrollPane;
    }
    /**
     * <p>[概 要] 設定する警報内容のテーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定する警報内容のScrollパネル
     */
    private BaseScrollPane getAlmKeihouScrollPane() {
        if (almKeihouScrollPane == null) {
            almKeihouScrollPane = new BaseScrollPane();
            almKeihouScrollPane.setBounds(315, 135, 267, 183);
            almKeihouScrollPane.setViewportView((getAlmKeihouTable()));
            almKeihouScrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
            almKeihouScrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
            almKeihouScrollPane.setBackground(BaseColorConstants.BACK_WIDGETS);
            almKeihouScrollPane.getViewport().setBackground(ScreenColorConstants.BACK_TABLE_AREA);
        }
        return almKeihouScrollPane;
    }
    /**
     * 警報種別と警報内容で選択された値を形式を変更して追加します。
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param combo　警報種別
     * @param naiyou　選択された警報内容
     */
    private void addAlmKeihouTable(OpeFstActSptComKeihoSbtListBO combo, OpeFstActSptComKeihouNaiyoListBO naiyou) {

        OpeFstActSptComKeihouNaiyoListBO updateNaiyou = new OpeFstActSptComKeihouNaiyoListBO();
        //警報種別ＣＤ
        updateNaiyou.setKeihousbtCd(naiyou.getKeihousbtCd());
        //警報内容ＣＤ
        updateNaiyou.setKeihouCd(naiyou.getKeihouCd());
        //警報識別ＣＤ
        updateNaiyou.setKeihouSibtCd(naiyou.getKeihouSibtCd());
        //警報識別詳細ＣＤ
        updateNaiyou.setKeihouSistCd(naiyou.getKeihouSistCd());

        //コンボボックスの警報種別名称
        String var1 = combo.getKeihousbtNm();
        //警報内容の名称
        String var2 = naiyou.getKeihouNm();

        //警報種別＋警報内容
        if (combo.getKeihousbtCd() == TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOUSBT_CDW) {
            var1 = "";
        }
        var1 = StringUtil.rightPadding(var1, " ", 10);

        if (naiyou.getKeihouCd() == TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOU_CDW) {
            var2 = "";
        }

        //アラームを設定する警報内容テーブルのデータモデルを取得
        DefaultTableModel tableModel = (DefaultTableModel) getAlmKeihouTable().getModel();

        //警報名称
        StringBuffer keihouNm = new StringBuffer();

        //警報種別名称
        keihouNm.append(var1);
        //警報内容の名称
        keihouNm.append(var2);

        Vector row = new Vector();
        row.add(keihouNm.toString());
        tableModel.addRow(row);

        tableModel.fireTableDataChanged();

        OpeFstActSptComKeihouNaiyoListBO newNaiyou = new OpeFstActSptComKeihouNaiyoListBO();

        //警報内容が追加された場合
        if (combo.getKeihousbtCd() == TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOU_CDW
                && updateNaiyou.getKeihouCd() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOU_CDW) {
            newNaiyou = updateNaiyou;
        //警報種別が追加された場合
        } else if (combo.getKeihousbtCd() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOU_CDW
                && updateNaiyou.getKeihouCd() == TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOU_CDW) {
            updateNaiyou.setKeihouNm(combo.getKeihousbtNm());
            updateNaiyou.setKeihousbtCd(combo.getKeihousbtCd());
            newNaiyou = updateNaiyou;

        //警報種別が追加された場合及び警報種別 + 警報内容が追加された場合
        } else {
            //警報種別ＣＤ
            updateNaiyou.setKeihousbtCd(combo.getKeihousbtCd());
            updateNaiyou.setKeihouNm(keihouNm.toString());
            newNaiyou = updateNaiyou;
        }

        //設定警報内容一覧リストで追加
        setAlmkeihouList.add(newNaiyou);
    }
    /**
     * <p>[概 要] ボックス部分のパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ボックス部分のパネル
     */
    private BasePanel getTitleBox() {
        if (boxPanel == null) {
            boxPanel = new BasePanel();
            boxPanel.setBounds(10, 35, 625, 65);
            boxPanel.setLayout(null);
            boxPanel.setBorder(BorderFactory.createTitledBorder(null, null,
                    TitledBorder.DEFAULT_JUSTIFICATION,
                    TitledBorder.DEFAULT_POSITION));

            BasePanel[] temp = new BasePanel[6];
            temp[0] = new BasePanel();
            temp[0].setBounds(195, 25, 1, 25);
            temp[0].setBackground(new Color(0, 0, 0));
            boxPanel.add(temp[0], null);
            temp[1] = new BasePanel();
            temp[1].setBounds(195, 32, 6, 1);
            temp[1].setBackground(new Color(0, 0, 0));
            boxPanel.add(temp[1], null);
            temp[2] = new BasePanel();
            temp[2].setBounds(195, 50, 6, 1);
            temp[2].setBackground(new Color(0, 0, 0));
            boxPanel.add(temp[2], null);
            temp[3] = new BasePanel();
            temp[3].setBounds(415, 25, 1, 25);
            temp[3].setBackground(new Color(0, 0, 0));
            boxPanel.add(temp[3], null);
            temp[4] = new BasePanel();
            temp[4].setBounds(415, 32, 6, 1);
            temp[4].setBackground(new Color(0, 0, 0));
            boxPanel.add(temp[4], null);
            temp[5] = new BasePanel();
            temp[5].setBounds(415, 50, 6, 1);
            temp[5].setBackground(new Color(0, 0, 0));
            boxPanel.add(temp[5], null);

            boxPanel.add(getChikiCheckBox());
            boxPanel.add(getTmCheckBox());
            boxPanel.add(getKeisokuCheckBox());
            boxPanel.add(getMacroCheckBox());
            boxPanel.add(getItiCheckBox());
            boxPanel.add(getNiCheckBox());
            boxPanel.add(getUpCheckBox());
            boxPanel.add(getDownCheckBox());
        }

        return boxPanel;
    }
    /**
     * <p>[概 要] 地気の警報内容のチェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 地気の警報内容のチェックボックス
     */
    private BaseCheckBox getChikiCheckBox() {
        if (chikiCheckBox == null) {
            chikiCheckBox = new BaseCheckBox("地気の警報内容を表示する");
            chikiCheckBox.setBounds(5, 5, 180, 20);
            chikiCheckBox.setSelected(true);
            chikiCheckBox.addItemListener(this);
        }
        return chikiCheckBox;
    }
    /**
     * <p>[概 要] マクロの警報内容のチェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return マクロの警報内容のチェックボックス
     */
    private BaseCheckBox getMacroCheckBox() {
        if (macroCheckBox == null) {
            macroCheckBox = new BaseCheckBox("マクロの警報内容を表示する");
            macroCheckBox.setBounds(5, 30, 190, 20);
            macroCheckBox.addItemListener(this);
        }
        return macroCheckBox;
    }
    /**
     * <p>[概 要] 時間しきい値の警報内容のチェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値の警報内容のチェックボックス
     */
    private BaseCheckBox getTmCheckBox() {
       if (tmCheckBox == null) {
        tmCheckBox = new BaseCheckBox("時間しきい値の警報内容を表示する");
        tmCheckBox.setBounds(185, 5, 220, 20);

        tmCheckBox.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent e) {

                if (e.getStateChange() == ItemEvent.SELECTED) {
                    itiCheckBox.setEnabled(true);
                    niCheckBox.setEnabled(true);
                } else {
                    itiCheckBox.setEnabled(false);
                    niCheckBox.setEnabled(false);
                }
                executeFiterKeihou();
            }
        });
       }

       return tmCheckBox;

    }
    /**
     * <p>[概 要] 一次のチェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 一次のチェックボックス
     */
    private BaseCheckBox getItiCheckBox() {
        if (itiCheckBox == null) {
            itiCheckBox = new BaseCheckBox("一次");
            itiCheckBox.setBounds(200, 23, 50, 20);
            itiCheckBox.setSelected(true);
            itiCheckBox.setEnabled(false);
            itiCheckBox.addItemListener(this);
        }
        return itiCheckBox;
    }
    /**
     * <p>[概 要] 二次のチェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 二次のチェックボックス
     */
    private BaseCheckBox getNiCheckBox() {
       if (niCheckBox == null) {
            niCheckBox = new BaseCheckBox("二次");
            niCheckBox.setBounds(200, 40, 50, 20);
            niCheckBox.setSelected(true);
            niCheckBox.setEnabled(false);
            niCheckBox.addItemListener(this);
        }
       return niCheckBox;
    }
    /**
     * <p>[概 要] 計測しきい値警報内容のチェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測しきい値警報内容のチェックボックス
     */
    private BaseCheckBox getKeisokuCheckBox() {
       if (keisokuCheckBox == null) {
        keisokuCheckBox = new BaseCheckBox("計測しきい値の警報内容を表示する");
        keisokuCheckBox.setBounds(405, 5, 217, 20);

        keisokuCheckBox.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent e) {
                if (e.getStateChange() == ItemEvent.SELECTED) {
                    upCheckBox.setEnabled(true);
                    downCheckBox.setEnabled(true);
                } else {
                    upCheckBox.setEnabled(false);
                    downCheckBox.setEnabled(false);
                }
                executeFiterKeihou();
            }
        });
       }
       return keisokuCheckBox;
    }
    /**
     * <p>[概 要] 上限のチェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 上限のチェックボックス
     */
    private BaseCheckBox getUpCheckBox() {
        if (upCheckBox == null) {
            upCheckBox = new BaseCheckBox("上限");
            upCheckBox.setBounds(420, 23, 50, 20);
            upCheckBox.setSelected(true);
            upCheckBox.setEnabled(false);
            upCheckBox.addItemListener(this);
        }
        return upCheckBox;
    }
    /**
     * <p>[概 要] 下限のチェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 下限のチェックボックス
     */
    private BaseCheckBox getDownCheckBox() {
        if (downCheckBox == null) {
            downCheckBox = new BaseCheckBox("下限");
            downCheckBox.setBounds(420, 40, 50, 20);
            downCheckBox.setSelected(true);
            downCheckBox.setEnabled(false);
            downCheckBox.addItemListener(this);
        }
        return downCheckBox;
    }
    /**
     * <p>[概 要] 警報内容のテーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容のテーブル
     */
    private OperatorfirstactionsupportTable getKeihouTable() {
        if (keihouTable == null) {

            String[] columnNames = {"警報内容"};
            DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);

            keihouTable = new OperatorfirstactionsupportTable(tableModel);
            TableColumnModel col = keihouTable.getColumnModel();
            col.getColumn(0).setMinWidth(186);
            col.getColumn(0).setMaxWidth(186);

            keihouTable.setFocusable(true);

            //モデル取得
            ListSelectionModel keohouListSelectionModel = keihouTable.getSelectionModel();
            KeihouListSelectionListener listener = new KeihouListSelectionListener();
            //モデルの内容変更事件追加
            keohouListSelectionModel.addListSelectionListener(listener);
            }

            return keihouTable;
    }
    /**
     * <p>[概 要] チェックボックスが変更するたびにフィルタ処理をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e チェックボックス変更イベント
     */
    public void itemStateChanged(ItemEvent e) {
        executeFiterKeihou();
    }
    /**
     * <p>[概 要] 警報設定画面項目チェックをします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必須入力項目が全で入力済の場合、「次へ」ボタンを選択可能状態にする</p>
     * <p>        必須入力項目がいずれか未入力の場合、「次へ」ぼたんを選択不可能にする</p>
     */
    protected void chkPanel() {
        //chkFlgです。
        boolean chkFlg = true;
        // 設定する警報内容一覧の件数
        int almKehouCount = almKeihouTable.getRowCount();

        // 設定する警報内容一覧が０件の場合
        if (almKehouCount == 0) {
            chkFlg = false;
            getAlmKeihouTable().setEnabled(false);
        } else {
            getAlmKeihouTable().setEnabled(true);

            //現用フラグ
            boolean genyoFlg;

            //警報内容リスト
            OpeFstActSptComKeihouNaiyoListBO almListBO = new OpeFstActSptComKeihouNaiyoListBO();

            for (int i = 0; i < setAlmkeihouList.size(); i++) {

                almListBO = new OpeFstActSptComKeihouNaiyoListBO();

                //警報内容リストを取得
                almListBO = (OpeFstActSptComKeihouNaiyoListBO) setAlmkeihouList.get(i);

                genyoFlg = almListBO.getGenyoFlg();

                if (!genyoFlg) {
                    chkFlg = false;
                    break;
                }
            }
        }

        //「次へ」ボタン設定する。
        if (!chkFlg) {
            wizCL.disableNextButton();
        } else {
            wizCL.enableNextButton();
        }
        //「戻る」は選択可能を設定
        wizCL.enablePreviewButton();
        //「登録」は選択不可能設定
        wizCL.disableRegisterButton();
    }
    /**
     * <p>[概 要] 警報種別コンボボックスを選択、または警報を追加した後、追加ボタン有効・無効を判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 追加可能有無
     */
    private boolean chkAddButton() {
        //警報内容、警報種別ＣＤ初期値
        int selectKeihouCd = TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOU_CDW;
        int selectKeihouSbtCd = TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOUSBT_CDW;
        int selectKeihouSibtCd = TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHO_SIBT_CDW;
        int selectKeihouSistCd = TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHO_SIST_CDW;

        //警報内容スプレッドシートで選択されているリストが設定警報内容リストに存在しない場合追加ボタン選択可能
        int compareKeihouCd = 0;
        int compareKeihouSbtCd = 0;
        int compareKeihouSibtCd = 0;
        int compareKeihouSistCd = 0;

        if (getKeihouTable().getSelectedRow() > 0  || getKeihousbtComboBox().getSelectedIndex() != 0) {

            if (getKeihouTable().getSelectedRow() > 0) {
                //選択番号取得
                int index = getKeihouTable().getSelectedRow();

                //選択リストを取得、一行ではない場合
                OpeFstActSptComKeihouNaiyoListBO selectKeihouList
                = (OpeFstActSptComKeihouNaiyoListBO) shiborikeihouList.get(index);

                selectKeihouCd = selectKeihouList.getKeihouCd();
                selectKeihouSibtCd = selectKeihouList.getKeihouSibtCd();
                selectKeihouSistCd = selectKeihouList.getKeihouSistCd();
            }

            //選択コンボボックスのＣＤを取得
            if (getKeihousbtComboBox().getSelectedIndex() != 0) {
                selectKeihouSbtCd = Integer.parseInt(getKeihousbtComboBox().getSelectedCode());
            }

            for (int i = 0; i < setAlmkeihouList.size(); i++) {
                OpeFstActSptComKeihouNaiyoListBO comparekeihou
                                = (OpeFstActSptComKeihouNaiyoListBO) setAlmkeihouList.get(i);
                compareKeihouCd = comparekeihou.getKeihouCd();
                compareKeihouSbtCd = comparekeihou.getKeihousbtCd();
                compareKeihouSibtCd = comparekeihou.getKeihouSibtCd();
                compareKeihouSistCd = comparekeihou.getKeihouSistCd();

                if (selectKeihouCd == compareKeihouCd && selectKeihouSbtCd == compareKeihouSbtCd
                        && selectKeihouSibtCd == compareKeihouSibtCd && selectKeihouSistCd == compareKeihouSistCd) {
                    return false;
                }
            }
            return true;

        //警報内容と警報種別とも（選択しない）でない場合追加ボタン不可状態設定
        } else {
            return false;
        }
    }
    /**
     * <p>[概 要] 設定する警報内容のテーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  設定する警報内容のテーブル
     */
    private OperatorfirstactionsupportTable getAlmKeihouTable() {

        if (almKeihouTable == null) {
            // CW32-0481 SI修正開始
            // String[] columnName = {"アラームを設定する警報内容(必須)"};
            // タイトルは起動元により「対応分類／アラーム」で異なるため
            // 初期値は空文字としておく。画面表示時に設定する
            String[] columnName = {""};
            // CW32-0481 SI修正終了

            DefaultTableModel tableModel = new DefaultTableModel(columnName, 0);
            almKeihouTable = new OperatorfirstactionsupportTable(tableModel);

            TableColumnModel col = almKeihouTable.getColumnModel();
            col.getColumn(0).setMinWidth(246);
            col.getColumn(0).setMaxWidth(246);

            almKeihouTable.setFocusable(true);

            //モデル取得
            ListSelectionModel almListSelectionModel = almKeihouTable.getSelectionModel();
            AlmListSelectionListener listener = new AlmListSelectionListener();
            //モデルの内容変更事件追加
            almListSelectionModel.addListSelectionListener(listener);

        }
        return almKeihouTable;
    }
    /**
     * <p>[概 要] フォーカス移動順序を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setFocusControl() {

        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();

        // 「警報内容絞込み文字」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(keihouTextField);
        // 「【フィルタ】ボタン」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(filterButton);
        // 「地気チェックボックス」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(chikiCheckBox);
        // 「マクロチェックボックス」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(macroCheckBox);
        // 「時間しきい値チェックボックス」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(tmCheckBox);
        // 「一次チェックボックス」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(itiCheckBox);
        // 「二次チェックボックス」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(niCheckBox);
        // 「計測しきい値チェックボックス」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(keisokuCheckBox);
        // 「上限チェックボックス」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(upCheckBox);
        // 「下限チェックボックス」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(downCheckBox);
        // 「警報種別コンボボックス」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(keihousbtComboBox);
        // 「警報内容スプレッドシート」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(keihouTable);
        // 「【追加】ボタン」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(addButton);
        // 「【削除】ボタン」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(delButton);
        // 「警報内容スプレッドシート」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(almKeihouTable);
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
        keihouTextField.requestFocus();
    }
    /**
     * <p>[概 要] 「警報特定画面」画面に遷移することにより起動されるを実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void callRequest() {

        //対応分類作成ウィザード要求BOです.
        TaiouNoticeInfoWizReqBO taiouSysAlmWizReqBO = new TaiouNoticeInfoWizReqBO();

        //起動元種別
        taiouSysAlmWizReqBO.setStartUpSbt(getTaiouSysAlmWizCLBO().getStartUpSbt());

        //要求種別
        taiouSysAlmWizReqBO.setReqSbt(4); //4：現用チェック

        //チェック種別
        taiouSysAlmWizReqBO.setChkSbt(4); //4：警報を設定

        //選択ＯＰＣ
        taiouSysAlmWizReqBO.setSelectOpcSbtCd(getTaiouSysAlmWizCLBO().getSelectOpcSbtCd());
        taiouSysAlmWizReqBO.setOpcSbtCd(getTaiouSysAlmWizCLBO().getSelectOpcSbtCd());

        //ビルID、または装置ID設定
        if (getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenKbn()
                == TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_BILL) { //条件区分がビルの場合、ビルIDを設定
            taiouSysAlmWizReqBO.getKeyData().setBillIdw(getTaiouSysAlmWizCLBO().getTaioualmBO().getBillIdw());
        } else if (getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenKbn()
                == TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_SOTI) { //条件区分が装置の場合、装置IDを設定
            taiouSysAlmWizReqBO.getKeyData().setSotiIdw(getTaiouSysAlmWizCLBO().getTaioualmBO().getSotiIdw());
        }

        //条件区分
        taiouSysAlmWizReqBO.getKeyData().setJokenKbn((getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenKbn()));

        //警報内容一覧
        List klist = getTaiouSysAlmWizCLBO().getSetupKeihouList();
        taiouSysAlmWizReqBO.setSetupKeihouList(klist);

        taiouSysAlmWizReqBO.setMessageId("BM0201");

        sendMessage(this, taiouSysAlmWizReqBO);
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

        // レスポンス設定警報リストを持ち回りデータに設定
        // 正常、または、現用チェックエラー時以外は、設定しない（サーバエラー時制御のため）
        if (resBO.getProcResult() == TaiouNoticeInfoWizResBO.PROCRESULT_OK
                || resBO.getProcResult() == TaiouNoticeInfoWizResBO.PROC_RESULT_GENYOCHKERR) {
            getTaiouSysAlmWizCLBO().setSetupKeihouList(resBO.getSetupKeihouList());
        }

        //コンボ・一覧リスト取得要求BO作成
        listGetReqBO = new OpeFstActSptComComboListGetReqBO();

        // 要求種別   3：コンボ・リスト取得取得を設定
        listGetReqBO.setReqSbt(OpeFstActSptComComboListGetReqBO.REQSBT_COMBO_LISTGET);

        // コンボリスト種別   8：警報種別コンボリスト取得を設定
        int []comboSbtList = new int[1];
        comboSbtList[0] = OpeFstActSptComComboListGetReqBO.COMBOSBT_KEIHOUSBT;
        listGetReqBO.setComboSbt(comboSbtList);

        // 一覧リスト種別
        int []listSbt = new int[1];
        if (getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenKbn()
                == TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_COMMON) {
            listSbt[0] = OpeFstActSptComComboListGetReqBO.LISTSBT_KEIHOU_COM; // 4：警報（共通)リストを設定
        } else if (getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenKbn()
                == TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_BILL) {
            listSbt[0] = OpeFstActSptComComboListGetReqBO.LISTSBT_KEIHOU_BILL; //5：警報（ビル)リストを設定
        } else if (getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenKbn()
                == TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_SOTI) {
            listSbt[0] = OpeFstActSptComComboListGetReqBO.LISTSBT_KEIHOU_SOTI; //6：警報（装置)リストを設定
        }
        listGetReqBO.setListSbt(listSbt);

        //選択OPC
        listGetReqBO.setSelectOpcSbtCd(getTaiouSysAlmWizCLBO().getSelectOpcSbtCd());
        listGetReqBO.setOpcSbtCd(getTaiouSysAlmWizCLBO().getSelectOpcSbtCd());

        if (listSbt[0] == OpeFstActSptComComboListGetReqBO.LISTSBT_KEIHOU_BILL) {
            //ビルID          5：警報（ビル)の場合
            String billid = String.valueOf(getTaiouSysAlmWizCLBO().getTaioualmBO().getBillIdw());
            listGetReqBO.setBillId(billid);
        } else if (listSbt[0] == OpeFstActSptComComboListGetReqBO.LISTSBT_KEIHOU_SOTI) {
            //監視装置ＩＤ    6：警報（装置)の場合
            String sotid = String.valueOf(getTaiouSysAlmWizCLBO().getTaioualmBO().getSotiIdw());
            listGetReqBO.setSotiId(sotid);
        }

        // DB処理
        listGetReqBO.setMessageId("BM0203");

        return listGetReqBO;

    }
    /**
     * <p>[概 要] 「警報特定画面」画面に遷移することにより起動されるを実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void getKeihouList() {

        // コンボ・一覧リスト取得要求BO作成
        listGetReqBO = new OpeFstActSptComComboListGetReqBO();

        // 要求種別   3：コンボ・リスト取得取得を設定
        listGetReqBO.setReqSbt(OpeFstActSptComComboListGetReqBO.REQSBT_COMBO_LISTGET);

        // コンボリスト種別   8：警報種別コンボリスト取得を設定
        int []comboSbtList = new int[1];
        comboSbtList[0] = OpeFstActSptComComboListGetReqBO.COMBOSBT_KEIHOUSBT;
        listGetReqBO.setComboSbt(comboSbtList);

        // 一覧リスト種別
        int []listSbt = new int[1];
        if (getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenKbn()
                == TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_COMMON) {
            listSbt[0] = OpeFstActSptComComboListGetReqBO.LISTSBT_KEIHOU_COM; // 4：警報（共通)リストを設定
        } else if (getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenKbn()
                == TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_BILL) {
            listSbt[0] = OpeFstActSptComComboListGetReqBO.LISTSBT_KEIHOU_BILL; //5：警報（ビル)リストを設定
        } else if (getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenKbn()
                == TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_SOTI) {
            listSbt[0] = OpeFstActSptComComboListGetReqBO.LISTSBT_KEIHOU_SOTI; //6：警報（装置)リストを設定
        }
        listGetReqBO.setListSbt(listSbt);

        //選択OPC
        listGetReqBO.setSelectOpcSbtCd(getTaiouSysAlmWizCLBO().getSelectOpcSbtCd());
        listGetReqBO.setOpcSbtCd(getTaiouSysAlmWizCLBO().getSelectOpcSbtCd());

        if (listSbt[0] == OpeFstActSptComComboListGetReqBO.LISTSBT_KEIHOU_BILL) {
            //ビルID          5：警報（ビル)の場合
            String billid = String.valueOf(getTaiouSysAlmWizCLBO().getTaioualmBO().getBillIdw());
            listGetReqBO.setBillId(billid);
        } else if (listSbt[0] == OpeFstActSptComComboListGetReqBO.LISTSBT_KEIHOU_SOTI) {
            //監視装置ＩＤ    6：警報（装置)の場合
            String sotid = String.valueOf(getTaiouSysAlmWizCLBO().getTaioualmBO().getSotiIdw());
            listGetReqBO.setSotiId(sotid);
        }

        listGetReqBO.setMessageId("BM0203");
        sendMessage(listGetReqBO);
    }
    /**
     * <p>[概 要] 警報種別コンボボックスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihousbtList 警報種別リストの情報
     */
    private void setKeihouSbtComBoBox(List newKeihousbtList) {

        //コンボの内容
        Vector comVector = new Vector();
        //コンボボックスアイテム
        BaseComboBoxItem item = null;
        // 警報種別ＣＤです。
        String keihouSbtCd = null;
        //警報種別名称です。
        String keihouSbtNm = null;

        //コンボボックスのモデルです。
        ComboBoxModel cbm = null;
        // 先頭に空白行
        item = new BaseComboBoxItem("(選択しない)",
                String.valueOf(TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOUSBT_CDW));
        comVector.add(item);
        for (int i = 0; i < newKeihousbtList.size(); i++) {
            OpeFstActSptComKeihoSbtListBO listBO
                    = (OpeFstActSptComKeihoSbtListBO) newKeihousbtList.get(i);

            keihouSbtCd = String.valueOf(listBO.getKeihousbtCd());
            keihouSbtNm = listBO.getKeihousbtNm();
            item = new BaseComboBoxItem(keihouSbtNm, keihouSbtCd);
            comVector.add(item);
        }
        KeihouDataListener listener = new KeihouDataListener();
        cbm = new DefaultComboBoxModel(comVector);
        cbm.addListDataListener(listener);

        getKeihousbtComboBox().setModel(cbm);

    }
    /**
     * <p>[概 要] ビル一覧のテーブルを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouList ビル一覧リスト
     */
    private void setKeihouList(List newKeihouList) {
        getKeihouTable().delAllValue();
        DefaultTableModel tableModel = (DefaultTableModel) getKeihouTable().getModel();

        Vector firstRow = new Vector();
        firstRow.add("(選択しない)");
        firstRow.add(null);
        tableModel.addRow(firstRow);

        List newKeihouNaiyo = new ArrayList();

        newKeihouNaiyo.add(firstRow);

        for (int i = 0; i < newKeihouList.size(); i++) {

            //警報名称
            StringBuffer keihouNm = new StringBuffer();

            OpeFstActSptComKeihouNaiyoListBO keihouBO
                        = (OpeFstActSptComKeihouNaiyoListBO) newKeihouList.get(i);

            newKeihouNaiyo.add(keihouBO);
            keihouNm.append(keihouBO.getKeihouNm());

            Vector row = new Vector();

            row.add(keihouNm.toString());
            tableModel.addRow(row);
        }
        tableModel.fireTableDataChanged();

        //警報内容一覧情報設定
        keihouList = newKeihouNaiyo;
        shiborikeihouList = newKeihouNaiyo;
    }

    /**
     * <p>[概 要] テーブルの内容をフィルタします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void executeFiterKeihou() {

        //操作を無効とし、マウスカーソルを砂時計表示start
        startProcessData();

        //地気チェックボックスの条件
        boolean chikiChk = false;

        //マクロチェックボックスの条件
        boolean macroChk = false;

        // CW32-0488 SI削除開始
        ////時間しきい値チェックボックスの条件
        // boolean tmChk = false;
        // CW32-0488 SI削除終了

        // 一次チェックボックスの条件
        boolean itiChk = false;
        // 二次チェックボックスの条件
        boolean niChk = false;

        // CW32-0488 SI削除開始
        ////計測しきい値チェックボックスの条件
        // boolean keisokuChk = false;
        // CW32-0488 SI削除終了

        //上限チェックボックスの条件
        boolean upChk = false;
        //下限チェックボックスの条件
        boolean downChk = false;

        //警報内容絞り込みの条件
        String fiterString;

        //地気チェックボックスの条件追加
        if (getChikiCheckBox().isSelected()) {
            chikiChk = true;
        }
        //マクロチェックボックスの条件追加
        if (getMacroCheckBox().isSelected()) {
            macroChk = true;
        }
        //時間しきい値チェックボックスの条件追加
        if (getTmCheckBox().isSelected()) {
            // CW32-0488 SI削除開始
            // tmChk = true;
            // CW32-0488 SI削除終了
            //一次チェックボックスの条件追加
            if (getItiCheckBox().isSelected()) {
                itiChk = true;
            }
            //二次チェックボックスの条件追加
            if (getNiCheckBox().isSelected()) {
                niChk = true;
            }
        }
        //計測しきい値チェックボックスの条件追加
        if (getKeisokuCheckBox().isSelected()) {
            // CW32-0488 SI削除開始
            // keisokuChk = true;
            // CW32-0488 SI削除終了
            //上限チェックボックスの条件追加
            if (getUpCheckBox().isSelected()) {
                upChk = true;
            }
            //下限チェックボックスの条件追加
            if (getDownCheckBox().isSelected()) {
                downChk = true;
            }
        }

        //警報内容絞り込みの条件
        if (getKeihouTextField().getText() != null) {
            fiterString = getKeihouTextField().getText();
        } else {
            fiterString = "";
        }

        //半角スペースを削除し
        fiterString = fiterString.replaceAll(" ", "");
        //全角スペースを削除し
        fiterString = fiterString.replaceAll("　", "");
        //アルファベット小文字を大文字に、英数字半角を全角に変換
        fiterString = StringUtil.toFullWidthChar(fiterString);

        //テーブル設定
        getKeihouTable().delAllValue();
        DefaultTableModel tableModel = (DefaultTableModel) getKeihouTable().getModel();

        Vector firstRow = new Vector();
        firstRow.add("(選択しない)");
        firstRow.add(null);
        tableModel.addRow(firstRow);

        List newKeihouList = new ArrayList();

        for (int i = 0; i < keihouList.size(); i++) {

            OpeFstActSptComKeihouNaiyoListBO keihouBO = new OpeFstActSptComKeihouNaiyoListBO();
            // CW32-0442 SI削除開始
            //// 警報名称
            // StringBuffer keihouNm = new StringBuffer();
            // CW32-0442 SI削除終了
            if (i == 0) {
                newKeihouList.add(keihouList.get(i));
            } else {
                keihouBO = (OpeFstActSptComKeihouNaiyoListBO) keihouList.get(i);

                // CW32-0442 SI修正開始
                //if (!chikiChk && !macroChk && !tmChk && !itiChk && !niChk && !keisokuChk
                //        && !keisokuChk && !upChk && !downChk && fiterString.length() == 0) {
                //    newKeihouList.add(keihouBO);
                //    keihouNm.append(keihouBO.getKeihouNm());
                //    Vector row = new Vector();
                //    row.add(keihouNm.toString());
                //    tableModel.addRow(row);
                //
                //} else if (chikiChk && chiki == keihouBO.getKeihouSibtCd()
                //        || macroChk && macro == keihouBO.getKeihouSibtCd()
                //        || tmChk && tm == keihouBO.getKeihouSibtCd() && !itiChk && !niChk
                //        || itiChk && iti == keihouBO.getKeihouSistCd()
                //        || niChk && ni == keihouBO.getKeihouSistCd()
                //        || keisokuChk && keisoku == keihouBO.getKeihouSibtCd() && !upChk && !downChk
                //        || upChk && up == keihouBO.getKeihouSistCd()
                //        || downChk && down == keihouBO.getKeihouSistCd()
                //        || fiterString.length() > 0) {
                // CW32-0488 SI修正開始
                //// (チェックボックス全てチェックなし)
                //// または、(チェックボックスチェックあり、かつ、警報識別CD、警報識別詳細CDが一致している)場合
                //if ((!chikiChk && !macroChk && !tmChk && !itiChk && !niChk && !keisokuChk && !upChk && !downChk)
                //        || ((chikiChk && KeihoSibtCdConstants.CHANGE_GROUND == keihouBO.getKeihouSibtCd())
                //            || (macroChk && KeihoSibtCdConstants.MACRO == keihouBO.getKeihouSibtCd())
                //            || (tmChk && KeihoSibtCdConstants.TIME_THRESHOLD == keihouBO.getKeihouSibtCd()
                //                    && !itiChk && !niChk)
                //            || (itiChk && KeihoSistCdConstants.TIME_THRHID1 == keihouBO.getKeihouSistCd()
                //                    && KeihoSibtCdConstants.TIME_THRESHOLD == keihouBO.getKeihouSibtCd())
                //            || (niChk && KeihoSistCdConstants.TIME_THRHID2 == keihouBO.getKeihouSistCd()
                //                    && KeihoSibtCdConstants.TIME_THRESHOLD == keihouBO.getKeihouSibtCd())
                //            || (keisokuChk && KeihoSibtCdConstants.MEAS_THRESHOLD == keihouBO.getKeihouSibtCd()
                //                    && !upChk && !downChk)
                //            || (upChk && KeihoSistCdConstants.MONITOR_MAX == keihouBO.getKeihouSistCd()
                //                    && KeihoSibtCdConstants.MEAS_THRESHOLD == keihouBO.getKeihouSibtCd())
                //            || (downChk && KeihoSistCdConstants.MONITOR_MIN == keihouBO.getKeihouSistCd()
                //                    && KeihoSibtCdConstants.MEAS_THRESHOLD == keihouBO.getKeihouSibtCd()))) {
                // CW32-0442 SI修正終了
                // (チェックボックスチェックあり、かつ、警報識別CD、警報識別詳細CDが一致している)場合
                if (((chikiChk && KeihoSibtCdConstants.CHANGE_GROUND == keihouBO.getKeihouSibtCd())
                            || (macroChk && KeihoSibtCdConstants.MACRO == keihouBO.getKeihouSibtCd())
                            || (itiChk && KeihoSistCdConstants.TIME_THRHID1 == keihouBO.getKeihouSistCd()
                                    && KeihoSibtCdConstants.TIME_THRESHOLD == keihouBO.getKeihouSibtCd())
                            || (niChk && KeihoSistCdConstants.TIME_THRHID2 == keihouBO.getKeihouSistCd()
                                    && KeihoSibtCdConstants.TIME_THRESHOLD == keihouBO.getKeihouSibtCd())
                            || (upChk && KeihoSistCdConstants.MONITOR_MAX == keihouBO.getKeihouSistCd()
                                    && KeihoSibtCdConstants.MEAS_THRESHOLD == keihouBO.getKeihouSibtCd())
                            || (downChk && KeihoSistCdConstants.MONITOR_MIN == keihouBO.getKeihouSistCd()
                                    && KeihoSibtCdConstants.MEAS_THRESHOLD == keihouBO.getKeihouSibtCd()))) {
                // CW32-0488 SI修正終了
                    // 絞込み文字なしの場合
                    if (fiterString.length() == 0) {
                        // 警報一覧テーブルに設定
                        newKeihouList.add(keihouBO);
                        // CW32-0442 SI削除開始
                        // keihouNm.append(keihouBO.getKeihouNm());
                        // CW32-0442 SI削除終了
                        Vector row = new Vector();
                        // CW32-0442 SI削除開始
                        // row.add(keihouNm.toString());
                        row.add(keihouBO.getKeihouNm());
                        // CW32-0442 SI修正終了
                        tableModel.addRow(row);
                    // 絞込み文字ありの場合
                    } else {
                        // 絞込み文字と中間一致している場合
                        if (keihouBO.getKeihouNmSearch().indexOf(fiterString) != -1) {
                            // 警報一覧テーブルに設定
                            newKeihouList.add(keihouBO);
                            // CW32-0442 SI削除開始
                            // keihouNm.append(keihouBO.getKeihouNm());
                            // CW32-0442 SI削除終了
                            Vector row = new Vector();
                            // CW32-0442 SI削除開始
                            // row.add(keihouNm.toString());
                            row.add(keihouBO.getKeihouNm());
                            // CW32-0442 SI修正終了
                            tableModel.addRow(row);
                        }
                    }
                }
            }

        }
        //絞込みした結果をビルスプレッドシートに再表示する
        tableModel.fireTableDataChanged();

        shiborikeihouList = newKeihouList;

        //砂時計表示end
        endProcessData();
    }
    /**
     * <p>[概 要] コンボボックス内容変更処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     */
    protected final class KeihouDataListener implements ListDataListener {
        /**
         * <p>[概 要] コンボボックス内容更新処理。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newE マウスイベント
         */
        public void contentsChanged(ListDataEvent newE) {

            if (newE.getSource().equals(getKeihousbtComboBox().getModel())) {

                //警報内容と警報種別とも（選択しない）でない場合追加ボタン不可状態設定
                if (getKeihousbtComboBox().getSelectedIndex() == 0
                         && getKeihouTable().getSelectedRow() < 1) {
                    addButton.setEnabled(false);
                } else {
                    addButton.setEnabled(true);
                }

                //条件区分が共通の場合
                if (getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenKbn()
                        == TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_COMMON) {
                    //フィルタ処理
                    executeFiterKeihou();

                } else {
                    //画面項目、画面持ち回りデータを元にコンボ・一覧取得要求パラメータを設定する。
                    //コンボ・一覧リスト取得要求BO作成
                    listGetReqBO = new OpeFstActSptComComboListGetReqBO();
                    //要求種別       ２：一覧リスト取得を設定
                    listGetReqBO.setReqSbt(2);

                    //コンボリスト種別 NULLを設定
                    listGetReqBO.setComboSbt(null);

                    //一覧リスト種別
                    int []listSbt = new int[1];
                    //画面持ち回りデータの条件区分がビルの場合
                    if (getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenKbn() == 1) {
                        listSbt[0] = OpeFstActSptComComboListGetReqBO.LISTSBT_KEIHOU_BILL; //５：警報（ビル)リストを設定
                    //画面持ち回りデータの条件区分が装置の場合
                    } else if (getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenKbn() == 2) {
                        listSbt[0] = OpeFstActSptComComboListGetReqBO.LISTSBT_KEIHOU_SOTI; //６：警報（装置)リストを設定
                    }
                    listGetReqBO.setListSbt(listSbt);

                    //選択OPC
                    listGetReqBO.setSelectOpcSbtCd(getTaiouSysAlmWizCLBO().getSelectOpcSbtCd());
                    listGetReqBO.setOpcSbtCd(getTaiouSysAlmWizCLBO().getSelectOpcSbtCd());

                    if (listSbt[0] == OpeFstActSptComComboListGetReqBO.LISTSBT_KEIHOU_BILL) {
                        //ビルID          5：警報（ビル)の場合
                        String billid = String.valueOf(getTaiouSysAlmWizCLBO().getTaioualmBO().getBillIdw());
                        listGetReqBO.setBillId(billid);
                    } else if (listSbt[0] == OpeFstActSptComComboListGetReqBO.LISTSBT_KEIHOU_SOTI) {
                        //監視装置ＩＤ    6：警報（装置)の場合
                        String sotid = String.valueOf(getTaiouSysAlmWizCLBO().getTaioualmBO().getSotiIdw());
                        listGetReqBO.setSotiId(sotid);
                    }

                    if (listSbt[0] == OpeFstActSptComComboListGetReqBO.LISTSBT_KEIHOU_BILL
                                                || listSbt[0] == OpeFstActSptComComboListGetReqBO.LISTSBT_KEIHOU_SOTI) {
                        //警報種別ＣＤ    5：警報（ビル)の場合
                        //                6：警報（装置)の場合
                        int keihouSbtCd = Integer.parseInt(getKeihousbtComboBox().getSelectedCode());
                        listGetReqBO.getKeyEnData().setKeihousbtCdw(keihouSbtCd);
                    }
                    listGetReqBO.setMessageId("BM0203");
                    sendMessage(listGetReqBO);
                }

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
     * <p>[概 要] 警報内容のテーブル内容変更処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     */
    protected final class KeihouListSelectionListener implements ListSelectionListener {

        /**
         * <p>[概 要] テキストフィール内容更新処理。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newE マウスイベント
         */
        public void valueChanged(ListSelectionEvent newE) {

            //選択番号取得
            int index = getKeihouTable().getSelectedRow();

            if (index > 0) {
                addButton.setEnabled(true);
            } else {
                if (getKeihousbtComboBox().getSelectedCode().equals(
                        String.valueOf(TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOUSBT_CDW))) {
                    addButton.setEnabled(false);
                }
            }
        }
    }
    /**
     * <p>[概 要] アラーム設定警報内容のテーブル内容変更処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     */
    protected final class AlmListSelectionListener implements ListSelectionListener {

        /**
         * <p>[概 要] テキストフィール内容更新処理。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newE マウスイベント
         */
        public void valueChanged(ListSelectionEvent newE) {
            if (getAlmKeihouTable().getSelectedRow() < 0) {
                delButton.setEnabled(false);
            } else {
                delButton.setEnabled(true);
            }
            chkPanel();
        }
    }

    /**
     * <p>[概 要] 画面の入力情報を画面持ち回りデータに設定する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void setCarryData() {
        getTaiouSysAlmWizCLBO().setSetupKeihouList(setAlmkeihouList);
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
    * <p>[概 要] パネル表示の場合、ボタン選択可能を設定する。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    */
    public void dispPanel() {

        // 起動元が対応分類の場合
        if (getTaiouSysAlmWizCLBO().getStartUpSbt() == TaiouNoticeInfoWizCLBO.STARTUPSBT_TAIOUBUNRUI_ADD
                || getTaiouSysAlmWizCLBO().getStartUpSbt() == TaiouNoticeInfoWizCLBO.STARTUPSBT_TAIOUBUNRUI_CHANGE) {
            // ガイダンスを設定
            wizCL.getHead1Label().setText("対応分類を設定する警報を設定して下さい");
            // CW32-0481 SI追加開始
            //  設定する警報内容のテーブルのタイトル設定
            getAlmKeihouTable().getColumnModel().getColumn(0).setHeaderValue("対応分類を設定する警報内容(必須)");
            // CW32-0481 SI追加終了
        // 起動元がアラームの場合
        } else {
            // ガイダンス設定
            wizCL.getHead1Label().setText("アラームを設定する警報を設定して下さい");
            // CW32-0481 SI追加開始
            // 設定する警報内容のテーブルのタイトル設定
            getAlmKeihouTable().getColumnModel().getColumn(0).setHeaderValue("アラームを設定する警報内容(必須)");
            // CW32-0481 SI追加終了
        }
        wizCL.getHead2Label().setText("");
        wizCL.getHead1Label().setForeground(BaseColorConstants.FORE_WIDGETS);

        //フォーカス移動順序を設定
        setFocusControl();

        if (initFlg) {

            //画面持ち回りデータの起動元種別が変更（２または４）の場合、かつ
            //ビルＩＤが変更前のビルＩＤと等しい場合、かつ
            //装置ＩＤが変更前の装置ＩＤと等しい場合
            //設定警報リストがALL9以外の場合
            //画面持ち回りデータを元にリクエストパラメータの設定を行う。
            if (((getTaiouSysAlmWizCLBO().getStartUpSbt() == TaiouNoticeInfoWizCLBO.STARTUPSBT_TAIOUBUNRUI_CHANGE
                    || getTaiouSysAlmWizCLBO().getStartUpSbt() == TaiouNoticeInfoWizCLBO.STARTUPSBT_ARAMU_CHANGE))
                 && getTaiouSysAlmWizCLBO().getTaioualmBO().getBillIdw().equals(
                         getTaiouSysAlmWizCLBO().getBeforeBillId())
                 && getTaiouSysAlmWizCLBO().getTaioualmBO().getSotiIdw().equals(
                 // CW32-0475 SI修正開始
                 //         getTaiouSysAlmWizCLBO().getBeforeSotiId())) {
                          getTaiouSysAlmWizCLBO().getBeforeSotiId())
                  && isKeihouListDataSet(getTaiouSysAlmWizCLBO().getSetupKeihouList())) {
                 // CW32-0475 SI修正終了
                //条件区分が共通の場合
                if (getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenKbn()
                        == TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_COMMON) {
                    getKeihouList();
                } else {
                    //現用チェックを行う。
                    callRequest();
                }
            } else {
                //サーバから警報内容一覧リストを取得
                getKeihouList();
                setAlmkeihouList = new ArrayList();
                // CW32-0475 削除開始
                // initFlg = false;
                // CW32-0475 削除終了
            }

        //画面持ち回りデータの条件区分とコンボ・一覧取得した条件区分が異なる場合、または
        //画面持ち回りデータのビルＩＤとコンボ・一覧取得したビルＩＤがALL9以外で異なる場合
        //画面持ち回りデータの監視装置ＩＤとコンボ・一覧取得した監視装置ＩＤがALL9以外で異なる場合
        // CW32-0482 修正開始
        // } else if ((getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenKbn()
        //                != getTaiouSysAlmWizCLBO().getBeforejokenKbn())
        } else if ((listGetJokenKbn != getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenKbn())
        // CW32-0482 修正開始
                // CW32-0475 修正開始
                // || (listGetReqBO.getBillId() != null && !getTaiouSysAlmWizCLBO().getTaioualmBO().getBillIdw().equals(
                //        listGetReqBO.getBillId())
                //            && !listGetReqBO.getBillId().equals(TaioBunruiNoticeInfoCondFlgConstants.WIZ_BILL_IDW))
                // || (listGetReqBO.getSotiId() != null && !getTaiouSysAlmWizCLBO().getTaioualmBO().getSotiIdw().equals(
                //        listGetReqBO.getSotiId())
                //            && !listGetReqBO.getSotiId().equals(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTI_IDW))) {
                || (listGetBillId != null && !getTaiouSysAlmWizCLBO().getTaioualmBO().getBillIdw().equals(
                        listGetBillId)
                            && !listGetBillId.equals(TaioBunruiNoticeInfoCondFlgConstants.WIZ_BILL_IDW))
                || (listGetSotiId != null && !getTaiouSysAlmWizCLBO().getTaioualmBO().getSotiIdw().equals(
                        listGetSotiId)
                            && !listGetSotiId.equals(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTI_IDW))) {
                // CW32-0475 修正開始

            //サーバからフロアコンボリストと設備群コンボリスト取得
            getKeihouList();

            // CW32-0482 削除開始
            ////設定する警報内容一覧をクリア
            // getAlmKeihouTable().delAllValue();
            // DefaultTableModel tableModel = (DefaultTableModel) getAlmKeihouTable().getModel();
            // getAlmKeihouTable().setModel(tableModel);
            // setAlmkeihouList = new ArrayList();
            //// CW32-0457 SI追加開始
            //// 現用チェックエラー赤色表示設定
            // getGenyoLine();
            //// CW32-0457 SI追加終了
            // CW32-0482 削除終了

        }
       chkPanel();
    }
    // CW32-0475 SI追加開始
    /**
     * <p>[概 要] 警報リスト未設定チェック処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param setupKeihouList 設定警報リスト
     * @return チェック結果 true:設定あり  flase:未設定(NULL || size=0 || ALL9)
     */
    public boolean isKeihouListDataSet(List setupKeihouList) {
        // 警報リストがNULLまたはサイズ０の場合
        if (setupKeihouList == null || setupKeihouList.size() == 0) {
            return false;
        }
        // 警報内容リストを取得
        OpeFstActSptComKeihouNaiyoListBO keihouListBO = (OpeFstActSptComKeihouNaiyoListBO) setupKeihouList.get(0);
        // 警報リストの設定内容が未設定(警報種別CD、警報内容CDともALL9)の場合
        if (keihouListBO.getKeihousbtCd() == TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOUSBT_CDW
                && keihouListBO.getKeihouCd() == TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOU_CDW) {
            return false;
        }
        // 設定あり返却
        return true;
    }
    // CW32-0475 SI追加終了
    /**
    * <p>[概 要] 「戻る」ボタン押下後、画面処理</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    */
    public void previewActionPerfomced() {
        getTaiouSysAlmWizCLBO().setBeforeBillstep(getTaiouSysAlmWizCLBO().getBillstep());
        getTaiouSysAlmWizCLBO().setBeforejokenKbn(getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenKbn());
    }
    /**
    * <p>[概 要] 現用ではない場合、アラームを設定する警報内容を赤文字に表します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    */
    private void initGamenData() {
        //画面持ち回りデータを元に設定警報内容一覧リストを設定
        setAlmkeihouList = getTaiouSysAlmWizCLBO().getSetupKeihouList();

        // 画面持ち回りデータの設定警報内容一覧リストが空の場合
        if (setAlmkeihouList == null || setAlmkeihouList.size() == 0) {
            setAlmkeihouList = new ArrayList();
        // CW32-0475 修正開始
        //} else {
        //画面持ち回りデータの起動元種別が変更（２または４）の場合、かつ
        //ビルＩＤが変更前のビルＩＤと等しい場合、かつ
        //装置ＩＤが変更前の装置ＩＤと等しい場合
        } else if (((getTaiouSysAlmWizCLBO().getStartUpSbt() == TaiouNoticeInfoWizCLBO.STARTUPSBT_TAIOUBUNRUI_CHANGE
                || getTaiouSysAlmWizCLBO().getStartUpSbt() == TaiouNoticeInfoWizCLBO.STARTUPSBT_ARAMU_CHANGE))
                && getTaiouSysAlmWizCLBO().getTaioualmBO().getBillIdw().equals(
                        getTaiouSysAlmWizCLBO().getBeforeBillId())
                && getTaiouSysAlmWizCLBO().getTaioualmBO().getSotiIdw().equals(
                        getTaiouSysAlmWizCLBO().getBeforeSotiId())) {
            // 画面持ち回りデータの設定警報内容一覧リストを
            // アラームを設定する警報内容のテーブルに設定
        // CW32-0475 修正終了

            //警報内容リスト
            OpeFstActSptComKeihouNaiyoListBO almListBO = new OpeFstActSptComKeihouNaiyoListBO();

            getAlmKeihouTable().delAllValue();
            DefaultTableModel tableModel = (DefaultTableModel) getAlmKeihouTable().getModel();

            for (int i = 0; i < setAlmkeihouList.size(); i++) {

                //警報名称
                StringBuffer keihouNm = new StringBuffer();

                //警報内容リストを取得
                almListBO = (OpeFstActSptComKeihouNaiyoListBO) setAlmkeihouList.get(i);

                if (almListBO.getKeihousbtCd() == TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOUSBT_CDW
                        && almListBO.getKeihouCd() == TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOU_CDW) {
                    setAlmkeihouList = new ArrayList();
                } else {
                    keihouNm.append(almListBO.getKeihouNm());
                    Vector row = new Vector();
                    row.add(keihouNm.toString());
                    tableModel.addRow(row);
                }
            }
            //設定警報内容一覧情報設定
            tableModel.fireTableDataChanged();
            // 現用チェックエラー赤色表示設定
            getGenyoLine();

        // CW32-0487 SI修正開始
        // }
        //（画面持ち回りデータの起動元種別が変更（２または４）の場合、かつ
        //　ビルＩＤが変更前のビルＩＤと等しい場合、かつ
        //　装置ＩＤが変更前の装置ＩＤと等しい場合）以外の場合
        } else {
            // 設定警報内容一覧リストをクリア
            setAlmkeihouList = new ArrayList();
        }
        // CW32-0487 SI修正終了
    }
    /**
     * <p>[概 要] 設定する警報内容一覧の現用チェックエラー赤色表示設定</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void getGenyoLine() {

        //現用フラグ
        boolean genyoFlg;

        //警報内容リスト
        OpeFstActSptComKeihouNaiyoListBO almListBO = new OpeFstActSptComKeihouNaiyoListBO();

        ArrayList arrayGenyoLine = new ArrayList();

        for (int i = 0; i < setAlmkeihouList.size(); i++) {

            almListBO = (OpeFstActSptComKeihouNaiyoListBO) setAlmkeihouList.get(i);
            genyoFlg = almListBO.getGenyoFlg();

            if (!genyoFlg) {
                arrayGenyoLine.add(new Integer(i));
            }
        }
        //現用がない場合は赤文字で表示
        ColorCellRenderer cell = new ColorCellRenderer();
        cell.setRedlist(arrayGenyoLine);
        getAlmKeihouTable().getColumnModel().getColumn(0).setCellRenderer(cell);
    }
    /**
     * <p>[概 要] 画面持ち回データを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return TaiouSysAlmWizCLBO を戻します。
     */
    protected TaiouNoticeInfoWizCLBO getTaiouSysAlmWizCLBO() {
        return ((AbstractTaiouNoticeInfoWizCL)wizCL).getTaiouSysAlmWizCLBO();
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
            //警報種別コンボリスト
            int []comboSbtList = listGetResBO.getComboSbt();
            for (int i = 0; comboSbtList != null && i < comboSbtList.length; i++) {
                if (comboSbtList[i] == OpeFstActSptComComboListGetReqBO.COMBOSBT_KEIHOUSBT) {
                    List keihousbtList = listGetResBO.getKeihouSbtComboList();
                    setKeihouSbtComBoBox(keihousbtList);
                    getTaiouSysAlmWizCLBO().setKeihousbtComboList(keihousbtList);
                }
            }
            // 警報一覧リスト
            int []listSbt = listGetResBO.getListSbt();
            List keihouListSV = new ArrayList();
            for (int i = 0; listSbt != null && i < listSbt.length; i++) {
                if (listSbt[i] == OpeFstActSptComComboListGetReqBO.LISTSBT_KEIHOU_COM) {
                    keihouListSV = listGetResBO.getKeihouNaiyoComList();
                } else if (listSbt[i] == OpeFstActSptComComboListGetReqBO.LISTSBT_KEIHOU_BILL) {
                    keihouListSV = listGetResBO.getKeihouNaiyoBillList();
                } else if (listSbt[i] == OpeFstActSptComComboListGetReqBO.LISTSBT_KEIHOU_SOTI) {
                    keihouListSV = listGetResBO.getKeihouNaiyoSotiList();
                }
                setKeihouList(keihouListSV);
            }

            //初期表示以外の場合、一回表示
            if (initFlg) {
                //持ち回りデータ元に画面設定
                initGamenData();
                //警報設定画面項目チェック
                chkPanel();
                initFlg = false;
            // CW32-0482 修正開始
            // }
            //画面持ち回りデータの条件区分とコンボ・一覧取得した条件区分が異なる場合、または
            //画面持ち回りデータのビルＩＤとコンボ・一覧取得したビルＩＤがALL9以外で異なる場合
            //画面持ち回りデータの監視装置ＩＤとコンボ・一覧取得した監視装置ＩＤがALL9以外で異なる場合
            } else if ((listGetJokenKbn != getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenKbn())
                    || (listGetBillId != null && !getTaiouSysAlmWizCLBO().getTaioualmBO().getBillIdw().equals(
                        listGetBillId)
                        && !listGetBillId.equals(TaioBunruiNoticeInfoCondFlgConstants.WIZ_BILL_IDW))
                    || (listGetSotiId != null && !getTaiouSysAlmWizCLBO().getTaioualmBO().getSotiIdw().equals(
                        listGetSotiId)
                        && !listGetSotiId.equals(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTI_IDW))) {
                //設定する警報内容一覧をクリア
                getAlmKeihouTable().delAllValue();
                DefaultTableModel tableModel = (DefaultTableModel) getAlmKeihouTable().getModel();
                getAlmKeihouTable().setModel(tableModel);
                setAlmkeihouList = new ArrayList();
                // 現用チェックエラー赤色表示設定
                getGenyoLine();
                // 警報設定画面項目チェック
                chkPanel();
            }
            // CW32-0482 修正終了

            // CW32-0475 追加開始
            // コンボ・一覧を取得したビルID、監視装置ID、条件区分を設定
            listGetBillId = getTaiouSysAlmWizCLBO().getTaioualmBO().getBillIdw();
            listGetSotiId = getTaiouSysAlmWizCLBO().getTaioualmBO().getSotiIdw();
            // CW32-0475 追加終了
            // CW32-0482 追加開始
            listGetJokenKbn = getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenKbn();
            // CW32-0482 追加終了
            //フィルタ処理
            executeFiterKeihou();
        }
        //結果現用チェックエラーの場合
        if (newResMessage instanceof TaiouNoticeInfoWizResBO) {
                //「次へ」ボタンを選択不可状態(disable)
                wizCL.disableNextButton();
        }
    }
}

/*
 * $Log: TaiouNoticeInfoWizKeihouSetupPanel.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */