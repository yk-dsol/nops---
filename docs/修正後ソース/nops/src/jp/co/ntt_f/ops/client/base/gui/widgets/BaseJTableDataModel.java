package jp.co.ntt_f.ops.client.base.gui.widgets;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Vector;

import javax.swing.JCheckBox;
import javax.swing.table.DefaultTableModel;

/*
import com.klg.jclass.table.EditableTableDataModel;
import com.klg.jclass.table.JCTableEnum;
import com.klg.jclass.table.data.AbstractDataSource;
*/

/**
 * <p>[概 要] 汎用テーブルデータモデルです。</p>
 * <p>[詳 細] 汎用テーブルのデータのひな形です。
 *            データは行グループ単位(IBaseTableRowGroup)で管理します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, JClass 6.3</p>
 * <p>[履 歴] 2006/2/24 CWK2-0125 SI3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 福井 紀隆
 * @author 2006/2/24 西村 正英 CWK2-0125 SI3 性能改善
 * @see BaseTableDataView
 * @see IBaseTableRow
 * @see IBaseTableRowGroup
 */
//public class BaseTableDataModel extends AbstractDataSource implements
//    EditableTableDataModel, Cloneable {
public class BaseJTableDataModel extends DefaultTableModel implements Cloneable {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * カラムサイズです。
     */
    protected int columnSize;

    /**
     * カラムヘッダです。
     */
    protected IBaseTableRowGroup columnHeader;
    
    /**
     *  テーブルデータビューです。
     */
    protected List rowDataView;
    
    /**
     *  テーブルデータです。
     */
    protected List rowData;

    /**
     * カラムヘッダの行数です。
     */
    protected int columnHeaderSize;

    /**
     * ソート時の比較オブジェクトです。
     */
    protected Comparator comparator;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    //protected BaseJTableDataModel() {
    public BaseJTableDataModel() {

        this.setNumColumns(5);
        // CWK2-0125 SI3 修正開始
//        this.rowData = new ArrayList(1000000);
        this.rowData = new ArrayList();
        this.rowDataView = new ArrayList();
        // CWK2-0125 SI3 修正終了
    }
    
    //TODO 2501
    @Override
    public Class<?> getColumnClass(int columnIndex){
        if(columnIndex == 0) {
            return JCheckBox.class;
        }
        return super.getColumnClass(columnIndex);
    }

    /**
     * <p>[概 要] 最下行に行グループを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param groups 行グループ
     */
    public void addTableRowGroups(List groups) {

        if (groups == null) {
            return;
        }
        // テーブルデータモデルに所属するグループか比較。
        int index = rowDataView.size();
        int count = 0;
        int length = groups.size();
        for (int i = 0; i < length; i++) {
            /*
            IBaseTableRowGroup group = (IBaseTableRowGroup) groups.get(i);
            if (group == null) {
                continue;
            }

            if (group.getBaseTableDataModel() == null) {

                //所属されていないとき

                // グループをこのテーブルデータモデルに所属させる。
                group.setBaseTableDataModel(this);

            } else if (this != group.getBaseTableDataModel()) {

                // すでにほかのテーブルに登録されている。
                throw new IllegalArgumentException();
            }
            int rowCount = group.getGroupRowCount();

            for (int j = 0; j < rowCount; j++) {

                // データ追加
                rowData.add(group.getTableRow(j));
            }
            count += rowCount;
            */
            IBaseTableRowGroup group = (IBaseTableRowGroup) groups.get(i);
            
            if (group == null) {
                continue;
            }

            if (group.getBaseTableDataModel() == null) {

                //所属されていないとき

                // グループをこのテーブルデータモデルに所属させる。
                //group.setBaseTableDataModel(this);
                group.setBaseJTableDataModel(this);

            //} else if (this != group.getBaseTableDataModel()) {
            } else if (this != group.getBaseJTableDataModel()) {

                // すでにほかのテーブルに登録されている。
                throw new IllegalArgumentException();
            }
            
            int rowCount = group.getGroupRowCount();
            
            // ビューに追加した行数をカウントする変数
            int addViewCnt = 0;
            
            for (int j = 0; j < rowCount; j++) {
                
                // モデルに行データを追加
                rowData.add(group.getTableRow(j));
//                rowDataView.add(group.getTableRow(j));
                
                // 追加対象の行データの表示フラグを判定
                if(!group.getTableRow(j).isHidden()) {
                    // falseだった場合、表示対象としてビューに追加
                    rowDataView.add(group.getTableRow(j));
                    addViewCnt ++;
                }
                
            }
            
            //count += rowCount;
            count += addViewCnt;
            
        }
        
        // 行追加イベントを通知
        //this.fireRowsAdded(index, count);
        this.fireTableRowsInserted(index, index + count);
    }

    /**
     * <p>[概 要] 最下行に行グループを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param groups 行グループ
     */
    public void addTableRowGroups(IBaseTableRowGroup[] groups) {

        if (groups == null) {
            return;
        }
        // テーブルデータモデルに所属するグループか比較。
        int index = rowDataView.size();
        int count = 0;
        int length = groups.length;
        for (int i = 0; i < length; i++) {
            if (groups[i] == null) {
                continue;
            }
            if (groups[i].getBaseTableDataModel() == null) {

                //所属されていないとき

                // グループをこのテーブルデータモデルに所属させる。
                //groups[i].setBaseTableDataModel(this);

            } /*else if (this != groups[i].getBaseTableDataModel()) {

                // すでにほかのテーブルに登録されている。
                throw new IllegalArgumentException();
            }*/
            int rowCount = groups[i].getGroupRowCount();

            for (int j = 0; j < rowCount; j++) {

                // データ追加
                rowData.add(groups[i].getTableRow(j));
                rowDataView.add(groups[i].getTableRow(j));
            }
            count += rowCount;
        }

        // 行追加イベントを通知
        //this.fireRowsAdded(index, count);
        this.fireTableRowsInserted(index, index + count);
    }

    /**
     * <p>[概 要] 最下行に行グループを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param group 行グループ
     */
    public void addTableRowGroup(IBaseTableRowGroup group) {

        // テーブルデータモデルに所属するグループか比較。

        if (group.getBaseTableDataModel() == null) {

            //所属されていないとき

            // グループをこのテーブルデータモデルに所属させる。
            //group.setBaseTableDataModel(this);

        } /*else if (this != group.getBaseTableDataModel()) {

            // すでにほかの画面に登録されている。
            throw new IllegalArgumentException();
        }*/

        int dataRowIndex = rowData.size();

        int rowCount = group.getGroupRowCount();

        for (int i = 0; i < rowCount; i++) {

            /*
            // データ追加
            rowData.add(group.getTableRow(i));
            // DefaultTableModelに行追加
            super.addRow((Vector) group.getTableRow(i));
            */
            
            rowData.add(group.getTableRow(i));
            rowDataView.add(group.getTableRow(i));
            
            Vector row = new Vector();
            
            for (int j = 0; j < group.getColumnSize(); j++) {
                
                row.add(group.getTableRow(i).getValueAt(j));
                
            }
            
            //super.addRow(row);
        }

        // 行追加イベントを通知
        //this.fireRowsAdded(dataRowIndex, rowCount);
        this.fireTableRowsInserted(dataRowIndex, dataRowIndex + rowCount);
    }
    
    /**
     * <p>[概 要] 指定されたインデックスのデータをビューに追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param group 行グループ
     */
    public void addRowIndex(int index, IBaseTableRow row) {
        //super.addRow((Vector) rowData.get(index));
        //rowData.add(rowData.get(index));
        rowDataView.add(index,row);
    }
    
    // 2023/05/08追加
    /**
     * <p>[概 要] 指定されたインデックスのデータをビューから削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param group 行グループ
     */
    public void removeRowIndex(int index) {
        //super.addRow((Vector) rowData.get(index));
        //rowData.add(rowData.get(index));
        rowDataView.remove(index);
    }

    /**
     * <p>[概 要] テーブルデータモデルのディープコピーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テーブルデータモデル
     * @deprecated getSnapShotDataSouce() を使用してください
     */
    public Object clone() {

        BaseJTableDataModel clone = null;
        try {
            BaseJTableDataModel model = (BaseJTableDataModel) super.clone();
            model.rowData = (ArrayList) ((ArrayList) this.rowData).clone();
            return clone;
        } catch (CloneNotSupportedException e) {
            throw new InternalError();
        }
    }

    /**
     * <p>[概 要] 設定されている比較関数と比較し、挿入される行グループのインデックスを返します。</p>
     * <p>[詳 細] 比較関数が設定されていない場合は、最下行のインデックスを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param group 行グループ
     * @return 行グループのインデックス
     */
    public int getComparedTableRowIndex(IBaseTableRowGroup group) {

        int groupIndex = 0;

        int dataSize = rowData.size();

        IBaseTableRowGroup groupTmp;
        for (int index = columnHeaderSize; index < dataSize;) {

            groupTmp = this.getTableRowGroup(index);

            int comp = this.comparator == null ? 0 : this.comparator.compare(
                group, groupTmp);
            if (comp < 0) {

                // 比較関数で挿入される行グループのインデックスを返す
                return groupIndex;
            }
            groupIndex++;
            if (groupTmp != null) {
                index += groupTmp.getGroupRowCount();
            } else {
                index++;
            }
        }
        return groupIndex;
    }

    /**
     * <p>[概 要] ソート時の比較オブジェクトが設定されているときはソートを行いながら行グループの追加を行います。</p>
     * <p>[詳 細] 比較オブジェクトが存在しないときは最下行へ追加します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param group 行グループ
     */
    public void compareAdditionTableRow(IBaseTableRowGroup group) {

        if (comparator == null) {
            // 最下行に挿入。
            this.addTableRowGroup(group);
        } else {
            int dataSize = rowData.size();

            boolean insertFlag = false;
            IBaseTableRowGroup groupTmp;
            for (int index = columnHeaderSize; index < dataSize;) {

                groupTmp = this.getTableRowGroup(index);

                int comp = this.comparator.compare(group, groupTmp);
                if (comp < 0) {

                    // 行挿入。
                    this.insertTableRowGroup(group, index);
                    insertFlag = true;
                    break;
                }

                if (groupTmp != null) {
                    index += groupTmp.getGroupRowCount();
                } else {
                    index++;
                }
            }
            if (!insertFlag) {
                // 最下行に挿入。
                this.addTableRowGroup(group);
            }
        }
    }

    /**
     * <p>[概 要] 指定された行インデックスとカラムインデックスのセルスタイルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataRowIndex データモデルの行インデックス
     * @param columnIndex カラムインデックス
     * @return セルスタイル
     */
    public BaseCellStyle getCellStyleAt(int dataRowIndex, int columnIndex) {

        if (0 <= dataRowIndex && dataRowIndex < rowData.size()) {

            IBaseTableRow tableRow = (IBaseTableRow) rowData.get(dataRowIndex);

            if (tableRow != null && 0 <= columnIndex
                && columnIndex < tableRow.getColumnSize()) {

                // データのセルスタイルを返す。
                return tableRow.getCellStyleAt(columnIndex);
            }
        }
        return null;
    }

    /**
     * <p>[概 要] 指定された行インデックスとカラムインデックスのセルスタイルを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataRowIndex データモデルの行インデックス
     * @param columnIndex カラムインデックス
     * @param cellStyle セルスタイル
     */
    public void setCellStyleAt(int dataRowIndex, int columnIndex,
        BaseCellStyle cellStyle) {

        if (0 <= dataRowIndex && dataRowIndex < rowData.size()) {

            IBaseTableRow tableRow = (IBaseTableRow) rowData.get(dataRowIndex);

            if (tableRow != null && 0 <= columnIndex
                && columnIndex < tableRow.getColumnSize()) {

                tableRow.setCellStyleAt(cellStyle, columnIndex);
            }
        }
    }

    /**
     * <p>[概 要] カラムヘッダの行数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return カラムヘッダの行数
     */
    public int getColumnHeaderSize() {

        return columnHeaderSize;
    }

    /**
     * <p>[概 要] 列数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 列数
     */
    public int getColumnSize() {

        return columnSize;
    }

    /**
     * <p>[概 要] 行グループからデータモデルの行インデックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param group 行グループ
     * @return データモデルの行インデックス
     */
//    public int getDataRowIndex(IBaseTableRowGroup group) {
//
//        int size = rowDataView.size();
//        IBaseTableRowGroup groupTmp;
//        for (int i = 0; i < size;) {
//            groupTmp = this.getTableRowGroup(i);
//            if (groupTmp == group) {
//                return i;
//            }
//            if (groupTmp != null) {
//                i += groupTmp.getViewGroupRowCount();
//            } else {
//                i++;
//            }
//
//        }
//        //return JCTableEnum.NOTFOUND;
//        return -999;
//    }
    
    /**
     * <p>[概 要] 指定された行グループのインデックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param group 行グループ
     * @return 行のインデックス
     */
    public int getRowIndex(IBaseTableRowGroup group) {

        //return baseTableDataView.getGroupRowIndex(group);
        
        int dataRowCount = getNumRows();
        
//        int groupRowIndex = 0;
        
//        if (baseTableDataModel.hasColumnHeader()) {
//            groupRowIndex--;
//        }
        
        for (int i = 0; i < dataRowCount; i++) {

            IBaseTableRowGroup groupTmp = getTableRowGroup(i);

            if (groupTmp == group) {
                return i;
            }

//            if (groupTmp != null) {
//
//                i += groupTmp.getViewGroupRowCount();
//            } else {
//
//                i++;
//            }
//            groupRowIndex++;
        }
        
        return -999;
    }
    
    /**
     * <p>[概 要] 指定された行グループのインデックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param group 行グループ
     * @return 行のインデックス
     */
    public int getRowIndexView(IBaseTableRowGroup group) {

        //return baseTableDataView.getGroupRowIndex(group);
        
        int dataRowCount = getNumRowsView();
        
//        int groupRowIndex = 0;
        
//        if (baseTableDataModel.hasColumnHeader()) {
//            groupRowIndex--;
//        }
        
        for (int i = 0; i < dataRowCount; i++) {

            IBaseTableRowGroup groupTmp = getTableRowGroupView(i);

            if (groupTmp == group) {
                return i;
            }

//            if (groupTmp != null) {
//
//                i += groupTmp.getViewGroupRowCount();
//            } else {
//
//                i++;
//            }
//            groupRowIndex++;
        }
        
        return -999;
    }

    /**
     * <p>[概 要] 引数の equal#equals(IBaseTableRowGroup) で true を返す行グループをすべてリストに格納し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param equal 一致条件
     * @return 一致する行グループのリスト
     */
    public List getEqualTableRowGroupList(Object equal) {

        int size = this.getNumRows();
        ArrayList list = new ArrayList(size);

        for (int i = columnHeaderSize; i < size;) {
            IBaseTableRowGroup group = this.getTableRowGroup(i);
            if (equal.equals(group)) {
                list.add(group);
            }

            if (group != null) {
                i += group.getGroupRowCount();
            } else {
                i++;
            }

        }
        return list;
    }

    /**
     * <p>[概 要] 指定された抽出条件に一致する行グループを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param finder 抽出条件を記述したオブジェクト
     * @return 抽出条件に一致する行グループのリスト
     */
    public List findTableRowGroup(IBaseTableRowGroupFinder finder) {

        int size = this.getNumRows();
        List list = new ArrayList(size);

        for (int i = columnHeaderSize; i < size;) {
            IBaseTableRowGroup rowGroup = this.getTableRowGroup(i);

            if (finder.isTargetRowGroup(rowGroup)) {
                list.add(rowGroup);
            }

            if (rowGroup != null) {
                i += rowGroup.getGroupRowCount();
            } else {
                i++;
            }
        }

        return list;

    }

    /**
     * <p>[概 要] カラムサイズを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return カラムサイズ
     */
    public int getNumColumns() {

        return columnSize;
    }

    /**
     * <p>[概 要] データの行数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データの行数
     */
    public int getNumRows() {

        return rowData.size();
    }
    
    /**
     * <p>[概 要] データ(ビュー)の行数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データの行数
     */
    public int getNumRowsView() {

        return rowDataView.size();
    }

    /**
     * <p>[概 要] 指定されたカラムヘッダを返します。</p>
     * <p>[詳 細] カラムヘッダはデータ部を使うのでreturn は null のみです。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnIndex カラムインデックス
     * @return nullのみ
     */
    public Object getTableColumnLabel(int columnIndex) {

        // カラムラベル(カラムヘッダ)はセルデータを使用するので return null

        return null;
    }

    /**
     * <p>[概 要] 指定されたセルのアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataRowIndex データモデルの行インデックス
     * @param columnIndex カラムのインデックス
     * @return セルのアイテム
     */
    public Object getTableDataItem(int dataRowIndex, int columnIndex) {

        if (dataRowIndex < rowData.size()) {
            Object obj = rowData.get(dataRowIndex);
            if (obj != null) {
                IBaseTableRow tableRow = (IBaseTableRow) obj;

                // データのセルアイテムを返す。
                return tableRow.getValueAt(columnIndex);
            }
        }

        return null;
    }

    /**
     * <p>[概 要] 指定されたデータモデルの行インデックスから行を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataRowIndex データモデルの行インデックス
     * @return 行
     */
    public IBaseTableRow getTableRow(int dataRowIndex) {

        if (0 <= dataRowIndex && dataRowIndex < rowData.size()) {

            Object obj = rowData.get(dataRowIndex);

            // データの行を返す。
            return (IBaseTableRow) obj;
        }

        return null;
    }
    
    /**
     * <p>[概 要] 指定されたデータモデルビューの行インデックスから行を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataRowIndex データモデルビューの行インデックス
     * @return 行
     */
    public IBaseTableRow getTableRowView(int dataRowIndex) {

        if (0 <= dataRowIndex && dataRowIndex < rowDataView.size()) {

            Object obj = rowDataView.get(dataRowIndex);

            // データの行を返す。
            return (IBaseTableRow) obj;
        }

        return null;
    }

    /**
     * <p>[概 要] 指定されたデータモデルの行インデックスから行グループを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataRowIndex データモデルの行インデックス
     * @return 行グループ
     */
    public IBaseTableRowGroup getTableRowGroup(int dataRowIndex) {

        IBaseTableRow tableRow = this.getTableRow(dataRowIndex);
        if (tableRow != null) {
            return tableRow.getTableRowGroup();
        }

        return null;
    }
    
    // JTableで追加
    /**
     * <p>[概 要] 指定されたデータモデルの行インデックスから行グループを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataRowIndex データモデルの行インデックス
     * @return 行グループ
     */
    public IBaseTableRowGroup getTableRowGroupView(int dataRowIndex) {

        IBaseTableRow tableRow = this.getTableRowView(dataRowIndex);
        if (tableRow != null) {
            return tableRow.getTableRowGroup();
        }

        return null;
    }

    /**
     * <p>[概 要] 指定された行ヘッダを返します。</p>
     * <p>[詳 細] 行ヘッダはデータ部を使うので return は null のみです。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataRowIndex データモデルの行インデックス
     * @return nullのみ
     */
    public Object getTableRowLabel(int dataRowIndex) {

        // 行ラベル(行ヘッダ)はセルデータ部を使用するので return null
        return null;
    }

    /**
     * <p>[概 要] カラムヘッダの有無を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return カラムヘッダの有無 true:有 false:無
     */
    public boolean hasColumnHeader() {

        if (columnHeader == null || columnHeader.getColumnSize() == 0) {
            return false;
        }
        return true;
    }

    /**
     * <p>[概 要] 指定されたデータモデルの行インデックスへ行グループを挿入します。</p>
     * <p>[詳 細] このときはソートの比較条件を無視し指定された行へ挿入します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param group 行グループ
     * @param dataRowIndex データモデルの行インデックス
     */
    public void insertTableRowGroup(IBaseTableRowGroup group, int dataRowIndex) {

        if (group.getBaseTableDataModel() == null) {

            // このインスタンスに所属されていないグループのとき

            // グループをこのテーブルデータモデルに所属させる。
            //group.setBaseTableDataModel(this);

        } /*else if (this != group.getBaseTableDataModel()) {

            // すでにほかの画面(テーブルデータモデル)に登録されている。
            throw new IllegalArgumentException(
                "has already belonged to other table data models.");
        }*/

        if (this.getNumRows() <= dataRowIndex) {

            this.addTableRowGroup(group);

        } else {

            int index = dataRowIndex;

            IBaseTableRow tableRowTmp = (IBaseTableRow) rowData.get(dataRowIndex);

            if (tableRowTmp != null && tableRowTmp.getGroupRowIndex() != 0) {

                // グループの間の行に割り込もうとしたので。
                throw new IllegalArgumentException();
            }
            int rowCount = group.getGroupRowCount();
            for (int i = 0; i < rowCount; i++) {
                // データ追加
                rowData.add(index, group.getTableRow(i));
                rowDataView.add(index, group.getTableRow(i));

                index++;
            }

            // 行挿入イベントを通知
            //this.fireRowsAdded(dataRowIndex, rowCount);
            this.fireTableRowsInserted(dataRowIndex, rowCount);
        }

    }

    /**
     * <p>[概 要] カラムヘッダ以外の行をすべて削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void removeAllData() {

        int numRows = this.getNumRowsView();
        
        // カラムヘッダしか存在しない場合何もしない
        if(columnHeaderSize == numRows) {
            return;
        }

        for (int row = columnHeaderSize; row < numRows;) {
            IBaseTableRow tableRow = (IBaseTableRow) rowData.get(row);

            // 登録していたデータモデルを削除する。
            tableRow.getTableRowGroup().setBaseTableDataModel(null);
            row += tableRow.getTableRowGroup().getGroupRowCount();
        }
        // CWK2-0125 SI3 修正開始
//        rowData = new ArrayList(1000000);
        rowData = new ArrayList();
        rowDataView = new ArrayList();
        // CWK2-0125 SI3 修正終了
        if (this.hasColumnHeader()) {
            int rowCount = columnHeader.getGroupRowCount();
            for (int i = 0; i < rowCount; i++) {
                // データ追加
                rowData.add(columnHeader.getTableRow(i));
                rowDataView.add(columnHeader.getTableRow(i));
            }
        }

        //super.fireRowDeleted(columnHeaderSize, numRows - columnHeaderSize);
        super.fireTableRowsDeleted(columnHeaderSize, numRows - columnHeaderSize - 1);
    }

    /**
     * <p>[概 要] 指定された行グループを削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param group 行グループ
     * @return 指定された行グループを保持している場合は true を返します
     */
    public boolean removeTableRowGroup(IBaseTableRowGroup group) {

        if (group == null) {
            return false;
        }
        int size = rowData.size();
        for (int i = 0; i < size; i++) {
            IBaseTableRow tableRow = (IBaseTableRow) rowData.get(i);
            if (group == tableRow.getTableRowGroup()) {
                return this.removeTableRowGroup(i);
            }
        }
        return false;
    }

    /**
     * <p>[概 要] 指定されたデータモデルの行インデックスから行グループを削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataRowIndex データモデルの行インデックス
     * @return 指定された行グループを保持している場合は true を返します
     */
    public boolean removeTableRowGroup(int dataRowIndex) {

        if (dataRowIndex < columnHeaderSize) {
            // カラムヘッダのときは消さない。
            return false;
        }
        // 削除する行を取得。
        IBaseTableRow tableRow = this.getTableRow(dataRowIndex);
        if (tableRow != null) {

            // 削除する行の所属するグループを取得。
            IBaseTableRowGroup group = tableRow.getTableRowGroup();

            if (group != null) {
                // 削除する行グループの範囲(データモデルの行インデックス)を取得。

                // 削除対象行グループの開始行を取得。
                int dataRowIndexTmp = dataRowIndex
                    - tableRow.getGroupRowIndex();
                
                // 削除対象行グループの開始行(ビュー)を取得。
                int dataRowIndexTmpView = getRowIndexView(group);

                // 削除対象行グループの終了行を取得。
                int count = group.getGroupRowCount();

                // データの削除。
                for (int i = 0; i < count; i++) {
                    
                    // 削除対象の行データの表示フラグを判定
                    if(!((IBaseTableRow)rowData.get(dataRowIndexTmp)).isHidden()) {
                        // falseだった場合、削除対象としてビューから削除
                        rowDataView.remove(dataRowIndexTmpView);
                    }
                    
                    rowData.remove(dataRowIndexTmp);

                }

                // テーブルモデルの中に存在しなくなったので所属するデータモデルにnullを設定。
                group.setBaseTableDataModel(null);

                // 行削除のイベントを通知。
                //super.fireRowDeleted(dataRowIndexTmp, count);
                super.fireTableRowsDeleted(dataRowIndexTmp, count);

                return true;

            }
        }
        return false;
    }

    /**
     * <p>[概 要] カラムヘッダの設定を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param group カラムヘッダ
     */
    public void setColumnHeader(IBaseTableRowGroup group) {
        
        if (this.hasColumnHeader()) {

            int size = columnHeaderSize;

            this.columnHeaderSize = 0;

            for (int i = 0; i < size; i++) {
                this.removeTableRowGroup(0);
            }
        }

        if (group != null) {

            this.columnHeaderSize = group.getGroupRowCount();

            int rowCount = group.getGroupRowCount();
            for (int i = 0; i < rowCount; i++) {
                rowData.add(group.getTableRow(i));
                rowDataView.add(group.getTableRow(i));
            }
            // 行追加イベントを通知
            //this.fireRowsAdded(0, rowCount);
            this.fireTableRowsInserted(0, rowCount);
        } else {

            this.columnHeaderSize = 0;
        }
        columnHeader = group;
    }

    /**
     * <p>[概 要] columnHeaderSizeを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newColumnHeaderSize カラムヘッダーサイズ
     */
    public void setColumnHeaderSize(int newColumnHeaderSize) {

        this.columnHeaderSize = newColumnHeaderSize;
    }

    /**
     * <p>[概 要] ソート条件を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newComparator ソート条件
     */
    public void setComparator(Comparator newComparator) {

        this.comparator = newComparator;
    }

    /**
     * <p>[概 要] カラムサイズを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newColumnSize カラムサイズ
     */
    public void setNumColumns(int newColumnSize) {

        int oldColumnSize = this.columnSize;
        this.columnSize = newColumnSize;
        super.setColumnCount(newColumnSize);
        /*
        if (oldColumnSize < this.columnSize) {

            //super.fireColumnsAdded((oldColumnSize - 1),
            //    (this.columnSize - oldColumnSize));
            super.fireTableCellUpdated((oldColumnSize - 1),
                    (this.columnSize - oldColumnSize));
        } else if (this.columnSize < oldColumnSize) {

            //super.fireColumnsDeleted((this.columnSize - 1),
            //    (oldColumnSize - this.columnSize));
            super.fireTableCellUpdated((this.columnSize - 1),
                    (oldColumnSize - this.columnSize));
        }
        */
    }

    /**
     * <p>[概 要] 指定されたデータモデルの行インデックスとカラムインのデックスのセルにアイテムを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param itemValue アイテム
     * @param dataRowIndex データモデルの行インデックス
     * @param columnIndex カラムのインデックス
     * @return アイテムを設定した場合は true を返します
     */
    public boolean setTableDataItem(Object itemValue, int dataRowIndex,
        int columnIndex) {

        if (dataRowIndex < rowData.size()) {
            Object obj = rowData.get(dataRowIndex);
            if (obj != null) {
                IBaseTableRow tableRow = (IBaseTableRow) obj;

                if (tableRow != null && columnIndex < tableRow.getColumnSize()) {
                    //tableRow.getCellStyleAt(columnIndex).isEditable()) {

                    // データのセルアイテムを設定する。
                    tableRow.setValueAt(itemValue, columnIndex);
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * <p>[概 要] データソースのスナップショットを作成し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データソース
     */
    public BaseJTableDataModel getSnapShotDataSouce() {

        BaseJTableDataModel snapShot;
        snapShot = new BaseJTableDataModel();
        snapShot.columnHeader = this.columnHeader;
        snapShot.columnHeaderSize = this.columnHeaderSize;
        snapShot.columnSize = this.columnSize;
        snapShot.rowData = Collections.unmodifiableList(this.rowData);
        snapShot.rowDataView = Collections.unmodifiableList(this.rowDataView);
        return snapShot;
    }

    /**
     * <p>[概 要] IBaseTableRowGroup の List のスナップショットを作成し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return List
     */
    public List getSnapShotGroupRowList() {

        int size = this.getNumRows();
        List snapShot = new ArrayList(size);

        for (int i = columnHeaderSize; i < size;) {
            IBaseTableRowGroup rowGroup = this.getTableRowGroup(i);
            snapShot.add(rowGroup);
            if (rowGroup != null) {
                i += rowGroup.getGroupRowCount();
            } else {
                i++;
            }
        }
        return snapShot;
    }
    
    // JTableで追加
    /**
     * <p>[概 要] IBaseTableRowGroup の List のスナップショットを作成し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return List
     */
    public List getSnapShotGroupRowViewList() {

        int size = this.getNumRowsView();
        List snapShot = new ArrayList(size);

        for (int i = columnHeaderSize; i < size;) {
            IBaseTableRowGroup rowGroup = this.getTableRowGroupView(i);
            snapShot.add(rowGroup);
            if (rowGroup != null) {
                i += rowGroup.getViewGroupRowCount();
            } else {
                i++;
            }
        }
        return snapShot;
    }

    @Override
    public int getRowCount() {
        if(rowDataView != null)
        {
            return rowDataView.size();
        }
        return 0;
    }

    @Override
    public int getColumnCount() {
        return columnSize;
    }

    // JTableが描画する情報を返す
    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        IBaseTableRow tableRow = (IBaseTableRow) rowDataView.get(rowIndex);
        return tableRow.getValueAt(columnIndex);
    }
    
//    @Override
//    public Class getColumnClass(int col) {
//        return super.getValueAt(0, col).getClass();
//    }
    
    // 以下のメソッドをオーバーライドすることでセルを編集不可に設定
    @Override
    public boolean isCellEditable(int row, int column) {
        return false;
    }
}

/*
 * $Log$
 */