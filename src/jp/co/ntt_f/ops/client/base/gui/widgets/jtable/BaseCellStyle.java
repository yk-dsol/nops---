package jp.co.ntt_f.ops.client.base.gui.widgets.jtable;

import java.awt.Font;
import javax.swing.UIManager;
//IV-V1-2-1変更開始
//import com.klg.jclass.table.CellStyleModel;
//import com.klg.jclass.table.JCCellStyle;
import java.awt.Color;
import javax.swing.JLabel;
//IV-V1-2-1変更終了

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
 * <p>[環 境] JDK 21.0.8</p>
 * <p>[履 歴] 2026/02/10 IV-V1-2-1 変更
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 福井 紀隆
 * @author 2026/02/10 松山勝彦 IV-V1-2-1 変更
 * @see jp.co.ntt_f.ops.client.base.control.ClientUIInitFin
 */
public class BaseCellStyle {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BaseCellStyle.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    //IV-V1-2-1追加開始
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
     * 背景色を変更する際に元の色を保存しておくための変数
     */
    private Color orgBackground;
    
    /**
     * 文字の水平位置
     */
    private int horizontalAlignment;
    
    /**
     * 文字の垂直位置
     */
    private int verticalAlignment;
    //IV-V1-2-1追加終了
    //IV-V1-2-1変更開始
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    //public BaseCellStyle() {

        //super();
        //init();
    //}
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cellStyleModel セルスタイルモデル
     */
    //protected BaseCellStyle(CellStyleModel cellStyleModel) {

        //super(cellStyleModel);
        //init();
    //}
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BaseCellStyle() {

        init();
    }
    //IV-V1-2-1変更終了

    /**
     * <p>[概 要] 初期設定を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void init() {
        //IV-V1-2-1変更開始
        //super.font = (Font) UIManager.get("Table.font");
        //super.setBackground(null);
        //super.setForeground(null);
        //super.setEditable(false);
        //super.setCellBorder(null);
        font = (Font) UIManager.get("Table.font");
        foreground = null;
        border = null;
        background = null;
        orgBackground = null;
        horizontalAlignment = JLabel.LEFT;
        verticalAlignment = JLabel.TOP;
        //IV-V1-2-1変更終了
    }

    //IV-V1-2-1追加開始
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
    
    public Color getOrgBackground() {
        return orgBackground;
    }

    public void setOrgBackground(Color orgBackground) {
        this.orgBackground = orgBackground;
    }
    
    public void setEditable(boolean editable) {
        
    }
    //IV-V1-2-1 追加終了
}

/*
 * $Log: BaseCellStyle.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */