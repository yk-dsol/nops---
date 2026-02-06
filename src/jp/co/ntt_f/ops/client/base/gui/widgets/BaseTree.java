package jp.co.ntt_f.ops.client.base.gui.widgets;

import javax.swing.JTree;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeCellRenderer;
import javax.swing.tree.DefaultTreeModel;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;


/**
 * <p>[概 要] 汎用ツリーです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 */
public class BaseTree extends JTree {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BaseTree.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デフォルトの幅です。
     */
    private static final int DEFAULT_WIDTH = 250;

    /**
     * デフォルトの高さです。
     */
    private static final int DEFAULT_HEIGHT = 300;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param root ルート
     */
    public BaseTree(DefaultMutableTreeNode root) {
        super();

        setSize(DEFAULT_WIDTH, DEFAULT_HEIGHT);
        setBackground(BaseColorConstants.BACK_TABLE_CELL);
        setForeground(BaseColorConstants.FORE_WIDGETS);

        DefaultTreeModel model = new DefaultTreeModel(root);
        setModel(model);
        setRootVisible(false);

        DefaultTreeCellRenderer renderer = new DefaultTreeCellRenderer();
        renderer.setBackgroundSelectionColor(BaseColorConstants.FORE_WIDGETS);
        renderer.setBackgroundNonSelectionColor(BaseColorConstants.BACK_TABLE_CELL);
        renderer.setBackground(BaseColorConstants.BACK_TABLE_CELL);
        renderer.setForeground(BaseColorConstants.FORE_WIDGETS);

        setCellRenderer(renderer);
    }

}


/*
 * $Log: BaseTree.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */