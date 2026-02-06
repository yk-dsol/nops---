package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] データ反映処理状態の定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 */
public final class DataSaStsConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DataSaStsConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * データ作成受付を表します。
     */
    public static final int DATA_MAKE_ACCEPT = 1;

    /**
     * 監視依頼受付を表します。
     */
    public static final int MONITOR_REQ_ACCEPT = 2;

    /**
     * データ更新中を表します。
     */
    public static final int DATA_UPD_DURING = 3;

    /**
     * 正常終了を表します。
     */
    public static final int NORMAL_END = 8;

    /**
     * 異常終了を表します。
     */
    public static final int TRBL_END = 9;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private DataSaStsConstants() {
    }
}

/*
 * $Log: DataSaStsConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */