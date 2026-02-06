package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 状態情報ＣＤの定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public final class JotaiCdConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: JotaiCdConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 空調機無しを表します。
     */
    public static final int NONE = 0;

    /**
     * 手元状態を表します。
     */
    public static final int LOCAL = 1;

    /**
     * 遠方状態を表します。
     */
    public static final int REMOTE = 2;

    /**
     * 通信状態を表します。
     */
    public static final int COMMUNICATE = 3;

    /**
     * 情報採取不能を表します。
     */
    public static final int GET_IMPOSSIBLE = 4;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private JotaiCdConstants() {

    }
}

/*
 * $Log: JotaiCdConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */