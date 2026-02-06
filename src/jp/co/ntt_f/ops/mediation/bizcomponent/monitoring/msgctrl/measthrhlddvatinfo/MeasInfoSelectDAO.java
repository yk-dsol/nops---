package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.msgctrl.measthrhlddvatinfo;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.message.eis.IEisListItem;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.eis.mure.group.DvatInfoGroup;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 計測情報検索クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/12/12 v3_2_16,35 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 * @author 2006/06/05 広瀬 直之 CWK2-0140PT2
 * @author 2007/12/12 李 哲換 v3_2-16,35 変更
 */
final class MeasInfoSelectDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MeasInfoSelectDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "計測情報取得処理";

    /**
     * ヒント句です。
     */
//    private static final String HINT = DBUtil.createSelHint("", "MeasInfoSelectDAO");
    private static final String HINT = DBUtil
          .createSelHint(
                "LEADING(E_XFER) "
                + "INDEX(KEISOKU_BASE E_KEISOKU_N2) "
                + "INDEX(E_XFER E_XFER_N1) INDE "
                + "INDEX(KEISOKU_HZ_UP E_KEISOKU_P)  "
                + "INDEX(KEISOKU_KN_DN  E_KEISOKU_P)  "
                + "INDEX(E_KEIHOUSBT E_KEIHOUSBT_P) "
                + "INDEX(E_KEISOKU_TANI E_KEISOKU_TANI_P) "
                + "INDEX(E_SOTI E_SOTI_N1) "
                + "INDEX(E_EIGYO E_EIGYO_N1) "
                + "INDEX(E_STFOOR E_STFOOR_P) "
                + "INDEX(BILL_SISNKAI E_SISNKAI_N1)  "
                + "INDEX(SOTI_SISNKAI E_SISNKAI_N1) "
                + "INDEX(E_SC E_SC_N1) "
                + "INDEX(E_SITEN E_SITEN_N1) "
                + "INDEX(E_KIKIBILL E_KIKIBILL_N1) "
                + "INDEX(SOTI_SISNJGSH E_SISNJGSH_N1) "
                + "INDEX(KEISOKU_KN_UP E_KEISOKU_P) "
                + "INDEX(KEISOKU_KN_DN E_KEISOKU_P) "
                + "USE_NL(KEISOKU_BASE "
                + "E_SOTI E_KIKIBILL "
                + "E_SITEN E_EIGYO "
                + "E_SC SOTI_SISNKAI "
                + "SOTI_SISNJGSH "
                + "E_STFOOR "
                + "E_KEISOKUNAIYO "
                + "E_KEISOKU_TANI "
                + "E_KEIHOUSBT "
                + "BILL_SISNKAI "
                + "KEISOKU_HZ_UP "
                + "KEISOKU_HZ_DN "
                + "KEISOKU_HZ_UP "
                + "KEISOKU_HZ_DN )",
                 "MeasInfoSelectDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =

            " SELECT" + HINT
            //      計測情報
                 + "   KEISOKU_BASE.A_KEISOKU_NO"         // 計測端子番号

                 + " , KEISOKU_BASE.A_KEISOKU_ID"         // 計測ＩＤ
                 + " , KEISOKU_BASE.A_XFER_ID"            // 情報転送装置ＩＤ
                 + " , KEISOKU_BASE.A_SOTI_ID"            // 監視装置ＩＤ
                 + " , KEISOKU_BASE.A_KEISOKU_CD"         // 計測内容ＣＤ
                 + " , KEISOKU_BASE.A_KEISOKUTANSISBT_CD" // 計測端子種別ＣＤ
                 + " , KEISOKU_BASE.A_KEISOKUTANI_CD"     // 計測単位ＣＤ
                 + " , KEISOKU_BASE.A_BAIRITU"            // 倍率
                 + " , KEISOKU_BASE.A_HOSEI"              // 補正値

                 + " , KEISOKU_BASE.A_KN_UP_FLG"          // 監視上限対象フラグ
                 + " , KEISOKU_BASE.A_KN_DN_FLG"          // 監視下限対象フラグ
                 + " , KEISOKU_BASE.A_HZ_UP_FLG"          // 保全上限対象フラグ
                 + " , KEISOKU_BASE.A_HZ_DN_FLG"          // 保全下限対象フラグ

                 + " , E_KEISOKUNAIYO.A_KEISOKU_NM"       // 計測名称
                 + " , E_KEISOKU_TANI.A_KEISOKUTANI_NM"   // 計測単位名称
                 + " , E_KEISOKU_TANI.A_KYOKUSEI"         // 極性

            //      監視装置情報
                 + " , E_SOTI.A_KSOUCHI_RID"              // 監視装置履歴ＩＤ
                 + " , E_SOTI.A_SITEN_CD"                 // ブロック支店ＣＤ
                 + " , E_SOTI.A_EIGYO_CD"                 // 県域支店ＣＤ
                 + " , E_SOTI.A_SC_CD"                    // サービスセンタＣＤ
                 + " , E_SOTI.A_BILL_ID"                  // ビルＩＤ
                 + " , E_SOTI.A_FLOOR_CD"                 // 設置フロアＣＤ
                 + " , E_SOTI.A_SISNKAI_CD"
                 + "         AS SOTI_SISNKAI_CD"          // 資産管理会社ＣＤ（監視装置）
                 + " , E_SOTI.A_SISNJGHB_CD"              // 資産管理事業本部ＣＤ（監視装置）
                 + " , E_SOTI.A_SISNJGBU_CD"              // 資産管理事業部ＣＤ（監視装置）
                 + " , E_SOTI.A_SISNJGSH_CD"              // 資産管理事業所ＣＤ（監視装置）

                 // ユニット数取得日時＝ＮＵＬＬの場合、ユニット数＝ＮＵＬＬ
                 // ユニット数取得日時≠ＮＵＬＬの場合、監視装置のユニット数
                 + " , DECODE(E_SOTI.A_UNIT_SYU_MDT, NULL, NULL, E_SOTI.A_UNIT_SU) A_UNIT_SU"    // ユニット数

                 + " , E_SOTI.A_SINSETU_FLG"              // 新設中試験モードフラグ

            //      ビル
                 + " , E_KIKIBILL.A_BILL_RID"                 // ビル履歴ＩＤ
                 + " , E_KIKIBILL.A_BLRANK_CD"                // ビルランクＣＤ
                 //v3_2-35 追加行
                 + " , E_KIKIBILL.A_SISNKAI_CD AS BILL_SISNKAI_CD"    // 資産管理会社ＣＤ（ビル）
            //      資産管理会社（ビル）
                 + " , BILL_SISNKAI.A_SISNKAI_RID"
                 + "          AS BILL_SISNKAI_RID"            // 資産管理会社履歴ＩＤ (ビル)
            //      ブロック支店
                 + " , E_SITEN.A_SITEN_RID"                   // ブロック支店履歴ID
            //      県域支店
                 + " , E_EIGYO.A_EIGYO_RID"                   // 県域支店履歴ID
            //      サービスセンタ
                 + " , E_SC.A_SC_RID"                         // サービスセンタ履歴ID
            //      設置フロア
                 + " , E_STFOOR.A_FLOOR_NM"                   // 設置フロア名称
            //      資産管理会社（監視装置）
                 + " , SOTI_SISNKAI.A_SISNKAI_RID"
                 + "          AS SOTI_SISNKAI_RID"            // 資産管理会社履歴ID（監視装置）
            //      資産管理事業所（監視装置）
                 + " , SOTI_SISNJGSH.A_SISNJGSH_RID"          // 資産管理事業所履歴ID（監視装置）

            //      監視上限情報
                 + " , KEISOKU_KN_UP.A_KN_UP_VALUE"           // 監視上限しきい値設定値
                 + " , KEISOKU_KN_UP.A_KN_UP_KHSBT_CD"        // 監視上限しきい値警報種別ＣＤ
                 //v3_2-35 削除行
                 //+ " , KEISOKU_KN_UP.A_KN_UP_THBRI_CD"        // 監視上限しきい値対応分類ＣＤ
                 + " , KEISOKU_KN_UP.A_KN_UP_TMASK_FLG"       // 監視上限しきい値停電マスクフラグ
                 + " , KEISOKU_KN_UP.A_KN_UP_MASK_FLG"        // 監視上限しきい値作業警報マスクフラグ
                 + " , KEISOKU_KN_UP.A_KN_UP_DELIV_FLG"       // 監視上限しきい値自動配信対象フラグ
                 //v3_2-16 削除行
                 //+ " , KEISOKU_KN_UP.A_KN_UP_TAIO_FLG"        // 監視上限しきい値自動対応管理フラグ,
                 + " , KEISOKU_KN_UP.A_KN_UP_MACRO_FLG"       // 監視上限しきい値マクロ警報対象フラグ

                 + " , KEIHOUSBT_KN_UP.A_KEIHOUSBT_NM"
                 + "         AS KN_UP_KEIHOUSBT_NM"           // 監視上限警報種別名称
                 //v3_2-35 削除開始
                 //+ " , TAIO_BUNRUI_KN_UP.A_TAIOUBUNRUI_NM"
                 //+ "         AS KN_UP_TAIOUBUNRUI_NM"         // 監視上限対応分類名称
                 //v3_2-35 削除終了

            //      監視下限情報
                 + " , KEISOKU_KN_DN.A_KN_DN_VALUE"           // 監視下限しきい値設定値
                 + " , KEISOKU_KN_DN.A_KN_DN_KHSBT_CD"        // 監視下限しきい値警報種別ＣＤ
                 //v3_2-35 削除行
                 //+ " , KEISOKU_KN_DN.A_KN_DN_THBRI_CD"        // 監視下限しきい値対応分類ＣＤ

                 + " , KEISOKU_KN_DN.A_KN_DN_TMASK_FLG"       // 監視下限しきい値停電マスクフラグ
                 + " , KEISOKU_KN_DN.A_KN_DN_MASK_FLG"        // 監視下限しきい値作業警報マスクフラグ
                 + " , KEISOKU_KN_DN.A_KN_DN_DELIV_FLG"       // 監視下限しきい値自動配信対象フラグ
                 //v3_2-16 削除行
                // + " , KEISOKU_KN_DN.A_KN_DN_TAIO_FLG"        // 監視下限しきい値自動対応管理フラグ,
                 + " , KEISOKU_KN_DN.A_KN_DN_MACRO_FLG"       // 監視下限しきい値マクロ警報対象フラグ

                 + " , KEIHOUSBT_KN_DN.A_KEIHOUSBT_NM"
                 + "         AS KN_DN_KEIHOUSBT_NM"           // 監視下限警報種別名称
                 // CWK2-0140PT2 修正開始
                 //+ " , TAIO_BUNRUI_KN_UP.A_TAIOUBUNRUI_NM"
                 //v3_2-35 削除開始
                 //+ " , TAIO_BUNRUI_KN_DN.A_TAIOUBUNRUI_NM"
                 // CWK2-0140PT2 修正終了

                 //+ "         AS KN_DN_TAIOUBUNRUI_NM"         // 監視下限対応分類名称
                 //v3_2-35 削除終了

            //      保全上限情報
                 + " , KEISOKU_HZ_UP.A_HZ_UP_VALUE"           // 保全上限しきい値設定値
                 + " , KEISOKU_HZ_UP.A_HZ_UP_KHSBT_CD"        // 保全上限しきい値警報種別ＣＤ
                 //v3_2-35 削除行
                 //+ " , KEISOKU_HZ_UP.A_HZ_UP_THBRI_CD"        // 保全上限しきい値対応分類ＣＤ
                 + " , KEISOKU_HZ_UP.A_HZ_UP_TMASK_FLG"       // 保全上限しきい値停電マスクフラグ
                 + " , KEISOKU_HZ_UP.A_HZ_UP_MASK_FLG"        // 保全上限しきい値作業警報マスクフラグ
                 + " , KEISOKU_HZ_UP.A_HZ_UP_DELIV_FLG"       // 保全上限しきい値自動配信対象フラグ
                 //v3_2-16 削除行
                 //+ " , KEISOKU_HZ_UP.A_HZ_UP_TAIO_FLG"        // 保全上限しきい値自動対応管理フラグ,
                 + " , KEISOKU_HZ_UP.A_HZ_UP_MACRO_FLG"       // 保全上限しきい値マクロ警報対象フラグ

                 + " , KEIHOUSBT_HZ_UP.A_KEIHOUSBT_NM"
                 + "         AS HZ_UP_KEIHOUSBT_NM"           // 保全上限警報種別名称
                 //v3_2-35 削除開始
                 //+ " , TAIO_BUNRUI_HZ_UP.A_TAIOUBUNRUI_NM"
                 //+ "         AS HZ_UP_TAIOUBUNRUI_NM"         // 保全上限対応分類名称
                  //v3_2-35 削除終了


            //      保全下限情報
                 + " , KEISOKU_HZ_DN.A_HZ_DN_VALUE"           // 保全下限しきい値設定値
                 + " , KEISOKU_HZ_DN.A_HZ_DN_KHSBT_CD"        // 保全下限しきい値警報種別ＣＤ
                 //v3_2-35 削除行
                 //+ " , KEISOKU_HZ_DN.A_HZ_DN_THBRI_CD"        // 保全下限しきい値対応分類ＣＤ
                 + " , KEISOKU_HZ_DN.A_HZ_DN_TMASK_FLG"       // 保全下限しきい値停電マスクフラグ
                 + " , KEISOKU_HZ_DN.A_HZ_DN_MASK_FLG"        // 保全下限しきい値作業警報マスクフラグ
                 + " , KEISOKU_HZ_DN.A_HZ_DN_DELIV_FLG"       // 保全下限しきい値自動配信対象フラグ
                 //v3_2-16 削除行
                 //+ " , KEISOKU_HZ_DN.A_HZ_DN_TAIO_FLG"        // 保全下限しきい値自動対応管理フラグ,
                 + " , KEISOKU_HZ_DN.A_HZ_DN_MACRO_FLG"       // 保全下限しきい値マクロ警報対象フラグ

                 + " , KEIHOUSBT_HZ_DN.A_KEIHOUSBT_NM"
                 + "         AS HZ_DN_KEIHOUSBT_NM"           // 保全下限警報種別名称
                 //v3_2-35 削除開始
                 //+ " , TAIO_BUNRUI_HZ_DN.A_TAIOUBUNRUI_NM"
                 //+ "         AS HZ_DN_TAIOUBUNRUI_NM"         // 保全下限対応分類名称
                 //v3_2-35 削除終了

                 + " FROM"
                     // 計測情報
                 + "     E_KEISOKU KEISOKU_BASE"                                  // 計測

                 + "     INNER JOIN"
                 + "        E_XFER ON"                              // 情報転送装置
                 + "         E_XFER.A_XFER_ID = KEISOKU_BASE.A_XFER_ID AND"
                 + "         E_XFER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND"
                 + "         E_XFER.A_CENTER_DIV_ID = ? AND"
                 + "         E_XFER.A_XFERUA_NO = ?"
                 + "     INNER JOIN"
                 + "         E_SOTI ON"                               // 監視装置
                 + "             E_SOTI.A_SOTI_ID = KEISOKU_BASE.A_SOTI_ID AND"
                 + "             E_SOTI.A_GENYOU_FLG =  " + GenyouFlgConstants.FLAG_ON
                 + "     INNER JOIN"
                 + "         E_KIKIBILL ON"                           // ビル
                 + "             E_KIKIBILL.A_BILL_ID = E_SOTI.A_BILL_ID AND"
                 + "             E_KIKIBILL.A_GENYOU_FLG =  " + GenyouFlgConstants.FLAG_ON
                 + "     INNER JOIN"
                 + "         E_SITEN ON"                              // ブロック支店
                 + "             E_SITEN.A_SITEN_CD = E_SOTI.A_SITEN_CD AND"
                 + "             E_SITEN.A_GENYOU_FLG =  " + GenyouFlgConstants.FLAG_ON
                 + "     INNER JOIN"
                 + "         E_EIGYO ON"                              // 県域支店
                 + "             E_EIGYO.A_EIGYO_CD = E_SOTI.A_EIGYO_CD AND"
                 + "             E_EIGYO.A_GENYOU_FLG =  " + GenyouFlgConstants.FLAG_ON
                 + "     INNER JOIN"
                 + "         E_SC ON"                                 // サービスセンタ
                 + "             E_SC.A_SC_CD = E_SOTI.A_SC_CD AND"
                 + "             E_SC.A_GENYOU_FLG =  " + GenyouFlgConstants.FLAG_ON
                 + "     INNER JOIN"
                 + "         E_SISNKAI BILL_SISNKAI ON"               // 資産管理会社（ビル）
                 + "             BILL_SISNKAI.A_SISNKAI_CD = E_KIKIBILL.A_SISNKAI_CD AND"
                 + "             BILL_SISNKAI.A_GENYOU_FLG =  " + GenyouFlgConstants.FLAG_ON
                 + "     INNER JOIN"
                 + "         E_SISNKAI SOTI_SISNKAI ON"               // 資産管理会社（装置）
                 + "             SOTI_SISNKAI.A_SISNKAI_CD = E_SOTI.A_SISNKAI_CD AND"
                 + "             SOTI_SISNKAI.A_GENYOU_FLG =  " + GenyouFlgConstants.FLAG_ON
                 + "     INNER JOIN"
                 + "         E_SISNJGSH SOTI_SISNJGSH ON"             // 資産管理事業所（装置）
                 + "             SOTI_SISNJGSH.A_SISNJGSH_CD = E_SOTI.A_SISNJGSH_CD AND"
                 + "             SOTI_SISNJGSH.A_GENYOU_FLG =  " + GenyouFlgConstants.FLAG_ON
                 + "     INNER JOIN"
                 + "         E_STFOOR ON"                             // 設置フロア
                 + "             E_STFOOR.A_FLOOR_CD = E_SOTI.A_FLOOR_CD"
                 + "     INNER JOIN"
                 + "         E_KEISOKUNAIYO ON"                       // 計測内容
                 + "             E_KEISOKUNAIYO.A_KEISOKU_CD = KEISOKU_BASE.A_KEISOKU_CD"
                 + "     INNER JOIN"
                 + "         E_KEISOKU_TANI ON"                       // 計測単位
                 + "             E_KEISOKU_TANI.A_KEISOKUTANI_CD = KEISOKU_BASE.A_KEISOKUTANI_CD"

                     // 監視上限
                 + "     LEFT JOIN"
                 + "         E_KEISOKU KEISOKU_KN_UP"

                 + "         INNER JOIN"
                 + "             E_KEIHOUSBT KEIHOUSBT_KN_UP ON"          // 警報種別
                 + "                 KEIHOUSBT_KN_UP.A_KEIHOUSBT_CD = KEISOKU_KN_UP.A_KN_UP_KHSBT_CD"
                 //  v3_2-35 削除開始
                 //+ "         LEFT JOIN"
                 //+ "             E_TAIO_BUNRUI TAIO_BUNRUI_KN_UP ON"      // 対応分類
                 //+ "                 TAIO_BUNRUI_KN_UP.A_TAIOUBUNRUI_CD = KEISOKU_KN_UP.A_KN_UP_THBRI_CD"
                 //  v3_2-35 削除終了
                 + "     ON"
                 + "         KEISOKU_BASE.A_KEISOKU_ID = KEISOKU_KN_UP.A_KEISOKU_ID "

                     // 監視下限
                 + "     LEFT JOIN"
                 + "         E_KEISOKU KEISOKU_KN_DN"

                 + "         INNER JOIN"
                 + "             E_KEIHOUSBT KEIHOUSBT_KN_DN ON"          // 警報種別
                 + "                 KEIHOUSBT_KN_DN.A_KEIHOUSBT_CD = KEISOKU_KN_DN.A_KN_DN_KHSBT_CD"
                 //  v3_2-35 削除開始
                 //+ "         LEFT JOIN"
                 //+ "             E_TAIO_BUNRUI TAIO_BUNRUI_KN_DN ON"      // 対応分類
                 //+ "                 TAIO_BUNRUI_KN_DN.A_TAIOUBUNRUI_CD = KEISOKU_KN_DN.A_KN_DN_THBRI_CD"
                 //  v3_2-35 削除終了

                 + "     ON"
                 + "         KEISOKU_BASE.A_KEISOKU_ID = KEISOKU_KN_DN.A_KEISOKU_ID "

                     // 保全上限
                 + "     LEFT JOIN"
                 + "         E_KEISOKU KEISOKU_HZ_UP"

                 + "         INNER JOIN"
                 + "             E_KEIHOUSBT KEIHOUSBT_HZ_UP ON"          // 警報種別
                 + "                 KEIHOUSBT_HZ_UP.A_KEIHOUSBT_CD = KEISOKU_HZ_UP.A_HZ_UP_KHSBT_CD"
                 //  v3_2-35 削除開始
                 //+ "         LEFT JOIN"
                 //+ "             E_TAIO_BUNRUI TAIO_BUNRUI_HZ_UP ON"      // 対応分類
                 //+ "                 TAIO_BUNRUI_HZ_UP.A_TAIOUBUNRUI_CD = KEISOKU_HZ_UP.A_HZ_UP_THBRI_CD"
                 //  v3_2-35 削除終了
                 + "     ON"
                 + "         KEISOKU_BASE.A_KEISOKU_ID = KEISOKU_HZ_UP.A_KEISOKU_ID "

                     // 保全下限
                 + "     LEFT JOIN"
                 + "         E_KEISOKU KEISOKU_HZ_DN"

                 + "         INNER JOIN"
                 + "             E_KEIHOUSBT KEIHOUSBT_HZ_DN ON"          // 警報種別
                 + "                 KEIHOUSBT_HZ_DN.A_KEIHOUSBT_CD = KEISOKU_HZ_DN.A_HZ_DN_KHSBT_CD"
                 //  v3_2-35 削除開始
                 //+ "         LEFT JOIN"
                 //+ "             E_TAIO_BUNRUI TAIO_BUNRUI_HZ_DN ON"      // 対応分類
                 //+ "                 TAIO_BUNRUI_HZ_DN.A_TAIOUBUNRUI_CD = KEISOKU_HZ_DN.A_HZ_DN_THBRI_CD"
                 //  v3_2-35 削除終了
                 + "     ON"
                 + "         KEISOKU_BASE.A_KEISOKU_ID = KEISOKU_HZ_DN.A_KEISOKU_ID ";

    /**
     * 検索用の SQL 文(ORDER)です。
     */
    private static final String ORDER_SQL =

        " ORDER BY"
        + "     KEISOKU_BASE.A_KEISOKU_NO";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public MeasInfoSelectDAO(String newUserId) {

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

        MeasRecvInfoBO measRecvInfoBO = (MeasRecvInfoBO)bo;

        StringBuffer sql = new StringBuffer();
        // select 部
        sql.append(SELECT_SQL);

        IEisListItem dvatInfoList = measRecvInfoBO.getDvatInfoList();

        // 計測変化電文の場合
        if (dvatInfoList != null) {

            // where 部
            // 計測情報数分 where 条件に追加
            int maxsize = dvatInfoList.size();

            if (maxsize > 0) {
                sql.append(" WHERE ( ");

                for (int i = 0; i < maxsize; i++) {
                    sql.append("  KEISOKU_BASE.A_KEISOKU_NO = ?");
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

        MeasRecvInfoBO measRecvInfoBO = (MeasRecvInfoBO)bo;

        int index = 0;

        ps.setString(++index, measRecvInfoBO.getCenterDivId().getValue());
        ps.setShort(++index, measRecvInfoBO.getReuaNo().getValue());

        IEisListItem dvatInfoList = measRecvInfoBO.getDvatInfoList();

        // 計測変化電文の場合
        if (dvatInfoList != null) {

            for (int i = 0; i < dvatInfoList.size(); i++) {
                DvatInfoGroup dvatInfo = (DvatInfoGroup)dvatInfoList.get(i);
                ps.setShort(++index, dvatInfo.getMeasTermNo().getValue());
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
    protected List getResult(ResultSet rs) throws SQLException {
        ArrayList lst = new ArrayList();
        ResultSetWrap rsW =  new ResultSetWrap(rs);

        while (rsW.next()) {

            MeasWorkInfoBO measWorkInfoBO = new MeasWorkInfoBO();

            // 計測端子番号
            measWorkInfoBO.setKeisokuNo(rsW.getShortNull("A_KEISOKU_NO"));

            MeasCommonInfoSelectBO measCommonInfoBO = new MeasCommonInfoSelectBO();
            // 計測情報
            measCommonInfoBO.setKeisokuId(rsW.getString("A_KEISOKU_ID"));                         // 計測ＩＤ
            measCommonInfoBO.setXferId(rsW.getString("A_XFER_ID"));                               // 情報転送装置ＩＤ
            measCommonInfoBO.setSotiId(rsW.getString("A_SOTI_ID"));                               // 監視装置ＩＤ
            measCommonInfoBO.setKeisokuCd(rsW.getIntNull("A_KEISOKU_CD"));                        // 計測内容ＣＤ
            measCommonInfoBO.setKeisokutansisbtCd(rsW.getByteNull("A_KEISOKUTANSISBT_CD"));       // 計測端子種別ＣＤ
            measCommonInfoBO.setKeisokutaniCd(rsW.getShortNull("A_KEISOKUTANI_CD"));              // 計測単位ＣＤ
            measCommonInfoBO.setBairitu(rsW.getString("A_BAIRITU"));                              // 倍率
            measCommonInfoBO.setHosei(rsW.getString("A_HOSEI"));                                  // 補正値
            measCommonInfoBO.setKnUpFlg(rsW.getByteNull("A_KN_UP_FLG"));                          // 監視上限対象フラグ
            measCommonInfoBO.setKnDnFlg(rsW.getByteNull("A_KN_DN_FLG"));                          // 監視下限対象フラグ
            measCommonInfoBO.setHzUpFlg(rsW.getByteNull("A_HZ_UP_FLG"));                          // 保全上限対象フラグ
            measCommonInfoBO.setHzDnFlg(rsW.getByteNull("A_HZ_DN_FLG"));                          // 保全下限対象フラグ
            measCommonInfoBO.setKeisokuNm(rsW.getString("A_KEISOKU_NM"));                         // 計測名称
            measCommonInfoBO.setKeisokutaniNm(rsW.getString("A_KEISOKUTANI_NM"));                 // 計測単位名称
            measCommonInfoBO.setKyokusei(rsW.getString("A_KYOKUSEI"));                            // 極性
            // 監視装置情報
            measCommonInfoBO.setKsouchiRid(rsW.getLongNull("A_KSOUCHI_RID"));                     // 監視装置履歴ＩＤ
            measCommonInfoBO.setSitenCd(rsW.getShortNull("A_SITEN_CD"));                          // ブロック支店ＣＤ
            measCommonInfoBO.setEigyoCd(rsW.getShortNull("A_EIGYO_CD"));                          // 県域支店ＣＤ
            measCommonInfoBO.setScCd(rsW.getShortNull("A_SC_CD"));                                // サービスセンタＣＤ
            measCommonInfoBO.setBillId(rsW.getString("A_BILL_ID"));                               // ビルＩＤ
            measCommonInfoBO.setFloorCd(rsW.getShortNull("A_FLOOR_CD"));                          // 設置フロアＣＤ
            measCommonInfoBO.setSisnkaiSoCd(rsW.getShortNull("SOTI_SISNKAI_CD"));                 // 資産管理会社ＣＤ（監視装置）
            measCommonInfoBO.setSisnjghbCd(rsW.getShortNull("A_SISNJGHB_CD"));                    // 資産管理事業本部ＣＤ（監視装置）
            measCommonInfoBO.setSisnjgbuCd(rsW.getShortNull("A_SISNJGBU_CD"));                    // 資産管理事業部ＣＤ（監視装置）
            measCommonInfoBO.setSisnjgshCd(rsW.getIntNull("A_SISNJGSH_CD"));                      // 資産管理事業所ＣＤ（監視装置）
            measCommonInfoBO.setUnitSu(rsW.getShortNull("A_UNIT_SU"));                            // ユニット数
            measCommonInfoBO.setSinsetuFlg(rsW.getByteNull("A_SINSETU_FLG"));                     // 新設中試験モードフラグ
            measCommonInfoBO.setBillRid(rsW.getLongNull("A_BILL_RID"));                           // ビル履歴ＩＤ
            measCommonInfoBO.setBlrankCd(rsW.getByteNull("A_BLRANK_CD"));                         // ビルランクＣＤ
            //v3_2-35 追加行
            measCommonInfoBO.setSisnkaiBillCd(rsW.getShortNull("BILL_SISNKAI_CD"));                      // 資産管理会社ＣＤ（ビル）
            measCommonInfoBO.setSisnkaiBkRid(rsW.getLongNull("BILL_SISNKAI_RID"));                // 資産管理会社履歴ＩＤ (ビル)
            measCommonInfoBO.setSitenRid(rsW.getLongNull("A_SITEN_RID"));                         // ブロック支店履歴ID
            measCommonInfoBO.setEigyoRid(rsW.getLongNull("A_EIGYO_RID"));                         // 県域支店履歴ID
            measCommonInfoBO.setScRid(rsW.getLongNull("A_SC_RID"));                               // サービスセンタ履歴ID
            measCommonInfoBO.setFloorNm(rsW.getString("A_FLOOR_NM"));                             // 設置フロア名称
            measCommonInfoBO.setSisnkaiSoRid(rsW.getLongNull("SOTI_SISNKAI_RID"));                // 資産管理会社履歴ID（監視装置）
            measCommonInfoBO.setSisnjgshRid(rsW.getLongNull("A_SISNJGSH_RID"));                   // 資産管理事業所履歴ID（監視装置）

            // 計測共通情報の設定
            measWorkInfoBO.setMeasCommonInfoSelectBO(measCommonInfoBO);


            // 監視上限情報
            short knUpKeihousbtCd = rsW.getShortNull("A_KN_UP_KHSBT_CD");

            if (knUpKeihousbtCd == NullValueConstants.SHORT_NULL) {

                //  監視上限情報の設定
                measWorkInfoBO.setKnUpThrhldInfoBO(null);

            } else {
                ThrhldInfoSelectBO knUpThrhldInfoBO = new ThrhldInfoSelectBO();

                knUpThrhldInfoBO.setKeihousbtCd(knUpKeihousbtCd);                                   // 監視上限しきい値警報種別ＣＤ

                knUpThrhldInfoBO.setSikiValue(rsW.getString("A_KN_UP_VALUE"));                     // 監視上限しきい値設定値
                //  v3_2-35 削除行
                //knUpThrhldInfoBO.setTaioubunruiCd(rsW.getShortNull("A_KN_UP_THBRI_CD"));           // 監視上限しきい値対応分類ＣＤ
                knUpThrhldInfoBO.setTidenMskFlg(rsW.getByteNull("A_KN_UP_TMASK_FLG"));             // 監視上限しきい値停電マスクフラグ
                knUpThrhldInfoBO.setKeihoMskFlg(rsW.getByteNull("A_KN_UP_MASK_FLG"));              // 監視上限しきい値作業警報マスクフラグ
                knUpThrhldInfoBO.setAutoDelivFlg(rsW.getByteNull("A_KN_UP_DELIV_FLG"));            // 監視上限しきい値自動配信対象フラグ
                //  v3_2-16 削除行
                //knUpThrhldInfoBO.setAutoTaioFlg(rsW.getByteNull("A_KN_UP_TAIO_FLG"));             // 監視上限しきい値自動対応管理フラグ
                knUpThrhldInfoBO.setMacroFlg(rsW.getByteNull("A_KN_UP_MACRO_FLG"));                // 監視上限しきい値マクロ警報対象フラグ
                knUpThrhldInfoBO.setKeihousbtNm(rsW.getString("KN_UP_KEIHOUSBT_NM"));              // 監視上限警報種別名称
                //  v3_2-35 削除行
                //knUpThrhldInfoBO.setTaioubunruiNm(rsW.getString("KN_UP_TAIOUBUNRUI_NM"));          // 監視上限対応分類名称
                //  監視上限情報の設定
                measWorkInfoBO.setKnUpThrhldInfoBO(knUpThrhldInfoBO);
            }


            // 監視下限情報
            short knDnKeihousbtCd = rsW.getShortNull("A_KN_DN_KHSBT_CD");

            if (knDnKeihousbtCd == NullValueConstants.SHORT_NULL) {

                //  監視下限情報の設定
                measWorkInfoBO.setKnDnThrhldInfoBO(null);

            } else {

                ThrhldInfoSelectBO knDnThrhldInfoBO = new ThrhldInfoSelectBO();

                knDnThrhldInfoBO.setKeihousbtCd(knDnKeihousbtCd);             // 監視下限しきい値警報種別ＣＤ

                knDnThrhldInfoBO.setSikiValue(rsW.getString("A_KN_DN_VALUE"));                     // 監視下限しきい値設定値
                //  v3_2-35 削除行
                //knDnThrhldInfoBO.setTaioubunruiCd(rsW.getShortNull("A_KN_DN_THBRI_CD"));           // 監視下限しきい値対応分類ＣＤ
                knDnThrhldInfoBO.setTidenMskFlg(rsW.getByteNull("A_KN_DN_TMASK_FLG"));             // 監視下限しきい値停電マスクフラグ
                knDnThrhldInfoBO.setKeihoMskFlg(rsW.getByteNull("A_KN_DN_MASK_FLG"));              // 監視下限しきい値作業警報マスクフラグ
                knDnThrhldInfoBO.setAutoDelivFlg(rsW.getByteNull("A_KN_DN_DELIV_FLG"));            // 監視下限しきい値自動配信対象フラグ
                //  v3_2-16 削除行
                //knDnThrhldInfoBO.setAutoTaioFlg(rsW.getByteNull("A_KN_DN_TAIO_FLG"));            // 監視下限しきい値自動対応管理フラグ,
                knDnThrhldInfoBO.setMacroFlg(rsW.getByteNull("A_KN_DN_MACRO_FLG"));                // 監視下限しきい値マクロ警報対象フラグ
                knDnThrhldInfoBO.setKeihousbtNm(rsW.getString("KN_DN_KEIHOUSBT_NM"));              // 監視下限警報種別名称
                //  v3_2-35 削除行
                //knDnThrhldInfoBO.setTaioubunruiNm(rsW.getString("KN_DN_TAIOUBUNRUI_NM"));          // 監視下限対応分類名称
                //  監視下限情報の設定
                measWorkInfoBO.setKnDnThrhldInfoBO(knDnThrhldInfoBO);
            }


            // 保全上限情報
            short hzUpKeihousbtCd = rsW.getShortNull("A_HZ_UP_KHSBT_CD");

            if (hzUpKeihousbtCd == NullValueConstants.SHORT_NULL) {

                //  保全上限情報の設定
                measWorkInfoBO.setHzUpThrhldInfoBO(null);

            } else {

                ThrhldInfoSelectBO hzUpThrhldInfoBO = new ThrhldInfoSelectBO();

                hzUpThrhldInfoBO.setKeihousbtCd(hzUpKeihousbtCd);             // 保全上限しきい値警報種別ＣＤ

                hzUpThrhldInfoBO.setSikiValue(rsW.getString("A_HZ_UP_VALUE"));                     // 保全上限しきい値設定値
                //  v3_2-35 削除行
                //hzUpThrhldInfoBO.setTaioubunruiCd(rsW.getShortNull("A_HZ_UP_THBRI_CD"));           // 保全上限しきい値対応分類ＣＤ
                hzUpThrhldInfoBO.setTidenMskFlg(rsW.getByteNull("A_HZ_UP_TMASK_FLG"));             // 保全上限しきい値停電マスクフラグ
                hzUpThrhldInfoBO.setKeihoMskFlg(rsW.getByteNull("A_HZ_UP_MASK_FLG"));              // 保全上限しきい値作業警報マスクフラグ
                hzUpThrhldInfoBO.setAutoDelivFlg(rsW.getByteNull("A_HZ_UP_DELIV_FLG"));            // 保全上限しきい値自動配信対象フラグ
                //  v3_2-16 削除行
                //hzUpThrhldInfoBO.setAutoTaioFlg(rsW.getByteNull("A_HZ_UP_TAIO_FLG"));            // 保全上限しきい値自動対応管理フラグ,
                hzUpThrhldInfoBO.setMacroFlg(rsW.getByteNull("A_HZ_UP_MACRO_FLG"));                // 保全上限しきい値マクロ警報対象フラグ
                hzUpThrhldInfoBO.setKeihousbtNm(rsW.getString("HZ_UP_KEIHOUSBT_NM"));              // 保全上限警報種別名称
                //  v3_2-35 削除行
                //hzUpThrhldInfoBO.setTaioubunruiNm(rsW.getString("HZ_UP_TAIOUBUNRUI_NM"));          // 保全上限対応分類名称
                //  保全上限情報の設定
                measWorkInfoBO.setHzUpThrhldInfoBO(hzUpThrhldInfoBO);
            }

            // 保全下限情報
            short hzDnKeihousbtCd = rsW.getShortNull("A_HZ_DN_KHSBT_CD");

            if (hzDnKeihousbtCd == NullValueConstants.SHORT_NULL) {

                //  保全上限情報の設定
                measWorkInfoBO.setHzDnThrhldInfoBO(null);

            } else {

                ThrhldInfoSelectBO hzDnThrhldInfoBO = new ThrhldInfoSelectBO();

                hzDnThrhldInfoBO.setKeihousbtCd(hzDnKeihousbtCd);             // 保全下限しきい値警報種別ＣＤ

                hzDnThrhldInfoBO.setSikiValue(rsW.getString("A_HZ_DN_VALUE"));                     // 保全下限しきい値設定値
                //  v3_2-35 削除行
                //hzDnThrhldInfoBO.setTaioubunruiCd(rsW.getShortNull("A_HZ_DN_THBRI_CD"));           // 保全下限しきい値対応分類ＣＤ
                hzDnThrhldInfoBO.setTidenMskFlg(rsW.getByteNull("A_HZ_DN_TMASK_FLG"));             // 保全下限しきい値停電マスクフラグ
                hzDnThrhldInfoBO.setKeihoMskFlg(rsW.getByteNull("A_HZ_DN_MASK_FLG"));              // 保全下限しきい値作業警報マスクフラグ
                hzDnThrhldInfoBO.setAutoDelivFlg(rsW.getByteNull("A_HZ_DN_DELIV_FLG"));            // 保全下限しきい値自動配信対象フラグ
                //  v3_2-16 削除行
                //hzDnThrhldInfoBO.setAutoTaioFlg(rsW.getByteNull("A_HZ_DN_TAIO_FLG"));            // 保全下限しきい値自動対応管理フラグ,
                hzDnThrhldInfoBO.setMacroFlg(rsW.getByteNull("A_HZ_DN_MACRO_FLG"));                // 保全下限しきい値マクロ警報対象フラグ
                hzDnThrhldInfoBO.setKeihousbtNm(rsW.getString("HZ_DN_KEIHOUSBT_NM"));              // 保全下限警報種別名称
                //  v3_2-35 削除行
                //hzDnThrhldInfoBO.setTaioubunruiNm(rsW.getString("HZ_DN_TAIOUBUNRUI_NM"));          // 保全下限対応分類名称

                //  保全下限情報の設定
                measWorkInfoBO.setHzDnThrhldInfoBO(hzDnThrhldInfoBO);
            }

            lst.add(measWorkInfoBO);
        }

        return lst;
    }

}

/*
 * $Log: MeasInfoSelectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
