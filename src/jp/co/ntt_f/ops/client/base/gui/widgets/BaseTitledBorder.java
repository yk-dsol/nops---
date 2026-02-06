package jp.co.ntt_f.ops.client.base.gui.widgets;

import java.awt.Color;
import javax.swing.border.EtchedBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;


/**
 * <p>[概 要] 汎用タイトルボーダーです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 */
public class BaseTitledBorder extends TitledBorder {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BaseTitledBorder.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTitle タイトル
     */
    public BaseTitledBorder(String newTitle) {
        super(new EtchedBorder(EtchedBorder.LOWERED),
                newTitle,
                TitledBorder.LEFT,
                TitledBorder.TOP);

        setTitleColor(BaseColorConstants.FORE_WIDGETS);
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTitle タイトル
     * @param borderColor ボーダー色
     */
    public BaseTitledBorder(String newTitle, Color borderColor) {
        super(new LineBorder(borderColor),
                newTitle,
                TitledBorder.LEFT,
                TitledBorder.TOP);

        setTitleColor(BaseColorConstants.FORE_WIDGETS);
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTitle タイトル
     * @param borderColor ボーダー色
     * @param thickness ボーダー太さ
     */
    public BaseTitledBorder(String newTitle, Color borderColor, int thickness) {
        super(new LineBorder(borderColor, thickness),
                newTitle,
                TitledBorder.LEFT,
                TitledBorder.TOP);

        setTitleColor(BaseColorConstants.FORE_WIDGETS);
    }

}


/*
 * $Log: BaseTitledBorder.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */