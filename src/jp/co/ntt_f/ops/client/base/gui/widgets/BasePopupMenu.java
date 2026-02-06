package jp.co.ntt_f.ops.client.base.gui.widgets;

// CWK2-0195SI4,CWK2-0200SI4 追加行
import java.awt.Component;
import javax.swing.JPopupMenu;
// CWK2-0195SI4,CWK2-0200SI4 追加行
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;


/**
 * <p>[概 要] 汎用ポップアップメニューです。</p>
 * <p>[詳 細] 追加するメニュー項目は BaseMenu または BaseMenuItem を使用する必要があります。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/25 CWK2-0195SI4,CWK2-0200SI4 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 * @author 2006/04/25 西村 正英 CWK2-0195SI4,CWK2-0200SI4 対応
 * @see BaseMenu
 * @see BaseMenuItem
 */
public class BasePopupMenu extends JPopupMenu {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BasePopupMenu.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デフォルトの幅です。
     */
    private static final int DEFAULT_WIDTH = 130;

    /**
     * デフォルトの高さです。
     */
    private static final int DEFAULT_HEIGHT = 25;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BasePopupMenu() {
        super();
        setSize(DEFAULT_WIDTH, DEFAULT_HEIGHT);
        setBackground(BaseColorConstants.BACK_WIDGETS);
        setForeground(BaseColorConstants.FORE_WIDGETS);
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param text ポップアップメニュー名
     */
    public BasePopupMenu(String text) {
        super(text);
        setSize(DEFAULT_WIDTH, DEFAULT_HEIGHT);
        setBackground(BaseColorConstants.BACK_WIDGETS);
        setForeground(BaseColorConstants.FORE_WIDGETS);
    }


    /**
     * <p>[概 要] 呼び出しコンポーネント内の x、y 座標で指定された位置に、ポップアップメニューを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0195SI4,CWK2-0200SI4 対応により追加。</p>
     * @param invoker ポップアップメニューが表示されるコンポーネント
     * @param x ポップアップメニューを表示する呼び出しコンポーネントの x 座標
     * @param y ポップアップメニューを表示する呼び出しコンポーネントの y 座標
     */
    public void show(Component invoker, int x, int y) {

        AbstractFrame frame = null;

        if (invoker instanceof AbstractFrame) {
            frame = (AbstractFrame)invoker;
        } else {
            Component component = invoker.getParent();

            while ((component != null) && (frame == null)) {
                if (component instanceof AbstractFrame) {
                    frame = (AbstractFrame)component;
                } else {
                    component = component.getParent();
                }
            }
        }

        if (frame != null) {
            frame.setPopupMenu(this);
        }

        super.show(invoker, x, y);
    }
}


/*
 * $Log: BasePopupMenu.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */