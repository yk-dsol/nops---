package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] しきい値警報区分の定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変－このクラスのインスタンスは定数として扱えます。
 *            外部での同期の必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 */
public final class SikikhKbnConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SikikhKbnConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 地気を表します。
     */
    public static final int GROUND = 1;

    /**
     * 時間しきい値１を表します。
     */
    public static final int TIME_THRHID1 = 2;

    /**
     * 時間しきい値２を表します。
     */
    public static final int TIME_THRHID2 = 3;

    /**
     * 監視上限しきい値を表します。
     */
    public static final int MONITOR_MAX = 4;

    /**
     * 監視下限しきい値を表します。
     */
    public static final int MONITOR_MIN = 5;

    /**
     * 保全上限しきい値を表します。
     */
    public static final int MAINTENANCE_MAX = 6;

    /**
     * 保全下限しきい値を表します。
     */
    public static final int MAINTENANCE_MIN = 7;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private SikikhKbnConstants() {
    }

}

/*
 * $Log: SikikhKbnConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
