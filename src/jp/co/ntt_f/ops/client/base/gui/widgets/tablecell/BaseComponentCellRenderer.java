package jp.co.ntt_f.ops.client.base.gui.widgets.tablecell;

import java.awt.Component;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import com.klg.jclass.cell.JCCellInfo;
import com.klg.jclass.cell.JCComponentCellRenderer;

/**
 * <p>[概 要] 汎用コンポーネントベースセルレンダラです。</p>
 * <p>[詳 細] このパネルにセルの値のコンポネント（ <code>java.awt.Component</code> ）を
 *            追加し（ <code>#add(Component)</code> ）
 *            コンポネント構造をそのままにレンダリングを行います。
 *            ただし、セルの値のコンポネントに setLocation(int, int) に
 *            よってこのパネルへの配置位置を指定することはできません。
 *            常に水平位置、垂直位置は強制的にこのパネルのセンター位置へ表示になります。
 *            これは、このパネルのレイアウトマネージャが常に <code>jp.co.ntt_f.ops.client.base.gui.widgets.tablecell.BaseCellLayout</code>
 *            により定めているからです。
 * </p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, JClass 6.3</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public class BaseComponentCellRenderer extends BasePanel implements
    JCComponentCellRenderer {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BaseComponentCellRenderer.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BaseComponentCellRenderer() {

        super.setOpaque(true);
        super.setLayout(new BaseCellLayout());
    }

    /**
     * <p>[概 要] セルのレンダリング成分を返すメソッドです。</p>
     * <p>[詳 細] コンテナは、セルの中に絵を描くのにゴム印としてコンポーネントを使用します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param info セル特性の情報
     * @param o セルの値
     * @param selection セルが選択されるかどうかを示す論理演算子 true なら選択 false なら未選択
     * @return Swing の部品と JClass の部品を含む軽量のコンポーネント
     */
    public Component getRendererComponent(JCCellInfo info, Object o,
        boolean selection) {

        if (o != null && o instanceof Component) {

            Component component = (Component) o;

            if (component.getParent() == null) {
                super.add(component);
            } else if (component.getParent() != this) {
                if (!(component.getParent() instanceof BaseComponentCellEditor)
                    || !component.getParent().isVisible()) {
                    component.getParent().remove(component);
                    super.add(component);
                }
            }
        }
        if (info != null) {
            if (selection) {
                super.setBackground(info.getSelectedBackground());
                super.setForeground(info.getSelectedForeground());
            } else {
                super.setBackground(info.getBackground());
                super.setForeground(info.getForeground());
            }
        }

        return this;
    }
}

/*
 * $Log: BaseComponentCellRenderer.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */