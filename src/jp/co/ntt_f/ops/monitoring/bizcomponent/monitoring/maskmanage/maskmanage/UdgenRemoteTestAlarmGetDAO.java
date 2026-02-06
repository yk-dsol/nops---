package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.SknJisCdConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.eis.node.common.AbstractAlarmInfoGroup;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 遠隔試験中DT警報の発生の有無を検索するクラスです。</p>
 * <p>[詳 細] 検索キーは <li>監視装置ＩＤ</li> です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2005/12/27 CWK2-0275 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
final class UdgenRemoteTestAlarmGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UdgenRemoteTestAlarmGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "発生中遠隔試験ＤＴ警報有無取得クラス";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint(
            "USE_NL(E_KEIHO, E_REQUEST, E_REMSIKEN) INDEX(E_KEIHO E_KEIHO_N2) INDEX(E_REQUEST E_REQUEST_N6)"
            + " INDEX(E_REMSIKEN E_REMSIKEN_P)", "UdgenRemoteTestAlarmGetDAO");

    /**
     * 検索用のSQL文です。
     */
    private static final String SELECT_SQL =
        "SELECT " + HINT
        +       " COUNT(*) AS CNT"
        +  " FROM E_KEIHO,"
        +       " E_REQUEST,"
        +       " E_REMSIKEN"
        + " WHERE E_KEIHO.A_SOTI_ID = E_REQUEST.A_SOTI_ID"
        +   " AND E_KEIHO.A_SOTI_ID = ?"
        +   " AND E_KEIHO.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.DT
        +   " AND E_REQUEST.A_YOUKYU_SBT = " + YoukyuSbtConstants.REMOTE_TEST
        +   " AND E_REQUEST.A_ENSKN_ID = E_REMSIKEN.A_ENSKN_ID"
        +   " AND E_REMSIKEN.A_SKNJIS_CD in ("
        +       SknJisCdConstants.REQ_ON + ", "         //試験要求中
        +       SknJisCdConstants.TEST_ON + ", "        //試験中
        +       SknJisCdConstants.STOP_REQ_ON + ", "    //試験中止要求中
        +       SknJisCdConstants.TEST_CHECK_ON + ")";  //試験・診断中


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public UdgenRemoteTestAlarmGetDAO() {
        this(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 実行機能名を登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザＩＤ（null）
     */
    public UdgenRemoteTestAlarmGetDAO(String newFunctionName, String newUserId) {
        super(newFunctionName, newUserId);
    }


    /**
     * <p>[概 要] 実行するSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        return SELECT_SQL;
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
    protected PreparedStatement setParameter(
            PreparedStatement ps,
            IBusinessObject bo
    ) throws SQLException {

        // 受け取るのは警報情報です。
        AbstractAlarmInfoGroup param
            = ((AbstractEditAlarmInfoGroup)bo).getAlarmInfoGroup();
        PreparedStatementWrap psWrap = new PreparedStatementWrap(ps);

        psWrap.setString(1, param.getSotiId().getValue());

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        List list = new ArrayList();
        ResultSetWrap rsWrap = new ResultSetWrap(rs);

        // COUNT文なので必ず1行だけが返されます。
        rsWrap.next();
        list.add(rsWrap.getIntegerClass("CNT"));

        return list;
    }

}

/*
 * $Log: UdgenRemoteTestAlarmGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
