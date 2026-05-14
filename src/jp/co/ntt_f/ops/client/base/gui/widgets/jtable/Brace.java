package jp.co.ntt_f.ops.client.base.gui.widgets.jtable;

import java.awt.Component;

import javax.swing.Box;

/**
 * <p>[概 要]レイアウト上のスペースを確保するためクラス。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8</p>
  * <p>Copyright(c) 2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>[履 歴] 2026/02/10 松山勝彦 IV-V1-2-1新規
 * @author 2026/02/10 松山勝彦 IV-V1-2-1 初版
 */
public class Brace {

  /**
   * <p>[概 要] 縦方向のスペースを設定する</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @param i
   * @return コンポネート
   */
  public static Component createVerticalBrace(int i) {
    return Box.createVerticalStrut(i);
  }


  /**
   * <p>[概 要] 横方向のスペースを設定する</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p
   *
   * @param i
   * @return コンポネート
   */
  public static Component createHorizontalBrace(int i) {
    return Box.createHorizontalStrut(i);
  }
}
