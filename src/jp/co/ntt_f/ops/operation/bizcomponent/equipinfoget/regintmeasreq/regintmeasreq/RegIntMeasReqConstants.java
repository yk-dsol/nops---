package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasreq.regintmeasreq;

/**
 * <p>[概 要] 定間隔計測要求機能の定数クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
public final class RegIntMeasReqConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasReqConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 機能IDです。
     */
    static final String FUNCTION_ID = "C0201";

    /**
     * 定間隔計測開始要求受付処理の実行機能名（処理名）です。
     */
    public static final String FUNCTION_NAME_START = "定間隔計測開始要求受付処理";

    /**
     * 定間隔計測終了要求受付処理の実行機能名（処理名）です。
     */
    public static final String FUNCTION_NAME_END = "定間隔計測終了要求受付処理";

    /**
     * 定間隔計測再要求処理の実行機能名（処理名）です。
     */
    static final String FUNCTION_NAME_AGAIN = "定間隔計測再要求処理";

    /**
     * 定間隔計測タイムアウト処理の実行機能名（処理名）です。
     */
    static final String FUNCTION_NAME_TIMEOUT = "定間隔計測タイムアウト処理";

    /**
     * 汎用コードマスタ「定間隔計測タイマ設定値：計測間隔」のコード値です。
     */
    static final String CODE_MEAS_INTERVAL = "1";

    /**
     * 汎用コードマスタ「定間隔計測タイマ設定値：再要求開始時間間隔」のコード値です。
     */
    static final String CODE_AGEIN_REQ = "2";

    /**
     * 汎用コードマスタ「定間隔計測タイマ設定値：要求タイムアウト時間」のコード値です。
     */
    static final String CODE_REQ_TIMEOUT = "3";

    /**
     * デフォルトの計測間隔です。
     */
    static final int DEFAULT_MEAS_INTERVAL = 30;

    /**
     * デフォルトの再要求開始時間間隔です。
     */
    static final int DEFAULT_AGEIN_REQ = 300;

    /**
     * デフォルトの要求タイムアウト時間です。
     */
    static final int DEFAULT_REQ_TIMEOUT = 60;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private RegIntMeasReqConstants() {
    }

}

/*
 * $Log: RegIntMeasReqConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */