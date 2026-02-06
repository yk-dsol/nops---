package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.alarmreevaluation;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 発生中警報取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/12 CWK2-0223 SI3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 梅崎 聡
 * @author 2006/04/12 前田 淳子 CWK2-0223 SI3 SQL改善
 * @author 2006/07/06 広瀬 直之 CWK2-0057PT2
 */
public class UdgenAlarmGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: UdgenAlarmGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(UdgenAlarmGetDAO.class);

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "発生中警報取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "UdgenAlarmGetDAO");

    // CWK2-0223 SI3 追加開始
    /**
     * ヒント句です。
     */
    private static final String HINT_04 =
        DBUtil.createSelHint("INDEX(C E_KANNI_SYUU_N2) INDEX(B E_XFERUNIT_N1) INDEX(A E_KEIHO_N8) USE_NL(A B C)",
                             "UdgenAlarmGetDAO");
    // CWK2-0223 SI3 追加終了

    // CWK2-0223 SI3 修正開始
//    /**
//     * 検索用の SQL(SELECT句) 文です。
//     */
//    private static final String SELECT_SQL =
//              "SELECT "
//            + HINT
//            + " B.A_BILL_ID SOTI_BILL_ID, "
//            + " A.A_KEIHO_ID, "
//            + " A.A_BILL_ID, "
//            + " A.A_SOTI_ID, "
//            + " A.A_KEIHOUSBT_CD, "
//            + " A.A_TIKITANSISBT_CD, "
//            + " A.A_KEIHO_SIBT_CD, "
//            + " A.A_KEIHO_SIST_CD, "
//            + " A.A_MB_FLG, "
//            + " A.A_TIDENMSK_FLG, "
//            + " A.A_KEIHO_MSK_FLG ";

    /**
     * 検索用の SQL(SELECT句) 文です。
     */
    private static final String SELECT_SQL = "SELECT ";

    /**
     * 検索用の SQL(カラム句) 文です。
     */
    private static final String COL_SQL =
              " B.A_BILL_ID SOTI_BILL_ID, "
            + " A.A_KEIHO_ID, "
            + " A.A_BILL_ID, "
            + " A.A_SOTI_ID, "
            + " A.A_KEIHOUSBT_CD, "
            + " A.A_TIKITANSISBT_CD, "
            + " A.A_KEIHO_SIBT_CD, "
            + " A.A_KEIHO_SIST_CD, "
            + " A.A_MB_FLG, "
            + " A.A_TIDENMSK_FLG, "
            + " A.A_KEIHO_MSK_FLG ";
    // CWK2-0223 SI3 修正終了

    /**
     * 検索用の SQL(FROM句) 文です。
     */
    private static final String FROM_SQL_01 =
              "FROM "
            + "E_KEIHO A, "         // 発生中警報
            + "E_XFER B ";          // 情報転送装置

    /**
     * 検索用の SQL(FROM句) 文です。
     */
    private static final String FROM_SQL_02 =
              "FROM "
            + "E_KEIHO A, "         // 発生中警報
            + "E_XFERUNIT B ";      // 情報転送装置ユニット

    /**
     * 検索用の SQL(FROM句) 文です。
     */
    // CWK2-0057PT2 修正開始
    //private static final String FROM_SQL_03 =
    //          "FROM "
    //        + "E_KEIHO A, "         // 発生中警報
    //        + "E_XFERUNIT B, "      // 情報転送装置ユニット
    //        + "E_SOTI C ";          // 監視装置
    private static final String FROM_SQL_03 =
        "FROM "
      + "E_KEIHO A, "         // 発生中警報
      + "E_XFERUNIT B ";      // 情報転送装置ユニット
    // CWK2-0057PT2 修正終了

    /**
     * 検索用の SQL(FROM句) 文です。
     */
    private static final String FROM_SQL_04 =
              "FROM "
            + "E_KEIHO A, "         // 発生中警報
            + "E_XFERUNIT B, "      // 情報転送装置ユニット
            + "E_KANNI_SYUU C ";    // 簡易RE収容情報

    /**
     * 検索用の SQL(FROM句) 文です。
     */
    private static final String FROM_SQL_05 =
              "FROM "
            + "E_KEIHO A, "         // 発生中警報
            + "E_SOTI B, "          // 監視装置
            + "E_XFER C ";          // 情報転送装置

    /**
     * 検索用の SQL(FROM句) 文です。
     */
    private static final String FROM_SQL_06 =
              "FROM "
            + "E_KEIHO A, "         // 発生中警報
            + "E_SOTI B ";          // 監視装置

    /**
     * 検索用の SQL(FROM句) 文です。
     */
    private static final String FROM_SQL_07 =
              "FROM "
            + "E_KEIHO A, "         // 発生中警報
            + "E_SOTI B, "          // 監視装置
            + "E_KANNI_SYUU C ";    // 簡易RE収容情報

    /**
     * 検索用の SQL(FROM句) 文です。
     */
    private static final String FROM_SQL_08 =
              "FROM "
            + "E_KEIHO A, "         // 発生中警報
            + "E_XFER B, "          // 情報転送装置
            + "E_KANNI_SYUU C ";    // 簡易RE収容情報

    /**
     * 検索用の SQL(WHERE句) 文です。
     */
    private static final String WHERE_SQL_01 =
              "WHERE "
            +     " B.A_XFER_ID = ? "
            + " AND B.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
            + " AND A.A_SOTI_ID = B.A_CENTER_DIV_ID "
            + " AND A.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.COMM_TROUBLE
            + " AND A.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.COMM_TROUBLE
            + " AND (A.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.BASE_ERROR
            +     " OR A.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.MURE_COMM_ERROR + ')';

    /**
     * 検索用の SQL(WHERE句) 文です。
     */
    private static final String WHERE_SQL_02 =
              "WHERE "
            +     " B.A_XFERUNIT_ID = ? "
            + " AND B.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
            + " AND A.A_SOTI_ID = B.A_CENTER_DIV_ID "
            + " AND A.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.COMM_TROUBLE
            + " AND A.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.COMM_TROUBLE
            + " AND (A.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.BASE_ERROR
            +     " OR A.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.MURE_COMM_ERROR + ')';

    /**
     * 検索用の SQL(WHERE句) 文です。
     */
    // CWK2-0057PT2 修正開始
    //private static final String WHERE_SQL_03 =
    //          "WHERE "
    //        +     " B.A_XFERUNIT_ID = ? "
    //        + " AND B.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
    //        + " AND A.A_SOTI_ID = B.A_XFER_ID "
    //        + " AND C.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
    //        + " AND A.A_SOTI_ID = C.A_XFER_ID "
    //        + " AND A.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.COMM_TROUBLE
    //        + " AND A.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.COMM_TROUBLE
    //        + " AND (A.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.RE_COMM_ERROR
    //        +     " OR A.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.BIZ_RGLT + ')';
    private static final String WHERE_SQL_03 =
        "WHERE "
      +     " B.A_XFERUNIT_ID = ? "
      + " AND B.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
      + " AND A.A_SOTI_ID = B.A_XFER_ID "
      + " AND A.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.COMM_TROUBLE
      + " AND A.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.COMM_TROUBLE
      + " AND (A.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.RE_COMM_ERROR
      +     " OR A.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.BIZ_RGLT + ')';
    // CWK2-0057PT2 終了開始

    /**
     * 検索用の SQL(WHERE句) 文です。
     */
    private static final String WHERE_SQL_04 =
              "WHERE "
            +     " B.A_XFERUNIT_ID = ? "
            + " AND B.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
            + " AND C.A_XFER_ID = B.A_XFER_ID "
            + " AND A.A_SOTI_ID = C.A_KANNIRE_ID ";

    /**
     * 検索用の SQL(WHERE句) 文です。
     */
    private static final String WHERE_SQL_05 =
              "WHERE "
            +     " B.A_SOTI_ID = ? "
            + " AND B.A_XFER_ID = C.A_XFER_ID "
            + " AND B.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
            + " AND C.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
            + " AND A.A_SOTI_ID = C.A_CENTER_DIV_ID "
            + " AND A.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.COMM_TROUBLE
            + " AND A.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.COMM_TROUBLE
            + " AND (A.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.BASE_ERROR
            +     " OR A.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.MURE_COMM_ERROR + ')';

    /**
     * 検索用の SQL(WHERE句) 文です。
     */
    private static final String WHERE_SQL_06 =
              "WHERE "
            +     " B.A_SOTI_ID = ? "
            + " AND B.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
            + " AND A.A_SOTI_ID = B.A_XFER_ID "
            + " AND A.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.COMM_TROUBLE
            + " AND A.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.COMM_TROUBLE
            + " AND (A.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.RE_COMM_ERROR
            +     " OR A.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.BIZ_RGLT + ')';

    /**
     * 検索用の SQL(WHERE句) 文です。
     */
    private static final String WHERE_SQL_07 =
              "WHERE "
            +     " B.A_SOTI_ID = ? "
            + " AND B.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
            + " AND A.A_SOTI_ID = B.A_XFERUNIT_ID "
            + " AND A.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.COMM_TROUBLE
            + " AND A.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.COMM_TROUBLE
            + " AND (A.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.SLU_COMM_ERROR
            +     " OR A.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.MLU_COMM_ERROR
            +     " OR A.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.FU_COMM_ERROR + ')';

    /**
     * 検索用の SQL(WHERE句) 文です。
     */
    private static final String WHERE_SQL_08 =
              "WHERE "
            +     " B.A_SOTI_ID = ? "
            + " AND B.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
            + " AND C.A_XFER_ID = B.A_XFER_ID "
            + " AND A.A_SOTI_ID = C.A_KANNIRE_ID ";

    /**
     * 検索用の SQL(WHERE句) 文です。
     */
    private static final String WHERE_SQL_09 =
              "WHERE "
            +     " B.A_XFER_ID = ? "
            + " AND C.A_XFER_ID = B.A_XFER_ID "
            + " AND A.A_SOTI_ID = C.A_KANNIRE_ID "
            + " AND B.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public UdgenAlarmGetDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] SQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 検索結果
     */
    public String createSql(IBusinessObject bo) {

        UdgenAlarmGetBO paramBo = (UdgenAlarmGetBO) bo;

        StringBuffer sql = new StringBuffer();

        sql.append(SELECT_SQL);

        if (paramBo.getProcDiv() == 1) {

            // RE装置追加・MURE通信異常、基板異常の取得
            // CWK2-0223 SI3 追加開始
            sql.append(HINT);
            sql.append(COL_SQL);
            // CWK2-0223 SI3 追加終了
            sql.append(FROM_SQL_01);
            sql.append(WHERE_SQL_01);

        } else if (paramBo.getProcDiv() == 2) {

            // ユニット装置追加・上位のMURE通信異常、基板異常の取得
            // CWK2-0223 SI3 追加開始
            sql.append(HINT);
            sql.append(COL_SQL);
            // CWK2-0223 SI3 追加終了
            sql.append(FROM_SQL_02);
            sql.append(WHERE_SQL_02);

        } else if (paramBo.getProcDiv() == 3) {

            // ユニット装置追加・上位のRE通信異常、業務規制
            // CWK2-0223 SI3 追加開始
            sql.append(HINT);
            sql.append(COL_SQL);
            // CWK2-0223 SI3 追加終了
            sql.append(FROM_SQL_03);
            sql.append(WHERE_SQL_03);

        } else if (paramBo.getProcDiv() == 4) {

            // ユニット装置追加・上位簡易REのB系警報の取得
            // CWK2-0223 SI3 追加開始
            sql.append(HINT_04);
            sql.append(COL_SQL);
            // CWK2-0223 SI3 追加終了
            sql.append(FROM_SQL_04);
            sql.append(WHERE_SQL_04);

        } else if (paramBo.getProcDiv() == 5) {

            // 監視装置追加・上位のMURE通信異常、基板異常の取得
            // CWK2-0223 SI3 追加開始
            sql.append(HINT);
            sql.append(COL_SQL);
            // CWK2-0223 SI3 追加終了
            sql.append(FROM_SQL_05);
            sql.append(WHERE_SQL_05);

        } else if (paramBo.getProcDiv() == 6) {

            // 監視装置追加・上位のRE通信異常、業務規制
            // CWK2-0223 SI3 追加開始
            sql.append(HINT);
            sql.append(COL_SQL);
            // CWK2-0223 SI3 追加終了
            sql.append(FROM_SQL_06);
            sql.append(WHERE_SQL_06);

        } else if (paramBo.getProcDiv() == 7) {

            // 監視装置追加・上位のユニット通信異常の取得
            // CWK2-0223 SI3 追加開始
            sql.append(HINT);
            sql.append(COL_SQL);
            // CWK2-0223 SI3 追加終了
            sql.append(FROM_SQL_06);
            sql.append(WHERE_SQL_07);

        } else if (paramBo.getProcDiv() == 8) {

            // 監視装置追加・上位簡易REのB系警報の取得
            // CWK2-0223 SI3 追加開始
            sql.append(HINT);
            sql.append(COL_SQL);
            // CWK2-0223 SI3 追加終了
            sql.append(FROM_SQL_07);
            sql.append(WHERE_SQL_08);

        } else if (paramBo.getProcDiv() == 9) {

            // RE装置追加・簡易REのB系警報の追加
            // CWK2-0223 SI3 追加開始
            sql.append(HINT);
            sql.append(COL_SQL);
            // CWK2-0223 SI3 追加終了
            sql.append(FROM_SQL_08);
            sql.append(WHERE_SQL_09);
        }

        return sql.toString();
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps PreparedStatementオブジェクト
     * @param bo ビジネスオブジェクト
     * @return PreparedStatementオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo)
                                                            throws SQLException {
        UdgenAlarmGetBO paramBo = (UdgenAlarmGetBO) bo;

        if (paramBo.getProcDiv() == 1) {
            // データ作成対象ID
            ps.setString(1, paramBo.getDataSatblId());

        } else if (paramBo.getProcDiv() == 9) {

            // 情報転送装置ID
            ps.setString(1, paramBo.getXferId());

        } else {
            // 監視装置ID
            ps.setString(1, paramBo.getSotiId());
        }

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs ResultSetオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {
        List list = new ArrayList();
        while (rs.next()) {
            UdgenAlarmGetBO row = new UdgenAlarmGetBO();
            ResultSetWrap wrap = new ResultSetWrap(rs);
            // ビルID(装置)
            row.setSotiBilId(rs.getString("SOTI_BILL_ID"));
            // 警報ID
            row.setKeihoId(rs.getLong("A_KEIHO_ID"));
            // ビルID
            row.setBilId(rs.getString("A_BILL_ID"));
            // 監視装置ID
            row.setSotiId(rs.getString("A_SOTI_ID"));
            // 警報種別CD
            row.setKeihousbtCd(rs.getInt("A_KEIHOUSBT_CD"));
            // 地気端子種別CD
            row.setTikitansisbtCd(wrap.getIntNull("A_TIKITANSISBT_CD"));
            // 警報識別CD
            row.setKeihoSibtCd(rs.getInt("A_KEIHO_SIBT_CD"));
            // 警報識別詳細CD
            row.setKeihoSistCd(wrap.getIntNull("A_KEIHO_SIST_CD"));
            // M系・簡易RE識別フラグ
            row.setMbFlg(rs.getInt("A_MB_FLG"));
            // 停電マスクフラグ
            row.setTidenmskFlg(rs.getInt("A_TIDENMSK_FLG"));
            // 警報マスクフラグ
            row.setKeihoMskFlg(rs.getInt("A_KEIHO_MSK_FLG"));
            list.add(row);
        }
        return list;
    }
}

/*
 * $Log: UdgenAlarmGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
