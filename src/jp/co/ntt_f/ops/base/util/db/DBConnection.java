package jp.co.ntt_f.ops.base.util.db;

import java.lang.reflect.Constructor;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.SQLWarning;
import java.util.Map;

/**
 * <p>[概 要] Connection オブジェクトを内包したクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2017/05/11 III-V1-5-1 変更</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.7 $</p>
 * @author 広瀬 直之
 * @author 2017/06/14 土屋 裕児 変更
 */
public final class DBConnection {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DBConnection.java,v 1.7 2017/07/07 04:25:50 y-tuchiya Exp $";

    /**
     * コネクション格納変数です。
     */
    private final Connection connection;

    /**
     * ユーザー名格納変数です。
     */
    private String user = "";

    /**
     * スキーマ名格納変数です。
     */
    private String schema = "";

    /**
     * チェックモード格納変数です。
     */
    private final boolean checkMode;

    /**
     * PreparedStatement のコンストラクタです。
     */
    private final Constructor cons;

    // III-V1-5-1 追加開始
    /**
     * DbLink名格納変数です。
     */
    private String dbLinkName = "";
    // III-V1-5-1 追加終了

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/14 III-V1-5-1 変更</p>
     * @param newConnection コネクションオブジェクト
     * @param newCheckMode チェックモード
     * @param newConstructor PreparedStatement のコンストラクタ
     */
    // III-V1-5-1 変更開始
//    DBConnection(
    public DBConnection(
        Connection newConnection,
        boolean newCheckMode,
        Constructor newConstructor
    ) {
        super();
        this.connection = newConnection;
        this.checkMode = newCheckMode;
        this.cons = newConstructor;
    }

    /**
     * <p>[概 要] この Connection オブジェクトの現在のトランザクション遮断レベルを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最初の SQLWarning オブジェクト。ない場合は null
     * @throws SQLException データベースアクセスエラー
     */
    public int getTransactionIsolation() throws SQLException {
        return this.connection.getTransactionIsolation();
    }

    /**
     * <p>[概 要] この Connection オブジェクトに関して通知されたすべての警告をクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public void clearWarnings() throws SQLException {
        this.connection.clearWarnings();
    }

    /**
     * <p>[概 要] 自動的な解除を待たずに、ただちにこの Connection オブジェクトのデータベースと
     *            JDBC リソースを解除します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public void close() throws SQLException {
        this.connection.close();
    }

    /**
     * <p>[概 要] 直前のコミット/ロールバック以降に行われた変更をすべて有効とし、
     *            この Connection オブジェクトが現在保持するデータベースロックをすべて解除します。
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public void commit() throws SQLException {
        this.connection.commit();
    }

    /**
     * <p>[概 要] 現在のトランザクションで行われた変更をすべて元に戻し、
     *            この Connection オブジェクトが現在保持するデータベースロックをすべて解除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public void rollback() throws SQLException {
        this.connection.rollback();
    }

    /**
     * <p>[概 要] この Connection オブジェクトの現在の自動コミットモードを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 現在の自動コミットモードの状態
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public boolean getAutoCommit() throws SQLException {
        return this.connection.getAutoCommit();
    }

    /**
     * <p>[概 要] この Connection オブジェクトがクローズされているかどうかを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return クローズされている場合は true、まだオープンの状態の場合は false
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public boolean isClosed() throws SQLException {
        return this.connection.isClosed();
    }

    /**
     * <p>[概 要] この Connection オブジェクトが読み込み専用モードかどうかを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 読み込み専用モードの場合は true、そうでない場合は false
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public boolean isReadOnly() throws SQLException {
        return this.connection.isReadOnly();
    }

    /**
     * <p>[概 要] この Connection のトランザクション遮断レベルを指定されたものに変更することを試みます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param level 次の Connection 定数のうちの 1 つ。
     *         Connection.TRANSACTION_READ_UNCOMMITTED、
     *         Connection.TRANSACTION_READ_COMMITTED、
     *         Connection.TRANSACTION_REPEATABLE_READ、
     *         または Connection.TRANSACTION_SERIALIZABLE。
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public void setTransactionIsolation(int level) throws SQLException {
        this.connection.setTransactionIsolation(level);
    }

    /**
     * <p>[概 要] この接続の自動コミットモードを指定された状態に設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param autoCommit 自動コミットモードを有効にする場合は true、無効にする場合は false
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public void setAutoCommit(boolean autoCommit) throws SQLException {
        this.connection.setAutoCommit(autoCommit);
    }

    /**
     * <p>[概 要] この Connection を読み込み専用モードに設定して、データベース最適化を実行するドライバのヒントとします。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param readOnly true の場合は読み込み専用モードを使用可能にし、false の場合は使用不可にする。
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public void setReadOnly(boolean readOnly) throws SQLException {
        this.connection.setReadOnly(readOnly);
    }

    /**
     * <p>[概 要] この Connection オブジェクトの現在のカタログ名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 現在のカタログ名。存在しない場合は null
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public String getCatalog() throws SQLException {
        return this.connection.getCatalog();
    }

    /**
     * <p>[概 要] この Connection オブジェクトのデータベースに作業のための
     *            サブスペースを選択するために、カタログ名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param catalog 作業のためのカタログ名。カタログは、データベースのサブスペース
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public void setCatalog(String catalog) throws SQLException {
        this.connection.setCatalog(catalog);
    }

    /**
     * <p>[概 要] この Connection オブジェクトが接続を表すデータベースに関する
     *            メタデータを格納する DatabaseMetaData オブジェクトを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return DatabaseMetaData オブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public DatabaseMetaData getMetaData() throws SQLException {
        return this.connection.getMetaData();
    }

    /**
     * <p>[概 要] この Connection オブジェクトが接続を表すデータベースに関する
     *            メタデータを格納する DatabaseMetaData オブジェクトを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最初の SQLWarning オブジェクト。ない場合は null
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public SQLWarning getWarnings() throws SQLException {
        return this.connection.getWarnings();
    }

    /**
     * <p>[概 要] この Connection に関連した Map オブジェクトを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return この Connection オブジェクトに関連した java.util.Map オブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public Map getTypeMap() throws SQLException {
        return this.connection.getTypeMap();
    }

    /**
     * <p>[概 要] この Connection オブジェクトの型マップとして指定された
     *            TypeMap オブジェクトをインストールします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param map この Connection オブジェクトのデフォルトの型マップの代わりとしてインストールする java.util.Map オブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public void setTypeMap(Map map) throws SQLException {
        this.connection.setTypeMap(map);

    }

    /**
     * <p>[概 要] 指定された SQL 文をシステムの本来の SQL 文法に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sql 1 つ以上の '?' パラメータプレースホルダーを含めることができる SQL 文
     * @return この文の元のフォーム
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public String nativeSQL(String sql) throws SQLException {
        return this.connection.nativeSQL(sql);
    }

    /**
     * <p>[概 要] データベースのストアドプロシージャを呼び出すための
     *            CallableStatement オブジェクトを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sql 1 つ以上の '?' パラメータプレースホルダーを含めることができる SQL 文。
     *         通常この文は、JBDC 関数呼び出しのエスケープ文字列である
     * @return プリコンパイルされた SQL 文を含む新しいデフォルトの CallableStatement オブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public CallableStatement prepareCall(String sql) throws SQLException {
        return this.connection.prepareCall(sql);
    }

    /**
     * <p>[概 要] 指定された型と並行処理で ResultSet オブジェクトを生成する
     *            CallableStatement オブジェクトを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sql SQL 文がデータベースへ送られる String オブジェクト。
     *         1 つ以上の ? パラメータを含めることができる
     * @param resultSetType 結果セットの型。ResultSet.TYPE_FORWARD_ONLY、
     *         ResultSet.TYPE_SCROLL_INSENSITIVE、
     *         または ResultSet.TYPE_SCROLL_SENSITIVE のうちの 1 つ
     * @param resultSetConcurrency 並行処理の種類。ResultSet.CONCUR_READ_ONLY
     *         または ResultSet.CONCUR_UPDATABLE
     * @return プリコンパイルされた SQL 文を含む新しい CallableStatement オブジェクト。
     *          指定された型および並行処理で ResultSet オブジェクトを生成する
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public CallableStatement prepareCall(
        String sql,
        int resultSetType,
        int resultSetConcurrency
    )   throws SQLException
    {
        return this.connection.prepareCall(sql, resultSetType, resultSetConcurrency);
    }

    /**
     * <p>[概 要] パラメータ付き SQL 文をデータベースに送るための
     *            PreparedStatement オブジェクトを作成します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sql 1 つ以上の '?' IN パラメータプレースホルダーを含めることができる SQL 文
     * @return プリコンパイルされた SQL 文を含む新しいデフォルトの PreparedStatement オブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @throws IllegalStateException PreparedStatement オブジェクトを作成できなかった場合
     */
    public PreparedStatement prepareStatement(String sql) throws SQLException {
        try {
            Object[] args = new Object[] {this.connection.prepareStatement(sql), sql};
            return (PreparedStatement) cons.newInstance(args);
        } catch (Exception e) {
            throw new IllegalStateException(e.getMessage());
        }
    }

    /**
     * <p>[概 要] 指定された型と並行処理で ResultSet オブジェクトを生成する
     *            PreparedStatement オブジェクトを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sql SQL 文がデータベースへ送られる String オブジェクト
     * @param resultSetType 結果セットの型
     * @param resultSetConcurrency 並行処理の種類
     * @return プリコンパイルされた SQL 文を含む新しい PreparedStatement オブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合、
     *          または指定されたパラメータが型および並行処理を示す ResultSet 定数でない場合
     * @throws IllegalStateException PreparedStatement オブジェクトを作成できなかった場合
     */
    public PreparedStatement prepareStatement(
        String sql,
        int resultSetType,
        int resultSetConcurrency
    )   throws SQLException
    {
        try {
            Object[] args = new Object[] {
                this.connection.prepareStatement(sql, resultSetType, resultSetConcurrency), sql};
            return (PreparedStatement) cons.newInstance(args);
        } catch (Exception e) {
            throw new IllegalStateException(e.getMessage());
        }
    }

    /**
     * <p>[概 要] ユーザー名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザー名を戻します。
     */
    public String getUser() {
        return user;
    }

    /**
     * <p>[概 要] ユーザー名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUser ユーザー名
     */
    public void setUser(String newUser) {
        this.user = newUser;
    }

    /**
     * <p>[概 要] スキーマ名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return スキーマ名を戻します。
     */
    public String getSchema() {
        return schema;
    }

    /**
     * <p>[概 要] スキーマ名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSchema スキーマ名
     */
    public void setSchema(String newSchema) {
        this.schema = newSchema;
    }

    /**
     * <p>[概 要] チェックモードを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return チェックする場合は true、チェックしない場合は false
     */
    public boolean isCheckMode() {
        return checkMode;
    }

    // III-V1-5-1 追加開始
    /**
     * <p>[概 要] DBLink名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return DBLink名を戻します。
     */
    public String getDbLinkName() {
        return dbLinkName;
    }

    /**
     * <p>[概 要] DbLinkName名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newdbLinkName DbLink名
     */
    public void setDbLinkName(String newdbLinkName) {
        this.dbLinkName = newdbLinkName;
    }
    // III-V1-5-1 追加終了
}

/*
 * $Log: DBConnection.java,v $
 * Revision 1.7  2017/07/07 04:25:50  y-tuchiya
 * III-V1-5-1 サイト切替切戻機能 コーディング完了(ログ追加完了)
 *
 */
