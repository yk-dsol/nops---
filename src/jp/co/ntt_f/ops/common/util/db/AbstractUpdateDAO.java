package jp.co.ntt_f.ops.common.util.db;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.IUpdateDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 更新機能を提供する、抽象データアクセスオブジェクトです。</p>
 * <p>[詳 細] 以下の順に処理を実行します。<br>
 *            １．SQL作成処理       【実装必須】<br>
 *            ２．パラメータ設定処理【実装必須】<br>
 *            ３．ログ出力処理      【実装任意】<br>
 *            サブクラスはログ出力処理のみ実装任意でその他は必須になっています。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大藪 有理
 */
public abstract class AbstractUpdateDAO implements IUpdateDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractUpdateDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ログに出力する実行機能名です。
     */
    private String functionName;

    /**
     * ログに出力するユーザIDです。
     */
    private String userId;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
    public AbstractUpdateDAO(String newFunctionName, String newUserId) {
        functionName = newFunctionName;
        userId = newUserId;
    }

    /**
     * <p>[概 要] 更新処理を行います。</p>
     * <p>[詳 細] テーブルロックをしない、更新処理を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクション
     * @param bo   ビジネスオブジェクト
     * @return 登録件数
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public int update(DBConnection conn, IBusinessObject bo) throws SQLException {
        return update(conn, bo, false);
    }

    /**
     * <p>[概 要] 更新処理を行います。</p>
     * <p>[詳 細] テーブルロックフラグの値によって、テーブルロックの有無を切替えます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn     コネクション
     * @param bo       ビジネスオブジェクト
     * @param lockFlag テーブルロックフラグ
     * @return 登録件数
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public int update(DBConnection conn, IBusinessObject bo, boolean lockFlag)
                                                        throws SQLException {
        PreparedStatement psForSelect = null;
        PreparedStatement psForUpdate = null;
        ResultSet rs = null;
        int count = 0;

        try {
            if (lockFlag) {
                String sql = createLockSql(bo);

                psForSelect = conn.prepareStatement(sql);

                setLockParameter(psForSelect, bo);

                rs = psForSelect.executeQuery();

                if (!rs.next()) {
                    return 0;
                }
            }

            String sql = createSql(bo);

            psForUpdate = conn.prepareStatement(sql);

            setParameter(psForUpdate, bo);

            count = psForUpdate.executeUpdate();

        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
            if (psForSelect != null) {
                try {
                    psForSelect.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
            if (psForUpdate != null) {
                try {
                    psForUpdate.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
        }
        return count;
    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e 警告ログの出力原因となった例外
     */
    private void writeWarningLog(Exception e) {
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(RELEASE_ERROR);
        logHelper.setException(e);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 実行するテーブルロック用のSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必要に応じて実装して下さい。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createLockSql(IBusinessObject bo) {
        return null;
    }

    /**
     * <p>[概 要] テーブルロック用のSQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必要に応じて実装して下さい。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setLockParameter
                    (PreparedStatement ps, IBusinessObject bo) throws SQLException {
        return null;
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected abstract String createSql(IBusinessObject bo);

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected abstract PreparedStatement setParameter
                        (PreparedStatement ps, IBusinessObject bo) throws SQLException;

}


/*
 * $Log: AbstractUpdateDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */