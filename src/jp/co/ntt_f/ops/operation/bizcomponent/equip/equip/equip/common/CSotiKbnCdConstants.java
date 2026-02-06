package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common;

/**
 * <p>[概 要] 装置区分CDの定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 */
public final class CSotiKbnCdConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CSotiKbnCdConstants.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 旧電力装置を表します。
     */
    public static final int OLD_ELECTRIC_POWER = 48;

    /**
     * 診断付装置を表します。
     */
    public static final int WITH_CHECK = 51;

    /**
     * 階層装置 親を表します。
     */
    public static final int LEVEL_PARENT = 83;

    /**
     * 階層装置 子を表します。
     */
    public static final int LEVEL_CHILD = 67;

    /**
     * 積算ユニットを表します。
     */
    public static final int ADDITION_UNIT = 49;

    /**
     * 温度ユニットを表します。
     */
    public static final int TEMPT_UNIT = 50;

    /**
     * 分散空調 親を表します。
     */
    public static final int EACH_AIRCON_PARENT = 85;

    /**
     * 分散空調 子を表します。
     */
    public static final int EACH_AIRCON_CHILD = 69;

    /**
     * 年間冷房 親を表します。
     */
    public static final int YEAR_AIRCON_PARENT = 86;

    /**
     * 年間冷房 子を表します。
     */
    public static final int YEAR_AIRCON_CHILD = 70;

    /**
     * その他の装置を表します。
     */
    public static final int OTHER = 52;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private CSotiKbnCdConstants() {

    }
}

/*
 * $Log: CSotiKbnCdConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */