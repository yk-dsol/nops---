package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] SOPHIA側の連絡先区分ＣＤの定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田尻 秀信
 */
public final class SophiaRenrakuKbnCdConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SophiaRenrakuKbnCdConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * お客様を表します。
     */
    public static final int CUSTOMER = 1;

    /**
     * 電力会社を表します。
     */
    public static final int EPC = 2;

    /**
     * メーカを表します。
     */
    public static final int MAKER = 3;

    /**
     * 調達先を表します。
     */
    public static final int SUPPLIER = 4;

    /**
     * ＮＴＴ－Ｆ／ＦＥ　組織を表します。
     */
    public static final int NTTFFE_ORGANIZATION = 5;

    /**
     * ＮＴＴ－Ｆ／ＦＥ　個人を表します。
     */
    public static final int NTTFFE_INDIVIDUAL = 6;

    /**
     * ビルを表します。
     */
    public static final int BILL = 8;

    /**
     * その他を表します。
     */
    public static final int OTHER = 9;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private SophiaRenrakuKbnCdConstants() {

    }
}

/*
 * $Log: SophiaRenrakuKbnCdConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */