package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.alarmanalyzeentry;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
//CW22-7010SI追加開始
import java.text.SimpleDateFormat;
//CW22-7010SI追加終了
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
//CW22-7010SI追加開始
import jp.co.ntt_f.ops.common.constants.OracleDataFormatConstants;
//CW22-7010SI追加終了
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
//v2_2-22追加開始
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
//v2_2-22追加終了


/**
 * <p>[概 要] 診断情報採取中警報検索処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/17 CWK2-0144PT2 対応。
 * <p>[履 歴] 2006/12/22 v2_2-22 変更</p>
 * <p>[履 歴] 2007/02/06 CW22-7010SI バグ修正</p>
 * <p>[履 歴] 2007/02/08 CW22-7011SI バグ修正
 *            2007/06/14 故障管理ID:0000370 対応</p>
 * <p>Copyright(c) 2006,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/08/17 広瀬 直之 初版
 * @author 2006/12/22 田中 壮一 v2_2-22 変更
 * @author 2007/02/06 田中 壮一 CW22-7010SI バグ修正
 * @author 2007/02/08 田中 壮一 CW22-7011SI バグ修正
 * @author 2007/06/14 方 頴慧 故障管理ID:0000370 対応
 */
public final class CheckInfoDuringGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CheckInfoDuringGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "診断情報採取中警報検索処理";

    /**
     * ヒント句です。
     */
    //v2_2-22変更開始
    //private static final String HINT = DBUtil.createSelHint("", "CheckInfoDuringGetDAO");
    private static final String HINT =
        DBUtil.createSelHint("LEADING(K) INDEX(K E_KEIHOR_N8)  INDEX(S E_SOTI_N13) USE_NL(S)"
      , "CheckInfoDuringGetDAO");
    //v2_2-22変更終了

    /**
     * 検索用の SQL 文です。
     */
    private static final String SQL =
        //v2_2-22変更開始
        //SQL変更(発生中警報Enから警報履歴Enに変更)
        //    "SELECT "
        //    + HINT + " "
        //    +     "K.A_KEIHO_ID, "          // 警報ID
        //    +     "K.A_SOTI_ID, "           // 監視装置ID
        //    +     "K.A_KEIHOUSBT_CD, "      // 警報種別CD
        //    +     "K.A_KEIHOU_CD, "         // 警報内容CD
        //    +     "K.A_KEIHO_SIBT_CD, "     // 警報識別CD
        //    +     "K.A_KEIHO_SIST_CD, "     // 警報識別詳細CD
        //    +     "K.A_TIKITANSISBT_CD, "   // 地気端子種別CD
        //    +     "K.A_SINSETU_FLG, "       // 新設中試験モードフラグ
        //    +     "S.A_SITEN_CD, "          // ブロック支店CD
        //    +     "S.A_EIGYO_CD, "          // 県域支店CD
        //    +     "S.A_SC_CD, "             // サービスセンタCD
        //    +     "S.A_BILL_ID, "           // ビルID
        //    +     "S.A_SISNKAI_CD "         // 資産管理会社CD
        //    + "FROM "
        //    +     "E_KEIHO K "
        //    +     "INNER JOIN "
        //    +     "E_SOTI S "
        //    +     "ON "
        //    +     "K.A_SOTI_ID = S.A_SOTI_ID "
        //    + "WHERE "
        //    +     "K.A_SOTI_ID = ? "
        //    +     "AND "
        //    +     "K.A_KEIHOUSBT_CD <= " + KeihouSbtCdConstants.ST + " "
        //    +     "AND "
        //    +     "K.A_KEIHOUSBT_CD <> " + KeihouSbtCdConstants.COMM_TROUBLE + " "
        //    +     "AND "
        //    +     "K.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.CHANGE_GROUND + " "
        //    +     "AND "
        //    +     "K.A_SHINDAN_G IS NULL "
        //    +     "AND "
        //    +     "K.A_KHATU_DT >= ? "
        //    +     "AND "
        //    +     "S.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON;
        "SELECT "
        + HINT + " "
        +     "K.A_KEIHO_ID, "          // 警報ID
        +     "K.A_SOTI_ID, "           // 監視装置ID
        +     "K.A_KEIHOUSBT_CD, "      // 警報種別CD
        +     "K.A_KEIHOU_CD, "         // 警報内容CD
        +     "K.A_KEIHO_SIBT_CD, "     // 警報識別CD
        +     "K.A_KEIHO_SIST_CD, "     // 警報識別詳細CD
        +     "K.A_TIKITANSISBT_CD, "   // 地気端子種別CD
        +     "K.A_SINSETU_FLG, "       // 新設中試験モードフラグ
        +     "S.A_SITEN_CD, "          // ブロック支店CD
        +     "S.A_EIGYO_CD, "          // 県域支店CD
        +     "S.A_SC_CD, "             // サービスセンタCD
        +     "S.A_BILL_ID, "           // ビルID
        +     "S.A_SISNKAI_CD "         // 資産管理会社CD
        + "FROM "
        +     "E_KEIHOR K "             // 警報履歴En
        +     "INNER JOIN "
        +     "E_SOTI S "
        +     "ON "
        +     "K.A_SOTI_ID = S.A_SOTI_ID "
        + "WHERE "
        +     "K.A_SOTI_ID = ? "
        +     "AND "
        +     "K.A_HE_HU_FLG = " + HeHuFlgConstants.GENERATING + " "
        +     "AND "
        +     "K.A_KEIHOUSBT_CD <= " + KeihouSbtCdConstants.ST + " "
        +     "AND "
        +     "K.A_KEIHOUSBT_CD <> " + KeihouSbtCdConstants.COMM_TROUBLE + " "
        +     "AND "
        +     "K.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.CHANGE_GROUND + " "
        +     "AND "
        +     "K.A_SHINDAN_G IS NULL "
        +     "AND "
        //CW22-7010SI修正開始
        //+     "K.A_KHAFU_DT >= ? "
        +     "K.A_KHAFU_DT >= TO_DATE(? , '"
              + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "') "
        //CW22-7010SI修正終了
        +     "AND "
        //故障管理ID:0000370 追加開始
        +     "K.A_KHAFU_DT <= TO_DATE(? , '"
              + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "') "
        +     "AND "
        //故障管理ID:0000370 追加終了
        +     "S.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON;
        //v2_2-22変更終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public CheckInfoDuringGetDAO(String newUserId) {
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
        return SQL;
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

        CheckInfoDuringGetBO paramBO = (CheckInfoDuringGetBO)bo;
        int index = 0;
        ps.setString(++index, paramBO.getSotiId());
        //CW22-7010SI修正開始
        //ps.setTimestamp(++index, paramBO.getKhatuDt());
        //CW22-7011SI修正開始
        //ps.setString(++index, new SimpleDateFormat("yyyyMMddhhmmss").format(paramBO.getKhatuDt()));
        ps.setString(++index, new SimpleDateFormat("yyyyMMddHHmmss").format(paramBO.getKhatuDt()));
        //CW22-7011SI修正終了
        //CW22-7010SI修正終了
        //故障管理ID:0000370 追加開始
        ps.setString(++index, new SimpleDateFormat("yyyyMMddHHmmss").format(paramBO.getOrgKhatuDt()));
        //故障管理ID:0000370 追加終了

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

        ArrayList list = new ArrayList();
        ResultSetWrap rsw =  new ResultSetWrap(rs);

        while (rsw.next()) {
            CheckInfoDuringGetBO row = new CheckInfoDuringGetBO();

            row.setKeihoId(rsw.getLong("A_KEIHO_ID")); // 警報ID
            row.setSotiId(rsw.getString("A_SOTI_ID")); // 監視装置ID
            row.setKeihouCd(rsw.getInt("A_KEIHOU_CD")); // 警報内容CD
            row.setKeihousbtCd(rsw.getInt("A_KEIHOUSBT_CD")); // 警報種別CD
            row.setTikitansisbtCd(rsw.getIntNull("A_TIKITANSISBT_CD")); // 地気端子種別CD
            row.setKeihoSibtCd(rsw.getInt("A_KEIHO_SIBT_CD")); // 警報識別CD
            row.setKeihoSistCd(rsw.getIntNull("A_KEIHO_SIST_CD")); // 警報識別詳細CD
            row.setSinsetuFlg(rsw.getInt("A_SINSETU_FLG")); // 新設中試験モードフラグ
            row.setSitenCd(rsw.getIntNull("A_SITEN_CD")); // ブロック支店CD
            row.setEigyoCd(rsw.getIntNull("A_EIGYO_CD")); // 県域支店CD
            row.setScCd(rsw.getIntNull("A_SC_CD")); // サービスセンタCD
            row.setBillId(rsw.getString("A_BILL_ID")); // ビルID
            row.setSisnkaiCd(rsw.getInt("A_SISNKAI_CD")); // 資産管理会社CD

            list.add(row);
        }

        return list;
    }
}

/*
 * $Log: CheckInfoDuringGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
