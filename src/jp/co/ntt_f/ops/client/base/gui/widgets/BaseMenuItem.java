package jp.co.ntt_f.ops.client.base.gui.widgets;

import javax.swing.JMenuItem;
// III-V1-4 追加行
import jp.co.ntt_f.ops.client.base.util.FontFactory;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;


/**
 * <p>[概 要] 汎用メニューアイテムです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] このクラスは BaseFilterPopupMenu, BasePopupMenu, BaseMenu のメニュー項目に追加されます。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8</p>
 * <p>[履 歴] 2017/07/07 III-V1-4 対応。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 鎌田 佳代子
 * @author 2017/07/06 田頭 翼 III-V1-4 変更
 * @see BaseFilterPopupMenu
 * @see BasePopupMenu
 * @see BaseMenu
 */
public class BaseMenuItem extends JMenuItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BaseMenuItem.java,v 1.2 2017/07/06 08:15:43 t.tagashira Exp $";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BaseMenuItem() {
        super();
        setBackground(BaseColorConstants.BACK_WIDGETS);
        setForeground(BaseColorConstants.FORE_WIDGETS);
        // III-V1-4 追加行
        setFont(FontFactory.getDefaultPlainFont());
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param text メニューアイテム名
     */
    public BaseMenuItem(String text) {
        super(text);
        setBackground(BaseColorConstants.BACK_WIDGETS);
        setForeground(BaseColorConstants.FORE_WIDGETS);
        // III-V1-4 追加行
        setFont(FontFactory.getDefaultPlainFont());
    }

}


/*
 * $Log: BaseMenuItem.java,v $
 * Revision 1.2  2017/07/06 08:15:43  t.tagashira
 * メニューの文字サイズ修正
 *
 */