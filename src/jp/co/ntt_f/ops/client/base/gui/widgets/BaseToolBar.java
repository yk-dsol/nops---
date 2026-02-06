package jp.co.ntt_f.ops.client.base.gui.widgets;

import javax.swing.JToolBar;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;


/**
 * <p>[概 要] 汎用ツールバーです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] 2006/12/26 v2_2-02 新規。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/12/26 方頴慧 初版
 */
public class BaseToolBar extends JToolBar {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BaseToolBar.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BaseToolBar() {
        super();
        setBackground(BaseColorConstants.BACK_WIDGETS);
    }

}


/*
 * $Log: BaseToolBar.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 * Revision 1.1  2007/01/16 10:33:33  k-hou
 * CD Complete
 *
 */