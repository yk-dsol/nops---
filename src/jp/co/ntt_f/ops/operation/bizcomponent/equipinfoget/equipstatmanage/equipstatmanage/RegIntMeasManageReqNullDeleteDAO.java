package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractDeleteDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 要求管理削除永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/4/10 CWK2-0023 SP 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 野崎 啓史
 */
class RegIntMeasManageReqNullDeleteDAO extends AbstractDeleteDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasManageReqNullDeleteDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createDelHint("", "RegIntMeasManageReqNullDeleteDAO");

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "要求管理削除";

    /**
     * SQLです。
     */
    private static final String SQL = "DELETE "
                    + HINT
                    + " FROM E_REQUEST"
                    + " WHERE A_TEIKAN_KID IS NULL"
                    + " AND A_GAMEN_ID = ?"
                    + " AND (A_TERM_ID = ? OR A_SESSION_ID = ?)";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public RegIntMeasManageReqNullDeleteDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        StringBuffer sb = new StringBuffer();
        sb.append("DELETE ");
        sb.append(HINT);
        sb.append(" FROM");
        sb.append    (" E_REQUEST");
        sb.append(" WHERE");
        sb.append    (" (");
        sb.append    (" A_TERM_ID = ?");
        sb.append    (" AND");
        sb.append    (" A_GAMEN_ID = ?");
        sb.append    (" OR");
        sb.append    (" A_SESSION_ID = ?");
        sb.append    (" AND");
        sb.append    (" A_GAMEN_ID = ?");
        sb.append    (" )");
        sb.append    (" AND");
        sb.append    (" A_TEIKAN_KID IS NULL");
        return sb.toString();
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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo) throws SQLException {

        RegIntMeasManageIdDeleteReqBO paramBO = (RegIntMeasManageIdDeleteReqBO) bo;

        int index = 0;
        ps.setString(++index, paramBO.getTermId()); // 端末管理ID
        ps.setString(++index, paramBO.getGamenId()); // 画面ID
        ps.setString(++index, paramBO.getTermId()); // セッションID
        ps.setString(++index, paramBO.getGamenId()); // 画面ID
        return ps;
    }
}

/*
 * $Log: RegIntMeasManageReqNullDeleteDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */