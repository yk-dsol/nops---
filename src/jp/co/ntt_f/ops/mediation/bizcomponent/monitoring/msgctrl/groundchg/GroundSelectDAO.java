package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.msgctrl.groundchg;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.message.eis.IEisListItem;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.eis.mure.items.GroundInfo;
import jp.co.ntt_f.ops.message.eis.node.group.GroundAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.items.AutoDevFlg;
//v3_2-35 削除行
//import jp.co.ntt_f.ops.message.eis.node.items.AutoTaioFlg;
import jp.co.ntt_f.ops.message.eis.node.items.BillId;
import jp.co.ntt_f.ops.message.eis.node.items.BillRid;
import jp.co.ntt_f.ops.message.eis.node.items.BlrankCd;
import jp.co.ntt_f.ops.message.eis.node.items.ChikiId;
import jp.co.ntt_f.ops.message.eis.node.items.EigyoCd;
import jp.co.ntt_f.ops.message.eis.node.items.EigyoRid;
import jp.co.ntt_f.ops.message.eis.node.items.FloorCd;
import jp.co.ntt_f.ops.message.eis.node.items.FloorNm;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoMskFlg;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoSibtCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoSistCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouNm;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouSbtCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouSbtNm;
import jp.co.ntt_f.ops.message.eis.node.items.KsouchiRid;
import jp.co.ntt_f.ops.message.eis.node.items.MacroFlg;
import jp.co.ntt_f.ops.message.eis.node.items.ScCd;
import jp.co.ntt_f.ops.message.eis.node.items.ScRid;
import jp.co.ntt_f.ops.message.eis.node.items.SinsetuFlg;
import jp.co.ntt_f.ops.message.eis.node.items.SisnjgbuCd;
import jp.co.ntt_f.ops.message.eis.node.items.SisnjghbCd;
import jp.co.ntt_f.ops.message.eis.node.items.SisnjgshCd;
import jp.co.ntt_f.ops.message.eis.node.items.SisnjgshRid;
import jp.co.ntt_f.ops.message.eis.node.items.SisnkaiCd;
import jp.co.ntt_f.ops.message.eis.node.items.SisnkaiRid;
import jp.co.ntt_f.ops.message.eis.node.items.SitenCd;
import jp.co.ntt_f.ops.message.eis.node.items.SitenRid;
import jp.co.ntt_f.ops.message.eis.node.items.SotiId;
//v3_2-35 削除開始
//import jp.co.ntt_f.ops.message.eis.node.items.TaioubunruiCd;
//import jp.co.ntt_f.ops.message.eis.node.items.TaioubunruiNm;
//v3_2-35 削除終了
import jp.co.ntt_f.ops.message.eis.node.items.TidenMskFlg;
import jp.co.ntt_f.ops.message.eis.node.items.TikitansiSbtCd;
import jp.co.ntt_f.ops.message.eis.node.items.TmValue;
import jp.co.ntt_f.ops.message.eis.node.items.UnitSu;
import jp.co.ntt_f.ops.message.eis.node.items.XferId;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 地気情報検索クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/12/27 CWK2-0249 対応。
 *            2006/01/25 CWK2-0003 SI3 対応。
 *            2008/01/11 v3_2-16,35 変更。
 *            2012/07/31 CWII-1503 SIバグ修正。
 *            2012/12/11 CWII-1796 SIバグ修正。</p>
 * <p>Copyright(c) 2005,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 * @author 2008/01/11 李 哲換 v3_2-16,35 変更
 * @author 2012/07/31 林 範そく CWII-1503 SIバグ修正
 * @author 2012/12/11 水野 陽一 CWII-1796 SIバグ修正
 */
final class GroundSelectDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GroundSelectDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 時間しきい値対象を表すフラグです。
     */
    private static final int TM_FLG_TAISHO = 1;

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "地気情報取得処理";

    /**
     * ヒント句です。
     */
    //v3_2-35 修正開始
    //private static final String HINT = DBUtil.createSelHint(
    //        "USE_NL(SOTI_SISNJGSH GROUND_NAIYO E_STFOOR GROUND_SBT TM1_SBT TM2_SBT GROUND_TAIO TM1_TAIO TM2_TAIO"
    //        + " CHIKI_GROUND E_SOTI E_XFER SOTI_SISNKAI E_SC SOTI_SISNJGSH E_SITEN E_EIGYO E_KIKIBILL BILL_SISNKAI)"
    //        + " INDEX(E_XFER E_XFER_N1) INDEX(CHIKI_GROUND E_CHIKI_N1) INDEX(E_KIKIBILL E_KIKIBILL_N1)"
    //        + " INDEX(GROUND_SBT E_KEIHOUSBT_P) INDEX(GROUND_NAIYO E_KEIHOU_NAIYO_P) INDEX(GROUND_TAIO E_TAIO_BUNRUI_P)"
    //        + " INDEX(E_SOTI E_SOTI_N1) INDEX(E_SITEN E_SITEN_N1) INDEX(E_EIGYO E_EIGYO_N1) INDEX(E_SC E_SC_N1)"
    //        + " INDEX(BILL_SISNKAI E_SISNKAI_N1) INDEX(SOTI_SISNKAI E_SISNKAI_N2) INDEX(SOTI_SISNJGSH E_SISNJGSH_N1)"
    //        + " INDEX(E_STFOOR E_STFOOR_P) INDEX(CHIKI_TM1 E_CHIKI_P) INDEX(TM1_SBT E_KEIHOUSBT_P)"
    //        + " INDEX(TM1_TAIO E_TAIO_BUNRUI_P) INDEX(CHIKI_TM2 E_CHIKI_P) INDEX(TM2_SBT E_KEIHOUSBT_P)"
    //        + " INDEX(TM2_TAIO E_TAIO_BUNRUI_P)", "GroundSelectDAO");
    private static final String HINT = DBUtil.createSelHint(
            // CWII-1503 SI 修正行
            //"LEADING(E_XFER) "
            // CWII-1796 SI 修正開始
            // "LEADING(E_XFER CHIKI_GROUND) "
            "LEADING(E_XFER CHIKI_GROUND GROUND_SBT GROUND_NAIYO E_SOTI E_SITEN E_EIGYO E_SC E_KIKIBILL "
            + "BILL_SISNKAI SOTI_SISNKAI SOTI_SISNJGSH E_STFOOR CHIKI_TM1 TM1_SBT CHIKI_TM2 TM2_SBT) "
            // CWII-1796 SI 修正終了
            + "INDEX(E_XFER E_XFER_N1) "
            + "INDEX(CHIKI_GROUND E_CHIKI_N1) "
            + "INDEX(E_KIKIBILL E_KIKIBILL_N1) "
            + "INDEX(GROUND_SBT E_KEIHOUSBT_P) "
            + "INDEX(GROUND_NAIYO E_KEIHOU_NAIYO_P) "
            + "INDEX(E_SOTI E_SOTI_N1) "
            + "INDEX(E_SITEN E_SITEN_N1) "
            + "INDEX(E_EIGYO E_EIGYO_N1) "
            + "INDEX(E_SC E_SC_N1) "
            + "INDEX(BILL_SISNKAI E_SISNKAI_N1) "
            + "INDEX(SOTI_SISNKAI E_SISNKAI_N2) "
            + "INDEX(SOTI_SISNJGSH E_SISNJGSH_N1) "
            + "INDEX(E_STFOOR E_STFOOR_P) "
            + "INDEX(CHIKI_TM1 E_CHIKI_P) "
            + "INDEX(TM1_SBT E_KEIHOUSBT_P) "
            + "INDEX(CHIKI_TM2 E_CHIKI_P) "
            + "INDEX(TM2_SBT E_KEIHOUSBT_P) "
            + "USE_NL(CHIKI_GROUND SOTI_SISNJGSH GROUND_NAIYO E_STFOOR GROUND_SBT "
            // CWII-1796 SI 修正行
            // + "TM1_SBT TM2_SBT CHIKI_TM1 CHIKI_TM2 E_SOTI SOTI_SISNKAI E_SC E_SITEN E_EIGYO "
            + "TM1_SBT TM2_SBT E_SOTI SOTI_SISNKAI E_SC E_SITEN E_EIGYO "
            + "E_KIKIBILL BILL_SISNKAI)", "GroundSelectDAO");
    //v3_2-35 修正終了
    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =

        "SELECT " + HINT
    //      地気情報
         + "   CHIKI_GROUND.A_CHIKI_TERM_NO"         // 地気端子番号

         + " , CHIKI_GROUND.A_CHIKI_ID"              // 地気ＩＤ
         + " , CHIKI_GROUND.A_XFER_ID"               // 情報転送装置ＩＤ
         + " , CHIKI_GROUND.A_SOTI_ID"               // 監視装置ＩＤ
         + " , CHIKI_GROUND.A_KEIHOU_CD"             // 警報内容ＣＤ
         + " , CHIKI_GROUND.A_KEIHOUSBT_CD"          // 警報種別ＣＤ
         + " , CHIKI_GROUND.A_TIKITANSISBT_CD"       // 地気端子種別ＣＤ
         //v3_2-35 削除行
         //+ " , CHIKI_GROUND.A_TAIOUBUNRUI_CD"        // 対応分類ＣＤ
         + " , CHIKI_GROUND.A_TIDENMSK_FLG"          // 停電マスクフラグ
         + " , CHIKI_GROUND.A_KEIHO_MSK_FLG"         // 警報マスクフラグ
         + " , CHIKI_GROUND.A_AUTO_DELIV_FLG"        // 自動配信対象フラグ
         //v3_2-16 削除行
         //+ " , CHIKI_GROUND.A_AUTO_TAIO_FLG"         // 自動対応管理フラグ

         + " , CHIKI_GROUND.A_MACRO_FLG"
         + " , CHIKI_GROUND.A_TM1_FLG"
         + " , CHIKI_GROUND.A_TM2_FLG"

         + " , GROUND_SBT.A_KEIHOUSBT_NM"            // 警報種別名称
         + " , GROUND_NAIYO.A_KEIHOU_NM"             // 警報内容名称
         //v3_2-35 削除行
         //+ " , GROUND_TAIO.A_TAIOUBUNRUI_NM"         // 対応分類名称

    //      監視装置情報
         + " , E_SOTI.A_KSOUCHI_RID"                 // 監視装置履歴ＩＤ
         + " , E_SOTI.A_SITEN_CD"                    // ブロック支店ＣＤ
         + " , E_SOTI.A_EIGYO_CD"                    // 県域支店ＣＤ
         + " , E_SOTI.A_SC_CD"                       // サービスセンタＣＤ
         + " , E_SOTI.A_BILL_ID"                     // ビルＩＤ
         + " , E_SOTI.A_FLOOR_CD"                    // 設置フロアＣＤ
         + " , E_SOTI.A_SISNKAI_CD as SOTI_SISNKAI_CD" // 資産管理会社ＣＤ（監視装置）
         + " , E_SOTI.A_SISNJGHB_CD"                 // 資産管理事業本部ＣＤ（監視装置）
         + " , E_SOTI.A_SISNJGBU_CD"                 // 資産管理事業部ＣＤ（監視装置）
         + " , E_SOTI.A_SISNJGSH_CD"                 // 資産管理事業所ＣＤ（監視装置）

         // ユニット数取得日時＝ＮＵＬＬの場合、ユニット数＝ＮＵＬＬ
         // ユニット数取得日時≠ＮＵＬＬの場合、監視装置のユニット数
         + " , DECODE(E_SOTI.A_UNIT_SYU_MDT, NULL, NULL, E_SOTI.A_UNIT_SU) A_UNIT_SU"    // ユニット数

         + " , E_SOTI.A_SINSETU_FLG"                 // 新設中試験モードフラグ
    //      ビル
         + " , E_KIKIBILL.A_BILL_RID"                // ビル履歴ＩＤ
         + " , E_KIKIBILL.A_BLRANK_CD"               // ビルランクＣＤ
         //v3_2-35 追加行
         + " , E_KIKIBILL.A_SISNKAI_CD AS BILL_SISNKAI_CD"    // 資産管理会社ＣＤ（ビル）
    //      資産管理会社（ビル）
         + " , BILL_SISNKAI.A_SISNKAI_RID as BILL_SISNKAI_RID " // 資産管理会社履歴ＩＤ (ビル)
    //      ブロック支店
         + " , E_SITEN.A_SITEN_RID"                  // ブロック支店履歴ID
    //      県域支店
         + " , E_EIGYO.A_EIGYO_RID"                  // 県域支店履歴ID
    //      サービスセンタ
         + " , E_SC.A_SC_RID"                        // サービスセンタ履歴ID
    //      設置フロア
         + " , E_STFOOR.A_FLOOR_NM"                  // 設置フロア名称
    //      資産管理会社（監視装置）
         + " , SOTI_SISNKAI.A_SISNKAI_RID  as SOTI_SISNKAI_RID " // 資産管理会社履歴ID（監視装置）
    //      資産管理事業所（監視装置）
         + " , SOTI_SISNJGSH.A_SISNJGSH_RID"         // 資産管理事業所履歴ID（監視装置）

         + " , CHIKI_GROUND.A_TM1_VALUE"             // 時間しきい値１設定値
         + " , CHIKI_GROUND.A_TM2_VALUE"             // 時間しきい値２設定値

    //      時間しきい値１情報
         + " , CHIKI_TM1.A_TM1_KHSBT_CD"             // 時間しきい値１警報種別ＣＤ
         //v3_2-35 削除行
         //+ " , CHIKI_TM1.A_TM1_THBRI_CD"             // 時間しきい値１対応分類ＣＤ
         + " , CHIKI_TM1.A_TM1_TMASK_FLG"            // 時間しきい値１停電マスクフラグ
         + " , CHIKI_TM1.A_TM1_MASK_FLG"             // 時間しきい値１作業警報マスクフラグ
         + " , CHIKI_TM1.A_TM1_DELIV_FLG"            // 時間しきい値１自動配信対象フラグ
         //v3_2-16 削除行
         //+ " , CHIKI_TM1.A_TM1_TAIO_FLG"             // 時間しきい値１自動対応管理フラグ
         + " , CHIKI_TM1.A_TM1_MACRO_FLG"            // 時間しきい値１マクロ警報対象フラグ

         + " , TM1_SBT.A_KEIHOUSBT_NM as TM1_KEIHOUSBT_NM" // 警報種別名称
         //v3_2-35 削除行
         //+ " , TM1_TAIO.A_TAIOUBUNRUI_NM as TM1_TAIOUBUNRUI_NM" // 対応分類名称

    //      時間しきい値２情報
         + " , CHIKI_TM2.A_TM2_KHSBT_CD"             // 時間しきい値２警報種別ＣＤ
         //v3_2-35 削除行
         //+ " , CHIKI_TM2.A_TM2_THBRI_CD"             // 時間しきい値２対応分類ＣＤ
         + " , CHIKI_TM2.A_TM2_TMASK_FLG"            // 時間しきい値２停電マスクフラグ
         + " , CHIKI_TM2.A_TM2_MASK_FLG"             // 時間しきい値２作業警報マスクフラグ
         + " , CHIKI_TM2.A_TM2_DELIV_FLG"            // 時間しきい値２自動配信対象フラグ
         //v3_2-16 削除行
         //+ " , CHIKI_TM2.A_TM2_TAIO_FLG"             // 時間しきい値２自動対応管理フラグ
         + " , CHIKI_TM2.A_TM2_MACRO_FLG"            // 時間しきい値２マクロ警報対象フラグ

         + " , TM2_SBT.A_KEIHOUSBT_NM as TM2_KEIHOUSBT_NM" // 警報種別名称
         //v3_2-35 削除行
         //+ " , TM2_TAIO.A_TAIOUBUNRUI_NM as TM2_TAIOUBUNRUI_NM" // 対応分類名称

         + " FROM"
             // 地気情報
         + "     E_CHIKI CHIKI_GROUND"               // 地気情報

         + "     INNER JOIN"
         + "        E_XFER ON"                              // 情報転送装置
         + "         E_XFER.A_XFER_ID = CHIKI_GROUND.A_XFER_ID AND"
         + "         E_XFER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND"
         + "         E_XFER.A_CENTER_DIV_ID = ? AND"
         + "         E_XFER.A_XFERUA_NO = ?"
         + "     INNER JOIN"
         + "         E_KEIHOUSBT GROUND_SBT ON"              // 警報種別
         + "             GROUND_SBT.A_KEIHOUSBT_CD = CHIKI_GROUND.A_KEIHOUSBT_CD"
         + "     INNER JOIN"
         + "         E_KEIHOU_NAIYO GROUND_NAIYO ON"         // 警報内容
         + "             GROUND_NAIYO.A_KEIHOU_CD = CHIKI_GROUND.A_KEIHOU_CD"
         //v3_2-35 削除開始
         //+ "     LEFT JOIN"
         //+ "         E_TAIO_BUNRUI GROUND_TAIO on"          // 対応分類
         //+ "             GROUND_TAIO.A_TAIOUBUNRUI_CD = CHIKI_GROUND.A_TAIOUBUNRUI_CD"
         //v3_2-35 削除終了
         + "     INNER JOIN"
         + "         E_SOTI ON"                              // 監視装置
         + "             E_SOTI.A_SOTI_ID = CHIKI_GROUND.A_SOTI_ID AND"
         + "             E_SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
         + "     INNER JOIN"
         + "         E_SITEN ON"                             // ブロック支店
         + "             E_SITEN.A_SITEN_CD = E_SOTI.A_SITEN_CD AND"
         + "             E_SITEN.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
         + "     INNER JOIN"
         + "         E_EIGYO ON"                            // 県域支店
         + "             E_EIGYO.A_EIGYO_CD = E_SOTI.A_EIGYO_CD AND"
         + "             E_EIGYO.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
         + "     INNER JOIN"
         + "         E_SC ON"                               // サービスセンタ
         + "             E_SC.A_SC_CD = E_SOTI.A_SC_CD AND"
         + "             E_SC.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
         + "     INNER JOIN"
         + "         E_KIKIBILL ON"                          // ビル
         + "             E_KIKIBILL.A_BILL_ID = E_SOTI.A_BILL_ID AND"
         + "             E_KIKIBILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
         + "     INNER JOIN"
         + "         E_SISNKAI BILL_SISNKAI ON"              // 資産管理会社（ビル）
         + "             BILL_SISNKAI.A_SISNKAI_CD = E_KIKIBILL.A_SISNKAI_CD AND"
         + "             BILL_SISNKAI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
         + "     INNER JOIN"
         + "         E_SISNKAI SOTI_SISNKAI ON"              // 資産管理会社（装置）
         + "             SOTI_SISNKAI.A_SISNKAI_CD = E_SOTI.A_SISNKAI_CD AND"
         + "             SOTI_SISNKAI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
         + "     INNER JOIN"
         + "         E_SISNJGSH SOTI_SISNJGSH ON"            // 資産管理事業所（装置）
         + "             SOTI_SISNJGSH.A_SISNJGSH_CD = E_SOTI.A_SISNJGSH_CD AND"
         + "             SOTI_SISNJGSH.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
         + "     INNER JOIN"
         + "         E_STFOOR ON"                           // 設置フロア
         + "             E_STFOOR.A_FLOOR_CD = E_SOTI.A_FLOOR_CD"

             // 時間しきい値１情報
         + "     LEFT JOIN"
         + "         E_CHIKI CHIKI_TM1"                      // 時間しきい値１情報
         + "         INNER JOIN"
         + "             E_KEIHOUSBT TM1_SBT ON"             // 警報種別
         + "                 TM1_SBT.A_KEIHOUSBT_CD = CHIKI_TM1.A_TM1_KHSBT_CD"
         //v3_2-35 削除開始
         //+ "         LEFT JOIN"
         //+ "             E_TAIO_BUNRUI TM1_TAIO on"         // 対応分類
         //+ "                 TM1_TAIO.A_TAIOUBUNRUI_CD = CHIKI_TM1.A_TM1_THBRI_CD"
         //v3_2-35 削除終了
         + "         ON"
         + "             CHIKI_GROUND.A_CHIKI_ID = CHIKI_TM1.A_CHIKI_ID "

             // 時間しきい値２情報
         + "     LEFT JOIN"
         + "         E_CHIKI CHIKI_TM2"                      // 時間しきい値２情報
         + "         INNER JOIN"
         + "             E_KEIHOUSBT TM2_SBT ON"             // 警報種別
         + "                 TM2_SBT.A_KEIHOUSBT_CD = CHIKI_TM2.A_TM2_KHSBT_CD"
         //v3_2-35 削除開始
         //+ "         LEFT JOIN"
         //+ "             E_TAIO_BUNRUI TM2_TAIO on"         // 対応分類
         //+ "                 TM2_TAIO.A_TAIOUBUNRUI_CD = CHIKI_TM2.A_TM2_THBRI_CD"
         //v3_2-35 削除終了
         + "         ON"
         + "             CHIKI_GROUND.A_CHIKI_ID = CHIKI_TM2.A_CHIKI_ID ";

    /**
     * 検索用の SQL 文(ORDER)です。
     */
    private static final String ORDER_SQL =

        " ORDER BY"
        + "      CHIKI_GROUND.A_CHIKI_TERM_NO ";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public GroundSelectDAO(String newUserId) {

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

        GroundRecvInfoBO groundRecvBO = (GroundRecvInfoBO)bo;

        StringBuffer sql = new StringBuffer();
        // select 部
        sql.append(SELECT_SQL);

        // 地気変化電文の場合
        if (groundRecvBO.getGroundInfoList() != null) {

            // where 部
            // 地気情報数分 where 条件に追加
            int maxsize = groundRecvBO.getGroundInfoList().size();

            if (maxsize > 0) {
                sql.append(" WHERE ( ");

                for (int i = 0; i < maxsize; i++) {
                    sql.append("  CHIKI_GROUND.A_CHIKI_TERM_NO = ?");
                    sql.append(" OR ");
                }
                int start = sql.lastIndexOf("OR");
                int end = start + 2;
                sql.delete(start, end);
                sql.append(" )");
            }
        }

        // order 部
        sql.append(ORDER_SQL);

        return sql.toString();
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

        GroundRecvInfoBO groundRecvBO = (GroundRecvInfoBO)bo;

        int index = 0;

        ps.setString(++index, groundRecvBO.getCenterDivId().getValue());
        ps.setShort(++index, groundRecvBO.getReuaNo().getValue());

        IEisListItem groundInfoList = groundRecvBO.getGroundInfoList();

        // 地気変化電文の場合
        if (groundInfoList != null) {

            for (int i = 0; i < groundInfoList.size(); i++) {
                GroundInfo groundInfo = (GroundInfo)groundInfoList.get(i);
                ps.setShort(++index, groundInfo.getGroundTerminalNo());
            }
        }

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
    protected List getResult(ResultSet rs)
                                                            throws SQLException {
        ArrayList lst = new ArrayList();
        ResultSetWrap rsW =  new ResultSetWrap(rs);

        while (rsW.next()) {

            // 地気作業情報
            GroundWorkInfoBO row = new GroundWorkInfoBO();

            // 地気端子番号
            row.setChikiTermNo(rsW.getShortNull("A_CHIKI_TERM_NO"));

            // 地気情報
            ChikiId chikiId = new ChikiId(rsW.getString("A_CHIKI_ID"));
            XferId xferId = new XferId(rsW.getString("A_XFER_ID"));
            SotiId sotiId = new SotiId(rsW.getString("A_SOTI_ID"));
            KeihouCd keihouCd = new KeihouCd(rsW.getIntNull("A_KEIHOU_CD"));
            KeihouSbtCd keihousbtCd = new KeihouSbtCd(rsW.getShortNull("A_KEIHOUSBT_CD"));
            TikitansiSbtCd tikitansisbtCd = new TikitansiSbtCd(rsW.getShortNull("A_TIKITANSISBT_CD"));
            //v3_2-35 削除行
            //TaioubunruiCd taioubunruiCd = new TaioubunruiCd(rsW.getShortNull("A_TAIOUBUNRUI_CD"));
            TidenMskFlg tidenMskFlg = new TidenMskFlg(rsW.getByteNull("A_TIDENMSK_FLG"));
            KeihoMskFlg keihoMskFlg = new KeihoMskFlg(rsW.getByteNull("A_KEIHO_MSK_FLG"));
            AutoDevFlg autoDevFlg = new AutoDevFlg(rsW.getByteNull("A_AUTO_DELIV_FLG"));
            //v3_2-16 削除行
            //AutoTaioFlg autoTaioFlg = new AutoTaioFlg(rsW.getByteNull("A_AUTO_TAIO_FLG"));
            MacroFlg macroFlg = new MacroFlg(rsW.getByteNull("A_MACRO_FLG"));

            KeihouSbtNm keihouSbtNm = new KeihouSbtNm(rsW.getString("A_KEIHOUSBT_NM"));
            KeihouNm keihouNm = new KeihouNm(rsW.getString("A_KEIHOU_NM"));
            //v3_2-35 削除行
            //TaioubunruiNm taioubunruiNm = new TaioubunruiNm(rsW.getString("A_TAIOUBUNRUI_NM"));

            int tm1Flg = rsW.getIntNull("A_TM1_FLG");
            int tm2Flg = rsW.getIntNull("A_TM2_FLG");

            row.setTm1Flg(tm1Flg);
            row.setTm2Flg(tm2Flg);

            // 監視装置情報
            KsouchiRid ksouchiRid = new KsouchiRid(rsW.getLongNull("A_KSOUCHI_RID"));
            SitenCd sitenCd = new SitenCd(rsW.getShortNull("A_SITEN_CD"));
            EigyoCd eigyoCd = new EigyoCd(rsW.getShortNull("A_EIGYO_CD"));
            ScCd scCd = new ScCd(rsW.getShortNull("A_SC_CD"));
            BillId billId = new BillId(rsW.getString("A_BILL_ID"));
            FloorCd floorCd = new FloorCd(rsW.getShortNull("A_FLOOR_CD"));
            SisnkaiCd sisnkaiSoCd = new SisnkaiCd(rsW.getShortNull("SOTI_SISNKAI_CD"));
            SisnjghbCd sisnjghbCd = new SisnjghbCd(rsW.getShortNull("A_SISNJGHB_CD"));
            SisnjgbuCd sisnjgbuCd = new SisnjgbuCd(rsW.getShortNull("A_SISNJGBU_CD"));
            SisnjgshCd sisnjgshCd = new SisnjgshCd(rsW.getIntNull("A_SISNJGSH_CD"));
            UnitSu unitSu = new UnitSu(rsW.getShortNull("A_UNIT_SU"));
            SinsetuFlg sinsetuFlg = new SinsetuFlg(rsW.getByteNull("A_SINSETU_FLG"));
            BillRid billRid = new BillRid(rsW.getLongNull("A_BILL_RID"));
            BlrankCd blrankCd = new BlrankCd(rsW.getByteNull("A_BLRANK_CD"));
            SisnkaiRid sisnkaiBkRid = new SisnkaiRid(rsW.getLongNull("BILL_SISNKAI_RID"));
            SitenRid sitenRid = new SitenRid(rsW.getLongNull("A_SITEN_RID"));
            EigyoRid eigyoRid = new EigyoRid(rsW.getLongNull("A_EIGYO_RID"));
            ScRid scRid = new ScRid(rsW.getLongNull("A_SC_RID"));
            FloorNm floorNm = new FloorNm(rsW.getString("A_FLOOR_NM"));
            SisnkaiRid sisnkaiSoRid = new SisnkaiRid(rsW.getLongNull("SOTI_SISNKAI_RID"));
            SisnjgshRid sisnjgshRid = new SisnjgshRid(rsW.getLongNull("A_SISNJGSH_RID"));
            TmValue tmValue1 = new TmValue(rsW.getIntNull("A_TM1_VALUE"));
            TmValue tmValue2 = new TmValue(rsW.getIntNull("A_TM2_VALUE"));

            // 警報情報（地気）
            GroundAlarmInfoBO groundAlarmInfoBO = new GroundAlarmInfoBO();

            // 警報識別ＣＤ＝地気の設定
            groundAlarmInfoBO.setKeihoSibtCd(KeihoSibtCd.GROUND);

            // 警報種別ＣＤ = 通信異常の場合
            if (keihousbtCd.isCommTrbl()) {
                // ＲＥーＵ異常の場合
                if (tikitansisbtCd.isREUTrbl()) {
                    // 警報識別詳細ＣＤ＝Ｍ／ＬＵ通信異常を設定
                    groundAlarmInfoBO.setKeihoSistCd(KeihoSistCd.MLU_COMM_TRBL);
                } else {
                    // 警報識別詳細ＣＤ＝装置通信異常を設定
                    groundAlarmInfoBO.setKeihoSistCd(KeihoSistCd.EQUIP_COMM_TRBL);
                }
            } else {
                // 警報識別詳細ＣＤ＝未設定を設定
                groundAlarmInfoBO.setKeihoSistCd(KeihoSistCd.NON_SETUP);
            }

            groundAlarmInfoBO.setChikiId(chikiId);
            groundAlarmInfoBO.setXferId(xferId);
            groundAlarmInfoBO.setSotiId(sotiId);
            groundAlarmInfoBO.setKeihouCd(keihouCd);
            groundAlarmInfoBO.setKeihouSbtCd(keihousbtCd);
            groundAlarmInfoBO.setTikitansiSbtCd(tikitansisbtCd);
            //v3_2-35 削除行
            //groundAlarmInfoBO.setTaioubunruiCd(taioubunruiCd);
            groundAlarmInfoBO.setTidenMskFlg(tidenMskFlg);
            groundAlarmInfoBO.setKeihoMskFlg(keihoMskFlg);
            groundAlarmInfoBO.setAutoDevFlg(autoDevFlg);
            //v3_2-16 削除行
            //groundAlarmInfoBO.setAutoTaioFlg(autoTaioFlg);
            groundAlarmInfoBO.setMacroFlg(macroFlg);

            groundAlarmInfoBO.setKeihouSbtNm(keihouSbtNm);
            groundAlarmInfoBO.setKeihouNm(keihouNm);
            //v3_2-35 削除行
            //groundAlarmInfoBO.setTaioubunruiNm(taioubunruiNm);

            // 監視装置情報
            groundAlarmInfoBO.setKsouchiRid(ksouchiRid);
            groundAlarmInfoBO.setSitenCd(sitenCd);
            groundAlarmInfoBO.setEigyoCd(eigyoCd);
            groundAlarmInfoBO.setScCd(scCd);
            groundAlarmInfoBO.setBillId(billId);
            groundAlarmInfoBO.setFloorCd(floorCd);
            groundAlarmInfoBO.setSisnkaiSoCd(sisnkaiSoCd);
            groundAlarmInfoBO.setSisnjghbCd(sisnjghbCd);
            groundAlarmInfoBO.setSisnjgbuCd(sisnjgbuCd);
            groundAlarmInfoBO.setSisnjgshCd(sisnjgshCd);
            groundAlarmInfoBO.setUnitSu(unitSu);
            groundAlarmInfoBO.setSinsetuFlg(sinsetuFlg);
            groundAlarmInfoBO.setBillRid(billRid);
            groundAlarmInfoBO.setBlrankCd(blrankCd);
            groundAlarmInfoBO.setSisnkaiBkRid(sisnkaiBkRid);
            groundAlarmInfoBO.setSitenRid(sitenRid);
            groundAlarmInfoBO.setEigyoRid(eigyoRid);
            groundAlarmInfoBO.setScRid(scRid);
            groundAlarmInfoBO.setFloorNm(floorNm);
            groundAlarmInfoBO.setSisnkaiSoRid(sisnkaiSoRid);
            groundAlarmInfoBO.setSisnjgshRid(sisnjgshRid);
            //v3_2-35 追加行
            row.setSisnkaiBillCd(rsW.getShortNull("BILL_SISNKAI_CD"));            // 資産管理会社ＣＤ（ビル）

            row.setGroundAlarmInfoBO(groundAlarmInfoBO);

            KeihouSbtCd tm1KeihousbtCd = new KeihouSbtCd(rsW.getShortNull("A_TM1_KHSBT_CD"));

            // 時間しきい値１の警報種別ＣＤがＮＵＬＬの場合は、時間しきい値１情報は、不正になるためＮＵＬＬを設定する
            if (tm1KeihousbtCd.isNull()) {

                row.setTm1GroundAlarmInfoBO(null);

            // ＮＵＬＬでない場合のみ警報情報を設定する
            } else {
                //v3_2-35 削除行
                //TaioubunruiCd tm1TaioubunruiCd = new TaioubunruiCd(rsW.getShortNull("A_TM1_THBRI_CD"));
                TidenMskFlg tm1TidenMskFlg = new TidenMskFlg(rsW.getByteNull("A_TM1_TMASK_FLG"));
                KeihoMskFlg tm1KeihoMskFlg = new KeihoMskFlg(rsW.getByteNull("A_TM1_MASK_FLG"));
                AutoDevFlg tm1AutoDevFlg = new AutoDevFlg(rsW.getByteNull("A_TM1_DELIV_FLG"));
                //v3_2-35 削除行
                //AutoTaioFlg tm1AutoTaioFlg = new AutoTaioFlg(rsW.getByteNull("A_TM1_TAIO_FLG"));
                MacroFlg tm1MacroFlg = new MacroFlg(rsW.getByteNull("A_TM1_MACRO_FLG"));
                KeihouSbtNm tm1KeihousbtNm = new KeihouSbtNm(rsW.getString("TM1_KEIHOUSBT_NM"));
                //v3_2-35 削除行
                //TaioubunruiNm tm1TaioubunruiNm = new TaioubunruiNm(rsW.getString("TM1_TAIOUBUNRUI_NM"));

                // 警報情報（地気）
                GroundAlarmInfoBO tm1GroundAlarmInfoBO = new GroundAlarmInfoBO();

                // 警報識別ＣＤ＝時間しきい値の設定
                tm1GroundAlarmInfoBO.setKeihoSibtCd(KeihoSibtCd.TIME_THRHLD);
                // 警報識別詳細ＣＤ＝時間しきい値１の設定
                tm1GroundAlarmInfoBO.setKeihoSistCd(KeihoSistCd.TIME_THRHLD_1);
                // 地気端子種別ＣＤ＝一般
                tm1GroundAlarmInfoBO.setTikitansiSbtCd(TikitansiSbtCd.GENERAL);

                tm1GroundAlarmInfoBO.setChikiId(chikiId);
                tm1GroundAlarmInfoBO.setXferId(xferId);
                tm1GroundAlarmInfoBO.setSotiId(sotiId);
                tm1GroundAlarmInfoBO.setKeihouCd(keihouCd);
                tm1GroundAlarmInfoBO.setKeihouSbtCd(tm1KeihousbtCd);
                //v3_2-35 削除行
                //tm1GroundAlarmInfoBO.setTaioubunruiCd(tm1TaioubunruiCd);
                tm1GroundAlarmInfoBO.setTidenMskFlg(tm1TidenMskFlg);
                tm1GroundAlarmInfoBO.setKeihoMskFlg(tm1KeihoMskFlg);
                tm1GroundAlarmInfoBO.setAutoDevFlg(tm1AutoDevFlg);
                //v3_2-16 削除行
                //tm1GroundAlarmInfoBO.setAutoTaioFlg(tm1AutoTaioFlg);
                tm1GroundAlarmInfoBO.setMacroFlg(tm1MacroFlg);

                tm1GroundAlarmInfoBO.setKeihouSbtNm(tm1KeihousbtNm);
                tm1GroundAlarmInfoBO.setKeihouNm(keihouNm);
                //v3_2-35 削除行
                //tm1GroundAlarmInfoBO.setTaioubunruiNm(tm1TaioubunruiNm);

                // 監視装置情報
                tm1GroundAlarmInfoBO.setKsouchiRid(ksouchiRid);
                tm1GroundAlarmInfoBO.setSitenCd(sitenCd);
                tm1GroundAlarmInfoBO.setEigyoCd(eigyoCd);
                tm1GroundAlarmInfoBO.setScCd(scCd);
                tm1GroundAlarmInfoBO.setBillId(billId);
                tm1GroundAlarmInfoBO.setFloorCd(floorCd);
                tm1GroundAlarmInfoBO.setSisnkaiSoCd(sisnkaiSoCd);
                tm1GroundAlarmInfoBO.setSisnjghbCd(sisnjghbCd);
                tm1GroundAlarmInfoBO.setSisnjgbuCd(sisnjgbuCd);
                tm1GroundAlarmInfoBO.setSisnjgshCd(sisnjgshCd);
                tm1GroundAlarmInfoBO.setUnitSu(unitSu);
                tm1GroundAlarmInfoBO.setSinsetuFlg(sinsetuFlg);
                tm1GroundAlarmInfoBO.setBillRid(billRid);
                tm1GroundAlarmInfoBO.setBlrankCd(blrankCd);
                tm1GroundAlarmInfoBO.setSisnkaiBkRid(sisnkaiBkRid);
                tm1GroundAlarmInfoBO.setSitenRid(sitenRid);
                tm1GroundAlarmInfoBO.setEigyoRid(eigyoRid);
                tm1GroundAlarmInfoBO.setScRid(scRid);
                tm1GroundAlarmInfoBO.setFloorNm(floorNm);
                tm1GroundAlarmInfoBO.setSisnkaiSoRid(sisnkaiSoRid);
                tm1GroundAlarmInfoBO.setSisnjgshRid(sisnjgshRid);

                if (tm1Flg == TM_FLG_TAISHO) {
                    tm1GroundAlarmInfoBO.setTmValue1(tmValue1);
                }
                if (tm2Flg == TM_FLG_TAISHO) {
                    tm1GroundAlarmInfoBO.setTmValue2(tmValue2);
                }

                row.setTm1GroundAlarmInfoBO(tm1GroundAlarmInfoBO);
            }

            // 時間しきい値２

            // 時間しきい値２情報
            KeihouSbtCd tm2KeihousbtCd = new KeihouSbtCd(rsW.getShortNull("A_TM2_KHSBT_CD"));

            // 時間しきい値２の警報種別ＣＤがＮＵＬＬの場合は、時間しきい値２情報は、不正になるためＮＵＬＬを設定する
            if (tm2KeihousbtCd.isNull()) {

                row.setTm2GroundAlarmInfoBO(null);

            // ＮＵＬＬでない場合のみ警報情報を設定する
            } else {
                //v3_2-35 削除行
                //TaioubunruiCd tm2TaioubunruiCd = new TaioubunruiCd(rsW.getShortNull("A_TM2_THBRI_CD"));
                TidenMskFlg tm2TidenMskFlg = new TidenMskFlg(rsW.getByteNull("A_TM2_TMASK_FLG"));
                KeihoMskFlg tm2KeihoMskFlg = new KeihoMskFlg(rsW.getByteNull("A_TM2_MASK_FLG"));
                AutoDevFlg tm2AutoDevFlg = new AutoDevFlg(rsW.getByteNull("A_TM2_DELIV_FLG"));
                //v3_2-16 削除行
                //AutoTaioFlg tm2AutoTaioFlg = new AutoTaioFlg(rsW.getByteNull("A_TM2_TAIO_FLG"));
                MacroFlg tm2MacroFlg = new MacroFlg(rsW.getByteNull("A_TM2_MACRO_FLG"));
                KeihouSbtNm tm2KeihousbtNm = new KeihouSbtNm(rsW.getString("TM2_KEIHOUSBT_NM"));
                //v3_2-35 削除行
                //TaioubunruiNm tm2TaioubunruiNm = new TaioubunruiNm(rsW.getString("TM2_TAIOUBUNRUI_NM"));

                // 警報情報（地気）
                GroundAlarmInfoBO tm2GroundAlarmInfoBO = new GroundAlarmInfoBO();

                // 警報識別ＣＤ＝時間しきい値の設定
                tm2GroundAlarmInfoBO.setKeihoSibtCd(KeihoSibtCd.TIME_THRHLD);
                // 警報識別詳細ＣＤ＝時間しきい値２の設定
                tm2GroundAlarmInfoBO.setKeihoSistCd(KeihoSistCd.TIME_THRHLD_2);
                // 地気端子種別ＣＤ＝一般
                tm2GroundAlarmInfoBO.setTikitansiSbtCd(TikitansiSbtCd.GENERAL);

                tm2GroundAlarmInfoBO.setChikiId(chikiId);
                tm2GroundAlarmInfoBO.setXferId(xferId);
                tm2GroundAlarmInfoBO.setSotiId(sotiId);
                tm2GroundAlarmInfoBO.setKeihouCd(keihouCd);
                tm2GroundAlarmInfoBO.setKeihouSbtCd(tm2KeihousbtCd);
                //v3_2-35 削除行
                //tm2GroundAlarmInfoBO.setTaioubunruiCd(tm2TaioubunruiCd);
                tm2GroundAlarmInfoBO.setTidenMskFlg(tm2TidenMskFlg);
                tm2GroundAlarmInfoBO.setKeihoMskFlg(tm2KeihoMskFlg);
                tm2GroundAlarmInfoBO.setAutoDevFlg(tm2AutoDevFlg);
                //v3_2-35 削除行
                //tm2GroundAlarmInfoBO.setAutoTaioFlg(tm2AutoTaioFlg);
                tm2GroundAlarmInfoBO.setMacroFlg(tm2MacroFlg);

                tm2GroundAlarmInfoBO.setKeihouSbtNm(tm2KeihousbtNm);
                tm2GroundAlarmInfoBO.setKeihouNm(keihouNm);
                //v3_2-35 削除行
                //tm2GroundAlarmInfoBO.setTaioubunruiNm(tm2TaioubunruiNm);

                // 監視装置情報
                tm2GroundAlarmInfoBO.setKsouchiRid(ksouchiRid);
                tm2GroundAlarmInfoBO.setSitenCd(sitenCd);
                tm2GroundAlarmInfoBO.setEigyoCd(eigyoCd);
                tm2GroundAlarmInfoBO.setScCd(scCd);
                tm2GroundAlarmInfoBO.setBillId(billId);
                tm2GroundAlarmInfoBO.setFloorCd(floorCd);
                tm2GroundAlarmInfoBO.setSisnkaiSoCd(sisnkaiSoCd);
                tm2GroundAlarmInfoBO.setSisnjghbCd(sisnjghbCd);
                tm2GroundAlarmInfoBO.setSisnjgbuCd(sisnjgbuCd);
                tm2GroundAlarmInfoBO.setSisnjgshCd(sisnjgshCd);
                tm2GroundAlarmInfoBO.setUnitSu(unitSu);
                tm2GroundAlarmInfoBO.setSinsetuFlg(sinsetuFlg);
                tm2GroundAlarmInfoBO.setBillRid(billRid);
                tm2GroundAlarmInfoBO.setBlrankCd(blrankCd);
                tm2GroundAlarmInfoBO.setSisnkaiBkRid(sisnkaiBkRid);
                tm2GroundAlarmInfoBO.setSitenRid(sitenRid);
                tm2GroundAlarmInfoBO.setEigyoRid(eigyoRid);
                tm2GroundAlarmInfoBO.setScRid(scRid);
                tm2GroundAlarmInfoBO.setFloorNm(floorNm);
                tm2GroundAlarmInfoBO.setSisnkaiSoRid(sisnkaiSoRid);
                tm2GroundAlarmInfoBO.setSisnjgshRid(sisnjgshRid);

                if (tm1Flg == TM_FLG_TAISHO) {
                    tm2GroundAlarmInfoBO.setTmValue1(tmValue1);
                }
                if (tm2Flg == TM_FLG_TAISHO) {
                    tm2GroundAlarmInfoBO.setTmValue2(tmValue2);
                }

                row.setTm2GroundAlarmInfoBO(tm2GroundAlarmInfoBO);
            }

            lst.add(row);


        }

        return lst;
    }

}

/*
 * $Log: GroundSelectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
