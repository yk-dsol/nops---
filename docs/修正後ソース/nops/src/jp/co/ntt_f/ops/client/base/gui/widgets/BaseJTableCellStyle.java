package jp.co.ntt_f.ops.client.base.gui.widgets;

import java.awt.Color;
import java.awt.Font;

import javax.swing.JLabel;
import javax.swing.UIManager;

/**
 * <p>[概 要] 汎用テーブルセルスタイルです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考]
 * <pre>    super.font = new Font("Dialog", 0, 12);</pre>
 * を
 * <pre>    super.font = (Font) UIManager.get("Table.font"); </pre>
 * の値に設定しています。
 * セルスタイルに UI の概念がなかったので UIManager より Font を取得するよう拡張したクラスです。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8.0</p>
 * <p>Copyright(c) 2024 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 鈴木 蒼也
 * @see jp.co.ntt_f.ops.client.base.control.ClientUIInitFin
 */
public class BaseJTableCellStyle {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";
    
    // JTable対応で追加開始
    /**
     * フォント
     */
    private Font font;
    
    /**
     * 文字色
     */
    private Color foreground;
    
    /**
     * 枠線
     */
    private MyBevelBorder border;
    
    /**
     * 背景色
     */
    private Color background;
    
    /**
     * 文字の水平位置
     */
    private int horizontalAlignment;
    
    /**
     * 文字の垂直位置
     */
    private int verticalAlignment;
    // 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BaseJTableCellStyle() {

        init();
    }

    /**
     * <p>[概 要] 初期設定を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void init() {

        // JTable対応で追加開始
        font = (Font) UIManager.get("Table.font");
        foreground = null;
        border = null;
        background = null;
        horizontalAlignment = JLabel.LEFT;
        verticalAlignment = JLabel.TOP;
        // 追加終了
    }

    // JTable対応で追加開始
    public Font getFont() {
        return font;
    }

    public void setFont(Font font) {
        this.font = font;
    }

    public MyBevelBorder getBorder() {
        return border;
    }

    public void setBorder(MyBevelBorder border) {
        this.border = border;
    }

    public int getHorizontalAlignment() {
        return horizontalAlignment;
    }

    public void setHorizontalAlignment(int horizontalAlignment) {
        this.horizontalAlignment = horizontalAlignment;
    }

    public int getVerticalAlignment() {
        return verticalAlignment;
    }

    public void setVerticalAlignment(int verticalAlignment) {
        this.verticalAlignment = verticalAlignment;
    }

    public Color getForeground() {
        return foreground;
    }

    public void setForeground(Color foreground) {
        this.foreground = foreground;
    }

    public Color getBackground() {
        return background;
    }

    public void setBackground(Color background) {
        this.background = background;
    }
    
    public void setEditable(boolean editable) {
        
    }
    // 追加終了
}

/*
 * $Log$
 */