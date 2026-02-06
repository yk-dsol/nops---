package jp.co.ntt_f.ops.client.common.constants;

import javax.swing.ImageIcon;

import jp.co.ntt_f.ops.client.base.util.ClientUtil;

/**
 * <p>[概 要] アイコンを定義するクラスです。</p>
 * <p>[詳 細] 制御機能の各画面で使用するアイコンを定義します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/11/01 v3_2-365 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/11/01 原口 雅則 初版
 */
public final class ImageIconConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ImageIconConstants.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 特異情報有りアイコン(24x24 pixel)を表します。
     */
    public static final ImageIcon IMAGE_TOKUI_L =
        new ImageIcon(ClientCommonPathConstants.IMAGE_PATH
                + ClientUtil.FILE_SEPARATOR
                + "tokui_mark_l.gif");

    /**
     * 特異情報有りアイコン(18x18 pixel)を表します。
     */
    public static final ImageIcon IMAGE_TOKUI_S =
        new ImageIcon(ClientCommonPathConstants.IMAGE_PATH
                + ClientUtil.FILE_SEPARATOR
                + "tokui_mark_s.gif");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private ImageIconConstants() {
    }
}

/*
 * $Log: ImageIconConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
