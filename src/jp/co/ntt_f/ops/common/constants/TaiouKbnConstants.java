package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 対応区分ＣＤの定数を管理します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 瀬尾 高史
 */
public final class TaiouKbnConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TaiouKbnConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 警報発生を表します。
     */
    public static final int ALARM_GEN = 0;

    /**
     * 警報復旧を表します。
     */
    public static final int ALARM_REST = 1;

    /**
     * 警報確認を表します。
     */
    public static final int ALARM_CONFIRM = 2;

    /**
     * ０報連絡を表します。
     */
    public static final int ZEROHOU_CONTACT = 3;

    /**
     * 終報連絡を表します。
     */
    public static final int REN_END_CONTACT = 4;

    /**
     * お客様連絡を表します。
     */
    public static final int CUSTOMER_SRCH = 5;

    /**
     * 情報連絡を表します。
     */
    public static final int INFO_CONTACT = 6;

    /**
     * 情報配信を表します。
     */
    public static final int INFO_PUBLISH = 7;

    /**
     * 駆付け要請を表します。
     */
    public static final int KAKETUKE_RE = 8;

    /**
     * 電力会社連絡を表します。
     */
    public static final int REN_DEN = 9;

    /**
     * メーカ連絡を表します。
     */
    public static final int MAKERREN = 10;

    /**
     * 駆付けを表します。
     */
    public static final int KAKETUKE = 11;

    /**
     * 入局を表します。
     */
    public static final int ENTER = 12;

    /**
     * 退局を表します。
     */
    public static final int EXIT = 13;

    /**
     * 修理・措置を表します。
     */
    public static final int SYUURI = 14;

    /**
     * 仮回復を表します。
     */
    public static final int TEMP_RECOVERY = 15;

    /**
     * 本回復を表します。
     */
    public static final int RECOVERY = 16;

    /**
     * 最終検査を表します。
     */
    public static final int EKNSA = 17;

    /**
     * 問合わせを表します。
     */
    public static final int REQ = 18;

    /**
     * 申告を表します。
     */
    public static final int DECLARATION = 19;

    /**
     * 作業発見を表します。
     */
    public static final int WORK_DISCOVERY = 20;

    /**
     * その他を表します。
     */
    public static final int ELSE = 21;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private TaiouKbnConstants() {
    }

}

/*
 * $Log: TaiouKbnConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */