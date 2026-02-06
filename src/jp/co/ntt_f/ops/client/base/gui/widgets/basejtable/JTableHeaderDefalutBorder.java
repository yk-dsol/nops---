package jp.co.ntt_f.ops.client.base.gui.widgets.basejtable;

import java.awt.Component;
import java.awt.Graphics;
import java.awt.Insets;

import javax.swing.border.Border;

/**
 * <p>[概 要] 汎用JTableで利用するデフォルトヘッダーセルボーダです。</p>
 * <p>[詳 細] セル結合の実装のため、セルのボーダは個別設定されます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] 2007/12/22 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/22　方 頴慧 初版
 */
public class JTableHeaderDefalutBorder implements Border {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid  = "$Id: JTableHeaderDefalutBorder.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * ボーダ幅です。
     */   
    private static int borderWidth = 1;

    /**
     * <p>[概 要] ボーダ透明設定です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return false
     */
    public boolean isBorderOpaque() {
        return false;
    }

    /**
     * <p>[概 要] ボーダ描画です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void paintBorder(Component o, Graphics g, int x, int y,
            int width, int height) {
        g.setColor(new java.awt.Color(255, 255, 255));
        g.fillRect(x, y, borderWidth, height);                         // 左
        g.fillRect(x, y, width, borderWidth);                          // 上

        g.setColor(new java.awt.Color(143, 143, 143));
        g.fillRect(x + width - borderWidth, y, borderWidth, height);   // 右
        g.fillRect(x, y + height - borderWidth, width, borderWidth);   // 下
    }

    /**
     * <p>[概 要] ボーダinsetsを取得です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public Insets getBorderInsets(Component newC) {
        return new Insets(1, 2, 1, 2);
    }

}
