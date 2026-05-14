package jp.co.ntt_f.ops.client.base.gui.widgets.jtable;

//IV-V1-2-1 削除行
//import java.util.ArrayList;
import java.util.Collection;
//IV-V1-2-1 削除開始
//import com.klg.jclass.table.JCCellRange;
//import com.klg.jclass.table.JCSelectEvent;
//import com.klg.jclass.table.JCSelection;
//import com.klg.jclass.table.JCTable;
//import com.klg.jclass.table.JCTableEnum;
//IV-V1-2-1 削除終了
/**
 * <p>[概 要] 汎用セレクションモデルです。</p>
 * <p>[詳 細] 行グループ単位の選択を表します。
 *            選択方式を変えるときは現在の選択をクリアします。
 *            #getSelectedCells() で返す Collection のエレメントは IBaseTableRowGroup
 *            になります。
 *            このクラスでは BaseTableDataModel のエレメントの IBaseTableRowGroup
 *            から選択を管理しているためです。
 *            JCSelection.selected_cells は一切使用していません。
 *            また選択イベントは JCSelectEvent.SELECTION のみ通知しています。
 *            JCSelectEvent.BEFORE_SELECTION, JCSelectEvent.AFTER_SELECTION
 *            の選択イベント通知は行っていません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8</p>
 * <p>[履 歴] 2026/03/06 IV-V1-2-1 変更
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2026/03/06 松山勝彦 IV-V1-2-1 変更
 * @see BaseTable
 * @see BaseTableDataModel
 * @see IBaseTableRowGroup
 */
//IV-V1-2-1 変更行
//public class BaseTableSelectionModel extends JCSelection {
public class BaseTableSelectionModel {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BaseTableSelectionModel.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * テーブルデータモデルです。
     */
    protected BaseTableDataModel baseTableDataModel;

    /**
     * 最後の選択です。
     */
    protected IBaseTableRowGroup lastSelectedSelection;

    /**
     * テーブルです。
     */
    protected BaseTable table = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTable 汎用テーブル
     */
    //IV-V1-2-1 削除開始
    //protected BaseTableSelectionModel(JCTable newTable) {

        //super(newTable);
        //lastSelectedSelection = null;
        //table = (BaseTable)newTable;
        //baseTableDataModel = (BaseTableDataModel) table.getDataSource();
    //}
    //IV-V1-2-1 削除終了
    /**
     * <p>[概 要] このセレクションモデルへ指定した範囲のセルに選択を加えます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param selection 指定した範囲
     * @return 選択を受け入れるなら true
     */
    //IV-V1-2-1 削除開始
    //public boolean addSelection(JCCellRange selection) {

        //switch (policy) {

        //case JCTableEnum.SELECT_SINGLE:
        //case JCTableEnum.SELECT_RANGE:
            //return this.setSelection(selection);
        //default:
            //break;
        //}

        //if (selection.start_row < baseTableDataModel.getColumnHeaderSize()) {
            //return false;
        //}
        //IBaseTableRowGroup group = baseTableDataModel.getTableRowGroup(selection.start_row);
        //if (group != null && group.isSelectable()) {

            //boolean selectionFlag = !group.isSelected();

            //group.setSelected(selectionFlag);
            //if (table.getSelectListeners() != null) {
                //int index = baseTableDataModel.getDataRowIndex(group);
                //int lastIndex = index + group.getGroupRowCount() - 1;
                //JCSelectEvent selectEvent = createSelectEvent(
                    //JCSelectEvent.SELECTION, index, lastIndex,
                    //JCSelectEvent.ADD, selectionFlag);
                //table.fireJCSelectEvent(selectEvent);
                //if (selectEvent.isCancelled()) {
                    //group.setSelected(!selectionFlag);
                    //return false;
                //}
            //}
            //this.lastSelectedSelection = group;
            //table.repaint();
            //return true;
        //}
        //return false;
    //}
    //IV-V1-2-1 削除終了
    /**
     * <p>[概 要] 選択から重複範囲を取り除きます。</p>
     * <p>[詳 細] 何も行いません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void cleanup() {

    }

    /**
     * <p>[概 要] すべての選択をクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param b このフラグは使用されません
     */
    public void clearSelection(boolean b) {
        //IV-V1-2-1 削除開始
        //this.lastSelectedSelection = null;

        //int size = baseTableDataModel.getNumRows();

        //for (int i = baseTableDataModel.getColumnHeaderSize(); i < size;) {
            //IBaseTableRowGroup group = baseTableDataModel.getTableRowGroup(i);

            //if (group != null && group.isSelected()) {
                //group.setSelected(false);
                //if (table.getSelectListeners() != null) {
                    //int index = baseTableDataModel.getDataRowIndex(group);
                    //int lastIndex = i + group.getGroupRowCount() - 1;
                    //JCSelectEvent selectEvent = createSelectEvent(
                        //JCSelectEvent.SELECTION, index, lastIndex,
                        //JCSelectEvent.DESELECT, false);
                    //table.fireJCSelectEvent(selectEvent);
                    //if (selectEvent.isCancelled()) {
                        //group.setSelected(true);
                    //}
                //}
                //i += group.getGroupRowCount();
            //} else {
                //i++;
            //}
        //}
        //this.table.repaint();
        //IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 現在の選択を与えられた行と列に広げます。</p>
     * <p>[詳 細] このセレクションモデルの選択方式が範囲選択(SELECT_RANGE)、
     *            複数範囲選択(SELECT_MULTIRANGE)に設定されている時のみ有効です。
     *            選択無し(SELECT_NONE)及び単一選択(SELECT_SINGLE)の時は無効です。</p>
     * <p>[備 考] 特にありません。</p>
     * @param row 与えられた行インデックス
     * @param column 与えられた列インデックス
     * @return 選択を受け入れるなら true
     * @see #setSelectionPolicy(int)
     * @see #getSelectionPolicy()
     */
    public boolean extendSelection(int row, int column) {
        //IV-V1-2-1 変更開始
        //switch (policy) {
        //case JCTableEnum.SELECT_NONE:
        //case JCTableEnum.SELECT_SINGLE:
            //return false;
        //default:
            //break;
        //}

        //if (0 <= row && row < baseTableDataModel.getNumRows()) {
            //if (this.lastSelectedSelection == null) {
                //return this.addRowSelection(row, row);
            //} else {
                //IBaseTableRowGroup group = baseTableDataModel.getTableRowGroup(row);

                //if (group == lastSelectedSelection) {
                    //return true;
                //}

                //int rowIndex = baseTableDataModel.getDataRowIndex(group);
                //int rowLastSelectionIndex = baseTableDataModel.getDataRowIndex(lastSelectedSelection);
                //int startIndex;
                //int endIndex;
                //boolean selected = true;

                //if (rowLastSelectionIndex < rowIndex) {
                    //startIndex = rowLastSelectionIndex;
                    //endIndex = rowIndex;
                //} else {
                    //startIndex = rowIndex;
                    //endIndex = rowLastSelectionIndex;
                //}

                //if (endIndex < baseTableDataModel.getColumnHeaderSize()) {
                    //return false;
                //}

                //if (startIndex < baseTableDataModel.getColumnHeaderSize()) {
                    //startIndex = baseTableDataModel.getColumnHeaderSize();
                //}

                //IBaseTableRowGroup lastSelectedSelectionTmp = lastSelectedSelection;
                //this.clearSelection();
                //lastSelectedSelection = lastSelectedSelectionTmp;
                //for (int i = startIndex; i <= endIndex;) {
                    //group = baseTableDataModel.getTableRowGroup(i);
                    //if (group != null && group.isSelectable()
                        //&& group.isSelected() != selected) {
                        //group.setSelected(selected);

                        //if (table.getSelectListeners() != null) {
                            //int lastIndex = i + group.getGroupRowCount() - 1;
                            //JCSelectEvent selectEvent = createSelectEvent(
                                //JCSelectEvent.SELECTION, i, lastIndex,
                                //JCSelectEvent.EXTEND, selected);
                            //table.fireJCSelectEvent(selectEvent);
                            //if (selectEvent.isCancelled()) {
                                //group.setSelected(!selected);
                            //}
                        //}
                        //i += group.getGroupRowCount();
                    //} else {
                        //i++;
                    //}
                //}
                //table.repaint();
                //return true;
            //}
        //} else {
            //return false;
        //}
        return false;
        //IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] このセレクションモデルで選択されている行(IBaseTableRowGroup)
     *            すべてを含む Collection を返します。</p>
     * <p>[詳 細] エレメントはすべて IBaseTableRowGroup です。
     *            選択されている行とは IBaseTableRowGroup#isSelected() で
     *             true を返すインスタンスです。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 選択されている行の Collection
     */
    public Collection getSelectedCells() {
        //IV-V1-2-1 変更開始
        //int size = baseTableDataModel.getNumRows();
        //ArrayList list = new ArrayList(size);

        //for (int i = baseTableDataModel.getColumnHeaderSize(); i < size;) {
            //IBaseTableRowGroup group = baseTableDataModel.getTableRowGroup(i);
            //if (group != null) {
                //if (group.isSelected()) {
                    //list.add(group);
                //}
                //i += group.getGroupRowCount();
            //} else {
                //i++;
            //}
        //}
        //return list;
        return null;
        //IV-V1-2-1 変更完了
    }

    /**
     * <p>[概 要] 指定した行インデックスと列インデックスのセルが選択なら true を返し、
     *            以外は false を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param row 指定した行インデックス
     * @param column 指定した列インデックス
     * @return 選択フラグ
     * @see IBaseTableRowGroup#isSelected()
     */
    public boolean isSelected(int row, int column) {
        //IV-V1-2-1 変更開始
        //IBaseTableRowGroup group = baseTableDataModel.getTableRowGroup(row);
        //if (group != null) {
            //return group.isSelected();
        //}
        return false;
        //IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 指定した行か列に基づく選択を指定した状態にします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 指定した状態とは選択開始(SELECT) 加える(ADD)、広げている(EXTEND)、
     *            選択解除(DESELECT)、終わらせる(END)です。</p>
     * @param state 指定した状態
     * @param row 指定した行インデックス
     * @param column 指定した列インデックス
     * @return 選択を受け入れるなら true
     */
    public boolean select(int state, int row, int column) {
        //IV-V1-2-1 変更開始
        //if (policy == JCTableEnum.SELECT_NONE) {
            //return false;
        //}
        //if (row == JCTableEnum.NOVALUE || column == JCTableEnum.NOVALUE) {
            //return true;
        //}

        //if (row == JCTableEnum.NOTFOUND || column == JCTableEnum.NOTFOUND) {
            //return true;
        //}
        //boolean successFlag = false;

        //switch (state) {
        //case JCSelectEvent.SELECT:

            //successFlag = setSelection(row, column, row, column);
            //break;

        //case JCSelectEvent.EXTEND:

            //successFlag = extendSelection(row, column);
            //break;

        //case JCSelectEvent.ADD:

            //successFlag = addSelection(row, column, row, column);
            //break;

        //case JCSelectEvent.END:

            //successFlag = true;
            //break;
        //default:

            //break;
        //}
        //if (!successFlag) {

            //lastSelectedSelection = null;

        //}
        //return successFlag;
        return false;
        //IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] このセレクションモデルのすべての行グループを選択状態にします。</p>
     * <p>[詳 細] このセレクションモデルの選択方式が範囲選択(SELECT_RANGE)、
     *            複数範囲選択(SELECT_MULTIRANGE)に設定されている時のみ有効です。
     *            選択無し(SELECT_NONE)及び単一選択(SELECT_SINGLE)の時は無効です。
     *            また、IBaseTableRowGroup#isSelectable() で false を返す行は
     *            選択状態になりません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このセレクションモデルが選択をサポートするなら true
     * @see IBaseTableRowGroup#isSelectable()
     */
    public boolean selectAll() {
        //IV-V1-2-1 変更開始
        //switch (policy) {
        //case JCTableEnum.SELECT_NONE:
        //case JCTableEnum.SELECT_SINGLE:
            //return false;
        //default:
            //break;
        //}
        //int size = baseTableDataModel.getNumRows();

        //for (int i = baseTableDataModel.getColumnHeaderSize(); i < size;) {
            //IBaseTableRowGroup group = baseTableDataModel.getTableRowGroup(i);

            //if (group != null && group.isSelectable() && !group.isSelected()) {
                //group.setSelected(true);
                //if (table.getSelectListeners() != null) {
                    //int lastIndex = i + group.getGroupRowCount() - 1;
                    //JCSelectEvent selectEvent = createSelectEvent(
                        //JCSelectEvent.SELECTION, i, lastIndex,
                        //JCSelectEvent.ADD, true);
                    //table.fireJCSelectEvent(selectEvent);
                    //if (selectEvent.isCancelled()) {
                        //group.setSelected(false);
                    //}
                //}
                //i += group.getGroupRowCount();
            //} else {
                //i++;
            //}

        //}
        //this.lastSelectedSelection = null;
        //table.repaint();
        //return true;
        return false;
        //IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] このセレクションモデルに指定した範囲のセルに選択を設定します。</p>
     * <p>[詳 細] このセレクションモデルの選択方式が単一選択(SELECT_SINGLE)、
     *            範囲選択(SELECT_RANGE)、複数範囲選択(SELECT_MULTIRANGE)に設定されている時のみ有効です。
     *            選択無し(SELECT_NONE)の時は無効です。</p>
     * <p>[備 考] 特にありません。</p>
     * @param selection 指定した範囲
     * @return このセレクションモデルが選択をサポートするなら true
     */
    //IV-V1-2-1 削除開始
    //public boolean setSelection(JCCellRange selection) {

        //switch (policy) {
        //case JCTableEnum.SELECT_NONE:
            //return false;
        //default:
            //break;
        //}

        //if (selection.start_row < baseTableDataModel.getColumnHeaderSize()) {
            //return false;
        //}

        //boolean selectionFlag = true;
        //this.clearSelection();

        //IBaseTableRowGroup group = baseTableDataModel.getTableRowGroup(selection.start_row);
        //if (group != null && group.isSelectable()) {
            //lastSelectedSelection = group;

            //lastSelectedSelection.setSelected(selectionFlag);
            //if (table.getSelectListeners() != null) {
                //int index = baseTableDataModel.getDataRowIndex(lastSelectedSelection);
                //int lastIndex = index
                    //+ lastSelectedSelection.getGroupRowCount() - 1;
                //JCSelectEvent selectEvent = createSelectEvent(
                    //JCSelectEvent.SELECTION, index, lastIndex,
                    //JCSelectEvent.ADD, selectionFlag);

                //table.fireJCSelectEvent(selectEvent);
                //if (selectEvent.isCancelled()) {
                    //lastSelectedSelection.setSelected(!selectionFlag);
                    //return false;
                //}
            //}
            //table.repaint();
            //return true;
        //}
        //return false;
    //}

    /**
     * <p>[概 要] セレクトイベントを作成し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param type 選択タイプ
     * @param startRow 選択行インデックス
     * @param endRow 選択行インデックス
     * @param action 選択アクション
     * @param selectionFlag 選択フラグ
     * @return セレクトイベント
     */
    //private JCSelectEvent createSelectEvent(int type, int startRow, int endRow,
        //int action, boolean selectionFlag) {

        //if (selectionFlag) {
            //JCSelectEvent selectEvent = new JCSelectEvent(table, type,
                //startRow, 0, endRow, table.getNumColumns() - 1, action);
            //return selectEvent;
        //} else {
            //JCSelectEvent selectEvent = new JCSelectEvent(table, type,
                //startRow, 0, endRow, table.getNumColumns() - 1,
                //JCSelectEvent.DESELECT);
            //return selectEvent;
        //}
    //}
    //IV-V1-2-1 削除終了
}

/*
 * $Log: BaseTableSelectionModel.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */