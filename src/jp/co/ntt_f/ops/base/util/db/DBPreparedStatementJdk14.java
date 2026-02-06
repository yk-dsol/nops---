package jp.co.ntt_f.ops.base.util.db;

import java.io.InputStream;
import java.io.Reader;
import java.math.BigDecimal;
import java.sql.Array;
import java.sql.Blob;
import java.sql.Clob;
import java.sql.Connection;
import java.sql.NClob;
import java.sql.ParameterMetaData;
import java.sql.PreparedStatement;
import java.sql.Ref;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.RowId;
import java.sql.SQLException;
import java.sql.SQLWarning;
import java.sql.SQLXML;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

import oracle.jdbc.OraclePreparedStatement;

import jp.co.nttcom.parts.io.MessageHandlingHelper;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;

/**
 * <p>[概 要] PreparedStatement のラッパクラスです。</p>
 * <p>[詳 細] SQL トレースログの出力など PreparedStatement に対する操作を
 *            ラップしなければ実現できない処理を実装するためのクラスです。</p>
 * <p>[備 考] このクラスが提供するメソッドの詳細な説明については
 * <a href="http://java.sun.com/j2se/1.4/ja/docs/ja/api/java/sql/PreparedStatement.html">
 * java.sql.PreparedStatement の JavaDoc</a> を参照して下さい。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] CWK2-0310PT2 対応。
 *            2012/3/28 II-V1-4 対応。
 *            2017/05/12 III-V1-4 対応。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 上田 友彦
 * @author 2006/07/05 重井 真 CWK2-0310PT2 機能追加
 * @author 2012/3/28 水野 陽一 II-V1-4 変更
 * @author 2017/05/12 小池 弘幸 III-V1-4 変更
 */
//CWK2-0310PT2 修正開始
//public final class DBPreparedStatementJdk14 implements PreparedStatement {
public final class DBPreparedStatementJdk14
    implements PreparedStatement, IChangeableStmtCachePolicy
{
//CWK2-0310PT2 修正終了

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DBPreparedStatementJdk14.java,v 1.2 2017/05/17 04:16:20 h-koike Exp $";

    /**
     * デバッグログ出力用の Logger です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(DBPreparedStatementJdk14.class);

    /**
     * このインスタンスでラップする PreparedStatement オブジェクトです。
     */
    private final PreparedStatement preparedStatement;

    /**
     * このインスタンスでラップする PreparedStatement オブジェクトを
     * 生成する際に指定された SQL 文です。
     */
    private final String originalSql;

    /**
     * デバッグログが出力可能かどうかを示します。
     */
    private final boolean isDebug;

    /**
     * SQL 文のパラメータにバインドされた値を格納するマップです。
     * デバッグログが出力可能な場合にのみ使用します。
     */
    private Map paramMap;

    /**
     * バインドされた値でプレースホルダを置換した SQL 文を格納するリストです。
     * デバッグログが出力可能な場合にのみ使用します。
     */
    private List sqlList;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPreparedStatement このインスタンスでラップする PreparedStatement オブジェクト
     * @param newSql newPreparedStatement を生成する際に指定された SQL 文
     */
    DBPreparedStatementJdk14(PreparedStatement newPreparedStatement, String newSql) {

        super();

        preparedStatement = newPreparedStatement;
        originalSql = newSql;
        isDebug = MHH.isDebug();
        paramMap = (isDebug) ? new HashMap() : null;

    }

    /**
     * <p>[概 要] PreparedStatement オブジェクトの SQL クエリーを実行し、
     *            そのクエリーによって生成された ResultSet オブジェクトを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] デバッグログが出力可能であれば、実行する SQL 文をロギングします。</p>
     * @return クエリーによって作成されたデータを含む ResultSet オブジェクト。
     *         null にはならない
     * @exception SQLException データベースアクセスエラーが発生した場合、
     *                         または SQL 文が ResultSet オブジェクトを返さない場合
     */
    public ResultSet executeQuery() throws SQLException {
        // ログ出力
        if (isDebug) {
            MHH.debug("SQL=[" + bindPlaceHolder() + "]");
        }
        return new DBResultSetJdk14(preparedStatement.executeQuery());
    }

    /**
     * <p>[概 要] PreparedStatement オブジェクトの SQL INSERT 文、UPDATE 文、
     *            または DELETE 文を実行します。
     *            さらに、DDL 文のような何も返さない SQL 文を実行することもできます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] デバッグログが出力可能であれば、実行する SQL 文をロギングします。</p>
     * @return INSERT 文、UPDATE 文、DELETE 文の場合は行数。何も返さない SQL 文の場合は 0
     * @exception SQLException データベースアクセスエラーが発生した場合、
     *                         または SQL 文が ResultSet オブジェクトを返す場合
     */
    public int executeUpdate() throws SQLException {
        // ログ出力
        if (isDebug) {
           MHH.debug("SQL=[" + bindPlaceHolder() + "]");
        }
        return preparedStatement.executeUpdate();
    }

    /**
     * <p>[概 要] 指定されたパラメータを SQL NULL に設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parameterIndex 最初のパラメータは 1、2 番目のパラメータは 2、などとする
     * @param sqlType java.sql.Types で定義される SQL 型コード
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void setNull(int parameterIndex, int sqlType) throws SQLException {
        if (isDebug) {
            paramMap.put(new Integer(parameterIndex), null);
        }
        preparedStatement.setNull(parameterIndex, sqlType);
    }

    /**
     * <p>[概 要] 指定されたパラメータを指定された Java の boolean 値に設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parameterIndex 最初のパラメータは 1、2 番目のパラメータは 2、などとする
     * @param x パラメータ値
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void setBoolean(int parameterIndex, boolean x) throws SQLException {
        if (isDebug) {
            paramMap.put(new Integer(parameterIndex), "'" + x + "'");
        }
        preparedStatement.setBoolean(parameterIndex, x);
    }

    /**
     * <p>[概 要] 指定されたパラメータを指定された Java の byte 値に設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parameterIndex 最初のパラメータは 1、2 番目のパラメータは 2、などとする
     * @param x パラメータ値
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void setByte(int parameterIndex, byte x) throws SQLException {
        if (isDebug) {
            paramMap.put(new Integer(parameterIndex), String.valueOf(x));
        }
        preparedStatement.setByte(parameterIndex, x);
    }

    /**
     * <p>[概 要] 指定されたパラメータを指定された Java の short 値に設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parameterIndex 最初のパラメータは 1、2 番目のパラメータは 2、などとする
     * @param x パラメータ値
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void setShort(int parameterIndex, short x) throws SQLException {
        if (isDebug) {
            paramMap.put(new Integer(parameterIndex), String.valueOf(x));
        }
        preparedStatement.setShort(parameterIndex, x);
    }

    /**
     * <p>[概 要] 指定されたパラメータを指定された Java の int 値に設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parameterIndex 最初のパラメータは 1、2 番目のパラメータは 2、などとする
     * @param x パラメータ値
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void setInt(int parameterIndex, int x) throws SQLException {
        if (isDebug) {
            paramMap.put(new Integer(parameterIndex), String.valueOf(x));
        }
        preparedStatement.setInt(parameterIndex, x);
    }

    /**
     * <p>[概 要] 指定されたパラメータを指定された Java の long 値に設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parameterIndex 最初のパラメータは 1、2 番目のパラメータは 2、などとする
     * @param x パラメータ値
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void setLong(int parameterIndex, long x) throws SQLException {
        if (isDebug) {
            paramMap.put(new Integer(parameterIndex), String.valueOf(x));
        }
        preparedStatement.setLong(parameterIndex, x);
    }

    /**
     * <p>[概 要] 指定されたパラメータを指定された Java の float 値に設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parameterIndex 最初のパラメータは 1、2 番目のパラメータは 2、などとする
     * @param x パラメータ値
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void setFloat(int parameterIndex, float x) throws SQLException {
        if (isDebug) {
            paramMap.put(new Integer(parameterIndex), String.valueOf(x));
        }
        preparedStatement.setFloat(parameterIndex, x);
    }

    /**
     * <p>[概 要] 指定されたパラメータを指定された Java の double 値に設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parameterIndex 最初のパラメータは 1、2 番目のパラメータは 2、などとする
     * @param x パラメータ値
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void setDouble(int parameterIndex, double x) throws SQLException {
        if (isDebug) {
            paramMap.put(new Integer(parameterIndex), String.valueOf(x));
        }
        preparedStatement.setDouble(parameterIndex, x);
    }

    /**
     * <p>[概 要] 指定されたパラメータを指定された Java の
     *            java.math.BigDecimal 値に設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parameterIndex 最初のパラメータは 1、2 番目のパラメータは 2、などとする
     * @param x パラメータ値
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void setBigDecimal(int parameterIndex, BigDecimal x) throws SQLException {
        if (isDebug) {
            if (x == null) {
                paramMap.put(new Integer(parameterIndex), null);
            } else {
                paramMap.put(new Integer(parameterIndex), String.valueOf(x));
            }
        }
        preparedStatement.setBigDecimal(parameterIndex, x);
    }

    /**
     * <p>[概 要] 指定されたパラメータを指定された Java の String 値に設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 自動的に CHAR 項目のスペース埋めを行います。</p>
     * @param parameterIndex 最初のパラメータは 1、2 番目のパラメータは 2、などとする
     * @param x パラメータ値
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void setString(int parameterIndex, String x) throws SQLException {
        if (isDebug) {
            if (x == null) {
                paramMap.put(new Integer(parameterIndex), null);
            } else {
                // シングルクォーテーションは２重化
                paramMap.put(new Integer(parameterIndex),
                    "'" + StringUtil.replace(x, "'", "''") + "'");
            }
        }
        ((OraclePreparedStatement)preparedStatement).setFixedCHAR(parameterIndex, x);
    }

    /**
     * <p>[概 要] 指定されたパラメータを指定された Java のバイト配列に設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parameterIndex 最初のパラメータは 1、2 番目のパラメータは 2、などとする
     * @param x パラメータ値
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void setBytes(int parameterIndex, byte[] x) throws SQLException {
        preparedStatement.setBytes(parameterIndex, x);
    }

    /**
     * <p>[概 要] 指定されたパラメータを指定された java.sql.Date 値に設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * </p>
     * @param parameterIndex 最初のパラメータは 1、2 番目のパラメータは 2、などとする
     * @param x パラメータ値
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void setDate(int parameterIndex, java.sql.Date x) throws SQLException {
        if (isDebug) {
            if (x == null) {
                paramMap.put(new Integer(parameterIndex), null);
            } else {
                paramMap.put(new Integer(parameterIndex), "'" + x.toString() + "'");
            }
        }
        preparedStatement.setDate(parameterIndex, x);
    }

    /**
     * <p>[概 要] 指定されたパラメータを指定された java.sql.Time 値に設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * </p>
     * @param parameterIndex 最初のパラメータは 1、2 番目のパラメータは 2、などとする
     * @param x パラメータ値
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void setTime(int parameterIndex, java.sql.Time x) throws SQLException {
        if (isDebug) {
            if (x == null) {
                paramMap.put(new Integer(parameterIndex), null);
            } else {
                paramMap.put(new Integer(parameterIndex), "'" + x.toString() + "'");
            }
        }
        preparedStatement.setTime(parameterIndex, x);
    }

    /**
     * <p>[概 要] 指定されたパラメータを指定された java.sql.Timestamp 値に設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parameterIndex 最初のパラメータは 1、2 番目のパラメータは 2、などとする
     * @param x パラメータ値
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void setTimestamp(int parameterIndex, java.sql.Timestamp x)
        throws SQLException
    {
        if (isDebug) {
            if (x == null) {
                paramMap.put(new Integer(parameterIndex), null);
            } else {
                paramMap.put(new Integer(parameterIndex), "'" + x.toString() + "'");
            }
        }
        preparedStatement.setTimestamp(parameterIndex, x);
    }

    /**
     * <p>[概 要] 指定されたパラメータを、指定されたバイト数を持つ
     *            指定された入力ストリームに設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parameterIndex 最初のパラメータは 1、2 番目のパラメータは 2、などとする
     * @param x ASCII パラメータ値を含む Java 入力ストリーム
     * @param length ストリームのバイト数
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void setAsciiStream(int parameterIndex, java.io.InputStream x, int length)
        throws SQLException
    {
        preparedStatement.setAsciiStream(parameterIndex, x, length);
    }

    /**
     * <p>[概 要] 指定されたパラメータを、指定されたバイト数を持つ
     *            指定された入力ストリームに設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parameterIndex 最初のパラメータは 1、2 番目のパラメータは 2、などとする
     * @param x Unicode パラメータを 2 バイトの Unicode 文字として格納する
     *          java.io.InputStream オブジェクト
     * @param length ストリームのバイト数
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @deprecated
     */
    public void setUnicodeStream(int parameterIndex, java.io.InputStream x, int length)
        throws SQLException
    {
        preparedStatement.setUnicodeStream(parameterIndex, x, length);
    }

    /**
     * <p>[概 要] 指定されたパラメータを、指定されたバイト数を持つ
     *            指定された入力ストリームに設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parameterIndex 最初のパラメータは 1、2 番目のパラメータは 2、などとする
     * @param x バイナリパラメータ値を含む Java 入力ストリーム
     * @param length ストリームのバイト数
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void setBinaryStream(int parameterIndex, java.io.InputStream x, int length)
        throws SQLException
    {
        preparedStatement.setBinaryStream(parameterIndex, x, length);
    }

    /**
     * <p>[概 要] 現在のパラメータ値をすぐにクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void clearParameters() throws SQLException {
        if (isDebug) {
            paramMap.clear();
        }
        preparedStatement.clearParameters();
    }

    //----------------------------------------------------------------------
    // Advanced features:

    /**
     * <p>[概 要] 指定されたパラメータの値を、指定されたオブジェクトを使用して設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parameterIndex 最初のパラメータは 1、2 番目のパラメータは 2、などとする
     * @param x 入力パラメータ値を含むオブジェクト
     * @param targetSqlType データベースに送られる (java.sql.Types で定義される) SQL 型。
     *                      スケール引数で、さらに型を限定できる
     * @param scale java.sql.Types.DECIMAL や java.sql.Types.NUMERIC 型では、
     *              小数点以下の桁数。ほかのすべての型では、この値は無視される
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void setObject(int parameterIndex, Object x, int targetSqlType, int scale)
        throws SQLException
    {
        preparedStatement.setObject(parameterIndex, x, targetSqlType, scale);
    }

    /**
     * <p>[概 要] 指定されたパラメータの値を、指定されたオブジェクトで設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parameterIndex 最初のパラメータは 1、2 番目のパラメータは 2、などとする
     * @param x 入力パラメータ値を含むオブジェクト
     * @param targetSqlType データベースに送られる (java.sql.Types で定義される) SQL 型
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void setObject(int parameterIndex, Object x, int targetSqlType)
        throws SQLException
    {
        preparedStatement.setObject(parameterIndex, x, targetSqlType);
    }

    /**
     * <p>[概 要] 指定されたパラメータの値を、指定されたオブジェクトを使用して設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parameterIndex 最初のパラメータは 1、2 番目のパラメータは 2、などとする
     * @param x 入力パラメータ値を含むオブジェクト
     * @exception SQLException データベースアクセスエラーが発生した場合、
     *                         または指定されたオブジェクトの型があいまいである場合
     */
    public void setObject(int parameterIndex, Object x) throws SQLException {
        preparedStatement.setObject(parameterIndex, x);
    }

    /**
     * <p>[概 要] PreparedStatement オブジェクトの、あらゆる種類の SQL 文を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] デバッグログが出力可能であれば、実行する SQL 文をロギングします。</p>
     * @return 最初の結果が ResultSet オブジェクトの場合は true。
     *         更新カウントであるか、または結果がない場合は false
     * @exception SQLException データベースアクセスエラーが発生した場合、
     *                         またはこのメソッドに引数が指定された場合
     */
    public boolean execute() throws SQLException {
        // ログ出力
        if (isDebug) {
            MHH.debug("SQL=[" + originalSql + "]");
        }
        return preparedStatement.execute();
    }

    //--------------------------JDBC 2.0-----------------------------

    /**
     * <p>[概 要] PreparedStatement オブジェクトのコマンドのバッチに、
     *            パラメータのセットを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void addBatch() throws SQLException {
        // ログ編集
        if (isDebug) {
            if (sqlList == null) {
                sqlList = new ArrayList();
            }
            sqlList.add(bindPlaceHolder());
        }
        preparedStatement.addBatch();
    }

    /**
     * <p>[概 要] 指定されたパラメータを、指定された文字数である
     *            指定された Reader オブジェクトに設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parameterIndex 最初のパラメータは 1、2 番目のパラメータは 2、などとする
     * @param reader Unicode データを格納する java.io.Reader オブジェクト
     * @param length ストリーム内の文字数
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void setCharacterStream(int parameterIndex, java.io.Reader reader, int length)
        throws SQLException
    {
        preparedStatement.setCharacterStream(parameterIndex, reader, length);
    }

    /**
     * <p>[概 要] 指定されたパラメータを指定された REF(<structured-type>) 値に設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param i 最初のパラメータは 1、2 番目のパラメータは 2、などとする
     * @param x SQL REF 値
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void setRef(int i, Ref x) throws SQLException {
        preparedStatement.setRef(i, x);
    }

    /**
     * <p>[概 要] 指定されたパラメータを指定された Blob オブジェクトに設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param i 最初のパラメータは 1、2 番目のパラメータは 2、などとする
     * @param x SQL BLOB 値をマッピングする Blob オブジェクト
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void setBlob(int i, Blob x) throws SQLException {
        preparedStatement.setBlob(i, x);
    }

    /**
     * <p>[概 要] 指定されたパラメータを指定された Clob オブジェクトに設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param i 最初のパラメータは 1、2 番目のパラメータは 2、などとする
     * @param x SQL CLOB 値をマッピングする Clob オブジェクト
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void setClob(int i, Clob x) throws SQLException {
        preparedStatement.setClob(i, x);
    }

    /**
     * <p>[概 要] 指定されたパラメータを指定された Array オブジェクトに設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param i 最初のパラメータは 1、2 番目のパラメータは 2、などとする
     * @param x SQL ARRAY 値をマッピングする Array オブジェクト
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void setArray(int i, Array x) throws SQLException {
        preparedStatement.setArray(i, x);
    }

    /**
     * <p>[概 要] PreparedStatement が実行されるときに返される ResultSet オブジェクトの
     *            列に関する情報を格納する ResultSetMetaData オブジェクトを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ResultSet オブジェクトの列の記述、またはドライバが
     *         ResultSetMetaData オブジェクトを返すことができない場合は null
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public ResultSetMetaData getMetaData() throws SQLException {
        return preparedStatement.getMetaData();
    }

    /**
     * <p>[概 要] 指定された Calendar オブジェクトを使用して、指定されたパラメータを
     *            指定された java.sql.Date 値に設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parameterIndex 最初のパラメータは 1、2 番目のパラメータは 2、などとする
     * @param x パラメータ値
     * @param cal ドライバが日付を作成するために使用する Calendar オブジェクト
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void setDate(int parameterIndex, java.sql.Date x, Calendar cal)
        throws SQLException
    {
        if (isDebug) {
            if (x == null) {
                paramMap.put(new Integer(parameterIndex), null);
            } else {
                paramMap.put(new Integer(parameterIndex), "'" + x.toString() + "'");
            }
        }
        preparedStatement.setDate(parameterIndex, x, cal);
    }

    /**
     * <p>[概 要] 指定された Calendar オブジェクトを使用して、指定されたパラメータを
     *            指定された java.sql.Time 値に設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parameterIndex 最初のパラメータは 1、2 番目のパラメータは 2、などとする
     * @param x パラメータ値
     * @param cal ドライバがタイムスタンプを作成するために使用する Calendar オブジェクト
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void setTime(int parameterIndex, java.sql.Time x, Calendar cal)
        throws SQLException
    {
        if (isDebug) {
            if (x == null) {
                paramMap.put(new Integer(parameterIndex), null);
            } else {
                paramMap.put(new Integer(parameterIndex), "'" + x.toString() + "'");
            }
        }
        preparedStatement.setTime(parameterIndex, x, cal);
    }

    /**
     * <p>[概 要] 指定された Calendar オブジェクトを使用して、指定されたパラメータを
     *            指定された java.sql.Timestamp 値に設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parameterIndex 最初のパラメータは 1、2 番目のパラメータは 2、などとする
     * @param x パラメータ値
     * @param cal ドライバがタイムスタンプを作成するために使用する Calendar オブジェクト
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void setTimestamp(int parameterIndex, java.sql.Timestamp x, Calendar cal)
        throws SQLException
    {
        if (isDebug) {
            if (x == null) {
                paramMap.put(new Integer(parameterIndex), null);
            } else {
                paramMap.put(new Integer(parameterIndex), "'" + x.toString() + "'");
            }
        }
        preparedStatement.setTimestamp(parameterIndex, x, cal);
    }

    /**
     * <p>[概 要] 指定されたパラメータを SQL NULL に設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param paramIndex 最初のパラメータは 1、2 番目のパラメータは 2、などとする
     * @param sqlType java.sql.Types で定義される SQL 型コード
     * @param typeName SQL ユーザ定義型の完全指定の名前。
     *                 パラメータがユーザ定義型でも REF でもない場合は無視される
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void setNull(int paramIndex, int sqlType, String typeName)
        throws SQLException
    {
        if (isDebug) {
            paramMap.put(new Integer(paramIndex), null);
        }
        preparedStatement.setNull(paramIndex, sqlType, typeName);
    }

    //------------------------- JDBC 3.0 -----------------------------------

    /**
     * <p>[概 要] 指定されたパラメータを指定された java.net.URL 値に設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parameterIndex 最初のパラメータは 1、2 番目のパラメータは 2、などとする
     * @param x 設定される java.net.URL オブジェクト
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void setURL(int parameterIndex, java.net.URL x) throws SQLException {
        preparedStatement.setURL(parameterIndex, x);
    }

    /**
     * <p>[概 要] PreparedStatement オブジェクトのパラメータの数、型、
     *            およびプロパティを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return PreparedStatement オブジェクトのパラメータの数、型、
     *         およびプロパティについての情報を格納する ParameterMetaData オブジェクト
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public ParameterMetaData getParameterMetaData() throws SQLException {
        return preparedStatement.getParameterMetaData();
    }

    /**
     * <p>[概 要] 単一の ResultSet オブジェクトを返す、指定された SQL 文を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sql データベースに送られる SQL 文。通常静的 SQL SELECT 文
     * @return 指定されたクエリーによって作成されたデータを含む ResultSet オブジェクト。
     *         null にはならない
     * @exception SQLException データベースアクセスエラーが発生した場合、
     * または指定された SQL 文が単一の ResultSet オブジェクト以外のものを生成する場合
     * @deprecated PreparedStatement はプリコンパイルされた SQL 文を実行するためのオブジェクトです。
     */
    public ResultSet executeQuery(String sql) throws SQLException {
        return new DBResultSetJdk14(preparedStatement.executeQuery(sql));
    }

    /**
     * <p>[概 要] 指定された SQL 文を実行します。SQL 文は、INSERT 文、UPDATE 文、DELETE 文、
     *            または SQL DDL 文のような何も返さない SQL 文の場合があります。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sql SQL INSERT 文、UPDATE 文、または DELETE 文、あるいは何も返さない SQL 文
     * @return INSERT 文、UPDATE 文、DELETE 文の場合は行数。何も返さない SQL 文の場合は 0
     * @exception SQLException データベースアクセスエラーが発生した場合、
     * または指定された SQL 文が ResultSet オブジェクトを生成する場合
     * @deprecated PreparedStatement はプリコンパイルされた SQL 文を実行するためのオブジェクトです。
     */
    public int executeUpdate(String sql) throws SQLException {
        return preparedStatement.executeUpdate(sql);
    }

    /**
     * <p>[概 要] 自動的にクローズされるときに Statement オブジェクトのデータベースと
     *            JDBC リソースが解放されるのを待つのではなく、ただちにそれらを解放します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void close() throws SQLException {
        ((OraclePreparedStatement)preparedStatement).close();
    }

    //----------------------------------------------------------------------

    /**
     * <p>[概 要] Statement オブジェクトによって生成される ResultSet オブジェクトの
     *            文字およびバイナリの各列値に対し返される最大バイト数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return バイト単位の新しい列サイズの制限値。ゼロは無制限を意味する
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public int getMaxFieldSize() throws SQLException {
        return preparedStatement.getMaxFieldSize();
    }

    /**
     * <p>[概 要] 文字またはバイナリの値を格納する ResultSet 列に対する
     *            最大バイト数の制限値を、指定されたバイト数に設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param max バイト単位の新しい列サイズの制限値。ゼロは無制限を意味する
     * @exception SQLException データベースアクセスエラーが発生した場合、
     *                         または条件 max >= 0 が満たされない場合
     */
    public void setMaxFieldSize(int max) throws SQLException {
        preparedStatement.setMaxFieldSize(max);
    }

    /**
     * <p>[概 要] Statement オブジェクトによって生成される ResultSet オブジェクトが
     *            含むことのできる最大の行数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新しい最大行数の制限値。ゼロは無制限を意味する
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public int getMaxRows() throws SQLException {
        return preparedStatement.getMaxRows();
    }

    /**
     * <p>[概 要] 任意の ResultSet オブジェクトが含むことのできる最大行数の制限値を、
     *            指定された数に設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param max 新しい最大行数の制限値。ゼロは無制限を意味する
     * @exception SQLException データベースアクセスエラーが発生した場合、
     *                         または条件 max >= 0 が満たされない場合
     */
    public void setMaxRows(int max) throws SQLException {
        preparedStatement.setMaxRows(max);
    }

    /**
     * <p>[概 要] エスケープの処理をオンまたはオフに設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param enable エスケープ処理を有効にする場合は true、無効にする場合は false
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void setEscapeProcessing(boolean enable) throws SQLException {
        preparedStatement.setEscapeProcessing(enable);
    }

    /**
     * <p>[概 要] ドライバが Statement オブジェクトの実行を待つ秒数を、
     *            指定された秒数に設定します。この時間を経過すると、
     *            SQLException がスローされます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param seconds 新しいクエリータイムアウトの制限値の秒数。ゼロは無制限を意味する
     * @exception SQLException データベースアクセスエラーが発生した場合、
     *                         または条件 seconds >= 0 が満たされない場合
     */
    public void setQueryTimeout(int seconds) throws SQLException {
        preparedStatement.setQueryTimeout(seconds);
    }

    /**
     * <p>[概 要] DBMS およびドライバの両方が SQL 文の終了をサポートする場合に、
     *            この Statement オブジェクトを取り消します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void cancel() throws SQLException {
        preparedStatement.cancel();
    }

    /**
     * <p>[概 要] この Statement オブジェクトに関する呼び出しによって報告される
     *            最初の警告を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最初の SQLWarning オブジェクト。警告がない場合は null
     * @exception SQLException データベースアクセスエラーが発生した場合、
     *                         またはこのメソッドがクローズされた文で呼び出された場合
     */
    public SQLWarning getWarnings() throws SQLException {
        return preparedStatement.getWarnings();
    }

    /**
     * <p>[概 要] この Statement オブジェクトに関して報告されたすべての警告をクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void clearWarnings() throws SQLException {
        preparedStatement.clearWarnings();
    }

    /**
     * <p>[概 要] 後続の Statement オブジェクトの execute メソッドによって使用される
     *            SQL カーソル名を指定された String に設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param name 新しいカーソル名。接続内で一意にする必要がある
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void setCursorName(String name) throws SQLException {
        preparedStatement.setCursorName(name);
    }

    //----------------------- Multiple Results --------------------------

    /**
     * <p>[概 要] 複数の結果を返す可能性のある指定された SQL 文を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sql 任意の SQL 文
     * @return 最初の結果が ResultSet オブジェクトの場合は true。
     *         更新カウントであるか、または結果がない場合は false
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @deprecated PreparedStatement はプリコンパイルされた SQL 文を実行するためのオブジェクトです。
     */
    public boolean execute(String sql) throws SQLException {
        return preparedStatement.execute(sql);
    }

    /**
     * <p>[概 要] ResultSet オブジェクトとして現在の結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ResultSet オブジェクトとしての現在の結果。
     *         更新カウントであるか、または結果がない場合は null
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public ResultSet getResultSet() throws SQLException {
        ResultSet rs = preparedStatement.getResultSet();
        return (rs != null) ? new DBResultSetJdk14(rs) : null;
    }

    /**
     * <p>[概 要] 更新カウントとして現在の結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 更新カウントしての現在の結果。
     *         現在の結果が ResultSet オブジェクトであるか、または結果がない場合は -1
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public int getUpdateCount() throws SQLException {
        return preparedStatement.getUpdateCount();
    }

    /**
     * <p>[概 要] Statement オブジェクトの次の結果に移動します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 次の結果が ResultSet オブジェクトの場合は true。
     *         更新カウントであるか、または結果がない場合は false
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public boolean getMoreResults() throws SQLException {
        return preparedStatement.getMoreResults();
    }

    /**
     * <p>[概 要] ドライバが Statement オブジェクトの実行を待つ秒数を取得します。
     *            この時間を経過すると、SQLException がスローされます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 現在のクエリータイムアウトの制限値の秒数。ゼロは無制限を意味する
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public int getQueryTimeout() throws SQLException {
        return preparedStatement.getQueryTimeout();
    }

    //--------------------------JDBC 2.0-----------------------------

    /**
     * <p>[概 要] Statement オブジェクトを使用して作成された ResultSet オブジェクトの行が
     *            処理される方向についてのヒントをドライバに提供します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param direction 行を処理する初期方向
     * @exception SQLException データベースアクセスエラーが発生した場合、
     *                         または指定された方向が ResultSet.FETCH_FORWARD、
     *                         ResultSet.FETCH_REVERSE、ResultSet.FETCH_UNKNOWN
     *                         のどれでもない場合
     */
    public void setFetchDirection(int direction) throws SQLException {
        preparedStatement.setFetchDirection(direction);
    }

    /**
     * <p>[概 要] Statement オブジェクトから生成された結果セットのデフォルトである、
     *            データベーステーブルから行をフェッチする方向を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Statement オブジェクトから生成された結果セットのデフォルトのフェッチ方向
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public int getFetchDirection() throws SQLException {
        return preparedStatement.getFetchDirection();
    }

    /**
     * <p>[概 要] より多くの行が必要なときに、データベースから取り出す必要がある
     *            行数についてのヒントを JDBC ドライバに提供します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rows フェッチする行数
     * @exception SQLException データベースアクセスエラーが発生した場合、
     *                         または条件 0 <= rows <= getMaxRows() が満たされない場合
     */
    public void setFetchSize(int rows) throws SQLException {
        preparedStatement.setFetchSize(rows);
    }

    /**
     * <p>[概 要] Statement オブジェクトから生成された結果セットのデフォルトである、
     *            データベーステーブルから行をフェッチする方向を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Statement オブジェクトから生成された結果セットのデフォルトのフェッチサイズ
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public int getFetchSize() throws SQLException {
        return preparedStatement.getFetchSize();

    }

    /**
     * <p>[概 要] この Statement オブジェクトから生成された ResultSet オブジェクトの
     *            結果セットの並行性を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ResultSet.CONCUR_READ_ONLY または ResultSet.CONCUR_UPDATABLE
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public int getResultSetConcurrency() throws SQLException {
        return preparedStatement.getResultSetConcurrency();
    }

    /**
     * <p>[概 要] Statement オブジェクトから生成された ResultSet オブジェクトの
     *            結果セットの型を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ResultSet.TYPE_FORWARD_ONLY、ResultSet.TYPE_SCROLL_INSENSITIVE、または
     *         ResultSet.TYPE_SCROLL_SENSITIVE のうちの 1 つ
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public int getResultSetType() throws SQLException {
        return preparedStatement.getResultSetType();
    }

    /**
     * <p>[概 要] Statement オブジェクトの現在のコマンドのリストに
     *            指定された SQL コマンドを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sql 通常静的 SQL INSERT 文、または UPDATE 文
     * @exception SQLException データベースアクセスエラーが発生した場合、
     *                         またはドライバがバッチ更新をサポートしていない場合
     * @deprecated PreparedStatement はプリコンパイルされた SQL 文を実行するためのオブジェクトです。
     */
    public void addBatch(String sql) throws SQLException {
        preparedStatement.addBatch(sql);
    }

    /**
     * <p>[概 要] Statement オブジェクトの現在の SQL コマンドリストを空にします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @exception SQLException データベースアクセスエラーが発生した場合、
     *                         またはドライバがバッチ更新をサポートしていない場合
     */
    public void clearBatch() throws SQLException {
        // ログ編集
        if (isDebug && (sqlList != null)) {
            sqlList.clear();
        }
        preparedStatement.clearBatch();
    }

    /**
     * <p>[概 要] コマンドのバッチをデータベースに送信して実行し、
     *            すべてのコマンドが正常に実行されると、更新カウントの配列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] デバッグログが出力可能であれば、実行する SQL 文をロギングします。</p>
     * @return バッチ内のコマンドごとに 1 つの要素が格納されている更新カウントの配列。
     *         配列の要素はコマンドがバッチに追加された順序で並べられる
     * @exception SQLException データベースアクセスエラーが発生した場合、
     *                         またはドライバがバッチ文をサポートしない場合。
     *                         データベースに送信されたコマンドの 1 つが
     *                         正常に実行されなかった場合や、結果セットを
     *                         返そうとすると BatchUpdateException
     *                         (SQLException のサブクラス) がスローされる
     */
    public int[] executeBatch() throws SQLException {
        // ログ出力
        if (isDebug && (sqlList != null)) {
            int size = sqlList.size();
            for (int i = 0; i < size; i++) {
                MHH.debug("SQL=[" + (String)sqlList.get(i) + "]");
            }
        }
        return preparedStatement.executeBatch();
    }

    /**
     * <p>[概 要] Statement オブジェクトを生成した Connection オブジェクトを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return この文を生成した接続
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @deprecated Connection オブジェクトを直接操作しないで下さい。
     */
    public Connection getConnection()  throws SQLException {
        return preparedStatement.getConnection();
    }

    //--------------------------JDBC 3.0-----------------------------

    /**
     * <p>[概 要] Statement オブジェクトの次の結果に移動します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param current getResultSet を使用して取得した現在の ResultSet オブジェクトに
     *                生じる状態を示す Statement 定数。
     *                CLOSE_CURRENT_RESULT、KEEP_CURRENT_RESULT、または
     *                CLOSE_ALL_RESULTS のうちの 1 つ
     * @return 次の結果が ResultSet オブジェクトの場合は true。
     *         更新カウントであるか、または結果がない場合は false
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public boolean getMoreResults(int current) throws SQLException {
        return preparedStatement.getMoreResults(current);
    }

    /**
     * <p>[概 要] Statement オブジェクトを実行した結果として作成された
     *            自動生成キーを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Statement オブジェクトの実行で生成された自動生成キーを含む
     *         ResultSet オブジェクト
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public ResultSet getGeneratedKeys() throws SQLException {
        return new DBResultSetJdk14(preparedStatement.getGeneratedKeys());
    }

    /**
     * <p>[概 要] 指定された SQL 文を実行し、Statement オブジェクトによって生成された
     *            自動生成キーを検索可能にするかどうかについて指定されたフラグで
     *            ドライバに通知します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sql SQL INSERT 文、UPDATE 文、または DELETE 文、
     *            あるいは何も返さない SQL 文でなければならない
     * @param autoGeneratedKeys 自動生成キーが検索可能にされるかどうかを示すフラグ。
     *                          定数 Statement.RETURN_GENERATED_KEYS または
     *                          Statement.NO_GENERATED_KEYS
     * @return INSERT 文、UPDATE 文、DELETE 文の場合は行数。何も返さない SQL 文の場合は 0
     * @exception SQLException データベースアクセスエラーが発生した場合、
     *                         指定された SQL 文が ResultSet オブジェクトを返す場合、
     *                         または指定された定数が許可されていない場合
     * @deprecated PreparedStatement はプリコンパイルされた SQL 文を実行するためのオブジェクトです。
     */
    public int executeUpdate(String sql, int autoGeneratedKeys) throws SQLException {
        return preparedStatement.executeUpdate(sql, autoGeneratedKeys);
    }

    /**
     * <p>[概 要] 指定された SQL 文を実行し、指定された配列で示された自動生成キーを
     *            検索可能にするかどうかについてドライバに通知します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sql SQL INSERT 文、UPDATE 文、または DELETE 文、
     *            あるいは SQL DDL 文のような何も返さない SQL 文
     * @param columnIndexes 挿入された行から返される列を示す列インデックスの配列
     * @return INSERT 文、UPDATE 文、DELETE 文の場合は行数。何も返さない SQL 文の場合は 0
     * @exception SQLException データベースアクセスエラーが発生した場合、
     *                         または SQL 文が ResultSet オブジェクトを返す場合
     * @deprecated PreparedStatement はプリコンパイルされた SQL 文を実行するためのオブジェクトです。
     */
    public int executeUpdate(String sql, int[] columnIndexes) throws SQLException {
        return preparedStatement.executeUpdate(sql, columnIndexes);
    }

    /**
     * <p>[概 要] 指定された SQL 文を実行し、指定された配列で示された自動生成キーを
     *            検索可能にするかどうかについてドライバに通知します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sql SQL INSERT 文、UPDATE 文、または DELETE 文、あるいは何も返さない SQL 文
     * @param columnNames 挿入された行から返される列の名前の配列
     * @return INSERT 文、UPDATE 文、DELETE 文の場合は行数。何も返さない SQL 文の場合は 0
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @deprecated PreparedStatement はプリコンパイルされた SQL 文を実行するためのオブジェクトです。
     */
    public int executeUpdate(String sql, String[] columnNames) throws SQLException {
        return preparedStatement.executeUpdate(sql, columnNames);
    }

    /**
     * <p>[概 要] 複数の結果を返す可能性のある指定された SQL 文を実行し、
     *            すべての自動生成キーを検索可能にするかどうかについてドライバに通知します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sql 任意の SQL 文
     * @param autoGeneratedKeys getGeneratedKeys メソッドを使用して、自動生成キーを
     *                          検索可能にするかどうかを示す定数。
     *                          定数 Statement.RETURN_GENERATED_KEYS または
     *                          Statement.NO_GENERATED_KEYS
     * @return 最初の結果が ResultSet オブジェクトの場合は true。
     *         更新カウントであるか、または結果がない場合は false
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @deprecated PreparedStatement はプリコンパイルされた SQL 文を実行するためのオブジェクトです。
     */
    public boolean execute(String sql, int autoGeneratedKeys) throws SQLException {
        return preparedStatement.execute(sql, autoGeneratedKeys);
    }

    /**
     * <p>[概 要] 複数の結果を返す可能性のある指定された SQL 文を実行し、指定された配列で
     *            示された自動生成キーを検索可能にするかどうかについてドライバに通知します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sql 任意の SQL 文
     * @param columnIndexes getGeneratedKeys メソッドの呼び出しによって
     *                      検索可能にされる挿入行の列インデックスの配列
     * @return 最初の結果が ResultSet オブジェクトの場合は true。
     *         更新カウントであるか、または結果がない場合は false
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @deprecated PreparedStatement はプリコンパイルされた SQL 文を実行するためのオブジェクトです。
     */
    public boolean execute(String sql, int[] columnIndexes) throws SQLException {
        return preparedStatement.execute(sql, columnIndexes);
    }

    /**
     * <p>[概 要] 複数の結果を返す可能性のある指定された SQL 文を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sql 任意の SQL 文
     * @param columnNames getGeneratedKeys メソッドの呼び出しによって
     *                    検索可能にされる挿入行の列名の配列
     * @return 次の結果が ResultSet オブジェクトの場合は true。
     *         更新カウントであるか、または結果がない場合は false
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @deprecated PreparedStatement はプリコンパイルされた SQL 文を実行するためのオブジェクトです。
     */
    public boolean execute(String sql, String[] columnNames) throws SQLException {
        return preparedStatement.execute(sql, columnNames);
    }

    /**
     * <p>[概 要] Statement オブジェクトから生成された ResultSet オブジェクトの
     *            結果セットの保持機能を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ResultSet.HOLD_CURSORS_OVER_COMMIT
     *         または ResultSet.CLOSE_CURSORS_AT_COMMIT
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public int getResultSetHoldability() throws SQLException {
        return preparedStatement.getResultSetHoldability();
    }

    /**
     * <p>[概 要] この PreparedStatement オブジェクトを文キャッシュに
     *            キャッシュするよう設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0310PT2 対応により追加。</p>
     */
    public void enableStatementCaching() {
        ((OraclePreparedStatement)preparedStatement).setDisableStmtCaching(false);
    }

    /**
     * <p>[概 要] この PreparedStatement オブジェクトを文キャッシュに
     *            キャッシュしないよう設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0310PT2 対応により追加。</p>
     */
    public void disableStatementCaching() {
        ((OraclePreparedStatement)preparedStatement).setDisableStmtCaching(true);
    }

    /**
     * <p>[概 要] バインドされた値でプレースホルダを置換した SQL 文を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return バインドされた値でプレースホルダを置換した SQL 文
     */
    private String bindPlaceHolder() {

        StringBuffer sb = new StringBuffer();
        StringTokenizer st = new StringTokenizer(originalSql, "?", true);
        int indexValue = 1;

        while (st.hasMoreTokens()) {
            String token = st.nextToken();

            if (token.equals("?")) {
                Integer index = new Integer(indexValue);

                if (paramMap.containsKey(index)) {
                    sb.append((String)paramMap.get(index));
                }

                indexValue++;
            } else {
                sb.append(token);
            }
        }

        paramMap.clear();

        return new String(sb);

    }

    /**
     * <p>[概 要] 継承された抽象メソッドを実装します。</p>
     * <p>[詳 細] ポーティングにより追加した抽象メソッドであり、
     *            このメソッドを使用している箇所はありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/3/28 II-V1-4 追加</p>
     * @return false
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public boolean isClosed() throws SQLException {
        return false;
    }

    /**
     * <p>[概 要] 継承された抽象メソッドを実装します。</p>
     * <p>[詳 細] ポーティングにより追加した抽象メソッドであり、
     *            このメソッドを使用している箇所はありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/3/28 II-V1-4 追加</p>
     * @param poolable 未使用
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void setPoolable(boolean poolable) throws SQLException {

        // 抽象メソッドを実装するのみとし、
        // メソッド内への処理の実装はしない。
    }

    /**
     * <p>[概 要] 継承された抽象メソッドを実装します。</p>
     * <p>[詳 細] ポーティングにより追加した抽象メソッドであり、
     *            このメソッドを使用している箇所はありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/3/28 II-V1-4 追加</p>
     * @return false
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public boolean isPoolable() throws SQLException {
        return false;
    }

    /**
     * <p>[概 要] 継承された抽象メソッドを実装します。</p>
     * <p>[詳 細] ポーティングにより追加した抽象メソッドであり、
     *            このメソッドを使用している箇所はありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/3/28 II-V1-4 追加</p>
     * @param iface 未使用
     * @return null
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public Object unwrap(Class iface) throws SQLException {
        return null;
    }

    /**
     * <p>[概 要] 継承された抽象メソッドを実装します。</p>
     * <p>[詳 細] ポーティングにより追加した抽象メソッドであり、
     *            このメソッドを使用している箇所はありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/3/28 II-V1-4 追加</p>
     * @param iface 未使用
     * @return false
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public boolean isWrapperFor(Class iface) throws SQLException {
        return false;
    }

    /**
     * <p>[概 要] 継承された抽象メソッドを実装します。</p>
     * <p>[詳 細] ポーティングにより追加した抽象メソッドであり、
     *            このメソッドを使用している箇所はありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/3/28 II-V1-4 追加</p>
     * @param parameterIndex 未使用
     * @param x 未使用
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void setRowId(int parameterIndex, RowId x) throws SQLException {

        // 抽象メソッドを実装するのみとし、
        // メソッド内への処理の実装はしない。
    }

    /**
     * <p>[概 要] 継承された抽象メソッドを実装します。</p>
     * <p>[詳 細] ポーティングにより追加した抽象メソッドであり、
     *            このメソッドを使用している箇所はありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/3/28 II-V1-4 追加</p>
     * @param parameterIndex 未使用
     * @param value 未使用
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void setNString(int parameterIndex, String value)
            throws SQLException {

        // 抽象メソッドを実装するのみとし、
        // メソッド内への処理の実装はしない。
    }

    /**
     * <p>[概 要] 継承された抽象メソッドを実装します。</p>
     * <p>[詳 細] ポーティングにより追加した抽象メソッドであり、
     *            このメソッドを使用している箇所はありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/3/28 II-V1-4 追加</p>
     * @param parameterIndex 未使用
     * @param value 未使用
     * @param length 未使用
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void setNCharacterStream(int parameterIndex, Reader value,
            long length) throws SQLException {

        // 抽象メソッドを実装するのみとし、
        // メソッド内への処理の実装はしない。
    }

    /**
     * <p>[概 要] 継承された抽象メソッドを実装します。</p>
     * <p>[詳 細] ポーティングにより追加した抽象メソッドであり、
     *            このメソッドを使用している箇所はありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/3/28 II-V1-4 追加</p>
     * @param parameterIndex 未使用
     * @param value 未使用
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void setNClob(int parameterIndex, NClob value) throws SQLException {

        // 抽象メソッドを実装するのみとし、
        // メソッド内への処理の実装はしない。
    }

    /**
     * <p>[概 要] 継承された抽象メソッドを実装します。</p>
     * <p>[詳 細] ポーティングにより追加した抽象メソッドであり、
     *            このメソッドを使用している箇所はありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/3/28 II-V1-4 追加</p>
     * @param parameterIndex 未使用
     * @param reader 未使用
     * @param length 未使用
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void setClob(int parameterIndex, Reader reader, long length)
            throws SQLException {

        // 抽象メソッドを実装するのみとし、
        // メソッド内への処理の実装はしない。
    }

    /**
     * <p>[概 要] 継承された抽象メソッドを実装します。</p>
     * <p>[詳 細] ポーティングにより追加した抽象メソッドであり、
     *            このメソッドを使用している箇所はありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/3/28 II-V1-4 追加</p>
     * @param parameterIndex 未使用
     * @param inputStream 未使用
     * @param length 未使用
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void setBlob(int parameterIndex, InputStream inputStream, long length)
            throws SQLException {

        // 抽象メソッドを実装するのみとし、
        // メソッド内への処理の実装はしない。
    }

    /**
     * <p>[概 要] 継承された抽象メソッドを実装します。</p>
     * <p>[詳 細] ポーティングにより追加した抽象メソッドであり、
     *            このメソッドを使用している箇所はありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/3/28 II-V1-4 追加</p>
     * @param parameterIndex 未使用
     * @param reader 未使用
     * @param length 未使用
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void setNClob(int parameterIndex, Reader reader, long length)
            throws SQLException {

        // 抽象メソッドを実装するのみとし、
        // メソッド内への処理の実装はしない。
    }

    /**
     * <p>[概 要] 継承された抽象メソッドを実装します。</p>
     * <p>[詳 細] ポーティングにより追加した抽象メソッドであり、
     *            このメソッドを使用している箇所はありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/3/28 II-V1-4 追加</p>
     * @param parameterIndex 未使用
     * @param xmlObject 未使用
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void setSQLXML(int parameterIndex, SQLXML xmlObject)
            throws SQLException {

        // 抽象メソッドを実装するのみとし、
        // メソッド内への処理の実装はしない。
    }

    /**
     * <p>[概 要] 継承された抽象メソッドを実装します。</p>
     * <p>[詳 細] ポーティングにより追加した抽象メソッドであり、
     *            このメソッドを使用している箇所はありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/3/28 II-V1-4 追加</p>
     * @param parameterIndex 未使用
     * @param x 未使用
     * @param length 未使用
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void setAsciiStream(int parameterIndex, InputStream x, long length)
            throws SQLException {

        // 抽象メソッドを実装するのみとし、
        // メソッド内への処理の実装はしない。
    }

    /**
     * <p>[概 要] 継承された抽象メソッドを実装します。</p>
     * <p>[詳 細] ポーティングにより追加した抽象メソッドであり、
     *            このメソッドを使用している箇所はありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/3/28 II-V1-4 追加</p>
     * @param parameterIndex 未使用
     * @param x 未使用
     * @param length 未使用
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void setBinaryStream(int parameterIndex, InputStream x, long length)
            throws SQLException {

        // 抽象メソッドを実装するのみとし、
        // メソッド内への処理の実装はしない。
    }

    /**
     * <p>[概 要] 継承された抽象メソッドを実装します。</p>
     * <p>[詳 細] ポーティングにより追加した抽象メソッドであり、
     *            このメソッドを使用している箇所はありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/3/28 II-V1-4 追加</p>
     * @param parameterIndex 未使用
     * @param reader 未使用
     * @param length 未使用
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void setCharacterStream(int parameterIndex, Reader reader,
            long length) throws SQLException {

        // 抽象メソッドを実装するのみとし、
        // メソッド内への処理の実装はしない。
    }

    /**
     * <p>[概 要] 継承された抽象メソッドを実装します。</p>
     * <p>[詳 細] ポーティングにより追加した抽象メソッドであり、
     *            このメソッドを使用している箇所はありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/3/28 II-V1-4 追加</p>
     * @param parameterIndex 未使用
     * @param x 未使用
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void setAsciiStream(int parameterIndex, InputStream x)
            throws SQLException {

        // 抽象メソッドを実装するのみとし、
        // メソッド内への処理の実装はしない。
    }

    /**
     * <p>[概 要] 継承された抽象メソッドを実装します。</p>
     * <p>[詳 細] ポーティングにより追加した抽象メソッドであり、
     *            このメソッドを使用している箇所はありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/3/28 II-V1-4 追加</p>
     * @param parameterIndex 未使用
     * @param x 未使用
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void setBinaryStream(int parameterIndex, InputStream x)
            throws SQLException {

        // 抽象メソッドを実装するのみとし、
        // メソッド内への処理の実装はしない。
    }

    /**
     * <p>[概 要] 継承された抽象メソッドを実装します。</p>
     * <p>[詳 細] ポーティングにより追加した抽象メソッドであり、
     *            このメソッドを使用している箇所はありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/3/28 II-V1-4 追加</p>
     * @param parameterIndex 未使用
     * @param reader 未使用
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void setCharacterStream(int parameterIndex, Reader reader)
            throws SQLException {

        // 抽象メソッドを実装するのみとし、
        // メソッド内への処理の実装はしない。
    }

    /**
     * <p>[概 要] 継承された抽象メソッドを実装します。</p>
     * <p>[詳 細] ポーティングにより追加した抽象メソッドであり、
     *            このメソッドを使用している箇所はありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/3/28 II-V1-4 追加</p>
     * @param parameterIndex 未使用
     * @param value 未使用
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void setNCharacterStream(int parameterIndex, Reader value)
            throws SQLException {

        // 抽象メソッドを実装するのみとし、
        // メソッド内への処理の実装はしない。
    }

    /**
     * <p>[概 要] 継承された抽象メソッドを実装します。</p>
     * <p>[詳 細] ポーティングにより追加した抽象メソッドであり、
     *            このメソッドを使用している箇所はありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/3/28 II-V1-4 追加</p>
     * @param parameterIndex 未使用
     * @param reader 未使用
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void setClob(int parameterIndex, Reader reader) throws SQLException {

        // 抽象メソッドを実装するのみとし、
        // メソッド内への処理の実装はしない。
    }

    /**
     * <p>[概 要] 継承された抽象メソッドを実装します。</p>
     * <p>[詳 細] ポーティングにより追加した抽象メソッドであり、
     *            このメソッドを使用している箇所はありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/3/28 II-V1-4 追加</p>
     * @param parameterIndex 未使用
     * @param inputStream 未使用
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void setBlob(int parameterIndex, InputStream inputStream)
            throws SQLException {

        // 抽象メソッドを実装するのみとし、
        // メソッド内への処理の実装はしない。
    }

    /**
     * <p>[概 要] 継承された抽象メソッドを実装します。</p>
     * <p>[詳 細] ポーティングにより追加した抽象メソッドであり、
     *            このメソッドを使用している箇所はありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/3/28 II-V1-4 追加</p>
     * @param parameterIndex 未使用
     * @param reader 未使用
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void setNClob(int parameterIndex, Reader reader) throws SQLException {

        // 抽象メソッドを実装するのみとし、
        // メソッド内への処理の実装はしない。
    }
    
    /**
     * <p>[概 要] 継承された抽象メソッドを実装します。</p>
     * <p>[詳 細] ポーティングにより追加した抽象メソッドであり、
     *            このメソッドを使用している箇所はありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/5/12 III-V1-4 追加</p>
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void closeOnCompletion() throws SQLException {
        // 抽象メソッドを実装するのみとし、
        // メソッド内への処理の実装はしない。
    }

    /**
     * <p>[概 要] 継承された抽象メソッドを実装します。</p>
     * <p>[詳 細] ポーティングにより追加した抽象メソッドであり、
     *            このメソッドを使用している箇所はありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/5/12 III-V1-4 追加</p>
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public boolean isCloseOnCompletion() throws SQLException {
        // 抽象メソッドを実装するのみとし、
        // メソッド内への処理の実装はしない。
        return false;
    }

}

/*
 * $Log: DBPreparedStatementJdk14.java,v $
 * Revision 1.2  2017/05/17 04:16:20  h-koike
 * コーディング完了
 *
 */
