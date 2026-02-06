package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.taiounoticeinfowiz.base;

import java.awt.Component;
import java.util.ArrayList;

import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;

/**
 * <p>[概 要] テーブルの内容のCellRenderer</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] </p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/11/09 v3_2-35 新規</p></p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/11/09 胡 佳平 初版
 */
public class ColorCellRenderer extends DefaultTableCellRenderer {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ColorCellRenderer.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";
    /**
     * 特にcellの色設定レスト
     */
    private ArrayList redlist;
    /**
     *  Returns the component used for drawing the cell.  This method is
     *  used to configure the renderer appropriately before drawing.
     *
     * @param   table       the <code>JTable</code> that is asking the
     *              renderer to draw; can be <code>null</code>
     * @param   value       the value of the cell to be rendered.  It is
     *              up to the specific renderer to interpret
     *              and draw the value.  For example, if
     *              <code>value</code>
     *              is the string "true", it could be rendered as a
     *              string or it could be rendered as a check
     *              box that is checked.  <code>null</code> is a
     *              valid value
     * @param   isSelected  true if the cell is to be rendered with the
     *              selection highlighted; otherwise false
     * @param   hasFocus    if true, render cell appropriately.  For
     *              example, put a special border on the cell, if
     *              the cell can be edited, render in the color used
     *              to indicate editing
     * @param   row         the row index of the cell being drawn.  When
     *              drawing the header, the value of
     *              <code>row</code> is -1
     * @param   column          the column index of the cell being drawn
     * @return 設定したcell
     */
    public Component getTableCellRendererComponent(JTable table, Object value,
            boolean isSelected, boolean hasFocus, int row, int column) {

        if (isSelected) {
            super.setForeground(table.getSelectionForeground());
            super.setBackground(table.getSelectionBackground());
        } else {
            super.setForeground(table.getForeground());
            super.setBackground(table.getBackground());
        }

        for (int i = 0; i < redlist.size(); i++) {
            int redrow = ((Integer) redlist.get(i)).intValue();
            if (redrow == row) {
                super.setForeground(ScreenColorConstants.CHAR_ERR_GENYOU);
            }
        }

        setFont(table.getFont());

        setValue(value);

        return this;
    }
    /**
     * <p>[概 要] 特にcellの色設定レストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return redRowList 特にcellの色設定レスト
     */
    public ArrayList getRedlist() {
        return redlist;
    }
    /**
     * <p>[概 要] 特にcellの色設定レストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRedlist 特にcellの色設定レスト
     */
    public void setRedlist(ArrayList newRedlist) {
        redlist = newRedlist;
    }
}

/*
 * $Log: ColorCellRenderer.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */