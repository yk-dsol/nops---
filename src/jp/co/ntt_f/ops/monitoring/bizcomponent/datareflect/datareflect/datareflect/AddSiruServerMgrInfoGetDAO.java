package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.datareflect;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSaFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 追加 SIRU サーバ管理情報取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/12/25 広瀬 直之 初版
 */
final class AddSiruServerMgrInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AddSiruServerMgrInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "追加 SIRU サーバ管理情報取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "AddSiruServerMgrInfoGetDAO");

    /**
     * SQL 文です。
     */
    private static final String SQL =
        "SELECT "
        + HINT + " "
        +    "DISTINCT "
        +    "SVR.A_SERVERM_ID, "
        +    "SVR.A_SVR_JOTAI_FLG, "
        +    "SVR.A_SUB_ID "
        + "FROM "
        +    "ES_KANNIRE KAN, "
        +    "E_BLINE_MED MED, "
        +    "E_SERVER SVR "
        + "WHERE "
        +    "KAN.A_DATA_SAKUSEI_ID = ? "
        +    "AND "
        +    "KAN.A_DATA_SA_FLG = " + DataSaFlgConstants.INSERT + " "
        +    "AND "
        +    "MED.A_KANNIRE_ID = KAN.A_KANNIRE_ID "
        +    "AND "
        +    "SVR.A_SERVERM_ID = MED.A_SERVERM_ID ";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public AddSiruServerMgrInfoGetDAO(String newUserId) {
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
        return SQL;
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter
                    (PreparedStatement ps, IBusinessObject bo) throws SQLException {

        ServerMgrInfoGetBO paramBo = (ServerMgrInfoGetBO)bo;

        int index = 0;
        ps.setLong(++index, paramBo.getDataSakuseiId());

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

        ArrayList list = new ArrayList();
        ResultSetWrap wrap =  new ResultSetWrap(rs);
        while (wrap.next()) {
            ServerMgrInfoGetBO row = new ServerMgrInfoGetBO();

            row.setServermId(wrap.getLong("A_SERVERM_ID"));
            row.setSvrJotaiFlg(wrap.getInt("A_SVR_JOTAI_FLG"));
            row.setSubId(wrap.getLongNull("A_SUB_ID"));

            list.add(row);
        }
        return list;
    }
}

/*
 * $Log: AddSiruServerMgrInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
