package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 連絡先区分ＣＤの定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public final class RenrakuKbnCdConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RenrakuKbnCdConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ＮＴＴ－Ｆ／ＦＥ　組織を表します。
     */
    public static final int NTTFFE_ORGANIZATION = 1;

    /**
     * お客様を表します。
     */
    public static final int CUSTOMER = 2;

    /**
     * 電力会社を表します。
     */
    public static final int EPC = 3;

    /**
     * その他を表します。
     */
    public static final int OTHER = 4;

    /**
     * ＮＴＴ－Ｆ／ＦＥ　個人を表します。
     */
    public static final int NTTFFE_INDIVIDUAL = 5;

    /**
     * メーカを表します。
     */
    public static final int MAKER = 6;

    /**
     * 調達先を表します。
     */
    public static final int SUPPLIER = 7;

    /**
     * ビルを表します。
     */
    public static final int BILL = 8;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private RenrakuKbnCdConstants() {

    }
}

/*
 * $Log: RenrakuKbnCdConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */