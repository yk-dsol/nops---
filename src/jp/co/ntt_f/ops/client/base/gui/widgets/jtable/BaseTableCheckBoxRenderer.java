package jp.co.ntt_f.ops.client.base.gui.widgets.jtable;

import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;

import javax.swing.BorderFactory;
import javax.swing.JCheckBox;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.border.BevelBorder;
import javax.swing.border.Border;
import javax.swing.border.LineBorder;
import javax.swing.table.TableCellRenderer;

public class BaseTableCheckBoxRenderer extends JCheckBox implements TableCellRenderer{
    
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BaseTableCheckBoxRenderer() {
        setHorizontalAlignment(CENTER);
        setOpaque(true);
        setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
    }

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value,
            boolean isSelected, boolean hasFocus, int row, int column) {

        // ボーダー情報変数を生成
        MyBevelBorder cellBorder = null;
        
        if (value instanceof JCheckBox) {
            JCheckBox checkBox = (JCheckBox) value;
            checkBox.setHorizontalAlignment(SwingConstants.CENTER);

            Object cellValue = table.getValueAt(row, column);
            if (cellValue instanceof JCheckBox) {
                JCheckBox originalCheckBox = (JCheckBox) cellValue;
                checkBox.setSelected(originalCheckBox.isSelected());
                checkBox.setEnabled(originalCheckBox.isEnabled());
            }

            JPanel panel = new JPanel(new BorderLayout());
            cellBorder = new MyBevelBorder(BevelBorder.LOWERED, true, true, true, true);
            
            panel.setBorder(cellBorder);
            panel.setOpaque(true);
            // 背景色を設定
            panel.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            panel.add(checkBox, BorderLayout.CENTER);

            return panel;
        }
        return this;
    }
}
