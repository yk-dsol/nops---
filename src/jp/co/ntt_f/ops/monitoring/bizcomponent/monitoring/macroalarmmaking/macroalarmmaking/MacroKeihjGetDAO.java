package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.macroalarmmaking.macroalarmmaking;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] マクロ警報条件情報取得処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/12/27 CWK2-0355 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 */
final class MacroKeihjGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MacroKeihjGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "マクロ警報条件情報取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint(
            "INDEX(E_MACRO_KEIHJ E_MACRO_KEIHJ_N2)", "MacroKeihjGetDAO");

    /**
     * 検索用の SQL 文(SELECT)です。
     */
    private static final String SELECT_SQL =

        "select " + HINT
        + "     E_MACRO_KEIHJ.A_MACRO_KEIHC_ID,"
        + "     E_MACRO_KEIHJ.A_MACRO_KEIHO_ID,"
        + "     E_MACRO_KEIHJ.A_HE_HU_FLG,"
        + "     E_MACRO_KEIHJ.A_BILL_ID,"
        + "     E_MACRO_KEIHJ.A_SOTI_ID,"
        + "     E_MACRO_KEIHJ.A_KEIHOUSBT_CD,"
        + "     E_MACRO_KEIHJ.A_KEIHOU_CD,"
        + "     E_MACRO_KEIHJ.A_SIKIKH_KBN,"
        + "     E_MACRO_KEIHO.A_SOTI_ID as MACRO_SOTI_ID"
        + " from"
        + "     E_MACRO_KEIHJ"
        + " inner join"
        + "     E_MACRO_KEIHO on"
        + "     E_MACRO_KEIHJ.A_MACRO_KEIHO_ID = E_MACRO_KEIHO.A_MACRO_KEIHO_ID";

    /**
     * 検索用の SQL 文(ORDER)です。
     */
    private static final String ORDER_SQL =

        " order by"
        + "     E_MACRO_KEIHJ.A_MACRO_KEIHO_ID ";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public MacroKeihjGetDAO(String newUserId) {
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

        MacroKeihoIdListBO listBO = (MacroKeihoIdListBO)bo;
        int size = listBO.getMacroKeihoIdSet().size();

        StringBuffer sql = new StringBuffer();
        // select 部
        sql.append(SELECT_SQL);

        // where 部
        // マクロ警報ＩＤ数分 where 条件に追加
        sql.append(" where ");

        for (int i = 0; i < size; i++) {
            sql.append("  E_MACRO_KEIHJ.A_MACRO_KEIHO_ID = ?");
            sql.append(" or ");
        }
        int start = sql.lastIndexOf("or");
        int end = start + 2;
        sql.delete(start, end);

        // order 部
        sql.append(ORDER_SQL);

        return sql.toString();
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
        MacroKeihoIdListBO listBO = (MacroKeihoIdListBO)bo;
        Iterator itr = listBO.getMacroKeihoIdSet().iterator();
        int index = 0;

        while (itr.hasNext()) {
            String macroKeihoId = (String)itr.next();
            ps.setString(++index, macroKeihoId);
        }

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
            MacroKeihjBO row = new MacroKeihjBO();

            row.setBillId(rsW.getString("A_BILL_ID"));              // ビルＩＤ
            row.setMacroKeihoId(rsW.getString("A_MACRO_KEIHO_ID")); // マクロ警報ＩＤ
            row.setHeHuFlg(rsW.getInt("A_HE_HU_FLG"));              // 発生・復旧フラグ
            row.setKeihouCd(rsW.getInt("A_KEIHOU_CD"));             // 警報内容ＣＤ
            row.setSikikhKbn(rsW.getInt("A_SIKIKH_KBN"));           // しきい値警報区分ＣＤ
            row.setSotiId(rsW.getString("A_SOTI_ID"));              // 監視装置ＩＤ
            row.setKeihousbtCd(rsW.getInt("A_KEIHOUSBT_CD"));       // 警報種別ＣＤ
            row.setMacroKeihcId(rsW.getString("A_MACRO_KEIHC_ID")); // マクロ警報条件ＩＤ
            row.setMacroSotiId(rsW.getString("MACRO_SOTI_ID"));     // 監視装置ＩＤ(マクロ警報用)

            lst.add(row);
        }

        return lst;
    }

}

/*
 * $Log: MacroKeihjGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
