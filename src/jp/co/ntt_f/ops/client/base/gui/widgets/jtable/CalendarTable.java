package jp.co.ntt_f.ops.client.base.gui.widgets.jtable;
import java.time.DayOfWeek;
import java.time.LocalDate;
// IV-V1-2-1 削除行
//import javax.swing.JFrame;
import javax.swing.JPanel;
//IV-V1-2-1 削除開始
//import javax.swing.JScrollPane;
//import javax.swing.JTable;
//import javax.swing.SwingUtilities;
//IV-V1-2-1 削除終了

/**
 * <p>[概 要] カレンダーを作成する</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>Copyright(c) 2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>[履 歴] 2026/02/10 松山勝彦 IV-V1-2-1新規</p>
 * @author 2026/02/10 松山勝彦 IV-V1-2-1 初版
 */
public class CalendarTable  extends JPanel {
  // 前月・次月セルかどうかのフラグ
  private static final boolean IS_OTHER_MONTH = true;
  // 当月セルかどうかのフラグ
  private static final boolean IS_NOT_MONTH = false;
  // 日付加算の定数
  private static final int DAY_ADD = 1;

  static Object[][] data;
  

  // カレンダーデータを作成
  static Object[][] createCalendarData(LocalDate first) {
    data = new Object[6][7];
    DayOfWeek firstDow = first.getDayOfWeek();
    int startCol = firstDow.getValue() % 7; 
    LocalDate prevLast = first.minusDays(1);
    int prevLastDay = prevLast.getDayOfMonth();
    // 前月の日付を設定する
    int day = prevLastDay - startCol + 1;
    for (int col = 0; col < startCol; col++) {
      data[0][col] = new CalendarCell(prevLast.withDayOfMonth(day), IS_OTHER_MONTH);
      day++;
    }
    // 当月の日付を設定する
    LocalDate date = first;
    int row = 0;
    int col = startCol;
    while (date.getMonth() == first.getMonth()) {
      data[row][col] = new CalendarCell(date, IS_NOT_MONTH);
      col++;
      if (col == 7) {
        col = 0;
        row++;
      }
      date = date.plusDays(DAY_ADD);
    }
    // 次月の日付を設定する
    while (row < 6) {
      data[row][col] = new CalendarCell(date, IS_OTHER_MONTH);
      col++;
      if (col == 7) {
        col = 0;
        row++;
      }
      date = date.plusDays(DAY_ADD);
    }
    return data;
  }
}