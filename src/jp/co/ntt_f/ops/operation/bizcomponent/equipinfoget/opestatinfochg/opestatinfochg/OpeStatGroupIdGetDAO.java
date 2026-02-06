package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.opestatinfochg;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.JyotaiSbtFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 運転状態グループID取得クラスです。</p>
 * <p>[詳 細] 一番旧いスケジュールを取得します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 */
public class OpeStatGroupIdGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: OpeStatGroupIdGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "運転状態グループID取得";

    /**
     * メッセージハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(OpeStatGroupIdGetDAO.class);

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "OpeStatGroupIdGetDAO");

    /**
     * 検索用のSQL文です。
     */
    private static final String SELECT_SQL =
                    "SELECT "
                    + HINT
                    + " ROWNUM"
                    + ", A_UNTNG_ID"
                    + ", A_SCHE_TASK_ID"
                    + ", A_SOTI_ID"
                    + ", A_SHORI_NO"
                    + ", A_REC_TIMESTAMP"
                    + " FROM"
                    + " ("
                    + "SELECT"
                    + " UNTEN.A_UNTNG_ID, UNTEN.A_SCHE_TASK_ID, UNTEN.A_SOTI_ID"
                    + ", UNTEN.A_SHORI_NO, UNTEN.A_REC_TIMESTAMP"
                    + " FROM E_UNTENGROUP UNTEN, E_REQUEST REQ"
                    + " WHERE"
                    + " UNTEN.A_SOTI_ID = ?"
                    + " AND REQ.A_UNTNG_ID = UNTEN.A_UNTNG_ID"
                    + " AND (REQ.A_JYOTAISBT_FLG IS NULL"
                    + " OR REQ.A_JYOTAISBT_FLG = ?)"
                    + " ORDER BY UNTEN.A_REC_TIMESTAMP, UNTEN.A_SAISYU_MDT, UNTEN.A_UNTNG_ID"
                    + ")"
                    + " WHERE ROWNUM = 1";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public OpeStatGroupIdGetDAO(String newUserId) {
        super(FUNCTION_NAME, newUserId);
    }

    /**
     * <p>[概 要] 運転状態情報1を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo 検索条件オブジェクト
     * @return 検索結果
     */
    public String createSql(IBusinessObject bo) {
        return SELECT_SQL;
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps PreparedStatementオブジェクト
     * @param bo ビジネスオブジェクト
     * @return PreparedStatementオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo)
                    throws SQLException {
        int index = 0;
        OpeStatGroupIdGetBO paramBo = (OpeStatGroupIdGetBO) bo;
        ps.setString(++index, paramBo.getSotiId());
        ps.setInt(++index, JyotaiSbtFlgConstants.FIN);
        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs ResultSetオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {
        List list = new ArrayList();
        while (rs.next()) {
            OpeStatGroupIdGetBO row = new OpeStatGroupIdGetBO();
            row.setUntngId(rs.getLong("A_UNTNG_ID"));
            row.setScheTaskId(rs.getString("A_SCHE_TASK_ID"));
            row.setSotiId(rs.getString("A_SOTI_ID"));
            row.setShoriNo(rs.getString("A_SHORI_NO"));
            row.setRecTimestamp(rs.getTimestamp("A_REC_TIMESTAMP"));
            list.add(row);
        }
        return list;
    }
}

/*
 * $Log: OpeStatGroupIdGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
