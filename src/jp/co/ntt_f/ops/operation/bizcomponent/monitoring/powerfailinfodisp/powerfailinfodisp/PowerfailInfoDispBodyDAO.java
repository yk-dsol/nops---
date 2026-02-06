package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.powerfailinfodisp.powerfailinfodisp;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.MoktkiKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.monitoring.powerfailinfodisp.powerfailinfodisp.PowerfailInfoDispBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 停電情報表示情報を取得する永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</P>
 * <p>[備 考] 共有親ビル情報を取得します。
 *            機能名称が「停電」→「受電形態」に変更されています。(v2_2-05)。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/xx/xx 初版。
 *            2007/01/26 v2_2-05 変更。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田島 邦彦
 * @author 2007/01/26 鄭林琳 v2_2-05 変更
 */
public class PowerfailInfoDispBodyDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailInfoDispBodyDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "停電情報表示";

    /**
     * ヒント句です。
     */
    // v2_2-05 変更開始
    //private static final String HINT =
    //                DBUtil.createSelHint("", "PowerfailInfoDispBodyDAO");
    private static final String HINT1 =
                    DBUtil.createSelHint("LEADING(TREE) INDEX(TREE E_BILL_TREE_N2)  INDEX(BILL E_KIKIBILL_N1) USE_NL(BILL) ", "PowerfailInfoDispBodyDAO");
    private static final String HINT2 =
                    DBUtil.createSelHint("LEADING(TREE) INDEX(TREE E_BILL_TREE_N1)  INDEX(BILL E_KIKIBILL_N1) USE_NL(BILL) ", "PowerfailInfoDispBodyDAO");
    // v2_2-05 変更終了    

    /**
     * 検索用の SQL 文です。
     */
    // v2_2-05 変更開始
    //private static final String SELECT_SQL =
    //    "SELECT "
    //    + HINT
    //    + " NVL(BILL.A_BILL_NM, '"                          // ビル名称
    //    + StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, 24)
    //    + "') A_BILL_NM"
    //    + ", NVL(BILL.A_BILL_KNM, '"                        // ビル読み仮名
    //    + PaddingCharConstants.DOUBLE_HYPHEN
    //    + "') A_BILL_KNM"
    //    + ", BILL.A_BLRANK_CD A_BLRANK_CD"                  // ビルランクＣＤ
    //    + ", NVL(SISN.A_SISNKAI_NM, '"                      // 資産管理会社名称
    //    + StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, 40)
    //    + "') A_SISNKAI_NM"
    //    + " FROM"
    //    + " E_BILL_TREE TREE"
    //    + ", E_KIKIBILL BILL"
    //    + ", E_SISNKAI SISN"
    //    + " WHERE"
    //    + " TREE.A_BILL_OYA_ID = ?"                         // 親ビルＩＤ
    //    + " AND TREE.A_MOKTKI_KBN = "                       // 目的区分 = 1:停電
    //    + MoktkiKbnCdConstants.POWER_FAIL
    //    + " AND TREE.A_BILL_KO_ID = BILL.A_BILL_ID(+)"      // ビルＩＤ
    //    + " AND " + GenyouFlgConstants.FLAG_ON              // 現用フラグ
    //    + " = BILL.A_GENYOU_FLG(+)"
    //    + " AND BILL.A_SISNKAI_CD = SISN.A_SISNKAI_CD(+)"   // 資産管理会社ＣＤ
    //    + " AND BILL.A_GENYOU_FLG = SISN.A_GENYOU_FLG(+)"   // 現用フラグ
    //    + " ORDER BY"
    //    + " BILL.A_BILL_KNM";                               // ビル読み仮名

    private static final String SELECT_SQL =
        "SELECT "
        + HINT1
        + " NVL(BILL.A_BILL_NM, '"                          // ビル名称
        + StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, 24)
        + "') A_BILL_NM"
        + ", NVL(BILL.A_BILL_KNM, '"                        // ビル読み仮名
        + PaddingCharConstants.DOUBLE_HYPHEN
        + "') A_BILL_KNM"
        + ", BILL.A_BLRANK_CD A_BLRANK_CD"                // ビルランクＣＤ
        + ", BILL.A_BILL_ID A_BILL_ID "                     // ビルＩＤ
        + " FROM"
        + " E_BILL_TREE TREE"
        + ", E_KIKIBILL BILL"
        + " WHERE"
        + " TREE.A_BILL_KO_ID = ?"                          // 受電形態情報要求電文・ビルID
        + " AND TREE.A_MOKTKI_KBN = "                       // 目的区分 = 1:停電
        + MoktkiKbnCdConstants.POWER_FAIL
        + " AND TREE.A_BILL_OYA_ID = BILL.A_BILL_ID(+)"     // ビルＩＤ
        + " AND " + GenyouFlgConstants.FLAG_ON              // 現用フラグ
        + " = BILL.A_GENYOU_FLG(+)"
        + " UNION"
        + " SELECT "
        + HINT2
        + " NVL(BILL.A_BILL_NM, '"                          // ビル名称
        + StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, 24)
        + "') A_BILL_NM"
        + ", NVL(BILL.A_BILL_KNM, '"                        // ビル読み仮名
        + PaddingCharConstants.DOUBLE_HYPHEN
        + "') A_BILL_KNM"
        + ", BILL.A_BLRANK_CD A_BLRANK_CD"                  // ビルランクＣＤ
        + ", BILL.A_BILL_ID A_BILL_ID "                     // ビルＩＤ
        + " FROM"
        + " E_BILL_TREE TREE"
        + ", E_KIKIBILL BILL"
        + " WHERE"
        + " TREE.A_BILL_OYA_ID = ?"                         // 受電形態情報要求電文・ビルID
        + " AND TREE.A_MOKTKI_KBN = "                       // 目的区分 = 1:停電
        + MoktkiKbnCdConstants.POWER_FAIL
        + " AND TREE.A_BILL_OYA_ID = BILL.A_BILL_ID(+)"     // ビルＩＤ
        + " AND " + GenyouFlgConstants.FLAG_ON              // 現用フラグ
        + " = BILL.A_GENYOU_FLG(+)"
        + " ORDER BY"
        + " A_BILL_KNM";                               // ビル読み仮名
    // v2_2-05 変更終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public PowerfailInfoDispBodyDAO(String userId) {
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

        PowerfailInfoDispBO paramBO = (PowerfailInfoDispBO) bo;
        int index = 0;

        ps.setString(++index, paramBO.getBilId());
		// v2_2-05 追加行
        ps.setString(++index, paramBO.getBilId());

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

        ArrayList lst = new ArrayList();
        while (rs.next()) {

            PowerfailInfoDispBO record = new PowerfailInfoDispBO();
            ResultSetWrap wrap = new ResultSetWrap(rs);

            //ビル名称
            record.setBilNm(rs.getString("A_BILL_NM"));
            //ビル読み仮名
            record.setBilKana(rs.getString("A_BILL_KNM"));
            //ビルランクＣＤ
            record.setBilRankCd(wrap.getIntNull("A_BLRANK_CD"));
            //v2_2-05 変更開始
            //資産管理会社名称（ビル）
            //record.setAsstManageNmBill(rs.getString("A_SISNKAI_NM"));
            //ビルＩＤ
            record.setBilId(wrap.getString("A_BILL_ID"));
            //v2_2-05 変更終了
            lst.add(record);
        }
        return lst;
    }
}

/*
 * $Log: PowerfailInfoDispBodyDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
