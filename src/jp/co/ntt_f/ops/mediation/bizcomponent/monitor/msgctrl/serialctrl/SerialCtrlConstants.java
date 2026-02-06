package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.serialctrl;

/**
 * <p>[概 要] シリアル制御機能の定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 */
final class SerialCtrlConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SerialCtrlConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 機能IDです。
     */
    public static final String FUNCTION_ID = "A1861";

    /**
     * 各処理の開始時に出力するログのメッセージIDです。
     */
    public static final String INFO_START = "LZ00106";

    /**
     * 各処理の終了時に出力するログのメッセージIDです。
     */
    public static final String INFO_END = "LZ00107";

    /**
     * 不正電文受信のメッセージIDです。
     */
    public static final String ERR_ABNORMAL_MSG_RECEIPT = "LZ00105";

    /**
     * 通信異常（接続異常）のメッセージＩＤです。
     */
    public static final String ERR_COMMUNICATION = "LZ00102";

    /**
     * 該当データなしのメッセージIDです。
     */
    public static final String ERR_NOTFOUND = "LZ00108";

    /**
     * 運転を示すコード値です。
     */
    public static final String OPERATION = "3";

    /**
     * 停止を示すコード値です。
     */
    public static final String STOP = "4";

    /**
     * リセットを示すコード値です。
     */
    public static final String RESET = "5";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private SerialCtrlConstants() {
    }

}

/*
 * $Log: SerialCtrlConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
