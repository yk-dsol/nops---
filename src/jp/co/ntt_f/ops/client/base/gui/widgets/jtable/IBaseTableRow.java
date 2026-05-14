package jp.co.ntt_f.ops.client.base.gui.widgets.jtable;


/**
 * <p>[概 要] 単行を表すインターフェースです。</p>
 * <p>[詳 細] 汎用テーブルデータモデル(BaseTableDataModel)から操作されます。
 *            単行で１グループ( IBaseTableRowGroup )の機能も実装する必要があります。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, JClass 6.3</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 福井 紀隆
 * @see BaseTableCellItem
 */
public interface IBaseTableRow extends IBaseTableRowGroup {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id$";


    /**
     * <p>[概 要] 指定されたカラムインデックスのセルスタイルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnIndex カラムインデックス
     * @return セルスタイル
     */
    BaseCellStyle getCellStyleAt(int columnIndex);
    
//    // TODO JTable 追加開始
//    /**
//     * <p>[概 要] 指定されたカラムインデックスのセルスタイルを返します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param columnIndex カラムインデックス
//     * @return セルスタイル
//     */
//    BaseCellStyle getJTableCellStyleAt(int columnIndex);
//    // 追加終了


    /**
     * <p>[概 要] 所属するグループに対するこの行のインデックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 所属するグループのインデックス
     */
    int getGroupRowIndex();


    /**
     * <p>[概 要] 行の高さを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 行の高さ
     */
    int getHeight();


    /**
     * <p>[概 要] 指定されたカラムインデックスのセルアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnIndex カラムインデックス
     * @return セルアイテム
     */
    BaseTableCellItem getTableCellItemAt(int columnIndex);


    /**
     * <p>[概 要] 所属するグループを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 所属するグループ
     */
    IBaseTableRowGroup getTableRowGroup();


    /**
     * <p>[概 要] 指定されたカラムインデックスのセルの値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnIndex カラムインデックス
     * @return 値
     */
    Object getValueAt(int columnIndex);


    /**
     * <p>[概 要] 行の表示フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 行の表示フラグ
     */
    boolean isHidden();


    /**
     * <p>[概 要] 指定されたカラムインデックスのセルスタイルを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cellStyle セルスタイル
     * @param columnIndex カラムインデックス
     */
    void setCellStyleAt(BaseCellStyle cellStyle, int columnIndex);
    
//    // TODO JTable 追加開始
//    /**
//     * <p>[概 要] 指定されたカラムインデックスのセルスタイルを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param cellStyle セルスタイル
//     * @param columnIndex カラムインデックス
//     */
//    void setJTableCellStyleAt(BaseCellStyle cellStyle, int columnIndex);
//    // 追加終了


    /**
     * <p>[概 要] 所属するグループに対するこの行のインデックスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param groupRowIndex 所属するグループのインデックス
     */
    void setGroupRowIndex(int groupRowIndex);


    /**
     * <p>[概 要] 行の高さを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param height 行の高さ
     */
    void setHeight(int height);


    /**
     * <p>[概 要] 行の表示フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param hidden 行の表示フラグ
     */
    void setHidden(boolean hidden);


    /**
     * <p>[概 要] 所属するグループを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param tableRowGroup 所属するグループ
     */
    void setTableRowGroup(IBaseTableRowGroup tableRowGroup);


    /**
     * <p>[概 要] 指定されたカラムインデックスにセルアイテムを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cellItem セルアイテム
     * @param columnIndex カラムインデックス
     */
    void setTableCellItemAt(BaseTableCellItem cellItem, int columnIndex);


    /**
     * <p>[概 要] 指定されたカラムインデックスのセルに値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 値
     * @param columnIndex カラムインデックス
     */
    void setValueAt(Object value, int columnIndex);

}


/*
 * $Log$
 */