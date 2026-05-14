package jp.co.ntt_f.ops.client.common.constants;

import java.awt.Color;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import jp.co.ntt_f.ops.client.common.util.misc.ColorUtil;

/**
 * <p>[概 要] 個別業務用色情報を定義するクラスです。</p>
 * <p>[詳 細] 個別の業務画面表示で使用する前景色及び背景色を定義します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            また、このクラスに定義される定数も全て不変です。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2007/01/15 v2_2-52 変更</p>
 * <p>        2007/02/09 CW22-5004SI バグ修正</p>
 * <p>        2007/11/09 v3_1-43 変更</p>
 * <p>        2007/12/27 v3_2-35 変更
 * <p>        2026/02/13 IV-V1-2-3 変更</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 久保 崇
 * @author 2007/01/15 重井 真 v2_2-52 変更
 * @author 2007/02/13 重井 真 CW22-5004SI バグ修正
 * @author 2007/11/09 宮澤 宇寛 v3_1-43 変更
 * @author 2007/12/27 宮澤 宇寛 v3_2-35 変更
 * @author 2026/02/13 金 スヒョン IV-V1-2-3 変更
 */
public final class ScreenColorConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ScreenColorConstants.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 個別業務用色情報のデフォルト値を格納するマップです。
     */
    private static final Map DEFAULT_COLORS;

    // static initializerによる個別業務用色情報のデフォルト値定義。
    // このクラスに個別業務用色情報を追加する場合は、デフォルト値の
    // 定義も漏れなく行わなければならない
    static {

        Map defaultColors = new HashMap();

        // 個別業務用色情報のデフォルト値を定義する
        defaultColors.put("BACK_SMJ", new Color(255, 0, 0));
        defaultColors.put("BACK_MJ", new Color(255, 0, 0));
        defaultColors.put("BACK_MN", new Color(255, 193, 50));
        defaultColors.put("BACK_ST", new Color(0, 216, 0));
        defaultColors.put("BACK_US", new Color(0, 216, 0));
        defaultColors.put("BACK_COMM_TRBL", new Color(255, 0, 0));
        defaultColors.put("BACK_POWERFAIL", new Color(0, 216, 0));
        defaultColors.put("BACK_ENG_PIECE", new Color(191, 216, 216));
        defaultColors.put("BACK_ENG_OPE", new Color(0, 216, 0));
        defaultColors.put("BACK_ENG_TRBL", new Color(255, 0, 0));
        defaultColors.put("BACK_TRBL_REST", new Color(255, 255, 255));
        defaultColors.put("BACK_DT", new Color(0, 216, 0));
        defaultColors.put("BACK_DI", new Color(0, 216, 0));
        defaultColors.put("BACK_OTHER", new Color(0, 216, 0));
        defaultColors.put("BACK_ENG_ESTA", new Color(191, 216, 216));
        defaultColors.put("BACK_SPE_WORK", new Color(233, 247, 255));
        defaultColors.put("BACK_INTO_WORK", new Color(233, 247, 255));
        defaultColors.put("BACK_SPE_WORK_OFF", new Color(216, 216, 191));
        defaultColors.put("BACK_INTO_WORK_OFF", new Color(216, 216, 191));
        defaultColors.put("BACK_SPE_WORK_SPRE", new Color(255, 255, 153));
        defaultColors.put("BACK_INTO_WORK_SPRE", new Color(255, 255, 153));
        defaultColors.put("BACK_BILSTTN_TRBL_BKUP", new Color(128, 128, 128));
        defaultColors.put("BACK_ALARM_MASK", new Color(233, 247, 255));
        defaultColors.put("BACK_POWERFAIL_MASK", new Color(233, 247, 255));
        defaultColors.put("BACK_ALARM_MASK_OFF", new Color(216, 216, 191));
        defaultColors.put("BACK_POWERFAIL_MASK_OFF", new Color(216, 216, 191));
        defaultColors.put("BACK_TEST", new Color(239, 238, 183));
        defaultColors.put("BACK_MAIN_TRBL", new Color(255, 255, 153));
        defaultColors.put("BACK_SUPPORT", new Color(255, 255, 153));
        defaultColors.put("BACK_NEWLY", new Color(255, 255, 153));
        defaultColors.put("BACK_CHECK_SPRE", new Color(255, 255, 153));
        defaultColors.put("BACK_ALARM_SPRE", new Color(255, 255, 153));
        defaultColors.put("BACK_POWERFAIL_SPRE", new Color(255, 255, 153));
        defaultColors.put("BACK_MANY_SPRE", new Color(255, 255, 153));
        defaultColors.put("BACK_CLEARINFO_SPRE", new Color(255, 255, 153));
        defaultColors.put("BACK_ACCOM_INFO_SPRE", new Color(128, 255, 255));
        defaultColors.put("BACK_BKUP", new Color(255, 0, 0));
        defaultColors.put("BACK_COMM_TRBL_OFF", new Color(216, 216, 191));
        defaultColors.put("BACK_POWERFAIL_OFF", new Color(216, 216, 191));
        defaultColors.put("BACK_ENG_OFF", new Color(216, 216, 191));
        defaultColors.put("BACK_BKUP_OFF", new Color(216, 216, 191));
        defaultColors.put("BACK_SMJ_SPRE", new Color(255, 255, 153));
        defaultColors.put("BACK_MJ_SPRE", new Color(255, 255, 153));
        defaultColors.put("BACK_MN_SPRE", new Color(255, 255, 153));
        defaultColors.put("BACK_COMM_TRBL_SPRE", new Color(255, 255, 153));
        defaultColors.put("BACK_BKUP_POWERFAIL_SPRE", new Color(255, 255, 153));
        defaultColors.put("BACK_POWERFAIL_INFO", new Color(255, 193, 50));
        defaultColors.put("BACK_CTRL_TARGET", new Color(206, 254, 254));
        defaultColors.put("BACK_OCCR_RECVR", new Color(255, 153, 204));
        defaultColors.put("CHAR_BASE", new Color(0, 0, 0));
        defaultColors.put("CHAR_SMJ", new Color(255, 255, 255));
        defaultColors.put("CHAR_SMJ_REST", new Color(255, 0, 0));
        defaultColors.put("CHAR_MJ", new Color(0, 0, 0));
        defaultColors.put("CHAR_MN", new Color(0, 0, 0));
        defaultColors.put("CHAR_ST", new Color(0, 0, 0));
        defaultColors.put("CHAR_US", new Color(0, 0, 0));
        defaultColors.put("CHAR_COMM_TRBL", new Color(0, 0, 0));
        defaultColors.put("CHAR_POWERFAIL", new Color(0, 0, 0));
        defaultColors.put("CHAR_ENG_PIECE", new Color(0, 0, 0));
        defaultColors.put("CHAR_ENG_OPE", new Color(0, 0, 0));
        defaultColors.put("CHAR_ENG_TRBL", new Color(0, 0, 0));
        defaultColors.put("CHAR_TRBL_REST", new Color(0, 0, 0));
        defaultColors.put("CHAR_DT", new Color(0, 0, 0));
        defaultColors.put("CHAR_DI", new Color(0, 0, 0));
        defaultColors.put("CHAR_OTHER", new Color(0, 0, 0));
        defaultColors.put("CHAR_BAT_CHARGE", new Color(0, 128, 128));
        defaultColors.put("CHAR_ENG_ESTA", new Color(0, 0, 0));
        defaultColors.put("CHAR_SPE_WORK", new Color(255, 0, 0));
        defaultColors.put("CHAR_INTO_WORK", new Color(0, 128, 128));
        defaultColors.put("CHAR_SPE_WORK_OFF", new Color(128, 128, 128));
        defaultColors.put("CHAR_INTO_WORK_OFF", new Color(128, 128, 128));
        defaultColors.put("CHAR_SPE_WORK_SPRE", new Color(255, 0, 0));
        defaultColors.put("CHAR_INTO_WORK_SPRE", new Color(0, 128, 128));
        defaultColors.put("CHAR_ALARM_MASK", new Color(0, 128, 128));
        defaultColors.put("CHAR_POWERFAIL_MASK", new Color(0, 128, 128));
        defaultColors.put("CHAR_ALARM_MASK_OFF", new Color(128, 128, 128));
        defaultColors.put("CHAR_POWERFAIL_MASK_OFF", new Color(128, 128, 128));
        defaultColors.put("CHAR_TEST", new Color(0, 128, 128));
        defaultColors.put("CHAR_MAIN_TRBL", new Color(255, 0, 0));
        defaultColors.put("CHAR_OPE_CTRL", new Color(0, 128, 128));
        defaultColors.put("CHAR_SOT_TEST", new Color(0, 0, 128));
        defaultColors.put("CHAR_SUPPORT", new Color(0, 0, 128));
        defaultColors.put("CHAR_NEWLY", new Color(0, 0, 128));
        defaultColors.put("CHAR_CHECK_SPRE", new Color(0, 128, 128));
        defaultColors.put("CHAR_CHECK_COLLECT_SPRE", new Color(255, 193, 50));
        defaultColors.put("CHAR_ALARM_SPRE", new Color(0, 128, 128));
        defaultColors.put("CHAR_POWERFAIL_SPRE", new Color(0, 128, 128));
        defaultColors.put("CHAR_MANY_SPRE", new Color(0, 128, 128));
        defaultColors.put("CHAR_CLEARINFO_SPRE", new Color(0, 128, 128));
        defaultColors.put("CHAR_BKUP", new Color(0, 0, 0));
        defaultColors.put("CHAR_COMM_TRBL_OFF", new Color(128, 128, 128));
        defaultColors.put("CHAR_POWERFAIL_OFF", new Color(128, 128, 128));
        defaultColors.put("CHAR_ENG_OFF", new Color(128, 128, 128));
        defaultColors.put("CHAR_BKUP_OFF", new Color(128, 128, 128));
        defaultColors.put("CHAR_SMJ_SPRE", new Color(0, 0, 0));
        defaultColors.put("CHAR_MJ_SPRE", new Color(255, 0, 0));
        defaultColors.put("CHAR_MN_SPRE", new Color(255, 193, 50));
        defaultColors.put("CHAR_COMM_TRBL_SPRE", new Color(255, 0, 0));
        defaultColors.put("CHAR_BKUP_POWERFAIL_SPRE", new Color(0, 128, 128));
        defaultColors.put("CHAR_BKUP_DISCHARGE_SPRE", new Color(0, 216, 0));
        defaultColors.put("CHAR_POWERFAIL_INFO", new Color(0, 0, 0));
        defaultColors.put("BACK_NO_EQUIP", new Color(205, 205, 205));
        defaultColors.put("BACK_GRAY_OUT", new Color(128, 128, 128));
        defaultColors.put("CONFIRM_BUTTON", new Color(0, 0, 128));
        defaultColors.put("BACK_CALL_CELL", new Color(0, 255, 0));
        defaultColors.put("FORE_TEMPORARY_UPD", new Color(255, 0, 0));
        defaultColors.put("BACK_DEFAULT_UNSELECT", new Color(255, 255, 255));
        defaultColors.put("FORE_DEFAULT_SELECTED", new Color(255, 255, 255));
        defaultColors.put("BACK_DEFAULT_SELECTED", new Color(49, 106, 197));
        defaultColors.put("FORE_GYOKAKU_ON", new Color(255, 0, 0));
        defaultColors.put("FORE_GYOKAKU_OFF", new Color(0, 0, 255));
        defaultColors.put("FORE_NEW_PTN", new Color(255, 255, 255));
        defaultColors.put("BACK_NEW_PTN", new Color(255, 0, 0));
        defaultColors.put("BACK_OTHER_ENG", new Color(128, 128, 128));
        defaultColors.put("FORE_TROUBLE", new Color(255, 0, 0));
        defaultColors.put("FORE_TEMPORARY_DEL", new Color(0, 0, 255));
        defaultColors.put("BACK_HTML_SPRE", new Color(243, 243, 243));
        defaultColors.put("BACK_MAIN_TRBL_LINE", new Color(224, 224, 224));
        defaultColors.put("CHAR_CHECK_OTHER_SPRE", new Color(0, 0, 255));
        defaultColors.put("CHAR_SMJ_BUIL", new Color(255, 255, 255));
        defaultColors.put("BACK_SMJ_BUIL", new Color(255, 0, 0));
        defaultColors.put("CHAR_MJ_BUIL", new Color(0, 0, 0));
        defaultColors.put("BACK_MJ_BUIL", new Color(255, 128, 128));
        defaultColors.put("CHAR_COMM_TRBL_BUIL", new Color(0, 0, 0));
        defaultColors.put("BACK_COMM_TRBL_BUIL", new Color(255, 128, 128));
        defaultColors.put("CHAR_MN_BUIL", new Color(0, 0, 0));
        defaultColors.put("BACK_MN_BUIL", new Color(255, 192, 128));
        defaultColors.put("CHAR_ST_BUIL", new Color(0, 0, 0));
        defaultColors.put("BACK_ST_BUIL", new Color(192, 255, 192));
        defaultColors.put("CHAR_SMJ_BUIL_REST", new Color(255, 0, 0));
        defaultColors.put("BACK_SMJ_BUIL_REST", new Color(255, 255, 255));
        defaultColors.put("CHAR_MJ_BUIL_REST", new Color(255, 0, 0));
        defaultColors.put("BACK_MJ_BUIL_REST", new Color(255, 255, 255));
        defaultColors.put("CHAR_COMM_TRBL_BUIL_REST", new Color(255, 0, 0));
        defaultColors.put("BACK_COMM_TRBL_BUIL_REST", new Color(255, 255, 255));
        defaultColors.put("CHAR_MN_BUIL_REST", new Color(255, 128, 0));
        defaultColors.put("BACK_MN_BUIL_REST", new Color(255, 255, 255));
        defaultColors.put("CHAR_ST_BUIL_REST", new Color(0, 255, 0));
        defaultColors.put("BACK_ST_BUIL_REST", new Color(255, 255, 255));
        defaultColors.put("CHAR_AUTO_DELIV_FLG", new Color(0, 0, 128));
        defaultColors.put("CHAR_GYOKAKU_ON", new Color(0, 128, 128));
        defaultColors.put("CHAR_RENEW_BUIL_ON", new Color(255, 0, 0));
        defaultColors.put("BACK_RENEW_BUIL_ON", new Color(0, 216, 0));
        //CW22-5004SI 追加開始
        defaultColors.put("BACK_SYOYO_BUIL", new Color(128, 255, 255));
        defaultColors.put("BACK_NIJI_BUIL", new Color(239, 238, 183));
        //CW22-5004SI 追加終了

        //v3_1-43 追加開始
        defaultColors.put("BACK_MAIN_MONITORING_LINE", new Color(224, 224, 224));
        //v3_1-43 追加終了
        //v3_2-35 追加開始
        defaultColors.put("CHAR_INVAL_JOKEN", new Color(255, 0, 0));
        defaultColors.put("CHAR_ERR_TEIKAN_START", new Color(255, 0, 0));
        defaultColors.put("CHAR_ERR_TIMEOUT_INVAL", new Color(255, 0, 0));
        defaultColors.put("CHAR_WAIT_KAKUNIN", new Color(0, 0, 0));
        defaultColors.put("BACK_TABLE_AREA", new Color(115, 109, 99));
        defaultColors.put("BACK_GUIDANCE", new Color(255, 255, 255));
        defaultColors.put("BACK_STEP", new Color(192, 192, 192));
        defaultColors.put("BACK_CURRENT_STEP", new Color(0, 255, 0));
        defaultColors.put("BACK_NOSETUP_STEP", new Color(192, 192, 192));
        defaultColors.put("BACK_SETUP_STEP", new Color(128, 128, 128));
        defaultColors.put("CHAR_ERR_GENYOU", new Color(255, 0, 0));
        //v3_2-35 追加終了
        // IV-V1-2-3 追加開始
        defaultColors.put("BACK_MJ_ALARM_OFF", new Color(216, 216, 191));
        defaultColors.put("BACK_MJ_ALARM_ON", new Color(255, 0, 0));
        defaultColors.put("BACK_MJ_ALARM_OTHER", new Color(128, 128, 128));
        defaultColors.put("CHAR_MJ_ALARM_OFF", new Color(128, 128, 128));
        defaultColors.put("CHAR_MJ_ALARM_ON", new Color(0, 0, 0));
        defaultColors.put("BACK_MN_ALARM_OFF", new Color(216, 216, 191));
        defaultColors.put("BACK_MN_ALARM_ON", new Color(255, 193, 50));
        defaultColors.put("BACK_MN_ALARM_OTHER", new Color(128, 128, 128));
        defaultColors.put("CHAR_MN_ALARM_OFF", new Color(128, 128, 128));
        defaultColors.put("CHAR_MN_ALARM_ON", new Color(0, 0, 0));
        defaultColors.put("BACK_COMMTROUBLE_ALARM_OFF", new Color(216, 216, 191));
        defaultColors.put("BACK_COMMTROUBLE_ALARM_ON", new Color(255, 0, 0));
        defaultColors.put("CHAR_COMMTROUBLE_ALARM_OFF", new Color(128, 128, 128));
        defaultColors.put("CHAR_COMMTROUBLE_ALARM_ON", new Color(0, 0, 0));
        // IV-V1-2-3 追加終了

        DEFAULT_COLORS = Collections.unmodifiableMap(defaultColors);

    }

    /**
     * 個別業務用色情報設定ファイルに定義された個別業務用色情報を格納します。
     */
    private static final Map SCREEN_COLORS
        = ColorUtil.createColorConfigMap("ScreenColorConstants", "個別業務用", DEFAULT_COLORS);

    //【一般警報・状態】
    /**
     * 警報種別：SMJ の背景色です。
     */
    public static final Color BACK_SMJ = (Color)SCREEN_COLORS.get("BACK_SMJ");

    /**
     * 警報種別：MJ の背景色です。
     */
    public static final Color BACK_MJ = (Color)SCREEN_COLORS.get("BACK_MJ");

    /**
     * 警報種別：MN の背景色です。
     */
    public static final Color BACK_MN = (Color)SCREEN_COLORS.get("BACK_MN");

    /**
     * 警報種別：ST の背景色です。
     */
    public static final Color BACK_ST = (Color)SCREEN_COLORS.get("BACK_ST");

    /**
     * 警報種別：US の背景色です。
     */
    public static final Color BACK_US = (Color)SCREEN_COLORS.get("BACK_US");

    /**
     * 警報種別：通信異常、通信異常共有警報表示欄 (フラグ ON) の背景色です。
     */
    public static final Color BACK_COMM_TRBL = (Color)SCREEN_COLORS.get("BACK_COMM_TRBL");

    /**
     * 警報種別：停電、停電共有警報表示欄 (フラグ ON) の背景色です。
     */
    public static final Color BACK_POWERFAIL = (Color)SCREEN_COLORS.get("BACK_POWERFAIL");

    /**
     * ENG 台数表示欄の背景色です。
     */
    public static final Color BACK_ENG_PIECE = (Color)SCREEN_COLORS.get("BACK_ENG_PIECE");

    /**
     * ENG 運転台数欄、ENG 運転状態、ENG 共有 (運転フラグ ON) の背景色です。
     */
    public static final Color BACK_ENG_OPE = (Color)SCREEN_COLORS.get("BACK_ENG_OPE");

    /**
     * ENG 故障台数欄、ENG 故障状態、ENG 共有 (故障フラグ ON) の背景色です。
     */
    public static final Color BACK_ENG_TRBL = (Color)SCREEN_COLORS.get("BACK_ENG_TRBL");

    /**
     * 復旧警報の背景色です。
     */
    public static final Color BACK_TRBL_REST = (Color)SCREEN_COLORS.get("BACK_TRBL_REST");

    /**
     * 警報種別：DT の背景色です。
     */
    public static final Color BACK_DT = (Color)SCREEN_COLORS.get("BACK_DT");

    /**
     * 警報種別：DI の背景色です。
     */
    public static final Color BACK_DI = (Color)SCREEN_COLORS.get("BACK_DI");

    /**
     * 警報種別：その他の背景色です。
     */
    public static final Color BACK_OTHER = (Color)SCREEN_COLORS.get("BACK_OTHER");

    //【ビル状態】
    /**
     * ENG 設置状態表示欄の背景色です。
     */
    public static final Color BACK_ENG_ESTA = (Color)SCREEN_COLORS.get("BACK_ENG_ESTA");

    /**
     * 特定作業中表示欄 (フラグ ON) の背景色です。
     */
    public static final Color BACK_SPE_WORK = (Color)SCREEN_COLORS.get("BACK_SPE_WORK");

    /**
     * 入局中表示欄 (フラグ ON) の背景色です。
     */
    public static final Color BACK_INTO_WORK = (Color)SCREEN_COLORS.get("BACK_INTO_WORK");

    /**
     * 特定作業中表示欄 (フラグ OFF) の背景色です。
     */
    public static final Color BACK_SPE_WORK_OFF = (Color)SCREEN_COLORS.get("BACK_SPE_WORK_OFF");

    /**
     * 入局中表示欄 (フラグ OFF) の背景色です。
     */
    public static final Color BACK_INTO_WORK_OFF = (Color)SCREEN_COLORS.get("BACK_INTO_WORK_OFF");

    /**
     * スプレッドシート内の特定作業中表示欄の背景色です。
     */
    public static final Color BACK_SPE_WORK_SPRE = (Color)SCREEN_COLORS.get("BACK_SPE_WORK_SPRE");

    /**
     * スプレッドシート内の入局中表示欄の背景色です。
     */
    public static final Color BACK_INTO_WORK_SPRE = (Color)SCREEN_COLORS.get("BACK_INTO_WORK_SPRE");

    /**
     * B 系警報表示欄の背景色です。
     */
    public static final Color BACK_BILSTTN_TRBL_BKUP = (Color)SCREEN_COLORS.get("BACK_BILSTTN_TRBL_BKUP");

    /**
     * 警報マスク中表示欄 (フラグ ON) の背景色です。
     */
    public static final Color BACK_ALARM_MASK = (Color)SCREEN_COLORS.get("BACK_ALARM_MASK");

    /**
     * 停電マスク中表示欄 (フラグ ON) の背景色です。
     */
    public static final Color BACK_POWERFAIL_MASK = (Color)SCREEN_COLORS.get("BACK_POWERFAIL_MASK");

    /**
     * 警報マスク中表示欄 (フラグ OFF) の背景色です。
     */
    public static final Color BACK_ALARM_MASK_OFF = (Color)SCREEN_COLORS.get("BACK_ALARM_MASK_OFF");

    /**
     * 停電マスク中表示欄 (フラグ OFF) の背景色です。
     */
    public static final Color BACK_POWERFAIL_MASK_OFF = (Color)SCREEN_COLORS.get("BACK_POWERFAIL_MASK_OFF");

    //【RE状態】
    /**
     * RE 試験中、装置試験中表示欄の背景色です。
     */
    public static final Color BACK_TEST = (Color)SCREEN_COLORS.get("BACK_TEST");

    /**
     * M 系異常表示欄の背景色です。
     */
    public static final Color BACK_MAIN_TRBL = (Color)SCREEN_COLORS.get("BACK_MAIN_TRBL");

    //【装置状態】･･･ 装備試験中表示欄の背景色は【RE状態】と兼用
    /**
     * 対応有り表示欄の背景色です。
     */
    public static final Color BACK_SUPPORT = (Color)SCREEN_COLORS.get("BACK_SUPPORT");

    /**
     * 新設中表示欄の背景色です。
     */
    public static final Color BACK_NEWLY = (Color)SCREEN_COLORS.get("BACK_NEWLY");

    //【警報状態】
    /**
     * スプレッドシート内の診断情報有りフラグ表示欄の背景色です。
     */
    public static final Color BACK_CHECK_SPRE = (Color)SCREEN_COLORS.get("BACK_CHECK_SPRE");

    /**
     * スプレッドシート内の警報マスク中表示欄の背景色です。
     */
    public static final Color BACK_ALARM_SPRE = (Color)SCREEN_COLORS.get("BACK_ALARM_SPRE");

    /**
     * スプレッドシート内の停電マスク中表示欄の背景色です。
     */
    public static final Color BACK_POWERFAIL_SPRE = (Color)SCREEN_COLORS.get("BACK_POWERFAIL_SPRE");

    /**
     * スプレッドシート内の多発警報マスク中表示欄の背景色です。
     */
    public static final Color BACK_MANY_SPRE = (Color)SCREEN_COLORS.get("BACK_MANY_SPRE");

    /**
     * スプレッドシート内のマスク解除情報の背景色です。
     */
    public static final Color BACK_CLEARINFO_SPRE = (Color)SCREEN_COLORS.get("BACK_CLEARINFO_SPRE");

    /**
     * スプレッドシート内の収容情報詳細、B 系装置情報の背景色です。
     */
    public static final Color BACK_ACCOM_INFO_SPRE = (Color)SCREEN_COLORS.get("BACK_ACCOM_INFO_SPRE");

    //【共有状態】･･･ 通信異常、停電、ENG(運転)、ENG(故障)用は【一般警報・状態】と兼用
    /**
     * B 系共有警報表示欄 (フラグ ON) の背景色です。
     */
    public static final Color BACK_BKUP = (Color)SCREEN_COLORS.get("BACK_BKUP");

    /**
     * 通信異常共有警報表示欄 (フラグ OFF) の背景色です。
     */
    public static final Color BACK_COMM_TRBL_OFF = (Color)SCREEN_COLORS.get("BACK_COMM_TRBL_OFF");

    /**
     * 停電共有警報表示欄 (フラグ OFF) の背景色です。
     */
    public static final Color BACK_POWERFAIL_OFF = (Color)SCREEN_COLORS.get("BACK_POWERFAIL_OFF");

    /**
     * ENG 共有状態表示欄 (フラグ OFF) の背景色です。
     */
    public static final Color BACK_ENG_OFF = (Color)SCREEN_COLORS.get("BACK_ENG_OFF");

    /**
     * B 系共有警報表示欄 (フラグ OFF) の背景色です。
     */
    public static final Color BACK_BKUP_OFF = (Color)SCREEN_COLORS.get("BACK_BKUP_OFF");

    //【B系警報(ビル状況一覧)】
    /**
     * スプレッドシート内の B 系 SMJ 警報の背景色です。
     */
    public static final Color BACK_SMJ_SPRE = (Color)SCREEN_COLORS.get("BACK_SMJ_SPRE");

    /**
     * スプレッドシート内の B 系 MJ 警報の背景色です。
     */
    public static final Color BACK_MJ_SPRE = (Color)SCREEN_COLORS.get("BACK_MJ_SPRE");

    /**
     * スプレッドシート内の B 系 MN 警報の背景色です。
     */
    public static final Color BACK_MN_SPRE = (Color)SCREEN_COLORS.get("BACK_MN_SPRE");

    /**
     * スプレッドシート内の B 系通信異常警報の背景色です。
     */
    public static final Color BACK_COMM_TRBL_SPRE = (Color)SCREEN_COLORS.get("BACK_COMM_TRBL_SPRE");

    /**
     * スプレッドシート内の B 系停電警報の背景色です。
     */
    public static final Color BACK_BKUP_POWERFAIL_SPRE = (Color)SCREEN_COLORS.get("BACK_BKUP_POWERFAIL_SPRE");

    //【停電情報表示画面】
    /**
     * マスクテキストボックスの背景色です。
     */
    public static final Color BACK_POWERFAIL_INFO = (Color)SCREEN_COLORS.get("BACK_POWERFAIL_INFO");

    //【ビル警報履歴】
    /**
     * 制御対象装置表示行の背景色です。
     */
    public static final Color BACK_CTRL_TARGET = (Color)SCREEN_COLORS.get("BACK_CTRL_TARGET");

    //【設備状態比較画面】
    /**
     * 発生／復旧警報表示行の背景色です。
     */
    public static final Color BACK_OCCR_RECVR = (Color)SCREEN_COLORS.get("BACK_OCCR_RECVR");

    //【デフォルト】
    /**
     * デフォルトの文字色です。
     */
    public static final Color CHAR_BASE = (Color)SCREEN_COLORS.get("CHAR_BASE");

    //【一般警報・状態】
    /**
     * 警報種別：SMJ の文字色です。
     */
    public static final Color CHAR_SMJ = (Color)SCREEN_COLORS.get("CHAR_SMJ");

    /**
     * 警報種別：SMJ 復旧時の文字色です。
     */
    public static final Color CHAR_SMJ_REST = (Color)SCREEN_COLORS.get("CHAR_SMJ_REST");

    /**
     * 警報種別：MJ の文字色です。
     */
    public static final Color CHAR_MJ = (Color)SCREEN_COLORS.get("CHAR_MJ");

    /**
     * 警報種別：MN の文字色です。
     */
    public static final Color CHAR_MN = (Color)SCREEN_COLORS.get("CHAR_MN");

    /**
     * 警報種別：ST の文字色です。
     */
    public static final Color CHAR_ST = (Color)SCREEN_COLORS.get("CHAR_ST");

    /**
     * 警報種別：US の文字色です。
     */
    public static final Color CHAR_US = (Color)SCREEN_COLORS.get("CHAR_US");

    /**
     * 警報種別：通信異常、通信異常共有警報表示欄 (フラグ ON) の文字色です。
     */
    public static final Color CHAR_COMM_TRBL = (Color)SCREEN_COLORS.get("CHAR_COMM_TRBL");

    /**
     * 警報種別：停電、停電共有警報表示欄 (フラグ ON) の文字色です。
     */
    public static final Color CHAR_POWERFAIL = (Color)SCREEN_COLORS.get("CHAR_POWERFAIL");

    /**
     * ENG 台数表示欄の文字色です。
     */
    public static final Color CHAR_ENG_PIECE = (Color)SCREEN_COLORS.get("CHAR_ENG_PIECE");

    /**
     * ENG 運転台数欄、ENG 運転状態、ENG 共有 (運転フラグ ON) の文字色です。
     */
    public static final Color CHAR_ENG_OPE = (Color)SCREEN_COLORS.get("CHAR_ENG_OPE");

    /**
     * ENG 故障台数欄、ENG 故障状態、ENG 共有 (故障フラグ ON) の文字色です。
     */
    public static final Color CHAR_ENG_TRBL = (Color)SCREEN_COLORS.get("CHAR_ENG_TRBL");

    /**
     * 復旧警報文字色です。
     */
    public static final Color CHAR_TRBL_REST = (Color)SCREEN_COLORS.get("CHAR_TRBL_REST");

    /**
     * 警報種別：DT の文字色です。
     */
    public static final Color CHAR_DT = (Color)SCREEN_COLORS.get("CHAR_DT");

    /**
     * 警報種別：DI の文字色です。
     */
    public static final Color CHAR_DI = (Color)SCREEN_COLORS.get("CHAR_DI");

    /**
     * 警報種別：その他の文字色です。
     */
    public static final Color CHAR_OTHER = (Color)SCREEN_COLORS.get("CHAR_OTHER");

    /**
     * 蓄電池充電状態表示欄の文字色です。
     */
    public static final Color CHAR_BAT_CHARGE = (Color)SCREEN_COLORS.get("CHAR_BAT_CHARGE");

    //【ビル状態】
    /**
     * ENG 設置状態表示欄の文字色です。
     */
    public static final Color CHAR_ENG_ESTA = (Color)SCREEN_COLORS.get("CHAR_ENG_ESTA");

    /**
     * 特定作業中表示欄 (フラグ ON) の文字色です。
     */
    public static final Color CHAR_SPE_WORK = (Color)SCREEN_COLORS.get("CHAR_SPE_WORK");

    /**
     * 入局中表示欄 (フラグ ON) の文字色です。
     */
    public static final Color CHAR_INTO_WORK = (Color)SCREEN_COLORS.get("CHAR_INTO_WORK");

    /**
     * 特定作業中表示欄 (フラグ OFF) の文字色です。
     */
    public static final Color CHAR_SPE_WORK_OFF = (Color)SCREEN_COLORS.get("CHAR_SPE_WORK_OFF");

    /**
     * 入局中表示欄 (フラグ OFF) の文字色です。
     */
    public static final Color CHAR_INTO_WORK_OFF = (Color)SCREEN_COLORS.get("CHAR_INTO_WORK_OFF");

    /**
     * スプレッドシート内の特定作業中表示欄の文字色です。
     */
    public static final Color CHAR_SPE_WORK_SPRE = (Color)SCREEN_COLORS.get("CHAR_SPE_WORK_SPRE");

    /**
     * スプレッドシート内の入局中表示欄の文字色です。
     */
    public static final Color CHAR_INTO_WORK_SPRE = (Color)SCREEN_COLORS.get("CHAR_INTO_WORK_SPRE");

    /**
     * 警報マスク中表示欄 (フラグ ON) の文字色です。
     */
    public static final Color CHAR_ALARM_MASK = (Color)SCREEN_COLORS.get("CHAR_ALARM_MASK");

    /**
     * 停電マスク中表示欄 (フラグ ON) の文字色です。
     */
    public static final Color CHAR_POWERFAIL_MASK = (Color)SCREEN_COLORS.get("CHAR_POWERFAIL_MASK");

    /**
     * 警報マスク中表示欄 (フラグ OFF) の文字色です。
     */
    public static final Color CHAR_ALARM_MASK_OFF = (Color)SCREEN_COLORS.get("CHAR_ALARM_MASK_OFF");

    /**
     * 停電マスク中表示欄 (フラグ OFF) の文字色です。
     */
    public static final Color CHAR_POWERFAIL_MASK_OFF = (Color)SCREEN_COLORS.get("CHAR_POWERFAIL_MASK_OFF");

    //【RE状態】
    /**
     * RE 試験中、装置試験中表示欄の文字色です。
     */
    public static final Color CHAR_TEST = (Color)SCREEN_COLORS.get("CHAR_TEST");

    /**
     * M 系異常表示欄の文字色です。
     */
    public static final Color CHAR_MAIN_TRBL = (Color)SCREEN_COLORS.get("CHAR_MAIN_TRBL");

    /**
     * 業務規制文字色です。
     */
    public static final Color CHAR_OPE_CTRL = (Color)SCREEN_COLORS.get("CHAR_OPE_CTRL");

    //【装置状態】
    /**
     * 装置試験中文字色です。
     */
    public static final Color CHAR_SOT_TEST = (Color)SCREEN_COLORS.get("CHAR_SOT_TEST");

    /**
     * 対応有り表示欄の文字色です。
     */
    public static final Color CHAR_SUPPORT = (Color)SCREEN_COLORS.get("CHAR_SUPPORT");

    /**
     * 新設中文字色です。
     */
    public static final Color CHAR_NEWLY = (Color)SCREEN_COLORS.get("CHAR_NEWLY");

    //【警報状態】
    /**
     * スプレッドシート内の診断情報有りフラグ表示欄 (診断有り) の文字色です。
     */
    public static final Color CHAR_CHECK_SPRE = (Color)SCREEN_COLORS.get("CHAR_CHECK_SPRE");

    /**
     * スプレッドシート内の診断情報有りフラグ表示欄 (採取中) の文字色です。
     */
    public static final Color CHAR_CHECK_COLLECT_SPRE = (Color)SCREEN_COLORS.get("CHAR_CHECK_COLLECT_SPRE");

    /**
     * スプレッド内警報マスク文字色です。
     */
    public static final Color CHAR_ALARM_SPRE = (Color)SCREEN_COLORS.get("CHAR_ALARM_SPRE");

    /**
     * スプレッド内停電マスク文字色です。
     */
    public static final Color CHAR_POWERFAIL_SPRE = (Color)SCREEN_COLORS.get("CHAR_POWERFAIL_SPRE");

    /**
     * スプレッド内多発マスク文字色です。
     */
    public static final Color CHAR_MANY_SPRE = (Color)SCREEN_COLORS.get("CHAR_MANY_SPRE");

    /**
     * スプレッドシート内のマスク情報 (抑止／解除) の文字色です。
     */
    public static final Color CHAR_CLEARINFO_SPRE = (Color)SCREEN_COLORS.get("CHAR_CLEARINFO_SPRE");

    //【共有状態】･･･通信異常、停電、ENG(運転)、ENG(故障)用は【一般警報・状態】と兼用
    /**
     * B 系警報表示欄 (フラグ ON) の文字色です。
     */
    public static final Color CHAR_BKUP = (Color)SCREEN_COLORS.get("CHAR_BKUP");

    /**
     * 通信異常共有警報表示欄 (フラグ OFF) の文字色です。
     */
    public static final Color CHAR_COMM_TRBL_OFF = (Color)SCREEN_COLORS.get("CHAR_COMM_TRBL_OFF");

    /**
     * 停電共有警報表示欄 (フラグ OFF) の文字色です。
     */
    public static final Color CHAR_POWERFAIL_OFF = (Color)SCREEN_COLORS.get("CHAR_POWERFAIL_OFF");

    /**
     * ENG 共有状態表示欄 (フラグ OFF) の文字色です。
     */
    public static final Color CHAR_ENG_OFF = (Color)SCREEN_COLORS.get("CHAR_ENG_OFF");

    /**
     * B 系共有警報表示欄 (フラグ OFF) の文字色です。
     */
    public static final Color CHAR_BKUP_OFF = (Color)SCREEN_COLORS.get("CHAR_BKUP_OFF");

    //【B系警報(ビル状況一覧)】
    /**
     * スプレッドシート内の B 系 SMJ 警報の文字色です。
     */
    public static final Color CHAR_SMJ_SPRE = (Color)SCREEN_COLORS.get("CHAR_SMJ_SPRE");

    /**
     * スプレッドシート内の B 系 MJ 警報の文字色です。
     */
    public static final Color CHAR_MJ_SPRE = (Color)SCREEN_COLORS.get("CHAR_MJ_SPRE");

    /**
     * スプレッドシート内の B 系 MN 警報の文字色です。
     */
    public static final Color CHAR_MN_SPRE = (Color)SCREEN_COLORS.get("CHAR_MN_SPRE");

    /**
     * スプレッドシート内の B 系通信異常警報の文字色です。
     */
    public static final Color CHAR_COMM_TRBL_SPRE = (Color)SCREEN_COLORS.get("CHAR_COMM_TRBL_SPRE");

    /**
     * スプレッドシート内の B 系停電警報の文字色です。
     */
    public static final Color CHAR_BKUP_POWERFAIL_SPRE = (Color)SCREEN_COLORS.get("CHAR_BKUP_POWERFAIL_SPRE");

    /**
     * スプレッドシート内の B 系放電警報の文字色です。
     */
    public static final Color CHAR_BKUP_DISCHARGE_SPRE = (Color)SCREEN_COLORS.get("CHAR_BKUP_DISCHARGE_SPRE");

    //【停電情報表示画面】
    /**
     * マスクテキストボックスの文字色です。
     */
    public static final Color CHAR_POWERFAIL_INFO = (Color)SCREEN_COLORS.get("CHAR_POWERFAIL_INFO");

    //【設備状態比較画面】
    /**
     * 設備無しの行の背景色です。
     */
    public static final Color BACK_NO_EQUIP = (Color)SCREEN_COLORS.get("BACK_NO_EQUIP");

    //【グレーアウト】
    /**
     * テキストフィールド、スプレッドシートグレーアウト時の背景色です。
     */
    public static final Color BACK_GRAY_OUT = (Color)SCREEN_COLORS.get("BACK_GRAY_OUT");

    //【確認ボタン】
    /**
     * 警報詳細画面の確認ボタンの色です。
     */
    public static final Color CONFIRM_BUTTON = (Color)SCREEN_COLORS.get("CONFIRM_BUTTON");

    //【電話連絡(NTT-F/FE)画面】
    /**
     * 接続された電話番号表示セルの背景色です。
     */
    public static final Color BACK_CALL_CELL = (Color)SCREEN_COLORS.get("BACK_CALL_CELL");

    //【端末管理用設定値】
    /**
     * 仮登録されたレコード表示行の前景色です。
     */
    public static final Color FORE_TEMPORARY_UPD = (Color)SCREEN_COLORS.get("FORE_TEMPORARY_UPD");

    /**
     * 非選択状態の選択肢の背景色です。
     */
    public static final Color BACK_DEFAULT_UNSELECT = (Color)SCREEN_COLORS.get("BACK_DEFAULT_UNSELECT");

    /**
     * 選択状態の選択肢の前景色です。
     */
    public static final Color FORE_DEFAULT_SELECTED = (Color)SCREEN_COLORS.get("FORE_DEFAULT_SELECTED");

    /**
     * 選択状態の選択肢の背景色です。
     */
    public static final Color BACK_DEFAULT_SELECTED = (Color)SCREEN_COLORS.get("BACK_DEFAULT_SELECTED");

    /**
     * 業拡有無表示の業拡有りの前景色です。
     */
    public static final Color FORE_GYOKAKU_ON = (Color)SCREEN_COLORS.get("FORE_GYOKAKU_ON");

    /**
     * 業拡有無表示の業拡無しの前景色です。
     */
    public static final Color FORE_GYOKAKU_OFF = (Color)SCREEN_COLORS.get("FORE_GYOKAKU_OFF");

    /**
     * 監視パターン変更有り時のテキストボックス前景色です。
     */
    public static final Color FORE_NEW_PTN = (Color)SCREEN_COLORS.get("FORE_NEW_PTN");

    /**
     * 監視パターン変更有り時のテキストボックス背景色です。
     */
    public static final Color BACK_NEW_PTN = (Color)SCREEN_COLORS.get("BACK_NEW_PTN");

    /**
     * 他社エンジン設定無し時の背景色です。
     */
    public static final Color BACK_OTHER_ENG = (Color)SCREEN_COLORS.get("BACK_OTHER_ENG");

    /**
     * 端末状態が異常、かつ予備端末切替異常時の前景色です。
     */
    public static final Color FORE_TROUBLE = (Color)SCREEN_COLORS.get("FORE_TROUBLE");

    /**
     * 仮削除されたレコード表示行の前景色です。
     */
    public static final Color FORE_TEMPORARY_DEL = (Color)SCREEN_COLORS.get("FORE_TEMPORARY_DEL");

    //【運転状態情報表示画面、診断情報表示画面】
    /**
     * スプレッドシート内の HTML 形式による表示欄の背景色です。
     */
    public static final Color BACK_HTML_SPRE = (Color)SCREEN_COLORS.get("BACK_HTML_SPRE");

    //【M系異常設備】
    /**
     * M 系異常設備の行の背景色です。
     */
    public static final Color BACK_MAIN_TRBL_LINE = (Color)SCREEN_COLORS.get("BACK_MAIN_TRBL_LINE");

    //【他装置診断有り】
    /**
     * スプレッドシート内の診断有りフラグ表示欄 (他装置診断有り) の文字色です。
     */
    public static final Color CHAR_CHECK_OTHER_SPRE = (Color)SCREEN_COLORS.get("CHAR_CHECK_OTHER_SPRE");

    //【警報確認一覧】
    /**
     * SMJ 警報発生ビルの文字色です。
     */
    public static final Color CHAR_SMJ_BUIL = (Color)SCREEN_COLORS.get("CHAR_SMJ_BUIL");

    /**
     * SMJ 警報発生ビルの背景色です。
     */
    public static final Color BACK_SMJ_BUIL = (Color)SCREEN_COLORS.get("BACK_SMJ_BUIL");

    /**
     * MJ 警報発生ビルの文字色です。
     */
    public static final Color CHAR_MJ_BUIL = (Color)SCREEN_COLORS.get("CHAR_MJ_BUIL");

    /**
     * MJ 警報発生ビルの背景色です。
     */
    public static final Color BACK_MJ_BUIL = (Color)SCREEN_COLORS.get("BACK_MJ_BUIL");

    /**
     * 通信異常警報発生ビルの文字色です。
     */
    public static final Color CHAR_COMM_TRBL_BUIL = (Color)SCREEN_COLORS.get("CHAR_COMM_TRBL_BUIL");

    /**
     * 通信異常警報発生ビルの背景色です。
     */
    public static final Color BACK_COMM_TRBL_BUIL = (Color)SCREEN_COLORS.get("BACK_COMM_TRBL_BUIL");

    /**
     * MN 警報発生ビルの文字色です。
     */
    public static final Color CHAR_MN_BUIL = (Color)SCREEN_COLORS.get("CHAR_MN_BUIL");

    /**
     * MN 警報発生ビルの背景色です。
     */
    public static final Color BACK_MN_BUIL = (Color)SCREEN_COLORS.get("BACK_MN_BUIL");

    /**
     * ST 警報発生ビルの文字色です。
     */
    public static final Color CHAR_ST_BUIL = (Color)SCREEN_COLORS.get("CHAR_ST_BUIL");

    /**
     * ST 警報発生ビルの背景色です。
     */
    public static final Color BACK_ST_BUIL = (Color)SCREEN_COLORS.get("BACK_ST_BUIL");

    /**
     * SMJ 警報復旧ビルの文字色です。
     */
    public static final Color CHAR_SMJ_BUIL_REST = (Color)SCREEN_COLORS.get("CHAR_SMJ_BUIL_REST");

    /**
     * SMJ 警報復旧ビルの背景色です。
     */
    public static final Color BACK_SMJ_BUIL_REST = (Color)SCREEN_COLORS.get("BACK_SMJ_BUIL_REST");

    /**
     * MJ 警報復旧ビルの文字色です。
     */
    public static final Color CHAR_MJ_BUIL_REST = (Color)SCREEN_COLORS.get("CHAR_MJ_BUIL_REST");

    /**
     * MJ 警報復旧ビルの背景色です。
     */
    public static final Color BACK_MJ_BUIL_REST = (Color)SCREEN_COLORS.get("BACK_MJ_BUIL_REST");

    /**
     * 通信異常警報復旧ビルの文字色です。
     */
    public static final Color CHAR_COMM_TRBL_BUIL_REST = (Color)SCREEN_COLORS.get("CHAR_COMM_TRBL_BUIL_REST");

    /**
     * 通信異常警報復旧ビルの背景色です。
     */
    public static final Color BACK_COMM_TRBL_BUIL_REST = (Color)SCREEN_COLORS.get("BACK_COMM_TRBL_BUIL_REST");

    /**
     * MN 警報復旧ビルの文字色です。
     */
    public static final Color CHAR_MN_BUIL_REST = (Color)SCREEN_COLORS.get("CHAR_MN_BUIL_REST");

    /**
     * MN 警報復旧ビルの背景色です。
     */
    public static final Color BACK_MN_BUIL_REST = (Color)SCREEN_COLORS.get("BACK_MN_BUIL_REST");

    /**
     * ST 警報復旧ビルの文字色です。
     */
    public static final Color CHAR_ST_BUIL_REST = (Color)SCREEN_COLORS.get("CHAR_ST_BUIL_REST");

    /**
     * ST 警報復旧ビルの背景色です。
     */
    public static final Color BACK_ST_BUIL_REST = (Color)SCREEN_COLORS.get("BACK_ST_BUIL_REST");

    //【自動配信有無】
    /**
     * 自動配信有無の情報を表示する場合の文字色です。
     */
    public static final Color CHAR_AUTO_DELIV_FLG = (Color)SCREEN_COLORS.get("CHAR_AUTO_DELIV_FLG");

    //【停電監視画面】
    /**
     * 業拡有無表示の業拡有りの文字色です。
     */
    public static final Color CHAR_GYOKAKU_ON = (Color)SCREEN_COLORS.get("CHAR_GYOKAKU_ON");

    /**
     * 更新ビル一覧のボタンで更新有りの時の文字色です。
     */
    public static final Color CHAR_RENEW_BUIL_ON = (Color)SCREEN_COLORS.get("CHAR_RENEW_BUIL_ON");

    /**
     * 更新ビル一覧のボタンで更新有りの時の背景色です。
     */
    public static final Color BACK_RENEW_BUIL_ON = (Color)SCREEN_COLORS.get("BACK_RENEW_BUIL_ON");

    //CW22-5004SI 追加開始
    //【受電形態表示画面】
    /**
     * 受電形態情報表示のビル受電形態情報欄の商用受電ビルの背景色です。
     */
    public static final Color BACK_SYOYO_BUIL = (Color)SCREEN_COLORS.get("BACK_SYOYO_BUIL");

    /**
     * 受電形態情報表示のビル受電形態情報欄の二次受電ビルの背景色です。
     */
    public static final Color BACK_NIJI_BUIL = (Color)SCREEN_COLORS.get("BACK_NIJI_BUIL");
    //CW22-5004SI 追加終了

    //v3_1-43 追加開始
    //【B系警報発生状況一覧画面】
    /**
     * B系警報発生状況一覧画面でB系監視中の時の背景色です。
     */
    public static final Color BACK_MAIN_MONITORING_LINE = (Color)SCREEN_COLORS.get("BACK_MAIN_MONITORING_LINE");
    //v3_1-43 追加終了

    //v3_2-35 追加開始
    //【オペレータ初動サポート一覧】
    /**
     *   ビル指定の条件で無効となった条件内容の文字色です。
     */
    public static final Color CHAR_INVAL_JOKEN = (Color)SCREEN_COLORS.get("CHAR_INVAL_JOKEN");

    //【オペレータ初動サポート一覧】
    /**
     *   定間隔計測開始エラー時の簡易しきい値一覧の行の文字色です。
     */
    public static final Color CHAR_ERR_TEIKAN_START = (Color)SCREEN_COLORS.get("CHAR_ERR_TEIKAN_START");

    //【オペレータ初動サポート一覧】
    /**
     *   簡易しきい値逸脱時に、条件に該当する装置が無かったときの簡易しきい値一覧の行の文字色です。
     */
    public static final Color CHAR_ERR_TIMEOUT_INVAL = (Color)SCREEN_COLORS.get("CHAR_ERR_TIMEOUT_INVAL");

    //【オペレータ初動サポート一覧】
    /**
     *   簡易しきい値逸脱通知後、アラーム確認待ち状態の簡易しきい値一覧の行の文字色です。
     */
    public static final Color CHAR_WAIT_KAKUNIN = (Color)SCREEN_COLORS.get("CHAR_WAIT_KAKUNIN");

    //【オペレータ初動サポート一覧】
    //【対応分類作成ウィザード】
    //【アラーム作成ウィザード】
    //【簡易しきい値作成ウィザード】
    //【アラーム通知画面】
    /**
     * 初期表示時の一覧表示エリアの背景色、スプレッドシートのデータ未設定行の背景色です。
     */
    public static final Color BACK_TABLE_AREA = (Color)SCREEN_COLORS.get("BACK_TABLE_AREA");


    //【対応分類・アラーム・簡易しきい値作成ウィザード】
    /**
     *   ウィザードのガイダンスの背景色です。
     */
    public static final Color BACK_GUIDANCE = (Color)SCREEN_COLORS.get("BACK_GUIDANCE");

    //【対応分類・アラーム・簡易しきい値作成ウィザード】
    /**
     *   ウィザードのステップの背景色です。
     */
    public static final Color BACK_STEP = (Color)SCREEN_COLORS.get("BACK_STEP");

    //【対応分類・アラーム・簡易しきい値作成ウィザード】
    /**
     *   ウィザードのカレントステップの背景色です。
     */
    public static final Color BACK_CURRENT_STEP = (Color)SCREEN_COLORS.get("BACK_CURRENT_STEP");

    //【対応分類・アラーム・簡易しきい値作成ウィザード】
    /**
     *   ウィザードの未設定ステップの背景色です。
     */
    public static final Color BACK_NOSETUP_STEP = (Color)SCREEN_COLORS.get("BACK_NOSETUP_STEP");

    //【対応分類・アラーム・簡易しきい値作成ウィザード】
    /**
     *   ウィザードの設定済みステップの背景色です。
     */
    public static final Color BACK_SETUP_STEP = (Color)SCREEN_COLORS.get("BACK_SETUP_STEP");

    /**
     *   ウィザードの現用チェックでエラーとなった場合の文字色です。
     */
    public static final Color CHAR_ERR_GENYOU = (Color)SCREEN_COLORS.get("CHAR_ERR_GENYOU");
    //v3_2-35 追加終了
    
    // IV-V1-2-3 追加開始
    // 【警報確認詳細画面】
    /**
     * 警報確認詳細画面でB系警報発生状態（ＭＪ）の背景色（小麦）です。
     */
    public static final Color BACK_MJ_ALARM_OFF = (Color)SCREEN_COLORS.get("BACK_MJ_ALARM_OFF");
    
    /**
     * 警報確認詳細画面でB系警報発生状態（ＭＪ）の背景色（赤）です。
     */
    public static final Color BACK_MJ_ALARM_ON = (Color)SCREEN_COLORS.get("BACK_MJ_ALARM_ON");
    
    /**
     * 警報確認詳細画面でB系警報発生状態（ＭＪ）の背景色（灰）です。
     */
    public static final Color BACK_MJ_ALARM_OTHER = (Color)SCREEN_COLORS.get("BACK_MJ_ALARM_OTHER");
    
    /**
     * 警報確認詳細画面でB系警報発生状態（ＭＪ）の文字色（灰）です。
     */
    public static final Color CHAR_MJ_ALARM_OFF = (Color)SCREEN_COLORS.get("CHAR_MJ_ALARM_OFF");
    
    /**
     * 警報確認詳細画面でB系警報発生状態（ＭＪ）の背景色（黒）です。
     */
    public static final Color CHAR_MJ_ALARM_ON = (Color)SCREEN_COLORS.get("CHAR_MJ_ALARM_ON");
    
    /**
     * 警報確認詳細画面でB系警報発生状態（ＭＮ）の背景色（小麦）です。
     */
    public static final Color BACK_MN_ALARM_OFF = (Color)SCREEN_COLORS.get("BACK_MN_ALARM_OFF");
    
    /**
     * 警報確認詳細画面でB系警報発生状態（ＭＮ）の背景色（橙）です。
     */
    public static final Color BACK_MN_ALARM_ON = (Color)SCREEN_COLORS.get("BACK_MN_ALARM_ON");
    
    /**
     * 警報確認詳細画面でB系警報発生状態（ＭＮ）の背景色（灰）です。
     */
    public static final Color BACK_MN_ALARM_OTHER = (Color)SCREEN_COLORS.get("BACK_MN_ALARM_OTHER");
    
    /**
     * 警報確認詳細画面でB系警報発生状態（ＭＮ）の文字色（灰）です。
     */
    public static final Color CHAR_MN_ALARM_OFF = (Color)SCREEN_COLORS.get("CHAR_MN_ALARM_OFF");
    
    /**
     * 警報確認詳細画面でB系警報発生状態（ＭＮ）の文字色（黒）です。
     */
    public static final Color CHAR_MN_ALARM_ON = (Color)SCREEN_COLORS.get("CHAR_MN_ALARM_ON");
    
    /**
     * 警報確認詳細画面でB系警報発生状態（通信異常）の背景色（小麦）です。
     */
    public static final Color BACK_COMMTROUBLE_ALARM_OFF = (Color)SCREEN_COLORS.get("BACK_COMMTROUBLE_ALARM_OFF");
    
    /**
     * 警報確認詳細画面でB系警報発生状態（通信異常）の背景色（赤）です。
     */
    public static final Color BACK_COMMTROUBLE_ALARM_ON = (Color)SCREEN_COLORS.get("BACK_COMMTROUBLE_ALARM_ON");
    
    /**
     * 警報確認詳細画面でB系警報発生状態（通信異常）の文字色（灰）です。
     */
    public static final Color CHAR_COMMTROUBLE_ALARM_OFF = (Color)SCREEN_COLORS.get("CHAR_COMMTROUBLE_ALARM_OFF");
    
    /**
     * 警報確認詳細画面でB系警報発生状態（通信異常）の文字色（黒）です。
     */
    public static final Color CHAR_COMMTROUBLE_ALARM_ON = (Color)SCREEN_COLORS.get("CHAR_COMMTROUBLE_ALARM_ON");
    // IV-V1-2-3 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private ScreenColorConstants() {
    }

}

/*
 * $Log: ScreenColorConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
