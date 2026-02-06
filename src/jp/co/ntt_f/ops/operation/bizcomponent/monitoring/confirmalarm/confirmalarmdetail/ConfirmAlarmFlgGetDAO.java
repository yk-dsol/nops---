package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.confirmalarm.confirmalarmdetail;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.message.cs.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmBO;

/**
 * <p>[概 要] 確認フラグ取得永続化クラスです。</p>
 * <p>[詳 細] 警報確認の確認フラグ取得に利用します。</p>
 * <p>[備 考] このクラスにてデータベースアクセスを行います。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/12/19 CWK2-0337 PT 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 久保 崇
 */
public class ConfirmAlarmFlgGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ConfirmAlarmFlgGetDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報確認の確認フラグ取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "ConfirmAlarmFlgGetDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
        "SELECT "
        + HINT
        + " A_KAKUNIN_ID "     // 警報確認ＩＤ
        + " ,A_KAKUNIN_FLG"    // 確認フラグ
        + " FROM "
        + " E_KIKAKU"          // 警報確認En
        + " WHERE"
        + " A_KEIHO_ID = ?"    // 警報ID
        + " AND"
        + " A_TERM_ID  = ?"    // 端末管理ID
        + " AND"
        + " A_USERKBN_CD = ?"; // ユーザ区分ＣＤ

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public ConfirmAlarmFlgGetDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        return SELECT_SQL;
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
    protected PreparedStatement setParameter(PreparedStatement ps,
                    IBusinessObject bo) throws SQLException {

        // 引継ぎ検索条件
        ConfirmAlarmBO paramBO = (ConfirmAlarmBO) bo;
        int index = 0;

        // 警報ID
        ps.setLong(++index, paramBO.getTempAlarmID());
        // 端末管理ID
        ps.setString(++index, paramBO.getTermId());
        // ユーザ区分ＣＤ
        ps.setInt(++index, paramBO.getUserKbnCd());

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        List lst = new ArrayList();
        if (rs.next()) {
            ResultSetWrap wrap = new ResultSetWrap(rs);
            // 警報確認ＩＤ
            lst.add(new Long(wrap.getLongNull("A_KAKUNIN_ID")));
            // 確認フラグ
            lst.add(new Integer(wrap.getIntNull("A_KAKUNIN_FLG")));
        }
        return lst;
     }
}

/*
 * $Log: ConfirmAlarmFlgGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */