package jp.co.ntt_f.ops.publishing.common.services.db;

//III-V1-5-1 追加行
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
//III-V1-5-1 追加行
import jp.co.ntt_f.ops.base.util.db.IChangeableStmtCachePolicy;
//CWK2-0311PT2 修正開始
//import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.common.util.db.AbstractDisableStatementCacheUpdateDAO;
//CWK2-0311PT2 修正終了
import jp.co.ntt_f.ops.publishing.common.services.util.PublishingUtil;
//III-V1-5-1 追加開始
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
//III-V1-5-1 追加終了
/**
 * <p>[概 要] 更新機能とDBLINKサポート機能を提供する、抽象データアクセスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2006/7/13 CWK2-0311PT2 対応。
 *           2017/06/23 III-V1-5-1 変更</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 笹本 雅也
 * @author 2006/7/13 戸谷 孝太郎 CWK2-0311PT2 バグ修正
 * @author 2017/06/23 田頭 翼 III-V1-5-1 変更
 * @see AbstractDisableStatementCacheUpdateDAO
 */
//CWK2-0311PT2 修正開始
//public abstract class AbstractDblinkUpdateDAO extends AbstractUpdateDAO {
public abstract class AbstractDblinkUpdateDAO extends AbstractDisableStatementCacheUpdateDAO {
//CWK2-0311PT2 修正終了

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractDblinkUpdateDAO.java,v 1.2 2017/06/23 07:45:44 t.tagashira Exp $";

    /**
     * プライマリの東西OPC識別CDです。
     */
    private final int opcSbtCd;

    /**
     * DBLINK名です。
     */
    // III-V1-5-1 修正行
    //private final String dblinkName;
    private String dblinkName;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
    public AbstractDblinkUpdateDAO(String newFunctionName, String newUserId) {
        super(newFunctionName, newUserId);
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        opcSbtCd = dscProxy.getPrimaryOpcSbtCd();
        // III-V1-5-1 削除行
        //dblinkName = dscProxy.getEastAndWestDbLinkName();
    }

    // III-V1-5-1 追加開始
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

        dblinkName = conn.getDbLinkName();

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
                if (psForSelect instanceof IChangeableStmtCachePolicy) {
                    ((IChangeableStmtCachePolicy)psForSelect).disableStatementCaching();
                }

                try {
                    psForSelect.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
            if (psForUpdate != null) {
                if (psForUpdate instanceof IChangeableStmtCachePolicy) {
                    ((IChangeableStmtCachePolicy)psForUpdate).disableStatementCaching();
                }

                try {
                    psForUpdate.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
        }
        return count;
    }
    // III-V1-5-1 追加終了

    /**
     * <p>[概 要] 東西OPC識別CDに対応したDBLINK名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return @を付けたDBLINK名
     */
    protected final String getDblinkName() {
        return "@" + dblinkName;
    }

    /**
     * <p>[概 要] 他OPC東西識別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 他OPC東西識別CD
     */
    protected final int getReverseOpcSbtCd() {
        return PublishingUtil.getReverseOpcSbtCd(opcSbtCd);
    }
}

/*
 * $Log: AbstractDblinkUpdateDAO.java,v $
 * Revision 1.2  2017/06/23 07:45:44  t.tagashira
 * コーディング完了
 * DBLink名が2個取得可能となったため、コネクションから適正なDBLink名を取得するように処理を修正
 *
 */