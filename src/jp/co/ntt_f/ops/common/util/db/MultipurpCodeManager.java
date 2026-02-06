package jp.co.ntt_f.ops.common.util.db;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.Iterator;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;


/**
 * <p>[概 要] 汎用コードマスタを管理するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6 1.6.0, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/12/06 CWK2-0270 PT 対応。</p>
 * <p>[履 歴] 2006/03/22 CWK2-0076 SI4,CWK2-0077 SI4,CWK2-0078 SI4,CWK2-0079 SI4,CWK2-0080 SI4,
 *                       CWK2-0081 SI4,CWK2-0082 SI4,CWK2-0083 SI4,CWK2-0084 SI4 対応。</p>
 * <p>[履 歴] 2006/04/06  CWK2-0010 SP  対応。</p>
 * <p>[履 歴] 2006/04/20 CWK2-0098 SI4 対応。</p>
 * <p>[履 歴] 2006/05/15 CWK2-0109 SP, CWK2-0105 SP 対応。</p>
 * <p>[履 歴] 2006/05/30 CWK2-0163 SI4 対応。</p>
 * <p>[履 歴] 2006/06/28 CWK2-0175 PT2,CWK2-0180 PT2 対応。</p>
 * <p>[履 歴] 2006/06/28 CWK2-0190 PT2 対応。</p>
 * <p>[履 歴] 2006/09/15 CWK2-0150 MA 対応。</p>
 * <p>[履 歴] 2007/01/10 v2_2-32 変更。</p>
 * <p>[履 歴] 2007/01/16 v2_2-28,32 変更。</p>
 * <p>[履 歴] 2007/02/01 v2_2-18 変更。</p>
 * <p>[履 歴] 2007/03/24 CW22-0207 修正。</p>
 * <p>[履 歴] 2007/05/09 v2_3 変更。</p>
 * <p>[履 歴] 2007/11/01 v3_1-56,437 変更。</p>
 * <p>[履 歴] 2008/01/07 v3_2-35 変更。</p>
 * <p>[履 歴] 2010/02/17 故障管理ID:0001094 対応。</p>
 * <p>[履 歴] 2012/02/14 故障管理ID:0001405 対応。</p>
 * <p>[履 歴] 2012/09/13 故障管理ID:0001433 対応。</p>
 * <p>[履 歴] 2013/08/13 故障管理ID:0001668 対応。</p>
 * <p>[履 歴] 2017/02/22 故障管理ID:0002006 対応。</p>
 * <p>Copyright(c) 2005,2016 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕 初版
 * @author 2006/03/22 藤本 薫 CWK2-0076 SI4,CWK2-0077 SI4,CWK2-0078 SI4,CWK2-0079 SI4,CWK2-0080 SI4,
 *                             CWK2-0081 SI4,CWK2-0082 SI4,CWK2-0083 SI4,CWK2-0084 SI4 定数追加
 * @author 2006/04/06 野崎 啓史 CWK2-0010 SP 機能改善
 * @author 2006/04/20 梅崎 聡 CWK2-0098 SI4 機能改善
 * @author 2006/05/19 山口 優 CWK2-0109 SP, CWK2-0105 SP 画面表示閾値対応
 * @author 2006/05/30 和泉 龍 CWK2-0163 SI4 関連ファイル上限値対応
 * @author 2006/06/28 山口 優 CWK2-0175 PT2,CWK2-0180 PT2 ＤＢタイムアウト値
 * @author 2006/06/28 藤本 勇人 CWK2-0190 PT2 対応
 * @author 2006/09/15 鈴木 加奈 CWK2-0150 MA 故障対応
 * @author 2007/01/10 田中 正晃 v2_2-32 変更
 * @author 2007/01/16 服部 俊平 v2_2-28,32 変更
 * @author 2007/02/01 山田 直樹 v2_2-18 変更
 * @author 2007/03/24 大久保 彰 CW22-0207 SI 修正
 * @author 2007/05/09 山田 直樹 v2_3 RE-S追加対応
 * @author 2007/11/01 野崎 啓史 v3_1-56,437 変更
 * @author 2008/01/07 米谷 幸城 v3_2-35 追加
 * @author 2010/02/17 原口 雅則 故障管理ID:0001094 故障対応
 * @author 2012/02/14 方 頴慧 故障管理ID:0001405 故障対応
 * @author 2012/09/13 舘洞 道雄 故障管理ID:0001433 故障対応
 * @author 2013/08/13 水野 陽一 故障管理ID:0001668 故障対応
 * @author 2017/02/22 小柳 光平 故障管理ID:0002006 故障対応
 */
public final class MultipurpCodeManager {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MultipurpCodeManager.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * コード値のフィールド名です。
     */
    public static final String CODE_PROP = "A_CODE_PROP";

    /**
     * コード名称のフィールド名です。
     */
    public static final String CODE_PROP_NM = "A_CODE_PROP_NM";

    /**
     * コード属性１のフィールド名です。
     */
    public static final String CODE_PROP1 = "A_CODE_PROP1";

    /**
     * コード属性２のフィールド名です。
     */
    public static final String CODE_PROP2 = "A_CODE_PROP2";

    /**
     * コード属性３のフィールド名です。
     */
    public static final String CODE_PROP3 = "A_CODE_PROP3";

    /**
     * コード属性４のフィールド名です。
     */
    public static final String CODE_PROP4 = "A_CODE_PROP4";

    /**
     * コード属性５のフィールド名です。
     */
    public static final String CODE_PROP5 = "A_CODE_PROP5";

    /**
     * ヘルスチェックタイマ設定値のコードIDです。
     */
    public static final String HEALTH_CHECK_TIMER = "001001";

    /**
     * 計測値エラー編集文字列のコードIDです。
     */
    public static final String MEAS_VALUE_ERROR = "001002";

    /**
     * 放電マスクタイマ設定値のコードIDです。
     */
    public static final String DISCHARGE_MASK_TIMER = "001003";

    /**
     * 停電マスクタイマ設定値のコードIDです。
     */
    public static final String POWERFAIL_MASK_TIMER = "001004";

    /**
     * 通信異常マスクタイマ設定値のコードIDです。
     */
    public static final String COMM_ERROR_MASKTIMER = "001005";

    /**
     * 警報識別編集文字列のコードIDです。
     */
    public static final String ALARM_SBT = "001006";

    /**
     * 警報識別詳細編集文字列のコードIDです。
     */
    public static final String ALARM_SBT_DETAIL = "001007";

    /**
     * 共有警報編集文字列のコードIDです。
     */
    public static final String COMMON_ALARM = "001008";

    /**
     * 検出値編集文字列のコードIDです。
     */
    public static final String DETECT_VALUE = "001009";

    /**
     * ＳＮＭＰポーリング実行間隔のコードIDです。
     */
    public static final String SNMP_POLLING_INTERVAL = "001010";

    /**
     * 簡易ＲＥポーリング実行間隔のコードIDです。
     */
    public static final String BACKUPRE_POLLING_INTERVAL = "001011";

    /**
     * 配信端末間ヘルスチェック間隔のコードIDです。
     */
    public static final String PUBLISH_TERM_HEALTH_CHECK = "001012";

    /**
     * 停電直前情報スナップ登録時ユーザ名称のコードIDです。
     */
    public static final String LATEST_POWERFAIL_SNAP_ENTRY_USERNM = "001013";

    /**
     * 東西ＯＰＣ識別名称のコードIDです。
     */
    public static final String OPC_DISTING_NM = "001014";

    /**
     * 警報内容ＣＤのコードIDです。
     */
    public static final String KEIHOU_CD = "001015";

    /**
     * 高負荷しきい値のコードIDです。
     */
    public static final String HIGH_LOAD_THRESHOLD = "001016";

    /**
     * 高負荷状態解除タイマ値のコードIDです。
     */
    public static final String HIGH_LOAD_RELEASE_TIMER = "001017";

    /**
     * データ作成要求管理情報保存期間のコードIDです。
     */
    public static final String DATA_SAKUSEI_PRESERV_PERIOD = "001020";

    /**
     * 受電形態のコードIDです。
     */
    public static final String RECEIVED_TYPE = "001022";

    /**
     * 計測しきい値変更中警報検索範囲のコードIDです。
     */
    public static final String MAKEREQDT_ASSIST = "001023";

    /**
     * 情報転送装置ユニット異常となるRE種別のコードIDです。
     */
    public static final String HIGH_TRANS_EQUIP_RE = "001024";

    // 故障管理ID:0001433 追加開始
    /**
     * 端末異常監視タイマ加算値のコードIDです。
     */
    public static final String PUBLISH_TERM_HEALTH_CHECK_ADD = "001025";
    // 故障管理ID:0001433 追加終了

    /**
     * 自動遠隔試験起動スケジュールのコードIDです。
     */
    public static final String AUTO_REMOTE_TEST_SCHEDULE = "002001";

    /**
     * 電力量計測採取起動スケジュールのコードIDです。
     */
    public static final String WATTMETER_MEAS_SCHEDULE = "002002";

    /**
     * 月報計測起動スケジュールのコードIDです。
     */
    public static final String MONTHREPORT_MEAS_SCHEDULE = "002003";

    /**
     * 劣化試験情報収集起動スケジュールのコードIDです。
     */
    public static final String LOST_TEST_COLLECT_SCHEDULE = "002004";

    /**
     * ユニット集計起動スケジュールのコードIDです。
     */
    public static final String UNIT_TOTAL_SCHEDULE = "002005";

    /**
     * 定時計測起動調整時間のコードIDです。
     */
    public static final String FIXTIME_MEAS_CONTROL_TIME = "002006";

    /**
     * 遠隔試験タイムアウト時間のコードIDです。
     */
    public static final String REMOTETEST_TIMEOUT_TIME = "002007";

    /**
     * 運転状態スケジュール実行間隔のコードIDです。
     */
    public static final String OPERAION_SCHEDULE_INTERVAL = "002008";

    /**
     * MACS空調温度設定値取得間隔のコードIDです。
     */
    public static final String MACS_ONDO_GET_INTERVAL = "002009";

    /**
     * 制御機能取得間隔のコードIDです。
     */
    public static final String CONTROL_FUNC_GET_INTERVAL = "002010";

    /**
     * 診断情報括り付け対象時間のコードIDです。
     */
    public static final String CHECK_BOUND_TIME = "002012";

    /**
     * ビルランクのコードIDです。
     */
    public static final String BILL_RANK = "002013";

    /**
     * 試験実施対象RE種別のコードIDです。
     */
    public static final String TEST_TARGET_RE_SBT = "002014";

    /**
     * 状態情報のコードIDです。
     */
    public static final String STATUS_INFO = "002015";

    /**
     * 排他状態のコードIDです。
     */
    public static final String EXCLUSIVE_STATUS = "002016";

    /**
     * 設備状態のコードIDです。
     */
    public static final String EQUIPMENT_STATUS = "002017";

    /**
     * 日報情報対象日数のコードIDです。
     */
    public static final String DAYREPORT_DAYS = "002018";

    /**
     * ＭＡＣＳ装置判定区分のコードIDです。
     */
    public static final String MACS_EQUIPMENT_JUDGE_KBN = "002019";

    /**
     * 遠隔制御設定ＩＤ払出応答内容のコードIDです。
     */
    public static final String REMOTE_CTRL_REPLY_CONTENTS = "002020";

    /**
     * 発生／復旧区分のコードIDです。
     */
    public static final String GEN_REST_KBN = "002021";

    /**
     * 監視収容状態のコードIDです。
     */
    public static final String MONITOR_HOLD_STATUS = "002022";

    /**
     * 設備状態（定間隔）のコードIDです。
     */
    public static final String REGINT_EQUIPMENT_STATUS = "002023";

    /**
     * 試験状態のコードIDです。
     */
    public static final String TEST_STATUS = "002024";

    /**
     * 試験結果のコードIDです。
     */
    public static final String TEST_RESULT = "002025";

    /**
     * スナップ種別のコードIDです。
     */
    public static final String SNAP_SBT = "002026";

    /**
     * エンジン／蓄電池時間名称のコードIDです。
     */
    public static final String ENGINE_BATTERY_TIME = "002027";

    /**
     * 定間隔計測タイマ設定値のコードIDです。
     */
    public static final String REGINTMEAS_TIMER_VALUE = "002028";

    /**
     * 遠隔制御項目のコードIDです。
     */
    public static final String REMOTE_CTRL_ITEM = "002029";

    /**
     * 運転状態項目のコードIDです。
     */
    public static final String OPE_STAT_ITEM = "002030";

    /**
     * 定時計測タイマ設定値のコードIDです。
     */
    public static final String FIXTIME_MEAS_TIMER_VALUE = "002031";

    /**
     * 応答受信タイマ設定値のコードIDです。
     */
    public static final String REPLY_RECV_TIMER_VALUE = "002032";

    /**
     * デバイス名称のコードIDです。
     */
    public static final String DEVICE_NM = "002033";

    /**
     * 業務競合チェック用排他コードの汎用コードIDです。
     */
    public static final String CONFLICT_CHECK = "002035";

    /**
     * 定時計測スケジュール同時実行上限数のコードIDです。
     */
    public static final String MAX_SIM_SCDUL = "002036";

    /**
     * 格納MDB情報のコードIDです。
     */
    public static final String MDB_INFO = "002037";

    // v3_1-437 追加開始
    /**
     * 蓄電池計測情報取得起動スケジュールコードIDです。
     */
    public static final String BATT_MEAS_INFO_GET_SCHEDULE = "002038";

    /**
     * 蓄電池計測情報取得管理のコードIDです。
     */
    public static final String BATT_MEAS_INFO_MANAGE = "002039";
    // v3_1-437 追加終了

    // v3_1-56 追加開始
    /**
     * 日付有効範囲設定値のコードIDです。
     */
    public static final String DATE_EFFECTIVE_RANGE_SETUP_VAL = "002040";
    // v3_1-56 追加終了

    // 故障管理ID:0001094 追加開始
    /**
     * 定間隔計測値通信異常リトライ回数のコードIDです。
     */
    public static final String REGINTMEASVAL_COMMTRBL_RETRY_COUNT = "002041";
    // 故障管理ID:0001094 追加終了

    // 故障管理ID:0001668 追加開始
    /**
     * 蓄電池放電回路試験用開始・終了ワードのコードIDです。
     */
    public static final String BATT_START_END_WORD = "002042";
    // 故障管理ID:0001668 追加終了

    /**
     * 通知端末 のコードIDです。
     */
    public static final String NOTICE_TERMINAL = "003001";

    /**
     * 設定種別のコードIDです。
     */
    public static final String SETUP_SBT = "003002";

    /**
     * 再表示間隔時間のコードIDです。
     */
    public static final String REDISP_INTERVAL = "003004";

    /**
     * SC引継ぎフラグのコードIDです。
     */
    public static final String SC_TRANSFER_FLG = "003005";

    /**
     * 故障カード有無フラグのコードIDです。
     */
    public static final String TROUBLE_CARD_FLG = "003006";

    /**
     * 情報公開フラグのコードIDです。
     */
    public static final String INFO_OPEN_FLG = "003007";

    /**
     * 連絡先区分のコードIDです。
     */
    public static final String CONTACT_KBN = "003008";

    /**
     * 画面リフレッシュタイマ設定値のコードIDです。
     */
    public static final String SCR_REFLESH_VALUE = "003009";

    /**
     * 自動／手動区分のコードIDです。
     */
    public static final String MOVEMENT_DIV = "003010";

    /**
     * 送信手段のコードIDです。
     */
    public static final String SEND_MEANS = "003011";

    /**
     * ＮＧ要因のコードIDです。
     */
    public static final String NG_CAUSE = "003012";

    /**
     * 連絡結果のコードIDです。
     */
    public static final String CONTACT_RESULT = "003013";

    /**
     * 警報継続フラグのコードIDです。
     */
    public static final String ALARM_CONTI_FLG = "003014";

    /**
     * 特定作業フラグのコードIDです。
     */
    public static final String SPECIFY_WORK_FLG = "003015";

    /**
     * 送信者メールアドレスのコードIDです。
     */
    public static final String SENDER_MAILADDRESS = "003016";

    /**
     * 多発マスク設定のコードIDです。
     */
    public static final String MANY_MASK_SETUP = "003018";

    /**
     * 警報マスク設定のコードIDです。
     */
    public static final String ALARM_MASK_SETUP = "003019";

    /**
     * リトライタイマ回数設定値のコードIDです。
     */
    public static final String RETRY_TIMER = "003020";

    /**
     * 連絡・情報配信区分名称のコードIDです。
     */
    public static final String REN_HAISN_SBT = "003021";

    /**
     * 対応警報分析ＭＤＢ管理情報のコードIDです。
     */
    public static final String SUPPORT_JUDGE_MDB = "003022";

    /**
     * OPC表示フラグのコードIDです。
     */
    public static final String OPC_HYOJI_FLG = "003023";

    // v3_2-35 追加開始
    /**
     * アラームタイマタイムアウト時間のコードIDです。
     */
    public static final String NOTICEINFO_TIMEOUT_SEC = "003024";

    /**
     * 激甚時定間隔計測開始スリープ時間のコードIDです。
     */
    public static final String REGINT_MEAS_START_SLEEP_SEC = "003025";

    /**
     * 簡易しきい値逸脱チェックタイマのタイムアウト値のコードIDです。
     */
    public static final String KANNI_THRHLD_TIMEOUT_TIME = "003026";

    // v3_2-35 追加終了

    /**
     * イベント履歴のコードIDです。
     */
    public static final String EVENT_HISTORY = "004001";

    /**
     * イベント履歴検索データ上限値のコードIDです。
     */
    public static final String EVENT_HISTORY_MAXDATA = "004002";

    /**
     * 対応管理業務の画面表示制限件数です。
     */
    public static final String DISP_LIMIT_COUNT = "004003";

    /**
     * 関連ファイルの上限値です。
     */
    public static final String RELATED_FILE_MAX_SIZE = "004004";

    /**
     * DB制限時間です。
     */
    public static final String QUERY_TIMEOUT = "004005";

    /**
     * 設定値状態識別です。
     */
    public static final String SETUP_VALUE_STAT = "004006";

    // 故障管理ID:0001405 追加開始
    /**
     * イベント履歴検索処理排他コードです。
     */
    public static final String EVENT_HIST_LOCK_MULTCODE = "004009";

    /**
     * イベント履歴メモリしきい値です。
     */
    public static final String EVENT_HIST_MEMORY_CHK_VALUE = "004010";
    // 故障管理ID:0001405 追加終了

    /**
     * ヘルスチェック間隔のコードIDです。
     */
    public static final String HEALTH_CHECK_INTERVAL = "005001";
    
    // 故障管理ID:0002006 追加開始
    /**
     * 切戻し時待機処理リトライ間隔のコードIDです。
     */
    public static final String SWITCHBACK_WAIT_INTERVAL = "001026";
    // 故障管理ID:0002006 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private MultipurpCodeManager() {

    }


    /**
     * <p>[概 要] 汎用コードマスタテーブルよりデータを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データベースコネクション
     * @param multCodeId 汎用コードID
     * @param multCodeProp コード値
     * @return 汎用コードコレクションの反復子
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private static Iterator getMultipurpCodeData(DBConnection conn, String multCodeId,
                    String multCodeProp) throws SQLException {

        HintClause hintClauseSel = new HintClause();
        SelectClause selClause = new SelectClause();
        WhereClause where = new WhereClause();
        OrderByClause ordClause = new OrderByClause();

        // ヒント句の設定
        hintClauseSel.setComment(DBUtil.createSelHintComment("MultipurpCodeManager"));
        if (multCodeProp != null) {
            hintClauseSel.setAccessPath("FIRST_ROWS");
        }

        // 項目
        selClause.column("A_MULTCODE_ID");
        selClause.column("A_CODE_PROP");
        selClause.column("A_CODE_PROP_NM");
        selClause.column("A_CODE_PROP1");
        selClause.column("A_CODE_PROP2");
        selClause.column("A_CODE_PROP3");
        selClause.column("A_CODE_PROP4");
        selClause.column("A_CODE_PROP5");
        selClause.column("A_HYOUJI_NO");

        // 検索条件
        where.stringColumn("A_MULTCODE_ID").equal(multCodeId);
        if (multCodeProp != null) {
            // 検索キーに"コード値"が指定されている場合
            where.stringColumn("A_CODE_PROP").equal(multCodeProp);
        }
        where.timestampColumn("A_YUKO_FROM_DT").lessThanEqualSysdate();
        where.timestampColumn("A_YUKO_END_DT").greaterThanSysdate();

        // ソート順
        ordClause.column("A_HYOUJI_NO").asc();

        // 処理実行
        Iterator data = SimpleSQLExecuter.select(conn, "E_MULTIPURP_CODE", selClause,
                        where, ordClause, hintClauseSel).iterator();

        return data;

    }


    /**
     * <p>[概 要] 汎用コードコレクションの反復子を取得します。</p>
     * <p>[詳 細] 指定されたコードIDをキーに、汎用コードマスタテーブルを検索し、
     *            汎用コードコレクションの反復子を取得します。
     *            システム日付を元に有効なデータのみを取得します。
     *            ソートは表示順番号(A_HYOUJI_NO)で行われます。</p>
     * <p>[備 考] 汎用コードコレクションの反復子を取得できなかった場合は null を返します。</p>
     * @param conn データベースコネクション
     * @param multCodeId 汎用コードID
     * @return 汎用コードコレクションの反復子
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public static Iterator getMultipurpCodeIt(DBConnection conn, String multCodeId)
                    throws SQLException {

        // 処理実行
        Iterator multCodeIt = getMultipurpCodeData(conn, multCodeId, null);

        if (!multCodeIt.hasNext()) {
            // 取得できない場合は明示的に null を返却する。
            multCodeIt = null;
        }

        return multCodeIt;

    }


    /**
     * <p>[概 要] 汎用コードコレクションの反復子を取得します。</p>
     * <p>[詳 細] 指定されたコードID、コード値をキーに、汎用コードマスタテーブルを検索し、
     *            汎用コードコレクションの反復子を取得します。
     *            システム日付を元に有効なデータのみを取得します。
     *            ソートは表示順番号(A_HYOUJI_NO)で行われます。</p>
     * <p>[備 考] 汎用コードコレクションの反復子を取得できなかった場合は null を返します。</p>
     * @param conn データベースコネクション
     * @param multCodeId 汎用コードID
     * @param multCodeProp コード値
     * @return 汎用コードコレクションの反復子
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public static Iterator getMultipurpCodeIt(DBConnection conn, String multCodeId,
                    String multCodeProp) throws SQLException {

        // 処理実行
        Iterator multCodeIt = getMultipurpCodeData(conn, multCodeId, multCodeProp);

        if (!multCodeIt.hasNext()) {
            // 取得できない場合は明示的に null を返却する。
            multCodeIt = null;
        }

        return multCodeIt;

    }


    /**
     * <p>[概 要] 汎用コードを取得します。</p>
     * <p>[詳 細] 指定されたコードID、コード値をキーに、汎用コードマスタテーブルを検索し、
     *            選択フィールドの値を取得します。
     *            システム日付を元に有効なデータのみを取得します。</p>
     * <p>[備 考] 汎用コードを取得できなかった場合は null を返します。</p>
     * @param conn データベースコネクション
     * @param multCodeId 汎用コードID
     * @param multCodeProp コード値
     * @param selectColumn 選択フィールド名
     * @return 汎用コード
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public static String getMultipurpCode(DBConnection conn, String multCodeId,
                    String multCodeProp, String selectColumn) throws SQLException {

        HintClause hintClauseSel = new HintClause();
        SelectClause selClause = new SelectClause();
        WhereClause where = new WhereClause();
        OrderByClause ordClause = new OrderByClause();
        String multCode = new String();

        // ヒント句の設定
        hintClauseSel.setComment(DBUtil.createSelHintComment("MultipurpCodeManager"));
        hintClauseSel.setAccessPath("FIRST_ROWS");

        // 項目
        selClause.column(selectColumn);

        // 検索条件
        where.stringColumn("A_MULTCODE_ID").equal(multCodeId);
        where.stringColumn("A_CODE_PROP").equal(multCodeProp);
        where.timestampColumn("A_YUKO_FROM_DT").lessThanEqualSysdate();
        where.timestampColumn("A_YUKO_END_DT").greaterThanSysdate();

        // 処理実行
        Iterator multCdIt = SimpleSQLExecuter.select(conn, "E_MULTIPURP_CODE", selClause,
                        where, ordClause, hintClauseSel).iterator();
        if (multCdIt.hasNext()) {
            multCode = ((String) ((HashMap) multCdIt.next()).get(selectColumn));
        } else {
            // 取得できない場合は明示的に null を返却する。
            multCode = null;
        }
        return multCode;
    }


    /**
     * <p>[概 要] タイマ関連のコード属性を取得し、整数値に変換して返します。</p>
     * <p>[詳 細] (以下を参照)
     * <ol type="1">
     * <li>タイマ設定値や時間間隔など、主にタイマ関連のコード属性を取得するための
     *     ユーティリティメソッドです。</li>
     * <li>指定された汎用コード ID、コード値をキーに汎用コードマスタテーブルを検索し、
     *     指定された列名の値を整数値に変換して返します。</li>
     * <li>以下に該当する場合は指定された省略値を返します。</li>
     * <ul>
     * <li>汎用コードマスタテーブルに該当レコードが存在しない場合</li>
     * <li>指定された列の値が null の場合</li>
     * <li>指定された列の値を整数値に変換できない場合</li>
     * <li>指定された列の値がゼロ以下の場合</li>
     * </ul>
     * </ol>
     * <p>[備 考] 引数の妥当性は一切検証しません。
     *            例えば汎用コード ID に区分を定義する ID を指定したり、列名に汎用コード
     *            ID を指定したりしても、このメソッドは例外をスローしません。
     *            引数の妥当性はこのメソッドの呼び出し側が保証しなければならない点に
     *            注意して下さい。</p>
     * @param conn データベースコネクション
     * @param multCodeId 汎用コード ID
     * @param codeProp コード値
     * @param selectColumn 列名
     * @param defaultValue 省略値
     * @return 指定された列名の値。ただし、値を取得できない、または整数値への変換に
     *         失敗した場合は指定された省略値
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public static int getTimerProperty(DBConnection conn, String multCodeId,
                    String codeProp, String selectColumn, int defaultValue)
                    throws SQLException {

        String textValue = getMultipurpCode(conn, multCodeId, codeProp, selectColumn);

        if (textValue == null) {
            return defaultValue;
        }

        int value = 0;

        try {
            value = Integer.parseInt(textValue);
        } catch (NumberFormatException nfEx) {
            return defaultValue;
        }

        return (value > 0) ? value : defaultValue;

    }

}

/*
 * $Log: MultipurpCodeManager.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
