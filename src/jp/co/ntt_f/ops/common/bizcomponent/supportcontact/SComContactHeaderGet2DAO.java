package jp.co.ntt_f.ops.common.bizcomponent.supportcontact;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.TaiouSotiSbtCdConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.common.SComContactHeaderGetResBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 対応連絡先一覧のヘッダ情報取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[履 歴] 2006/02/21 CWK2-0089 SI3 リソース改善対応。
 *            2006/03/22 CWK2-0153 SI3 SQL改善対応対応。
 *            2006/05/03 CWK2-0208 SI4 対応。
 *            2006/09/15 CWK2-0170 MA 故障対応。
 *            2007/02/09 v2_2-18　変更。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 白石 昌照 初版
 * @author 2006/02/21 内海 淳 CWK2-0089 SI3 リソース改善対応
 * @author 2006/03/22 梅崎 聡 CWK2-0153 SI3 SQL改善対応
 * @author 2006/05/08 辻本 雅章 CWK2-0207 SI4 故障対応
 * @author 2006/09/15 武正 貴嗣 CWK2-0170 MA 故障対応
 * @author 2007/02/09 松島 寿 v2_2-18 変更
 */
public class SComContactHeaderGet2DAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComContactHeaderGet2DAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "対応連絡先一覧ヘッダ情報取得";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ビルランク（一般）です。
     */
    private static final int BLRANK_NORMAL = 2;

    // CWK2-0153 SI3 修正開始
//  /**
//   * ヒント句です。
//   */
//  private static final String HINT =
//                  DBUtil.createSelHint("", "SComContactHeaderGet2DAO");
//
//  /**
//   * ヒント句(E_SOTI)です。
//   */
//  private static final String HINT_SOTI =
//          DBUtil.createSelHint("INDEX(S E_SOTI_N1)", "SComContactHeaderGet2DAO");
//
//  /**
//   * ヒント句(E_CENTER_DIV)です。
//   */
//  private static final String HINT_CENTER_DIV =
//          DBUtil.createSelHint("INDEX(C E_CENTER_DIV_N1)", "SComContactHeaderGet2DAO");
//
//  /**
//   * ヒント句(E_XFER)です。
//   */
//  private static final String HINT_XFER =
//          DBUtil.createSelHint("INDEX(X E_XFER_N2)", "SComContactHeaderGet2DAO");
//
//  /**
//   * ヒント句(E_XFERUNIT)です。
//   */
//  private static final String HINT_XFERUNIT =
//          DBUtil.createSelHint("INDEX(X E_XFERUNIT_N1)", "SComContactHeaderGet2DAO");
//
//  /**
//   * ヒント句(E_KANNIRE)です。
//   */
//  private static final String HINT_KANNIRE =
//          DBUtil.createSelHint("INDEX(K E_KANNIRE_N1)", "SComContactHeaderGet2DAO");

    /**
     * ヒント句1です。
     */
    private static final String HINT1 = DBUtil.createSelHint(
            "INDEX(O E_SOTI_P) INDEX(R E_KEIHOR_P)",
            "SComContactHeaderGet2DAO");

    /**
     * ヒント句2です。
     */
    private static final String HINT2 = DBUtil.createSelHint(
            "INDEX(O E_CENTER_DIV_P) INDEX(R E_KEIHOR_P)",
            "SComContactHeaderGet2DAO");

    /**
     * ヒント句3です。
     */
    private static final String HINT3 = DBUtil.createSelHint(
            "INDEX(O E_XFER_P) INDEX(R E_KEIHOR_P)",
            "SComContactHeaderGet2DAO");

    /**
     * ヒント句4です。
     */
    private static final String HINT4 = DBUtil.createSelHint(
            "INDEX(O E_XFERUNIT_P) INDEX(R E_KEIHOR_P)",
            "SComContactHeaderGet2DAO");

    /**
     * ヒント句5です。
     */
    private static final String HINT5 = DBUtil.createSelHint(
            "INDEX(O E_KANNIRE_P) INDEX(R E_KEIHOR_P)",
            "SComContactHeaderGet2DAO");
    // CWK2-0153 SI3 修正終了

    // v2_2-18 追加開始
    /**
     * 対応IDのインデックスを使用したヒント句です。
     */
    private static final String HINT6 = DBUtil.createSelHint(
            "INDEX(E_TAIOU E_TAIOU_N6)",
            "SComContactHeaderGet2DAO");
    // v2_2-18 追加終了

    /**
     * SQL 文です。
     */
    private static final String SQL = "SELECT "
        // CWK2-0153 SI3 修正開始
//      + HINT
        + HINT1
        // CWK2-0153 SI3 修正終了
        +     " R.A_FLOOR_NM,"
        +     " R.A_FLOOR_CD,"
        +     " R.A_SITEN_RID,"
        +     " R.A_EIGYO_RID,"
        +     " R.A_SC_RID,"
        +     " R.A_SISNKAI_BK_RID,"
        +     " R.A_KSOUCHI_RID,"
        +     " R.A_SISNJGSH_CD,"
        +     " R.A_SISNJGSH_RID,"
        +     " R.A_BILL_RID, "
        +     " R.A_SISNKAI_SO_CD, "
        +     " R.A_SISNKAI_SO_RID,"
        +     " R.A_SOTI_ID,"

        +     " B.A_SITEN_NM,"
        +     " B.A_SITEN_CD,"
        +     " B.A_SITEN_RID AS A_SITEN_RID_EX,"

        +     " E.A_EIGYO_NM,"
        +     " E.A_EIGYO_CD,"
        +     " E.A_EIGYO_RID AS A_EIGYO_RID_EX,"

        +     " S.A_SC_NM,"
        +     " S.A_SC_CD,"
        +     " S.A_SC_RID AS A_SC_RID_EX,"

        // CWK2-0207 SI4 修正開始
        +     "'" + TaiouSotiSbtCdConstants.E_SOTI
                + "' AS " + SComContactHeaderGetResBO.TAIOU_SOTISBT_CD + ","
        // CWK2-0207 SI4 修正終了
        +     " O.A_SOT_NM1,"
        +     " O.A_SOT_NM2,"
        +     " O.A_GOKI,"
        +     " O.A_KSOUCHI_RID AS A_KSOUCHI_RID_EX,"

        +     " J.A_SISNJGSH_NM,"
        +     " J.A_SISNJGSH_RID AS A_SISNJGSH_RID_EX,"

        +     " I.A_BILL_KNM,"
        +     " I.A_BILL_ID,"
        +     " I.A_BLRANK_CD,"
        +     " I.A_BILL_NM,"
        +     " I.A_BILL_RID AS A_BILL_RID_EX, "

        +     " K.A_SISNKAI_NM AS A_SISNKAI_BK_NM,"
        +     " K.A_SISNKAI_RID AS A_SISNKAI_BK_RID_EX,"
        +     " K.A_SISNKAI_CD,"

        +     " L.A_SISNKAI_NM AS A_SISNKAI_SO_NM,"
        +     " L.A_SISNKAI_RID AS A_SISNKAI_SO_RID_EX,"

        +     " BR.A_BLRANK_NM, "
        +     " BR.A_BLRANK_CD AS A_BLRANK_CD_EX "

        + " FROM"
        +     " E_KEIHOR R,"
        // CWK2-0153 SI3 修正開始
//      + "(SELECT " + HINT_SOTI + " "
//      + "S.A_KSOUCHI_RID A_KSOUCHI_RID, "
//      + "S.A_SOTI_ID A_SOTI_ID, "
//      + "S.A_SOT_NM1 A_SOT_NM1, "
//      + "S.A_SOT_NM2 A_SOT_NM2, "
//      + "S.A_GOKI A_GOKI "
//  + "FROM "
//      + "E_SOTI S "
//  + "UNION "
//  + "SELECT " + HINT_CENTER_DIV + " "
//      + "C.A_CENTER_DIV_RID A_KSOUCHI_RID, "
//      + "C.A_CENTER_DIV_ID A_SOTI_ID, "
//      + "C.A_CENTER_DIV_C_NM A_SOT_NM1, "
//      + "C.A_CENTER_DIV_K_NM A_SOT_NM2, "
//      + "C.A_GOKI A_GOKI "
//  + "FROM "
//      + "E_CENTER_DIV C "
//  + "UNION "
//  + "SELECT " + HINT_XFER + " "
//      + "X.A_XFER_RID A_KSOUCHI_RID, "
//      + "X.A_XFER_ID A_SOTI_ID, "
//      + "X.A_XFER_CNM A_SOT_NM1, "
//      + "X.A_XFER_KNM A_SOT_NM2, "
//      + "X.A_GOKI A_GOKI "
//  + "FROM "
//      + "E_XFER X "
//  + "UNION "
//  + "SELECT " + HINT_XFERUNIT + " "
//      + "X.A_XFERUNIT_RID A_KSOUCHI_RID, "
//      + "X.A_XFERUNIT_ID A_SOTI_ID, "
//      + "X.A_XFERUNIT_CNM A_SOT_NM1, "
//      + "X.A_XFERUNIT_KNM A_SOT_NM2, "
//      + "X.A_GOKI A_GOKI "
//  + "FROM "
//      + "E_XFERUNIT X "
//  + "UNION "
//  + "SELECT " + HINT_KANNIRE + " "
//      + "K.A_KANNIRE_RID A_KSOUCHI_RID, "
//      + "K.A_KANNIRE_ID A_SOTI_ID, "
//      + "K.A_KANNIRE_CNM A_SOT_NM1, "
//      + "K.A_KANNIRE_KNM A_SOT_NM2, "
//      + "K.A_GOKI A_GOKI "
//  + "FROM "
//      + "E_KANNIRE K) O, "
        +     " E_SOTI O,"
        // CWK2-0153 SI3 修正終了
        +     " E_SITEN B,"
        +     " E_EIGYO E,"
        +     " E_SC S,"
        +     " E_KIKIBILL I,"
        +     "(SELECT TO_NUMBER(A_CODE_PROP) As A_BLRANK_CD, A_CODE_PROP_NM As A_BLRANK_NM "
        +     " FROM E_MULTIPURP_CODE WHERE A_MULTCODE_ID = '" + MultipurpCodeManager.BILL_RANK + "'"
        +     " AND A_YUKO_FROM_DT <= SYSDATE  AND A_YUKO_END_DT > SYSDATE) BR,"
        +     " E_SISNJGSH J,"
        +     " E_SISNKAI K,"
        +     " E_SISNKAI L"

        + " WHERE"
        +     " ? = R.A_KEIHO_ID"
        +     " AND R.A_SITEN_RID = B.A_SITEN_RID(+)"
        +     " AND R.A_EIGYO_RID = E.A_EIGYO_RID(+)"
        +     " AND R.A_SC_RID = S.A_SC_RID(+)"
        +     " AND R.A_SISNKAI_BK_RID = K.A_SISNKAI_RID(+)"
        +     " AND R.A_SISNKAI_SO_RID = L.A_SISNKAI_RID(+)"
        +     " AND R.A_KSOUCHI_RID = O.A_KSOUCHI_RID(+)"
        // CWK2-0170 MA 追加行
        +     " AND R.A_SOTI_ID = O.A_SOTI_ID(+)"
        +     " AND R.A_SISNJGSH_RID = J.A_SISNJGSH_RID(+)"
        +     " AND R.A_BILL_RID = I.A_BILL_RID(+)"
        // CWK2-0153 SI3 修正開始
//      +     " AND I.A_BLRANK_CD = BR.A_BLRANK_CD(+) ";
        +     " AND I.A_BLRANK_CD = BR.A_BLRANK_CD(+) "

        + " UNION "
        + " SELECT "
        + HINT2
        +     " R.A_FLOOR_NM,"
        +     " R.A_FLOOR_CD,"
        +     " R.A_SITEN_RID,"
        +     " R.A_EIGYO_RID,"
        +     " R.A_SC_RID,"
        +     " R.A_SISNKAI_BK_RID,"
        +     " R.A_KSOUCHI_RID,"
        +     " R.A_SISNJGSH_CD,"
        +     " R.A_SISNJGSH_RID,"
        +     " R.A_BILL_RID, "
        +     " R.A_SISNKAI_SO_CD, "
        +     " R.A_SISNKAI_SO_RID,"
        +     " R.A_SOTI_ID,"

        +     " B.A_SITEN_NM,"
        +     " B.A_SITEN_CD,"
        +     " B.A_SITEN_RID AS A_SITEN_RID_EX,"

        +     " E.A_EIGYO_NM,"
        +     " E.A_EIGYO_CD,"
        +     " E.A_EIGYO_RID AS A_EIGYO_RID_EX,"

        +     " S.A_SC_NM,"
        +     " S.A_SC_CD,"
        +     " S.A_SC_RID AS A_SC_RID_EX,"

        // CWK2-0207 SI4 修正開始
        +     "'" + TaiouSotiSbtCdConstants.E_CENTER_DIV
                + "' AS " + SComContactHeaderGetResBO.TAIOU_SOTISBT_CD + ","
        // CWK2-0207 SI4 修正終了
        +     " O.A_CENTER_DIV_C_NM AS A_SOT_NM1,"
        +     " O.A_CENTER_DIV_K_NM AS A_SOT_NM2,"
        +     " O.A_GOKI,"
        +     " O.A_CENTER_DIV_RID AS A_KSOUCHI_RID_EX,"

        +     " J.A_SISNJGSH_NM,"
        +     " J.A_SISNJGSH_RID AS A_SISNJGSH_RID_EX,"

        +     " I.A_BILL_KNM,"
        +     " I.A_BILL_ID,"
        +     " I.A_BLRANK_CD,"
        +     " I.A_BILL_NM,"
        +     " I.A_BILL_RID AS A_BILL_RID_EX, "

        +     " K.A_SISNKAI_NM AS A_SISNKAI_BK_NM,"
        +     " K.A_SISNKAI_RID AS A_SISNKAI_BK_RID_EX,"
        +     " K.A_SISNKAI_CD,"

        +     " L.A_SISNKAI_NM AS A_SISNKAI_SO_NM,"
        +     " L.A_SISNKAI_RID AS A_SISNKAI_SO_RID_EX,"

        +     " BR.A_BLRANK_NM, "
        +     " BR.A_BLRANK_CD AS A_BLRANK_CD_EX "

        + " FROM"
        +     " E_KEIHOR R,"
        +     " E_CENTER_DIV O,"
        +     " E_SITEN B,"
        +     " E_EIGYO E,"
        +     " E_SC S,"
        +     " E_KIKIBILL I,"
        +     "(SELECT TO_NUMBER(A_CODE_PROP) As A_BLRANK_CD, A_CODE_PROP_NM As A_BLRANK_NM "
        +     " FROM E_MULTIPURP_CODE WHERE A_MULTCODE_ID = '" + MultipurpCodeManager.BILL_RANK + "'"
        +     " AND A_YUKO_FROM_DT <= SYSDATE  AND A_YUKO_END_DT > SYSDATE) BR,"
        +     " E_SISNJGSH J,"
        +     " E_SISNKAI K,"
        +     " E_SISNKAI L"

        + " WHERE"
        +     " ? = R.A_KEIHO_ID"
        +     " AND R.A_SITEN_RID = B.A_SITEN_RID(+)"
        +     " AND R.A_EIGYO_RID = E.A_EIGYO_RID(+)"
        +     " AND R.A_SC_RID = S.A_SC_RID(+)"
        +     " AND R.A_SISNKAI_BK_RID = K.A_SISNKAI_RID(+)"
        +     " AND R.A_SISNKAI_SO_RID = L.A_SISNKAI_RID(+)"
        +     " AND R.A_KSOUCHI_RID = O.A_CENTER_DIV_RID(+)"
        // CWK2-0170 MA 追加行
        +     " AND R.A_SOTI_ID = O.A_CENTER_DIV_ID(+)"
        +     " AND R.A_SISNJGSH_RID = J.A_SISNJGSH_RID(+)"
        +     " AND R.A_BILL_RID = I.A_BILL_RID(+)"
        +     " AND I.A_BLRANK_CD = BR.A_BLRANK_CD(+) "

        + " UNION "
        + " SELECT "
        + HINT3
        +     " R.A_FLOOR_NM,"
        +     " R.A_FLOOR_CD,"
        +     " R.A_SITEN_RID,"
        +     " R.A_EIGYO_RID,"
        +     " R.A_SC_RID,"
        +     " R.A_SISNKAI_BK_RID,"
        +     " R.A_KSOUCHI_RID,"
        +     " R.A_SISNJGSH_CD,"
        +     " R.A_SISNJGSH_RID,"
        +     " R.A_BILL_RID, "
        +     " R.A_SISNKAI_SO_CD, "
        +     " R.A_SISNKAI_SO_RID,"
        +     " R.A_SOTI_ID,"

        +     " B.A_SITEN_NM,"
        +     " B.A_SITEN_CD,"
        +     " B.A_SITEN_RID AS A_SITEN_RID_EX,"

        +     " E.A_EIGYO_NM,"
        +     " E.A_EIGYO_CD,"
        +     " E.A_EIGYO_RID AS A_EIGYO_RID_EX,"

        +     " S.A_SC_NM,"
        +     " S.A_SC_CD,"
        +     " S.A_SC_RID AS A_SC_RID_EX,"

        // CWK2-0207 SI4 修正開始
        +     "'" + TaiouSotiSbtCdConstants.E_XFER
                + "' AS " + SComContactHeaderGetResBO.TAIOU_SOTISBT_CD + ","
        // CWK2-0207 SI4 修正終了
        +     " O.A_XFER_CNM AS A_SOT_NM1,"
        +     " O.A_XFER_KNM AS A_SOT_NM2,"
        +     " O.A_GOKI,"
        +     " O.A_XFER_RID AS A_KSOUCHI_RID_EX,"

        +     " J.A_SISNJGSH_NM,"
        +     " J.A_SISNJGSH_RID AS A_SISNJGSH_RID_EX,"

        +     " I.A_BILL_KNM,"
        +     " I.A_BILL_ID,"
        +     " I.A_BLRANK_CD,"
        +     " I.A_BILL_NM,"
        +     " I.A_BILL_RID AS A_BILL_RID_EX, "

        +     " K.A_SISNKAI_NM AS A_SISNKAI_BK_NM,"
        +     " K.A_SISNKAI_RID AS A_SISNKAI_BK_RID_EX,"
        +     " K.A_SISNKAI_CD,"

        +     " L.A_SISNKAI_NM AS A_SISNKAI_SO_NM,"
        +     " L.A_SISNKAI_RID AS A_SISNKAI_SO_RID_EX,"

        +     " BR.A_BLRANK_NM, "
        +     " BR.A_BLRANK_CD AS A_BLRANK_CD_EX "

        + " FROM"
        +     " E_KEIHOR R,"
        +     " E_XFER O,"
        +     " E_SITEN B,"
        +     " E_EIGYO E,"
        +     " E_SC S,"
        +     " E_KIKIBILL I,"
        +     "(SELECT TO_NUMBER(A_CODE_PROP) As A_BLRANK_CD, A_CODE_PROP_NM As A_BLRANK_NM "
        +     " FROM E_MULTIPURP_CODE WHERE A_MULTCODE_ID = '" + MultipurpCodeManager.BILL_RANK + "'"
        +     " AND A_YUKO_FROM_DT <= SYSDATE  AND A_YUKO_END_DT > SYSDATE) BR,"
        +     " E_SISNJGSH J,"
        +     " E_SISNKAI K,"
        +     " E_SISNKAI L"

        + " WHERE"
        +     " ? = R.A_KEIHO_ID"
        +     " AND R.A_SITEN_RID = B.A_SITEN_RID(+)"
        +     " AND R.A_EIGYO_RID = E.A_EIGYO_RID(+)"
        +     " AND R.A_SC_RID = S.A_SC_RID(+)"
        +     " AND R.A_SISNKAI_BK_RID = K.A_SISNKAI_RID(+)"
        +     " AND R.A_SISNKAI_SO_RID = L.A_SISNKAI_RID(+)"
        +     " AND R.A_KSOUCHI_RID = O.A_XFER_RID(+) "
        // CWK2-0170 MA 追加行
        +     " AND R.A_SOTI_ID = O.A_XFER_ID(+)"
        +     " AND R.A_SISNJGSH_RID = J.A_SISNJGSH_RID(+)"
        +     " AND R.A_BILL_RID = I.A_BILL_RID(+)"
        +     " AND I.A_BLRANK_CD = BR.A_BLRANK_CD(+) "

        + " UNION "
        + " SELECT "
        + HINT4
        +     " R.A_FLOOR_NM,"
        +     " R.A_FLOOR_CD,"
        +     " R.A_SITEN_RID,"
        +     " R.A_EIGYO_RID,"
        +     " R.A_SC_RID,"
        +     " R.A_SISNKAI_BK_RID,"
        +     " R.A_KSOUCHI_RID,"
        +     " R.A_SISNJGSH_CD,"
        +     " R.A_SISNJGSH_RID,"
        +     " R.A_BILL_RID, "
        +     " R.A_SISNKAI_SO_CD, "
        +     " R.A_SISNKAI_SO_RID,"
        +     " R.A_SOTI_ID,"

        +     " B.A_SITEN_NM,"
        +     " B.A_SITEN_CD,"
        +     " B.A_SITEN_RID AS A_SITEN_RID_EX,"

        +     " E.A_EIGYO_NM,"
        +     " E.A_EIGYO_CD,"
        +     " E.A_EIGYO_RID AS A_EIGYO_RID_EX,"

        +     " S.A_SC_NM,"
        +     " S.A_SC_CD,"
        +     " S.A_SC_RID AS A_SC_RID_EX,"

        // CWK2-0207 SI4 修正開始
        +     "'" + TaiouSotiSbtCdConstants.E_XFERUNIT
                + "' AS " + SComContactHeaderGetResBO.TAIOU_SOTISBT_CD + ","
        // CWK2-0207 SI4 修正終了
        +     " O.A_XFERUNIT_CNM AS A_SOT_NM1,"
        +     " O.A_XFERUNIT_KNM AS A_SOT_NM2,"
        +     " O.A_GOKI,"
        +     " O.A_XFERUNIT_RID AS A_KSOUCHI_RID_EX,"

        +     " J.A_SISNJGSH_NM,"
        +     " J.A_SISNJGSH_RID AS A_SISNJGSH_RID_EX,"

        +     " I.A_BILL_KNM,"
        +     " I.A_BILL_ID,"
        +     " I.A_BLRANK_CD,"
        +     " I.A_BILL_NM,"
        +     " I.A_BILL_RID AS A_BILL_RID_EX, "

        +     " K.A_SISNKAI_NM AS A_SISNKAI_BK_NM,"
        +     " K.A_SISNKAI_RID AS A_SISNKAI_BK_RID_EX,"
        +     " K.A_SISNKAI_CD,"

        +     " L.A_SISNKAI_NM AS A_SISNKAI_SO_NM,"
        +     " L.A_SISNKAI_RID AS A_SISNKAI_SO_RID_EX,"

        +     " BR.A_BLRANK_NM, "
        +     " BR.A_BLRANK_CD AS A_BLRANK_CD_EX "

        + " FROM"
        +     " E_KEIHOR R,"
        +     " E_XFERUNIT O,"
        +     " E_SITEN B,"
        +     " E_EIGYO E,"
        +     " E_SC S,"
        +     " E_KIKIBILL I,"
        +     "(SELECT TO_NUMBER(A_CODE_PROP) As A_BLRANK_CD, A_CODE_PROP_NM As A_BLRANK_NM "
        +     " FROM E_MULTIPURP_CODE WHERE A_MULTCODE_ID = '" + MultipurpCodeManager.BILL_RANK + "'"
        +     " AND A_YUKO_FROM_DT <= SYSDATE  AND A_YUKO_END_DT > SYSDATE) BR,"
        +     " E_SISNJGSH J,"
        +     " E_SISNKAI K,"
        +     " E_SISNKAI L"

        + " WHERE"
        +     " ? = R.A_KEIHO_ID"
        +     " AND R.A_SITEN_RID = B.A_SITEN_RID(+)"
        +     " AND R.A_EIGYO_RID = E.A_EIGYO_RID(+)"
        +     " AND R.A_SC_RID = S.A_SC_RID(+)"
        +     " AND R.A_SISNKAI_BK_RID = K.A_SISNKAI_RID(+)"
        +     " AND R.A_SISNKAI_SO_RID = L.A_SISNKAI_RID(+)"
        +     " AND R.A_KSOUCHI_RID = O.A_XFERUNIT_RID(+) "
        // CWK2-0170 MA 追加行
        +     " AND R.A_SOTI_ID = O.A_XFERUNIT_ID(+)"
        +     " AND R.A_SISNJGSH_RID = J.A_SISNJGSH_RID(+)"
        +     " AND R.A_BILL_RID = I.A_BILL_RID(+)"
        +     " AND I.A_BLRANK_CD = BR.A_BLRANK_CD(+) "

        + " UNION "
        + " SELECT "
        + HINT5
        +     " R.A_FLOOR_NM,"
        +     " R.A_FLOOR_CD,"
        +     " R.A_SITEN_RID,"
        +     " R.A_EIGYO_RID,"
        +     " R.A_SC_RID,"
        +     " R.A_SISNKAI_BK_RID,"
        +     " R.A_KSOUCHI_RID,"
        +     " R.A_SISNJGSH_CD,"
        +     " R.A_SISNJGSH_RID,"
        +     " R.A_BILL_RID, "
        +     " R.A_SISNKAI_SO_CD, "
        +     " R.A_SISNKAI_SO_RID,"
        +     " R.A_SOTI_ID,"

        +     " B.A_SITEN_NM,"
        +     " B.A_SITEN_CD,"
        +     " B.A_SITEN_RID AS A_SITEN_RID_EX,"

        +     " E.A_EIGYO_NM,"
        +     " E.A_EIGYO_CD,"
        +     " E.A_EIGYO_RID AS A_EIGYO_RID_EX,"

        +     " S.A_SC_NM,"
        +     " S.A_SC_CD,"
        +     " S.A_SC_RID AS A_SC_RID_EX,"

        // CWK2-0207 SI4 修正開始
        +     "'" + TaiouSotiSbtCdConstants.E_KANNIRE
                + "' AS " + SComContactHeaderGetResBO.TAIOU_SOTISBT_CD + ","
        // CWK2-0207 SI4 修正終了
        +     " O.A_KANNIRE_CNM AS A_SOT_NM1,"
        +     " O.A_KANNIRE_KNM  AS A_SOT_NM2,"
        +     " O.A_GOKI,"
        +     " O.A_KANNIRE_RID AS A_KSOUCHI_RID_EX,"

        +     " J.A_SISNJGSH_NM,"
        +     " J.A_SISNJGSH_RID AS A_SISNJGSH_RID_EX,"

        +     " I.A_BILL_KNM,"
        +     " I.A_BILL_ID,"
        +     " I.A_BLRANK_CD,"
        +     " I.A_BILL_NM,"
        +     " I.A_BILL_RID AS A_BILL_RID_EX, "

        +     " K.A_SISNKAI_NM AS A_SISNKAI_BK_NM,"
        +     " K.A_SISNKAI_RID AS A_SISNKAI_BK_RID_EX,"
        +     " K.A_SISNKAI_CD,"

        +     " L.A_SISNKAI_NM AS A_SISNKAI_SO_NM,"
        +     " L.A_SISNKAI_RID AS A_SISNKAI_SO_RID_EX,"

        +     " BR.A_BLRANK_NM, "
        +     " BR.A_BLRANK_CD AS A_BLRANK_CD_EX "

        + " FROM"
        +     " E_KEIHOR R,"
        +     " E_KANNIRE O,"
        +     " E_SITEN B,"
        +     " E_EIGYO E,"
        +     " E_SC S,"
        +     " E_KIKIBILL I,"
        +     "(SELECT TO_NUMBER(A_CODE_PROP) As A_BLRANK_CD, A_CODE_PROP_NM As A_BLRANK_NM "
        +     " FROM E_MULTIPURP_CODE WHERE A_MULTCODE_ID = '" + MultipurpCodeManager.BILL_RANK + "'"
        +     " AND A_YUKO_FROM_DT <= SYSDATE  AND A_YUKO_END_DT > SYSDATE) BR,"
        +     " E_SISNJGSH J,"
        +     " E_SISNKAI K,"
        +     " E_SISNKAI L"

        + " WHERE"
        +     " ? = R.A_KEIHO_ID"
        +     " AND R.A_SITEN_RID = B.A_SITEN_RID(+)"
        +     " AND R.A_EIGYO_RID = E.A_EIGYO_RID(+)"
        +     " AND R.A_SC_RID = S.A_SC_RID(+)"
        +     " AND R.A_SISNKAI_BK_RID = K.A_SISNKAI_RID(+)"
        +     " AND R.A_SISNKAI_SO_RID = L.A_SISNKAI_RID(+)"
        +     " AND R.A_KSOUCHI_RID = O.A_KANNIRE_RID(+) "
        // CWK2-0170 MA 追加行
        +     " AND R.A_SOTI_ID = O.A_KANNIRE_ID(+)"
        +     " AND R.A_SISNJGSH_RID = J.A_SISNJGSH_RID(+)"
        +     " AND R.A_BILL_RID = I.A_BILL_RID(+)"
        +     " AND I.A_BLRANK_CD = BR.A_BLRANK_CD(+) ";
        // CWK2-0153 SI3 修正終了

    // v2_2-18 追加開始
    /**
     * 検索用の SQL 文です。
     * 警報ＩＤから対応基本情報.対応基本ＩＤを取得します。
     */
    private static final String SELECT_SQL_TAIO =
        "SELECT" + HINT6 + " "
        + "A_TAIOU_ID "
        + "FROM E_TAIOU "
        + "WHERE A_KEIHO_ID = ? ";
    // v2_2-18 追加終了

    /**
     * <p>[概 要] 検索処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 結果が取得できなかった場合は空の Collection が戻ります。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public Collection select(DBConnection conn, IBusinessObject bo) throws SQLException {

        PreparedStatement pstmt = null;
        ResultSet rs = null;
        ArrayList lst = new ArrayList();
        HashMap record  = null;

        // リクエストを取得
        SComContactHeaderGetResBO req = (SComContactHeaderGetResBO)bo;

        try {
            pstmt = conn.prepareStatement(SQL);
            // select条件句を設定します。
            pstmt.setLong(1, Long.parseLong(String.valueOf(req.getKeihoId())));
            // CWK2-0153 SI3 修正開始
            pstmt.setLong(2, Long.parseLong(String.valueOf(req.getKeihoId())));
            pstmt.setLong(3, Long.parseLong(String.valueOf(req.getKeihoId())));
            pstmt.setLong(4, Long.parseLong(String.valueOf(req.getKeihoId())));
            pstmt.setLong(5, Long.parseLong(String.valueOf(req.getKeihoId())));
            // CWK2-0153 SI3 修正終了

            // 検索を実行
            rs = pstmt.executeQuery();
            ResultSetWrap wrap = new ResultSetWrap(rs);

            // 検索結果をBOに格納
            // CWK2-0170 MA 修正開始
//            if (rs.next()) {
            // 0レコードか5レコードの取得(データを取得すればループを抜ける。
            int dataCnt = 0;
            while (rs.next()) {
                // 装置ＩＤが指定されて、装置名称が取得できない場合
                if ((req.getSotiId() != null && wrap.getString("A_SOT_NM1") != null
                 || req.getSotiId() == null) || dataCnt == 4) {
                    // CWK2-0170 MA 修正終了

                    record = new HashMap();

                    // ブロック支店履歴ID
                    record.put(SComContactHeaderGetResBO.A_SITEN_RID,
                        wrap.getString(SComContactHeaderGetResBO.A_SITEN_RID));

                    // 支店名称
                    String wkStr = wrap.getString("A_SITEN_NM");
                    if (wkStr == null) {
                        if (wrap.getString("A_SITEN_RID") != null && wrap.getString("A_SITEN_RID_EX") == null) {
                            wkStr = "？？？？？";
                        } else  {
                            wkStr = "－";
                        }
                    }
                    record.put(SComContactHeaderGetResBO.SITEN_NM, wkStr);

                    // 県域支店履歴ID
                    record.put(SComContactHeaderGetResBO.A_EIGYO_RID,
                        wrap.getString(SComContactHeaderGetResBO.A_EIGYO_RID));

                    // 県域名称
                    wkStr = wrap.getString("A_EIGYO_NM");
                    if (wkStr == null) {
                        if (wrap.getString("A_EIGYO_RID") != null && wrap.getString("A_EIGYO_RID_EX") == null) {
                            wkStr = "？？？？？";
                        } else  {
                            wkStr = "－";
                        }
                    }
                    record.put(SComContactHeaderGetResBO.EIGYO_NM, wkStr);

                    // サービスセンタ履歴ID
                    record.put(SComContactHeaderGetResBO.A_SC_RID,
                        wrap.getString(SComContactHeaderGetResBO.A_SC_RID));

                    // サービスセンタ名称
                    wkStr = wrap.getString("A_SC_NM");
                    if (wkStr == null) {
                        if (wrap.getString("A_SC_RID") != null && wrap.getString("A_SC_RID_EX") == null) {
                            wkStr = "？？？？？？？？？？";
                        } else  {
                            wkStr = "－";
                        }
                    }
                    record.put(SComContactHeaderGetResBO.SC_NM, wkStr);

                    // ビル履歴ID
                    record.put(SComContactHeaderGetResBO.A_BILL_RID,
                        wrap.getString(SComContactHeaderGetResBO.A_BILL_RID));

                    // ビル名称
                    wkStr = wrap.getString("A_BILL_NM");
                    if (wkStr == null) {
                        if (wrap.getString("A_BILL_RID") != null && wrap.getString("A_BILL_RID_EX") == null) {
                            wkStr = "？？？？？？？？？？？？";
                        } else  {
                            wkStr = "－";
                        }
                    }
                    int intBilRankCd = wrap.getIntNull("A_BLRANK_CD");     // ビルランク
                    String strBillRankNm = wrap.getString("A_BLRANK_NM");
                    if (strBillRankNm == null) {
                        if (wrap.getString("A_BLRANK_CD") != null && wrap.getString("A_BLRANK_CD_EX") == null) {
                            strBillRankNm = "？";
                        } else  {
                            strBillRankNm = "";
                        }
                    } else if (intBilRankCd != BLRANK_NORMAL) {
                        if (wrap.getString("A_BILL_NM") != null) {
                            wkStr = strBillRankNm + wkStr;
                        }
                    }
                    record.put(SComContactHeaderGetResBO.BILL_TA_NM, wkStr);

                    // ビルID
                    record.put(SComContactHeaderGetResBO.BILL_ID, wrap.getString("A_BILL_ID"));

                    // ビル読み仮名
                    wkStr = wrap.getString("A_BILL_KNM");
                    if (wrap.getString("A_BILL_NM") != null) {
                        if (wkStr == null) {
                            if (wrap.getString("A_BILL_RID") != null && wrap.getString("A_BILL_RID_EX") == null) {
                                wkStr = "？？？？？？？？？？？？？？？？？？？？？？？？？？？？？？";
                            } else  {
                                wkStr = "－";
                            }
                        }
                    }
                    record.put(SComContactHeaderGetResBO.BILL_KNM, wkStr);

                    // フロアCD
                    record.put(SComContactHeaderGetResBO.A_FLOOR_CD,
                        wrap.getString(SComContactHeaderGetResBO.A_FLOOR_CD));

                    // フロア名称(混在)
                    wkStr = wrap.getString("A_FLOOR_NM");
                    if (wkStr == null) {
                        wkStr = "－";
                    }
                    record.put(SComContactHeaderGetResBO.FLOOR_TA_NM, wkStr);

                    // フロア名称
                    wkStr = wrap.getString(SComContactHeaderGetResBO.A_FLOOR_NM);
                    if (wkStr == null) {
                        wkStr = "－";
                    }
                    record.put(SComContactHeaderGetResBO.A_FLOOR_NM, wkStr);

                    // 設備・号器
                    record.put(SComContactHeaderGetResBO.GOKI, wrap.getString("A_GOKI"));

                    // 監視装置履歴ＩＤ
                    //キーがKSOUCHI_RIDとしてMapにPutされている。他のDAOクラスとの共通化のため、
                    //下にキーをA_KSOUCHI_RIDとしてPutする一文を追加する。
                    //キーKSOUCHI_RIDで取得しているメソッドがあると困るため、そちらも残したままにしておく。
                    record.put(SComContactHeaderGetResBO.KSOUCHI_RID, wrap.getString("A_KSOUCHI_RID"));
                    record.put(SComContactHeaderGetResBO.A_KSOUCHI_RID,
                        wrap.getString(SComContactHeaderGetResBO.A_KSOUCHI_RID));

                    //監視装置ID
                    record.put(SComContactHeaderGetResBO.A_SOTI_ID,
                        wrap.getString(SComContactHeaderGetResBO.A_SOTI_ID));

                    // CWK2-0207 SI4 修正開始
                    record.put(SComContactHeaderGetResBO.TAIOU_SOTISBT_CD,
                            wrap.getString(SComContactHeaderGetResBO.TAIOU_SOTISBT_CD));
                    // CWK2-0207 SI4 修正終了
                    // 監視装置名称（共有）
                    wkStr = wrap.getString("A_SOT_NM1");
                    if (wkStr == null) {
                        if (wrap.getString("A_KSOUCHI_RID") != null && wrap.getString("A_KSOUCHI_RID_EX") == null) {
                            wkStr = "？？？？？？？？？？？？？？？";
                        } else  {
                            wkStr = "－";
                        }
                    }
                    record.put(SComContactHeaderGetResBO.TAIOU_SOT_NM, wkStr);

                    // 監視装置名称（個別）
                    wkStr = wrap.getString("A_SOT_NM2");
                    if (wkStr == null) {
                        wkStr = "";
                    }
                    record.put(SComContactHeaderGetResBO.SOT_NM2, wkStr);

                    // 資産管理会社履歴ＩＤ（ビル）
                    record.put(SComContactHeaderGetResBO.A_SISNKAI_BK_RID,
                        wrap.getString(SComContactHeaderGetResBO.A_SISNKAI_BK_RID));

                    // 資産管理会社ＣＤ（ビル）
                    record.put(SComContactHeaderGetResBO.A_SISNKAI_CD,
                        wrap.getString(SComContactHeaderGetResBO.A_SISNKAI_CD));

                    // ビル資産管理会社名称
                    wkStr = wrap.getString("A_SISNKAI_BK_NM");
                    if (wkStr == null) {
                        if (wrap.getString("A_SISNKAI_BK_RID") != null
                                && wrap.getString("A_SISNKAI_BK_RID_EX") == null) {
                            wkStr = "？？？？？？？？？？？？？？？？？？？？";
                        } else  {
                            wkStr = "－";
                        }
                    }
                    record.put(SComContactHeaderGetResBO.SISNKAI_NM, wkStr);

                    // 資産管理会社履歴ＩＤ（設備）
                    // キーがSISNKAI_SO_RIDとしてMapにPutされている。他のDAOクラスとの共通化のため、
                    // 下にキーをA_SISNKAI_SO_RIDとしてPutする一文を追加する。
                    // キーSISNKAI_SO_RIDで取得しているメソッドがあると困るため、そちらも残したままにしておく。
                    record.put(SComContactHeaderGetResBO.SISNKAI_SO_RID, rs.getString("A_SISNKAI_SO_RID"));
                    record.put(SComContactHeaderGetResBO.A_SISNKAI_SO_RID,
                        wrap.getString(SComContactHeaderGetResBO.A_SISNKAI_SO_RID));

                    // 資産管理会社名称（設備）
                    wkStr = wrap.getString("A_SISNKAI_SO_NM");
                    if (wkStr == null) {
                        if (wrap.getString("A_SISNKAI_SO_RID") != null
                                && wrap.getString("A_SISNKAI_SO_RID_EX") == null) {
                            wkStr = "？？？？？？？？？？？？？？？？？？？？";
                        } else  {
                            wkStr = "－";
                        }
                    }
                    record.put(SComContactHeaderGetResBO.SISNKAI_SO_NM, wkStr);

                    // 資産管理会社CD（設備）
                    record.put(SComContactHeaderGetResBO.A_SISNKAI_SO_CD,
                        wrap.getString(SComContactHeaderGetResBO.A_SISNKAI_SO_CD));

                    // 設備資産管理事業所
                    wkStr = wrap.getString("A_SISNJGSH_NM");
                    if (wkStr == null) {
                        if (wrap.getString("A_SISNJGSH_RID") != null && wrap.getString("A_SISNJGSH_RID_EX") == null) {
                            wkStr = "？？？？？？？？？？？？？？？？？？？？";
                        } else  {
                            wkStr = "－";
                        }
                    }
                    record.put(SComContactHeaderGetResBO.SISNJGSH_NM, wkStr);

                    // 資産管理事業所履歴ID
                    record.put(SComContactHeaderGetResBO.A_SISNJGSH_RID,
                        wrap.getString(SComContactHeaderGetResBO.A_SISNJGSH_RID));

                    // 資産管理事業所CD
                    record.put(SComContactHeaderGetResBO.A_SISNJGSH_CD,
                        wrap.getString(SComContactHeaderGetResBO.A_SISNJGSH_CD));

                    // リストに検索結果を1件追加します。
                    lst.add(record);
                    // CWK2-0170 MA 追加行
                    break;
                }
                dataCnt++;
            }

            // 検索結果を取得する（ヘッダーは１件目のみ必要なので、２件目以降は無視）
            // CWK2-0207 SI4 修正開始
//            if (lst != null && lst.size() > 0) {
//                record = (HashMap)lst.get(0);
//            } else {
//                record = new HashMap();
//            }
            // CWK2-0170 MA 削除開始
//            if (lst != null && lst.size() > 0) {
//                record = (HashMap) lst.get(0);
//                lst.clear();
//                lst.add(record);
//            }
            // CWK2-0170 MA 削除終了
            // CWK2-0207 SI4 修正終了

            // CWK2-0207 SI4 修正開始
            // 対応装置種別ＣＤはＵＮＩＯＮＳＱＬにて取得する。
//            // BOを作成します。
//            SComSupportBasicEntryBO basicBo = new SComSupportBasicEntryBO();
//
//            // ビルID
//            basicBo.setBillId(req.getBillId());
//            // 監視装置ID
//            basicBo.setSotiId(req.getSotiId());
//            //CWK2-0089 SI3 リソース改善 削除開始
//            //// 警報内容ID
//            //basicBo.setKeihouCd((int)req.getKeihoId());
//            //CWK2-0089 SI3 リソース改善 削除終了
//            // 資産管理会社ＣＤ
//            if (record.get(SComContactHeaderGetResBO.SISNKAI_CD) != null) {
//                basicBo.setSisnkaiSoCd(Integer.parseInt((String)record.get(SComContactHeaderGetResBO.SISNKAI_CD)));
//            } else {
//                basicBo.setSisnkaiSoCd(0);
//            }
//            // 資産管理事業所ＣＤ
//            if (record.get(SComContactHeaderGetResBO.SISNJGSH_CD) != null) {
//                basicBo.setSisnjgshCd(Integer.parseInt((String)record.get(SComContactHeaderGetResBO.SISNJGSH_CD)));
//            } else {
//                basicBo.setSisnjgshCd(0);
//            }
//            // エリア区分ＣＤ
//            basicBo.setSitenCd(req.getSitenCd());
//            // 県域ＣＤ
//            basicBo.setEigyoCd(req.getEigyoCd());
//            // サービスセンタＣＤ
//            basicBo.setScCd(req.getScCd());
//            // フロアＣＤ
//            if (record.get(SComContactHeaderGetResBO.FLOOR_CD) != null) {
//                basicBo.setFloorCd(Integer.parseInt((String)record.get(SComContactHeaderGetResBO.FLOOR_CD)));
//            } else {
//                basicBo.setFloorCd(0);
//            }
//
//            SComItemNameSetDAO itemDao = new SComItemNameSetDAO();
//
//            ArrayList list = (ArrayList)itemDao.select(conn, basicBo);
//
//
//            // 対応装置種別ＣＤを取得します。
//            record.put(SComContactHeaderGetResBO.TAIOU_SOTISBT_CD,
//                    Integer.toString(((SComSupportBasicEntryBO)list.get(0)).getTaiouSotiSbtCd()));
//
//            // 先頭の一行のみ渡します。
//            lst.clear();
//            lst.add(record);
            // CWK2-0207 SI4 修正終了

        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(req.getUserId(), e);
                }
            }
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(req.getUserId(), e);
                }
            }
        }
        return lst;
    }

    /**
     * <p>[概 要] 警報ＩＤに紐付く対応情報検索処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-18 追加。</p>
     * @param conn DBConnection オブジェクト
     * @param bo IBusinessObject ビジネスオブジェクト
     * @return 該当レコードが検索結果 存在しない場合、null ,存在する場合対応基本ＩＤ。
     * @throws SQLException データベースアクセスエラーの場合
     */
    public Long selectTaiou(DBConnection conn, IBusinessObject bo)
            throws SQLException {
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        Long taiouId = null;

        //リクエストを取得
        SComContactHeaderGetResBO req = (SComContactHeaderGetResBO)bo;
        pstmt = conn.prepareStatement(SELECT_SQL_TAIO);
        pstmt.setLong(1, req.getKeihoId());
        try {
            rs = pstmt.executeQuery();
            while (rs.next()) {
                ResultSetWrap wrap = new ResultSetWrap(rs);
                taiouId = new Long(wrap.getString("A_TAIOU_ID"));
            }
            return taiouId;
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(req.getUserId(), e);
                }
            }
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(req.getUserId(), e);
                }
            }
        }
    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザーＩＤ
     * @param e 警告ログの出力原因となった例外
     */
    private void writeWarningLog(String userId, Exception e) {
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(userId);
        logHelper.setMessageId(RELEASE_ERROR);
        logHelper.setException(e);
        logHelper.writeLog();
    }
}

/*
 * $Log: SComContactHeaderGet2DAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
