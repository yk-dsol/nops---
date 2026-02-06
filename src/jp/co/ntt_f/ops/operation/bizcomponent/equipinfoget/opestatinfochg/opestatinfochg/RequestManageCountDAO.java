package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.opestatinfochg;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 要求管理件数取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/12/08 CWK2-0097 PT 対応。
 *            2005/12/19 CWK2-0347 PT 対応。
 *            2006/07/10 CWK2-0001 PT3 対応。
 *            2006/09/15 CWK2-0067 MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/07/10 野崎 啓史 CWK2-0001 PT3 故障対応
 * @author 2006/09/15 野崎 啓史 CWK2-0067 MA 故障対応
 */
public class RequestManageCountDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: RequestManageCountDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(RequestManageCountDAO.class);

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "要求管理件数取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("INDEX(E_REQUEST E_REQUEST_N6)", "RequestManageCountDAO");

    /**
     * SQL文です。
     */
    private static final String SELECT_SQL =
                    "SELECT "
                    + HINT
                    // CWK2-0001PT3 修正開始
                    // + " COUNT(A_YOUKYUK_ID) CNT"
                    + " A_YOUKYUK_ID"
                    // CWK2-0001PT3 修正終了
                    + " FROM E_REQUEST"
                    + " WHERE A_YOUKYU_SBT = ?"
                    + " AND A_SOTI_ID = ?"
                    // CWK2-0001PT3 修正開始
                    // + " AND (A_JYOTAISBT_FLG IS NULL OR A_JYOTAISBT_FLG = ?)";
                    + " AND A_UNTNG_ID = ?"
                    // CWK2-0067MA 修正開始
                    //+ " AND (A_JYOTAISBT_FLG IS NULL OR A_JYOTAISBT_FLG = ?)"
                    + " AND A_JYOTAISBT_FLG IS NULL"
                    // CWK2-0067MA 修正終了
                    + " FOR UPDATE";
                    // CWK2-0001PT3 修正終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public RequestManageCountDAO(String newUserId) {
        super(FUNCTION_NAME, newUserId);
    }

    /**
     * <p>[概 要] SQLを取得します。</p>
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

        RequestManageCountBO paramBO = (RequestManageCountBO)bo;
        int i = 1;
        ps.setInt(i++, paramBO.getYoukyuSbt());
        ps.setString(i++, paramBO.getSotiId());
        // CWK2-0001PT3 追加開始
        ps.setLong(i++, paramBO.getUntngId());
        // CWK2-0001PT3 追加終了
        // CWK2-0067MA 削除行
        //ps.setInt(i++, paramBO.getJyotaisbtFlg());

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
        // CWK2-0001PT3 修正開始
        // rs.next();
        // list.add(new Integer(rs.getInt("CNT")));
        if (rs.next()) {
            list.add(new Long(rs.getLong("A_YOUKYUK_ID")));
        }
        // CWK2-0001PT3 修正終了

        return list;
    }
}

/*
 * $Log: RequestManageCountDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
