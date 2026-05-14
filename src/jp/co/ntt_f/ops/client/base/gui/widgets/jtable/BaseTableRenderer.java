package jp.co.ntt_f.ops.client.base.gui.widgets.jtable;

import java.awt.Component;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

/**
 * <p>[概 要] テーブルセルの枠線や背景色をカスタマイズするセルレンダラクラスです。</p>
 * <p>[詳 細] 特になし</p>
 * <p>[備 考] 特になし</p>
 * <p>[環 境] JDK 21.0.8</p>
 * <p>[履 歴] 2026/03/17 Ⅳ-V1-2-1 対応</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2026/02/10 松山勝彦 Ⅳ-V1-2-1 対応
 */

public class BaseTableRenderer extends DefaultTableCellRenderer {
    
    // このレンダラーを保持しているテーブル
    BaseTable pTable;
    
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BaseTableRenderer(BaseTable table) {
        if(table != null){
            pTable = table;
        }
    }
    
    @Override
    public Component getTableCellRendererComponent(JTable table, Object value,
            boolean isSelected, boolean hasFocus, int row, int column) {
        
        if (table == null) {
            return this;
        }
        
        setFont(table.getFont());
        
        // rowの値を確認してヘッダーか否かを判定
        if(row < 0) {
            // ヘッダーだった場合
            
            // 枠線を設定
            MyBevelBorder border = pTable.getColumnHeaderBorderList().get(column);
            if(border != null){
                super.setBorder(border);
            
                // 描画対象がボタンか否かを判定
                if(value instanceof JButton) {
                    // 描画対象がボタンだった場合の処理
                    JButton button = (JButton)value;
                
                    button.setBorder(border);
                
                    // 背景色を設定
                    button.setBackground(table.getTableHeader().getBackground());
                
                    // 背景色を不透明に設定
                    button.setContentAreaFilled(true);
                
                    // visibleを判定
                    if(!button.isVisible()) {
                        button.setText("");
                    }
                
                    return button;
                
                }
            
            // 背景色を設定
            super.setBackground(table.getTableHeader().getBackground());
            }else{
                return this;
            }
            
        }else {
            // ヘッダー以外の場合
            
            // 自分を保持しているテーブルから描画しようとしているセルの情報を取得
            BaseTableDataModel model = pTable.getSnapShotDataSouce();
            IBaseTableRow rowData = model.getTableRowView(row);
            BaseTableCellItem cell = rowData.getTableCellItemAt(column);
            BaseCellStyle cellStyle = cell.getCellStyle();
            
            // BaseTableRowのheightの初期値が-1のため、-1以外だったら高さを設定する。
            if(rowData.getHeight() != -1) {
                // 高さを設定
                pTable.setRowHeight(row, rowData.getHeight());
            }
            
            if(cellStyle != null) {
                if(value instanceof ImageIcon) {
                    JLabel label = new JLabel((ImageIcon)value);
                    label.setBorder(cellStyle.getBorder());
                    label.setBackground(cellStyle.getBackground());
                    // 背景色を不透明に設定
                    label.setOpaque(true);
                                
                    return label;
                }
                       
                // 描画対象がボタンであるか、かつセルスタイルがNULLであるかを判定
                if(value instanceof JButton) {
                    // 描画対象がボタンだった場合の処理                
                    JButton button = (JButton)value;
                
                    // 枠線を設定
                    button.setBorder(cellStyle.getBorder());
                
                    // 文字色を設定
                    button.setForeground(cellStyle.getForeground());
                
                    // 背景色を設定
                    button.setBackground(cellStyle.getBackground());
                
                    // 背景色を不透明に設定
                    button.setContentAreaFilled(true);
                
                    // visibleを判定
                    if(!button.isVisible()) {
                        button.setText("");
                    }
                
                    return button;
                
                }
                
                // 枠線を設定
                super.setBorder(cellStyle.getBorder());
                
                // フォントを設定
                super.setFont(cellStyle.getFont());
                
                // 文字色を設定
                super.setForeground(cellStyle.getForeground());
                
                // 背景色を設定
                super.setBackground(cellStyle.getBackground());
                
                // 文字の水平位置を設定
                super.setHorizontalAlignment(cell.getCellStyle().getHorizontalAlignment());
                
                // 文字の垂直位置を設定
                super.setVerticalAlignment(cell.getCellStyle().getVerticalAlignment());
                
            }
            
        }
        
        setText((value == null) ? "" : value.toString());
        
        return this;
        
    }
    
}
