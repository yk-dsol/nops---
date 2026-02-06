package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.macroalarmmaking.macroalarmmaking;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] マクロ警報発生復旧判定処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 */
final class MacroKeihoHeHuJudgeDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MacroKeihoHeHuJudgeDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "マクロ警報発生復旧判定処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "MacroKeihoHeHuJudgeDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =

        " select" + HINT
        + "     E_KEIHO.A_KEIHO_ID"
        + " from"
        + "     E_KEIHO"
        + " inner join E_MACRO_KEIHO on"
        + "     E_KEIHO.A_BILL_ID = E_MACRO_KEIHO.A_BILL_ID and"
        + "     E_KEIHO.A_SOTI_ID = E_MACRO_KEIHO.A_SOTI_ID and"
        + "     E_KEIHO.A_KEIHOU_CD = E_MACRO_KEIHO.A_KEIHOU_CD and"
        + "     E_KEIHO.A_KEIHOUSBT_CD = E_MACRO_KEIHO.A_KEIHOUSBT_CD and"
        + "     E_KEIHO.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.MACRO + " and"
        + "     E_KEIHO.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.NON_SETUP
        + " where"
        + "     E_MACRO_KEIHO.A_MACRO_KEIHO_ID = ?";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public MacroKeihoHeHuJudgeDAO(String newUserId) {
        super (FUNCTION_NAME, newUserId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        return SELECT_SQL;
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(
                PreparedStatement ps, IBusinessObject bo) throws SQLException {

        PreparedStatementWrap psw = new PreparedStatementWrap(ps);
        MacroKeihjBO selectBo = (MacroKeihjBO)bo;

        psw.setString(1, selectBo.getMacroKeihoId());    // マクロ警報ＩＤ

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        ArrayList lst = new ArrayList();
        ResultSetWrap rsW =  new ResultSetWrap(rs);

        while (rsW.next()) {
            KeihoIdBO row = new KeihoIdBO();

            row.setKeihoId(rsW.getLong("A_KEIHO_ID"));              // 警報ＩＤ

            lst.add(row);
        }

        return lst;
    }

}

/*
 * $Log: MacroKeihoHeHuJudgeDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
