package jp.co.ntt_f.ops.base.util.db;

import java.lang.reflect.Constructor;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Map;

import oracle.jdbc.pool.OracleConnectionCacheManager;
import oracle.jdbc.pool.OracleDataSource;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.parts.string.ComwarePrimitiveCheckException;
import jp.co.nttcom.parts.string.PrimitiveChecker;
import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.services.event.bizcomponent.common.GekijinFlgGetBC;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.LogUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
//III-V1-5-1 削除行
//import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.ServiceStateConstants;

/**
 * <p>[概 要] Oracle10g JDBC ドライバに対応するデータソースコントローラです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] (以下を参照)</p>
 * <ol type="1">
 * <li>アプリケーションがこのクラスを直接使用することはありません。
 *     アプリケーションは DataSourceControllerProxy から透過的に
 *     このクラスへアクセスします。</li>
 * <li>2005/02/19 現在スキーマ名は使用していません。
 *     ログインユーザーが複数のスキーマのテーブルを参照している為特定できません。</li>
 * </ol>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[履 歴] 2017/06/21 III-V1-5-1 変更</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.11 $</p>
 * @author 広瀬 直之
 * @author 2017/06/21 田頭 翼 III-V1-5-1 変更
 */
final class Oracle10gDataSourceController implements IDataSourceController {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: Oracle10gDataSourceController.java,v 1.11 2017/06/28 04:11:38 t.tagashira Exp $";

    /**
     * パラメータ情報のキー(接続URL)です。
     */
    static final String URL = "URL";

    /**
     * パラメータ情報のキー(プライマリ東西 OPC 識別 CD)です。
     */
    static final String PRIMARY_OPCSBTCD = "PRIMARY.OPCSBTCD";

    /**
     * パラメータ情報のキー(プライマリユーザー)です。
     */
    static final String PRIMARY_USER = "PRIMARY.USER";

    /**
     * パラメータ情報のキー(プライマリパスワード)です。
     */
    static final String PRIMARY_PASSWORD = "PRIMARY.PASSWORD";

    /**
     * パラメータ情報のキー(プライマリスキーマ名)です。
     */
    static final String PRIMARY_SCHEMA = "PRIMARY.SCHEMA";

    /**
     * パラメータ情報のキー(セカンダリ東西 OPC 識別 CD)です。
     */
    static final String SECONDARY_OPCSBTCD = "SECONDARY.OPCSBTCD";

    /**
     * パラメータ情報のキー(セカンダリユーザー)です。
     */
    static final String SECONDARY_USER = "SECONDARY.USER";

    /**
     * パラメータ情報のキー(セカンダリパスワード)です。
     */
    static final String SECONDARY_PASSWORD = "SECONDARY.PASSWORD";

    /**
     * パラメータ情報のキー(セカンダリスキーマ名)です。
     */
    static final String SECONDARY_SCHEMA = "SECONDARY.SCHEMA";

    /**
     * パラメータ情報のキー(東西 DBLink 名)です。
     */
    static final String EAST_AND_WEST_DB_LINK_NAME = "EAST_AND_WEST_DB_LINK_NAME";

    // III-V1-5-1 追加開始
    /**
     * パラメータ情報のキー(東 DBLink 名)です。
     */
    static final String EAST_DB_LINK_NAME = "EAST_DB_LINK_NAME";

    /**
     * パラメータ情報のキー(西 DBLink 名)です。
     */
    static final String WEST_DB_LINK_NAME = "WEST_DB_LINK_NAME";

    // III-V1-5-1 追加終了
    
    /**
     * パラメータ情報のキー(接続有効確認リトライ回数)です。
     */
    static final String AVAILABLE_TEST_RETRY_COUNT = "AVAILABLE_TEST_RETRY_COUNT";

    /**
     * パラメータ情報のキー(接続有効確認リトライ間隔)です。
     */
    static final String AVAILABLE_TEST_RETRY_INTERVAL = "AVAILABLE_TEST_RETRY_INTERVAL";

    /**
     * パラメータ情報のキー(接続取得リトライ回数)です。
     */
    static final String RETRYCOUNT = "RETRYCOUNT";

    /**
     * パラメータ情報のキー(チェックモード)です。
     */
    static final String CHECKMODE = "CHECKMODE";

    /**
     * パラメータ情報のキー(接続取得タイムアウト時間)です。
     */
    private static final String CONNECTIONWAITTIMEOUT = "ConnectionCacheProperties.ConnectionWaitTimeout";

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static Oracle10gDataSourceController instance
        = new Oracle10gDataSourceController();

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(Oracle10gDataSourceController.class);

    /**
     * プライマリ接続キャッシュ名です。
     */
    private static final String PRIMARY_CONNECTIONCACHENAME
        = AdhocConfigMap.get(AdhocConfigMapKeys.APP_NAME) + "PrimaryCache";

    /**
     * セカンダリ接続キャッシュ名です。
     */
    private static final String SECONDARY_CONNECTIONCACHENAME
        = AdhocConfigMap.get(AdhocConfigMapKeys.APP_NAME) + "SecondaryCache";

    /**
     * このデータソースコントローラから取得できるデータベースコネクションに
     * 対応する PreparedStatement のクラス名です。
     */
    private static final String PSTMT_CLASS
        = "jp.co.ntt_f.ops.base.util.db.DBPreparedStatementJdk14";

    /**
     * プライベートロックです。
     */
    private final Object lock = new Object();

    /**
     * 現在の状態を示します。
     */
    private int state = ServiceStateConstants.UNAVAILABLE;

    /**
     * プライマリデータソースです。
     */
    private OracleDataSource primaryDataSource;

    /**
     * セカンダリデータソースです。
     */
    private OracleDataSource secondaryDataSource;

    /**
     * パラメータ情報です。
     */
    private Oracle10gDataSourceControllerParameters paramInfo;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private Oracle10gDataSourceController() {
    }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * @return このクラスのインスタンス
     */
    public static Oracle10gDataSourceController getInstance() {
        return instance;
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>プライマリデータソースを初期化します。</li>
     * <li>激甚運用中の場合のみセカンダリデータソースを初期化します。</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * @param args 初期処理に必要なパラメータを格納したマップ
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    public void initialize(Map args) throws ComwareAppInitFinException {

        synchronized (lock) {
            // すでに初期処理が実行されている場合はエラーとする
            if (state != ServiceStateConstants.UNAVAILABLE) {
                throw new ComwareAppInitFinException(
                    "DataSourceController is already initialized");
            }

            // 初期処理パラメータを検証する
            checkParameters(args);

            // 現在の状態を初期処理中に更新する
            state = ServiceStateConstants.INITIALIZING;
        }

        Constructor newConstructor = null;
        Oracle10gDataSourceControllerParameters newParamInfo = null;
        OracleDataSource newPrimaryDataSource = null;
        OracleDataSource newSecondaryDataSource = null;

        try {
            // このデータソースコントローラから取得できるデータベースコネクションに
            // 対応する PreparedStatement のコンストラクタを取得する
            Class cls = Class.forName(PSTMT_CLASS);
            Class[] types = new Class[] {PreparedStatement.class, String.class};
            newConstructor = cls.getDeclaredConstructor(types);

            // 初期処理パラメータの格納形式をマップから POJO へ変換する
            newParamInfo = new Oracle10gDataSourceControllerParameters(args, newConstructor);

            // プライマリデータソースを初期化する
            newPrimaryDataSource = initializeDataSource(true, newParamInfo);

            // III-V1-5-1 修正開始
            // // プライマリデータソースが示すデータベースから激甚状態を取得する
            // int gekijinFlg = getGekijinFlg(newPrimaryDataSource, newParamInfo);
            // 
            // // 激甚運用中の場合はセカンダリデータソースも初期化する
            // if (gekijinFlg == GekijinFlgConstants.SEVERE_OPERATION) {
            //     newSecondaryDataSource = initializeDataSource(false, newParamInfo);
            // }
            newSecondaryDataSource = initializeDataSource(false, newParamInfo);
            // III-V1-5-1 修正終了
        } catch (Exception e) {
            // すでにプライマリデータソースが初期化されていればクローズする
            if (newPrimaryDataSource != null) {
                try {
                    newPrimaryDataSource.close();
                } catch (SQLException dsCloseEx) {
                    writeWarningLog(dsCloseEx);
                }
            }
            // 現在の状態を元に戻す
            synchronized (lock) {
                state = ServiceStateConstants.UNAVAILABLE;
            }

            throw new ComwareAppInitFinException(e, e.getMessage());
        }

        // インスタンスフィールドを最新の内容に更新する
        synchronized (lock) {
            state = ServiceStateConstants.AVAILABLE;
            primaryDataSource = newPrimaryDataSource;
            secondaryDataSource = newSecondaryDataSource;
            paramInfo = newParamInfo;
        }

    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] 全てのデータソースをクローズします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args 終了処理に必要なパラメータを格納したマップ
     * @throws ComwareAppInitFinException 終了処理に失敗した場合
     */
    public void terminate(Map args) throws ComwareAppInitFinException {

        OracleDataSource oldPrimaryDataSource = null;
        OracleDataSource oldSecondaryDataSource = null;

        synchronized (lock) {
            // まだ初期処理が実行されていない場合はエラーとする
            if (state != ServiceStateConstants.AVAILABLE) {
                throw new ComwareAppInitFinException(
                    "DataSourceController is not initialized");
            }

            oldPrimaryDataSource = primaryDataSource;
            oldSecondaryDataSource = secondaryDataSource;

            // インスタンスフィールドをクリアする
            state = ServiceStateConstants.UNAVAILABLE;
            primaryDataSource = null;
            secondaryDataSource = null;
            paramInfo = null;
        }

        // データソースは synchronized ブロックの外でクローズする。
        // これはデータソースのクローズでは全てのプールされた接続が
        // 未使用になるまで待機するため、それによってプライベート
        // ロックを長時間保有してしまうことを避けるためである
        try {
            oldPrimaryDataSource.close();
        } catch (SQLException sqlEx) {
            writeWarningLog(sqlEx);
        }

        if (oldSecondaryDataSource != null) {
            try {
                oldSecondaryDataSource.close();
            } catch (SQLException sqlEx) {
                writeWarningLog(sqlEx);
            }
        }

    }

    /**
     * <p>[概 要] セカンダリデータソースの初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    public void startSecondary() throws ComwareAppInitFinException {

        synchronized (lock) {
            // まだ初期処理が実行されていない場合はエラーとする
            if (state != ServiceStateConstants.AVAILABLE) {
                throw new ComwareAppInitFinException(
                    "DataSourceController is not initialized");
            }

            // まだセカンダリデータソースが初期化されていない場合のみ初期化する
            if (secondaryDataSource == null) {
                // 終了処理を実行するスレッドと同期するため、セカンダリ
                // データソースの初期化は synchronized ブロック内で行う
                try {
                    secondaryDataSource = initializeDataSource(false, paramInfo);
                } catch (SQLException sqlEx) {
                    throw new ComwareAppInitFinException(sqlEx, sqlEx.getMessage());
                }
            }
        }

    }

    /**
     * <p>[概 要] セカンダリデータソースの終了処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws ComwareAppInitFinException 終了処理に失敗した場合
     */
    public void endSecondary() throws ComwareAppInitFinException {

        OracleDataSource oldSecondaryDataSource = null;

        synchronized (lock) {
            // まだ初期処理が実行されていない場合はエラーとする
            if (state != ServiceStateConstants.AVAILABLE) {
                throw new ComwareAppInitFinException(
                    "DataSourceController is not initialized");
            }

            oldSecondaryDataSource = secondaryDataSource;
            secondaryDataSource = null;
        }

        // まだセカンダリデータソースがクローズされていない場合のみクローズする
        if (oldSecondaryDataSource != null) {
            try {
                oldSecondaryDataSource.close();
            } catch (SQLException e) {
                writeWarningLog(e);
            }
        }

    }

    /**
     * <p>[概 要] 東西 OPC 識別 CD が示すデータソースからコネクションを取得します。</p>
     * <p>[詳 細] 東西 OPC 識別 CD がプライマリならプライマリデータソースから、
     *            セカンダリならセカンダリデータソースからコネクションを取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param opcSbtCd 東西 OPC 識別 CD
     * @return DBConnection オブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @throws IllegalArgumentException 不正な東西 OPC 識別 CD を指定した場合
     * @throws IllegalStateException まだ初期処理が実行されていない場合
     */
    public DBConnection getDBConnection(int opcSbtCd) throws SQLException {

        OracleDataSource ods = null;
        String user = null;
        String schema = null;
        // III-V1-5-1 追加行
        String dblinkname = null;
        Oracle10gDataSourceControllerParameters currentParamInfo = null;

        synchronized (lock) {
            // まだ初期処理が実行されていない場合はエラーとする
            if (state != ServiceStateConstants.AVAILABLE) {
                throw new IllegalStateException(
                    "DataSourceController is not initialized");
            }

            currentParamInfo = paramInfo;

            if (opcSbtCd == currentParamInfo.getPrimaryOpcSbtCd()) {
                ods = primaryDataSource;
                user = currentParamInfo.getPrimaryUser();
                schema = currentParamInfo.getPrimarySchema();
                // III-V1-5-1 追加行
                dblinkname = currentParamInfo.getWestDbLinkName();
            } else if (opcSbtCd == currentParamInfo.getSecondaryOpcSbtCd()) {
                // まだセカンダリデータソースが初期化されていない場合はエラーとする
                if (secondaryDataSource == null) {
                    throw new IllegalStateException(
                        "Secondary DataSource is not initialized");
                }

                ods = secondaryDataSource;
                user = currentParamInfo.getSecondaryUser();
                schema = currentParamInfo.getSecondarySchema();
                // III-V1-5-1 追加行
                dblinkname = currentParamInfo.getEastDbLinkName();
            } else {
                throw new IllegalArgumentException("Invalid : opcSbtCd = " + opcSbtCd);
            }
        }

        // III-V1-5-1 修正行
        //return getDBConnectionMain(ods, user, schema, currentParamInfo);
        return getDBConnectionMain(ods, user, schema, currentParamInfo,dblinkname);

    }

    /**
     * <p>[概 要] プライマリデータソースからコネクションを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return DBConnection オブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @throws IllegalStateException まだ初期処理が実行されていない場合
     */
    public DBConnection getPrimaryDBConnection() throws SQLException {

        OracleDataSource ods = null;
        String user = null;
        String schema = null;
        // III-V1-5-1 追加行
        String dblinkname = null;
        Oracle10gDataSourceControllerParameters currentParamInfo = null;

        synchronized (lock) {
            // まだ初期処理が実行されていない場合はエラーとする
            if (state != ServiceStateConstants.AVAILABLE) {
                throw new IllegalStateException(
                    "DataSourceController is not initialized");
            }

            currentParamInfo = paramInfo;

            ods = primaryDataSource;
            user = currentParamInfo.getPrimaryUser();
            schema = currentParamInfo.getPrimarySchema();
            // III-V1-5-1 追加行
            dblinkname = currentParamInfo.getWestDbLinkName();
        }

        // III-V1-5-1 修正行
        //return getDBConnectionMain(ods, user, schema, currentParamInfo);
        return getDBConnectionMain(ods, user, schema, currentParamInfo,dblinkname);

    }

    /**
     * <p>[概 要] セカンダリデータソースからコネクションを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return DBConnection オブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @throws IllegalStateException まだ初期処理が実行されていない場合
     */
    public DBConnection getSecondaryDBConnection() throws SQLException {

        OracleDataSource ods = null;
        String user = null;
        String schema = null;
        // III-V1-5-1 追加行
        String dblinkname = null;
        Oracle10gDataSourceControllerParameters currentParamInfo = null;

        synchronized (lock) {
            // まだ初期処理が実行されていない場合はエラーとする
            if (state != ServiceStateConstants.AVAILABLE) {
                throw new IllegalStateException(
                    "DataSourceController is not initialized");
            }

            // まだセカンダリデータソースが初期化されていない場合はエラーとする
            if (secondaryDataSource == null) {
                throw new IllegalStateException(
                    "Secondary DataSource is not initialized");
            }

            currentParamInfo = paramInfo;

            ods = secondaryDataSource;
            user = currentParamInfo.getSecondaryUser();
            schema = currentParamInfo.getSecondarySchema();
            // III-V1-5-1 追加行
            dblinkname = currentParamInfo.getEastDbLinkName();
        }

        // III-V1-5-1 修正行
        //return getDBConnectionMain(ods, user, schema, currentParamInfo);
        return getDBConnectionMain(ods, user, schema, currentParamInfo,dblinkname);

    }

    /**
     * <p>[概 要] プライマリ東西 OPC 識別 CD を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return プライマリ東西 OPC 識別 CD
     * @throws IllegalStateException まだ初期処理が実行されていない場合
     */
    public int getPrimaryOpcSbtCd() {

        synchronized (lock) {
            // まだ初期処理が実行されていない場合はエラーとする
            if (state != ServiceStateConstants.AVAILABLE) {
                throw new IllegalStateException(
                    "DataSourceController is not initialized");
            }

            return paramInfo.getPrimaryOpcSbtCd();
        }

    }

    /**
     * <p>[概 要] セカンダリ東西 OPC 識別 CD を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return セカンダリ東西 OPC 識別 CD
     * @throws IllegalStateException まだ初期処理が実行されていない場合
     */
    public int getSecondaryOpcSbtCd() {

        synchronized (lock) {
            // まだ初期処理が実行されていない場合はエラーとする
            if (state != ServiceStateConstants.AVAILABLE) {
                throw new IllegalStateException(
                    "DataSourceController is not initialized");
            }

            return paramInfo.getSecondaryOpcSbtCd();
        }

    }

    // III-V1-5-1 削除開始
    ///**
    // * <p>[概 要] 東西の DBLink 名 を取得します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @return 東西の DBLink 名
    // * @throws IllegalStateException まだ初期処理が実行されていない場合
    // */
    //public String getEastAndWestDbLinkName() {
    //
    //    synchronized (lock) {
    //        // まだ初期処理が実行されていない場合はエラーとする
    //        if (state != ServiceStateConstants.AVAILABLE) {
    //            throw new IllegalStateException(
    //                "DataSourceController is not initialized");
    //        }
    //
    //        return paramInfo.getEastAndWestDbLinkName();
    //    }
    //
    //}
    // III-V1-5-1 削除終了

    // III-V1-5-1 追加開始
    /**
     * <p>[概 要] 東側スキーマに接続するためのDBLink名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東の DBLink 名
     * @throws IllegalStateException まだ初期処理が実行されていない場合
     */
    public String getEastDbLinkName() {

        synchronized (lock) {
            // まだ初期処理が実行されていない場合はエラーとする
            if (state != ServiceStateConstants.AVAILABLE) {
                throw new IllegalStateException(
                    "DataSourceController is not initialized");
            }

            return paramInfo.getEastDbLinkName();
        }

    }

    /**
     * <p>[概 要] 西側スキーマに接続するためのDBLink名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 西の DBLink 名
     * @throws IllegalStateException まだ初期処理が実行されていない場合
     */
    public String getWestDbLinkName() {

        synchronized (lock) {
            // まだ初期処理が実行されていない場合はエラーとする
            if (state != ServiceStateConstants.AVAILABLE) {
                throw new IllegalStateException(
                    "DataSourceController is not initialized");
            }

            return paramInfo.getWestDbLinkName();
        }

    }

    /**
     * <p>[概 要] 東西OPC識別CDに対応するDBLink名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param opcSbtCd 東西 OPC 識別 CD
     * @return 東側スキーマまたは西側スキーマに接続するためのDBLink名
     * @throws EscapeBusinessComponentException 東西OPC識別コードが1又は2以外
     * @throws IllegalStateException まだ初期処理が実行されていない場合
     */
    public String getDbLinkName(int opcSbtCd) throws EscapeBusinessComponentException {

        synchronized (lock) {
            // まだ初期処理が実行されていない場合はエラーとする
            if (state != ServiceStateConstants.AVAILABLE) {
                throw new IllegalStateException(
                    "DataSourceController is not initialized");
            }

            // 東西OPC識別コードが東の場合、西側スキーマに接続するためのDBLink名を返す
            if (opcSbtCd == paramInfo.getPrimaryOpcSbtCd()) {
                return paramInfo.getWestDbLinkName();

             // 東西OPC識別コードが西の場合、西側スキーマに接続するためのDBLink名を返す
            }else if (opcSbtCd == paramInfo.getSecondaryOpcSbtCd()) {
                return paramInfo.getEastDbLinkName();
            }
            throw new EscapeBusinessComponentException();
        }

    }
    // III-V1-5-1 追加終了

    /**
     * <p>[概 要] プライマリスキーマ名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return プライマリスキーマ名
     * @throws IllegalStateException まだ初期処理が実行されていない場合
     */
    public String getPrimarySchema() {

        synchronized (lock) {
            // まだ初期処理が実行されていない場合はエラーとする
            if (state != ServiceStateConstants.AVAILABLE) {
                throw new IllegalStateException(
                    "DataSourceController is not initialized");
            }

            return paramInfo.getPrimarySchema();
        }

    }

    /**
     * <p>[概 要] セカンダリスキーマ名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return セカンダリスキーマ名
     * @throws IllegalStateException まだ初期処理が実行されていない場合
     */
    public String getSecondarySchema() {

        synchronized (lock) {
            // まだ初期処理が実行されていない場合はエラーとする
            if (state != ServiceStateConstants.AVAILABLE) {
                throw new IllegalStateException(
                    "DataSourceController is not initialized");
            }

            return paramInfo.getSecondarySchema();
        }

    }

    /**
     * <p>[概 要] データソースを初期化します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param isPrimary プライマリデータソースを初期化する場合は true、
     *                  セカンダリデータソースを初期化する場合は false
     * @param newParamInfo パラメータ情報
     * @return OracleDataSource オブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private OracleDataSource initializeDataSource(
        boolean isPrimary,
        Oracle10gDataSourceControllerParameters newParamInfo
    )   throws SQLException
    {

        String user = null;
        String password = null;
        String cacheName = null;

        if (isPrimary) {
            user = newParamInfo.getPrimaryUser();
            password = newParamInfo.getPrimaryPassword();
            cacheName = PRIMARY_CONNECTIONCACHENAME;
        } else {
            user = newParamInfo.getSecondaryUser();
            password = newParamInfo.getSecondaryPassword();
            cacheName = SECONDARY_CONNECTIONCACHENAME;
        }

        OracleConnectionCacheManager occm
            = OracleConnectionCacheManager.getConnectionCacheManagerInstance();

        // 念のため接続キャッシュがすでに存在するか確認し、存在すれば削除する
        if (occm.existsCache(cacheName)) {
            occm.removeCache(cacheName, 0);
        }

        // データソースを生成する
        OracleDataSource newDataSource = new OracleDataSource();

        // 接続プロパティを設定する
        newDataSource.setURL(newParamInfo.getUrl());
        newDataSource.setUser(user);
        newDataSource.setPassword(password);
        newDataSource.setConnectionProperties(newParamInfo.getConnectionProperties());

        // 接続キャッシュを有効にする
        newDataSource.setConnectionCachingEnabled(true);
        newDataSource.setConnectionCacheName(cacheName);

        // 文キャッシュを有効にする
        newDataSource.setImplicitCachingEnabled(true);

        // 接続キャッシュを生成してデータソースに関連付ける
        occm.createCache(
            cacheName, newDataSource, newParamInfo.getConnectionCacheProperties());

        return newDataSource;

    }

    /**
     * <p>[概 要] データソースからコネクションを取得します。</p>
     * <p>[詳 細] コネクション取得のメイン処理です。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ods データソース
     * @param user ユーザー
     * @param schema スキーマ名
     * @param currentParamInfo パラメータ情報
     * @param dblinkname DBLink名
     * @return DBConnection オブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private DBConnection getDBConnectionMain(
        OracleDataSource ods,
        String user,
        String schema,
        // III-V1-5-1 修正開始
        Oracle10gDataSourceControllerParameters currentParamInfo,
        String dblinkname
        // III-V1-5-1 修正終了
    )   throws SQLException
    {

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

                dbConn = new DBConnection(
                    conn,
                    currentParamInfo.isCheckMode(),
                    currentParamInfo.getPreparedStatementConstructor()
                );

                dbConn.setUser(user);
                dbConn.setSchema(schema);
                // III-V1-5-1 追加行
                dbConn.setDbLinkName(dblinkname);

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
     * @param args 初期処理パラメータを格納したマップ
     * @throws ComwareAppInitFinException 不正なパラメータを検出した場合
     */
    private void checkParameters(Map args) throws ComwareAppInitFinException {

        // 接続 URL
        checkString(URL, (String)args.get(URL), true);

        String newPrimaryOpcSbtCd = (String)args.get(PRIMARY_OPCSBTCD);

        // プライマリ東西 OPC 識別 CD
        checkInteger(PRIMARY_OPCSBTCD, newPrimaryOpcSbtCd,
            OpsSbtCdConstants.EAST, OpsSbtCdConstants.WEST, true);

        // プライマリユーザ
        checkString(PRIMARY_USER, (String)args.get(PRIMARY_USER), true);

        // プライマリパスワード
        checkString(PRIMARY_PASSWORD, (String)args.get(PRIMARY_PASSWORD), true);

        // プライマリスキーマ名
        checkString(PRIMARY_SCHEMA, (String)args.get(PRIMARY_SCHEMA), true);

        String newSecondaryOpcSbtCd = (String)args.get(SECONDARY_OPCSBTCD);

        // セカンダリ東西 OPC 識別 CD
        checkInteger(SECONDARY_OPCSBTCD, newSecondaryOpcSbtCd,
            OpsSbtCdConstants.EAST, OpsSbtCdConstants.WEST, true);

        // プライマリ東西 OPC 識別 CD とセカンダリ東西 OPC 識別 CD に
        // 同じ値を設定することはできない
        if (newPrimaryOpcSbtCd.equals(newSecondaryOpcSbtCd)) {
            throw new ComwareAppInitFinException(
                "parameter error : " + PRIMARY_OPCSBTCD + " equals " + SECONDARY_OPCSBTCD);
        }

        // セカンダリユーザ
        checkString(SECONDARY_USER, (String)args.get(SECONDARY_USER), true);

        // セカンダリパスワード
        checkString(SECONDARY_PASSWORD, (String)args.get(SECONDARY_PASSWORD), true);

        // セカンダリスキーマ名
        checkString(SECONDARY_SCHEMA, (String)args.get(SECONDARY_SCHEMA), true);

        // 接続有効確認リトライ回数
        checkInteger(AVAILABLE_TEST_RETRY_COUNT,
            (String)args.get(AVAILABLE_TEST_RETRY_COUNT), 0, Integer.MAX_VALUE, false);

        // 接続有効確認リトライ間隔
        checkInteger(AVAILABLE_TEST_RETRY_INTERVAL,
            (String)args.get(AVAILABLE_TEST_RETRY_INTERVAL), 0, Long.MAX_VALUE, false);

        // 接続取得リトライ回数
        checkInteger(RETRYCOUNT,
            (String)args.get(RETRYCOUNT), 0, Integer.MAX_VALUE, true);

        // 接続取得タイムアウト時間
        checkInteger(CONNECTIONWAITTIMEOUT,
            (String)args.get(CONNECTIONWAITTIMEOUT), 0, Integer.MAX_VALUE, true);

    }

    /**
     * <p>[概 要] 文字列パラメータの妥当性を検証します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] isRequiredParameter が false の場合はパラメータ値が null、
     *            または空文字列であっても不正なパラメータ値とはなりません。</p>
     * @param paramName パラメータ名
     * @param paramValue パラメータ値
     * @param isRequiredParameter 必須パラメータなら true、そうでなければ false
     * @throws ComwareAppInitFinException パラメータ値が不正な場合
     */
    private void checkString(
        String paramName,
        String paramValue,
        boolean isRequiredParameter
    )   throws ComwareAppInitFinException
    {

        if (!isRequiredParameter) {
            if ((paramValue == null) || (paramValue.length() == 0)) {
                return;
            }
        }

        try {
            PrimitiveChecker.checkString(paramValue, 1, Integer.MAX_VALUE);
        } catch (ComwarePrimitiveCheckException checkEx) {
            throw new ComwareAppInitFinException(checkEx, "parameter error : " + paramName);
        }

    }

    /**
     * <p>[概 要] 数値パラメータの妥当性を検証します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] isRequiredParameter が false の場合はパラメータ値が null、
     *            または空文字列であっても不正なパラメータ値とはなりません。</p>
     * @param paramName パラメータ名
     * @param paramValue パラメータ値
     * @param min 最小値
     * @param max 最大値
     * @param isRequiredParameter 必須パラメータなら true、そうでなければ false
     * @throws ComwareAppInitFinException パラメータ値が不正な場合
     */
    private void checkInteger(
        String paramName,
        String paramValue,
        long min,
        long max,
        boolean isRequiredParameter
    )   throws ComwareAppInitFinException
    {

        if (!isRequiredParameter) {
            if ((paramValue == null) || (paramValue.length() == 0)) {
                return;
            }
        }

        try {
            PrimitiveChecker.checkInteger(paramValue, min, max);
        } catch (ComwarePrimitiveCheckException checkEx) {
            throw new ComwareAppInitFinException(checkEx, "parameter error : " + paramName);
        }

    }

    /**
     * <p>[概 要] 激甚状態を取得します。</p>
     * <p>[詳 細] 激甚状態取得処理を実行し、処理結果として得られた激甚状態を返します。</p>
     * <p>[備 考] 激甚状態を取得できない場合は NullValueConstants.INT_NULL を返します。</p>
     * @param ods データソース
     * @param currentParamInfo パラメータ情報
     * @return 激甚状態
     * @throws ComwareAppInitFinException 激甚状態の取得に失敗した場合
     */
    private int getGekijinFlg(
        OracleDataSource ods,
        Oracle10gDataSourceControllerParameters currentParamInfo
    )   throws ComwareAppInitFinException
    {

        BusinessComponentContext context = new BusinessComponentContext();
        context.put(GekijinFlgGetBT.DATA_SOURCE, ods);
        context.put(GekijinFlgGetBT.PARAM_INFO, currentParamInfo);

        IBusinessComponent bc = new GekijinFlgGetBT(context);

        try {
            // 激甚状態取得処理を実行する
            bc.action();
        } catch (EscapeBusinessComponentException escEx) {
            throw new ComwareAppInitFinException(escEx, escEx.getMessage());
        } catch (BusinessComponentException bizEx) {
            // システム異常ログを出力する
            writeFatalErrorLog(bc.getFunctionName(), bizEx);
            throw new ComwareAppInitFinException(bizEx, bizEx.getMessage());
        }

        // コンテキストに出力された激甚状態を返す
        return ((Integer)context.get(IBusinessComponent.GEKIJIN_FLG_KEY)).intValue();

    }

    /**
     * <p>[概 要] データソースをクローズします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] データソースのクローズに失敗した場合は警告ログを出力します。</p>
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
     * <p>[備 考] 特にありません。</p>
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
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param bizEx システム異常ログの出力原因となった BusinessComponentException
     */
    private void writeFatalErrorLog(
        String functionName,
        BusinessComponentException bizEx
    ) {

        String userId = AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID);

        FatalErrorLogHelper logHelper
            = LogUtil.createFatalErrorLogHelper(functionName, userId, bizEx);
        logHelper.writeLog();

    }

    /**
     * <p>[概 要] 激甚状態取得処理のトランザクションを管理します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.11 $</p>
     * @author 重井 真
     */
    private final class GekijinFlgGetBT extends AbstractBusinessTransactionComponent {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: Oracle10gDataSourceController.java,v 1.11 2017/06/28 04:11:38 t.tagashira Exp $";

        /**
         * 実行機能名です。
         */
        private static final String FUNCTION_NAME = "激甚状態取得処理";

        /**
         * コンテキストからデータソースを取得するためのキーです。
         */
        private static final String DATA_SOURCE = "DataSource";

        /**
         * コンテキストからパラメータ情報を取得するためのキーです。
         */
        private static final String PARAM_INFO = "ParamInfo";

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param context コンテキスト
         */
        public GekijinFlgGetBT(BusinessComponentContext context) {
            super(context);
        }

        /**
         * <p>[概 要] 実行機能名を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 実行機能名
         */
        public String getFunctionName() {
            return FUNCTION_NAME;
        }

        /**
         * <p>[概 要] 激甚状態取得処理を実行します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param context コンテキスト
         * @throws BusinessComponentException 業務処理の実行に失敗した場合
         * @throws EscapeBusinessComponentException 業務処理の実行を中止する場合
         */
        protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException
        {

            OracleDataSource ods = (OracleDataSource)context.get(DATA_SOURCE);
            Oracle10gDataSourceControllerParameters currentParamInfo
                = (Oracle10gDataSourceControllerParameters)context.get(PARAM_INFO);

            String user = currentParamInfo.getPrimaryUser();
            String schema = currentParamInfo.getPrimarySchema();
            // III-V1-5-1 追加行
            String dblinkname = currentParamInfo.getWestDbLinkName();
            DBConnection conn = null;

            try {
                // データベースコネクションについてはプライマリデータソースから取得する
                // III-V1-5-1 修正行
                //conn = getDBConnectionMain(ods, user, schema, currentParamInfo);
                conn = getDBConnectionMain(ods, user, schema, currentParamInfo, dblinkname);

                if (conn == null) {
                    FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                    logHelper.setExecutorName(FUNCTION_NAME);
                    logHelper.setMessageId("LZ00112");
                    logHelper.writeLog();
                    throw new EscapeBusinessComponentException();
                }

                // 東西 OPC 識別 CD についてもプライマリを使用する
                int opcSbtCd = currentParamInfo.getPrimaryOpcSbtCd();

                context.put(DB_CONNECTION_KEY, conn);
                context.put(OPC_SBT_CD_KEY, new Integer(opcSbtCd));

                IBusinessComponent bc = new GekijinFlgGetBC(context);
                bc.action();

                conn.commit();
            } catch (SQLException sqlEx) {
                if (conn != null) {
                    try {
                        conn.rollback();
                    } catch (SQLException rbEx) {
                        throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                    }
                }
                throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
            } catch (BusinessComponentException bizEx) {
                if (conn != null) {
                    try {
                        conn.rollback();
                    } catch (SQLException rbEx) {
                        throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                    }
                }
                throw bizEx;
            } catch (EscapeBusinessComponentException escEx) {
                if (conn != null) {
                    try {
                        conn.rollback();
                    } catch (SQLException rbEx) {
                        throw new EscapeBusinessComponentException();
                    }
                }
                throw escEx;
            } finally {
                if (conn != null) {
                    try {
                        conn.close();
                    } catch (SQLException closeEx) {
                        writeWarningLog(closeEx);
                    }
                }
            }

        }

    }

}

/*
 * $Log: Oracle10gDataSourceController.java,v $
 * Revision 1.11  2017/06/28 04:11:38  t.tagashira
 * 製造レビュー＿コメント票（様式）V4 - DBLinkを2つにする対応.xls No2の対応
 *
 */
