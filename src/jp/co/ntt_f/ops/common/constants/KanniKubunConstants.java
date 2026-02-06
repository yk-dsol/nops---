package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 簡易しきい値Enの簡易しきい値指定区分項目の定数を管理します。</p>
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
public final class KanniKubunConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KanniKubunConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 1:「上限のみ」を表します。
     */
    public static final int MAX_THRHLD = 1;

    /**
     * 2:「下限のみ」を表します。
     */
    public static final int MIN_THRHLD = 2;

    /**
     * 3:「両方有効」を表します。
     */
    public static final int MAX_MIN_THRHLD = 3;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private KanniKubunConstants() {
    }
}

/*
 * $Log: KanniKubunConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
