package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdisp;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.ReSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.SotiIfCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.DispEquipInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.EquipInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.IReceptEquipInfoGetBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.ReceptEquipInfoBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 収容設備一覧（Ｍ系）取得永続化データアクセスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/17 CWK2-0120PT 対応。
 *            2005/11/30 CWK2-0239PT 対応。
 *            2005/12/13 CWK2-0295PT 対応。
 *            2006/2/7 CWK2-0219PT 対応。
 *            2006/3/1 CWK2-0028 SI3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2006/3/1 藤本 薫 CWK2-0028 SI3 SQL改善
 */
public class ReceptEquipInfoMSeriesGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ReceptEquipInfoMSeriesGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "収容設備一覧（Ｍ系）取得";

    // CWK2-0028 SI3 追加開始
    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "ReceptEquipInfoMSeriesGetDAO";
    // CWK2-0028 SI3 追加終了

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("RULE", "ReceptEquipInfoMSeriesGetDAO");

    /**
     * お客様用監視設備資産管理会社テーブルから監視対象の設備資産管理会社CDを取得するインラインビューです。
     */
    private static final String CK_VIEW
                = ", (SELECT A_SISNKAI_CD FROM E_OK_KAN_SET_SISN WHERE A_TERM_ID = ?)";

    /**
     * お客様用個別区域テーブルから監視対象のビルIDを取得するインラインビューです。
     */
    private static final String CA_VIEW
                = ", (SELECT A_BILL_ID FROM E_OK_KOAREA WHERE A_TERM_ID = ?)";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public ReceptEquipInfoMSeriesGetDAO(String newUserId) {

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

        // 収容設備一覧（Ｍ系）取得実行パラメータ
        IReceptEquipInfoGetBO paramBO = (IReceptEquipInfoGetBO) bo;

        StringBuffer sql = new StringBuffer();

        // 【パターン 1】ビル配下の現用センタ接続装置
        createPattern1(paramBO, sql);
        sql.append(" UNION ");

        // 【パターン 2】ビル配下の現用監視装置(→センタ接続装置(直収))
        createPattern2(paramBO, sql);
        sql.append(" UNION ");

        // 【パターン 3】ビル配下の現用情報転送装置ユニット(→センタ接続装置)
        createPattern3(paramBO, sql);
        sql.append(" UNION ");

        // 【パターン 4】ビル配下の現用監視装置(→情報転送装置ユニット→センタ接続装置)
        createPattern4(paramBO, sql);
        sql.append(" UNION ");

        // 【パターン 5】ビル配下の現用情報転送装置(→センタ接続装置)
        createPattern5(paramBO, sql);
        sql.append(" UNION ");

        // 【パターン 6】ビル配下の現用監視装置(→情報転送装置→センタ接続装置)
        createPattern6(paramBO, sql);
        sql.append(" UNION ");

        // 【パターン 7】ビル配下の現用情報転送装置ユニット(→情報転送装置→センタ接続装置)
        createPattern7(paramBO, sql);
        sql.append(" UNION ");

        // 【パターン 8】ビル配下の現用監視装置(→情報転送装置ユニット→情報転送装置→センタ接続装置)
        createPattern8(paramBO, sql);
        sql.append(" UNION ");

        // 【パターン 9】ビル配下の現用監視装置(→情報転送装置(仮想RE)→センタ接続装置)
        createPattern9(paramBO, sql);
        sql.append(" UNION ");

        // 【パターン 10】ビル配下の現用情報転送装置ユニット(→情報転送装置(仮想RE)→センタ接続装置)
        createPattern10(paramBO, sql);
        sql.append(" UNION ");

        // 【パターン 11】ビル配下の現用監視装置(→情報転送装置ユニット→情報転送装置(仮想RE)→センタ接続装置)
        createPattern11(paramBO, sql);
        sql.append(" UNION ");

        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合

            // 【パターン 12】ビル配下の現用情報転送装置
            createPattern12(paramBO, sql);
            sql.append(" UNION ");

            // 【パターン 13】ビル配下の現用監視装置(→情報転送装置)
            createPattern13(paramBO, sql);
            sql.append(" UNION ");

            // 【パターン 14】ビル配下の現用情報転送装置ユニット(→情報転送装置)
            createPattern14(paramBO, sql);
            sql.append(" UNION ");

            // 【パターン 15】ビル配下の現用監視装置(→情報転送装置ユニット→情報転送装置)
            createPattern15(paramBO, sql);
            sql.append(" UNION ");

            // 【パターン 16】ビル配下の現用監視装置(→情報転送装置(仮想RE))
            createPattern16(paramBO, sql);
            sql.append(" UNION ");

            // 【パターン 17】ビル配下の現用情報転送装置ユニット(→情報転送装置(仮想RE))
            createPattern17(paramBO, sql);
            sql.append(" UNION ");

            // 【パターン 18】ビル配下の現用監視装置(→情報転送装置ユニット→情報転送装置(仮想RE))
            createPattern18(paramBO, sql);
            sql.append(" UNION ");

            // 【パターン 19】ビル配下の現用情報転送装置ユニット
            createPattern19(paramBO, sql);
            sql.append(" UNION ");

            // 【パターン 20】ビル配下の現用監視装置（→情報転送装置ユニット）
            createPattern20(paramBO, sql);
            sql.append(" UNION ");

            // 【パターン 21-①】ビル配下の現用監視装置
            createPattern211(paramBO, sql);
            sql.append(" UNION ");

            // 【パターン 21-②】ビル配下の現用監視装置
            createPattern212(paramBO, sql);
            sql.append(" UNION ");
        }

        // 【パターン 22】ビル配下の現用SNMP装置
        createPattern22(paramBO, sql);

        sql.append(" ORDER BY D_FLOOR_CD, D_KIKI_CD, D_GOKI");

        return sql.toString();

    }

    /**
     * <p>[概 要] 【パターン 1】ビル配下の現用センタ接続装置のSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createPattern1(IReceptEquipInfoGetBO paramBO, StringBuffer sql) {

        sql.append("SELECT ");
        // CWK2-0028 SI3 修正開始
        // sql.append(HINT);
        sql.append(DBUtil.createSelHint("ORDERED INDEX(CE E_CENTER_DIV_N2) INDEX(MB E_KIKIBILL_N1) INDEX(MF E_STFOOR_P)"
                  + " INDEX(SK E_SISNKAI_N1) INDEX(SJ E_SISNJGSH_N2) USE_NL(CE MB MF SK SJ)", PG_NAME));
        // CWK2-0028 SI3 修正終了
        sql.append(ReceptEquipInfoBO.CLASS_TYPE_1);
        sql.append(" CLASS");
        sql.append(", 0 M_BILKB");
        sql.append(", CE.A_BILL_ID M_BILL_ID");
        sql.append(", MB.A_BILL_NM M_BILL_NM");
        sql.append(", MB.A_BILL_KNM M_BILL_KNM");
        sql.append(", MB.A_BLRANK_CD M_BLRANK_CD");
        sql.append(", MB.A_SITEN_CD M_SITEN_CD");
        sql.append(", MB.A_EIGYO_CD M_EIGYO_CD");
        sql.append(", MB.A_SC_CD M_SC_CD");
        sql.append(", CE.A_CENTER_DIV_ID M_DIV_ID");
        sql.append(", CE.A_FLOOR_CD M_FLOOR_CD");
        sql.append(", NVL(MF.A_FLOOR_NM, '？？？？？') M_FLOOR_NM");
        sql.append(", CE.A_KIKI_CD M_KIKI_CD");
        sql.append(", CE.A_CENTER_DIV_C_NM M_DIV_C_NM");
        sql.append(", CE.A_CENTER_DIV_K_NM M_DIV_K_NM");
        sql.append(", CE.A_GOKI M_GOKI");
        sql.append(", 0 R_BILKB");
        sql.append(", CE.A_BILL_ID R_BILL_ID");
        sql.append(", MB.A_BILL_NM R_BILL_NM");
        sql.append(", MB.A_BILL_KNM R_BILL_KNM");
        sql.append(", MB.A_BLRANK_CD R_BLRANK_CD");
        sql.append(", MB.A_SITEN_CD R_SITEN_CD");
        sql.append(", MB.A_EIGYO_CD R_EIGYO_CD");
        sql.append(", MB.A_SC_CD R_SC_CD");
        sql.append(", CE.A_CENTER_DIV_ID R_DIV_ID");
        sql.append(", CE.A_FLOOR_CD R_FLOOR_CD");
        sql.append(", NVL(MF.A_FLOOR_NM, '？？？？？') R_FLOOR_NM");
        sql.append(", CE.A_KIKI_CD R_KIKI_CD");
        sql.append(", CE.A_CENTER_DIV_C_NM R_DIV_C_NM");
        sql.append(", CE.A_CENTER_DIV_K_NM R_DIV_K_NM");
        sql.append(", CE.A_GOKI R_GOKI");
        sql.append(", 0 U_BILKB");
        sql.append(", CE.A_BILL_ID U_BILL_ID");
        sql.append(", MB.A_BILL_NM U_BILL_NM");
        sql.append(", MB.A_BILL_KNM U_BILL_KNM");
        sql.append(", MB.A_BLRANK_CD U_BLRANK_CD");
        sql.append(", MB.A_SITEN_CD U_SITEN_CD");
        sql.append(", MB.A_EIGYO_CD U_EIGYO_CD");
        sql.append(", MB.A_SC_CD U_SC_CD");
        sql.append(", null U_DIV_ID");
        sql.append(", null U_FLOOR_CD");
        sql.append(", null U_FLOOR_NM");
        sql.append(", null U_KIKI_CD");
        sql.append(", null U_DIV_C_NM");
        sql.append(", null U_DIV_K_NM");
        sql.append(", null U_GOKI");
        sql.append(", null P_DIV_ID");
        sql.append(", null P_FLOOR_CD");
        sql.append(", null P_FLOOR_NM");
        sql.append(", null P_KIKI_CD");
        sql.append(", null P_DIV_C_NM");
        sql.append(", null P_DIV_K_NM");
        sql.append(", null P_GOKI");
        sql.append(", CE.A_CENTER_DIV_ID D_DIV_ID");
        sql.append(", CE.A_FLOOR_CD D_FLOOR_CD");
        sql.append(", null D_SOTIGN_CD");
        sql.append(", NVL(MF.A_FLOOR_NM, '？？？？？') D_FLOOR_NM");
        sql.append(", null D_SOTIGN_NM");
        sql.append(", CE.A_KIKI_CD D_KIKI_CD");
        sql.append(", CE.A_CENTER_DIV_C_NM D_DIV_C_NM");
        sql.append(", CE.A_CENTER_DIV_K_NM D_DIV_K_NM");
        sql.append(", CE.A_GOKI D_GOKI");
        sql.append(", CE.A_SISNKAI_CD D_SISNKAI_CD");
        sql.append(", CE.A_SISNJGSH_CD D_SISNJGSH_CD");
        sql.append(", NVL(SK.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') D_SISNKAI_NM");
        sql.append(", NVL(SJ.A_SISNJGSH_NM, '？？？？？？？？？？？？？？？？？？？？') D_SISNJGSH_NM");
        sql.append(", null D_UNIT_SU");
        sql.append(", null D_UNIT_SYU_MDT");
        sql.append(", null D_SOTI_IF_CD");
        sql.append(" FROM");
        sql.append(" E_CENTER_DIV CE");
        sql.append(", E_KIKIBILL MB");
        sql.append(", E_STFOOR MF");
        sql.append(", E_SISNKAI SK");
        sql.append(", E_SISNJGSH SJ");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(CK_VIEW);
            sql.append(" CK");
        }
        sql.append(" WHERE");
        sql.append(" CE.A_BILL_ID = ?");
        sql.append(" AND CE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND MB.A_BILL_ID = CE.A_BILL_ID");
        sql.append(" AND MB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND MF.A_FLOOR_CD(+) = CE.A_FLOOR_CD");
        sql.append(" AND SK.A_SISNKAI_CD(+) = CE.A_SISNKAI_CD");
        sql.append(" AND SK.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND SJ.A_SISNKAI_CD(+) = CE.A_SISNKAI_CD");
        sql.append(" AND SJ.A_SISNJGSH_CD(+) = CE.A_SISNJGSH_CD");
        sql.append(" AND SJ.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND CK.A_SISNKAI_CD = CE.A_SISNKAI_CD");
        }
    }

    /**
     * <p>[概 要] 【パターン 2】ビル配下の現用監視装置(→センタ接続装置(直収))のSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createPattern2(IReceptEquipInfoGetBO paramBO, StringBuffer sql) {

        sql.append("SELECT ");
        // CWK2-0028 SI3 修正開始
        // sql.append(HINT);
        sql.append(DBUtil.createSelHint("ORDERED INDEX(SO E_SOTI_N2) INDEX(PB E_KIKIBILL_N1) INDEX(XF E_XFER_N7)"
                  + " INDEX(CE E_CENTER_DIV_N1) INDEX(PG E_SOTIGN_P) INDEX(PF E_STFOOR_P) INDEX(MB E_KIKIBILL_N1)"
                  + " INDEX(MF E_STFOOR_P) INDEX(SK E_SISNKAI_N1) INDEX(SJ E_SISNJGSH_N2)"
                  + " USE_NL(SO PB PF PG XF CE MB MF SK SJ)", PG_NAME));
        // CWK2-0028 SI3 修正終了
        sql.append(ReceptEquipInfoBO.CLASS_TYPE_2);
        sql.append(" CLASS");
        sql.append(", DECODE(CE.A_BILL_ID, ?, 0, 1) M_BILKB");
        sql.append(", CE.A_BILL_ID M_BILL_ID");
        sql.append(", MB.A_BILL_NM M_BILL_NM");
        sql.append(", MB.A_BILL_KNM M_BILL_KNM");
        sql.append(", MB.A_BLRANK_CD M_BLRANK_CD");
        sql.append(", MB.A_SITEN_CD M_SITEN_CD");
        sql.append(", MB.A_EIGYO_CD M_EIGYO_CD");
        sql.append(", MB.A_SC_CD M_SC_CD");
        sql.append(", CE.A_CENTER_DIV_ID M_DIV_ID");
        sql.append(", CE.A_FLOOR_CD M_FLOOR_CD");
        sql.append(", NVL(MF.A_FLOOR_NM, '？？？？？') M_FLOOR_NM");
        sql.append(", CE.A_KIKI_CD M_KIKI_CD");
        sql.append(", CE.A_CENTER_DIV_C_NM M_DIV_C_NM");
        sql.append(", CE.A_CENTER_DIV_K_NM M_DIV_K_NM");
        sql.append(", CE.A_GOKI M_GOKI");
        sql.append(", DECODE(CE.A_BILL_ID, ?, 0, 1) R_BILKB");
        sql.append(", CE.A_BILL_ID R_BILL_ID");
        sql.append(", MB.A_BILL_NM R_BILL_NM");
        sql.append(", MB.A_BILL_KNM R_BILL_KNM");
        sql.append(", MB.A_BLRANK_CD R_BLRANK_CD");
        sql.append(", MB.A_SITEN_CD R_SITEN_CD");
        sql.append(", MB.A_EIGYO_CD R_EIGYO_CD");
        sql.append(", MB.A_SC_CD R_SC_CD");
        sql.append(", CE.A_CENTER_DIV_ID R_DIV_ID");
        sql.append(", CE.A_FLOOR_CD R_FLOOR_CD");
        sql.append(", NVL(MF.A_FLOOR_NM, '？？？？？') R_FLOOR_NM");
        sql.append(", CE.A_KIKI_CD R_KIKI_CD");
        sql.append(", CE.A_CENTER_DIV_C_NM R_DIV_C_NM");
        sql.append(", CE.A_CENTER_DIV_K_NM R_DIV_K_NM");
        sql.append(", CE.A_GOKI R_GOKI");
        sql.append(", 0 U_BILKB");
        sql.append(", SO.A_BILL_ID U_BILL_ID");
        sql.append(", PB.A_BILL_NM U_BILL_NM");
        sql.append(", PB.A_BILL_KNM U_BILL_KNM");
        sql.append(", PB.A_BLRANK_CD U_BLRANK_CD");
        sql.append(", PB.A_SITEN_CD U_SITEN_CD");
        sql.append(", PB.A_EIGYO_CD U_EIGYO_CD");
        sql.append(", PB.A_SC_CD U_SC_CD");
        sql.append(", null U_DIV_ID");
        sql.append(", null U_FLOOR_CD");
        sql.append(", null U_FLOOR_NM");
        sql.append(", null U_KIKI_CD");
        sql.append(", null U_DIV_C_NM");
        sql.append(", null U_DIV_K_NM");
        sql.append(", null U_GOKI");
        sql.append(", SO.A_SOTI_ID P_DIV_ID");
        sql.append(", SO.A_FLOOR_CD P_FLOOR_CD");
        sql.append(", NVL(PF.A_FLOOR_NM, '？？？？？') P_FLOOR_NM");
        sql.append(", SO.A_KIKI_CD P_KIKI_CD");
        sql.append(", SO.A_SOT_NM1 P_DIV_C_NM");
        sql.append(", SO.A_SOT_NM2 P_DIV_K_NM");
        sql.append(", SO.A_GOKI P_GOKI");
        sql.append(", SO.A_SOTI_ID D_DIV_ID");
        sql.append(", SO.A_FLOOR_CD D_FLOOR_CD");
        sql.append(", SO.A_SOTIGN_CD D_SOTIGN_CD");
        sql.append(", NVL(PF.A_FLOOR_NM, '？？？？？') D_FLOOR_NM");
        sql.append(", NVL(PG.A_SOTIGN_NM, '？？？？？？？？？？？？') D_SOTIGN_NM");
        sql.append(", SO.A_KIKI_CD D_KIKI_CD");
        sql.append(", SO.A_SOT_NM1 D_DIV_C_NM");
        sql.append(", SO.A_SOT_NM2 D_DIV_K_NM");
        sql.append(", SO.A_GOKI D_GOKI");
        sql.append(", SO.A_SISNKAI_CD D_SISNKAI_CD");
        sql.append(", SO.A_SISNJGSH_CD D_SISNJGSH_CD");
        sql.append(", NVL(SK.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') D_SISNKAI_NM");
        sql.append(", NVL(SJ.A_SISNJGSH_NM, '？？？？？？？？？？？？？？？？？？？？') D_SISNJGSH_NM");
        sql.append(", SO.A_UNIT_SU D_UNIT_SU");
        sql.append(", SO.A_UNIT_SYU_MDT D_UNIT_SYU_MDT");
        sql.append(", SO.A_SOTI_IF_CD D_SOTI_IF_CD");
        sql.append(" FROM");
        sql.append(" E_SOTI SO");
        sql.append(", E_KIKIBILL PB");
        sql.append(", E_STFOOR PF");
        sql.append(", E_SOTIGN PG");
        sql.append(", E_XFER XF");
        sql.append(", E_CENTER_DIV CE");
        sql.append(", E_KIKIBILL MB");
        sql.append(", E_STFOOR MF");
        sql.append(", E_SISNKAI SK");
        sql.append(", E_SISNJGSH SJ");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(CK_VIEW);
            sql.append(" CK1");
            sql.append(CK_VIEW);
            sql.append(" CK2");
        }
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            sql.append(CA_VIEW);
            sql.append(" CA");
        }
        sql.append(" WHERE");
        sql.append(" SO.A_BILL_ID = ?");
        sql.append(" AND SO.A_XFERUNIT_ID IS NULL");
        sql.append(" AND SO.A_SOTI_ID <> SO.A_XFER_ID ");
        sql.append(" AND SO.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND PB.A_BILL_ID = SO.A_BILL_ID");
        sql.append(" AND PB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND PF.A_FLOOR_CD(+) = SO.A_FLOOR_CD");
        sql.append(" AND PG.A_SOTIGN_CD(+) = SO.A_SOTIGN_CD");
        sql.append(" AND XF.A_XFER_ID = SO.A_XFER_ID");
        sql.append(" AND XF.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND CE.A_CENTER_DIV_ID = XF.A_XFER_ID");
        sql.append(" AND CE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND MB.A_BILL_ID = CE.A_BILL_ID");
        sql.append(" AND MB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND MF.A_FLOOR_CD(+) = CE.A_FLOOR_CD");
        sql.append(" AND SK.A_SISNKAI_CD(+) = SO.A_SISNKAI_CD");
        sql.append(" AND SK.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND SJ.A_SISNKAI_CD(+) = SO.A_SISNKAI_CD");
        sql.append(" AND SJ.A_SISNJGSH_CD(+) = SO.A_SISNJGSH_CD");
        sql.append(" AND SJ.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND CK1.A_SISNKAI_CD = SO.A_SISNKAI_CD");
            sql.append(" AND CK2.A_SISNKAI_CD = CE.A_SISNKAI_CD");
        }
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            sql.append(" AND CA.A_BILL_ID = CE.A_BILL_ID");
        }
    }

    /**
     * <p>[概 要] 【パターン 3】ビル配下の現用情報転送装置ユニット(→センタ接続装置)のSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createPattern3(IReceptEquipInfoGetBO paramBO, StringBuffer sql) {

        sql.append("SELECT ");
        // CWK2-0028 SI3 修正開始
        // sql.append(HINT);
        sql.append(DBUtil.createSelHint("ORDERED INDEX(CE E_CENTER_DIV_N1) INDEX(MB E_KIKIBILL_N1)"
                  + " INDEX(MF A_FLOOR_CD_P) INDEX(SK E_SISNKAI_N1) INDEX(SJ E_SISNJGSH_N2) INDEX(XF E_XFER_N7)"
                  + " INDEX(UF A_FLOOR_CD_P) INDEX(XU E_XFERUNIT_N2) INDEX(UB E_KIKIBILL_N1)"
                  + " USE_NL(XU UB UF XF CE MB MF SK SJ)", PG_NAME));
        // CWK2-0028 SI3 修正終了
        sql.append(ReceptEquipInfoBO.CLASS_TYPE_3);
        sql.append(" CLASS");
        sql.append(", DECODE(CE.A_BILL_ID, ?, 0, 1) M_BILKB");
        sql.append(", CE.A_BILL_ID M_BILL_ID");
        sql.append(", MB.A_BILL_NM M_BILL_NM");
        sql.append(", MB.A_BILL_KNM M_BILL_KNM");
        sql.append(", MB.A_BLRANK_CD M_BLRANK_CD");
        sql.append(", MB.A_SITEN_CD M_SITEN_CD");
        sql.append(", MB.A_EIGYO_CD M_EIGYO_CD");
        sql.append(", MB.A_SC_CD M_SC_CD");
        sql.append(", CE.A_CENTER_DIV_ID M_DIV_ID");
        sql.append(", CE.A_FLOOR_CD M_FLOOR_CD");
        sql.append(", NVL(MF.A_FLOOR_NM, '？？？？？') M_FLOOR_NM");
        sql.append(", CE.A_KIKI_CD M_KIKI_CD");
        sql.append(", CE.A_CENTER_DIV_C_NM M_DIV_C_NM");
        sql.append(", CE.A_CENTER_DIV_K_NM M_DIV_K_NM");
        sql.append(", CE.A_GOKI M_GOKI");
        sql.append(", DECODE(CE.A_BILL_ID, ?, 0, 1) R_BILKB");
        sql.append(", CE.A_BILL_ID R_BILL_ID");
        sql.append(", MB.A_BILL_NM R_BILL_NM");
        sql.append(", MB.A_BILL_KNM R_BILL_KNM");
        sql.append(", MB.A_BLRANK_CD R_BLRANK_CD");
        sql.append(", MB.A_SITEN_CD R_SITEN_CD");
        sql.append(", MB.A_EIGYO_CD R_EIGYO_CD");
        sql.append(", MB.A_SC_CD R_SC_CD");
        sql.append(", CE.A_CENTER_DIV_ID R_DIV_ID");
        sql.append(", CE.A_FLOOR_CD R_FLOOR_CD");
        sql.append(", NVL(MF.A_FLOOR_NM, '？？？？？') R_FLOOR_NM");
        sql.append(", CE.A_KIKI_CD R_KIKI_CD");
        sql.append(", CE.A_CENTER_DIV_C_NM R_DIV_C_NM");
        sql.append(", CE.A_CENTER_DIV_K_NM R_DIV_K_NM");
        sql.append(", CE.A_GOKI R_GOKI");
        sql.append(", 0 U_BILKB");
        sql.append(", XU.A_BILL_ID U_BILL_ID");
        sql.append(", UB.A_BILL_NM U_BILL_NM");
        sql.append(", UB.A_BILL_KNM U_BILL_KNM");
        sql.append(", UB.A_BLRANK_CD U_BLRANK_CD");
        sql.append(", UB.A_SITEN_CD U_SITEN_CD");
        sql.append(", UB.A_EIGYO_CD U_EIGYO_CD");
        sql.append(", UB.A_SC_CD U_SC_CD");
        sql.append(", XU.A_XFERUNIT_ID U_DIV_ID");
        sql.append(", XU.A_FLOOR_CD U_FLOOR_CD");
        sql.append(", NVL(UF.A_FLOOR_NM, '？？？？？') U_FLOOR_NM");
        sql.append(", XU.A_KIKI_CD U_KIKI_CD");
        sql.append(", XU.A_XFERUNIT_CNM U_DIV_C_NM");
        sql.append(", XU.A_XFERUNIT_KNM U_DIV_K_NM");
        sql.append(", XU.A_GOKI U_GOKI");
        sql.append(", null P_DIV_ID");
        sql.append(", null P_FLOOR_CD");
        sql.append(", null P_FLOOR_NM");
        sql.append(", null P_KIKI_CD");
        sql.append(", null P_DIV_C_NM");
        sql.append(", null P_DIV_K_NM");
        sql.append(", null P_GOKI");
        sql.append(", XU.A_XFERUNIT_ID D_DIV_ID");
        sql.append(", XU.A_FLOOR_CD D_FLOOR_CD");
        sql.append(", null D_SOTIGN_CD");
        sql.append(", NVL(UF.A_FLOOR_NM, '？？？？？') D_FLOOR_NM");
        sql.append(", null D_SOTIGN_NM");
        sql.append(", XU.A_KIKI_CD D_KIKI_CD");
        sql.append(", XU.A_XFERUNIT_CNM D_DIV_C_NM");
        sql.append(", XU.A_XFERUNIT_KNM D_DIV_K_NM");
        sql.append(", XU.A_GOKI D_GOKI");
        sql.append(", XU.A_SISNKAI_CD D_SISNKAI_CD");
        sql.append(", XU.A_SISNJGSH_CD D_SISNJGSH_CD");
        sql.append(", NVL(SK.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') D_SISNKAI_NM");
        sql.append(", NVL(SJ.A_SISNJGSH_NM, '？？？？？？？？？？？？？？？？？？？？') D_SISNJGSH_NM");
        sql.append(", null D_UNIT_SU");
        sql.append(", null D_UNIT_SYU_MDT");
        sql.append(", null D_SOTI_IF_CD");
        sql.append(" FROM");
        sql.append(" E_XFERUNIT XU");
        sql.append(", E_KIKIBILL UB");
        sql.append(", E_STFOOR UF");
        sql.append(", E_XFER XF");
        sql.append(", E_CENTER_DIV CE");
        sql.append(", E_KIKIBILL MB");
        sql.append(", E_STFOOR MF");
        sql.append(", E_SISNKAI SK");
        sql.append(", E_SISNJGSH SJ");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(CK_VIEW);
            sql.append(" CK1");
            sql.append(CK_VIEW);
            sql.append(" CK2");
            sql.append(CK_VIEW);
            sql.append(" CK3");
        }
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            sql.append(CA_VIEW);
            sql.append(" CA1");
            sql.append(CA_VIEW);
            sql.append(" CA2");
        }
        sql.append(" WHERE");
        sql.append(" XU.A_BILL_ID = ?");
        sql.append(" AND XU.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND UB.A_BILL_ID = XU.A_BILL_ID");
        sql.append(" AND UB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND UF.A_FLOOR_CD(+) = XU.A_FLOOR_CD");
        sql.append(" AND XF.A_XFER_ID = XU.A_XFER_ID");
        sql.append(" AND XF.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND CE.A_CENTER_DIV_ID = XF.A_XFER_ID");
        sql.append(" AND CE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND MB.A_BILL_ID = CE.A_BILL_ID");
        sql.append(" AND MB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND MF.A_FLOOR_CD(+) = CE.A_FLOOR_CD");
        sql.append(" AND SK.A_SISNKAI_CD(+) = XU.A_SISNKAI_CD");
        sql.append(" AND SK.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND SJ.A_SISNKAI_CD(+) = XU.A_SISNKAI_CD");
        sql.append(" AND SJ.A_SISNJGSH_CD(+) = XU.A_SISNJGSH_CD");
        sql.append(" AND SJ.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND CK1.A_SISNKAI_CD = XU.A_SISNKAI_CD");
            sql.append(" AND CK2.A_SISNKAI_CD = XF.A_SISNKAI_CD");
            sql.append(" AND CK3.A_SISNKAI_CD = CE.A_SISNKAI_CD");
        }
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            sql.append(" AND CA1.A_BILL_ID = CE.A_BILL_ID");
            sql.append(" AND CA2.A_BILL_ID = XF.A_BILL_ID");
        }
    }

    /**
     * <p>[概 要] 【パターン 4】ビル配下の現用監視装置(→情報転送装置ユニット→センタ接続装置)のSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createPattern4(IReceptEquipInfoGetBO paramBO, StringBuffer sql) {

        sql.append("SELECT ");
        // CWK2-0028 SI3 修正開始
        // sql.append(HINT);
        sql.append(DBUtil.createSelHint("ORDERED INDEX(XF E_CENTER_DIV_N1) INDEX(SO E_SOTI_N2)"
                  + " INDEX(PB E_KIKIBILL_N1) INDEX(UF E_STFOOR_P) INDEX(UB E_KIKIBILL_N1)"
                  + " INDEX(XU E_XFERUNIT_N1) INDEX(PG E_SOTIGN_P) INDEX(PF E_STFOOR_P) INDEX(MF E_STFOOR_P)"
                  + " INDEX(MB E_KIKIBILL_N1) INDEX(CE E_CENTER_DIV_N1) INDEX(SK E_SISNKAI_N1)"
                  + " INDEX(SJ E_SISNJGSH_N2) USE_NL(SO PB PF PG XU UB UF XF CE MB MF SK SJ)", PG_NAME));
        // CWK2-0028 SI3 修正終了
        sql.append(ReceptEquipInfoBO.CLASS_TYPE_4);
        sql.append(" CLASS");
        sql.append(", DECODE(CE.A_BILL_ID, ?, 0, 1) M_BILKB");
        sql.append(", CE.A_BILL_ID M_BILL_ID");
        sql.append(", MB.A_BILL_NM M_BILL_NM");
        sql.append(", MB.A_BILL_KNM M_BILL_KNM");
        sql.append(", MB.A_BLRANK_CD M_BLRANK_CD");
        sql.append(", MB.A_SITEN_CD M_SITEN_CD");
        sql.append(", MB.A_EIGYO_CD M_EIGYO_CD");
        sql.append(", MB.A_SC_CD M_SC_CD");
        sql.append(", CE.A_CENTER_DIV_ID M_DIV_ID");
        sql.append(", CE.A_FLOOR_CD M_FLOOR_CD");
        sql.append(", NVL(MF.A_FLOOR_NM, '？？？？？') M_FLOOR_NM");
        sql.append(", CE.A_KIKI_CD M_KIKI_CD");
        sql.append(", CE.A_CENTER_DIV_C_NM M_DIV_C_NM");
        sql.append(", CE.A_CENTER_DIV_K_NM M_DIV_K_NM");
        sql.append(", CE.A_GOKI M_GOKI");
        sql.append(", DECODE(CE.A_BILL_ID, ?, 0, 1) R_BILKB");
        sql.append(", CE.A_BILL_ID R_BILL_ID");
        sql.append(", MB.A_BILL_NM R_BILL_NM");
        sql.append(", MB.A_BILL_KNM R_BILL_KNM");
        sql.append(", MB.A_BLRANK_CD R_BLRANK_CD");
        sql.append(", MB.A_SITEN_CD R_SITEN_CD");
        sql.append(", MB.A_EIGYO_CD R_EIGYO_CD");
        sql.append(", MB.A_SC_CD R_SC_CD");
        sql.append(", CE.A_CENTER_DIV_ID R_DIV_ID");
        sql.append(", CE.A_FLOOR_CD R_FLOOR_CD");
        sql.append(", NVL(MF.A_FLOOR_NM, '？？？？？') R_FLOOR_NM");
        sql.append(", CE.A_KIKI_CD R_KIKI_CD");
        sql.append(", CE.A_CENTER_DIV_C_NM R_DIV_C_NM");
        sql.append(", CE.A_CENTER_DIV_K_NM R_DIV_K_NM");
        sql.append(", CE.A_GOKI R_GOKI");
        sql.append(", DECODE(XU.A_BILL_ID, ?, 0, 1) U_BILKB");
        sql.append(", XU.A_BILL_ID U_BILL_ID");
        sql.append(", UB.A_BILL_NM U_BILL_NM");
        sql.append(", UB.A_BILL_KNM U_BILL_KNM");
        sql.append(", UB.A_BLRANK_CD U_BLRANK_CD");
        sql.append(", UB.A_SITEN_CD U_SITEN_CD");
        sql.append(", UB.A_EIGYO_CD U_EIGYO_CD");
        sql.append(", UB.A_SC_CD U_SC_CD");
        sql.append(", XU.A_XFERUNIT_ID U_DIV_ID");
        sql.append(", XU.A_FLOOR_CD U_FLOOR_CD");
        sql.append(", NVL(UF.A_FLOOR_NM, '？？？？？') U_FLOOR_NM");
        sql.append(", XU.A_KIKI_CD U_KIKI_CD");
        sql.append(", XU.A_XFERUNIT_CNM U_DIV_C_NM");
        sql.append(", XU.A_XFERUNIT_KNM U_DIV_K_NM");
        sql.append(", XU.A_GOKI U_GOKI");
        sql.append(", SO.A_SOTI_ID P_DIV_ID");
        sql.append(", SO.A_FLOOR_CD P_FLOOR_CD");
        sql.append(", NVL(PF.A_FLOOR_NM, '？？？？？') P_FLOOR_NM");
        sql.append(", SO.A_KIKI_CD P_KIKI_CD");
        sql.append(", SO.A_SOT_NM1 P_DIV_C_NM");
        sql.append(", SO.A_SOT_NM2 P_DIV_K_NM");
        sql.append(", SO.A_GOKI P_GOKI");
        sql.append(", SO.A_SOTI_ID D_DIV_ID");
        sql.append(", SO.A_FLOOR_CD D_FLOOR_CD");
        sql.append(", SO.A_SOTIGN_CD D_SOTIGN_CD");
        sql.append(", NVL(PF.A_FLOOR_NM, '？？？？？') D_FLOOR_NM");
        sql.append(", NVL(PG.A_SOTIGN_NM, '？？？？？？？？？？？？') D_SOTIGN_NM");
        sql.append(", SO.A_KIKI_CD D_KIKI_CD");
        sql.append(", SO.A_SOT_NM1 D_DIV_C_NM");
        sql.append(", SO.A_SOT_NM2 D_DIV_K_NM");
        sql.append(", SO.A_GOKI D_GOKI");
        sql.append(", SO.A_SISNKAI_CD D_SISNKAI_CD");
        sql.append(", SO.A_SISNJGSH_CD D_SISNJGSH_CD");
        sql.append(", NVL(SK.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') D_SISNKAI_NM");
        sql.append(", NVL(SJ.A_SISNJGSH_NM, '？？？？？？？？？？？？？？？？？？？？') D_SISNJGSH_NM");
        sql.append(", SO.A_UNIT_SU D_UNIT_SU");
        sql.append(", SO.A_UNIT_SYU_MDT D_UNIT_SYU_MDT");
        sql.append(", SO.A_SOTI_IF_CD D_SOTI_IF_CD");
        sql.append(" FROM");
        sql.append(" E_SOTI SO");
        sql.append(", E_KIKIBILL PB");
        sql.append(", E_STFOOR PF");
        sql.append(", E_SOTIGN PG");
        sql.append(", E_XFERUNIT XU");
        sql.append(", E_KIKIBILL UB");
        sql.append(", E_STFOOR UF");
        sql.append(", E_XFER XF");
        sql.append(", E_CENTER_DIV CE");
        sql.append(", E_KIKIBILL MB");
        sql.append(", E_STFOOR MF");
        sql.append(", E_SISNKAI SK");
        sql.append(", E_SISNJGSH SJ");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(CK_VIEW);
            sql.append(" CK1");
            sql.append(CK_VIEW);
            sql.append(" CK2");
            sql.append(CK_VIEW);
            sql.append(" CK3");
            sql.append(CK_VIEW);
            sql.append(" CK4");
        }
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            sql.append(CA_VIEW);
            sql.append(" CA1");
            sql.append(CA_VIEW);
            sql.append(" CA2");
            sql.append(CA_VIEW);
            sql.append(" CA3");
        }
        sql.append(" WHERE");
        sql.append(" SO.A_BILL_ID = ?");
        sql.append(" AND SO.A_XFERUNIT_ID IS NOT NULL");
        sql.append(" AND SO.A_SOTI_ID <> SO.A_XFER_ID ");
        sql.append(" AND SO.A_SOTI_ID <> SO.A_XFERUNIT_ID ");
        sql.append(" AND SO.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND PB.A_BILL_ID = SO.A_BILL_ID");
        sql.append(" AND PB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND PF.A_FLOOR_CD(+) = SO.A_FLOOR_CD");
        sql.append(" AND PG.A_SOTIGN_CD(+) = SO.A_SOTIGN_CD");
        sql.append(" AND XU.A_XFERUNIT_ID = SO.A_XFERUNIT_ID");
        sql.append(" AND XU.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND UB.A_BILL_ID = XU.A_BILL_ID");
        sql.append(" AND UB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND UF.A_FLOOR_CD(+) = XU.A_FLOOR_CD");
        sql.append(" AND XF.A_XFER_ID = XU.A_XFER_ID");
        sql.append(" AND XF.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND CE.A_CENTER_DIV_ID = XF.A_XFER_ID");
        sql.append(" AND CE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND MB.A_BILL_ID = CE.A_BILL_ID");
        sql.append(" AND MB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND MF.A_FLOOR_CD(+) = CE.A_FLOOR_CD");
        sql.append(" AND SK.A_SISNKAI_CD(+) = SO.A_SISNKAI_CD");
        sql.append(" AND SK.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND SJ.A_SISNKAI_CD(+) = SO.A_SISNKAI_CD");
        sql.append(" AND SJ.A_SISNJGSH_CD(+) = SO.A_SISNJGSH_CD");
        sql.append(" AND SJ.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND CK1.A_SISNKAI_CD = SO.A_SISNKAI_CD");
            sql.append(" AND CK2.A_SISNKAI_CD = XU.A_SISNKAI_CD");
            sql.append(" AND CK3.A_SISNKAI_CD = XF.A_SISNKAI_CD");
            sql.append(" AND CK4.A_SISNKAI_CD = CE.A_SISNKAI_CD");
        }
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            sql.append(" AND CA1.A_BILL_ID = XU.A_BILL_ID");
            sql.append(" AND CA2.A_BILL_ID = XF.A_BILL_ID");
            sql.append(" AND CA3.A_BILL_ID = CE.A_BILL_ID");
        }
    }

    /**
     * <p>[概 要] 【パターン 5】ビル配下の現用情報転送装置(→センタ接続装置)のSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createPattern5(IReceptEquipInfoGetBO paramBO, StringBuffer sql) {
        sql.append("SELECT ");
        // CWK2-0028 SI3 修正開始
        // sql.append(HINT);
        sql.append(DBUtil.createSelHint("ORDERED INDEX(XF E_XFER_N3) INDEX(RB E_KIKIBILL_N1)"
                  + " INDEX(RF E_STFOOR_P) INDEX(SK E_SISNKAI_N1) INDEX(SJ E_SISNJGSH_N2)"
                  + " INDEX(CE E_CENTER_DIV_N1) INDEX(MB E_KIKIBILL_N1) INDEX(MF E_STFOOR_P)"
                  + " USE_NL(XF RB RF CE MB MF SK SJ)", PG_NAME));
        // CWK2-0028 SI3 修正終了
        sql.append(ReceptEquipInfoBO.CLASS_TYPE_5);
        sql.append(" CLASS");
        sql.append(", DECODE(CE.A_BILL_ID, ?, 0, 1) M_BILKB");
        sql.append(", CE.A_BILL_ID M_BILL_ID");
        sql.append(", MB.A_BILL_NM M_BILL_NM");
        sql.append(", MB.A_BILL_KNM M_BILL_KNM");
        sql.append(", MB.A_BLRANK_CD M_BLRANK_CD");
        sql.append(", MB.A_SITEN_CD M_SITEN_CD");
        sql.append(", MB.A_EIGYO_CD M_EIGYO_CD");
        sql.append(", MB.A_SC_CD M_SC_CD");
        sql.append(", CE.A_CENTER_DIV_ID M_DIV_ID");
        sql.append(", CE.A_FLOOR_CD M_FLOOR_CD");
        sql.append(", NVL(MF.A_FLOOR_NM, '？？？？？') M_FLOOR_NM");
        sql.append(", CE.A_KIKI_CD M_KIKI_CD");
        sql.append(", CE.A_CENTER_DIV_C_NM M_DIV_C_NM");
        sql.append(", CE.A_CENTER_DIV_K_NM M_DIV_K_NM");
        sql.append(", CE.A_GOKI M_GOKI");
        sql.append(", 0 R_BILKB");
        sql.append(", XF.A_BILL_ID R_BILL_ID");
        sql.append(", RB.A_BILL_NM R_BILL_NM");
        sql.append(", RB.A_BILL_KNM R_BILL_KNM");
        sql.append(", RB.A_BLRANK_CD R_BLRANK_CD");
        sql.append(", RB.A_SITEN_CD R_SITEN_CD");
        sql.append(", RB.A_EIGYO_CD R_EIGYO_CD");
        sql.append(", RB.A_SC_CD R_SC_CD");
        sql.append(", XF.A_XFER_ID R_DIV_ID");
        sql.append(", XF.A_FLOOR_CD R_FLOOR_CD");
        sql.append(", NVL(RF.A_FLOOR_NM, '？？？？？') R_FLOOR_NM");
        sql.append(", XF.A_KIKI_CD R_KIKI_CD");
        sql.append(", XF.A_XFER_CNM R_DIV_C_NM");
        sql.append(", XF.A_XFER_KNM R_DIV_K_NM");
        sql.append(", XF.A_GOKI R_GOKI");
        sql.append(", 0 U_BILKB");
        sql.append(", XF.A_BILL_ID U_BILL_ID");
        sql.append(", RB.A_BILL_NM U_BILL_NM");
        sql.append(", RB.A_BILL_KNM U_BILL_KNM");
        sql.append(", RB.A_BLRANK_CD U_BLRANK_CD");
        sql.append(", RB.A_SITEN_CD U_SITEN_CD");
        sql.append(", RB.A_EIGYO_CD U_EIGYO_CD");
        sql.append(", RB.A_SC_CD U_SC_CD");
        sql.append(", null U_DIV_ID");
        sql.append(", null U_FLOOR_CD");
        sql.append(", null U_FLOOR_NM");
        sql.append(", null U_KIKI_CD");
        sql.append(", null U_DIV_C_NM");
        sql.append(", null U_DIV_K_NM");
        sql.append(", null U_GOKI");
        sql.append(", null P_DIV_ID");
        sql.append(", null P_FLOOR_CD");
        sql.append(", null P_FLOOR_NM");
        sql.append(", null P_KIKI_CD");
        sql.append(", null P_DIV_C_NM");
        sql.append(", null P_DIV_K_NM");
        sql.append(", null P_GOKI");
        sql.append(", XF.A_XFER_ID D_DIV_ID");
        sql.append(", XF.A_FLOOR_CD D_FLOOR_CD");
        sql.append(", null D_SOTIGN_CD");
        sql.append(", NVL(RF.A_FLOOR_NM, '？？？？？') D_FLOOR_NM");
        sql.append(", null D_SOTIGN_NM");
        sql.append(", XF.A_KIKI_CD D_KIKI_CD");
        sql.append(", XF.A_XFER_CNM D_DIV_C_NM");
        sql.append(", XF.A_XFER_KNM D_DIV_K_NM");
        sql.append(", XF.A_GOKI D_GOKI");
        sql.append(", XF.A_SISNKAI_CD D_SISNKAI_CD");
        sql.append(", XF.A_SISNJGSH_CD D_SISNJGSH_CD");
        sql.append(", NVL(SK.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') D_SISNKAI_NM");
        sql.append(", NVL(SJ.A_SISNJGSH_NM, '？？？？？？？？？？？？？？？？？？？？') D_SISNJGSH_NM");
        sql.append(", null D_UNIT_SU");
        sql.append(", null D_UNIT_SYU_MDT");
        sql.append(", null D_SOTI_IF_CD");
        sql.append(" FROM");
        sql.append(" E_XFER XF");
        sql.append(", E_KIKIBILL RB");
        sql.append(", E_STFOOR RF");
        sql.append(", E_CENTER_DIV CE");
        sql.append(", E_KIKIBILL MB");
        sql.append(", E_STFOOR MF");
        sql.append(", E_SISNKAI SK");
        sql.append(", E_SISNJGSH SJ");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(CK_VIEW);
            sql.append(" CK1");
            sql.append(CK_VIEW);
            sql.append(" CK2");
        }
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            sql.append(CA_VIEW);
            sql.append(" CA");
        }
        sql.append(" WHERE");
        sql.append(" XF.A_BILL_ID = ?");
        sql.append(" AND XF.A_RESBT_CD != " + ReSbtCdConstants.TEMP_RE);
        sql.append(" AND XF.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND RB.A_BILL_ID = XF.A_BILL_ID");
        sql.append(" AND RB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND RF.A_FLOOR_CD(+) = XF.A_FLOOR_CD");
        sql.append(" AND CE.A_CENTER_DIV_ID = XF.A_CENTER_DIV_ID");
        sql.append(" AND CE.A_CENTER_DIV_ID != XF.A_XFER_ID");
        sql.append(" AND CE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND MB.A_BILL_ID = CE.A_BILL_ID");
        sql.append(" AND MB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND MF.A_FLOOR_CD(+) = CE.A_FLOOR_CD");
        sql.append(" AND SK.A_SISNKAI_CD(+) = XF.A_SISNKAI_CD");
        sql.append(" AND SK.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND SJ.A_SISNKAI_CD(+) = XF.A_SISNKAI_CD");
        sql.append(" AND SJ.A_SISNJGSH_CD(+) = XF.A_SISNJGSH_CD");
        sql.append(" AND SJ.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND CK1.A_SISNKAI_CD = XF.A_SISNKAI_CD");
            sql.append(" AND CK2.A_SISNKAI_CD = CE.A_SISNKAI_CD");
        }
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            sql.append(" AND CA.A_BILL_ID = CE.A_BILL_ID");
        }
    }

    /**
     * <p>[概 要] 【パターン 6】ビル配下の現用監視装置(→情報転送装置→センタ接続装置)のSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createPattern6(IReceptEquipInfoGetBO paramBO, StringBuffer sql) {

        sql.append("SELECT ");
        // CWK2-0028 SI3 修正開始
        // sql.append(HINT);
        sql.append(DBUtil.createSelHint("ORDERED INDEX(XF E_XFER_N2) INDEX(PG E_SOTIGN_P)"
                  + " INDEX(RB E_KIKIBILL_N1) INDEX(SO E_SOTI_N2) INDEX(PB E_KIKIBILL_N1) INDEX(PF E_STFOOR_P)"
                  + " INDEX(RF E_STFOOR_P) INDEX(CE E_CENTER_DIV_N1) INDEX(MB E_KIKIBILL_N1)"
                  + " INDEX(MF E_STFOOR_P) INDEX(SK E_SISNKAI_N1) INDEX(SJ E_SISNJGSH_N2)"
                  + " USE_NL(SO PB PF PG XF RB RF CE MB MF SK SJ)", PG_NAME));
        // CWK2-0028 SI3 修正終了
        sql.append(ReceptEquipInfoBO.CLASS_TYPE_6);
        sql.append(" CLASS");
        sql.append(", DECODE(CE.A_BILL_ID, ?, 0, 1) M_BILKB");
        sql.append(", CE.A_BILL_ID M_BILL_ID");
        sql.append(", MB.A_BILL_NM M_BILL_NM");
        sql.append(", MB.A_BILL_KNM M_BILL_KNM");
        sql.append(", MB.A_BLRANK_CD M_BLRANK_CD");
        sql.append(", MB.A_SITEN_CD M_SITEN_CD");
        sql.append(", MB.A_EIGYO_CD M_EIGYO_CD");
        sql.append(", MB.A_SC_CD M_SC_CD");
        sql.append(", CE.A_CENTER_DIV_ID M_DIV_ID");
        sql.append(", CE.A_FLOOR_CD M_FLOOR_CD");
        sql.append(", NVL(MF.A_FLOOR_NM, '？？？？？') M_FLOOR_NM");
        sql.append(", CE.A_KIKI_CD M_KIKI_CD");
        sql.append(", CE.A_CENTER_DIV_C_NM M_DIV_C_NM");
        sql.append(", CE.A_CENTER_DIV_K_NM M_DIV_K_NM");
        sql.append(", CE.A_GOKI M_GOKI");
        sql.append(", DECODE(XF.A_BILL_ID, ?, 0, 1) R_BILKB");
        sql.append(", XF.A_BILL_ID R_BILL_ID");
        sql.append(", RB.A_BILL_NM R_BILL_NM");
        sql.append(", RB.A_BILL_KNM R_BILL_KNM");
        sql.append(", RB.A_BLRANK_CD R_BLRANK_CD");
        sql.append(", RB.A_SITEN_CD R_SITEN_CD");
        sql.append(", RB.A_EIGYO_CD R_EIGYO_CD");
        sql.append(", RB.A_SC_CD R_SC_CD");
        sql.append(", XF.A_XFER_ID R_DIV_ID");
        sql.append(", XF.A_FLOOR_CD R_FLOOR_CD");
        sql.append(", NVL(RF.A_FLOOR_NM, '？？？？？') R_FLOOR_NM");
        sql.append(", XF.A_KIKI_CD R_KIKI_CD");
        sql.append(", XF.A_XFER_CNM R_DIV_C_NM");
        sql.append(", XF.A_XFER_KNM R_DIV_K_NM");
        sql.append(", XF.A_GOKI R_GOKI");
        sql.append(", 0 U_BILKB");
        sql.append(", SO.A_BILL_ID U_BILL_ID");
        sql.append(", PB.A_BILL_NM U_BILL_NM");
        sql.append(", PB.A_BILL_KNM U_BILL_KNM");
        sql.append(", PB.A_BLRANK_CD U_BLRANK_CD");
        sql.append(", PB.A_SITEN_CD U_SITEN_CD");
        sql.append(", PB.A_EIGYO_CD U_EIGYO_CD");
        sql.append(", PB.A_SC_CD U_SC_CD");
        sql.append(", null U_DIV_ID");
        sql.append(", null U_FLOOR_CD");
        sql.append(", null U_FLOOR_NM");
        sql.append(", null U_KIKI_CD");
        sql.append(", null U_DIV_C_NM");
        sql.append(", null U_DIV_K_NM");
        sql.append(", null U_GOKI");
        sql.append(", SO.A_SOTI_ID P_DIV_ID");
        sql.append(", SO.A_FLOOR_CD P_FLOOR_CD");
        sql.append(", NVL(PF.A_FLOOR_NM, '？？？？？') P_FLOOR_NM");
        sql.append(", SO.A_KIKI_CD P_KIKI_CD");
        sql.append(", SO.A_SOT_NM1 P_DIV_C_NM");
        sql.append(", SO.A_SOT_NM2 P_DIV_K_NM");
        sql.append(", SO.A_GOKI P_GOKI");
        sql.append(", SO.A_SOTI_ID D_DIV_ID");
        sql.append(", SO.A_FLOOR_CD D_FLOOR_CD");
        sql.append(", SO.A_SOTIGN_CD D_SOTIGN_CD");
        sql.append(", NVL(PF.A_FLOOR_NM, '？？？？？') D_FLOOR_NM");
        sql.append(", NVL(PG.A_SOTIGN_NM, '？？？？？？？？？？？？') D_SOTIGN_NM");
        sql.append(", SO.A_KIKI_CD D_KIKI_CD");
        sql.append(", SO.A_SOT_NM1 D_DIV_C_NM");
        sql.append(", SO.A_SOT_NM2 D_DIV_K_NM");
        sql.append(", SO.A_GOKI D_GOKI");
        sql.append(", SO.A_SISNKAI_CD D_SISNKAI_CD");
        sql.append(", SO.A_SISNJGSH_CD D_SISNJGSH_CD");
        sql.append(", NVL(SK.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') D_SISNKAI_NM");
        sql.append(", NVL(SJ.A_SISNJGSH_NM, '？？？？？？？？？？？？？？？？？？？？') D_SISNJGSH_NM");
        sql.append(", SO.A_UNIT_SU D_UNIT_SU");
        sql.append(", SO.A_UNIT_SYU_MDT D_UNIT_SYU_MDT");
        sql.append(", SO.A_SOTI_IF_CD D_SOTI_IF_CD");
        sql.append(" FROM");
        sql.append(" E_SOTI SO");
        sql.append(", E_KIKIBILL PB");
        sql.append(", E_STFOOR PF");
        sql.append(", E_SOTIGN PG");
        sql.append(", E_XFER XF");
        sql.append(", E_KIKIBILL RB");
        sql.append(", E_STFOOR RF");
        sql.append(", E_CENTER_DIV CE");
        sql.append(", E_KIKIBILL MB");
        sql.append(", E_STFOOR MF");
        sql.append(", E_SISNKAI SK");
        sql.append(", E_SISNJGSH SJ");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(CK_VIEW);
            sql.append(" CK1");
            sql.append(CK_VIEW);
            sql.append(" CK2");
            sql.append(CK_VIEW);
            sql.append(" CK3");
        }
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            sql.append(CA_VIEW);
            sql.append(" CA1");
            sql.append(CA_VIEW);
            sql.append(" CA2");
        }
        sql.append(" WHERE");
        sql.append(" SO.A_BILL_ID = ?");
        sql.append(" AND SO.A_XFERUNIT_ID IS NULL");
        sql.append(" AND SO.A_SOTI_ID <> SO.A_XFER_ID ");
        sql.append(" AND SO.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND PB.A_BILL_ID = SO.A_BILL_ID");
        sql.append(" AND PB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND PF.A_FLOOR_CD(+) = SO.A_FLOOR_CD");
        sql.append(" AND PG.A_SOTIGN_CD(+) = SO.A_SOTIGN_CD");
        sql.append(" AND XF.A_XFER_ID = SO.A_XFER_ID");
        sql.append(" AND XF.A_RESBT_CD != " + ReSbtCdConstants.TEMP_RE);
        sql.append(" AND XF.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND RB.A_BILL_ID = XF.A_BILL_ID");
        sql.append(" AND RB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND RF.A_FLOOR_CD(+) = XF.A_FLOOR_CD");
        sql.append(" AND CE.A_CENTER_DIV_ID = XF.A_CENTER_DIV_ID");
        sql.append(" AND CE.A_CENTER_DIV_ID != XF.A_XFER_ID");
        sql.append(" AND CE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND MB.A_BILL_ID = CE.A_BILL_ID");
        sql.append(" AND MB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND MF.A_FLOOR_CD(+) = CE.A_FLOOR_CD");
        sql.append(" AND SK.A_SISNKAI_CD(+) = SO.A_SISNKAI_CD");
        sql.append(" AND SK.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND SJ.A_SISNKAI_CD(+) = SO.A_SISNKAI_CD");
        sql.append(" AND SJ.A_SISNJGSH_CD(+) = SO.A_SISNJGSH_CD");
        sql.append(" AND SJ.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND CK1.A_SISNKAI_CD = SO.A_SISNKAI_CD");
            sql.append(" AND CK2.A_SISNKAI_CD = XF.A_SISNKAI_CD");
            sql.append(" AND CK3.A_SISNKAI_CD = CE.A_SISNKAI_CD");
        }
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            sql.append(" AND CA1.A_BILL_ID = XF.A_BILL_ID");
            sql.append(" AND CA2.A_BILL_ID = CE.A_BILL_ID");
        }
    }

    /**
     * <p>[概 要] 【パターン 7】ビル配下の現用情報転送装置ユニット(→情報転送装置→センタ接続装置)のSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createPattern7(IReceptEquipInfoGetBO paramBO, StringBuffer sql) {

        sql.append("SELECT ");
        // CWK2-0028 SI3 修正開始
        // sql.append(HINT);
        sql.append(DBUtil.createSelHint("ORDERED INDEX(XF E_XFER_N2) INDEX(RB E_KIKIBIL_N1)"
                  + " INDEX(RF E_STFOOR_P) INDEX(CE E_CENTER_DIV_N1) INDEX(UB E_KIKIBIL_N1) INDEX(XU E_XFERUNIT_N2)"
                  + " INDEX(UF E_STFOOR_P) INDEX(MB E_KIKIBIL_N1) INDEX(MF E_STFOOR_P) INDEX(SK E_SISNKAI_N1)"
                  + " INDEX(SJ E_SISNJGSH_N2) USE_NL(XU UB UF XF RB RF CE MB MF SK SJ)", PG_NAME));
        // CWK2-0028 SI3 修正終了
        sql.append(ReceptEquipInfoBO.CLASS_TYPE_7);
        sql.append(" CLASS");
        sql.append(", DECODE(CE.A_BILL_ID, ?, 0, 1) M_BILKB");
        sql.append(", CE.A_BILL_ID M_BILL_ID");
        sql.append(", MB.A_BILL_NM M_BILL_NM");
        sql.append(", MB.A_BILL_KNM M_BILL_KNM");
        sql.append(", MB.A_BLRANK_CD M_BLRANK_CD");
        sql.append(", MB.A_SITEN_CD M_SITEN_CD");
        sql.append(", MB.A_EIGYO_CD M_EIGYO_CD");
        sql.append(", MB.A_SC_CD M_SC_CD");
        sql.append(", CE.A_CENTER_DIV_ID M_DIV_ID");
        sql.append(", CE.A_FLOOR_CD M_FLOOR_CD");
        sql.append(", NVL(MF.A_FLOOR_NM, '？？？？？') M_FLOOR_NM");
        sql.append(", CE.A_KIKI_CD M_KIKI_CD");
        sql.append(", CE.A_CENTER_DIV_C_NM M_DIV_C_NM");
        sql.append(", CE.A_CENTER_DIV_K_NM M_DIV_K_NM");
        sql.append(", CE.A_GOKI M_GOKI");
        sql.append(", DECODE(XF.A_BILL_ID, ?, 0, 1) R_BILKB");
        sql.append(", XF.A_BILL_ID R_BILL_ID");
        sql.append(", RB.A_BILL_NM R_BILL_NM");
        sql.append(", RB.A_BILL_KNM R_BILL_KNM");
        sql.append(", RB.A_BLRANK_CD R_BLRANK_CD");
        sql.append(", RB.A_SITEN_CD R_SITEN_CD");
        sql.append(", RB.A_EIGYO_CD R_EIGYO_CD");
        sql.append(", RB.A_SC_CD R_SC_CD");
        sql.append(", XF.A_XFER_ID R_DIV_ID");
        sql.append(", XF.A_FLOOR_CD R_FLOOR_CD");
        sql.append(", NVL(RF.A_FLOOR_NM, '？？？？？') R_FLOOR_NM");
        sql.append(", XF.A_KIKI_CD R_KIKI_CD");
        sql.append(", XF.A_XFER_CNM R_DIV_C_NM");
        sql.append(", XF.A_XFER_KNM R_DIV_K_NM");
        sql.append(", XF.A_GOKI R_GOKI");
        sql.append(", 0 U_BILKB");
        sql.append(", XU.A_BILL_ID U_BILL_ID");
        sql.append(", UB.A_BILL_NM U_BILL_NM");
        sql.append(", UB.A_BILL_KNM U_BILL_KNM");
        sql.append(", UB.A_BLRANK_CD U_BLRANK_CD");
        sql.append(", UB.A_SITEN_CD U_SITEN_CD");
        sql.append(", UB.A_EIGYO_CD U_EIGYO_CD");
        sql.append(", UB.A_SC_CD U_SC_CD");
        sql.append(", XU.A_XFERUNIT_ID U_DIV_ID");
        sql.append(", XU.A_FLOOR_CD U_FLOOR_CD");
        sql.append(", NVL(UF.A_FLOOR_NM, '？？？？？') U_FLOOR_NM");
        sql.append(", XU.A_KIKI_CD U_KIKI_CD");
        sql.append(", XU.A_XFERUNIT_CNM U_DIV_C_NM");
        sql.append(", XU.A_XFERUNIT_KNM U_DIV_K_NM");
        sql.append(", XU.A_GOKI U_GOKI");
        sql.append(", null P_DIV_ID");
        sql.append(", null P_FLOOR_CD");
        sql.append(", null P_FLOOR_NM");
        sql.append(", null P_KIKI_CD");
        sql.append(", null P_DIV_C_NM");
        sql.append(", null P_DIV_K_NM");
        sql.append(", null P_GOKI");
        sql.append(", XU.A_XFERUNIT_ID D_DIV_ID");
        sql.append(", XU.A_FLOOR_CD D_FLOOR_CD");
        sql.append(", null D_SOTIGN_CD");
        sql.append(", NVL(UF.A_FLOOR_NM, '？？？？？') D_FLOOR_NM");
        sql.append(", null D_SOTIGN_NM");
        sql.append(", XU.A_KIKI_CD D_KIKI_CD");
        sql.append(", XU.A_XFERUNIT_CNM D_DIV_C_NM");
        sql.append(", XU.A_XFERUNIT_KNM D_DIV_K_NM");
        sql.append(", XU.A_GOKI D_GOKI");
        sql.append(", XU.A_SISNKAI_CD D_SISNKAI_CD");
        sql.append(", XU.A_SISNJGSH_CD D_SISNJGSH_CD");
        sql.append(", NVL(SK.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') D_SISNKAI_NM");
        sql.append(", NVL(SJ.A_SISNJGSH_NM, '？？？？？？？？？？？？？？？？？？？？') D_SISNJGSH_NM");
        sql.append(", null D_UNIT_SU");
        sql.append(", null D_UNIT_SYU_MDT");
        sql.append(", null D_SOTI_IF_CD");
        sql.append(" FROM");
        sql.append(" E_XFERUNIT XU");
        sql.append(", E_KIKIBILL UB");
        sql.append(", E_STFOOR UF");
        sql.append(", E_XFER XF");
        sql.append(", E_KIKIBILL RB");
        sql.append(", E_STFOOR RF");
        sql.append(", E_CENTER_DIV CE");
        sql.append(", E_KIKIBILL MB");
        sql.append(", E_STFOOR MF");
        sql.append(", E_SISNKAI SK");
        sql.append(", E_SISNJGSH SJ");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(CK_VIEW);
            sql.append(" CK1");
            sql.append(CK_VIEW);
            sql.append(" CK2");
            sql.append(CK_VIEW);
            sql.append(" CK3");
        }
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            sql.append(CA_VIEW);
            sql.append(" CA1");
            sql.append(CA_VIEW);
            sql.append(" CA2");
        }
        sql.append(" WHERE");
        sql.append(" XU.A_BILL_ID = ?");
        sql.append(" AND XU.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND UB.A_BILL_ID = XU.A_BILL_ID");
        sql.append(" AND UB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND UF.A_FLOOR_CD(+) = XU.A_FLOOR_CD");
        sql.append(" AND XF.A_XFER_ID = XU.A_XFER_ID");
        sql.append(" AND XF.A_RESBT_CD != " + ReSbtCdConstants.TEMP_RE);
        sql.append(" AND XF.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND RB.A_BILL_ID = XF.A_BILL_ID");
        sql.append(" AND RB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND RF.A_FLOOR_CD(+) = XF.A_FLOOR_CD");
        sql.append(" AND CE.A_CENTER_DIV_ID = XF.A_CENTER_DIV_ID");
        sql.append(" AND CE.A_CENTER_DIV_ID != XF.A_XFER_ID");
        sql.append(" AND CE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND MB.A_BILL_ID = CE.A_BILL_ID");
        sql.append(" AND MB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND MF.A_FLOOR_CD(+) = CE.A_FLOOR_CD");
        sql.append(" AND SK.A_SISNKAI_CD(+) = XU.A_SISNKAI_CD");
        sql.append(" AND SK.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND SJ.A_SISNKAI_CD(+) = XU.A_SISNKAI_CD");
        sql.append(" AND SJ.A_SISNJGSH_CD(+) = XU.A_SISNJGSH_CD");
        sql.append(" AND SJ.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND CK1.A_SISNKAI_CD = XU.A_SISNKAI_CD");
            sql.append(" AND CK2.A_SISNKAI_CD = XF.A_SISNKAI_CD");
            sql.append(" AND CK3.A_SISNKAI_CD = CE.A_SISNKAI_CD");
        }
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            sql.append(" AND CA1.A_BILL_ID = XF.A_BILL_ID");
            sql.append(" AND CA2.A_BILL_ID = CE.A_BILL_ID");
        }
    }

    /**
     * <p>[概 要] 【パターン 8】ビル配下の現用監視装置(→情報転送装置ユニット→情報転送装置→センタ接続装置)のSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createPattern8(IReceptEquipInfoGetBO paramBO, StringBuffer sql) {

        sql.append("SELECT ");
        // CWK2-0028 SI3 修正開始
        // sql.append(HINT);
        sql.append(DBUtil.createSelHint("ORDERED INDEX(XF E_XFER_N7) INDEX(UF E_STFOOR_P)"
                  + " INDEX(XU E_XFERUNIT_N1) INDEX(UB E_KIKIBILL_N1) INDEX(SO E_SOTI_N2)"
                  + " INDEX(PB E_KIKIBILL_N1) INDEX(PF E_STFOOR_P) INDEX(PG E_SOTIGN_P) INDEX(MF E_STFOOR_P)"
                  + " INDEX(MB E_KIKIBILL_N1) INDEX(CE E_CENTER_DIV_N1) INDEX(RB E_KIKIBILL_N1)"
                  + " INDEX(RF E_STFOOR_P) INDEX(SK E_SISNKAI_N1) INDEX(SJ E_SISNJGSH_N2)"
                  + " USE_NL(SO PB PF PG XU UB UF XF RB RF CE MB MF SK SJ)", PG_NAME));
        // CWK2-0028 SI3 修正終了
        sql.append(ReceptEquipInfoBO.CLASS_TYPE_8);
        sql.append(" CLASS");
        sql.append(", DECODE(CE.A_BILL_ID, ?, 0, 1) M_BILKB");
        sql.append(", CE.A_BILL_ID M_BILL_ID");
        sql.append(", MB.A_BILL_NM M_BILL_NM");
        sql.append(", MB.A_BILL_KNM M_BILL_KNM");
        sql.append(", MB.A_BLRANK_CD M_BLRANK_CD");
        sql.append(", MB.A_SITEN_CD M_SITEN_CD");
        sql.append(", MB.A_EIGYO_CD M_EIGYO_CD");
        sql.append(", MB.A_SC_CD M_SC_CD");
        sql.append(", CE.A_CENTER_DIV_ID M_DIV_ID");
        sql.append(", CE.A_FLOOR_CD M_FLOOR_CD");
        sql.append(", NVL(MF.A_FLOOR_NM, '？？？？？') M_FLOOR_NM");
        sql.append(", CE.A_KIKI_CD M_KIKI_CD");
        sql.append(", CE.A_CENTER_DIV_C_NM M_DIV_C_NM");
        sql.append(", CE.A_CENTER_DIV_K_NM M_DIV_K_NM");
        sql.append(", CE.A_GOKI M_GOKI");
        sql.append(", DECODE(XF.A_BILL_ID, ?, 0, 1) R_BILKB");
        sql.append(", XF.A_BILL_ID R_BILL_ID");
        sql.append(", RB.A_BILL_NM R_BILL_NM");
        sql.append(", RB.A_BILL_KNM R_BILL_KNM");
        sql.append(", RB.A_BLRANK_CD R_BLRANK_CD");
        sql.append(", RB.A_SITEN_CD R_SITEN_CD");
        sql.append(", RB.A_EIGYO_CD R_EIGYO_CD");
        sql.append(", RB.A_SC_CD R_SC_CD");
        sql.append(", XF.A_XFER_ID R_DIV_ID");
        sql.append(", XF.A_FLOOR_CD R_FLOOR_CD");
        sql.append(", NVL(RF.A_FLOOR_NM, '？？？？？') R_FLOOR_NM");
        sql.append(", XF.A_KIKI_CD R_KIKI_CD");
        sql.append(", XF.A_XFER_CNM R_DIV_C_NM");
        sql.append(", XF.A_XFER_KNM R_DIV_K_NM");
        sql.append(", XF.A_GOKI R_GOKI");
        sql.append(", DECODE(XU.A_BILL_ID, ?, 0, 1) U_BILKB");
        sql.append(", XU.A_BILL_ID U_BILL_ID");
        sql.append(", UB.A_BILL_NM U_BILL_NM");
        sql.append(", UB.A_BILL_KNM U_BILL_KNM");
        sql.append(", UB.A_BLRANK_CD U_BLRANK_CD");
        sql.append(", UB.A_SITEN_CD U_SITEN_CD");
        sql.append(", UB.A_EIGYO_CD U_EIGYO_CD");
        sql.append(", UB.A_SC_CD U_SC_CD");
        sql.append(", XU.A_XFERUNIT_ID U_DIV_ID");
        sql.append(", XU.A_FLOOR_CD U_FLOOR_CD");
        sql.append(", NVL(UF.A_FLOOR_NM, '？？？？？') U_FLOOR_NM");
        sql.append(", XU.A_KIKI_CD U_KIKI_CD");
        sql.append(", XU.A_XFERUNIT_CNM U_DIV_C_NM");
        sql.append(", XU.A_XFERUNIT_KNM U_DIV_K_NM");
        sql.append(", XU.A_GOKI U_GOKI");
        sql.append(", SO.A_SOTI_ID P_DIV_ID");
        sql.append(", SO.A_FLOOR_CD P_FLOOR_CD");
        sql.append(", NVL(PF.A_FLOOR_NM, '？？？？？') P_FLOOR_NM");
        sql.append(", SO.A_KIKI_CD P_KIKI_CD");
        sql.append(", SO.A_SOT_NM1 P_DIV_C_NM");
        sql.append(", SO.A_SOT_NM2 P_DIV_K_NM");
        sql.append(", SO.A_GOKI P_GOKI");
        sql.append(", SO.A_SOTI_ID D_DIV_ID");
        sql.append(", SO.A_FLOOR_CD D_FLOOR_CD");
        sql.append(", SO.A_SOTIGN_CD D_SOTIGN_CD");
        sql.append(", NVL(PF.A_FLOOR_NM, '？？？？？') D_FLOOR_NM");
        sql.append(", NVL(PG.A_SOTIGN_NM, '？？？？？？？？？？？？') D_SOTIGN_NM");
        sql.append(", SO.A_KIKI_CD D_KIKI_CD");
        sql.append(", SO.A_SOT_NM1 D_DIV_C_NM");
        sql.append(", SO.A_SOT_NM2 D_DIV_K_NM");
        sql.append(", SO.A_GOKI D_GOKI");
        sql.append(", SO.A_SISNKAI_CD D_SISNKAI_CD");
        sql.append(", SO.A_SISNJGSH_CD D_SISNJGSH_CD");
        sql.append(", NVL(SK.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') D_SISNKAI_NM");
        sql.append(", NVL(SJ.A_SISNJGSH_NM, '？？？？？？？？？？？？？？？？？？？？') D_SISNJGSH_NM");
        sql.append(", SO.A_UNIT_SU D_UNIT_SU");
        sql.append(", SO.A_UNIT_SYU_MDT D_UNIT_SYU_MDT");
        sql.append(", SO.A_SOTI_IF_CD D_SOTI_IF_CD");
        sql.append(" FROM");
        sql.append(" E_SOTI SO");
        sql.append(", E_KIKIBILL PB");
        sql.append(", E_STFOOR PF");
        sql.append(", E_SOTIGN PG");
        sql.append(", E_XFERUNIT XU");
        sql.append(", E_KIKIBILL UB");
        sql.append(", E_STFOOR UF");
        sql.append(", E_XFER XF");
        sql.append(", E_KIKIBILL RB");
        sql.append(", E_STFOOR RF");
        sql.append(", E_CENTER_DIV CE");
        sql.append(", E_KIKIBILL MB");
        sql.append(", E_STFOOR MF");
        sql.append(", E_SISNKAI SK");
        sql.append(", E_SISNJGSH SJ");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(CK_VIEW);
            sql.append(" CK1");
            sql.append(CK_VIEW);
            sql.append(" CK2");
            sql.append(CK_VIEW);
            sql.append(" CK3");
            sql.append(CK_VIEW);
            sql.append(" CK4");
        }
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            sql.append(CA_VIEW);
            sql.append(" CA1");
            sql.append(CA_VIEW);
            sql.append(" CA2");
            sql.append(CA_VIEW);
            sql.append(" CA3");
        }
        sql.append(" WHERE");
        sql.append(" SO.A_BILL_ID = ?");
        sql.append(" AND SO.A_SOTI_ID <> SO.A_XFER_ID ");
        sql.append(" AND SO.A_SOTI_ID <> SO.A_XFERUNIT_ID ");
        sql.append(" AND SO.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND PB.A_BILL_ID = SO.A_BILL_ID");
        sql.append(" AND PB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND PF.A_FLOOR_CD(+) = SO.A_FLOOR_CD");
        sql.append(" AND PG.A_SOTIGN_CD(+) = SO.A_SOTIGN_CD");
        sql.append(" AND XU.A_XFERUNIT_ID = SO.A_XFERUNIT_ID");
        sql.append(" AND XU.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND UB.A_BILL_ID = XU.A_BILL_ID");
        sql.append(" AND UB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND UF.A_FLOOR_CD(+) = XU.A_FLOOR_CD");
        sql.append(" AND XF.A_XFER_ID = XU.A_XFER_ID");
        sql.append(" AND XF.A_RESBT_CD != " + ReSbtCdConstants.TEMP_RE);
        sql.append(" AND XF.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND RB.A_BILL_ID = XF.A_BILL_ID");
        sql.append(" AND RB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND RF.A_FLOOR_CD(+) = XF.A_FLOOR_CD");
        sql.append(" AND CE.A_CENTER_DIV_ID = XF.A_CENTER_DIV_ID");
        sql.append(" AND CE.A_CENTER_DIV_ID != XF.A_XFER_ID");
        sql.append(" AND CE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND MB.A_BILL_ID = CE.A_BILL_ID");
        sql.append(" AND MB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND MF.A_FLOOR_CD(+) = CE.A_FLOOR_CD");
        sql.append(" AND SK.A_SISNKAI_CD(+) = SO.A_SISNKAI_CD");
        sql.append(" AND SK.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND SJ.A_SISNKAI_CD(+) = SO.A_SISNKAI_CD");
        sql.append(" AND SJ.A_SISNJGSH_CD(+) = SO.A_SISNJGSH_CD");
        sql.append(" AND SJ.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND CK1.A_SISNKAI_CD = SO.A_SISNKAI_CD");
            sql.append(" AND CK2.A_SISNKAI_CD = XU.A_SISNKAI_CD");
            sql.append(" AND CK3.A_SISNKAI_CD = XF.A_SISNKAI_CD");
            sql.append(" AND CK4.A_SISNKAI_CD = CE.A_SISNKAI_CD");
        }
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            sql.append(" AND CA1.A_BILL_ID = XU.A_BILL_ID");
            sql.append(" AND CA2.A_BILL_ID = XF.A_BILL_ID");
            sql.append(" AND CA3.A_BILL_ID = CE.A_BILL_ID");
        }
    }

    /**
     * <p>[概 要] 【パターン 9】ビル配下の現用監視装置(→情報転送装置(仮想RE)→センタ接続装置)のSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createPattern9(IReceptEquipInfoGetBO paramBO, StringBuffer sql) {

        sql.append("SELECT ");
        // CWK2-0028 SI3 修正開始
        // sql.append(HINT);
        sql.append(DBUtil.createSelHint("ORDERED INDEX(SO E_SOTI_N2) INDEX(PB E_KIKIBILL_N1)"
                  + " INDEX(PF E_STFOOR_P) INDEX(XF E_XFER_N2) INDEX(PG E_SOTIGN_P) INDEX(RB E_KIKIBILL_N1)"
                  + " INDEX(RF E_STFOOR_P) INDEX(CE E_CENTER_DIV_N1) INDEX(MB E_KIKIBILL_N1)"
                  + " INDEX(MF E_STFOOR_P) INDEX(SK E_SISNKAI_N1) INDEX(SJ E_SISNJGSH_N2)"
                  + " USE_NL(SO PB PF PG XF RB RF CE MB MF SK SJ)", PG_NAME));
        // CWK2-0028 SI3 修正終了
        sql.append(ReceptEquipInfoBO.CLASS_TYPE_9);
        sql.append(" CLASS");
        sql.append(", DECODE(CE.A_BILL_ID, ?, 0, 1) M_BILKB");
        sql.append(", CE.A_BILL_ID M_BILL_ID");
        sql.append(", MB.A_BILL_NM M_BILL_NM");
        sql.append(", MB.A_BILL_KNM M_BILL_KNM");
        sql.append(", MB.A_BLRANK_CD M_BLRANK_CD");
        sql.append(", MB.A_SITEN_CD M_SITEN_CD");
        sql.append(", MB.A_EIGYO_CD M_EIGYO_CD");
        sql.append(", MB.A_SC_CD M_SC_CD");
        sql.append(", CE.A_CENTER_DIV_ID M_DIV_ID");
        sql.append(", CE.A_FLOOR_CD M_FLOOR_CD");
        sql.append(", NVL(MF.A_FLOOR_NM, '？？？？？') M_FLOOR_NM");
        sql.append(", CE.A_KIKI_CD M_KIKI_CD");
        sql.append(", CE.A_CENTER_DIV_C_NM M_DIV_C_NM");
        sql.append(", CE.A_CENTER_DIV_K_NM M_DIV_K_NM");
        sql.append(", CE.A_GOKI M_GOKI");
        sql.append(", DECODE(XF.A_BILL_ID, ?, 0, 1) R_BILKB");
        sql.append(", XF.A_BILL_ID R_BILL_ID");
        sql.append(", RB.A_BILL_NM R_BILL_NM");
        sql.append(", RB.A_BILL_KNM R_BILL_KNM");
        sql.append(", RB.A_BLRANK_CD R_BLRANK_CD");
        sql.append(", RB.A_SITEN_CD R_SITEN_CD");
        sql.append(", RB.A_EIGYO_CD R_EIGYO_CD");
        sql.append(", RB.A_SC_CD R_SC_CD");
        sql.append(", XF.A_XFER_ID R_DIV_ID");
        sql.append(", XF.A_FLOOR_CD R_FLOOR_CD");
        sql.append(", NVL(RF.A_FLOOR_NM, '？？？？？') R_FLOOR_NM");
        sql.append(", XF.A_KIKI_CD R_KIKI_CD");
        sql.append(", XF.A_XFER_CNM R_DIV_C_NM");
        sql.append(", XF.A_XFER_KNM R_DIV_K_NM");
        sql.append(", XF.A_GOKI R_GOKI");
        sql.append(", 0 U_BILKB");
        sql.append(", SO.A_BILL_ID U_BILL_ID");
        sql.append(", PB.A_BILL_NM U_BILL_NM");
        sql.append(", PB.A_BILL_KNM U_BILL_KNM");
        sql.append(", PB.A_BLRANK_CD U_BLRANK_CD");
        sql.append(", PB.A_SITEN_CD U_SITEN_CD");
        sql.append(", PB.A_EIGYO_CD U_EIGYO_CD");
        sql.append(", PB.A_SC_CD U_SC_CD");
        sql.append(", null U_DIV_ID");
        sql.append(", null U_FLOOR_CD");
        sql.append(", null U_FLOOR_NM");
        sql.append(", null U_KIKI_CD");
        sql.append(", null U_DIV_C_NM");
        sql.append(", null U_DIV_K_NM");
        sql.append(", null U_GOKI");
        sql.append(", SO.A_SOTI_ID P_DIV_ID");
        sql.append(", SO.A_FLOOR_CD P_FLOOR_CD");
        sql.append(", NVL(PF.A_FLOOR_NM, '？？？？？') P_FLOOR_NM");
        sql.append(", SO.A_KIKI_CD P_KIKI_CD");
        sql.append(", SO.A_SOT_NM1 P_DIV_C_NM");
        sql.append(", SO.A_SOT_NM2 P_DIV_K_NM");
        sql.append(", SO.A_GOKI P_GOKI");
        sql.append(", SO.A_SOTI_ID D_DIV_ID");
        sql.append(", SO.A_FLOOR_CD D_FLOOR_CD");
        sql.append(", SO.A_SOTIGN_CD D_SOTIGN_CD");
        sql.append(", NVL(PF.A_FLOOR_NM, '？？？？？') D_FLOOR_NM");
        sql.append(", NVL(PG.A_SOTIGN_NM, '？？？？？？？？？？？？') D_SOTIGN_NM");
        sql.append(", SO.A_KIKI_CD D_KIKI_CD");
        sql.append(", SO.A_SOT_NM1 D_DIV_C_NM");
        sql.append(", SO.A_SOT_NM2 D_DIV_K_NM");
        sql.append(", SO.A_GOKI D_GOKI");
        sql.append(", SO.A_SISNKAI_CD D_SISNKAI_CD");
        sql.append(", SO.A_SISNJGSH_CD D_SISNJGSH_CD");
        sql.append(", NVL(SK.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') D_SISNKAI_NM");
        sql.append(", NVL(SJ.A_SISNJGSH_NM, '？？？？？？？？？？？？？？？？？？？？') D_SISNJGSH_NM");
        sql.append(", SO.A_UNIT_SU D_UNIT_SU");
        sql.append(", SO.A_UNIT_SYU_MDT D_UNIT_SYU_MDT");
        sql.append(", SO.A_SOTI_IF_CD D_SOTI_IF_CD");
        sql.append(" FROM");
        sql.append(" E_SOTI SO");
        sql.append(", E_KIKIBILL PB");
        sql.append(", E_STFOOR PF");
        sql.append(", E_SOTIGN PG");
        sql.append(", E_XFER XF");
        sql.append(", E_KIKIBILL RB");
        sql.append(", E_STFOOR RF");
        sql.append(", E_CENTER_DIV CE");
        sql.append(", E_KIKIBILL MB");
        sql.append(", E_STFOOR MF");
        sql.append(", E_SISNKAI SK");
        sql.append(", E_SISNJGSH SJ");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(CK_VIEW);
            sql.append(" CK1");
            sql.append(CK_VIEW);
            sql.append(" CK2");
            sql.append(CK_VIEW);
            sql.append(" CK3");
        }
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            sql.append(CA_VIEW);
            sql.append(" CA1");
            sql.append(CA_VIEW);
            sql.append(" CA2");
        }
        sql.append(" WHERE");
        sql.append(" SO.A_BILL_ID = ?");
        sql.append(" AND SO.A_XFERUNIT_ID IS NULL");
        sql.append(" AND SO.A_SOTI_ID <> SO.A_XFER_ID ");
        sql.append(" AND SO.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND PB.A_BILL_ID = SO.A_BILL_ID");
        sql.append(" AND PB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND PF.A_FLOOR_CD(+) = SO.A_FLOOR_CD");
        sql.append(" AND PG.A_SOTIGN_CD(+) = SO.A_SOTIGN_CD");
        sql.append(" AND XF.A_XFER_ID = SO.A_XFER_ID");
        sql.append(" AND XF.A_RESBT_CD = " + ReSbtCdConstants.TEMP_RE);
        sql.append(" AND XF.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND RB.A_BILL_ID = XF.A_BILL_ID");
        sql.append(" AND RB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND RF.A_FLOOR_CD(+) = XF.A_FLOOR_CD");
        sql.append(" AND CE.A_CENTER_DIV_ID = XF.A_CENTER_DIV_ID");
        sql.append(" AND CE.A_CENTER_DIV_ID != XF.A_XFER_ID");
        sql.append(" AND CE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND MB.A_BILL_ID = CE.A_BILL_ID");
        sql.append(" AND MB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND MF.A_FLOOR_CD(+) = CE.A_FLOOR_CD");
        sql.append(" AND SK.A_SISNKAI_CD(+) = SO.A_SISNKAI_CD");
        sql.append(" AND SK.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND SJ.A_SISNKAI_CD(+) = SO.A_SISNKAI_CD");
        sql.append(" AND SJ.A_SISNJGSH_CD(+) = SO.A_SISNJGSH_CD");
        sql.append(" AND SJ.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND CK1.A_SISNKAI_CD = SO.A_SISNKAI_CD");
            sql.append(" AND CK2.A_SISNKAI_CD = XF.A_SISNKAI_CD");
            sql.append(" AND CK3.A_SISNKAI_CD = CE.A_SISNKAI_CD");
        }
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            sql.append(" AND CA1.A_BILL_ID = XF.A_BILL_ID");
            sql.append(" AND CA2.A_BILL_ID = CE.A_BILL_ID");
        }
    }

    /**
     * <p>[概 要] 【パターン 10】ビル配下の現用情報転送装置ユニット(→情報転送装置(仮想RE)→センタ接続装置)のSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createPattern10(IReceptEquipInfoGetBO paramBO, StringBuffer sql) {

        sql.append("SELECT ");
        // CWK2-0028 SI3 修正開始
        // sql.append(HINT);
        sql.append(DBUtil.createSelHint("ORDERED INDEX(XF E_XFER_N7) INDEX(UF E_STFOOR_P) INDEX(XU E_XFERUNIT_N2)"
                  + " INDEX(UB E_KIKIBILL_N1) INDEX(SJ E_SISNJGSH_N2) INDEX(MF E_STFOOR_P) INDEX(SK E_SISNKAI_N1)"
                  + " INDEX(MB E_KIKIBILL_N1) INDEX(RB E_KIKIBILL_N1) INDEX(RF E_STFOOR_P)"
                  + " INDEX(CE E_CENTER_DIV_N1) USE_NL(XU UB UF XF RB RF CE MB MF SK SJ)", PG_NAME));
        // CWK2-0028 SI3 修正終了
        sql.append(ReceptEquipInfoBO.CLASS_TYPE_10);
        sql.append(" CLASS");
        sql.append(", DECODE(CE.A_BILL_ID, ?, 0, 1) M_BILKB");
        sql.append(", CE.A_BILL_ID M_BILL_ID");
        sql.append(", MB.A_BILL_NM M_BILL_NM");
        sql.append(", MB.A_BILL_KNM M_BILL_KNM");
        sql.append(", MB.A_BLRANK_CD M_BLRANK_CD");
        sql.append(", MB.A_SITEN_CD M_SITEN_CD");
        sql.append(", MB.A_EIGYO_CD M_EIGYO_CD");
        sql.append(", MB.A_SC_CD M_SC_CD");
        sql.append(", CE.A_CENTER_DIV_ID M_DIV_ID");
        sql.append(", CE.A_FLOOR_CD M_FLOOR_CD");
        sql.append(", NVL(MF.A_FLOOR_NM, '？？？？？') M_FLOOR_NM");
        sql.append(", CE.A_KIKI_CD M_KIKI_CD");
        sql.append(", CE.A_CENTER_DIV_C_NM M_DIV_C_NM");
        sql.append(", CE.A_CENTER_DIV_K_NM M_DIV_K_NM");
        sql.append(", CE.A_GOKI M_GOKI");
        sql.append(", DECODE(XF.A_BILL_ID, ?, 0, 1) R_BILKB");
        sql.append(", XF.A_BILL_ID R_BILL_ID");
        sql.append(", RB.A_BILL_NM R_BILL_NM");
        sql.append(", RB.A_BILL_KNM R_BILL_KNM");
        sql.append(", RB.A_BLRANK_CD R_BLRANK_CD");
        sql.append(", RB.A_SITEN_CD R_SITEN_CD");
        sql.append(", RB.A_EIGYO_CD R_EIGYO_CD");
        sql.append(", RB.A_SC_CD R_SC_CD");
        sql.append(", XF.A_XFER_ID R_DIV_ID");
        sql.append(", XF.A_FLOOR_CD R_FLOOR_CD");
        sql.append(", NVL(RF.A_FLOOR_NM, '？？？？？') R_FLOOR_NM");
        sql.append(", XF.A_KIKI_CD R_KIKI_CD");
        sql.append(", XF.A_XFER_CNM R_DIV_C_NM");
        sql.append(", XF.A_XFER_KNM R_DIV_K_NM");
        sql.append(", XF.A_GOKI R_GOKI");
        sql.append(", 0 U_BILKB");
        sql.append(", XU.A_BILL_ID U_BILL_ID");
        sql.append(", UB.A_BILL_NM U_BILL_NM");
        sql.append(", UB.A_BILL_KNM U_BILL_KNM");
        sql.append(", UB.A_BLRANK_CD U_BLRANK_CD");
        sql.append(", UB.A_SITEN_CD U_SITEN_CD");
        sql.append(", UB.A_EIGYO_CD U_EIGYO_CD");
        sql.append(", UB.A_SC_CD U_SC_CD");
        sql.append(", XU.A_XFERUNIT_ID U_DIV_ID");
        sql.append(", XU.A_FLOOR_CD U_FLOOR_CD");
        sql.append(", NVL(UF.A_FLOOR_NM, '？？？？？') U_FLOOR_NM");
        sql.append(", XU.A_KIKI_CD U_KIKI_CD");
        sql.append(", XU.A_XFERUNIT_CNM U_DIV_C_NM");
        sql.append(", XU.A_XFERUNIT_KNM U_DIV_K_NM");
        sql.append(", XU.A_GOKI U_GOKI");
        sql.append(", null P_DIV_ID");
        sql.append(", null P_FLOOR_CD");
        sql.append(", null P_FLOOR_NM");
        sql.append(", null P_KIKI_CD");
        sql.append(", null P_DIV_C_NM");
        sql.append(", null P_DIV_K_NM");
        sql.append(", null P_GOKI");
        sql.append(", XU.A_XFERUNIT_ID D_DIV_ID");
        sql.append(", XU.A_FLOOR_CD D_FLOOR_CD");
        sql.append(", null D_SOTIGN_CD");
        sql.append(", NVL(UF.A_FLOOR_NM, '？？？？？') D_FLOOR_NM");
        sql.append(", null D_SOTIGN_NM");
        sql.append(", XU.A_KIKI_CD D_KIKI_CD");
        sql.append(", XU.A_XFERUNIT_CNM D_DIV_C_NM");
        sql.append(", XU.A_XFERUNIT_KNM D_DIV_K_NM");
        sql.append(", XU.A_GOKI D_GOKI");
        sql.append(", XU.A_SISNKAI_CD D_SISNKAI_CD");
        sql.append(", XU.A_SISNJGSH_CD D_SISNJGSH_CD");
        sql.append(", NVL(SK.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') D_SISNKAI_NM");
        sql.append(", NVL(SJ.A_SISNJGSH_NM, '？？？？？？？？？？？？？？？？？？？？') D_SISNJGSH_NM");
        sql.append(", null D_UNIT_SU");
        sql.append(", null D_UNIT_SYU_MDT");
        sql.append(", null D_SOTI_IF_CD");
        sql.append(" FROM");
        sql.append(" E_XFERUNIT XU");
        sql.append(", E_KIKIBILL UB");
        sql.append(", E_STFOOR UF");
        sql.append(", E_XFER XF");
        sql.append(", E_KIKIBILL RB");
        sql.append(", E_STFOOR RF");
        sql.append(", E_CENTER_DIV CE");
        sql.append(", E_KIKIBILL MB");
        sql.append(", E_STFOOR MF");
        sql.append(", E_SISNKAI SK");
        sql.append(", E_SISNJGSH SJ");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(CK_VIEW);
            sql.append(" CK1");
            sql.append(CK_VIEW);
            sql.append(" CK2");
            sql.append(CK_VIEW);
            sql.append(" CK3");
        }
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            sql.append(CA_VIEW);
            sql.append(" CA1");
            sql.append(CA_VIEW);
            sql.append(" CA2");
        }
        sql.append(" WHERE");
        sql.append(" XU.A_BILL_ID = ?");
        sql.append(" AND XU.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND UB.A_BILL_ID = XU.A_BILL_ID");
        sql.append(" AND UB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND UF.A_FLOOR_CD(+) = XU.A_FLOOR_CD");
        sql.append(" AND XF.A_XFER_ID = XU.A_XFER_ID");
        sql.append(" AND XF.A_RESBT_CD = " + ReSbtCdConstants.TEMP_RE);
        sql.append(" AND XF.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND RB.A_BILL_ID = XF.A_BILL_ID");
        sql.append(" AND RB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND RF.A_FLOOR_CD(+) = XF.A_FLOOR_CD");
        sql.append(" AND CE.A_CENTER_DIV_ID = XF.A_CENTER_DIV_ID");
        sql.append(" AND CE.A_CENTER_DIV_ID != XF.A_XFER_ID");
        sql.append(" AND CE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND MB.A_BILL_ID = CE.A_BILL_ID");
        sql.append(" AND MB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND MF.A_FLOOR_CD(+) = CE.A_FLOOR_CD");
        sql.append(" AND SK.A_SISNKAI_CD(+) = XU.A_SISNKAI_CD");
        sql.append(" AND SK.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND SJ.A_SISNKAI_CD(+) = XU.A_SISNKAI_CD");
        sql.append(" AND SJ.A_SISNJGSH_CD(+) = XU.A_SISNJGSH_CD");
        sql.append(" AND SJ.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND CK1.A_SISNKAI_CD = XU.A_SISNKAI_CD");
            sql.append(" AND CK2.A_SISNKAI_CD = XF.A_SISNKAI_CD");
            sql.append(" AND CK3.A_SISNKAI_CD = CE.A_SISNKAI_CD");
        }
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            sql.append(" AND CA1.A_BILL_ID = XF.A_BILL_ID");
            sql.append(" AND CA2.A_BILL_ID = CE.A_BILL_ID");
        }
    }

    /**
     * <p>[概 要] 【パターン 11】ビル配下の現用監視装置(→情報転送装置ユニット→情報転送装置(仮想RE)→センタ接続装置)のSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createPattern11(IReceptEquipInfoGetBO paramBO, StringBuffer sql) {

        sql.append("SELECT ");
        // CWK2-0028 SI3 修正開始
        // sql.append(HINT);
        sql.append(DBUtil.createSelHint("ORDERED INDEX(CE E_CENTER_DIV_N1) INDEX(MB E_KIKIBILL_N1)"
                  + " INDEX(MF E_STFOOR_P) INDEX(SJ E_SISNJGSH_N2) INDEX(SK E_SISNKAI_N1) INDEX(RF E_STFOOR_P)"
                  + " INDEX(XF E_XFER_N6) INDEX(RB E_KIKIBILL_N1) INDEX(PG E_SOTIGN_P) INDEX(PB E_KIKIBILL_N1)"
                  + " INDEX(SO E_SOTI_N2) INDEX(PF E_STFOOR_P) INDEX(UF E_STFOOR_P) INDEX(UB E_KIKIBILL_N1)"
                  + " INDEX(XU E_XFERUNIT_N1) USE_NL(SO PB PF PG XU UB UF XF RB RF CE MB MF SK SJ)", PG_NAME));
        // CWK2-0028 SI3 修正終了
        sql.append(ReceptEquipInfoBO.CLASS_TYPE_11);
        sql.append(" CLASS");
        sql.append(", DECODE(CE.A_BILL_ID, ?, 0, 1) M_BILKB");
        sql.append(", CE.A_BILL_ID M_BILL_ID");
        sql.append(", MB.A_BILL_NM M_BILL_NM");
        sql.append(", MB.A_BILL_KNM M_BILL_KNM");
        sql.append(", MB.A_BLRANK_CD M_BLRANK_CD");
        sql.append(", MB.A_SITEN_CD M_SITEN_CD");
        sql.append(", MB.A_EIGYO_CD M_EIGYO_CD");
        sql.append(", MB.A_SC_CD M_SC_CD");
        sql.append(", CE.A_CENTER_DIV_ID M_DIV_ID");
        sql.append(", CE.A_FLOOR_CD M_FLOOR_CD");
        sql.append(", NVL(MF.A_FLOOR_NM, '？？？？？') M_FLOOR_NM");
        sql.append(", CE.A_KIKI_CD M_KIKI_CD");
        sql.append(", CE.A_CENTER_DIV_C_NM M_DIV_C_NM");
        sql.append(", CE.A_CENTER_DIV_K_NM M_DIV_K_NM");
        sql.append(", CE.A_GOKI M_GOKI");
        sql.append(", DECODE(XF.A_BILL_ID, ?, 0, 1) R_BILKB");
        sql.append(", XF.A_BILL_ID R_BILL_ID");
        sql.append(", RB.A_BILL_NM R_BILL_NM");
        sql.append(", RB.A_BILL_KNM R_BILL_KNM");
        sql.append(", RB.A_BLRANK_CD R_BLRANK_CD");
        sql.append(", RB.A_SITEN_CD R_SITEN_CD");
        sql.append(", RB.A_EIGYO_CD R_EIGYO_CD");
        sql.append(", RB.A_SC_CD R_SC_CD");
        sql.append(", XF.A_XFER_ID R_DIV_ID");
        sql.append(", XF.A_FLOOR_CD R_FLOOR_CD");
        sql.append(", NVL(RF.A_FLOOR_NM, '？？？？？') R_FLOOR_NM");
        sql.append(", XF.A_KIKI_CD R_KIKI_CD");
        sql.append(", XF.A_XFER_CNM R_DIV_C_NM");
        sql.append(", XF.A_XFER_KNM R_DIV_K_NM");
        sql.append(", XF.A_GOKI R_GOKI");
        sql.append(", DECODE(XU.A_BILL_ID, ?, 0, 1) U_BILKB");
        sql.append(", XU.A_BILL_ID U_BILL_ID");
        sql.append(", UB.A_BILL_NM U_BILL_NM");
        sql.append(", UB.A_BILL_KNM U_BILL_KNM");
        sql.append(", UB.A_BLRANK_CD U_BLRANK_CD");
        sql.append(", UB.A_SITEN_CD U_SITEN_CD");
        sql.append(", UB.A_EIGYO_CD U_EIGYO_CD");
        sql.append(", UB.A_SC_CD U_SC_CD");
        sql.append(", XU.A_XFERUNIT_ID U_DIV_ID");
        sql.append(", XU.A_FLOOR_CD U_FLOOR_CD");
        sql.append(", NVL(UF.A_FLOOR_NM, '？？？？？') U_FLOOR_NM");
        sql.append(", XU.A_KIKI_CD U_KIKI_CD");
        sql.append(", XU.A_XFERUNIT_CNM U_DIV_C_NM");
        sql.append(", XU.A_XFERUNIT_KNM U_DIV_K_NM");
        sql.append(", XU.A_GOKI U_GOKI");
        sql.append(", SO.A_SOTI_ID P_DIV_ID");
        sql.append(", SO.A_FLOOR_CD P_FLOOR_CD");
        sql.append(", NVL(PF.A_FLOOR_NM, '？？？？？') P_FLOOR_NM");
        sql.append(", SO.A_KIKI_CD P_KIKI_CD");
        sql.append(", SO.A_SOT_NM1 P_DIV_C_NM");
        sql.append(", SO.A_SOT_NM2 P_DIV_K_NM");
        sql.append(", SO.A_GOKI P_GOKI");
        sql.append(", SO.A_SOTI_ID D_DIV_ID");
        sql.append(", SO.A_FLOOR_CD D_FLOOR_CD");
        sql.append(", SO.A_SOTIGN_CD D_SOTIGN_CD");
        sql.append(", NVL(PF.A_FLOOR_NM, '？？？？？') D_FLOOR_NM");
        sql.append(", NVL(PG.A_SOTIGN_NM, '？？？？？？？？？？？？') D_SOTIGN_NM");
        sql.append(", SO.A_KIKI_CD D_KIKI_CD");
        sql.append(", SO.A_SOT_NM1 D_DIV_C_NM");
        sql.append(", SO.A_SOT_NM2 D_DIV_K_NM");
        sql.append(", SO.A_GOKI D_GOKI");
        sql.append(", SO.A_SISNKAI_CD D_SISNKAI_CD");
        sql.append(", SO.A_SISNJGSH_CD D_SISNJGSH_CD");
        sql.append(", NVL(SK.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') D_SISNKAI_NM");
        sql.append(", NVL(SJ.A_SISNJGSH_NM, '？？？？？？？？？？？？？？？？？？？？') D_SISNJGSH_NM");
        sql.append(", SO.A_UNIT_SU D_UNIT_SU");
        sql.append(", SO.A_UNIT_SYU_MDT D_UNIT_SYU_MDT");
        sql.append(", SO.A_SOTI_IF_CD D_SOTI_IF_CD");
        sql.append(" FROM");
        sql.append(" E_SOTI SO");
        sql.append(", E_KIKIBILL PB");
        sql.append(", E_STFOOR PF");
        sql.append(", E_SOTIGN PG");
        sql.append(", E_XFERUNIT XU");
        sql.append(", E_KIKIBILL UB");
        sql.append(", E_STFOOR UF");
        sql.append(", E_XFER XF");
        sql.append(", E_KIKIBILL RB");
        sql.append(", E_STFOOR RF");
        sql.append(", E_CENTER_DIV CE");
        sql.append(", E_KIKIBILL MB");
        sql.append(", E_STFOOR MF");
        sql.append(", E_SISNKAI SK");
        sql.append(", E_SISNJGSH SJ");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(CK_VIEW);
            sql.append(" CK1");
            sql.append(CK_VIEW);
            sql.append(" CK2");
            sql.append(CK_VIEW);
            sql.append(" CK3");
            sql.append(CK_VIEW);
            sql.append(" CK4");
        }
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            sql.append(CA_VIEW);
            sql.append(" CA1");
            sql.append(CA_VIEW);
            sql.append(" CA2");
            sql.append(CA_VIEW);
            sql.append(" CA3");
        }
        sql.append(" WHERE");
        sql.append(" SO.A_BILL_ID = ?");
        sql.append(" AND SO.A_SOTI_ID <> SO.A_XFER_ID ");
        sql.append(" AND SO.A_SOTI_ID <> SO.A_XFERUNIT_ID ");
        sql.append(" AND SO.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND PB.A_BILL_ID = SO.A_BILL_ID");
        sql.append(" AND PB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND PF.A_FLOOR_CD(+) = SO.A_FLOOR_CD");
        sql.append(" AND PG.A_SOTIGN_CD(+) = SO.A_SOTIGN_CD");
        sql.append(" AND XU.A_XFERUNIT_ID = SO.A_XFERUNIT_ID");
        sql.append(" AND XU.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND UB.A_BILL_ID = XU.A_BILL_ID");
        sql.append(" AND UB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND UF.A_FLOOR_CD(+) = XU.A_FLOOR_CD");
        sql.append(" AND XF.A_XFER_ID = XU.A_XFER_ID");
        sql.append(" AND XF.A_RESBT_CD = " + ReSbtCdConstants.TEMP_RE);
        sql.append(" AND XF.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND RB.A_BILL_ID = XF.A_BILL_ID");
        sql.append(" AND RB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND RF.A_FLOOR_CD(+) = XF.A_FLOOR_CD");
        sql.append(" AND CE.A_CENTER_DIV_ID = XF.A_CENTER_DIV_ID");
        sql.append(" AND CE.A_CENTER_DIV_ID != XF.A_XFER_ID");
        sql.append(" AND CE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND MB.A_BILL_ID = CE.A_BILL_ID");
        sql.append(" AND MB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND MF.A_FLOOR_CD(+) = CE.A_FLOOR_CD");
        sql.append(" AND SK.A_SISNKAI_CD(+) = SO.A_SISNKAI_CD");
        sql.append(" AND SK.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND SJ.A_SISNJGSH_CD(+) = SO.A_SISNJGSH_CD");
        sql.append(" AND SJ.A_SISNKAI_CD(+) = SO.A_SISNKAI_CD");
        sql.append(" AND SJ.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND CK1.A_SISNKAI_CD = SO.A_SISNKAI_CD");
            sql.append(" AND CK2.A_SISNKAI_CD = XU.A_SISNKAI_CD");
            sql.append(" AND CK3.A_SISNKAI_CD = XF.A_SISNKAI_CD");
            sql.append(" AND CK4.A_SISNKAI_CD = CE.A_SISNKAI_CD");
        }
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            sql.append(" AND CA1.A_BILL_ID = XU.A_BILL_ID");
            sql.append(" AND CA2.A_BILL_ID = XF.A_BILL_ID");
            sql.append(" AND CA3.A_BILL_ID = CE.A_BILL_ID");
        }
    }

    /**
     * <p>[概 要] 【パターン 12】ビル配下の現用情報転送装置のSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] お客様ユーザの場合のみ実行されます。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createPattern12(IReceptEquipInfoGetBO paramBO, StringBuffer sql) {

        sql.append("SELECT ");
        sql.append(HINT);
        sql.append(ReceptEquipInfoBO.CLASS_TYPE_12);
        sql.append(" CLASS");
        sql.append(", null M_BILKB");
        sql.append(", null M_BILL_ID");
        sql.append(", null M_BILL_NM");
        sql.append(", null M_BILL_KNM");
        sql.append(", null M_BLRANK_CD");
        sql.append(", null M_SITEN_CD");
        sql.append(", null M_EIGYO_CD");
        sql.append(", null M_SC_CD");
        sql.append(", CE.A_CENTER_DIV_ID M_DIV_ID");
        sql.append(", null M_FLOOR_CD");
        sql.append(", null M_FLOOR_NM");
        sql.append(", null M_KIKI_CD");
        sql.append(", null M_DIV_C_NM");
        sql.append(", null M_DIV_K_NM");
        sql.append(", null M_GOKI");
        sql.append(", 0 R_BILKB");
        sql.append(", XF.A_BILL_ID R_BILL_ID");
        sql.append(", RB.A_BILL_NM R_BILL_NM");
        sql.append(", RB.A_BILL_KNM R_BILL_KNM");
        sql.append(", RB.A_BLRANK_CD R_BLRANK_CD");
        sql.append(", RB.A_SITEN_CD R_SITEN_CD");
        sql.append(", RB.A_EIGYO_CD R_EIGYO_CD");
        sql.append(", RB.A_SC_CD R_SC_CD");
        sql.append(", XF.A_XFER_ID R_DIV_ID");
        sql.append(", XF.A_FLOOR_CD R_FLOOR_CD");
        sql.append(", NVL(RF.A_FLOOR_NM, '？？？？？') R_FLOOR_NM");
        sql.append(", XF.A_KIKI_CD R_KIKI_CD");
        sql.append(", XF.A_XFER_CNM R_DIV_C_NM");
        sql.append(", XF.A_XFER_KNM R_DIV_K_NM");
        sql.append(", XF.A_GOKI R_GOKI");
        sql.append(", 0 U_BILKB");
        sql.append(", XF.A_BILL_ID U_BILL_ID");
        sql.append(", RB.A_BILL_NM U_BILL_NM");
        sql.append(", RB.A_BILL_KNM U_BILL_KNM");
        sql.append(", RB.A_BLRANK_CD U_BLRANK_CD");
        sql.append(", RB.A_SITEN_CD U_SITEN_CD");
        sql.append(", RB.A_EIGYO_CD U_EIGYO_CD");
        sql.append(", RB.A_SC_CD U_SC_CD");
        sql.append(", null U_DIV_ID");
        sql.append(", null U_FLOOR_CD");
        sql.append(", null U_FLOOR_NM");
        sql.append(", null U_KIKI_CD");
        sql.append(", null U_DIV_C_NM");
        sql.append(", null U_DIV_K_NM");
        sql.append(", null U_GOKI");
        sql.append(", null P_DIV_ID");
        sql.append(", null P_FLOOR_CD");
        sql.append(", null P_FLOOR_NM");
        sql.append(", null P_KIKI_CD");
        sql.append(", null P_DIV_C_NM");
        sql.append(", null P_DIV_K_NM");
        sql.append(", null P_GOKI");
        sql.append(", XF.A_XFER_ID D_DIV_ID");
        sql.append(", XF.A_FLOOR_CD D_FLOOR_CD");
        sql.append(", null D_SOTIGN_CD");
        sql.append(", NVL(RF.A_FLOOR_NM, '？？？？？') D_FLOOR_NM");
        sql.append(", null D_SOTIGN_NM");
        sql.append(", XF.A_KIKI_CD D_KIKI_CD");
        sql.append(", XF.A_XFER_CNM D_DIV_C_NM");
        sql.append(", XF.A_XFER_KNM D_DIV_K_NM");
        sql.append(", XF.A_GOKI D_GOKI");
        sql.append(", XF.A_SISNKAI_CD D_SISNKAI_CD");
        sql.append(", XF.A_SISNJGSH_CD D_SISNJGSH_CD");
        sql.append(", NVL(SK.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') D_SISNKAI_NM");
        sql.append(", NVL(SJ.A_SISNJGSH_NM, '？？？？？？？？？？？？？？？？？？？？') D_SISNJGSH_NM");
        sql.append(", null D_UNIT_SU");
        sql.append(", null D_UNIT_SYU_MDT");
        sql.append(", null D_SOTI_IF_CD");
        sql.append(" FROM");
        sql.append(" E_XFER XF");
        sql.append(", E_KIKIBILL RB");
        sql.append(", E_STFOOR RF");
        sql.append(", E_CENTER_DIV CE");
        sql.append(", E_SISNKAI SK");
        sql.append(", E_SISNJGSH SJ");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(CK_VIEW);
            sql.append(" CK");
        }
        sql.append(CA_VIEW);
        sql.append(" CA");      // お客様ユーザの場合のみ実行される
        sql.append(" WHERE");
        sql.append(" XF.A_BILL_ID = ?");
        sql.append(" AND XF.A_RESBT_CD != " + ReSbtCdConstants.TEMP_RE);
        sql.append(" AND XF.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND RB.A_BILL_ID = XF.A_BILL_ID");
        sql.append(" AND RB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND RF.A_FLOOR_CD(+) = XF.A_FLOOR_CD");
        sql.append(" AND CE.A_CENTER_DIV_ID = XF.A_CENTER_DIV_ID");
        sql.append(" AND CE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND SK.A_SISNKAI_CD(+) = XF.A_SISNKAI_CD");
        sql.append(" AND SK.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND SJ.A_SISNJGSH_CD(+) = XF.A_SISNJGSH_CD");
        sql.append(" AND SJ.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND CK.A_SISNKAI_CD = XF.A_SISNKAI_CD");
            sql.append(" AND (NOT EXISTS");
            sql.append(" (SELECT 1 FROM E_OK_KAN_SET_SISN WHERE A_TERM_ID = ? AND A_SISNKAI_CD = CE.A_SISNKAI_CD)");
            sql.append(" OR NOT EXISTS");
            sql.append(" (SELECT 1 FROM E_OK_KOAREA WHERE A_TERM_ID = ? AND A_BILL_ID = CE.A_BILL_ID))");
        } else {
            sql.append(" AND NOT EXISTS");
            sql.append(" (SELECT 1 FROM E_OK_KOAREA WHERE A_TERM_ID = ? AND A_BILL_ID = CE.A_BILL_ID)");
        }
    }

    /**
     * <p>[概 要] 【パターン 13】ビル配下の現用監視装置(→情報転送装置)のSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] お客様ユーザの場合のみ実行されます。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createPattern13(IReceptEquipInfoGetBO paramBO, StringBuffer sql) {

        sql.append("SELECT ");
        sql.append(HINT);
        sql.append(ReceptEquipInfoBO.CLASS_TYPE_13);
        sql.append(" CLASS");
        sql.append(", null M_BILKB");
        sql.append(", null M_BILL_ID");
        sql.append(", null M_BILL_NM");
        sql.append(", null M_BILL_KNM");
        sql.append(", null M_BLRANK_CD");
        sql.append(", null M_SITEN_CD");
        sql.append(", null M_EIGYO_CD");
        sql.append(", null M_SC_CD");
        sql.append(", CE.A_CENTER_DIV_ID M_DIV_ID");
        sql.append(", null M_FLOOR_CD");
        sql.append(", null M_FLOOR_NM");
        sql.append(", null M_KIKI_CD");
        sql.append(", null M_DIV_C_NM");
        sql.append(", null M_DIV_K_NM");
        sql.append(", null M_GOKI");
        sql.append(", DECODE(XF.A_BILL_ID, ?, 0, 1) R_BILKB");
        sql.append(", XF.A_BILL_ID R_BILL_ID");
        sql.append(", RB.A_BILL_NM R_BILL_NM");
        sql.append(", RB.A_BILL_KNM R_BILL_KNM");
        sql.append(", RB.A_BLRANK_CD R_BLRANK_CD");
        sql.append(", RB.A_SITEN_CD R_SITEN_CD");
        sql.append(", RB.A_EIGYO_CD R_EIGYO_CD");
        sql.append(", RB.A_SC_CD R_SC_CD");
        sql.append(", XF.A_XFER_ID R_DIV_ID");
        sql.append(", XF.A_FLOOR_CD R_FLOOR_CD");
        sql.append(", NVL(RF.A_FLOOR_NM, '？？？？？') R_FLOOR_NM");
        sql.append(", XF.A_KIKI_CD R_KIKI_CD");
        sql.append(", XF.A_XFER_CNM R_DIV_C_NM");
        sql.append(", XF.A_XFER_KNM R_DIV_K_NM");
        sql.append(", XF.A_GOKI R_GOKI");
        sql.append(", 0 U_BILKB");
        sql.append(", SO.A_BILL_ID U_BILL_ID");
        sql.append(", PB.A_BILL_NM U_BILL_NM");
        sql.append(", PB.A_BILL_KNM U_BILL_KNM");
        sql.append(", PB.A_BLRANK_CD U_BLRANK_CD");
        sql.append(", PB.A_SITEN_CD U_SITEN_CD");
        sql.append(", PB.A_EIGYO_CD U_EIGYO_CD");
        sql.append(", PB.A_SC_CD U_SC_CD");
        sql.append(", null U_DIV_ID");
        sql.append(", null U_FLOOR_CD");
        sql.append(", null U_FLOOR_NM");
        sql.append(", null U_KIKI_CD");
        sql.append(", null U_DIV_C_NM");
        sql.append(", null U_DIV_K_NM");
        sql.append(", null U_GOKI");
        sql.append(", SO.A_SOTI_ID P_DIV_ID");
        sql.append(", SO.A_FLOOR_CD P_FLOOR_CD");
        sql.append(", NVL(PF.A_FLOOR_NM, '？？？？？') P_FLOOR_NM");
        sql.append(", SO.A_KIKI_CD P_KIKI_CD");
        sql.append(", SO.A_SOT_NM1 P_DIV_C_NM");
        sql.append(", SO.A_SOT_NM2 P_DIV_K_NM");
        sql.append(", SO.A_GOKI P_GOKI");
        sql.append(", SO.A_SOTI_ID D_DIV_ID");
        sql.append(", SO.A_FLOOR_CD D_FLOOR_CD");
        sql.append(", SO.A_SOTIGN_CD D_SOTIGN_CD");
        sql.append(", NVL(PF.A_FLOOR_NM, '？？？？？') D_FLOOR_NM");
        sql.append(", NVL(PG.A_SOTIGN_NM, '？？？？？？？？？？？？') D_SOTIGN_NM");
        sql.append(", SO.A_KIKI_CD D_KIKI_CD");
        sql.append(", SO.A_SOT_NM1 D_DIV_C_NM");
        sql.append(", SO.A_SOT_NM2 D_DIV_K_NM");
        sql.append(", SO.A_GOKI D_GOKI");
        sql.append(", SO.A_SISNKAI_CD D_SISNKAI_CD");
        sql.append(", SO.A_SISNJGSH_CD D_SISNJGSH_CD");
        sql.append(", NVL(SK.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') D_SISNKAI_NM");
        sql.append(", NVL(SJ.A_SISNJGSH_NM, '？？？？？？？？？？？？？？？？？？？？') D_SISNJGSH_NM");
        sql.append(", SO.A_UNIT_SU D_UNIT_SU");
        sql.append(", SO.A_UNIT_SYU_MDT D_UNIT_SYU_MDT");
        sql.append(", SO.A_SOTI_IF_CD D_SOTI_IF_CD");
        sql.append(" FROM");
        sql.append(" E_SOTI SO");
        sql.append(", E_KIKIBILL PB");
        sql.append(", E_STFOOR PF");
        sql.append(", E_SOTIGN PG");
        sql.append(", E_XFER XF");
        sql.append(", E_KIKIBILL RB");
        sql.append(", E_STFOOR RF");
        sql.append(", E_CENTER_DIV CE");
        sql.append(", E_SISNKAI SK");
        sql.append(", E_SISNJGSH SJ");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(CK_VIEW);
            sql.append(" CK1");
            sql.append(CK_VIEW);
            sql.append(" CK2");
        }
        sql.append(CA_VIEW);
        sql.append(" CA");      // お客様ユーザの場合のみ実行される
        sql.append(" WHERE");
        sql.append(" SO.A_BILL_ID = ?");
        sql.append(" AND SO.A_XFERUNIT_ID IS NULL");
        sql.append(" AND SO.A_SOTI_ID <> SO.A_XFER_ID ");
        sql.append(" AND SO.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND PB.A_BILL_ID = SO.A_BILL_ID");
        sql.append(" AND PB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND PF.A_FLOOR_CD(+) = SO.A_FLOOR_CD");
        sql.append(" AND PG.A_SOTIGN_CD(+) = SO.A_SOTIGN_CD");
        sql.append(" AND XF.A_XFER_ID = SO.A_XFER_ID");
        sql.append(" AND XF.A_RESBT_CD != " + ReSbtCdConstants.TEMP_RE);
        sql.append(" AND XF.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND RB.A_BILL_ID = XF.A_BILL_ID");
        sql.append(" AND RB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND RF.A_FLOOR_CD(+) = XF.A_FLOOR_CD");
        sql.append(" AND CE.A_CENTER_DIV_ID = XF.A_CENTER_DIV_ID");
        sql.append(" AND CE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND SK.A_SISNKAI_CD(+) = SO.A_SISNKAI_CD");
        sql.append(" AND SK.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND SJ.A_SISNJGSH_CD(+) = SO.A_SISNJGSH_CD");
        sql.append(" AND SJ.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND CK1.A_SISNKAI_CD = SO.A_SISNKAI_CD");
            sql.append(" AND CK2.A_SISNKAI_CD = XF.A_SISNKAI_CD");
        }
        sql.append(" AND CA.A_BILL_ID = XF.A_BILL_ID");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND (NOT EXISTS");
            sql.append(" (SELECT 1 FROM E_OK_KAN_SET_SISN WHERE A_TERM_ID = ? AND A_SISNKAI_CD = CE.A_SISNKAI_CD)");
            sql.append(" OR NOT EXISTS");
            sql.append(" (SELECT 1 FROM E_OK_KOAREA WHERE A_TERM_ID = ? AND A_BILL_ID = CE.A_BILL_ID))");
        } else {
            sql.append(" AND NOT EXISTS");
            sql.append(" (SELECT 1 FROM E_OK_KOAREA WHERE A_TERM_ID = ? AND A_BILL_ID = CE.A_BILL_ID)");
        }
    }

    /**
     * <p>[概 要] 【パターン 14】ビル配下の現用情報転送装置ユニット(→情報転送装置)のSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] お客様ユーザの場合のみ実行されます。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createPattern14(IReceptEquipInfoGetBO paramBO, StringBuffer sql) {

        sql.append("SELECT ");
        sql.append(HINT);
        sql.append(ReceptEquipInfoBO.CLASS_TYPE_14);
        sql.append(" CLASS");
        sql.append(", null M_BILKB");
        sql.append(", null M_BILL_ID");
        sql.append(", null M_BILL_NM");
        sql.append(", null M_BILL_KNM");
        sql.append(", null M_BLRANK_CD");
        sql.append(", null M_SITEN_CD");
        sql.append(", null M_EIGYO_CD");
        sql.append(", null M_SC_CD");
        sql.append(", CE.A_CENTER_DIV_ID M_DIV_ID");
        sql.append(", null M_FLOOR_CD");
        sql.append(", null M_FLOOR_NM");
        sql.append(", null M_KIKI_CD");
        sql.append(", null M_DIV_C_NM");
        sql.append(", null M_DIV_K_NM");
        sql.append(", null M_GOKI");
        sql.append(", DECODE(XF.A_BILL_ID, ?, 0, 1) R_BILKB");
        sql.append(", XF.A_BILL_ID R_BILL_ID");
        sql.append(", RB.A_BILL_NM R_BILL_NM");
        sql.append(", RB.A_BILL_KNM R_BILL_KNM");
        sql.append(", RB.A_BLRANK_CD R_BLRANK_CD");
        sql.append(", RB.A_SITEN_CD R_SITEN_CD");
        sql.append(", RB.A_EIGYO_CD R_EIGYO_CD");
        sql.append(", RB.A_SC_CD R_SC_CD");
        sql.append(", XF.A_XFER_ID R_DIV_ID");
        sql.append(", XF.A_FLOOR_CD R_FLOOR_CD");
        sql.append(", NVL(RF.A_FLOOR_NM, '？？？？？') R_FLOOR_NM");
        sql.append(", XF.A_KIKI_CD R_KIKI_CD");
        sql.append(", XF.A_XFER_CNM R_DIV_C_NM");
        sql.append(", XF.A_XFER_KNM R_DIV_K_NM");
        sql.append(", XF.A_GOKI R_GOKI");
        sql.append(", 0 U_BILKB");
        sql.append(", XU.A_BILL_ID U_BILL_ID");
        sql.append(", UB.A_BILL_NM U_BILL_NM");
        sql.append(", UB.A_BILL_KNM U_BILL_KNM");
        sql.append(", UB.A_BLRANK_CD U_BLRANK_CD");
        sql.append(", UB.A_SITEN_CD U_SITEN_CD");
        sql.append(", UB.A_EIGYO_CD U_EIGYO_CD");
        sql.append(", UB.A_SC_CD U_SC_CD");
        sql.append(", XU.A_XFERUNIT_ID U_DIV_ID");
        sql.append(", XU.A_FLOOR_CD U_FLOOR_CD");
        sql.append(", NVL(UF.A_FLOOR_NM, '？？？？？') U_FLOOR_NM");
        sql.append(", XU.A_KIKI_CD U_KIKI_CD");
        sql.append(", XU.A_XFERUNIT_CNM U_DIV_C_NM");
        sql.append(", XU.A_XFERUNIT_KNM U_DIV_K_NM");
        sql.append(", XU.A_GOKI U_GOKI");
        sql.append(", null P_DIV_ID");
        sql.append(", null P_FLOOR_CD");
        sql.append(", null P_FLOOR_NM");
        sql.append(", null P_KIKI_CD");
        sql.append(", null P_DIV_C_NM");
        sql.append(", null P_DIV_K_NM");
        sql.append(", null P_GOKI");
        sql.append(", XU.A_XFERUNIT_ID D_DIV_ID");
        sql.append(", XU.A_FLOOR_CD D_FLOOR_CD");
        sql.append(", null D_SOTIGN_CD");
        sql.append(", NVL(UF.A_FLOOR_NM, '？？？？？') D_FLOOR_NM");
        sql.append(", null D_SOTIGN_NM");
        sql.append(", XU.A_KIKI_CD D_KIKI_CD");
        sql.append(", XU.A_XFERUNIT_CNM D_DIV_C_NM");
        sql.append(", XU.A_XFERUNIT_KNM D_DIV_K_NM");
        sql.append(", XU.A_GOKI D_GOKI");
        sql.append(", XU.A_SISNKAI_CD D_SISNKAI_CD");
        sql.append(", XU.A_SISNJGSH_CD D_SISNJGSH_CD");
        sql.append(", NVL(SK.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') D_SISNKAI_NM");
        sql.append(", NVL(SJ.A_SISNJGSH_NM, '？？？？？？？？？？？？？？？？？？？？') D_SISNJGSH_NM");
        sql.append(", null D_UNIT_SU");
        sql.append(", null D_UNIT_SYU_MDT");
        sql.append(", null D_SOTI_IF_CD");
        sql.append(" FROM");
        sql.append(" E_XFERUNIT XU");
        sql.append(", E_KIKIBILL UB");
        sql.append(", E_STFOOR UF");
        sql.append(", E_XFER XF");
        sql.append(", E_KIKIBILL RB");
        sql.append(", E_STFOOR RF");
        sql.append(", E_CENTER_DIV CE");
        sql.append(", E_SISNKAI SK");
        sql.append(", E_SISNJGSH SJ");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(CK_VIEW);
            sql.append(" CK1");
            sql.append(CK_VIEW);
            sql.append(" CK2");
        }
        sql.append(CA_VIEW);
        sql.append(" CA");      // お客様ユーザの場合のみ実行される
        sql.append(" WHERE");
        sql.append(" XU.A_BILL_ID = ?");
        sql.append(" AND XU.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND UB.A_BILL_ID = XU.A_BILL_ID");
        sql.append(" AND UB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND UF.A_FLOOR_CD(+) = XU.A_FLOOR_CD");
        sql.append(" AND XF.A_XFER_ID = XU.A_XFER_ID");
        sql.append(" AND XF.A_RESBT_CD != " + ReSbtCdConstants.TEMP_RE);
        sql.append(" AND XF.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND RB.A_BILL_ID = XF.A_BILL_ID");
        sql.append(" AND RB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND RF.A_FLOOR_CD(+) = XF.A_FLOOR_CD");
        sql.append(" AND CE.A_CENTER_DIV_ID = XF.A_CENTER_DIV_ID");
        sql.append(" AND CE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND SK.A_SISNKAI_CD(+) = XU.A_SISNKAI_CD");
        sql.append(" AND SK.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND SJ.A_SISNJGSH_CD(+) = XU.A_SISNJGSH_CD");
        sql.append(" AND SJ.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND CK1.A_SISNKAI_CD = XU.A_SISNKAI_CD");
            sql.append(" AND CK2.A_SISNKAI_CD = XF.A_SISNKAI_CD");
        }
        sql.append(" AND CA.A_BILL_ID = XF.A_BILL_ID");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND (NOT EXISTS");
            sql.append(" (SELECT 1 FROM E_OK_KAN_SET_SISN WHERE A_TERM_ID = ? AND A_SISNKAI_CD = CE.A_SISNKAI_CD)");
            sql.append(" OR NOT EXISTS");
            sql.append(" (SELECT 1 FROM E_OK_KOAREA WHERE A_TERM_ID = ? AND A_BILL_ID = CE.A_BILL_ID))");
        } else {
            sql.append(" AND NOT EXISTS");
            sql.append(" (SELECT 1 FROM E_OK_KOAREA WHERE A_TERM_ID = ? AND A_BILL_ID = CE.A_BILL_ID)");
        }
    }

    /**
     * <p>[概 要] 【パターン 15】ビル配下の現用監視装置(→情報転送装置ユニット→情報転送装置)のSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] お客様ユーザの場合のみ実行されます。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createPattern15(IReceptEquipInfoGetBO paramBO, StringBuffer sql) {

        sql.append("SELECT ");
        sql.append(HINT);
        sql.append(ReceptEquipInfoBO.CLASS_TYPE_15);
        sql.append(" CLASS");
        sql.append(", null M_BILKB");
        sql.append(", null M_BILL_ID");
        sql.append(", null M_BILL_NM");
        sql.append(", null M_BILL_KNM");
        sql.append(", null M_BLRANK_CD");
        sql.append(", null M_SITEN_CD");
        sql.append(", null M_EIGYO_CD");
        sql.append(", null M_SC_CD");
        sql.append(", CE.A_CENTER_DIV_ID M_DIV_ID");
        sql.append(", null M_FLOOR_CD");
        sql.append(", null M_FLOOR_NM");
        sql.append(", null M_KIKI_CD");
        sql.append(", null M_DIV_C_NM");
        sql.append(", null M_DIV_K_NM");
        sql.append(", null M_GOKI");
        sql.append(", DECODE(XF.A_BILL_ID, ?, 0, 1) R_BILKB");
        sql.append(", XF.A_BILL_ID R_BILL_ID");
        sql.append(", RB.A_BILL_NM R_BILL_NM");
        sql.append(", RB.A_BILL_KNM R_BILL_KNM");
        sql.append(", RB.A_BLRANK_CD R_BLRANK_CD");
        sql.append(", RB.A_SITEN_CD R_SITEN_CD");
        sql.append(", RB.A_EIGYO_CD R_EIGYO_CD");
        sql.append(", RB.A_SC_CD R_SC_CD");
        sql.append(", XF.A_XFER_ID R_DIV_ID");
        sql.append(", XF.A_FLOOR_CD R_FLOOR_CD");
        sql.append(", NVL(RF.A_FLOOR_NM, '？？？？？') R_FLOOR_NM");
        sql.append(", XF.A_KIKI_CD R_KIKI_CD");
        sql.append(", XF.A_XFER_CNM R_DIV_C_NM");
        sql.append(", XF.A_XFER_KNM R_DIV_K_NM");
        sql.append(", XF.A_GOKI R_GOKI");
        sql.append(", DECODE(XU.A_BILL_ID, ?, 0, 1) U_BILKB");
        sql.append(", XU.A_BILL_ID U_BILL_ID");
        sql.append(", UB.A_BILL_NM U_BILL_NM");
        sql.append(", UB.A_BILL_KNM U_BILL_KNM");
        sql.append(", UB.A_BLRANK_CD U_BLRANK_CD");
        sql.append(", UB.A_SITEN_CD U_SITEN_CD");
        sql.append(", UB.A_EIGYO_CD U_EIGYO_CD");
        sql.append(", UB.A_SC_CD U_SC_CD");
        sql.append(", XU.A_XFERUNIT_ID U_DIV_ID");
        sql.append(", XU.A_FLOOR_CD U_FLOOR_CD");
        sql.append(", NVL(UF.A_FLOOR_NM, '？？？？？') U_FLOOR_NM");
        sql.append(", XU.A_KIKI_CD U_KIKI_CD");
        sql.append(", XU.A_XFERUNIT_CNM U_DIV_C_NM");
        sql.append(", XU.A_XFERUNIT_KNM U_DIV_K_NM");
        sql.append(", XU.A_GOKI U_GOKI");
        sql.append(", SO.A_SOTI_ID P_DIV_ID");
        sql.append(", SO.A_FLOOR_CD P_FLOOR_CD");
        sql.append(", NVL(PF.A_FLOOR_NM, '？？？？？') P_FLOOR_NM");
        sql.append(", SO.A_KIKI_CD P_KIKI_CD");
        sql.append(", SO.A_SOT_NM1 P_DIV_C_NM");
        sql.append(", SO.A_SOT_NM2 P_DIV_K_NM");
        sql.append(", SO.A_GOKI P_GOKI");
        sql.append(", SO.A_SOTI_ID D_DIV_ID");
        sql.append(", SO.A_FLOOR_CD D_FLOOR_CD");
        sql.append(", SO.A_SOTIGN_CD D_SOTIGN_CD");
        sql.append(", NVL(PF.A_FLOOR_NM, '？？？？？') D_FLOOR_NM");
        sql.append(", NVL(PG.A_SOTIGN_NM, '？？？？？？？？？？？？') D_SOTIGN_NM");
        sql.append(", SO.A_KIKI_CD D_KIKI_CD");
        sql.append(", SO.A_SOT_NM1 D_DIV_C_NM");
        sql.append(", SO.A_SOT_NM2 D_DIV_K_NM");
        sql.append(", SO.A_GOKI D_GOKI");
        sql.append(", SO.A_SISNKAI_CD D_SISNKAI_CD");
        sql.append(", SO.A_SISNJGSH_CD D_SISNJGSH_CD");
        sql.append(", NVL(SK.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') D_SISNKAI_NM");
        sql.append(", NVL(SJ.A_SISNJGSH_NM, '？？？？？？？？？？？？？？？？？？？？') D_SISNJGSH_NM");
        sql.append(", SO.A_UNIT_SU D_UNIT_SU");
        sql.append(", SO.A_UNIT_SYU_MDT D_UNIT_SYU_MDT");
        sql.append(", SO.A_SOTI_IF_CD D_SOTI_IF_CD");
        sql.append(" FROM");
        sql.append(" E_SOTI SO");
        sql.append(", E_KIKIBILL PB");
        sql.append(", E_STFOOR PF");
        sql.append(", E_SOTIGN PG");
        sql.append(", E_XFERUNIT XU");
        sql.append(", E_KIKIBILL UB");
        sql.append(", E_STFOOR UF");
        sql.append(", E_XFER XF");
        sql.append(", E_KIKIBILL RB");
        sql.append(", E_STFOOR RF");
        sql.append(", E_CENTER_DIV CE");
        sql.append(", E_SISNKAI SK");
        sql.append(", E_SISNJGSH SJ");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(CK_VIEW);
            sql.append(" CK1");
            sql.append(CK_VIEW);
            sql.append(" CK2");
            sql.append(CK_VIEW);
            sql.append(" CK3");
        }
        sql.append(CA_VIEW);
        sql.append(" CA1");      // お客様ユーザの場合のみ実行される
        sql.append(CA_VIEW);
        sql.append(" CA2");
        sql.append(" WHERE");
        sql.append(" SO.A_BILL_ID = ?");
        sql.append(" AND SO.A_SOTI_ID <> SO.A_XFER_ID ");
        sql.append(" AND SO.A_SOTI_ID <> SO.A_XFERUNIT_ID ");
        sql.append(" AND SO.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND PB.A_BILL_ID = SO.A_BILL_ID");
        sql.append(" AND PB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND PF.A_FLOOR_CD(+) = SO.A_FLOOR_CD");
        sql.append(" AND PG.A_SOTIGN_CD(+) = SO.A_SOTIGN_CD");
        sql.append(" AND XU.A_XFERUNIT_ID = SO.A_XFERUNIT_ID");
        sql.append(" AND XU.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND UB.A_BILL_ID = XU.A_BILL_ID");
        sql.append(" AND UB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND UF.A_FLOOR_CD(+) = XU.A_FLOOR_CD");
        sql.append(" AND XF.A_XFER_ID = XU.A_XFER_ID");
        sql.append(" AND XF.A_RESBT_CD != " + ReSbtCdConstants.TEMP_RE);
        sql.append(" AND XF.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND RB.A_BILL_ID = XF.A_BILL_ID");
        sql.append(" AND RB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND RF.A_FLOOR_CD(+) = XF.A_FLOOR_CD");
        sql.append(" AND CE.A_CENTER_DIV_ID = XF.A_CENTER_DIV_ID");
        sql.append(" AND CE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND SK.A_SISNKAI_CD(+) = SO.A_SISNKAI_CD");
        sql.append(" AND SK.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND SJ.A_SISNJGSH_CD(+) = SO.A_SISNJGSH_CD");
        sql.append(" AND SJ.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND CK1.A_SISNKAI_CD = SO.A_SISNKAI_CD");
            sql.append(" AND CK2.A_SISNKAI_CD = XU.A_SISNKAI_CD");
            sql.append(" AND CK3.A_SISNKAI_CD = XF.A_SISNKAI_CD");
        }
        sql.append(" AND CA1.A_BILL_ID = XU.A_BILL_ID");
        sql.append(" AND CA2.A_BILL_ID = XF.A_BILL_ID");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND (NOT EXISTS");
            sql.append(" (SELECT 1 FROM E_OK_KAN_SET_SISN WHERE A_TERM_ID = ? AND A_SISNKAI_CD = CE.A_SISNKAI_CD)");
            sql.append(" OR NOT EXISTS");
            sql.append(" (SELECT 1 FROM E_OK_KOAREA WHERE A_TERM_ID = ? AND A_BILL_ID = CE.A_BILL_ID))");
        } else {
            sql.append(" AND NOT EXISTS");
            sql.append(" (SELECT 1 FROM E_OK_KOAREA WHERE A_TERM_ID = ? AND A_BILL_ID = CE.A_BILL_ID)");
        }
    }

    /**
     * <p>[概 要] 【パターン 16】ビル配下の現用監視装置(→情報転送装置(仮想RE))のSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] お客様ユーザの場合のみ実行されます。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createPattern16(IReceptEquipInfoGetBO paramBO, StringBuffer sql) {

        sql.append("SELECT ");
        sql.append(HINT);
        sql.append(ReceptEquipInfoBO.CLASS_TYPE_16);
        sql.append(" CLASS");
        sql.append(", null M_BILKB");
        sql.append(", null M_BILL_ID");
        sql.append(", null M_BILL_NM");
        sql.append(", null M_BILL_KNM");
        sql.append(", null M_BLRANK_CD");
        sql.append(", null M_SITEN_CD");
        sql.append(", null M_EIGYO_CD");
        sql.append(", null M_SC_CD");
        sql.append(", CE.A_CENTER_DIV_ID M_DIV_ID");
        sql.append(", null M_FLOOR_CD");
        sql.append(", null M_FLOOR_NM");
        sql.append(", null M_KIKI_CD");
        sql.append(", null M_DIV_C_NM");
        sql.append(", null M_DIV_K_NM");
        sql.append(", null M_GOKI");
        sql.append(", DECODE(XF.A_BILL_ID, ?, 0, 1) R_BILKB");
        sql.append(", XF.A_BILL_ID R_BILL_ID");
        sql.append(", RB.A_BILL_NM R_BILL_NM");
        sql.append(", RB.A_BILL_KNM R_BILL_KNM");
        sql.append(", RB.A_BLRANK_CD R_BLRANK_CD");
        sql.append(", RB.A_SITEN_CD R_SITEN_CD");
        sql.append(", RB.A_EIGYO_CD R_EIGYO_CD");
        sql.append(", RB.A_SC_CD R_SC_CD");
        sql.append(", XF.A_XFER_ID R_DIV_ID");
        sql.append(", XF.A_FLOOR_CD R_FLOOR_CD");
        sql.append(", NVL(RF.A_FLOOR_NM, '？？？？？') R_FLOOR_NM");
        sql.append(", XF.A_KIKI_CD R_KIKI_CD");
        sql.append(", XF.A_XFER_CNM R_DIV_C_NM");
        sql.append(", XF.A_XFER_KNM R_DIV_K_NM");
        sql.append(", XF.A_GOKI R_GOKI");
        sql.append(", 0 U_BILKB");
        sql.append(", SO.A_BILL_ID U_BILL_ID");
        sql.append(", PB.A_BILL_NM U_BILL_NM");
        sql.append(", PB.A_BILL_KNM U_BILL_KNM");
        sql.append(", PB.A_BLRANK_CD U_BLRANK_CD");
        sql.append(", PB.A_SITEN_CD U_SITEN_CD");
        sql.append(", PB.A_EIGYO_CD U_EIGYO_CD");
        sql.append(", PB.A_SC_CD U_SC_CD");
        sql.append(", null U_DIV_ID");
        sql.append(", null U_FLOOR_CD");
        sql.append(", null U_FLOOR_NM");
        sql.append(", null U_KIKI_CD");
        sql.append(", null U_DIV_C_NM");
        sql.append(", null U_DIV_K_NM");
        sql.append(", null U_GOKI");
        sql.append(", SO.A_SOTI_ID P_DIV_ID");
        sql.append(", SO.A_FLOOR_CD P_FLOOR_CD");
        sql.append(", NVL(PF.A_FLOOR_NM, '？？？？？') P_FLOOR_NM");
        sql.append(", SO.A_KIKI_CD P_KIKI_CD");
        sql.append(", SO.A_SOT_NM1 P_DIV_C_NM");
        sql.append(", SO.A_SOT_NM2 P_DIV_K_NM");
        sql.append(", SO.A_GOKI P_GOKI");
        sql.append(", SO.A_SOTI_ID D_DIV_ID");
        sql.append(", SO.A_FLOOR_CD D_FLOOR_CD");
        sql.append(", SO.A_SOTIGN_CD D_SOTIGN_CD");
        sql.append(", NVL(PF.A_FLOOR_NM, '？？？？？') D_FLOOR_NM");
        sql.append(", NVL(PG.A_SOTIGN_NM, '？？？？？？？？？？？？') D_SOTIGN_NM");
        sql.append(", SO.A_KIKI_CD D_KIKI_CD");
        sql.append(", SO.A_SOT_NM1 D_DIV_C_NM");
        sql.append(", SO.A_SOT_NM2 D_DIV_K_NM");
        sql.append(", SO.A_GOKI D_GOKI");
        sql.append(", SO.A_SISNKAI_CD D_SISNKAI_CD");
        sql.append(", SO.A_SISNJGSH_CD D_SISNJGSH_CD");
        sql.append(", NVL(SK.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') D_SISNKAI_NM");
        sql.append(", NVL(SJ.A_SISNJGSH_NM, '？？？？？？？？？？？？？？？？？？？？') D_SISNJGSH_NM");
        sql.append(", SO.A_UNIT_SU D_UNIT_SU");
        sql.append(", SO.A_UNIT_SYU_MDT D_UNIT_SYU_MDT");
        sql.append(", SO.A_SOTI_IF_CD D_SOTI_IF_CD");
        sql.append(" FROM");
        sql.append(" E_SOTI SO");
        sql.append(", E_KIKIBILL PB");
        sql.append(", E_STFOOR PF");
        sql.append(", E_SOTIGN PG");
        sql.append(", E_XFER XF");
        sql.append(", E_KIKIBILL RB");
        sql.append(", E_STFOOR RF");
        sql.append(", E_CENTER_DIV CE");
        sql.append(", E_SISNKAI SK");
        sql.append(", E_SISNJGSH SJ");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(CK_VIEW);
            sql.append(" CK1");
            sql.append(CK_VIEW);
            sql.append(" CK2");
        }
        sql.append(CA_VIEW);
        sql.append(" CA");      // お客様ユーザの場合のみ実行される
        sql.append(" WHERE");
        sql.append(" SO.A_BILL_ID = ?");
        sql.append(" AND SO.A_SOTI_ID <> SO.A_XFER_ID ");
        sql.append(" AND SO.A_XFERUNIT_ID IS NULL");
        sql.append(" AND SO.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND PB.A_BILL_ID = SO.A_BILL_ID");
        sql.append(" AND PB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND PF.A_FLOOR_CD(+) = SO.A_FLOOR_CD");
        sql.append(" AND PG.A_SOTIGN_CD(+) = SO.A_SOTIGN_CD");
        sql.append(" AND XF.A_XFER_ID = SO.A_XFER_ID");
        sql.append(" AND XF.A_RESBT_CD = " + ReSbtCdConstants.TEMP_RE);
        sql.append(" AND XF.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND RB.A_BILL_ID = XF.A_BILL_ID");
        sql.append(" AND RB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND RF.A_FLOOR_CD(+) = XF.A_FLOOR_CD");
        sql.append(" AND CE.A_CENTER_DIV_ID = XF.A_CENTER_DIV_ID");
        sql.append(" AND CE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND SK.A_SISNKAI_CD(+) = SO.A_SISNKAI_CD");
        sql.append(" AND SK.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND SJ.A_SISNJGSH_CD(+) = SO.A_SISNJGSH_CD");
        sql.append(" AND SJ.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND CK1.A_SISNKAI_CD = SO.A_SISNKAI_CD");
            sql.append(" AND CK2.A_SISNKAI_CD = XF.A_SISNKAI_CD");
        }
        sql.append(" AND CA.A_BILL_ID = XF.A_BILL_ID");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND (NOT EXISTS");
            sql.append(" (SELECT 1 FROM E_OK_KAN_SET_SISN WHERE A_TERM_ID = ? AND A_SISNKAI_CD = CE.A_SISNKAI_CD)");
            sql.append(" OR NOT EXISTS");
            sql.append(" (SELECT 1 FROM E_OK_KOAREA WHERE A_TERM_ID = ? AND A_BILL_ID = CE.A_BILL_ID))");
        } else {
            sql.append(" AND NOT EXISTS");
            sql.append(" (SELECT 1 FROM E_OK_KOAREA WHERE A_TERM_ID = ? AND A_BILL_ID = CE.A_BILL_ID)");
        }
    }

    /**
     * <p>[概 要] 【パターン 17】ビル配下の現用情報転送装置ユニット(→情報転送装置(仮想RE))のSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] お客様ユーザの場合のみ実行されます。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createPattern17(IReceptEquipInfoGetBO paramBO, StringBuffer sql) {

        sql.append("SELECT ");
        sql.append(HINT);
        sql.append(ReceptEquipInfoBO.CLASS_TYPE_17);
        sql.append(" CLASS");
        sql.append(", null M_BILKB");
        sql.append(", null M_BILL_ID");
        sql.append(", null M_BILL_NM");
        sql.append(", null M_BILL_KNM");
        sql.append(", null M_BLRANK_CD");
        sql.append(", null M_SITEN_CD");
        sql.append(", null M_EIGYO_CD");
        sql.append(", null M_SC_CD");
        sql.append(", CE.A_CENTER_DIV_ID M_DIV_ID");
        sql.append(", null M_FLOOR_CD");
        sql.append(", null M_FLOOR_NM");
        sql.append(", null M_KIKI_CD");
        sql.append(", null M_DIV_C_NM");
        sql.append(", null M_DIV_K_NM");
        sql.append(", null M_GOKI");
        sql.append(", DECODE(XF.A_BILL_ID, ?, 0, 1) R_BILKB");
        sql.append(", XF.A_BILL_ID R_BILL_ID");
        sql.append(", RB.A_BILL_NM R_BILL_NM");
        sql.append(", RB.A_BILL_KNM R_BILL_KNM");
        sql.append(", RB.A_BLRANK_CD R_BLRANK_CD");
        sql.append(", RB.A_SITEN_CD R_SITEN_CD");
        sql.append(", RB.A_EIGYO_CD R_EIGYO_CD");
        sql.append(", RB.A_SC_CD R_SC_CD");
        sql.append(", XF.A_XFER_ID R_DIV_ID");
        sql.append(", XF.A_FLOOR_CD R_FLOOR_CD");
        sql.append(", NVL(RF.A_FLOOR_NM, '？？？？？') R_FLOOR_NM");
        sql.append(", XF.A_KIKI_CD R_KIKI_CD");
        sql.append(", XF.A_XFER_CNM R_DIV_C_NM");
        sql.append(", XF.A_XFER_KNM R_DIV_K_NM");
        sql.append(", XF.A_GOKI R_GOKI");
        sql.append(", 0 U_BILKB");
        sql.append(", XU.A_BILL_ID U_BILL_ID");
        sql.append(", UB.A_BILL_NM U_BILL_NM");
        sql.append(", UB.A_BILL_KNM U_BILL_KNM");
        sql.append(", UB.A_BLRANK_CD U_BLRANK_CD");
        sql.append(", UB.A_SITEN_CD U_SITEN_CD");
        sql.append(", UB.A_EIGYO_CD U_EIGYO_CD");
        sql.append(", UB.A_SC_CD U_SC_CD");
        sql.append(", XU.A_XFERUNIT_ID U_DIV_ID");
        sql.append(", XU.A_FLOOR_CD U_FLOOR_CD");
        sql.append(", NVL(UF.A_FLOOR_NM, '？？？？？') U_FLOOR_NM");
        sql.append(", XU.A_KIKI_CD U_KIKI_CD");
        sql.append(", XU.A_XFERUNIT_CNM U_DIV_C_NM");
        sql.append(", XU.A_XFERUNIT_KNM U_DIV_K_NM");
        sql.append(", XU.A_GOKI U_GOKI");
        sql.append(", null P_DIV_ID");
        sql.append(", null P_FLOOR_CD");
        sql.append(", null P_FLOOR_NM");
        sql.append(", null P_KIKI_CD");
        sql.append(", null P_DIV_C_NM");
        sql.append(", null P_DIV_K_NM");
        sql.append(", null P_GOKI");
        sql.append(", XU.A_XFERUNIT_ID D_DIV_ID");
        sql.append(", XU.A_FLOOR_CD D_FLOOR_CD");
        sql.append(", null D_SOTIGN_CD");
        sql.append(", NVL(UF.A_FLOOR_NM, '？？？？？') D_FLOOR_NM");
        sql.append(", null D_SOTIGN_NM");
        sql.append(", XU.A_KIKI_CD D_KIKI_CD");
        sql.append(", XU.A_XFERUNIT_CNM D_DIV_C_NM");
        sql.append(", XU.A_XFERUNIT_KNM D_DIV_K_NM");
        sql.append(", XU.A_GOKI D_GOKI");
        sql.append(", XU.A_SISNKAI_CD D_SISNKAI_CD");
        sql.append(", XU.A_SISNJGSH_CD D_SISNJGSH_CD");
        sql.append(", NVL(SK.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') D_SISNKAI_NM");
        sql.append(", NVL(SJ.A_SISNJGSH_NM, '？？？？？？？？？？？？？？？？？？？？') D_SISNJGSH_NM");
        sql.append(", null D_UNIT_SU");
        sql.append(", null D_UNIT_SYU_MDT");
        sql.append(", null D_SOTI_IF_CD");
        sql.append(" FROM");
        sql.append(" E_XFERUNIT XU");
        sql.append(", E_KIKIBILL UB");
        sql.append(", E_STFOOR UF");
        sql.append(", E_XFER XF");
        sql.append(", E_KIKIBILL RB");
        sql.append(", E_STFOOR RF");
        sql.append(", E_CENTER_DIV CE");
        sql.append(", E_SISNKAI SK");
        sql.append(", E_SISNJGSH SJ");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(CK_VIEW);
            sql.append(" CK1");
            sql.append(CK_VIEW);
            sql.append(" CK2");
        }
        sql.append(CA_VIEW);
        sql.append(" CA");      // お客様ユーザの場合のみ実行される
        sql.append(" WHERE");
        sql.append(" XU.A_BILL_ID = ?");
        sql.append(" AND XU.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND UB.A_BILL_ID = XU.A_BILL_ID");
        sql.append(" AND UB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND UF.A_FLOOR_CD(+) = XU.A_FLOOR_CD");
        sql.append(" AND XF.A_XFER_ID = XU.A_XFER_ID");
        sql.append(" AND XF.A_RESBT_CD = " + ReSbtCdConstants.TEMP_RE);
        sql.append(" AND XF.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND RB.A_BILL_ID = XF.A_BILL_ID");
        sql.append(" AND RB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND RF.A_FLOOR_CD(+) = XF.A_FLOOR_CD");
        sql.append(" AND CE.A_CENTER_DIV_ID = XF.A_CENTER_DIV_ID");
        sql.append(" AND CE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND SK.A_SISNKAI_CD(+) = XU.A_SISNKAI_CD");
        sql.append(" AND SK.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND SJ.A_SISNJGSH_CD(+) = XU.A_SISNJGSH_CD");
        sql.append(" AND SJ.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND CK1.A_SISNKAI_CD = XU.A_SISNKAI_CD");
            sql.append(" AND CK2.A_SISNKAI_CD = XF.A_SISNKAI_CD");
        }
        sql.append(" AND CA.A_BILL_ID = XF.A_BILL_ID");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND (NOT EXISTS");
            sql.append(" (SELECT 1 FROM E_OK_KAN_SET_SISN WHERE A_TERM_ID = ? AND A_SISNKAI_CD = CE.A_SISNKAI_CD)");
            sql.append(" OR NOT EXISTS");
            sql.append(" (SELECT 1 FROM E_OK_KOAREA WHERE A_TERM_ID = ? AND A_BILL_ID = CE.A_BILL_ID))");
        } else {
            sql.append(" AND NOT EXISTS");
            sql.append(" (SELECT 1 FROM E_OK_KOAREA WHERE A_TERM_ID = ? AND A_BILL_ID = CE.A_BILL_ID)");
        }
    }

    /**
     * <p>[概 要] 【パターン 18】ビル配下の現用監視装置(→情報転送装置ユニット→情報転送装置(仮想RE))のSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] お客様ユーザの場合のみ実行されます。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createPattern18(IReceptEquipInfoGetBO paramBO, StringBuffer sql) {

        sql.append("SELECT ");
        sql.append(HINT);
        sql.append(ReceptEquipInfoBO.CLASS_TYPE_18);
        sql.append(" CLASS");
        sql.append(", null M_BILKB");
        sql.append(", null M_BILL_ID");
        sql.append(", null M_BILL_NM");
        sql.append(", null M_BILL_KNM");
        sql.append(", null M_BLRANK_CD");
        sql.append(", null M_SITEN_CD");
        sql.append(", null M_EIGYO_CD");
        sql.append(", null M_SC_CD");
        sql.append(", CE.A_CENTER_DIV_ID M_DIV_ID");
        sql.append(", null M_FLOOR_CD");
        sql.append(", null M_FLOOR_NM");
        sql.append(", null M_KIKI_CD");
        sql.append(", null M_DIV_C_NM");
        sql.append(", null M_DIV_K_NM");
        sql.append(", null M_GOKI");
        sql.append(", DECODE(XF.A_BILL_ID, ?, 0, 1) R_BILKB");
        sql.append(", XF.A_BILL_ID R_BILL_ID");
        sql.append(", RB.A_BILL_NM R_BILL_NM");
        sql.append(", RB.A_BILL_KNM R_BILL_KNM");
        sql.append(", RB.A_BLRANK_CD R_BLRANK_CD");
        sql.append(", RB.A_SITEN_CD R_SITEN_CD");
        sql.append(", RB.A_EIGYO_CD R_EIGYO_CD");
        sql.append(", RB.A_SC_CD R_SC_CD");
        sql.append(", XF.A_XFER_ID R_DIV_ID");
        sql.append(", XF.A_FLOOR_CD R_FLOOR_CD");
        sql.append(", NVL(RF.A_FLOOR_NM, '？？？？？') R_FLOOR_NM");
        sql.append(", XF.A_KIKI_CD R_KIKI_CD");
        sql.append(", XF.A_XFER_CNM R_DIV_C_NM");
        sql.append(", XF.A_XFER_KNM R_DIV_K_NM");
        sql.append(", XF.A_GOKI R_GOKI");
        sql.append(", DECODE(XU.A_BILL_ID, ?, 0, 1) U_BILKB");
        sql.append(", XU.A_BILL_ID U_BILL_ID");
        sql.append(", UB.A_BILL_NM U_BILL_NM");
        sql.append(", UB.A_BILL_KNM U_BILL_KNM");
        sql.append(", UB.A_BLRANK_CD U_BLRANK_CD");
        sql.append(", UB.A_SITEN_CD U_SITEN_CD");
        sql.append(", UB.A_EIGYO_CD U_EIGYO_CD");
        sql.append(", UB.A_SC_CD U_SC_CD");
        sql.append(", XU.A_XFERUNIT_ID U_DIV_ID");
        sql.append(", XU.A_FLOOR_CD U_FLOOR_CD");
        sql.append(", NVL(UF.A_FLOOR_NM, '？？？？？') U_FLOOR_NM");
        sql.append(", XU.A_KIKI_CD U_KIKI_CD");
        sql.append(", XU.A_XFERUNIT_CNM U_DIV_C_NM");
        sql.append(", XU.A_XFERUNIT_KNM U_DIV_K_NM");
        sql.append(", XU.A_GOKI U_GOKI");
        sql.append(", SO.A_SOTI_ID P_DIV_ID");
        sql.append(", SO.A_FLOOR_CD P_FLOOR_CD");
        sql.append(", NVL(PF.A_FLOOR_NM, '？？？？？') P_FLOOR_NM");
        sql.append(", SO.A_KIKI_CD P_KIKI_CD");
        sql.append(", SO.A_SOT_NM1 P_DIV_C_NM");
        sql.append(", SO.A_SOT_NM2 P_DIV_K_NM");
        sql.append(", SO.A_GOKI P_GOKI");
        sql.append(", SO.A_SOTI_ID D_DIV_ID");
        sql.append(", SO.A_FLOOR_CD D_FLOOR_CD");
        sql.append(", SO.A_SOTIGN_CD D_SOTIGN_CD");
        sql.append(", NVL(PF.A_FLOOR_NM, '？？？？？') D_FLOOR_NM");
        sql.append(", NVL(PG.A_SOTIGN_NM, '？？？？？？？？？？？？') D_SOTIGN_NM");
        sql.append(", SO.A_KIKI_CD D_KIKI_CD");
        sql.append(", SO.A_SOT_NM1 D_DIV_C_NM");
        sql.append(", SO.A_SOT_NM2 D_DIV_K_NM");
        sql.append(", SO.A_GOKI D_GOKI");
        sql.append(", SO.A_SISNKAI_CD D_SISNKAI_CD");
        sql.append(", SO.A_SISNJGSH_CD D_SISNJGSH_CD");
        sql.append(", NVL(SK.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') D_SISNKAI_NM");
        sql.append(", NVL(SJ.A_SISNJGSH_NM, '？？？？？？？？？？？？？？？？？？？？') D_SISNJGSH_NM");
        sql.append(", SO.A_UNIT_SU D_UNIT_SU");
        sql.append(", SO.A_UNIT_SYU_MDT D_UNIT_SYU_MDT");
        sql.append(", SO.A_SOTI_IF_CD D_SOTI_IF_CD");
        sql.append(" FROM");
        sql.append(" E_SOTI SO");
        sql.append(", E_KIKIBILL PB");
        sql.append(", E_STFOOR PF");
        sql.append(", E_SOTIGN PG");
        sql.append(", E_XFERUNIT XU");
        sql.append(", E_KIKIBILL UB");
        sql.append(", E_STFOOR UF");
        sql.append(", E_XFER XF");
        sql.append(", E_KIKIBILL RB");
        sql.append(", E_STFOOR RF");
        sql.append(", E_CENTER_DIV CE");
        sql.append(", E_SISNKAI SK");
        sql.append(", E_SISNJGSH SJ");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(CK_VIEW);
            sql.append(" CK1");
            sql.append(CK_VIEW);
            sql.append(" CK2");
            sql.append(CK_VIEW);
            sql.append(" CK3");
        }
        sql.append(CA_VIEW);
        sql.append(" CA1");      // お客様ユーザの場合のみ実行される
        sql.append(CA_VIEW);
        sql.append(" CA2");
        sql.append(" WHERE");
        sql.append(" SO.A_BILL_ID = ?");
        sql.append(" AND SO.A_SOTI_ID <> SO.A_XFER_ID ");
        sql.append(" AND SO.A_SOTI_ID <> SO.A_XFERUNIT_ID ");
        sql.append(" AND SO.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND PB.A_BILL_ID = SO.A_BILL_ID");
        sql.append(" AND PB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND PF.A_FLOOR_CD(+) = SO.A_FLOOR_CD");
        sql.append(" AND PG.A_SOTIGN_CD(+) = SO.A_SOTIGN_CD");
        sql.append(" AND XU.A_XFERUNIT_ID = SO.A_XFERUNIT_ID");
        sql.append(" AND XU.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND UB.A_BILL_ID = XU.A_BILL_ID");
        sql.append(" AND UB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND UF.A_FLOOR_CD(+) = XU.A_FLOOR_CD");
        sql.append(" AND XF.A_XFER_ID = XU.A_XFER_ID");
        sql.append(" AND XF.A_RESBT_CD = " + ReSbtCdConstants.TEMP_RE);
        sql.append(" AND XF.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND RB.A_BILL_ID = XF.A_BILL_ID");
        sql.append(" AND RB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND RF.A_FLOOR_CD(+) = XF.A_FLOOR_CD");
        sql.append(" AND CE.A_CENTER_DIV_ID = XF.A_CENTER_DIV_ID");
        sql.append(" AND CE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND SK.A_SISNKAI_CD(+) = SO.A_SISNKAI_CD");
        sql.append(" AND SK.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND SJ.A_SISNJGSH_CD(+) = SO.A_SISNJGSH_CD");
        sql.append(" AND SJ.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND CK1.A_SISNKAI_CD = SO.A_SISNKAI_CD");
            sql.append(" AND CK2.A_SISNKAI_CD = XU.A_SISNKAI_CD");
            sql.append(" AND CK3.A_SISNKAI_CD = XF.A_SISNKAI_CD");
        }
        sql.append(" AND CA1.A_BILL_ID = XU.A_BILL_ID");
        sql.append(" AND CA2.A_BILL_ID = XF.A_BILL_ID");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND (NOT EXISTS");
            sql.append(" (SELECT 1 FROM E_OK_KAN_SET_SISN WHERE A_TERM_ID = ? AND A_SISNKAI_CD = CE.A_SISNKAI_CD)");
            sql.append(" OR NOT EXISTS");
            sql.append(" (SELECT 1 FROM E_OK_KOAREA WHERE A_TERM_ID = ? AND A_BILL_ID = CE.A_BILL_ID))");
        } else {
            sql.append(" AND NOT EXISTS");
            sql.append(" (SELECT 1 FROM E_OK_KOAREA WHERE A_TERM_ID = ? AND A_BILL_ID = CE.A_BILL_ID)");
        }
    }

    /**
     * <p>[概 要] 【パターン 19】ビル配下の現用情報転送装置ユニットのSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] お客様ユーザの場合のみ実行されます。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createPattern19(IReceptEquipInfoGetBO paramBO, StringBuffer sql) {

        sql.append("SELECT ");
        sql.append(HINT);
        sql.append(ReceptEquipInfoBO.CLASS_TYPE_19);
        sql.append(" CLASS");
        sql.append(", null M_BILKB");
        sql.append(", null M_BILL_ID");
        sql.append(", null M_BILL_NM");
        sql.append(", null M_BILL_KNM");
        sql.append(", null M_BLRANK_CD");
        sql.append(", null M_SITEN_CD");
        sql.append(", null M_EIGYO_CD");
        sql.append(", null M_SC_CD");
        sql.append(", CE.A_CENTER_DIV_ID M_DIV_ID");
        sql.append(", null M_FLOOR_CD");
        sql.append(", null M_FLOOR_NM");
        sql.append(", null M_KIKI_CD");
        sql.append(", null M_DIV_C_NM");
        sql.append(", null M_DIV_K_NM");
        sql.append(", null M_GOKI");
        sql.append(", null R_BILKB");
        sql.append(", null R_BILL_ID");
        sql.append(", null R_BILL_NM");
        sql.append(", null R_BILL_KNM");
        sql.append(", null R_BLRANK_CD");
        sql.append(", null R_SITEN_CD");
        sql.append(", null R_EIGYO_CD");
        sql.append(", null R_SC_CD");
        sql.append(", XF.A_XFER_ID R_DIV_ID");
        sql.append(", null R_FLOOR_CD");
        sql.append(", null R_FLOOR_NM");
        sql.append(", null R_KIKI_CD");
        sql.append(", null R_DIV_C_NM");
        sql.append(", null R_DIV_K_NM");
        sql.append(", null R_GOKI");
        sql.append(", 0 U_BILKB");
        sql.append(", XU.A_BILL_ID U_BILL_ID");
        sql.append(", UB.A_BILL_NM U_BILL_NM");
        sql.append(", UB.A_BILL_KNM U_BILL_KNM");
        sql.append(", UB.A_BLRANK_CD U_BLRANK_CD");
        sql.append(", UB.A_SITEN_CD U_SITEN_CD");
        sql.append(", UB.A_EIGYO_CD U_EIGYO_CD");
        sql.append(", UB.A_SC_CD U_SC_CD");
        sql.append(", XU.A_XFERUNIT_ID U_DIV_ID");
        sql.append(", XU.A_FLOOR_CD U_FLOOR_CD");
        sql.append(", NVL(UF.A_FLOOR_NM, '？？？？？') U_FLOOR_NM");
        sql.append(", XU.A_KIKI_CD U_KIKI_CD");
        sql.append(", XU.A_XFERUNIT_CNM U_DIV_C_NM");
        sql.append(", XU.A_XFERUNIT_KNM U_DIV_K_NM");
        sql.append(", XU.A_GOKI U_GOKI");
        sql.append(", null P_DIV_ID");
        sql.append(", null P_FLOOR_CD");
        sql.append(", null P_FLOOR_NM");
        sql.append(", null P_KIKI_CD");
        sql.append(", null P_DIV_C_NM");
        sql.append(", null P_DIV_K_NM");
        sql.append(", null P_GOKI");
        sql.append(", XU.A_XFERUNIT_ID D_DIV_ID");
        sql.append(", XU.A_FLOOR_CD D_FLOOR_CD");
        sql.append(", null D_SOTIGN_CD");
        sql.append(", NVL(UF.A_FLOOR_NM, '？？？？？') D_FLOOR_NM");
        sql.append(", null D_SOTIGN_NM");
        sql.append(", XU.A_KIKI_CD D_KIKI_CD");
        sql.append(", XU.A_XFERUNIT_CNM D_DIV_C_NM");
        sql.append(", XU.A_XFERUNIT_KNM D_DIV_K_NM");
        sql.append(", XU.A_GOKI D_GOKI");
        sql.append(", XU.A_SISNKAI_CD D_SISNKAI_CD");
        sql.append(", XU.A_SISNJGSH_CD D_SISNJGSH_CD");
        sql.append(", NVL(SK.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') D_SISNKAI_NM");
        sql.append(", NVL(SJ.A_SISNJGSH_NM, '？？？？？？？？？？？？？？？？？？？？') D_SISNJGSH_NM");
        sql.append(", null D_UNIT_SU");
        sql.append(", null D_UNIT_SYU_MDT");
        sql.append(", null D_SOTI_IF_CD");
        sql.append(" FROM");
        sql.append(" E_XFERUNIT XU");
        sql.append(", E_KIKIBILL UB");
        sql.append(", E_STFOOR UF");
        sql.append(", E_XFER XF");
        sql.append(", E_CENTER_DIV CE");
        sql.append(", E_SISNKAI SK");
        sql.append(", E_SISNJGSH SJ");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(CK_VIEW);
            sql.append(" CK");
        }
        sql.append(" WHERE");
        sql.append(" XU.A_BILL_ID = ?");
        sql.append(" AND XU.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND UB.A_BILL_ID = XU.A_BILL_ID");
        sql.append(" AND UB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND UF.A_FLOOR_CD(+) = XU.A_FLOOR_CD");
        sql.append(" AND XF.A_XFER_ID = XU.A_XFER_ID");
        sql.append(" AND XF.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND CE.A_CENTER_DIV_ID = XF.A_CENTER_DIV_ID");
        sql.append(" AND CE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND SK.A_SISNKAI_CD(+) = XU.A_SISNKAI_CD");
        sql.append(" AND SK.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND SJ.A_SISNJGSH_CD(+) = XU.A_SISNJGSH_CD");
        sql.append(" AND SJ.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND CK.A_SISNKAI_CD = XU.A_SISNKAI_CD");
        }
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND (");
            sql.append(" NOT EXISTS");
            sql.append(" (SELECT 1 FROM E_OK_KAN_SET_SISN WHERE A_TERM_ID = ? AND A_SISNKAI_CD = XF.A_SISNKAI_CD)");
            sql.append(" OR");
            sql.append(" NOT EXISTS");
            sql.append(" (SELECT 1 FROM E_OK_KOAREA WHERE A_TERM_ID = ? AND A_BILL_ID = XF.A_BILL_ID)");
            sql.append(")");
        } else {
            sql.append(" AND NOT EXISTS");
            sql.append(" (SELECT 1 FROM E_OK_KOAREA WHERE A_TERM_ID = ? AND A_BILL_ID = XF.A_BILL_ID)");
        }
    }

    /**
     * <p>[概 要] 【パターン 20】ビル配下の現用監視装置（→情報転送装置ユニット）のSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] お客様ユーザの場合のみ実行されます。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createPattern20(IReceptEquipInfoGetBO paramBO, StringBuffer sql) {

        sql.append("SELECT ");
        sql.append(HINT);
        sql.append(ReceptEquipInfoBO.CLASS_TYPE_20);
        sql.append(" CLASS");
        sql.append(", null M_BILKB");
        sql.append(", null M_BILL_ID");
        sql.append(", null M_BILL_NM");
        sql.append(", null M_BILL_KNM");
        sql.append(", null M_BLRANK_CD");
        sql.append(", null M_SITEN_CD");
        sql.append(", null M_EIGYO_CD");
        sql.append(", null M_SC_CD");
        sql.append(", CE.A_CENTER_DIV_ID M_DIV_ID");
        sql.append(", null M_FLOOR_CD");
        sql.append(", null M_FLOOR_NM");
        sql.append(", null M_KIKI_CD");
        sql.append(", null M_DIV_C_NM");
        sql.append(", null M_DIV_K_NM");
        sql.append(", null M_GOKI");
        sql.append(", null R_BILKB");
        sql.append(", null R_BILL_ID");
        sql.append(", null R_BILL_NM");
        sql.append(", null R_BILL_KNM");
        sql.append(", null R_BLRANK_CD");
        sql.append(", null R_SITEN_CD");
        sql.append(", null R_EIGYO_CD");
        sql.append(", null R_SC_CD");
        sql.append(", XF.A_XFER_ID R_DIV_ID");
        sql.append(", null R_FLOOR_CD");
        sql.append(", null R_FLOOR_NM");
        sql.append(", null R_KIKI_CD");
        sql.append(", null R_DIV_C_NM");
        sql.append(", null R_DIV_K_NM");
        sql.append(", null R_GOKI");
        sql.append(", DECODE(XU.A_BILL_ID, ?, 0, 1) U_BILKB");
        sql.append(", XU.A_BILL_ID U_BILL_ID");
        sql.append(", UB.A_BILL_NM U_BILL_NM");
        sql.append(", UB.A_BILL_KNM U_BILL_KNM");
        sql.append(", UB.A_BLRANK_CD U_BLRANK_CD");
        sql.append(", UB.A_SITEN_CD U_SITEN_CD");
        sql.append(", UB.A_EIGYO_CD U_EIGYO_CD");
        sql.append(", UB.A_SC_CD U_SC_CD");
        sql.append(", XU.A_XFERUNIT_ID U_DIV_ID");
        sql.append(", XU.A_FLOOR_CD U_FLOOR_CD");
        sql.append(", NVL(UF.A_FLOOR_NM, '？？？？？') U_FLOOR_NM");
        sql.append(", XU.A_KIKI_CD U_KIKI_CD");
        sql.append(", XU.A_XFERUNIT_CNM U_DIV_C_NM");
        sql.append(", XU.A_XFERUNIT_KNM U_DIV_K_NM");
        sql.append(", XU.A_GOKI U_GOKI");
        sql.append(", SO.A_SOTI_ID P_DIV_ID");
        sql.append(", SO.A_FLOOR_CD P_FLOOR_CD");
        sql.append(", NVL(PF.A_FLOOR_NM, '？？？？？') P_FLOOR_NM");
        sql.append(", SO.A_KIKI_CD P_KIKI_CD");
        sql.append(", SO.A_SOT_NM1 P_DIV_C_NM");
        sql.append(", SO.A_SOT_NM2 P_DIV_K_NM");
        sql.append(", SO.A_GOKI P_GOKI");
        sql.append(", SO.A_SOTI_ID D_DIV_ID");
        sql.append(", SO.A_FLOOR_CD D_FLOOR_CD");
        sql.append(", SO.A_SOTIGN_CD D_SOTIGN_CD");
        sql.append(", NVL(PF.A_FLOOR_NM, '？？？？？') D_FLOOR_NM");
        sql.append(", NVL(PG.A_SOTIGN_NM, '？？？？？？？？？？？？') D_SOTIGN_NM");
        sql.append(", SO.A_KIKI_CD D_KIKI_CD");
        sql.append(", SO.A_SOT_NM1 D_DIV_C_NM");
        sql.append(", SO.A_SOT_NM2 D_DIV_K_NM");
        sql.append(", SO.A_GOKI D_GOKI");
        sql.append(", SO.A_SISNKAI_CD D_SISNKAI_CD");
        sql.append(", SO.A_SISNJGSH_CD D_SISNJGSH_CD");
        sql.append(", NVL(SK.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') D_SISNKAI_NM");
        sql.append(", NVL(SJ.A_SISNJGSH_NM, '？？？？？？？？？？？？？？？？？？？？') D_SISNJGSH_NM");
        sql.append(", SO.A_UNIT_SU D_UNIT_SU");
        sql.append(", SO.A_UNIT_SYU_MDT D_UNIT_SYU_MDT");
        sql.append(", SO.A_SOTI_IF_CD D_SOTI_IF_CD");
        sql.append(" FROM");
        sql.append(" E_SOTI SO");
        sql.append(", E_KIKIBILL PB");
        sql.append(", E_STFOOR PF");
        sql.append(", E_SOTIGN PG");
        sql.append(", E_XFERUNIT XU");
        sql.append(", E_KIKIBILL UB");
        sql.append(", E_STFOOR UF");
        sql.append(", E_XFER XF");
        sql.append(", E_KIKIBILL RB");
        sql.append(", E_STFOOR RF");
        sql.append(", E_CENTER_DIV CE");
        sql.append(", E_SISNKAI SK");
        sql.append(", E_SISNJGSH SJ");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(CK_VIEW);
            sql.append(" CK1");
            sql.append(CK_VIEW);
            sql.append(" CK2");
        }
        sql.append(CA_VIEW);
        sql.append(" CA");      // お客様ユーザの場合のみ実行される
        sql.append(" WHERE");
        sql.append(" SO.A_BILL_ID = ?");
        sql.append(" AND SO.A_SOTI_ID <> SO.A_XFER_ID ");
        sql.append(" AND SO.A_SOTI_ID <> SO.A_XFERUNIT_ID ");
        sql.append(" AND SO.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND PB.A_BILL_ID = SO.A_BILL_ID");
        sql.append(" AND PB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND PF.A_FLOOR_CD(+) = SO.A_FLOOR_CD");
        sql.append(" AND PG.A_SOTIGN_CD(+) = SO.A_SOTIGN_CD");
        sql.append(" AND XU.A_XFERUNIT_ID = SO.A_XFERUNIT_ID");
        sql.append(" AND XU.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND UB.A_BILL_ID = XU.A_BILL_ID");
        sql.append(" AND UB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND UF.A_FLOOR_CD(+) = XU.A_FLOOR_CD");
        sql.append(" AND XF.A_XFER_ID = XU.A_XFER_ID");
        sql.append(" AND XF.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND RB.A_BILL_ID = XF.A_BILL_ID");
        sql.append(" AND RB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND RF.A_FLOOR_CD(+) = XF.A_FLOOR_CD");
        sql.append(" AND CE.A_CENTER_DIV_ID = XF.A_CENTER_DIV_ID");
        sql.append(" AND CE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND SK.A_SISNKAI_CD(+) = SO.A_SISNKAI_CD");
        sql.append(" AND SK.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND SJ.A_SISNJGSH_CD(+) = SO.A_SISNJGSH_CD");
        sql.append(" AND SJ.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND CK1.A_SISNKAI_CD = SO.A_SISNKAI_CD");
            sql.append(" AND CK2.A_SISNKAI_CD = XU.A_SISNKAI_CD");
        }
        sql.append(" AND CA.A_BILL_ID = XU.A_BILL_ID");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND (");
            sql.append(" NOT EXISTS");
            sql.append(" (SELECT 1 FROM E_OK_KAN_SET_SISN WHERE A_TERM_ID = ? AND A_SISNKAI_CD = XF.A_SISNKAI_CD)");
            sql.append(" OR NOT EXISTS");
            sql.append(" (SELECT 1 FROM E_OK_KOAREA WHERE A_TERM_ID = ? AND A_BILL_ID = XF.A_BILL_ID)");
            sql.append(")");
        } else {
            sql.append(" AND NOT EXISTS");
            sql.append(" (SELECT 1 FROM E_OK_KOAREA WHERE A_TERM_ID = ? AND A_BILL_ID = XF.A_BILL_ID)");
        }
    }

    /**
     * <p>[概 要] 【パターン 21-①】ビル配下の現用監視装置のSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] お客様ユーザの場合のみ実行されます。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createPattern211(IReceptEquipInfoGetBO paramBO, StringBuffer sql) {

        sql.append("SELECT ");
        sql.append(HINT);
        sql.append(ReceptEquipInfoBO.CLASS_TYPE_21);
        sql.append(" CLASS");
        sql.append(", null M_BILKB");
        sql.append(", null M_BILL_ID");
        sql.append(", null M_BILL_NM");
        sql.append(", null M_BILL_KNM");
        sql.append(", null M_BLRANK_CD");
        sql.append(", null M_SITEN_CD");
        sql.append(", null M_EIGYO_CD");
        sql.append(", null M_SC_CD");
        sql.append(", CE.A_CENTER_DIV_ID M_DIV_ID");
        sql.append(", null M_FLOOR_CD");
        sql.append(", null M_FLOOR_NM");
        sql.append(", null M_KIKI_CD");
        sql.append(", null M_DIV_C_NM");
        sql.append(", null M_DIV_K_NM");
        sql.append(", null M_GOKI");
        sql.append(", null R_BILKB");
        sql.append(", null R_BILL_ID");
        sql.append(", null R_BILL_NM");
        sql.append(", null R_BILL_KNM");
        sql.append(", null R_BLRANK_CD");
        sql.append(", null R_SITEN_CD");
        sql.append(", null R_EIGYO_CD");
        sql.append(", null R_SC_CD");
        sql.append(", XF.A_XFER_ID R_DIV_ID");
        sql.append(", null R_FLOOR_CD");
        sql.append(", null R_FLOOR_NM");
        sql.append(", null R_KIKI_CD");
        sql.append(", null R_DIV_C_NM");
        sql.append(", null R_DIV_K_NM");
        sql.append(", null R_GOKI");
        sql.append(", null U_BILKB");
        sql.append(", null U_BILL_ID");
        sql.append(", null U_BILL_NM");
        sql.append(", null U_BILL_KNM");
        sql.append(", null U_BLRANK_CD");
        sql.append(", null U_SITEN_CD");
        sql.append(", null U_EIGYO_CD");
        sql.append(", null U_SC_CD");
        sql.append(", null U_DIV_ID");
        sql.append(", null U_FLOOR_CD");
        sql.append(", null U_FLOOR_NM");
        sql.append(", null U_KIKI_CD");
        sql.append(", null U_DIV_C_NM");
        sql.append(", null U_DIV_K_NM");
        sql.append(", null U_GOKI");
        sql.append(", SO.A_SOTI_ID P_DIV_ID");
        sql.append(", SO.A_FLOOR_CD P_FLOOR_CD");
        sql.append(", NVL(PF.A_FLOOR_NM, '？？？？？') P_FLOOR_NM");
        sql.append(", SO.A_KIKI_CD P_KIKI_CD");
        sql.append(", SO.A_SOT_NM1 P_DIV_C_NM");
        sql.append(", SO.A_SOT_NM2 P_DIV_K_NM");
        sql.append(", SO.A_GOKI P_GOKI");
        sql.append(", SO.A_SOTI_ID D_DIV_ID");
        sql.append(", SO.A_FLOOR_CD D_FLOOR_CD");
        sql.append(", SO.A_SOTIGN_CD D_SOTIGN_CD");
        sql.append(", NVL(PF.A_FLOOR_NM, '？？？？？') D_FLOOR_NM");
        sql.append(", NVL(PG.A_SOTIGN_NM, '？？？？？？？？？？？？') D_SOTIGN_NM");
        sql.append(", SO.A_KIKI_CD D_KIKI_CD");
        sql.append(", SO.A_SOT_NM1 D_DIV_C_NM");
        sql.append(", SO.A_SOT_NM2 D_DIV_K_NM");
        sql.append(", SO.A_GOKI D_GOKI");
        sql.append(", SO.A_SISNKAI_CD D_SISNKAI_CD");
        sql.append(", SO.A_SISNJGSH_CD D_SISNJGSH_CD");
        sql.append(", NVL(SK.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') D_SISNKAI_NM");
        sql.append(", NVL(SJ.A_SISNJGSH_NM, '？？？？？？？？？？？？？？？？？？？？') D_SISNJGSH_NM");
        sql.append(", SO.A_UNIT_SU D_UNIT_SU");
        sql.append(", SO.A_UNIT_SYU_MDT D_UNIT_SYU_MDT");
        sql.append(", SO.A_SOTI_IF_CD D_SOTI_IF_CD");

        sql.append(" FROM");
        sql.append(" E_SOTI SO");
        sql.append(", E_KIKIBILL PB");
        sql.append(", E_STFOOR PF");
        sql.append(", E_SOTIGN PG");
        sql.append(", E_SISNKAI SK");
        sql.append(", E_SISNJGSH SJ");
        sql.append(", E_CENTER_DIV CE");
        sql.append(", E_XFER XF");

        sql.append(" WHERE");
        sql.append(" SO.A_BILL_ID = ?");
        sql.append(" AND SO.A_XFERUNIT_ID IS NULL");
        sql.append(" AND SO.A_SOTI_ID <> SO.A_XFER_ID ");
        sql.append(" AND SO.A_GENYOU_FLG = ");
        sql.append(GenyouFlgConstants.FLAG_ON);
        sql.append(" AND XF.A_XFER_ID = SO.A_XFER_ID");
        sql.append(" AND XF.A_GENYOU_FLG = ");
        sql.append(GenyouFlgConstants.FLAG_ON);
        sql.append(" AND CE.A_CENTER_DIV_ID = XF.A_CENTER_DIV_ID");
        sql.append(" AND CE.A_GENYOU_FLG = ");
        sql.append(GenyouFlgConstants.FLAG_ON);

        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND EXISTS(SELECT 1");
            sql.append(" FROM E_OK_KAN_SET_SISN CK");
            sql.append(" WHERE CK.A_TERM_ID = ?");
            sql.append(" AND CK.A_SISNKAI_CD = SO.A_SISNKAI_CD)");
        }

        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND (NOT EXISTS(SELECT 1");
            sql.append(" FROM E_OK_KAN_SET_SISN CK");
            sql.append(" WHERE CK.A_TERM_ID = ?");
            sql.append(" AND CK.A_SISNKAI_CD = XF.A_SISNKAI_CD)");
            sql.append(" OR");
            sql.append("      NOT EXISTS(SELECT 1");
            sql.append(" FROM E_OK_KOAREA CA");
            sql.append(" WHERE CA.A_TERM_ID = ?");
            sql.append(" AND CA.A_BILL_ID = XF.A_BILL_ID))");
        } else {
            sql.append(" AND NOT EXISTS(SELECT 1");
            sql.append(" FROM E_OK_KOAREA CA");
            sql.append(" WHERE CA.A_TERM_ID = ?");
            sql.append(" AND CA.A_BILL_ID = XF.A_BILL_ID)");
        }

        sql.append(" AND PB.A_BILL_ID = SO.A_BILL_ID");
        sql.append(" AND PB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND PF.A_FLOOR_CD(+) = SO.A_FLOOR_CD");
        sql.append(" AND PG.A_SOTIGN_CD(+) = SO.A_SOTIGN_CD");
        sql.append(" AND SK.A_SISNKAI_CD(+) = SO.A_SISNKAI_CD");
        sql.append(" AND SK.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND SJ.A_SISNJGSH_CD(+) = SO.A_SISNJGSH_CD");
        sql.append(" AND SJ.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
    }

    /**
     * <p>[概 要] 【パターン 21-②】ビル配下の現用監視装置のSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] お客様ユーザの場合のみ実行されます。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createPattern212(IReceptEquipInfoGetBO paramBO, StringBuffer sql) {

        sql.append("SELECT ");
        sql.append(HINT);
        sql.append(ReceptEquipInfoBO.CLASS_TYPE_21);
        sql.append(" CLASS");
        sql.append(", null M_BILKB");
        sql.append(", null M_BILL_ID");
        sql.append(", null M_BILL_NM");
        sql.append(", null M_BILL_KNM");
        sql.append(", null M_BLRANK_CD");
        sql.append(", null M_SITEN_CD");
        sql.append(", null M_EIGYO_CD");
        sql.append(", null M_SC_CD");
        sql.append(", CE.A_CENTER_DIV_ID M_DIV_ID");
        sql.append(", null M_FLOOR_CD");
        sql.append(", null M_FLOOR_NM");
        sql.append(", null M_KIKI_CD");
        sql.append(", null M_DIV_C_NM");
        sql.append(", null M_DIV_K_NM");
        sql.append(", null M_GOKI");
        sql.append(", null R_BILKB");
        sql.append(", null R_BILL_ID");
        sql.append(", null R_BILL_NM");
        sql.append(", null R_BILL_KNM");
        sql.append(", null R_BLRANK_CD");
        sql.append(", null R_SITEN_CD");
        sql.append(", null R_EIGYO_CD");
        sql.append(", null R_SC_CD");
        sql.append(", XF.A_XFER_ID R_DIV_ID");
        sql.append(", null R_FLOOR_CD");
        sql.append(", null R_FLOOR_NM");
        sql.append(", null R_KIKI_CD");
        sql.append(", null R_DIV_C_NM");
        sql.append(", null R_DIV_K_NM");
        sql.append(", null R_GOKI");
        sql.append(", null U_BILKB");
        sql.append(", null U_BILL_ID");
        sql.append(", null U_BILL_NM");
        sql.append(", null U_BILL_KNM");
        sql.append(", null U_BLRANK_CD");
        sql.append(", null U_SITEN_CD");
        sql.append(", null U_EIGYO_CD");
        sql.append(", null U_SC_CD");
        sql.append(", XU.A_XFERUNIT_ID U_DIV_ID");
        sql.append(", null U_FLOOR_CD");
        sql.append(", null U_FLOOR_NM");
        sql.append(", null U_KIKI_CD");
        sql.append(", null U_DIV_C_NM");
        sql.append(", null U_DIV_K_NM");
        sql.append(", null U_GOKI");
        sql.append(", SO.A_SOTI_ID P_DIV_ID");
        sql.append(", SO.A_FLOOR_CD P_FLOOR_CD");
        sql.append(", NVL(PF.A_FLOOR_NM, '？？？？？') P_FLOOR_NM");
        sql.append(", SO.A_KIKI_CD P_KIKI_CD");
        sql.append(", SO.A_SOT_NM1 P_DIV_C_NM");
        sql.append(", SO.A_SOT_NM2 P_DIV_K_NM");
        sql.append(", SO.A_GOKI P_GOKI");
        sql.append(", SO.A_SOTI_ID D_DIV_ID");
        sql.append(", SO.A_FLOOR_CD D_FLOOR_CD");
        sql.append(", SO.A_SOTIGN_CD D_SOTIGN_CD");
        sql.append(", NVL(PF.A_FLOOR_NM, '？？？？？') D_FLOOR_NM");
        sql.append(", NVL(PG.A_SOTIGN_NM, '？？？？？？？？？？？？') D_SOTIGN_NM");
        sql.append(", SO.A_KIKI_CD D_KIKI_CD");
        sql.append(", SO.A_SOT_NM1 D_DIV_C_NM");
        sql.append(", SO.A_SOT_NM2 D_DIV_K_NM");
        sql.append(", SO.A_GOKI D_GOKI");
        sql.append(", SO.A_SISNKAI_CD D_SISNKAI_CD");
        sql.append(", SO.A_SISNJGSH_CD D_SISNJGSH_CD");
        sql.append(", NVL(SK.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') D_SISNKAI_NM");
        sql.append(", NVL(SJ.A_SISNJGSH_NM, '？？？？？？？？？？？？？？？？？？？？') D_SISNJGSH_NM");
        sql.append(", SO.A_UNIT_SU D_UNIT_SU");
        sql.append(", SO.A_UNIT_SYU_MDT D_UNIT_SYU_MDT");
        sql.append(", SO.A_SOTI_IF_CD D_SOTI_IF_CD");

        sql.append(" FROM");
        sql.append(" E_SOTI SO");
        sql.append(", E_KIKIBILL PB");
        sql.append(", E_STFOOR PF");
        sql.append(", E_SOTIGN PG");
        sql.append(", E_SISNKAI SK");
        sql.append(", E_SISNJGSH SJ");
        sql.append(", E_CENTER_DIV CE");
        sql.append(", E_XFER XF");
        sql.append(", E_XFERUNIT XU");

        sql.append(" WHERE");
        sql.append(" SO.A_BILL_ID = ?");
        sql.append(" AND SO.A_XFERUNIT_ID IS NOT NULL");
        sql.append(" AND SO.A_SOTI_ID <> SO.A_XFER_ID");
        sql.append(" AND SO.A_GENYOU_FLG = ");
        sql.append(GenyouFlgConstants.FLAG_ON);
        sql.append(" AND XU.A_XFERUNIT_ID = SO.A_XFERUNIT_ID ");
        sql.append(" AND XU.A_GENYOU_FLG = ");
        sql.append(GenyouFlgConstants.FLAG_ON);
        sql.append(" AND XF.A_XFER_ID = XU.A_XFER_ID");
        sql.append(" AND XF.A_GENYOU_FLG = ");
        sql.append(GenyouFlgConstants.FLAG_ON);
        sql.append(" AND CE.A_CENTER_DIV_ID = XF.A_CENTER_DIV_ID");
        sql.append(" AND CE.A_GENYOU_FLG = ");
        sql.append(GenyouFlgConstants.FLAG_ON);

        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND EXISTS(SELECT 1");
            sql.append(" FROM E_OK_KAN_SET_SISN CK");
            sql.append(" WHERE CK.A_TERM_ID = ?");
            sql.append(" AND CK.A_SISNKAI_CD = SO.A_SISNKAI_CD)");
        }

        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND (NOT EXISTS(SELECT 1");
            sql.append(" FROM E_OK_KAN_SET_SISN CK");
            sql.append(" WHERE CK.A_TERM_ID = ?");
            sql.append(" AND CK.A_SISNKAI_CD = XU.A_SISNKAI_CD)");
            sql.append(" OR");
            sql.append("      NOT EXISTS(SELECT 1");
            sql.append(" FROM E_OK_KOAREA CA");
            sql.append(" WHERE CA.A_TERM_ID = ?");
            sql.append(" AND CA.A_BILL_ID = XU.A_BILL_ID))");
        } else {
            sql.append(" AND NOT EXISTS(SELECT 1");
            sql.append(" FROM E_OK_KOAREA CA");
            sql.append(" WHERE CA.A_TERM_ID = ?");
            sql.append(" AND CA.A_BILL_ID = XU.A_BILL_ID)");
        }

        sql.append(" AND PB.A_BILL_ID = SO.A_BILL_ID");
        sql.append(" AND PB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND PF.A_FLOOR_CD(+) = SO.A_FLOOR_CD");
        sql.append(" AND PG.A_SOTIGN_CD(+) = SO.A_SOTIGN_CD");
        sql.append(" AND SK.A_SISNKAI_CD(+) = SO.A_SISNKAI_CD");
        sql.append(" AND SK.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND SJ.A_SISNJGSH_CD(+) = SO.A_SISNJGSH_CD");
        sql.append(" AND SJ.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
    }

    /**
     * <p>[概 要] 【パターン 22】ビル配下の現用SNMP装置のSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createPattern22(IReceptEquipInfoGetBO paramBO, StringBuffer sql) {

        sql.append("SELECT ");
        // CWK2-0028 SI3 修正開始
        // sql.append(HINT);
        sql.append(DBUtil.createSelHint("ORDERED INDEX(PB E_KIKIBILL_N1)INDEX(SK E_SISNKAI_N1)"
                  + " INDEX(SJ E_SISNJGSH_N2) INDEX(SO E_SOTI_N2) INDEX(PF E_STFOOR_P)"
                  + " INDEX(PG E_SOTIGN_P) USE_NL(SO PF PG PB SK SJ)", PG_NAME));
        // CWK2-0028 SI3 修正終了
        sql.append(ReceptEquipInfoBO.CLASS_TYPE_22);
        sql.append(" CLASS");
        sql.append(", 0 M_BILKB");
        sql.append(", SO.A_BILL_ID M_BILL_ID");
        sql.append(", PB.A_BILL_NM M_BILL_NM");
        sql.append(", PB.A_BILL_KNM M_BILL_KNM");
        sql.append(", PB.A_BLRANK_CD M_BLRANK_CD");
        sql.append(", PB.A_SITEN_CD M_SITEN_CD");
        sql.append(", PB.A_EIGYO_CD M_EIGYO_CD");
        sql.append(", PB.A_SC_CD M_SC_CD");
        sql.append(", null M_DIV_ID");
        sql.append(", null M_FLOOR_CD");
        sql.append(", null M_FLOOR_NM");
        sql.append(", null M_KIKI_CD");
        sql.append(", null M_DIV_C_NM");
        sql.append(", null M_DIV_K_NM");
        sql.append(", null M_GOKI");
        sql.append(", 0 R_BILKB");
        sql.append(", SO.A_BILL_ID R_BILL_ID");
        sql.append(", PB.A_BILL_NM R_BILL_NM");
        sql.append(", PB.A_BILL_KNM R_BILL_KNM");
        sql.append(", PB.A_BLRANK_CD R_BLRANK_CD");
        sql.append(", PB.A_SITEN_CD R_SITEN_CD");
        sql.append(", PB.A_EIGYO_CD R_EIGYO_CD");
        sql.append(", PB.A_SC_CD R_SC_CD");
        sql.append(", null R_DIV_ID");
        sql.append(", null R_FLOOR_CD");
        sql.append(", null R_FLOOR_NM");
        sql.append(", null R_KIKI_CD");
        sql.append(", null R_DIV_C_NM");
        sql.append(", null R_DIV_K_NM");
        sql.append(", null R_GOKI");
        sql.append(", 0 U_BILKB");
        sql.append(", SO.A_BILL_ID U_BILL_ID");
        sql.append(", PB.A_BILL_NM U_BILL_NM");
        sql.append(", PB.A_BILL_KNM U_BILL_KNM");
        sql.append(", PB.A_BLRANK_CD U_BLRANK_CD");
        sql.append(", PB.A_SITEN_CD U_SITEN_CD");
        sql.append(", PB.A_EIGYO_CD U_EIGYO_CD");
        sql.append(", PB.A_SC_CD U_SC_CD");
        sql.append(", null U_DIV_ID");
        sql.append(", null U_FLOOR_CD");
        sql.append(", null U_FLOOR_NM");
        sql.append(", null U_KIKI_CD");
        sql.append(", null U_DIV_C_NM");
        sql.append(", null U_DIV_K_NM");
        sql.append(", null U_GOKI");
        sql.append(", SO.A_SOTI_ID P_DIV_ID");
        sql.append(", SO.A_FLOOR_CD P_FLOOR_CD");
        sql.append(", NVL(PF.A_FLOOR_NM, '？？？？？') P_FLOOR_NM");
        sql.append(", SO.A_KIKI_CD P_KIKI_CD");
        sql.append(", SO.A_SOT_NM1 P_DIV_C_NM");
        sql.append(", SO.A_SOT_NM2 P_DIV_K_NM");
        sql.append(", SO.A_GOKI P_GOKI");
        sql.append(", SO.A_SOTI_ID D_DIV_ID");
        sql.append(", SO.A_FLOOR_CD D_FLOOR_CD");
        sql.append(", SO.A_SOTIGN_CD D_SOTIGN_CD");
        sql.append(", NVL(PF.A_FLOOR_NM, '？？？？？') D_FLOOR_NM");
        sql.append(", NVL(PG.A_SOTIGN_NM, '？？？？？？？？？？？？') D_SOTIGN_NM");
        sql.append(", SO.A_KIKI_CD D_KIKI_CD");
        sql.append(", SO.A_SOT_NM1 D_DIV_C_NM");
        sql.append(", SO.A_SOT_NM2 D_DIV_K_NM");
        sql.append(", SO.A_GOKI D_GOKI");
        sql.append(", SO.A_SISNKAI_CD D_SISNKAI_CD");
        sql.append(", SO.A_SISNJGSH_CD D_SISNJGSH_CD");
        sql.append(", NVL(SK.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') D_SISNKAI_NM");
        sql.append(", NVL(SJ.A_SISNJGSH_NM, '？？？？？？？？？？？？？？？？？？？？') D_SISNJGSH_NM");
        sql.append(", SO.A_UNIT_SU D_UNIT_SU");
        sql.append(", SO.A_UNIT_SYU_MDT D_UNIT_SYU_MDT");
        sql.append(", SO.A_SOTI_IF_CD D_SOTI_IF_CD");
        sql.append(" FROM");
        sql.append(" E_SOTI SO");
        sql.append(", E_STFOOR PF");
        sql.append(", E_SOTIGN PG");
        sql.append(", E_KIKIBILL PB");
        sql.append(", E_SISNKAI SK");
        sql.append(", E_SISNJGSH SJ");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(CK_VIEW);
            sql.append(" CK");
        }
        sql.append(" WHERE");
        sql.append(" SO.A_BILL_ID = ?");
        sql.append(" AND SO.A_SOTI_IF_CD = " + SotiIfCdConstants.SNMP);
        sql.append(" AND SO.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND PF.A_FLOOR_CD(+) = SO.A_FLOOR_CD");
        sql.append(" AND PG.A_SOTIGN_CD(+) = SO.A_SOTIGN_CD");
        sql.append(" AND PB.A_BILL_ID = SO.A_BILL_ID");
        sql.append(" AND PB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND SK.A_SISNKAI_CD(+) = SO.A_SISNKAI_CD");
        sql.append(" AND SK.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND SJ.A_SISNKAI_CD(+) = SO.A_SISNKAI_CD");
        sql.append(" AND SJ.A_SISNJGSH_CD(+) = SO.A_SISNJGSH_CD");
        sql.append(" AND SJ.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND CK.A_SISNKAI_CD = SO.A_SISNKAI_CD");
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

        // パターン 1
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            ps.setString(index++, paramBO.getTermId());
        }
        ps.setString(index++, paramBO.getBillId());

        // パターン 2
        ps.setString(index++, paramBO.getBillId());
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

        // パターン 3
        ps.setString(index++, paramBO.getBillId());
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

        // パターン 4
        ps.setString(index++, paramBO.getBillId());
        ps.setString(index++, paramBO.getBillId());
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

        // パターン 5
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

        // パターン 6
        ps.setString(index++, paramBO.getBillId());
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

        // パターン 7
        ps.setString(index++, paramBO.getBillId());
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

        // パターン 8
        ps.setString(index++, paramBO.getBillId());
        ps.setString(index++, paramBO.getBillId());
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

        // パターン 9
        ps.setString(index++, paramBO.getBillId());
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

        // パターン 10
        ps.setString(index++, paramBO.getBillId());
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

        // パターン 11
        ps.setString(index++, paramBO.getBillId());
        ps.setString(index++, paramBO.getBillId());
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

        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合

            // パターン 12
            if (paramBO.isNeededSisnkai()) {
                // 資産管理会社条件要の場合
                ps.setString(index++, paramBO.getTermId());
            }
            ps.setString(index++, paramBO.getTermId());
            ps.setString(index++, paramBO.getBillId());
            if (paramBO.isNeededSisnkai()) {
                // 資産管理会社条件要の場合
                ps.setString(index++, paramBO.getTermId());
                ps.setString(index++, paramBO.getTermId());
            } else {
                ps.setString(index++, paramBO.getTermId());
            }

            // パターン 13
            ps.setString(index++, paramBO.getBillId());
            if (paramBO.isNeededSisnkai()) {
                // 資産管理会社条件要の場合
                ps.setString(index++, paramBO.getTermId());
                ps.setString(index++, paramBO.getTermId());
            }
            ps.setString(index++, paramBO.getTermId());
            ps.setString(index++, paramBO.getBillId());
            if (paramBO.isNeededSisnkai()) {
                // 資産管理会社条件要の場合
                ps.setString(index++, paramBO.getTermId());
                ps.setString(index++, paramBO.getTermId());
            } else {
                ps.setString(index++, paramBO.getTermId());
            }

            // パターン 14
            ps.setString(index++, paramBO.getBillId());
            if (paramBO.isNeededSisnkai()) {
                // 資産管理会社条件要の場合
                ps.setString(index++, paramBO.getTermId());
                ps.setString(index++, paramBO.getTermId());
            }
            ps.setString(index++, paramBO.getTermId());
            ps.setString(index++, paramBO.getBillId());
            if (paramBO.isNeededSisnkai()) {
                // 資産管理会社条件要の場合
                ps.setString(index++, paramBO.getTermId());
                ps.setString(index++, paramBO.getTermId());
            } else {
                ps.setString(index++, paramBO.getTermId());
            }

            // パターン 15
            ps.setString(index++, paramBO.getBillId());
            ps.setString(index++, paramBO.getBillId());
            if (paramBO.isNeededSisnkai()) {
                // 資産管理会社条件要の場合
                ps.setString(index++, paramBO.getTermId());
                ps.setString(index++, paramBO.getTermId());
                ps.setString(index++, paramBO.getTermId());
            }
            ps.setString(index++, paramBO.getTermId());
            ps.setString(index++, paramBO.getTermId());
            ps.setString(index++, paramBO.getBillId());
            if (paramBO.isNeededSisnkai()) {
                // 資産管理会社条件要の場合
                ps.setString(index++, paramBO.getTermId());
                ps.setString(index++, paramBO.getTermId());
            } else {
                ps.setString(index++, paramBO.getTermId());
            }

            // パターン 16
            ps.setString(index++, paramBO.getBillId());
            if (paramBO.isNeededSisnkai()) {
                // 資産管理会社条件要の場合
                ps.setString(index++, paramBO.getTermId());
                ps.setString(index++, paramBO.getTermId());
            }
            ps.setString(index++, paramBO.getTermId());
            ps.setString(index++, paramBO.getBillId());
            if (paramBO.isNeededSisnkai()) {
                // 資産管理会社条件要の場合
                ps.setString(index++, paramBO.getTermId());
                ps.setString(index++, paramBO.getTermId());
            } else {
                ps.setString(index++, paramBO.getTermId());
            }

            // パターン 17
            ps.setString(index++, paramBO.getBillId());
            if (paramBO.isNeededSisnkai()) {
                // 資産管理会社条件要の場合
                ps.setString(index++, paramBO.getTermId());
                ps.setString(index++, paramBO.getTermId());
            }
            ps.setString(index++, paramBO.getTermId());
            ps.setString(index++, paramBO.getBillId());
            if (paramBO.isNeededSisnkai()) {
                // 資産管理会社条件要の場合
                ps.setString(index++, paramBO.getTermId());
                ps.setString(index++, paramBO.getTermId());
            } else {
                ps.setString(index++, paramBO.getTermId());
            }

            // パターン 18
            ps.setString(index++, paramBO.getBillId());
            ps.setString(index++, paramBO.getBillId());
            if (paramBO.isNeededSisnkai()) {
                // 資産管理会社条件要の場合
                ps.setString(index++, paramBO.getTermId());
                ps.setString(index++, paramBO.getTermId());
                ps.setString(index++, paramBO.getTermId());
            }
            ps.setString(index++, paramBO.getTermId());
            ps.setString(index++, paramBO.getTermId());
            ps.setString(index++, paramBO.getBillId());
            if (paramBO.isNeededSisnkai()) {
                // 資産管理会社条件要の場合
                ps.setString(index++, paramBO.getTermId());
                ps.setString(index++, paramBO.getTermId());
            } else {
                ps.setString(index++, paramBO.getTermId());
            }

            // パターン 19
            if (paramBO.isNeededSisnkai()) {
                // 資産管理会社条件要の場合
                ps.setString(index++, paramBO.getTermId());
            }
            ps.setString(index++, paramBO.getBillId());
            if (paramBO.isNeededSisnkai()) {
                // 資産管理会社条件要の場合
                ps.setString(index++, paramBO.getTermId());
                ps.setString(index++, paramBO.getTermId());
            } else {
                ps.setString(index++, paramBO.getTermId());
            }
            // パターン 20
            ps.setString(index++, paramBO.getBillId());
            if (paramBO.isNeededSisnkai()) {
                // 資産管理会社条件要の場合
                ps.setString(index++, paramBO.getTermId());
                ps.setString(index++, paramBO.getTermId());
            }
            ps.setString(index++, paramBO.getTermId());
            ps.setString(index++, paramBO.getBillId());
            if (paramBO.isNeededSisnkai()) {
                // 資産管理会社条件要の場合
                ps.setString(index++, paramBO.getTermId());
                ps.setString(index++, paramBO.getTermId());
            } else {
                ps.setString(index++, paramBO.getTermId());
            }

            // パターン 21-①
            ps.setString(index++, paramBO.getBillId());
            if (paramBO.isNeededSisnkai()) {
                // 資産管理会社条件要の場合
                ps.setString(index++, paramBO.getTermId());
            }
            if (paramBO.isNeededSisnkai()) {
                // 資産管理会社条件要の場合
                ps.setString(index++, paramBO.getTermId());
                ps.setString(index++, paramBO.getTermId());
            } else {
                ps.setString(index++, paramBO.getTermId());
            }
            // パターン 21-②
            ps.setString(index++, paramBO.getBillId());
            if (paramBO.isNeededSisnkai()) {
                // 資産管理会社条件要の場合
                ps.setString(index++, paramBO.getTermId());
            }
            if (paramBO.isNeededSisnkai()) {
                // 資産管理会社条件要の場合
                ps.setString(index++, paramBO.getTermId());
                ps.setString(index++, paramBO.getTermId());
            } else {
                ps.setString(index++, paramBO.getTermId());
            }
        }

        // パターン 22
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            ps.setString(index++, paramBO.getTermId());
        }
        ps.setString(index++, paramBO.getBillId());

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 返す java.util.List のエレメントは収容設備情報(M系)
     *            (ReceptEquipInfoBO)のみ設定されています。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        ArrayList list = new ArrayList();
        ResultSetWrap rsw = new ResultSetWrap(rs);

        while (rsw.next()) {

            // 収容設備情報
            ReceptEquipInfoBO rsltBO = new ReceptEquipInfoBO();

            // 階層種別
            rsltBO.setClassType(rsw.getInt("CLASS"));

            // センタ接続装置情報
            EquipInfoBO centerConnectEquipInfoBO = createEquipInfo(rsw, "M");
            rsltBO.setCenterConnectEquipInfoBO(centerConnectEquipInfoBO);

            // 情報転送装置情報
            EquipInfoBO infoTransEquipInfoBO = createEquipInfo(rsw, "R");
            rsltBO.setInfoTransEquipInfoBO(infoTransEquipInfoBO);

            // 情報転送装置ユニット情報
            EquipInfoBO infoTransEquipUnitInfoBO = createEquipInfo(rsw, "U");
            rsltBO.setInfoTransEquipUnitInfoBO(infoTransEquipUnitInfoBO);

            // 監視装置情報
            EquipInfoBO monitorEquipInfoBO = createEquipInfo(rsw, "P");
            rsltBO.setMonitorEquipInfoBO(monitorEquipInfoBO);

            // 表示装置情報
            DispEquipInfoBO dispEquipInfoBO = new DispEquipInfoBO();
            dispEquipInfoBO.setDivId(rsw.getString("D_DIV_ID"));
            dispEquipInfoBO.setFloorCd(rsw.getIntNull("D_FLOOR_CD"));
            dispEquipInfoBO.setSotignCd(rsw.getIntNull("D_SOTIGN_CD"));
            dispEquipInfoBO.setFloorNm(rsw.getString("D_FLOOR_NM"));
            dispEquipInfoBO.setSotignNm(rsw.getString("D_SOTIGN_NM"));
            dispEquipInfoBO.setKikiCd(rsw.getLongNull("D_KIKI_CD"));
            dispEquipInfoBO.setDivNm1(rsw.getString("D_DIV_C_NM"));
            dispEquipInfoBO.setDivNm2(rsw.getString("D_DIV_K_NM"));
            dispEquipInfoBO.setGoki(rsw.getIntNull("D_GOKI"));
            dispEquipInfoBO.setSisnkaiCd(rsw.getIntNull("D_SISNKAI_CD"));
            dispEquipInfoBO.setSisnjgshCd(rsw.getIntNull("D_SISNJGSH_CD"));
            dispEquipInfoBO.setSisnkaiNm(rsw.getString("D_SISNKAI_NM"));
            dispEquipInfoBO.setSisnjgshNm(rsw.getString("D_SISNJGSH_NM"));
            dispEquipInfoBO.setUnitSu(rsw.getIntNull("D_UNIT_SU"));
            dispEquipInfoBO.setUnitSyuMdt(rsw.getTimestamp("D_UNIT_SYU_MDT"));
            dispEquipInfoBO.setSotiIfCd(rsw.getIntNull("D_SOTI_IF_CD"));
            rsltBO.setDispEquipInfoBO(dispEquipInfoBO);

            list.add(rsltBO);
        }


        return list;
    }

    /**
     * <p>[概 要] 収容設備検索結果から装置区分ごとの情報を作成して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] SQLで直接、nullを指定している項目が存在するので、null許可項目かどうかは関係なく、
     *            プリミティブ型はすべてnullかどうかの判定をします。 </p>
     * @param rsw ResultSetのラッパーオブジェクト
     * @param prefix 列名の接頭文字
     * @return 収容設備情報
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private EquipInfoBO createEquipInfo(ResultSetWrap rsw, String prefix) throws SQLException {

        EquipInfoBO equipInfoBO = new EquipInfoBO();

        if (!prefix.equals("P")) {
            // 監視装置情報以外
            equipInfoBO.setBillDiv(rsw.getIntNull(prefix + "_BILKB"));
            equipInfoBO.setBillId(rsw.getString(prefix + "_BILL_ID"));
            equipInfoBO.setBillNm(rsw.getString(prefix + "_BILL_NM"));
            equipInfoBO.setBillKnm(rsw.getString(prefix + "_BILL_KNM"));
            equipInfoBO.setBlrankCd(rsw.getIntNull(prefix + "_BLRANK_CD"));
            equipInfoBO.setSitenCd(rsw.getIntNull(prefix + "_SITEN_CD"));
            equipInfoBO.setEigyoCd(rsw.getIntNull(prefix + "_EIGYO_CD"));
            equipInfoBO.setScCd(rsw.getIntNull(prefix + "_SC_CD"));
        }
        equipInfoBO.setDivId(rsw.getString(prefix + "_DIV_ID"));
        equipInfoBO.setFloorCd(rsw.getIntNull(prefix + "_FLOOR_CD"));
        equipInfoBO.setFloorNm(rsw.getString(prefix + "_FLOOR_NM"));
        equipInfoBO.setKikiCd(rsw.getLongNull(prefix + "_KIKI_CD"));
        equipInfoBO.setDivNm1(rsw.getString(prefix + "_DIV_C_NM"));
        equipInfoBO.setDivNm2(rsw.getString(prefix + "_DIV_K_NM"));
        equipInfoBO.setGoki(rsw.getIntNull(prefix + "_GOKI"));

        return equipInfoBO;
    }
}

/*
 * $Log: ReceptEquipInfoMSeriesGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */