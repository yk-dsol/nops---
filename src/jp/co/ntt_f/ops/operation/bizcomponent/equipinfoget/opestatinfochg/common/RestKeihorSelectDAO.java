package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.common;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 警報履歴Enより指定した時間以降に復旧した警報を検索するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/11/20 v3_1-52 新規。
 *            2012/11/22 CWII-1765 SIバグ修正。</p>
 * <p>Copyright(c) 2007,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/11/20 野崎 啓史 初版
 * @author 2012/11/22 水野 陽一 CWII-1765 SIバグ修正
 */
final class RestKeihorSelectDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RestKeihorSelectDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
    // CWII-1765 SI 修正行
    // private static final String HINT = DBUtil.createSelHint(null, "RestKeihorSelectDAO");
    private static final String HINT = DBUtil.createSelHint("INDEX_SS(E_KEIHOR E_KEIHOR_N4)", "RestKeihorSelectDAO");

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     */
    public RestKeihorSelectDAO(String functionName, String userId) {
        super(functionName, userId);
    }

    /**
     * <p>[概 要] SQLを生成します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 生成されたSQL
     */
    protected String createSql(IBusinessObject bo) {
        RestKeihorSelectBO parBO = (RestKeihorSelectBO)bo;
        StringBuffer sb = new StringBuffer();
        sb.append("SELECT ");
        sb.append  (HINT);
        sb.append  (" COUNT(A_KEIHO_ID) CNT");
        sb.append(" FROM");
        sb.append  (" E_KEIHOR");
        sb.append(" WHERE");
        sb.append  (" A_SOTI_ID = ?");
        sb.append  (" AND");
        sb.append  (" A_TIKITANSISBT_CD = ?");
        sb.append  (" AND");
        sb.append  (" A_HE_HU_FLG = ").append(HeHuFlgConstants.RESTORATION);
        sb.append  (" AND");
        if (parBO.getTime() == null) {
            sb.append  (" A_KHAFU_DT >= SYSDATE - 2");
        } else {
            sb.append  (" A_KHAFU_DT >= TO_DATE(?, 'YYYY/MM/DD HH24:MI:SS')");
        }
        sb.append  (" AND");
        sb.append  (" A_KHAFU_DT <= SYSDATE");
        return sb.toString();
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

        ArrayList lst = new ArrayList();
        if (rs.next()) {
            Integer cnt = new Integer(rs.getInt("CNT"));
            lst.add(cnt);
        }
        return lst;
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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo) throws SQLException {
        RestKeihorSelectBO parBO = (RestKeihorSelectBO)bo;
        int index = 0;
        ps.setString(++index, parBO.getSotiId());
        ps.setInt(++index, parBO.getTikiTansiSbtCd());
        if (parBO.getTime() != null) {
            ps.setString(++index, parBO.getTime());
        }
        return ps;
    }
}

/*
 * $Log: RestKeihorSelectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
