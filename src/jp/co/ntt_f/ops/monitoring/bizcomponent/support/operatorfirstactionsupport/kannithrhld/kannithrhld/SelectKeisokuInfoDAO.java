package jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.kannithrhld.kannithrhld;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
// CW32-0449 SI追加開始
import jp.co.ntt_f.ops.common.constants.KeisokuTansiSbtCdConstants;
// CW32-0449 SI追加終了
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 計測情報検索クラスです。</p>
 * <p>[詳 細] 簡易しきい値監視設備の計測内容情報と計測単位情報をＤＢから取得します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/12/18 v3_2-35 新規
 *            2008/04/03 CW32-0422 SIバグ修正。
 *            2008/04/09 CW32-0449 SIバグ修正。</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/18 米谷 幸城 初版
 * @author 2008/04/03 山田 直樹 CW32-0422 SIバグ修正
 * @author 2008/04/09 山田 直樹 CW32-0449 SIバグ修正
 */
final class SelectKeisokuInfoDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectKeisokuInfoDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "計測情報取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT
        = DBUtil.createSelHint(
                //CW32-0422 SI修正開始
                //"LEADING(KANNI) INDEX(KANNI E_KANNI_THRHLD_P) INDEX(KEINAI E_KEISOKUNAIYO_P)"
                //+ " INDEX(KEISOKU E_KEISOKU_N1) INDEX(KEITAN E_KEISOKU_TANI_P)"
                //+ " USE_NL(KEINAI KEISOKU KEITAN)",
                "LEADING(KANNI) INDEX(KANNI E_KANNI_THRHLD_P) INDEX(KEISOKU E_KEISOKU_N3) "
                + " INDEX(KEITAN E_KEISOKU_TANI_P) INDEX(KEINAI E_KEISOKUNAIYO_P)"
                + " USE_NL(KEINAI KEISOKU KEITAN)",
                //CW32-0422 SI修正終了
                "SelectKeisokuInfoDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
        " SELECT " + HINT
        + "   KEINAI.A_KEISOKU_CD,"                          // 計測内容・計測内容ＣＤ
        + "   KEINAI.A_KEISOKU_NM,"                          // 計測内容・計測内容名称
        + "   NVL(RTRIM(KEITAN.A_KYOKUSEI),' ') A_KYOKUSEI," // 計測単位・極性
        + "   KEISOKU.A_KEISOKUTANI_CD,"                     // 計測・計測単位ＣＤ
        // CW32-0422 SI追加行
        + "   KEISOKU.A_KEISOKUTANSISBT_CD,"         // 計測・計測端子種別ＣＤ
        + "   NVL(RTRIM(KEITAN.A_KEISOKUTANI_NM),'　') A_KEISOKUTANI_NM" // 計測単位・計測単位名称
        + " FROM "
        + "   E_KANNI_THRHLD KANNI,"  // 簡易しきい値管理En
        + "   E_KEISOKUNAIYO KEINAI," // 計測内容En
        + "   E_KEISOKU KEISOKU,"     // 計測En
        + "   E_KEISOKU_TANI KEITAN"  // 計測単位En
        + " WHERE "
        // 簡易しきい値・簡易しきい値管理ＩＤ = バインド変数（簡易しきい値監視設備の簡易しきい値管理ＩＤ）
        + "   KANNI.A_KANNI_SHIKII_ID = ? AND"
        // CW32-0449 SI変更開始
        //// CW32-0422 SI 変更開始
        ////// 簡易しきい値・計測内容ＣＤ = 計測内容・計測内容ＣＤ
        ////+ "   KANNI.A_KEISOKU_CD = KEINAI.A_KEISOKU_CD AND"
        //// 簡易しきい値・計測内容ＣＤ = 計測・計測内容ＣＤ
        //+ "   KANNI.A_KEISOKU_CD = KEISOKU.A_KEISOKU_CD AND
        //// CW32-0422 SI 変更終了
        // 簡易しきい値・計測内容ＣＤ = 計測・計測内容ＣＤ
        + "   KANNI.A_KEISOKU_CD = KEISOKU.A_KEISOKU_CD(+) AND"
        // CW32-0449 SI変更終了
        // 簡易しきい値・監視装置ＩＤ = 計測・監視装置ＩＤ
        + "   KANNI.A_SOTI_ID = KEISOKU.A_SOTI_ID(+) AND"
        // CW32-0449 SI変更開始
        //// CW32-0422 SI 追加行
        //+ "   KEISOKU.A_KEISOKU_CD = KEINAI.A_KEISOKU_CD(+) AND"
        + "   KANNI.A_KEISOKU_CD = KEINAI.A_KEISOKU_CD(+) AND"
        // CW32-0449 SI変更終了
        // 計測・計測単位ＣＤ = 計測単位・計測単位ＣＤ
        + "   KEISOKU.A_KEISOKUTANI_CD = KEITAN.A_KEISOKUTANI_CD(+)";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public SelectKeisokuInfoDAO(String newUserId) {
        super (FUNCTION_NAME, newUserId);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SelectKeisokuInfoDAO() {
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
            KeisokuResultInfoBO resultBO = new KeisokuResultInfoBO();
            resultBO.setKeisokuCd(rsW.getIntNull("A_KEISOKU_CD"));         // 計測内容ＣＤ
            resultBO.setKeisokuNm(rsW.getString("A_KEISOKU_NM"));          // 計測内容名称
            resultBO.setKyokusei(rsW.getString("A_KYOKUSEI"));             // 極性
            resultBO.setKeisokutaniCd(rsW.getIntNull("A_KEISOKUTANI_CD")); // 計測単位ＣＤ
            // CW32-0449 SI変更開始
            //resultBO.setKeisokutaniNm(rsW.getString("A_KEISOKUTANI_NM"));  // 計測単位名称
            //計測端子種別が２（時間）の場合、計測単位名称に分を設定
            if (rsW.getIntNull("A_KEISOKUTANSISBT_CD") == KeisokuTansiSbtCdConstants.TIME) {
                resultBO.setKeisokutaniNm("分");  // 計測単位名称
            } else {
                resultBO.setKeisokutaniNm(rsW.getString("A_KEISOKUTANI_NM"));  // 計測単位名称
            }
            // CW32-0449 SI変更終了

            lst.add(resultBO);
        }

        return lst;
    }

}

/*
 * $Log: SelectKeisokuInfoDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
