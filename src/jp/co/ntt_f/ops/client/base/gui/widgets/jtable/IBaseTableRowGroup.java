package jp.co.ntt_f.ops.client.base.gui.widgets.jtable;

import java.util.List;
//IV-V1-2-1 削除開始
//import com.klg.jclass.table.JCCellRange;
//IV-V1-2-1 削除終了

/**
 * <p>[概 要] 行グループを表すインターフェースです</p>
 * <p>[詳 細] 汎用テーブルデータモデル(BaseTableDataModel)から操作されます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8</p>
 * <p>[履 歴] 2026/03/10 IV-V1-2-1 変更</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2026/03/10 松山勝彦 IV-V1-2-1 変更
 */
public interface IBaseTableRowGroup {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IBaseTableRowGroup.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";


    /**
     * <p>[概 要] 汎用テーブルデータモデルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 汎用テーブルデータモデル
     */
    BaseTableDataModel getBaseTableDataModel();


    /**
     * <p>[概 要] カラムサイズを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return カラムサイズ
     */
    int getColumnSize();


    /**
     * <p>[概 要] グループに帰属する行の数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return グループに帰属する行の数
     */
    int getGroupRowCount();


    //IV-V1-2-1 追加開始
    /**
     * <p>[概 要] 画面に表示されているグループに帰属する行の数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @return グループに帰属する行の数
     */
    int getViewGroupRowCount();
    //IV-V1-2-1 追加終了


    /**
     * <p>[概 要] 指定されたグループの行インデックスのグループに帰属する行を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param groupIndex グループのインデックス
     * @return 行
     */
    IBaseTableRow getTableRow(int groupIndex);


    /**
     * <p>[概 要] 汎用テーブルデータモデルを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param baseTableDataModel 汎用テーブルデータモデル
     */
    void setBaseTableDataModel(BaseTableDataModel baseTableDataModel);


    /**
     * <p>[概 要] 汎用テーブルに表示するツールチップテキストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ツールチップテキストのリスト
     */
    List getToolTipText();


    /**
     * <p>[概 要] 選択可能状態を返します。</p>
     * <p>[詳 細] このメソッドは汎用セレクションモデル( BaseTable.BaseTableSelectionModel )
     *            から、このメソッドを参照し選択可能かどうかの制御を行っています。
     *            false を返す場合はこのインスタンスの選択状態変更の設定を行いません。
     *            ( #setSelected(boolean) を呼び出しません)
     *            また、カラムヘッダに設定された行グループはこのメソッドが true を返しても
     *            選択状態変更の設定を行いません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 選択可能状態
     * @see #setSelectable(boolean selectable)
     * @see BaseTableSelectionModel
     * @see BaseMouseInputHandler
     * @see BaseTable#clearSelection()
     */
    boolean isSelectable();


    /**
     * <p>[概 要] 選択可能状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param selectable 選択可能状態
     * @see #isSelectable()
     */
    void setSelectable(boolean selectable);


    /**
     * <p>[概 要] 選択状態を返します。</p>
     * <p>[詳 細] このメソッドは汎用セレクションモデル( BaseTable.BaseTableSelectionModel )
     *            から、このメソッドを参照し選択かどうかの描画を行っています。
     *            外部より #setSelected(boolean) を行い選択状態にすることは可能ですが
     *            汎用テーブルの選択方式とはつじつまが合わない状態になる可能性があります
     * <pre>
     * // 全選択の削除
     * BaseTable.clearSelection();
     * // 選択状態を true 設定
     * IBaseTableRowGroup.setSelected(true);
     * // テーブルの再描画
     * BaseTable.repaint();
     * </pre>
     *            もしくは
     * <pre>
     * // 選択の場合(右クリック、左クリック)
     * BaseTable.setSelection(IBaseTableRowGroup);
     *
     * // 選択拡張の場合(左クリックドラッギング、左クリック + SHIFT)
     * BaseTable.extendSelection(IBaseTableRowGroup);
     *
     * // 選択追加の場合 (左クリック + CTRL)
     * BaseTable.addSelection(IBaseTableRowGroup);
     * </pre>
     *            のように処理することが望ましいです。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 選択状態
     * @see #setSelected(boolean selected)
     * @see BaseTableSelectionModel
     * @see BaseTable#setSelection(IBaseTableRowGroup)
     * @see BaseTable#extendSelection(IBaseTableRowGroup)
     * @see BaseTable#addSelection(IBaseTableRowGroup)
     */
    boolean isSelected();


    /**
     * <p>[概 要] 選択状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param selected 選択状態
     * @see #isSelected()
     * @see BaseTableSelectionModel
     */
    void setSelected(boolean selected);


    /**
     * <p>[概 要] ツールチップの表示する範囲と値(テキスト)を表現するインターフェースです。</p>
     * <p>[詳 細] 表示する範囲（JCCellRange）はテーブル内のインデックスではなくグループ単位の範囲で設定してください。
     * 例.3行6列で1グループの行のインスタンスで1～3行目の1列目をまとめてツールチップで表示する場合は
     * #getCellRange() で new JCCellRange(0,0,2,0) を返すようにします。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] JDK 21.0.8</p>
     * <p>[履 歴] 2026/03/10 IV-V1-2-1 変更</p>
     * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 福井 紀隆
     * @author 2026/03/10 松山勝彦 IV-V1-2-1 変更
     */
    public interface IBaseToolTipValue {

        /**
         * 履歴情報格納変数です。
         */
        String rcsid = "$Id: IBaseTableRowGroup.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";


        /**
         * <p>[概 要] ツールチップの表示する範囲を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return ツールチップの表示する範囲
         */
        // IV-V1-2-1 変更行
        // JCCellRange getCellRange();
        BaseTableCellRange getJTableCellRange();


        /**
         * <p>[概 要] ツールチップの表示する値(テキスト)を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return ツールチップの表示する値
         */
        String getText();
    }
}


/*
 * $Log: IBaseTableRowGroup.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */