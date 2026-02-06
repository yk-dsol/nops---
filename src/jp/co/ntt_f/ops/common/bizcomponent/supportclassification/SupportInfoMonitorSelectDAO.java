package jp.co.ntt_f.ops.common.bizcomponent.supportclassification;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 対応分類情報検索（監視装置）のDAOクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 監視サーバ、通信サーバ共通利用</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/12/12　v3_2-35　新規
 *            2008/03/19　CW32-0369SI 修正
 *            2012/11/08　CWII-1741SI 修正</p>
 * <p>Copyright(c) 2007, 2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/12 李 哲換 v3_2-35 初版
 * @author 2008/03/19 李 哲換 CW32-0369SI 修正
 * @author 2012/11/08 林 範そく CWII-1741 SIバグ修正
 */
public final class SupportInfoMonitorSelectDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportInfoMonitorSelectDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "計測しきい値逸脱対応分類情報取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil
          .createSelHint(
            // CWII-1741 SI 修正開始
            //" LEADING(E_TAIOUBUNRUI_SET_JO) "
            //  + "INDEX(E_TAIOUBUNRUI_SET_JO E_TAIOUBUNRUI_SET_JO_N5) "
              " NO_EXPAND LEADING(E_TAIOUBUNRUI_SET_JO) "
              + "INDEX(E_TAIOUBUNRUI_SET_JO E_TAIOUBUNRUI_SET_JO_N6) "
            // CWII-1741 SI 修正終了
              + "INDEX(E_TAIOUBUNRUI_MEI E_TAIOUBUNRUI_MEI_P) "
              + "INDEX(E_SISNKAI E_SISNKAI_N1) USE_NL(E_SISNKAI E_TAIOUBUNRUI_MEI)",
            "SupportInfoMonitorSelectDAO");
    /**
     * ヒント句１です。
     */
    private static final String HINT1 = DBUtil.createSelHint(
            "INDEX(E_SOTI E_SOTI_N13)", "");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =

        " SELECT"
        + "    MIN.A_TAIOUBUNRUI_CD, "
        + "    MIN.A_TAIOUBUNRUI_NM "
        + "    FROM "
        + "    ( "
        + " SELECT " + HINT
        + "          E_TAIOUBUNRUI_SET_JO.A_TAIOUBUNRUI_CD AS A_TAIOUBUNRUI_CD, "
        + "          E_TAIOUBUNRUI_MEI.A_TAIOUBUNRUI_NM AS A_TAIOUBUNRUI_NM, "
        + "          E_TAIOUBUNRUI_MEI.A_TAIOUBUNRUI_YUSEN AS A_TAIOUBUNRUI_YUSEN "
        + "      FROM "
        + "          E_TAIOUBUNRUI_SET_JO, "
        + "          E_TAIOUBUNRUI_MEI, "
        + "          E_SISNKAI, "
        + "          (SELECT " + HINT1
        + "              E_SOTI.A_SOTIGN_CD AS A_SOTIGN_CD, "
        + "              E_SOTI.A_SOTISBT_CD AS A_SOTISBT_CD "
        + "           FROM "
        + "              E_SOTI "
        + "           WHERE "
        + "              E_SOTI.A_SOTI_ID = ?"// 電文の監視装置ID
        + "            AND "
        + "              E_SOTI.A_GENYOU_FLG = 1 "
        + "          ) E_SOTI_INFO "
        + "      WHERE "
        + "                E_TAIOUBUNRUI_SET_JO.A_TAIOUBUNRUI_CD = E_TAIOUBUNRUI_MEI.A_TAIOUBUNRUI_CD "
        + "              AND "
        + "              E_SISNKAI.A_SISNKAI_CD = ? "    // 電文の資産管理会社CD(装置)
        + "              AND "
        + "                E_SISNKAI.A_GYK_FLG = 0 "
        + "              AND "
        + "                E_SISNKAI.A_GENYOU_FLG = 1 "
        + "              AND "
        //CW32-0369SI 修正行
        //+ "               (E_TAIOUBUNRUI_SET_JO.A_SISNKAI_BILL_CDW = E_SISNKAI.A_SISNKAI_CD "
        + "               (E_TAIOUBUNRUI_SET_JO.A_SISNKAI_BILL_CDW = ? "    // 入力パラメータの資産管理会社CD(ビル)
        + "                OR "
        + "                E_TAIOUBUNRUI_SET_JO.A_SISNKAI_BILL_CDW = 999) "
        + "              AND "
        //CW32-0369SI 修正行
        //+ "              (E_TAIOUBUNRUI_SET_JO.A_SISNKAI_SOT_CDW = ? "    // 電文・資産管理会社CD(装置)
        + "              (E_TAIOUBUNRUI_SET_JO.A_SISNKAI_SOT_CDW = E_SISNKAI.A_SISNKAI_CD "
        + "                OR "
        + "                E_TAIOUBUNRUI_SET_JO.A_SISNKAI_SOT_CDW = 999) "
        + "              AND "
        + "               (E_TAIOUBUNRUI_SET_JO.A_SOTIGN_CDW = E_SOTI_INFO.A_SOTIGN_CD "
        + "                OR "
        + "                E_TAIOUBUNRUI_SET_JO.A_SOTIGN_CDW = 999) "
        + "              AND "
        + "               (E_TAIOUBUNRUI_SET_JO.A_SOTISBT_CDW = E_SOTI_INFO.A_SOTISBT_CD "
        + "                OR "
        + "                E_TAIOUBUNRUI_SET_JO.A_SOTISBT_CDW = 9999) "
        + "              AND "
        + "              (E_TAIOUBUNRUI_SET_JO.A_BILL_IDW = ?"     // 電文・ビルID
        + "               OR "
        + "               E_TAIOUBUNRUI_SET_JO.A_BILL_IDW = '999999999999999999999999999999999') "
        + "              AND "
        + "              (E_TAIOUBUNRUI_SET_JO.A_SOTI_IDW = ? "    // 電文・監視装置ID
        + "               OR "
        + "               E_TAIOUBUNRUI_SET_JO.A_SOTI_IDW = '999999999999999999999999999999999') "
        + "              AND "
        + "              (E_TAIOUBUNRUI_SET_JO.A_KEIHOUSBT_CDW = ?    "// 電文・警報種別CD
        + "               OR "
        + "               E_TAIOUBUNRUI_SET_JO.A_KEIHOUSBT_CDW = 9999) "
        + "              AND "
        + "              (E_TAIOUBUNRUI_SET_JO.A_KEIHOU_CDW = ? "    // 電文・警報内容CD
        + "               OR "
        + "               E_TAIOUBUNRUI_SET_JO.A_KEIHOU_CDW = 999999) "
        + "              AND "
        + "              (E_TAIOUBUNRUI_SET_JO.A_KEIHO_SIBT_CDW = ? "    // 電文・警報識別CD
        + "               OR "
        + "               E_TAIOUBUNRUI_SET_JO.A_KEIHO_SIBT_CDW = 99) "
        + "              AND "
        + "              (E_TAIOUBUNRUI_SET_JO.A_KEIHO_SIST_CDW = ?"    // 電文・警報識別詳細CD
        + "                OR "
        + "                E_TAIOUBUNRUI_SET_JO.A_KEIHO_SIST_CDW = 999) "
        + "    ORDER BY E_TAIOUBUNRUI_MEI.A_TAIOUBUNRUI_YUSEN "        //対応優先の昇順
        + "    ) MIN "
        + "    WHERE "
        + "      ROWNUM = 1"; // 最初の1件

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public SupportInfoMonitorSelectDAO(String newUserId) {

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
    protected PreparedStatement setParameter
                    (PreparedStatement ps, IBusinessObject bo) throws SQLException {

        SupportInfoSelectInputBO supportInfoSelectBO = (SupportInfoSelectInputBO)bo;

        //監視装置ID
        ps.setString(1, supportInfoSelectBO.getSotiId());
        //CW32-0369SI 修正開始
        //資産管理会社CD(ビル)
        //ps.setShort(2, supportInfoSelectBO.getSisnkaiBillCd());
        //資産管理会社CD(装置)
        //ps.setShort(3, supportInfoSelectBO.getSisnkaiSotCdw());
        //資産管理会社CD(装置)
        ps.setShort(2, supportInfoSelectBO.getSisnkaiSotCdw());
        //資産管理会社CD(ビル)
        ps.setShort(3, supportInfoSelectBO.getSisnkaiBillCd());
        //CW32-0369SI 修正終了
        //ビルID
        ps.setString(4, supportInfoSelectBO.getBillIdw());
        //監視装置ID
        ps.setString(5, supportInfoSelectBO.getSotiId());
        //警報種別CD
        ps.setInt(6, supportInfoSelectBO.getKeihousbtCdw());
        //警報内容CD
        ps.setInt(7, supportInfoSelectBO.getKeihouCdw());
        //警報識別CD
        ps.setInt(8, supportInfoSelectBO.getKeihoSibtCdw());
        //警報識別詳細CD
        ps.setInt(9, supportInfoSelectBO.getKeihoSistCdw());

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

        if (rsW.next()) {

            SupportInfoSelectResultBO bo = new SupportInfoSelectResultBO();

            //監視上限しきい値対応分類ＣＤ
            bo.setTaioubunruiCd(rsW.getShortNull("A_TAIOUBUNRUI_CD"));
            // 監視上限対応分類名称
            bo.setTaioubunruiNm(rsW.getString("A_TAIOUBUNRUI_NM"));

            lst.add(bo);
        } else {
            SupportInfoSelectResultBO bo = new SupportInfoSelectResultBO();

            //対応分類ＣＤ
            bo.setTaioubunruiCd(NullValueConstants.SHORT_NULL);
            //対応分類名称
            bo.setTaioubunruiNm("");

            lst.add(bo);
        }
        return lst;
    }

}

/*
 * $Log: SupportInfoMonitorSelectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
