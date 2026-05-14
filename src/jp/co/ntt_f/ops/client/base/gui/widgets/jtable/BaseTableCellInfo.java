package jp.co.ntt_f.ops.client.base.gui.widgets.jtable;

import java.awt.Color;
// IV-V1-2-1 削除開始
//import com.klg.jclass.table.CellStyleModel;
//import com.klg.jclass.table.JCTableCellInfo;
// IV-V1-2-1 削除終了


/**
 * <p>[概 要] 汎用テーブルセル情報です。</p>
 * <p>[詳 細] セルレンダラ、セルエディタにセルのタイプに関する情報を供給するためのクラスです。
 *            選択状態のセルから取得した背景、前傾のそれぞれの java.awt.Color を
 *            より暗くした新しい色 (java.awt.Color#darker()) で返します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JDK 21.0.8</p>
 * <p>[履 歴] 2026/02/25 IV-V1-2-1 対応。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2026/02/25 金 スヒョン IV-V1-2-1 変更
 */
// IV-V1-2-1 変更行
//public class BaseTableCellInfo extends JCTableCellInfo {
public class BaseTableCellInfo {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: BaseTableCellInfo.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";
    
    // IV-V1-2-1 追加開始
    /**
     * 対象行
     */
    private BaseTableRow row;
    
    /**
     * 対象列
     */
    private int column;
    
    /**
     * 
     * <p>[概 要] setContext メソッド。</p>
     * <p>[詳 細] 対象の行、列を設定する。</p>
     * <p>[備 考] </p>
     *
     * @param row
     * @param column
     */
    public void setContext(BaseTableRow row, int column) {
      this.row = row;
      this.column = column;
    }
    // IV-V1-2-1 追加終了
    
    /**
     * <p>[概 要] 選択状態のセルの背景色を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 選択状態のセルの背景色
     */
    public Color getSelectedBackground() {

        // IV-V1-2-1 変更開始
        // セルスタイルモデルを取得
        //CellStyleModel model = super.table
        //                .getCellStyle(super.getRow(), super.getColumn());
        
        // 未選択状態のセルの背景色を暗くした色を取得
        //Color color = model.getBackground().darker();
        
        // 行が未設定の場合、何もしない
        if (row == null) return null;
        
        // 列に対応するスタイルを取得
        BaseCellStyle style = row.getCellStyleAt(column);
        
        if (style == null) return null;
        
        //return color;
        // 背景色を暗くする
        return style.getBackground().darker();
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 選択状態のセルの前景色を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 選択状態のセルの前景色
     */
    
    public Color getSelectedForeground() {

        // IV-V1-2-1 変更開始
        // セルスタイルモデルを取得
        //CellStyleModel model = super.table
        //                .getCellStyle(super.getRow(), super.getColumn());
        
        // 未選択状態のセルの前景色を暗くした色を取得
        //Color color = model.getForeground().darker();
        
        // 行が未設定の場合、何もしない
        if (row == null) return null;
        
        // 列に対応するスタイルを取得
        BaseCellStyle style = row.getCellStyleAt(column);
        
        if (style == null) return null;
        
        //return color;
        // 背景色を暗くする
        return style.getForeground().darker();
        // IV-V1-2-1 変更終了
      }
    
}

/*
 * $Log: BaseTableCellInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */