package jp.co.ntt_f.ops.client.base.gui.widgets;


/**
 * <p>[概 要] 汎用単行のセルアイテムです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] value には java.lang.String 及び javax.swing.JComponent のみ
 *            設定されることを想定されています。
 *            上記以外の オブジェクトを描画字には java.lang.Object#toString() の
 *            文字列が表示されます。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, JClass 6.3</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 福井 紀隆
 * @see IBaseTableRow
 */
public class BaseTableCellItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * セルスタイルです。
     * nullのときはテーブルのデフォルトの設定が使用されます。
     */
    protected BaseCellStyle cellStyle;
    
    // TODO JTable 追加開始
    /**
     * JTable用のセルスタイルです。
     * nullのときはテーブルのデフォルトの設定が使用されます。
     */
    protected BaseJTableCellStyle jtCellStyle;
    // 追加終了
    
    /**
     * セルの値です。
     */
    protected Object value;


    /**
     * <p>[概 要] セルスタイルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return セルスタイル
     */
    public BaseCellStyle getCellStyle() {

        return cellStyle;
    }
    
    // TODO JTable 追加開始
    /**
     * <p>[概 要] セルスタイルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return セルスタイル
     */
    public BaseJTableCellStyle getJTableCellStyle() {

        return jtCellStyle;
    }
    // 追加終了


    /**
     * <p>[概 要] セルの値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return セルの値
     */
    public Object getValue() {

        return value;
    }


    /**
     * <p>[概 要] セルスタイルを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCellStyle セルスタイル
     */
    public void setCellStyle(BaseCellStyle newCellStyle) {

        this.cellStyle = newCellStyle;
    }
    
    // TODO JTable 追加開始
    /**
     * <p>[概 要] セルスタイルを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCellStyle セルスタイル
     */
    public void setJTableCellStyle(BaseJTableCellStyle newCellStyle) {

        this.jtCellStyle = newCellStyle;
    }
    // 追加終了


    /**
     * <p>[概 要] セルの値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newValue セルの値
     */
    public void setValue(Object newValue) {

        this.value = newValue;
    }
}


/*
 * $Log$
 */