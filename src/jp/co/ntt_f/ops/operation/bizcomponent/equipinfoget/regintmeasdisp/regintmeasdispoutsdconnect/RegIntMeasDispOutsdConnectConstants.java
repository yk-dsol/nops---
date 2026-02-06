package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdispoutsdconnect;

/**
 * <p>[概 要] 定間隔計測表示（外部接続）処理の定数クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] 2006/04/18 伊藤正顕 CWK2-0023SP対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福島 徹
 * @author 2006/04/18 伊藤正顕 CWK2-0023SP 故障改修
 */
final class RegIntMeasDispOutsdConnectConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasDispOutsdConnectConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private RegIntMeasDispOutsdConnectConstants() {
    }

    /**
     * 機能IDです。
     */
    public static final String FUNCTION_ID = "C0802";

    /**
     * 処理開始時のメッセージ ID です。
     */
    public static final String INFO_START = "LZ00106";

    /**
     * 処理終了時のメッセージ ID です。
     */
    public static final String INFO_END = "LZ00107";

    /**
     * 計測対象該当なしのメッセージ ID です。
     */
    public static final String MEAS_NON_AVAIL = "CC01005";

    //CWK2-0023SP 追加開始
    /**
     * 表示数上限エラーのメッセージ ID です。
     */
    public static final String DISPLAY_LIMIT_ERROR = "CC01013";
    //CWK2-0023SP 追加終了

}

/*
 * $Log: RegIntMeasDispOutsdConnectConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */