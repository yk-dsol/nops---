package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 要求管理件数取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0137 SI4 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/4/11 藤本 薫 初版
 */
final class RequestManageCountGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RequestManageCountGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
     private static final String HINT = DBUtil.createSelHint("", "RequestManageCountGetDAO");

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "要求管理件数取得";

    /**
     * SQLです。
     */
    private static final String SQL =
            "SELECT "
            + HINT
            + " COUNT(R.A_YOUKYUK_ID) CNT"
            + " FROM"
            + " E_XFER X"
            + ", E_REQUEST R"
            + " WHERE"
            + " X.A_CENTER_DIV_ID = ?"
            + " AND X.A_GENYOU_FLG = ?"
            + " AND R.A_XFER_ID = X.A_XFER_ID"
            + " AND R.A_YOUKYU_SBT = ?";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public RequestManageCountGetDAO(String userId) {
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

        RequestManageCountGetBO paramBO = (RequestManageCountGetBO) bo;

        int i = 1;
        ps.setString(i++ , paramBO.getCenterDivId());
        ps.setInt(i++ , paramBO.getGenyouFlg());
        ps.setInt(i++ , paramBO.getYoukyuSbt());

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        List list = new ArrayList();

        rs.next();
        RequestManageCountGetBO countBO = new RequestManageCountGetBO();
        countBO.setCount(rs.getInt("CNT"));
        list.add(countBO);

        return list;
    }

}

/*
 * $Log: RequestManageCountGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */