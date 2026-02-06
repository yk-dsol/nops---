package jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.kannithrhld.kannithrhld;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 定間隔計測情報検索クラスです。</p>
 * <p>[詳 細] 簡易しきい値監視設備の定間隔計測情報をＤＢから取得します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/12/18 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/18 米谷 幸城 初版
 */
final class SelectRegintMeasInfoDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectRegintMeasInfoDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "定間隔計測情報取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT
        = DBUtil.createSelHint(
                "LEADING(KANNI) INDEX(KANNI E_KANNI_THRHLD_P) INDEX(TEIKAN E_TEIKAN_N2) USE_NL(TEIKAN)",
                "SelectRegintMeasInfoDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
        " SELECT " + HINT
        + "   TEIKAN.A_KEISOKU, "        // 定間隔計測値・計測値
        + "   TEIKAN.A_KEISOKU_ERR_CD "  // 定間隔計測値・計測値エラーコード
        + " FROM "
        + "   E_KANNI_THRHLD KANNI, "    // 簡易しきい値En
        + "   E_TEIKAN TEIKAN "          // 定間隔計測値En
        + " WHERE "
        // 簡易しきい値・簡易しきい値管理ＩＤ　＝　バインド変数（簡易しきい値監視設備の簡易しきい値管理ＩＤ）
        + "   KANNI.A_KANNI_SHIKII_ID = ? AND "
        // 定間隔計測値・ビルＩＤ = 簡易しきい値・ビルＩＤ
        + "   TEIKAN.A_BILL_ID = KANNI.A_BILL_ID AND "
        // 定間隔計測値・監視装置ＩＤ = 簡易しきい値・監視装置ＩＤ
        + "   TEIKAN.A_SOTI_ID = KANNI.A_SOTI_ID AND "
        // 定間隔計測値・計測内容ＣＤ = 簡易しきい値・計測内容ＣＤ
        + "   TEIKAN.A_KEISOKU_CD = KANNI.A_KEISOKU_CD ";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public SelectRegintMeasInfoDAO(String newUserId) {
        super (FUNCTION_NAME, newUserId);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SelectRegintMeasInfoDAO() {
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
            RegintMeasResultInfoBO resultInfoBo = new RegintMeasResultInfoBO();
            resultInfoBo.setKeisoku(rsW.getBigDecimal("A_KEISOKU"));          // 計測値
            resultInfoBo.setKeisokuErrCd(rsW.getIntNull("A_KEISOKU_ERR_CD")); // 計測値エラーコード
            lst.add(resultInfoBo);
        }

        return lst;
    }
}

/*
 * $Log: SelectRegintMeasInfoDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
