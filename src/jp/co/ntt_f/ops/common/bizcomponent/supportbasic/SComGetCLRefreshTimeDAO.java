package jp.co.ntt_f.ops.common.bizcomponent.supportbasic;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;

/**
 * <p>[概 要] CLリフレッシュタイムを取得するためのデータベースアクセスクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 宋 万発
 */
public class SComGetCLRefreshTimeDAO
        extends SComDBAccessDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComGetCLRefreshTimeDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
            "SComGetCLRefreshTimeDAO");

    /**
     * 検索用の SQL 文1です。
     */
    private static final String SELECT_SQL_1 = "SELECT " + HINT
            + "A_CODE_PROP1 As REFRESH_TIME "
            + "FROM E_MULTIPURP_CODE "
            + "WHERE "
            + "A_MULTCODE_ID = '" + MultipurpCodeManager.SCR_REFLESH_VALUE + "' "
            + "AND A_CODE_PROP = '1' ";

    /**
     * 検索用の SQL 文2です。
     */
    private static final String SELECT_SQL_2 = "SELECT " + HINT
            + "A_CODE_PROP1 As REFRESH_TIME "
            + "FROM E_MULTIPURP_CODE "
            + "WHERE "
            + "A_MULTCODE_ID = '" + MultipurpCodeManager.SCR_REFLESH_VALUE + "' "
            + "AND A_CODE_PROP = '2' ";

    /**
     * <p>[概 要] 検索結果を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param contactFlag 連絡系画面フラグ
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public long getRefreshTime(DBConnection conn, boolean contactFlag) throws SQLException {

        long ret = NullValueConstants.LONG_NULL;

        SComDBAccessBO bo = new SComDBAccessBO();
        if (contactFlag) {
            bo.setSql(SELECT_SQL_2);
        } else {
            bo.setSql(SELECT_SQL_1);
        }
        select(conn, bo);
        List list = bo.getResultList();
        if (list != null && !list.isEmpty()) {
            Map data = (Map) list.get(0);
            String val = (String) data.get("REFRESH_TIME");
            if (val != null) {
                ret = Long.parseLong(val);
            }
        }
        return ret;
    }

}

/*
 * $Log: SComGetCLRefreshTimeDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
