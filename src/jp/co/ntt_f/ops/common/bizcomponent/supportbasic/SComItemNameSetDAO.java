package jp.co.ntt_f.ops.common.bizcomponent.supportbasic;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
//CWK2-0176PT2 削除
//import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.TaiouSotiSbtCdConstants;
import jp.co.ntt_f.ops.message.cs.support.common.SComSupportBasicEntryBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 対応基本和名取得クラスです。</p>
 * <p>[詳 細] 対応情報登録に使用する項目(主に和名）を取得してBOに設定するデータアクセスオブジェクトです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1</p>
 * <p>[履 歴] 2005/12/08 CWK2-0254PT 対応。
 *            2006/06/28 CWK2-0176PT2 対応。
 *            2017/06/15 III-V1-4 対応。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 瀬尾 高史 初版
 * @author 2006/06/28 内海 淳 CWK2-0176PT2 対応
 * @author 2017/06/15 小池 弘幸 III-V1-4 変更
 */
public class SComItemNameSetDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComItemNameSetDAO.java,v 1.2 2017/06/20 04:33:11 h-koike Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SComItemNameSetDAO.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "対応基本和名取得";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    //CWK2-0176PT2 削除開始
    ///**
    // * ヒント句です。
    // */
    //private static final String HINT = DBUtil.createSelHint("", "SComItemNameSetDAO");
    //CWK2-0176PT2 削除終了

    //CWK2-0176PT2 削除開始
    ///**
    // * ヒント句(E_SISNKAI)です。
    // */
    //private static final String HINT_SISNKAI = DBUtil.createSelHint("INDEX(H_TBL E_SISNKAI_N2)", "SComItemNameSetDAO");
    //CWK2-0176PT2 削除終了

    /**
     * ヒント句(E_SOTI)です。
     */
    private static final String HINT_SOTI = DBUtil.createSelHint("INDEX(S E_SOTI_N1)", "SComItemNameSetDAO");

    /**
     * ヒント句(E_CENTER_DIV)です。
     */
    private static final String HINT_CENTER_DIV = DBUtil.createSelHint("INDEX(C E_CENTER_DIV_N1)", "SComItemNameSetDAO");

    /**
     * ヒント句(E_XFER)です。
     */
    private static final String HINT_XFER = DBUtil.createSelHint("INDEX(X E_XFER_N2)", "SComItemNameSetDAO");

    /**
     * ヒント句(E_XFERUNIT)です。
     */
    private static final String HINT_XFERUNIT = DBUtil.createSelHint("INDEX(X E_XFERUNIT_N1)", "SComItemNameSetDAO");

    /**
     * ヒント句(E_KANNIRE)です。
     */
    private static final String HINT_KANNIRE = DBUtil.createSelHint("INDEX(K E_KANNIRE_N1)", "SComItemNameSetDAO");

    //CWK2-0176PT2 削除開始
    ///**
    // * 対応基本登録用の SQL 文です。
    // */
    //private static final String SEL_SQL_NM =
    //    "SELECT " + HINT_SISNKAI + " "
    //        + "B_TBL.A_BILL_NM BILL_NM, "
    //        + "B_TBL.A_BILL_RID BILL_RID, "
    //        + "B_TBL.A_TOKUTEI_ON_FLG TOKUTEI_ON_FLG, "
    //        + "C_TBL.A_SOT_NM1 SOT_NM1, "
    //        + "C_TBL.A_SOT_NM2 SOT_NM2, "
    //        + "C_TBL.A_GOKI GOKI, "
    //        + "C_TBL.A_KSOUCHI_RID KSOUCHI_RID, "
    //        + "C_TBL.A_TAIOU_SOTISBT_CD TAIOU_SOTISBT_CD, "
    //        + "C_TBL.A_UNIT_SU UNIT_SU, "
    //        + "C_TBL.A_SISNJGHB_CD SISNJGHB_CD, "
    //        + "C_TBL.A_SISNJGBU_CD SISNJGBU_CD, "
    //        + "D_TBL.A_FLOOR_NM FLOOR_NM, "
    //        + "E_TBL.A_KEIHOU_NM KEIHOU_NM, "
    //        + "F_TBL.A_SISNKAI_RID SOTI_SISNKAI_RID, "
    //        + "F_TBL.A_SISNKAI_NM SOTI_SISNKAI_NM, "
    //        + "G_TBL.A_SISNJGSH_RID SISNJGSH_RID, "
    //        + "G_TBL.A_SISNJGSH_NM SISNJGSH_NM, "
    //        + "H_TBL.A_SISNKAI_RID BILL_SISNKAI_RID, "
    //        + "I_TBL.A_SITEN_RID SITEN_RID, "
    //        + "J_TBL.A_EIGYO_RID EIGYO_RID, "
    //        + "K_TBL.A_SC_RID SC_RID "
    //    + "FROM "
    //        + "(SELECT " + HINT + " "
    //            + "? AS BILL_ID, "
    //            + "? AS SOTI_ID, "
    //            + "? AS KEIHOU_CD, "
    //            + "? AS SISNKAI_CD, "
    //            + "? AS SISNJGSH_CD, "
    //            + "? AS SITEN_CD, "
    //            + "? AS EIGYO_CD, "
    //            + "? AS SC_CD, "
    //            + "? AS FLOOR_CD "
    //        + "FROM "
    //            + "DUAL) TMP_TBL, "
    //        + "E_KIKIBILL B_TBL, "
    //        + "(SELECT " + HINT_SOTI + " "
    //            + "S.A_KSOUCHI_RID A_KSOUCHI_RID, "
    //            + "S.A_SOTI_ID A_SOTI_ID, "
    //            + "S.A_SOT_NM1 A_SOT_NM1, "
    //            + "S.A_SOT_NM2 A_SOT_NM2, "
    //            + "S.A_GOKI A_GOKI, "
    //            + TaiouSotiSbtCdConstants.E_SOTI + " A_TAIOU_SOTISBT_CD, "
    //            + "DECODE(S.A_UNIT_SYU_MDT, NULL, NULL, S.A_UNIT_SU) A_UNIT_SU, "
    //            + "S.A_SISNJGHB_CD A_SISNJGHB_CD, "
    //            + "S.A_SISNJGBU_CD A_SISNJGBU_CD "
    //        + "FROM "
    //            + "E_SOTI S "
    //        + "WHERE "
    //            + "S.A_SOTI_ID = ? AND "
    //            + "S.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
    //        + "UNION "
    //        + "SELECT " + HINT_CENTER_DIV + " "
    //            + "C.A_CENTER_DIV_RID A_KSOUCHI_RID, "
    //            + "C.A_CENTER_DIV_ID A_SOTI_ID, "
    //            + "C.A_CENTER_DIV_C_NM A_SOT_NM1, "
    //            + "C.A_CENTER_DIV_K_NM A_SOT_NM2, "
    //            + "C.A_GOKI A_GOKI, "
    //            + TaiouSotiSbtCdConstants.E_CENTER_DIV + " A_TAIOU_SOTISBT_CD, "
    //            + "NULL A_UNIT_SU, "
    //            + "C.A_SISNJGHB_CD A_SISNJGHB_CD, "
    //            + "C.A_SISNJGBU_CD A_SISNJGBU_CD "
    //        + "FROM "
    //            + "E_CENTER_DIV C "
    //        + "WHERE "
    //            + "C.A_CENTER_DIV_ID = ? AND "
    //            + "C.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
    //        + "UNION "
    //        + "SELECT " + HINT_XFER + " "
    //            + "X.A_XFER_RID A_KSOUCHI_RID, "
    //            + "X.A_XFER_ID A_SOTI_ID, "
    //            + "X.A_XFER_CNM A_SOT_NM1, "
    //            + "X.A_XFER_KNM A_SOT_NM2, "
    //            + "X.A_GOKI A_GOKI, "
    //            + TaiouSotiSbtCdConstants.E_XFER + " A_TAIOU_SOTISBT_CD, "
    //            + "NULL A_UNIT_SU, "
    //            + "X.A_SISNJGHB_CD A_SISNJGHB_CD, "
    //            + "X.A_SISNJGBU_CD A_SISNJGBU_CD "
    //        + "FROM "
    //            + "E_XFER X "
    //        + "WHERE "
    //            + "X.A_XFER_ID = ? AND "
    //            + "X.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
    //        + "UNION "
    //        + "SELECT " + HINT_XFERUNIT + " "
    //            + "X.A_XFERUNIT_RID A_KSOUCHI_RID, "
    //            + "X.A_XFERUNIT_ID A_SOTI_ID, "
    //            + "X.A_XFERUNIT_CNM A_SOT_NM1, "
    //            + "X.A_XFERUNIT_KNM A_SOT_NM2, "
    //            + "X.A_GOKI A_GOKI, "
    //            + TaiouSotiSbtCdConstants.E_XFERUNIT + " A_TAIOU_SOTISBT_CD, "
    //            + "NULL A_UNIT_SU, "
    //            + "X.A_SISNJGHB_CD A_SISNJGHB_CD, "
    //            + "X.A_SISNJGBU_CD A_SISNJGBU_CD "
    //        + "FROM "
    //            + "E_XFERUNIT X "
    //        + "WHERE "
    //            + "X.A_XFERUNIT_ID = ? AND "
    //            + "X.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
    //        + "UNION "
    //        + "SELECT " + HINT_KANNIRE + " "
    //            + "K.A_KANNIRE_RID A_KSOUCHI_RID, "
    //            + "K.A_KANNIRE_ID A_SOTI_ID, "
    //            + "K.A_KANNIRE_CNM A_SOT_NM1, "
    //            + "K.A_KANNIRE_KNM A_SOT_NM2, "
    //            + "K.A_GOKI A_GOKI, "
    //            + TaiouSotiSbtCdConstants.E_KANNIRE + " A_TAIOU_SOTISBT_CD, "
    //            + "NULL A_UNIT_SU, "
    //            + "K.A_SISNJGHB_CD A_SISNJGHB_CD, "
    //            + "K.A_SISNJGBU_CD A_SISNJGBU_CD "
    //        + "FROM "
    //            + "E_KANNIRE K "
    //        + "WHERE "
    //            + "K.A_KANNIRE_ID = ? AND "
    //            + "K.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ") C_TBL, "
    //        + "E_STFOOR D_TBL, "
    //        + "E_KEIHOU_NAIYO E_TBL, "
    //        + "E_SISNKAI F_TBL, "
    //        + "E_SISNJGSH G_TBL, "
    //        + "E_SISNKAI H_TBL, "
    //        + "E_SITEN I_TBL, "
    //        + "E_EIGYO J_TBL, "
    //        + "E_SC K_TBL "
    //    + "WHERE "
    //        + "B_TBL.A_BILL_ID (+) = TMP_TBL.BILL_ID AND "
    //        + "B_TBL.A_GENYOU_FLG (+) = " + GenyouFlgConstants.FLAG_ON + " AND "
    //        + "C_TBL.A_SOTI_ID (+) = TMP_TBL.SOTI_ID AND "
    //        + "D_TBL.A_FLOOR_CD (+) = TMP_TBL.FLOOR_CD AND "
    //        + "E_TBL.A_KEIHOU_CD (+) = TMP_TBL.KEIHOU_CD AND "
    //        + "F_TBL.A_SISNKAI_CD (+) = TMP_TBL.SISNKAI_CD AND "
    //        + "F_TBL.A_GENYOU_FLG (+) = " + GenyouFlgConstants.FLAG_ON + " AND "
    //        + "G_TBL.A_SISNJGSH_CD (+) = TMP_TBL.SISNJGSH_CD AND "
    //        + "G_TBL.A_GENYOU_FLG (+) = " + GenyouFlgConstants.FLAG_ON + " AND "
    //        + "H_TBL.A_SISNKAI_CD (+) = B_TBL.A_SISNKAI_CD AND "
    //        + "H_TBL.A_GENYOU_FLG (+) = " + GenyouFlgConstants.FLAG_ON + " AND "
    //        + "I_TBL.A_SITEN_CD (+) = TMP_TBL.SITEN_CD AND "
    //        + "I_TBL.A_GENYOU_FLG (+) = " + GenyouFlgConstants.FLAG_ON + " AND "
    //        + "J_TBL.A_EIGYO_CD (+) = TMP_TBL.EIGYO_CD AND "
    //        + "J_TBL.A_GENYOU_FLG (+) = " + GenyouFlgConstants.FLAG_ON + " AND "
    //        + "K_TBL.A_SC_CD (+) = TMP_TBL.SC_CD AND "
    //        + "K_TBL.A_GENYOU_FLG (+) = " + GenyouFlgConstants.FLAG_ON + " ";
    //CWK2-0176PT2 削除終了

    //CWK2-0176PT2 追加開始
    /**
     * ヒント句(E_SITEN)です。
     */
    private static final String HINT_SITEN = DBUtil.createSelHint("INDEX(E_SITEN_N1)", "SComItemNameSetDAO");
    //CWK2-0176PT2 追加終了

    //CWK2-0176PT2 追加開始
    /**
     * ヒント句(E_EIGYO)です。
     */
    private static final String HINT_EIGYO = DBUtil.createSelHint("INDEX(E_EIGYO_N1)", "SComItemNameSetDAO");
    //CWK2-0176PT2 追加終了

    //CWK2-0176PT2 追加開始
    /**
     * ヒント句(E_SC)です。
     */
    private static final String HINT_SC = DBUtil.createSelHint("INDEX(E_SC_N1)", "SComItemNameSetDAO");
    //CWK2-0176PT2 追加終了

    //CWK2-0176PT2 追加開始
    /**
     * ヒント句(E_STFLOOR)です。
     */
    private static final String HINT_FLOOR = DBUtil.createSelHint("INDEX(E_STFOOR_P)", "SComItemNameSetDAO");
    //CWK2-0176PT2 追加終了

    //CWK2-0176PT2 追加開始
    /**
     * ヒント句(E_BILL)です。
     */
    private static final String HINT_BILL = DBUtil.createSelHint("INDEX(E_KIKIBILL_N1)", "SComItemNameSetDAO");
    //CWK2-0176PT2 追加終了

    //CWK2-0176PT2 追加開始
    /**
     * ヒント句(E_SISNKAI)です。
     */
    private static final String HINT_SISNKAI = DBUtil.createSelHint("INDEX(E_SISNKAI_N1)", "SComItemNameSetDAO");
    //CWK2-0176PT2 追加終了

    //CWK2-0176PT2 追加開始
    /**
     * ヒント句(E_SISNJGSH)です。
     */
    private static final String HINT_SISNJGSH = DBUtil.createSelHint("INDEX(E_SISNJGSH_N1)", "SComItemNameSetDAO");
    //CWK2-0176PT2 追加終了

    //CWK2-0176PT2 追加開始
    /**
     * ヒント句(E_KEIHOU)です。
     */
    private static final String HINT_KEIHOU = DBUtil.createSelHint("INDEX(E_KEIHOU_NAIYO_P)", "SComItemNameSetDAO");
    //CWK2-0176PT2 追加終了

    //CWK2-0176PT2 追加開始
    /**
     * エリア情報取得用の SQL 文です。
     */
    private static final String SEL_SITEN_SQL = "SELECT " + HINT_SITEN
            + " A_SITEN_RID SITEN_RID"
        + " FROM"
            + " E_SITEN"
        + " WHERE"
            + " A_SITEN_CD = ?"
        + " ORDER BY"
            + " A_GENYOU_FLG DESC,"
            + " A_YUKO_FROM_DT DESC,"
            + " A_SITEN_RID DESC";
    //CWK2-0176PT2 追加終了

    //CWK2-0176PT2 追加開始
    /**
     * 県域情報取得用の SQL 文です。
     */
    private static final String SEL_EIGYO_SQL = "SELECT " + HINT_EIGYO
            + " A_EIGYO_RID EIGYO_RID"
        + " FROM"
            + " E_EIGYO"
        + " WHERE"
            + " A_EIGYO_CD = ?"
        + " ORDER BY"
            + " A_GENYOU_FLG DESC,"
            + " A_YUKO_FROM_DT DESC,"
            + " A_EIGYO_RID DESC";
    //CWK2-0176PT2 追加終了

    //CWK2-0176PT2 追加開始
    /**
     * サービスセンタ情報取得用の SQL 文です。
     */
    private static final String SEL_SC_SQL = "SELECT " + HINT_SC
            + " A_SC_RID SC_RID"
        + " FROM"
            + " E_SC"
        + " WHERE"
            + " A_SC_CD = ?"
        + " ORDER BY"
            + " A_GENYOU_FLG DESC,"
            + " A_YUKO_FROM_DT DESC,"
            + " A_SC_RID DESC";
    //CWK2-0176PT2 追加終了

    //CWK2-0176PT2 追加開始
    /**
     * フロア情報取得用の SQL 文です。
     */
    private static final String SEL_FLOOR_SQL = "SELECT " + HINT_FLOOR
            + " A_FLOOR_NM FLOOR_NM"
        + " FROM"
            + " E_STFOOR"
        + " WHERE"
            + " A_FLOOR_CD = ?";
    //CWK2-0176PT2 追加終了

    //CWK2-0176PT2 追加開始
    /**
     * ビル情報取得用の SQL 文です。
     */
    private static final String SEL_BILL_SQL = "SELECT " + HINT_BILL
            + " A_BILL_RID BILL_RID,"
            + " A_BILL_NM BILL_NM,"
            + " A_TOKUTEI_ON_FLG TOKUTEI_ON_FLG,"
            + " A_SISNKAI_CD SISNKAI_CD"
        + " FROM"
            + " E_KIKIBILL"
        + " WHERE"
            + " A_BILL_ID = ?"
        + " ORDER BY"
            + " A_GENYOU_FLG DESC,"
            + " A_YUKO_FROM_DT DESC,"
            + " A_BILL_RID DESC";
    //CWK2-0176PT2 追加終了

    //CWK2-0176PT2 追加開始
    /**
     * 装置情報取得用の SQL 文です。
     */
    private static final String SEL_SOTI_SQL = "SELECT " + HINT_SOTI
            + " S.A_KSOUCHI_RID KSOUCHI_RID,"
            + " S.A_SOTI_ID SOTI_ID,"
            + " S.A_SOT_NM1 SOT_NM1,"
            + " S.A_SOT_NM2 SOT_NM2,"
            + " S.A_GOKI GOKI,"
            + " " + TaiouSotiSbtCdConstants.E_SOTI + " TAIOU_SOTISBT_CD,"
            + " DECODE(S.A_UNIT_SYU_MDT, NULL, NULL, S.A_UNIT_SU) UNIT_SU,"
            + " S.A_SISNJGHB_CD SISNJGHB_CD,"
            + " S.A_SISNJGBU_CD SISNJGBU_CD,"
            + " S.A_GENYOU_FLG GENYOU_FLG,"
            + " S.A_YUKO_FROM_DT YUKO_FROM_DT"
        + " FROM"
            + " E_SOTI S"
        + " WHERE"
            + " S.A_SOTI_ID = ?"
        + " UNION"
        + " SELECT " + HINT_CENTER_DIV
            + " C.A_CENTER_DIV_RID KSOUCHI_RID,"
            + " C.A_CENTER_DIV_ID SOTI_ID,"
            + " C.A_CENTER_DIV_C_NM SOT_NM1,"
            + " C.A_CENTER_DIV_K_NM SOT_NM2,"
            + " C.A_GOKI GOKI,"
            + " " + TaiouSotiSbtCdConstants.E_CENTER_DIV + " TAIOU_SOTISBT_CD,"
            + " NULL UNIT_SU,"
            + " C.A_SISNJGHB_CD SISNJGHB_CD,"
            + " C.A_SISNJGBU_CD SISNJGBU_CD,"
            + " C.A_GENYOU_FLG GENYOU_FLG,"
            + " C.A_YUKO_FROM_DT YUKO_FROM_DT"
        + " FROM"
            + " E_CENTER_DIV C"
        + " WHERE"
            + " C.A_CENTER_DIV_ID = ?"
        + " UNION"
        + " SELECT " + HINT_XFER
            + " X.A_XFER_RID KSOUCHI_RID,"
            + " X.A_XFER_ID SOTI_ID,"
            + " X.A_XFER_CNM SOT_NM1,"
            + " X.A_XFER_KNM SOT_NM2,"
            + " X.A_GOKI GOKI,"
            + " " + TaiouSotiSbtCdConstants.E_XFER + " TAIOU_SOTISBT_CD,"
            + " NULL UNIT_SU,"
            + " X.A_SISNJGHB_CD SISNJGHB_CD,"
            + " X.A_SISNJGBU_CD SISNJGBU_CD,"
            + " X.A_GENYOU_FLG GENYOU_FLG,"
            + " X.A_YUKO_FROM_DT YUKO_FROM_DT"
        + " FROM"
            + " E_XFER X"
        + " WHERE"
            + " X.A_XFER_ID = ?"
        + " UNION"
        + " SELECT " + HINT_XFERUNIT
            + " X.A_XFERUNIT_RID KSOUCHI_RID,"
            + " X.A_XFERUNIT_ID SOTI_ID,"
            + " X.A_XFERUNIT_CNM SOT_NM1,"
            + " X.A_XFERUNIT_KNM SOT_NM2,"
            + " X.A_GOKI GOKI,"
            + " " + TaiouSotiSbtCdConstants.E_XFERUNIT + " TAIOU_SOTISBT_CD,"
            + " NULL UNIT_SU,"
            + " X.A_SISNJGHB_CD SISNJGHB_CD,"
            + " X.A_SISNJGBU_CD SISNJGBU_CD,"
            + " X.A_GENYOU_FLG GENYOU_FLG,"
            + " X.A_YUKO_FROM_DT YUKO_FROM_DT"
        + " FROM"
            + " E_XFERUNIT X"
        + " WHERE"
            + " X.A_XFERUNIT_ID = ?"
        + " UNION"
        + " SELECT " + HINT_KANNIRE
            + " K.A_KANNIRE_RID KSOUCHI_RID,"
            + " K.A_KANNIRE_ID SOTI_ID,"
            + " K.A_KANNIRE_CNM SOT_NM1,"
            + " K.A_KANNIRE_KNM SOT_NM2,"
            + " K.A_GOKI GOKI,"
            + " " + TaiouSotiSbtCdConstants.E_KANNIRE + " TAIOU_SOTISBT_CD,"
            + " NULL UNIT_SU,"
            + " K.A_SISNJGHB_CD SISNJGHB_CD,"
            + " K.A_SISNJGBU_CD SISNJGBU_CD,"
            + " K.A_GENYOU_FLG GENYOU_FLG,"
            + " K.A_YUKO_FROM_DT YUKO_FROM_DT"
        + " FROM"
            + " E_KANNIRE K"
        + " WHERE"
            + " K.A_KANNIRE_ID = ?"
        + " ORDER BY"
            + " GENYOU_FLG DESC,"
            + " TAIOU_SOTISBT_CD,"
            + " YUKO_FROM_DT DESC,"
            + " KSOUCHI_RID DESC";
    //CWK2-0176PT2 追加終了

    //CWK2-0176PT2 追加開始
    /**
     * 資産管理会社情報取得用の SQL 文です。
     */
    private static final String SEL_SISNKAI_SQL = "SELECT " + HINT_SISNKAI
            + " A_SISNKAI_RID SISNKAI_RID,"
            + " A_SISNKAI_NM SISNKAI_NM"
        + " FROM"
            + " E_SISNKAI"
        + " WHERE"
            + " A_SISNKAI_CD = ?"
        + " ORDER BY"
            + " A_GENYOU_FLG DESC,"
            + " A_YUKO_FROM_DT DESC,"
            + " A_SISNKAI_RID DESC";
    //CWK2-0176PT2 追加終了

    //CWK2-0176PT2 追加開始
    /**
     * 資産管理事業所情報取得用の SQL 文です。
     */
    private static final String SEL_SISNJGSH_SQL = "SELECT " + HINT_SISNJGSH
            + " A_SISNJGSH_RID SISNJGSH_RID,"
            + " A_SISNJGSH_NM SISNJGSH_NM"
        + " FROM"
            + " E_SISNJGSH"
        + " WHERE"
            + " A_SISNJGSH_CD = ?"
        + " ORDER BY"
            + " A_GENYOU_FLG DESC,"
            + " A_YUKO_FROM_DT DESC,"
            + " A_SISNJGSH_RID DESC";
    //CWK2-0176PT2 追加終了

    //CWK2-0176PT2 追加開始
    /**
     * 警報内容情報取得用の SQL 文です。
     */
    private static final String SEL_KEIHOU_SQL = "SELECT " + HINT_KEIHOU
            + " A_KEIHOU_NM KEIHOU_NM"
        + " FROM"
            + " E_KEIHOU_NAIYO"
        + " WHERE"
            + " A_KEIHOU_CD = ?";
    //CWK2-0176PT2 追加終了

    /**
     * <p>[概 要] 対応情報登録に使用する項目(主に和名）を取得するメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public Collection select(DBConnection conn, IBusinessObject bo)
            throws SQLException {

        //CWK2-0176PT2 削除
        //PreparedStatement pstmt = null;
        ArrayList lst = new ArrayList();
        //CWK2-0176PT2 削除
        //ResultSet rs = null;

        // リクエストを取得
        SComSupportBasicEntryBO req = (SComSupportBasicEntryBO)bo;

        //CWK2-0176PT2 修正開始
        //try {
        //    pstmt = conn.prepareStatement(SEL_SQL_NM);
        //    // SQLのパラメータ
        //    int index = 1;
        //
        //    // ビルID
        //    pstmt.setString(index++, req.getBillId());
        //    // 監視装置ID
        //    pstmt.setString(index++, req.getSotiId());
        //    // 警報内容ID
        //    pstmt.setLong(index++, req.getKeihouCd());
        //    // 資産管理会社ＣＤ
        //    pstmt.setLong(index++, req.getSisnkaiSoCd());
        //    // 資産管理事業所ＣＤ
        //    pstmt.setLong(index++, req.getSisnjgshCd());
        //    // エリア区分ＣＤ
        //    pstmt.setLong(index++, req.getSitenCd());
        //    // 県域ＣＤ
        //    pstmt.setLong(index++, req.getEigyoCd());
        //    // サービスセンタＣＤ
        //    pstmt.setLong(index++, req.getScCd());
        //    // フロアＣＤ
        //    pstmt.setLong(index++, req.getFloorCd());
        //    // 監視装置ID(監視装置ID取得副問合せ用)
        //    pstmt.setString(index++, req.getSotiId());
        //    // 監視装置ID(監視装置ID取得副問合せ用)
        //    pstmt.setString(index++, req.getSotiId());
        //    // 監視装置ID(監視装置ID取得副問合せ用)
        //    pstmt.setString(index++, req.getSotiId());
        //    // 監視装置ID(監視装置ID取得副問合せ用)
        //    pstmt.setString(index++, req.getSotiId());
        //    // 監視装置ID(監視装置ID取得副問合せ用)
        //    pstmt.setString(index++, req.getSotiId());
        //
        //    SComSupportBasicEntryBO resBo = new SComSupportBasicEntryBO();
        //
        //    // 処理実行
        //    rs = pstmt.executeQuery();
        //    if (rs.next()) {
        //        // ビル名称
        //        resBo.setBillNm(rs.getString("BILL_NM"));
        //        // ビル履歴ＩＤ
        //        if (isNumeric(rs.getString("BILL_RID"))) {
        //            resBo.setBillRid(rs.getLong("BILL_RID"));
        //        } else {
        //            resBo.setBillRid(NullValueConstants.LONG_NULL);
        //        }
        //        // 特定作業中フラグ
        //        resBo.setTokuteiOnFlg(rs.getInt("TOKUTEI_ON_FLG"));
        //        // 対応装置名称
        //        resBo.setTaiouSotNm(rs.getString("SOT_NM1"));
        //        // 監視装置名称（個別）
        //        resBo.setSotNm2(rs.getString("SOT_NM2"));
        //        // 号器
        //        if (isNumeric(rs.getString("GOKI"))) {
        //            resBo.setGoki(rs.getInt("GOKI"));
        //        } else {
        //            resBo.setGoki(NullValueConstants.INT_NULL);
        //        }
        //
        //        // 監視装置履歴ＩＤ
        //        if (isNumeric(rs.getString("KSOUCHI_RID"))) {
        //            resBo.setKsouchiRid(rs.getLong("KSOUCHI_RID"));
        //        } else {
        //            resBo.setKsouchiRid(NullValueConstants.LONG_NULL);
        //        }
        //
        //        // 対応装置種別CD
        //        if (isNumeric(rs.getString("TAIOU_SOTISBT_CD"))) {
        //            resBo.setTaiouSotiSbtCd(rs.getInt("TAIOU_SOTISBT_CD"));
        //        } else {
        //            resBo.setTaiouSotiSbtCd(TaiouSotiSbtCdConstants.YET);
        //        }
        //
        //        // 設置フロア名称
        //        resBo.setFloorNm(rs.getString("FLOOR_NM"));
        //        // 警報内容名称
        //        resBo.setKeihouNm(rs.getString("KEIHOU_NM"));
        //        // 資産管理会社履歴ＩＤ（装置）
        //        if (isNumeric(rs.getString("SOTI_SISNKAI_RID"))) {
        //            resBo.setSisnkaiSoRid(rs.getLong("SOTI_SISNKAI_RID"));
        //        } else {
        //            resBo.setSisnkaiSoRid(NullValueConstants.LONG_NULL);
        //        }
        //        // 資産管理会社名称
        //        resBo.setSisnkaiTaNm(rs.getString("SOTI_SISNKAI_NM"));
        //        // 資産管理事業所履歴ＩＤ
        //        if (isNumeric(rs.getString("SISNJGSH_RID"))) {
        //            resBo.setSisnjgshRid(rs.getLong("SISNJGSH_RID"));
        //        } else {
        //            resBo.setSisnjgshRid(NullValueConstants.LONG_NULL);
        //        }
        //        // 資産管理事業所名称
        //        resBo.setSisnjgshNm(rs.getString("SISNJGSH_NM"));
        //        // 資産管理会社履歴ＩＤ（ビル）
        //        if (isNumeric(rs.getString("BILL_SISNKAI_RID"))) {
        //            resBo.setSisnkaiBkRid(rs.getLong("BILL_SISNKAI_RID"));
        //        } else {
        //            resBo.setSisnkaiBkRid(NullValueConstants.LONG_NULL);
        //        }
        //        // エリア区分履歴ID
        //        if (isNumeric(rs.getString("SITEN_RID"))) {
        //            resBo.setSitenRid(rs.getLong("SITEN_RID"));
        //        } else {
        //            resBo.setSitenRid(NullValueConstants.LONG_NULL);
        //        }
        //        // 県域履歴ID
        //        if (isNumeric(rs.getString("EIGYO_RID"))) {
        //            resBo.setEigyoRid(rs.getLong("EIGYO_RID"));
        //        } else {
        //            resBo.setEigyoRid(NullValueConstants.LONG_NULL);
        //        }
        //        // サービスセンタ履歴ID
        //        if (isNumeric(rs.getString("SC_RID"))) {
        //            resBo.setScRid(rs.getLong("SC_RID"));
        //        } else {
        //            resBo.setScRid(NullValueConstants.LONG_NULL);
        //        }
        //        // ユニット数
        //        if (isNumeric(rs.getString("UNIT_SU"))) {
        //            resBo.setUnitSu(rs.getInt("UNIT_SU"));
        //        } else {
        //            resBo.setUnitSu(NullValueConstants.INT_NULL);
        //        }
        //        // 資産管理事業本部CD
        //        if (isNumeric(rs.getString("SISNJGHB_CD"))) {
        //            resBo.setSisnjghbCd(rs.getInt("SISNJGHB_CD"));
        //        } else {
        //            resBo.setSisnjghbCd(NullValueConstants.INT_NULL);
        //        }
        //        // 資産管理事業部CD
        //        if (isNumeric(rs.getString("SISNJGBU_CD"))) {
        //            resBo.setSisnjgbuCd(rs.getInt("SISNJGBU_CD"));
        //        } else {
        //            resBo.setSisnjgbuCd(NullValueConstants.INT_NULL);
        //        }
        //
        //        lst.add(resBo);
        //    }
        //
        //} finally {
        //    if (pstmt != null) {
        //        try {
        //            pstmt.close();
        //        } catch (SQLException e) {
        //            writeWarningLog(req.getUserId(), e);
        //        }
        //    }
        //}
        //// 結果はBOの参照へ設定しているので、何も返しません。
        //return lst;
        SComSupportBasicEntryBO resBo = new SComSupportBasicEntryBO();

        // エリア検索
        if (req.getSitenCd() != NullValueConstants.INT_NULL) {
            selectSitenInfo(conn, resBo, req.getSitenCd(), req.getUserId());
        }
        // 県域検索
        if (req.getEigyoCd() != NullValueConstants.INT_NULL) {
            selectEigyoInfo(conn, resBo, req.getEigyoCd(), req.getUserId());
        }
        // サービスセンタ検索
        if (req.getScCd() != NullValueConstants.INT_NULL) {
            selectScInfo(conn, resBo, req.getScCd(), req.getUserId());
        }
        // フロア検索
        if (req.getFloorCd() != NullValueConstants.INT_NULL) {
            selectFloorInfo(conn, resBo, req.getFloorCd(), req.getUserId());
        }
        // ビル情報検索
        if (req.getBillId() != null) {
            selectBillInfo(conn, resBo, req.getBillId(), req.getUserId());
        }
        // 設備情報検索
        if (req.getSotiId() != null) {
            selectSotiInfo(conn, resBo, req.getSotiId(), req.getUserId());
        }
        // 設備資産管理会社検索
        if (req.getSisnkaiSoCd() != NullValueConstants.INT_NULL) {
            selectSisnkaiSoInfo(conn, resBo, req.getSisnkaiSoCd(), req.getUserId());
        }
        // 資産管理事業所
        if (req.getSisnjgshCd() != NullValueConstants.INT_NULL) {
            selectSisnjgshInfo(conn, resBo, req.getSisnjgshCd(), req.getUserId());
        }
        // 警報内容検索
        if (req.getKeihouCd() != NullValueConstants.INT_NULL) {
            selectKeihouInfo(conn, resBo, req.getKeihouCd(), req.getUserId());
        }

        lst.add(resBo);

        return lst;
        //CWK2-0176PT2 修正終了
    }

    /**
     * <p>[概 要] 指定文字列が数値型判定。</p>
     * <p>[詳 細] 指定文字列が数値型に変換可能かを判定する。</p>
     * <p>[備 考] true:変更可
     *            false:変更不可</p>
     * @return 判定結果
     * @param strValue 指定文字列
     */
    private static boolean isNumeric(String strValue) {

        if (strValue == null ||  strValue.equals("")) {
            return false;
        }
        Pattern pattern = Pattern.compile("\\d+");
        Matcher matcher = pattern.matcher(strValue);
        return matcher.matches();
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

    //CWK2-0176PT2 追加開始
    /**
     * <p>[概 要] エリア情報の設定を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/15 III-V1-4 変更</p>
     * @param conn DBConnection オブジェクト
     * @param resBo 対応基本情報
     * @param sitenCd エリア
     * @param userId ユーザＩＤ
     * @throws SQLException データベースアクセスエラーの場合
     */
    private void selectSitenInfo(DBConnection conn, SComSupportBasicEntryBO resBo, int sitenCd, String userId)
            throws SQLException {

        PreparedStatement pstmt = null;
        ResultSet rs = null;
        int index = 1;

        try {
            pstmt = conn.prepareStatement(SEL_SITEN_SQL);
            pstmt.setLong(index++, sitenCd);    // エリアＣＤ

            // 処理実行
            rs = pstmt.executeQuery();
            if (rs.next()) {
                // エリア履歴ID
                if (isNumeric(rs.getString("SITEN_RID"))) {
                    resBo.setSitenRid(rs.getLong("SITEN_RID"));
                } else {
                    resBo.setSitenRid(NullValueConstants.LONG_NULL);
                }
            } else {
                resBo.setSitenRid(NullValueConstants.LONG_NULL);
            }
        } finally {
            //III-V1-4 対応 追加開始
            if(rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(resBo.getUserId(), e);
                }
            }
            //III-V1-4 対応 追加終了
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(resBo.getUserId(), e);
                }
            }
        }
    }
    //CWK2-0176PT2 追加終了

    //CWK2-0176PT2 追加開始
    /**
     * <p>[概 要] 県域情報の設定を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/15 III-V1-4 変更</p>
     * @param conn DBConnection オブジェクト
     * @param resBo 対応基本情報
     * @param eigyoCd 県域
     * @param userId ユーザＩＤ
     * @throws SQLException データベースアクセスエラーの場合
     */
    private void selectEigyoInfo(DBConnection conn, SComSupportBasicEntryBO resBo, int eigyoCd, String userId)
            throws SQLException {

        PreparedStatement pstmt = null;
        ResultSet rs = null;
        int index = 1;

        try {
            pstmt = conn.prepareStatement(SEL_EIGYO_SQL);
            pstmt.setLong(index++, eigyoCd);    // 県域ＣＤ

            // 処理実行
            rs = pstmt.executeQuery();
            if (rs.next()) {
                // 県域履歴ID
                if (isNumeric(rs.getString("EIGYO_RID"))) {
                    resBo.setEigyoRid(rs.getLong("EIGYO_RID"));
                } else {
                    resBo.setEigyoRid(NullValueConstants.LONG_NULL);
                }
            } else {
                resBo.setEigyoRid(NullValueConstants.LONG_NULL);
            }
        } finally {
            //III-V1-4 対応 追加開始
            if(rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(resBo.getUserId(), e);
                }
            }
            //III-V1-4 対応 追加終了
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(resBo.getUserId(), e);
                }
            }
        }
    }
    //CWK2-0176PT2 追加終了

    //CWK2-0176PT2 追加開始
    /**
     * <p>[概 要] サービスセンタ情報の設定を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/15 III-V1-4 変更</p>
     * @param conn DBConnection オブジェクト
     * @param resBo 対応基本情報
     * @param scCd サービスセンタ
     * @param userId ユーザＩＤ
     * @throws SQLException データベースアクセスエラーの場合
     */
    private void selectScInfo(DBConnection conn, SComSupportBasicEntryBO resBo, int scCd, String userId)
            throws SQLException {

        PreparedStatement pstmt = null;
        ResultSet rs = null;
        int index = 1;

        try {
            pstmt = conn.prepareStatement(SEL_SC_SQL);
            pstmt.setLong(index++, scCd);    // サービスセンタＣＤ

            // 処理実行
            rs = pstmt.executeQuery();
            if (rs.next()) {
                // サービスセンタ履歴ID
                if (isNumeric(rs.getString("SC_RID"))) {
                    resBo.setScRid(rs.getLong("SC_RID"));
                } else {
                    resBo.setScRid(NullValueConstants.LONG_NULL);
                }
            } else {
                resBo.setScRid(NullValueConstants.LONG_NULL);
            }
        } finally {
            //III-V1-4 対応 追加開始
            if(rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(resBo.getUserId(), e);
                }
            }
            //III-V1-4 対応 追加終了
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(resBo.getUserId(), e);
                }
            }
        }
    }
    //CWK2-0176PT2 追加終了

    //CWK2-0176PT2 追加開始
    /**
     * <p>[概 要] フロア情報の設定を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/15 III-V1-4 変更</p>
     * @param conn DBConnection オブジェクト
     * @param resBo 対応基本情報
     * @param floorCd サービスセンタ
     * @param userId ユーザＩＤ
     * @throws SQLException データベースアクセスエラーの場合
     */
    private void selectFloorInfo(DBConnection conn, SComSupportBasicEntryBO resBo, int floorCd, String userId)
            throws SQLException {

        PreparedStatement pstmt = null;
        ResultSet rs = null;
        int index = 1;

        try {
            pstmt = conn.prepareStatement(SEL_FLOOR_SQL);
            pstmt.setLong(index++, floorCd);    // フロアＣＤ

            // 処理実行
            rs = pstmt.executeQuery();
            if (rs.next()) {
                // フロア履歴ID
                resBo.setFloorNm(rs.getString("FLOOR_NM"));
            } else {
                resBo.setFloorNm(null);
            }
        } finally {
            //III-V1-4 対応 追加開始
            if(rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(resBo.getUserId(), e);
                }
            }
            //III-V1-4 対応 追加終了
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(resBo.getUserId(), e);
                }
            }
        }
    }
    //CWK2-0176PT2 追加終了

    //CWK2-0176PT2 追加開始
    /**
     * <p>[概 要] ビル情報の設定を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/15 III-V1-4 変更</p>
     * @param conn DBConnection オブジェクト
     * @param resBo 対応基本情報
     * @param billId ビル
     * @param userId ユーザＩＤ
     * @throws SQLException データベースアクセスエラーの場合
     */
    private void selectBillInfo(DBConnection conn, SComSupportBasicEntryBO resBo, String billId, String userId)
            throws SQLException {

        PreparedStatement pstmt = null;
        ResultSet rs = null;
        int index = 1;

        try {
            pstmt = conn.prepareStatement(SEL_BILL_SQL);
            pstmt.setString(index++, billId);    // ビルＩＤ

            // 処理実行
            rs = pstmt.executeQuery();
            if (rs.next()) {
                // ビル名称
                resBo.setBillNm(rs.getString("BILL_NM"));
                // ビル履歴ＩＤ
                if (isNumeric(rs.getString("BILL_RID"))) {
                    resBo.setBillRid(rs.getLong("BILL_RID"));
                } else {
                    resBo.setBillRid(NullValueConstants.LONG_NULL);
                }
                // 特定作業中フラグ
                resBo.setTokuteiOnFlg(rs.getInt("TOKUTEI_ON_FLG"));
                // 資産管理会社(ビル)
                if (isNumeric(rs.getString("SISNKAI_CD"))) {
                    selectSisnkaiBkInfo(conn, resBo, Integer.parseInt(rs.getString("SISNKAI_CD").toString()), userId);
                }
            } else {
                resBo.setBillNm(null);
                resBo.setBillRid(NullValueConstants.LONG_NULL);
                resBo.setTokuteiOnFlg(NullValueConstants.INT_NULL);
                resBo.setSisnkaiBkRid(NullValueConstants.LONG_NULL);
            }
        } finally {
            //III-V1-4 対応 追加開始
            if(rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(resBo.getUserId(), e);
                }
            }
            //III-V1-4 対応 追加終了
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(resBo.getUserId(), e);
                }
            }
        }
    }
    //CWK2-0176PT2 追加終了

    //CWK2-0176PT2 追加開始
    /**
     * <p>[概 要] 装置情報の設定を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/15 III-V1-4 変更</p>
     * @param conn DBConnection オブジェクト
     * @param resBo 対応基本情報
     * @param sotiId 装置
     * @param userId ユーザＩＤ
     * @throws SQLException データベースアクセスエラーの場合
     */
    private void selectSotiInfo(DBConnection conn, SComSupportBasicEntryBO resBo, String sotiId, String userId)
            throws SQLException {

        PreparedStatement pstmt = null;
        ResultSet rs = null;
        int index = 1;

        try {
            pstmt = conn.prepareStatement(SEL_SOTI_SQL);
            pstmt.setString(index++, sotiId);    // 装置ＩＤ
            pstmt.setString(index++, sotiId);    // 装置ＩＤ
            pstmt.setString(index++, sotiId);    // 装置ＩＤ
            pstmt.setString(index++, sotiId);    // 装置ＩＤ
            pstmt.setString(index++, sotiId);    // 装置ＩＤ

            // 処理実行
            rs = pstmt.executeQuery();
            if (rs.next()) {
                // 対応装置名称
                resBo.setTaiouSotNm(rs.getString("SOT_NM1"));
                // 監視装置名称（個別）
                resBo.setSotNm2(rs.getString("SOT_NM2"));
                // 号器
                if (isNumeric(rs.getString("GOKI"))) {
                    resBo.setGoki(rs.getInt("GOKI"));
                } else {
                    resBo.setGoki(NullValueConstants.INT_NULL);
                }
                // 監視装置履歴ＩＤ
                if (isNumeric(rs.getString("KSOUCHI_RID"))) {
                    resBo.setKsouchiRid(rs.getLong("KSOUCHI_RID"));
                } else {
                    resBo.setKsouchiRid(NullValueConstants.LONG_NULL);
                }
                // 対応装置種別CD
                if (isNumeric(rs.getString("TAIOU_SOTISBT_CD"))) {
                    resBo.setTaiouSotiSbtCd(rs.getInt("TAIOU_SOTISBT_CD"));
                } else {
                    resBo.setTaiouSotiSbtCd(TaiouSotiSbtCdConstants.YET);
                }
                // ユニット数
                if (isNumeric(rs.getString("UNIT_SU"))) {
                    resBo.setUnitSu(rs.getInt("UNIT_SU"));
                } else {
                    resBo.setUnitSu(NullValueConstants.INT_NULL);
                }
                // 資産管理事業本部CD
                if (isNumeric(rs.getString("SISNJGHB_CD"))) {
                    resBo.setSisnjghbCd(rs.getInt("SISNJGHB_CD"));
                } else {
                    resBo.setSisnjghbCd(NullValueConstants.INT_NULL);
                }
                // 資産管理事業部CD
                if (isNumeric(rs.getString("SISNJGBU_CD"))) {
                    resBo.setSisnjgbuCd(rs.getInt("SISNJGBU_CD"));
                } else {
                    resBo.setSisnjgbuCd(NullValueConstants.INT_NULL);
                }
            } else {
                resBo.setTaiouSotNm(null);
                resBo.setSotNm2(null);
                resBo.setGoki(NullValueConstants.INT_NULL);
                resBo.setKsouchiRid(NullValueConstants.LONG_NULL);
                resBo.setTaiouSotiSbtCd(TaiouSotiSbtCdConstants.YET);
                resBo.setUnitSu(NullValueConstants.INT_NULL);
                resBo.setSisnjghbCd(NullValueConstants.INT_NULL);
                resBo.setSisnjgbuCd(NullValueConstants.INT_NULL);
            }
        } finally {
            //III-V1-4 対応 追加開始
            if(rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(resBo.getUserId(), e);
                }
            }
            //III-V1-4 対応 追加終了
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(resBo.getUserId(), e);
                }
            }
        }
    }
    //CWK2-0176PT2 追加終了

    //CWK2-0176PT2 追加開始
    /**
     * <p>[概 要] 装置資産管理会社情報の設定を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/15 III-V1-4 変更</p>
     * @param conn DBConnection オブジェクト
     * @param resBo 対応基本情報
     * @param sisnkaiSoCd 装置資産管理会社
     * @param userId ユーザＩＤ
     * @throws SQLException データベースアクセスエラーの場合
     */
    private void selectSisnkaiSoInfo(DBConnection conn, SComSupportBasicEntryBO resBo, int sisnkaiSoCd, String userId)
            throws SQLException {

        PreparedStatement pstmt = null;
        ResultSet rs = null;
        int index = 1;

        try {
            pstmt = conn.prepareStatement(SEL_SISNKAI_SQL);
            pstmt.setLong(index++, sisnkaiSoCd);    // 装置資産管理会社ＣＤ

            // 処理実行
            rs = pstmt.executeQuery();
            if (rs.next()) {
                // 資産管理会社履歴ＩＤ
                if (isNumeric(rs.getString("SISNKAI_RID"))) {
                    resBo.setSisnkaiSoRid(rs.getLong("SISNKAI_RID"));
                } else {
                    resBo.setSisnkaiSoRid(NullValueConstants.LONG_NULL);
                }
                // 資産管理会社名称
                resBo.setSisnkaiTaNm(rs.getString("SISNKAI_NM"));
            } else {
                resBo.setSisnkaiSoRid(NullValueConstants.LONG_NULL);
                resBo.setSisnkaiTaNm(null);
            }
        } finally {
            //III-V1-4 対応 追加開始
            if(rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(resBo.getUserId(), e);
                }
            }
            //III-V1-4 対応 追加終了
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(resBo.getUserId(), e);
                }
            }
        }
    }
    //CWK2-0176PT2 追加終了

    //CWK2-0176PT2 追加開始
    /**
     * <p>[概 要] 資産管理事業所情報の設定を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/15 III-V1-4 変更</p>
     * @param conn DBConnection オブジェクト
     * @param resBo 対応基本情報
     * @param sisnjgshCd 資産管理事業所
     * @param userId ユーザＩＤ
     * @throws SQLException データベースアクセスエラーの場合
     */
    private void selectSisnjgshInfo(DBConnection conn, SComSupportBasicEntryBO resBo, int sisnjgshCd, String userId)
            throws SQLException {

        PreparedStatement pstmt = null;
        ResultSet rs = null;
        int index = 1;

        try {
            pstmt = conn.prepareStatement(SEL_SISNJGSH_SQL);
            pstmt.setLong(index++, sisnjgshCd);    // 資産管理事業所ＣＤ

            // 処理実行
            rs = pstmt.executeQuery();
            if (rs.next()) {
                // 資産管理事業所履歴ＩＤ
                if (isNumeric(rs.getString("SISNJGSH_RID"))) {
                    resBo.setSisnjgshRid(rs.getLong("SISNJGSH_RID"));
                } else {
                    resBo.setSisnjgshRid(NullValueConstants.LONG_NULL);
                }
                // 資産管理事業所名称
                resBo.setSisnjgshNm(rs.getString("SISNJGSH_NM"));
            } else {
                resBo.setSisnjgshRid(NullValueConstants.LONG_NULL);
                resBo.setSisnjgshNm(null);
            }
        } finally {
            //III-V1-4 対応 追加開始
            if(rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(resBo.getUserId(), e);
                }
            }
            //III-V1-4 対応 追加終了
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(resBo.getUserId(), e);
                }
            }
        }
    }
    //CWK2-0176PT2 追加終了

    //CWK2-0176PT2 追加開始
    /**
     * <p>[概 要] ビル資産管理会社情報の設定を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/15 III-V1-4 変更</p>
     * @param conn DBConnection オブジェクト
     * @param resBo 対応基本情報
     * @param sisnkaiBkCd ビル資産管理会社
     * @param userId ユーザＩＤ
     * @throws SQLException データベースアクセスエラーの場合
     */
    private void selectSisnkaiBkInfo(DBConnection conn, SComSupportBasicEntryBO resBo, int sisnkaiBkCd, String userId)
            throws SQLException {

        PreparedStatement pstmt = null;
        ResultSet rs = null;
        int index = 1;

        try {
            pstmt = conn.prepareStatement(SEL_SISNKAI_SQL);
            pstmt.setLong(index++, sisnkaiBkCd);    // ビル資産管理会社ＣＤ

            // 処理実行
            rs = pstmt.executeQuery();
            if (rs.next()) {
                // ビル管理会社履歴ＩＤ
                if (isNumeric(rs.getString("SISNKAI_RID"))) {
                    resBo.setSisnkaiBkRid(rs.getLong("SISNKAI_RID"));
                } else {
                    resBo.setSisnkaiBkRid(NullValueConstants.LONG_NULL);
                }
            } else {
                resBo.setSisnkaiBkRid(NullValueConstants.LONG_NULL);
            }
        } finally {
            //III-V1-4 対応 追加開始
            if(rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(resBo.getUserId(), e);
                }
            }
            //III-V1-4 対応 追加終了
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(resBo.getUserId(), e);
                }
            }
        }
    }
    //CWK2-0176PT2 追加終了

    //CWK2-0176PT2 追加開始
    /**
     * <p>[概 要] 警報内容情報の設定を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/15 III-V1-4 変更</p>
     * @param conn DBConnection オブジェクト
     * @param resBo 対応基本情報
     * @param keihouCd 警報内容
     * @param userId ユーザＩＤ
     * @throws SQLException データベースアクセスエラーの場合
     */
    private void selectKeihouInfo(DBConnection conn, SComSupportBasicEntryBO resBo, int keihouCd, String userId)
            throws SQLException {

        PreparedStatement pstmt = null;
        ResultSet rs = null;
        int index = 1;

        try {
            pstmt = conn.prepareStatement(SEL_KEIHOU_SQL);
            pstmt.setLong(index++, keihouCd);    // 警報内容ＣＤ

            // 処理実行
            rs = pstmt.executeQuery();
            if (rs.next()) {
                // 警報内容名称
                resBo.setKeihouNm(rs.getString("KEIHOU_NM"));
            } else {
                resBo.setKeihouNm(null);
            }
        } finally {
            //III-V1-4 対応 追加開始
            if(rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(resBo.getUserId(), e);
                }
            }
            //III-V1-4 対応 追加終了
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(resBo.getUserId(), e);
                }
            }
        }
    }
    //CWK2-0176PT2 追加終了
}

/*
 * $Log: SComItemNameSetDAO.java,v $
 * Revision 1.2  2017/06/20 04:33:11  h-koike
 * III-V1-4 APポーティング：コーディング完了
 *
 */
