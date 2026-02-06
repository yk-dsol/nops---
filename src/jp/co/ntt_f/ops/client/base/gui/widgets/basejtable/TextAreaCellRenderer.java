package jp.co.ntt_f.ops.client.base.gui.widgets.basejtable;


import java.awt.Component;

import javax.swing.JTable;
import javax.swing.JTextArea;

import javax.swing.table.TableCellRenderer;

/**
 * <p>[概 要] 汎用JTableで利用するテキストアリアです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] 2007/12/22 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/22　方 頴慧 初版
 */
public class TextAreaCellRenderer extends JTextArea implements
        TableCellRenderer {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid  = "$Id: TextAreaCellRenderer.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     */
    public TextAreaCellRenderer() {
        super();
        this.setLineWrap(true);
    }

    /**
     * <p>[概 要] セル値設定を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param table  テーブル
     * @param value  セル値
     * @param isSelected 選択フラグ
     * @param hasFocus　フォーカス
     * @param row セル行
     * @param column セル列
     * @return セル
     */
    public Component getTableCellRendererComponent(JTable table,
            Object value, boolean isSelected, boolean hasFocus,
            int row, int column) {
        this.setBorder(JTableCellBorderFactory.CellDefault);
        this.setSize(table.getColumnModel().getColumn(column).getWidth() - 4, 16);
        if (isSelected) {
            this.setForeground(table.getSelectionForeground());
            this.setBackground(table.getSelectionBackground());
        } else {
            this.setForeground(table.getForeground());
            this.setBackground(table.getBackground());
        }

        setText((value == null) ? "" : value.toString());
        if (this.getPreferredSize().height > table.getRowHeight(row)) {
            table.setRowHeight(row, this.getPreferredSize().height);
        }
        return this;
    }


}
