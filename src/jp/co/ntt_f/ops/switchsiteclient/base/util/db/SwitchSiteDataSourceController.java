package jp.co.ntt_f.ops.switchsiteclient.base.util.db;

import oracle.jdbc.pool.OracleConnectionCacheManager;
import oracle.jdbc.pool.OracleDataSource;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.LogUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.ServiceStateConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.parts.string.ComwarePrimitiveCheckException;
import jp.co.nttcom.parts.string.PrimitiveChecker;
import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;

import java.lang.reflect.Constructor;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Map;

/**
 * <p>[概 要] JDBC ドライバに対応するデータソースコントローラです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] (以下を参照)</p>
 * <ol type="1">
 * <li>アプリケーションがこのクラスを直接使用することはありません。
 * アプリケーションは DataSourceControllerProxy から透過的に
 * このクラスへアクセスします。</li>
 * <li>ログインユーザーが複数のスキーマのテーブルを参照している為特定できません。</li>
 * </ol>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 * 全てのメソッドが複数のスレッドから並行して使用できるよう
 * 十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2017/05/11 III-V1-5-1 新規</p>
 * <p>Copyright(c) 2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1 $</p>
 * @author 2017/05/11 土屋 裕児 初版
 */
public final class SwitchSiteDataSourceController implements IDataSourceController {

    /**
     * 履歴情報格納変数です。.
     */
    private static final String rcsid = "$Id: SwitchSiteDataSourceController.java,v 1.1 2017/06/14 04:42:10 y-tuchiya Exp $";

    /**
     * パラメータ情報のキー(現用サイト接続URL)です。.
     */
    static final String GENYOU_URL = "GENYOU_URL";
    
    /**
     * パラメータ情報のキー(予備サイト接続URL)です。.
     */
    static final String YOBI_URL = "YOBI_URL";

    /**
     * パラメータ情報のキー(現用サイトアクセス用ユーザー)です。.
     */
    static final String GENYOU_USER = "GENYOU_USER";

    /**
     * パラメータ情報のキー(現用サイトアクセス用パスワード)です。.
     */
    static final String GENYOU_PASSWORD = "GENYOU_PASSWORD";

    /**
     * パラメータ情報のキー(予備サイトアクセス用ユーザー)です。.
     */
    static final String YOBI_USER = "YOBI_USER";

    /**
     * パラメータ情報のキー(予備サイトアクセス用パスワード)です。
     */
    static final String YOBI_PASSWORD = "YOBI_PASSWORD";
    
    /**
     * パラメータ情報のキー(東スキーマ名)です。
     */
    static final String EAST_SCHEMA = "EAST_SCHEMA";

    /**
     * パラメータ情報のキー(接続有効確認リトライ回数)です。.
     */
    static final String AVAILABLE_TEST_RETRY_COUNT = "AVAILABLE_TEST_RETRY_COUNT";

    /**
     * パラメータ情報のキー(接続有効確認リトライ間隔)です。.
     */
    static final String AVAILABLE_TEST_RETRY_INTERVAL = "AVAILABLE_TEST_RETRY_INTERVAL";

    /**
     * パラメータ情報のキー(接続取得リトライ回数)です。.
     */
    static final String RETRYCOUNT = "RETRYCOUNT";

    /**
     * パラメータ情報のキー(接続取得タイムアウト時間)です。.
     */
    private static final String CONNECTIONWAITTIMEOUT = "ConnectionCacheProperties.ConnectionWaitTimeout";
    
    /**
     * パラメータ情報のキー(チェックモード)です。.
     */
    static final String CHECKMODE = "CHECKMODE";

    /**
     * このクラスの唯一のインスタンスです。.
     */
    private static SwitchSiteDataSourceController instance = new SwitchSiteDataSourceController();

    /**
     * メッセージ出力変数です。.
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(SwitchSiteDataSourceController.class);

    /**
     * プライマリ接続キャッシュ名です。.
     */
    private static final String PRIMARY_CONNECTIONCACHENAME =
            AdhocConfigMap.get(AdhocConfigMapKeys.APP_NAME) + "PrimaryCache";

    /**
     * セカンダリ接続キャッシュ名です。.
     */
    private static final String SECONDARY_CONNECTIONCACHENAME =
            AdhocConfigMap.get(AdhocConfigMapKeys.APP_NAME) + "SecondaryCache";

    /**
     * このデータソースコントローラから取得できるデータベースコネクションに
     * 対応する PreparedStatement のクラス名です。.
     */
    private static final String PSTMT_CLASS = "jp.co.ntt_f.ops.base.util.db.DBPreparedStatementJdk14";

    /**
     * プライベートロックです。.
     */
    private final Object lock = new Object();

    /**
     * 現在の状態を示します。.
     */
    private int state = ServiceStateConstants.UNAVAILABLE;

    /**
     * 現用サイトのデータソースです。.
     */
    private OracleDataSource genyouDataSource;

    /**
     * 予備サイトのデータソースです。.
     */
    private OracleDataSource yobiDataSource;

    /**
     * パラメータ情報です。.
     */
    private SwitchSiteDataSourceControllerParameters paramInfo;
    
    /**
     * 現用サイトのデータソースの初期化の成否の判定用フラグです。.
     */
    private static boolean canGenyouDataSource = false;
    
    /**
     * 予備サイトのデータソースの初期化の成否の判定用フラグです。.
     */
    private static boolean canYobiDataSource = false;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     * <p>[履 歴] 2017/05/11 III-V1-5-1 新規</p>
     */
    private SwitchSiteDataSourceController() {
    }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>.
     * <p>[履 歴] 2017/05/11 III-V1-5-1 新規</p>
     * @return このクラスのインスタンス
     */
    public static SwitchSiteDataSourceController getInstance() {
        return instance;
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>プライマリデータソースを初期化します。</li>
     * <li>激甚運用中の場合のみセカンダリデータソースを初期化します。</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>.
     * <p>[履 歴] 2017/05/11 III-V1-5-1 新規</p>
     * @param args 初期処理に必要なパラメータを格納したマップ
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    public void initialize(Map args) throws ComwareAppInitFinException {

        synchronized (lock) {
            // すでに初期処理が実行されている場合はエラーとする
            if (state != ServiceStateConstants.UNAVAILABLE) {
                throw new ComwareAppInitFinException("DataSourceController is already initialized");
            }

            // 初期処理パラメータを検証する
            checkParameters(args);

            // 現在の状態を初期処理中に更新する
            state = ServiceStateConstants.INITIALIZING;
        }

        Constructor newConstructor = null;
        SwitchSiteDataSourceControllerParameters newParamInfo = null;
        OracleDataSource newGenyouDataSource = null;
        OracleDataSource newYobiDataSource = null;

        try {
            // このデータソースコントローラから取得できるデータベースコネクションに
            // 対応する PreparedStatement のコンストラクタを取得する
            Class cls = Class.forName(PSTMT_CLASS);
            Class[] types = new Class[] {PreparedStatement.class, String.class};
            newConstructor = cls.getDeclaredConstructor(types);

            // 初期処理パラメータの格納形式をマップから POJO へ変換する
            newParamInfo = new SwitchSiteDataSourceControllerParameters(args, newConstructor);

            // 現用サイトおよび予備サイトのデータソースを初期化する
            newGenyouDataSource = initializeDataSource(true, newParamInfo);
            newYobiDataSource = initializeDataSource(false, newParamInfo);

        } catch (Exception e) {

            // 現在の状態を元に戻す
            synchronized (lock) {
                state = ServiceStateConstants.UNAVAILABLE;
            }
            throw new ComwareAppInitFinException(e, e.getMessage());
        }

        // インスタンスフィールドを最新の内容に更新する
        synchronized (lock) {
            state = ServiceStateConstants.AVAILABLE;
            genyouDataSource = newGenyouDataSource;
            yobiDataSource = newYobiDataSource;
            paramInfo = newParamInfo;
        }

    }
    
    /**
     * <p>[概 要] データソースを初期化します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/11 III-V1-5-1 新規</p>
     * @param isPrimary true:現用サイトのDBコネクションをキャッシュする。
     *                  false:予備サイトのDBコネクションをキャッシュする
     * @param newParamInfo パラメータ情報
     * @return OracleDataSource オブジェクト
     */
    private OracleDataSource initializeDataSource(boolean isPrimary,
            SwitchSiteDataSourceControllerParameters newParamInfo) {

        String url = null;
        String user = null;
        String password = null;
        String cacheName = null;

        // キャッシュするDBコネクションの情報を取得
        // true:現用, false:予備
        if (isPrimary) {
            url = newParamInfo.getGenyouUrl();
            user = newParamInfo.getGenyouUser();
            password = newParamInfo.getGenyouPassword();
            cacheName = PRIMARY_CONNECTIONCACHENAME;
        } else {
            url = newParamInfo.getYobiUrl();
            user = newParamInfo.getYobiUser();
            password = newParamInfo.getYobiPassword();
            cacheName = SECONDARY_CONNECTIONCACHENAME;
        }
        
        OracleDataSource newDataSource = null;
        
        try {

            OracleConnectionCacheManager occm = OracleConnectionCacheManager.getConnectionCacheManagerInstance();

            // 念のため接続キャッシュがすでに存在するか確認し、存在すれば削除する
            if (occm.existsCache(cacheName)) {
                occm.removeCache(cacheName, 0);
            }

            // データソースを生成する
            newDataSource = new OracleDataSource();

            // 接続プロパティを設定する
            newDataSource.setURL(url);
            newDataSource.setUser(user);
            newDataSource.setPassword(password);
            newDataSource.setConnectionProperties(newParamInfo.getConnectionProperties());

            // 接続キャッシュを有効にする
            newDataSource.setConnectionCachingEnabled(true);
            newDataSource.setConnectionCacheName(cacheName);

            // 文キャッシュを有効にする
            newDataSource.setImplicitCachingEnabled(true);

            // 接続キャッシュを生成してデータソースに関連付ける
            occm.createCache(cacheName, newDataSource, newParamInfo.getConnectionCacheProperties());
            
            if (isPrimary) {
                canGenyouDataSource = true;
            } else {
                canYobiDataSource = true;
            }
            
            return newDataSource;
        
        } catch (Exception e) {
            
            e.printStackTrace();
            
            // 例外発生時にデータソースが初期化されている場合はクローズする。
            if (newDataSource != null) {
                try {
                    newDataSource.close();
                } catch (SQLException dsCloseEx) {
                    writeWarningLog(dsCloseEx);
                }
            }
            return null;
        }
    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] 全てのデータソースをクローズします。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/11 III-V1-5-1 新規</p>
     * @param args 終了処理に必要なパラメータを格納したマップ
     * @throws ComwareAppInitFinException 終了処理に失敗した場合
     */
    public void terminate(Map args) throws ComwareAppInitFinException {

        OracleDataSource oldGenyouDataSource = null;
        OracleDataSource oldYobiDataSource = null;

        synchronized (lock) {
            // まだ初期処理が実行されていない場合はエラーとする
            if (state != ServiceStateConstants.AVAILABLE) {
                throw new ComwareAppInitFinException(
                        "DataSourceController is not initialized");
            }

            oldGenyouDataSource = genyouDataSource;
            oldYobiDataSource = yobiDataSource;

            // インスタンスフィールドをクリアする
            state = ServiceStateConstants.UNAVAILABLE;
            genyouDataSource = null;
            yobiDataSource = null;
            paramInfo = null;
        }

        // データソースは synchronized ブロックの外でクローズする。
        // これはデータソースのクローズでは全てのプールされた接続が
        // 未使用になるまで待機するため、それによってプライベート
        // ロックを長時間保有してしまうことを避けるためである
        if (oldGenyouDataSource != null) {
            try {
                oldGenyouDataSource.close();
            } catch (SQLException sqlEx) {
                writeWarningLog(sqlEx);
            }
        }
        if (oldYobiDataSource != null) {
            try {
                oldYobiDataSource.close();
            } catch (SQLException sqlEx) {
                writeWarningLog(sqlEx);
            }
        }

    }

    /**
     * <p>[概 要] 現用サイトのデータソースからコネクションを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/11 III-V1-5-1 新規</p>
     * @return DBConnection オブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @throws IllegalStateException まだ初期処理が実行されていない場合
     */
    public DBConnection getGenyouDBConnection() throws SQLException {

        OracleDataSource ods = null;
        String user = null;
        String schema = null;
        SwitchSiteDataSourceControllerParameters currentParamInfo = null;

        synchronized (lock) {
            // まだ初期処理が実行されていない場合はエラーとする
            if (state != ServiceStateConstants.AVAILABLE) {
                throw new IllegalStateException(
                        "DataSourceController is not initialized");
            }

            currentParamInfo = paramInfo;

            ods = genyouDataSource;
            user = currentParamInfo.getGenyouUser();
            schema = currentParamInfo.getEastSchema();
        }

        return getDBConnectionMain(ods, user, schema, currentParamInfo);

    }

    /**
     * <p>[概 要] セカンダリデータソースからコネクションを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/11 III-V1-5-1 新規</p>
     * @return DBConnection オブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @throws IllegalStateException まだ初期処理が実行されていない場合
     */
    public DBConnection getYobiDBConnection() throws SQLException {

        OracleDataSource ods = null;
        String user = null;
        String schema = null;
        SwitchSiteDataSourceControllerParameters currentParamInfo = null;

        synchronized (lock) {
            // まだ初期処理が実行されていない場合はエラーとする
            if (state != ServiceStateConstants.AVAILABLE) {
                throw new IllegalStateException(
                        "DataSourceController is not initialized");
            }

            currentParamInfo = paramInfo;

            ods = yobiDataSource;
            user = currentParamInfo.getYobiUser();
            schema = currentParamInfo.getEastSchema();
        }

        return getDBConnectionMain(ods, user, schema, currentParamInfo);

    }

    /**
     * <p>[概 要] データソースからコネクションを取得します。</p>
     * <p>[詳 細] コネクション取得のメイン処理です。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/11 III-V1-5-1 新規</p>
     * @param ods データソース
     * @param user ユーザー
     * @param schema スキーマ名
     * @param currentParamInfo パラメータ情報
     * @return DBConnection オブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private DBConnection getDBConnectionMain(OracleDataSource ods, String user,
            String schema, SwitchSiteDataSourceControllerParameters currentParamInfo)
            throws SQLException {

        // 接続の有効確認に関するパラメータを取得する
        int availableTestRetryCount = currentParamInfo.getAvailableTestRetryCount();
        long availableTestRetryInterval = currentParamInfo.getAvailableTestRetryInterval();

        // 接続の取得に関するパラメータを取得する
        int retryCount = currentParamInfo.getRetryCount();

        DBConnection dbConn = null;
        Connection conn = null;
        boolean isDebug = MHH.isDebug();

        // 接続の有効確認は最大（接続有効確認リトライ回数＋１）回試行する
        for (int i = 0; i <= availableTestRetryCount; i++) {
            if (isDebug) {
                MHH.debug("available test count " + (i + 1));
            }

            try {
                // 接続の取得は最大（接続取得リトライ回数＋１）回試行する
                for (int j = 0; j <= retryCount; j++) {
                    if (isDebug) {
                        MHH.debug("getConnection count " + (j + 1));
                    }

                    // 接続キャッシュからプールされた接続を取得する
                    conn = ods.getConnection();

                    // プールされた接続を取得できた場合はその時点でループを終了する。
                    // 取得できなかった場合は接続の取得を再試行する
                    if (conn != null) {
                        break;
                    }
                }

                // プールされた接続が全て使用中の場合は null を返す
                if (conn == null) {
                    return null;
                }

                // 自動コミット無効をデフォルトとする
                conn.setAutoCommit(false);

                // ロールバックでトランザクション残り（もしあれば）のキャンセルと
                // 接続の有効確認を行う（確認のほうが主目的である）
                conn.rollback();

                dbConn = new DBConnection(conn, currentParamInfo.isCheckMode(),
                        currentParamInfo.getPreparedStatementConstructor());

                dbConn.setUser(user);
                dbConn.setSchema(schema);

                break;
            } catch (SQLException e) {
                // 有効でなかった接続を閉じる
                if (conn != null) {
                    try {
                        conn.close();
                    } catch (SQLException se) {
                    } finally {
                        conn = null;
                    }
                }

                // 最大回数リトライしても有効な接続を取得できない場合は
                // エラーとして例外をスローする
                if (i == availableTestRetryCount) {
                    throw e;
                }

                try {
                    // 接続有効確認リトライ間隔で指定された時間だけ待機する
                    Thread.sleep(availableTestRetryInterval);
                } catch (InterruptedException irEx) {
                }
            }
        }

        return dbConn;

    }

    /**
     * <p>[概 要] 初期処理パラメータをチェックします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/11 III-V1-5-1 新規</p>
     * @param args 初期処理パラメータを格納したマップ
     * @throws ComwareAppInitFinException 不正なパラメータを検出した場合
     */
    private void checkParameters(Map args) throws ComwareAppInitFinException {

        // 現用サイト及び予備サイトの接続 URL
        checkString(GENYOU_USER, (String) args.get(GENYOU_USER), true);
        checkString(YOBI_URL, (String) args.get(YOBI_URL), true);

        // 現用サイト及び予備サイトの接続情報(ユーザ、パスワード)
        checkString(GENYOU_USER, (String) args.get(GENYOU_USER), true);
        checkString(GENYOU_PASSWORD, (String) args.get(GENYOU_PASSWORD), true);
        checkString(YOBI_USER, (String) args.get(YOBI_USER), true);
        checkString(YOBI_PASSWORD, (String) args.get(YOBI_PASSWORD), true);

        // 接続有効確認リトライ回数及びリトライ間隔
        checkInteger(AVAILABLE_TEST_RETRY_COUNT, (String) args.get(AVAILABLE_TEST_RETRY_COUNT), 0, Integer.MAX_VALUE, false);
        checkInteger(AVAILABLE_TEST_RETRY_INTERVAL, (String) args.get(AVAILABLE_TEST_RETRY_INTERVAL), 0, Long.MAX_VALUE, false);

        // 接続取得リトライ回数
        checkInteger(RETRYCOUNT, (String) args.get(RETRYCOUNT), 0, Integer.MAX_VALUE, true);

        // 接続取得タイムアウト時間
        checkInteger(CONNECTIONWAITTIMEOUT, (String) args.get(CONNECTIONWAITTIMEOUT), 0, Integer.MAX_VALUE, true);
    }

    /**
     * <p>[概 要] 文字列パラメータの妥当性を検証します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] isRequiredParameter が false の場合はパラメータ値が null、
     * または空文字列であっても不正なパラメータ値とはなりません。</p>
     * <p>[履 歴] 2017/05/11 III-V1-5-1 新規</p>
     * @param paramName パラメータ名
     * @param paramValue パラメータ値
     * @param isRequiredParameter 必須パラメータなら true、そうでなければ false
     * @throws ComwareAppInitFinException パラメータ値が不正な場合
     */
    private void checkString(String paramName, String paramValue,
            boolean isRequiredParameter) throws ComwareAppInitFinException {
        if (!isRequiredParameter) {
            if ((paramValue == null) || (paramValue.length() == 0)) {
                return;
            }
        }
        try {
            PrimitiveChecker.checkString(paramValue, 1, Integer.MAX_VALUE);
        } catch (ComwarePrimitiveCheckException checkEx) {
            throw new ComwareAppInitFinException(checkEx,
                    "parameter error : " + paramName);
        }
    }

    /**
     * <p>[概 要] 数値パラメータの妥当性を検証します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] isRequiredParameter が false の場合はパラメータ値が null、
     * または空文字列であっても不正なパラメータ値とはなりません。</p>
     * <p>[履 歴] 2017/05/11 III-V1-5-1 新規</p>
     * @param paramName パラメータ名
     * @param paramValue パラメータ値
     * @param min 最小値
     * @param max 最大値
     * @param isRequiredParameter 必須パラメータなら true、そうでなければ false
     * @throws ComwareAppInitFinException パラメータ値が不正な場合
     */
    private void checkInteger(String paramName, String paramValue, long min, long max,
            boolean isRequiredParameter) throws ComwareAppInitFinException {
        if (!isRequiredParameter) {
            if ((paramValue == null) || (paramValue.length() == 0)) {
                return;
            }
        }
        try {
            PrimitiveChecker.checkInteger(paramValue, min, max);
        } catch (ComwarePrimitiveCheckException checkEx) {
            throw new ComwareAppInitFinException(checkEx,
                    "parameter error : " + paramName);
        }
    }
    

    /**
     * <p>[概 要] 現用データソースからコネクション取得可能であるか調べる。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/11 III-V1-5-1 新規</p>
     * @return コネクション取得が可能の場合は true、そうでない場合は false
     */
    public boolean canGenyouDataSource() {
        return canGenyouDataSource;
    }

    /**
     * <p>[概 要] 予備データソースからコネクション取得可能であるか調べる。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/11 III-V1-5-1 新規</p>
     * @return コネクション取得が可能の場合は true、そうでない場合は false
     */
    public boolean canYobiDataSource() {
        return canYobiDataSource;
    }

    /**
     * <p>[概 要] データソースをクローズします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] データソースのクローズに失敗した場合は警告ログを出力します。</p>.
     * <p>[履 歴] 2017/05/11 III-V1-5-1 新規</p>
     * @param ods データソース
     */
    private void closeDataSource(OracleDataSource ods) {

        try {
            ods.close();
        } catch (SQLException sqlEx) {
            writeWarningLog(sqlEx);
        }

    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>.
     * <p>[履 歴] 2017/05/11 III-V1-5-1 新規</p>
     * @param e 警告ログの出力原因となった例外
     */
    private void writeWarningLog(Exception e) {

        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(
                AdhocConfigMap.get(AdhocConfigMapKeys.BASE_FUNCTION_NAME));
        logHelper.setUserId(AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
        logHelper.setMessageId("LZ00110");
        logHelper.setException(e);
        logHelper.writeLog();

    }

    /**
     * <p>[概 要] システム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>.
     * <p>[履 歴] 2017/05/11 III-V1-5-1 新規</p>
     * @param functionName 実行機能名
     * @param bizEx システム異常ログの出力原因となった BusinessComponentException
     */
    private void writeFatalErrorLog(String functionName,
            BusinessComponentException bizEx) {

        String userId = AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID);

        FatalErrorLogHelper logHelper =
                LogUtil.createFatalErrorLogHelper(functionName, userId, bizEx);
        logHelper.writeLog();

    }

}

/*
 * $Log: SwitchSiteDataSourceController.java,v $
 * Revision 1.1  2017/06/14 04:42:10  y-tuchiya
 * III-V1-5-1 サイト切替切戻機能 コメント反映(ログ、ダイアログは除く)
 *
 */
