package jp.co.ntt_f.ops.publishing.common.constants;

/**
 * <p>[概 要] 配信SVで使用する機能IDを管理します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7, WebLogic 10.3.5</p>
 * <p>[履 歴] 2012/03/08 II-V1-5-2 変更</p>
 * <p>Copyright(c) 2005, 2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大藪 有理
 * @author 2012/03/08 林 範そく II-V1-5-2 変更
 */
public final class PublishingFunctionIdConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PublishingFunctionIdConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 初期処理機能IDです。
     */
    public static final String NOTIFICATION_INITIALIZER = "B0101";

    /**
     * 終了処理機能IDです。
     */
    public static final String NOTIFICATION_FINALIZER = "B0102";

    /**
     * 配信先振分機能IDです。
     */
    public static final String ALARM_DISPATCHER = "B0103";

    /**
     * 端末配信機能IDです。
     */
    public static final String ALARM_PUBLISHER = "B0104";

    /**
     * ヘルスチェック管理機能IDです。
     */
    public static final String HEALTHCHECK_MANAGER = "B0105";

    /**
     * ヘルスチェック応答機能IDです。
     */
    public static final String HEALTHCHECK_REPLY = "B0128";

    /**
     * 端末配信管理機能IDです。
     */
    public static final String PUBLISHER_MANAGER = "B0106";

    /**
     * 端末接続機能IDです。
     */
    public static final String TERMINAL_CONNECT = "B0107";

    /**
     * 端末切断機能IDです。
     */
    public static final String TERMINAL_DISCNCT = "B0131";

    /**
     * 初期ロード管理機能IDです。
     */
    public static final String LOADER_MANAGER = "B0122";

    /**
     * 初期ロード実行機能IDです。
     */
    public static final String LOADER_ACTION = "B0134";

    /**
     * 初期ロード並列処理機能IDです。
     */
    public static final String PARALLEL_LOADER = "B0108";

    /**
     * 初期ロード要求機能IDです。
     */
    public static final String LOADER_REQUEST = "B0109";

    /**
     * 予備端末切替要求機能IDです。
     */
    public static final String SPARE_CHANGE_REQUEST = "B0126";

    /**
     * 予備端末切替機能IDです。
     */
    public static final String SPARE_CHANGER = "B0111";

    /**
     * 激甚切替管理機能IDです。
     */
    public static final String SVRE_CHANGE_MANAGER = "B0116";

    /**
     * 配信SVメッセージ通知機能IDです。
     */
    public static final String MESSAGE_NOTICE = "B0119";

    /**
     * 監視SV再接続機能IDです。
     */
    public static final String MONITORING_RECONNECT = "B0127";

    /**
     * 監視配信間電文変換機能IDです。
     */
    public static final String MESSAGE_CHANGE = "B0135";

    /**
     * 配信接続要求機能IDです。
     */
    public static final String PUBLISHING_CONNECT_REQUEST = "B0132";

    /**
     * 配信切断要求機能IDです。
     */
    public static final String PUBLISHING_DISCONNECT_REQUEST = "B0133";

    /**
     * データ反映初期ロード要求機能IDです。
     */
    public static final String DATA_REFLECT_INIT_LOAD_REQUEST = "B0121";

    // II-V1-5-2 追加開始
    /**
     * 個人ユーザ更新機能IDです。
     */
    public static final String PERSONAL_USER_UPDATE = "B0137";

    /**
     * 配信サーバ端末要求処理同時実行数制限機能IDです。
     */
    public static final String TERM_REQUEST_LIMIT = "B0138";
    // II-V1-5-2 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private PublishingFunctionIdConstants() {
    }

}

/*
 * $Log: PublishingFunctionIdConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
