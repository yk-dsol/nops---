package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.regintmeasextr.regintmeasextr;

/**
 * <p>[概 要] 定間隔計測採取機能の定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
public final class RegIntMeasExtrConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasExtrConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 機能IDです。
     */
    public static final String FUNCTION_ID = "C0202";

    /**
     * 定間隔計測採取計測受信処理の実行機能名（処理名）です。
     */
    public static final String FUNCTION_NAME_RECV = "定間隔計測採取計測受信処理";

    /**
     * 定間隔計測採取計測受付処理の実行機能名（処理名）です。
     */
    public static final String FUNCTION_NAME_MEAS = "定間隔計測採取計測受付処理";

    /**
     * 定間隔計測採取応答受付処理の実行機能名（処理名）です。
     */
    public static final String FUNCTION_NAME_REPLY = "定間隔計測採取応答受付処理";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private RegIntMeasExtrConstants() {
    }

}

/*
 * $Log: RegIntMeasExtrConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */