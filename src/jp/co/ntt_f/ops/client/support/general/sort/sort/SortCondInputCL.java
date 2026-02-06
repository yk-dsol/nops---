package jp.co.ntt_f.ops.client.support.general.sort.sort;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
// CWK2-0143PT2 削除行
//import java.awt.event.KeyEvent;
import java.awt.event.WindowEvent;
import javax.swing.ButtonGroup;
import jp.co.ntt_f.ops.client.base.gui.AbstractDialog;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBoxItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseRadioButton;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;


/**
 * <p>[概 要] 並べ替え条件入力画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/02 CWK2-0028FC 対応。
 *            2006/06/29 CWK2-0143PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西村 正英
 * @author 2006/06/02 山中 泉 CWK2-0028FC 対応
 * @author 2006/06/29 西村 正英 CWK2-0143PT2 対応
 */
public class SortCondInputCL extends AbstractDialog {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SortCondInputCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能 ID に並べ替え条件入力の画面 ID を設定します。
     */
    private static final String FUNCTION_ID = "I030100";

    /**
     * 機能名に並べ替え条件入力の画面名を設定します。
     */
    private static final String FUNCTION_NAME = "並べ替え条件入力";

    /**
     * 優先されるキーのリスト項目のコードがデフォルト値「 00 」である事を示します。
     */
    private static final String DEFAULT_CODE = "00";

    /**
     * メインパネルです。
     */
    private BasePanel mainPanel = null;

    /**
     * 1 番目に優先されるキーのリスト項目の値です。
     */
    private String[][] firstListItem = null;

    /**
     * 1 番目に優先されるキーのラベルです。
     */
    private BaseLabel firstLbl = null;

    /**
     * 1 番目に優先されるキーのコンボボックスです。
     */
    private BaseComboBox firstCmbBx = null;

    /**
     * 1 番目に優先されるキーの昇順ラジオボタンです。
     */
    private BaseRadioButton firstUpOrderRdBtn = null;

    /**
     * 1 番目に優先されるキーの降順ラジオボタンです。
     */
    private BaseRadioButton firstDwnOrderRdBtn = null;

    /**
     * 2 番目に優先されるキーのリスト項目の値です。
     */
    private String[][] secondListItem = null;

    /**
     * 2 番目に優先されるキーのラベルです。
     */
    private BaseLabel secondLbl = null;

    /**
     * 2 番目に優先されるキーのコンボボックスです。
     */
    private BaseComboBox secondCmbBx = null;

    /**
     * 2 番目に優先されるキーの昇順ラジオボタンです。
     */
    private BaseRadioButton secondUpOrderRdBtn = null;

    /**
     * 2 番目に優先されるキーの降順ラジオボタンです。
     */
    private BaseRadioButton secondDwnOrderRdBtn = null;

    /**
     * 3 番目に優先されるキーのリスト項目の値です。
     */
    private String[][] thirdListItem = null;

    /**
     * 3 番目に優先されるキーのラベルです。
     */
    private BaseLabel thirdLbl = null;

    /**
     * 3 番目に優先されるキーのコンボボックスです。
     */
    private BaseComboBox thirdCmbBx = null;

    /**
     * 3 番目に優先されるキーの昇順ラジオボタンです。
     */
    private BaseRadioButton thirdUpOrderRdBtn = null;

    /**
     * 3 番目に優先されるキーの降順ラジオボタンです。
     */
    private BaseRadioButton thirdDwnOrderRdBtn = null;

    /**
     * 設定ボタンです。
     */
    private BaseButton setUpBtn = null;

    /**
     * 閉じるボタンです。
     */
    private BaseButton closeBtn = null;

    /**
     * 遷移パラメータ情報です。
     */
    private SortCondInputCP sortCondInputCP = null;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame 所有者
     * @param newListItem    優先されるキーのリスト項目の値
     */
    // CWK2-0143PT2 修正開始
//    public SortCondInputCL(AbstractFrame parentFrame,
//                           String[][] listItem) {
//
//        super(parentFrame);
//        this.firstListItem = listItem;
//        this.secondListItem = listItem;
//        this.thirdListItem = listItem;
    public SortCondInputCL(AbstractFrame newParentFrame,
                           String[][] newListItem) {

        super(newParentFrame);
        this.firstListItem = newListItem;
        this.secondListItem = newListItem;
        this.thirdListItem = newListItem;
    // CWK2-0143PT2 修正終了
        initialize();
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame    所有者
     * @param newFirstListItem  1 番目に優先されるキーのリスト項目の値
     * @param newSecondListItem 2 番目に優先されるキーのリスト項目の値
     * @param newThirdListItem  3 番目に優先されるキーのリスト項目の値
     */
    // CWK2-0143PT2 修正開始
//    public SortCondInputCL(AbstractFrame parentFrame,
//                           String[][] firstListItem,
//                           String[][] secondListItem,
//                           String[][] thirdListItem) {
//
//        super(parentFrame);
//        this.firstListItem = firstListItem;
//        this.secondListItem = secondListItem;
//        this.thirdListItem = thirdListItem;
    public SortCondInputCL(AbstractFrame newParentFrame,
                           String[][] newFirstListItem,
                           String[][] newSecondListItem,
                           String[][] newThirdListItem) {

        super(newParentFrame);
        this.firstListItem = newFirstListItem;
        this.secondListItem = newSecondListItem;
        this.thirdListItem = newThirdListItem;
    // CWK2-0143PT2 修正終了
        initialize();
    }


    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {

        // タイトルを設定
        this.setTitle(FUNCTION_NAME);
        // サイズを設定
        this.setSize(265, 265);
        // 所有者の中心に表示位置を設定
        this.setLocationRelativeTo(this.getParentFrame());
        // ウィンドウリスナーを登録
        this.addWindowListener(new DialogWindowAdapter());
        // 遷移パラメータ情報を設定
        this.sortCondInputCP = ((ISortCondInputCallBack) this.getParentFrame()).getSortCondInputCP();
        // コンテントペインを設定
        this.setContentPane(getMainPanel());

        // 1 番目に優先されるキーの順序ラジオボタンをグループ化
        ButtonGroup firstOrderBtnGrp = new ButtonGroup();
        firstOrderBtnGrp.add(firstUpOrderRdBtn);
        firstOrderBtnGrp.add(firstDwnOrderRdBtn);

        // 2 番目に優先されるキーの順序ラジオボタンをグループ化
        ButtonGroup secondOrderBtnGrp = new ButtonGroup();
        secondOrderBtnGrp.add(secondUpOrderRdBtn);
        secondOrderBtnGrp.add(secondDwnOrderRdBtn);

        // 3 番目に優先されるキーの順序ラジオボタンをグループ化
        ButtonGroup thirdOrderBtnGrp = new ButtonGroup();
        thirdOrderBtnGrp.add(thirdUpOrderRdBtn);
        thirdOrderBtnGrp.add(thirdDwnOrderRdBtn);

        // フォーカストラヴァーサルポリシーを生成
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        // 「1番目に優先されるキーのコンボボックス」をフォーカスオーダーの最初に設定
        order.addOrderComponent(firstCmbBx);
        // 「1番目に優先されるキーの昇順ラジオボタン」をフォーカスオーダーの次に設定
        order.addOrderComponent(firstUpOrderRdBtn);
        // 「1番目に優先されるキーの降順ラジオボタン」をフォーカスオーダーの次に設定
        order.addOrderComponent(firstDwnOrderRdBtn);
        // 「2番目に優先されるキーのコンボボックス」をフォーカスオーダーの次に設定
        order.addOrderComponent(secondCmbBx);
        // 「2番目に優先されるキーの昇順ラジオボタン」をフォーカスオーダーの次に設定
        order.addOrderComponent(secondUpOrderRdBtn);
        // 「2番目に優先されるキーの降順ラジオボタン」をフォーカスオーダーの次に設定
        order.addOrderComponent(secondDwnOrderRdBtn);
        // 「3番目に優先されるキーのコンボボックス」をフォーカスオーダーの次に設定
        order.addOrderComponent(thirdCmbBx);
        // 「3番目に優先されるキーの昇順ラジオボタン」をフォーカスオーダーの次に設定
        order.addOrderComponent(thirdUpOrderRdBtn);
        // 「3番目に優先されるキーの降順ラジオボタン」をフォーカスオーダーの次に設定
        order.addOrderComponent(thirdDwnOrderRdBtn);
        // 「設定ボタン」をフォーカスオーダーの次に設定
        order.addOrderComponent(setUpBtn);
        // 「閉じるボタン」をフォーカスオーダーの最後に設定
        order.addOrderComponent(closeBtn);
        // フォーカストラヴァーサルポリシーをフレームに設定
        this.setFocusTraversalPolicy(order);
    }


    /**
     * <p>[概 要] メインパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メインパネル
     */
    private BasePanel getMainPanel() {

        if (mainPanel == null) {
            mainPanel = new BasePanel();
            mainPanel.setLayout(null);
            mainPanel.add(getFirstLbl(), null);
            mainPanel.add(getFirstCmbBx(), null);
            mainPanel.add(getFirstUpOrderRdBtn(), null);
            mainPanel.add(getFirstDwnOrderRdBtn(), null);
            mainPanel.add(getSecondLbl(), null);
            mainPanel.add(getSecondCmbBx(), null);
            mainPanel.add(getSecondUpOrderRdBtn(), null);
            mainPanel.add(getSecondDwnOrderRdBtn(), null);
            mainPanel.add(getThirdLbl(), null);
            mainPanel.add(getThirdCmbBx(), null);
            mainPanel.add(getThirdUpOrderRdBtn(), null);
            mainPanel.add(getThirdDwnOrderRdBtn(), null);
            mainPanel.add(getSetUpBtn(), null);
            mainPanel.add(getCloseBtn(), null);
        }
        return mainPanel;
    }


    /**
     * <p>[概 要] 1 番目に優先されるキーのラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 1 番目に優先されるキーのラベル
     */
    private BaseLabel getFirstLbl() {

        if (firstLbl == null) {
            firstLbl = new BaseLabel("最優先されるキー");
            firstLbl.setLocation(10, 10);
            firstLbl.setSize(135, 25);
        }
        return firstLbl;
    }


    /**
     * <p>[概 要] 1 番目に優先されるキーのコンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 1 番目に優先されるキーのコンボボックス
     */
    private BaseComboBox getFirstCmbBx() {

        if (firstCmbBx == null) {
            firstCmbBx = new BaseComboBox();
            firstCmbBx.setLocation(10, 40);
            // CWK2-0028FC 追加行
            firstCmbBx.setSize(186, 25);

            int firstSize = firstListItem.length;
            for (int i = 0; i < firstSize; i++) {
                firstCmbBx.addBaseComboBoxItem(new FilterComboBoxItem(firstListItem[i][0], firstListItem[i][1], i));
            }

            firstCmbBx.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    firstCmbBxActionPerformed(e);
                }
            });
        }
        return firstCmbBx;
    }


    /**
     * <p>[概 要] 1 番目に優先されるキーの昇順ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 1 番目に優先されるキーの昇順ラジオボタン
     */
    private BaseRadioButton getFirstUpOrderRdBtn() {

        if (firstUpOrderRdBtn == null) {
            firstUpOrderRdBtn = new BaseRadioButton("昇順");
            // CWK2-0028FC 修正開始
//            firstUpOrderRdBtn.setLocation(170, 25);
            firstUpOrderRdBtn.setLocation(200, 25);
            // CWK2-0028FC 修正終了
        }
        return firstUpOrderRdBtn;
    }


    /**
     * <p>[概 要] 1 番目に優先されるキーの降順ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 1 番目に優先されるキーの降順ラジオボタン
     */
    private BaseRadioButton getFirstDwnOrderRdBtn() {

        if (firstDwnOrderRdBtn == null) {
            firstDwnOrderRdBtn = new BaseRadioButton("降順");
            // CWK2-0028FC 修正開始
//            firstDwnOrderRdBtn.setLocation(170, 45);
            firstDwnOrderRdBtn.setLocation(200, 45);
            // CWK2-0028FC 修正終了
        }
        return firstDwnOrderRdBtn;
    }


    /**
     * <p>[概 要] 2 番目に優先されるキーのラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 2 番目に優先されるキーのラベル
     */
    private BaseLabel getSecondLbl() {

        if (secondLbl == null) {
            secondLbl = new BaseLabel("２番目に優先されるキー");
            secondLbl.setLocation(10, 70);
            secondLbl.setSize(135, 25);
        }
        return secondLbl;
    }


    /**
     * <p>[概 要] 2 番目に優先されるキーのコンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 2 番目に優先されるキーのコンボボックス
     */
    private BaseComboBox getSecondCmbBx() {

        if (secondCmbBx == null) {
            secondCmbBx = new BaseComboBox();
            secondCmbBx.setLocation(10, 100);
            // CWK2-0028FC 追加行
            secondCmbBx.setSize(186, 25);

            int secondSize = secondListItem.length;
            for (int i = 0; i < secondSize; i++) {
                secondCmbBx.addBaseComboBoxItem(new FilterComboBoxItem(secondListItem[i][0], secondListItem[i][1], i));
            }

            secondCmbBx.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    secondCmbBxActionPerformed(e);
                }
            });
        }
        return secondCmbBx;
    }


    /**
     * <p>[概 要] 2 番目に優先されるキーの昇順ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 2 番目に優先されるキーの昇順ラジオボタン
     */
    private BaseRadioButton getSecondUpOrderRdBtn() {

        if (secondUpOrderRdBtn == null) {
            secondUpOrderRdBtn = new BaseRadioButton("昇順");
            // CWK2-0028FC 修正開始
//            secondUpOrderRdBtn.setLocation(170, 85);
            secondUpOrderRdBtn.setLocation(200, 85);
            // CWK2-0028FC 修正終了
        }
        return secondUpOrderRdBtn;
    }


    /**
     * <p>[概 要] 2 番目に優先されるキーの降順ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 2 番目に優先されるキーの降順ラジオボタン
     */
    private BaseRadioButton getSecondDwnOrderRdBtn() {

        if (secondDwnOrderRdBtn == null) {
            secondDwnOrderRdBtn = new BaseRadioButton("降順");
            // CWK2-0028FC 修正開始
//            secondDwnOrderRdBtn.setLocation(170, 105);
            secondDwnOrderRdBtn.setLocation(200, 105);
            // CWK2-0028FC 修正終了
        }
        return secondDwnOrderRdBtn;
    }


    /**
     * <p>[概 要] 3 番目に優先されるキーのラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 3 番目に優先されるキーのラベル
     */
    private BaseLabel getThirdLbl() {

        if (thirdLbl == null) {
            thirdLbl = new BaseLabel("３番目に優先されるキー");
            thirdLbl.setLocation(10, 130);
            thirdLbl.setSize(135, 25);
        }
        return thirdLbl;
    }


    /**
     * <p>[概 要] 3 番目に優先されるキーのコンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 3 番目に優先されるキーのコンボボックス
     */
    private BaseComboBox getThirdCmbBx() {

        if (thirdCmbBx == null) {
            thirdCmbBx = new BaseComboBox();
            thirdCmbBx.setLocation(10, 160);
            // CWK2-0028FC 追加行
            thirdCmbBx.setSize(186, 25);

            int thirdSize = thirdListItem.length;
            for (int i = 0; i < thirdSize; i++) {
                thirdCmbBx.addBaseComboBoxItem(new FilterComboBoxItem(thirdListItem[i][0], thirdListItem[i][1], i));
            }

            thirdCmbBx.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    thirdCmbBxActionPerformed(e);
                }
            });
        }
        return thirdCmbBx;
    }


    /**
     * <p>[概 要] 3 番目に優先されるキーの昇順ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 3 番目に優先されるキーの昇順ラジオボタン
     */
    private BaseRadioButton getThirdUpOrderRdBtn() {

        if (thirdUpOrderRdBtn == null) {
            thirdUpOrderRdBtn = new BaseRadioButton("昇順");
            // CWK2-0028FC 修正開始
//            thirdUpOrderRdBtn.setLocation(170, 145);
            thirdUpOrderRdBtn.setLocation(200, 145);
            // CWK2-0028FC 修正終了
        }
        return thirdUpOrderRdBtn;
    }


    /**
     * <p>[概 要] 3 番目に優先されるキーの降順ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 3 番目に優先されるキーの降順ラジオボタン
     */
    private BaseRadioButton getThirdDwnOrderRdBtn() {

        if (thirdDwnOrderRdBtn == null) {
            thirdDwnOrderRdBtn = new BaseRadioButton("降順");
            // CWK2-0028FC 修正開始
//            thirdDwnOrderRdBtn.setLocation(170, 165);
            thirdDwnOrderRdBtn.setLocation(200, 165);
            // CWK2-0028FC 修正終了
        }
        return thirdDwnOrderRdBtn;
    }


    /**
     * <p>[概 要] 設定ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定ボタン
     */
    private BaseButton getSetUpBtn() {

        if (setUpBtn == null) {
            setUpBtn = new BaseButton("設定");
            setUpBtn.setLocation(10, 200);
            setUpBtn.addActionListener(new DialogButtonAdapter(this));
            // CWK2-0143PT2 削除行
//            setUpBtn.addKeyListener(new DialogButtonAdapter(this));
        }
        return setUpBtn;
    }


    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 閉じるボタン
     */
    private BaseButton getCloseBtn() {

        if (closeBtn == null) {
            closeBtn = new BaseButton("閉じる");
            closeBtn.setLocation(135, 200);
            closeBtn.addActionListener(new DialogButtonAdapter(this));
            // CWK2-0143PT2 削除行
//            closeBtn.addKeyListener(new DialogButtonAdapter(this));
        }
        return closeBtn;
    }


    /**
     * <p>[概 要] 1 番目に優先されるキーのコンボボックスのアクションが発生すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void firstCmbBxActionPerformed(ActionEvent e) {

        // 選択された項目が空の場合
        if (firstCmbBx.getSelectedCode().equals(DEFAULT_CODE)) {
            firstUpOrderRdBtn.setSelected(true);

            secondCmbBx.setSelectedIndex(0);
            secondUpOrderRdBtn.setSelected(true);
            secondCmbBx.setEnabled(false);
            secondUpOrderRdBtn.setEnabled(false);
            secondDwnOrderRdBtn.setEnabled(false);

            thirdCmbBx.setSelectedIndex(0);
            thirdUpOrderRdBtn.setSelected(true);
            thirdCmbBx.setEnabled(false);
            thirdUpOrderRdBtn.setEnabled(false);
            thirdDwnOrderRdBtn.setEnabled(false);

            setUpBtn.setEnabled(false);
        } else {
            String[] selectedCode = new String[]{firstCmbBx.getSelectedCode()};
            secondCmbBx.filterItem(selectedCode);
            secondCmbBx.setEnabled(true);
            secondUpOrderRdBtn.setEnabled(true);
            secondDwnOrderRdBtn.setEnabled(true);

            setUpBtn.setEnabled(true);
        }
    }


    /**
     * <p>[概 要] 2 番目に優先されるキーのコンボボックスのアクションが発生すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void secondCmbBxActionPerformed(ActionEvent e) {

        // 2番目に優先されるキーとして選択されたリスト項目のインデックスが初期値の場合
        if (secondCmbBx.getSelectedIndex() < 0) {
            return;
        }

        // 選択された項目が空の場合
        if (secondCmbBx.getSelectedCode().equals(DEFAULT_CODE)) {
            secondUpOrderRdBtn.setSelected(true);

            thirdCmbBx.setSelectedIndex(0);
            thirdUpOrderRdBtn.setSelected(true);
            thirdCmbBx.setEnabled(false);
            thirdUpOrderRdBtn.setEnabled(false);
            thirdDwnOrderRdBtn.setEnabled(false);
        } else {
            String[] selectedCode = new String[]{firstCmbBx.getSelectedCode(), secondCmbBx.getSelectedCode()};
            thirdCmbBx.filterItem(selectedCode);
            thirdCmbBx.setEnabled(true);
            thirdUpOrderRdBtn.setEnabled(true);
            thirdDwnOrderRdBtn.setEnabled(true);
        }
    }


    /**
     * <p>[概 要] 3 番目に優先されるキーのコンボボックスのアクションが発生すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void thirdCmbBxActionPerformed(ActionEvent e) {

        // 3番目に優先されるキーとして選択されたリスト項目のインデックスが初期値の場合
        if (thirdCmbBx.getSelectedIndex() < 0) {
            return;
        }

        // 選択された項目が空の場合
        if (thirdCmbBx.getSelectedCode().equals(DEFAULT_CODE)) {
            thirdUpOrderRdBtn.setSelected(true);
        }
    }


    /**
     * <p>[概 要] ダイアログのボタンを押下すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 親フレームに押下結果を返してダイアログを破棄します。</p>
     * @param e アクションイベント
     */
    protected void buttonActionPerformed(ActionEvent e) {

        // 設定ボタンが押下された場合
        if (e.getSource() == setUpBtn) {
            // 現在の遷移パラメータ情報を前回の遷移パラメータ情報として保有
            sortCondInputCP.save();

            // 1番目に優先されるキーとして選択されたリスト項目のインデックスを設定
            FilterComboBoxItem firstCmbBxItm = (FilterComboBoxItem) firstCmbBx.getSelectedItem();
            sortCondInputCP.setFirstSelectedIndex(firstCmbBxItm.getSelectedIndex());

            // 2番目に優先されるキーとして選択されたリスト項目のインデックスを設定
            FilterComboBoxItem secondCmbBxItm = (FilterComboBoxItem) secondCmbBx.getSelectedItem();
            sortCondInputCP.setSecondSelectedIndex(secondCmbBxItm.getSelectedIndex());

            // 3番目に優先されるキーとして選択されたリスト項目のインデックスを設定
            FilterComboBoxItem thirdCmbBxItm = (FilterComboBoxItem) thirdCmbBx.getSelectedItem();
            sortCondInputCP.setThirdSelectedIndex(thirdCmbBxItm.getSelectedIndex());

            // 1番目に優先されるキーの並べ替え順序を示すフラグを設定
            sortCondInputCP.setFirstOrderFlag(firstUpOrderRdBtn.isSelected());

            // 2番目に優先されるキーの並べ替え順序を示すフラグを設定
            sortCondInputCP.setSecondOrderFlag(secondUpOrderRdBtn.isSelected());

            // 3番目に優先されるキーの並べ替え順序を示すフラグを設定
            sortCondInputCP.setThirdOrderFlag(thirdUpOrderRdBtn.isSelected());

            // 遷移パラメータ情報を通知
            ((ISortCondInputCallBack) this.getParentFrame()).sortCondInputCallBack(sortCondInputCP);
        }
        // 並べ替え条件入力画面を終了
        this.closeDialog();
    }


    /**
     * <p>[概 要] ダイアログでキーを離したときに呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 親フレームにキーを離された結果を返してダイアログを破棄します。</p>
     * <p>[履 歴] CWK2-0143PT2 対応により削除。</p>
     * @param e キーイベント
     */
//    protected void dialogKeyReleased(KeyEvent e) {
//
//        // 設定ボタンを離した場合
//        if (e.getSource() == setUpBtn) {
//            // 現在の遷移パラメータ情報を前回の遷移パラメータ情報として保有
//            sortCondInputCP.save();
//
//            // 1番目に優先されるキーとして選択されたリスト項目のインデックスを設定
//            FilterComboBoxItem firstCmbBxItm = (FilterComboBoxItem) firstCmbBx.getSelectedItem();
//            sortCondInputCP.setFirstSelectedIndex(firstCmbBxItm.getSelectedIndex());
//
//            // 2番目に優先されるキーとして選択されたリスト項目のインデックスを設定
//            FilterComboBoxItem secondCmbBxItm = (FilterComboBoxItem) secondCmbBx.getSelectedItem();
//            sortCondInputCP.setSecondSelectedIndex(secondCmbBxItm.getSelectedIndex());
//
//            // 3番目に優先されるキーとして選択されたリスト項目のインデックスを設定
//            FilterComboBoxItem thirdCmbBxItm = (FilterComboBoxItem) thirdCmbBx.getSelectedItem();
//            sortCondInputCP.setThirdSelectedIndex(thirdCmbBxItm.getSelectedIndex());
//
//            // 1番目に優先されるキーの並べ替え順序を示すフラグを設定
//            sortCondInputCP.setFirstOrderFlag(firstUpOrderRdBtn.isSelected());
//
//            // 2番目に優先されるキーの並べ替え順序を示すフラグを設定
//            sortCondInputCP.setSecondOrderFlag(secondUpOrderRdBtn.isSelected());
//
//            // 3番目に優先されるキーの並べ替え順序を示すフラグを設定
//            sortCondInputCP.setThirdOrderFlag(thirdUpOrderRdBtn.isSelected());
//
//            // 遷移パラメータ情報を通知
//            ((ISortCondInputCallBack) this.getParentFrame()).sortCondInputCallBack(sortCondInputCP);
//        }
//        // 並べ替え条件入力画面を終了
//        this.closeDialog();
//    }


    /**
     * <p>[概 要] ダイアログ終了時に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e ウインドウイベント
     */
    protected void closeActionPerformed(WindowEvent e) {

        // 並べ替え条件入力画面を終了
        this.closeDialog();
    }


    /**
     * <p>[概 要] 並べ替え条件入力画面の初期情報を表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 親フレームを使用不可能に設定します。</p>
     */
    public void displaySortCondInput() {

        // 前回選択されたリスト項目のインデックスを元にコンボボックスアイテムを取得
        Object firstObj = firstCmbBx.getItemAt(sortCondInputCP.getFirstSelectedIndex());
        Object secondObj = secondCmbBx.getItemAt(sortCondInputCP.getSecondSelectedIndex());
        Object thirdObj = thirdCmbBx.getItemAt(sortCondInputCP.getThirdSelectedIndex());

        // 1 番目に優先されるキーのコンボボックスアイテムがない場合(初期値)
        if (firstObj == null) {

            firstCmbBx.setSelectedIndex(0);
        } else {

            firstCmbBx.setSelectedItem(firstObj);
            firstUpOrderRdBtn.setSelected(sortCondInputCP.isFirstOrderAscending());
            firstDwnOrderRdBtn.setSelected(!sortCondInputCP.isFirstOrderAscending());

            // 2 番目に優先されるキーのコンボボックスアイテムがない場合(初期値)
            if (secondObj == null) {

                secondCmbBx.setSelectedIndex(0);
            } else {

                secondCmbBx.setSelectedItem(secondObj);
                secondUpOrderRdBtn.setSelected(sortCondInputCP.isSecondOrderAscending());
                secondDwnOrderRdBtn.setSelected(!sortCondInputCP.isSecondOrderAscending());

                // 3 番目に優先されるキーのコンボボックスアイテムがない場合(初期値)
                if (thirdObj == null) {

                    thirdCmbBx.setSelectedIndex(0);
                } else {

                    thirdCmbBx.setSelectedItem(thirdObj);
                    thirdUpOrderRdBtn.setSelected(sortCondInputCP.isThirdOrderAscending());
                    thirdDwnOrderRdBtn.setSelected(!sortCondInputCP.isThirdOrderAscending());
                }
            }
        }
        // 並べ替え条件入力画面をダイアログを表示
        this.showDialog();
    }


    /**
     * <p>[概 要] フィルタリング機能を実装したコンボボックスアイテムです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 西村 正英
     */
    class FilterComboBoxItem extends BaseComboBoxItem {

        /**
         * 優先されるキーとして選択されたリスト項目のインデックスです。
         */
        private int selectedIndex = NullValueConstants.INT_NULL;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param view          表示文字列
         * @param code          コード
         * @param selectedIndex 優先されるキーとして選択されたリスト項目のインデックス
         */
        public FilterComboBoxItem(String view, String code, int selectedIndex) {

            super(view, code);
            this.selectedIndex = selectedIndex;
        }

        /**
         * <p>[概 要] コンボボックスアイテムの値を表示するかどうかを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param obj 比較するコード
         * @return 表示するなら true、そうでなければ false
         */
        protected boolean isAgreement(Object obj) {

            String[] selectedCode = (String[]) obj;
            if (selectedCode.length == 1) {
                if (this.getCode().equals(selectedCode[0])) {
                    return false;
                }
            } else if (selectedCode.length == 2) {
                if (this.getCode().equals(selectedCode[0]) || this.getCode().equals(selectedCode[1])) {
                    return false;
                }
            }
            return true;
        }

        /**
         * <p>[概 要] 優先されるキーとして選択されたリスト項目のインデックスを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 優先されるキーとして選択されたリスト項目のインデックス
         */
        public int getSelectedIndex() {

            return selectedIndex;
        }

    }

}

/*
 * $Log: SortCondInputCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */