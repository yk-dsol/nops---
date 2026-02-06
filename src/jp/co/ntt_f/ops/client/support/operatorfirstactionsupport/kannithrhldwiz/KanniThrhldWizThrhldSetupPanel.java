package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.kannithrhldwiz;

import java.awt.Color;
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;
import java.util.regex.Pattern;

import javax.swing.JSpinner;
import javax.swing.ListSelectionModel;
import javax.swing.ScrollPaneConstants;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumnModel;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCheckBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseScrollPane;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseSpinner;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
import jp.co.ntt_f.ops.client.base.util.NumericSignPlainDocument;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.common.AbstractWizPanel;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.common.AbstractWizardFrame;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.common.OperatorfirstactionsupportTable;
import jp.co.ntt_f.ops.common.constants.KanniKubunConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComComboListGetReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComComboListGetResBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComKeisokuListBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.kannithrhldwiz.KanniThrhldWizReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.kannithrhldwiz.KanniThrhldWizResBO;

/**
 * <p>[概 要] しきい値設定画面の画面実装</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] </p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/12/18 v3_2-35 新規</p>
 * <p>[履 歴] 2008/03/25 CW32-0394 SI修正。</p>
 * <p>[履 歴] 2008/03/28 CW32-0397 SI修正。</p>
 * <p>[履 歴] 2008/04/11 CW32-0467 SI修正。</p>
 * <p>[履 歴] 2008/04/23 CW32-0482 SI修正。</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/18 胡　佳平  初版
 * @author 2008/03/25 胡　佳平  CW32-0394 SI修正
 * @author 2008/03/28 胡　佳平  CW32-0397 SI修正
 * @author 2008/04/14 胡　佳平  CW32-0467 SI修正
 * @author 2008/04/23 胡　佳平  CW32-0482 SI修正
 */
public class KanniThrhldWizThrhldSetupPanel extends AbstractWizPanel {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KanniThrhldWizThrhldSetupPanel.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";
    /**
     * 機能IDに画面IDを設定します。
     */
    static final String FUNCTION_ID = "M020204";
    /**
     * 画面名称です。
     */
    static final String FUNCTION_NAME = "しきい値設定";
    /**
     * 計測内容のテーブルです。
     */
    protected OperatorfirstactionsupportTable keisokunaiyouTable = null;
    /**
     * 計測内容のscrollパネルです。
     */
    protected BaseScrollPane keisokunaiyouScrollPane = null;
    /**
     * 計測内容のラベルです。
     */
    protected BaseLabel keisokunaiyouLabel = null;
    /**
     * 計測内容のテキストフィールドです。
     */
    protected BaseTextField keisokounaiyouTextField = null;
    /**
     * 上限のチェックボックスです。
     */
    protected BaseCheckBox jougenCheckBox = null;
    /**
     * 上限値極性のラベルです。
     */
    protected BaseLabel jougenkyokuseiLabel = null;
    /**
     * 上限のテキストフィールドです。
     */
    protected BaseTextField jougenTextField = null;
    /**
     * 上限値計測単位のラベルです。
     */
    protected BaseLabel jougentaniLabel = null;
    /**
     * 上限値時間のスピンボタンです。
     */
    protected BaseSpinner jougenjikanSpinner = null;
    /**
     * 上限通知のラベルです。
     */
    protected BaseLabel jougenTsuuchiLabel = null;
    /**
     * 下限のチェックボックスです。
     */
    protected BaseCheckBox kagenCheckBox = null;
    /**
     * 下限値極性のラベルです。
     */
    protected BaseLabel kagenkyokuseiLabel = null;
    /**
     * 下限のテキストフィールドです。
     */
    protected BaseTextField kagenTextField = null;
    /**
     * 下限値計測単位のラベルです。
     */
    protected BaseLabel kagentaniLabel = null;
    /**
     * 下限値時間のスピンボタンです。
     */
    protected BaseSpinner kagenjikanSpinner = null;
    /**
     * 下限通知のラベルです。
     */
    protected BaseLabel kagenTsuuchiLabel = null;
    /**
     * 上限極性です
     */
    protected BaseLabel jougenkyokusei = null;
    /**
     * 下限極性です
     */
    protected BaseLabel kagenkyokusei = null;
    /**
     * 計測内容一覧リスト
     */
    protected List keisokuList = null;
    /**
     * 計測内容
     */
    protected OpeFstActSptComKeisokuListBO keisokuBo = null;
    /**
     * dialogのメッセージID
     */
    protected String  dialogMessageID = null;
    /**
     * コンボ・一覧リスト取得要求BO作成
     */
    private OpeFstActSptComComboListGetReqBO listGetReqBO = null;
    /**
     * 退避の装置ＩＤです
     */
    protected String sotiId = null;
    /**
     * 入力エリアのDocumentListenerです。
     */
    protected ThrhldSetupDocumentListener docListener = new ThrhldSetupDocumentListener();
    // CW32-0394 SI追加開始
    /**
     * 現用チェック処理結果です。
     */
    private int genyoChkResult = NullValueConstants.INT_NULL;
    // CW32-0394 SI追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 最大化不可で、最小化を指定します。</p>
     * <p>[備 考] 対応業務専用のコンストラクタです。</p>
     * @param newWizCL　簡易しきい値作成ウィザード画面持ち回データ
     */
    public KanniThrhldWizThrhldSetupPanel(AbstractWizardFrame newWizCL) {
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
        this.add(getKeisokunaiyouScrollPane());
        this.add(getJlkeisokunaiyou());
        this.add(getKeisokounaiyouTextField());
        this.add(getJougenCheckBox());
        this.add(getJougenkyokusei());
        this.add(getJougenTextField());
        this.add(getJougentaniLabel());
        BaseLabel tmp = new BaseLabel("逸脱が");
        tmp.setBounds(250 - 12, 345 - 117, 36, 20);
        this.add(tmp);
        this.add(getJougenjikanSpinner());
        this.add(getJliougen2());

        this.add(getKagenCheckBox());
        this.add(getKagenkyokusei());
        this.add(getKagenTextField());
        this.add(getKagentaniLabel());
        tmp = new BaseLabel("逸脱が");
        tmp.setBounds(250 - 12, 370 - 117, 36, 20);
        this.add(tmp);
        this.add(getKagenjikanSpinner());
        this.add(getKagenTsuuchiLabel());
    }
    /**
     * <p>[概 要] 下限の単位ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 下限の単位ラベル
     */
    protected BaseLabel getKagentaniLabel() {
        if (kagentaniLabel == null) {
            kagentaniLabel = new BaseLabel("");
            kagentaniLabel.setBounds(200, 370 - 117, 50 - 12, 20);
        }
        return kagentaniLabel;
    }

    /**
     * <p>[概 要] 下限のラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 下限のラベル
     */
    protected BaseLabel getKagenTsuuchiLabel() {
        if (kagenTsuuchiLabel == null) {
            kagenTsuuchiLabel = new BaseLabel("分間継続した際、通知する");
            kagenTsuuchiLabel.setBounds(340 - 12, 370 - 117, 150, 20);
        }
        return kagenTsuuchiLabel;
    }

    /**
     * <p>[概 要] 下限のスピンボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseSpinner 下限のスピンボタン
     */
    protected BaseSpinner getKagenjikanSpinner() {
        if (kagenjikanSpinner == null) {
            kagenjikanSpinner = new BaseSpinner();
            kagenjikanSpinner.setBounds(290 - 12, 370 - 117, 45, 20);
            kagenjikanSpinner.setDefinition(0, 0, 99, 1, "#00");
            kagenjikanSpinner.setSize(45, 20);
            kagenjikanSpinner.setEnabled(false);
        }
        return kagenjikanSpinner;
    }

    /**
     * <p>[概 要] 下限のテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseTextField 下限のテキストフィールド
     */
    protected BaseTextField getKagenTextField() {
        if (kagenTextField == null) {
            kagenTextField = new BaseTextField();
            kagenTextField.setBounds(90, 370 - 117, 106, 20);
            // CW32-0467 SI修正開始
            // kagenTextField.setDocument(new SingleKanaNoinputPlainDocument(16, false));
            kagenTextField.setDocument(new NumericSignPlainDocument(16));
            // CW32-0467 SI修正終了
            kagenTextField.setImeEnabled(false);
            kagenTextField.setEnabled(false);
            // 下限のテキストへDocumentListenerの追加
            kagenTextField.getDocument().addDocumentListener(docListener);
        }
        return kagenTextField;
    }

    /**
     * <p>[概 要] 下限のチェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 下限のチェックボックス
     */
    protected BaseCheckBox getKagenCheckBox() {
        if (kagenCheckBox == null) {
            kagenCheckBox = new BaseCheckBox();
            kagenCheckBox.setText("下限値：");
            kagenCheckBox.setEnabled(false);
            kagenCheckBox.setBounds(5, 370 - 117, 75, 20);
            kagenCheckBox.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent newE) {
                    getKagenTextField().setEnabled(kagenCheckBox.isSelected());
                    getKagenjikanSpinner().setEnabled(kagenCheckBox.isSelected());
                    chkPanel();
                }
            });
        }
        return kagenCheckBox;
    }

    /**
     * <p>[概 要] 上限のラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 上限のラベル
     */
    protected BaseLabel getJliougen2() {
        if (jougenTsuuchiLabel == null) {
            jougenTsuuchiLabel = new BaseLabel("分間継続した際、通知する");
            jougenTsuuchiLabel.setBounds(340 - 12, 345 - 117, 150, 20);
        }
        return jougenTsuuchiLabel;
    }

    /**
     * <p>[概 要] 上限のスピンボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 上限のスピンボタン
     */
    protected BaseSpinner getJougenjikanSpinner() {
        if (jougenjikanSpinner == null) {
            jougenjikanSpinner = new BaseSpinner();
            jougenjikanSpinner.setBounds(290 - 12, 345 - 117, 45, 20);
            jougenjikanSpinner.setDefinition(0, 0, 99, 1, "#00");
            jougenjikanSpinner.setSize(45, 20);
            jougenjikanSpinner.setEnabled(false);
        }
        return jougenjikanSpinner;
    }

    /**
     * <p>[概 要] 上限値計測単位のラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 上限値計測単位のラベル
     */
    protected BaseLabel getJougentaniLabel() {
        if (jougentaniLabel == null) {
            jougentaniLabel = new BaseLabel("");
            jougentaniLabel.setBounds(200, 345 - 117, 50 - 12, 20);
        }
        return jougentaniLabel;
    }

    /**
     * <p>[概 要] 上限のテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 上限のテキストフィールド
     */
    protected BaseTextField getJougenTextField() {
        if (jougenTextField == null) {
            jougenTextField = new BaseTextField();
            jougenTextField.setBounds(90, 345 - 117, 106, 20);
            // CW32-0467 SI修正開始
            // jougenTextField.setDocument(new SingleKanaNoinputPlainDocument(16, false));
            jougenTextField.setDocument(new NumericSignPlainDocument(16));
            // CW32-0467 SI修正終了
            jougenTextField.setImeEnabled(false);
            jougenTextField.setEnabled(false);

            // 上限のテキストフィールドへDocumentListenerの追加
            jougenTextField.getDocument().addDocumentListener(docListener);
        }
        return jougenTextField;
    }

    /**
     * <p>[概 要] 上限のチェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 上限のチェックボックス
     */
    protected BaseCheckBox getJougenCheckBox() {
        if (jougenCheckBox == null) {
            jougenCheckBox = new BaseCheckBox();
            jougenCheckBox.setBounds(5, 345 - 117, 75, 20);
            jougenCheckBox.setText("上限値：");
            jougenCheckBox.setEnabled(false);
            jougenCheckBox.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent newE) {
                    getJougenTextField().setEnabled(jougenCheckBox.isSelected());
                    getJougenjikanSpinner().setEnabled(jougenCheckBox.isSelected());
                    chkPanel();
                }
            });
        }
        return jougenCheckBox;
    }

    /**
     * <p>[概 要] 計測内容のテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測内容のテキストフィールド
     */
    protected BaseTextField getKeisokounaiyouTextField() {
        if (keisokounaiyouTextField == null) {
            keisokounaiyouTextField = new BaseTextField();
            keisokounaiyouTextField.setBounds(90, 320 - 117, 106, 20);
            keisokounaiyouTextField.setLimitLen(16, false);
            keisokounaiyouTextField.setEditable(false);
        }
        return keisokounaiyouTextField;
    }

    /**
     * <p>[概 要] 計測内容のラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseLabel 計測内容のラベル
     */
    protected BaseLabel getJlkeisokunaiyou() {
        if (keisokunaiyouLabel == null) {
            keisokunaiyouLabel = new BaseLabel("計測内容：");
            keisokunaiyouLabel.setBounds(10, 320 - 117, 61, 20);
        }
        return keisokunaiyouLabel;
    }

    /**
     * <p>[概 要] 計測内容のラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return keisokunaiyou
     */
    protected BaseScrollPane getKeisokunaiyouScrollPane() {
        if (keisokunaiyouScrollPane == null) {
            keisokunaiyouScrollPane = new BaseScrollPane();
            keisokunaiyouScrollPane.setBounds(10, 10, 131, 183);
            keisokunaiyouScrollPane.setViewportView(getKeisokunaiyouTable());
            keisokunaiyouScrollPane.getViewport().setBackground(Color.GRAY);
            keisokunaiyouScrollPane.setBackground(BaseColorConstants.BACK_WIDGETS);
            keisokunaiyouScrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
            keisokunaiyouScrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        }
        return keisokunaiyouScrollPane;
    }
    /**
     * <p>[概 要] 計測内容のテーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測内容のテーブル
     */
    protected OperatorfirstactionsupportTable getKeisokunaiyouTable() {
        if (keisokunaiyouTable == null) {
            String[] columnNames = {"計測内容"};
            DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);
            keisokunaiyouTable = new OperatorfirstactionsupportTable(tableModel);
            TableColumnModel tcm = keisokunaiyouTable.getColumnModel();
            tcm.getColumn(0).setMinWidth(110);
            tcm.getColumn(0).setMaxWidth(110);
            //計測内容のモデル取得
            ListSelectionModel  listSelectionMode = keisokunaiyouTable.getSelectionModel();
            KeisokuListSelectionListener listener = new KeisokuListSelectionListener();

            listSelectionMode.addListSelectionListener(listener);

        }
        return keisokunaiyouTable;
    }
    /**
     * <p>[概 要] 下限極性のラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseLabel 下限極性のラベル;
     */
    protected BaseLabel getKagenkyokusei() {
        if (kagenkyokusei == null) {
            kagenkyokusei = new BaseLabel();
            kagenkyokusei.setBounds(80, 370 - 117, 8, 20);
        }
        return kagenkyokusei;
    }


    /**
     * <p>[概 要] 上限極性のラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseLabel　上限極性のラベル;
     */
    protected BaseLabel getJougenkyokusei() {
        if (jougenkyokusei == null) {
            jougenkyokusei = new BaseLabel();
            jougenkyokusei.setBounds(80, 345 - 117, 8, 20);
        }
        return jougenkyokusei;
    }
    /**
     * <p>[概 要] テーブル内容変更処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     */
    protected final class KeisokuListSelectionListener implements ListSelectionListener {

        /**
         * <p>[概 要] テキストフィール内容更新処理。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newE マウスイベント
         */
        public void valueChanged(ListSelectionEvent newE) {
            if (getKeisokunaiyouTable().getSelectedRow() != -1) {
                //選択内容取得する。
                String selectString = String.valueOf(getKeisokunaiyouTable().getValueAt(getKeisokunaiyouTable()
                      .getSelectedRow(), 0));
                //選択番号取得する
                int index = getKeisokunaiyouTable().getSelectedRow();
                keisokuBo = (OpeFstActSptComKeisokuListBO) keisokuList.get(index);
                //内容設定する。
                getKeisokounaiyouTextField().setText(selectString);

                getKagenkyokusei().setText(keisokuBo.getKyokuseiNm());
                getJougenkyokusei().setText(keisokuBo.getKyokuseiNm());

                getKagentaniLabel().setText(keisokuBo.getKeisokutaniNm());
                getJougentaniLabel().setText(keisokuBo.getKeisokutaniNm());

                getJougenCheckBox().setEnabled(true);
                getKagenCheckBox().setEnabled(true);

                getJougenjikanSpinner().setValue(new Integer(0));
                getJougenjikanSpinner().setEnabled(false);
                getJougenTextField().setText("");
                getJougenTextField().setEnabled(false);
                getJougenCheckBox().setSelected(false);

                getKagenjikanSpinner().setValue(new Integer(0));
                getKagenjikanSpinner().setEnabled(false);
                getKagenTextField().setText("");
                getKagenTextField().setEnabled(false);
                getKagenCheckBox().setSelected(false);

                chkPanel();
            }
       }
    }
    /**
     * <p>[概 要] テキストフィールド内容変更処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     */
    protected final class ThrhldSetupDocumentListener implements DocumentListener {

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
            //上限値を変更するの場合
            if (newE.getDocument().equals(getJougenTextField().getDocument())) {
                ownerTextField = getJougenTextField();
            }
            //下限値を変更するの場合
            if (newE.getDocument().equals(getKagenTextField().getDocument())) {
                ownerTextField = getKagenTextField();
            }
            if (ownerTextField != null && ownerTextField.isFocusOwner()) {
                chkPanel();
            }
        }
     }
    /**
     * <p>[概 要] 計測内容一覧のテーブルを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuList 計測内容一覧リスト
     */
    public void setKeisokuList(List newKeisokuList) {
        getKeisokunaiyouTable().delAllValue();
        DefaultTableModel tableModel = (DefaultTableModel) getKeisokunaiyouTable().getModel();

        for (int i = 0; newKeisokuList != null && i < newKeisokuList.size(); i++) {
            OpeFstActSptComKeisokuListBO getkeisokuBo = (OpeFstActSptComKeisokuListBO) newKeisokuList
                    .get(i);
            Vector row = new Vector();
            row.add(getkeisokuBo.getKeisokuNm());
            tableModel.addRow(row);
        }
        tableModel.fireTableDataChanged();
        keisokuList = newKeisokuList;
        sotiId = listGetReqBO.getSotiId();
        if (newKeisokuList.size() == 0) {
            getKeisokunaiyouTable().setEnabled(false);
        } else {
            getKeisokunaiyouTable().setEnabled(true);
        }

    }
    /**
     * <p>[概 要] 「次へ」ボタン押下時、画面処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws NumberFormatException チェックエラー
     */
    public void nextBtnActionPerfomced() throws NumberFormatException {
        if (!checkKeizoku()) {
            BaseDialog dialog = null;
            // 返却されたメッセージＩＤをもとに、ダイアログを画面中央にモーダル表示する。
            dialog = BaseDialog.createDialog(wizCL,
                                             wizCL.getFunctionName(),
                                             null,
                                             DialogConstants.BUTTON_KIND_OK,
                                             DialogConstants.MESSAGE_KIND_WARNING,
                                             dialogMessageID);
            dialog.showDialog();
            throw new NumberFormatException();
        }
        setCarryData();
    }
    /**
     * <p>[概 要] 上限値入力、下限値入力に対し、入力チェックを行う</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return チェック結果
     */
    private boolean checkKeizoku() {
        if (getJougenCheckBox().isSelected()) {
            // 上限値チェック
            if (!numberCheck(getJougenTextField().getText())) {
                return false;
            }
        }
        if (getKagenCheckBox().isSelected()) {
            // 下限値チェック
            if (!numberCheck(getKagenTextField().getText())) {
                return false;
            }
        }
        if (getJougenCheckBox().isSelected() && getKagenCheckBox().isSelected()) {
            // 上限値／下限値チェックボックスの両方がチェック済である場合
            BigDecimal jougen = new BigDecimal(getJougenTextField().getText());
            BigDecimal kagen = new BigDecimal(getKagenTextField().getText());
            // 上限値＞下限値であることをチェックする
            if (jougen.doubleValue() <= kagen.doubleValue()) {
                dialogMessageID = "CM07005";
                return false;
            }
        }
        return true;
    }
    /**
     * <p>[概 要] フォーマットチェック</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newText フォーマットチェックの内容
     * @return チェック結果
     */
    private boolean numberCheck(String newText) {
        Pattern pattern = null;

        if (newText.indexOf(".") == -1) {
            pattern = Pattern.compile("[+|-]{0,1}[0-9]{1,8}");
        } else {
            pattern = Pattern.compile("[+|-]{0,1}[0-9]{0,8}[.]{1}[0-9]{1,6}");
        }
        if (!pattern.matcher(newText).matches()) {
            dialogMessageID = "CM07004";
            return false;
        }

        BigDecimal number = null;
        try {
            number = new BigDecimal(newText);
        } catch (NumberFormatException e) {
            dialogMessageID = "CM07004";
            return false;
        }
        if (number.doubleValue() < -99999999.999999
                || number.doubleValue() > +99999999.999999) {
            dialogMessageID = "CM07005";
            return false;
        }
        return true;
    }
    /**
     * <p>[概 要] 画面の入力情報を画面持ち回りデータに設定する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void setCarryData() {
        if (KanniThrhldWizCLBO.STARTUPSBT_OPERATOR_FIRSTACTION_ADD == getKanniThrhldWizCLBO().getStartUpSbt()
                || getKanniThrhldWizCLBO().getStartUpSbt() == KanniThrhldWizCLBO.STARTUPSBT_REGINTMEASDISP_ADD) {
            // 計測内容
            getKanniThrhldWizCLBO().setKeisokuNm(keisokuBo.getKeisokuNm());
            // 計測内容ＣＤ
            getKanniThrhldWizCLBO().getEnData().setKeisokuCd(keisokuBo.getKeisokuCd());
            // 極性
            getKanniThrhldWizCLBO().setKyokuseiNm(keisokuBo.getKyokuseiNm());
            // 計測単位名称
            getKanniThrhldWizCLBO().setKeisokutaniNm(keisokuBo.getKeisokutaniNm());
        }
        // 簡易しきい値指定区分
        int kanniKubun = 0;
        // 上限値チェックボックスがチェックあり、かつ
        // 下限値チェックボックスがチェックなしの場合
        if (getJougenCheckBox().isSelected() && !getKagenCheckBox().isSelected()) {
            //　１：上限値のみ設定
            kanniKubun = KanniKubunConstants.MAX_THRHLD;
        } else if (!getJougenCheckBox().isSelected() && getKagenCheckBox().isSelected()) {
            // 上限値チェックボックスがチェックなし、かつ
            // 下限値チェックボックスがチェックありの場合
            //　２：下限値のみ設定
            kanniKubun = KanniKubunConstants.MIN_THRHLD;
        } else if (getJougenCheckBox().isSelected() && getKagenCheckBox().isSelected()) {
            // 上限値チェックボックスがチェックあり、かつ
            // 下限値チェックボックスがチェックありの場合
            kanniKubun = KanniKubunConstants.MAX_MIN_THRHLD;
        }
        getKanniThrhldWizCLBO().getEnData().setKanniKubun(kanniKubun);
        //上限値チェックボックスがチェックありの場合、画面入力値以外の場合、０を設定
        if (getJougenCheckBox().isSelected()) {
            // 簡易しきい値上限値
            BigDecimal kanniUpValue = new BigDecimal(getJougenTextField().getText());
            getKanniThrhldWizCLBO().getEnData().setKanniUpValue(kanniUpValue);
            //上限逸脱継続時間
            int kanniUpKeizoku = Integer.valueOf(getJougenjikanSpinner().getValue().toString()).intValue();
            getKanniThrhldWizCLBO().getEnData().setKanniUpKeizoku(kanniUpKeizoku);
        } else {
            // 簡易しきい値上限値
            BigDecimal kanniUpValue = new BigDecimal("0");
            getKanniThrhldWizCLBO().getEnData().setKanniUpValue(kanniUpValue);
            // 上限逸脱継続時間
            getKanniThrhldWizCLBO().getEnData().setKanniUpKeizoku(0);
        }
        // 下限値チェックボックスがチェックありの場合、画面入力値以外の場合、０を設定
        if (getKagenCheckBox().isSelected()) {
            // 簡易しきい値下限値
            BigDecimal kanniDownValue = new BigDecimal(getKagenTextField().getText());
            getKanniThrhldWizCLBO().getEnData().setKanniDownValue(kanniDownValue);
            //下限値時間
            int kanninDownKeizoku = Integer.valueOf(getKagenjikanSpinner().getValue().toString()).intValue();
            getKanniThrhldWizCLBO().getEnData().setKanninDownKeizoku(kanninDownKeizoku);
        } else {
            // 簡易しきい値下限値
            BigDecimal kanniDownValue = new BigDecimal("0");
            getKanniThrhldWizCLBO().getEnData().setKanniDownValue(kanniDownValue);
            //下限値時間
            getKanniThrhldWizCLBO().getEnData().setKanninDownKeizoku(0);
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
        // 計測内容のテーブル
        order.addOrderComponent(getKeisokunaiyouTable());
        // 上限のチェックボックス
        order.addOrderComponent(getJougenCheckBox());
        //  上限のテキストフィールド
        order.addOrderComponent(getJougenTextField());
        //  上限のスピンボタン
        order.addOrderComponent(((JSpinner.NumberEditor)getJougenjikanSpinner().getEditor()).getTextField());
        //  下限のチェックボックス
        order.addOrderComponent(getKagenCheckBox());
        //  下限のテキストフィールド
        order.addOrderComponent(getKagenTextField());
        //  下限のスピンボタン
        order.addOrderComponent(((JSpinner.NumberEditor)getKagenjikanSpinner().getEditor()).getTextField());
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
        if (getKeisokunaiyouTable().isEnabled()) {
            getKeisokunaiyouTable().requestFocus();
        // CW32-0394 SI修正開始
        // } else {
        // getJougenCheckBox().requestFocus();
        // }
        } else if (getJougenCheckBox().isEnabled()) {
            getJougenCheckBox().requestFocus();
        } else {
            wizCL.getCancelButton().requestFocus();
        }
        // CW32-0394 SI修正終了

    }
    /**
     * <p>[概 要] パネル表示の場合、ボタン選択可能を設定する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void dispPanel() {
        // title設定する
        wizCL.getHead1Label().setText("しきい値を設定して下さい");
        wizCL.getHead1Label().setForeground(ScreenColorConstants.CHAR_BASE);
        wizCL.getHead2Label().setText("");
        //　画面持ち回りデータの起動元種別が、オペレータ初動サポート一覧（変更）、またはアラーム通知画面（再設定）の場合
        if ((KanniThrhldWizCLBO.STARTUPSBT_OPERATOR_FIRSTACTION_CHANGE == getKanniThrhldWizCLBO().getStartUpSbt()
                || KanniThrhldWizCLBO.STARTUPSBT_ALARM_NOTICE_RESETUP == getKanniThrhldWizCLBO().getStartUpSbt())) {
            // CW32-0397 SI修正開始
            // if (initFlg) {
            //
            // 現用チェックの処理結果が正常以外、かつ、現用チェックエラー以外の場合
            if (KanniThrhldWizResBO.PROCRESULT_OK != genyoChkResult
                    && KanniThrhldWizResBO.PROC_RESULT_GENYOCHKERR != genyoChkResult) {
            // CW32-0397 SI修正終了
                // 簡易しきい値作成ウィザード要求BOです.
                KanniThrhldWizReqBO kanniThrhldWizReqBO = new KanniThrhldWizReqBO();
                // 起動元種別
                kanniThrhldWizReqBO.setStartUpSbt(getKanniThrhldWizCLBO().getStartUpSbt());
                // 要求種別 ４：現用チェックを設定
                kanniThrhldWizReqBO.setReqSbt(KanniThrhldWizReqBO.REQSBT_GENYOCHK);
                // チェック種別 １：計測を設定
                kanniThrhldWizReqBO.setChkSbt(KanniThrhldWizReqBO.CHKSBT_KEISOKU);
                // 選択ＯＰＣ
                kanniThrhldWizReqBO.setSelectOpcSbtCd(getKanniThrhldWizCLBO().getSelectOpcSbtCd());
                kanniThrhldWizReqBO.setOpcSbtCd(getKanniThrhldWizCLBO().getSelectOpcSbtCd());
                // 計測内容ＣＤ
                kanniThrhldWizReqBO.getKeyEnData().setKeisokuCd(getKanniThrhldWizCLBO().getEnData().getKeisokuCd());
                // 監視装置ＩＤ
                kanniThrhldWizReqBO.getKeyEnData().setSotiId(getKanniThrhldWizCLBO().getEnData().getSotiId());
                // messageID
                kanniThrhldWizReqBO.setMessageId("BM0204");
                //DB処理
                sendMessage(kanniThrhldWizReqBO);
            } else {
                chkPanel();
                setFocusControl();
            }
        } else {
            if ((keisokuList == null || !getKanniThrhldWizCLBO().getEnData()
                    .getSotiId().equals(sotiId))) {
                // CW32-0397 SI修正開始
                // if (!initFlg) {
                //
                // CW32-0482 SI削除開始
                //// 画面持ち回りデータの監視装置ＩＤと計測内容一覧取得した装置IDが異なる場合
                // if (!getKanniThrhldWizCLBO().getEnData().getSotiId().equals(sotiId)) {
                //    // 計測内容テキストフィールド、
                //    // 上限値／下限値のチェックボックス、上限値／下限値、逸脱時間、分、極性、単位をクリア
                //     getKagenkyokusei().setText("");
                //     getJougenkyokusei().setText("");
                //// CW32-0397 SI修正終了
                //     keisokuBo = null;
                //     getJougenCheckBox().setEnabled(false);
                //     getKagenCheckBox().setEnabled(false);
                //     getKeisokounaiyouTextField().setText("");
                //     getJougenjikanSpinner().setValue(new Integer(0));
                //     getJougenjikanSpinner().setEnabled(false);
                //     getJougenTextField().setText("");
                //     getJougenTextField().setEnabled(false);
                //     getJougentaniLabel().setText("");
                //     getJougenCheckBox().setSelected(false);
                //
                //     getKagenjikanSpinner().setValue(new Integer(0));
                //     getKagenjikanSpinner().setEnabled(false);
                //     getKagenTextField().setText("");
                //     getKagenTextField().setEnabled(false);
                //     getKagentaniLabel().setText("");
                //     getKagenCheckBox().setSelected(false);
                // }
                // CW32-0482 SI削除終了
                initKeisokuList();
            }  else {
                // CW32-0397 SI削除開始
                // if (initFlg) {
                //    initGamenData();
                //}
                // CW32-0397 SI削除終了
                chkPanel();
                setFocusControl();
                // CW32-0397 SI削除開始
                // initFlg = false;
                // CW32-0397 SI削除終了
            }
        }
    }

    /**
     * <p>[概 要] 「戻る」ボタン押下後、画面処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void previewActionPerfomced() {
    }

    /**
     * <p>[概 要] ボタンを選択可能を設定。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void chkPanel() {
        // chkFlgです。
        boolean chkFlg = true;
        // 計測内容
        String keisoku;
        // 上限値
        String jougen;
        // 下限値
        String kagen;

        // 計測内容チェック
        keisoku = getKeisokounaiyouTextField().getText();
        if (keisoku == null || keisoku.length() == 0) {
            chkFlg = false;
        }
        if (!(getJougenCheckBox().isSelected() || getKagenCheckBox().isSelected())) {
            chkFlg = false;
        }
        if (getJougenCheckBox().isSelected()) {
            // 上限値チェック
            jougen = getJougenTextField().getText();
            if (jougen == null || jougen.length() == 0) {
                chkFlg = false;
            }
        }
        if (getKagenCheckBox().isSelected()) {
            // 下限値チェック
            kagen = getKagenTextField().getText();
            if (kagen == null || kagen.length() == 0) {
                chkFlg = false;
            }
        }
        // CW32-0394 SI修正開始
        // if (getKeisokounaiyouTextField().getForeground().equals(ScreenColorConstants.CHAR_ERR_GENYOU)) {
        //     chkFlg = false;
        // }
        // (画面持ち回りデータの起動元種別が、オペレータ初動サポート一覧（変更）、またはアラーム通知画面（再設定）の場合)
        // かつ、現用チェック正常以外の場合
        if ((KanniThrhldWizCLBO.STARTUPSBT_OPERATOR_FIRSTACTION_CHANGE == getKanniThrhldWizCLBO().getStartUpSbt()
                || KanniThrhldWizCLBO.STARTUPSBT_ALARM_NOTICE_RESETUP == getKanniThrhldWizCLBO().getStartUpSbt())
                && KanniThrhldWizResBO.PROCRESULT_OK != genyoChkResult) {
            chkFlg = false;
        }
        // CW32-0394 SI修正終了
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
        if (newResMessage instanceof OpeFstActSptComComboListGetResBO) {
            OpeFstActSptComComboListGetResBO listGetResBO = (OpeFstActSptComComboListGetResBO) newResMessage;
            // 一覧リスト種別
            int []listSbt = listGetResBO.getListSbt();
            //処理結果正常の場合
            if (OpeFstActSptComComboListGetResBO.PROCRESULT_OK == listGetResBO.getProcResult()) {

                // CW32-0482 SI追加開始
                // 画面持ち回りデータの監視装置ＩＤと計測内容一覧取得した装置IDが異なる場合
                if (!getKanniThrhldWizCLBO().getEnData().getSotiId().equals(sotiId)) {
                    // 計測内容テキストフィールド、
                    // 上限値／下限値のチェックボックス、上限値／下限値、逸脱時間、分、極性、単位をクリア
                    getKagenkyokusei().setText("");
                    getJougenkyokusei().setText("");
                    keisokuBo = null;
                    getJougenCheckBox().setEnabled(false);
                    getKagenCheckBox().setEnabled(false);

                    getKeisokounaiyouTextField().setText("");
                    getJougenjikanSpinner().setValue(new Integer(0));
                    getJougenjikanSpinner().setEnabled(false);
                    getJougenTextField().setText("");
                    getJougenTextField().setEnabled(false);
                    getJougentaniLabel().setText("");
                    getJougenCheckBox().setSelected(false);

                    getKagenjikanSpinner().setValue(new Integer(0));
                    getKagenjikanSpinner().setEnabled(false);
                    getKagenTextField().setText("");
                    getKagenTextField().setEnabled(false);
                    getKagentaniLabel().setText("");
                    getKagenCheckBox().setSelected(false);
                }
               // CW32-0482 SI追加終了
                for (int i = 0; listSbt != null && i < listSbt.length; i++) {
                    // 計測内容リスト
                    if (listSbt[i] == OpeFstActSptComComboListGetReqBO.LISTSBT_KEISOKU) {
                        List keisokuTableList = listGetResBO.getKeisokuList();
                        setKeisokuList(keisokuTableList);
                    }
                }
            } else {
                wizCL.setDialogType(AbstractWizardFrame.DIALOG_DO_NOTHING);
                for (int i = 0; listSbt != null && i < listSbt.length; i++) {
                    if (listSbt[i] == OpeFstActSptComComboListGetReqBO.LISTSBT_KEISOKU) {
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
        // CW32-0394 SI削除開始
        // chkPanel();
        // CW32-0394 SI削除終了
        if (newResMessage instanceof KanniThrhldWizResBO) {
            initGamenData();
            KanniThrhldWizResBO wizResBO = (KanniThrhldWizResBO) newResMessage;
            // CW32-0394 SI追加開始
            genyoChkResult = wizResBO.getProcResult();
            // CW32-0394 SI追加終了
            // 処理結果正常の場合
            if (KanniThrhldWizResBO.PROCRESULT_OK == wizResBO.getProcResult()) {
                // CW32-0394 SI削除開始
                // wizCL.enableNextButton();
                // CW32-0394 SI削除終了
                // CW32-0397 SI削除開始
                // initFlg = false;
                // CW32-0397 SI削除終了
            // 現用チェックエラーの場合
            } else if (KanniThrhldWizResBO.PROC_RESULT_GENYOCHKERR == wizResBO.getProcResult()) {
                getKeisokounaiyouTextField().setForeground(ScreenColorConstants.CHAR_ERR_GENYOU);
                // CW32-0394 SI削除開始
                // wizCL.disableNextButton();
                // CW32-0394 SI削除終了
                // CW32-0397 SI削除開始
                // initFlg = false;
                // CW32-0397 SI削除終了
            // 処理結果異常（正常以外）
            } else {
                BaseDialog dialog = null;
                // 遷移前の画面に戻る
                wizCL.setDialogType(AbstractWizardFrame.DIALOG_RETURN);
                //返却されたメッセージＩＤをもとに、ダイアログを画面中央にモーダル表示する。
                dialog = wizCL.createDialog(DialogConstants.BUTTON_KIND_OK, wizResBO);
                dialog.showDialog();
                // CW32-0394 SI削除開始
                // wizCL.disableNextButton();
                // CW32-0394 SI削除終了
            }
        }
        // CW32-0394 SI追加開始
        chkPanel();
        // CW32-0394 SI追加終了
        setFocusControl();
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
    * <p>[概 要] サーバから計測内容一覧リストを取得する/p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    */
   private void initKeisokuList() {
       // コンボ・一覧リスト取得要求BO作成
       listGetReqBO = new OpeFstActSptComComboListGetReqBO();
       // 要求種別   ２：一覧リスト取得を設定
       listGetReqBO.setReqSbt(OpeFstActSptComComboListGetReqBO.REQSBT_LISTGET);
       // コンボリスト種別   NULL：なしを設定
       listGetReqBO.setComboSbt(null);
       //一覧リスト種別   ３：計測内容一覧リストを設定
       int []listSbt = new int[1];
       listSbt[0] = OpeFstActSptComComboListGetReqBO.LISTSBT_KEISOKU;
       listGetReqBO.setListSbt(listSbt);
       // 選択OPC
       listGetReqBO.setSelectOpcSbtCd(getKanniThrhldWizCLBO().getSelectOpcSbtCd());
       listGetReqBO.setOpcSbtCd(getKanniThrhldWizCLBO().getSelectOpcSbtCd());
       // 監視装置ID
       String setSotiId = getKanniThrhldWizCLBO().getEnData().getSotiId();
       listGetReqBO.setSotiId(setSotiId);
       // messageID
       listGetReqBO.setMessageId("BM0206");
       // DB処理
       sendMessage(listGetReqBO);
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
     * <p>[概 要]「オペレータ初動サポート一覧」画面で簡易しきい値の「変更」を選択（変更）と「アラーム通知」画面で「再設定」（再設定）の場合に画面内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initGamenData() {
        // 計測内容名称
        getKeisokounaiyouTextField().setText(getKanniThrhldWizCLBO().getKeisokuNm());

        // 極性
        getKagenkyokusei().setText(getKanniThrhldWizCLBO().getKyokuseiNm());
        getJougenkyokusei().setText(getKanniThrhldWizCLBO().getKyokuseiNm());

        // 計測単位名称
        getKagentaniLabel().setText(getKanniThrhldWizCLBO().getKeisokutaniNm());
        getJougentaniLabel().setText(getKanniThrhldWizCLBO().getKeisokutaniNm());

        //簡易しきい値指定区分
        int kanniKubun =  getKanniThrhldWizCLBO().getEnData().getKanniKubun();
        if (kanniKubun == KanniKubunConstants.MAX_THRHLD || kanniKubun == KanniKubunConstants.MAX_MIN_THRHLD) {
            // 上限値ありの場合
            getJougenTextField().setText(getKanniThrhldWizCLBO().getEnData().getKanniUpValue().toString());
            getJougenjikanSpinner().setValue(new Integer(getKanniThrhldWizCLBO().getEnData().getKanniUpKeizoku()));
            getJougenCheckBox().setSelected(true);
            getJougenTextField().setEnabled(true);
            getJougenjikanSpinner().setEnabled(true);
        }
        if (kanniKubun == KanniKubunConstants.MIN_THRHLD || kanniKubun == KanniKubunConstants.MAX_MIN_THRHLD) {
            // 下限値ありの場合
            getKagenTextField().setText(getKanniThrhldWizCLBO().getEnData().getKanniDownValue().toString());
            getKagenjikanSpinner().setValue(new Integer(getKanniThrhldWizCLBO().getEnData().getKanninDownKeizoku()));
            getKagenCheckBox().setSelected(true);
            getKagenTextField().setEnabled(true);
            getKagenjikanSpinner().setEnabled(true);
        }
        getKeisokunaiyouTable().delAllValue();
        // 計測内容テーブルを一行設定
        DefaultTableModel tableModel = (DefaultTableModel) getKeisokunaiyouTable().getModel();

        Vector row = new Vector();
        row.add(getKanniThrhldWizCLBO().getKeisokuNm());
        tableModel.addRow(row);
        tableModel.fireTableDataChanged();
        // テーブル disable設定
        getKeisokunaiyouTable().setEnabled(false);
        keisokuList = new ArrayList();
        // 上限のチェックボックス有効設定
        getJougenCheckBox().setEnabled(true);
        // 下限のチェックボックス有効設定
        getKagenCheckBox().setEnabled(true);
    }
}

/*
 * $Log: KanniThrhldWizThrhldSetupPanel.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
