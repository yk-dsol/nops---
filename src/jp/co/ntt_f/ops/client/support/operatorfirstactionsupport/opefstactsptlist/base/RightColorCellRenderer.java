package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.opefstactsptlist.base;

import java.awt.Color;
import java.awt.Component;

import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.table.TableCellRenderer;

import jp.co.ntt_f.ops.client.base.gui.widgets.basejtable.JTableCellBorderFactory;

/**
 * <p>[概 要] 右詰と色設定テーブルの内容のCellRenderer</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] </p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/11/09 v3_2-35 新規</p></p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/11/09 胡 佳平 初版
 */
public class RightColorCellRenderer extends JLabel implements TableCellRenderer {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RightColorCellRenderer.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";
    /**
     * <p> [概 要] 複数行内容と色設定する。 </p>
     * <p> [詳 細] 特にありません。 </p>
     * <p> [備 考] 特にありません。 </p>
     * @param table 対象テーブル
     * @param value セル内容
     * @param isSelected 選択状態
     * @param hasFocus  focus状態
     * @param row 行
     * @param column 列
     * @return セル
     */
    public Component getTableCellRendererComponent(JTable table,
            Object value, boolean isSelected, boolean hasFocus,
            int row, int column) {
        this.setBorder(JTableCellBorderFactory.CellDefault);
        Color foreground = ((OpeFstActSptListBaseTable) table)
        .getColor(row);

        if (isSelected) {
            if (foreground == null) {
                this.setForeground(table.getSelectionForeground());
            } else {
                this.setForeground(foreground.darker());
            }
            this.setBackground(table.getSelectionBackground());
        } else {
            if (foreground == null) {
                this.setForeground(table.getForeground());
            } else {
                this.setForeground(foreground);
            }
            this.setBackground(table.getBackground());
        }
        this.setOpaque(true);
        this.setHorizontalAlignment(JLabel.RIGHT);
        this.setVerticalAlignment(JLabel.TOP);
        if (value == null) {
            setText("");
        } else {
            setText(value.toString());
        }
        if (this.getPreferredSize().height > table.getRowHeight(row)) {
            table.setRowHeight(row, this.getPreferredSize().height);
        }
        return this;
    }
}

/*
 * $Log: RightColorCellRenderer.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

