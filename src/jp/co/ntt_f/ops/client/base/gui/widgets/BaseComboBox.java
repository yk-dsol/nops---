package jp.co.ntt_f.ops.client.base.gui.widgets;

import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.util.Vector;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import javax.swing.plaf.basic.BasicComboBoxEditor;
import jp.co.ntt_f.ops.client.base.util.AlphaNumericPlainDocument;
import jp.co.ntt_f.ops.client.base.util.BasePlainDocument;
import jp.co.ntt_f.ops.client.base.util.NumericPlainDocument;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;


/**
 * <p>[概 要] 汎用コンボボックスです。</p>
 * <p>[詳 細] アイテムは必ず BaseComboBoxItem 及びそれを継承したオブジェクトを設定します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 */
public class BaseComboBox extends JComboBox {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BaseComboBox.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デフォルトの幅です。
     */
    private static final int DEFAULT_WIDTH = 150;

    /**
     * デフォルトの高さです。
     */
    private static final int DEFAULT_HEIGHT = 25;

    /**
     * アイテムです。
     */
    private Vector itemList;

    /**
     * ソートフラグです。
     */
    private boolean sort = false;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BaseComboBox() {
        this(50);
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param itemSize アイテムサイズ
     */
    public BaseComboBox(int itemSize) {
        super();
        itemList = new Vector(1, itemSize);
        setSize(DEFAULT_WIDTH, DEFAULT_HEIGHT);
        setBackground(BaseColorConstants.BACK_WIDGETS_FIELD);
        setForeground(BaseColorConstants.FORE_WIDGETS);
        JTextField txtFld = (JTextField) ((BasicComboBoxEditor) editor).getEditorComponent();
        txtFld.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {

                ((JTextField) e.getSource()).setCaretPosition(0);
            }
        });
    }


    /**
     * <p>[概 要] コンボボックスにテキストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param text テキスト
     */
    public void setText(String text) {

        JTextField txtFld = (JTextField) ((BasicComboBoxEditor) editor).getEditorComponent();
        txtFld.setText(text);
    }


    /**
     * <p>[概 要] このコンポーネントが有効かどうかを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param enabled このコンポーネントを有効化する場合は true、そうでない場合は false
     */
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        JTextField txtFld = (JTextField) ((BasicComboBoxEditor) editor).getEditorComponent();
        // 有効化する場合
        if (enabled) {
            setBackground(BaseColorConstants.BACK_WIDGETS_FIELD);
            txtFld.setBackground(BaseColorConstants.BACK_WIDGETS_FIELD);
        } else {
            setBackground(BaseColorConstants.BACK_WIDGETS_ENABLEDFIELD);
            txtFld.setBackground(BaseColorConstants.BACK_WIDGETS_ENABLEDFIELD);
        }
    }


    /**
     * <p>[概 要] 入力状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param arg0 入力状態フラグ
     */
    public void setEditable(boolean arg0) {
        super.setEditable(arg0);
        JTextField txtFld = (JTextField) ((BasicComboBoxEditor) editor).getEditorComponent();
        // 入力状態フラグを判定
        if (arg0) {
            setBackground(BaseColorConstants.BACK_WIDGETS_FIELD);
            txtFld.setBackground(BaseColorConstants.BACK_WIDGETS_FIELD);
        }
    }


    /**
     * <p>[概 要] 入力可能なバイト数及び半角数字のみにするかどうかを設定します。</p>
     * <p>[詳 細] isNumberFlg が true の場合は、半角数字のみ入力可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * @param limit       バイト数
     * @param isNumberFlg 半角数字フラグ
     */
    public void setLimitLen(int limit, boolean isNumberFlg) {
        JTextField txtFld = (JTextField) ((BasicComboBoxEditor) editor).getEditorComponent();
        if (isNumberFlg) {
            txtFld.setDocument(new NumericPlainDocument(limit));
        } else {
            txtFld.setDocument(new BasePlainDocument(limit, false));
        }
    }


    /**
     * <p>[概 要] 入力可能なバイト数を設定します。</p>
     * <p>[詳 細] 半角英数字のみ入力可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * @param limit バイト数
     */
    public void setAlphaNumericLimitLen(int limit) {
        JTextField txtFld = (JTextField) ((BasicComboBoxEditor) editor).getEditorComponent();
        txtFld.setDocument(new AlphaNumericPlainDocument(limit));
    }


    /**
     * <p>[概 要] コンボボックスアイテムを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param comboBoxItem 追加するコンボボックスアイテム
     */
    public void addBaseComboBoxItem(BaseComboBoxItem comboBoxItem) {
        if (sort) {
            this.addSortItem(comboBoxItem);
            this.addSortItemList(comboBoxItem);
        } else {
            super.addItem(comboBoxItem);
            itemList.addElement(comboBoxItem);
        }
    }


    /**
     * <p>[概 要] 表示文字列のフィルタリングを実行します。</p>
     * <p>[詳 細] 引数と一致するアイテムのみをコンボボックスリストに表示します。<br/>
     *            この機能を使用するには BaseComboBoxItem の isAgreement(Object) を<br/>
     *            継承する必要があります。</p>
     * <p>[備 考] 特にありません。</p>
     * @param related 表示文字列のフィルタ条件
     */
    public void filterItem(Object related) {
        if (related != null) {
            super.removeAllItems();
            int size = itemList.size();
            for (int i = 0; i < size; i++) {
                BaseComboBoxItem item = (BaseComboBoxItem) itemList.get(i);
                if (item != null && item.isAgreement(related)) {
                    super.addItem(item);
                }
            }
        } else {
            super.removeAllItems();
            int size = itemList.size();
            for (int i = 0; i < size; i++) {
                BaseComboBoxItem item = (BaseComboBoxItem) itemList.get(i);
                super.addItem(item);
            }
        }
    }


    /**
     * <p>[概 要] 指定されたインデックスのコンボボックスアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param index インデックス
     * @return 指定されたインデックスのコンボボックスアイテム
     */
    public BaseComboBoxItem getBaseComboBoxItemAt(int index) {
        return (BaseComboBoxItem) super.getItemAt(index);
    }


    /**
     * <p>[概 要] 選択されているコンボボックスアイテムのコード値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 選択されていない場合は null を返します。</p>
     * @return 選択されているコンボボックスアイテムのコード値
     */
    public String getSelectedCode() {
        Object selectedItem = super.getSelectedItem();
        if (selectedItem == null) {
            return null;
        }
        if (selectedItem instanceof BaseComboBoxItem) {
            return ((BaseComboBoxItem) selectedItem).getCode();
        } else {
            return selectedItem.toString();
        }
    }


    /**
     * <p>[概 要] コンボボックスアイテムをすべて削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void removeAllBaseComboBoxItem() {
        super.removeAllItems();
        itemList.clear();
    }


    /**
     * <p>[概 要] 指定されたコンボボックスアイテムを削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param anObject コンボボックスアイテム
     */
    public void removeBaseComboBoxItem(BaseComboBoxItem anObject) {
        super.removeItem(anObject);
        itemList.remove(anObject);
    }


    /**
     * <p>[概 要] 指定されたインデックスのコンボボックスアイテムを削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param anIndex インデックス
     */
    public void removeBaseComboBoxItemAt(int anIndex) {
        Object obj = super.getItemAt(anIndex);
        super.removeItemAt(anIndex);
        itemList.remove(obj);
    }


    /**
     * <p>[概 要] ソートフラグを設定します。</p>
     * <p>[詳 細] この機能を使用するには BaseComboBoxItem の compareTo(Object) を<br/>
     *            継承する必要があります。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSort ソートフラグ
     */
    public void setSort(boolean newSort) {
        this.sort = newSort;
    }


    /**
     * <p>[概 要] 表示文字列のコンボボックスアイテムのソートを実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param addItem コンボボックスアイテム
     * @return インデックス
     */
    private int addSortItem(BaseComboBoxItem addItem) {

        int size = super.getItemCount();

        for (int i = 0; i < size; i++) {
            Object item = super.getItemAt(i);
            if (addItem.compareTo(item) < 0) {
                super.insertItemAt(addItem, i);
                return i;
            }
        }
        super.addItem(addItem);
        return size;
    }


    /**
     * <p>[概 要] 全体(非表示を含め)のコンボボックスアイテムのソートを実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param addItem コンボボックスアイテム
     * @return インデックス
     */
    private int addSortItemList(BaseComboBoxItem addItem) {

        int size = itemList.size();

        for (int i = 0; i < size; i++) {
            Object item = itemList.get(i);
            if (addItem.compareTo(item) < 0) {
                itemList.insertElementAt(addItem, i);
                return i;
            }
        }
        itemList.addElement(addItem);
        return size;
    }

}


/*
 * $Log: BaseComboBox.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */