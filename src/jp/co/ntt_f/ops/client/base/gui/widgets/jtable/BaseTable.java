package jp.co.ntt_f.ops.client.base.gui.widgets.jtable;

import java.awt.Color;
// CWK2-0041 SP 追加行
import java.awt.Component;
// IV-V1-2-1 追加行
import java.awt.Dimension;
import java.awt.event.MouseEvent;
// CWK2-0225SI4 追加行
import java.lang.reflect.InvocationTargetException;
// IV-V1-2-1 追加行
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
// CWK2-0041 SP 追加行
import javax.swing.CellRendererPane;
// IV-V1-2-1 追加行
import javax.swing.JTable;
// CWK2-0225SI4 追加行
import javax.swing.SwingUtilities;
// IV-V1-2-1 削除行
//import javax.swing.ToolTipManager;
// IV-V1-2-1 追加開始
import javax.swing.border.BevelBorder;
import javax.swing.table.JTableHeader;
// IV-V1-2-1 追加終了

// CWK2-0041 SP 追加行
// IV-V1-2-1 変更行
//import jp.co.ntt_f.ops.client.base.gui.widgets.tablecell.BaseComponentCellRenderer;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.tablecell.BaseComponentCellRenderer;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
// IV-V1-2-1 削除開始
//import com.klg.jclass.table.CellBorderModel;
//import com.klg.jclass.table.CellSize;
//import com.klg.jclass.table.CellStyleModel;
//import com.klg.jclass.table.JCCellBorder;
//import com.klg.jclass.table.JCCellPosition;
//import com.klg.jclass.table.JCCellRange;
//import com.klg.jclass.table.JCSelectEvent;
//import com.klg.jclass.table.JCTable;
//import com.klg.jclass.table.JCTableEnum;
//import com.klg.jclass.table.Moveable;
//import com.klg.jclass.table.SelectionModel;
//import com.klg.jclass.table.SeriesModel;
//import com.klg.jclass.table.TableChangeHandler;
//import com.klg.jclass.util.JCListenerList;
// IV-V1-2-1 削除終了

/**
 * <p>[概 要] 汎用テーブルです。</p>
 * <p>[詳 細] 行グループ単位でデータを扱うよう拡張したクラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JDK 21.0.8</p>
 * <p>[履 歴] 2006/3/23 CWK2-0040SP  対応。
 *            2006/3/28 CWK2-0041SP  対応。
 *            2006/5/22 CWK2-0225SI4 対応。
 *            2012/09/28 CWII-1627 SIバグ修正
 *            2026/02/25 IV-V1-2-1 対応。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 * @author 2006/3/23 西村 正英 CWK2-0040SP  対応
 * @author 2006/3/28 西村 正英 CWK2-0041SP  対応
 * @author 2006/5/22 西村 正英 CWK2-0225SI4 対応
 * @author 2012/09/28 水野 陽一 CWII-1627 SIバグ修正
 * @author 2026/02/25 金 スヒョン IV-V1-2-1 修正
 * @see IBaseTableRowGroup
 */
//IV-V1-2-1 変更行
//public class BaseTable extends JCTable {
public class BaseTable extends JTable {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BaseTable.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * テーブルデータモデルです。
     */
    protected BaseTableDataModel baseTableDataModel;

    // IV-V1-2-1 削除開始
    ///**
    // * テーブルデータビューです。
    // */
    //protected BaseTableDataView baseTableDataView;
    // IV-V1-2-1 削除終了

    /**
     * セルボーダです。
     */
    // IV-V1-2-1 変更行
    //protected CellBorderModel cellBorder = new JCCellBorder(
    //    JCTableEnum.BORDER_IN);
    protected BevelBorder cellBorder = new BevelBorder(BevelBorder.LOWERED);
    

    /**
     * カラムヘッダーの背景色です。
     */
    protected Color columnHeaderBackGround = BaseColorConstants.BACK_TABLE_COLUMN;

    /**
     * カラムヘッダセルボーダです。
     */
    // IV-V1-2-1 変更行
    //protected CellBorderModel columnHeaderCellBorder = new JCCellBorder(
    //    JCTableEnum.BORDER_OUT);
    protected BevelBorder columnHeaderCellBorder = new BevelBorder(BevelBorder.RAISED);
    
    // IV-V1-2-1 追加開始
    /**
     * カラムヘッダセルボーダリストです。
     */
    private List<MyBevelBorder> columnHeaderBorderList = new ArrayList<MyBevelBorder>();
    
    /**
     * テーブルレンダラーです。
     */
    protected BaseTableRenderer renderer;
    
    // IV-V1-2-1 追加終了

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
    // IV-V1-2-1 変更開始
//    public BaseTable() {
//
//        super();
//
//        // デフォルトデータソースを設定
//        createDefaultDataSource();
//
//        // フォーカスの設定
//        super.setFocusIndicator(JCTableEnum.FOCUS_NONE);
//
//        // フォーカスをあたらないよう設定
//        super.setFocusable(false);
//
//        // フォーカスサイクルルートを解除
//        super.setFocusCycleRoot(false);
//
//        // フォーカストラヴァーサルポリシを削除
//        super.setFocusTraversalPolicy(null);
//
//        // カラム、行の移動を不可に設定。
//        super.setTrackCursor(false);
//
//        // カーソルの設定
//        super.setTraverseCycle(false);
//
//        // セルのデフォルト背景色を設定。
//        this.setBackground(BaseColorConstants.BACK_TABLE_CELL);
//
//        // セルのデフォルト前景色を設定。
//        this.setForeground(BaseColorConstants.FORE_WIDGETS);
//
//        // 選択中セルのデフォルト背景色を設定。
//        this.setSelectedBackground(this.getBackground().darker());
//
//        // 選択中選択セルのデフォルト前景色を設定。
//        this.setSelectedForeground(this.getSelectedForeground().darker());
//
//        // セルの選択背景色モードを設定（選択状態は選択背景色を使用）。
//        super.setSelectedBackgroundMode(JCTableEnum.USE_SELECTED_BACKGROUND);
//
//        // セルの選択前景色モードを設定（選択状態は選択背景色を使用）。
//        super.setSelectedForegroundMode(JCTableEnum.USE_SELECTED_FOREGROUND);
//
//        /*
//         * 垂直方向のスクロールバー配置の設定
//         * 垂直方向のスクロールバーをテーブルのどの部分に連結するかを指定
//         * （デフォルト）スクロールバーはセルまたはラベルのビューポート（表示されているセル）に連結されます。
//         * setVertSBPosition(JCTableEnum.POSITION_BY_CELLS);
//         * スクロールバーはテーブルの横（テーブル全体）に連結されます。
//         * setVertSBPosition(JCTableEnum.POSITION_AT_SIDE);
//         * （デフォルト）スクロールバーの端は表示セルの端に揃えて表示されます。
//         * setVertSBAttachment(JCTableEnum.SIZE_TO_CELLS);
//         * スクロールバー端はテーブルの端に揃えて表示されます。
//         * setVertSBAttachment(JCTableEnum.SIZE_TO_TABLE);
//         */
//        // スクロールバー端はテーブルの端に揃えて表示されます。
//        super.setVertSBAttachment(JCTableEnum.SIZE_TO_TABLE);
//
//        /*
//         * 垂直方向のスクロールバー表示条件の設定
//         * 常にスクロールバーを表示されます。
//         * setVertSBDisplay(JCTableEnum.SCROLLBAR_ALWAYS);
//         * （デフォルト）View が画面上に表示可能な行および列数を超えた場合に限り、スクロールバーが表示されます。
//         * setVertSBDisplay(JCTableEnum.SBDISPLAY_AS_NEEDED);
//         * スクロールバーは一切表示されなくなります。
//         * setVertSBDisplay(JCTableEnum.SBDISPLAY_NEVER);
//         */
//
//
//        /*
//         * 水平方向のスクロールバー配置の設定
//         * 水平方向のスクロールバーをテーブルのどの部分に連結するかを指定
//         * （デフォルト）スクロールバーはセルまたはラベルのビューポート（表示されているセル）に連結されます。
//         * setHorizSBPosition(JCTableEnum.POSITION_BY_CELLS);
//         * スクロールバーはテーブルの縦（テーブル全体）に連結されます。
//         * setHorizSBPosition(JCTableEnum.POSITION_AT_SIDE);
//         * （デフォルト）スクロールバーの端は表示セルの端に揃えて表示されます。
//         * setHorizSBPosition(JCTableEnum.SIZE_TO_CELLS);
//         * スクロールバー端はテーブルの端に揃えて表示されます。
//         * setHorizSBPosition(JCTableEnum.SIZE_TO_TABLE);
//         */
//        // スクロールバーはテーブルの縦（テーブル全体）に連結されるよう設定。
//        super.setHorizSBPosition(JCTableEnum.POSITION_AT_SIDE);
//
//        /*
//         * 水平方向のスクロールバー表示条件の設定
//         * （デフォルト）View が画面上に表示可能な行および列数を超えた場合に限り、スクロールバーが表示されます。
//         * setHorizSBDisplay(JCTableEnum.SBDISPLAY_AS_NEEDED);
//         * 常にスクロールバーを表示されます。
//         * setHorizSBDisplay(JCTableEnum.SCROLLBAR_ALWAYS);
//         * スクロールバーは一切表示されなくなります。
//         * setHorizSBDisplay(JCTableEnum.SBDISPLAY_NEVER);
//         */
//
//        /*
//         * 表示されているテーブルエリアの端を越えてセルを選択したり、マウスをドラッグしたときに
//         * テーブルが自動的にスクロールするかどうかの設定
//         * （デフォルト）行も列も自動スクロール不可
//         * setAutoScroll(JCTableEnum.AUTO_SCROLL_NONE);
//         * 行のみ自動スクロール可能。
//         * setAutoScroll(JCTableEnum.AUTO_SCROLL_ROW);
//         * 列のみ自動スクロール可能。
//         * setAutoScroll(JCTableEnum.AUTO_SCROLL_COLUMN);
//         * 行も列も自動スクロール可能。
//         * setAutoScroll(JCTableEnum.AUTO_SCROLL_BOTH);
//         */
//
//        // セルの高さを自動調整するように設定
//        super.setPixelHeight(JCTableEnum.ALL, JCTableEnum.VARIABLE);
//
//        // 列ラベル非表示
//        super.setColumnLabelDisplay(false);
//
//        // 行ラベル非表示
//        super.setRowLabelDisplay(false);
//
//        // マウス入力ハンドラを設定
//        super.mouseHandler = new BaseMouseInputHandler(this);
//
//        // 選択範囲の設定
//        super.setSelectionPolicy(JCTableEnum.SELECT_SINGLE);
//        BaseEditTraverseHandler editTraverseHandler = new BaseEditTraverseHandler(
//            this);
//        super.getFocusManager().setEditTraverseHandler(editTraverseHandler);
//
//        ToolTipManager.sharedInstance().registerComponent(this);
//        super.default_cell_style = this.createCellStyle();
//        super.default_label_style = this.createColumnCellStyle();
//    }
    public BaseTable(BaseTableDataModel model, int[] width) {
        
        super(model);
        baseTableDataModel = model;
        
        // セルのデフォルト背景色を設定
        this.setBackground(BaseColorConstants.BACK_TABLE_CELL);

        // セルのデフォルト前景色を設定
        this.setForeground(BaseColorConstants.FORE_WIDGETS);
        
        // 自動サイズ調整をOFF
        this.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        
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
        renderer = new BaseTableRenderer(this);

        // カラムの幅を設定
        for (int i = 0; i < column; i++) {
            
            // ヘッダー行を別テーブルとして扱う場合の設定
            // セルの横幅を設定
            super.getColumnModel().getColumn(i).setPreferredWidth(width[i]);
            
            // レンダラーを設定
            super.getColumnModel().getColumn(i).setCellRenderer(renderer);
        }

        // 自動スクロール機能無効
        this.setAutoscrolls(false);

    }
    // IV-V1-2-1 変更終了

    /**
     * <p>[概 要] 指定した行グループを選択追加します。</p>
     * <p>[詳 細] この処理はマウスで指定した行グループが左クリック + CTRL
     *            されたアクションと同じ処理を行います。
     *            ただし、汎用テーブルに設定されている選択方式に影響されます。
     *            よって #setSelectionPolicy(JCTableEnum.SELECT_MULTIRANGE)
     *            のとき以外が設定されているときは何も行いません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2026/02/25 IV-V1-2-1 削除</p>
     * @param group 指定した行グループ
     * @return 指定した行グループがこの汎用テーブルに存在しないときは false
     */
//    public boolean addSelection(IBaseTableRowGroup group) {
//
//        this.setSelectionPolicy(JCTableEnum.SELECT_MULTIRANGE);
//        // データモデルのインデックスを取得
//        int index = baseTableDataModel.getDataRowIndex(group);
//
//        return super.selectionHandler.select(JCSelectEvent.ADD, index, 0);
//    }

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

            // IV-V1-2-1 変更行
            //baseTableDataView.addTableRowGroup(group);
            baseTableDataModel.addTableRowGroup(group);
        } else {

            try {

                // AWTイベントディスパッチスレッドで非同期的に実行
                SwingUtilities.invokeAndWait(new Runnable() {
                    public void run() {

                        // IV-V1-2-1 変更行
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

        // IV-V1-2-1 削除開始
        // CWK2-0040 SP 追加開始
        //this.setRepaintEnabled(false);
        //this.setRelayoutRequired(false);
        // CWK2-0040 SP 追加終了
        // IV-V1-2-1 削除終了

        baseTableDataModel.addTableRowGroups(groups);

        // IV-V1-2-1 削除開始
        // CWK2-0040 SP 追加開始
        //this.setRelayoutRequired(true);
        //this.setRepaintEnabled(true);
        // CWK2-0040 SP 追加終了
        // IV-V1-2-1 削除終了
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

        // IV-V1-2-1 削除開始
        // CWK2-0040 SP 追加開始
        //this.setRepaintEnabled(false);
        //this.setRelayoutRequired(false);
        // CWK2-0040 SP 追加終了
        // IV-V1-2-1 削除終了

        baseTableDataModel.addTableRowGroups(groups);

        // IV-V1-2-1 削除開始
        // CWK2-0040 SP 追加開始
        //this.setRelayoutRequired(true);
        //this.setRepaintEnabled(true);
        // CWK2-0040 SP 追加終了
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 再描画の際に再配置するかどうかを設定します。</p>
     * <p>[詳 細] setRepaintEnabled を使用する場合に設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0040 SP 対応により追加。
     *              2026/02/25 IV-V1-2-1 削除 </p>
     * @param flag 再描画の際に再配置するなら true、そうでなければ false
     */
//    public void setRelayoutRequired(boolean flag) {
//
//        super.setRelayoutRequired(flag);
//    }

    /**
     * <p>[概 要] 設定されている比較関数と比較し、挿入される行グループのインデックスを返します。</p>
     * <p>[詳 細] 比較関数が設定されていない場合は、最下行のインデックスを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2026/02/25 IV-V1-2-1 削除</p>
     * @param group 行グループ
     * @return 行グループのインデックス
     */
//  public int getComparedTableRowIndex(IBaseTableRowGroup group) {
    public int getComparedTableRowIndex(IBaseTableRowGroup group) {

//    return baseTableDataView.getComparedTableRowIndex(group);
        return baseTableDataModel.getComparedTableRowIndex(group);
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

            // IV-V1-2-1 変更行
            //baseTableDataView.compareAdditionTableRowGroup(group);
            baseTableDataModel.compareAdditionTableRow(group);
        } else {

            try {

                // AWTイベントディスパッチスレッドで非同期的に実行
                SwingUtilities.invokeAndWait(new Runnable() {
                    public void run() {

                        // IV-V1-2-1 変更行
                        //baseTableDataView.compareAdditionTableRowGroup(group);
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
     * <p>[履 歴] 2026/02/25 IV-V1-2-1 削除</p>
     */
//    public void dispose() {
//
//        this.baseTableDataView.dispose();
//        this.baseTableDataModel.dispose();
//        ToolTipManager.sharedInstance().unregisterComponent(this);
//        super.dispose();
//
//    }

    /**
     * <p>[概 要] 指定した行グループを選択拡張します。</p>
     * <p>[詳 細] この処理はマウスで指定した行グループが左クリックドラッギング、
     *            左クリック + SHIFT されたアクションと同じ処理を行います。
     *            ただし、汎用テーブルに設定されている選択方式に影響されます。
     *            よって #setSelectionPolicy(JCTableEnum.SELECT_NONE) または
     *            #setSelectionPolicy(JCTableEnum.SELECT_SINGLE) が設定されているときは
     *            何も行いません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2026/02/25 IV-V1-2-1 削除</p>
     * @param group 指定した行グループ
     * @return 指定した行グループがこの汎用テーブルに存在しないときは false
     */
//    public boolean extendSelection(IBaseTableRowGroup group) {
//
//        // データモデルのインデックスを取得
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
    // IV-V1-2-1 変更行
    //public CellBorderModel getCellBorder() {
    public BevelBorder getCellBorder() {

        return cellBorder;
    }

    /**
     * <p>[概 要] セルボーダを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCellBorder セルボーダ
     */
    // IV-V1-2-1 変更行
    //public void setCellBorder(CellBorderModel newCellBorder) {
    public void setCellBorder(BevelBorder newCellBorder) {

        cellBorder = newCellBorder;
        // IV-V1-2-1 削除行
        //this.getDefaultCellStyle().setCellBorder(newCellBorder);
    }

    /**
     * <p>[概 要] 指定したセルのセルスタイルを取得し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2026/02/25 IV-V1-2-1 削除</p>
     * @param row 行
     * @param column 列
     * @return セルスタイル
     */
//    public CellStyleModel getCellStyle(int row, int column) {
//
//        BaseCellStyle cellStyle = baseTableDataModel.getCellStyleAt(row, column);
//        if (cellStyle == null) {
//            if (row < baseTableDataModel.getColumnHeaderSize()) {
//                cellStyle = new BaseCellStyle(getDefaultLabelStyle());
//            } else {
//                cellStyle = new BaseCellStyle(getDefaultCellStyle());
//            }
//            baseTableDataModel.setCellStyleAt(row, column,cellStyle);
//        }
//
//        if (cellStyle.getForeground() == null) {
//            if (row < baseTableDataModel.getColumnHeaderSize()) {
//                cellStyle.setForeground(getColumnHeaderForeground());
//            } else {
//                cellStyle.setForeground(getForeground());
//            }
//        }
//        if (cellStyle.getBackground() == null) {
//            if (row < baseTableDataModel.getColumnHeaderSize()) {
//                cellStyle.setBackground(getColumnHeaderBackGround());
//            } else {
//                cellStyle.setBackground(getBackground());
//            }
//        }
//        if (cellStyle.getCellBorder() == null) {
//            if (row < baseTableDataModel.getColumnHeaderSize()) {
//                cellStyle.setCellBorder(getColumnHeaderCellBorder());
//            } else {
//                cellStyle.setCellBorder(getCellBorder());
//            }
//        }
//
//        return cellStyle;
//    }

    /**
     * <p>[概 要] CellStyleRanges を作成した java.util.Collection に設定し返します。</p>
     * <p>[詳 細] 必ず null を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2026/02/25 IV-V1-2-1 削除</p>
     * @param cellStyle セルスタイル
     * @return null
     */
//    public Collection getCellStyleRanges(CellStyleModel cellStyle) {
//
//        return null;
//
//    }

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
    // IV-V1-2-1 変更行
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

        // IV-V1-2-1 変更行
        //return baseTableDataView.getGroupRowIndex(group);
        return baseTableDataModel.getRowIndex(group);
    }
    
    /**
     * <p>[概 要] 指定された行グループのインデックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2026/02/25 IV-V1-2-1 追加</p>
     * @param group 行グループ
     * @return 行のインデックス
     */
    public int getRowIndexView(IBaseTableRowGroup group) {

        return baseTableDataModel.getRowIndexView(group);

    }

    /**
     * <p>[概 要] 選択されている行グループのリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 選択されている行グループ(IBaseTableRowGroup)のリスト
     */
    // IV-V1-2-1 変更行
    //public List getSelectedTableRowGroup() {
    public IBaseTableRow getSelectedTableRowGroup(int selectedRow) {

        // IV-V1-2-1 変更行
        //return (List) super.selectionHandler.getSelectedCells();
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

        // IV-V1-2-1 変更行
        //return baseTableDataView.getTableRowGroup(rowIndex);
        return baseTableDataModel.getTableRowGroup(rowIndex);
    }
    
    /**
     * <p>[概 要] 指定された行インデックスのビューの行グループを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2026/02/25 IV-V1-2-1 追加</p>
     * @param rowIndex 行インデックス
     * @return 行グループ
     */
    public IBaseTableRowGroup getTableRowGroupView(int rowIndex) {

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

        // IV-V1-2-1 変更行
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

        // IV-V1-2-1 変更開始
        //JCCellPosition cp = super.XYToCell(event.getX(), event.getY());
        int cpRow = rowAtPoint(event.getPoint());
        int cpColumn = columnAtPoint(event.getPoint());

        //IBaseTableRow tableRow = this.baseTableDataModel.getTableRow(cp.row);
        IBaseTableRow tableRow = this.baseTableDataModel.getTableRowView(cpRow);
        // IV-V1-2-1 変更終了

        if (tableRow == null) {
            return null;
        }
        IBaseTableRowGroup group = tableRow.getTableRowGroup();
        List toolTipList = group.getToolTipText();
        if (toolTipList == null) {
            return null;
        }
        int groupRow = tableRow.getGroupRowIndex();
        // IV-V1-2-1 変更行
        //int groupColumn = cp.column;
        int groupColumn = cpColumn;
        int size = toolTipList.size();
        for (int j = 0; j < size; j++) {
            IBaseTableRowGroup.IBaseToolTipValue tooltipValue = (IBaseTableRowGroup.IBaseToolTipValue) toolTipList.get(j);
            // IV-V1-2-1 変更行
            //JCCellRange range = tooltipValue.getCellRange();
            BaseTableCellRange range = tooltipValue.getJTableCellRange();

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

        // IV-V1-2-1 削除開始
        //if (SwingUtilities.isEventDispatchThread()) {

        //    baseTableDataView.insertTableRowGroup(group, rowIndex);
        //} else {

        //    try {

        //        // AWTイベントディスパッチスレッドで非同期的に実行
        //        SwingUtilities.invokeAndWait(new Runnable() {
        //            public void run() {

        //                baseTableDataView.insertTableRowGroup(group, rowIndex);
        //            }
        //        });
        //    } catch (InterruptedException e) {

        //        // 対応する必要はありません
        //    } catch (InvocationTargetException e) {

        //        // 対応する必要はありません
        //    }
        //}
        // IV-V1-2-1 削除終了
    // CWK2-0225SI4 修正終了
    }

    /**
     * <p>[概 要] 行をすべて削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] #removeAll() を行うとカラムヘッダも削除するのでデータのみ
     *            削除を行うときは必ずこのメソッドを使用します。</p>
     */
    public void removeAllData() {

        // IV-V1-2-1 削除開始
        // CWII-1627 SI 追加開始
        //// テーブルの初期状態を保持
        //final boolean initRepaintEnabled = this.isRepaintEnabled();
        //final boolean initRelayoutRequired = this.isRelayoutRequired();
        //final boolean initEnable = this.isEnabled();

        //// 非表示のテーブルの場合、再描画の設定を変更。
        //if (!this.isVisible()) {
        //    this.setRepaintEnabled(false);
        //    this.setRelayoutRequired(false);
        //}
        // CWII-1627 SI 追加終了
        // IV-V1-2-1 削除終了

        this.baseTableDataModel.removeAllData();

        // CWK2-0041 SP 追加開始
        Component[] cComponent = this.getComponents();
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

        // IV-V1-2-1 削除開始
        // CWII-1627 SI 追加開始
        // 非表示のテーブルの場合、再描画の設定を戻す。
        //final BaseTable table = this;
        //if (!table.isVisible()) {
        //    if (SwingUtilities.isEventDispatchThread()) {
        //        table.setEnabled(false);
        //       table.setRelayoutRequired(initRelayoutRequired);
        //        table.setRepaintEnabled(initRepaintEnabled);
        //        table.setEnabled(initEnable);
        //    } else {
        //        try {
        //            // AWTイベントディスパッチスレッドで非同期的に実行
        //            SwingUtilities.invokeAndWait(new Runnable() {
        //                public void run() {
        //                    table.setEnabled(false);
        //                    table.setRelayoutRequired(initRelayoutRequired);
        //                    table.setRepaintEnabled(initRepaintEnabled);
        //                    table.setEnabled(initEnable);
        //                }
        //            });
        //        } catch (InterruptedException e) {
        //            // 対応する必要はありません
        //        } catch (InvocationTargetException e) {
        //            // 対応する必要はありません
        //        }
        //    }
        //}
        // IV-V1-2-1 削除終了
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

            // IV-V1-2-1 変更行
            //baseTableDataView.removeTableRowGroup(group);
            baseTableDataModel.removeTableRowGroup(group);
        } else {

            try {

                // AWTイベントディスパッチスレッドで非同期的に実行
                SwingUtilities.invokeAndWait(new Runnable() {
                    public void run() {

                        // IV-V1-2-1 変更行
                        //baseTableDataView.removeTableRowGroup(group);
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

        // IV-V1-2-1 削除開始
        //if (SwingUtilities.isEventDispatchThread()) {

        //    baseTableDataView.removeTableRowGroup(rowIndex);
        //} else {

        //    try {

        //        // AWTイベントディスパッチスレッドで非同期的に実行
        //        SwingUtilities.invokeAndWait(new Runnable() {
        //            public void run() {

        //                baseTableDataView.removeTableRowGroup(rowIndex);
        //            }
        //        });
        //    } catch (InterruptedException e) {

        //        // 対応する必要はありません
        //    } catch (InvocationTargetException e) {

        //        // 対応する必要はありません
        //    }
        //}
        // IV-V1-2-1 削除終了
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
    // IV-V1-2-1 変更行
    //public void setRowHidden(final int rowIndex, final boolean value) {
    public void setRowHidden(final int rowIndex, final boolean value, IBaseTableRowGroup group, IBaseTableRow addRow) {

        if (SwingUtilities.isEventDispatchThread()) {

            // IV-V1-2-1 削除行
            //super.setRowHidden(rowIndex, value);
            
            // IV-V1-2-1 追加開始
            if(!value) {
              
                // 表示するためにビューに追加
                baseTableDataModel.addRowIndex(rowIndex, addRow);
                
                if(group.isSelected()) {
                    for(int i = 0 ; i < this.getColumnCount() ; i++) {
                        // 選択行を暗くする
                        IBaseTableRow row = baseTableDataModel.getTableRowView(rowIndex);
                        BaseCellStyle cellStyle = row.getCellStyleAt(i);
                      
                        if(cellStyle.getBackground() != null) {
                            
                            cellStyle.setOrgBackground(cellStyle.getBackground());
                            Color color = cellStyle.getBackground().darker();
                            cellStyle.setBackground(color);
                            row.getTableCellItemAt(i).setCellStyle(cellStyle);
                            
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
                        BaseCellStyle cellStyle = row.getCellStyleAt(i);
                        
                        if(cellStyle.getBackground() != null) {
                            
                            cellStyle.setBackground(cellStyle.getOrgBackground());
                            row.getTableCellItemAt(i).setCellStyle(cellStyle);
                            
                        }
                    }
                }
                
                // 非表示にするためにビューから削除
                baseTableDataModel.removeRowIndex(rowIndex);
                
                // 削除イベントをJTableに通知
                baseTableDataModel.fireTableRowsDeleted(rowIndex, rowIndex);
            }
            // IV-V1-2-1 追加終了
        } else {

            try {

                // AWTイベントディスパッチスレッドで非同期的に実行
                SwingUtilities.invokeAndWait(new Runnable() {
                    public void run() {

                        // IV-V1-2-1 変更行
                        //setRowHidden(rowIndex, value);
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
     * <p>[概 要] 指定された行インデックスの行グループの表示状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <P>[履 歴] IV-V1-2-1 対応により追加。</p>
     * @param rowIndex 行インデックス
     * @param value 行グループの表示状態が非表示なら true、そうでなければ false
     * @param group 行グループ
     * @param addRow フィルタ行
     */
    public void setRowFilter(final int rowIndex, final boolean value, IBaseTableRowGroup group, IBaseTableRow addRow) {

        if (SwingUtilities.isEventDispatchThread()) {

            if(!value) {
              
                // 表示するためにビューに追加
                baseTableDataModel.addRowFilter(rowIndex, addRow);
                
                // 追加イベントをJTableに通知
                baseTableDataModel.fireTableDataChanged();
            } else {
                
                // 非表示にするためにビューから削除
                baseTableDataModel.removeRowFilter(rowIndex);
                
                // 削除イベントをJTableに通知
                baseTableDataModel.fireTableDataChanged();
            }
        } else {

            try {

                // AWTイベントディスパッチスレッドで非同期的に実行
                SwingUtilities.invokeAndWait(new Runnable() {
                    public void run() {

                      setRowFilter(rowIndex, value, group, addRow);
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
     * <p>[履 歴] 2026/02/25 IV-V1-2-1 削除</p>
     * @return デフォルトヘッダセルスタイル
     */
//    public CellStyleModel getDefaultLabelStyle() {
//
//        if (super.default_label_style == null) {
//            default_label_style = this.createColumnCellStyle();
//        }
//        return default_label_style;
//    }

    /**
     * <p>[概 要] デフォルトセルスタイルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2026/02/25 IV-V1-2-1 削除</p>
     * @return デフォルトセルスタイル
     */
//    public CellStyleModel getDefaultCellStyle() {
//
//        if (super.default_cell_style == null) {
//            default_cell_style = this.createCellStyle();
//        }
//        return default_cell_style;
//    }

    /**
     * <p>[概 要] 指定したセルへセルスタイルを設定します。</p>
     * <p>[詳 細] 何も行いません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2026/02/25 IV-V1-2-1 削除</p>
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
     * <p>[履 歴] 2026/02/25 IV-V1-2-1 削除</p>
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
     * <p>[履 歴] 2026/02/25 IV-V1-2-1 削除</p>
     * @param cellStyleModel SeriesModel
     */
//    public void setCellStyles(SeriesModel cellStyleModel) {
//
//    }
    
    /**
     * <p>[概 要] カラムヘッダーを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2026/02/25 IV-V1-2-1 追加</p>
     * @param columnHeader カラムヘッダー
     */
    public void setColumnHeader(IBaseTableRowGroup columnHeader) {

        baseTableDataModel.setColumnHeader(columnHeader);
    }

    /**
     * <p>[概 要] カラムヘッダーを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnHeader カラムヘッダー
     * @param width        全ての列の幅
     */
    // IV-V1-2-1 変更行
    //public void setColumnHeader(IBaseTableRowGroup columnHeader, int[] width) {
    public void setTableHeader(JTableHeader columnHeader, int[] width) {

        int column = width.length;

        baseTableDataModel.setNumColumns(column);
        
        // IV-V1-2-1 追加開始
        // 枠線を全て削除
        super.setShowGrid(false);
        
        // セル間の余白を削除
        super.setIntercellSpacing(new Dimension(0, 0));
        // IV-V1-2-1 追加終了

        // カラムヘッダ以外の幅とレンダラーを設定
        for (int i = 0; i < column; i++) {
            // IV-V1-2-1 変更行
            //setPixelWidth(i, width[i]);
            super.getColumnModel().getColumn(i).setPreferredWidth(width[i]);
            
            // IV-V1-2-1 追加行
            // レンダラーの設定
            super.getColumnModel().getColumn(i).setCellRenderer(renderer);
        }
        
        // IV-V1-2-1 追加開始
        // カラムヘッダを設定
        columnHeader.setDefaultRenderer(renderer);
        super.setTableHeader(columnHeader);
        // IV-V1-2-1 追加終了

        if (columnHeader != null) {
            // IV-V1-2-1 変更開始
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
            // IV-V1-2-1 変更終了
        }
        // IV-V1-2-1 削除行
        //baseTableDataModel.setColumnHeader(columnHeader);
    }

    /**
     * <p>[概 要] カラムヘッダーの背景色を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2026/02/25 IV-V1-2-1 削除</p>
     * @param newColumnHeaderBackGround カラムヘッダーの背景色
     */
//    public void setColumnHeaderBackGround(Color newColumnHeaderBackGround) {
//
//        this.columnHeaderBackGround = newColumnHeaderBackGround;
//        if (super.default_label_style != null) {
//            super.default_label_style.setBackground(newColumnHeaderBackGround);
//        }
//    }

    /**
     * <p>[概 要] 背景色を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2026/02/25 IV-V1-2-1 削除</p>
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
     * <p>[履 歴] 2026/02/25 IV-V1-2-1 削除</p>
     * @param newColumnHeaderCellBorder カラムヘッダセルボーダ
     */
//    public void setColumnHeaderCellBorder(
//        CellBorderModel newColumnHeaderCellBorder) {
//
//        columnHeaderCellBorder = newColumnHeaderCellBorder;
//        getDefaultLabelStyle().setCellBorder(newColumnHeaderCellBorder);
//    }

    /**
     * <p>[概 要] カラムヘッダーの前景色を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2026/02/25 IV-V1-2-1 削除</p>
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

        // IV-V1-2-1 変更行
        //baseTableDataView.setComparator(comparator);
        baseTableDataModel.setComparator(comparator);
    }

    /**
     * <p>[概 要] 前景色を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bg 前景色
     */
    public void setForeground(Color bg) {

        super.setForeground(bg);
        // IV-V1-2-1 削除開始
        //if (super.default_cell_style != null) {
        //    super.default_cell_style.setForeground(bg);
        //}
        // IV-V1-2-1 削除終了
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

        // IV-V1-2-1 変更行
        // データモデルのインデックスを取得
        //int index = baseTableDataModel.getDataRowIndex(group);
        int index = getRowIndexView(group);
        
        // IV-V1-2-1 追加開始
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
                            BaseCellStyle cellStyle = row.getCellStyleAt(k);
                            if(cellStyle.getBackground() != null) {
                                
                                cellStyle.setBackground(cellStyle.getOrgBackground());
                                row.getTableCellItemAt(k).setCellStyle(cellStyle);
                                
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
                    BaseCellStyle cellStyle = row.getCellStyleAt(j);
                    if(cellStyle.getBackground() != null) {
                        
                        cellStyle.setOrgBackground(cellStyle.getBackground());
                        Color color = cellStyle.getBackground().darker();
                        cellStyle.setBackground(color);
                        row.getTableCellItemAt(j).setCellStyle(cellStyle);
                        
                    }
                }
            }
        }
        // IV-V1-2-1 追加終了

        // IV-V1-2-1 変更行
        //return super.selectionHandler.select(JCSelectEvent.SELECT, index, 0);
        return true;
    }

    // IV-V1-2-1 追加開始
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
    public boolean setSelectionFilter(IBaseTableRowGroup group) {

        // データモデルのインデックスを取得
        int index = getRowIndexView(group);

        int rowGroupCnt = baseTableDataModel.getNumRows();
        // 現在選択状態になっている行グループが存在していないかを検索する
        for(int i = 0; i < rowGroupCnt; i++) {
                
            IBaseTableRowGroup rowGroup = baseTableDataModel.getTableRowGroup(i);
            
            // 選択状態になっている行グループが存在した場合、その行グループの選択状態を解除する
            if(rowGroup.isSelected()) {
                    
                // 現在選択されている行グループの選択状態を解除
                rowGroup.setSelected(false);
                
                for(int j = 0; j < rowGroup.getGroupRowCount(); j++) {
                    
                    for(int k = 0; k < this.getColumnCount() ;k++) {
                       
                        // 選択されていた行を元の色に戻す
                        IBaseTableRow row = rowGroup.getTableRow(j);
                        BaseCellStyle cellStyle = row.getCellStyleAt(k);
                        if(cellStyle.getBackground() != null) {
                            
                            cellStyle.setBackground(cellStyle.getOrgBackground());
                            row.getTableCellItemAt(k).setCellStyle(cellStyle);
                            
                        }
                    }
                }
            }
        }

        // 対象グループの全行の背景色をorgBackgroundに復元する
        for(int j = 0; j < group.getGroupRowCount(); j++) {
            
            for(int k = 0; k < this.getColumnCount() ;k++) {
                
                IBaseTableRow row = group.getTableRow(j);
                BaseCellStyle cellStyle = row.getCellStyleAt(k);
                if(cellStyle.getBackground() != null
                        && cellStyle.getOrgBackground() != null) {
                    
                    cellStyle.setBackground(cellStyle.getOrgBackground());
                    row.getTableCellItemAt(k).setCellStyle(cellStyle);
                }
            }
        }

        super.setRowSelectionInterval(index, index + group.getViewGroupRowCount() - 1);
    
        group.setSelected(true);

        for(int i = 0; i < group.getGroupRowCount() ; i++) {
            
            for(int j = 0 ; j < this.getColumnCount() ; j++) {
                
                // 選択行を暗くする
                IBaseTableRow row = group.getTableRow(i);
                BaseCellStyle cellStyle = row.getCellStyleAt(j);
                if(cellStyle.getBackground() != null) {
                    
                    cellStyle.setOrgBackground(cellStyle.getBackground());
                    Color color = cellStyle.getBackground().darker();
                    cellStyle.setBackground(color);
                    row.getTableCellItemAt(j).setCellStyle(cellStyle);
                    
                }
            }
        }

        return true;
    }
    // IV-V1-2-1 追加終了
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

        // IV-V1-2-1 削除開始
        //// moveables へ addedRowPosition から numAffected 行数分 shift を行う。
        //this.shiftRowSeries(addedRowPosition, numAffected, 1);

        //if (cellLayout != null) {
        //    // cellLayout へ addedRowPosition から numAffected 行数分 shift を行う。
        //    super.cellLayout.addRows(addedRowPosition, numAffected);
        //}

        //// 画面の更新を行う。
        //super.requestChange(TableChangeHandler.TABLE_RECALC_ROW_HEIGHTS);
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] デフォルトのデータ区画セルスタイルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2026/02/25 IV-V1-2-1 削除</p>
     * @return セルスタイル
     */
//    protected CellStyleModel createCellStyle() {
//
//        BaseCellStyle cellStyle = new BaseCellStyle();
//        cellStyle.setBackground(this.getBackground());
//        cellStyle.setForeground(this.getForeground());
//        cellStyle.setCellBorder(this.getCellBorder());
//        return cellStyle;
//    }

    /**
     * <p>[概 要] デフォルトのカラムヘッダ区画セルスタイルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2026/02/25 IV-V1-2-1 削除</p>
     * @return セルスタイル
     */
//    protected CellStyleModel createColumnCellStyle() {
//
//        BaseCellStyle cellStyle = new BaseCellStyle();
//        cellStyle.setBackground(this.getColumnHeaderBackGround());
//        cellStyle.setForeground(this.getColumnHeaderForeground());
//        cellStyle.setCellBorder(this.getColumnHeaderCellBorder());
//        return cellStyle;
//    }

    /**
     * <p>[概 要] 汎用テーブルデータモデルを作成しテーブルに設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void createDefaultDataSource() {

        // IV-V1-2-1 削除開始
        //baseTableDataModel = new BaseTableDataModel();
        //setDataSource(baseTableDataModel);
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 汎用テーブルデータビューを作成しテーブルに設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void createDefaultDataView() {

        // IV-V1-2-1 削除開始
        //baseTableDataView = new BaseTableDataView(this);
        //setDataView(baseTableDataView);
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] デフォルトセレクションモデルを作成し設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2026/02/25 IV-V1-2-1 削除</p>
     */
//    protected void createDefaultSelectionModel() {
//
//        SelectionModel oldSelectionModel = selectionHandler;
//
//        SelectionModel newSelectionModel = new BaseTableSelectionModel(this);
//
//        setSelectionModel(newSelectionModel);
//        addToMoveables(newSelectionModel, oldSelectionModel);
//
//    }

    /**
     * <p>[概 要] JCSelectEvent を selectListeners に送ります。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2026/02/25 IV-V1-2-1 削除</p>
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
     * <p>[履 歴] 2026/02/25 IV-V1-2-1 削除</p>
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
     * <p>[履 歴] 2026/02/25 IV-V1-2-1 削除</p>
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
     * <p>[履 歴] 2026/02/25 IV-V1-2-1 削除</p>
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
     * <p>[履 歴] 2026/02/25 IV-V1-2-1 削除</p>
     * @param startRow スタート位置
     * @param numRows 列の数
     * @param direction insert の場合 +1 , deleteの場合 -1 を設定
     */
//    protected void shiftRowSeries(int startRow, int numRows, int direction) {
//
//        if (moveables != null) {
//            int size = moveables.size();
//            for (int i = 0; i < size; i++) {
//                Moveable moveable = (Moveable) moveables.elementAt(i);
//                moveable.shiftRow(startRow, numRows, direction);
//            }
//        }
//        if (rowHeights != null) {
//            rowHeights.shift(startRow, numRows, direction);
//        }
//    }

    /**
     * <p>[概 要] データソースのスナップショットを作成し返します。</p>
     * <p>[詳 細] このデータソースへの編集はできません。
     * add remove insert を行うと UnsupportedOperationException が発生します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データソース
     */
    public BaseTableDataModel getSnapShotDataSouce() {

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
     * <p>[履 歴] 2026/02/25 IV-V1-2-1 追加</p>
     * @return List
     */
    public List getSnapShotGroupRowViewList() {

        return this.baseTableDataModel.getSnapShotGroupRowViewList();
    }
    
    /**
     * 
     * <p>[概 要] getBaseTableDataModel メソッド。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2026/02/25 IV-V1-2-1 追加</p>
     *
     * @return BaseTableDataModel
     */
    public BaseTableDataModel getBaseTableDataModel() {
      return baseTableDataModel;
    }

    /**
     * 
     * <p>[概 要] getColumnHeaderBorderList メソッド。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2026/02/25 IV-V1-2-1 追加</p>
     *
     * @return List
     */
    public List<MyBevelBorder> getColumnHeaderBorderList() {
      return columnHeaderBorderList;
    }
}

/*
 * $Log: BaseTable.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */