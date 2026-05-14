package jp.co.ntt_f.ops.client.base.gui.widgets.jtable;
import javax.swing.JTable;
import javax.swing.JLabel;
import javax.swing.BorderFactory;
import javax.swing.UIManager;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.time.*;

/**
 * <p>[概 要] テーブルのレイアウト設定</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8</p>
 * <p>Copyright(c) 2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>[履 歴] 2026/02/10 松山勝彦 IV-V1-2-1新規
 * @author 2026/02/10 松山勝彦 IV-V1-2-1 初版
 */
public class CalendarRenderer extends DefaultTableCellRenderer {
    // セル選択を有効にするかどうかの定数
    private static final boolean CELL_SELECTION_ENABLED = true;
    // セルを不透明にするかどうかの定数
    private static final boolean IS_OPAQUE = true;

    /**
    * <p>[概 要] テーブルのレイアウト設定</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    *
    * @param firstDate 日付
    */
    @Override
    public Component getTableCellRendererComponent(
        JTable table, Object value, boolean isSelected,
        boolean hasFocus, int row, int column) {
            table.setCellSelectionEnabled(CELL_SELECTION_ENABLED);
            JLabel c = (JLabel) super.getTableCellRendererComponent(
            table, value, isSelected, hasFocus, row, column);
            c.setHorizontalAlignment(SwingConstants.CENTER);
            c.setOpaque(IS_OPAQUE);
            //選択したセル
            if (isSelected) {
                if (value instanceof CalendarCell cell && cell.isOtherMonth) {
                    // 前月・次月セルはへこみ枠を設定しない
                    c.setBackground(new Color(240, 240, 240));
                    c.setForeground(Color.GRAY);
                    c.setBorder(null);
                    return c;
                } else {
                    Color pressedColor = UIManager.getColor("Button.select");
                    if (pressedColor == null) {
                        // デフォルト色を設定
                        pressedColor = new Color(184, 207, 229); 
                    }
                    c.setBackground(pressedColor);
                    c.setForeground(Color.BLACK);
                    c.setBorder(BorderFactory.createBevelBorder(
                    javax.swing.border.BevelBorder.LOWERED));
                }
                return c;
            } else {
                c.setBorder(null);
            }
            //  CalendarCell 以外の設定
            if (!(value instanceof CalendarCell cell)) {
                c.setBackground(Color.WHITE);
                c.setForeground(Color.BLACK);
                return c;
            }
            LocalDate date = cell.date;
            DayOfWeek dow = date.getDayOfWeek();
            // 前月・次月の色を設定
            if (cell.isOtherMonth) {
                c.setBackground(new Color(240, 240, 240)); 
                c.setForeground(Color.GRAY);
            }
            // 土曜日、日曜日の文字色変更
            else if (dow == DayOfWeek.SATURDAY || dow == DayOfWeek.SUNDAY) {
                c.setBackground(new Color(240, 240, 240));
                c.setForeground(Color.BLUE);
            }
            // 平日の文字色変更
            else {
                c.setBackground(new Color(240, 240, 240));
                c.setForeground(Color.BLACK);
            }

            return c;
        }
   
}