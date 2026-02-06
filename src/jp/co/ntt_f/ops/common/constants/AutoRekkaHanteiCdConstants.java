package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 自動劣化判定結果識別ＣＤの定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/12 v2_2-51 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 * @author 2007/01/12 野崎 啓史 v2_2-51 変更
 */
public final class AutoRekkaHanteiCdConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AutoRekkaHanteiCdConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 対象外を表します。
     */
    public static final int OUT_OF = 0;

    /**
     * 前回劣化判定日時を表します。
     */
    public static final int LAST_DATE = 1;

    /**
     * 次回劣化判定日時を表します。
     */
    public static final int NEXT_DATE = 2;

    /**
     * 容量を表します。
     */
    public static final int VOLUME = 3;

    //v2_2-51 追加開始
    /**
     * 前回劣化判定日時、容量を表します。
     */
    public static final int LAST_DATE_VOLUME = 4;
    //v2_2-51 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private AutoRekkaHanteiCdConstants() {

    }
}

/*
 * $Log: AutoRekkaHanteiCdConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */