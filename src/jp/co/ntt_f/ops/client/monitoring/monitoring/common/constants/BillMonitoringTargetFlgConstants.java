package jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants;


/**
 * <p>[概 要] 警報キャッシュ警報情報の監視対象ビルフラグの定数クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/03/23 CW22-0154SI 新規
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/03/23 鄭林琳 初版
 */
public final class BillMonitoringTargetFlgConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BillMonitoringTargetFlgConstants.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 対象を表します。
     */
    public static final int ON = 1;

    /**
     * 対象外を表します。
     */
    public static final int OFF = 0;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 外部からのインスタンス化を禁止します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private BillMonitoringTargetFlgConstants() {
    }
}

/*
 * $Log: BillMonitoringTargetFlgConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */