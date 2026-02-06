package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 最小値状態ＣＤの定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public final class MinYukoFlgConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MinYukoFlgConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 無効を表します。
     */
    public static final int FLAG_OFF = 0;

    /**
     * 通常を表します。
     */
    public static final int NORMAL = 1;

    /**
     * 使用不可を表します。
     */
    public static final int IMPOSSIBLE = 2;

    /**
     * 新設中を表します。
     */
    public static final int SETUP = 3;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private MinYukoFlgConstants() {

    }
}

/*
 * $Log: MinYukoFlgConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */