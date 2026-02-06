
package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 特異情報に関するフラグの定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変－このクラスのインスタンスは定数として扱えます。
 *            外部での同期の必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/12/18 v3_2-365 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/18  山田 直樹 初版
 */
public final class TokuiFlgConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TokuiFlgConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 特異情報無しを示す定数です。
     */
    public static final int FLG_OFF = 0;

    /**
     * 特異情報有りを示す定数です。
     */
    public static final int FLG_ON = 1;

    /**
     * 特異情報の括り付け単位が県域であることを示す定数です。
     */
    public static final int TOKUI_LINK_EIGYO = 1;

    /**
     * 特異情報の括り付け単位がサービスセンタであることを示す定数です。
     */
    public static final int TOKUI_LINK_SC = 2;

    /**
     * 特異情報の括り付け単位がビルであることを示す定数です。
     */
    public static final int TOKUI_LINK_BILL = 3;

    /**
     * 特異情報の括り付け単位が装置であることを示す定数です。
     */
    public static final int TOKUI_LINK_SOTI = 4;

    /**
     * 特異情報の括り付け単位が警報であることを示す定数です。
     */
    public static final int TOKUI_LINK_KEIHO = 5;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private TokuiFlgConstants() {
    }
}

/*
 * $Log: TokuiFlgConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
