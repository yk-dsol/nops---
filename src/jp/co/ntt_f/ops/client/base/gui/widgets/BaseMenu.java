package jp.co.ntt_f.ops.client.base.gui.widgets;

import javax.swing.JMenu;
//III-V1-4 追加行
import jp.co.ntt_f.ops.client.base.util.FontFactory;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;


/**
 * <p>[概 要] 汎用メニューです。</p>
 * <p>[詳 細] 追加するメニュー項目は BaseMenu または BaseMenuItem を使用する必要があります。</p>
 * <p>[備 考] このクラスは BasePopupMenu のメニュー項目に追加されます。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8</p>
 * <p>[履 歴] 2017/07/07 III-V1-4 対応。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 鎌田 佳代子
 * @author 2017/07/06 田頭 翼 III-V1-4 変更
 * @see BaseMenuItem
 */
public class BaseMenu extends JMenu {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BaseMenu.java,v 1.3 2017/07/06 09:42:29 t.tagashira Exp $";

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
    public BaseMenu() {
        super();
        setSize(DEFAULT_WIDTH, DEFAULT_HEIGHT);
        setBackground(BaseColorConstants.BACK_WIDGETS);
        setForeground(BaseColorConstants.FORE_WIDGETS);
        // III-V1-4 追加行
        setFont(FontFactory.getDefaultPlainFont());
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param text メニュー名
     */
    public BaseMenu(String text) {
        super(text);
        setSize(DEFAULT_WIDTH, DEFAULT_HEIGHT);
        setBackground(BaseColorConstants.BACK_WIDGETS);
        setForeground(BaseColorConstants.FORE_WIDGETS);
        // III-V1-4 追加行
        setFont(FontFactory.getDefaultPlainFont());
    }

}


/*
 * $Log: BaseMenu.java,v $
 * Revision 1.3  2017/07/06 09:42:29  t.tagashira
 * メニューの文字サイズ修正
 *
 */