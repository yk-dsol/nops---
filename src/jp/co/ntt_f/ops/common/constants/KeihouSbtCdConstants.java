package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 警報種別CDの定数を管理します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大藪 有理
 */
public final class KeihouSbtCdConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KeihouSbtCdConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * SMJであることを示します。
     */
    public static final int SMJ = 1;

    /**
     * MJであることを示します。
     */
    public static final int MJ = 2;

    /**
     * 通信異常であることを示します。
     */
    public static final int COMM_TROUBLE = 3;

    /**
     * 停電であることを示します。
     */
    public static final int POWER_FAILURE = 4;

    /**
     * MNであることを示します。
     */
    public static final int MN = 5;

    /**
     * STであることを示します。
     */
    public static final int ST = 6;

    /**
     * DTであることを示します。
     */
    public static final int DT = 7;

    /**
     * DIであることを示します。
     */
    public static final int DI = 8;

    /**
     * USであることを示します。
     */
    public static final int US = 9;

    /**
     * RE試験中であることを示します。
     */
    public static final int RE_TESTING = 100;

    /**
     * その他であることを示します。
     */
    public static final int OTHERS = 101;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private KeihouSbtCdConstants() {
    }

}

/*
 * $Log: KeihouSbtCdConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */