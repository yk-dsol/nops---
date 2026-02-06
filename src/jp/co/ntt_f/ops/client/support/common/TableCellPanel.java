package jp.co.ntt_f.ops.client.support.common;

import java.awt.Component;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;


/**
 * <p>[概 要] セルアイテムのコンポネントを水平位置、垂直位置を指定して配置し描画するセルレンダラクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 馬場 宝伯
 */
public class TableCellPanel extends BasePanel {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TableCellPanel.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 描画させるコンポネント(セルのアイテム)です。
     */
    protected Component data;

    /**
     * コンポネントを水平位置、垂直位置を指定して配置するレイアウトです。
     */
    protected TableCellLayout layout;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     */
    public TableCellPanel() {

        super.setLayout(null);
        super.setOpaque(false);
        layout = new TableCellLayout();
        super.setLayout(layout);
    }


    /**
     * <p>[概 要] 水平方向のコンポネントを表示させる位置を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param horizontalAlignment 水平方向のコンポネントを表示させる位置
     */
    public void setHorizontalAlignment(int horizontalAlignment) {
        layout.setHorizontalAlignment(horizontalAlignment);
    }


    /**
     * <p>[概 要] 垂直方向のコンポネントを表示させる位置を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param verticalAlignment 垂直方向のコンポネントを表示させる位置
     */
    public void setVerticalAlignment(int verticalAlignment) {
        layout.setVerticalAlignment(verticalAlignment);

    }

}


/*
 * $Log: TableCellPanel.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */