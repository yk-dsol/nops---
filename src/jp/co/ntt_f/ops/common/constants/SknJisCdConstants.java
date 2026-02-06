package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 試験状態ＣＤの定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public final class SknJisCdConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SknJisCdConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 試験要求中を表します。
     */
    public static final int REQ_ON = 1;

    /**
     * 試験中を表します。
     */
    public static final int TEST_ON = 2;

    /**
     * 試験終了を表します。
     */
    public static final int END = 3;

    /**
     * 試験要求応答完了を表します。
     */
    public static final int REQ_RES_FIN = 4;

    /**
     * 試験中止要求中を表します。
     */
    public static final int STOP_REQ_ON = 5;

    /**
     * 試験中止要求応答完了を表します。
     */
    public static final int STOP_RES_FIN = 6;

    /**
     * 終了要求中を表します。
     */
    public static final int END_REQ_ON = 7;

    /**
     * 試験終了応答完了を表します。
     */
    public static final int END_RES_FIN = 8;

    /**
     * 試験終了応答ＮＧを表します。
     */
    public static final int END_RES_NG = 9;

    /**
     * 試験中止を表します。
     */
    public static final int STOP = 10;

    /**
     * 手元試験開始を表します。
     */
    public static final int LOCAL_START = 11;

    /**
     * 手元試験終了を表します。
     */
    public static final int LOCAL_END = 12;

    /**
     * 診断中を表します。
     */
    public static final int CHECK_ON = 13;

    /**
     * 試験・診断中を表します。
     */
    public static final int TEST_CHECK_ON = 14;

    /**
     * 試験異常を表します。
     */
    public static final int TEST_ERROR = 15;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private SknJisCdConstants() {

    }
}

/*
 * $Log: SknJisCdConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */