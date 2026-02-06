package jp.co.ntt_f.ops.base.util.db;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Arrays;

import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;

/**
 * <p>[概 要] Oracle データベース上の順序疑似列から順序値を取得するための
 *            ユーティリティメソッドコレクションです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスは static メソッドのみ提供しますが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Oracle JDBC 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class OracleSequenceGenerator {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OracleSequenceGenerator.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private OracleSequenceGenerator() {
    }

    /**
     * <p>[概 要] Oracle データベース上の順序疑似列から順序値を取得します。</p>
     * <p>[詳 細] 指定された順序疑似列から新しい順序値を取得します。
     *            このメソッドは取得した新しい順序値をそのまま返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データベースコネクション
     * @param seqName 取得対象の順序疑似列名
     * @return 新しい順序値
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public static long nextLongValue(
        DBConnection conn,
        String seqName
    )   throws SQLException
    {
        return executeQuery(conn, seqName);
    }

    /**
     * <p>[概 要] Oracle データベース上の順序疑似列から順序値を取得します。</p>
     * <p>[詳 細] 指定された順序疑似列から新しい順序値を取得します。
     *            このメソッドは取得した新しい順序値を文字列に変換した結果を返します。
     *            なお、文字列の長さが指定された精度未満の場合、文字列の長さが
     *            指定された精度になるまで左側にゼロをパディングします。</p>
     * <p>[備 考] 新しい順序値が指定された精度を超えていてもこのメソッドは例外を
     *            スローしません。単に順序値を文字列に変換した結果を返すので注意
     *            して下さい。</p>
     * @param conn データベースコネクション
     * @param seqName 取得対象の順序疑似列名
     * @param precision 順序値の精度
     * @return 新しい順序値
     * @throws IllegalArgumentException precision がゼロ以下の場合
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public static String nextStringValue(
        DBConnection conn,
        String seqName,
        int precision
    )   throws SQLException
    {

        if (precision <= 0) {
            throw new IllegalArgumentException(
                "The precision must be greater than zero");
        }

        // 新しい順序値を取得してゼロパディングなしの文字列に変換する
        String nextValue = String.valueOf(executeQuery(conn, seqName));

        // ゼロパディングの必要がなければ文字列をそのまま返す
        if (nextValue.length() >= precision) {
            return nextValue;
        }

        // 新しい順序値の桁数が指定された精度未満なら左側にゼロをパディングする
        char[] value = nextValue.toCharArray();
        char[] format = new char[precision];
        Arrays.fill(format, 0, format.length, '0');

        int i = format.length - value.length;
        int j = 0;

        while (i < format.length) {
            format[i++] = value[j++];
        }

        return String.valueOf(format);

    }

    /**
     * <p>[概 要] Oracle データベース上の順序疑似列から順序値を取得します。</p>
     * <p>[詳 細] 指定された順序疑似列から新しい順序値を取得します。</p>
     * <p>[備 考] SELECT 節に指定する列については引数の内容をそのまま SQL 文に
     *            指定します。</p>
     * @param conn データベースコネクション
     * @param seqName 取得対象の順序疑似列名
     * @return 新しい順序値
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private static long executeQuery(
        DBConnection conn,
        String seqName
    )   throws SQLException
    {

        StringBuffer sb = new StringBuffer();

        sb.append("SELECT ");
        sb.append(DBUtil.createSelHint("", "OracleSequenceGenerator"));
        sb.append(" ");
        sb.append(seqName);
        sb.append(".NEXTVAL FROM DUAL");

        String sql = new String(sb);

        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            ps = conn.prepareStatement(sql);

            rs = ps.executeQuery();
            rs.next();

            return rs.getLong(1);
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException rsCloseEx) {
                    writeWarningLog(rsCloseEx);
                }
            }

            if (ps != null) {
                try {
                    ps.close();
                } catch (SQLException psCloseEx) {
                    writeWarningLog(psCloseEx);
                }
            }
        }

    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e 警告ログの出力原因となった例外
     */
    private static void writeWarningLog(Exception e) {

        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(
            AdhocConfigMap.get(AdhocConfigMapKeys.BASE_FUNCTION_NAME));
        logHelper.setUserId(
            AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
        logHelper.setMessageId(RELEASE_ERROR);
        logHelper.setException(e);
        logHelper.writeLog();

    }

}

/*
 * $Log: OracleSequenceGenerator.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
