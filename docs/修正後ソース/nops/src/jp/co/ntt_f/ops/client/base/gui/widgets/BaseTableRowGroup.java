package jp.co.ntt_f.ops.client.base.gui.widgets;

import java.util.List;
import java.util.ArrayList;
import com.klg.jclass.table.JCCellRange;
import com.klg.jclass.table.JCTableEnum;


/**
 * <p>[概 要] 行グループです。</p>
 * <p>[詳 細] 汎用テーブルで単行複数を１グループとして扱うクラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, JClass 6.3</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 福井 紀隆
 */
public class BaseTableRowGroup implements IBaseTableRowGroup {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 所属している汎用テーブルデータモデルです。
     */
    protected BaseTableDataModel baseTableDataModel;
    // JTable対応で追加
    protected BaseJTableDataModel baseJTableDataModel;

    /**
     * カラムサイズです。
     */
    protected int columnSize;

    /**
     * 行情報です。
     */
    protected ArrayList tableRows;

    /**
     * ツールチップテキストのリストです。
     */
    protected List toolTipText;

    /**
     * 選択可能状態です。
     */
    protected boolean selectable;

    /**
     * 選択可能状態です。
     */
    protected boolean selected;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newColumnSize カラムサイズ
     */
    public BaseTableRowGroup(int newColumnSize) {

        this(newColumnSize, 10);
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newColumnSize カラムサイズ
     * @param rowCapcety    行の容量
     */
    public BaseTableRowGroup(int newColumnSize, int rowCapcety) {

        this.columnSize = newColumnSize;
        tableRows = new ArrayList(rowCapcety);
        selectable = true;
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newColumnSize       カラムサイズ
     * @param rowCapcety          行の容量
     * @param rowCapcetyIncrement 使いません
     */
    public BaseTableRowGroup(int newColumnSize, int rowCapcety, int rowCapcetyIncrement) {

        this(newColumnSize, rowCapcety);
    }


    /**
     * <p>[概 要] グループの最下行に行を追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param tableRow 行
     */
    public void addTableRow(IBaseTableRow tableRow) {

        // インデックスを登録
        tableRow.setGroupRowIndex(this.getGroupRowCount());

        // このグループを登録する
        tableRow.setTableRowGroup(this);

        // このグループが所属しているテーブルデータモデルを登録する。
        tableRow.setBaseTableDataModel(baseTableDataModel);
        
        // 行追加
        tableRows.add(tableRow);

    }


    /**
     * <p>[概 要] 指定されたセルにツールチップ文字列を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param row 指定されたセルの行インデックス
     * @param column 指定されたセルの列インデックス
     * @param text ツールチップ文字列
     */
    public void addToolTipText(int row, int column, String text) {

        this.addToolTipText(new JCCellRange(row, column, row, column), text);

    }


    /**
     * <p>[概 要] 指定された行にツールチップ文字列を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param row 指定された行
     * @param text ツールチップ文字列
     */
    public void addToolTipText(int row, String text) {

        this.addToolTipText(new JCCellRange(row, JCTableEnum.ALL, row, JCTableEnum.ALL),
                        text);
    }


    /**
     * <p>[概 要] 指定されたセル範囲にツールチップ文字列を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param range 指定されたセル範囲
     * @param text ツールチップ文字列
     */
    // JTable対応で修正
    public void addToolTipText(JCCellRange range, String text) {

        if (toolTipText == null) {
            toolTipText = new ArrayList();
        }

        // セル範囲でツールチップ文字列を設定
        toolTipText.add(new BaseToolTipValue(range, text));

    }
    // JTable対応で追加
    public void addToolTipText(BaseJTableCellRange range, String text) {

        if (toolTipText == null) {
            toolTipText = new ArrayList();
        }

        // セル範囲でツールチップ文字列を設定
        toolTipText.add(new BaseToolTipValue(range, text));

    }

    /**
     * <p>[概 要] このグループが所属している汎用テーブルデータモデルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 汎用テーブルデータモデル
     */
    public BaseTableDataModel getBaseTableDataModel() {

        return baseTableDataModel;
    }
    
    // JTable対応で追加開始
    public BaseJTableDataModel getBaseJTableDataModel() {

        return baseJTableDataModel;
    }
    // 追加終了


    /**
     * <p>[概 要] カラムサイズを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return カラムサイズ
     */
    public int getColumnSize() {

        return columnSize;
    }


    /**
     * <p>[概 要] グループに帰属する行の数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return グループに帰属する行の数
     */
    public int getGroupRowCount() {

        return tableRows.size();
    }
    
    // JTable対応で追加開始
    /**
     * <p>[概 要] 画面に表示されているグループに帰属する行の数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return グループに帰属する行の数
     */
    public int getViewGroupRowCount() {
        
        // 画面に表示されている行数のカウント変数
        int viewRowCnt = 0;

        for(int i = 0; i < tableRows.size(); i++) {
            
            // 画面に表示されている行だった場合カウント+1
            if(!((IBaseTableRow) tableRows.get(i)).isHidden()) {
                viewRowCnt ++;
            }
        }
        
        return viewRowCnt;
    }
    // 追加終了


    /**
     * <p>[概 要] 指定されたグループの行インデックスの行を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param groupIndex グループのインデックス
     * @return 行
     */
    public IBaseTableRow getTableRow(int groupIndex) {

        if (0 <= groupIndex && groupIndex < tableRows.size()) {
            return (IBaseTableRow) tableRows.get(groupIndex);
        }
        return null;
    }


    /**
     * <p>[概 要] 汎用テーブルに表示するツールチップテキストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ツールチップテキストのリスト
     */
    public List getToolTipText() {

        return toolTipText;
    }


    /**
     * <p>[概 要] 指定されたグループの行インデックスへ行を挿入します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param groupIndex グループのインデックス
     * @param tableRow 行
     */
    public void insertTableRow(int groupIndex, IBaseTableRow tableRow) {

        if (0 <= groupIndex && groupIndex < tableRows.size()) {

            // このグループを登録する
            tableRow.setTableRowGroup(this);

            // このグループが所属しているテーブルデータモデルを登録する
            tableRow.setBaseTableDataModel(baseTableDataModel);

            // インデックスを登録
            tableRow.setGroupRowIndex(this.getGroupRowCount());

            // 行挿入
            this.tableRows.add(groupIndex, tableRow);

            for (int i = groupIndex + 1; i < this.getGroupRowCount(); i++) {

                IBaseTableRow tmpRow = this.getTableRow(i);

                if (tmpRow != null) {

                    // インデックスを1ずつずらす。
                    tmpRow.setGroupRowIndex(i);
                }
            }

        }
    }


    /**
     * <p>[概 要] 行削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param tableRow 行
     * @return リストが指定された要素を保持している場合は true
     */
    public boolean removeTableRow(IBaseTableRow tableRow) {

        // このグループの登録を削除する。
        tableRow.setTableRowGroup(null);
        tableRow.setBaseTableDataModel(null);
        tableRow.setGroupRowIndex(-1);

        // 削除。
        boolean remove = tableRows.remove(tableRow);

        if (remove) {
            synchronized (tableRows) {

                for (int i = tableRow.getGroupRowIndex(); i < tableRows.size(); i++) {
                    IBaseTableRow tmp = (IBaseTableRow) tableRows.get(i);
                    if (tmp != null) {
                        tmp.setGroupRowIndex(i);
                    }
                }
            }
        }
        return remove;
    }


    /**
     * <p>[概 要] 指定されたグループの行インデックスの行を削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param groupIndex グループの行インデックス
     * @return 削除した行
     */
    public IBaseTableRow removeTableRow(int groupIndex) {

        if (0 <= groupIndex && groupIndex < tableRows.size()) {
            synchronized (tableRows) {

                IBaseTableRow tableRow = (IBaseTableRow) tableRows.remove(groupIndex);

                for (int i = groupIndex; i < tableRows.size(); i++) {
                    Object obj = tableRows.get(i);
                    if (obj != null) {
                        IBaseTableRow tmp = (IBaseTableRow) obj;

                        // グループのインデックスを１ずつずらす。
                        tmp.setGroupRowIndex(i);
                    }
                }

                // 削除した行のグループの登録を削除する。
                tableRow.setTableRowGroup(tableRow);
                tableRow.setGroupRowIndex(0);
                // 削除した行を返す。
                return tableRow;
            }
        }
        return null;

    }


    /**
     * <p>[概 要] 汎用テーブルデータモデルを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBaseTableDataModel 汎用テーブルデータモデル
     */
    public void setBaseTableDataModel(BaseTableDataModel newBaseTableDataModel) {

        this.baseTableDataModel = newBaseTableDataModel;
        for (int i = 0; i < tableRows.size(); i++) {
            IBaseTableRow tmp = (IBaseTableRow) tableRows.get(i);
            if (tmp != null) {
                tmp.setBaseTableDataModel(newBaseTableDataModel);
            }
        }
    }
    // JTable対応で追加開始
    public void setBaseJTableDataModel(BaseJTableDataModel newBaseTableDataModel) {

        this.baseJTableDataModel = newBaseTableDataModel;
        for (int i = 0; i < tableRows.size(); i++) {
            IBaseTableRow tmp = (IBaseTableRow) tableRows.get(i);
            if (tmp != null) {
                tmp.setBaseJTableDataModel(newBaseTableDataModel);
            }
        }
    }
    // 追加終了


    /**
     * <p>[概 要] 文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        return tableRows.toString();
    }


    /**
     * <p>[概 要] 選択可能状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 選択可能状態
     */
    public boolean isSelectable() {

        return selectable;
    }


    /**
     * <p>[概 要] 選択可能状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSelectable 選択可能状態
     */
    public void setSelectable(boolean newSelectable) {

        selectable = newSelectable;

        if (!this.isSelectable()) {
            selected = false;
        }
    }


    /**
     * <p>[概 要] 選択状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 選択状態
     */
    public boolean isSelected() {

        return selectable && selected;
    }


    /**
     * <p>[概 要] 選択状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSelected 選択状態
     */
    public void setSelected(boolean newSelected) {

        if (this.isSelectable()) {
            selected = newSelected;
        } else {
            selected = false;
        }
    }


    /**
     * <p>[概 要] ツールチップの表示する範囲と値(テキスト)のクラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, JClass 6.3</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision$</p>
     * @author 福井 紀隆
     */
    public static class BaseToolTipValue implements IBaseToolTipValue {

        /**
         * 履歴情報格納変数です。
         */
        static final String rcsid = "$Id$";

        /**
         * ツールチップの表示する範囲です。
         */
        private JCCellRange range;
        // JTable対応で追加
        private BaseJTableCellRange jRange;

        /**
         * ツールチップの表示する値(テキスト)です。
         */
        private String text;


        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newRange ツールチップの表示する範囲
         * @param newText  ツールチップの表示する値(テキスト)
         */
        public BaseToolTipValue(JCCellRange newRange, String newText) {

            this.range = newRange;
            this.text = newText;
        }
        
        // JTable対応で追加
        public BaseToolTipValue(BaseJTableCellRange newRange, String newText) {

            this.jRange = newRange;
            this.text = newText;
        }

        /**
         * <p>[概 要] ツールチップの表示する範囲を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return ツールチップの表示する場所
         */
        public JCCellRange getCellRange() {

            return range;
        }
        
        // JTable対応で追加
        public BaseJTableCellRange getJTableCellRange() {

            return jRange;
        }

        /**
         * <p>[概 要] ツールチップの表示する値(テキスト)を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return ツールチップの表示する値
         */
        public String getText() {

            return text;
        }

    }

}


/*
 * $Log$
 */