package jp.co.ntt_f.ops.client.common.util.misc;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.Date;
// III-V1-5-11 追加行
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
// III-V1-5-11 追加開始
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
// III-V1-5-11 追加終了
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
// III-V1-5-11 追加開始
import jp.co.ntt_f.ops.client.base.exception.ClientTimeoutException;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
// III-V1-5-11 追加終了
//III-V1-5-1 追加行
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.common.constants.OperatingSiteFlgConstants;
// III-V1-5-11 追加開始
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.message.cs.common.SsoBrowserGetOpcSbtCdReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.common.SsoBrowserGetOpcSbtCdReqMsgBO;
// III-V1-5-11 追加終了
// III-V1-5-1 削除開始
//// CWK2-0037SI4 追加行
//import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
// III-V1-5-1 削除終了
import jp.co.nttcom.parts.io.MessageHandlingHelper;
// CWK2-0244PT2 追加行
import jp.co.nttf.sso.common.SSOConst;
import jp.co.nttf.sso.wrapper.SSOFacade;

/**
 * <p>[概 要] 認証ＡＰＩを通してブラウザを起動します。</p>
 * <p>[詳 細] 認証ＡＰＩ（SSOFacade）のstartupBrowserを起動します。</p>
 * <p>[備 考] 認証ＡＰＩへはアクセスチケットを渡すことによりＳＳＯを実現します。</p>
 * <p>[同 期] スレッドセーフ - このクラスは static メソッドのみ提供しますが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] JavaSE8</p>
 * <p>[履 歴] 2006/04/13 CWK2-0037SI4 対応。<br>
 *            2006/06/22 CWK2-0244PT2 対応。<br>
 *            2009/08/19 v4-3-2 追加。<br>
 *            2012/06/18 II-V1-5-7 変更。<br>
 *            2017/05/19 III-V1-5-1 変更。<br>
 *            2017/11/30 III-V1-5-11 変更。<br>
 *            2020/02/04 III-V2-1 変更。<br>
 *            2026/03/06 IV-V1-2-1 対応。</p>
 * <p>Copyright(c) 2004,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.7 $</p>
 * @author 福井 紀隆
 * @author 2006/04/13 西村 正英 CWK2-0037SI4 対応
 * @author 2006/06/22 西村 正英 CWK2-0244PT2 対応
 * @author 2009/08/19 阿部 雄太 v4-3-2 追加
 * @author 2012/06/18 林 範そく II-V1-5-7 変更
 * @author 2017/05/19 李 恵真 III-V1-5-1 変更
 * @author 2017/11/30 陳 ろ III-V1-5-11 変更
 * @author 2020/02/04 鈴木 蒼也 III-V2-1 変更
 * @author 2026/03/06 久保田 萌実 IV-V1-2-1 対応
 */
public final class SsoBrowserLauncher {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SsoBrowserLauncher.java,v 1.7 2017/06/09 08:48:47 h-lee Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
        .getMessageHandlingHelper(SsoBrowserLauncher.class);

    // III-V1-5-11 追加開始
    /**
     * 機能名です。
     */
    private static final String FUNCTION_NAME = "共通機能（ブラウザ起動）";

    /**
     * 通信異常（接続異常）の場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_CONNECT_EXCEPTION = "LZ00102";

    /**
     * 通信異常（タイムアウト）の場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_CONNECT_TIMEOUT = "LZ00103";

    /**
     * 東西OPC識別CDの取得が異常の場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String GET_OPC_ERROR = "LZ00128";

    /**
     * システム異常の場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_EXCEPTION = "LZ00104";

    /**
     * 接続時タイムアウト、通信異常の時にメッセージに付与するパラメータです。
     */
    private static final String[] MESSAGE_PARAM = {"端末～業務サーバ"};
    // III-V1-5-11 追加終了

    /**
     * 周知規制情報表示区分（「ビル」起動）を表します。
     */
    public static final int TYPE_URL_COMKNOW_RGLT_INFO_BILL = 1;

    /**
     * 周知規制情報表示区分（「設備」起動）を表します。
     */
    public static final int TYPE_URL_COMKNOW_RGLT_INFO_EQUIP = 2;

    // CWK2-0037SI4 追加開始
    // III-V1-5-11 変更開始
    ///**
    // * 東 OPC の保守支援 Web のホスト名です。
    // */
    //public static final String EAST_OPC_HOST_NAME = AdhocConfigMap
        //.get(AdhocConfigMapKeys.EAST_OPC_HOST_NAME);

    ///**
    // * 西 OPC の保守支援 Web のホスト名です。
    // */
    //public static final String WEST_OPC_HOST_NAME = AdhocConfigMap
        //.get(AdhocConfigMapKeys.WEST_OPC_HOST_NAME);
    /**
     * 現用サイト東OPCの保守支援Webのホスト名です。
     */
    public static final String P_EAST_OPC_HOST_NAME =
            AdhocConfigMap.get(AdhocConfigMapKeys.P_EAST_OPC_HOST_NAME);

    /**
     * 現用サイト西OPCの保守支援Webのホスト名です。
     */
    public static final String P_WEST_OPC_HOST_NAME =
            AdhocConfigMap.get(AdhocConfigMapKeys.P_WEST_OPC_HOST_NAME);
    /**
     * 予備サイト東OPCの保守支援Webのホスト名です。
     */
    public static final String S_EAST_OPC_HOST_NAME =
            AdhocConfigMap.get(AdhocConfigMapKeys.S_EAST_OPC_HOST_NAME);

    /**
     * 予備サイト西OPCの保守支援Webのホスト名です。
     */
    public static final String S_WEST_OPC_HOST_NAME =
            AdhocConfigMap.get(AdhocConfigMapKeys.S_WEST_OPC_HOST_NAME);
    // III-V1-5-11 変更終了

    /**
     *保守支援 Web のサーブレットパスです。
     */
    public static final String SERVLET_PATH = AdhocConfigMap
        .get(AdhocConfigMapKeys.SERVLET_PATH);
    // CWK2-0037SI4 追加終了

    /**
     * 保守支援WebB・設備情報 の URL です。
     */
    private static final String URL_EQUIP_INFO = AdhocConfigMap
        .get(AdhocConfigMapKeys.URL_EQUIP_INFO);

    /**
     * 保守支援WebB・ビル情報 の URL です。
     */
    private static final String URL_BIL_INFO = AdhocConfigMap
        .get(AdhocConfigMapKeys.URL_BIL_INFO);

    /**
     * 保守支援WebA・作業計画一覧表示 の URL です。
     */
    private static final String URL_WORK_PLAN_LIST_DISP = AdhocConfigMap
        .get(AdhocConfigMapKeys.URL_WORK_PLAN_LIST_DISP);

    /**
     * 保守支援WebA・災害対策用設備情報一覧表示 の URL です。
     */
    private static final String URL_EMERGENCY_MACHINE_LIST_DISP = AdhocConfigMap
        .get(AdhocConfigMapKeys.URL_EMERGENCY_MACHINE_LIST_DISP);

    /**
     * 保守支援WebB・警報マスク の URL です。
     */
    private static final String URL_ALARM_MASK = AdhocConfigMap
        .get(AdhocConfigMapKeys.URL_ALARM_MASK);

    /**
     * 保守支援WebB・周知・規制情報 の URL です。
     */
    private static final String URL_COMKNOW_RGLT_INFO = AdhocConfigMap
        .get(AdhocConfigMapKeys.URL_COMKNOW_RGLT_INFO);

    /**
     * 保守支援WebA・定時計測表示機能 の URL です。
     */
    private static final String URL_FIXTIME_MEAS_DISP_FUNC = AdhocConfigMap
        .get(AdhocConfigMapKeys.URL_FIXTIME_MEAS_DISP_FUNC);

    /**
     * Ｐ－ＣＡＤ・ＣＡＤ情報表示 の URL です。
     */
    private static final String URL_CAD_INFO_DISP = AdhocConfigMap
        .get(AdhocConfigMapKeys.URL_CAD_INFO_DISP);

    // v4-3-2追加開始
    /**
     * 保守支援Web・故障対応レポート の URL です。
     */
    private static final String URL_TRBL_SUPPORT = AdhocConfigMap
        .get(AdhocConfigMapKeys.URL_TRBL_SUPPORT);
    // v4-3-2追加終了

    // II-V1-5-7 追加開始
    /**
     * 保守支援Web・地域設定画面（ポータルメニュー）の URL です。
     */
    private static final String URL_SET_AREA = AdhocConfigMap
        .get(AdhocConfigMapKeys.URL_SET_AREA);

    /**
     * 保守支援Web・地図情報表示画面（ポータルメニュー以外）の URL です。
     */
    private static final String URL_MAP_INFO = AdhocConfigMap
        .get(AdhocConfigMapKeys.URL_MAP_INFO);
    // II-V1-5-7 追加終了

    // III-V2-1 追加開始
    /**
     * 作業警報判別機能 の URL です。
     */
    private static final String URL_WORK_ALARM_JUDGE = AdhocConfigMap
            .get(AdhocConfigMapKeys.URL_WORK_ALARM_JUDGE);
    // III-V2-1 追加終了

    /**
     * URL パラメータ名（アプリケーション）です。
     */
    private static final String URL_PARAMNM_APPLICATION = "application";

    /**
     * URL パラメータ名（サブアプリケーション）です。
     */
    private static final String URL_PARAMNM_SUBAPPLICATION = "subapplication";

    /**
     * URL パラメータ名（サービス）です。
     */
    private static final String URL_PARAMNM_SERVICE = "service";

    /**
     * URL パラメータ名（サブサービス）です。
     */
    private static final String URL_PARAMNM_SUBSERVICE = "subservice";

    /**
     * URL パラメータ（アプリケーション：警報マスク）の値です。
     */
    private static final String URL_PARAMVALUE_APPLICATION_ALARMMASK = "nwb011";

    /**
     * URL パラメータ（サービス：警報マスク）の値です。
     */
    private static final String URL_PARAMVALUE_SERVICE_ALARMMASK = "g01101init";

    /**
     * URL パラメータ（アプリケーション：ビル情報）の値です。
     */
    private static final String URL_PARAMVALUE_APPLICATION_BILINFO = "nwb016";

    /**
     * URL パラメータ（サービス：ビル情報）の値です。
     */
    private static final String URL_PARAMVALUE_SERVICE_BILINFO = "g01601init";

    /**
     * URL パラメータ（アプリケーション：周知規制情報）の値です。
     */
    private static final String URL_PARAMVALUE_APPLICATION_COMKNOWRGLTINFO = "nwb022";

    /**
     * URL パラメータ（サービス：周知規制情報）の値です。
     */
    private static final String URL_PARAMVALUE_SERVICE_COMKNOWRGLTINFO = "g02202init";

    /**
     * URL パラメータ（サービス：設備情報）の値です。
     */
    private static final String URL_PARAMVALUE_SERVICE_EQUIPINFO = "g00b03init";

    /**
     * URL パラメータ（アプリケーション：設備情報）の値です。
     */
    private static final String URL_PARAMVALUE_APPLICATION_EQUIPINFO = "nwbc03";

    /**
     * URL パラメータ（サブアプリケーション：設備情報）の値です。
     */
    private static final String URL_PARAMVALUE_SUBAPPLICATION_EQUIPINFO = "nwb017";

    /**
     * URL パラメータ（サブサービス：設備情報）の値です。
     */
    private static final String URL_PARAMVALUE_SUBSERVICE_EQUIPINFO = "g01703init";

    /**
     * URL パラメータ（アプリケーション：定時計測表示）の値です。
     */
    private static final String URL_PARAMVALUE_APPLICATION_FIXTIMEMEASDISP = "teiji";

    /**
     * URL パラメータ（サービス：定時計測表示）の値です。
     */
    private static final String URL_PARAMVALUE_SERVICE_FIXTIMEMEASDISP = "menu";

    /**
     * URL パラメータ（アプリケーション：作業計画一覧）の値です。
     */
    private static final String URL_PARAMVALUE_APPLICATION_WORKPLANLISTDISP = "wrk_lst";

    /**
     * URL パラメータ（サービス：作業計画一覧）の値です。
     */
    private static final String URL_PARAMVALUE_SERVICE_WORKPLANLISTDISP = "menu";

    /**
     * URL パラメータ（アプリケーション：災害対策用設備情報一覧）の値です。
     */
    private static final String URL_PARAMVALUE_APPLICATION_EMERGENCYMACHINELISTDISP = "emg_lst";

    /**
     * URL パラメータ（サービス：災害対策用設備情報一覧）の値です。
     */
    private static final String URL_PARAMVALUE_SERVICE_EMERGENCYMACHINELISTDISP = "menu";

    // v4-3-2追加開始
    /**
     * URL パラメータ（アプリケーション：故障対応サポート）の値です。
     */
    private static final String URL_PARAMVALUE_APPLICATION_TRBLSUPPORT = "trbl_sup";

    /**
     * URL パラメータ（サービス：故障対応サポート）の値です。
     */
    private static final String URL_PARAMVALUE_SERVICE_TRBLSUPPORT = "menu";
    // v4-3-2追加終了

    // II-V1-5-7 追加開始
    /**
     * URL パラメータ（アプリケーション：地図情報）の値です。
     */
    private static final String URL_PARAMVALUE_APPLICATION_MAPVIEW = "map_view";

    // III-V1-5-11 削除行
    ///**
    // * URL パラメータ（サービス：地域設定）の値です。
    // */
    //private static final String URL_PARAMVALUE_SERVICE_MOVESETAREA = "move_set_area";

    /**
     * URL パラメータ（サービス：地域情報表示）の値です。
     */
    private static final String URL_PARAMVALUE_SERVICE_MAPINFO = "menu";

    /**
     * URL パラメータ名（起動区分）です。
     */
    private static final String URL_PARAMNM_STARTCLASS = "STARTCLASS";

    /**
     * URL パラメータ（起動区分）の値です。
     */
    private static final String URL_PARAMVALUE_STARTCLASS = "2";

    /**
     * URL パラメータ名（起動エリア）です。
     */
    private static final String URL_PARAMNM_MAPAREA = "MAPAREA";
    // II-V1-5-7 追加終了

    // III-V2-1 追加開始
    /**
     * URL パラメータ（アプリケーション：作業警報判別）の値です。
     */
    private static final String URL_PARAMVALUE_APPLICATION_WORKALARMJUDGE = "wjs";

    /**
     * URL パラメータ（サービス：作業警報判別）の値です。
     */
    private static final String URL_PARAMVALUE_SERVICE_WORKALARMJUDGE = "wjs001";

    /**
     * URL パラメータ名（作業警報判別画面用の警報ＩＤ）です。
     */
    private static final String URL_PARAMNM_WORKALARMJUDGE_KEIHO_ID = "keihoId";
    // III-V2-1 追加終了

    /**
     * URL パラメータ名（作業ビルID（設備管理での作業ビルID)）です。
     */
    private static final String URL_PARAMNM_HDN_BILL_ID = "hdn_bill_id";

    /**
     * URL パラメータ名（日付（YYYYMMDD））です。
     */
    private static final String URL_PARAMNM_HDN_YMD = "hdn_ymd";

    /**
     * 日付（YYYYMMDD）のフォーマットです。
     */
    public static final String YMD_FORMAT = "yyyyMMdd";

    /**
     * URL パラメータ名（ビルＩＤ）です。
     */
    private static final String URL_PARAMNM_BILL_ID = "BILL_ID";

    /**
     * URL パラメータ名（ブロック支店ＣＤ）です。
     */
    private static final String URL_PARAMNM_SITEN_CD = "SITEN_CD";

    /**
     * URL パラメータ名（県域支店ＣＤ）です。
     */
    private static final String URL_PARAMNM_EIGYO_CD = "EIGYO_CD";

    /**
     * URL パラメータ名（サービスセンタＣＤ）です。
     */
    private static final String URL_PARAMNM_SC_CD = "SC_CD";

    /**
     * URL パラメータ名（装置群ＣＤ）です。
     */
    private static final String URL_PARAMNM_SOTIGN_CD = "SOTIGN_CD";

    /**
     * URL パラメータ名（装置種別群ＣＤ）です。
     */
    private static final String URL_PARAMNM_SOTISBT_CD = "SOTISBT_CD";

    /**
     * URL パラメータ名（資産管理会社ＣＤ）です。
     */
    private static final String URL_PARAMNM_SISNKAI_CD = "SISNKAI_CD";

    /**
     * URL パラメータ名（監視装置ＩＤ）です。
     */
    private static final String URL_PARAMNM_KANSI_ID = "KANSI_ID";

    /**
     * URL パラメータ名（東西OPC識別CD）です。
     */
    private static final String URL_PARAMNM_OPCSBT_CD = "OPCSBT_CD";

    /**
     * URL パラメータ名（警報ＩＤ）です。
     */
    private static final String URL_PARAMNM_KEIHO_ID = "KEIHO_ID";

    /**
     * SSOFacade#startupBrowser() の query string に対して行う UTF-8 エンコーディングです。
     */
    private static final String QUERY_ENCODING = "UTF-8";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 外部からインスタンスを生成することはできません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private SsoBrowserLauncher() {

    }

    // IV-V1-2-1 追加開始
    /**
     * <p>[概 要] 保守支援WebB・警報マスクを表示させます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billId ビルＩＤ
     * @param eigyoCd 県域支店ＣＤ
     * @param opssbtCd 県域支店ＣＤ
     * @return ブラウザを起動した結果
     */
    public static int launchAlarmMask(String billId, int eigyoCd, int opssbtCd) {

        return launchAlarmMask(billId, eigyoCd != NullValueConstants.INT_NULL
            ? String.valueOf(eigyoCd) : null);
    }
    // IV-V1-2-1 追加終了

    /**
     * <p>[概 要] 保守支援WebB・警報マスクを表示させます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billId ビルＩＤ
     * @param eigyoCd 県域支店ＣＤ
     * @return ブラウザを起動した結果
     */
    public static int launchAlarmMask(String billId, int eigyoCd) {

        return launchAlarmMask(billId, eigyoCd != NullValueConstants.INT_NULL
            ? String.valueOf(eigyoCd) : null);
    }

    /**
     * <p>[概 要] 保守支援WebB・警報マスクを表示させます。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/11/30 III-V1-5-11 変更</p>
     * @param billId ビルＩＤ
     * @param eigyoCd 県域支店ＣＤ
     * @return ブラウザを起動した結果
     */
    public static int launchAlarmMask(String billId, String eigyoCd) {

        StringBuffer query = new StringBuffer();
        query.append("?");
        query.append(URL_PARAMNM_APPLICATION);
        query.append("=");
        query.append(URL_PARAMVALUE_APPLICATION_ALARMMASK);

        query.append("&");
        query.append(URL_PARAMNM_SERVICE);
        query.append("=");
        query.append(URL_PARAMVALUE_SERVICE_ALARMMASK);

        if (billId != null) {
            query.append("&");
            query.append(URL_PARAMNM_BILL_ID);
            query.append("=");
            query.append(billId);
        }

        if (eigyoCd != null) {
            query.append("&");
            query.append(URL_PARAMNM_EIGYO_CD);
            query.append("=");
            query.append(eigyoCd);
        }

        // III-V1-5-11 削除行
        //return startupBrowser(URL_ALARM_MASK, query.toString());

        // III-V1-5-11 追加開始
        if (eigyoCd != null) {
            SsoBrowserGetOpcSbtCdReqMsgBO ssoBrowserGetOpcSbtCdReqMsgBO =
                    new SsoBrowserGetOpcSbtCdReqMsgBO();
            // 電文の分岐タイプを設定する
            ssoBrowserGetOpcSbtCdReqMsgBO
                    .setBranchType(SsoBrowserGetOpcSbtCdReqMsgBO.EIGYO_CD);
            // 電文の検索条件を設定する
            ssoBrowserGetOpcSbtCdReqMsgBO.setSearchCriteria(eigyoCd);

            SsoBrowserGetOpcSbtCdReplyMsgBO ssoBrowserGetOpcSbtCdReplyMsgBO =
                    sendReceive(ssoBrowserGetOpcSbtCdReqMsgBO);

            return resultDecision(ssoBrowserGetOpcSbtCdReplyMsgBO, URL_ALARM_MASK,
                    query.toString());
        } else {
            return startupBrowser(URL_ALARM_MASK, query.toString(),
                    OpsSbtCdConstants.EAST);
        }
        // III-V1-5-11 追加終了
    }

    /**
     * <p>[概 要] 保守支援WebB・ビル情報を表示させます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billId ビルＩＤ
     * @param eigyoCd 県域支店ＣＤ
     * @return ブラウザを起動した結果
     */
    public static int launchBilInfo(String billId, int eigyoCd) {

        return launchBilInfo(billId, eigyoCd != NullValueConstants.INT_NULL
            ? String.valueOf(eigyoCd) : null);
    }

    /**
     * <p>[概 要] 保守支援WebB・ビル情報を表示させます。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/11/30 III-V1-5-11 変更</p>
     * @param billId ビルＩＤ
     * @param eigyoCd 県域支店ＣＤ
     * @return ブラウザを起動した結果
     */
    public static int launchBilInfo(String billId, String eigyoCd) {

        StringBuffer query = new StringBuffer();
        query.append("?");
        query.append(URL_PARAMNM_APPLICATION);
        query.append("=");
        query.append(URL_PARAMVALUE_APPLICATION_BILINFO);

        query.append("&");
        query.append(URL_PARAMNM_SERVICE);
        query.append("=");
        query.append(URL_PARAMVALUE_SERVICE_BILINFO);

        if (billId != null) {
            query.append("&");
            query.append(URL_PARAMNM_BILL_ID);
            query.append("=");
            query.append(billId);
        }

        if (eigyoCd != null) {
            query.append("&");
            query.append(URL_PARAMNM_EIGYO_CD);
            query.append("=");
            query.append(eigyoCd);
        }

        // III-V1-5-11 削除行
        //return startupBrowser(URL_BIL_INFO, query.toString());

        // III-V1-5-11 追加開始
        SsoBrowserGetOpcSbtCdReqMsgBO ssoBrowserGetOpcSbtCdReqMsgBO =
                new SsoBrowserGetOpcSbtCdReqMsgBO();
        // 電文の分岐タイプを設定する
        ssoBrowserGetOpcSbtCdReqMsgBO
                .setBranchType(SsoBrowserGetOpcSbtCdReqMsgBO.EIGYO_CD);
        // 電文の検索条件を設定する
        ssoBrowserGetOpcSbtCdReqMsgBO.setSearchCriteria(eigyoCd);

        SsoBrowserGetOpcSbtCdReplyMsgBO ssoBrowserGetOpcSbtCdReplyMsgBO =
                sendReceive(ssoBrowserGetOpcSbtCdReqMsgBO);

        return resultDecision(ssoBrowserGetOpcSbtCdReplyMsgBO, URL_BIL_INFO,
                query.toString());
        // III-V1-5-11 追加終了
    }

    /**
     * <p>[概 要] 保守支援WebB・周知・規制情報を表示させます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param type 周知規制情報表示区分
     * @param billId ビルＩＤ
     * @param eigyoCd 県域支店ＣＤ
     * @param sotiId 監視装置ID
     * @return ブラウザを起動した結果
     */
    public static int launchComknowRgltInfo(int type, String billId,
        int eigyoCd, String sotiId) {

        return launchComknowRgltInfo(type, billId,
            eigyoCd != NullValueConstants.INT_NULL ? String.valueOf(eigyoCd)
                : null, sotiId);
    }

    /**
     * <p>[概 要] 保守支援WebB・周知・規制情報を表示させます。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/11/30 III-V1-5-11 変更</p>
     * @param type 周知規制情報表示区分
     * @param billId ビルＩＤ
     * @param eigyoCd 県域支店ＣＤ
     * @param sotiId 監視装置ID
     * @return ブラウザを起動した結果
     */
    public static int launchComknowRgltInfo(int type, String billId,
        String eigyoCd, String sotiId) {

        StringBuffer query = new StringBuffer();
        query.append("?");
        query.append(URL_PARAMNM_APPLICATION);
        query.append("=");
        query.append(URL_PARAMVALUE_APPLICATION_COMKNOWRGLTINFO);

        query.append("&");
        query.append(URL_PARAMNM_SERVICE);
        query.append("=");
        query.append(URL_PARAMVALUE_SERVICE_COMKNOWRGLTINFO);

        if ((TYPE_URL_COMKNOW_RGLT_INFO_BILL == type || TYPE_URL_COMKNOW_RGLT_INFO_EQUIP == type)
            && billId != null) {
            if (billId != null) {
                query.append("&");
                query.append(URL_PARAMNM_BILL_ID);
                query.append("=");
                query.append(billId);
            }

            if (eigyoCd != null) {
                query.append("&");
                query
                    .append(URL_PARAMNM_EIGYO_CD);
                query.append("=");
                query.append(eigyoCd);
            }
        }
        if (TYPE_URL_COMKNOW_RGLT_INFO_EQUIP == type && sotiId != null) {
            query.append("&");
            query.append(URL_PARAMNM_KANSI_ID);
            query.append("=");
            query.append(sotiId);
        }

        // III-V1-5-11 削除行
        //return startupBrowser(URL_COMKNOW_RGLT_INFO, query.toString());

        // III-V1-5-11 追加開始
        SsoBrowserGetOpcSbtCdReqMsgBO ssoBrowserGetOpcSbtCdReqMsgBO =
                new SsoBrowserGetOpcSbtCdReqMsgBO();
        // 電文の分岐タイプを設定する
        ssoBrowserGetOpcSbtCdReqMsgBO
                .setBranchType(SsoBrowserGetOpcSbtCdReqMsgBO.EIGYO_CD);
        // 電文の検索条件を設定する
        ssoBrowserGetOpcSbtCdReqMsgBO.setSearchCriteria(eigyoCd);

        SsoBrowserGetOpcSbtCdReplyMsgBO ssoBrowserGetOpcSbtCdReplyMsgBO =
                sendReceive(ssoBrowserGetOpcSbtCdReqMsgBO);

        return resultDecision(ssoBrowserGetOpcSbtCdReplyMsgBO, URL_COMKNOW_RGLT_INFO,
                query.toString());
        // III-V1-5-11 追加終了
    }

    /**
     * <p>[概 要] 保守支援WebB・設備情報を表示させます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billId ビルＩＤ
     * @param eigyoCd 県域支店ＣＤ
     * @param sotiId 監視装置ID
     * @return ブラウザを起動した結果
     */
    public static int launchEquipInfo(String billId, int eigyoCd, String sotiId) {

        return launchEquipInfo(billId, eigyoCd != NullValueConstants.INT_NULL
            ? String.valueOf(eigyoCd) : null, sotiId);
    }

    /**
     * <p>[概 要] 保守支援WebB・設備情報を表示させます。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/11/30 III-V1-5-11 変更</p>
     * @param billId ビルＩＤ
     * @param eigyoCd 県域支店ＣＤ
     * @param sotiId 監視装置ID
     * @return ブラウザを起動した結果
     */
    public static int launchEquipInfo(String billId, String eigyoCd,
        String sotiId) {

        StringBuffer query = new StringBuffer();
        query.append("?");
        query.append(URL_PARAMNM_APPLICATION);
        query.append("=");
        query.append(URL_PARAMVALUE_APPLICATION_EQUIPINFO);

        query.append("&");
        query.append(URL_PARAMNM_SERVICE);
        query.append("=");
        query.append(URL_PARAMVALUE_SERVICE_EQUIPINFO);

        query.append("&");
        query.append(URL_PARAMNM_SUBAPPLICATION);
        query.append("=");
        query.append(URL_PARAMVALUE_SUBAPPLICATION_EQUIPINFO);

        query.append("&");
        query.append(URL_PARAMNM_SUBSERVICE);
        query.append("=");
        query.append(URL_PARAMVALUE_SUBSERVICE_EQUIPINFO);

        if (billId != null) {
            query.append("&");
            query.append(URL_PARAMNM_BILL_ID);
            query.append("=");
            query.append(billId);
        }

        if (eigyoCd != null) {
            query.append("&");
            query.append(URL_PARAMNM_EIGYO_CD);
            query.append("=");
            query.append(eigyoCd);
        }

        if (eigyoCd != null) {
            query.append("&");
            query.append(URL_PARAMNM_KANSI_ID);
            query.append("=");
            query.append(sotiId);
        }

        // III-V1-5-11 削除行
        //return startupBrowser(URL_EQUIP_INFO, query.toString());

        // III-V1-5-11 追加開始
        SsoBrowserGetOpcSbtCdReqMsgBO ssoBrowserGetOpcSbtCdReqMsgBO =
                new SsoBrowserGetOpcSbtCdReqMsgBO();
        // 電文の分岐タイプを設定する
        ssoBrowserGetOpcSbtCdReqMsgBO
                .setBranchType(SsoBrowserGetOpcSbtCdReqMsgBO.EIGYO_CD);
        // 電文の検索条件を設定する
        ssoBrowserGetOpcSbtCdReqMsgBO.setSearchCriteria(eigyoCd);

        SsoBrowserGetOpcSbtCdReplyMsgBO ssoBrowserGetOpcSbtCdReplyMsgBO =
                sendReceive(ssoBrowserGetOpcSbtCdReqMsgBO);

        return resultDecision(ssoBrowserGetOpcSbtCdReplyMsgBO, URL_EQUIP_INFO,
                query.toString());
        // III-V1-5-11 追加終了

    }

    /**
     * <p>[概 要] 保守支援WebA・定時計測表示機能を表示させます。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/11/30 III-V1-5-11 変更</p>
     * @param opcsbtCd 東西OPC識別CD 又は null
     * @param billId ビルＩＤ 又は null
     * @return ブラウザを起動した結果
     */
    public static int launchFixtimeMeasDispFunc(String opcsbtCd, String billId) {

        StringBuffer query = new StringBuffer();
        query.append("?");
        query.append(URL_PARAMNM_APPLICATION);
        query.append("=");
        query.append(URL_PARAMVALUE_APPLICATION_FIXTIMEMEASDISP);

        query.append("&");
        query.append(URL_PARAMNM_SERVICE);
        query.append("=");
        query.append(URL_PARAMVALUE_SERVICE_FIXTIMEMEASDISP);
        // III-V1-5-11 削除開始
        //if (opcsbtCd != null) {
            //query.append("&");
            //query.append(URL_PARAMNM_OPCSBT_CD);
            //query.append("=");
            //query.append(opcsbtCd);
        //}
        // III-V1-5-11 削除終了
        if (billId != null) {
            query.append("&");
            query.append(URL_PARAMNM_BILL_ID);
            query.append("=");
            query.append(billId);
        }

        // III-V1-5-11 削除行
        //return SsoBrowserLauncher.startupBrowser(URL_FIXTIME_MEAS_DISP_FUNC,
            //query.toString());

        // III-V1-5-11 追加開始
        SsoBrowserGetOpcSbtCdReqMsgBO ssoBrowserGetOpcSbtCdReqMsgBO =
                new SsoBrowserGetOpcSbtCdReqMsgBO();
        // 電文の分岐タイプを設定する
        ssoBrowserGetOpcSbtCdReqMsgBO
                .setBranchType(SsoBrowserGetOpcSbtCdReqMsgBO.BILL_ID);
        // 電文の検索条件を設定する
        ssoBrowserGetOpcSbtCdReqMsgBO.setSearchCriteria(billId);

        SsoBrowserGetOpcSbtCdReplyMsgBO ssoBrowserGetOpcSbtCdReplyMsgBO =
                sendReceive(ssoBrowserGetOpcSbtCdReqMsgBO);

        return resultDecision(ssoBrowserGetOpcSbtCdReplyMsgBO, URL_FIXTIME_MEAS_DISP_FUNC,
                query.toString());
        // III-V1-5-11 追加終了
    }

    /**
     * <p>[概 要] 保守支援WebA・作業計画一覧表示を表示させます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billId 作業ビルID（設備管理での作業ビルID)
     * @param date 日時
     * @return ブラウザを起動した結果
     */
    public static int launchWorkPlanListDisp(String billId, Date date) {

        String stringYmd = null;

        if (date != null) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(YMD_FORMAT);
            stringYmd = simpleDateFormat.format(date);
        }

        return launchWorkPlanListDisp(billId, stringYmd);
    }

    /**
     * <p>[概 要] Ｐ－ＣＡＤ・ＣＡＤ情報表示を表示させます。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/11/30 III-V1-5-11 変更</p
     * @return ブラウザを起動した結果
     */
    public static int launchCADInfoDisp() {

        // III-V1-5-11 変更行
        //return SsoBrowserLauncher.startupBrowser(URL_CAD_INFO_DISP, "");
        return SsoBrowserLauncher.startupBrowser(URL_CAD_INFO_DISP, "",
                OpsSbtCdConstants.EAST);
    }

    /**
     * <p>[概 要] 保守支援WebA・作業計画一覧表示を表示させます。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/11/30 III-V1-5-11 変更</p>
     * @param billId 作業ビルID（設備管理での作業ビルID)
     * @param ymd 日付（YYYYMMDD）
     * @return ブラウザを起動した結果
     */
    public static int launchWorkPlanListDisp(String billId, String ymd) {

        StringBuffer query = new StringBuffer();
        query.append("?");
        query.append(URL_PARAMNM_APPLICATION);
        query.append("=");
        query.append(URL_PARAMVALUE_APPLICATION_WORKPLANLISTDISP);

        query.append("&");
        query.append(URL_PARAMNM_SERVICE);
        query.append("=");
        query.append(URL_PARAMVALUE_SERVICE_WORKPLANLISTDISP);

        if (billId != null) {
            query.append("&");
            query.append(URL_PARAMNM_HDN_BILL_ID);
            query.append("=");
            query.append(billId);
        }

        if (ymd != null) {
            query.append("&");
            query.append(URL_PARAMNM_HDN_YMD);
            query.append("=");
            query.append(ymd);
        }

        // III-V1-5-11 変更行
        //return SsoBrowserLauncher.startupBrowser(URL_WORK_PLAN_LIST_DISP, query
            //.toString());
        return SsoBrowserLauncher.startupBrowser(URL_WORK_PLAN_LIST_DISP,
                query.toString(), OpsSbtCdConstants.EAST);
    }

    /**
     * <p>[概 要] 保守支援WebA・災害対策用設備情報一覧表示を表示させます。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/11/30 III-V1-5-11 変更</p>
     * @param sitenCd    ブロック支店CD
     * @param eigyoCd    県域支店CD
     * @param scCd   サービスセンタCD
     * @param sotignCd   装置群CD
     * @param sotisbtCd  装置種別群CD
     * @param sisnkaiCd  資産管理会社CD
     * @return ブラウザを起動した結果
     */
    public static int launchEmergencyMachineList(int sitenCd, int eigyoCd,
        int scCd, int sotignCd, int sotisbtCd, int sisnkaiCd) {

        StringBuffer query = new StringBuffer();
        query.append("?");
        query.append(URL_PARAMNM_APPLICATION);
        query.append("=");
        query.append(URL_PARAMVALUE_APPLICATION_EMERGENCYMACHINELISTDISP);

        query.append("&");
        query.append(URL_PARAMNM_SERVICE);
        query.append("=");
        query.append(URL_PARAMVALUE_SERVICE_EMERGENCYMACHINELISTDISP);

        if (sitenCd != NullValueConstants.INT_NULL) {
            query.append("&");
            query.append(URL_PARAMNM_SITEN_CD);
            query.append("=");
            query.append(String.valueOf(sitenCd));
        }

        if (eigyoCd != NullValueConstants.INT_NULL) {
            query.append("&");
            query.append(URL_PARAMNM_EIGYO_CD);
            query.append("=");
            query.append(String.valueOf(eigyoCd));
        }

        if (scCd != NullValueConstants.INT_NULL) {
            query.append("&");
            query.append(URL_PARAMNM_SC_CD);
            query.append("=");
            query.append(String.valueOf(scCd));
        }

        if (sotignCd != NullValueConstants.INT_NULL) {
            query.append("&");
            query.append(URL_PARAMNM_SOTIGN_CD);
            query.append("=");
            query.append(String.valueOf(sotignCd));
        }

        if (sotisbtCd != NullValueConstants.INT_NULL) {
            query.append("&");
            query.append(URL_PARAMNM_SOTISBT_CD);
            query.append("=");
            query.append(String.valueOf(sotisbtCd));
        }

        if (sisnkaiCd != NullValueConstants.INT_NULL) {
            query.append("&");
            query.append(URL_PARAMNM_SISNKAI_CD);
            query.append("=");
            query.append(String.valueOf(sisnkaiCd));
        }

        // III-V1-5-11 削除行
        //return SsoBrowserLauncher.startupBrowser(
            //URL_EMERGENCY_MACHINE_LIST_DISP, query.toString());

        // III-V1-5-11 追加開始
        SsoBrowserGetOpcSbtCdReqMsgBO ssoBrowserGetOpcSbtCdReqMsgBO =
                new SsoBrowserGetOpcSbtCdReqMsgBO();
        // 電文の分岐タイプを設定する
        ssoBrowserGetOpcSbtCdReqMsgBO
                .setBranchType(SsoBrowserGetOpcSbtCdReqMsgBO.SITEN_CD);
        // 電文の検索条件を設定する
        ssoBrowserGetOpcSbtCdReqMsgBO.setSearchCriteria(String.valueOf(sitenCd));

        SsoBrowserGetOpcSbtCdReplyMsgBO ssoBrowserGetOpcSbtCdReplyMsgBO =
                sendReceive(ssoBrowserGetOpcSbtCdReqMsgBO);

        return resultDecision(ssoBrowserGetOpcSbtCdReplyMsgBO,
                URL_EMERGENCY_MACHINE_LIST_DISP, query.toString());
        // III-V1-5-11 追加終了
    }

    /**
     * <p>[概 要] 保守支援Web・故障対応サポートを表示させます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。使わないかも</p>
     * <p>[履 歴] 2009/08/19 v4-3-2 追加</p>
     * @param sotiId 監視装置ＩＤ
     * @param keihoId 警報ＩＤ
     * @param opssbtCd 東西OPC識別CD
     * @return ブラウザを起動した結果
     */
    public static int launchTrblSupport(String sotiId, long keihoId, int opssbtCd) {

        return launchTrblSupport(sotiId,
                keihoId != NullValueConstants.LONG_NULL ? String.valueOf(keihoId) : null,
                opssbtCd != NullValueConstants.INT_NULL ? String.valueOf(opssbtCd) : null);
    }

    /**
     * <p>[概 要] 保守支援Web・故障対応サポートを表示させます。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2009/08/19 v4-3-2 追加</p>
     * <p>[履 歴] 2017/11/30 III-V1-5-11 変更</p>
     * @param sotiId 監視装置ＩＤ
     * @param keihoId 警報ＩＤ
     * @param opssbtCd 東西OPC識別CD
     * @return ブラウザを起動した結果
     */
    public static int launchTrblSupport(String sotiId, String keihoId, String opssbtCd) {

        StringBuffer query = new StringBuffer();
        query.append("?");
        query.append(URL_PARAMNM_APPLICATION);
        query.append("=");
        query.append(URL_PARAMVALUE_APPLICATION_TRBLSUPPORT);

        query.append("&");
        query.append(URL_PARAMNM_SERVICE);
        query.append("=");
        query.append(URL_PARAMVALUE_SERVICE_TRBLSUPPORT);

        if (sotiId != null) {
            query.append("&");
            query.append(URL_PARAMNM_KANSI_ID);
            query.append("=");
            query.append(sotiId);
        }

        if (keihoId != null) {
            query.append("&");
            query.append(URL_PARAMNM_KEIHO_ID);
            query.append("=");
            query.append(keihoId);
        }

        if (opssbtCd != null) {
            query.append("&");
            query.append(URL_PARAMNM_OPCSBT_CD);
            query.append("=");
            query.append(opssbtCd);
        }

        // III-V1-5-11 変更行
        //return startupBrowser(URL_TRBL_SUPPORT, query.toString());
        return startupBrowser(URL_TRBL_SUPPORT, query.toString(),
                Integer.parseInt(opssbtCd));

    }

    /**
     * <p>[概 要] 保守支援Web・地域設定画面（ポータルメニュー）を表示させます。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/06/18 II-V1-5-7 追加<br>
     *           2017/11/30 III-V1-5-11 変更</p>
     * @return ブラウザを起動した結果
     */
    public static int launchMoveSetArea() {

        StringBuffer query = new StringBuffer();
        query.append("?");
        query.append(URL_PARAMNM_APPLICATION);
        query.append("=");
        query.append(URL_PARAMVALUE_APPLICATION_MAPVIEW);

        query.append("&");
        query.append(URL_PARAMNM_SERVICE);
        query.append("=");
        // III-V1-5-11 変更行
        //query.append(URL_PARAMVALUE_SERVICE_MOVESETAREA);
        query.append(URL_PARAMVALUE_SERVICE_MAPINFO);

        // III-V1-5-11 変更行
        //return startupBrowser(URL_SET_AREA, query.toString());
        return startupBrowser(URL_SET_AREA, query.toString(), OpsSbtCdConstants.EAST);
    }

    /**
     * <p>[概 要] 保守支援Web・地図情報表示画面（ポータルメニュー以外）を表示させます。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/06/18 II-V1-5-7 追加<br>
     *           2017/11/30 III-V1-5-11 変更</p>
     * @param billId ビルID
     * @return ブラウザを起動した結果
     */
    public static int launchMapInfo(String billId) {

        StringBuffer query = new StringBuffer();
        query.append("?");
        query.append(URL_PARAMNM_APPLICATION);
        query.append("=");
        query.append(URL_PARAMVALUE_APPLICATION_MAPVIEW);

        query.append("&");
        query.append(URL_PARAMNM_SERVICE);
        query.append("=");
        query.append(URL_PARAMVALUE_SERVICE_MAPINFO);

        query.append("&");
        query.append(URL_PARAMNM_STARTCLASS);
        query.append("=");
        query.append(URL_PARAMVALUE_STARTCLASS);

        if (billId != null) {
            query.append("&");
            query.append(URL_PARAMNM_MAPAREA);
            query.append("=");
            query.append(billId);
        }

        // III-V1-5-11 削除行
        //return startupBrowser(URL_MAP_INFO, query.toString());

        // III-V1-5-11 追加開始
        SsoBrowserGetOpcSbtCdReqMsgBO ssoBrowserGetOpcSbtCdReqMsgBO =
                new SsoBrowserGetOpcSbtCdReqMsgBO();
        // 電文の分岐タイプを設定する
        ssoBrowserGetOpcSbtCdReqMsgBO
                .setBranchType(SsoBrowserGetOpcSbtCdReqMsgBO.BILL_ID);
        // 電文の検索条件を設定する
        ssoBrowserGetOpcSbtCdReqMsgBO.setSearchCriteria(billId);

        SsoBrowserGetOpcSbtCdReplyMsgBO ssoBrowserGetOpcSbtCdReplyMsgBO =
                sendReceive(ssoBrowserGetOpcSbtCdReqMsgBO);

        return resultDecision(ssoBrowserGetOpcSbtCdReplyMsgBO, URL_MAP_INFO,
                query.toString());
        // III-V1-5-11 追加終了
    }
    
    // III-V2-1 追加開始
    /**
     * <p>[概 要] 作業警報判別画面を表示させます。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2020/02/04 III-V2-1 追加</p>
     * @param opcsbtCd 東西OPC識別CD
     * @param keihoId 警報ID
     * @return ブラウザを起動した結果
     */
    public static int launchWorkAlarmJudge(String opcsbtCd, long keihoId) {

        StringBuffer query = new StringBuffer();
        query.append("?");
        query.append(URL_PARAMNM_APPLICATION);
        query.append("=");
        query.append(URL_PARAMVALUE_APPLICATION_WORKALARMJUDGE);

        query.append("&");
        query.append(URL_PARAMNM_SERVICE);
        query.append("=");
        query.append(URL_PARAMVALUE_SERVICE_WORKALARMJUDGE);

        query.append("&");
        query.append(URL_PARAMNM_WORKALARMJUDGE_KEIHO_ID);
        query.append("=");
        query.append(String.valueOf(keihoId));

        query.append("&");
        query.append(URL_PARAMNM_OPCSBT_CD);
        query.append("=");
        query.append(opcsbtCd);

        return startupBrowser(URL_WORK_ALARM_JUDGE, query.toString(), Integer.parseInt(opcsbtCd));
    }
    // III-V2-1 追加終了

    /**
     * <p>[概 要] query 文字列を UTF-8 で URL encode しその文字列を返します。</p>
     * <p>[詳 細] SSOFacade の仕様です。</p>
     * <p>[備 考] 特にありません。</p>
     * @param query クエリー
     * @return エンコードしたクエリー
     */
    // CWK2-0037SI4 修正開始
//    static String urlEncode(String query) {
    private static String urlEncode(String query) {
    // CWK2-0037SI4 修正終了
        try {
            return URLEncoder.encode(query, QUERY_ENCODING);
        } catch (UnsupportedEncodingException e) {

            // 入らないはず。
        }
        return query;
    }

    /**
     * <p>[概 要] 指定されたURLでブラウザを起動します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/11/30 III-V1-5-11 変更<br>
     *            2020/02/04 III-V2-1 変更</p>
     * @param url URL
     * @param query クエリ
     * @param opcSbtCd 東西OPC識別CD
     * @return ブラウザを起動した結果
     */
    // CWK2-0037SI4 修正開始
//    static int startupBrowser(String url, String query) {
//
//        ClientCommonInfo cci = ClientCommonInfo.getInstance();
//        String encodedQuery = SsoBrowserLauncher.urlEncode(query);
//        if (MHH.isDebug()) {
//            MHH.debug("【SSOFacade.startupBrowser call】");
//            MHH.debug("url:" + url);
//            MHH.debug("query:" + query);
//            MHH.debug("encodedQuery:" + encodedQuery);
//            MHH.debug("AccessTicket:" + cci.getAccessTicket());
//        }
//        SSOFacade facade = SSOFacade.getInstance(cci.getAccessTicket());
//        return facade.startupBrowser(url, encodedQuery, cci.getAccessTicket());
//
//    }
    // III-V1-5-11 変更行
    //private static int startupBrowser(String url, String query) {
    private static int startupBrowser(String url, String query, int opcSbtCd) {

        // システム URL
        String systemUrl;

        // 端末共通情報を取得
        ClientCommonInfo info = ClientCommonInfo.getInstance();

        // III-V2-1 追加開始
        // URL が作業警報判別の場合
        if (url.equals(URL_WORK_ALARM_JUDGE)) {

            // エンコードしたクエリーを取得
            String encodedQuery = SsoBrowserLauncher.urlEncode(query);

            if (MHH.isDebug()) {

                MHH.debug("取得したシステム URL でブラウザを起動します。");
                MHH.debug("取得したシステム URL は【 " + url + " 】です。");
                MHH.debug("エンコードしたクエリーは【 " + encodedQuery + " 】です。");
                MHH.debug("取得したアクセスチケットは【 " + info.getAccessTicket() + " 】です。");
            }

            // 認証APIを取得
            SSOFacade facade = SSOFacade.getInstance(info.getAccessTicket());

            // 取得した URL でブラウザを起動
            return facade.startupBrowser(url, encodedQuery, info.getAccessTicket());
        }
        // III-V2-1 追加終了

        // CWK2-0244PT2 追加開始
        // URL がＰ－ＣＡＤ・ＣＡＤ情報表示の場合
        if (url.equals(URL_CAD_INFO_DISP)) {

            try {

                // P-CAD連携時は ClientInitFin.xml に記述された URL をそのまま使用
                HtmlUtil.showie(url);
                return SSOConst.SSO_MSG_GENERAL_SUCCESS;
            } catch (Exception e) {

                return SSOConst.SSO_MSG_GENERAL_ERROR;
            }
            // III-V1-5-1 変更行
            //// P-CAD 連携時以外は保守支援 Web 連携のため、東西及び激甚判定を実施
            // P-CAD 連携時以外は保守支援 Web 連携のため、端末が保持している運用中サイトフラグの判定を実施
            // III-V1-5-1 変更行
            //}else {
        }
        // CWK2-0244PT2 追加終了
        // III-V1-5-1 変更開始
        //            // 東 OPC 激甚フラグが激甚運用中の場合
        //            if (info.getEastOpcSvreFlag() == GekijinFlgConstants.SEVERE_OPERATION) {
        //
        //                systemUrl = EAST_OPC_HOST_NAME + SERVLET_PATH + url;
        //            // 西 OPC 激甚フラグが激甚運用中の場合
        //            } else if (info.getWestOpcSvreFlag() == GekijinFlgConstants.SEVERE_OPERATION) {
        //
        //                systemUrl = WEST_OPC_HOST_NAME + SERVLET_PATH + url;
        //            // 上記以外の場合
        //            } else {
        //
        //                // 接続先 OPC 区分が東 OPC の場合
        //                if (info.getConnOpcKbn().equals(String.valueOf(OpsSbtCdConstants.EAST))) {
        //
        //                    systemUrl = EAST_OPC_HOST_NAME + SERVLET_PATH + url;
        //                // 接続先 OPC 区分が西 OPC の場合
        //                } else {
        //
        //                    systemUrl = WEST_OPC_HOST_NAME + SERVLET_PATH + url;
        //                }
        //            }
        if (CommunicationClient.getInstance()
                .getOsflg() == OperatingSiteFlgConstants.GENYOU_SITE_OPERATING) {
            // 現用サイト運用中である場合
            // III-V1-5-11 変更開始
            //systemUrl = EAST_OPC_HOST_NAME + SERVLET_PATH + url;
            if (opcSbtCd == OpsSbtCdConstants.EAST) {
                systemUrl = P_EAST_OPC_HOST_NAME + SERVLET_PATH + url;
            } else {
                systemUrl = P_WEST_OPC_HOST_NAME + SERVLET_PATH + url;
            }
            // III-V1-5-11 変更終了
        } else if (CommunicationClient.getInstance()
                .getOsflg() == OperatingSiteFlgConstants.YOBI_SITE_OPERATING) {
            // 予備サイト運用中である場合
            // III-V1-5-11 変更開始
            //systemUrl = WEST_OPC_HOST_NAME + SERVLET_PATH + url;
            if (opcSbtCd == OpsSbtCdConstants.EAST) {
                systemUrl = S_EAST_OPC_HOST_NAME + SERVLET_PATH + url;
            } else {
                systemUrl = S_WEST_OPC_HOST_NAME + SERVLET_PATH + url;
            }
            // III-V1-5-11 変更終了
        } else {
            return SSOConst.SSO_MSG_GENERAL_ERROR;
        }
        
        // III-V1-5-1 変更終了

        // III-V1-5-1 削除開始
        //// CWK2-0244PT2 追加行
        //}
        // III-V1-5-1 削除終了

        // エンコードしたクエリーを取得
        String encodedQuery = SsoBrowserLauncher.urlEncode(query);

        if (MHH.isDebug()) {

            MHH.debug("取得したシステム URL でブラウザを起動します。");
            MHH.debug("取得したシステム URL は【 " + systemUrl + " 】です。");
            MHH.debug("エンコードしたクエリーは【 " + encodedQuery + " 】です。");
            MHH.debug("取得したアクセスチケットは【 " + info.getAccessTicket() + " 】です。");
        }

        // 認証APIを取得
        SSOFacade facade = SSOFacade.getInstance(info.getAccessTicket());

        // 取得したシステム URL でブラウザを起動
        return facade.startupBrowser(systemUrl, encodedQuery, info.getAccessTicket());
    }
    // CWK2-0037SI4 修正終了

    /**
     * <p>[概 要] 東西OPC識別CD取得する通信処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/11/30 III-V1-5-11 新規</p>
     * 
     * @param bo 東西OPC識別CD検索要求電文
     * @return 東西OPC識別CD検索応答電文
     */
    private static SsoBrowserGetOpcSbtCdReplyMsgBO sendReceive(
            SsoBrowserGetOpcSbtCdReqMsgBO bo) {

        // 電文ＩＤの設定
        bo.setMessageId(SsoBrowserGetOpcSbtCdReqMsgBO.MESSAGE_ID);
        // 送信元機能名の設定
        bo.setSenderFunctionName(SsoBrowserLauncher.FUNCTION_NAME);

        if (MHH.isDebug()) {
            MHH.debug(String.valueOf(bo));
        }

        SsoBrowserGetOpcSbtCdReqMsgBO ssoBrowserGetOpcSbtCdReqMsgBO =
                new SsoBrowserGetOpcSbtCdReqMsgBO();
        SsoBrowserGetOpcSbtCdReplyMsgBO ssoBrowserGetOpcSbtCdReplyMsgBO =
                new SsoBrowserGetOpcSbtCdReplyMsgBO(ssoBrowserGetOpcSbtCdReqMsgBO);

        // 非常駐パスの同期処理
        ICsMessage csMessage;
        try {
            csMessage = CommunicationClient.getInstance().sendReceiveByTempraryPath(bo);
            if (MHH.isDebug()) {
                MHH.debug(String.valueOf(csMessage));
            }
            if (SsoBrowserGetOpcSbtCdReqMsgBO.MESSAGE_ID
                    .equals(csMessage.getMessageId())) {
                // 応答電文を取得
                SsoBrowserGetOpcSbtCdReplyMsgBO replyMsgBO =
                        (SsoBrowserGetOpcSbtCdReplyMsgBO) csMessage;

                return replyMsgBO;
            } else {
                throw new ConnectException(
                        "no such message id [" + csMessage.getMessageId() + "]");
            }
        } catch (ClientTimeoutException e) {
            // タイムアウトの発生ログを出力
            ErrorLogHelper logHelper = new ErrorLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(MESSAGE_ID_CONNECT_TIMEOUT);
            logHelper.setMessageValues(MESSAGE_PARAM);
            logHelper.setException(e);
            logHelper.writeLog();
            ssoBrowserGetOpcSbtCdReplyMsgBO
                    .setErrorCode(SsoBrowserGetOpcSbtCdReplyMsgBO.SERVER_ERROR_CD);
            return ssoBrowserGetOpcSbtCdReplyMsgBO;
        } catch (ConnectException e) {
            // 通信異常の発生ログを出力
            ErrorLogHelper logHelper = new ErrorLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(MESSAGE_ID_CONNECT_EXCEPTION);
            logHelper.setMessageValues(MESSAGE_PARAM);
            logHelper.setException(e);
            logHelper.writeLog();
            ssoBrowserGetOpcSbtCdReplyMsgBO
                    .setErrorCode(SsoBrowserGetOpcSbtCdReplyMsgBO.SERVER_ERROR_CD);
            return ssoBrowserGetOpcSbtCdReplyMsgBO;
        } catch (Exception e) {
            // システム異常ログを出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(MESSAGE_ID_EXCEPTION);
            logHelper.setException(e);
            logHelper.writeLog();
            ssoBrowserGetOpcSbtCdReplyMsgBO
                    .setErrorCode(SsoBrowserGetOpcSbtCdReplyMsgBO.SYS_ERROR_CD);
            return ssoBrowserGetOpcSbtCdReplyMsgBO;
        }
    }

    /**
     * <p>[概 要] 通信処理の処理結果を判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/11/30 III-V1-5-11 新規</p>
     * 
     * @param bo 東西OPC識別CD検索応答電文
     * @param url URL
     * @param query クエリ
     * @return エラーコード
     */
    private static int resultDecision(SsoBrowserGetOpcSbtCdReplyMsgBO bo, String url,
            String query) {
        if (bo.getErrorCode() == SsoBrowserGetOpcSbtCdReplyMsgBO.NORMAL) {
            // 処理結果が正常の場合
            int opcSbtCd = bo.getOpcSbtCd();
            return startupBrowser(URL_BIL_INFO, query.toString(), opcSbtCd);
        } else if (bo.getErrorCode() == SsoBrowserGetOpcSbtCdReplyMsgBO.SERVER_ERROR_CD) {
            return SsoBrowserGetOpcSbtCdReplyMsgBO.SERVER_ERROR_CD;
        } else if (bo.getErrorCode() == SsoBrowserGetOpcSbtCdReplyMsgBO.SYS_ERROR_CD) {
            return SsoBrowserGetOpcSbtCdReplyMsgBO.SYS_ERROR_CD;
        } else {
            // 東西OPC識別CD取得異常ログを出力
            ErrorLogHelper logHelper = new ErrorLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(GET_OPC_ERROR);
            logHelper.setMessageValues(MESSAGE_PARAM);
            logHelper.writeLog();
            return SsoBrowserGetOpcSbtCdReplyMsgBO.OPC_ERROR_CD;
        }
    }
}

/*
 * $Log: SsoBrowserLauncher.java,v $
 * Revision 1.7  2017/06/09 08:48:47  h-lee
 * III-V1-5-1 変更CDレビュー反映（1. 遷移先のURL決定判定修正)
 *
 */