package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 地気端子種別ＣＤの定数定義クラスです。</p>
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
public final class TikiTansiSbtCdConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TikiTansiSbtCdConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 一般を表します。
     */
    public static final int GENERAL = 0;

    /**
     * 蓄電池放電を表します。
     */
    public static final int BATTERY_DISCHARGE = 1;

    /**
     * 蓄電池充電を表します。
     */
    public static final int BATTERY_CHARGE = 2;

    /**
     * エンジン運転を表します。
     */
    public static final int ENGINE_OPERATION = 4;

    /**
     * エンジン故障を表します。
     */
    public static final int ENGINE_TROUBLE = 5;

    /**
     * 劣化判定試験を表します。
     */
    public static final int REKKA_TEST = 6;

    /**
     * ＲＥ・Ｕ異常を表します。
     */
    public static final int REU_ERROR = 7;

    // v3_1-437 追加開始
    /**
     * 電圧取得中止を表します。
     */
    public static final int VOLT_STOP = 8;
    // v3_1-437 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private TikiTansiSbtCdConstants() {

    }
}

/*
 * $Log: TikiTansiSbtCdConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */