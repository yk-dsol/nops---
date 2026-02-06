package jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants;


/**
 * <p>[概 要] 警報キャッシュ警報情報の発生中警報フラグの定数クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/03/13 v2_2-27 新規
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/03/13 鄭林琳 初版
 */
public final class UdgenAlarmFlgConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UdgenAlarmFlgConstants.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 初期情報を表します。
     */
    public static final int INIT_INFO = 0;

    /**
     * 発生中を表します。
     */
    public static final int UD_GENERATING = 1;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 外部からのインスタンス化を禁止します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private UdgenAlarmFlgConstants() {
    }

}


/*
 * $Log: UdgenAlarmFlgConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 * Revision 1.1  2007/03/13 11:48:20  r-tei
 * UT Complete(CW22-0143SI)
 *
 */
