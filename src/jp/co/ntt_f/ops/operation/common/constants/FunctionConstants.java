package jp.co.ntt_f.ops.operation.common.constants;

/**
 * <p>[概 要] 配信・業務サーバで設定する送信元機能名の定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2008/01/21 v3_2-35 変更</p>
 * <p>Copyright(c) 2005,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 貞祥
 * @author 2008/01/21 米谷 幸城 v3_2-35 追加
 */
public final class FunctionConstants {

    /**
     * 警報マスク管理の機能名を表します。
     */
    public static final String ALARMMSK_MANAGE_NM = "警報マスク管理機能";

    /**
     * 警報マスク管理機能の機能ＩＤを表します。
     */
    public static final String ALARMMSK_MANAGE_ID = "A1301";

    // v3_2-35 追加開始
    /**
     * 激甚切替定間隔計測開始機能の機能名を表します。
     */
    public static final String SVRECHANGE_REGINTMEAS_START_NM = "激甚時切替定間隔計測開始機能";

    /**
     * 激甚切替定間隔計測開始機能の機能IDを表します。
     */
    public static final String SVRECHANGE_REGINTMEAS_START_ID = "M0701";

    /**
     * 激甚切戻定間隔計測開始機能の機能名を表します。
     */
    public static final String SVRERECOV_REGINTMEAS_START_NM = "激甚時切戻定間隔計測開始機能";

    /**
     * 激甚切戻定間隔計測開始機能の機能IDを表します。
     */
    public static final String SVRERECOV_REGINTMEAS_START_ID = "M0702";
    //v_3-2-35 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] インスタンス生成不可です。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private FunctionConstants() {
    }

}

/*
 * $Log: FunctionConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
