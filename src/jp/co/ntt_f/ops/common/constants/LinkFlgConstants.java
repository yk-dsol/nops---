package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 括り付けフラグを定義したクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/11/08 v3_1-56 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/11/08 原口 雅則 初版
 */
public final class LinkFlgConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: LinkFlgConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 括り付け単位：県域を表します。
     */
    public static final int LINK_EIGYO = 1;

    /**
     * 括り付け単位：サービスセンタを表します。
     */
    public static final int LINK_SC = 2;

    /**
     * 括り付け単位：ビルを表します。
     */
    public static final int LINK_BILL = 3;

    /**
     * 括り付け単位：装置を表します。
     */
    public static final int LINK_SOTI = 4;

    /**
     * 括り付け単位：警報を表します。
     */
    public static final int LINK_ALARM = 5;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private LinkFlgConstants() {
    }
}

/*
 * $Log: LinkFlgConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
