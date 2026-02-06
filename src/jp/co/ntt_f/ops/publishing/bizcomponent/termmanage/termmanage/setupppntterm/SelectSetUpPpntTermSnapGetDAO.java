package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setupppntterm;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupppntterm.SetupPpntTermBO;
import jp.co.ntt_f.ops.publishing.common.services.util.PublishingUtil;

/**
 * <p>[概 要] ピンポイント端末設定スナップショット取得 DAO です。</p>
 * <p>[詳 細] ピンポイント設定テーブルから現在の登録内容を取得します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] CWK2-0134MA 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/09/05 重井 真 初版
 */
public final class SelectSetUpPpntTermSnapGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectSetUpPpntTermSnapGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SELECT_SETUP_PPNT_TERM_SNAP_GET_DAO";

    /**
     * ヒント句です。
     */
    private static final String HINT
        = DBUtil.createSelHint("", "SelectSetUpPpntTermSnapGetDAO");

    /**
     * SQL 文のパーツです。
     */
    private static final String SQL_PART1
        = "SELECT "
        + HINT + " "
        + "A.A_SITEN_CD, "
        + "A.A_EIGYO_CD, "
        + "A.A_SC_CD, "
        + "RTRIM(A.A_BILL_ID) AS A_BILL_ID, "
        + "NVL(RTRIM(B.A_BILL_NM), '？？？？？？？？？？？？') AS A_BILL_NM "
        + "FROM "
        + "E_PIN_PNT A, ";

    /**
     * SQL 文のパーツです。
     */
    private static final String SQL_PART2
        = "_KIKIBILL B "
        + "WHERE "
        + "A.A_TERM_ID = ? "
        + "AND "
        + "B.A_BILL_ID = A.A_BILL_ID "
        + "AND "
        + "B.A_GENYOU_FLG = ? "
        + "ORDER BY "
        + "A.A_BILL_ID ASC";

    /**
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     */
    public SelectSetUpPpntTermSnapGetDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行する SQL を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行する SQL
     */
    protected String createSql(IBusinessObject bo) {

        StringBuffer sb = new StringBuffer();

        sb.append(SQL_PART1);

        if (PublishingUtil.isSvreOpretion()) {
            // 激甚運用中はビューからビル名を取得する
            sb.append('V');
        } else {
            // 通常運用中はテーブルからビル名を取得する
            sb.append('E');
        }

        sb.append(SQL_PART2);

        return sb.toString();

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
    protected PreparedStatement setParameter(
        PreparedStatement ps,
        IBusinessObject bo
    )   throws SQLException
    {

        SetupPpntTermBO param = (SetupPpntTermBO)bo;

        int index = 1;
        ps.setString(index++, param.getSelectedTermId());
        ps.setInt(index++, GenyouFlgConstants.FLAG_ON);

        return ps;

    }

    /**
     * <p>[概 要] SQL 実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        List result = new ArrayList();

        while (rs.next()) {
            SetupPpntTermBO row = new SetupPpntTermBO();
            row.setBlockCd(rs.getInt("A_SITEN_CD"));
            row.setPrefCd(rs.getInt("A_EIGYO_CD"));
            row.setScCd(rs.getInt("A_SC_CD"));
            row.setBillId(rs.getString("A_BILL_ID"));
            row.setBillName(rs.getString("A_BILL_NM"));
            result.add(row);
        }

        return result;
    }

}

/*
 * $Log: SelectSetUpPpntTermSnapGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
