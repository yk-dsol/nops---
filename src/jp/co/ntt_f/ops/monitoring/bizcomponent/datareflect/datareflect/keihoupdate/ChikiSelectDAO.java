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
 * <p>[概 要] 地気取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 梅崎 聡
 */
public final class ChikiSelectDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ChikiSelectDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "地気取得クラス機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "ChikiSelectDAO");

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
                  " A_AUTO_TAIO_FLG AUTO_TAIO_FLG";

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL_03 =
                  " A_TM1_TAIO_FLG AUTO_TAIO_FLG";

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL_04 =
                  " A_TM2_TAIO_FLG AUTO_TAIO_FLG";

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL_05 =
                  " FROM"
                + " E_CHIKI";

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL_06 =
                  " WHERE"
                + " A_SOTI_ID = ?";

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL_07 =
                " AND A_KEIHOUSBT_CD = ?";

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL_08 =
                " AND A_TM1_KHSBT_CD = ?";

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL_09 =
                " AND A_TM2_KHSBT_CD = ?";

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL_10 =
                " AND A_KEIHOU_CD = ?";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public ChikiSelectDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * SQL文を作成します。
     * @param bo 検索条件オブジェクト
     * @return SQL文
     */
    protected String createSql(IBusinessObject bo) {

        DataReflectEventBO reqBo = (DataReflectEventBO)bo;

        StringBuffer buf = new StringBuffer();

        // 警報識別CD = 地気変化通知
        if (reqBo.getKeihoSibtCd() == KeihoSibtCdConstants.CHANGE_GROUND) {

            buf.append(SELECT_SQL_01);
            buf.append(SELECT_SQL_02);
            buf.append(SELECT_SQL_05);
            buf.append(SELECT_SQL_06);
            buf.append(SELECT_SQL_07);
            buf.append(SELECT_SQL_10);

        // 警報識別CD = 時間しきい値警報、
        // 警報識別詳細CD = 時間しきい値１
        } else if (reqBo.getKeihoSibtCd() == KeihoSibtCdConstants.TIME_THRESHOLD
                && reqBo.getKeihoSistCd() == KeihoSistCdConstants.TIME_THRHID1) {

            buf.append(SELECT_SQL_01);
            buf.append(SELECT_SQL_03);
            buf.append(SELECT_SQL_05);
            buf.append(SELECT_SQL_06);
            buf.append(SELECT_SQL_08);
            buf.append(SELECT_SQL_10);

        // 警報識別CD = 時間しきい値警報、
        // 警報識別詳細CD = 時間しきい値１
        } else if (reqBo.getKeihoSibtCd() == KeihoSibtCdConstants.TIME_THRESHOLD
                && reqBo.getKeihoSistCd() == KeihoSistCdConstants.TIME_THRHID2) {

            buf.append(SELECT_SQL_01);
            buf.append(SELECT_SQL_04);
            buf.append(SELECT_SQL_05);
            buf.append(SELECT_SQL_06);
            buf.append(SELECT_SQL_09);
            buf.append(SELECT_SQL_10);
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
 * $Log: ChikiSelectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
