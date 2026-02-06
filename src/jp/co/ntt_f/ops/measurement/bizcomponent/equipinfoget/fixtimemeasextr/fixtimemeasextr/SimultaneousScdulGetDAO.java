package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.fixtimemeasextr.fixtimemeasextr;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.StatusFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 同時実行スケジュール取得クラスです。</p>
 * <p>[詳 細] 既存スケジュールの同時実行スケジュールを取得します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/4/6 CWK2-0010 SP 対応により追加。
 *            2006/6/7 CWK2-0295 SI4 対応。<br>
 *            2017/5/18 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2006,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 野崎 啓史
 * @author 2006/6/6 野崎 啓史 CWK2-0295 SI4 バグ修正
 * @author 2017/5/18 李 恵真 III-V1-5-1 変更
 */

final class SimultaneousScdulGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SimultaneousScdulGetDAO.java,v 1.3 2017/05/19 05:10:06 h-lee Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "同時実行スケジュール取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "SimultaneousScdulGetDAO");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public SimultaneousScdulGetDAO(String newUserId) {
        super(FUNCTION_NAME, newUserId);

    }

    /**
     * <p>[概 要] SQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String createSql(IBusinessObject bo) {

        // III-V1-5-1 削除行
        //String tableName = null;
        SimultaneousScdulGetBO parBo = (SimultaneousScdulGetBO)bo;
        // III-V1-5-1 削除開始
        //if (parBo.getGekijinFlg() == GekijinFlgConstants.SEVERE_OPERATION) {
        //    tableName = "V_TEIIJ_TIME_LINE ";
        //} else {
        //    tableName = "E_TEIIJ_TIME_LINE ";
        //}
        // III-V1-5-1 削除終了

        boolean isChg = parBo.getTeijiScheId() != null;

        StringBuffer sb = new StringBuffer();
        sb.append("SELECT ").append(HINT);
        // CWK2-0295SI4 修正開始
        // sb.append    ("A_SCHE_STRT_MDT,");
        // sb.append    ("A_SCHE_END_MDT ");
        sb.append    (" A_SCHE_STRT_MDT,");
        sb.append    (" A_SCHE_END_MDT ");
        // CWK2-0295SI4 修正終了
        sb.append("FROM ");
        // III-V1-5-1 変更開始
        //sb.append    (tableName);
        sb.append    ("V_TEIIJ_TIME_LINE ");
        // III-V1-5-1 変更終了
        sb.append("WHERE ");
        sb.append    ("( ");
        sb.append        ("A_SCHE_STRT_MDT <= ? ");
        sb.append        ("AND ");
        sb.append        ("A_SCHE_END_MDT >= ? ");
        sb.append        ("AND ");
        sb.append        ("A_STATUS <> ").append(StatusFlgConstants.FIN);
        if (isChg) {
            // CWK2-0295SI4 修正開始
            // sb.append    ("AND ");
            sb.append    (" AND ");
            // CWK2-0295SI4 修正終了
            sb.append    ("A_TEIJI_SCHE_ID <> ? ");
        }
        sb.append    (") ");
        sb.append    ("OR ");
        sb.append    ("( ");
        sb.append        ("A_SCHE_STRT_MDT <= ? ");
        sb.append        ("AND ");
        sb.append        ("A_SCHE_END_MDT >= ? ");
        sb.append        ("AND ");
        sb.append        ("A_STATUS <> ").append(StatusFlgConstants.FIN);
        if (isChg) {
            // CWK2-0295SI4 修正開始
            // sb.append    ("AND ");
            sb.append    (" AND ");
            // CWK2-0295SI4 修正終了
            sb.append    ("A_TEIJI_SCHE_ID <> ? ");
        }
        sb.append    (") ");
        sb.append    ("OR ");
        sb.append    ("( ");
        sb.append        ("A_SCHE_STRT_MDT >= ? ");
        sb.append        ("AND ");
        sb.append        ("A_SCHE_END_MDT <= ? ");
        sb.append        ("AND ");
        sb.append        ("A_STATUS <> ").append(StatusFlgConstants.FIN);
        if (isChg) {
            // CWK2-0295SI4 修正開始
            // sb.append    ("AND ");
            sb.append    (" AND ");
            // CWK2-0295SI4 修正終了
            sb.append    ("A_TEIJI_SCHE_ID <> ? ");
        }
        sb.append    (") ");
        return sb.toString();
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
    protected PreparedStatement setParameter(PreparedStatement ps,
            IBusinessObject bo) throws SQLException {
        SimultaneousScdulGetBO parBo = (SimultaneousScdulGetBO)bo;

        boolean isChg = parBo.getTeijiScheId() != null;

        int i = 1;
        ps.setTimestamp(i++, parBo.getScheStrtMdt());
        ps.setTimestamp(i++, parBo.getScheStrtMdt());
        if (isChg) {
            ps.setString(i++, parBo.getTeijiScheId());
        }
        ps.setTimestamp(i++, parBo.getScheEndMdt());
        ps.setTimestamp(i++, parBo.getScheEndMdt());
        if (isChg) {
            ps.setString(i++, parBo.getTeijiScheId());
        }
        ps.setTimestamp(i++, parBo.getScheStrtMdt());
        ps.setTimestamp(i++, parBo.getScheEndMdt());
        if (isChg) {
            ps.setString(i++, parBo.getTeijiScheId());
        }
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

        while (rs.next()) {
            SimultaneousScdulGetBO strtTime = new SimultaneousScdulGetBO();
            strtTime.setStrtEndMdt(rs.getTimestamp("A_SCHE_STRT_MDT"));
            strtTime.setStrtEndKbn(1);
            list.add(strtTime);

            SimultaneousScdulGetBO endTime = new SimultaneousScdulGetBO();
            endTime.setStrtEndMdt(rs.getTimestamp("A_SCHE_END_MDT"));
            endTime.setStrtEndKbn(2);
            list.add(endTime);
        }
        return list;
    }

}

/*
 * $Log: SimultaneousScdulGetDAO.java,v $
 * Revision 1.3  2017/05/19 05:10:06  h-lee
 * III-V1-5-1 変更CDレビュー反映（1.検索テーブル修正)
 *
 */
