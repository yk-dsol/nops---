package jp.co.ntt_f.ops.client.base.gui.widgets;

import java.awt.Color;
// CWK2-0041 SP 追加行
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
// CWK2-0225SI4 追加行
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
// CWK2-0041 SP 追加行
import javax.swing.CellRendererPane;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
// CWK2-0225SI4 追加行
import javax.swing.SwingUtilities;
import javax.swing.ToolTipManager;
import javax.swing.border.BevelBorder;
import javax.swing.border.CompoundBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.SoftBevelBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableColumnModel;
import javax.swing.text.TableView.TableRow;

// CWK2-0041 SP 追加行
import jp.co.ntt_f.ops.client.base.gui.widgets.tablecell.BaseComponentCellRenderer;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.ChngShowBtnConstants;
import jp.co.ntt_f.ops.message.eis.node.group.ConfirmAlarmDetailGroup;

/**
 * <p>[概 要] 汎用テーブルです。</p>
 * <p>[詳 細] 行グループ単位でデータを扱うよう拡張したクラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE6, JClass 6.4</p>
 * <p>[履 歴] 2006/3/23 CWK2-0040SP  対応。
 *            2006/3/28 CWK2-0041SP  対応。
 *            2006/5/22 CWK2-0225SI4 対応。
 *            2012/09/28 CWII-1627 SIバグ修正</p>
 * <p>Copyright(c) 2005,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 鎌田 佳代子
 * @author 2006/3/23 西村 正英 CWK2-0040SP  対応
 * @author 2006/3/28 西村 正英 CWK2-0041SP  対応
 * @author 2006/5/22 西村 正英 CWK2-0225SI4 対応
 * @author 2012/09/28 水野 陽一 CWII-1627 SIバグ修正
 * @see IBaseTableRowGroup
 */
//public class BaseTable extends JCTable {
public class BaseJTable extends JTable {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * テーブルデータモデルです。
     */
    protected BaseJTableDataModel baseTableDataModel;

    /**
     * テーブルレンダラーです。
     */
    protected BaseJTableRenderer renderer;

    /**
     * セルボーダです。
     */
    protected BevelBorder cellBorder = new BevelBorder(BevelBorder.LOWERED);

    /**
     * カラムヘッダーの背景色です。
     */
    protected Color columnHeaderBackGround = BaseColorConstants.BACK_TABLE_COLUMN;

    /**
     * カラムヘッダセルボーダです。
     */
    protected BevelBorder columnHeaderCellBorder = new BevelBorder(BevelBorder.RAISED);
    
    private List<MyBevelBorder> columnHeaderBorderList = new ArrayList<MyBevelBorder>();

    /**
     * カラムヘッダーの前景色です。
     */
    protected Color columnHeaderForeground = BaseColorConstants.FORE_TABLE_COLUMN;
    

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     */
    // TODO 現状呼び出している箇所無し
    public BaseJTable() {

        super();

        // セルのデフォルト背景色を設定。
        this.setBackground(BaseColorConstants.BACK_TABLE_CELL);

        // セルのデフォルト前景色を設定。
        this.setForeground(BaseColorConstants.FORE_WIDGETS);

    }
    
    // 引数に設定されたモデルを元にJTableを作成するコンストラクタ
    public BaseJTable(BaseJTableDataModel model, int[] width) {
        
        super(model);
        baseTableDataModel = model;
        
        // セルのデフォルト背景色を設定
        this.setBackground(BaseColorConstants.BACK_TABLE_CELL);

        // セルのデフォルト前景色を設定
        this.setForeground(BaseColorConstants.FORE_WIDGETS);
        
        // 自動サイズ調整をOFF
        this.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        
        // セルの高さを設定
        //super.setRowHeight(ChngShowBtnConstants.ROW_ROW_HEIGHT);
        
        // ヘッダーを無しに設定
        super.setTableHeader(null);
        
        // カラム数格納用変数
        int column = width.length;

        // カラム数の設定
        baseTableDataModel.setNumColumns(column);
        
        // 枠線を全て削除
        super.setShowGrid(false);
        
        // セル間の余白を削除
        super.setIntercellSpacing(new Dimension(0, 0));
        
        // レンダラーの作成
        renderer = new BaseJTableRenderer(this);

        // カラムの幅を設定
        for (int i = 0; i < column; i++) {
            
            // ヘッダー行をテーブルヘッダーとして扱う場合の設定
            //setPixelWidth(i, width[i]);
            //super.getTableHeader().setSize(width[i], ChngShowBtnConstants.HEAD_ROW_HEIGHT);
            
            // ヘッダー行を別テーブルとして扱う場合の設定
            // セルの横幅を設定
            super.getColumnModel().getColumn(i).setPreferredWidth(width[i]);
            
            // レンダラーを設定
            super.getColumnModel().getColumn(i).setCellRenderer(renderer);
        }
    }

    /**
     * <p>[概 要] 指定した行グループを選択追加します。</p>
     * <p>[詳 細] この処理はマウスで指定した行グループが左クリック + CTRL
     *            されたアクションと同じ処理を行います。
     *            ただし、汎用テーブルに設定されている選択方式に影響されます。
     *            よって #setSelectionPolicy(JCTableEnum.SELECT_MULTIRANGE)
     *            のとき以外が設定されているときは何も行いません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param group 指定した行グループ
     * @return 指定した行グループがこの汎用テーブルに存在しないときは false
     */
    /*
    public boolean addSelection(IBaseTableRowGroup group) {

        this.setSelectionPolicy(JCTableEnum.SELECT_MULTIRANGE);
        // データモデルのインデックスを取得
        int index = baseTableDataModel.getDataRowIndex(group);

        return super.selectionHandler.select(JCSelectEvent.ADD, index, 0);
    }
    */

    /**
     * <p>[概 要] 行グループを最下行に追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param group 行グループ
     */
    // CWK2-0225SI4 修正開始
    //public void addTableRowGroup(IBaseTableRowGroup group) {
    //
    //    baseTableDataView.addTableRowGroup(group);
    public void addTableRowGroup(final IBaseTableRowGroup group) {

        if (SwingUtilities.isEventDispatchThread()) {

            //baseTableDataView.addTableRowGroup(group);
            baseTableDataModel.addTableRowGroup(group);
            
        } else {

            try {

                // AWTイベントディスパッチスレッドで非同期的に実行
                SwingUtilities.invokeAndWait(new Runnable() {
                    public void run() {

                        //baseTableDataView.addTableRowGroup(group);
                        baseTableDataModel.addTableRowGroup(group);
                    }
                });
            } catch (InterruptedException e) {

                // 対応する必要はありません
            } catch (InvocationTargetException e) {

                // 対応する必要はありません
            }
        }
    // CWK2-0225SI4 修正終了
    }

    /**
     * <p>[概 要] 最下行に行グループを全て追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 全ての行を追加し、1つのイベントで処理させるので一件ずつ追加するよりもコストがかかりません。
     * @param groups 行グループ
     */
    public void addTableRowGroups(IBaseTableRowGroup[] groups) {

        // CWK2-0040 SP 追加開始
        //this.setRepaintEnabled(false);
        //this.setRelayoutRequired(false);
        // CWK2-0040 SP 追加終了

        baseTableDataModel.addTableRowGroups(groups);

        // CWK2-0040 SP 追加開始
        //this.setRelayoutRequired(true);
        //this.setRepaintEnabled(true);
        // CWK2-0040 SP 追加終了
    }

    /**
     * <p>[概 要] 最下行に行グループを全て追加します。</p>
     * <p>[詳 細] パラメータの groups の各エレメントには必ず IBaseTableRowGroup を実装したクラスである必要があります。
     * それ以外のオブジェクトがエレメントに設定されている場合は ClassCastException が発生します。</p>
     * <p>[備 考] 全ての行を追加し、1つのイベントで処理させるので一件ずつ追加するよりもコストがかかりません。</p>
     * @param groups 行グループ
     * @throws ClassCastException java.util.List のエレメントに IBaseTableRowGroup を実装していないオブジェクトがある場合
     */
    public void addTableRowGroups(List groups) {

        // CWK2-0040 SP 追加開始
        //this.setRepaintEnabled(false);
        //this.setRelayoutRequired(false);
        // CWK2-0040 SP 追加終了

        baseTableDataModel.addTableRowGroups(groups);

        // CWK2-0040 SP 追加開始
        //this.setRelayoutRequired(true);
        //this.setRepaintEnabled(true);
        // CWK2-0040 SP 追加終了
    }

    /**
     * <p>[概 要] 再描画の際に再配置するかどうかを設定します。</p>
     * <p>[詳 細] setRepaintEnabled を使用する場合に設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0040 SP 対応により追加。</p>
     * @param flag 再描画の際に再配置するなら true、そうでなければ false
     */
    public void setRelayoutRequired(boolean flag) {

//        super.setRelayoutRequired(flag);
    }

    /**
     * <p>[概 要] 設定されている比較関数と比較し、挿入される行グループのインデックスを返します。</p>
     * <p>[詳 細] 比較関数が設定されていない場合は、最下行のインデックスを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param group 行グループ
     * @return 行グループのインデックス
     */
    public int getComparedTableRowIndex(IBaseTableRowGroup group) {

        //return baseTableDataView.getComparedTableRowIndex(group);
        return 0;
    }

    /**
     * <p>[概 要] ソートを行いながら行グループを追加します。</p>
     * <p>[詳 細] ソート用比較オブジェクトが設定されていない場合は最下行へ追加します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param group 行グループ
     */
    // CWK2-0225SI4 修正開始
    //public void compareAdditionTableRowGroup(IBaseTableRowGroup group) {
    //
    //    baseTableDataView.compareAdditionTableRowGroup(group);
    public void compareAdditionTableRowGroup(final IBaseTableRowGroup group) {

        if (SwingUtilities.isEventDispatchThread()) {

//            baseTableDataView.compareAdditionTableRowGroup(group);
            baseTableDataModel.compareAdditionTableRow(group);
            
        } else {

            try {

                // AWTイベントディスパッチスレッドで非同期的に実行
                SwingUtilities.invokeAndWait(new Runnable() {
                    public void run() {

//                        baseTableDataView.compareAdditionTableRowGroup(group);
                        baseTableDataModel.compareAdditionTableRow(group);
                    }
                });
            } catch (InterruptedException e) {

                // 対応する必要はありません
            } catch (InvocationTargetException e) {

                // 対応する必要はありません
            }
        }
    // CWK2-0225SI4 修正終了
    }

    /**
     * <p>[概 要] 情報を破棄します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void dispose() {

//        this.baseTableDataView.dispose();
//        this.baseTableDataModel.dispose();
//        ToolTipManager.sharedInstance().unregisterComponent(this);
//        super.dispose();

    }

    /**
     * <p>[概 要] 指定した行グループを選択拡張します。</p>
     * <p>[詳 細] この処理はマウスで指定した行グループが左クリックドラッギング、
     *            左クリック + SHIFT されたアクションと同じ処理を行います。
     *            ただし、汎用テーブルに設定されている選択方式に影響されます。
     *            よって #setSelectionPolicy(JCTableEnum.SELECT_NONE) または
     *            #setSelectionPolicy(JCTableEnum.SELECT_SINGLE) が設定されているときは
     *            何も行いません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param group 指定した行グループ
     * @return 指定した行グループがこの汎用テーブルに存在しないときは false
     */
//    public boolean extendSelection(IBaseTableRowGroup group) {

        // データモデルのインデックスを取得
//        int index = baseTableDataModel.getDataRowIndex(group);
//        return super.selectionHandler.select(JCSelectEvent.EXTEND, index, 0);
//    }

    /**
     * <p>[概 要] 指定された抽出条件に一致する行グループを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param finder 抽出条件を記述したオブジェクト
     * @return 抽出条件に一致する行グループのリスト
     */
    public List findTableRowGroup(IBaseTableRowGroupFinder finder) {

        return baseTableDataModel.findTableRowGroup(finder);
    }

    /**
     * <p>[概 要] セルボーダを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return セルボーダ
     */
//    public CellBorderModel getCellBorder() {
    public BevelBorder getCellBorder() {

        return cellBorder;
    }

    /**
     * <p>[概 要] セルボーダを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCellBorder セルボーダ
     */
//    public void setCellBorder(CellBorderModel newCellBorder) {
    public void setCellBorder(BevelBorder newCellBorder) {

        cellBorder = newCellBorder;
        //this.getDefaultCellStyle().setCellBorder(newCellBorder);
        
    }

    /**
     * <p>[概 要] 指定したセルのセルスタイルを取得し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param row 行
     * @param column 列
     * @return セルスタイル
     */
    /*
    public CellStyleModel getCellStyle(int row, int column) {

        BaseCellStyle cellStyle = baseTableDataModel.getCellStyleAt(row, column);
        if (cellStyle == null) {
            if (row < baseTableDataModel.getColumnHeaderSize()) {
                cellStyle = new BaseCellStyle(getDefaultLabelStyle());
            } else {
                cellStyle = new BaseCellStyle(getDefaultCellStyle());
            }
            baseTableDataModel.setCellStyleAt(row, column,cellStyle);
        }

        if (cellStyle.getForeground() == null) {
            if (row < baseTableDataModel.getColumnHeaderSize()) {
                cellStyle.setForeground(getColumnHeaderForeground());
            } else {
                cellStyle.setForeground(getForeground());
            }
        }
        if (cellStyle.getBackground() == null) {
            if (row < baseTableDataModel.getColumnHeaderSize()) {
                cellStyle.setBackground(getColumnHeaderBackGround());
            } else {
                cellStyle.setBackground(getBackground());
            }
        }
        if (cellStyle.getCellBorder() == null) {
            if (row < baseTableDataModel.getColumnHeaderSize()) {
                cellStyle.setCellBorder(getColumnHeaderCellBorder());
            } else {
                cellStyle.setCellBorder(getCellBorder());
            }
        }

        return cellStyle;
    }
    */

    /**
     * <p>[概 要] CellStyleRanges を作成した java.util.Collection に設定し返します。</p>
     * <p>[詳 細] 必ず null を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cellStyle セルスタイル
     * @return null
     */
    /*
    public Collection getCellStyleRanges(CellStyleModel cellStyle) {

        return null;

    }
    */

    /**
     * <p>[概 要] セルスタイルを作成した java.util.Collection に設定し返します。</p>
     * <p>[詳 細] 必ず null を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return null
     */
    public Collection getCellStyles() {

        return null;

    }

    /**
     * <p>[概 要] セルスタイルを作成した java.util.List に設定し返します。</p>
     * <p>[詳 細] 必ず null を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return null
     */
    public List getCellStyleValues() {

        return null;
    }

    /**
     * <p>[概 要] カラムヘッダーの背景色を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return カラムヘッダーの背景色
     */
    public Color getColumnHeaderBackGround() {

        return columnHeaderBackGround;
    }

    /**
     * <p>[概 要] カラムヘッダセルボーダを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return カラムヘッダセルボーダ
     */
    //public CellBorderModel getColumnHeaderCellBorder() {
    public BevelBorder getColumnHeaderCellBorder() {

        return columnHeaderCellBorder;
    }

    /**
     * <p>[概 要] カラムヘッダーの前景色を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return カラムヘッダーの前景色
     */
    public Color getColumnHeaderForeground() {

        return columnHeaderForeground;
    }

    /**
     * <p>[概 要] 条件オブジェクトと一致する行グループのリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param equal 条件オブジェクト
     * @return 一致する行グループのリスト
     */
    public List getEqualTableRowGroupList(Object equal) {

        return baseTableDataModel.getEqualTableRowGroupList(equal);
    }

    /**
     * <p>[概 要] 指定された行グループのインデックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param group 行グループ
     * @return 行のインデックス
     */
    public int getRowIndex(IBaseTableRowGroup group) {

        //return baseTableDataView.getGroupRowIndex(group);
        return baseTableDataModel.getRowIndex(group);
        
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
        return baseTableDataModel.getRowIndexView(group);

    }

    /**
     * <p>[概 要] 選択されている行グループのリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 選択されている行グループ(IBaseTableRowGroup)のリスト
     */
//    public List getSelectedTableRowGroup(int selectedRow) {
    public IBaseTableRow getSelectedTableRowGroup(int selectedRow) {

//        return (List) super.selectionHandler.getSelectedCells();
        
        return baseTableDataModel.getTableRow(selectedRow);

    }

    /**
     * <p>[概 要] 指定された行インデックスの行グループを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowIndex 行インデックス
     * @return 行グループ
     */
    public IBaseTableRowGroup getTableRowGroup(int rowIndex) {

        //return baseTableDataView.getTableRowGroup(rowIndex);
        return baseTableDataModel.getTableRowGroup(rowIndex);
    }
    
    /**
     * <p>[概 要] 指定された行インデックスのビューの行グループを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowIndex 行インデックス
     * @return 行グループ
     */
    public IBaseTableRowGroup getTableRowGroupView(int rowIndex) {

        //return baseTableDataView.getTableRowGroup(rowIndex);
        return baseTableDataModel.getTableRowGroupView(rowIndex);
    }


    /**
     * <p>[概 要] 指定された行インデックスの行を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowIndex 行インデックス
     * @return 行
     */
    public IBaseTableRow getTableRow(int rowIndex) {

        //return baseTableDataView.getTableRow(rowIndex);
        return baseTableDataModel.getTableRow(rowIndex);
    }

    /**
     * <p>[概 要] ツールチップの文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event マウスイベント
     * @return ツールチップの文字列
     */
    public String getToolTipText(MouseEvent event) {

        String toolTipText = null;

//        JCCellPosition cp = super.XYToCell(event.getX(), event.getY());
        int cpRow = event.getY() / getRowHeight();
        int cpColumn = getColumnModel().getColumnIndexAtX(event.getX());

//        IBaseTableRow tableRow = this.baseTableDataModel.getTableRow(cp.row);
        IBaseTableRow tableRow = this.baseTableDataModel.getTableRowView(cpRow);

        if (tableRow == null) {
            return null;
        }
        IBaseTableRowGroup group = tableRow.getTableRowGroup();
        List toolTipList = group.getToolTipText();
        if (toolTipList == null) {
            return null;
        }
        int groupRow = tableRow.getGroupRowIndex();
//        int groupColumn = cp.column;
        int groupColumn = cpColumn;
        int size = toolTipList.size();
        for (int j = 0; j < size; j++) {
            IBaseTableRowGroup.IBaseToolTipValue tooltipValue = (IBaseTableRowGroup.IBaseToolTipValue) toolTipList.get(j);
//            JCCellRange range = tooltipValue.getCellRange();
            BaseJTableCellRange range = tooltipValue.getJTableCellRange();

            if (range.start_row <= groupRow && groupRow <= range.end_row
                && range.start_column <= groupColumn
                && groupColumn <= range.end_column) {
                return tooltipValue.getText();
            }
        }

        return toolTipText;
    }

    /**
     * <p>[概 要] 指定された行インデックスへ行グループを挿入します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param group 行グループ
     * @param rowIndex 行インデックス
     */
    // CWK2-0225SI4 修正開始
    //public void insertTableRowGroup(IBaseTableRowGroup group, int rowIndex) {
    //
    //    baseTableDataView.insertTableRowGroup(group, rowIndex);
    public void insertTableRowGroup(final IBaseTableRowGroup group, final int rowIndex) {

        /*
        if (SwingUtilities.isEventDispatchThread()) {

            baseTableDataView.insertTableRowGroup(group, rowIndex);
        } else {

            try {

                // AWTイベントディスパッチスレッドで非同期的に実行
                SwingUtilities.invokeAndWait(new Runnable() {
                    public void run() {

                        baseTableDataView.insertTableRowGroup(group, rowIndex);
                    }
                });
            } catch (InterruptedException e) {

                // 対応する必要はありません
            } catch (InvocationTargetException e) {

                // 対応する必要はありません
            }
        }
        */
    // CWK2-0225SI4 修正終了
    }

    /**
     * <p>[概 要] 行をすべて削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] #removeAll() を行うとカラムヘッダも削除するのでデータのみ
     *            削除を行うときは必ずこのメソッドを使用します。</p>
     */
    public void removeAllData() {

        // CWII-1627 SI 追加開始
        /*
        // テーブルの初期状態を保持
        final boolean initRepaintEnabled = this.isRepaintEnabled();
        final boolean initRelayoutRequired = this.isRelayoutRequired();
        final boolean initEnable = this.isEnabled();

        // 非表示のテーブルの場合、再描画の設定を変更。
        if (!this.isVisible()) {
            this.setRepaintEnabled(false);
            this.setRelayoutRequired(false);
        }
        */
        // CWII-1627 SI 追加終了

        this.baseTableDataModel.removeAllData();

        // CWK2-0041 SP 追加開始
        Component[] cComponent = super.getComponents();
        int cComponentSize = cComponent.length;

        for (int i = 0; i < cComponentSize; i++) {

            if (cComponent[i] instanceof CellRendererPane) {

                CellRendererPane pane = (CellRendererPane) cComponent[i];
                Component[] bComponent = pane.getComponents();
                int bComponentSize = bComponent.length;

                for (int j = bComponentSize - 1; j >= 0; j--) {

                    if (bComponent[j] instanceof BaseComponentCellRenderer) {

                        pane.remove(bComponent[j]);
                    }
                }
            }
        }
        // CWK2-0041 SP 追加終了

        // CWII-1627 SI 追加開始
        /*
        // 非表示のテーブルの場合、再描画の設定を戻す。
        final BaseTable table = this;
        if (!table.isVisible()) {
            if (SwingUtilities.isEventDispatchThread()) {
                table.setEnabled(false);
                table.setRelayoutRequired(initRelayoutRequired);
                table.setRepaintEnabled(initRepaintEnabled);
                table.setEnabled(initEnable);
            } else {
                try {
                    // AWTイベントディスパッチスレッドで非同期的に実行
                    SwingUtilities.invokeAndWait(new Runnable() {
                        public void run() {
                            table.setEnabled(false);
                            table.setRelayoutRequired(initRelayoutRequired);
                            table.setRepaintEnabled(initRepaintEnabled);
                            table.setEnabled(initEnable);
                        }
                    });
                } catch (InterruptedException e) {
                    // 対応する必要はありません
                } catch (InvocationTargetException e) {
                    // 対応する必要はありません
                }
            }
        }
        */
        // CWII-1627 SI 追加終了
    }

    /**
     * <p>[概 要] 指定された行グループを削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param group 行グループ
     */
    // CWK2-0225SI4 修正開始
    //public boolean removeTableRowGroup(IBaseTableRowGroup group) {
    //
    //    return baseTableDataView.removeTableRowGroup(group);
    public void removeTableRowGroup(final IBaseTableRowGroup group) {

        if (SwingUtilities.isEventDispatchThread()) {

//            baseTableDataView.removeTableRowGroup(group);
            baseTableDataModel.removeTableRowGroup(group);
        } else {

            try {

                // AWTイベントディスパッチスレッドで非同期的に実行
                SwingUtilities.invokeAndWait(new Runnable() {
                    public void run() {

//                        baseTableDataView.removeTableRowGroup(group);
                        baseTableDataModel.removeTableRowGroup(group);
                    }
                });
            } catch (InterruptedException e) {

                // 対応する必要はありません
            } catch (InvocationTargetException e) {

                // 対応する必要はありません
            }
        }
    // CWK2-0225SI4 修正終了
    }

    /**
     * <p>[概 要] 指定された行インデックスの行グループを削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowIndex 行インデックス
     */
    // CWK2-0225SI4 修正開始
    //public boolean removeTableRowGroup(int rowIndex) {
    //
    //    return baseTableDataView.removeTableRowGroup(rowIndex);
    public void removeTableRowGroup(final int rowIndex) {

        /*
        if (SwingUtilities.isEventDispatchThread()) {

            baseTableDataView.removeTableRowGroup(rowIndex);
        } else {

            try {

                // AWTイベントディスパッチスレッドで非同期的に実行
                SwingUtilities.invokeAndWait(new Runnable() {
                    public void run() {

                        baseTableDataView.removeTableRowGroup(rowIndex);
                    }
                });
            } catch (InterruptedException e) {

                // 対応する必要はありません
            } catch (InvocationTargetException e) {

                // 対応する必要はありません
            }
        }
        */
    // CWK2-0225SI4 修正終了
    }

    /**
     * <p>[概 要] 指定された行インデックスの行グループの表示状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <P>[履 歴] CWK2-0225SI4 対応により追加。</p>
     * @param rowIndex 行インデックス
     * @param value 行グループの表示状態が非表示なら true、そうでなければ false
     */
    public void setRowHidden(final int rowIndex, final boolean value, IBaseTableRowGroup group, IBaseTableRow addRow) {

        if (SwingUtilities.isEventDispatchThread()) {

            //super.setRowHidden(rowIndex, value);
            if(!value) {
                
                // 表示するためにビューに追加
                baseTableDataModel.addRowIndex(rowIndex, addRow);
                
                if(group.isSelected()) {
                    
                    for(int i = 0 ; i < this.getColumnCount() ; i++) {
                        
                        // 選択行を暗くする
                        IBaseTableRow row = baseTableDataModel.getTableRowView(rowIndex);
                        BaseJTableCellStyle cellStyle = row.getJTableCellStyleAt(i);
                        
                        if(cellStyle.getBackground() != null) {
                            
                            Color color = cellStyle.getBackground().darker();
                            cellStyle.setBackground(color);
                            row.getTableCellItemAt(i).setJTableCellStyle(cellStyle);
                            
                        }
                        
                    }
                }
                
                // 追加イベントをJTableに通知
                baseTableDataModel.fireTableRowsInserted(rowIndex, rowIndex + 1);
                
            } else {
                
                if(group.isSelected()) {
                
                    for(int i = 0 ; i < this.getColumnCount() ; i++) {
                        
                        // 選択されていた行を元の色に戻す
                        IBaseTableRow row = baseTableDataModel.getTableRowView(rowIndex);
                        BaseJTableCellStyle cellStyle = row.getJTableCellStyleAt(i);
                        
                        if(cellStyle.getBackground() != null) {
                            
                            Color color = cellStyle.getBackground().brighter();
                            cellStyle.setBackground(color);
                            row.getTableCellItemAt(i).setJTableCellStyle(cellStyle);
                            
                        }
                        
                    }
                }
                
                // 非表示にするためにビューから削除
                baseTableDataModel.removeRowIndex(rowIndex);

                // 削除イベントをJTableに通知
                baseTableDataModel.fireTableRowsDeleted(rowIndex, rowIndex);
            }
            
        } else {

            try {

                // AWTイベントディスパッチスレッドで非同期的に実行
                SwingUtilities.invokeAndWait(new Runnable() {
                    public void run() {

                        setRowHidden(rowIndex, value, group, addRow);
                    }
                });
            } catch (InterruptedException e) {

                // 対応する必要はありません
            } catch (InvocationTargetException e) {

                // 対応する必要はありません
            }
        }
    }

    /**
     * <p>[概 要] デフォルトヘッダセルスタイルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return デフォルトヘッダセルスタイル
     */
//    public CellStyleModel getDefaultLabelStyle() {
//
//        if (super.default_label_style == null) {
//            default_label_style = this.createColumnCellStyle();
//        }
//        return default_label_style;
//        
//        return this.createColumnCellStyle();
//    }

    /**
     * <p>[概 要] デフォルトセルスタイルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return デフォルトセルスタイル
     */
//    public CellStyleModel getDefaultCellStyle() {
//
//        if (super.default_cell_style == null) {
//            default_cell_style = this.createCellStyle();
//        }
//        return default_cell_style;
//        
//        return this.createColumnCellStyle();
//    }

    /**
     * <p>[概 要] 指定したセルへセルスタイルを設定します。</p>
     * <p>[詳 細] 何も行いません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param row 行
     * @param column 列
     * @param cellStyle セルスタイル
     */
//    public void setCellStyle(int row, int column, CellStyleModel cellStyle) {
//
//    }

    /**
     * <p>[概 要] セルスタイルを設定します。</p>
     * <p>[詳 細] 何も行いません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cellRange セルレンジ
     * @param cellStyle セルスタイル
     */
//    public void setCellStyle(JCCellRange cellRange, CellStyleModel cellStyle) {
//
//    }

    /**
     * <p>[概 要] SeriesModel を設定します。</p>
     * <p>[詳 細] 何も行いません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cellStyleModel SeriesModel
     */
//    public void setCellStyles(SeriesModel cellStyleModel) {
//
//    }

    /**
     * <p>[概 要] カラムヘッダーを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnHeader カラムヘッダー
     * @param width        全ての列の幅
     */
    public void setColumnHeader(IBaseTableRowGroup columnHeader) {

        baseTableDataModel.setColumnHeader(columnHeader);
        //baseTableDataModel.addTableRowGroup(columnHeader);
        
        //DefaultTableCellRenderer renderer = new DefaultTableCellRenderer();
        //renderer.setBorder(cellBorder);
        
        // 縦の枠線を全て削除
        //super.setShowVerticalLines(false);
        
        // 横の枠線を全て削除
        //super.setShowHorizontalLines(false);
        
        // ヘッダー行の高さを設定
        //super.setRowHeight(0, ChngShowBtnConstants.HEAD_ROW_HEIGHT * 3);

//        if (columnHeader != null) {
//            // カラムヘッダーを固定表示にする。
//            //super.setFrozenRows(columnHeader.getGroupRowCount());
//            // 行の順序変更を無効化
//            super.getTableHeader().setReorderingAllowed(false);
//            // 行のサイズ変更を無効化
//            super.getTableHeader().setResizingAllowed(false);
//        } else {
//            //super.setFrozenRows(0);
//            // 行の順序変更を無効化
//            super.getTableHeader().setReorderingAllowed(false);
//            // 行のサイズ変更を無効化
//            super.getTableHeader().setResizingAllowed(false);
//        }

    }
    
    /**
     * <p>[概 要] カラムヘッダーを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnHeader カラムヘッダー
     * @param width        全ての列の幅
     */
    public void setTableHeader(JTableHeader columnHeader, int[] width) {
        
        int column = width.length;

        baseTableDataModel.setNumColumns(column);
        
        
        //baseTableDataModel.setColumnHeader(columnHeader);
        //baseTableDataModel.addTableRowGroup(columnHeader);
        
        //DefaultTableCellRenderer renderer = new DefaultTableCellRenderer();
        //renderer.setBorder(cellBorder);
        
        // 縦の枠線を全て削除
        //super.setShowVerticalLines(false);
        
        // 横の枠線を全て削除
        //super.setShowHorizontalLines(false);
        
        // 枠線を全て削除
        super.setShowGrid(false);
        
        // セル間の余白を削除
        super.setIntercellSpacing(new Dimension(0, 0));

        // カラムヘッダ以外の幅とレンダラーを設定
        for (int i = 0; i < column; i++) {
            
            //setPixelWidth(i, width[i]);
            //super.getTableHeader().setSize(width[i], ChngShowBtnConstants.HEAD_ROW_HEIGHT);
            super.getColumnModel().getColumn(i).setPreferredWidth(width[i]);
            
            // レンダラーの設定
            super.getColumnModel().getColumn(i).setCellRenderer(renderer);
            
        }
        
        // ヘッダー行の高さを設定
        //super.setRowHeight(0, ChngShowBtnConstants.HEAD_ROW_HEIGHT * 3);
        
        // ヘッダーにマウスリスナを追加
        columnHeader.addMouseListener(new MouseAdapter() {
            @Override public void mousePressed(MouseEvent e) {
                int col = columnHeader.columnAtPoint(e.getPoint());
                Object obj = columnHeader.findComponentAt(e.getPoint());
                if(obj instanceof JButton) {
                    int a = 1;
                }
            }
        });
        
        // カラムヘッダを設定
        columnHeader.setDefaultRenderer(renderer);
        super.setTableHeader(columnHeader);

        if (columnHeader != null) {
            // カラムヘッダーを固定表示にする。
            //super.setFrozenRows(columnHeader.getGroupRowCount());
            // 行の順序変更を無効化
            super.getTableHeader().setReorderingAllowed(false);
            // 行のサイズ変更を無効化
            super.getTableHeader().setResizingAllowed(false);
        } else {
            //super.setFrozenRows(0);
            // 行の順序変更を無効化
            super.getTableHeader().setReorderingAllowed(false);
            // 行のサイズ変更を無効化
            super.getTableHeader().setResizingAllowed(false);
        }
        
    }

    /**
     * <p>[概 要] カラムヘッダーの背景色を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newColumnHeaderBackGround カラムヘッダーの背景色
     */
    public void setColumnHeaderBackGround(Color newColumnHeaderBackGround) {

        /*
        this.columnHeaderBackGround = newColumnHeaderBackGround;
        if (super.default_label_style != null) {
            super.default_label_style.setBackground(newColumnHeaderBackGround);
        }
        */
        
    }

    /**
     * <p>[概 要] 背景色を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bg 背景色
     */
//    public void setBackground(Color bg) {
//
//        this.getDefaultCellStyle().setBackground(bg);
//        super.setBackground(bg);
//    }

    /**
     * <p>[概 要] カラムヘッダセルボーダを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newColumnHeaderCellBorder カラムヘッダセルボーダ
     */
//    public void setColumnHeaderCellBorder(CellBorderModel newColumnHeaderCellBorder) {
//
//        columnHeaderCellBorder = newColumnHeaderCellBorder;
//        getDefaultLabelStyle().setCellBorder(newColumnHeaderCellBorder);
//    }

    /**
     * <p>[概 要] カラムヘッダーの前景色を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newColumnHeaderForeground カラムヘッダーの前景色
     */
//    public void setColumnHeaderForeground(Color newColumnHeaderForeground) {
//
//        this.columnHeaderForeground = newColumnHeaderForeground;
//        getDefaultLabelStyle().setForeground(newColumnHeaderForeground);
//    }

    /**
     * <p>[概 要] ソート用比較オブジェクトを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param comparator ソート用比較オブジェクト
     */
    public void setComparator(Comparator comparator) {

        //baseTableDataView.setComparator(comparator);
    }

    /**
     * <p>[概 要] 前景色を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bg 前景色
     */
    public void setForeground(Color bg) {

        super.setForeground(bg);
        /*
        if (super.default_cell_style != null) {
            super.default_cell_style.setForeground(bg);
        }
        */
    }

    /**
     * <p>[概 要] 指定した行グループを選択します。</p>
     * <p>[詳 細] この処理はマウスで指定した行グループが左クリック、右クリックされたアクションと
     *            同じ処理を行います。
     *            ただし、汎用テーブルに設定されている選択方式に影響されます。
     *            よって #setSelectionPolicy(JCTableEnum.SELECT_NONE)
     *            が設定されているときは何も行いません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param group 指定した行グループ
     * @return 指定した行グループがこの汎用テーブルに存在しないときは false
     */
    public boolean setSelection(IBaseTableRowGroup group) {

        // データモデルのインデックスを取得
//        int index = baseTableDataModel.getDataRowIndex(group);
        int index = getRowIndexView(group);

        // 選択した行が既に選択されているか否かを判定
        if(!group.isSelected()) {
            
            int rowGroupCnt = baseTableDataModel.getNumRowsView();
            // 現在選択状態になっている行グループが存在していないかを検索する
            for(int i = 0; i < rowGroupCnt; i++) {
                
                IBaseTableRowGroup rowGroup = baseTableDataModel.getTableRowGroupView(i);
                
                // 選択状態になっている行グループが存在した場合、その行グループの選択状態を解除する
                if(rowGroup.isSelected()) {
                    
                    // 現在選択されている行グループの選択状態を解除
                    rowGroup.setSelected(false);
                    
                    for(int j = 0; j < rowGroup.getViewGroupRowCount(); j++) {
                        
                        for(int k = 0; k < this.getColumnCount() ;k++) {
                           
                            // 選択されていた行を元の色に戻す
                            IBaseTableRow row = rowGroup.getTableRow(j);
                            BaseJTableCellStyle cellStyle = row.getJTableCellStyleAt(k);
                            if(cellStyle.getBackground() != null) {
                                
                                Color color = cellStyle.getBackground().brighter();
                                cellStyle.setBackground(color);
                                row.getTableCellItemAt(k).setJTableCellStyle(cellStyle);
                                
                            }
                            
                        }
                        
                    }
                }
                
                
            }
            
            super.setRowSelectionInterval(index, index + group.getViewGroupRowCount() - 1);
        
            group.setSelected(true);
            
            for(int i = 0; i < group.getViewGroupRowCount() ; i++) {
                
                for(int j = 0 ; j < this.getColumnCount() ; j++) {
                    
                    // 選択行を暗くする
                    IBaseTableRow row = group.getTableRow(i);
                    BaseJTableCellStyle cellStyle = row.getJTableCellStyleAt(j);
                    if(cellStyle.getBackground() != null) {
                        Color color = cellStyle.getBackground().darker();
                        cellStyle.setBackground(color);
                        row.getTableCellItemAt(j).setJTableCellStyle(cellStyle);
                        
                    }
                    
                }
                
            }
            
            // 背景色が更新されたので更新イベントを通知
            baseTableDataModel.fireTableDataChanged();
        
        }
            
        //return super.selectionHandler.select(JCSelectEvent.SELECT, index, 0);

        return true;
    }

    /**
     * <p>[概 要] 行追加処理を cellLayout, moveables, rowHeights に通知します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param addedRowPosition 追加行位置
     * @param numAffected 追加行数
     * @param numRows データソースの行数
     * @param numColumns データソースの列数
     */
    protected void addRow(int addedRowPosition, int numAffected, int numRows,
        int numColumns) {

        /*
        // moveables へ addedRowPosition から numAffected 行数分 shift を行う。
        this.shiftRowSeries(addedRowPosition, numAffected, 1);

        if (cellLayout != null) {
            // cellLayout へ addedRowPosition から numAffected 行数分 shift を行う。
            super.cellLayout.addRows(addedRowPosition, numAffected);
        }

        // 画面の更新を行う。
        super.requestChange(TableChangeHandler.TABLE_RECALC_ROW_HEIGHTS);
        */
    }

    /**
     * <p>[概 要] デフォルトのデータ区画セルスタイルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return セルスタイル
     */
//    protected CellStyleModel createCellStyle() {
//
//        BaseCellStyle cellStyle = new BaseCellStyle();
//        cellStyle.setBackground(super.getBackground());
//        cellStyle.setForeground(super.getForeground());
//        //cellStyle.setCellBorder(this.getCellBorder());
//        return cellStyle;
//    }

    /**
     * <p>[概 要] デフォルトのカラムヘッダ区画セルスタイルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return セルスタイル
     */
//    protected CellStyleModel createColumnCellStyle() {
//
//        BaseCellStyle cellStyle = new BaseCellStyle();
//        cellStyle.setBackground(this.getColumnHeaderBackGround());
//        cellStyle.setForeground(this.getColumnHeaderForeground());
//        //cellStyle.setCellBorder(this.getColumnHeaderCellBorder());
//        return cellStyle;
//    }

    /**
     * <p>[概 要] 汎用テーブルデータモデルを作成しテーブルに設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void createDefaultDataSource() {

        //baseTableDataModel = new BaseJTableDataModel();
        //setDataSource(baseTableDataModel);
    }

    /**
     * <p>[概 要] 汎用テーブルデータビューを作成しテーブルに設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void createDefaultDataView() {

        //baseTableDataView = new BaseTableDataView(this);
        //setDataView(baseTableDataView);
    }

    /**
     * <p>[概 要] デフォルトセレクションモデルを作成し設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    /*
    protected void createDefaultSelectionModel() {

        SelectionModel oldSelectionModel = selectionHandler;

        SelectionModel newSelectionModel = new BaseTableSelectionModel(this);

        setSelectionModel(newSelectionModel);
        addToMoveables(newSelectionModel, oldSelectionModel);

    }
    */

    /**
     * <p>[概 要] JCSelectEvent を selectListeners に送ります。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event JCSelectEvent
     */
//    protected void fireJCSelectEvent(JCSelectEvent event) {
//
//        super.fireJCSelectEvent(event);
//    }

    /**
     * <p>[概 要] 指定された列インデックスの CellSize を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param column 列インデックス
     * @return CellSize
     */
//    protected CellSize getColumnCellSize(int column) {
//
//        return super.getColumnCellSize(column);
//    }

    /**
     * <p>[概 要] 指定された行インデックスの CellSize を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param row 行インデックス
     * @return CellSize
     */
//    protected CellSize getRowCellSize(int row) {
//
//        return super.getRowCellSize(row);
//    }

    /**
     * <p>[概 要] selectListeners を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return selectListeners
     */
//    protected JCListenerList getSelectListeners() {
//
//        return selectListeners;
//    }

    /**
     * <p>[概 要] 行を add or delete によるシフトの処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param startRow スタート位置
     * @param numRows 列の数
     * @param direction insert の場合 +1 , deleteの場合 -1 を設定
     */
    /*
    protected void shiftRowSeries(int startRow, int numRows, int direction) {

        if (moveables != null) {
            int size = moveables.size();
            for (int i = 0; i < size; i++) {
                Moveable moveable = (Moveable) moveables.elementAt(i);
                moveable.shiftRow(startRow, numRows, direction);
            }
        }
        if (rowHeights != null) {
            rowHeights.shift(startRow, numRows, direction);
        }
    }
    */

    /**
     * <p>[概 要] データソースのスナップショットを作成し返します。</p>
     * <p>[詳 細] このデータソースへの編集はできません。
     * add remove insert を行うと UnsupportedOperationException が発生します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データソース
     */
    public BaseJTableDataModel getSnapShotDataSouce() {

        return this.baseTableDataModel.getSnapShotDataSouce();
    }

    /**
     * <p>[概 要] IBaseTableRowGroup の List のスナップショットを作成し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return List
     */
    public List getSnapShotGroupRowList() {

        return this.baseTableDataModel.getSnapShotGroupRowList();
    }
    
    /**
     * <p>[概 要] IBaseTableRowGroup の List のスナップショットをビューから作成し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return List
     */
    public List getSnapShotGroupRowViewList() {

        return this.baseTableDataModel.getSnapShotGroupRowViewList();
    }
    
    public BaseJTableDataModel getBaseTableDataModel() {
        return baseTableDataModel;
    }

    public List<MyBevelBorder> getColumnHeaderBorderList() {
        return columnHeaderBorderList;
    }

}

/*
 * $Log$
 */