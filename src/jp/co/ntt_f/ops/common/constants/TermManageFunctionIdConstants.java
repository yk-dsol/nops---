package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 監視端末管理業務で使用する機能IDを管理します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] CWK2-0169MA 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/09/07 西田 淳 初版
 */
public final class TermManageFunctionIdConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TermManageFunctionIdConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 監視状況表示（監視端末）
     */
    public static final String DISP_MONITOR_STTN_MONITOR_TERM = "B0201";

    /**
     * 監視パターン保存
     */
    public static final String SAVE_MONITOR_PATTERN = "B0202";

    /**
     * 監視区域表示
     */
    public static final String DISP_MONITOR_AREA = "B0203";

    /**
     * 監視区域表示（予備端末）
     */
    public static final String DISP_MONITOR_AREA_SPARE_TERM = "B0204";

    /**
     * 監視設備表示
     */
    public static final String DISP_MONITOR_EQUIP = "B0205";

    /**
     * 監視端末登録
     */
    public static final String ENTRY_MONITOR_TERM = "B0206";

    /**
     * 端末グループ設定
     */
    public static final String SETUP_TERM_GROUP = "B0207";

    /**
     * 端末構成設定
     */
    public static final String SETUP_TERM_COMPOSE = "B0208";

    /**
     * 監視区域設定(監視端末)
     */
    public static final String SETUP_MONITOR_AREA_MONITOR_TERM = "B0209";

    /**
     * ピンポイント端末設定
     */
    public static final String SETUP_PPNT_TERM = "B0210";

    /**
     * 新設中設備監視設定
     */
    public static final String SETUP_NEW_EQUIP_MONITOR = "B0211";

    /**
     * 監視パターン設定
     */
    public static final String SETUP_MONITOR_PATTERN = "B0212";

    /**
     * 監視設定状況表示（お客様端末）
     */
    public static final String DISP_MONITOR_SETUP_STTN_CUST_TERM = "B0214";

    /**
     * お客様端末登録
     */
    public static final String ENTRY_CUST_TERM = "B0215";

    /**
     * 監視区域設定(お客様端末)
     */
    public static final String SETUP_MONITOR_AREA_CUST_TERM = "B0216";

    /**
     * 他社資産情報設定
     */
    public static final String SETUP_OTHER_CO_ASST_INFO = "B0217";

    /**
     * 他社資産エンジン解除設定
     */
    public static final String SETUP_OTHER_CO_ASST_ENG = "B0218";

    /**
     * ヘルスチェック応答機能
     */
    public static final String HEALTH_CHECK_EVENT_THREAD = "B0128";

    /**
     * 配信接続要求機能
     */
    public static final String PUBLISHING_CONNECT = "B0132";

    /**
     * 配信切断要求機能
     */
    public static final String PUBLISHING_DISCONNECT_FINALIZER = "B0133";

    /**
     * 警報確認設定（統制）
     */
    public static final String SETUP_ALARM_CONFIRM_CTRL_TERM = "B0301";

    /**
     * 監視区域表示（災対・情報表示・お客様監視）
     */
    public static final String DISP_MONITOR_AREA_MESR_INFO_CUST_TERM = "B0302";

    /**
     * 監視区域設定（災対・情報表示・お客様監視）
     */
    public static final String SETUP_MONITOR_AREA_MESR_INFO_CUST_TERM = "B0303";

    /**
     * 警報確認設定（災対・情報表示・お客様監視）
     */
    public static final String SETUP_ALARM_CONFIRM_MESR_INFO_CUST_TERM = "B0304";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private TermManageFunctionIdConstants() {
    }

}

/*
 * $Log: TermManageFunctionIdConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
