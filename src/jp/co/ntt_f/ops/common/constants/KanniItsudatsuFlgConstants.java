package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 簡易しきい値Enの逸脱フラグ項目の定数を管理します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2008/1/28 v3_2-35 新規</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/1/28 米谷 幸城 初版
 */
public final class KanniItsudatsuFlgConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KanniItsudatsuFlgConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 0:正常を表します。
     */
    public static final String NORMAL = "0";

    /**
     * 1:上限逸脱を表します。
     */
    public static final String MAX_DEVIATED = "1";

    /**
     * 2:下限逸脱を表します。
     */
    public static final String MIN_DEVIATED = "2";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private KanniItsudatsuFlgConstants() {
    }
}

/*
 * $Log: KanniItsudatsuFlgConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
