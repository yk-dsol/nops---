package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 受付結果ＣＤの定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public final class UketukeCdConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UketukeCdConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 正常を表します。
     */
    public static final int NORMAL = 0;

    /**
     * 設定変更処理中を表します。
     */
    public static final int CHANGE = 1;

    /**
     * ゾーン通信異常を表します。
     */
    public static final int ZONE_ERROR = 2;

    /**
     * 指定ゾーンなしを表します。
     */
    public static final int ZONE_NONE = 3;

    /**
     * 装置情報採取不能を表します。
     */
    public static final int GET_IMPOSSIBLE = 4;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private UketukeCdConstants() {

    }
}

/*
 * $Log: UketukeCdConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */