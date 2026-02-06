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
 * <p>[概 要] 設備状態要求管理取得(端末)永続化クラスです。</p>
 * <p>[詳 細] 特にありません。<</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/2/27 CWK2-0098 SI3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 * @author 2006/2/27 藤本 薫 CWK2-0098 SI3 SQL改善
 */
class EquipStatReqManageGetTermDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipStatReqManageGetTermDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
    // CWK2-0098 SI3 修正行
    // private static final String HINT = DBUtil.createSelHint("", "EquipStatReqManageGetTermDAO");
    private static final String HINT = DBUtil.createSelHint
        ("USE_CONCAT INDEX(E_REQUEST E_REQUEST_N6)", "EquipStatReqManageGetTermDAO");

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "設備状態要求管理取得(端末)";

    /**
     * SQLです。
     */
    private static final String SQL = "SELECT "
                    + HINT
                    + " A_YOUKYUK_ID"
                    + " FROM E_REQUEST"
                    + " WHERE"
                    + " (A_SOTI_ID = ?"
                    + " AND A_YOUKYU_SBT = ?"
                    + " AND A_TERM_ID <> ?"
                    + " ) OR ("
                    + " A_SOTI_ID = ?"
                    + " AND A_YOUKYU_SBT = ?"
                    + " AND A_TERM_ID = ?"
                    + " AND A_GAMEN_ID <> ?"
                    + " )";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public EquipStatReqManageGetTermDAO(String userId) {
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
     * <p>[概 要] SQL実行結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        ArrayList list = new ArrayList();
        if (rs != null) {
            while (rs.next()) {

                EquipStatReqManageGetTermBO rec = new EquipStatReqManageGetTermBO();

                rec.setYoukyukId(rs.getLong("A_YOUKYUK_ID")); // 要求管理ID

                list.add(rec);
            }
        }
        return list;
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

        EquipStatReqManageGetTermBO paramBO = (EquipStatReqManageGetTermBO) bo;

        int index = 0;
        ps.setString(++index, paramBO.getSotiId()); // 監視装置ID
        ps.setInt(++index, paramBO.getYoukyuSbt()); // 要求種別CD
        ps.setString(++index, paramBO.getTermId()); // 端末管理ID
        ps.setString(++index, paramBO.getSotiId()); // 監視装置ID
        ps.setInt(++index, paramBO.getYoukyuSbt()); // 要求種別CD
        ps.setString(++index, paramBO.getTermId()); // 端末管理ID
        ps.setString(++index, paramBO.getGamenId()); // 画面ID

        return ps;
    }
}

/*
 * $Log: EquipStatReqManageGetTermDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */