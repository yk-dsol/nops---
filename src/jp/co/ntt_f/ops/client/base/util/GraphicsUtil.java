package jp.co.ntt_f.ops.client.base.util;

import java.awt.Dimension;
import java.awt.GraphicsConfiguration;
import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;
import java.awt.Insets;
import java.awt.Rectangle;
import java.awt.Toolkit;

import jp.co.ntt_f.ops.client.support.general.menuindicator.menuindicator.MenuIndicatorCL;

/**
 * <p>[概 要] グラフィックス関連のユーティリティメソッドコレクションです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/12/25 v2_2-52 追加
 * 　　　　　　2026/04/07 IV-V1-2-1 変更</p>
 * <p>Copyright(c) 2006,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/12/25 重井 真 v2_2-52 追加
 * @author 2026/04/07 金 スヒョン IV-V1-2-1 変更
 */
public final class GraphicsUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GraphicsUtil.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 画面の最小幅です。
     */
    public static final int MIN_FRAME_WIDTH = 123;

    /**
     * 画面の最小高さです。
     */
    public static final int MIN_FRAME_HEIGHT = 34;

    // IV-V1-2-1 追加開始
    /**
     * JAVA8とJAVA21の表示差異を補正するウィンドウ余白（右）です。
     */
    public static final int WINDOW_MARGIN_RIGHT = 5;

    /**
     * JAVA8とJAVA21の表示差異を補正するウィンドウ余白（左）です。
     */
    public static final int WINDOW_MARGIN_LEFT = 5;

    /**
     * JAVA8とJAVA21の表示差異を補正するウィンドウ余白（上）です。
     */
    public static final int WINDOW_MARGIN_TOP = 5;

    /**
     * JAVA8とJAVA21の表示差異を補正するウィンドウ余白（下）です。
     */
    public static final int WINDOW_MARGIN_BOTTOM = 5;
    // IV-V1-2-1 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private GraphicsUtil() {
    }

    /**
     * <p>[概 要] デスクトップ描画領域に関する情報を返します。</p>
     * <p>[詳 細] 以下の仕様で求めたデスクトップ描画領域に関する情報を返します。</p>
     * <ol type="1">
     * <li>最小 X 座標 - スクリーン左側のインセット</li>
     * <li>最大 X 座標 - スクリーンサイズの幅からスクリーン右側のインセットを除いた値</li>
     * <li>最小 Y 座標 - メニュー・インジケータの画面高さ</li>
     * <li>最大 Y 座標 - スクリーンサイズの高さからスクリーン下側のインセットを除いた値</li>
     * <li>幅 - スクリーンサイズの幅からスクリーン左右のインセットを除いた値</li>
     * <li>高さ - スクリーンサイズの高さからメニュー・インジケータの画面高さと
     *            スクリーン下側のインセットを除いた値</li>
     * <li>画面の最小幅 - 123 ピクセル</li>
     * <li>画面の最大幅 - スクリーンサイズの幅</li>
     * <li>画面の最小高さ - 34 ピクセル</li>
     * <li>画面の最大高さ - スクリーンサイズの高さからメニュー・インジケータの
     *                      画面高さを除いた値</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * @return デスクトップ描画領域に関する情報を格納したオブジェクト
     */
    public static ScreenInfo getScreenInfo() {

        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        GraphicsDevice gd = ge.getDefaultScreenDevice();

        return getScreenInfo(gd.getDefaultConfiguration());

    }

    /**
     * <p>[概 要] デスクトップ描画領域に関する情報を返します。</p>
     * <p>[詳 細] 以下の仕様で求めたデスクトップ描画領域に関する情報を返します。</p>
     * <ol type="1">
     * <li>最小 X 座標 - スクリーン左側のインセット</li>
     * <li>最大 X 座標 - スクリーンサイズの幅からスクリーン右側のインセットを除いた値</li>
     * <li>最小 Y 座標 - メニュー・インジケータの画面高さ</li>
     * <li>最大 Y 座標 - スクリーンサイズの高さからスクリーン下側のインセットを除いた値</li>
     * <li>幅 - スクリーンサイズの幅からスクリーン左右のインセットを除いた値</li>
     * <li>高さ - スクリーンサイズの高さからメニュー・インジケータの画面高さと
     *            スクリーン下側のインセットを除いた値</li>
     * <li>画面の最小幅 - 123 ピクセル</li>
     * <li>画面の最大幅 - スクリーンサイズの幅</li>
     * <li>画面の最小高さ - 34 ピクセル</li>
     * <li>画面の最大高さ - スクリーンサイズの高さからメニュー・インジケータの
     *                      画面高さを除いた値</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * @param gc GraphicsConfiguration オブジェクト
     * @return デスクトップ描画領域に関する情報を格納したオブジェクト
     */
    public static ScreenInfo getScreenInfo(GraphicsConfiguration gc) {

        Toolkit tk = Toolkit.getDefaultToolkit();
        Dimension screenSize = tk.getScreenSize();
        Insets screenInsets = tk.getScreenInsets(gc);

        MenuIndicatorCL menu = MenuIndicatorCL.getInstance();
        int menuHeight = menu.getHeight();

        int minX = screenInsets.left;
        int maxX = screenSize.width - screenInsets.right;
        int minY = menuHeight;
        int maxY = screenSize.height - screenInsets.bottom;
        int width = screenSize.width - (screenInsets.left + screenInsets.right);
        int height = screenSize.height - (menu.getHeight() + screenInsets.bottom);
        int maxFrameWidth = screenSize.width;
        int maxFrameHeight = screenSize.height - menuHeight;

        return new ScreenInfo(minX, maxX, minY, maxY, width, height, maxFrameWidth, maxFrameHeight);

    }

    /**
     * <p>[概 要] デスクトップ描画領域を示す矩形を返します。</p>
     * <p>[詳 細] 以下の仕様で求めたデスクトップ描画領域を示す矩形を返します。</p>
     * <ol type="1">
     * <li>X 座標 - スクリーン左側のインセット</li>
     * <li>Y 座標 - メニュー・インジケータの画面高さ</li>
     * <li>幅 - スクリーンサイズの幅からスクリーン左右のインセットを除いた値</li>
     * <li>高さ - スクリーンサイズの高さからメニュー・インジケータの画面高さと
     *            スクリーン下側のインセットを除いた値</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * @param gc GraphicsConfiguration オブジェクト
     * @return デスクトップ描画領域を示す Rectangle オブジェクト
     */
    public static Rectangle getScreenRectangle(GraphicsConfiguration gc) {

        ScreenInfo si = getScreenInfo(gc);

        Rectangle r = new Rectangle();
        r.x = si.getMinX();
        r.y = si.getMinY();
        r.width = si.getWidth();
        r.height = si.getHeight();

        return r;

    }

    /**
     * <p>[概 要] デスクトップ描画領域に関する情報を格納します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
     *            外部での同期は必要ありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>[履 歴] 2007/01/09 v2_2-52 追加</p>
     * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 2007/01/09 重井 真 v2_2-52 追加
     */
    public static final class ScreenInfo {

        /**
         * デスクトップ描画領域の最小 X 座標です。
         */
        private final int minX;

        /**
         * デスクトップ描画領域の最大 X 座標です。
         */
        private final int maxX;

        /**
         * デスクトップ描画領域の最小 Y 座標です。
         */
        private final int minY;

        /**
         * デスクトップ描画領域の最大 Y 座標です。
         */
        private final int maxY;

        /**
         * デスクトップ描画領域の幅です。
         */
        private final int width;

        /**
         * デスクトップ描画領域の高さです。
         */
        private final int height;

        /**
         * 画面の最大幅です。
         */
        private final int maxFrameWidth;

        /**
         * 画面の最大高さです。
         */
        private final int maxFrameHeight;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
         * @param newMinX デスクトップ描画領域の最小 X 座標
         * @param newMaxX デスクトップ描画領域の最大 X 座標
         * @param newMinY デスクトップ描画領域の最小 Y 座標
         * @param newMaxY デスクトップ描画領域の最大 Y 座標
         * @param newWidth デスクトップ描画領域の幅
         * @param newHeight デスクトップ描画領域の高さ
         * @param newMaxFrameWidth 画面の最大幅
         * @param newMaxFrameHeight 画面の最大高さ
         */
        private ScreenInfo(
            int newMinX,
            int newMaxX,
            int newMinY,
            int newMaxY,
            int newWidth,
            int newHeight,
            int newMaxFrameWidth,
            int newMaxFrameHeight
        ) {

            minX = newMinX;
            maxX = newMaxX;
            minY = newMinY;
            maxY = newMaxY;
            width = newWidth;
            height = newHeight;
            maxFrameWidth = newMaxFrameWidth;
            maxFrameHeight = newMaxFrameHeight;

        }

        /**
         * <p>[概 要] デスクトップ描画領域の最小 X 座標を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return デスクトップ描画領域の最小 X 座標
         */
        public int getMinX() {
            return minX;
        }

        /**
         * <p>[概 要] デスクトップ描画領域の最大 X 座標を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return デスクトップ描画領域の最大 X 座標
         */
        public int getMaxX() {
            return maxX;
        }

        /**
         * <p>[概 要] デスクトップ描画領域の最小 Y 座標を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return デスクトップ描画領域の最小 Y 座標
         */
        public int getMinY() {
            return minY;
        }

        /**
         * <p>[概 要] デスクトップ描画領域の最大 Y 座標を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return デスクトップ描画領域の最大 Y 座標
         */
        public int getMaxY() {
            return maxY;
        }

        /**
         * <p>[概 要] デスクトップ描画領域の幅を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return デスクトップ描画領域の幅
         */
        public int getWidth() {
            return width;
        }

        /**
         * <p>[概 要] デスクトップ描画領域の高さを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return デスクトップ描画領域の高さ
         */
        public int getHeight() {
            return height;
        }

        /**
         * <p>[概 要] 画面の最小幅を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 画面の最小幅
         */
        public int getMinFrameWidth() {
            return MIN_FRAME_WIDTH;
        }

        /**
         * <p>[概 要] 画面の最大幅を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 画面の最大幅
         */
        public int getMaxFrameWidth() {
            return maxFrameWidth;
        }

        /**
         * <p>[概 要] 画面の最小高さを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 画面の最小高さ
         */
        public int getMinFrameHeight() {
            return MIN_FRAME_HEIGHT;
        }

        /**
         * <p>[概 要] 画面の最大高さを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 画面の最大高さ
         */
        public int getMaxFrameHeight() {
            return maxFrameHeight;
        }

    }

}

/*
 * $Log: GraphicsUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
