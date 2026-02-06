package jp.co.ntt_f.ops.client.base.gui.widgets;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Rectangle;

import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;

/**
 * <p>[概 要] 汎用アイコンボタンです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2008/01/16 v3_2-35 新規</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author　2008/01/16 胡　佳平
 */
public class BaseIconButton extends JButton {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BaseIconButton.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デフォルトの幅です。
     */
    private static final int DEFAULT_WIDTH = 60;

    /**
     * デフォルトの高さです。
     */
    private static final int DEFAULT_HEIGHT = 60;
    /**
     * アイコン部分です。
     */
    private JLabel iconLabel = null;
    /**
     * 文字部分です。
     */
    private JLabel textLabel = null;
    /**
     * enable時アイコンです。
     */
    private Icon enableIcon = null;
    /**
     * disable時アイコンです。
     */
    private Icon disableIcon = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BaseIconButton() {
        super();
        super.setSize(DEFAULT_WIDTH, DEFAULT_HEIGHT);
        super.setBackground(BaseColorConstants.BACK_WIDGETS);
        super.setForeground(BaseColorConstants.FORE_WIDGETS);
        super.setLayout(null);
        iconLabel = new JLabel();
        iconLabel.setBackground(BaseColorConstants.BACK_WIDGETS);
        iconLabel.setForeground(BaseColorConstants.FORE_WIDGETS);
        iconLabel.setBounds(18, 10, 24, 24);
        iconLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(iconLabel, null);
        textLabel = new JLabel();
        textLabel.setBackground(BaseColorConstants.BACK_WIDGETS);
        textLabel.setForeground(BaseColorConstants.FORE_WIDGETS);
        textLabel.setBounds(5, 35, 50, 15);
        add(textLabel, null);
        textLabel.setFont(new Font("ＭＳ ゴシック", Font.PLAIN, 10));
        textLabel.setHorizontalAlignment(SwingConstants.CENTER);
    }
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param text ボタン名
     */
    public BaseIconButton(String text) {
        this();
        setText(text);
    }
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param text ボタン名
     * @param icon アイコン
     */
    public BaseIconButton(String text, Icon icon) {
        this();
        setText(text);
        enableIcon = icon;
        disableIcon = icon;
        setIcon(icon);
    }
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param text ボタン名
     * @param iconURL アイコンのＵＲＬ
     */
    public BaseIconButton(String text, String iconURL) {
        this();
        setText(text);
        enableIcon = new ImageIcon(iconURL);
        disableIcon = new ImageIcon(iconURL);
        setIcon(iconURL);
    }
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param text ボタン名
     * @param enableIcon enable時のアイコン
     * @param disableIcon disable時のアイコン
     */
    public BaseIconButton(String text, Icon enableIcon, Icon disableIcon) {
        this();
        setText(text);
        this.enableIcon = enableIcon;
        this.disableIcon = disableIcon;
        setIcon(enableIcon);
    }
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param text ボタン名
     * @param enableIconURL enable時のアイコン
     * @param disableIconURL disable時のアイコン
     */
    public BaseIconButton(String text, String enableIconURL, String disableIconURL) {
        this();
        setText(text);
        this.enableIcon = new ImageIcon(enableIconURL);
        this.disableIcon = new ImageIcon(disableIconURL);
        setIcon(enableIconURL);
    }
    /**
     * <p>[概 要] ボタンのアイコンを設定する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param text ボタン名
     */
    public void setText(String text) {
        textLabel.setText(text);
    }
    /**
     * <p>[概 要] ボタンのアイコンを設定する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param icon  アイコン
     */
    public void setIcon(Icon icon) {
        iconLabel.setIcon(icon);
    }
    /**
     * <p>[概 要] ボタンのアイコンを設定する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param iconURL  アイコンのＵＲＬ
     */
    public void setIcon(String iconURL) {
        iconLabel.setIcon(new ImageIcon(iconURL));
    }
    /**
     * <p>[概 要] ボタンのアイコンを設定する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param icon  アイコン
     */
    public void setEnableIcon(Icon icon) {
        enableIcon = icon;
    }
    /**
     * <p>[概 要] ボタンのアイコンを設定する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param iconURL  アイコンのＵＲＬ
     */
    public void setEnableIcon(String iconURL) {
        enableIcon = new ImageIcon(iconURL);
    }
    /**
     * <p>[概 要] ボタンのアイコンを設定する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param icon  アイコン
     */
    public void setDisableIcon(Icon icon) {
        disableIcon = icon;
    }
    /**
     * <p>[概 要] ボタンのアイコンを設定する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param iconURL  アイコンのＵＲＬ
     */
    public void setDisableIcon(String iconURL) {
        disableIcon = new ImageIcon(iconURL);
    }
    /**
     * <p>[概 要] size修正不可を設定。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param width the new width of this component in pixels
     * @param height the new height of this component in pixels
     */
   public void setSize(int width, int height) {
       super.setSize(DEFAULT_WIDTH, DEFAULT_HEIGHT);
   }
    /**
     * <p>[概 要] size修正不可を設定。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param d  szie
     */
    public void setSize(Dimension d) {
        super.setSize(DEFAULT_WIDTH, DEFAULT_HEIGHT);
    }
    /**
     * <p>[概 要] size修正不可を設定。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param x the new <i>x</i>-coordinate of this component
     * @param y the new <i>y</i>-coordinate of this component
     * @param width the new <code>width</code> of this component
     * @param height the new <code>height</code> of this
     */
    public void setBounds(int x, int y, int width, int height) {
        super.setBounds(x, y, DEFAULT_WIDTH, DEFAULT_HEIGHT);
    }
    /**
     * <p>[概 要] size修正不可を設定。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param r the new bounding rectangle for this component
     */
    public void setBounds(Rectangle r) {
        super.setBounds(r.x, r.y, DEFAULT_WIDTH, DEFAULT_HEIGHT);
    }
    /**
     * <p>[概 要] ボタンを選択可能状態を設定。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param enabled 選択可能状態
     */
    public void setEnabled(boolean enabled) {
        boolean oldEnabled = isEnabled();
        super.setEnabled(enabled);
        if (enabled) {
            textLabel.setForeground(BaseColorConstants.FORE_WIDGETS);
            setIcon(enableIcon);
        } else {
            textLabel.setForeground(Color.GRAY);
            setIcon(disableIcon);
        }
        if (enabled != oldEnabled) {
            repaint();
        }
    }
}
