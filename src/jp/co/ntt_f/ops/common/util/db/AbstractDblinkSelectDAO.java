package jp.co.ntt_f.ops.common.util.db;

//III-V1-5-1 追加行
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
//III-V1-5-1 追加行
import jp.co.ntt_f.ops.base.util.db.IChangeableStmtCachePolicy;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
// CWIII-0657 行削除
////CWK2-0311PT2 修正開始
////import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
//import jp.co.ntt_f.ops.common.util.db.AbstractDisableStatementCacheSelectDAO;
////CWK2-0311PT2 修正終了
// CWIII-0657 行削除
//import jp.co.ntt_f.ops.publishing.common.services.util.PublishingUtil;
//III-V1-5-1 追加開始
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Collection;
import java.util.List;
//III-V1-5-1 追加終了

/**
 * <p>[概 要] 検索機能とDBLINKサポート機能を提供する、抽象データアクセスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2006/7/13 CWK2-0311PT2 対応。<br>
 *           2017/06/23 III-V1-5-1 変更<br>
 *           2017/01/23 CWIII-0657 変更</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 大藪 有理
 * @author 2006/7/13 戸谷 孝太郎 CWK2-0311PT2 バグ修正
 * @author 2017/06/23 田頭 翼 III-V1-5-1 変更
 * @author 2017/01/23 飯島 健一 CWIII-0657 変更
 * @see AbstractDisableStatementCacheSelectDAO
 */
//CWK2-0311PT2 修正開始
//public abstract class AbstractDblinkSelectDAO extends AbstractSelectDAO {
public abstract class AbstractDblinkSelectDAO extends AbstractDisableStatementCacheSelectDAO {
//CWK2-0311PT2 修正終了

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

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
    public AbstractDblinkSelectDAO(String newFunctionName, String newUserId) {
        super(newFunctionName, newUserId);
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        opcSbtCd = dscProxy.getPrimaryOpcSbtCd();
        // III-V1-5-1 削除行
        //dblinkName = dscProxy.getEastAndWestDbLinkName();
    }

    // III-V1-5-1 追加開始
    /**
     * <p>[概 要] 検索処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクション
     * @param bo   ビジネスオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public Collection select(DBConnection conn, IBusinessObject bo)
                                                        throws SQLException {

        PreparedStatement ps = null;
        ResultSet rs = null;

        dblinkName = conn.getDbLinkName();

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
        // CWIII-0657 修正開始
        //return PublishingUtil.getReverseOpcSbtCd(opcSbtCd);
        if (opcSbtCd == OpsSbtCdConstants.EAST) {
            return OpsSbtCdConstants.WEST;
        }
        return OpsSbtCdConstants.EAST;
        // CWIII-0657 修正終了
    }
}

/*
 * $Log$
 */