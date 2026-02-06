package jp.co.ntt_f.ops.common.util.db;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] ResultSetのラップしたクラスです。</p>
 * <p>[詳 細] プリミティブ型からラッパークラスへ変換するメソットと
 *            プリミティブ型から取得した値が、ＮＵＬＬの場合、NullValueConstantクラスの
 *            論理的ＮＵＬＬ値に変換するメソットを実装します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 */
public final class ResultSetWrap {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ResultSetWrap.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ＳＱＬ実行結果です。
     */
    private ResultSet rs;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private ResultSetWrap() {
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRs ＳＱＬ実行結果
     */
    public ResultSetWrap(ResultSet newRs) {
        rs = newRs;
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の short として取得します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName     列の SQL 名
     * @return 結果          列値。値が SQL NULL の場合、返される値は 0
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public short getShort(String columnName) throws SQLException {
        return rs.getShort(columnName);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の int として取得します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName     列の SQL 名
     * @return 結果          列値。値が SQL NULL の場合、返される値は 0
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public int getInt(String columnName) throws SQLException {
        return rs.getInt(columnName);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の long として取得します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName     列の SQL 名
     * @return 結果          列値。値が SQL NULL の場合、返される値は 0
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public long getLong(String columnName) throws SQLException {
        return rs.getLong(columnName);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の byte として取得します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName     列の SQL 名
     * @return 結果          列値。値が SQL NULL の場合、返される値は 0
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public byte getByte(String columnName) throws SQLException {
        return rs.getByte(columnName);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の java.math.BigDecimal として取得します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName     列の SQL 名
     * @return 結果          列値。値が SQL NULL の場合、返される値は NULL
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public BigDecimal getBigDecimal(String columnName) throws SQLException {
        return rs.getBigDecimal(columnName);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の String として取得します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName     列の SQL 名
     * @return 結果          列値。値が SQL NULL の場合、返される値は NULL
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public String getString(String columnName) throws SQLException {
        return rs.getString(columnName);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の java.sql.Date として取得します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName     列の SQL 名
     * @return 結果          列値。値が SQL NULL の場合、返される値は NULL
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public Date getDate(String columnName) throws SQLException {
        return rs.getDate(columnName);
    }

    /**
     * <p>[概 要]この ResultSet オブジェクトの現在行にある指定された列の値を、
     *           Java プログラミング言語の java.sql.Timestamp オブジェクトとして取得します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName     列の SQL 名
     * @return 結果          列値。値が SQL NULL の場合、返される値は NULL
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public Timestamp getTimestamp(String columnName) throws SQLException {
        return rs.getTimestamp(columnName);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の short として取得します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName     列の SQL 名
     * @return 結果          列値。値が SQL NULL の場合、返される値は NullValueConstants.SHORT_NULL
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public short getShortNull(String columnName) throws SQLException {

        short data = getShort(columnName);

        if (rs.wasNull()) {
            return NullValueConstants.SHORT_NULL;
        }
        return data;
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の Int として取得します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName     列の SQL 名
     * @return 結果          列値。値が SQL NULL の場合、返される値は NullValueConstants.INT_NULL
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public int getIntNull(String columnName) throws SQLException {

        int data = getInt(columnName);

        if (rs.wasNull()) {
            return NullValueConstants.INT_NULL;
        }
        return data;
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の long として取得します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName     列の SQL 名
     * @return 結果          列値。値が SQL NULL の場合、返される値は NullValueConstants.LONG_NULL
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public long getLongNull(String columnName) throws SQLException {

        long data = getLong(columnName);

        if (rs.wasNull()) {
            return NullValueConstants.LONG_NULL;
        }
        return data;
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の byte として取得します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName     列の SQL 名
     * @return 結果          列値。値が SQL NULL の場合、返される値は NullValueConstants.BYTE_NULL
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public byte getByteNull(String columnName) throws SQLException {

        byte data = getByte(columnName);

        if (rs.wasNull()) {
            return NullValueConstants.BYTE_NULL;
        }
        return data;
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の Shortクラス として取得します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName     列の SQL 名
     * @return 結果          列値。値が SQL NULL の場合、返される値は NULL
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public Short getShortClass(String columnName) throws SQLException {

        short data = getShort(columnName);

        if (rs.wasNull()) {
            return null;
        }
        return new Short(data);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の Integerクラス として取得します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName     列の SQL 名
     * @return 結果          列値。値が SQL NULL の場合、返される値は NULL
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public Integer getIntegerClass(String columnName) throws SQLException {

        int data = getInt(columnName);

        if (rs.wasNull()) {
            return null;
        }
        return new Integer(data);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の Longクラス として取得します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName     列の SQL 名
     * @return 結果          列値。値が SQL NULL の場合、返される値は NULL
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public Long getLongClass(String columnName) throws SQLException {

        long data = getLong(columnName);

        if (rs.wasNull()) {
            return null;
        }
        return new Long(data);
    }

    /**
     * <p>[概 要] この ResultSet オブジェクトの現在行にある指定された列の値を、
     *            Java プログラミング言語の Byteクラス として取得します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName     列の SQL 名
     * @return 結果          列値。値が SQL NULL の場合、返される値は NULL
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public Byte getByteClass(String columnName) throws SQLException {

        byte data = getByte(columnName);

        if (rs.wasNull()) {
            return null;
        }
        return new Byte(data);
    }

    /**
     * <p>[概 要] ResultSet.next メソットを実行します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新しい現在の行が有効な場合は true、それ以上行がない場合は false
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public boolean next() throws SQLException {

        return rs.next();
    }
}


/*
 * $Log: ResultSetWrap.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
