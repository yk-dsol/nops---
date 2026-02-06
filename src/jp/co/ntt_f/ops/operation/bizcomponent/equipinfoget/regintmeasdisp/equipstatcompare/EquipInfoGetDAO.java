package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.equipstatcompare;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.ReSbtCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.equipstatcompare.EquipInfoGetRsltBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 設備・号器情報取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/08 伊藤正顕 CWK2-0092PT2 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 * @author 2006/06/08 伊藤正顕 CWK2-0092PT2 故障改修
 */
public class EquipInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "設備・号器情報取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
                    "EquipInfoGetDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(EquipInfoGetDAO.class);

    /**
     * SQL（パターン１－１）です。
     */
    private static final String SQL_11 = "SELECT "
        + HINT
        + " A2.A_CENTER_DIV_ID SOT_ID"
        + ", '1' MOT_STB_UM"
        + ", '1' SAK_STB_UM"
        + ", NULL SOT_GUN"
        + ", NULL SOT_GUN_NM"
        + ", A2.A_FLOOR_CD FLOOR_CD"
        + ", NVL(STFOOR.A_FLOOR_NM, '？？？？？') FLOOR_NM"
        + ", A2.A_CENTER_DIV_C_NM SOT_NM1"
        //CWK2-0092PT2 修正開始
        //+ ", A2.A_CENTER_DIV_K_NM SOT_NM2"
        + ", NVL(A2.A_CENTER_DIV_K_NM, '－') SOT_NM2"
        //CWK2-0092PT2 修正終了
        + ", A2.A_KIKI_CD KIKI_CD"
        + ", A2.A_GOKI GOKI"
        + ", A2.A_SISNKAI_CD SISNKAI_CD"
        + ", NVL(SISNKAI.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') SISNKAI_NM"
        + ", A2.A_SISNJGSH_CD SISNJGSH_CD"
        + ", NVL(SISNJGSH.A_SISNJGSH_NM, '？？？？？？？？？？？？？？？？？？？？') SISNJGSH_NM"
        + ", NULL STB_IF_SBT"
        + " FROM E_CENTER_DIV A1"
        + ", E_CENTER_DIV A2"
        + ", E_STFOOR STFOOR"
        + ", E_SISNKAI SISNKAI"
        + ", E_SISNJGSH SISNJGSH"
        + " WHERE A1.A_BILL_ID = ?"
        + " AND A1.A_YUKO_FROM_DT <= ?"
        + " AND A1.A_YUKO_END_DT > ?"
        + " AND A2.A_BILL_ID = ?"
        + " AND A2.A_YUKO_FROM_DT <= ?"
        + " AND A2.A_YUKO_END_DT > ?"
        + " AND A2.A_CENTER_DIV_ID =A1.A_CENTER_DIV_ID"
        + " AND STFOOR.A_FLOOR_CD(+) = A2.A_FLOOR_CD"
        + " AND SISNKAI.A_SISNKAI_CD(+) = A2.A_SISNKAI_CD"
        + " AND SISNKAI.A_GENYOU_FLG(+) = ?"
        + " AND SISNJGSH.A_SISNJGSH_CD(+) = A2.A_SISNJGSH_CD"
        + " AND SISNJGSH.A_GENYOU_FLG(+) = ?"
        //CWK2-0092PT2 追加開始
        + " AND NOT EXISTS("
        + " SELECT A_KSOUCHI_RID FROM E_SOTI B1"
        + " WHERE B1.A_SOTI_ID = A1.A_CENTER_DIV_ID"
        + " AND B1.A_YUKO_FROM_DT <= ?"
        + " AND B1.A_YUKO_END_DT > ?"
        + " )"
        + " AND NOT EXISTS("
        + " SELECT A_KSOUCHI_RID FROM  E_SOTI B2"
        + " WHERE B2.A_SOTI_ID = A2.A_CENTER_DIV_ID"
        + " AND B2.A_YUKO_FROM_DT <= ?"
        + " AND B2.A_YUKO_END_DT > ?"
        + " )";
        //CWK2-0092PT2 追加終了

    /**
     * SQL（パターン１－２）です。
     */
    private static final String SQL_12 = "SELECT "
        + HINT
        + " A1.A_CENTER_DIV_ID SOT_ID"
        + ", '1' MOT_STB_UM"
        + ", '0' SAK_STB_UM"
        + ", NULL SOT_GUN"
        + ", NULL SOT_GUN_NM"
        + ", A1.A_FLOOR_CD FLOOR_CD"
        + ", NVL(STFOOR.A_FLOOR_NM, '？？？？？') FLOOR_NM"
        + ", A1.A_CENTER_DIV_C_NM SOT_NM1"
        //CWK2-0092PT2 修正開始
        //+ ", A1.A_CENTER_DIV_K_NM SOT_NM2"
        + ", NVL(A1.A_CENTER_DIV_K_NM, '－') SOT_NM2"
        //CWK2-0092PT2 修正終了
        + ", A1.A_KIKI_CD KIKI_CD"
        + ", A1.A_GOKI GOKI"
        + ", A1.A_SISNKAI_CD SISNKAI_CD"
        + ", NVL(SISNKAI.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') SISNKAI_NM"
        + ", A1.A_SISNJGSH_CD SISNJGSH_CD"
        + ", NVL(SISNJGSH.A_SISNJGSH_NM, '？？？？？？？？？？？？？？？？？？？？') SISNJGSH_NM"
        + ", NULL STB_IF_SBT"
        + " FROM E_CENTER_DIV A1"
        + ", E_STFOOR STFOOR"
        + ", E_SISNKAI SISNKAI"
        + ", E_SISNJGSH SISNJGSH"
        + " WHERE A1.A_BILL_ID = ?"
        + " AND A1.A_YUKO_FROM_DT <= ?"
        + " AND A1.A_YUKO_END_DT > ?"
        + " AND NOT EXISTS ("
        + " SELECT A_CENTER_DIV_RID"
        + " FROM E_CENTER_DIV A2"
        + " WHERE A2.A_BILL_ID = ?"
        + " AND A2.A_YUKO_FROM_DT <= ?"
        + " AND A2.A_YUKO_END_DT > ?"
        + " AND A2.A_CENTER_DIV_ID = A1.A_CENTER_DIV_ID )"
        + " AND STFOOR.A_FLOOR_CD(+) = A1.A_FLOOR_CD"
        + " AND SISNKAI.A_SISNKAI_CD(+) = A1.A_SISNKAI_CD"
        + " AND SISNKAI.A_GENYOU_FLG(+) = ?"
        + " AND SISNJGSH.A_SISNJGSH_CD(+) = A1.A_SISNJGSH_CD"
        + " AND SISNJGSH.A_GENYOU_FLG(+) = ?"
        //CWK2-0092PT2 追加開始
        + " AND NOT EXISTS("
        + " SELECT A_KSOUCHI_RID FROM E_SOTI B1"
        + " WHERE B1.A_SOTI_ID = A1.A_CENTER_DIV_ID"
        + " AND B1.A_YUKO_FROM_DT <= ?"
        + " AND B1.A_YUKO_END_DT > ?"
        + " )";
        //CWK2-0092PT2 追加終了

    /**
     * SQL（パターン１－３）です。
     */
    private static final String SQL_13 = "SELECT "
        + HINT
        + " A2.A_CENTER_DIV_ID SOT_ID"
        + ", '0' MOT_STB_UM"
        + ", '1' SAK_STB_UM"
        + ", NULL SOT_GUN"
        + ", NULL SOT_GUN_NM"
        + ", A2.A_FLOOR_CD FLOOR_CD"
        + ", NVL(STFOOR.A_FLOOR_NM, '？？？？？') FLOOR_NM"
        + ", A2.A_CENTER_DIV_C_NM SOT_NM1"
        //CWK2-0092PT2 修正開始
        //+ ", A2.A_CENTER_DIV_K_NM SOT_NM2"
        + ", NVL(A2.A_CENTER_DIV_K_NM, '－') SOT_NM2"
        //CWK2-0092PT2 修正終了
        + ", A2.A_KIKI_CD KIKI_CD"
        + ", A2.A_GOKI GOKI"
        + ", A2.A_SISNKAI_CD SISNKAI_CD"
        + ", NVL(SISNKAI.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') SISNKAI_NM"
        + ", A2.A_SISNJGSH_CD SISNJGSH_CD"
        + ", NVL(SISNJGSH.A_SISNJGSH_NM, '？？？？？？？？？？？？？？？？？？？？') SISNJGSH_NM"
        + ", NULL STB_IF_SBT"
        + " FROM E_CENTER_DIV A2"
        + ", E_STFOOR STFOOR"
        + ", E_SISNKAI SISNKAI"
        + ", E_SISNJGSH SISNJGSH"
        + " WHERE NOT EXISTS ("
        + " SELECT A_CENTER_DIV_RID"
        + " FROM E_CENTER_DIV A1"
        + " WHERE A1.A_BILL_ID = ?"
        + " AND A1.A_YUKO_FROM_DT <= ?"
        + " AND A1.A_YUKO_END_DT > ?"
        + " AND A1.A_CENTER_DIV_ID = A2.A_CENTER_DIV_ID )"
        + " AND A2.A_BILL_ID = ?"
        + " AND A2.A_YUKO_FROM_DT <= ?"
        + " AND A2.A_YUKO_END_DT > ?"
        + " AND STFOOR.A_FLOOR_CD(+) = A2.A_FLOOR_CD"
        + " AND SISNKAI.A_SISNKAI_CD(+) = A2.A_SISNKAI_CD"
        + " AND SISNKAI.A_GENYOU_FLG(+) = ?"
        + " AND SISNJGSH.A_SISNJGSH_CD(+) = A2.A_SISNJGSH_CD"
        + " AND SISNJGSH.A_GENYOU_FLG(+) = ?"
        //CWK2-0092PT2 追加開始
        + " AND NOT EXISTS("
        + " SELECT A_KSOUCHI_RID FROM E_SOTI B2"
        + " WHERE B2.A_SOTI_ID = A2.A_CENTER_DIV_ID"
        + " AND B2.A_YUKO_FROM_DT <= ?"
        + " AND B2.A_YUKO_END_DT > ?"
        + " )";
        //CWK2-0092PT2 追加終了

    /**
     * SQL（パターン２－１）です。
     */
    private static final String SQL_21 = "SELECT "
        + HINT
        + " A2.A_XFER_ID SOT_ID"
        + ", '1' MOT_STB_UM"
        + ", '1' SAK_STB_UM"
        + ", NULL SOT_GUN"
        + ", NULL SOT_GUN_NM"
        + ", A2.A_FLOOR_CD FLOOR_CD"
        + ", NVL(STFOOR.A_FLOOR_NM, '？？？？？') FLOOR_NM"
        + ", A2.A_XFER_CNM SOT_NM1"
        + ", NVL(A2.A_XFER_KNM, '－') SOT_NM2"
        + ", A2.A_KIKI_CD KIKI_CD"
        + ", A2.A_GOKI GOKI"
        + ", A2.A_SISNKAI_CD SISNKAI_CD"
        + ", NVL(SISNKAI.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') SISNKAI_NM"
        + ", A2.A_SISNJGSH_CD SISNJGSH_CD"
        + ", NVL(SISNJGSH.A_SISNJGSH_NM, '？？？？？？？？？？？？？？？？？？？？') SISNJGSH_NM"
        + ", NULL STB_IF_SBT"
        + " FROM E_XFER A1"
        + ", E_XFER A2"
        + ", E_STFOOR STFOOR"
        + ", E_SISNKAI SISNKAI"
        + ", E_SISNJGSH SISNJGSH"
        + " WHERE A1.A_BILL_ID = ?"
        + " AND A1.A_YUKO_FROM_DT <= ?"
        + " AND A1.A_YUKO_END_DT > ?"
        + " AND A1.A_RESBT_CD <> ?"
        + " AND A2.A_BILL_ID = ?"
        + " AND A2.A_YUKO_FROM_DT <= ?"
        + " AND A2.A_YUKO_END_DT > ?"
        + " AND A2.A_XFER_ID =A1.A_XFER_ID"
        + " AND STFOOR.A_FLOOR_CD(+) = A2.A_FLOOR_CD"
        + " AND SISNKAI.A_SISNKAI_CD(+) = A2.A_SISNKAI_CD"
        + " AND SISNKAI.A_GENYOU_FLG(+) = ?"
        + " AND SISNJGSH.A_SISNJGSH_CD(+) = A2.A_SISNJGSH_CD"
        + " AND SISNJGSH.A_GENYOU_FLG(+) = ?"
        //CWK2-0092PT2 追加開始
        + " AND NOT EXISTS("
        + " SELECT A_KSOUCHI_RID FROM E_SOTI B1"
        + " WHERE B1.A_SOTI_ID = A1.A_XFER_ID"
        + " AND B1.A_YUKO_FROM_DT <= ?"
        + " AND B1.A_YUKO_END_DT > ?"
        + " )"
        + " AND NOT EXISTS("
        + " SELECT A_KSOUCHI_RID FROM E_SOTI B2"
        + " WHERE B2.A_SOTI_ID = A2.A_XFER_ID"
        + " AND B2.A_YUKO_FROM_DT <= ?"
        + " AND B2.A_YUKO_END_DT > ?"
        + " )";
        //CWK2-0092PT2 追加終了

    /**
     * SQL（パターン２－２）です。
     */
    private static final String SQL_22 = "SELECT "
        + HINT
        + " A1.A_XFER_ID SOT_ID"
        + ", '1' MOT_STB_UM"
        + ", '0' SAK_STB_UM"
        + ", NULL SOT_GUN"
        + ", NULL SOT_GUN_NM"
        + ", A1.A_FLOOR_CD FLOOR_CD"
        + ", NVL(STFOOR.A_FLOOR_NM, '？？？？？') FLOOR_NM"
        + ", A1.A_XFER_CNM SOT_NM1"
        + ", NVL(A1.A_XFER_KNM, '－') SOT_NM2"
        + ", A1.A_KIKI_CD KIKI_CD"
        + ", A1.A_GOKI GOKI"
        + ", A1.A_SISNKAI_CD SISNKAI_CD"
        + ", NVL(SISNKAI.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') SISNKAI_NM"
        + ", A1.A_SISNJGSH_CD SISNJGSH_CD"
        + ", NVL(SISNJGSH.A_SISNJGSH_NM, '？？？？？？？？？？？？？？？？？？？？') SISNJGSH_NM"
        + ", NULL STB_IF_SBT"
        + " FROM E_XFER A1"
        + ", E_STFOOR STFOOR"
        + ", E_SISNKAI SISNKAI"
        + ", E_SISNJGSH SISNJGSH"
        + " WHERE A1.A_BILL_ID = ?"
        + " AND A1.A_YUKO_FROM_DT <= ?"
        + " AND A1.A_YUKO_END_DT > ?"
        + " AND A1.A_RESBT_CD <> ?"
        + " AND NOT EXISTS ("
        + " SELECT A_XFER_RID"
        + " FROM E_XFER A2"
        + " WHERE A2.A_BILL_ID = ?"
        + " AND A2.A_YUKO_FROM_DT <= ?"
        + " AND A2.A_YUKO_END_DT > ?"
        + " AND A2.A_XFER_ID = A1.A_XFER_ID )"
        + " AND STFOOR.A_FLOOR_CD(+) = A1.A_FLOOR_CD"
        + " AND SISNKAI.A_SISNKAI_CD(+) = A1.A_SISNKAI_CD"
        + " AND SISNKAI.A_GENYOU_FLG(+) = ?"
        + " AND SISNJGSH.A_SISNJGSH_CD(+) = A1.A_SISNJGSH_CD"
        + " AND SISNJGSH.A_GENYOU_FLG(+) = ?"
        //CWK2-0092PT2 追加開始
        + " AND NOT EXISTS("
        + " SELECT A_KSOUCHI_RID FROM E_SOTI B1"
        + " WHERE B1.A_SOTI_ID = A1.A_XFER_ID"
        + " AND B1.A_YUKO_FROM_DT <= ?"
        + " AND B1.A_YUKO_END_DT > ?"
        + " )";
        //CWK2-0092PT2 追加終了

    /**
     * SQL（パターン２－３）です。
     */
    private static final String SQL_23 = "SELECT "
        + HINT
        + " A2.A_XFER_ID SOT_ID"
        + ", '0' MOT_STB_UM"
        + ", '1' SAK_STB_UM"
        + ", NULL SOT_GUN"
        + ", NULL SOT_GUN_NM"
        + ", A2.A_FLOOR_CD FLOOR_CD"
        + ", NVL(STFOOR.A_FLOOR_NM, '？？？？？') FLOOR_NM"
        + ", A2.A_XFER_CNM SOT_NM1"
        + ", NVL(A2.A_XFER_KNM, '－') SOT_NM2"
        + ", A2.A_KIKI_CD KIKI_CD"
        + ", A2.A_GOKI GOKI"
        + ", A2.A_SISNKAI_CD SISNKAI_CD"
        + ", NVL(SISNKAI.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') SISNKAI_NM"
        + ", A2.A_SISNJGSH_CD SISNJGSH_CD"
        + ", NVL(SISNJGSH.A_SISNJGSH_NM, '？？？？？？？？？？？？？？？？？？？？') SISNJGSH_NM"
        + ", NULL STB_IF_SBT"
        + " FROM E_XFER A2"
        + ", E_STFOOR STFOOR"
        + ", E_SISNKAI SISNKAI"
        + ", E_SISNJGSH SISNJGSH"
        + " WHERE NOT EXISTS ("
        + " SELECT A_XFER_RID"
        + " FROM E_XFER A1"
        + " WHERE A1.A_BILL_ID = ?"
        + " AND A1.A_YUKO_FROM_DT <= ?"
        + " AND A1.A_YUKO_END_DT > ?"
        + " AND A1.A_XFER_ID = A2.A_XFER_ID )"
        + " AND A2.A_BILL_ID = ?"
        + " AND A2.A_YUKO_FROM_DT <= ?"
        + " AND A2.A_YUKO_END_DT > ?"
        + " AND A2.A_RESBT_CD <> ?"
        + " AND STFOOR.A_FLOOR_CD(+) = A2.A_FLOOR_CD"
        + " AND SISNKAI.A_SISNKAI_CD(+) = A2.A_SISNKAI_CD"
        + " AND SISNKAI.A_GENYOU_FLG(+) = ?"
        + " AND SISNJGSH.A_SISNJGSH_CD(+) = A2.A_SISNJGSH_CD"
        + " AND SISNJGSH.A_GENYOU_FLG(+) = ?"
        //CWK2-0092PT2 追加開始
        + " AND NOT EXISTS("
        + " SELECT A_KSOUCHI_RID FROM E_SOTI B2"
        + " WHERE B2.A_SOTI_ID = A2.A_XFER_ID"
        + " AND B2.A_YUKO_FROM_DT <= ?"
        + " AND B2.A_YUKO_END_DT > ?"
        + " )";
        //CWK2-0092PT2 追加終了

    /**
     * SQL（パターン３－１）です。
     */
    private static final String SQL_31 = "SELECT "
        + HINT
        + " A2.A_XFERUNIT_ID SOT_ID"
        + ", '1' MOT_STB_UM"
        + ", '1' SAK_STB_UM"
        + ", NULL SOT_GUN"
        + ", NULL SOT_GUN_NM"
        + ", A2.A_FLOOR_CD FLOOR_CD"
        + ", NVL(STFOOR.A_FLOOR_NM, '？？？？？') FLOOR_NM"
        + ", A2.A_XFERUNIT_CNM SOT_NM1"
        + ", NVL(A2.A_XFERUNIT_KNM, '－') SOT_NM2"
        + ", A2.A_KIKI_CD KIKI_CD"
        + ", A2.A_GOKI GOKI"
        + ", A2.A_SISNKAI_CD SISNKAI_CD"
        + ", NVL(SISNKAI.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') SISNKAI_NM"
        + ", A2.A_SISNJGSH_CD SISNJGSH_CD"
        + ", NVL(SISNJGSH.A_SISNJGSH_NM, '？？？？？？？？？？？？？？？？？？？？') SISNJGSH_NM"
        + ", NULL STB_IF_SBT"
        + " FROM E_XFERUNIT A1"
        + ", E_XFERUNIT A2"
        + ", E_STFOOR STFOOR"
        + ", E_SISNKAI SISNKAI"
        + ", E_SISNJGSH SISNJGSH"
        + " WHERE A1.A_BILL_ID = ?"
        + " AND A1.A_YUKO_FROM_DT <= ?"
        + " AND A1.A_YUKO_END_DT > ?"
        + " AND A2.A_BILL_ID = ?"
        + " AND A2.A_YUKO_FROM_DT <= ?"
        + " AND A2.A_YUKO_END_DT > ?"
        + " AND A2.A_XFERUNIT_ID =A1.A_XFERUNIT_ID"
        + " AND STFOOR.A_FLOOR_CD(+) = A2.A_FLOOR_CD"
        + " AND SISNKAI.A_SISNKAI_CD(+) = A2.A_SISNKAI_CD"
        + " AND SISNKAI.A_GENYOU_FLG(+) = ?"
        + " AND SISNJGSH.A_SISNJGSH_CD(+) = A2.A_SISNJGSH_CD"
        + " AND SISNJGSH.A_GENYOU_FLG(+) = ?";

    /**
     * SQL（パターン３－２）です。
     */
    private static final String SQL_32 = "SELECT "
        + HINT
        + " A1.A_XFERUNIT_ID SOT_ID"
        + ", '1' MOT_STB_UM"
        + ", '0' SAK_STB_UM"
        + ", NULL SOT_GUN"
        + ", NULL SOT_GUN_NM"
        + ", A1.A_FLOOR_CD FLOOR_CD"
        + ", NVL(STFOOR.A_FLOOR_NM, '？？？？？') FLOOR_NM"
        + ", A1.A_XFERUNIT_CNM SOT_NM1"
        + ", NVL(A1.A_XFERUNIT_KNM, '－') SOT_NM2"
        + ", A1.A_KIKI_CD KIKI_CD"
        + ", A1.A_GOKI GOKI"
        + ", A1.A_SISNKAI_CD SISNKAI_CD"
        + ", NVL(SISNKAI.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') SISNKAI_NM"
        + ", A1.A_SISNJGSH_CD SISNJGSH_CD"
        + ", NVL(SISNJGSH.A_SISNJGSH_NM, '？？？？？？？？？？？？？？？？？？？？') SISNJGSH_NM"
        + ", NULL STB_IF_SBT"
        + " FROM E_XFERUNIT A1"
        + ", E_STFOOR STFOOR"
        + ", E_SISNKAI SISNKAI"
        + ", E_SISNJGSH SISNJGSH"
        + " WHERE A1.A_BILL_ID = ?"
        + " AND A1.A_YUKO_FROM_DT <= ?"
        + " AND A1.A_YUKO_END_DT > ?"
        + " AND NOT EXISTS ("
        + " SELECT A_XFERUNIT_RID"
        + " FROM E_XFERUNIT A2"
        + " WHERE A2.A_BILL_ID = ?"
        + " AND A2.A_YUKO_FROM_DT <= ?"
        + " AND A2.A_YUKO_END_DT > ?"
        + " AND A2.A_XFERUNIT_ID = A1.A_XFERUNIT_ID )"
        + " AND STFOOR.A_FLOOR_CD(+) = A1.A_FLOOR_CD"
        + " AND SISNKAI.A_SISNKAI_CD(+) = A1.A_SISNKAI_CD"
        + " AND SISNKAI.A_GENYOU_FLG(+) = ?"
        + " AND SISNJGSH.A_SISNJGSH_CD(+) = A1.A_SISNJGSH_CD"
        + " AND SISNJGSH.A_GENYOU_FLG(+) = ?";

    /**
     * SQL（パターン３－３）です。
     */
    private static final String SQL_33 = "SELECT "
        + HINT
        + " A2.A_XFERUNIT_ID SOT_ID"
        + ", '0' MOT_STB_UM"
        + ", '1' SAK_STB_UM"
        + ", NULL SOT_GUN"
        + ", NULL SOT_GUN_NM"
        + ", A2.A_FLOOR_CD FLOOR_CD"
        + ", NVL(STFOOR.A_FLOOR_NM, '？？？？？') FLOOR_NM"
        + ", A2.A_XFERUNIT_CNM SOT_NM1"
        + ", NVL(A2.A_XFERUNIT_KNM, '－') SOT_NM2"
        + ", A2.A_KIKI_CD KIKI_CD"
        + ", A2.A_GOKI GOKI"
        + ", A2.A_SISNKAI_CD SISNKAI_CD"
        + ", NVL(SISNKAI.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') SISNKAI_NM"
        + ", A2.A_SISNJGSH_CD SISNJGSH_CD"
        + ", NVL(SISNJGSH.A_SISNJGSH_NM, '？？？？？？？？？？？？？？？？？？？？') SISNJGSH_NM"
        + ", NULL STB_IF_SBT"
        + " FROM E_XFERUNIT A2"
        + ", E_STFOOR STFOOR"
        + ", E_SISNKAI SISNKAI"
        + ", E_SISNJGSH SISNJGSH"
        + " WHERE NOT EXISTS ("
        + " SELECT A_XFERUNIT_RID"
        + " FROM E_XFERUNIT A1"
        + " WHERE A1.A_BILL_ID = ?"
        + " AND A1.A_YUKO_FROM_DT <= ?"
        + " AND A1.A_YUKO_END_DT > ?"
        + " AND A1.A_XFERUNIT_ID = A2.A_XFERUNIT_ID )"
        + " AND A2.A_BILL_ID = ?"
        + " AND A2.A_YUKO_FROM_DT <= ?"
        + " AND A2.A_YUKO_END_DT > ?"
        + " AND STFOOR.A_FLOOR_CD(+) = A2.A_FLOOR_CD"
        + " AND SISNKAI.A_SISNKAI_CD(+) = A2.A_SISNKAI_CD"
        + " AND SISNKAI.A_GENYOU_FLG(+) = ?"
        + " AND SISNJGSH.A_SISNJGSH_CD(+) = A2.A_SISNJGSH_CD"
        + " AND SISNJGSH.A_GENYOU_FLG(+) = ?";

    /**
     * SQL（パターン４－１）です。
     */
    private static final String SQL_41 = "SELECT "
        + HINT
        + " A2.A_SOTI_ID SOT_ID"
        + ", '1' MOT_STB_UM"
        + ", '1' SAK_STB_UM"
        + ", A2.A_SOTIGN_CD SOT_GUN"
        + ", NVL(SOTIGN.A_SOTIGN_NM, '？？？？？？？？？？？？') SOT_GUN_NM"
        + ", A2.A_FLOOR_CD FLOOR_CD"
        + ", NVL(STFOOR.A_FLOOR_NM, '？？？？？') FLOOR_NM"
        + ", A2.A_SOT_NM1 SOT_NM1"
        + ", NVL(A2.A_SOT_NM2, '－') SOT_NM2"
        + ", A2.A_KIKI_CD KIKI_CD"
        + ", A2.A_GOKI GOKI"
        + ", A2.A_SISNKAI_CD SISNKAI_CD"
        + ", NVL(SISNKAI.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') SISNKAI_NM"
        + ", A2.A_SISNJGSH_CD SISNJGSH_CD"
        + ", NVL(SISNJGSH.A_SISNJGSH_NM, '？？？？？？？？？？？？？？？？？？？？') SISNJGSH_NM"
        + ", A2.A_SOTI_IF_CD STB_IF_SBT"
        + " FROM E_SOTI A1"
        + ", E_SOTI A2"
        + ", E_SOTIGN SOTIGN"
        + ", E_STFOOR STFOOR"
        + ", E_SISNKAI SISNKAI"
        + ", E_SISNJGSH SISNJGSH"
        + " WHERE A1.A_BILL_ID = ?"
        + " AND A1.A_YUKO_FROM_DT <= ?"
        + " AND A1.A_YUKO_END_DT > ?"
        + " AND A2.A_BILL_ID = ?"
        + " AND A2.A_YUKO_FROM_DT <= ?"
        + " AND A2.A_YUKO_END_DT > ?"
        + " AND A2.A_SOTI_ID =A1.A_SOTI_ID"
        + " AND SOTIGN.A_SOTIGN_CD(+) = A2.A_SOTIGN_CD"
        + " AND STFOOR.A_FLOOR_CD(+) = A2.A_FLOOR_CD"
        + " AND SISNKAI.A_SISNKAI_CD(+) = A2.A_SISNKAI_CD"
        + " AND SISNKAI.A_GENYOU_FLG(+) = ?"
        + " AND SISNJGSH.A_SISNJGSH_CD(+) = A2.A_SISNJGSH_CD"
        + " AND SISNJGSH.A_GENYOU_FLG(+) = ?";

    /**
     * SQL（パターン４－２）です。
     */
    private static final String SQL_42 = "SELECT "
        + HINT
        + " A1.A_SOTI_ID SOT_ID"
        + ", '1' MOT_STB_UM"
        + ", '0' SAK_STB_UM"
        + ", A1.A_SOTIGN_CD SOT_GUN"
        + ", NVL(SOTIGN.A_SOTIGN_NM, '？？？？？？？？？？？？') SOT_GUN_NM"
        + ", A1.A_FLOOR_CD FLOOR_CD"
        + ", NVL(STFOOR.A_FLOOR_NM, '？？？？？') FLOOR_NM"
        + ", A1.A_SOT_NM1 SOT_NM1"
        + ", NVL(A1.A_SOT_NM2, '－') SOT_NM2"
        + ", A1.A_KIKI_CD KIKI_CD"
        + ", A1.A_GOKI GOKI"
        + ", A1.A_SISNKAI_CD SISNKAI_CD"
        + ", NVL(SISNKAI.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') SISNKAI_NM"
        + ", A1.A_SISNJGSH_CD SISNJGSH_CD"
        + ", NVL(SISNJGSH.A_SISNJGSH_NM, '？？？？？？？？？？？？？？？？？？？？') SISNJGSH_NM"
        + ", A1.A_SOTI_IF_CD STB_IF_SBT"
        + " FROM E_SOTI A1"
        + ", E_SOTIGN SOTIGN"
        + ", E_STFOOR STFOOR"
        + ", E_SISNKAI SISNKAI"
        + ", E_SISNJGSH SISNJGSH"
        + " WHERE A1.A_BILL_ID = ?"
        + " AND A1.A_YUKO_FROM_DT <= ?"
        + " AND A1.A_YUKO_END_DT > ?"
        + " AND NOT EXISTS ("
        + " SELECT A_KSOUCHI_RID"
        + " FROM E_SOTI A2"
        + " WHERE A2.A_BILL_ID = ?"
        + " AND A2.A_YUKO_FROM_DT <= ?"
        + " AND A2.A_YUKO_END_DT > ?"
        + " AND A2.A_SOTI_ID = A1.A_SOTI_ID )"
        + " AND SOTIGN.A_SOTIGN_CD(+) = A1.A_SOTIGN_CD"
        + " AND STFOOR.A_FLOOR_CD(+) = A1.A_FLOOR_CD"
        + " AND SISNKAI.A_SISNKAI_CD(+) = A1.A_SISNKAI_CD"
        + " AND SISNKAI.A_GENYOU_FLG(+) = ?"
        + " AND SISNJGSH.A_SISNJGSH_CD(+) = A1.A_SISNJGSH_CD"
        + " AND SISNJGSH.A_GENYOU_FLG(+) = ?";

    /**
     * SQL（パターン４－３）です。
     */
    private static final String SQL_43 = "SELECT "
        + HINT
        + " A2.A_SOTI_ID SOT_ID"
        + ", '0' MOT_STB_UM"
        + ", '1' SAK_STB_UM"
        + ", A2.A_SOTIGN_CD SOT_GUN"
        + ", NVL(SOTIGN.A_SOTIGN_NM, '？？？？？？？？？？？？') SOT_GUN_NM"
        + ", A2.A_FLOOR_CD FLOOR_CD"
        + ", NVL(STFOOR.A_FLOOR_NM, '？？？？？') FLOOR_NM"
        + ", A2.A_SOT_NM1 SOT_NM1"
        + ", NVL(A2.A_SOT_NM2, '－') SOT_NM2"
        + ", A2.A_KIKI_CD KIKI_CD"
        + ", A2.A_GOKI GOKI"
        + ", A2.A_SISNKAI_CD SISNKAI_CD"
        + ", NVL(SISNKAI.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') SISNKAI_NM"
        + ", A2.A_SISNJGSH_CD SISNJGSH_CD"
        + ", NVL(SISNJGSH.A_SISNJGSH_NM, '？？？？？？？？？？？？？？？？？？？？') SISNJGSH_NM"
        + ", A2.A_SOTI_IF_CD STB_IF_SBT"
        + " FROM E_SOTI A2"
        + ", E_SOTIGN SOTIGN"
        + ", E_STFOOR STFOOR"
        + ", E_SISNKAI SISNKAI"
        + ", E_SISNJGSH SISNJGSH"
        + " WHERE NOT EXISTS ("
        + " SELECT A_KSOUCHI_RID"
        + " FROM E_SOTI A1"
        + " WHERE A1.A_BILL_ID = ?"
        + " AND A1.A_YUKO_FROM_DT <= ?"
        + " AND A1.A_YUKO_END_DT > ?"
        + " AND A1.A_SOTI_ID = A2.A_SOTI_ID )"
        + " AND A2.A_BILL_ID = ?"
        + " AND A2.A_YUKO_FROM_DT <= ?"
        + " AND A2.A_YUKO_END_DT > ?"
        + " AND SOTIGN.A_SOTIGN_CD(+) = A2.A_SOTIGN_CD"
        + " AND STFOOR.A_FLOOR_CD(+) = A2.A_FLOOR_CD"
        + " AND SISNKAI.A_SISNKAI_CD(+) = A2.A_SISNKAI_CD"
        + " AND SISNKAI.A_GENYOU_FLG(+) = ?"
        + " AND SISNJGSH.A_SISNJGSH_CD(+) = A2.A_SISNJGSH_CD"
        + " AND SISNJGSH.A_GENYOU_FLG(+) = ?";

    /**
     * SQL（パターン５－１）です。
     */
    private static final String SQL_51 = "SELECT "
        + HINT
        + " A2.A_KANNIRE_ID SOT_ID"
        + ", '1' MOT_STB_UM"
        + ", '1' SAK_STB_UM"
        + ", NULL SOT_GUN"
        + ", NULL SOT_GUN_NM"
        + ", A2.A_FLOOR_CD FLOOR_CD"
        + ", NVL(STFOOR.A_FLOOR_NM, '？？？？？') FLOOR_NM"
        + ", A2.A_KANNIRE_CNM SOT_NM1"
        + ", NVL(A2.A_KANNIRE_KNM, '－') SOT_NM2"
        + ", A2.A_KIKI_CD KIKI_CD"
        + ", A2.A_GOKI GOKI"
        + ", A2.A_SISNKAI_CD SISNKAI_CD"
        + ", NVL(SISNKAI.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') SISNKAI_NM"
        + ", A2.A_SISNJGSH_CD SISNJGSH_CD"
        + ", NVL(SISNJGSH.A_SISNJGSH_NM, '？？？？？？？？？？？？？？？？？？？？') SISNJGSH_NM"
        + ", NULL STB_IF_SBT"
        + " FROM E_KANNIRE A1"
        + ", E_KANNIRE A2"
        + ", E_STFOOR STFOOR"
        + ", E_SISNKAI SISNKAI"
        + ", E_SISNJGSH SISNJGSH"
        + " WHERE A1.A_BILL_ID = ?"
        + " AND A1.A_YUKO_FROM_DT <= ?"
        + " AND A1.A_YUKO_END_DT > ?"
        + " AND A2.A_BILL_ID = ?"
        + " AND A2.A_YUKO_FROM_DT <= ?"
        + " AND A2.A_YUKO_END_DT > ?"
        + " AND A2.A_KANNIRE_ID =A1.A_KANNIRE_ID"
        + " AND STFOOR.A_FLOOR_CD(+) = A2.A_FLOOR_CD"
        + " AND SISNKAI.A_SISNKAI_CD(+) = A2.A_SISNKAI_CD"
        + " AND SISNKAI.A_GENYOU_FLG(+) = ?"
        + " AND SISNJGSH.A_SISNJGSH_CD(+) = A2.A_SISNJGSH_CD"
        + " AND SISNJGSH.A_GENYOU_FLG(+) = ?";

    /**
     * SQL（パターン５－２）です。
     */
    private static final String SQL_52 = "SELECT "
        + HINT
        + " A1.A_KANNIRE_ID SOT_ID"
        + ", '1' MOT_STB_UM"
        + ", '0' SAK_STB_UM"
        + ", NULL SOT_GUN"
        + ", NULL SOT_GUN_NM"
        + ", A1.A_FLOOR_CD FLOOR_CD"
        + ", NVL(STFOOR.A_FLOOR_NM, '？？？？？') FLOOR_NM"
        + ", A1.A_KANNIRE_CNM SOT_NM1"
        + ", NVL(A1.A_KANNIRE_KNM, '－') SOT_NM2"
        + ", A1.A_KIKI_CD KIKI_CD"
        + ", A1.A_GOKI GOKI"
        + ", A1.A_SISNKAI_CD SISNKAI_CD"
        + ", NVL(SISNKAI.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') SISNKAI_NM"
        + ", A1.A_SISNJGSH_CD SISNJGSH_CD"
        + ", NVL(SISNJGSH.A_SISNJGSH_NM, '？？？？？？？？？？？？？？？？？？？？') SISNJGSH_NM"
        + ", NULL STB_IF_SBT"
        + " FROM E_KANNIRE A1"
        + ", E_STFOOR STFOOR"
        + ", E_SISNKAI SISNKAI"
        + ", E_SISNJGSH SISNJGSH"
        + " WHERE A1.A_BILL_ID = ?"
        + " AND A1.A_YUKO_FROM_DT <= ?"
        + " AND A1.A_YUKO_END_DT > ?"
        + " AND NOT EXISTS ("
        + " SELECT A_KANNIRE_RID"
        + " FROM E_KANNIRE A2"
        + " WHERE A2.A_BILL_ID = ?"
        + " AND A2.A_YUKO_FROM_DT <= ?"
        + " AND A2.A_YUKO_END_DT > ?"
        + " AND A2.A_KANNIRE_ID = A1.A_KANNIRE_ID )"
        + " AND STFOOR.A_FLOOR_CD(+) = A1.A_FLOOR_CD"
        + " AND SISNKAI.A_SISNKAI_CD(+) = A1.A_SISNKAI_CD"
        + " AND SISNKAI.A_GENYOU_FLG(+) = ?"
        + " AND SISNJGSH.A_SISNJGSH_CD(+) = A1.A_SISNJGSH_CD"
        + " AND SISNJGSH.A_GENYOU_FLG(+) = ?";

    /**
     * SQL（パターン５－３）です。
     */
    private static final String SQL_53 = "SELECT "
        + HINT
        + " A2.A_KANNIRE_ID SOT_ID"
        + ", '0' MOT_STB_UM"
        + ", '1' SAK_STB_UM"
        + ", NULL SOT_GUN"
        + ", NULL SOT_GUN_NM"
        + ", A2.A_FLOOR_CD FLOOR_CD"
        + ", NVL(STFOOR.A_FLOOR_NM, '？？？？？') FLOOR_NM"
        + ", A2.A_KANNIRE_CNM SOT_NM1"
        + ", NVL(A2.A_KANNIRE_KNM, '－') SOT_NM2"
        + ", A2.A_KIKI_CD KIKI_CD"
        + ", A2.A_GOKI GOKI"
        + ", A2.A_SISNKAI_CD SISNKAI_CD"
        + ", NVL(SISNKAI.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') SISNKAI_NM"
        + ", A2.A_SISNJGSH_CD SISNJGSH_CD"
        + ", NVL(SISNJGSH.A_SISNJGSH_NM, '？？？？？？？？？？？？？？？？？？？？') SISNJGSH_NM"
        + ", NULL STB_IF_SBT"
        + " FROM E_KANNIRE A2"
        + ", E_STFOOR STFOOR"
        + ", E_SISNKAI SISNKAI"
        + ", E_SISNJGSH SISNJGSH"
        + " WHERE NOT EXISTS ("
        + " SELECT A_KANNIRE_RID"
        + " FROM E_KANNIRE A1"
        + " WHERE A1.A_BILL_ID = ?"
        + " AND A1.A_YUKO_FROM_DT <= ?"
        + " AND A1.A_YUKO_END_DT > ?"
        + " AND A1.A_KANNIRE_ID = A2.A_KANNIRE_ID )"
        + " AND A2.A_BILL_ID = ?"
        + " AND A2.A_YUKO_FROM_DT <= ?"
        + " AND A2.A_YUKO_END_DT > ?"
        + " AND STFOOR.A_FLOOR_CD(+) = A2.A_FLOOR_CD"
        + " AND SISNKAI.A_SISNKAI_CD(+) = A2.A_SISNKAI_CD"
        + " AND SISNKAI.A_GENYOU_FLG(+) = ?"
        + " AND SISNJGSH.A_SISNJGSH_CD(+) = A2.A_SISNJGSH_CD"
        + " AND SISNJGSH.A_GENYOU_FLG(+) = ?";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public EquipInfoGetDAO(String userId) {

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

        StringBuffer sb = new StringBuffer();

        sb.append(SQL_11);
        sb.append(" UNION ");
        sb.append(SQL_12);
        sb.append(" UNION ");
        sb.append(SQL_13);
        sb.append(" UNION ");
        sb.append(SQL_21);
        sb.append(" UNION ");
        sb.append(SQL_22);
        sb.append(" UNION ");
        sb.append(SQL_23);
        sb.append(" UNION ");
        sb.append(SQL_31);
        sb.append(" UNION ");
        sb.append(SQL_32);
        sb.append(" UNION ");
        sb.append(SQL_33);
        sb.append(" UNION ");
        sb.append(SQL_41);
        sb.append(" UNION ");
        sb.append(SQL_42);
        sb.append(" UNION ");
        sb.append(SQL_43);
        sb.append(" UNION ");
        sb.append(SQL_51);
        sb.append(" UNION ");
        sb.append(SQL_52);
        sb.append(" UNION ");
        sb.append(SQL_53);
        sb.append(" ORDER BY FLOOR_CD");
        sb.append(", KIKI_CD");
        sb.append(", GOKI");

        return sb.toString();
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

        EquipInfoGetReqBO paramBO = (EquipInfoGetReqBO) bo;
        int index = 0;

        // パターン1-1～5-3
        for (int i = 0; i < 15; i++) {
            ps.setString(++index, paramBO.getBillId());             // ビルID
            ps.setTimestamp(++index, paramBO.getKirokuMdt1());      // 記録日時１
            ps.setTimestamp(++index, paramBO.getKirokuMdt1());      // 記録日時１
            if (i == 3 || i == 4) {
                ps.setInt(++index, ReSbtCdConstants.TEMP_RE);       // RE種別CD
            }
            ps.setString(++index, paramBO.getBillId());             // ビルID
            ps.setTimestamp(++index, paramBO.getKirokuMdt2());      // 記録日時２
            ps.setTimestamp(++index, paramBO.getKirokuMdt2());      // 記録日時２
            if (i == 5) {
                ps.setInt(++index, ReSbtCdConstants.TEMP_RE);       // RE種別CD
            }
            ps.setInt(++index, GenyouFlgConstants.FLAG_ON);         // 現用フラグ：現用
            ps.setInt(++index, GenyouFlgConstants.FLAG_ON);         // 現用フラグ：現用
            //CWK2-0092PT2 追加開始
            if (i == 0 || i == 3) {
                ps.setTimestamp(++index, paramBO.getKirokuMdt1());  // 記録日時１
                ps.setTimestamp(++index, paramBO.getKirokuMdt1());  // 記録日時１
                ps.setTimestamp(++index, paramBO.getKirokuMdt2());  // 記録日時２
                ps.setTimestamp(++index, paramBO.getKirokuMdt2());  // 記録日時２
            }
            if (i == 1 || i == 4) {
                ps.setTimestamp(++index, paramBO.getKirokuMdt1());  // 記録日時１
                ps.setTimestamp(++index, paramBO.getKirokuMdt1());  // 記録日時１
            }
            if (i == 2 || i == 5) {
                ps.setTimestamp(++index, paramBO.getKirokuMdt2());  // 記録日時２
                ps.setTimestamp(++index, paramBO.getKirokuMdt2());  // 記録日時２
            }
            //CWK2-0092PT2 追加終了
        }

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

            EquipInfoGetRsltBO record = new EquipInfoGetRsltBO();
            ResultSetWrap wrap = new ResultSetWrap(rs);

            record.setSotiId(rs.getString("SOT_ID"));
            record.setMotoStbUm(wrap.getIntNull("MOT_STB_UM"));
            record.setSakiStbUm(wrap.getIntNull("SAK_STB_UM"));
            record.setSotignCd(wrap.getIntNull("SOT_GUN"));
            record.setSotignNm(rs.getString("SOT_GUN_NM"));
            record.setFloorCd(wrap.getIntNull("FLOOR_CD"));
            record.setFloorNm(rs.getString("FLOOR_NM"));
            record.setSotiCnm(rs.getString("SOT_NM1"));
            record.setSotiKnm(rs.getString("SOT_NM2"));
            record.setKikiCd(wrap.getLongNull("KIKI_CD"));
            record.setGoki(wrap.getIntNull("GOKI"));
            record.setSisnkaiCd(wrap.getIntNull("SISNKAI_CD"));
            record.setSisnkaiNm(rs.getString("SISNKAI_NM"));
            record.setSisnjgshCd(wrap.getIntNull("SISNJGSH_CD"));
            record.setSisnjgshNm(rs.getString("SISNJGSH_NM"));
            record.setSotiIfCd(wrap.getIntNull("STB_IF_SBT"));

            lst.add(record);
        }
        return lst;
    }
}

/*
 * $Log: EquipInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
