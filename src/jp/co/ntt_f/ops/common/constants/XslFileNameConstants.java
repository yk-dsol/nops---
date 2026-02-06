package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] XSLファイル名の定数を管理します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/XX/XX 初版 </p>
 * <p>[履 歴] 2007/01/16 v2_2-18 変更</p>
 * <p>[履 歴] 2007/02/14 v2_2-25 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田尻 秀信
 * @author 2007/01/16 原口 雅則 v2_2-18 変更。
 * @author 2007/02/14 中嶋 善夫 v2_2-25 変更
 */
public final class XslFileNameConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: XslFileNameConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * iモード出力用XSLファイル（監視系）を表します。
     */
    public static final String I_MODE_XSL_MONITOR_01 = "ImodeXslMonitor01.xsl";

    /**
     * iモード出力用XSLファイル（制御系）を表します。
     */
    public static final String I_MODE_XSL_CTRL_01 = "ImodeXslCtrl01.xsl";

    /**
     * iモード出力用XSLファイル（対応系）を表します。
     */
    public static final String I_MODE_XSL_SUPPORT_01 = "ImodeXslSupport01.xsl";

    //v2_2-25 追加開始
    /**
     * iモード出力用XSLファイル（B系警報発生状況一覧）を表します。
     */
    public static final String I_MODE_XSL_MONITOR_02 = "ImodeXslMonitor02.xsl";
    //v2_2-25 追加終了

    /**
     * PC画面出力用XSLファイル（警報確認詳細画面）を表します。
     */
    public static final String PC_XSL_MONITOR_01 = "ConfirmAlarmDetail.xsl";

    /**
     * PC画面出力用XSLファイル（故障発生状況一覧）を表します。
     */
    public static final String PC_XSL_MONITOR_02 = "TrblGenSttnList.xsl";

    /**
     * PC画面出力用XSLファイル（停電発生状況一覧）を表します。
     */
    public static final String PC_XSL_MONITOR_03 = "PowerfailGenSttnList.xsl";

    /**
     * PC画面出力用XSLファイル（通信異常発生状況一覧）を表します。
     */
    public static final String PC_XSL_MONITOR_04 = "CommTrblGenSttnList.xsl";

    /**
     * PC画面出力用XSLファイル（Ｂ系警報発生状況一覧）を表します。
     */
    public static final String PC_XSL_MONITOR_05 = "BkupAlarmGenSttnList.xsl";

    /**
     * PC画面出力用XSLファイル（ビル状況一覧）を表します。
     */
    public static final String PC_XSL_MONITOR_06 = "BilSttnList.xsl";

    /**
     * PC画面出力用XSLファイル（ビル状況詳細）を表します。
     */
    public static final String PC_XSL_MONITOR_07 = "BilSttnDetail.xsl";

    /**
     * PC画面出力用XSLファイル（定間隔計測表示）を表します。
     */
    public static final String PC_XSL_CTRL_01 = "RegIntMeasDisp.xsl";

    /**
     * PC画面出力用XSLファイル（運転状態情報表示）を表します。
     */
    public static final String PC_XSL_CTRL_02 = "OpeStatInfoDisp.xsl";

    /**
     * PC画面出力用XSLファイル（診断情報表示）を表します。
     */
    public static final String PC_XSL_CTRL_03 = "CheckInfoDisp.xsl";

    /**
     * PC画面出力用XSLファイル（制御系）１を表します。
     */
    public static final String PC_XSL_SUPPORT_01 = "PcXslSupport01.xsl";

    /**
     * PC画面出力用XSLファイル（制御系）２を表します。
     */
    public static final String PC_XSL_SUPPORT_02 = "PcXslSupport02.xsl";

    /**
     * PC画面出力用XSLファイル（制御系）３を表します。
     */
    public static final String PC_XSL_SUPPORT_03 = "PcXslSupport03.xsl";

    // v2_2-18 追加開始
    /**
     * メール送信用XSLファイル（対応系）１を表します。
     */
    public static final String MAIL_XSL_SUPPORT_01 = "PowerfailMonitor.xsl";
    // v2_2-18 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private XslFileNameConstants() {
    }

}

/*
 * $Log: XslFileNameConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */