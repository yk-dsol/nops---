package jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants;

import jp.co.ntt_f.ops.common.constants.RenrakuKbnCdConstants;

/**
 * <p>[概 要] コンテキストメニュの「連絡・配信」連絡先区分ＣＤの定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大崎 康彦
 */
public final class MonitoringRenrakuKbnCdConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitoringRenrakuKbnCdConstants.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * ＮＴＴ－Ｆ／ＦＥを表します。
     */
    public static final int NTTFFE = RenrakuKbnCdConstants.NTTFFE_ORGANIZATION;

    /**
     * お客様を表します。
     */
    public static final int CUSTOMER = RenrakuKbnCdConstants.CUSTOMER;

    /**
     * 電力会社を表します。
     */
    public static final int EPC = RenrakuKbnCdConstants.EPC;

    /**
     * その他を表します。
     */
    public static final int OTHER = RenrakuKbnCdConstants.OTHER;

    /**
     * メーカを表します。
     */
    public static final int MAKER = RenrakuKbnCdConstants.MAKER;

    /**
     * 調達先を表します。
     */
    public static final int SUPPLIER = RenrakuKbnCdConstants.SUPPLIER;

    /**
     * ビルを表します。
     */
    public static final int BILL = RenrakuKbnCdConstants.BILL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private MonitoringRenrakuKbnCdConstants() {
    }
}

/*
 * $Log: MonitoringRenrakuKbnCdConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
