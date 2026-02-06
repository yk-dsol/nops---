package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.mureimreconnect.mureimreconnect;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.ServerSbtConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 代替通信サーバＩＰアドレス取得処理クラスです。</p>
 * <p>[詳 細] 検索キーはＩＰアドレスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <P>[履 歴] 2006/06/15 CWK2-0187 PT2 対応により追加。
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/06/22 鈴木 加奈 初版
 */
final class SubMediationServerIpGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SubMediationServerIpGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "代替通信サーバＩＰアドレス取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "SubMediationServerIpGetDao");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SubMediationServerIpGetDAO() {
        super (FUNCTION_NAME, null);

    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        StringBuffer sb = new StringBuffer();
        sb.append("SELECT ").append(HINT);
        sb.append    (" PRIM.A_SERVERM_ID A_SERVERM_ID,");        // サーバ管理ＩＤ
        sb.append    (" PRIM.A_SERVER_SBT A_SERVER_SBT,");        // サーバ種別
        sb.append    (" PRIM.A_SERVER_GRP_NO A_SERVER_GRP_NO,");  // サーバグループ番号
        sb.append    (" PRIM.A_SUB_ID A_SUB_ID,");                // 代替サーバ管理ＩＤ
        sb.append    (" SCND.A_IP_ADDRESS SUB_IP_ADDRESS,");         // 代替ＩＰアドレス
        sb.append    (" SCND.A_SERVER_SBT SUB_SERVER_SBT,");        // 代替サーバ種別
        sb.append    (" SCND.A_SERVER_GRP_NO SUB_SERVER_GRP_NO");  // 代替サーバグループ番号
        sb.append(" FROM ");
        sb.append    (" E_SERVER PRIM,");
        sb.append    (" E_SERVER SCND");
        sb.append(" WHERE");
        sb.append    (" PRIM.A_IP_ADDRESS = ?");
        sb.append(" AND");
        sb.append    (" PRIM.A_SERVER_SBT = ").append(ServerSbtConstants.MEDIATION);
        sb.append(" AND");
        sb.append    (" PRIM.A_SERVER_SBT = ").append("SCND.A_SERVER_SBT(+)");
        sb.append(" AND");
        sb.append    (" PRIM.A_SUB_ID = SCND.A_SERVERM_ID(+)");
        sb.append(" AND");
        sb.append    (" PRIM.A_SERVER_GRP_NO = SCND.A_SERVER_GRP_NO(+)");
        return sb.toString();
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter
                    (PreparedStatement ps, IBusinessObject bo) throws SQLException {

        SubMediationServerIpGetBO selectBo = (SubMediationServerIpGetBO)bo;

        int index = 0;
        // ＩＰアドレス
        ps.setString(++index, selectBo.getIpAddress());

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {
        ArrayList lst = new ArrayList();
        ResultSetWrap rsW =  new ResultSetWrap(rs);

        while (rsW.next()) {
            SubMediationServerIpGetBO row = new SubMediationServerIpGetBO();

            // サーバ管理ＩＤ
            row.setServermId(rsW.getLongNull("A_SERVERM_ID"));
            // サーバ種別
            row.setServerSbt(rsW.getString("A_SERVER_SBT"));
            // サーバグループ番号
            row.setServerGrpNo(rsW.getIntNull("A_SERVER_GRP_NO"));
            // 代替サーバ管理ＩＤ
            row.setSubServermId(rsW.getLongNull("A_SUB_ID"));
            // 代替通信サーバＩＰアドレス
            row.setSubIpAdress(rsW.getString("SUB_IP_ADDRESS"));
            // 代替サーバ種別
            row.setSubServerSbt(rsW.getString("SUB_SERVER_SBT"));
            // 代替サーバグループ番号
            row.setSubServermId(rsW.getIntNull("SUB_SERVER_GRP_NO"));

            lst.add(row);
        }
        return lst;
    }
}

/*
 * $Log: SubMediationServerIpGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
