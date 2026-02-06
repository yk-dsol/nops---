package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 画面IDの定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/11/01 v3_1-437 新規。</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/11/01 野崎 啓史 初版
 */
public final class GamenIdConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GamenIdConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ユニット集計の画面IDです。
     */
    public static final String UNIT_GAMEN = "C050200000000";

    /**
     * 劣化試験情報取得の画面IDです。
     */
    public static final String LOST_GAMEN = "C050300000000";

    /**
     * 蓄電池計測情報取得の画面IDです。
     */
    public static final String BATT_GAMEN = "C050400000000";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private GamenIdConstants() {
    }
}

/*
 * $Log: GamenIdConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
