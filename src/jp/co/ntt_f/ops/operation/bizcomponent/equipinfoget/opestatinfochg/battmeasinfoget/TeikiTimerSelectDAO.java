package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.battmeasinfoget;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 定期起動タイマEn排他取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2008/02/29 CW31-0265 SI 新規</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/02/29 野崎 啓史 初版
 */
final class TeikiTimerSelectDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TeikiTimerSelectDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "定期起動タイマEn排他取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint(null, "TeikiTimerSelectDAO");

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     */
    TeikiTimerSelectDAO(String functionName, String userId) {

        super(functionName, userId);
    }

    /**
     * <p>[概 要] 実行するSQLを生成します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo 検索条件オブジェクト
     * @return 生成したSQL
     */
    protected String createSql(IBusinessObject bo) {

        StringBuffer sb = new StringBuffer();
        sb.append("SELECT ");
        sb.append  (HINT);
        sb.append  (" A_TASK_ID ");
        sb.append("FROM ");
        sb.append  ("E_TEIKI_TIMER ");
        sb.append("WHERE ");
        sb.append  ("A_KINOU_CD = ?");
        sb.append  (" AND ");
        sb.append  ("A_MULTCODE_ID = ?");
        sb.append  (" AND ");
        sb.append  ("A_CODE_PROP = ?");
        sb.append(" FOR UPDATE");
        return sb.toString();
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

            list.add(rs.getString("A_TASK_ID"));
        }

        return list;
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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo) throws SQLException {

        TeikiTimerSelectBO reqBO = (TeikiTimerSelectBO)bo;

        int index = 0;
        ps.setString(++index, reqBO.getKinouCd());
        ps.setString(++index, reqBO.getMultcodeId());
        ps.setString(++index, reqBO.getCodeProp());

        return ps;
    }
}

/*
 * $Log: TeikiTimerSelectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
