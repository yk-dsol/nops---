package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.equipstatcompare;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.equipstatcompare.AlarmSnapInfoGetRsltBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 警報スナップ情報取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/16 v2_2-15,28 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 * @author 2007/01/16 服部 俊平 v2_2-15,28 変更
 */
public class AlarmSnapInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmSnapInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "警報スナップ情報取得";

    //v2_2-15,28 変更開始
    ///**
    // * ヒント句です。
    // */
    //private static final String HINT = DBUtil.createSelHint("",
    //                "AlarmSnapInfoGetDAO");

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "AlarmSnapInfoGetDAO";

    /**
     * パターン１－１のヒント句です。
     */
    private static final String HINT_11 = DBUtil.createSelHint(
            "LEADING(A1) INDEX(A1 E_KEIHO_SNAP_P) INDEX(M1 E_KIKEISOKUR_N1) INDEX(S1 E_SETTEI_SBT_P) "
            + "INDEX(C11 E_MULTIPURP_CODE_N1) INDEX(C13 E_MULTIPURP_CODE_N1) INDEX(C14 E_MULTIPURP_CODE_N1) "
            + "INDEX(A2 E_KEIHO_SNAP_P) INDEX(M2 E_KIKEISOKUR_N1) INDEX(S2 E_SETTEI_SBT_P) "
            + "INDEX(C21 E_MULTIPURP_CODE_N1) INDEX(C23 E_MULTIPURP_CODE_N1) INDEX(C24 E_MULTIPURP_CODE_N1)"
            , CLASS_NAME);

    /**
     * パターン１－２のヒント句です。
     */
    private static final String HINT_12 = DBUtil.createSelHint(
            "LEADING(A1) INDEX(A1 E_KEIHO_SNAP_P) INDEX(S11 E_SETTEI_SBT_P) INDEX(S12 E_SETTEI_SBT_P) "
            + "INDEX(C11 E_MULTIPURP_CODE_N1) INDEX(T1 E_TIME_SIKI_P) INDEX(A2 E_KEIHO_SNAP_P) INDEX(S21 E_SETTEI_SBT_P) "
            + "INDEX(S22 E_SETTEI_SBT_P) INDEX(C21 E_MULTIPURP_CODE_N1) INDEX(T2 E_TIME_SIKI_P)"
            , CLASS_NAME);

    /**
     * パターン１－３のヒント句です。
     */
    private static final String HINT_13 = DBUtil.createSelHint(
            "LEADING(A1) INDEX(A1 E_KEIHO_SNAP_P) INDEX(C11 E_MULTIPURP_CODE_N1) "
            + "INDEX(A2 E_KEIHO_SNAP_P) INDEX(C21 E_MULTIPURP_CODE_N1)"
            , CLASS_NAME);

    /**
     * パターン２－１のヒント句です。
     */
    private static final String HINT_21 = DBUtil.createSelHint(
            "LEADING(A1) INDEX(A1 E_KEIHO_SNAP_P) INDEX(M1 E_KIKEISOKUR_N1) INDEX(S1 E_SETTEI_SBT_P) "
            + "INDEX(C11 E_MULTIPURP_CODE_N1) INDEX(C13 E_MULTIPURP_CODE_N1) INDEX(C14 E_MULTIPURP_CODE_N1)"
            , CLASS_NAME);

    /**
     * パターン２－２のヒント句です。
     */
    private static final String HINT_22 = DBUtil.createSelHint(
            "LEADING(A1) INDEX(A1 E_KEIHO_SNAP_P) INDEX(S11 E_SETTEI_SBT_P) INDEX(S12 E_SETTEI_SBT_P) "
            + "INDEX(C11 E_MULTIPURP_CODE_N1) INDEX(T1 E_TIME_SIKI_P)"
            , CLASS_NAME);

    /**
     * パターン２－３のヒント句です。
     */
    private static final String HINT_23 = DBUtil.createSelHint(
            "LEADING(A1) INDEX(A1 E_KEIHO_SNAP_P) INDEX(C11 E_MULTIPURP_CODE_N1) "
            , CLASS_NAME);

    /**
     * パターン３－１のヒント句です。
     */
    private static final String HINT_31 = DBUtil.createSelHint(
            "LEADING(A2) INDEX(A2 E_KEIHO_SNAP_P) INDEX(M2 E_KIKEISOKUR_N1) INDEX(S2 E_SETTEI_SBT_P) "
            + "INDEX(C21 E_MULTIPURP_CODE_N1) INDEX(C23 E_MULTIPURP_CODE_N1) INDEX(C24 E_MULTIPURP_CODE_N1)"
            , CLASS_NAME);

    /**
     * パターン３－２のヒント句です。
     */
    private static final String HINT_32 = DBUtil.createSelHint(
            "LEADING(A2) INDEX(A2 E_KEIHO_SNAP_P) INDEX(S21 E_SETTEI_SBT_P) INDEX(S22 E_SETTEI_SBT_P) "
            + "INDEX(C21 E_MULTIPURP_CODE_N1) INDEX(T2 E_TIME_SIKI_P)"
            , CLASS_NAME);

    /**
     * パターン３－３のヒント句です。
     */
    private static final String HINT_33 = DBUtil.createSelHint(
            "LEADING(A2) INDEX(A2 E_KEIHO_SNAP_P) INDEX(C21 E_MULTIPURP_CODE_N1)"
            , CLASS_NAME);
    
    /**
     * 副問合せ（比較元）のヒント句です。
     */
    private static final String HINT_A1 = "/*+ INDEX(A1 E_KEIHO_SNAP_P) */ ";
    
    /**
     * 副問合せ（比較先）のヒント句です。
     */
    private static final String HINT_A2 = "/*+ INDEX(A2 E_KEIHO_SNAP_P) */ ";
    //v2_2-15,28 変更終了

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(AlarmSnapInfoGetDAO.class);

    /**
     * SQL（パターン１－１：計測しきい値警報）です。
     */
    private static final String SQL_11 = "SELECT "
        //v2_2-15,28 変更行
        //+ HINT
        + HINT_11
        + " A1.A_SOTI_ID SOTI_ID"
        //v2_2-15 変更行
        //+ ", TO_CHAR(A1.A_KHATU_DT, 'YYYY/MM/DD HH24:MI') MOT_KHATU_DT"
        + ", TO_CHAR(A1.A_KHATU_DT, 'YYYY/MM/DD HH24:MI:SS') MOT_KHATU_DT"
        + ", A1.A_KEIHOU_CD MOT_KEIHOU_CD"
        + ", A1.A_KEIHOU_NM MOT_KEIHOU_NM"
        + ", A1.A_KEIHOUSBT_CD MOT_KEIHOUSBT_CD"
        + ", A1.A_KEIHOUSBT_NM MOT_KEIHOUSBT_NM"
        + ", A1.A_KEIHODT_SBT MOT_KEIHODT_SBT"
        + ", A1.A_KEIHO_SIBT_CD MOT_KEIHO_SIBT_CD"
        + ", A1.A_TAIOUBUNRUI_CD MOT_TAIOUBUNRUI_CD"
        + ", CASE"
        + " WHEN A1.A_TAIOUBUNRUI_CD IS NULL THEN NVL(A1.A_TAIOUBUNRUI_NM, '－')"
        + " ELSE NVL(A1.A_TAIOUBUNRUI_NM, '？？？？？？？？？？？？？？？')"
        + " END MOT_TAIOUBUNRUI_NM"
        + ", NVL(C11.A_CODE_PROP1, '？？？？') MOT_KYOYU_FLG_NM"
        + ", M1.A_KEISOKUTANSISBT_CD MOT_KEISOKUTANSISBT_CD"
        + ", NULL MOT_SETTEISBT1_NM"
        + ", NVL(S1.A_SETTEISBT_NM, '？？？？') MOT_SETTEISBT2_NM"
        + ", M1.A_KEISOKU MOT_SETTEI1"
        + ", M1.A_SIKI_VALUE MOT_SETTEI2"
        + ", M1.A_KEISOKUTANI_CD MOT_KEISOKUTANI_CD"
        + ", M1.A_KEISOKUTANI_NM MOT_KEISOKUTANI_NM"
        + ", M1.A_KYOKUSEI MOT_KYOKUSEI"
        + ", M1.A_KEISOKU_ERR_CD MOT_KEISOKU_ERR_CD"
        + ", NVL(C13.A_CODE_PROP1, '？？？？？') MOT_KEISOKU_ERR_NM"
        //v2_2-28 追加開始
        + ", M1.A_SETTEI_JYOTAISBT_CD MOT_SETTEI_JYOTAISBT_CD"
        + ", NVL(C14.A_CODE_PROP1, '？？？') MOT_SETTEI_JYOTAISBT_NM"
        //v2_2-28 追加終了
        //v2_2-15 変更行
        //+ ", TO_CHAR(A2.A_KHATU_DT, 'YYYY/MM/DD HH24:MI') SAK_KHATU_DT"
        + ", TO_CHAR(A2.A_KHATU_DT, 'YYYY/MM/DD HH24:MI:SS') SAK_KHATU_DT"
        + ", A2.A_KEIHOU_CD SAK_KEIHOU_CD"
        + ", A2.A_KEIHOU_NM SAK_KEIHOU_NM"
        + ", A2.A_KEIHOUSBT_CD SAK_KEIHOUSBT_CD"
        + ", A2.A_KEIHOUSBT_NM SAK_KEIHOUSBT_NM"
        + ", A2.A_KEIHODT_SBT SAK_KEIHODT_SBT"
        + ", A2.A_KEIHO_SIBT_CD SAK_KEIHO_SIBT_CD"
        + ", A2.A_TAIOUBUNRUI_CD SAK_TAIOUBUNRUI_CD"
        + ", CASE"
        + " WHEN A2.A_TAIOUBUNRUI_CD IS NULL THEN NVL(A2.A_TAIOUBUNRUI_NM, '－')"
        + " ELSE NVL(A2.A_TAIOUBUNRUI_NM, '？？？？？？？？？？？？？？？')"
        + " END SAK_TAIOUBUNRUI_NM"
        + ", NVL(C21.A_CODE_PROP1, '？？？？') SAK_KYOYU_FLG_NM"
        + ", M2.A_KEISOKUTANSISBT_CD SAK_KEISOKUTANSISBT_CD"
        + ", NULL SAK_SETTEISBT1_NM"
        + ", NVL(S2.A_SETTEISBT_NM, '？？？？') SAK_SETTEISBT2_NM"
        + ", M2.A_KEISOKU SAK_SETTEI1"
        + ", M2.A_SIKI_VALUE SAK_SETTEI2"
        + ", M2.A_KEISOKUTANI_CD SAK_KEISOKUTANI_CD"
        + ", M2.A_KEISOKUTANI_NM SAK_KEISOKUTANI_NM"
        + ", M2.A_KYOKUSEI SAK_KYOKUSEI"
        + ", M2.A_KEISOKU_ERR_CD SAK_KEISOKU_ERR_CD"
        + ", NVL(C23.A_CODE_PROP1, '？？？？？') SAK_KEISOKU_ERR_NM"
        //v2_2-28 追加開始
        + ", M2.A_SETTEI_JYOTAISBT_CD SAK_SETTEI_JYOTAISBT_CD"
        + ", NVL(C24.A_CODE_PROP1, '？？？') SAK_SETTEI_JYOTAISBT_NM"
        //v2_2-28 追加終了
        + " FROM E_KEIHO_SNAP A1"
        + ", E_KIKEISOKUR M1"
        + ", E_SETTEI_SBT S1"
        + ", E_MULTIPURP_CODE C11"
        + ", E_MULTIPURP_CODE C13"
        //v2_2-28 追加行
        + ", E_MULTIPURP_CODE C14"
        + ", E_KEIHO_SNAP A2"
        + ", E_KIKEISOKUR M2"
        + ", E_SETTEI_SBT S2"
        + ", E_MULTIPURP_CODE C21"
        + ", E_MULTIPURP_CODE C23"
        //v2_2-28 追加行
        + ", E_MULTIPURP_CODE C24"
        + " WHERE A1.A_SNAP_GID = ?"
        + " AND A1.A_KEIHO_SIBT_CD = ?"
        + " AND A2.A_SNAP_GID = ?"
        + " AND A2.A_KEIHO_SIBT_CD = ?"
        + " AND A2.A_SOTI_ID = A1.A_SOTI_ID"
        + " AND A2.A_KEIHOUSBT_NM = A1.A_KEIHOUSBT_NM"
        + " AND A2.A_KEIHOU_NM = A1.A_KEIHOU_NM"
        + " AND A2.A_KYOYU_FLG = A1.A_KYOYU_FLG"
        + " AND ((A2.A_TAIOUBUNRUI_NM = A1.A_TAIOUBUNRUI_NM)"
        + " OR (A1.A_TAIOUBUNRUI_NM IS NULL"
        + " AND A2.A_TAIOUBUNRUI_NM IS NULL))"
        + " AND M1.A_KEISOKU_GID = A1.A_KEISOKU_GID"
        + " AND S1.A_SETTEISBT_CD(+) = M1.A_SETTEISBT_CD"
        + " AND C11.A_MULTCODE_ID(+) = ?"
        + " AND C11.A_CODE_PROP(+) = A1.A_KYOYU_FLG"
        + " AND C11.A_YUKO_FROM_DT(+) <= ?"
        + " AND C11.A_YUKO_END_DT(+) > ?"
        + " AND C13.A_MULTCODE_ID(+) = ?"
        + " AND C13.A_CODE_PROP(+) = M1.A_KEISOKU_ERR_CD"
        + " AND C13.A_YUKO_FROM_DT(+) <= ?"
        + " AND C13.A_YUKO_END_DT(+) > ?"
        //v2_2-28 追加開始
        + " AND C14.A_MULTCODE_ID(+) = ?"
        + " AND C14.A_CODE_PROP(+) = M1.A_SETTEI_JYOTAISBT_CD"
        + " AND C14.A_YUKO_FROM_DT(+) <= ?"
        + " AND C14.A_YUKO_END_DT(+) > ?"
        //v2_2-28 追加終了
        + " AND M2.A_KEISOKU_GID = A2.A_KEISOKU_GID"
        + " AND S2.A_SETTEISBT_CD(+) = M2.A_SETTEISBT_CD"
        + " AND C21.A_MULTCODE_ID(+) = ?"
        + " AND C21.A_CODE_PROP(+) = A2.A_KYOYU_FLG"
        + " AND C21.A_YUKO_FROM_DT(+) <= ?"
        + " AND C21.A_YUKO_END_DT(+) > ?"
        + " AND C23.A_MULTCODE_ID(+) = ?"
        + " AND C23.A_CODE_PROP(+) = M2.A_KEISOKU_ERR_CD"
        + " AND C23.A_YUKO_FROM_DT(+) <= ?"
        //v2_2-28 変更行
        //+ " AND C23.A_YUKO_END_DT(+) > ?";
        + " AND C23.A_YUKO_END_DT(+) > ?"
        //v2_2-28 追加開始
        + " AND C24.A_MULTCODE_ID(+) = ?"
        + " AND C24.A_CODE_PROP(+) = M2.A_SETTEI_JYOTAISBT_CD"
        + " AND C24.A_YUKO_FROM_DT(+) <= ?"
        + " AND C24.A_YUKO_END_DT(+) > ?";
        //v2_2-28 追加終了

    /**
     * SQL（パターン１－２：時間しきい値警報）です。
     */
    private static final String SQL_12 = "SELECT "
        //v2_2-15,28 変更行
        //+ HINT
        + HINT_12
        + " A1.A_SOTI_ID SOTI_ID"
        //v2_2-15 変更行
        //+ ", TO_CHAR(A1.A_KHATU_DT, 'YYYY/MM/DD HH24:MI') MOT_KHATU_DT"
        + ", TO_CHAR(A1.A_KHATU_DT, 'YYYY/MM/DD HH24:MI:SS') MOT_KHATU_DT"
        + ", A1.A_KEIHOU_CD MOT_KEIHOU_CD"
        + ", A1.A_KEIHOU_NM MOT_KEIHOU_NM"
        + ", A1.A_KEIHOUSBT_CD MOT_KEIHOUSBT_CD"
        + ", A1.A_KEIHOUSBT_NM MOT_KEIHOUSBT_NM"
        + ", A1.A_KEIHODT_SBT MOT_KEIHODT_SBT"
        + ", A1.A_KEIHO_SIBT_CD MOT_KEIHO_SIBT_CD"
        + ", A1.A_TAIOUBUNRUI_CD MOT_TAIOUBUNRUI_CD"
        + ", CASE"
        + " WHEN A1.A_TAIOUBUNRUI_CD IS NULL THEN NVL(A1.A_TAIOUBUNRUI_NM, '－')"
        + " ELSE NVL(A1.A_TAIOUBUNRUI_NM, '？？？？？？？？？？？？？？？')"
        + " END MOT_TAIOUBUNRUI_NM"
        + ", NVL(C11.A_CODE_PROP1, '？？？？') MOT_KYOYU_FLG_NM"
        + ", NULL MOT_KEISOKUTANSISBT_CD"
        + ", NVL(S11.A_SETTEISBT_NM, '？？？？') MOT_SETTEISBT1_NM"
        + ", NVL(S12.A_SETTEISBT_NM, '？？？？') MOT_SETTEISBT2_NM"
        + ", T1.A_TM1_VALUE MOT_SETTEI1"
        + ", T1.A_TM2_VALUE MOT_SETTEI2"
        + ", NULL MOT_KEISOKUTANI_CD"
        + ", 'H' MOT_KEISOKUTANI_NM"
        + ", NULL MOT_KYOKUSEI"
        + ", NULL MOT_KEISOKU_ERR_CD"
        + ", NULL MOT_KEISOKU_ERR_NM"
        //v2_2-28 追加開始
        + ", NULL MOT_SETTEI_JYOTAISBT_CD"
        + ", NULL MOT_SETTEI_JYOTAISBT_NM"
        //v2_2-28 追加終了
        //v2_2-15 変更行
        //+ ", TO_CHAR(A2.A_KHATU_DT, 'YYYY/MM/DD HH24:MI') SAK_KHATU_DT"
        + ", TO_CHAR(A2.A_KHATU_DT, 'YYYY/MM/DD HH24:MI:SS') SAK_KHATU_DT"
        + ", A2.A_KEIHOU_CD SAK_KEIHOU_CD"
        + ", A2.A_KEIHOU_NM SAK_KEIHOU_NM"
        + ", A2.A_KEIHOUSBT_CD SAK_KEIHOUSBT_CD"
        + ", A2.A_KEIHOUSBT_NM SAK_KEIHOUSBT_NM"
        + ", A2.A_KEIHODT_SBT SAK_KEIHODT_SBT"
        + ", A2.A_KEIHO_SIBT_CD SAK_KEIHO_SIBT_CD"
        + ", A2.A_TAIOUBUNRUI_CD SAK_TAIOUBUNRUI_CD"
        + ", CASE"
        + " WHEN A2.A_TAIOUBUNRUI_CD IS NULL THEN NVL(A2.A_TAIOUBUNRUI_NM, '－')"
        + " ELSE NVL(A2.A_TAIOUBUNRUI_NM, '？？？？？？？？？？？？？？？')"
        + " END SAK_TAIOUBUNRUI_NM"
        + ", NVL(C21.A_CODE_PROP1, '？？？？') SAK_KYOYU_FLG_NM"
        + ", NULL SAK_KEISOKUTANSISBT_CD"
        + ", NVL(S21.A_SETTEISBT_NM, '？？？？') SAK_SETTEISBT1_NM"
        + ", NVL(S22.A_SETTEISBT_NM, '？？？？') SAK_SETTEISBT2_NM"
        + ", T2.A_TM1_VALUE SAK_SETTEI1"
        + ", T2.A_TM2_VALUE SAK_SETTEI2"
        + ", NULL SAK_KEISOKUTANI_CD"
        + ", 'H' SAK_KEISOKUTANI_NM"
        + ", NULL SAK_KYOKUSEI"
        + ", NULL SAK_KEISOKU_ERR_CD"
        + ", NULL SAK_KEISOKU_ERR_NM"
        //v2_2-28 追加開始
        + ", NULL SAK_SETTEI_JYOTAISBT_CD"
        + ", NULL SAK_SETTEI_JYOTAISBT_NM"
        //v2_2-28 追加終了
        + " FROM E_KEIHO_SNAP A1"
        + ", E_MULTIPURP_CODE C11"
        + ", E_SETTEI_SBT S11"
        + ", E_SETTEI_SBT S12"
        + ", E_TIME_SIKI T1"
        + ", E_KEIHO_SNAP A2"
        + ", E_MULTIPURP_CODE C21"
        + ", E_SETTEI_SBT S21"
        + ", E_SETTEI_SBT S22"
        + ", E_TIME_SIKI T2"
        + " WHERE A1.A_SNAP_GID = ?"
        + " AND A1.A_KEIHO_SIBT_CD = ?"
        + " AND A2.A_SNAP_GID = ?"
        + " AND A2.A_KEIHO_SIBT_CD = ?"
        + " AND A2.A_SOTI_ID = A1.A_SOTI_ID"
        + " AND A2.A_KEIHOUSBT_NM = A1.A_KEIHOUSBT_NM"
        + " AND A2.A_KEIHOU_NM = A1.A_KEIHOU_NM"
        + " AND A2.A_KYOYU_FLG = A1.A_KYOYU_FLG"
        + " AND ((A2.A_TAIOUBUNRUI_NM = A1.A_TAIOUBUNRUI_NM)"
        + " OR (A1.A_TAIOUBUNRUI_NM IS NULL"
        + " AND A2.A_TAIOUBUNRUI_NM IS NULL))"
        + " AND T1.A_KEIHO_ID = A1.A_KEIHO_ID"
        + " AND S11.A_SETTEISBT_CD(+) = T1.A_SETTEISBT_CD1"
        + " AND S12.A_SETTEISBT_CD(+) = T1.A_SETTEISBT_CD2"
        + " AND C11.A_MULTCODE_ID(+) = ?"
        + " AND C11.A_CODE_PROP(+) = A1.A_KYOYU_FLG"
        + " AND C11.A_YUKO_FROM_DT(+) <= ?"
        + " AND C11.A_YUKO_END_DT(+) > ?"
        + " AND T2.A_KEIHO_ID = A2.A_KEIHO_ID"
        + " AND S21.A_SETTEISBT_CD(+) = T2.A_SETTEISBT_CD1"
        + " AND S22.A_SETTEISBT_CD(+) = T2.A_SETTEISBT_CD2"
        + " AND C21.A_MULTCODE_ID(+) = ?"
        + " AND C21.A_CODE_PROP(+) = A2.A_KYOYU_FLG"
        + " AND C21.A_YUKO_FROM_DT(+) <= ?"
        + " AND C21.A_YUKO_END_DT(+) > ?";

    /**
     * SQL（パターン１－３：しきい値以外の警報）です。
     */
    private static final String SQL_13 = "SELECT "
        //v2_2-15,28 変更行
        //+ HINT
        + HINT_13
        + " A1.A_SOTI_ID SOTI_ID"
        //v2_2-15 変更行
        //+ ", TO_CHAR(A1.A_KHATU_DT, 'YYYY/MM/DD HH24:MI') MOT_KHATU_DT"
        + ", TO_CHAR(A1.A_KHATU_DT, 'YYYY/MM/DD HH24:MI:SS') MOT_KHATU_DT"
        + ", A1.A_KEIHOU_CD MOT_KEIHOU_CD"
        + ", A1.A_KEIHOU_NM MOT_KEIHOU_NM"
        + ", A1.A_KEIHOUSBT_CD MOT_KEIHOUSBT_CD"
        + ", A1.A_KEIHOUSBT_NM MOT_KEIHOUSBT_NM"
        + ", A1.A_KEIHODT_SBT MOT_KEIHODT_SBT"
        + ", A1.A_KEIHO_SIBT_CD MOT_KEIHO_SIBT_CD"
        + ", A1.A_TAIOUBUNRUI_CD MOT_TAIOUBUNRUI_CD"
        + ", CASE"
        + " WHEN A1.A_TAIOUBUNRUI_CD IS NULL THEN NVL(A1.A_TAIOUBUNRUI_NM, '－')"
        + " ELSE NVL(A1.A_TAIOUBUNRUI_NM, '？？？？？？？？？？？？？？？')"
        + " END MOT_TAIOUBUNRUI_NM"
        + ", NVL(C11.A_CODE_PROP1, '？？？？') MOT_KYOYU_FLG_NM"
        + ", NULL MOT_KEISOKUTANSISBT_CD"
        + ", NULL MOT_SETTEISBT1_NM"
        + ", NULL MOT_SETTEISBT2_NM"
        + ", NULL MOT_SETTEI1"
        + ", NULL MOT_SETTEI2"
        + ", NULL MOT_KEISOKUTANI_CD"
        + ", NULL MOT_KEISOKUTANI_NM"
        + ", NULL MOT_KYOKUSEI"
        + ", NULL MOT_KEISOKU_ERR_CD"
        + ", NULL MOT_KEISOKU_ERR_NM"
        //v2_2-28 追加開始
        + ", NULL MOT_SETTEI_JYOTAISBT_CD"
        + ", NULL MOT_SETTEI_JYOTAISBT_NM"
        //v2_2-28 追加終了
        //v2_2-15 変更行
        //+ ", TO_CHAR(A2.A_KHATU_DT, 'YYYY/MM/DD HH24:MI') SAK_KHATU_DT"
        + ", TO_CHAR(A2.A_KHATU_DT, 'YYYY/MM/DD HH24:MI:SS') SAK_KHATU_DT"
        + ", A2.A_KEIHOU_CD SAK_KEIHOU_CD"
        + ", A2.A_KEIHOU_NM SAK_KEIHOU_NM"
        + ", A2.A_KEIHOUSBT_CD SAK_KEIHOUSBT_CD"
        + ", A2.A_KEIHOUSBT_NM SAK_KEIHOUSBT_NM"
        + ", A2.A_KEIHODT_SBT SAK_KEIHODT_SBT"
        + ", A2.A_KEIHO_SIBT_CD SAK_KEIHO_SIBT_CD"
        + ", A2.A_TAIOUBUNRUI_CD SAK_TAIOUBUNRUI_CD"
        + ", CASE"
        + " WHEN A2.A_TAIOUBUNRUI_CD IS NULL THEN NVL(A2.A_TAIOUBUNRUI_NM, '－')"
        + " ELSE NVL(A2.A_TAIOUBUNRUI_NM, '？？？？？？？？？？？？？？？')"
        + " END SAK_TAIOUBUNRUI_NM"
        + ", NVL(C21.A_CODE_PROP1, '？？？？') SAK_KYOYU_FLG_NM"
        + ", NULL SAK_KEISOKUTANSISBT_CD"
        + ", NULL SAK_SETTEISBT1_NM"
        + ", NULL SAK_SETTEISBT2_NM"
        + ", NULL SAK_SETTEI1"
        + ", NULL SAK_SETTEI2"
        + ", NULL SAK_KEISOKUTANI_CD"
        + ", NULL SAK_KEISOKUTANI_NM"
        + ", NULL SAK_KYOKUSEI"
        + ", NULL SAK_KEISOKU_ERR_CD"
        + ", NULL SAK_KEISOKU_ERR_NM"
        //v2_2-28 追加開始
        + ", NULL SAK_SETTEI_JYOTAISBT_CD"
        + ", NULL SAK_SETTEI_JYOTAISBT_NM"
        //v2_2-28 追加終了
        + " FROM E_KEIHO_SNAP A1"
        + ", E_MULTIPURP_CODE C11"
        + ", E_KEIHO_SNAP A2"
        + ", E_MULTIPURP_CODE C21"
        + " WHERE A1.A_SNAP_GID = ?"
        + " AND A1.A_KEIHO_SIBT_CD NOT IN (?, ?)"
        + " AND A2.A_SNAP_GID = ?"
        + " AND A2.A_KEIHO_SIBT_CD NOT IN (?, ?)"
        + " AND A2.A_SOTI_ID = A1.A_SOTI_ID"
        + " AND A2.A_KEIHOUSBT_NM = A1.A_KEIHOUSBT_NM"
        + " AND A2.A_KEIHOU_NM = A1.A_KEIHOU_NM"
        + " AND A2.A_KYOYU_FLG = A1.A_KYOYU_FLG"
        + " AND ((A2.A_TAIOUBUNRUI_NM = A1.A_TAIOUBUNRUI_NM)"
        + " OR (A1.A_TAIOUBUNRUI_NM IS NULL"
        + " AND A2.A_TAIOUBUNRUI_NM IS NULL))"
        + " AND C11.A_MULTCODE_ID(+) = ?"
        + " AND C11.A_CODE_PROP(+) = A1.A_KYOYU_FLG"
        + " AND C11.A_YUKO_FROM_DT(+) <= ?"
        + " AND C11.A_YUKO_END_DT(+) > ?"
        + " AND C21.A_MULTCODE_ID(+) = ?"
        + " AND C21.A_CODE_PROP(+) = A2.A_KYOYU_FLG"
        + " AND C21.A_YUKO_FROM_DT(+) <= ?"
        + " AND C21.A_YUKO_END_DT(+) > ?";

    /**
     * SQL（パターン２－１：計測しきい値警報）です。
     */
    private static final String SQL_21 = "SELECT "
        //v2_2-15,28 変更行
        //+ HINT
        + HINT_21
        + " A1.A_SOTI_ID SOTI_ID"
        //v2_2-15 変更行
        //+ ", TO_CHAR(A1.A_KHATU_DT, 'YYYY/MM/DD HH24:MI') MOT_KHATU_DT"
        + ", TO_CHAR(A1.A_KHATU_DT, 'YYYY/MM/DD HH24:MI:SS') MOT_KHATU_DT"
        + ", A1.A_KEIHOU_CD MOT_KEIHOU_CD"
        + ", A1.A_KEIHOU_NM MOT_KEIHOU_NM"
        + ", A1.A_KEIHOUSBT_CD MOT_KEIHOUSBT_CD"
        + ", A1.A_KEIHOUSBT_NM MOT_KEIHOUSBT_NM"
        + ", A1.A_KEIHODT_SBT MOT_KEIHODT_SBT"
        + ", A1.A_KEIHO_SIBT_CD MOT_KEIHO_SIBT_CD"
        + ", A1.A_TAIOUBUNRUI_CD MOT_TAIOUBUNRUI_CD"
        + ", CASE"
        + " WHEN A1.A_TAIOUBUNRUI_CD IS NULL THEN NVL(A1.A_TAIOUBUNRUI_NM, '－')"
        + " ELSE NVL(A1.A_TAIOUBUNRUI_NM, '？？？？？？？？？？？？？？？')"
        + " END MOT_TAIOUBUNRUI_NM"
        + ", NVL(C11.A_CODE_PROP1, '？？？？') MOT_KYOYU_FLG_NM"
        + ", M1.A_KEISOKUTANSISBT_CD MOT_KEISOKUTANSISBT_CD"
        + ", NULL MOT_SETTEISBT1_NM"
        + ", NVL(S1.A_SETTEISBT_NM, '？？？？') MOT_SETTEISBT2_NM"
        + ", M1.A_KEISOKU MOT_SETTEI1"
        + ", M1.A_SIKI_VALUE MOT_SETTEI2"
        + ", M1.A_KEISOKUTANI_CD MOT_KEISOKUTANI_CD"
        + ", M1.A_KEISOKUTANI_NM MOT_KEISOKUTANI_NM"
        + ", M1.A_KYOKUSEI MOT_KYOKUSEI"
        + ", M1.A_KEISOKU_ERR_CD MOT_KEISOKU_ERR_CD"
        + ", NVL(C13.A_CODE_PROP1, '？？？？？') MOT_KEISOKU_ERR_NM"
        //v2_2-28 追加開始
        + ", M1.A_SETTEI_JYOTAISBT_CD MOT_SETTEI_JYOTAISBT_CD"
        + ", NVL(C14.A_CODE_PROP1, '？？？') MOT_SETTEI_JYOTAISBT_NM"
        //v2_2-28 追加終了
        + ", NULL SAK_KHATU_DT"
        + ", NULL SAK_KEIHOU_CD"
        + ", NULL SAK_KEIHOU_NM"
        + ", NULL SAK_KEIHOUSBT_CD"
        + ", NULL SAK_KEIHOUSBT_NM"
        + ", NULL SAK_KEIHODT_SBT"
        + ", NULL SAK_KEIHO_SIBT_CD"
        + ", NULL SAK_TAIOUBUNRUI_CD"
        + ", NULL SAK_TAIOUBUNRUI_NM"
        + ", NULL SAK_KYOYU_FLG_NM"
        + ", NULL SAK_KEISOKUTANSISBT_CD"
        + ", NULL SAK_KYOKUSEI"
        + ", NULL SAK_SETTEISBT1_NM"
        + ", NULL SAK_SETTEISBT2_NM"
        + ", NULL SAK_SETTEI1"
        + ", NULL SAK_SETTEI2"
        + ", NULL SAK_KEISOKUTANI_CD"
        + ", NULL SAK_KEISOKUTANI_NM"
        + ", NULL SAK_KEISOKU_ERR_CD"
        + ", NULL SAK_KEISOKU_ERR_NM"
        //v2_2-28 追加開始
        + ", NULL SAK_SETTEI_JYOTAISBT_CD"
        + ", NULL SAK_SETTEI_JYOTAISBT_NM"
        //v2_2-28 追加終了
        + " FROM E_KEIHO_SNAP A1"
        + ", E_KIKEISOKUR M1"
        + ", E_SETTEI_SBT S1"
        + ", E_MULTIPURP_CODE C11"
        + ", E_MULTIPURP_CODE C13"
        //v2_2-28 追加行
        + ", E_MULTIPURP_CODE C14"
        + " WHERE A1.A_SNAP_GID = ?"
        + " AND A1.A_KEIHO_SIBT_CD = ?"
        + " AND NOT EXISTS ("
        //v2_2-15,28 変更開始
        //+ " SELECT A_SNAP_GID"
        + " SELECT "
        + HINT_A2
        + " A_SNAP_GID"
        //v2_2-15,28 変更終了
        + " FROM E_KEIHO_SNAP A2"
        + " WHERE A2.A_SNAP_GID = ?"
        + " AND A2.A_KEIHO_SIBT_CD = ?"
        + " AND A2.A_SOTI_ID = A1.A_SOTI_ID"
        + " AND A2.A_KEIHOUSBT_NM = A1.A_KEIHOUSBT_NM"
        + " AND A2.A_KEIHOU_NM = A1.A_KEIHOU_NM"
        + " AND A2.A_KYOYU_FLG = A1.A_KYOYU_FLG"
        + " AND ((A2.A_TAIOUBUNRUI_NM = A1.A_TAIOUBUNRUI_NM)"
        + " OR (A1.A_TAIOUBUNRUI_NM IS NULL"
        + " AND A2.A_TAIOUBUNRUI_NM IS NULL)))"
        + " AND M1.A_KEISOKU_GID = A1.A_KEISOKU_GID"
        + " AND S1.A_SETTEISBT_CD(+) = M1.A_SETTEISBT_CD"
        + " AND C11.A_MULTCODE_ID(+) = ?"
        + " AND C11.A_CODE_PROP(+) = A1.A_KYOYU_FLG"
        + " AND C11.A_YUKO_FROM_DT(+) <= ?"
        + " AND C11.A_YUKO_END_DT(+) > ?"
        + " AND C13.A_MULTCODE_ID(+) = ?"
        + " AND C13.A_CODE_PROP(+) = M1.A_KEISOKU_ERR_CD"
        + " AND C13.A_YUKO_FROM_DT(+) <= ?"
        //v2_2-28 変更行
        //+ " AND C13.A_YUKO_END_DT(+) > ?";
        + " AND C13.A_YUKO_END_DT(+) > ?"
        //v2_2-28 追加開始
        + " AND C14.A_MULTCODE_ID(+) = ?"
        + " AND C14.A_CODE_PROP(+) = M1.A_SETTEI_JYOTAISBT_CD"
        + " AND C14.A_YUKO_FROM_DT(+) <= ?"
        + " AND C14.A_YUKO_END_DT(+) > ?";
        //v2_2-28 追加終了

    /**
     * SQL（パターン２－２：時間しきい値警報）です。
     */
    private static final String SQL_22 = "SELECT "
        //v2_2-15,28 変更行
        //+ HINT
        + HINT_22
        + " A1.A_SOTI_ID SOTI_ID"
        //v2_2-15 変更行
        //+ ", TO_CHAR(A1.A_KHATU_DT, 'YYYY/MM/DD HH24:MI') MOT_KHATU_DT"
        + ", TO_CHAR(A1.A_KHATU_DT, 'YYYY/MM/DD HH24:MI:SS') MOT_KHATU_DT"
        + ", A1.A_KEIHOU_CD MOT_KEIHOU_CD"
        + ", A1.A_KEIHOU_NM MOT_KEIHOU_NM"
        + ", A1.A_KEIHOUSBT_CD MOT_KEIHOUSBT_CD"
        + ", A1.A_KEIHOUSBT_NM MOT_KEIHOUSBT_NM"
        + ", A1.A_KEIHODT_SBT MOT_KEIHODT_SBT"
        + ", A1.A_KEIHO_SIBT_CD MOT_KEIHO_SIBT_CD"
        + ", A1.A_TAIOUBUNRUI_CD MOT_TAIOUBUNRUI_CD"
        + ", CASE"
        + " WHEN A1.A_TAIOUBUNRUI_CD IS NULL THEN NVL(A1.A_TAIOUBUNRUI_NM, '－')"
        + " ELSE NVL(A1.A_TAIOUBUNRUI_NM, '？？？？？？？？？？？？？？？')"
        + " END MOT_TAIOUBUNRUI_NM"
        + ", NVL(C11.A_CODE_PROP1, '？？？？') MOT_KYOYU_FLG_NM"
        + ", NULL MOT_KEISOKUTANSISBT_CD"
        + ", NVL(S11.A_SETTEISBT_NM, '？？？？') MOT_SETTEISBT1_NM"
        + ", NVL(S12.A_SETTEISBT_NM, '？？？？') MOT_SETTEISBT2_NM"
        + ", T1.A_TM1_VALUE MOT_SETTEI1"
        + ", T1.A_TM2_VALUE MOT_SETTEI2"
        + ", NULL MOT_KEISOKUTANI_CD"
        + ", 'H' MOT_KEISOKUTANI_NM"
        + ", NULL MOT_KYOKUSEI"
        + ", NULL MOT_KEISOKU_ERR_CD"
        + ", NULL MOT_KEISOKU_ERR_NM"
        //v2_2-28 追加開始
        + ", NULL MOT_SETTEI_JYOTAISBT_CD"
        + ", NULL MOT_SETTEI_JYOTAISBT_NM"
        //v2_2-28 追加終了
        + ", NULL SAK_KHATU_DT"
        + ", NULL SAK_KEIHOU_CD"
        + ", NULL SAK_KEIHOU_NM"
        + ", NULL SAK_KEIHOUSBT_CD"
        + ", NULL SAK_KEIHOUSBT_NM"
        + ", NULL SAK_KEIHODT_SBT"
        + ", NULL SAK_KEIHO_SIBT_CD"
        + ", NULL SAK_TAIOUBUNRUI_CD"
        + ", NULL SAK_TAIOUBUNRUI_NM"
        + ", NULL SAK_KYOYU_FLG_NM"
        + ", NULL SAK_KEISOKUTANSISBT_CD"
        + ", NULL SAK_SETTEISBT1_NM"
        + ", NULL SAK_SETTEISBT2_NM"
        + ", NULL SAK_SETTEI1"
        + ", NULL SAK_SETTEI2"
        + ", NULL SAK_KEISOKUTANI_CD"
        + ", NULL SAK_KEISOKUTANI_NM"
        + ", NULL SAK_KYOKUSEI"
        + ", NULL SAK_KEISOKU_ERR_CD"
        + ", NULL SAK_KEISOKU_ERR_NM"
        //v2_2-28 追加開始
        + ", NULL SAK_SETTEI_JYOTAISBT_CD"
        + ", NULL SAK_SETTEI_JYOTAISBT_NM"
        //v2_2-28 追加終了
        + " FROM E_KEIHO_SNAP A1"
        + ", E_MULTIPURP_CODE C11"
        + ", E_SETTEI_SBT S11"
        + ", E_SETTEI_SBT S12"
        + ", E_TIME_SIKI T1"
        + " WHERE A1.A_SNAP_GID = ?"
        + " AND A1.A_KEIHO_SIBT_CD = ?"
        + " AND NOT EXISTS ("
        //v2_2-15,28 変更開始
        //+ " SELECT A_SNAP_GID"
        + " SELECT "
        + HINT_A2
        + " A_SNAP_GID"
        //v2_2-15,28 変更終了
        + " FROM E_KEIHO_SNAP A2"
        + " WHERE A2.A_SNAP_GID = ?"
        + " AND A2.A_KEIHO_SIBT_CD = ?"
        + " AND A2.A_SOTI_ID = A1.A_SOTI_ID"
        + " AND A2.A_KEIHOUSBT_NM = A1.A_KEIHOUSBT_NM"
        + " AND A2.A_KEIHOU_NM = A1.A_KEIHOU_NM"
        + " AND A2.A_KYOYU_FLG = A1.A_KYOYU_FLG"
        + " AND ((A2.A_TAIOUBUNRUI_NM = A1.A_TAIOUBUNRUI_NM)"
        + " OR (A1.A_TAIOUBUNRUI_NM IS NULL"
        + " AND A2.A_TAIOUBUNRUI_NM IS NULL)))"
        + " AND T1.A_KEIHO_ID = A1.A_KEIHO_ID"
        + " AND S11.A_SETTEISBT_CD(+) = T1.A_SETTEISBT_CD1"
        + " AND S12.A_SETTEISBT_CD(+) = T1.A_SETTEISBT_CD2"
        + " AND C11.A_MULTCODE_ID(+) = ?"
        + " AND C11.A_CODE_PROP(+) = A1.A_KYOYU_FLG"
        + " AND C11.A_YUKO_FROM_DT(+) <= ?"
        + " AND C11.A_YUKO_END_DT(+) > ?";

    /**
     * SQL（パターン２－３：しきい値以外の警報）です。
     */
    private static final String SQL_23 = "SELECT "
        //v2_2-15,28 変更行
        //+ HINT
        + HINT_23
        + " A1.A_SOTI_ID SOTI_ID"
        //v2_2-15 変更行
        //+ ", TO_CHAR(A1.A_KHATU_DT, 'YYYY/MM/DD HH24:MI') MOT_KHATU_DT"
        + ", TO_CHAR(A1.A_KHATU_DT, 'YYYY/MM/DD HH24:MI:SS') MOT_KHATU_DT"
        + ", A1.A_KEIHOU_CD MOT_KEIHOU_CD"
        + ", A1.A_KEIHOU_NM MOT_KEIHOU_NM"
        + ", A1.A_KEIHOUSBT_CD MOT_KEIHOUSBT_CD"
        + ", A1.A_KEIHOUSBT_NM MOT_KEIHOUSBT_NM"
        + ", A1.A_KEIHODT_SBT MOT_KEIHODT_SBT"
        + ", A1.A_KEIHO_SIBT_CD MOT_KEIHO_SIBT_CD"
        + ", A1.A_TAIOUBUNRUI_CD MOT_TAIOUBUNRUI_CD"
        + ", CASE"
        + " WHEN A1.A_TAIOUBUNRUI_CD IS NULL THEN NVL(A1.A_TAIOUBUNRUI_NM, '－')"
        + " ELSE NVL(A1.A_TAIOUBUNRUI_NM, '？？？？？？？？？？？？？？？')"
        + " END MOT_TAIOUBUNRUI_NM"
        + ", NVL(C11.A_CODE_PROP1, '？？？？') MOT_KYOYU_FLG_NM"
        + ", NULL MOT_KEISOKUTANSISBT_CD"
        + ", NULL MOT_KYOKUSEI"
        + ", NULL MOT_SETTEISBT1_NM"
        + ", NULL MOT_SETTEISBT2_NM"
        + ", NULL MOT_SETTEI1"
        + ", NULL MOT_SETTEI2"
        + ", NULL MOT_KEISOKUTANI_CD"
        + ", NULL MOT_KEISOKUTANI_NM"
        + ", NULL MOT_KEISOKU_ERR_CD"
        + ", NULL MOT_KEISOKU_ERR_NM"
        //v2_2-28 追加開始
        + ", NULL MOT_SETTEI_JYOTAISBT_CD"
        + ", NULL MOT_SETTEI_JYOTAISBT_NM"
        //v2_2-28 追加終了
        + ", NULL SAK_KHATU_DT"
        + ", NULL SAK_KEIHOU_CD"
        + ", NULL SAK_KEIHOU_NM"
        + ", NULL SAK_KEIHOUSBT_CD"
        + ", NULL SAK_KEIHOUSBT_NM"
        + ", NULL SAK_KEIHODT_SBT"
        + ", NULL SAK_KEIHO_SIBT_CD"
        + ", NULL SAK_TAIOUBUNRUI_CD"
        + ", NULL SAK_TAIOUBUNRUI_NM"
        + ", NULL SAK_KYOYU_FLG_NM"
        + ", NULL SAK_KEISOKUTANSISBT_CD"
        + ", NULL SAK_KYOKUSEI"
        + ", NULL SAK_SETTEISBT1_NM"
        + ", NULL SAK_SETTEISBT2_NM"
        + ", NULL SAK_SETTEI1"
        + ", NULL SAK_SETTEI2"
        + ", NULL SAK_KEISOKUTANI_CD"
        + ", NULL SAK_KEISOKUTANI_NM"
        + ", NULL SAK_KEISOKU_ERR_CD"
        + ", NULL SAK_KEISOKU_ERR_NM"
        //v2_2-28 追加開始
        + ", NULL SAK_SETTEI_JYOTAISBT_CD"
        + ", NULL SAK_SETTEI_JYOTAISBT_NM"
        //v2_2-28 追加終了
        + " FROM E_KEIHO_SNAP A1"
        + ", E_MULTIPURP_CODE C11"
        + " WHERE A1.A_SNAP_GID = ?"
        + " AND A1.A_KEIHO_SIBT_CD NOT IN (?, ?)"
        + " AND NOT EXISTS ("
        //v2_2-15,28 変更開始
        //+ " SELECT A_SNAP_GID"
        + " SELECT "
        + HINT_A2 
        + " A_SNAP_GID"
        //v2_2-15,28 変更終了
        + " FROM E_KEIHO_SNAP A2"
        + " WHERE A2.A_SNAP_GID = ?"
        + " AND A2.A_KEIHO_SIBT_CD NOT IN (?, ?)"
        + " AND A2.A_SOTI_ID = A1.A_SOTI_ID"
        + " AND A2.A_KEIHOUSBT_NM = A1.A_KEIHOUSBT_NM"
        + " AND A2.A_KEIHOU_NM = A1.A_KEIHOU_NM"
        + " AND A2.A_KYOYU_FLG = A1.A_KYOYU_FLG"
        + " AND ((A2.A_TAIOUBUNRUI_NM = A1.A_TAIOUBUNRUI_NM)"
        + " OR (A1.A_TAIOUBUNRUI_NM IS NULL"
        + " AND A2.A_TAIOUBUNRUI_NM IS NULL)))"
        + " AND C11.A_MULTCODE_ID(+) = ?"
        + " AND C11.A_CODE_PROP(+) = A1.A_KYOYU_FLG"
        + " AND C11.A_YUKO_FROM_DT(+) <= ?"
        + " AND C11.A_YUKO_END_DT(+) > ?";

    /**
     * SQL（パターン３－１：計測しきい値警報）です。
     */
    private static final String SQL_31 = "SELECT "
        //v2_2-15,28 変更行
        //+ HINT
        + HINT_31
        + " A2.A_SOTI_ID SOTI_ID"
        + ", NULL MOT_KHATU_DT"
        + ", NULL MOT_KEIHOU_CD"
        + ", NULL MOT_KEIHOU_NM"
        + ", NULL MOT_KEIHOUSBT_CD"
        + ", NULL MOT_KEIHOUSBT_NM"
        + ", NULL MOT_KEIHODT_SBT"
        + ", NULL MOT_KEIHO_SIBT_CD"
        + ", NULL MOT_TAIOUBUNRUI_CD"
        + ", NULL MOT_TAIOUBUNRUI_NM"
        + ", NULL MOT_KYOYU_FLG_NM"
        + ", NULL MOT_KEISOKUTANSISBT_CD"
        + ", NULL MOT_SETTEISBT1_NM"
        + ", NULL MOT_SETTEISBT2_NM"
        + ", NULL MOT_SETTEI1"
        + ", NULL MOT_SETTEI2"
        + ", NULL MOT_KEISOKUTANI_CD"
        + ", NULL MOT_KEISOKUTANI_NM"
        + ", NULL MOT_KYOKUSEI"
        + ", NULL MOT_KEISOKU_ERR_CD"
        + ", NULL MOT_KEISOKU_ERR_NM"
        //v2_2-28 追加開始
        + ", NULL MOT_SETTEI_JYOTAISBT_CD"
        + ", NULL MOT_SETTEI_JYOTAISBT_NM"
        //v2_2-28 追加終了
        //v2_2-15 変更行
        //+ ", TO_CHAR(A2.A_KHATU_DT, 'YYYY/MM/DD HH24:MI') SAK_KHATU_DT"
        + ", TO_CHAR(A2.A_KHATU_DT, 'YYYY/MM/DD HH24:MI:SS') SAK_KHATU_DT"
        + ", A2.A_KEIHOU_CD SAK_KEIHOU_CD"
        + ", A2.A_KEIHOU_NM SAK_KEIHOU_NM"
        + ", A2.A_KEIHOUSBT_CD SAK_KEIHOUSBT_CD"
        + ", A2.A_KEIHOUSBT_NM SAK_KEIHOUSBT_NM"
        + ", A2.A_KEIHODT_SBT SAK_KEIHODT_SBT"
        + ", A2.A_KEIHO_SIBT_CD SAK_KEIHO_SIBT_CD"
        + ", A2.A_TAIOUBUNRUI_CD SAK_TAIOUBUNRUI_CD"
        + ", CASE"
        + " WHEN A2.A_TAIOUBUNRUI_CD IS NULL THEN NVL(A2.A_TAIOUBUNRUI_NM, '－')"
        + " ELSE NVL(A2.A_TAIOUBUNRUI_NM, '？？？？？？？？？？？？？？？')"
        + " END SAK_TAIOUBUNRUI_NM"
        + ", NVL(C21.A_CODE_PROP1, '？？？？') SAK_KYOYU_FLG_NM"
        + ", M2.A_KEISOKUTANSISBT_CD SAK_KEISOKUTANSISBT_CD"
        + ", NULL SAK_SETTEISBT1_NM"
        + ", NVL(S2.A_SETTEISBT_NM, '？？？？') SAK_SETTEISBT2_NM"
        + ", M2.A_KEISOKU  SAK_SETTEI1"
        + ", M2.A_SIKI_VALUE SAK_SETTEI2"
        + ", M2.A_KEISOKUTANI_CD SAK_KEISOKUTANI_CD"
        + ", M2.A_KEISOKUTANI_NM SAK_KEISOKUTANI_NM"
        + ", M2.A_KYOKUSEI SAK_KYOKUSEI"
        + ", M2.A_KEISOKU_ERR_CD SAK_KEISOKU_ERR_CD"
        + ", NVL(C23.A_CODE_PROP1, '？？？？？') SAK_KEISOKU_ERR_NM"
        //v2_2-28 追加開始
        + ", M2.A_SETTEI_JYOTAISBT_CD SAK_SETTEI_JYOTAISBT_CD"
        + ", NVL(C24.A_CODE_PROP1, '？？？') SAK_SETTEI_JYOTAISBT_NM"
        //v2_2-28 追加終了
        + " FROM E_KEIHO_SNAP A2"
        + ", E_KIKEISOKUR M2"
        + ", E_SETTEI_SBT S2"
        + ", E_MULTIPURP_CODE C21"
        + ", E_MULTIPURP_CODE C23"
        //v2_2-28 追加行
        + ", E_MULTIPURP_CODE C24"
        + " WHERE NOT EXISTS ("
        //v2_2-15,28 変更開始
        //+ " SELECT A_SNAP_GID"
        + " SELECT "
        + HINT_A1 
        + " A_SNAP_GID"
        //v2_2-15,28 変更終了
        + " FROM E_KEIHO_SNAP A1"
        + " WHERE A1.A_SNAP_GID = ?"
        + " AND A1.A_KEIHO_SIBT_CD = ?"
        + " AND A2.A_SOTI_ID = A1.A_SOTI_ID"
        + " AND A2.A_KEIHOUSBT_NM = A1.A_KEIHOUSBT_NM"
        + " AND A2.A_KEIHOU_NM = A1.A_KEIHOU_NM"
        + " AND A2.A_KYOYU_FLG = A1.A_KYOYU_FLG"
        + " AND ((A2.A_TAIOUBUNRUI_NM = A1.A_TAIOUBUNRUI_NM)"
        + " OR (A1.A_TAIOUBUNRUI_NM IS NULL"
        + " AND A2.A_TAIOUBUNRUI_NM IS NULL)))"
        + " AND A2.A_SNAP_GID = ?"
        + " AND A2.A_KEIHO_SIBT_CD = ?"
        + " AND M2.A_KEISOKU_GID = A2.A_KEISOKU_GID"
        + " AND S2.A_SETTEISBT_CD(+) = M2.A_SETTEISBT_CD"
        + " AND C21.A_MULTCODE_ID(+) = ?"
        + " AND C21.A_CODE_PROP(+) = A2.A_KYOYU_FLG"
        + " AND C21.A_YUKO_FROM_DT(+) <= ?"
        + " AND C21.A_YUKO_END_DT(+) > ?"
        + " AND C23.A_MULTCODE_ID(+) = ?"
        + " AND C23.A_CODE_PROP(+) = M2.A_KEISOKU_ERR_CD"
        + " AND C23.A_YUKO_FROM_DT(+) <= ?"
        //v2_2-28 変更行
        //+ " AND C23.A_YUKO_END_DT(+) > ?";
        + " AND C23.A_YUKO_END_DT(+) > ?"
        //v2_2-28 追加開始
        + " AND C24.A_MULTCODE_ID(+) = ?"
        + " AND C24.A_CODE_PROP(+) = M2.A_SETTEI_JYOTAISBT_CD"
        + " AND C24.A_YUKO_FROM_DT(+) <= ?"
        + " AND C24.A_YUKO_END_DT(+) > ?";
        //v2_2-28 追加終了

    /**
     * SQL（パターン３－２：時間しきい値警報）です。
     */
    private static final String SQL_32 = "SELECT "
        //v2_2-15,28 変更行
        //+ HINT
        + HINT_32
        + " A2.A_SOTI_ID SOTI_ID"
        + ", NULL MOT_KHATU_DT"
        + ", NULL MOT_KEIHOU_CD"
        + ", NULL MOT_KEIHOU_NM"
        + ", NULL MOT_KEIHOUSBT_CD"
        + ", NULL MOT_KEIHOUSBT_NM"
        + ", NULL MOT_KEIHODT_SBT"
        + ", NULL MOT_KEIHO_SIBT_CD"
        + ", NULL MOT_TAIOUBUNRUI_CD"
        + ", NULL MOT_TAIOUBUNRUI_NM"
        + ", NULL MOT_KYOYU_FLG_NM"
        + ", NULL MOT_KEISOKUTANSISBT_CD"
        + ", NULL MOT_SETTEISBT1_NM"
        + ", NULL MOT_SETTEISBT2_NM"
        + ", NULL MOT_SETTEI1"
        + ", NULL MOT_SETTEI2"
        + ", NULL MOT_KEISOKUTANI_CD"
        + ", NULL MOT_KEISOKUTANI_NM"
        + ", NULL MOT_KYOKUSEI"
        + ", NULL MOT_KEISOKU_ERR_CD"
        + ", NULL MOT_KEISOKU_ERR_NM"
        //v2_2-28 追加開始
        + ", NULL MOT_SETTEI_JYOTAISBT_CD"
        + ", NULL MOT_SETTEI_JYOTAISBT_NM"
        //v2_2-28 追加終了
        //v2_2-15 変更行
        //+ ", TO_CHAR(A2.A_KHATU_DT, 'YYYY/MM/DD HH24:MI') SAK_KHATU_DT"
        + ", TO_CHAR(A2.A_KHATU_DT, 'YYYY/MM/DD HH24:MI:SS') SAK_KHATU_DT"
        + ", A2.A_KEIHOU_CD SAK_KEIHOU_CD"
        + ", A2.A_KEIHOU_NM SAK_KEIHOU_NM"
        + ", A2.A_KEIHOUSBT_CD SAK_KEIHOUSBT_CD"
        + ", A2.A_KEIHOUSBT_NM SAK_KEIHOUSBT_NM"
        + ", A2.A_KEIHODT_SBT SAK_KEIHODT_SBT"
        + ", A2.A_KEIHO_SIBT_CD SAK_KEIHO_SIBT_CD"
        + ", A2.A_TAIOUBUNRUI_CD SAK_TAIOUBUNRUI_CD"
        + ", CASE"
        + " WHEN A2.A_TAIOUBUNRUI_CD IS NULL THEN NVL(A2.A_TAIOUBUNRUI_NM, '－')"
        + " ELSE NVL(A2.A_TAIOUBUNRUI_NM, '？？？？？？？？？？？？？？？')"
        + " END SAK_TAIOUBUNRUI_NM"
        + ", NVL(C21.A_CODE_PROP1, '？？？？') SAK_KYOYU_FLG_NM"
        + ", NULL SAK_KEISOKUTANSISBT_CD"
        + ", NVL(S21.A_SETTEISBT_NM, '？？？？') SAK_SETTEISBT1_NM"
        + ", NVL(S22.A_SETTEISBT_NM, '？？？？') SAK_SETTEISBT2_NM"
        + ", T2.A_TM1_VALUE SAK_SETTEI1"
        + ", T2.A_TM2_VALUE SAK_SETTEI2"
        + ", NULL SAK_KEISOKUTANI_CD"
        + ", 'H' SAK_KEISOKUTANI_NM"
        + ", NULL SAK_KYOKUSEI"
        + ", NULL SAK_KEISOKU_ERR_CD"
        + ", NULL SAK_KEISOKU_ERR_NM"
        //v2_2-28 追加開始
        + ", NULL SAK_SETTEI_JYOTAISBT_CD"
        + ", NULL SAK_SETTEI_JYOTAISBT_NM"
        //v2_2-28 追加終了
        + " FROM E_KEIHO_SNAP A2"
        + ", E_MULTIPURP_CODE C21"
        + ", E_SETTEI_SBT S21"
        + ", E_SETTEI_SBT S22"
        + ", E_TIME_SIKI T2"
        + " WHERE NOT EXISTS ("
        //v2_2-15,28 変更開始
        //+ " SELECT A_SNAP_GID"
        + " SELECT "
        + HINT_A1 
        + " A_SNAP_GID"
        //v2_2-15,28 変更終了
        + " FROM E_KEIHO_SNAP A1"
        + " WHERE A1.A_SNAP_GID = ?"
        + " AND A1.A_KEIHO_SIBT_CD = ?"
        + " AND A2.A_SOTI_ID = A1.A_SOTI_ID"
        + " AND A2.A_KEIHOUSBT_NM = A1.A_KEIHOUSBT_NM"
        + " AND A2.A_KEIHOU_NM = A1.A_KEIHOU_NM"
        + " AND A2.A_KYOYU_FLG = A1.A_KYOYU_FLG"
        + " AND ((A2.A_TAIOUBUNRUI_NM = A1.A_TAIOUBUNRUI_NM)"
        + " OR (A1.A_TAIOUBUNRUI_NM IS NULL"
        + " AND A2.A_TAIOUBUNRUI_NM IS NULL)))"
        + " AND A2.A_SNAP_GID = ?"
        + " AND A2.A_KEIHO_SIBT_CD = ?"
        + " AND T2.A_KEIHO_ID = A2.A_KEIHO_ID"
        + " AND S21.A_SETTEISBT_CD(+) = T2.A_SETTEISBT_CD1"
        + " AND S22.A_SETTEISBT_CD(+) = T2.A_SETTEISBT_CD2"
        + " AND C21.A_MULTCODE_ID(+) = ?"
        + " AND C21.A_CODE_PROP(+) = A2.A_KYOYU_FLG"
        + " AND C21.A_YUKO_FROM_DT(+) <= ?"
        + " AND C21.A_YUKO_END_DT(+) > ?";

    /**
     * SQL（パターン３－３：しきい値以外の警報）です。
     */
    private static final String SQL_33 = "SELECT "
        //v2_2-15,28 変更行
        //+ HINT
        + HINT_33
        + " A2.A_SOTI_ID SOTI_ID"
        + ", NULL MOT_KHATU_DT"
        + ", NULL MOT_KEIHOU_CD"
        + ", NULL MOT_KEIHOU_NM"
        + ", NULL MOT_KEIHOUSBT_CD"
        + ", NULL MOT_KEIHOUSBT_NM"
        + ", NULL MOT_KEIHODT_SBT"
        + ", NULL MOT_KEIHO_SIBT_CD"
        + ", NULL MOT_TAIOUBUNRUI_CD"
        + ", NULL MOT_TAIOUBUNRUI_NM"
        + ", NULL MOT_KYOYU_FLG_NM"
        + ", NULL MOT_KEISOKUTANSISBT_CD"
        + ", NULL MOT_SETTEISBT1_NM"
        + ", NULL MOT_SETTEISBT2_NM"
        + ", NULL MOT_SETTEI1"
        + ", NULL MOT_SETTEI2"
        + ", NULL MOT_KEISOKUTANI_CD"
        + ", NULL MOT_KEISOKUTANI_NM"
        + ", NULL MOT_KYOKUSEI"
        + ", NULL MOT_KEISOKU_ERR_CD"
        + ", NULL MOT_KEISOKU_ERR_NM"
        //v2_2-28 追加開始
        + ", NULL MOT_SETTEI_JYOTAISBT_CD"
        + ", NULL MOT_SETTEI_JYOTAISBT_NM"
        //v2_2-28 追加終了
        //v2_2-15 変更行
        //+ ", TO_CHAR(A2.A_KHATU_DT, 'YYYY/MM/DD HH24:MI') SAK_KHATU_DT"
        + ", TO_CHAR(A2.A_KHATU_DT, 'YYYY/MM/DD HH24:MI:SS') SAK_KHATU_DT"
        + ", A2.A_KEIHOU_CD SAK_KEIHOU_CD"
        + ", A2.A_KEIHOU_NM SAK_KEIHOU_NM"
        + ", A2.A_KEIHOUSBT_CD SAK_KEIHOUSBT_CD"
        + ", A2.A_KEIHOUSBT_NM SAK_KEIHOUSBT_NM"
        + ", A2.A_KEIHODT_SBT SAK_KEIHODT_SBT"
        + ", A2.A_KEIHO_SIBT_CD SAK_KEIHO_SIBT_CD"
        + ", A2.A_TAIOUBUNRUI_CD SAK_TAIOUBUNRUI_CD"
        + ", CASE"
        + " WHEN A2.A_TAIOUBUNRUI_CD IS NULL THEN NVL(A2.A_TAIOUBUNRUI_NM, '－')"
        + " ELSE NVL(A2.A_TAIOUBUNRUI_NM, '？？？？？？？？？？？？？？？')"
        + " END SAK_TAIOUBUNRUI_NM"
        + ", NVL(C21.A_CODE_PROP1, '？？？？') SAK_KYOYU_FLG_NM"
        + ", NULL SAK_KEISOKUTANSISBT_CD"
        + ", NULL SAK_SETTEISBT1_NM"
        + ", NULL SAK_SETTEISBT2_NM"
        + ", NULL SAK_SETTEI1"
        + ", NULL SAK_SETTEI2"
        + ", NULL SAK_KEISOKUTANI_CD"
        + ", NULL SAK_KEISOKUTANI_NM"
        + ", NULL SAK_KYOKUSEI"
        + ", NULL SAK_KEISOKU_ERR_CD"
        + ", NULL SAK_KEISOKU_ERR_NM"
        //v2_2-28 追加開始
        + ", NULL SAK_SETTEI_JYOTAISBT_CD"
        + ", NULL SAK_SETTEI_JYOTAISBT_NM"
        //v2_2-28 追加終了
        + " FROM E_KEIHO_SNAP A2"
        + ", E_MULTIPURP_CODE C21"
        + " WHERE NOT EXISTS ("
        //v2_2-15,28 変更開始
        //+ " SELECT A_SNAP_GID"
        + " SELECT "
        + HINT_A1 
        + " A_SNAP_GID"
        //v2_2-15,28 変更終了
        + " FROM E_KEIHO_SNAP A1"
        + " WHERE A1.A_SNAP_GID = ?"
        + " AND A1.A_KEIHO_SIBT_CD NOT IN (?, ?)"
        + " AND A2.A_SOTI_ID = A1.A_SOTI_ID"
        + " AND A2.A_KEIHOUSBT_NM = A1.A_KEIHOUSBT_NM"
        + " AND A2.A_KEIHOU_NM = A1.A_KEIHOU_NM"
        + " AND A2.A_KYOYU_FLG = A1.A_KYOYU_FLG"
        + " AND ((A2.A_TAIOUBUNRUI_NM = A1.A_TAIOUBUNRUI_NM)"
        + " OR (A1.A_TAIOUBUNRUI_NM IS NULL"
        + " AND A2.A_TAIOUBUNRUI_NM IS NULL)))"
        + " AND A2.A_SNAP_GID = ?"
        + " AND A2.A_KEIHO_SIBT_CD NOT IN (?, ?)"
        + " AND C21.A_MULTCODE_ID(+) = ?"
        + " AND C21.A_CODE_PROP(+) = A2.A_KYOYU_FLG"
        + " AND C21.A_YUKO_FROM_DT(+) <= ?"
        + " AND C21.A_YUKO_END_DT(+) > ?";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public AlarmSnapInfoGetDAO(String userId) {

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

        //v2_2-15,28 変更開始
        //sb.append(SQL_11);
        //sb.append(" UNION ");
        //sb.append(SQL_12);
        //sb.append(" UNION ");
        //sb.append(SQL_13);
        //sb.append(" UNION ");
        //sb.append(SQL_21);
        //sb.append(" UNION ");
        //sb.append(SQL_22);
        //sb.append(" UNION ");
        //sb.append(SQL_23);
        //sb.append(" UNION ");
        //sb.append(SQL_31);
        //sb.append(" UNION ");
        //sb.append(SQL_32);
        //sb.append(" UNION ");
        //sb.append(SQL_33);
        
        sb.append(SQL_11);
        sb.append(" UNION ALL ");
        sb.append(SQL_12);
        sb.append(" UNION ALL ");
        sb.append(SQL_13);
        sb.append(" UNION ALL ");
        sb.append(SQL_21);
        sb.append(" UNION ALL ");
        sb.append(SQL_22);
        sb.append(" UNION ALL ");
        sb.append(SQL_23);
        sb.append(" UNION ALL ");
        sb.append(SQL_31);
        sb.append(" UNION ALL ");
        sb.append(SQL_32);
        sb.append(" UNION ALL ");
        sb.append(SQL_33);
        //v2_2-15,28 変更終了
        sb.append(" ORDER BY SOTI_ID");
        sb.append(", MOT_KEIHOUSBT_CD");
        sb.append(", MOT_KHATU_DT DESC");
        sb.append(", MOT_KEIHOU_CD");
        sb.append(", SAK_KEIHOUSBT_CD");
        sb.append(", SAK_KHATU_DT DESC");
        sb.append(", SAK_KEIHOU_CD");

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

        SnapInfoGetReqBO paramBO = (SnapInfoGetReqBO) bo;
        int index = 0;

        // パターン1-1
        ps.setLong(++index, paramBO.getSnapGid1());                 // スナップグループ管理ID1
        ps.setInt(++index, KeihoSibtCdConstants.MEAS_THRESHOLD);    // 警報識別CD：計測しきい値警報
        ps.setLong(++index, paramBO.getSnapGid2());                 // スナップグループ管理ID2
        ps.setInt(++index, KeihoSibtCdConstants.MEAS_THRESHOLD);    // 警報識別CD：計測しきい値警報
        ps.setString(++index, MultipurpCodeManager.COMMON_ALARM);   // "001008"（共有警報編集文字列）
        ps.setTimestamp(++index, paramBO.getKirokuMdt1());          // 記録日時１
        ps.setTimestamp(++index, paramBO.getKirokuMdt1());          // 記録日時１
        ps.setString(++index, MultipurpCodeManager.MEAS_VALUE_ERROR);   // "001002"（計測値エラー編集文字列）
        ps.setTimestamp(++index, paramBO.getKirokuMdt1());          // 記録日時１
        ps.setTimestamp(++index, paramBO.getKirokuMdt1());          // 記録日時１
        //v2_2-28 追加開始
        ps.setString(++index, MultipurpCodeManager.SETUP_VALUE_STAT);   // "004006"（設定値状態識別）
        ps.setTimestamp(++index, paramBO.getKirokuMdt1());          // 記録日時１
        ps.setTimestamp(++index, paramBO.getKirokuMdt1());          // 記録日時１
        //v2_2-28 追加終了
        ps.setString(++index, MultipurpCodeManager.COMMON_ALARM);   // "001008"（共有警報編集文字列）
        ps.setTimestamp(++index, paramBO.getKirokuMdt2());          // 記録日時２
        ps.setTimestamp(++index, paramBO.getKirokuMdt2());          // 記録日時２
        ps.setString(++index, MultipurpCodeManager.MEAS_VALUE_ERROR);   // "001002"（計測値エラー編集文字列）
        ps.setTimestamp(++index, paramBO.getKirokuMdt2());          // 記録日時２
        ps.setTimestamp(++index, paramBO.getKirokuMdt2());          // 記録日時２
        //v2_2-28 追加開始
        ps.setString(++index, MultipurpCodeManager.SETUP_VALUE_STAT);   // "004006"（設定値状態識別）
        ps.setTimestamp(++index, paramBO.getKirokuMdt2());          // 記録日時２
        ps.setTimestamp(++index, paramBO.getKirokuMdt2());          // 記録日時２
        //v2_2-28 追加終了

        // パターン1-2
        ps.setLong(++index, paramBO.getSnapGid1());                 // スナップグループ管理ID1
        ps.setInt(++index, KeihoSibtCdConstants.TIME_THRESHOLD);    // 警報識別CD：時間しきい値警報
        ps.setLong(++index, paramBO.getSnapGid2());                 // スナップグループ管理ID2
        ps.setInt(++index, KeihoSibtCdConstants.TIME_THRESHOLD);    // 警報識別CD：時間しきい値警報
        ps.setString(++index, MultipurpCodeManager.COMMON_ALARM);   // "001008"（共有警報編集文字列）
        ps.setTimestamp(++index, paramBO.getKirokuMdt1());          // 記録日時１
        ps.setTimestamp(++index, paramBO.getKirokuMdt1());          // 記録日時１
        ps.setString(++index, MultipurpCodeManager.COMMON_ALARM);   // "001008"（共有警報編集文字列）
        ps.setTimestamp(++index, paramBO.getKirokuMdt2());          // 記録日時２
        ps.setTimestamp(++index, paramBO.getKirokuMdt2());          // 記録日時２

        // パターン1-3
        ps.setLong(++index, paramBO.getSnapGid1());                 // スナップグループ管理ID1
        ps.setInt(++index, KeihoSibtCdConstants.MEAS_THRESHOLD);    // 警報識別CD：計測しきい値警報
        ps.setInt(++index, KeihoSibtCdConstants.TIME_THRESHOLD);    // 警報識別CD：時間しきい値警報
        ps.setLong(++index, paramBO.getSnapGid2());                 // スナップグループ管理ID2
        ps.setInt(++index, KeihoSibtCdConstants.MEAS_THRESHOLD);    // 警報識別CD：計測しきい値警報
        ps.setInt(++index, KeihoSibtCdConstants.TIME_THRESHOLD);    // 警報識別CD：時間しきい値警報
        ps.setString(++index, MultipurpCodeManager.COMMON_ALARM);   // "001008"（共有警報編集文字列）
        ps.setTimestamp(++index, paramBO.getKirokuMdt1());          // 記録日時１
        ps.setTimestamp(++index, paramBO.getKirokuMdt1());          // 記録日時１
        ps.setString(++index, MultipurpCodeManager.COMMON_ALARM);   // "001008"（共有警報編集文字列）
        ps.setTimestamp(++index, paramBO.getKirokuMdt2());          // 記録日時２
        ps.setTimestamp(++index, paramBO.getKirokuMdt2());          // 記録日時２

        // パターン2-1
        ps.setLong(++index, paramBO.getSnapGid1());                 // スナップグループ管理ID1
        ps.setInt(++index, KeihoSibtCdConstants.MEAS_THRESHOLD);    // 警報識別CD：計測しきい値警報
        ps.setLong(++index, paramBO.getSnapGid2());                 // スナップグループ管理ID2
        ps.setInt(++index, KeihoSibtCdConstants.MEAS_THRESHOLD);    // 警報識別CD：計測しきい値警報
        ps.setString(++index, MultipurpCodeManager.COMMON_ALARM);   // "001008"（共有警報編集文字列）
        ps.setTimestamp(++index, paramBO.getKirokuMdt1());          // 記録日時１
        ps.setTimestamp(++index, paramBO.getKirokuMdt1());          // 記録日時１
        ps.setString(++index, MultipurpCodeManager.MEAS_VALUE_ERROR);   // "001002"（計測値エラー編集文字列）
        ps.setTimestamp(++index, paramBO.getKirokuMdt1());          // 記録日時１
        ps.setTimestamp(++index, paramBO.getKirokuMdt1());          // 記録日時１
        //v2_2-28 追加開始
        ps.setString(++index, MultipurpCodeManager.SETUP_VALUE_STAT);   // "004006"（設定値状態識別）
        ps.setTimestamp(++index, paramBO.getKirokuMdt1());          // 記録日時１
        ps.setTimestamp(++index, paramBO.getKirokuMdt1());          // 記録日時１
        //v2_2-28 追加終了

        // パターン2-2
        ps.setLong(++index, paramBO.getSnapGid1());                 // スナップグループ管理ID1
        ps.setInt(++index, KeihoSibtCdConstants.TIME_THRESHOLD);    // 警報識別CD：時間しきい値警報
        ps.setLong(++index, paramBO.getSnapGid2());                 // スナップグループ管理ID2
        ps.setInt(++index, KeihoSibtCdConstants.TIME_THRESHOLD);    // 警報識別CD：時間しきい値警報
        ps.setString(++index, MultipurpCodeManager.COMMON_ALARM);   // "001008"（共有警報編集文字列）
        ps.setTimestamp(++index, paramBO.getKirokuMdt1());          // 記録日時１
        ps.setTimestamp(++index, paramBO.getKirokuMdt1());          // 記録日時１

        // パターン2-3
        ps.setLong(++index, paramBO.getSnapGid1());                 // スナップグループ管理ID1
        ps.setInt(++index, KeihoSibtCdConstants.MEAS_THRESHOLD);    // 警報識別CD：計測しきい値警報
        ps.setInt(++index, KeihoSibtCdConstants.TIME_THRESHOLD);    // 警報識別CD：時間しきい値警報
        ps.setLong(++index, paramBO.getSnapGid2());                 // スナップグループ管理ID2
        ps.setInt(++index, KeihoSibtCdConstants.MEAS_THRESHOLD);    // 警報識別CD：計測しきい値警報
        ps.setInt(++index, KeihoSibtCdConstants.TIME_THRESHOLD);    // 警報識別CD：時間しきい値警報
        ps.setString(++index, MultipurpCodeManager.COMMON_ALARM);   // "001008"（共有警報編集文字列）
        ps.setTimestamp(++index, paramBO.getKirokuMdt1());          // 記録日時１
        ps.setTimestamp(++index, paramBO.getKirokuMdt1());          // 記録日時１

        // パターン3-1
        ps.setLong(++index, paramBO.getSnapGid1());                 // スナップグループ管理ID1
        ps.setInt(++index, KeihoSibtCdConstants.MEAS_THRESHOLD);    // 警報識別CD：計測しきい値警報
        ps.setLong(++index, paramBO.getSnapGid2());                 // スナップグループ管理ID2
        ps.setInt(++index, KeihoSibtCdConstants.MEAS_THRESHOLD);    // 警報識別CD：計測しきい値警報
        ps.setString(++index, MultipurpCodeManager.COMMON_ALARM);   // "001008"（共有警報編集文字列）
        ps.setTimestamp(++index, paramBO.getKirokuMdt2());          // 記録日時２
        ps.setTimestamp(++index, paramBO.getKirokuMdt2());          // 記録日時２
        ps.setString(++index, MultipurpCodeManager.MEAS_VALUE_ERROR);   // "001002"（計測値エラー編集文字列）
        ps.setTimestamp(++index, paramBO.getKirokuMdt2());          // 記録日時２
        ps.setTimestamp(++index, paramBO.getKirokuMdt2());          // 記録日時２
        //v2_2-28 追加開始
        ps.setString(++index, MultipurpCodeManager.SETUP_VALUE_STAT);   // "004006"（設定値状態識別）
        ps.setTimestamp(++index, paramBO.getKirokuMdt2());          // 記録日時２
        ps.setTimestamp(++index, paramBO.getKirokuMdt2());          // 記録日時２
        //v2_2-28 追加終了

        // パターン3-2
        ps.setLong(++index, paramBO.getSnapGid1());                 // スナップグループ管理ID1
        ps.setInt(++index, KeihoSibtCdConstants.TIME_THRESHOLD);    // 警報識別CD：時間しきい値警報
        ps.setLong(++index, paramBO.getSnapGid2());                 // スナップグループ管理ID2
        ps.setInt(++index, KeihoSibtCdConstants.TIME_THRESHOLD);    // 警報識別CD：時間しきい値警報
        ps.setString(++index, MultipurpCodeManager.COMMON_ALARM);   // "001008"（共有警報編集文字列）
        ps.setTimestamp(++index, paramBO.getKirokuMdt2());          // 記録日時２
        ps.setTimestamp(++index, paramBO.getKirokuMdt2());          // 記録日時２

        // パターン3-3
        ps.setLong(++index, paramBO.getSnapGid1());                 // スナップグループ管理ID1
        ps.setInt(++index, KeihoSibtCdConstants.MEAS_THRESHOLD);    // 警報識別CD：計測しきい値警報
        ps.setInt(++index, KeihoSibtCdConstants.TIME_THRESHOLD);    // 警報識別CD：時間しきい値警報
        ps.setLong(++index, paramBO.getSnapGid2());                 // スナップグループ管理ID2
        ps.setInt(++index, KeihoSibtCdConstants.MEAS_THRESHOLD);    // 警報識別CD：計測しきい値警報
        ps.setInt(++index, KeihoSibtCdConstants.TIME_THRESHOLD);    // 警報識別CD：時間しきい値警報
        ps.setString(++index, MultipurpCodeManager.COMMON_ALARM);   // "001008"（共有警報編集文字列）
        ps.setTimestamp(++index, paramBO.getKirokuMdt2());          // 記録日時２
        ps.setTimestamp(++index, paramBO.getKirokuMdt2());          // 記録日時２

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

            AlarmSnapInfoGetRsltBO record = new AlarmSnapInfoGetRsltBO();
            ResultSetWrap wrap = new ResultSetWrap(rs);

            record.setSotiId(rs.getString("SOTI_ID"));
            record.setMotKhatuDt(rs.getString("MOT_KHATU_DT"));
            record.setMotKeihouCd(wrap.getIntNull("MOT_KEIHOU_CD"));
            record.setMotKeihouNm(rs.getString("MOT_KEIHOU_NM"));
            record.setMotKeihousbtCd(wrap.getIntNull("MOT_KEIHOUSBT_CD"));
            record.setMotKeihousbtNm(rs.getString("MOT_KEIHOUSBT_NM"));
            record.setMotKeihodtSbt(wrap.getIntNull("MOT_KEIHODT_SBT"));
            record.setMotKeihoSibtCd(wrap.getIntNull("MOT_KEIHO_SIBT_CD"));
            record.setMotTaioubunruiCd(wrap.getIntNull("MOT_TAIOUBUNRUI_CD"));
            record.setMotTaioubunruiNm(rs.getString("MOT_TAIOUBUNRUI_NM"));
            record.setMotKyoyuFlgNm(rs.getString("MOT_KYOYU_FLG_NM"));
            record.setMotKeisokutansisbtCd(wrap.getIntNull("MOT_KEISOKUTANSISBT_CD"));
            record.setMotSetteisbt1Nm(rs.getString("MOT_SETTEISBT1_NM"));
            record.setMotSetteisbt2Nm(rs.getString("MOT_SETTEISBT2_NM"));
            record.setMotSettei1(rs.getBigDecimal("MOT_SETTEI1"));
            record.setMotSettei2(rs.getBigDecimal("MOT_SETTEI2"));
            record.setMotKeisokutaniCd(wrap.getIntNull("MOT_KEISOKUTANI_CD"));
            record.setMotKeisokutaniNm(rs.getString("MOT_KEISOKUTANI_NM"));
            record.setMotKyokusei(rs.getString("MOT_KYOKUSEI"));
            record.setMotKeisokuErrCd(wrap.getIntNull("MOT_KEISOKU_ERR_CD"));
            record.setMotKeisokuErrNm(rs.getString("MOT_KEISOKU_ERR_NM"));
            //v2_2-28 追加開始
            record.setMotSetteiJyotaiSbtCd(wrap.getIntNull("MOT_SETTEI_JYOTAISBT_CD"));
            record.setMotSetteiJyotaiSbtNm(rs.getString("MOT_SETTEI_JYOTAISBT_NM"));
            //v2_2-28 追加終了
            record.setSakKhatuDt(rs.getString("SAK_KHATU_DT"));
            record.setSakKeihouCd(wrap.getIntNull("SAK_KEIHOU_CD"));
            record.setSakKeihouNm(rs.getString("SAK_KEIHOU_NM"));
            record.setSakKeihousbtCd(wrap.getIntNull("SAK_KEIHOUSBT_CD"));
            record.setSakKeihousbtNm(rs.getString("SAK_KEIHOUSBT_NM"));
            record.setSakKeihodtSbt(wrap.getIntNull("SAK_KEIHODT_SBT"));
            record.setSakKeihoSibtCd(wrap.getIntNull("SAK_KEIHO_SIBT_CD"));
            record.setSakTaioubunruiCd(wrap.getIntNull("SAK_TAIOUBUNRUI_CD"));
            record.setSakTaioubunruiNm(rs.getString("SAK_TAIOUBUNRUI_NM"));
            record.setSakKyoyuFlgNm(rs.getString("SAK_KYOYU_FLG_NM"));
            record.setSakKeisokutansisbtCd(wrap.getIntNull("SAK_KEISOKUTANSISBT_CD"));
            record.setSakSetteisbt1Nm(rs.getString("SAK_SETTEISBT1_NM"));
            record.setSakSetteisbt2Nm(rs.getString("SAK_SETTEISBT2_NM"));
            record.setSakSettei1(rs.getBigDecimal("SAK_SETTEI1"));
            record.setSakSettei2(rs.getBigDecimal("SAK_SETTEI2"));
            record.setSakKeisokutaniCd(wrap.getIntNull("SAK_KEISOKUTANI_CD"));
            record.setSakKeisokutaniNm(rs.getString("SAK_KEISOKUTANI_NM"));
            record.setSakKyokusei(rs.getString("SAK_KYOKUSEI"));
            record.setSakKeisokuErrCd(wrap.getIntNull("SAK_KEISOKU_ERR_CD"));
            record.setSakKeisokuErrNm(rs.getString("SAK_KEISOKU_ERR_NM"));
            //v2_2-28 追加開始
            record.setSakSetteiJyotaiSbtCd(wrap.getIntNull("SAK_SETTEI_JYOTAISBT_CD"));
            record.setSakSetteiJyotaiSbtNm(rs.getString("SAK_SETTEI_JYOTAISBT_NM"));
            //v2_2-28 追加終了

            lst.add(record);
        }
        return lst;
    }
}

/*
 * $Log: AlarmSnapInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
