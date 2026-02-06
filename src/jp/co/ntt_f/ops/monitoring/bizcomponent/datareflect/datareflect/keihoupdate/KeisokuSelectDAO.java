package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.keihoupdate;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.alarmreevaluation.DataReflectEventBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 計測取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 梅崎 聡
 */
public final class KeisokuSelectDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KeisokuSelectDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "計測取得機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "KeisokuSelectDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL_01 =
                  "SELECT "
                + HINT;

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL_02 =
                  " A_KN_UP_TAIO_FLG AUTO_TAIO_FLG";

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL_03 =
                  " A_KN_DN_TAIO_FLG AUTO_TAIO_FLG";

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL_04 =
                  " A_HZ_UP_TAIO_FLG AUTO_TAIO_FLG";

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL_05 =
                  " A_HZ_DN_TAIO_FLG AUTO_TAIO_FLG";

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL_06 =
                  " FROM"
                + " E_KEISOKU";

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL_07 =
                  " WHERE"
                + " A_SOTI_ID = ?";

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL_08 =
                " AND A_KN_UP_KHSBT_CD = ?";

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL_09 =
                " AND A_KN_DN_KHSBT_CD = ?";

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL_10 =
                " AND A_HZ_UP_KHSBT_CD = ?";

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL_11 =
                " AND A_HZ_DN_KHSBT_CD = ?";

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL_12 =
                " AND A_KEISOKU_CD = ?";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public KeisokuSelectDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] SQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo 検索条件オブジェクト
     * @return SQL文
     */
    protected String createSql(IBusinessObject bo) {

        DataReflectEventBO reqBo = (DataReflectEventBO)bo;

        StringBuffer buf = new StringBuffer();

        // 警報識別CD = 計測しきい値警報、
        // 警報識別詳細CD = 監視上限
        if (reqBo.getKeihoSibtCd() == KeihoSibtCdConstants.MEAS_THRESHOLD
         && reqBo.getKeihoSistCd() == KeihoSistCdConstants.MONITOR_MAX) {

            buf.append(SELECT_SQL_01);
            buf.append(SELECT_SQL_02);
            buf.append(SELECT_SQL_06);
            buf.append(SELECT_SQL_07);
            buf.append(SELECT_SQL_08);
            buf.append(SELECT_SQL_12);

        // 警報識別CD = 計測しきい値警報、
        // 警報識別詳細CD = 監視下限
        } else if (reqBo.getKeihoSibtCd() == KeihoSibtCdConstants.MEAS_THRESHOLD
                && reqBo.getKeihoSistCd() == KeihoSistCdConstants.MONITOR_MIN) {

            buf.append(SELECT_SQL_01);
            buf.append(SELECT_SQL_03);
            buf.append(SELECT_SQL_06);
            buf.append(SELECT_SQL_07);
            buf.append(SELECT_SQL_09);
            buf.append(SELECT_SQL_12);

        // 警報識別CD = 計測しきい値警報、
        // 警報識別詳細CD = 保全上限
        } else if (reqBo.getKeihoSibtCd() == KeihoSibtCdConstants.MEAS_THRESHOLD
                && reqBo.getKeihoSistCd() == KeihoSistCdConstants.MAINTENANCE_MAX) {

            buf.append(SELECT_SQL_01);
            buf.append(SELECT_SQL_04);
            buf.append(SELECT_SQL_06);
            buf.append(SELECT_SQL_07);
            buf.append(SELECT_SQL_10);
            buf.append(SELECT_SQL_12);

        // 警報識別CD = 計測しきい値警報、
        // 警報識別詳細CD = 保全下限
        } else if (reqBo.getKeihoSibtCd() == KeihoSibtCdConstants.MEAS_THRESHOLD
                && reqBo.getKeihoSistCd() == KeihoSistCdConstants.MAINTENANCE_MIN) {

            buf.append(SELECT_SQL_01);
            buf.append(SELECT_SQL_05);
            buf.append(SELECT_SQL_06);
            buf.append(SELECT_SQL_07);
            buf.append(SELECT_SQL_11);
            buf.append(SELECT_SQL_12);
        }

        return buf.toString();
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
        DataReflectEventBO reqBo = (DataReflectEventBO)bo;

        int index = 0;
        ps.setString(++index, reqBo.getSotiId());
        ps.setInt   (++index, reqBo.getKeihousbtCd());
        ps.setInt   (++index, reqBo.getKeihouCd());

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

        ResultSetWrap wrap = new ResultSetWrap(rs);
        List list = new ArrayList();
        while (rs.next()) {
            // 検索結果を取得しリストに追加
            int tmp = wrap.getIntNull("AUTO_TAIO_FLG");
            list.add(String.valueOf(tmp));
        }
        return list;
    }
}

/*
 * $Log: KeisokuSelectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
