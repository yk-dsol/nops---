package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdisp;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.SotiIfCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.DispEquipInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.IReceptEquipInfoGetBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 収容設備一覧（Ｂ系）取得永続化データアクセスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/17 CWK2-0119PT 対応。</p>
 * <p>[履 歴] 2005/11/30 CWK2-0237PT 対応。</p>
 * <p>[履 歴] 2008/09/03 故障管理ID:0000529 対応。</p>
 * <p>Copyright(c) 2005,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2008/09/03 原口 雅則 故障管理ID:0000529 対応
 */
public class ReceptEquipInfoBSeriesGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ReceptEquipInfoBSeriesGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "収容設備一覧（Ｂ系）取得";

    /**
     * ヒント句1です。
     */
    private static final String HINT1 = DBUtil.createSelHint(
            "USE_NL(RE,BILL,FLOOR,SK,SJ) INDEX(SJ E_SISNJGSH_N2)", "ReceptEquipInfoBSeriesGetDAO");

    /**
     * ヒント句2です。
     */
    private static final String HINT2 = DBUtil.createSelHint(
            "USE_NL(RE,BILL,FLOOR,SK,SJ,XFER,KANI_RE) INDEX(BILL E_KIKIBILL_N1) INDEX(KANI_RE E_KANNI_SYUU_N2) "
            + "INDEX(SJ E_SISNJGSH_N2) INDEX(FLOOR E_STFOOR_P)", "ReceptEquipInfoBSeriesGetDAO");

    /**
     * ヒント句3です。
     */
    private static final String HINT3 = DBUtil.createSelHint(
            "USE_NL(RE,BILL,FLOOR,SK,SJ,XFER,KANI_RE SOTI) INDEX(XFER E_XFER_N7) INDEX(KANI_RE E_KANNI_SYUU_N2) "
            + "INDEX(SJ E_SISNJGSH_N2) INDEX(E_SOTI E_SOTI_N2) INDEX(FLOOR E_STFOOR_P)",
            "ReceptEquipInfoBSeriesGetDAO");

    /**
     * ヒント句4です。
     */
    private static final String HINT4 = DBUtil.createSelHint(
            "USE_NL(RE,BILL,FLOOR,SK,SJ,XFER,KANI_RE XFER_UNIT) INDEX(BILL E_KIKIBILL_N1) INDEX( RE E_KANNIRE_N1 ) "
            + "INDEX(XFER E_XFER_N7) INDEX(KANI_RE E_KANNI_SYUU_N2) INDEX(E_SOTI E_SOTI_N2) INDEX(SJ E_SISNJGSH_N2) "
            + "INDEX(FLOOR E_STFOOR_P)", "ReceptEquipInfoBSeriesGetDAO");

    /**
     * ヒント句5です。
     */
    private static final String HINT5 = DBUtil.createSelHint(
            "USE_NL(RE,BILL,FLOOR,SK,SJ,XFER,KANI_RE XFER_UNIT SOTI) INDEX(BILL E_KIKIBILL_N1) INDEX(RE E_KANNIRE_N1) "
            + "INDEX(XFER E_XFER_N7) INDEX(KANI_RE E_KANNI_SYUU_N2) INDEX(E_SOTI E_SOTI_N2) INDEX(SJ E_SISNJGSH_N2) "
            + "INDEX(FLOOR E_STFOOR_P)", "ReceptEquipInfoBSeriesGetDAO");

    /**
     * ヒント句6です。
     */
    private static final String HINT6 = DBUtil.createSelHint(
            "USE_NL(RE,BILL,FLOOR,SK,SJ,KANI_RE SOTI) INDEX(BILL E_KIKIBILL_N1) INDEX(RE E_KANNIRE_N1) "
            + "INDEX(XFER E_XFER_N7) INDEX(KANI_RE E_KANNI_SYUU_N3) INDEX(E_SOTI E_SOTI_N2) INDEX(SJ E_SISNJGSH_N2)",
            "ReceptEquipInfoBSeriesGetDAO");

    /**
     * お客様用監視設備資産管理会社テーブルから監視対象の設備資産管理会社CDを取得するインラインビューです。
     */
    private static final String SIS_VIEW
                = ", (SELECT A_SISNKAI_CD FROM E_OK_KAN_SET_SISN WHERE A_TERM_ID = ?)";

    /**
     * お客様用個別区域テーブルから監視対象のビルIDを取得するインラインビューです。
     */
    private static final String BILL_VIEW
                = ", (SELECT A_BILL_ID FROM E_OK_KOAREA WHERE A_TERM_ID = ?)";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public ReceptEquipInfoBSeriesGetDAO(String newUserId) {

        super(FUNCTION_NAME, newUserId);

    }


    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    public String createSql(IBusinessObject bo) {

        // 実行パラメータ
        IReceptEquipInfoGetBO paramBO = (IReceptEquipInfoGetBO) bo;

        StringBuffer sql = new StringBuffer();

        // 【パターン 1】ビル配下の現用簡易RE(→簡易RE)
        createPattern1(paramBO, sql);
        sql.append(" UNION ");

        // 【パターン 2】ビル配下の現用情報転送装置(→簡易RE)
        createPattern2(paramBO, sql);
        sql.append(" UNION ");

        // 【パターン 3】ビル配下の現用監視装置(→情報転送装置→簡易RE)
        createPattern3(paramBO, sql);
        sql.append(" UNION ");

        // 【パターン 4】ビル配下の現用情報転送装置ユニット(→情報転送装置→簡易RE)
        createPattern4(paramBO, sql);
        sql.append(" UNION ");

        // 【パターン 5】ビル配下の現用転送装置ユニット(→情報転送装置→簡易RE)
        createPattern5(paramBO, sql);
        sql.append(" UNION ");

        // 【パターン 6】ビル配下の現用SNMP監視装置(→簡易RE)
        createPattern6(paramBO, sql);

        return sql.toString();
    }


    /**
     * <p>[概 要] 【パターン 1】ビル配下の現用簡易REです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createPattern1(IReceptEquipInfoGetBO paramBO, StringBuffer sql) {

        sql.append("SELECT ");
        sql.append(HINT1);
        sql.append("0 CLASS");
        sql.append(", 0 RE_BILL_KBN");
        sql.append(", RE.A_BILL_ID RE_BILL_ID");
        sql.append(", BILL.A_BILL_NM BILL_BILL_NM");
        sql.append(", BILL.A_BILL_KNM BILL_BILL_KNM");
        sql.append(", BILL.A_BLRANK_CD BILL_BLRANK_CD");
        sql.append(", BILL.A_SITEN_CD BILL_SITEN_CD");
        sql.append(", BILL.A_EIGYO_CD BILL_EIGYO_CD");
        sql.append(", BILL.A_SC_CD BILL_SC_CD");
        sql.append(", RE.A_KANNIRE_ID RE_RE_ID");
        sql.append(", RE.A_FLOOR_CD RE_FLOOR_CD");
        sql.append(", NVL(FLOOR.A_FLOOR_NM, '？？？？？') FLOOR_FLOOR_NM");
        sql.append(", RE.A_KIKI_CD RE_KIKI_CD");
        sql.append(", RE.A_KANNIRE_CNM RE_CNM");
        sql.append(", RE.A_KANNIRE_KNM RE_KNM");
        sql.append(", RE.A_GOKI RE_GOKI");
        sql.append(", 0 SETUBI_SHURUI");
        sql.append(", null SOTI_ID");

        sql.append(", RE.A_SISNKAI_CD RE_SISNKAI_CD");
        sql.append(", RE.A_SISNJGSH_CD RE_SISNJGSH_CD");
        sql.append(", NVL(SK.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') RE_SISNKAI_NM");
        sql.append(", NVL(SJ.A_SISNJGSH_NM, '？？？？？？？？？？？？？？？？？？？？') RE_SISNJGSH_NM");

        sql.append(" FROM");
        sql.append(" E_KANNIRE RE");
        sql.append(", E_KIKIBILL BILL");
        sql.append(", E_STFOOR FLOOR");
        sql.append(", E_SISNKAI SK");
        sql.append(", E_SISNJGSH SJ");

        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(SIS_VIEW);
            sql.append(" SIS_VIEW");
        }
        sql.append(" WHERE");
        sql.append(" RE.A_BILL_ID = ?");
        sql.append(" AND RE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND BILL.A_BILL_ID = RE.A_BILL_ID");
        sql.append(" AND BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND FLOOR.A_FLOOR_CD(+) = RE.A_FLOOR_CD");
        sql.append(" AND SK.A_SISNKAI_CD(+) = RE.A_SISNKAI_CD");
        sql.append(" AND SK.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND SJ.A_SISNKAI_CD(+) = RE.A_SISNKAI_CD");
        sql.append(" AND SJ.A_SISNJGSH_CD(+) = RE.A_SISNJGSH_CD");
        sql.append(" AND SJ.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND SIS_VIEW.A_SISNKAI_CD = RE.A_SISNKAI_CD");
        }
    }


    /**
     * <p>[概 要] 【パターン 2】ビル配下の現用情報転送装置です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createPattern2(IReceptEquipInfoGetBO paramBO, StringBuffer sql) {

        sql.append("SELECT ");
        sql.append(HINT2);
        sql.append("null CLASS");
        sql.append(", DECODE(RE.A_BILL_ID, ?, 0, 1) RE_BILL_KBN");
        sql.append(", RE.A_BILL_ID RE_BILL_ID");
        sql.append(", BILL.A_BILL_NM BILL_BILL_NM");
        sql.append(", BILL.A_BILL_KNM BILL_BILL_KNM");
        sql.append(", BILL.A_BLRANK_CD BILL_BLRANK_CD");
        sql.append(", BILL.A_SITEN_CD BILL_SITEN_CD");
        sql.append(", BILL.A_EIGYO_CD BILL_EIGYO_CD");
        sql.append(", BILL.A_SC_CD BILL_SC_CD");
        sql.append(", RE.A_KANNIRE_ID RE_RE_ID");
        sql.append(", RE.A_FLOOR_CD RE_FLOOR_CD");
        sql.append(", NVL(FLOOR.A_FLOOR_NM, '？？？？？') FLOOR_FLOOR_NM");
        sql.append(", RE.A_KIKI_CD RE_KIKI_CD");
        sql.append(", RE.A_KANNIRE_CNM RE_CNM");
        sql.append(", RE.A_KANNIRE_KNM RE_KNM");
        sql.append(", RE.A_GOKI RE_GOKI");
        sql.append(", 1 SETUBI_SHURUI");
        sql.append(", KANI_RE.A_XFER_ID SOTI_ID");

        sql.append(", RE.A_SISNKAI_CD RE_SISNKAI_CD");
        sql.append(", RE.A_SISNJGSH_CD RE_SISNJGSH_CD");
        sql.append(", NVL(SK.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') RE_SISNKAI_NM");
        sql.append(", NVL(SJ.A_SISNJGSH_NM, '？？？？？？？？？？？？？？？？？？？？') RE_SISNJGSH_NM");

        sql.append(" FROM");
        sql.append(" E_KANNIRE RE");
        sql.append(", E_KIKIBILL BILL");
        sql.append(", E_STFOOR FLOOR");
        sql.append(", E_SISNKAI SK");
        sql.append(", E_SISNJGSH SJ");
        sql.append(", E_XFER XFER");
        sql.append(", E_KANNI_SYUU KANI_RE");

        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(SIS_VIEW);
            sql.append(" SIS_VIEW1");
            sql.append(SIS_VIEW);
            sql.append(" SIS_VIEW2");
        }

        if (paramBO.isCustomerUser()) {
            // お客様端末の場合
            sql.append(BILL_VIEW);
            sql.append(" BILL_VIEW");
        }

        sql.append(" WHERE");
        sql.append(" XFER.A_BILL_ID = ?");
        sql.append(" AND XFER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND KANI_RE.A_XFER_ID = XFER.A_XFER_ID");
        sql.append(" AND RE.A_KANNIRE_ID = KANI_RE.A_KANNIRE_ID");
        sql.append(" AND RE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND BILL.A_BILL_ID = RE.A_BILL_ID");
        sql.append(" AND BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND FLOOR.A_FLOOR_CD(+) = RE.A_FLOOR_CD");
        sql.append(" AND SK.A_SISNKAI_CD(+) = RE.A_SISNKAI_CD");
        sql.append(" AND SK.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND SJ.A_SISNKAI_CD(+) = RE.A_SISNKAI_CD");
        sql.append(" AND SJ.A_SISNJGSH_CD(+) = RE.A_SISNJGSH_CD");
        sql.append(" AND SJ.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND SIS_VIEW1.A_SISNKAI_CD = XFER.A_SISNKAI_CD");
            sql.append(" AND SIS_VIEW2.A_SISNKAI_CD = RE.A_SISNKAI_CD");
        }
        if (paramBO.isCustomerUser()) {
            // お客様端末の場合
            sql.append(" AND BILL_VIEW.A_BILL_ID = RE.A_BILL_ID");
        }
    }


    /**
     * <p>[概 要] 【パターン 3】ビル配下の現用監視装置です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createPattern3(IReceptEquipInfoGetBO paramBO, StringBuffer sql) {

        sql.append("SELECT ");
        sql.append(HINT3);
        sql.append("null CLASS");
        sql.append(", DECODE(RE.A_BILL_ID, ?, 0, 1) RE_BILL_KBN");
        sql.append(", RE.A_BILL_ID RE_BILL_ID");
        sql.append(", BILL.A_BILL_NM BILL_BILL_NM");
        sql.append(", BILL.A_BILL_KNM BILL_BILL_KNM");
        sql.append(", BILL.A_BLRANK_CD BILL_BLRANK_CD");
        sql.append(", BILL.A_SITEN_CD BILL_SITEN_CD");
        sql.append(", BILL.A_EIGYO_CD BILL_EIGYO_CD");
        sql.append(", BILL.A_SC_CD BILL_SC_CD");
        sql.append(", RE.A_KANNIRE_ID RE_RE_ID");
        sql.append(", RE.A_FLOOR_CD RE_FLOOR_CD");
        sql.append(", NVL(FLOOR.A_FLOOR_NM, '？？？？？') FLOOR_FLOOR_NM");
        sql.append(", RE.A_KIKI_CD RE_KIKI_CD");
        sql.append(", RE.A_KANNIRE_CNM RE_CNM");
        sql.append(", RE.A_KANNIRE_KNM RE_KNM");
        sql.append(", RE.A_GOKI RE_GOKI");
        sql.append(", 1 SETUBI_SHURUI");
        sql.append(", KANI_RE.A_XFER_ID SOTI_ID");

        sql.append(", RE.A_SISNKAI_CD RE_SISNKAI_CD");
        sql.append(", RE.A_SISNJGSH_CD RE_SISNJGSH_CD");
        sql.append(", NVL(SK.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') RE_SISNKAI_NM");
        sql.append(", NVL(SJ.A_SISNJGSH_NM, '？？？？？？？？？？？？？？？？？？？？') RE_SISNJGSH_NM");

        sql.append(" FROM");
        sql.append(" E_KANNIRE RE");
        sql.append(", E_KIKIBILL BILL");
        sql.append(", E_STFOOR FLOOR");
        sql.append(", E_SISNKAI SK");
        sql.append(", E_SISNJGSH SJ");
        sql.append(", E_XFER XFER");
        sql.append(", E_KANNI_SYUU KANI_RE");
        sql.append(", E_SOTI SOTI");

        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(SIS_VIEW);
            sql.append(" SIS_VIEW1");
            sql.append(SIS_VIEW);
            sql.append(" SIS_VIEW2");
            sql.append(SIS_VIEW);
            sql.append(" SIS_VIEW3");
        }

        if (paramBO.isCustomerUser()) {
            // お客様端末の場合
            sql.append(BILL_VIEW);
            sql.append(" BILL_VIEW1");
            sql.append(BILL_VIEW);
            sql.append(" BILL_VIEW2");
        }

        sql.append(" WHERE");
        sql.append(" SOTI.A_BILL_ID = ?");
        sql.append(" AND SOTI.A_XFERUNIT_ID IS NULL");
        sql.append(" AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND XFER.A_XFER_ID = SOTI.A_XFER_ID");
        sql.append(" AND XFER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND KANI_RE.A_XFER_ID = XFER.A_XFER_ID");
        sql.append(" AND RE.A_KANNIRE_ID = KANI_RE.A_KANNIRE_ID");
        sql.append(" AND RE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND BILL.A_BILL_ID = RE.A_BILL_ID");
        sql.append(" AND BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND FLOOR.A_FLOOR_CD(+) = RE.A_FLOOR_CD");
        sql.append(" AND SK.A_SISNKAI_CD(+) = RE.A_SISNKAI_CD");
        sql.append(" AND SK.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND SJ.A_SISNKAI_CD(+) = RE.A_SISNKAI_CD");
        sql.append(" AND SJ.A_SISNJGSH_CD(+) = RE.A_SISNJGSH_CD");
        sql.append(" AND SJ.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND SIS_VIEW1.A_SISNKAI_CD = SOTI.A_SISNKAI_CD");
            sql.append(" AND SIS_VIEW2.A_SISNKAI_CD = XFER.A_SISNKAI_CD");
            sql.append(" AND SIS_VIEW3.A_SISNKAI_CD = RE.A_SISNKAI_CD");
        }
        if (paramBO.isCustomerUser()) {
            // お客様端末の場合
            sql.append(" AND BILL_VIEW1.A_BILL_ID = XFER.A_BILL_ID");
            sql.append(" AND BILL_VIEW2.A_BILL_ID = RE.A_BILL_ID");
        }
    }

    /**
     * <p>[概 要] 【パターン 4】ビル配下の現用情報転送装置ユニットです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createPattern4(IReceptEquipInfoGetBO paramBO, StringBuffer sql) {

        sql.append("SELECT ");
        sql.append(HINT4);
        sql.append("null CLASS");
        sql.append(", DECODE(RE.A_BILL_ID, ?, 0, 1) RE_BILL_KBN");
        sql.append(", RE.A_BILL_ID RE_BILL_ID");
        sql.append(", BILL.A_BILL_NM BILL_BILL_NM");
        sql.append(", BILL.A_BILL_KNM BILL_BILL_KNM");
        sql.append(", BILL.A_BLRANK_CD BILL_BLRANK_CD");
        sql.append(", BILL.A_SITEN_CD BILL_SITEN_CD");
        sql.append(", BILL.A_EIGYO_CD BILL_EIGYO_CD");
        sql.append(", BILL.A_SC_CD BILL_SC_CD");
        sql.append(", RE.A_KANNIRE_ID RE_RE_ID");
        sql.append(", RE.A_FLOOR_CD RE_FLOOR_CD");
        sql.append(", NVL(FLOOR.A_FLOOR_NM, '？？？？？') FLOOR_FLOOR_NM");
        sql.append(", RE.A_KIKI_CD RE_KIKI_CD");
        sql.append(", RE.A_KANNIRE_CNM RE_CNM");
        sql.append(", RE.A_KANNIRE_KNM RE_KNM");
        sql.append(", RE.A_GOKI RE_GOKI");
        sql.append(", 1 SETUBI_SHURUI");
        sql.append(", KANI_RE.A_XFER_ID SOTI_ID");

        sql.append(", RE.A_SISNKAI_CD RE_SISNKAI_CD");
        sql.append(", RE.A_SISNJGSH_CD RE_SISNJGSH_CD");
        sql.append(", NVL(SK.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') RE_SISNKAI_NM");
        sql.append(", NVL(SJ.A_SISNJGSH_NM, '？？？？？？？？？？？？？？？？？？？？') RE_SISNJGSH_NM");

        sql.append(" FROM");
        sql.append(" E_KANNIRE RE");
        sql.append(", E_KIKIBILL BILL");
        sql.append(", E_STFOOR FLOOR");
        sql.append(", E_SISNKAI SK");
        sql.append(", E_SISNJGSH SJ");
        sql.append(", E_XFER XFER");
        sql.append(", E_KANNI_SYUU KANI_RE");
        sql.append(", E_XFERUNIT XFER_UNIT");

        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(SIS_VIEW);
            sql.append(" SIS_VIEW1");
            sql.append(SIS_VIEW);
            sql.append(" SIS_VIEW2");
            sql.append(SIS_VIEW);
            sql.append(" SIS_VIEW3");
        }

        if (paramBO.isCustomerUser()) {
            // お客様端末の場合
            sql.append(BILL_VIEW);
            sql.append(" BILL_VIEW1");
            sql.append(BILL_VIEW);
            sql.append(" BILL_VIEW2");
        }

        sql.append(" WHERE");
        sql.append(" XFER_UNIT.A_BILL_ID = ?");
        sql.append(" AND XFER_UNIT.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND XFER.A_XFER_ID = XFER_UNIT.A_XFER_ID");
        sql.append(" AND XFER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND KANI_RE.A_XFER_ID = XFER.A_XFER_ID");
        sql.append(" AND RE.A_KANNIRE_ID = KANI_RE.A_KANNIRE_ID");
        sql.append(" AND RE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND BILL.A_BILL_ID = RE.A_BILL_ID");
        sql.append(" AND BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND FLOOR.A_FLOOR_CD(+) = RE.A_FLOOR_CD");
        sql.append(" AND SK.A_SISNKAI_CD(+) = RE.A_SISNKAI_CD");
        sql.append(" AND SK.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND SJ.A_SISNKAI_CD(+) = RE.A_SISNKAI_CD");
        sql.append(" AND SJ.A_SISNJGSH_CD(+) = RE.A_SISNJGSH_CD");
        sql.append(" AND SJ.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND SIS_VIEW1.A_SISNKAI_CD = XFER_UNIT.A_SISNKAI_CD");
            sql.append(" AND SIS_VIEW2.A_SISNKAI_CD = XFER.A_SISNKAI_CD");
            sql.append(" AND SIS_VIEW3.A_SISNKAI_CD = RE.A_SISNKAI_CD");
        }
        if (paramBO.isCustomerUser()) {
            // お客様端末の場合
            sql.append(" AND BILL_VIEW1.A_BILL_ID = XFER.A_BILL_ID");
            sql.append(" AND BILL_VIEW2.A_BILL_ID = RE.A_BILL_ID");
        }
    }

    /**
     * <p>[概 要] 【パターン 5】ビル配下の現用転送装置ユニットです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createPattern5(IReceptEquipInfoGetBO paramBO, StringBuffer sql) {

        sql.append("SELECT ");
        sql.append(HINT5);
        sql.append("null CLASS");
        sql.append(", DECODE(RE.A_BILL_ID, ?, 0, 1) RE_BILL_KBN");
        sql.append(", RE.A_BILL_ID RE_BILL_ID");
        sql.append(", BILL.A_BILL_NM BILL_BILL_NM");
        sql.append(", BILL.A_BILL_KNM BILL_BILL_KNM");
        sql.append(", BILL.A_BLRANK_CD BILL_BLRANK_CD");
        sql.append(", BILL.A_SITEN_CD BILL_SITEN_CD");
        sql.append(", BILL.A_EIGYO_CD BILL_EIGYO_CD");
        sql.append(", BILL.A_SC_CD BILL_SC_CD");
        sql.append(", RE.A_KANNIRE_ID RE_RE_ID");
        sql.append(", RE.A_FLOOR_CD RE_FLOOR_CD");
        sql.append(", NVL(FLOOR.A_FLOOR_NM, '？？？？？') FLOOR_FLOOR_NM");
        sql.append(", RE.A_KIKI_CD RE_KIKI_CD");
        sql.append(", RE.A_KANNIRE_CNM RE_CNM");
        sql.append(", RE.A_KANNIRE_KNM RE_KNM");
        sql.append(", RE.A_GOKI RE_GOKI");
        sql.append(", 1 SETUBI_SHURUI");
        sql.append(", KANI_RE.A_XFER_ID SOTI_ID");

        sql.append(", RE.A_SISNKAI_CD RE_SISNKAI_CD");
        sql.append(", RE.A_SISNJGSH_CD RE_SISNJGSH_CD");
        sql.append(", NVL(SK.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') RE_SISNKAI_NM");
        sql.append(", NVL(SJ.A_SISNJGSH_NM, '？？？？？？？？？？？？？？？？？？？？') RE_SISNJGSH_NM");

        sql.append(" FROM");
        sql.append(" E_KANNIRE RE");
        sql.append(", E_KIKIBILL BILL");
        sql.append(", E_STFOOR FLOOR");
        sql.append(", E_SISNKAI SK");
        sql.append(", E_SISNJGSH SJ");
        sql.append(", E_XFER XFER");
        sql.append(", E_KANNI_SYUU KANI_RE");
        sql.append(", E_XFERUNIT XFER_UNIT");
        sql.append(", E_SOTI SOTI");

        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(SIS_VIEW);
            sql.append(" SIS_VIEW1");
            sql.append(SIS_VIEW);
            sql.append(" SIS_VIEW2");
            sql.append(SIS_VIEW);
            sql.append(" SIS_VIEW3");
            sql.append(SIS_VIEW);
            sql.append(" SIS_VIEW4");
        }

        if (paramBO.isCustomerUser()) {
            // お客様端末の場合
            sql.append(BILL_VIEW);
            sql.append(" BILL_VIEW1");
            sql.append(BILL_VIEW);
            sql.append(" BILL_VIEW2");
            sql.append(BILL_VIEW);
            sql.append(" BILL_VIEW3");
        }

        sql.append(" WHERE");
        sql.append(" SOTI.A_BILL_ID = ?");
        sql.append(" AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND XFER_UNIT.A_XFERUNIT_ID = SOTI.A_XFERUNIT_ID");
        sql.append(" AND XFER_UNIT.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND XFER.A_XFER_ID = XFER_UNIT.A_XFER_ID");
        sql.append(" AND XFER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND KANI_RE.A_XFER_ID = XFER.A_XFER_ID");
        sql.append(" AND RE.A_KANNIRE_ID = KANI_RE.A_KANNIRE_ID");
        sql.append(" AND RE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND BILL.A_BILL_ID = RE.A_BILL_ID");
        sql.append(" AND BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND FLOOR.A_FLOOR_CD(+) = RE.A_FLOOR_CD");
        sql.append(" AND SK.A_SISNKAI_CD(+) = RE.A_SISNKAI_CD");
        sql.append(" AND SK.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND SJ.A_SISNKAI_CD(+) = RE.A_SISNKAI_CD");
        sql.append(" AND SJ.A_SISNJGSH_CD(+) = RE.A_SISNJGSH_CD");
        sql.append(" AND SJ.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND SIS_VIEW1.A_SISNKAI_CD = SOTI.A_SISNKAI_CD");
            sql.append(" AND SIS_VIEW2.A_SISNKAI_CD = XFER_UNIT.A_SISNKAI_CD");
            sql.append(" AND SIS_VIEW3.A_SISNKAI_CD = XFER.A_SISNKAI_CD");
            sql.append(" AND SIS_VIEW4.A_SISNKAI_CD = RE.A_SISNKAI_CD");
        }
        if (paramBO.isCustomerUser()) {
            // お客様端末の場合
            sql.append(" AND BILL_VIEW1.A_BILL_ID = XFER_UNIT.A_BILL_ID");
            sql.append(" AND BILL_VIEW2.A_BILL_ID = XFER.A_BILL_ID");
            sql.append(" AND BILL_VIEW3.A_BILL_ID = RE.A_BILL_ID");
        }
    }

    /**
     * <p>[概 要] 【パターン 6】ビル配下の現用SNMP監視装置ユニットです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createPattern6(IReceptEquipInfoGetBO paramBO, StringBuffer sql) {

        sql.append("SELECT ");
        sql.append(HINT6);
        sql.append("null CLASS");
        sql.append(", DECODE(RE.A_BILL_ID, ?, 0, 1) RE_BILL_KBN");
        sql.append(", RE.A_BILL_ID RE_BILL_ID");
        sql.append(", BILL.A_BILL_NM BILL_BILL_NM");
        sql.append(", BILL.A_BILL_KNM BILL_BILL_KNM");
        sql.append(", BILL.A_BLRANK_CD BILL_BLRANK_CD");
        sql.append(", BILL.A_SITEN_CD BILL_SITEN_CD");
        sql.append(", BILL.A_EIGYO_CD BILL_EIGYO_CD");
        sql.append(", BILL.A_SC_CD BILL_SC_CD");
        sql.append(", RE.A_KANNIRE_ID RE_RE_ID");
        sql.append(", RE.A_FLOOR_CD RE_FLOOR_CD");
        sql.append(", NVL(FLOOR.A_FLOOR_NM, '？？？？？') FLOOR_FLOOR_NM");
        sql.append(", RE.A_KIKI_CD RE_KIKI_CD");
        sql.append(", RE.A_KANNIRE_CNM RE_CNM");
        sql.append(", RE.A_KANNIRE_KNM RE_KNM");
        sql.append(", RE.A_GOKI RE_GOKI");
        sql.append(", 2 SETUBI_SHURUI");
        sql.append(", KANI_RE.A_SNMP_SOTI_ID SOTI_ID");

        sql.append(", RE.A_SISNKAI_CD RE_SISNKAI_CD");
        sql.append(", RE.A_SISNJGSH_CD RE_SISNJGSH_CD");
        sql.append(", NVL(SK.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') RE_SISNKAI_NM");
        sql.append(", NVL(SJ.A_SISNJGSH_NM, '？？？？？？？？？？？？？？？？？？？？') RE_SISNJGSH_NM");

        sql.append(" FROM");
        sql.append(" E_KANNIRE RE");
        sql.append(", E_KIKIBILL BILL");
        sql.append(", E_STFOOR FLOOR");
        sql.append(", E_SISNKAI SK");
        sql.append(", E_SISNJGSH SJ");
        sql.append(", E_KANNI_SYUU KANI_RE");
        sql.append(", E_SOTI SOTI");

        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(SIS_VIEW);
            sql.append(" SIS_VIEW1");
            sql.append(SIS_VIEW);
            sql.append(" SIS_VIEW2");
        }

        if (paramBO.isCustomerUser()) {
            // お客様端末の場合
            sql.append(BILL_VIEW);
            sql.append(" BILL_VIEW");
        }

        sql.append(" WHERE");
        sql.append(" SOTI.A_BILL_ID = ?");
        sql.append(" AND SOTI.A_SOTI_IF_CD = " + SotiIfCdConstants.SNMP);
        sql.append(" AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND KANI_RE.A_SNMP_SOTI_ID = SOTI.A_SOTI_ID");
        sql.append(" AND RE.A_KANNIRE_ID = KANI_RE.A_KANNIRE_ID");
        sql.append(" AND RE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND BILL.A_BILL_ID = RE.A_BILL_ID");
        sql.append(" AND BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND FLOOR.A_FLOOR_CD(+) = RE.A_FLOOR_CD");
        sql.append(" AND SK.A_SISNKAI_CD(+) = RE.A_SISNKAI_CD");
        sql.append(" AND SK.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND SJ.A_SISNKAI_CD(+) = RE.A_SISNKAI_CD");
        sql.append(" AND SJ.A_SISNJGSH_CD(+) = RE.A_SISNJGSH_CD");
        sql.append(" AND SJ.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND SIS_VIEW1.A_SISNKAI_CD = SOTI.A_SISNKAI_CD");
            sql.append(" AND SIS_VIEW2.A_SISNKAI_CD = RE.A_SISNKAI_CD");
        }
        if (paramBO.isCustomerUser()) {
            // お客様端末の場合
            sql.append(" AND BILL_VIEW.A_BILL_ID = RE.A_BILL_ID");
        }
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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo) throws SQLException {

        IReceptEquipInfoGetBO paramBO = (IReceptEquipInfoGetBO) bo;

        int index = 1;

        //【パターン1】
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            ps.setString(index++, paramBO.getTermId());
        }
        ps.setString(index++, paramBO.getBillId());

        //【パターン2】
        ps.setString(index++, paramBO.getBillId());
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            ps.setString(index++, paramBO.getTermId());
            ps.setString(index++, paramBO.getTermId());
        }
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            ps.setString(index++, paramBO.getTermId());
        }
        ps.setString(index++, paramBO.getBillId());

        // 【パターン3】
        ps.setString(index++, paramBO.getBillId());
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            ps.setString(index++, paramBO.getTermId());
            ps.setString(index++, paramBO.getTermId());
            ps.setString(index++, paramBO.getTermId());
        }
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            ps.setString(index++, paramBO.getTermId());
            ps.setString(index++, paramBO.getTermId());
        }
        ps.setString(index++, paramBO.getBillId());

        // 【パターン4】
        ps.setString(index++, paramBO.getBillId());
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            ps.setString(index++, paramBO.getTermId());
            ps.setString(index++, paramBO.getTermId());
            ps.setString(index++, paramBO.getTermId());
        }
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            ps.setString(index++, paramBO.getTermId());
            ps.setString(index++, paramBO.getTermId());
        }
        ps.setString(index++, paramBO.getBillId());

        // 【パターン5】
        ps.setString(index++, paramBO.getBillId());
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            ps.setString(index++, paramBO.getTermId());
            ps.setString(index++, paramBO.getTermId());
            ps.setString(index++, paramBO.getTermId());
            ps.setString(index++, paramBO.getTermId());
        }
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            ps.setString(index++, paramBO.getTermId());
            ps.setString(index++, paramBO.getTermId());
            ps.setString(index++, paramBO.getTermId());
        }
        ps.setString(index++, paramBO.getBillId());

        // 【パターン6】
        ps.setString(index++, paramBO.getBillId());
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            ps.setString(index++, paramBO.getTermId());
            ps.setString(index++, paramBO.getTermId());
        }
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            ps.setString(index++, paramBO.getTermId());
        }
        ps.setString(index++, paramBO.getBillId());

        return ps;
    }


    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 返す java.util.List のエレメントは収容設備情報（Ｂ系）
     *            (ReceptEquipInfoBSeriesGetRsltBO)のみ設定されています。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        ArrayList list = new ArrayList();
        ResultSetWrap rsw = new ResultSetWrap(rs);
        while (rsw.next()) {

            // 収容設備情報（Ｂ系）結果格納オブジェクト
            ReceptEquipInfoBSeriesGetRsltBO rsltBO = new ReceptEquipInfoBSeriesGetRsltBO();
            // 階層種別
            rsltBO.setBSeriesClassType(rsw.getIntNull("CLASS"));

            // 表示装置情報
            DispEquipInfoBO dispEquipInfoBO = new DispEquipInfoBO();
            dispEquipInfoBO.setBillDiv(rsw.getIntNull("RE_BILL_KBN"));
            dispEquipInfoBO.setBillId(rsw.getString("RE_BILL_ID"));
            dispEquipInfoBO.setBillNm(rsw.getString("BILL_BILL_NM"));
            dispEquipInfoBO.setBillKnm(rsw.getString("BILL_BILL_KNM"));
            dispEquipInfoBO.setBlrankCd(rsw.getIntNull("BILL_BLRANK_CD"));
            dispEquipInfoBO.setSitenCd(rsw.getIntNull("BILL_SITEN_CD"));
            dispEquipInfoBO.setEigyoCd(rsw.getIntNull("BILL_EIGYO_CD"));
            dispEquipInfoBO.setScCd(rsw.getIntNull("BILL_SC_CD"));
            dispEquipInfoBO.setDivId(rsw.getString("RE_RE_ID"));
            dispEquipInfoBO.setFloorCd(rsw.getIntNull("RE_FLOOR_CD"));
            dispEquipInfoBO.setFloorNm(rsw.getString("FLOOR_FLOOR_NM"));
            // 故障管理ID:0000529 修正行
            //dispEquipInfoBO.setKikiCd(rsw.getIntNull("RE_KIKI_CD"));
            dispEquipInfoBO.setKikiCd(rsw.getLongNull("RE_KIKI_CD"));
            dispEquipInfoBO.setDivNm1(rsw.getString("RE_CNM"));
            dispEquipInfoBO.setDivNm2(rsw.getString("RE_KNM"));
            dispEquipInfoBO.setGoki(rsw.getIntNull("RE_GOKI"));

            dispEquipInfoBO.setSisnkaiCd(rsw.getIntNull("RE_SISNKAI_CD"));
            dispEquipInfoBO.setSisnjgshCd(rsw.getIntNull("RE_SISNJGSH_CD"));
            dispEquipInfoBO.setSisnkaiNm(rsw.getString("RE_SISNKAI_NM"));
            dispEquipInfoBO.setSisnjgshNm(rsw.getString("RE_SISNJGSH_NM"));

            rsltBO.setBkupREInfoBO(dispEquipInfoBO);

            // 設備種類
            rsltBO.setEquipType(rsw.getIntNull("SETUBI_SHURUI"));
            // 装置ID
            rsltBO.setEquipId(rsw.getString("SOTI_ID"));

            list.add(rsltBO);
        }
        return list;
    }

}

/*
 * $Log: ReceptEquipInfoBSeriesGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */