package jp.co.ntt_f.ops.client.base.gui.widgets.jtable;
//IV-V1-2-1 削除行
//import java.awt.Component;
import java.util.Comparator;
import java.util.List;
//IV-V1-2-1 削除開始
//import javax.swing.AbstractButton;
//import javax.swing.JPanel;
//import jp.co.ntt_f.ops.client.base.gui.widgets.tablecell.BaseButltonCellEditor;
//import jp.co.ntt_f.ops.client.base.gui.widgets.tablecell.BaseComponentCellEditor;
//import jp.co.ntt_f.ops.client.base.gui.widgets.tablecell.BaseComponentCellRenderer;
//import com.klg.jclass.cell.JCCellEditor;
//import com.klg.jclass.cell.JCCellRenderer;
//import com.klg.jclass.table.CellStyleModel;
//import com.klg.jclass.table.ComponentModel;
//import com.klg.jclass.table.EditTraverseHandler;
//import com.klg.jclass.table.JCCellRange;
//import com.klg.jclass.table.JCTable;
//import com.klg.jclass.table.JCTableDataEvent;
//import com.klg.jclass.table.JCTableEnum;
//import com.klg.jclass.table.TableDataModel;
//import com.klg.jclass.table.TableDataView;
//IV-V1-2-1 削除終了
/**
 * <p>[概 要] 汎用テーブルデータヴューです。</p>
 * <p>[詳 細] 汎用テーブルと汎用テーブルデータモデルの情報の橋渡しを行うひな形です。
 *            汎用テーブルデータモデルの状態や変更の描画管理を行います。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JDK 21.0.8</p>
 * <p>[履 歴] 2026/03/11 IV-V1-2-1 変更</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2026/03/11 松山勝彦 IV-V1-2-1 変更
 * @see BaseTableDataModel
 * @see IBaseTableRowGroup
 * @see IBaseTableRow
 */
//IV-V1-2-1 変更行
//public class BaseTableDataView extends TableDataView {
public class BaseTableDataView {
    //IV-V1-2-1 削除開始
    /**
     * 履歴情報格納変数です。
     */
    //private static final String rcsid = "$Id: BaseTableDataView.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 汎用テーブルデータモデルです。
     */
    //private BaseTableDataModel baseTableDataModel;

    /**
     * 汎用テーブルです。
     */
    //private BaseTable table;
    //IV-V1-2-1 削除終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected BaseTableDataView() {
        //IV-V1-2-1 削除行
        //super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTable 汎用
     */
    protected BaseTableDataView(BaseTable newTable) {
        //IV-V1-2-1 削除開始
        //super(newTable);
        //this.table = newTable;
        //IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 最下行に行グループを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param group 行グループ
     */
    public void addTableRowGroup(IBaseTableRowGroup group) {
        //IV-V1-2-1 削除行
        //baseTableDataModel.addTableRowGroup(group);
    }

    /**
     * <p>[概 要] 設定されている比較関数と比較し、挿入される行グループのインデックスを返します。</p>
     * <p>[詳 細] 比較関数が設定されていない場合は、最下行のインデックスを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param group 行グループ
     * @return 行グループのインデックス
     */
    public int getComparedTableRowIndex(IBaseTableRowGroup group) {
        //IV-V1-2-1 変更行
        //return baseTableDataModel.getComparedTableRowIndex(group);
        return 0;
    }

    /**
     * <p>[概 要] ソート時の比較オブジェクトが設定されているときはソートを行いながら行グループの追加を行います。</p>
     * <p>[詳 細] 比較オブジェクトが存在しないときは最下行へ追加します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param group  行グループ
     */
    public void compareAdditionTableRowGroup(IBaseTableRowGroup group) {
        //IV-V1-2-1 削除行
        //baseTableDataModel.compareAdditionTableRow(group);

    }

    /**
     * <p>[概 要] 行グループから行グループのインデックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param group 行グループ
     * @return 行グループのインデックス
     */
    public int getGroupRowIndex(IBaseTableRowGroup group) {
        //IV-V1-2-1 変更開始
        //int dataRowCount = baseTableDataModel.getNumRows();

        //int groupRowIndex = 0;

        //if (baseTableDataModel.hasColumnHeader()) {
            //groupRowIndex--;
        //}

        //for (int i = 0; i <= dataRowCount;) {

            //IBaseTableRowGroup groupTmp = baseTableDataModel
                //.getTableRowGroup(i);

            //if (groupTmp == group) {
                //return groupRowIndex;
            //}

            //if (groupTmp != null) {

                //i += groupTmp.getGroupRowCount();
            //} else {

                //i++;
            //}
            //groupRowIndex++;
        //}

        //return JCTableEnum.NOTFOUND;
        return 0;
        //IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] データモデルに複数行を追加したときのイベント処理をサポートしたメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event テーブルデータモデルのデータが変更されたことの通知のイベント（ADD_ROW のみ）
     */
    //IV-V1-2-1 削除開始
    //public void dataChangedAddMultiRowsSupport(JCTableDataEvent event) {

        //int row = event.getRow();
        //if (row >= 0) {
            //row = getViewRow(row);
        //}
        //EditTraverseHandler edittraversehandler = table.getEditTraverseHandler();

        //if (edittraversehandler.getCellEditor() != null) {
            // セルエディタが表示されていたときはキャンセルを通知
            //table.cancelEdit(true);
        //}
        //table.addRow(row, event.getNumAffected(), getNumRows(), getNumColumns());
        // 変更行から最下行まで再描画
        //repaintRange(event.getRow(), -1, getNumRows(), getNumColumns());
    //}
    //IV-V1-2-1 削除終了
    /**
     * <p>[概 要] テーブルデータモデルのデータが変更されたことイベント通知によって画面描画制御の処理を行います。</p>
     * <p>[詳 細] JCTableDataListenerのメソッドをオーバーライドしたものです。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event テーブルデータモデルのデータが変更されたことの通知のイベント
     */
    //IV-V1-2-1 削除開始
    //public void dataChanged(JCTableDataEvent event) {

        // セル内にコンポネントを設置するとJCTableよりFocusManagerから制御されるが
        // 削除された行のセルスタイルなどはイベント通知で削除されるがコンポネントモデルの
        // 情報が削除されないので その処理を実装。

        //if (event.getCommand() == JCTableDataEvent.REMOVE_ROW) {

            // コマンドが行削除のとき
            //ComponentModel componentModel = table.getFocusManager()
                //.getComponentModel();
            // 汎用テーブルよりコンポネントモデルを取得

            //if (componentModel != null) {

                // コンポネントモデルが存在すれば削除通知された行に存在するコンポネントを削除する必要がある

                // データモデルのインデックスからビューモデルのインデックスへ変換
                //int index = event.getRow();

                // 削除のサイズを取得
                //int size = event.getRow() + event.getNumAffected();

                // カラムサイズを取得
                //int numColumns = baseTableDataModel.getNumColumns();

                //for (int row = index; row < size; row++) {
                    //for (int column = 0; column < numColumns; column++) {

                        //Object value = componentModel.getValue(row, column);
                        //if (value != null) {
                            // コンポネントを削除
                            //componentModel.setValue(row, column, null);
                        //}
                    //}
                //}
           // }
        //}
        //if (event.getCommand() != JCTableDataEvent.ADD_ROW) {
            // TableDataViewへ通知
            //super.dataChanged(event);

        //} else {
            //this.dataChangedAddMultiRowsSupport(event);

            // 行追加のとき

            // 行の設定されているセルスタイルとコンポネントを設定

            // カラムサイズを取得
            //int endColumnIndex = baseTableDataModel.getNumColumns();
            //int endRowIndex = event.getRow() + event.getNumAffected();
            //for (int index = event.getRow(); index < endRowIndex; index++) {
                // 行を取得
                //IBaseTableRow tableRow = baseTableDataModel.getTableRow(index);

                // 行の高さを取得。
                //int height = tableRow.getHeight();
                //if (0 < height) {

                    // 行に設定されている高さを設定。
                    //table.setPixelHeight(index, height);
                //}

                // 行の表示を設定。
                //table.setRowHidden(index, tableRow.isHidden());

                //for (int column = 0; column < endColumnIndex; column++) {

                    //Object value = tableRow.getValueAt(column);

                    //if (value != null && value instanceof JPanel) {
                        // フォーカスマネージャのコンポネントモデルへ スピナを登録
                        //table.setComponent(index, column, (JPanel) value);
                    //
                //}
            //}
        //}
    //}
    //IV-V1-2-1 削除終了
    /**
     * <p>[概 要] 指定された行インデックスの行グループを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param groupRowIndex 行インデックス
     * @return 行グループ
     */
    public IBaseTableRowGroup getTableRowGroup(int groupRowIndex) {
        //IV-V1-2-1 変更開始
        // 行グループのインデックスからビューモデルのインデックスへ変換
        //int rowIndex = this.getViewRowIndex(groupRowIndex);

        //return baseTableDataModel.getTableRowGroup(this.getDataRow(rowIndex));
        return null;
        //IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 指定された行グループのインデックスからビューモデルのインデックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param groupRowIndex 行グループのインデックス
     * @return ビューモデルのインデックス
     */
    public int getViewRowIndex(int groupRowIndex) {
        //IV-V1-2-1 変更開始
        //if (baseTableDataModel.hasColumnHeader()) {
            //groupRowIndex++;
        //}

        //int dataRowCount = baseTableDataModel.getNumRows();
        //int guroupCounter = 0;
        //for (int viewRowIndex = 0; viewRowIndex < dataRowCount;) {
            //if (guroupCounter == groupRowIndex) {
                //return viewRowIndex;
            //}
            //int dataRowIndex = this.getDataRow(viewRowIndex);
            //IBaseTableRowGroup group = baseTableDataModel
                //.getTableRowGroup(dataRowIndex);
            //if (group != null) {
                //viewRowIndex += group.getGroupRowCount();
            //} else {
                //viewRowIndex++;
            //}
            //guroupCounter++;
        //}
        //return dataRowCount;
        return 0;
        //IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 行グループからデータモデルのインデックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param group 行グループ
     * @return データモデルのインデックス
     */
    public int getDataRowIndex(IBaseTableRowGroup group) {
        //IV-V1-2-1 変更行
        //return baseTableDataModel.getDataRowIndex(group);
        return 0;
    }

    /**
     * <p>[概 要] 指定されたビューモデルのインデックスから行を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowIndex 行のインデックス
     * @return 行
     */
    public IBaseTableRow getTableRow(int rowIndex) {
        //IV-V1-2-1 変更
        //return baseTableDataModel.getTableRow(this.getDataRow(rowIndex));
        return null;
    }

    /**
     * <p>[概 要] 指定された行グループからビューモデルのインデックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param group 行グループ
     * @return ビューモデルのインデックス
     */
    public int getViewRowIndex(IBaseTableRowGroup group) {
        //IV-V1-2-1 変更開始
        //int dataRowIndex = baseTableDataModel.getDataRowIndex(group);

        //return getViewRow(dataRowIndex);
        return 0;
        //IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 指定された行インデックスへ行グループを挿入します。</p>
     * <p>[詳 細] このときはソートの比較条件を無視し指定された行へ挿入します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param group 行グループ
     * @param groupRowIndex 行グループインデックス
     */
    public void insertTableRowGroup(IBaseTableRowGroup group, int groupRowIndex) {
        //IV-V1-2-1 変更開始
        // 行グループのインデックスからビューモデルのインデックスへ変換
        //int rowIndex = this.getViewRowIndex(groupRowIndex);

        //baseTableDataModel.insertTableRowGroup(group, super
            //.getDataRow(rowIndex));
        //IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] インスタンスが一致する行グループを削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param group 行グループ
     * @return 削除した場合 true 削除できなかった場合 false
     */
    public boolean removeTableRowGroup(IBaseTableRowGroup group) {
        //IV-V1-2-1 変更行
        //return baseTableDataModel.removeTableRowGroup(group);
        return false;
    }

    /**
     * <p>[概 要] 指定された行の行グループを削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param groupRowIndex 行グループインデックス
     * @return 削除した場合 true 削除できなかった場合 false
     */
    public boolean removeTableRowGroup(int groupRowIndex) {
        //IV-V1-2-1 変更開始
        // 行グループのインデックスからビューモデルのインデックスへ変換
        //int rowIndex = this.getViewRowIndex(groupRowIndex);
        //return baseTableDataModel
            //.removeTableRowGroup(this.getDataRow(rowIndex));
        return false;
        //IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] ソート条件を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param comparator ソート条件
     */
    public void setComparator(Comparator comparator) {
        //IV-V1-2-1 削除行
        //baseTableDataModel.setComparator(comparator);
    }

    /**
     * <p>[概 要] 最下行に行グループを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param groups 行グループ
     */
    public void addTableRowGroups(List groups) {
        //IV-V1-2-1 削除行
        //baseTableDataModel.addTableRowGroups(groups);
    }

    /**
     * <p>[概 要] 最下行に行グループを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param groups 行グループ
     */
    public void addTableRowGroups(IBaseTableRowGroup[] groups) {
        //IV-V1-2-1 削除行
        //baseTableDataModel.addTableRowGroups(groups);
    }

    /**
     * <p>[概 要] データソースを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param tabledatamodel データソース
     */
    //IV-V1-2-1 削除開始
    //public void setDataSource(TableDataModel tabledatamodel) {

        //super.setDataSource(tabledatamodel);

        //this.baseTableDataModel = (BaseTableDataModel) tabledatamodel;
    //}
    //IV-V1-2-1 削除終了
    /**
     * <p>[概 要] テーブルを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTable テーブル
     */
    //IV-V1-2-1 削除開始
    //public void setTable(JCTable newTable) {

        //super.setTable(newTable);
        //this.table = (BaseTable) newTable;
    //}
    //IV-V1-2-1 削除終了
    /**
     * <p>[概 要] 指定されたクラスに最適なセルレンダラを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param type クラス
     * @return セルレンダラ
     */
    //IV-V1-2-1 削除開始
    //public JCCellRenderer getCellRenderer(Class type) {

        //if (type != null && Component.class.isAssignableFrom(type)) {

            //return new BaseComponentCellRenderer();
        //}

        //return super.getCellRenderer(type);
    //}
    //IV-V1-2-1 削除終了
    /**
     * <p>[概 要] 指定された行、列と値に最適なセルレンダラを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param row 行
     * @param column 列
     * @param o 値
     * @return セルレンダラ
     */
    //IV-V1-2-1 削除開始
    //public JCCellRenderer getCellRenderer(int row, int column, Object o) {

        //CellStyleModel cellstyle = table.getCellStyle(row, column);
        //JCCellRenderer renderer = cellstyle.getCellRenderer();
        //if (renderer == null) {
            //renderer = super.getCellRenderer(o);
            //cellstyle.setCellRenderer(renderer);
            //if (renderer instanceof BaseComponentCellRenderer) {
                //cellstyle.setEditable(true);
            //}
        //}
        //return renderer;
    //}
    //IV-V1-2-1 削除終了
    /**
     * <p>[概 要] 指定された行、列に最適なセルエディタを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param row 行
     * @param column 列
     * @return セルエディタ
     */
    //IV-V1-2-1 削除開始
    //public JCCellEditor getCellEditor(int row, int column) {

        //JCCellRange cellRange = table.getSpannedRange(row, column);
        //if (cellRange != null) {
            //row = Math.min(cellRange.start_row, cellRange.end_row);
            //column = Math.min(cellRange.start_column, cellRange.end_column);
        //}
        //CellStyleModel cellstyle = table.getCellStyle(row, column);
        //JCCellEditor editor = cellstyle.getCellEditor();
        //if (editor == null) {
            //Object value = super.getTableDataItem(row, column);
            //editor = this.getCellEditor(value);
            //cellstyle.setCellEditor(editor);
        //}
        //return editor;
    //}
    //IV-V1-2-1 削除終了
    /**
     * <p>[概 要] 指定されたオブジェクトに最適なセルエディタを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param o オブジェクト
     * @return セルエディタ
     */
    //IV-V1-2-1 削除開始
    //public JCCellEditor getCellEditor(Object o) {

        //if (o != null && !(o instanceof JPanel) && o instanceof Component) {
            //if (o instanceof AbstractButton) {
                //return new BaseButltonCellEditor(super.table);
            //} else {
                //return new BaseComponentCellEditor();
            //}
        //}
        //return super.getCellEditor(o);
    //}
    //IV-V1-2-1 削除終了
}

/*
 * $Log: BaseTableDataView.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */