package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.common;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.SyuFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractDeleteDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 蓄電池計測情報記録削除クラスです。</p>
 * <p>[詳 細] 計測情報取得対象フラグが収集中のレコードを削除します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/11/01 v3_1-437 新規。</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/11/01 野崎 啓史 初版
 */
final class BatteryInfoDeleteDAO extends AbstractDeleteDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BatteryInfoDeleteDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createDelHint(
            "PUSH_SUBQ INDEX(E_BATT_INFO E_BATT_INFO_N1)", "BatteryInfoDeleteDAO");

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     */
    BatteryInfoDeleteDAO(String functionName, String userId) {
        super(functionName, userId);
    }

    /**
     * <p>[概 要] 実行するSQLを生成します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 生成したSQL
     */
    protected String createSql(IBusinessObject bo) {
        StringBuffer sb = new StringBuffer();
        sb.append("DELETE ").append(HINT);
        sb.append(" FROM ");
        sb.append  ("E_BATT_INFO ");
        sb.append("WHERE ");
        sb.append  ("A_BATT_INFO_IDX_ID");
        sb.append  (" IN (");
        sb.append    ("SELECT ");
        sb.append      ("/*+ INDEX(E_BATT_INFO_IDX E_BATT_INFO_IDX_U1) */");
        sb.append      (" A_BATT_INFO_IDX_ID");
        sb.append    (" FROM ");
        sb.append      ("E_BATT_INFO_IDX ");
        sb.append    ("WHERE ");
        sb.append      ("A_SOTI_ID = ?");
        sb.append      (" AND ");
        sb.append      ("A_SYU_FLG = ").append(SyuFlgConstants.MID);
        sb.append  (")");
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

        BatteryInfoDeleteBO reqBO = (BatteryInfoDeleteBO)bo;
        int index = 0;
        ps.setString(++index, reqBO.getSotiId());
        return ps;
    }
}

/*
 * $Log: BatteryInfoDeleteDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
