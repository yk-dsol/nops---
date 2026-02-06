package jp.co.ntt_f.ops.common.bizcomponent.supportbasic;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;

/**
 * <p>[概 要] 通知端末情報取得のためのデータベースアクセスクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 宋 万発
 */
public class SComNoticeTermListDAO  extends SComDBAccessDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComNoticeTermListDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
            "SComNoticeTermListDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL = "SELECT " + HINT
            + "A_CODE_PROP As CD, "
            + "A_CODE_PROP_NM As NM "
            + "FROM E_MULTIPURP_CODE "
            + "WHERE "
            + "A_MULTCODE_ID = '" + MultipurpCodeManager.NOTICE_TERMINAL + "' "
            + "ORDER BY A_CODE_PROP ";

    /**
     * <p>[概 要] 検索結果を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn
     *            DBConnection オブジェクト
     * @return 検索結果
     * @throws SQLException
     *             データベースアクセスエラーの場合
     */
    public List getList(DBConnection conn) throws SQLException {
        SComDBAccessBO bo = new SComDBAccessBO();
        bo.setSql(SELECT_SQL);
        select(conn, bo);
        return bo.getResultList();
    }

}

/*
 * $Log: SComNoticeTermListDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
