package jp.co.ntt_f.ops.base.services.control;

/**
 * <p>[概 要] AdhocConfigMap から設定値を取得するためのキーを定義します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスはインスタンス化できません。また、このクラスに
 *            定義される定数も全て String オブジェクトのため不変となります。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2005/01/10 CWK2-0091PT 対応。</p>
 * <p>        2006/04/13 CWK2-0037SI4 対応。</p>
 * <p>        2006/11/10 CWK2-0012S後 対応。</p>
 * <p>        2009/08/19 v4-3-2 追加</p>
 * <p>        2010/12/07 v4-01 変更</p>
 * <p>        2012/03/08 II-V1-5-2 変更</p>
 * <p>        2012/06/18 II-V1-5-7 変更</p>
 * <p>        2015/03/17 故障管理ID:0002117 対応</p>
 * <p>        2017/11/30 III-V1-5-11 変更</p>
 * <p>        2020/02/04 III-V2-1 変更</p>
 * <p>Copyright(c) 2005,2020 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 * @author 2006/04/13 西村 正英 CWK2-0037SI4 対応
 * @author 2006/11/10 重井 真   CWK2-0012S後 対応
 * @author 2009/08/19 阿部 雄太 v4-3-2 追加
 * @author 2010/12/07 方 頴慧 v4-01 変更
 * @author 2012/03/08 林 範そく II-V1-5-2 変更
 * @author 2012/06/18 林 範そく II-V1-5-7 変更
 * @author 2015/03/17 飯島 健一 故障管理ID:0002117 変更
 * @author 2017/11/30 陳 ろ III-V1-5-11 変更
 * @author 2020/02/04 鈴木 蒼也 III-V2-1 変更
 */
public final class AdhocConfigMapKeys {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AdhocConfigMapKeys.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * サーバ種別を取得するためのキーです。
     */
    public static final String SERVER_SBT = "SERVER_SBT";

    /**
     * アプリケーション名を取得するためのキーです。
     */
    public static final String APP_NAME = "APP_NAME";

    /**
     * メッセージテンプレート名を取得するためのキーです。
     */
    public static final String MESSAGE_TEMPLATE = "MESSAGE_TEMPLATE";

    /**
     * 自ホストの IP アドレスを取得するためのキーです。
     */
    public static final String HOST_ADDRESS = "HOST_ADDRESS";

    /**
     * 自ホストのホスト名を取得するためのキーです。
     */
    public static final String HOST_NAME = "HOST_NAME";

    /**
     * システム基盤を示す機能名を取得するためのキーです。
     */
    public static final String BASE_FUNCTION_NAME = "BASE_FUNCTION_NAME";

    /**
     * システム基盤を示すユーザ ID を取得するためのキーです。
     */
    public static final String BASE_USER_ID = "BASE_USER_ID";

    /**
     * SOPHIA の RMI のポート番号のキーです。
     */
    public static final String SOPHIA_RMI_PORT = "SOPHIA_RMI_PORT";

    /**
     * データ作成機能における CSV ファイルの出力先となるディレクトリです。
     */
    public static final String DATA_SAKUSEI_CSVPATH = "DATA_SAKUSEI_CSVPATH";

    /**
     * データ作成機能における WK・差分テーブルのスキーマ名(東)です。
     */
    public static final String DATA_SAKUSEI_WKSCHEMA_EAST = "DATA_SAKUSEI_WKSCHEMA_EAST";

    /**
     * データ作成機能における WK・差分テーブルのスキーマ名(西)です。
     */
    public static final String DATA_SAKUSEI_WKSCHEMA_WEST = "DATA_SAKUSEI_WKSCHEMA_WEST";

    /**
     * データ作成機能における 設備監視のスキーマ名(東)です。
     */
    public static final String DATA_SAKUSEI_KANSHISCHEMA_EAST = "DATA_SAKUSEI_KANSHISCHEMA_EAST";

    /**
     * データ作成機能における 設備監視のスキーマ名(西)です。
     */
    public static final String DATA_SAKUSEI_KANSHISCHEMA_WEST = "DATA_SAKUSEI_KANSHISCHEMA_WEST";

    /**
     * IE の実行ファイルパスを取得するためのキーです。
     */
    public static final String IE_FILE_PATH = "IE_FILE_PATH";

    /**
     * システムフォルダパスを取得するためのキーです。
     */
    public static final String SYSTEM_FOLDER_PATH = "SYSTEM_FOLDER_PATH";

    // CWK2-0037SI4 追加開始
    // III-V1-5-11 変更開始
    ///**
    // * 東 OPC の保守支援 Web のホスト名です。
    // */
    //public static final String EAST_OPC_HOST_NAME = "EAST_OPC_HOST_NAME";

    ///**
    // * 西 OPC の保守支援 Web のホスト名です。
    // */
    //public static final String WEST_OPC_HOST_NAME = "WEST_OPC_HOST_NAME";
    /**
     * 現用サイト東OPCの保守支援Webのホスト名です。
     */
    public static final String P_EAST_OPC_HOST_NAME = "P_EAST_OPC_HOST_NAME";

    /**
     * 現用サイト西OPCの保守支援Webのホスト名です。
     */
    public static final String P_WEST_OPC_HOST_NAME = "P_WEST_OPC_HOST_NAME";
    /**
     * 予備サイト東OPCの保守支援Webのホスト名です。
     */
    public static final String S_EAST_OPC_HOST_NAME = "S_EAST_OPC_HOST_NAME";

    /**
     * 予備サイト西OPCの保守支援Webのホスト名です。
     */
    public static final String S_WEST_OPC_HOST_NAME = "S_WEST_OPC_HOST_NAME";
    // III-V1-5-11 変更終了

    /**
     *保守支援 Web のサーブレットパスです。
     */
    public static final String SERVLET_PATH = "SERVLET_PATH";
    // CWK2-0037SI4 追加終了

    /**
     * 保守支援WebB・設備情報 の URL です。
     */
    public static final String URL_EQUIP_INFO = "URL_EQUIP_INFO";

    /**
     * 保守支援WebB・ビル情報 の URL です。
     */
    public static final String URL_BIL_INFO = "URL_BIL_INFO";

    /**
     * 保守支援WebA・作業計画一覧表示 の URL です。
     */
    public static final String URL_WORK_PLAN_LIST_DISP = "URL_WORK_PLAN_LIST_DISP";

    /**
     * 保守支援WebB・警報マスク の URL です。
     */
    public static final String URL_ALARM_MASK = "URL_ALARM_MASK";

    /**
     * 保守支援WebB・周知・規制情報 の URL です。
     */
    public static final String URL_COMKNOW_RGLT_INFO = "URL_COMKNOW_RGLT_INFO";

    /**
     * 保守支援WebA・定時計測表示機能 の URL です。
     */
    public static final String URL_FIXTIME_MEAS_DISP_FUNC = "URL_FIXTIME_MEAS_DISP_FUNC";

    /**
     * Ｐ－ＣＡＤ・ＣＡＤ情報表示 の URL です。
     */
    public static final String URL_CAD_INFO_DISP = "URL_CAD_INFO_DISP";

    /**
     * 保守WebA・災害対策用設備情報一覧画面 の URL です。
     */
    public static final String URL_EMERGENCY_MACHINE_LIST_DISP = "URL_EMERGENCY_MACHINE_LIST_DISP";

    // v4-3-2追加開始
    /**
     * 保守支援Web・故障対応レポート の URL です。
     */
    public static final String URL_TRBL_SUPPORT = "URL_TRBL_SUPPORT";
    // v4-3-2追加終了

    // II-V1-5-7 追加開始
    /**
     * 保守支援Web・地域設定画面（ポータルメニュー）の URL です。
     */
    public static final String URL_SET_AREA = "URL_SET_AREA";

    /**
     * 保守支援Web・地図情報表示画面（ポータルメニュー以外）の URL です。
     */
    public static final String URL_MAP_INFO = "URL_MAP_INFO";
    // II-V1-5-7 追加終了
    
    // III-V2-1 追加開始
    /**
     * 作業警報判別機能 の URL です。
     */
    public static final String URL_WORK_ALARM_JUDGE = "URL_WORK_ALARM_JUDGE";
    // III-V2-1 追加終了

    /**
     * CTI サーバのファイル出力先ディレクトリを取得するためのキーです。
     */
    public static final String CTI_SENDFILE_PATH = "CTI_SENDFILE_PATH";

    /**
     * メール本文に編集する保守支援WebURLを取得するためのキーです。
     */
    public static final String MAINTENANCE_SUPPORT_WEB_URL = "MAINTENANCE_SUPPORT_WEB_URL";

    /**
     * LUTiサーバのＩＰアドレスを取得するためのキーです。
     */
    public static final String LUTi_SERVER_IP_ADDRESS = "LUTi_SERVER_IP_ADDRESS";

    /**
     * 添付ファイルの格納用のパスを取得するためのキーです。
     */
    public static final String CTI_SPOOLWORK_PATH = "CTI_SPOOLWORK_PATH";

    /**
     * ダブルバッファリングされた 1 行中りの描画時間 ( ミリ秒 ) を取得するためのキーです。
     */
    public static final String BUFFERED_ADD_ROW_MSEC = "BUFFERED_ADD_ROW_MSEC";

    /**
     * 通常時の 1 行中りの描画時間 ( ミリ秒 ) を取得するためのキーです。
     */
    public static final String USUALLY_ADD_ROW_MSEC = "USUALLY_ADD_ROW_MSEC";

    // CWK2-0037SI4 追加開始
    /**
     * 複数行選択の上限を取得するためのキーです。
     */
    public static final String SELECT_UPPER_LIMIT_VALUE = "SELECT_UPPER_LIMIT_VALUE";
    // CWK2-0037SI4 追加終了

    // CWK2-0012S後 追加開始
    /**
     * COM 呼び出し後の待機時間を取得するためのキーです。
     */
    public static final String WAIT_AFTER_COM_INVOCATION = "WAIT_AFTER_COM_INVOCATION";
    // CWK2-0012S後 追加終了

    // v4-01 追加開始
    /**
     * ＳＬＵホスト名繰り返し最大数を取得するためのキーです。
     */
    public static final String SLU_HOSTNMLST_MAX = "SLU_HOSTNMLST_MAX";

    /**
     * ＭＬＵホスト名繰り返し最大数を取得するためのキーです。
     */
    public static final String MLU_HOSTNMLST_MAX = "MLU_HOSTNMLST_MAX";

    /**
     * ＦＵホスト名繰り返し最大数を取得するためのキーです。
     */
    public static final String FU_HOSTNMLST_MAX = "FU_HOSTNMLST_MAX";
    // v4-01 追加終了

    // II-V1-5-2 追加開始
    /**
     * 配信サーバ処理同時実行制限数を取得するためのキーです。
     */
    public static final String TERM_REQUEST_LIMIT_NUM = "TERM_REQUEST_LIMIT_NUM";
    // II-V1-5-2 追加終了

    // 故障管理ID:0002117 追加開始
    /**
     * シーケンス番号生成処理のファイルへの読み込み、書き込み処理の
     * リトライ回数を設定するキーです。
     */
    public static final String SEQNUM_FILE_IO_RETRY_NUM = "SEQNUM_FILE_IO_RETRY_NUM";

    /**
     * シーケンス番号生成処理のファイルへの読み込み、書き込み処理の
     * リトライ間隔を設定するキーです。
     */
    public static final String SEQNUM_FILE_IO_RETRY_INTERVAL = "SEQNUM_FILE_IO_RETRY_INTERVAL";
    // 故障管理ID:0002117 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private AdhocConfigMapKeys() {
    }

}

/*
 * $Log: AdhocConfigMapKeys.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
