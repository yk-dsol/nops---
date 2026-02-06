package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 装置区分ＣＤの定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/11/01 v3_1-437 変更。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕 初版
 * @author 2007/11/01 野崎 啓史 v3_1-437 変更
 */
public final class SotiKbnCdConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SotiKbnCdConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 旧電力装置を表します。
     */
    public static final int OLD_ELECTRIC_POWER = 1;

    /**
     * 診断付装置を表します。
     */
    public static final int WITH_CHECK = 2;

    /**
     * 階層装置　親を表します。
     */
    public static final int LEVEL_PARENT = 3;

    /**
     * 階層装置　子を表します。
     */
    public static final int LEVEL_CHILD = 4;

    /**
     * 積算ユニットを表します。
     */
    public static final int ADDITION_UNIT = 5;

    /**
     * 温度ユニットを表します。
     */
    public static final int TEMPT_UNIT = 6;

    /**
     * 分散空調　親を表します。
     */
    public static final int EACH_AIRCON_PARENT = 7;

    /**
     * 分散空調　子を表します。
     */
    public static final int EACH_AIRCON_CHILD = 8;

    /**
     * 年間冷房　親を表します。
     */
    public static final int YEAR_AIRCON_PARENT = 9;

    /**
     * 年間冷房　子を表します。
     */
    public static final int YEAR_AIRCON_CHILD = 10;

    /**
     * その他の装置を表します。
     */
    public static final int OTHER = 11;

    // v3_1-437 追加開始
    /**
     * 蓄電池管理情報転送ユニットを表します。
     */
    public static final int BATT_MANAGE_UNIT = 12;
    // v3_1-437 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private SotiKbnCdConstants() {

    }
}

/*
 * $Log: SotiKbnCdConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */