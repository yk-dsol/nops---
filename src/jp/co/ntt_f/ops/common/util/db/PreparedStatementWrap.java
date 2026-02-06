package jp.co.ntt_f.ops.common.util.db;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.sql.Types;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] PreparedStatementのラップしたクラスです。</p>
 * <p>[詳 細] ラッパークラスからプリミティブ型へ変換するメソッドと
 *            プリミティブ型から取得した値が、NullValueConstantクラスの
 *            論理的ＮＵＬＬ値の場合、ＮＵＬＬに変換するメソッドを実装します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伴 宏瑛
 */
public final class PreparedStatementWrap {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PreparedStatementWrap.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * プリペアド・ステートメントです。
     */
    private PreparedStatement ps;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] デフォルトコンストラクタでのインスタンス生成は禁止です。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private PreparedStatementWrap() {
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPs プリペアド・ステートメント
     */
    public PreparedStatementWrap(PreparedStatement newPs) {
        ps = newPs;
    }

    /**
     * <p>[概 要] 指定されたパラメータを指定された Java の short 値に設定します。
     *            データベースに送るときに、ドライバはこれを SQL SMALLINT 値に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parameterIndex 最初のパラメータは 1、2 番目のパラメータは 2、などとする
     * @param x パラメータ値
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @see java.sql.PreparedStatement#setShort(int, short)
     */
    public void setShort(int parameterIndex, short x) throws SQLException {
        ps.setShort(parameterIndex, x);
    }

    /**
     * <p>[概 要] 指定されたパラメータを指定された Java の int 値に設定します。
     *            データベースに送るときに、ドライバはこれを SQL INTEGER 値に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parameterIndex 最初のパラメータは 1、2 番目のパラメータは 2、などとする
     * @param x パラメータ値
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @see java.sql.PreparedStatement#setInt(int, int)
     */
    public void setInt(int parameterIndex, int x) throws SQLException {
        ps.setInt(parameterIndex, x);
    }

    /**
     * <p>[概 要] 指定されたパラメータを指定された Java の long 値に設定します。
     *            データベースに送るときに、ドライバはこれを SQL BIGINT 値に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parameterIndex 最初のパラメータは 1、2 番目のパラメータは 2、などとする
     * @param x パラメータ値
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @see java.sql.PreparedStatement#setLong(int, long)
     */
    public void setLong(int parameterIndex, long x) throws SQLException {
        ps.setLong(parameterIndex, x);
    }

    /**
     * <p>[概 要] 指定されたパラメータを指定された Java の byte 値に設定します。
     *            データベースに送るときに、ドライバはこれを SQL TINYINT 値に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parameterIndex 最初のパラメータは 1、2 番目のパラメータは 2、などとする
     * @param x パラメータ値
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @see java.sql.PreparedStatement#setByte(int, byte)
     */
    public void setByte(int parameterIndex, byte x) throws SQLException {
        ps.setByte(parameterIndex, x);
    }

    /**
     * <p>[概 要] 指定されたパラメータを指定された Java の short 値に設定します。
     *            データベースに送るときに、ドライバはこれを SQL SMALLINT 値に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parameterIndex 最初のパラメータは 1、2 番目のパラメータは 2、などとする
     * @param x パラメータ値(値が NullValueConstants.SHORT_NULL と同値ならnullを設定)
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @see java.sql.PreparedStatement#setShort(int, short)
     */
    public void setShortNull(int parameterIndex, short x) throws SQLException {
        if (x == NullValueConstants.SHORT_NULL) {
            ps.setNull(parameterIndex, Types.SMALLINT);
            return;
        }
        ps.setShort(parameterIndex, x);
    }

    /**
     * <p>[概 要] 指定されたパラメータを指定された Java の int 値に設定します。
     *            データベースに送るときに、ドライバはこれを SQL INTEGER 値に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parameterIndex 最初のパラメータは 1、2 番目のパラメータは 2、などとする
     * @param x パラメータ値(値が NullValueConstants.INT_NULL と同値ならnullを設定)
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @see java.sql.PreparedStatement#setInt(int, int)
     */
    public void setIntNull(int parameterIndex, int x) throws SQLException {
        if (x == NullValueConstants.INT_NULL) {
            ps.setNull(parameterIndex, Types.INTEGER);
            return;
        }
        ps.setInt(parameterIndex, x);
    }

    /**
     * <p>[概 要] 指定されたパラメータを指定された Java の long 値に設定します。
     *            データベースに送るときに、ドライバはこれを SQL BIGINT 値に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parameterIndex 最初のパラメータは 1、2 番目のパラメータは 2、などとする
     * @param x パラメータ値(値が NullValueConstants.LONG_NULL と同値ならnullを設定)
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @see java.sql.PreparedStatement#setLong(int, long)
     */
    public void setLongNull(int parameterIndex, long x) throws SQLException {
        if (x == NullValueConstants.LONG_NULL) {
            ps.setNull(parameterIndex, Types.BIGINT);
            return;
        }
        ps.setLong(parameterIndex, x);
    }

    /**
     * <p>[概 要] 指定されたパラメータを指定された Java の byte 値に設定します。
     *            データベースに送るときに、ドライバはこれを SQL TINYINT 値に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parameterIndex 最初のパラメータは 1、2 番目のパラメータは 2、などとする
     * @param x パラメータ値(値が NullValueConstants.BYTE_NULL と同値ならnullを設定)
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @see java.sql.PreparedStatement#setByte(int, byte)
     */
    public void setByteNull(int parameterIndex, byte x) throws SQLException {
        if (x == NullValueConstants.BYTE_NULL) {
            ps.setNull(parameterIndex, Types.TINYINT);
            return;
        }
        ps.setByte(parameterIndex, x);
    }

    /**
     * <p>[概 要] 指定されたパラメータを指定された java.lang.Short 値に設定します。
     *            データベースに送るときに、ドライバはこれを SQL SMALLINT 値に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parameterIndex 最初のパラメータは 1、2 番目のパラメータは 2、などとする
     * @param x パラメータ値
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @see java.sql.PreparedStatement#setShort(int, short)
     */
    public void setShortClass(int parameterIndex, Short x) throws SQLException {
        if (x == null) {
            ps.setNull(parameterIndex, Types.SMALLINT);
            return;
        }
        ps.setShort(parameterIndex, x.shortValue());
    }

    /**
     * <p>[概 要] 指定されたパラメータを指定された java.lang.Integer 値に設定します。
     *            データベースに送るときに、ドライバはこれを SQL INTEGER 値に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parameterIndex 最初のパラメータは 1、2 番目のパラメータは 2、などとする
     * @param x パラメータ値
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @see java.sql.PreparedStatement#setInt(int, int)
     */
    public void setIntegerClass(int parameterIndex, Integer x) throws SQLException {
        if (x == null) {
            ps.setNull(parameterIndex, Types.INTEGER);
            return;
        }
        ps.setInt(parameterIndex, x.intValue());
    }

    /**
     * <p>[概 要] 指定されたパラメータを指定された java.lang.Long 値に設定します。
     *            データベースに送るときに、ドライバはこれを SQL BIGINT 値に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parameterIndex 最初のパラメータは 1、2 番目のパラメータは 2、などとする
     * @param x パラメータ値
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @see java.sql.PreparedStatement#setLong(int, long)
     */
    public void setLongClass(int parameterIndex, Long x) throws SQLException {
        if (x == null) {
            ps.setNull(parameterIndex, Types.BIGINT);
            return;
        }
        ps.setLong(parameterIndex, x.longValue());
    }

    /**
     * <p>[概 要] 指定されたパラメータを指定された java.lang.Byte 値に設定します。
     *            データベースに送るときに、ドライバはこれを SQL TINYINT 値に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parameterIndex 最初のパラメータは 1、2 番目のパラメータは 2、などとする
     * @param x パラメータ値
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @see java.sql.PreparedStatement#setByte(int, byte)
     */
    public void setByteClass(int parameterIndex, Byte x) throws SQLException {
        if (x == null) {
            ps.setNull(parameterIndex, Types.TINYINT);
            return;
        }
        ps.setByte(parameterIndex, x.byteValue());
    }

    /**
     * <p>[概 要] 指定されたパラメータを指定された java.math.BigDecimal 値に設定します。
     *            データベースに送るときに、ドライバはこれを SQL NUMERIC 値に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parameterIndex 最初のパラメータは 1、2 番目のパラメータは 2、などとする
     * @param x パラメータ値
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @see java.sql.PreparedStatement#setBigDecimal(int, java.math.BigDecimal)
     */
    public void setBigDecimal(int parameterIndex, BigDecimal x) throws SQLException {
        ps.setBigDecimal(parameterIndex, x);
    }

    /**
     * <p>[概 要] 指定されたパラメータを指定された Java の String 値に設定します。
     *            データベースに送るときに、ドライバはこれを SQL VARCHAR または LONGVARCHAR 値
     *            (ドライバの VARCHAR 値に関する制限に関する引数のサイズに依存) に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parameterIndex 最初のパラメータは 1、2 番目のパラメータは 2、などとする
     * @param x パラメータ値
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @see java.sql.PreparedStatement#setString(int, java.lang.String)
     */
    public void setString(int parameterIndex, String x) throws SQLException {
        ps.setString(parameterIndex, x);
    }

    /**
     * <p>[概 要] 指定されたパラメータを指定された java.sql.Date 値に設定します。
     *            データベースに送るときに、ドライバはこれを SQL DATE 値に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parameterIndex 最初のパラメータは 1、2 番目のパラメータは 2、などとする
     * @param x パラメータ値
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @see java.sql.PreparedStatement#setDate(int, java.sql.Date)
     */
    public void setDate(int parameterIndex, Date x) throws SQLException {
        ps.setDate(parameterIndex, x);
    }

    /**
     * <p>[概 要] 指定されたパラメータを指定された java.sql.Timestamp 値に設定します。
     *            データベースに送るときに、ドライバはこれを SQL TIMESTAMP 値に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parameterIndex 最初のパラメータは 1、2 番目のパラメータは 2、などとする
     * @param x パラメータ値
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @see java.sql.PreparedStatement#setTimestamp(int, java.sql.Timestamp)
     */
    public void setTimestamp(int parameterIndex, Timestamp x) throws SQLException {
        ps.setTimestamp(parameterIndex, x);
    }

}

/*
 * $Log: PreparedStatementWrap.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
