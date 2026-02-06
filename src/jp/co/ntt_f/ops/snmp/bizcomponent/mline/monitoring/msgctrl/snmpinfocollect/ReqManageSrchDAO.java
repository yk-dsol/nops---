package jp.co.ntt_f.ops.snmp.bizcomponent.mline.monitoring.msgctrl.snmpinfocollect;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
/**
 * <p>[概 要] 要求管理検索クラスです。</p>
 * <p>[詳 細] 検索キー(監視装置ＩＤ:sotiId)です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/17 CWK2-0299 対応。
 *            2006/02/07 CWK2-0043 SI3 対応。
 *            2006/05/10 CWK2-0191 SI4 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 兼子 英明
 * @author 2006/05/10 伴 宏瑛 CWK2-0191 SI4 バグ修正
 */
public class ReqManageSrchDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ReqManageSrchDAO.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "要求管理検索";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("INDEX(E_REQUEST E_REQUEST_N6)", "ReqManageSrchDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =

    " SELECT " + HINT
    + "     DISTINCT(A_YOUKYU_SBT)"
    + " FROM"
    + "     E_REQUEST"
    + " WHERE"
    + "     A_SOTI_ID = ? AND"
    // CWK2-0191 SI4 修正開始
    //+ "     (A_YOUKYU_SBT = " + YoukyuSbtConstants.REG_INT_MEASUREMENT
    + "     ((A_YOUKYU_SBT = " + YoukyuSbtConstants.REG_INT_MEASUREMENT + " and A_TEIKAN_KID is not null)"
    // CWK2-0191 SI4 修正終了
    + "       or A_YOUKYU_SBT = " + YoukyuSbtConstants.OPE_STATE_INFO_COLLECT + ")";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public ReqManageSrchDAO(String newUserId) {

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

        ReqManageSrchBO selectBO = (ReqManageSrchBO)bo;

        ps.setString(1, selectBO.getSotiId().toString());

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
            ReqManageSrchBO row = new ReqManageSrchBO();

            row.setYoukyuSbt(rsW.getIntNull("A_YOUKYU_SBT")); // 要求種別CD
            lst.add(row);
        }

        return lst;
    }
}

/*
 * $Log: ReqManageSrchDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
