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
 * <p>[概 要] 設備状態作業計画単一テーブル取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 */
class EquipStatWorkPlanGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipStatWorkPlanGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "EquipStatWorkPlanGetDAO");

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "設備状態作業計画単一テーブル取得";

    /**
     * SQLです。
     */
    private static final String SQL = "SELECT "
                    + HINT
                    + " COUNT(SA.A_SGU_ID) AS COUNT"
                    + " FROM E_SAGYO SA, E_SOTI SO"
                    + " WHERE SO.A_SOTI_ID = ?"
                    + " AND SO.A_GENYOU_FLG = ?"
                    + " AND SA.A_BILL_ID = SO.A_BILL_ID"
                    + " AND SA.A_SGU_JISI_S_YMD <= SYSDATE"
                    + " AND SA.A_SGU_JISI_E_YMD >= SYSDATE";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public EquipStatWorkPlanGetDAO(String userId) {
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

                EquipStatWorkPlanGetBO rec = new EquipStatWorkPlanGetBO();

                rec.setCount(rs.getInt("COUNT"));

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

        EquipStatWorkPlanGetBO paramBO = (EquipStatWorkPlanGetBO) bo;

        int index = 0;
        ps.setString(++index, paramBO.getSotiId()); // 監視装置ID
        ps.setInt(++index, paramBO.getGenyouFlg()); // 現用フラグ

        return ps;
    }
}

/*
 * $Log: EquipStatWorkPlanGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */