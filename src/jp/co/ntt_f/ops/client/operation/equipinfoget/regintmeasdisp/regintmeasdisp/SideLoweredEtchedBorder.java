package jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.regintmeasdisp;

import java.awt.Component;
import java.awt.Graphics;

import javax.swing.border.EtchedBorder;

/**
 * <p>[概 要] 任意の辺のみペイント可能な彫り込みエッチングボーダです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7</p>
 * <p>[履 歴] 2007/01/24 v2_2-14 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/24 重井 真 初版
 */
final class SideLoweredEtchedBorder extends EtchedBorder {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SideLoweredEtchedBorder.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 矩形の左側を示します。
     */
    static final int LEFT = 1;

    /**
     * 矩形の上側を示します。
     */
    static final int TOP = 2;

    /**
     * 矩形の下側を示します。
     */
    static final int BOTTOM = 4;

    /**
     * 矩形の右側を示します。
     */
    static final int RIGHT = 8;

    /**
     * 矩形のどこにボーダをペイントするかを示します。
     */
    final int borderSide;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBorderSide 定数 LEFT、TOP、BOTTOM、RIGHT のいずれか、または組み合わせ
     */
    SideLoweredEtchedBorder(int newBorderSide) {
        super();
        borderSide = newBorderSide;
    }

    /**
     * <p>[概 要] 指定されたコンポーネントのボーダを、
     *            指定された位置およびサイズでペイントします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param c このボーダがペイントされるコンポーネント
     * @param g ペイントのグラフィックス
     * @param x ペイントされたボーダの x 座標
     * @param y ペイントされたボーダの y 座標
     * @param width ペイントされたボーダの幅
     * @param height ペイントされたボーダの高さ
     */
    public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {

        g.translate(x, y);

        g.setColor(getShadowColor(c));
        paintLeftShadowLine(g, height);
        paintTopShadowLine(g, width);
        paintBottomShadowLine(g, width, height);
        paintRightShadowLine(g, width, height);

        g.setColor(getHighlightColor(c));
        paintLeftHighlightLine(g, height);
        paintTopHighlightLine(g, width);
        paintBottomHightlightLine(g, width, height);
        paintRightHighlightLine(g, width, height);

        g.translate(-x, -y);

    }

    /**
     * <p>[概 要] 矩形の左側に斜影カラーの線をペイントします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param g ペイントのグラフィックス
     * @param height ペイントされたボーダの高さ
     */
    private void paintLeftShadowLine(Graphics g, int height) {

        if ((borderSide & LEFT) != 0) {
            int y2 = height;
            
            if ((borderSide & BOTTOM) != 0) {
                y2 -= 2;
            }

            g.drawLine(0, 0, 0, y2);
        }

    }

    /**
     * <p>[概 要] 矩形の上側に斜影カラーの線をペイントします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param g ペイントのグラフィックス
     * @param width ペイントされたボーダの幅
     */
    private void paintTopShadowLine(Graphics g, int width) {

        if ((borderSide & TOP) != 0) {
            int x2 = width;

            if ((borderSide & RIGHT) != 0) {
                x2 -= 2;
            }

            g.drawLine(0, 0, x2, 0);
        }

    }

    /**
     * <p>[概 要] 矩形の下側に斜影カラーの線をペイントします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param g ペイントのグラフィックス
     * @param width ペイントされたボーダの幅
     * @param height ペイントされたボーダの高さ
     */
    private void paintBottomShadowLine(Graphics g, int width, int height) {

        if ((borderSide & BOTTOM) != 0) {
            int x2 = width;

            if ((borderSide & RIGHT) != 0) {
                x2 -= 2;
            }

            int y = height - 2;

            g.drawLine(0, y, x2, y);
        }

    }

    /**
     * <p>[概 要] 矩形の右側に斜影カラーの線をペイントします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param g ペイントのグラフィックス
     * @param width ペイントされたボーダの幅
     * @param height ペイントされたボーダの高さ
     */
    private void paintRightShadowLine(Graphics g, int width, int height) {

        if ((borderSide & RIGHT) != 0) {
            int y2 = height;
     
            if ((borderSide & BOTTOM) != 0) {
                y2 -= 2;
            }

            int x = width - 2;

            g.drawLine(x, 0, x, y2);
        }

    }

    /**
     * <p>[概 要] 矩形の左側にハイライトカラーの線をペイントします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param g ペイントのグラフィックス
     * @param height ペイントされたボーダの高さ
     */
    private void paintLeftHighlightLine(Graphics g, int height) {

        if ((borderSide & LEFT) != 0) {
            int y2 = height;
            
            if ((borderSide & BOTTOM) != 0) {
                y2 -= 3;
            }

            g.drawLine(1, 1, 1, y2);
        }

    }

    /**
     * <p>[概 要] 矩形の上側にハイライトカラーの線をペイントします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param g ペイントのグラフィックス
     * @param width ペイントされたボーダの幅
     */
    private void paintTopHighlightLine(Graphics g, int width) {

        if ((borderSide & TOP) != 0) {
            int x2 = width;

            if ((borderSide & RIGHT) != 0) {
                x2 -= 3;
            }

            g.drawLine(1, 1, x2, 1);
        }

    }

    /**
     * <p>[概 要] 矩形の下側にハイライトカラーの線をペイントします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param g ペイントのグラフィックス
     * @param width ペイントされたボーダの幅
     * @param height ペイントされたボーダの高さ
     */
    private void paintBottomHightlightLine(Graphics g, int width, int height) {

        if ((borderSide & BOTTOM) != 0) {
            int x2 = width;

            if ((borderSide & RIGHT) != 0) {
                x2 -= 1;
            }

            int y = height - 1;

            g.drawLine(0, y, x2, y);
        }

    }

    /**
     * <p>[概 要] 矩形の右側にハイライトカラーの線をペイントします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param g ペイントのグラフィックス
     * @param width ペイントされたボーダの幅
     * @param height ペイントされたボーダの高さ
     */
    private void paintRightHighlightLine(Graphics g, int width, int height) {

        if ((borderSide & RIGHT) != 0) {
            int y2 = height;
     
            if ((borderSide & BOTTOM) != 0) {
                y2 -= 1;
            }

            int x = width - 1;

            g.drawLine(x, 0, x, y2);
        }

    }

}

/*
 * $Log: SideLoweredEtchedBorder.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
