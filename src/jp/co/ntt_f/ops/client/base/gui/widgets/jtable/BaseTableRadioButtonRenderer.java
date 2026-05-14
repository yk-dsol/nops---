package jp.co.ntt_f.ops.client.base.gui.widgets.jtable;

import java.awt.BorderLayout;
import java.awt.Component;

import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.border.BevelBorder;
import javax.swing.table.TableCellRenderer;

/**
 * <p>[概 要] テーブル用ラジオボタンレンダラー</p>
 * <p>[詳 細] セル内にBaseRadioButtonを表示するためのレンダラー</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8</p>
 * <p>Copyright(c) 2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>[履 歴] 2026/03/02 彭 淮靖 IV-V1-2-1 新規
 * @author 2026/03/02 彭 淮靖
 */
public class BaseTableRadioButtonRenderer extends JRadioButton implements TableCellRenderer {
    
    // このレンダラーを保持しているテーブル
    BaseTable pTable;
    
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BaseTableRadioButtonRenderer(BaseTable table) {
        
        pTable = table;
    }

    @Override
    public Component getTableCellRendererComponent(
            JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
        if (value instanceof JRadioButton) {
            
            // 自分を保持しているテーブルから描画しようとしているセルの情報を取得
            BaseTableDataModel model = pTable.getSnapShotDataSouce();
            IBaseTableRow rowData = model.getTableRowView(row);
            BaseTableCellItem cell = rowData.getTableCellItemAt(column);
            BaseCellStyle cellStyle = cell.getCellStyle();
            
            JRadioButton radioBtn = (JRadioButton) value;
            radioBtn.setHorizontalAlignment(SwingConstants.CENTER);
            
            Object cellValue = table.getValueAt(row, column);
            
            if (cellValue instanceof JRadioButton) {
                
                JRadioButton originalRadioBtn = (JRadioButton) cellValue;
                radioBtn.setSelected(originalRadioBtn.isSelected());
                radioBtn.setEnabled(originalRadioBtn.isEnabled());
                
            }
            
            JPanel panel = new JPanel(new BorderLayout());
            // ボーダー情報変数を生成
            MyBevelBorder cellBorder = null;
            cellBorder = new MyBevelBorder(BevelBorder.LOWERED, true, true, true, true);
            
            panel.setBorder(cellBorder);
            panel.setOpaque(true);
            // 背景色を設定
            panel.setBackground(cellStyle.getBackground());
            panel.add(radioBtn, BorderLayout.CENTER);
            
            return panel;
        }
        return this;
    }
}