package jp.co.ntt_f.ops.common.util.db;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Collection;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.IChangeableStmtCachePolicy;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 検索機能を提供する、抽象データアクセスオブジェクトです。</p>
 * <p>[詳 細] 以下の順に処理を実行します。<br>
 *            １．SQL作成処理       【実装必須】<br>
 *            ２．パラメータ設定処理【実装必須】<br>
 *            ３．ログ出力処理      【実装任意】<br>
 *            ４．結果取得処理      【実装必須】<br>
 *            サブクラスはログ出力処理のみ実装任意でその他は必須になっています。</p>
 * <p>[備 考] このクラスを使用してSQLを実行した場合、
 *            PreparedStatement オブジェクトは文キャッシュにキャッシュされません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/7/13 CWK2-0311PT2 対応により追加。
 *           2017/06/23 III-V1-5-1 変更</p>
 * <p>Copyright(c) 2006,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 2006/7/13 戸谷 孝太郎 初版
 * @author 2017/06/23 田頭 翼 III-V1-5-1 変更
 */
public abstract class AbstractDisableStatementCacheSelectDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractDisableStatementCacheSelectDAO.java,v 1.2 2017/06/23 07:45:45 t.tagashira Exp $";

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
    public AbstractDisableStatementCacheSelectDAO(String newFunctionName, String newUserId) {
        functionName = newFunctionName;
        userId = newUserId;
    }

    /**
     * <p>[概 要] 検索処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクション
     * @param bo   ビジネスオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    // III-V1-5-1 修正行
    //public final Collection select(DBConnection conn, IBusinessObject bo)
    public Collection select(DBConnection conn, IBusinessObject bo)
                                                        throws SQLException {

        PreparedStatement ps = null;
        ResultSet rs = null;

        String sql = createSql(bo);

        try {
            ps = conn.prepareStatement(sql);

            setParameter(ps, bo);

            rs = ps.executeQuery();
            List list = getResult(rs);

            return list;

        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
            if (ps != null) {
                if (ps instanceof IChangeableStmtCachePolicy) {
                    ((IChangeableStmtCachePolicy)ps).disableStatementCaching();
                }

                try {
                    ps.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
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
    // III-V1-5-1 修正行
    //private void writeWarningLog(Exception e) {
    protected void writeWarningLog(Exception e) {
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(RELEASE_ERROR);
        logHelper.setException(e);
        logHelper.writeLog();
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

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected abstract List getResult(ResultSet rs) throws SQLException;

}

/*
 * $Log: AbstractDisableStatementCacheSelectDAO.java,v $
 * Revision 1.2  2017/06/23 07:45:45  t.tagashira
 * コーディング完了
 * DBLink名が2個取得可能となったため、コネクションから適正なDBLink名を取得するように処理を修正
 *
 */