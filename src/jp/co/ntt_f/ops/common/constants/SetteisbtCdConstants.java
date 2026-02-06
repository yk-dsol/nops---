package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 設定値識別ＣＤの定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 宋 万発
 */
public final class SetteisbtCdConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetteisbtCdConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 値無しを表します。
     */
    public static final int NONE = 0;

    /**
     * 設定値１を表します。
     */
    public static final int SET_1 = 1;

    /**
     * 設定値２を表します。
     */
    public static final int SET_2 = 2;

    /**
     * 設定値（上限）を表します。
     */
    public static final int SET_MAX = 3;

    /**
     * 設定値（下限）を表します。
     */
    public static final int SET_MIN = 4;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private SetteisbtCdConstants() {

    }
}

/*
 * $Log: SetteisbtCdConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */