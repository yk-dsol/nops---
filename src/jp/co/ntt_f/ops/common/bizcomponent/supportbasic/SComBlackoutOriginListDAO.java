package jp.co.ntt_f.ops.common.bizcomponent.supportbasic;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;

/**
 * <p>[概 要] 停電原因情報取得のためのデータベースアクセスクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝
 */
public class SComBlackoutOriginListDAO  extends SComDBAccessDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComBlackoutOriginListDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
            "SComBlackoutOriginListDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL = "SELECT " + HINT
            + "A_TIDEN_GEIN_CD, "
            + "A_TIDEN_GEIN "
            + "FROM E_TIDEN_GAIN "
            + "WHERE A_TIDEN_GEIN_CD <> 0 "
            + "ORDER BY A_TIDEN_GEIN_CD ";

    /**
     * <p>[概 要] 検索結果を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public List getList(DBConnection conn) throws SQLException {
        SComDBAccessBO bo = new SComDBAccessBO();
        bo.setSql(SELECT_SQL);
        select(conn, bo);
        return bo.getResultList();
    }
}

/*
 * $Log: SComBlackoutOriginListDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
