package jp.co.ntt_f.ops.base.util.db;

import java.io.InputStream;
import java.io.Reader;
import java.math.BigDecimal;
import java.sql.Array;
import java.sql.Blob;
import java.sql.Clob;
import java.sql.NClob;
import java.sql.Ref;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.RowId;
import java.sql.SQLException;
import java.sql.SQLWarning;
import java.sql.SQLXML;
import java.sql.Statement;
import java.util.Calendar;

/**
 * <p>[概 要] ResultSet のラッパクラスです。</p>
 * <p>[詳 細] ～ の文字化けに対応します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8</p>
 * <p>[履 歴] 2012/03/28 II-V1-4 対応。
 *            2017/05/12 III-V1-4 対応。</p>
 * <p>        2017/06/01 III-V1-5-1 変更</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.4 $</p>
 * @author 上田 友彦
 * @author 2012/03/28 尹 喜眞 II-V1-4 変更。
 * @author 2017/05/12 小池 弘幸 III-V1-4 変更
 * @author 2017/06/01 土屋 裕児  III-V1-5-1 変更
 */
public final class DBResultSetJdk14 implements ResultSet {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DBResultSetJdk14.java,v 1.4 2017/06/30 02:01:54 y-tuchiya Exp $";

    /**
     * リザルトセット格納変数です。
     */
    private final ResultSet resultSet;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param resultSet リザルトセット
     */

    // III-V1-5-1 変更開始
//    DBResultSetJdk14(ResultSet resultSet) {
    public DBResultSetJdk14(ResultSet resultSet) {
    // III-V1-5-1 変更終了
        super();
        this.resultSet = resultSet;
    }

    /**
     * <p>[概 要] カーソルを現在の位置から 1 行下に移動します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新しい現在の行が有効な場合は true、それ以上行がない場合は false
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public boolean next() throws SQLException {
        return this.resultSet.next();
    }

    /**
     * <p>[概 要] 自動的にクローズされるとき、これを待つのではなく、
     *            ただちに ResultSet オブジェクトのデータベースと JDBC リソースを解放します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void close() throws SQLException {
        this.resultSet.close();
    }

    /**
     * <p>[概 要] 最後に読み込まれた列の値が SQL NULL であるかどうかを通知します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最後に読み込まれた列値が SQL NULL の場合は true、そうでない場合は false
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public boolean wasNull() throws SQLException {
        return this.resultSet.wasNull();
    }


    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の String として取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnIndex - 最初の列は 1、2 番目の列は 2、などとする
     * @return 列値。値が SQL NULL の場合、返される値は null
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public String getString(int columnIndex) throws SQLException {
        return this.resultSet.getString(columnIndex);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の boolean として取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnIndex - 最初の列は 1、2 番目の列は 2、などとする
     * @return 列値。値が SQL NULL の場合、返される値は false
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public boolean getBoolean(int columnIndex) throws SQLException {
        return this.resultSet.getBoolean(columnIndex);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の byte として取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnIndex - 最初の列は 1、2 番目の列は 2、などとする
     * @return 列値。値が SQL NULL の場合、返される値は 0
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public byte getByte(int columnIndex) throws SQLException {
        return this.resultSet.getByte(columnIndex);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の short として取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnIndex - 最初の列は 1、2 番目の列は 2、などとする
     * @return 列値。値が SQL NULL の場合、返される値は 0
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public short getShort(int columnIndex) throws SQLException {
        return this.resultSet.getShort(columnIndex);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の int として取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnIndex - 最初の列は 1、2 番目の列は 2、などとする
     * @return 列値。値が SQL NULL の場合、返される値は 0
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public int getInt(int columnIndex) throws SQLException {
        return this.resultSet.getInt(columnIndex);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の long として取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnIndex - 最初の列は 1、2 番目の列は 2、などとする
     * @return 列値。値が SQL NULL の場合、返される値は 0
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public long getLong(int columnIndex) throws SQLException {
        return this.resultSet.getLong(columnIndex);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の float として取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnIndex - 最初の列は 1、2 番目の列は 2、などとする
     * @return 列値。値が SQL NULL の場合、返される値は 0
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public float getFloat(int columnIndex) throws SQLException {
        return this.resultSet.getFloat(columnIndex);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の double として取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnIndex - 最初の列は 1、2 番目の列は 2、などとする
     * @return 列値。値が SQL NULL の場合、返される値は 0
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public double getDouble(int columnIndex) throws SQLException {
        return this.resultSet.getDouble(columnIndex);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の java.sql.BigDecimal として取得します。
     *            <B>使用不可とします。</B></p>
     * <p>[詳 細] このメソッドを呼び出した場合は、
     *            ただちに UnsupportedOperationException がスローされます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnIndex - 最初の列は 1、2 番目の列は 2、などとする
     * @param scale - 小数点以下の桁数
     * @return 列値。値が SQL NULL の場合、返される値は null
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @deprecated
     */
    public BigDecimal getBigDecimal(int columnIndex, int scale) throws SQLException {
        throw new UnsupportedOperationException();
/*
        return this.resultSet.getBigDecimal(columnIndex, scale);
*/
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の byte 配列 として取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnIndex - 最初の列は 1、2 番目の列は 2、などとする
     * @return 列値。値が SQL NULL の場合、返される値は null
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public byte[] getBytes(int columnIndex) throws SQLException {
        return this.resultSet.getBytes(columnIndex);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の java.sql.Date オブジェクトとして取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnIndex - 最初の列は 1、2 番目の列は 2、などとする
     * @return 列値。値が SQL NULL の場合、返される値は null
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public java.sql.Date getDate(int columnIndex) throws SQLException {
        return this.resultSet.getDate(columnIndex);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の java.sql.Time オブジェクトとして取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnIndex - 最初の列は 1、2 番目の列は 2、などとする
     * @return 列値。値が SQL NULL の場合、返される値は null
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public java.sql.Time getTime(int columnIndex) throws SQLException {
        return this.resultSet.getTime(columnIndex);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の java.sql.Timestamp オブジェクトとして取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnIndex - 最初の列は 1、2 番目の列は 2、などとする
     * @return 列値。値が SQL NULL の場合、返される値は null
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public java.sql.Timestamp getTimestamp(int columnIndex) throws SQLException {
        return this.resultSet.getTimestamp(columnIndex);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            ASCII 文字のストリームとして取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnIndex - 最初の列は 1、2 番目の列は 2、などとする
     * @return データベースの列値を 1 バイト ASCII 文字のストリームとして送る Java 入力ストリーム。
     *          値が SQL NULL の場合、返される値は null
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public java.io.InputStream getAsciiStream(int columnIndex) throws SQLException {
        return this.resultSet.getAsciiStream(columnIndex);
    }

    /**
     * <p>[概 要] 推奨されていません。 getUnicodeStream の代わりに getCharacterStream を使用
     *            <B>使用不可とします。</B>
     * </p>
     * <p>[詳 細] このメソッドを呼び出した場合は、
     *            ただちに UnsupportedOperationException がスローされます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnIndex - 最初の列は 1、2 番目の列は 2、などとする
     * @return データベースの列値を 2 バイト Unicode 文字のストリームとして送る Java 入力ストリーム。
     *          値が SQL NULL の場合、返される値は null
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @deprecated getUnicodeStream の代わりに getCharacterStream を使用
     */
    public java.io.InputStream getUnicodeStream(int columnIndex) throws SQLException {
        throw new UnsupportedOperationException();
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            未解釈のバイトストリームとして取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnIndex - 最初の列は 1、2 番目の列は 2、などとする
     * @return データベースの列値を未解釈のバイトストリームとして送る Java 入力ストリーム。
     *          値が SQL NULL の場合、返される値は null
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public java.io.InputStream getBinaryStream(int columnIndex)
        throws SQLException {
        return this.resultSet.getBinaryStream(columnIndex);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の String として取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName 列の SQL 名
     * @return 列値。値が SQL NULL の場合、返される値は null
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public String getString(String columnName) throws SQLException {
        return this.resultSet.getString(columnName);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の boolean として取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName 列の SQL 名
     * @return 列値。値が SQL NULL の場合、返される値は false
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public boolean getBoolean(String columnName) throws SQLException {
        return this.resultSet.getBoolean(columnName);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の byte として取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName 列の SQL 名
     * @return 列値。値が SQL NULL の場合、返される値は 0
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public byte getByte(String columnName) throws SQLException {
        return this.resultSet.getByte(columnName);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の short として取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName 列の SQL 名
     * @return 列値。値が SQL NULL の場合、返される値は 0
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public short getShort(String columnName) throws SQLException {
        return this.resultSet.getShort(columnName);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の int として取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName 列の SQL 名
     * @return 列値。値が SQL NULL の場合、返される値は 0
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public int getInt(String columnName) throws SQLException {
        return this.resultSet.getInt(columnName);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の long として取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName 列の SQL 名
     * @return 列値。値が SQL NULL の場合、返される値は 0
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public long getLong(String columnName) throws SQLException {
        return this.resultSet.getLong(columnName);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の float として取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName 列の SQL 名
     * @return 列値。値が SQL NULL の場合、返される値は 0
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public float getFloat(String columnName) throws SQLException {
        return this.resultSet.getFloat(columnName);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の double として取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName 列の SQL 名
     * @return 列値。値が SQL NULL の場合、返される値は 0
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public double getDouble(String columnName) throws SQLException {
        return this.resultSet.getDouble(columnName);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の java.math.BigDecimal オブジェクトとして取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName 列の SQL 名
     * @param scale - 小数点以下の桁数
     * @return 列値。値が SQL NULL の場合、返される値は null
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @deprecated
     */
    public BigDecimal getBigDecimal(String columnName, int scale) throws SQLException {
        return this.resultSet.getBigDecimal(columnName, scale);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の byte 配列として取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName 列の SQL 名
     * @return 列値。値が SQL NULL の場合、返される値は null
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public byte[] getBytes(String columnName) throws SQLException {
        return this.resultSet.getBytes(columnName);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の java.sql.Date オブジェクトとして取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName 列の SQL 名
     * @return 列値。値が SQL NULL の場合、返される値は null
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public java.sql.Date getDate(String columnName) throws SQLException {
        return this.resultSet.getDate(columnName);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の java.sql.Time オブジェクトとして取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName 列の SQL 名
     * @return 列値。値が SQL NULL の場合、返される値は null
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public java.sql.Time getTime(String columnName) throws SQLException {
        return this.resultSet.getTime(columnName);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の java.sql.Timestamp オブジェクトとして取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName 列の SQL 名
     * @return 列値。値が SQL NULL の場合、返される値は null
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public java.sql.Timestamp getTimestamp(String columnName) throws SQLException {
        return this.resultSet.getTimestamp(columnName);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、ASCII 文字のストリームとして取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName 列の SQL 名
     * @return データベースの列値を 1 バイト ASCII 文字のストリームとして送る Java 入力ストリーム。
     *          値が SQL NULL の場合、返される値は null
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public java.io.InputStream getAsciiStream(String columnName) throws SQLException {
        return this.resultSet.getAsciiStream(columnName);
    }

    /**
     * <p>[概 要] 推奨されていません。 getUnicodeStream の代わりに getCharacterStream を使用
     *            <B>使用不可とします。</B>
     * </p>
     * <p>[詳 細] このメソッドを呼び出した場合は、
     *            ただちに UnsupportedOperationException がスローされます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName 列の SQL 名
     * @return データベースの列値を 2 バイト Unicode 文字のストリームとして送る Java 入力ストリーム。
     *          値が SQL NULL の場合、返される値は null
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @deprecated 代わりに getCharacterStream を使用
     */
    public java.io.InputStream getUnicodeStream(String columnName) throws SQLException {
        throw new UnsupportedOperationException();
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、未解釈のバイトストリームとして取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName 列の SQL 名
     * @return データベースの列値を未解釈のバイトストリームとして送る Java 入力ストリーム。
     *          値が SQL NULL の場合、返される値は null
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public java.io.InputStream getBinaryStream(String columnName)
        throws SQLException {
        return this.resultSet.getBinaryStream(columnName);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトに関する呼び出しによって報告される最初の警告を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 報告された最初の SQLWarning オブジェクト。ない場合は null
     * @exception SQLException データベースアクセスエラーが発生した場合、
     *              またはこのメソッドがクローズされた結果セットで呼び出された場合
     */
    public SQLWarning getWarnings() throws SQLException {
        return this.resultSet.getWarnings();
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトに関して報告されたすべての警告をクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void clearWarnings() throws SQLException {
        this.resultSet.clearWarnings();
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトが使用する SQL カーソルの名前を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return この ResultSet オブジェクトのカーソルの SQL 名
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public String getCursorName() throws SQLException {
        return this.resultSet.getCursorName();
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの列の数、型、およびプロパティを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return この ResultSet オブジェクトの列の記述
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public ResultSetMetaData getMetaData() throws SQLException {
        return this.resultSet.getMetaData();
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の Object として取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnIndex - 最初の列は 1、2 番目の列は 2、などとする
     * @return 列値を保持している java.lang.Object
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public Object getObject(int columnIndex) throws SQLException {
        return this.resultSet.getObject(columnIndex);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の Object として取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName 列の SQL 名
     * @return 列値を保持している java.lang.Object
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public Object getObject(String columnName) throws SQLException {
        return this.resultSet.getObject(columnName);
    }

    /**
     * <p>[概 要] 指定された ResultSet の列名を ResultSet 列インデックスにマッピングします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName - 列の名前
     * @return 指定された列名の列インデックス
     * @exception SQLException ResultSet オブジェクトに columnName が含まれない場合、
     *              またはデータベースアクセスエラーが発生した場合
     */
    public int findColumn(String columnName) throws SQLException {
        return this.resultSet.findColumn(columnName);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の java.io.Reade オブジェクトとして取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 列値を格納する java.io.Reader オブジェクト。値が SQL NULL の場合、
     *          返される値は Java プログラミング言語の null
     * @param columnIndex - 最初の列は 1、2 番目の列は 2、などとする
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public java.io.Reader getCharacterStream(int columnIndex) throws SQLException {
        return this.resultSet.getCharacterStream(columnIndex);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の java.io.Reade オブジェクトとして取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName - 列の名前
     * @return 列値を格納する java.io.Reader オブジェクト。値が SQL NULL の場合、
     *          返される値は Java プログラミング言語の null
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public java.io.Reader getCharacterStream(String columnName) throws SQLException {
        return this.resultSet.getCharacterStream(columnName);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の java.math.BigDecimal オブジェクトとして全精度で取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnIndex - 最初の列は 1、2 番目の列は 2、などとする
     * @return 全精度の列値。値が SQL NULL の場合、
     *          返される値は Java プログラミング言語の null
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public BigDecimal getBigDecimal(int columnIndex) throws SQLException {
        return this.resultSet.getBigDecimal(columnIndex);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の java.math.BigDecimal オブジェクトとして全精度で取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName - 列名
     * @return 全精度の列値。値が SQL NULL の場合、返される値は Java プログラミング言語の null
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     *
     */
    public BigDecimal getBigDecimal(String columnName) throws SQLException {
        return this.resultSet.getBigDecimal(columnName);
    }

    /**
     * <p>[概 要] カーソルがこの ResultSet オブジェクト内の先頭行より前にあるかどうかを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return カーソルが先頭行より前にある場合は true、カーソルが他の位置にあるか、
     *          結果セットに行がない場合は false
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public boolean isBeforeFirst() throws SQLException {
        return this.resultSet.isBeforeFirst();
    }

    /**
     * <p>[概 要] カーソルがこの ResultSet オブジェクト内の最終行より後ろにあるかどうかを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return カーソルが最終行より後ろにある場合は true、カーソルが他の位置にあるか、
     *          結果セットに行がない場合は false
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public boolean isAfterLast() throws SQLException {
        return this.resultSet.isAfterLast();
    }

    /**
     * <p>[概 要] カーソルがこの ResultSet オブジェクト内の先頭行にあるかどうかを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return カーソルが先頭行にある場合は true、そうでない場合は false
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public boolean isFirst() throws SQLException {
        return this.resultSet.isFirst();
    }

    /**
     * <p>[概 要] カーソルがこの ResultSet オブジェクトの最終行にあるかどうかを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return カーソルが最終行にある場合は true、そうでない場合は false
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public boolean isLast() throws SQLException {
        return this.resultSet.isLast();
    }

    /**
     * <p>[概 要] カーソルをこの ResultSet オブジェクトの先端、つまり先頭行の直前に移動します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @exception SQLException データベースアクセスエラーが発生した場合、
     *              または結果セットの型が TYPE_FORWARD_ONLY の場合
     * @since 1.2
     */
    public void beforeFirst() throws SQLException {
        this.resultSet.beforeFirst();
    }

    /**
     * <p>[概 要] カーソルをこの ResultSet オブジェクトの終端、つまり最終行の直後に移動します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @exception SQLException データベースアクセスエラーが発生した場合、
     *              または結果セットの型が TYPE_FORWARD_ONLY の場合
     * @since 1.2
     */
    public void afterLast() throws SQLException {
        this.resultSet.afterLast();
    }

    /**
     * <p>[概 要] カーソルをこの ResultSet オブジェクト内の先頭行に移動します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return カーソルが有効な行にある場合は true、結果セットに行がない場合は false
     * @exception SQLException データベースアクセスエラーが発生した場合、
     *              または結果セットの型が TYPE_FORWARD_ONLY の場合
     * @since 1.2
     */
    public boolean first() throws SQLException {
        return this.resultSet.first();
    }

    /**
     * <p>[概 要] カーソルをこの ResultSet オブジェクト内の最終行に移動します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return カーソルが有効な行にある場合は true、結果セットに行がない場合は false
     * @exception SQLException データベースアクセスエラーが発生した場合、
     *              または結果セットの型が TYPE_FORWARD_ONLY の場合
     * @since 1.2
     */
    public boolean last() throws SQLException {
        return this.resultSet.last();
    }

    /**
     * <p>[概 要] 現在の行の番号を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 現在の行の番号。現在の行がない場合は 0
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public int getRow() throws SQLException {
        return this.resultSet.getRow();
    }

    /**
     * <p>[概 要] カーソルをこの ResultSet オブジェクト内の指定された行に移動します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param row - カーソルの移動先の行番号。
     *               正の番号は行番号が結果セットの先頭からカウントされることを示し、
     *               負の番号は終端からカウントされることを示す
     * @return カーソルが結果セットにある場合は true、そうでない場合は false
     * @exception SQLException データベースアクセスエラーが発生した場合、
     *              または結果セットの型が TYPE_FORWARD_ONLY の場合
     * @since 1.2
     */
    public boolean absolute(int row) throws SQLException {
        return this.resultSet.absolute(row);
    }

    /**
     * <p>[概 要] カーソルを正または負の相対行数だけ移動します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rows - 現在の行から移動する行数を指定する int。
     *                正の数はカーソルを順方向に移動し、負の数は逆方向に移動する
     * @return カーソルが行にある場合は true、そうでない場合は false
     * @exception SQLException データベースアクセスエラーが発生した場合、現在の行がない場合、
     *              または結果セットの型が TYPE_FORWARD_ONLY の場合
     * @since 1.2
     */
    public boolean relative(int rows) throws SQLException {
        return this.resultSet.relative(rows);
    }

    /**
     * <p>[概 要] カーソルをこの ResultSet オブジェクト内の前の行に移動します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return カーソルが有効な行にある場合は true、結果セットの外にある場合は false
     * @exception SQLException データベースアクセスエラーが発生した場合、
     *              または結果セットの型が TYPE_FORWARD_ONLY の場合
     * @since 1.2
     */
    public boolean previous() throws SQLException {
        return this.resultSet.previous();
    }

    /**
     * 結果セットの行が順方向に、つまり最初から最後に向かって処理されることを示す定数です。この定数は、
     * メソッド setFetchDirection がドライバへのヒントとして使用しますが、ドライバはこれを無視すること
     * があります。
     * @since 1.2
     */
    int FETCH_FORWARD = 1000;

    /**
     * 結果セットの行が逆方向に、つまり最後から最初に向かって処理されることを示す定数です。この定数は、
     * メソッド setFetchDirection がドライバへのヒントとして使用しますが、ドライバはこれを無視することがあります。
     * @since 1.2
     */
    int FETCH_REVERSE = 1001;

    /**
     * 結果セットの行が処理される順序が不明であることを示す定数です。この定数は、メソッド
     * setFetchDirection がドライバへのヒントとして使用しますが、ドライバはこれを無視することがあります。
     */
    int FETCH_UNKNOWN = 1002;

    /**
     * <p>[概 要] この ResultSet オブジェクト内の行が処理される方向についてのヒントを提供します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param direction - 指定されたフェッチ方向を指定する int。
     *                     ResultSet.FETCH_FORWARD、ResultSet.FETCH_REVERSE、
     *                     または ResultSet.FETCH_UNKNOWN のうちの 1 つ
     * @exception SQLException データベースアクセスエラーが発生した場合、
     *             または結果セットの型が TYPE_FORWARD_ONLY でフェッチ方向が FETCH_FORWARD でない場合
     * @since 1.2
     * @see Statement#setFetchDirection
     * @see #getFetchDirection
     */
    public void setFetchDirection(int direction) throws SQLException {
        this.resultSet.setFetchDirection(direction);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトのフェッチ方向を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return この ResultSet オブジェクトの現在のフェッチ方向
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     * @see #setFetchDirection
     */
    public int getFetchDirection() throws SQLException {
        return this.resultSet.getFetchDirection();
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトでより多くの行が必要なときにデータベースから
     *            取り出す必要がある行数についてのヒントを JDBC ドライバに提供します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rows - フェッチする行数
     * @exception SQLException データベースアクセスエラーが発生した場合、
     *              または条件 0 <= rows <= this.getMaxRows() が満たされない場合
     * @since 1.2
     * @see #getFetchSize
     */
    public void setFetchSize(int rows) throws SQLException {
        this.resultSet.setFetchSize(rows);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトのフェッチサイズを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return この ResultSet オブジェクトの現在のフェッチサイズ
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     * @see #setFetchSize
     */
    public int getFetchSize() throws SQLException {
        return this.resultSet.getFetchSize();
    }

    /**
     * カーソルが順方向にだけ移動する ResultSet オブジェクトの型を示す定数です。
     * @since 1.2
     */
    int TYPE_FORWARD_ONLY = 1003;

    /**
     * スクロール可能だが通常は他による変更を反映しない ResultSet オブジェクトの型を示す定数です。
     * @since 1.2
     */
    int TYPE_SCROLL_INSENSITIVE = 1004;

    /**
     * スクロール可能で通常は他による変更を反映する ResultSet オブジェクトの型を示す定数です。
     * @since 1.2
     */
    int TYPE_SCROLL_SENSITIVE = 1005;

    /**
     * <p>[概 要] この ResultSet オブジェクトの型を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ResultSet.TYPE_FORWARD_ONLY、ResultSet.TYPE_SCROLL_INSENSITIVE、
     *          または ResultSet.TYPE_SCROLL_SENSITIVE
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public int getType() throws SQLException {
        return this.resultSet.getType();
    }

    /**
     * 更新できない ResultSet オブジェクトの並行処理モードを示す定数です。
     * @since 1.2
     */
    int CONCUR_READ_ONLY = 1007;

    /**
     * 更新できる ResultSet オブジェクトの並行処理モードを示す定数です。
     * @since 1.2
     */
    int CONCUR_UPDATABLE = 1008;

    /**
     * <p>[概 要] この ResultSet オブジェクトの並行処理モードを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 並行処理の種類。ResultSet.CONCUR_READ_ONLY または ResultSet.CONCUR_UPDATABLE
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public int getConcurrency() throws SQLException {
        return this.resultSet.getConcurrency();
    }

    /**
     * <p>[概 要] 現在の行が更新されているかどうかを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 行が所有者などによって視覚的に更新され、更新が検出された場合は true
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public boolean rowUpdated() throws SQLException {
        return this.resultSet.rowUpdated();
    }

    /**
     * <p>[概 要] 現在の行に挿入があったかどうかを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 行に挿入があり、挿入が検出された場合は true、そうでない場合は false
     * @exception SQLException データベースアクセスエラーが発生した場合
     *
     * @since 1.2
     */
    public boolean rowInserted() throws SQLException {
        return this.resultSet.rowInserted();
    }

    /**
     * <p>[概 要] 行が削除されているかどうかを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 行が削除され、削除が検出された場合は true、そうでない場合は false
     * @exception SQLException データベースアクセスエラーが発生した場合
     *
     * @since 1.2
     */
    public boolean rowDeleted() throws SQLException {
        return this.resultSet.rowDeleted();
    }

    /**
     * <p>[概 要] 指定された列を null 値で更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnIndex - 最初の列は 1、2 番目の列は 2、などとする
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public void updateNull(int columnIndex) throws SQLException {
        this.resultSet.updateNull(columnIndex);
    }

    /**
     * <p>[概 要] 指定された列を boolean 値で更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnIndex - 最初の列は 1、2 番目の列は 2、などとする
     * @param x - 新しい列値
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public void updateBoolean(int columnIndex, boolean x) throws SQLException {
        this.resultSet.updateBoolean(columnIndex, x);
    }

    /**
     * <p>[概 要] 指定された列を byte 配列値で更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnIndex - 最初の列は 1、2 番目の列は 2、などとする
     * @param x - 新しい列値
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public void updateByte(int columnIndex, byte x) throws SQLException {
        this.resultSet.updateByte(columnIndex, x);
    }

    /**
     * <p>[概 要] 指定された列を short 値で更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnIndex - 最初の列は 1、2 番目の列は 2、などとする
     * @param x - 新しい列値
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public void updateShort(int columnIndex, short x) throws SQLException {
        this.resultSet.updateShort(columnIndex, x);
    }

    /**
     * <p>[概 要] 指定された列を int 値で更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnIndex - 最初の列は 1、2 番目の列は 2、などとする
     * @param x - 新しい列値
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public void updateInt(int columnIndex, int x) throws SQLException {
        this.resultSet.updateInt(columnIndex, x);
    }

    /**
     * <p>[概 要] 指定された列を long 値で更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnIndex - 最初の列は 1、2 番目の列は 2、などとする
     * @param x - 新しい列値
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public void updateLong(int columnIndex, long x) throws SQLException {
        this.resultSet.updateLong(columnIndex, x);
    }

    /**
     * <p>[概 要] 指定された列を float 値で更新します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnIndex - 最初の列は 1、2 番目の列は 2、などとする
     * @param x - 新しい列値
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public void updateFloat(int columnIndex, float x) throws SQLException {
        this.resultSet.updateFloat(columnIndex, x);
    }

    /**
     * <p>[概 要] 指定された列を double 値で更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnIndex - 最初の列は 1、2 番目の列は 2、などとする
     * @param x - 新しい列値
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public void updateDouble(int columnIndex, double x) throws SQLException {
        this.resultSet.updateDouble(columnIndex, x);
    }

    /**
     * <p>[概 要] 指定された列を java.sql.BigDecimal 値で更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnIndex - 最初の列は 1、2 番目の列は 2、などとする
     * @param x - 新しい列値
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public void updateBigDecimal(int columnIndex, BigDecimal x) throws SQLException {
        this.resultSet.updateBigDecimal(columnIndex, x);
    }

    /**
     * <p>[概 要] 指定された列を String 値で更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnIndex - 最初の列は 1、2 番目の列は 2、などとする
     * @param x - 新しい列値
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public void updateString(int columnIndex, String x) throws SQLException {
        this.resultSet.updateString(columnIndex, x);
    }

    /**
     * <p>[概 要] 指定された列を byte 配列値で更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnIndex - 最初の列は 1、2 番目の列は 2、などとする
     * @param x - 新しい列値
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public void updateBytes(int columnIndex, byte x[]) throws SQLException {
        this.resultSet.updateBytes(columnIndex, x);
    }

    /**
     * <p>[概 要] 指定された列を java.sql.Date 値で更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnIndex - 最初の列は 1、2 番目の列は 2、などとする
     * @param x - 新しい列値
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public void updateDate(int columnIndex, java.sql.Date x) throws SQLException {
        this.resultSet.updateDate(columnIndex, x);
    }

    /**
     * <p>[概 要] 指定された列を java.sql.Time 値で更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnIndex - 最初の列は 1、2 番目の列は 2、などとする
     * @param x - 新しい列値
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public void updateTime(int columnIndex, java.sql.Time x) throws SQLException {
        this.resultSet.updateTime(columnIndex, x);
    }

    /**
     * <p>[概 要] 指定された列を java.sql.Timestamp 値で更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnIndex - 最初の列は 1、2 番目の列は 2、などとする
     * @param x - 新しい列値
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public void updateTimestamp(int columnIndex, java.sql.Timestamp x)
      throws SQLException {
        this.resultSet.updateTimestamp(columnIndex, x);
    }

    /**
     * <p>[概 要] 指定された列を ASCII ストリーム値で更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnIndex - 最初の列は 1、2 番目の列は 2、などとする
     * @param x - 新しい列値
     * @param length - ストリームの長さ
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public void updateAsciiStream(int columnIndex,
               java.io.InputStream x,
               int length) throws SQLException {
        this.resultSet.updateAsciiStream(columnIndex, x, length);
    }

    /**
     * <p>[概 要] 指定された列をバイナリストリーム値で更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnIndex - 最初の列は 1、2 番目の列は 2、などとする
     * @param x - 新しい列値
     * @param length - ストリームの長さ
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public void updateBinaryStream(int columnIndex,
                java.io.InputStream x,
                int length) throws SQLException {
        this.resultSet.updateBinaryStream(columnIndex, x, length);
    }

    /**
     * <p>[概 要] 指定された列を文字ストリーム値で更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnIndex - 最初の列は 1、2 番目の列は 2、などとする
     * @param x - 新しい列値
     * @param length - ストリームの長さ
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public void updateCharacterStream(int columnIndex,
                 java.io.Reader x,
                 int length) throws SQLException {
        this.resultSet.updateCharacterStream(columnIndex, x, length);
    }

    /**
     * <p>[概 要] 指定された列を Object 値で更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnIndex - 最初の列は 1、2 番目の列は 2、などとする
     * @param x - 新しい列値
     * @param scale - java.sql.Types.DECIMAL や java.sql.Types.NUMERIC 型では、
     *         小数点以下の桁数。ほかのすべての型では、この値は無視される
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public void updateObject(int columnIndex, Object x, int scale)
      throws SQLException {
        this.resultSet.updateObject(columnIndex, x, scale);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の java.sql.Timestamp オブジェクトとして取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnIndex - 最初の列は 1、2 番目の列は 2、などとする
     * @param x - 新しい列値
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public void updateObject(int columnIndex, Object x) throws SQLException {
        this.resultSet.updateObject(columnIndex, x);
    }

    /**
     * <p>[概 要] 指定された列を null 値で更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName - 列の名前
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public void updateNull(String columnName) throws SQLException {
        this.resultSet.updateNull(columnName);
    }

    /**
     * <p>[概 要] 指定された列を boolean 値で更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName - 列の名前
     * @param x - 新しい列値
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public void updateBoolean(String columnName, boolean x) throws SQLException {
        this.resultSet.updateBoolean(columnName, x);
    }

    /**
     * <p>[概 要] 指定された列をバイト配列値で更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName - 列の名前
     * @param x - 新しい列値
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public void updateByte(String columnName, byte x) throws SQLException {
        this.resultSet.updateByte(columnName, x);
    }

    /**
     * <p>[概 要] 指定された列を short 値で更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName - 列の名前
     * @param x - 新しい列値
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public void updateShort(String columnName, short x) throws SQLException {
        this.resultSet.updateShort(columnName, x);
    }

    /**
     * <p>[概 要] 指定された列を int 値で更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName - 列の名前
     * @param x - 新しい列値
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public void updateInt(String columnName, int x) throws SQLException {
        this.resultSet.updateInt(columnName, x);
    }

    /**
     * <p>[概 要] 指定された列を long 値で更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName - 列の名前
     * @param x - 新しい列値
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public void updateLong(String columnName, long x) throws SQLException {
        this.resultSet.updateLong(columnName, x);
    }

    /**
     * <p>[概 要] 指定された列を float 値で更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName - 列の名前
     * @param x - 新しい列値
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public void updateFloat(String columnName, float x) throws SQLException {
        this.resultSet.updateFloat(columnName, x);
    }

    /**
     * <p>[概 要] 指定された列を double 値で更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName - 列の名前
     * @param x - 新しい列値
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public void updateDouble(String columnName, double x) throws SQLException {
        this.resultSet.updateDouble(columnName, x);
    }

    /**
     * <p>[概 要] 指定された列を java.math.BigDecimal 値で更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName - 列の名前
     * @param x - 新しい列値
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public void updateBigDecimal(String columnName, BigDecimal x) throws SQLException {
        this.resultSet.updateBigDecimal(columnName, x);
    }

    /**
     * <p>[概 要] 指定された列を String 値で更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName - 列の名前
     * @param x - 新しい列値
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public void updateString(String columnName, String x) throws SQLException {
        this.resultSet.updateString(columnName, x);
    }

    /**
     * <p>[概 要] 指定された列をバイト配列値で更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName - 列の名前
     * @param x - 新しい列値
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public void updateBytes(String columnName, byte x[]) throws SQLException {
        this.resultSet.updateBytes(columnName, x);
    }

    /**
     * <p>[概 要] 指定された列を java.sql.Date 値で更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName - 列の名前
     * @param x - 新しい列値
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public void updateDate(String columnName, java.sql.Date x) throws SQLException {
        this.resultSet.updateDate(columnName, x);
    }

    /**
     * <p>[概 要] 指定された列を java.sql.Time 値で更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName - 列の名前
     * @param x - 新しい列値
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public void updateTime(String columnName, java.sql.Time x) throws SQLException {
        this.resultSet.updateTime(columnName, x);
    }

    /**
     * <p>[概 要] 指定された列を java.sql.Timestamp 値で更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName - 列の名前
     * @param x - 新しい列値
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public void updateTimestamp(String columnName, java.sql.Timestamp x)
      throws SQLException {
        this.resultSet.updateTimestamp(columnName, x);
    }

    /**
     * <p>[概 要] 指定された列を ASCII ストリーム値で更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName - 列の名前
     * @param x - 新しい列値
     * @param length - ストリームの長さ
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public void updateAsciiStream(String columnName,
               java.io.InputStream x,
               int length) throws SQLException {
        this.resultSet.updateAsciiStream(columnName, x, length);
    }

    /**
     * <p>[概 要] 指定された列をバイナリストリーム値で更新します</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName - 列の名前
     * @param x - 新しい列値
     * @param length - ストリームの長さ
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public void updateBinaryStream(String columnName,
                java.io.InputStream x,
                int length) throws SQLException {
        this.resultSet.updateBinaryStream(columnName, x, length);
    }

    /**
     * <p>[概 要] 指定された列を文字ストリーム値で更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName - 列の名前
     * @param reader - 新しい列値を格納する java.io.Reader オブジェクト
     * @param length - ストリームの長さ
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public void updateCharacterStream(String columnName,
                 java.io.Reader reader,
                 int length) throws SQLException {
        this.resultSet.updateCharacterStream(columnName, reader, length);
    }

    /**
     * <p>[概 要] 指定された列を Object 値で更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName - 列の名前
     * @param x - 新しい列値
     * @param scale - java.sql.Types.DECIMAL や java.sql.Types.NUMERIC 型では、
     *         小数点以下の桁数。ほかのすべての型では、この値は無視される
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public void updateObject(String columnName, Object x, int scale)
      throws SQLException {
        this.resultSet.updateObject(columnName, x, scale);
    }

    /**
     * <p>[概 要] 指定された列を Object 値で更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName - 列の名前
     * @param x - 新しい列値
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public void updateObject(String columnName, Object x) throws SQLException {
        this.resultSet.updateObject(columnName, x);
    }

    /**
     * <p>[概 要] 挿入行の内容を、この ResultSet オブジェクトおよびデータベースに挿入します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @exception SQLException データベースアクセスエラーが発生した場合、
     *             カーソルが挿入行にないときにこのメソッドが呼び出された場合、
     *             または挿入行内の null を許さない列の一部に値がない場合
     * @since 1.2
     */
    public void insertRow() throws SQLException {
        this.resultSet.insertRow();
    }

    /**
     * <p>[概 要] 基になるデータベースを、この ResultSet オブジェクトの現在の行の新しい内容に更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @exception SQLException データベースアクセスエラーが発生した場合、
     *             またはカーソルが挿入行にあるときにこのメソッドが呼び出された場合
     * @since 1.2
     */
    public void updateRow() throws SQLException {
        this.resultSet.updateRow();
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトおよび基になるデータベースから、現在の行を削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @exception SQLException データベースアクセスエラーが発生した場合、
     *             またはカーソルが挿入行にあるときにこのメソッドが呼び出された場合
     * @since 1.2
     */
    public void deleteRow() throws SQLException {
        this.resultSet.deleteRow();
    }

    /**
     * <p>[概 要] 現在の行をデータベース内の最新の値で再表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @exception SQLException データベースアクセスエラーが発生した場合、
     *             またはカーソルが挿入行にあるときにこのメソッドが呼び出された場合
     * @since 1.2
     */
    public void refreshRow() throws SQLException {
        this.resultSet.refreshRow();
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在の行に対して行った更新を取り消します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @exception SQLException データベースアクセスエラーが発生した場合、
     *             またはカーソルが挿入行にあるときにこのメソッドが呼び出された場合
     * @since 1.2
     */
    public void cancelRowUpdates() throws SQLException {
        this.resultSet.cancelRowUpdates();
    }

    /**
     * <p>[概 要] カーソルを挿入行に移動します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @exception SQLException データベースアクセスエラーが発生した場合、
     *                          または結果セットが更新可能でない場合
     * @since 1.2
     */
    public void moveToInsertRow() throws SQLException {
        this.resultSet.moveToInsertRow();
    }

    /**
     * <p>[概 要] カーソルを、記憶されているカーソル位置 (通常は現在の行) に移動します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @exception SQLException データベースアクセスエラーが発生した場合、
     *                          または結果セットが更新可能でない場合
     * @since 1.2
     */
    public void moveToCurrentRow() throws SQLException {
        this.resultSet.moveToCurrentRow();
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトを生成した Statement オブジェクトを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return この ResultSet オブジェクトを生成した Statment オブジェクト。
     *          結果セットが別の方法で生成された場合は nul
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public Statement getStatement() throws SQLException {
        return this.resultSet.getStatement();
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の Object として取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param i 最初の列は 1、2 番目の列は 2、などとする
     * @param map SQL 型名から Java プログラミング言語のクラスへのマッピングが格納されている
     *            java.util.Map オブジェクト
     * @return SQL 値を表す Java プログラミング言語の Object
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public Object getObject(int i, java.util.Map map) throws SQLException {
        return this.resultSet.getObject(i, map);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の Ref オブジェクトとして取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param i 最初の列は 1、2 番目の列は 2、などとする
     * @return SQL REF 値を表す Ref オブジェクト
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public Ref getRef(int i) throws SQLException {
        return this.resultSet.getRef(i);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の Blob オブジェクトとして取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param i 最初の列は 1、2 番目の列は 2、などとする
     * @return 指定された列の SQL BLOB 値を表す Blob オブジェクト
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public Blob getBlob(int i) throws SQLException {
        return this.resultSet.getBlob(i);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の Clob オブジェクトとして取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param i 最初の列は 1、2 番目の列は 2、などとする
     * @return 指定された列の SQL CLOB 値を表す Clob オブジェクト
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public Clob getClob(int i) throws SQLException {
        return this.resultSet.getClob(i);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の Array オブジェクトとして取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param i 最初の列は 1、2 番目の列は 2、などとする
     * @return 指定された列の SQL ARRAY 値を表す Array オブジェクト
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public Array getArray(int i) throws SQLException {
        return this.resultSet.getArray(i);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の Object として取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param colName 値の取り出し元の列の名前
     * @param map SQL 型名から Java プログラミング言語のクラスへのマッピングが格納されている
     *             java.util.Map オブジェクト
     * @return 指定された列の SQL 値を表す Object
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public Object getObject(String colName, java.util.Map map) throws SQLException {
        return this.resultSet.getObject(colName, map);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の Ref オブジェクトとして取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param colName 列名
     * @return 指定された列の SQL REF 値を表す Ref オブジェクト
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public Ref getRef(String colName) throws SQLException {
        return this.resultSet.getRef(colName);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の Blob オブジェクトとして取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param colName 値の取り出し元の列の名前
     * @return 指定された列の SQL BLOB 値を表す Blob オブジェクト
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public Blob getBlob(String colName) throws SQLException {
        return this.resultSet.getBlob(colName);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の Clob オブジェクトとして取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param colName 値の取り出し元の列の名前
     * @return 指定された列の SQL CLOB 値を表す Clob オブジェクト
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public Clob getClob(String colName) throws SQLException {
        return this.resultSet.getClob(colName);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の Array オブジェクトとして取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param colName 値の取り出し元の列の名前
     * @return 指定された列の SQL ARRAY 値を表す Array オブジェクト
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public Array getArray(String colName) throws SQLException {
        return this.resultSet.getArray(colName);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の java.sql.Date オブジェクトとして取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnIndex - 最初の列は 1、2 番目の列は 2、などとする
     * @param cal 日付を作成するのに使う java.util.Calendar オブジェクト
     * @return java.sql.Date オブジェクトとして表された列の値。値が SQL NULL の場合、
     *                        返される値は Java プログラミング言語の null
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public java.sql.Date getDate(int columnIndex, Calendar cal) throws SQLException {
        return this.resultSet.getDate(columnIndex, cal);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の java.sql.Date オブジェクトとして取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName 列の SQL 名 from which to retrieve the value
     * @param cal 日付を作成するのに使う java.util.Calendar オブジェクト
     * @return java.sql.Date オブジェクトとして表された列の値。値が SQL NULL の場合、
     *                        返される値は Java プログラミング言語の null
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public java.sql.Date getDate(String columnName, Calendar cal) throws SQLException {
        return this.resultSet.getDate(columnName, cal);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の java.sql.Time オブジェクトとして取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnIndex - 最初の列は 1、2 番目の列は 2、などとする
     * @param cal 時刻を作成するのに使う java.util.Calendar オブジェクト
     * @return java.sql.Time オブジェクトとして表された列の値。値が SQL NULL の場合、
     *                        返される値は Java プログラミング言語の null
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public java.sql.Time getTime(int columnIndex, Calendar cal) throws SQLException {
        return this.resultSet.getTime(columnIndex, cal);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の java.sql.Time オブジェクトとして取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName 列の SQL 名
     * @param cal 時刻を作成するのに使う java.util.Calendar オブジェクト
     * @return java.sql.Time オブジェクトとして表された列の値。値が SQL NULL の場合、
     *                        返される値は Java プログラミング言語の null
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public java.sql.Time getTime(String columnName, Calendar cal) throws SQLException {
        return this.resultSet.getTime(columnName, cal);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の java.sql.Timestamp オブジェクトとして取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnIndex - 最初の列は 1、2 番目の列は 2、などとする
     * @param cal タイムスタンプを作成するのに使う java.util.Calendar オブジェクト
     * @return java.sql.Timestamp オブジェクトとして表された列の値。値が SQL NULL の場合、
     *                             返される値は Java プログラミング言語の null
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public java.sql.Timestamp getTimestamp(int columnIndex, Calendar cal)
      throws SQLException {
        return this.resultSet.getTimestamp(columnIndex, cal);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の java.sql.Timestamp オブジェクトとして取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName 列の SQL 名
     * @param cal 日付を作成するのに使う java.util.Calendar オブジェクト
     * @return java.sql.Timestamp オブジェクトとして表された列の値。値が SQL NULL の場合、
     *                             返される値は Java プログラミング言語の null
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.2
     */
    public java.sql.Timestamp getTimestamp(String columnName, Calendar cal)
      throws SQLException {
        return this.resultSet.getTimestamp(columnName, cal);
    }

    /**
     * Connection.commit メソッドが呼び出されたときに ResultSet オブジェクトがクローズされないことを示す定数です。
     * @since 1.4
     */
    int HOLD_CURSORS_OVER_COMMIT = 1;

    /**
     * Connection.commit メソッドが呼び出されたときに ResultSet オブジェクトがクローズされることを示す定数です。
     * @since 1.4
     */
    int CLOSE_CURSORS_AT_COMMIT = 2;

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の java.net.URL オブジェクトとして取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnIndex the index of the column 1 is the first, 2 is the second,...
     * @return java.net.URL オブジェクトとして表された列の値。値が SQL NULL の場合、
     *                       返される値は Java プログラミング言語の null
    * @exception SQLException データベースアクセスエラーが発生した場合、または URL が無効の場合
     * @since 1.4
     */
    public java.net.URL getURL(int columnIndex) throws SQLException {
        return this.resultSet.getURL(columnIndex);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の java.net.URL オブジェクトとして取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName 列の SQL 名
     * @return java.net.URL オブジェクトとして表された列の値。値が SQL NULL の場合、
     *                       返される値は Java プログラミング言語の null
     * @exception SQLException データベースアクセスエラーが発生した場合、または URL が無効の場合
     * @since 1.4
     */
    public java.net.URL getURL(String columnName) throws SQLException {
        return this.resultSet.getURL(columnName);
    }

    /**
     * <p>[概 要] 指定された列を java.sql.Ref 値で更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnIndex - 最初の列は 1、2 番目の列は 2、などとする
     * @param x - 新しい列値
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.4
     */
    public void updateRef(int columnIndex, java.sql.Ref x) throws SQLException {
        this.resultSet.updateRef(columnIndex, x);
    }

    /**
     * <p>[概 要] 指定された列を java.sql.Ref 値で更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName - 列の名前
     * @param x - 新しい列値
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.4
     */
    public void updateRef(String columnName, java.sql.Ref x) throws SQLException {
        this.resultSet.updateRef(columnName, x);
    }

    /**
     * <p>[概 要] 指定された列を java.sql.Blob 値で更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnIndex - 最初の列は 1、2 番目の列は 2、などとする
     * @param x - 新しい列値
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.4
     */
    public void updateBlob(int columnIndex, java.sql.Blob x) throws SQLException {
        this.resultSet.updateBlob(columnIndex, x);
    }

    /**
     * <p>[概 要] 指定された列を java.sql.Blob 値で更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName - 列の名前
     * @param x - 新しい列値
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.4
     */
    public void updateBlob(String columnName, java.sql.Blob x) throws SQLException {
        this.resultSet.updateBlob(columnName, x);
    }

    /**
     * <p>[概 要] 指定された列を java.sql.Clob 値で更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnIndex - 最初の列は 1、2 番目の列は 2、などとする
     * @param x - 新しい列値
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.4
     */
    public void updateClob(int columnIndex, java.sql.Clob x) throws SQLException {
        this.resultSet.updateClob(columnIndex, x);
    }

    /**
     * <p>[概 要] 指定された列を java.sql.Clob 値で更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName - 列の名前
     * @param x - 新しい列値
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.4
     */
    public void updateClob(String columnName, java.sql.Clob x) throws SQLException {
        this.resultSet.updateClob(columnName, x);
    }

    /**
     * <p>[概 要] 指定された列を java.sql.Array 値で更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnIndex - 最初の列は 1、2 番目の列は 2、などとする
     * @param x - 新しい列値
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.4
     */
    public void updateArray(int columnIndex, java.sql.Array x) throws SQLException {
        this.resultSet.updateArray(columnIndex, x);
    }

    /**
     * <p>[概 要] 指定された列を java.sql.Array 値で更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName - 列の名前
     * @param x - 新しい列値
     * @exception SQLException データベースアクセスエラーが発生した場合
     * @since 1.4
     */
    public void updateArray(String columnName, java.sql.Array x) throws SQLException {
        this.resultSet.updateArray(columnName, x);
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
     * @param columnIndex 未使用
     * @return null
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public RowId getRowId(int columnIndex) throws SQLException {
        return null;
    }

    /**
     * <p>[概 要] 継承された抽象メソッドを実装します。</p>
     * <p>[詳 細] ポーティングにより追加した抽象メソッドであり、
     *            このメソッドを使用している箇所はありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/3/28 II-V1-4 追加</p>
     * @param columnLabel 未使用
     * @return null
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public RowId getRowId(String columnLabel) throws SQLException {
        return null;
    }

    /**
     * <p>[概 要] 継承された抽象メソッドを実装します。</p>
     * <p>[詳 細] ポーティングにより追加した抽象メソッドであり、
     *            このメソッドを使用している箇所はありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/3/28 II-V1-4 追加</p>
     * @param columnIndex 未使用
     * @param x 未使用
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void updateRowId(int columnIndex, RowId x) throws SQLException {

        // 抽象メソッドを実装するのみとし、
        // メソッド内への処理の実装はしない。
    }

    /**
     * <p>[概 要] 継承された抽象メソッドを実装します。</p>
     * <p>[詳 細] ポーティングにより追加した抽象メソッドであり、
     *            このメソッドを使用している箇所はありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/3/28 II-V1-4 追加</p>
     * @param columnLabel 未使用
     * @param x 未使用
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void updateRowId(String columnLabel, RowId x) throws SQLException {

        // 抽象メソッドを実装するのみとし、
        // メソッド内への処理の実装はしない。
    }

    /**
     * <p>[概 要] 継承された抽象メソッドを実装します。</p>
     * <p>[詳 細] ポーティングにより追加した抽象メソッドであり、
     *            このメソッドを使用している箇所はありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/3/28 II-V1-4 追加</p>
     * @return 0
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public int getHoldability() throws SQLException {
        return 0;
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
     * @param columnIndex 未使用
     * @param nString 未使用
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void updateNString(int columnIndex, String nString)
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
     * @param columnLabel 未使用
     * @param nString 未使用
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void updateNString(String columnLabel, String nString)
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
     * @param columnIndex 未使用
     * @param nClob 未使用
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void updateNClob(int columnIndex, NClob nClob) throws SQLException {

        // 抽象メソッドを実装するのみとし、
        // メソッド内への処理の実装はしない。
    }

    /**
     * <p>[概 要] 継承された抽象メソッドを実装します。</p>
     * <p>[詳 細] ポーティングにより追加した抽象メソッドであり、
     *            このメソッドを使用している箇所はありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/3/28 II-V1-4 追加</p>
     * @param columnLabel 未使用
     * @param nClob 未使用
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void updateNClob(String columnLabel, NClob nClob)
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
     * @param columnIndex 未使用
     * @return null
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public NClob getNClob(int columnIndex) throws SQLException {
        return null;
    }

    /**
     * <p>[概 要] 継承された抽象メソッドを実装します。</p>
     * <p>[詳 細] ポーティングにより追加した抽象メソッドであり、
     *            このメソッドを使用している箇所はありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/3/28 II-V1-4 追加</p>
     * @param columnLabel 未使用
     * @return null
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public NClob getNClob(String columnLabel) throws SQLException {
        return null;
    }

    /**
     * <p>[概 要] 継承された抽象メソッドを実装します。</p>
     * <p>[詳 細] ポーティングにより追加した抽象メソッドであり、
     *            このメソッドを使用している箇所はありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/3/28 II-V1-4 追加</p>
     * @param columnIndex 未使用
     * @return null
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public SQLXML getSQLXML(int columnIndex) throws SQLException {
        return null;
    }

    /**
     * <p>[概 要] 継承された抽象メソッドを実装します。</p>
     * <p>[詳 細] ポーティングにより追加した抽象メソッドであり、
     *            このメソッドを使用している箇所はありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/3/28 II-V1-4 追加</p>
     * @param columnLabel 未使用
     * @return null
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public SQLXML getSQLXML(String columnLabel) throws SQLException {
        return null;
    }

    /**
     * <p>[概 要] 継承された抽象メソッドを実装します。</p>
     * <p>[詳 細] ポーティングにより追加した抽象メソッドであり、
     *            このメソッドを使用している箇所はありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/3/28 II-V1-4 追加</p>
     * @param columnIndex 未使用
     * @param xmlObject 未使用
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void updateSQLXML(int columnIndex, SQLXML xmlObject)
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
     * @param columnLabel 未使用
     * @param xmlObject 未使用
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void updateSQLXML(String columnLabel, SQLXML xmlObject)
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
     * @param columnIndex 未使用
     * @return null
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public String getNString(int columnIndex) throws SQLException {
        return null;
    }

    /**
     * <p>[概 要] 継承された抽象メソッドを実装します。</p>
     * <p>[詳 細] ポーティングにより追加した抽象メソッドであり、
     *            このメソッドを使用している箇所はありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/3/28 II-V1-4 追加</p>
     * @param columnLabel 未使用
     * @return null
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public String getNString(String columnLabel) throws SQLException {
        return null;
    }

    /**
     * <p>[概 要] 継承された抽象メソッドを実装します。</p>
     * <p>[詳 細] ポーティングにより追加した抽象メソッドであり、
     *            このメソッドを使用している箇所はありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/3/28 II-V1-4 追加</p>
     * @param columnIndex 未使用
     * @return null
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public Reader getNCharacterStream(int columnIndex) throws SQLException {
        return null;
    }

    /**
     * <p>[概 要] 継承された抽象メソッドを実装します。</p>
     * <p>[詳 細] ポーティングにより追加した抽象メソッドであり、
     *            このメソッドを使用している箇所はありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/3/28 II-V1-4 追加</p>
     * @param columnLabel 未使用
     * @return null
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public Reader getNCharacterStream(String columnLabel) throws SQLException {
        return null;
    }

    /**
     * <p>[概 要] 継承された抽象メソッドを実装します。</p>
     * <p>[詳 細] ポーティングにより追加した抽象メソッドであり、
     *            このメソッドを使用している箇所はありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/3/28 II-V1-4 追加</p>
     * @param columnIndex 未使用
     * @param x 未使用
     * @param length 未使用
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void updateNCharacterStream(int columnIndex, Reader x, long length)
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
     * @param columnLabel 未使用
     * @param reader 未使用
     * @param length 未使用
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void updateNCharacterStream(String columnLabel, Reader reader,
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
     * @param columnIndex 未使用
     * @param x 未使用
     * @param length 未使用
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void updateAsciiStream(int columnIndex, InputStream x, long length)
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
     * @param columnIndex 未使用
     * @param x 未使用
     * @param length 未使用
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void updateBinaryStream(int columnIndex, InputStream x, long length)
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
     * @param columnIndex 未使用
     * @param x 未使用
     * @param length 未使用
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void updateCharacterStream(int columnIndex, Reader x, long length)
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
     * @param columnLabel 未使用
     * @param x 未使用
     * @param length 未使用
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void updateAsciiStream(String columnLabel, InputStream x, long length)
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
     * @param columnLabel 未使用
     * @param x 未使用
     * @param length 未使用
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void updateBinaryStream(String columnLabel, InputStream x,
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
     * @param columnLabel 未使用
     * @param reader 未使用
     * @param length 未使用
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void updateCharacterStream(String columnLabel, Reader reader,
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
     * @param columnIndex 未使用
     * @param inputStream 未使用
     * @param length 未使用
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void updateBlob(int columnIndex, InputStream inputStream, long length)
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
     * @param columnLabel 未使用
     * @param inputStream 未使用
     * @param length 未使用
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void updateBlob(String columnLabel, InputStream inputStream,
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
     * @param columnIndex 未使用
     * @param reader 未使用
     * @param length 未使用
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void updateClob(int columnIndex, Reader reader, long length)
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
     * @param columnLabel 未使用
     * @param reader 未使用
     * @param length 未使用
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void updateClob(String columnLabel, Reader reader, long length)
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
     * @param columnIndex 未使用
     * @param reader 未使用
     * @param length 未使用
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void updateNClob(int columnIndex, Reader reader, long length)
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
     * @param columnLabel 未使用
     * @param reader 未使用
     * @param length 未使用
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void updateNClob(String columnLabel, Reader reader, long length)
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
     * @param columnIndex 未使用
     * @param x 未使用
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void updateNCharacterStream(int columnIndex, Reader x)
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
     * @param columnLabel 未使用
     * @param reader 未使用
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void updateNCharacterStream(String columnLabel, Reader reader)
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
     * @param columnIndex 未使用
     * @param x 未使用
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void updateAsciiStream(int columnIndex, InputStream x)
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
     * @param columnIndex 未使用
     * @param x 未使用
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void updateBinaryStream(int columnIndex, InputStream x)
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
     * @param columnIndex 未使用
     * @param x 未使用
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void updateCharacterStream(int columnIndex, Reader x)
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
     * @param columnLabel 未使用
     * @param x 未使用
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void updateAsciiStream(String columnLabel, InputStream x)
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
     * @param columnLabel 未使用
     * @param x 未使用
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void updateBinaryStream(String columnLabel, InputStream x)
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
     * @param columnLabel 未使用
     * @param reader 未使用
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void updateCharacterStream(String columnLabel, Reader reader)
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
     * @param columnIndex 未使用
     * @param inputStream 未使用
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void updateBlob(int columnIndex, InputStream inputStream)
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
     * @param columnLabel 未使用
     * @param inputStream 未使用
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void updateBlob(String columnLabel, InputStream inputStream)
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
     * @param columnIndex 未使用
     * @param reader 未使用
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void updateClob(int columnIndex, Reader reader) throws SQLException {

        // 抽象メソッドを実装するのみとし、
        // メソッド内への処理の実装はしない。
    }

    /**
     * <p>[概 要] 継承された抽象メソッドを実装します。</p>
     * <p>[詳 細] ポーティングにより追加した抽象メソッドであり、
     *            このメソッドを使用している箇所はありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/3/28 II-V1-4 追加</p>
     * @param columnLabel 未使用
     * @param reader 未使用
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void updateClob(String columnLabel, Reader reader)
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
     * @param columnIndex 未使用
     * @param reader 未使用
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void updateNClob(int columnIndex, Reader reader) throws SQLException {

        // 抽象メソッドを実装するのみとし、
        // メソッド内への処理の実装はしない。
    }

    /**
     * <p>[概 要] 継承された抽象メソッドを実装します。</p>
     * <p>[詳 細] ポーティングにより追加した抽象メソッドであり、
     *            このメソッドを使用している箇所はありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/3/28 II-V1-4 追加</p>
     * @param columnLabel 未使用
     * @param reader 未使用
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public void updateNClob(String columnLabel, Reader reader)
            throws SQLException {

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
    public Object getObject(int columnIndex, Class type) throws SQLException {
        // 抽象メソッドを実装するのみとし、
        // メソッド内への処理の実装はしない。
        return null;
    }

    /**
     * <p>[概 要] 継承された抽象メソッドを実装します。</p>
     * <p>[詳 細] ポーティングにより追加した抽象メソッドであり、
     *            このメソッドを使用している箇所はありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/5/12 III-V1-4 追加</p>
     * @exception SQLException データベースアクセスエラーが発生した場合
     */
    public Object getObject(String columnLabel, Class type) throws SQLException {
        // 抽象メソッドを実装するのみとし、
        // メソッド内への処理の実装はしない。
        return null;
    }


}

/*
 * $Log: DBResultSetJdk14.java,v $
 * Revision 1.4  2017/06/30 02:01:54  y-tuchiya
 * III-V1-5-1 サイト切替切戻機能 コーディング完了(ログ追加完了)
 *
 */
