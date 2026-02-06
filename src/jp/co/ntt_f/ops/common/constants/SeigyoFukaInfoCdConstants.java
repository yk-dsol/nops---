package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 制御不可情報ＣＤの定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public final class SeigyoFukaInfoCdConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SeigyoFukaInfoCdConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 試験中を表します。
     */
    public static final String TEST = "01";

    /**
     * 制御部切替制御中を表します。
     */
    public static final String CHANGE_CTRL = "02";

    /**
     * 開閉器異常（開閉器手元側）を表します。
     */
    public static final String SOTI_ERROR = "03";

    /**
     * 制御対象外の処理番号受信を表します。
     */
    public static final String UNINTEND_RES = "04";

    /**
     * 制御実施済みに対する要求を表します。
     */
    public static final String INTEND_REQ = "05";

    /**
     * 故障中を表します。
     */
    public static final String TROUBLE = "06";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private SeigyoFukaInfoCdConstants() {

    }
}

/*
 * $Log: SeigyoFukaInfoCdConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */