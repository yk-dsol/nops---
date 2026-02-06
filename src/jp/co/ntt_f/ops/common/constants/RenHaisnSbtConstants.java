package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 連絡・情報配信識別ＣＤの定数を管理します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田尻 秀信
 */
public final class RenHaisnSbtConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RenHaisnSbtConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ０報連絡（ＴＥＬ発信時）を表します。
     */
    public static final int ZEROHOU_CONTACT = 1;

    /**
     * 駆付け要請（ＴＥＬ発信時）を表します。
     */
    public static final int KAKETUKE_RE = 2;

    /**
     * 情報連絡（ＴＥＬ発信時）を表します。
     */
    public static final int INFO_CONTACT = 3;

    /**
     * 情報配信（メール・ＦＡＸ送信時）を表します。
     */
    public static final int INFO_PUBLISH = 4;

    /**
     * 電力会社連絡（ＴＥＬ発信時）を表します。
     */
    public static final int REN_DEN = 5;

    /**
     * 終報連絡（ＴＥＬ発信時）を表します。
     */
    public static final int REN_END_CONTACT = 6;

    /**
     * お客様連絡（ＴＥＬ発信時）を表します。
     */
    public static final int CUSTOMER_SRCH = 7;

    /**
     * メーカ連絡（ＴＥＬ発信時）を表します。
     */
    public static final int MAKERREN = 8;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private RenHaisnSbtConstants() {
    }

}

/*
 * $Log: RenHaisnSbtConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */