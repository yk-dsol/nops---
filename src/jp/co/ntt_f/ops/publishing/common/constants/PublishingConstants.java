package jp.co.ntt_f.ops.publishing.common.constants;

/**
 * <p>[概 要] 配信SVで使用する定数を管理します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大藪 有理
 */
public final class PublishingConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PublishingConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * int型のDB上でのNULL値表現です。
     */
    public static final int DB_INT_NULL = 0;

    /**
     * long型のDB上でのNULL値表現です。
     */
    public static final long DB_LONG_NULL = 0L;

    /**
     * double型のDB上でのNULL値表現です。
     */
    public static final double DB_DOUBLE_NULL = 0.0;

    /**
     * String型のDB上でのNULL値表現です。
     */
    public static final String DB_STRING_NULL = "";

    /**
     * 統制排他制御機能のリソースビジー（行ロック）
     * の状態を示すエラーコードであることを示します。
     */
    public static final int CTRL_EXCLUS_ERR_CODE = 54;

    /**
     * 常に最新の状態を保持する監視パターンCDであることを示します。
     */
    public static final String NEWEST_KANSIP_CD = "0";

    /**
     * 設定状況ＣＤにより、「全て」として登録する時の値を示します。
     */
    public static final int ALL_VAL = 0;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private PublishingConstants() {
    }

}

/*
 * $Log: PublishingConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */