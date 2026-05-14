package jp.co.ntt_f.ops.client.base.gui.widgets.jtable;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import javax.swing.BorderFactory;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JToggleButton;
import javax.swing.SwingConstants;
import javax.swing.border.BevelBorder;
import javax.swing.table.TableCellRenderer;
// IV-V1-2-1 削除行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseToggleButton;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;

/**
 * <p>[概 要] トグルボタン設定のクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
 * <p>[履 歴] 2026/02/28 IV-V1-2-1 新規</p>
 * <p>Copyright(c) 2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2026/02/28 竹村 昇丸 IV-V1-2-1 新規
 */
public class BaseTableToggleButtonRenderer extends JToggleButton implements TableCellRenderer {

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BaseTableToggleButtonRenderer() {
        setHorizontalAlignment(CENTER);
        setPreferredSize(new Dimension(10, 10));
        setMinimumSize(new Dimension(10, 10));
        setMaximumSize(new Dimension(10, 10));
        setOpaque(true);
        //setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
  }
  
    @Override
    public Component getTableCellRendererComponent(
            JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {

   // ボーダー情報変数を生成
      MyBevelBorder cellBorder = null;
      
      if (value instanceof JToggleButton) {
        JToggleButton toggleButton = (JToggleButton) value;
          toggleButton.setHorizontalAlignment(SwingConstants.CENTER);

          Object cellValue = table.getValueAt(row, column);
          if (cellValue instanceof JToggleButton) {
            // IV-V1-2-1 削除行
            //JToggleButton originalToggleButton = (JToggleButton) cellValue;
              toggleButton.setSelected(toggleButton.isSelected());
              toggleButton.setEnabled(toggleButton.isEnabled());
          }

          JPanel panel = new JPanel(new BorderLayout());
          cellBorder = new MyBevelBorder(BevelBorder.LOWERED, true, true, true, true);
          
          //panel.setBorder(cellBorder);
          panel.setBorder(BorderFactory.createEmptyBorder(3, 8, 3, 8));
          panel.setOpaque(true);
          // 背景色を設定
          panel.setBackground(BaseColorConstants.BACK_TABLE_CELL);
          panel.add(toggleButton, BorderLayout.CENTER);

          JPanel panel2 = new JPanel(new BorderLayout());
          panel2.setBorder(cellBorder);
          panel2.setOpaque(true);
          panel2.setBackground(BaseColorConstants.BACK_TABLE_CELL);
          panel2.add(panel, BorderLayout.CENTER);

          return panel2;
      }
        return null;
    }
}
