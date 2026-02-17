package jp.co.ntt_f.ops.client.base.gui.widgets;

import javax.swing.JCheckBox;

/**
 * <p>[概 要] 汎用テーブルの単行です。</p>
 * <p>[詳 細] このクラスは単行の行グループです。
 *            よって単行のみしか使用しない場合は以下のように使用します。
 * <pre>
 * BaseTableRow tableRow = new BaseTableRow(3);
 * BaseTable.addTableRowGroup(tableRow);
 * </pre></p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, JClass 6.3</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 福井 紀隆
 * @see BaseTableDataModel
 */
public class BaseTableRow extends BaseTableRowGroup implements IBaseTableRow {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * セルの値です。
     */
    protected BaseTableCellItem[] cells;

    /**
     * 所属されているグループです。
     */
    protected IBaseTableRowGroup tableRowGroup;

    /**
     * 所属するグループのインデックスです。
     */
    private int groupRowIndex = 0;

    /**
     * 行の表示フラグです。
     */
    private boolean hidden;

    /**
     * 行の高さです。
     * -1のときはテーブルの設定が使われます。
     */
    private int height = -1;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newColumnSize カラムサイズ
     */
    public BaseTableRow(int newColumnSize) {

        this(newColumnSize, false);

    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newColumnSize カラムサイズ
     * @param newHidden     行の表示フラグ
     */
    public BaseTableRow(int newColumnSize, boolean newHidden) {

        super(newColumnSize, 0);
        this.columnSize = newColumnSize;
        this.hidden = newHidden;
        initialize();

    }



    /**
     * <p>[概 要] 指定されたカラムインデックスのセルスタイルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnIndex カラムインデックス
     * @return セルスタイル
     * @see jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow#getCellStyleAt(int)
     */
    public BaseCellStyle getCellStyleAt(int columnIndex) {

        if (0 <= columnIndex && columnIndex <= columnSize) {

            if (cells[columnIndex] != null) {
                return cells[columnIndex].getCellStyle();
            }
        }
        return null;
    }
    
    // TODO JTable 追加開始
    /**
     * <p>[概 要] 指定されたカラムインデックスのセルスタイルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnIndex カラムインデックス
     * @return セルスタイル
     * @see jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow#getCellStyleAt(int)
     */
    public BaseJTableCellStyle getJTableCellStyleAt(int columnIndex) {

        if (0 <= columnIndex && columnIndex <= columnSize) {

            if (cells[columnIndex] != null) {
                return cells[columnIndex].getJTableCellStyle();
            }
        }
        return null;
    }
    // 追加終了



    /**
     * <p>[概 要] グループに帰属する行の数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return グループに帰属する行の数
     * @see jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup#getGroupRowCount()
     */
    public int getGroupRowCount() {

        // このインスタンスは1行をあらわすので必ず１を返します。
        return 1;
    }


    /**
     * <p>[概 要] 所属するグループに対するこの行のインデックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 所属するグループのインデックス
     * @see jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow#getGroupRowIndex()
     */
    public int getGroupRowIndex() {

        return groupRowIndex;
    }


    /**
     * <p>[概 要] 指定されたカラムインデックスのセルアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnIndex カラムインデックス
     * @return セルアイテム
     * @see jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow#getTableCellItemAt(int)
     */
    public BaseTableCellItem getTableCellItemAt(int columnIndex) {

        if (0 <= columnIndex && columnIndex <= columnSize) {

            if (cells[columnIndex] != null) {
                return cells[columnIndex];
            }
        }
        return null;
    }


    /**
     * <p>[概 要] 指定されたグループの行インデックスの行を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param groupIndex グループのインデックス
     * @return 行
     */
    public IBaseTableRow getTableRow(int groupIndex) {

        return this;
    }


    /**
     * <p>[概 要] 所属するグループを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 所属するグループ
     * @see jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow#getTableRowGroup()
     */
    public IBaseTableRowGroup getTableRowGroup() {

        return tableRowGroup;
    }


    /**
     * <p>[概 要] 指定されたカラムインデックスのセルの値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnIndex カラムインデックス
     * @return 値
     * @see jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow#getValueAt(int)
     */
    public Object getValueAt(int columnIndex) {

        if (0 <= columnIndex && columnIndex < columnSize) {

            if (cells[columnIndex] != null) {
                return cells[columnIndex].getValue();
            }
        }
        return null;
    }


    /**
     * <p>[概 要] 指定されたカラムインデックスのセルスタイルを設定する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cellStyle セルスタイル
     * @param columnIndex カラムインデックス
     */
    public void setCellStyleAt(BaseCellStyle cellStyle, int columnIndex) {

        if (0 <= columnIndex && columnIndex <= columnSize) {

            if (cells[columnIndex] != null) {
                cells[columnIndex].setCellStyle(cellStyle);
            }
        }
    }
    
    // TODO JTable 追加開始
    /**
     * <p>[概 要] 指定されたカラムインデックスのセルスタイルを設定する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cellStyle セルスタイル
     * @param columnIndex カラムインデックス
     */
    public void setJTableCellStyleAt(BaseJTableCellStyle cellStyle, int columnIndex) {

        if (0 <= columnIndex && columnIndex <= columnSize) {

            if (cells[columnIndex] != null) {
                cells[columnIndex].setJTableCellStyle(cellStyle);
            }
        }
    }
    // 追加終了


    /**
     * <p>[概 要] 所属するグループのインデックスを設定する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGroupRowIndex 所属するグループのインデックス
     * @see jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow#setGroupRowIndex(int)
     */
    public void setGroupRowIndex(int newGroupRowIndex) {

        this.groupRowIndex = newGroupRowIndex;

    }


    /**
     * <p>[概 要] 所属するグループを設定する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTableRowGroup 所属するグループ
     */
    public void setTableRowGroup(IBaseTableRowGroup newTableRowGroup) {

        this.tableRowGroup = newTableRowGroup;
    }


    /**
     * <p>[概 要] 指定されたカラムインデックスのセルに値を設定する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 値
     * @param columnIndex カラムインデックス
     * @see jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow#setValueAt(java.lang.Object, int)
     */
    public void setValueAt(Object value, int columnIndex) {

        if (0 <= columnIndex && columnIndex <= columnSize) {

            if (cells[columnIndex] != null) {
                cells[columnIndex].setValue(value);
            }
        }
    }

    /**
     * <p>[概 要] 文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     * @see java.lang.Object#toString()
     */
    public String toString() {

        StringBuffer sb = new StringBuffer(3000);
        for (int i = 0; i < cells.length; i++) {
            if (0 < i) {
                sb.append(',');
            }
            sb.append(cells[i].getValue());
        }
        sb.append('\n');
        return sb.toString();

    }


    /**
     * <p>[概 要] 初期設定を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     */
    protected void initialize() {

        cells = new BaseTableCellItem[columnSize];
        for (int i = 0; i < columnSize; i++) {
            cells[i] = new BaseTableCellItem();
        }
        tableRowGroup = this;
    }


    /**
     * <p>[概 要] 行の高さを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 行の高さ
     */
    public int getHeight() {

        return height;
    }


    /**
     * <p>[概 要] 行の高さを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHeight 行の高さ
     */
    public void setHeight(int newHeight) {

        this.height = newHeight;
    }


    /**
     * <p>[概 要] 行の表示フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 行の表示フラグ
     */
    public boolean isHidden() {

        return hidden;
    }


    /**
     * <p>[概 要] 行の表示フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHidden 行の表示フラグ
     */
    public void setHidden(boolean newHidden) {

        this.hidden = newHidden;
    }


    /**
     * <p>[概 要] 指定されたカラムインデックスにセルアイテムを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cellItem セルアイテム
     * @param columnIndex カラムインデックス
     */
    public void setTableCellItemAt(BaseTableCellItem cellItem, int columnIndex) {

        if (0 <= columnIndex && columnIndex <= columnSize) {

            if (cells[columnIndex] != null) {
                cells[columnIndex] = cellItem;
            }
        }
    }

}


/*
 * $Log$
 */