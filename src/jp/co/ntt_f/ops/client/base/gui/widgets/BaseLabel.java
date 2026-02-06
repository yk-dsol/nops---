package jp.co.ntt_f.ops.client.base.gui.widgets;

import javax.swing.JLabel;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;


/**
 * <p>[概 要] 汎用ラベルです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 */
public class BaseLabel extends JLabel {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BaseLabel.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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
    public BaseLabel() {
        super();
        setSize(DEFAULT_WIDTH, DEFAULT_HEIGHT);
        setBackground(BaseColorConstants.BACK_WIDGETS);
        setForeground(BaseColorConstants.FORE_WIDGETS);
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param text ラベル名
     */
    public BaseLabel(String text) {
        super(text);
        setSize(DEFAULT_WIDTH, DEFAULT_HEIGHT);
        setBackground(BaseColorConstants.BACK_WIDGETS);
        setForeground(BaseColorConstants.FORE_WIDGETS);
    }

}


/*
 * $Log: BaseLabel.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */