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
 * <p>[履 歴] 2006/2/27 CWK2-0092 SI3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 * @author 2006/2/27 藤本 薫 CWK2-0092 SI3 SQL改善
 */
class RegIntMeasManageRequestDeleteDAO extends AbstractDeleteDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasManageRequestDeleteDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
    // CWK2-0092 SI3 修正行
    // private static final String HINT = DBUtil.createDelHint("", "RegIntMeasManageRequestDeleteDAO");
    private static final String HINT = DBUtil.createDelHint
        ("INDEX(E_REQUEST E_REQUEST_N9)", "RegIntMeasManageRequestDeleteDAO");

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
                    + " WHERE A_TEIKAN_KID = ?"
                    + " AND A_GAMEN_ID = ?"
                    + " AND (A_TERM_ID = ? OR A_SESSION_ID = ?)";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public RegIntMeasManageRequestDeleteDAO(String userId) {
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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo) throws SQLException {

        RegIntMeasManageRequestDeleteBO paramBO = (RegIntMeasManageRequestDeleteBO) bo;

        int index = 0;
        ps.setLong(++index, paramBO.getTeikanKid()); // 定間隔計測管理ID
        ps.setString(++index, paramBO.getGamenId()); // 画面ID
        ps.setString(++index, paramBO.getTermId()); // 端末管理ID
        ps.setString(++index, paramBO.getSessionId()); // セッションID
        return ps;
    }
}

/*
 * $Log: RegIntMeasManageRequestDeleteDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */