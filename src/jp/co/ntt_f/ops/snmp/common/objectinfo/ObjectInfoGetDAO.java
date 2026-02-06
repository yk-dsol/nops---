package jp.co.ntt_f.ops.snmp.common.objectinfo;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.common.constants.MIBSbtConstants;
import jp.co.ntt_f.ops.common.constants.OIDSbtConstants;

/**
 * <p>[概 要] 警報情報のオブジェクトＩＤ取得の検索クラスです。</p>
 * <p>[詳 細] 検索キー(監視装置ＩＤ:sotiId)です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 兼子 英明
 */
public class ObjectInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ObjectInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報情報のオブジェクトＩＤ取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "ObjectInfoGetDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =

        " select DISTINCT " + HINT
        + " A_OID as OID, "
        + " A_MIB_TYPE as MIB_TYPE, "
        + OIDSbtConstants.ALARM + " as OID_TYPE "
        + " from E_CHIKI "
        + " where A_SOTI_ID = ? and "
        + "       A_MIB_TYPE != " + MIBSbtConstants.TRAP
        + " union all "

        + " select " + HINT
        + " A_OID as OID, "
        + MIBSbtConstants.GETREQUEST + " as MIB_TYPE, "
        + OIDSbtConstants.MEASUREMENT + " as OID_TYPE "
        + " from E_KEISOKU "
        + " where A_SOTI_ID = ?"
        + " union all "

        + " select " + HINT
        + " A_OID as OID, "
        + MIBSbtConstants.GETREQUEST + " as MIB_TYPE, "
        + OIDSbtConstants.OPESTAT + " as OID_TYPE "
        + " from E_SNMP_OPE "
        + " where A_SOTI_ID = ?"
        + " order by OID_TYPE,OID";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public ObjectInfoGetDAO(String newUserId) {

        super (FUNCTION_NAME, newUserId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        return SELECT_SQL;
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

        ObjectInfoGetBO selectBO = (ObjectInfoGetBO)bo;

        ps.setString(1, selectBO.getSotiId());
        ps.setString(2, selectBO.getSotiId());
        ps.setString(3, selectBO.getSotiId());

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
            ObjectInfoGetBO row = new ObjectInfoGetBO();

            row.setOid(rsW.getString("OID"));
            row.setMibType(rsW.getInt("MIB_TYPE"));
            row.setOidType(rsW.getString("OID_TYPE"));

            lst.add(row);
        }

        return lst;
    }
}

/*
 * $Log: ObjectInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
