package jp.co.ntt_f.ops.publishing.common.constants;

/**
 * <p>[概 要] 配信SVで使用する機能名を管理します。</p>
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
public final class PublishingFunctionNameConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PublishingFunctionNameConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 初期処理機能名です。
     */
    public static final String NOTIFICATION_INITIALIZER = "初期処理機能";

    /**
     * 終了処理機能名です。
     */
    public static final String NOTIFICATION_FINALIZER = "終了処理機能";

    /**
     * 配信先振分機能名です。
     */
    public static final String ALARM_DISPATCHER = "配信先振分機能";

    /**
     * 端末配信機能名です。
     */
    public static final String ALARM_PUBLISHER = "端末配信機能";

    /**
     * ヘルスチェック管理機能名です。
     */
    public static final String HEALTHCHECK_MANAGER = "ヘルスチェック管理機能";

    /**
     * ヘルスチェック応答機能名です。
     */
    public static final String HEALTHCHECK_REPLY = "ヘルスチェック応答機能";

    /**
     * 端末配信管理機能名です。
     */
    public static final String PUBLISHER_MANAGER = "端末配信管理機能";

    /**
     * 端末接続機能名です。
     */
    public static final String TERMINAL_CONNECT = "端末接続機能";

    /**
     * 端末切断機能名です。
     */
    public static final String TERMINAL_DISCNCT = "端末切断機能";

    /**
     * 初期ロード管理機能名です。
     */
    public static final String LOADER_MANAGER = "初期ロード管理機能";

    /**
     * 初期ロード実行機能名です。
     */
    public static final String LOADER_ACTION = "初期ロード実行機能";

    /**
     * 初期ロード並列処理機能名です。
     */
    public static final String PARALLEL_LOADER = "初期ロード並列処理機能";

    /**
     * 初期ロード要求機能名です。
     */
    public static final String LOADER_REQUEST = "初期ロード要求機能";

    /**
     * 予備端末切替要求機能名です。
     */
    public static final String SPARE_CHANGE_REQUEST = "予備端末切替要求機能";

    /**
     * 予備端末切替機能名です。
     */
    public static final String SPARE_CHANGER = "予備端末切替機能";

    /**
     * 激甚切替管理機能名です。
     */
    public static final String SVRE_CHANGE_MANAGER = "激甚切替管理機能";

    /**
     * 配信SVメッセージ通知機能名です。
     */
    public static final String MESSAGE_NOTICE = "配信SVメッセージ通知機能";

    /**
     * 監視SV再接続機能名です。
     */
    public static final String MONITORING_RECONNECT = "監視SV再接続機能";

    /**
     * 監視配信間電文変換機能名です。
     */
    public static final String MESSAGE_CHANGE = "監視配信間電文変換機能";

    /**
     * 配信接続要求機能名です。
     */
    public static final String PUBLISHING_CONNECT_REQUEST = "配信接続要求機能";

    /**
     * 配信切断要求機能名です。
     */
    public static final String PUBLISHING_DISCONNECT_REQUEST = "配信切断要求機能";

    /**
     * データ反映初期ロード要求機能名です。
     */
    public static final String DATA_REFLECT_INIT_LOAD_REQUEST = "データ反映初期ロード要求機能";

    // II-V1-5-2 追加開始
    /**
     * 配信サーバ端末要求処理同時実行数制限機能名です。
     */
    public static final String TERM_REQUEST_LIMIT =
                                            "配信サーバ端末要求処理同時実行数制限機能";
    // II-V1-5-2 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private PublishingFunctionNameConstants() {
    }

}

/*
 * $Log: PublishingFunctionNameConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */