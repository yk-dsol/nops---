package jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.kannithrhld.kannithrhld;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
// CW32-0415SI 追加行
import jp.co.ntt_f.ops.common.constants.KansipCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 端末グループID検索クラスです。</p>
 * <p>[詳 細] 簡易しきい値監視設備を監視している端末の端末グループＩＤをＤＢから取得します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/12/18 v3_2-35 新規
 *            2008/03/29 CW32-0415SI 修正</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/18 米谷 幸城 初版
 * @author 2008/03/29 阿部 雄太 CW32-0415SI 修正
 */
final class SelectTermGroupIdDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectTermGroupIdDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "端末グループID取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT
        = DBUtil.createSelHint("LEADING(KANNI) INDEX(KANNI E_KANNI_THRHLD_P)"
                // CW32-0415SI 修正開始
                //+ " INDEX(KOAREA E_KTERM_KOAREA_N3) INDEX(KBN E_KNS_KEI_KBN_N1)"
                + " INDEX(KOAREA E_KTERM_KOAREA_N3) INDEX(KBN E_KNS_KEI_KBN_N2)"
                // CW32-0415SI 修正終了
                + " USE_NL(KOAREA KBN)", "SelectTermGroupIdDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
        "   SELECT " + HINT
        + "   DISTINCT KBN.A_TERM_GID " // 監視警報区分・端末グループＩＤ
        + " FROM "
        + "   E_KANNI_THRHLD KANNI,  "  // 簡易しきい値管理En
        + "   E_KTERM_KOAREA KOAREA, "  // 監視端末用個別区域En
        + "   E_KNS_KEI_KBN KBN "       // 監視警報区分En
        + " WHERE "
        // 簡易しきい値・簡易しきい値管理ＩＤ = バインド変数（簡易しきい値監視設備の簡易しきい値管理ＩＤ）
        + "   KANNI.A_KANNI_SHIKII_ID = ? AND "
        // 監視端末用個別区域・ビルＩＤ = 簡易しきい値・ビルＩＤ
        + "   KOAREA.A_BILL_ID = KANNI.A_BILL_ID AND "
        // 監視端末用個別区域・端末管理ＩＤ = 監視警報区分・端末管理ＩＤ
        // CW32-0415SI 修正開始
        //+ "   KBN.A_TERM_ID = KOAREA.A_TERM_ID ";
        + "   KBN.A_TERM_ID = KOAREA.A_TERM_ID AND "
        + "   KBN.A_KANSIP_CD = "
        +     "'" + KansipCdConstants.USINGPATTERN + "'";
        // CW32-0415SI 修正終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public SelectTermGroupIdDAO(String newUserId) {
        super (FUNCTION_NAME, newUserId);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SelectTermGroupIdDAO() {
        super (FUNCTION_NAME, null);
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
    protected PreparedStatement setParameter(PreparedStatement ps,
            IBusinessObject bo) throws SQLException {

        // 簡易しきい値監視設備情報を取得する
        KanniThrhldEquipResultInfoBO monitorEquipInfo = (KanniThrhldEquipResultInfoBO)bo;

        // preparedに検索条件:簡易しきい値管理ＩＤを設定する
        ps.setLong(1, monitorEquipInfo.getKanniShikiiId());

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

            // 検索結果を格納する。
            lst.add(rsW.getLongClass("A_TERM_GID"));
        }

        return lst;
    }
}

/*
 * $Log: SelectTermGroupIdDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
