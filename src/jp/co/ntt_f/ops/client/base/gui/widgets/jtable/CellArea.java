package jp.co.ntt_f.ops.client.base.gui.widgets.jtable;

/**
 * <p>[概 要] セルの位置やサイズ、スクロール状態などの情報を保持・操作するためのクラス</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8</p>
 * <p>[履 歴] 2026/03/06 IV-V1-2-1 新規</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 松山勝彦 IV-V1-2-1 新規
 */

public class CellArea {

  public CellArea() {

  }
  //水平方向にスクロール可能かどうかを判定
  public boolean isHorizontalScrollable(){
     return true;
  }
  //垂直方向にスクロール可能かどうかを判定
  public boolean isVerticalScrollable() {
    return true;
    
  }
  //セル横方向の位置
  public int getX(){
    return 1;
  }
  //セルサイズ
  public int getWidth() {
    return 2;
  }
  //セル縦方向の位置
  public int getY() {
    return 3;
  }

}
