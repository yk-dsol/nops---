package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] デバイス識別フラグの定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public final class DivSbtFlgConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DivSbtFlgConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 初期値を表します。
     */
    public static final int INITIAL_VALUE = 0;

    /**
     * ＰＣを表します。
     */
    public static final int PC = 1;

    /**
     * ＰＤＡを表します。
     */
    public static final int PDA = 2;

    /**
     * 携帯を表します。
     */
    public static final int PORTABLE = 3;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private DivSbtFlgConstants() {

    }
}

/*
 * $Log: DivSbtFlgConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */