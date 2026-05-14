package jp.co.ntt_f.ops.client.base.gui.widgets.jtable;

import java.awt.Color;
import java.awt.Component;

import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;

import java.awt.BorderLayout;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.border.BevelBorder;
import javax.swing.table.TableCellRenderer;

/**
 * <p>[概 要] 関連ファイル画面のレンダラークラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
 * <p>[履 歴] 2026/03/30 IV-V1-2-1 新規</p>
 * <p>Copyright(c) 2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2026/03/30 久保田萌実 IV-V1-2-1 新規
 */
public class BaseTableRelatedCheckBoxRenderer extends JCheckBox implements TableCellRenderer {
  
  /**
   * <p>[概 要] コンストラクタです。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   */
    public BaseTableRelatedCheckBoxRenderer() {
        setHorizontalAlignment(CENTER);
        setOpaque(true);
    }

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value,
            boolean isSelected, boolean hasFocus, int row, int column) {
         // ヘッダー部（JCheckBox以外）はラベル描画
         if (!(value instanceof JCheckBox)) {
             JLabel label = new JLabel(value != null ? value.toString() : "");
             label.setHorizontalAlignment(SwingConstants.CENTER);
             label.setOpaque(true);
             label.setBackground(new Color(205, 205, 205));
             label.setBorder(new MyBevelBorder(BevelBorder.RAISED, true, true, true, true));
             return label;
         }

      // ボーダー情報変数を生成
         MyBevelBorder cellBorder = null;
         
         if (value instanceof JCheckBox checkBox) {
             checkBox.setHorizontalAlignment(SwingConstants.CENTER);

             Object cellValue = table.getValueAt(row, column);
             if (cellValue instanceof JCheckBox originalCheckBox) {
                 checkBox.setSelected(originalCheckBox.isSelected());
                 checkBox.setEnabled(originalCheckBox.isEnabled());
             }

             JPanel panel = new JPanel(new BorderLayout());
             // デフォルトボーダー
             cellBorder = new MyBevelBorder(BevelBorder.LOWERED, true, true, true, true);

             // セルスタイル取得・適用
             if (table instanceof BaseTable baseTable) {
                 // BaseTableRow取得
                 BaseTableRow baseRow = null;
                 try {
                     // データ行インデックス取得
                     int modelRow = table.convertRowIndexToModel(row);
                     IBaseTableRow iBaseRow = baseTable.baseTableDataModel.getTableRowView(modelRow);
                     if (iBaseRow instanceof BaseTableRow bRow) {
                         baseRow = bRow;
                     }
                 } catch (Exception e) {
                     // 無効な場合は何もしない
                 }
                 if (baseRow != null) {
                     BaseCellStyle cellStyle = baseRow.getCellStyleAt(column);
                     if (cellStyle != null) {
                         // 背景色
                         if (cellStyle.getBackground() != null) {
                             panel.setBackground(cellStyle.getBackground());
                         } else {
                             panel.setBackground(BaseColorConstants.BACK_TABLE_CELL);
                         }
                         // 前景色
                         if (cellStyle.getForeground() != null) {
                             checkBox.setForeground(cellStyle.getForeground());
                         }
                         // フォント
                         if (cellStyle.getFont() != null) {
                             checkBox.setFont(cellStyle.getFont());
                         }
                         // ボーダー
                         if (cellStyle.getBorder() != null) {
                             panel.setBorder(cellStyle.getBorder());
                         } else {
                             panel.setBorder(cellBorder);
                         }
                     } else {
                         panel.setBackground(BaseColorConstants.BACK_TABLE_CELL);
                         panel.setBorder(cellBorder);
                     }
                 } else {
                     panel.setBackground(BaseColorConstants.BACK_TABLE_CELL);
                     panel.setBorder(cellBorder);
                 }
             } else {
                 panel.setBackground(BaseColorConstants.BACK_TABLE_CELL);
                 panel.setBorder(cellBorder);
             }
             panel.setOpaque(true);
             panel.add(checkBox, BorderLayout.CENTER);
             return panel;
         }
         return this;
     }
 }

