package jp.co.ntt_f.ops.client.base.gui.widgets.jtable;
import java.time.LocalDate;

/**
 * <p>[概 要] カレンダーのセルを設定する</p>
 * <p>[詳 細] セルの日付を記録、
 *                      前月または次月であれば判定するためフラグを設定する。</p>
 * <p>[備 考] 特にありません</p>
 * <p>[環 境] JDK 21.0.8</p>
 * <p>Copyright(c) 2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>[履 歴] 2026/02/10 松山勝彦 IV-V1-2-1新規
 * @author 2026/02/10 松山勝彦 IV-V1-2-1 初版
 */
public class CalendarCell {
  // 実際の日付
  public final LocalDate date;    
  // 前月・次月と当月か判定するためのフラグ
  public final boolean isOtherMonth; // 前月・次月なら true

  /**
   * <p>[概 要] コンストラクタ。</p>
   * <p>[詳 細] 特にありません</p>
   * <p>[備 考] 特にありません</p>
   *
   * @param date
   * @param isOtherMonth
   */
  public CalendarCell(LocalDate date, boolean isOtherMonth) {
    this.date = date;
    this.isOtherMonth = isOtherMonth;
  }
  public boolean isOtherMonth(){
    return isOtherMonth;
  }
    
  /*
   * <p>[概 要] セルに格納してある日付を取得</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   *
   * @return LocalDate 日付
   */
  public LocalDate getDate() {
    return date;
  }

    /*
   * <p>[概 要] カレンダーに日付を表示する。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   *
   * @return String 日付
   */

  @Override
  public String toString() {
      return String.valueOf(date.getDayOfMonth());
  }
}