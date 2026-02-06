package jp.co.ntt_f.ops.client.base.gui.widgets;

import java.awt.Color;
import com.klg.jclass.table.CellStyleModel;
import com.klg.jclass.table.JCTableCellInfo;


/**
 * <p>[概 要] 汎用テーブルセル情報です。</p>
 * <p>[詳 細] セルレンダラ、セルエディタにセルのタイプに関する情報を供給するためのクラスです。
 *            選択状態のセルから取得した背景、前傾のそれぞれの java.awt.Color を
 *            より暗くした新しい色 (java.awt.Color#darker()) で返します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, JClass 6.3</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public class BaseTableCellInfo extends JCTableCellInfo {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: BaseTableCellInfo.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";


    /**
     * <p>[概 要] 選択状態のセルの背景色を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 選択状態のセルの背景色
     */
    public Color getSelectedBackground() {

        // セルスタイルモデルを取得
        CellStyleModel model = super.table
                        .getCellStyle(super.getRow(), super.getColumn());

        // 未選択状態のセルの背景色を暗くした色を取得
        Color color = model.getBackground().darker();

        return color;
    }


    /**
     * <p>[概 要] 選択状態のセルの前景色を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 選択状態のセルの前景色
     */
    public Color getSelectedForeground() {

        // セルスタイルモデルを取得
        CellStyleModel model = super.table
                        .getCellStyle(super.getRow(), super.getColumn());

        // 未選択状態のセルの前景色を暗くした色を取得
        Color color = model.getForeground().darker();

        return color;
    }

}


/*
 * $Log: BaseTableCellInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */