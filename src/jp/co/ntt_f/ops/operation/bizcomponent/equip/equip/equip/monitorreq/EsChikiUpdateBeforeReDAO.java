package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IInsertDataAccessObject;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSaFlgConstants;
import jp.co.ntt_f.ops.common.bizcomponent.data.EquipConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 差分の地気テーブルに更新前分（ＲＥ）を登録するクラスです。</p>
 * <p>[詳 細] ES_CHIKIテーブル登録クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/05 CWK2-0139 SI4 対応。
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 * @author 2006/04/05 鈴木 加奈 CWK2-0139 SI4 故障対応
 */
public final class EsChikiUpdateBeforeReDAO extends AbstractSchemaDAO implements IInsertDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsChikiUpdateBeforeReDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "地気更新前機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "EsChikiUpdateBeforeReDAO");

    /**
     * 登録用の SQL 文です。
     */
    private String insertSQL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/04/05 CWK2-0139 SI4 対応。
     * @param context 共有オブジェクト格納オブジェクト
     * @param userId ユーザID
     */
    public EsChikiUpdateBeforeReDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("INSERT ");
        bf.append(HINT + " ");
        bf.append("INTO ");
        bf.append   (concatWkSchemaNm("ES_CHIKI "));
        bf.append("( ");
        bf.append   ("A_CHIKI_ID, ");          // 地気ＩＤ
        bf.append   ("A_XFER_ID, ");           // 情報転送装置ＩＤ
        bf.append   ("A_SOTI_ID, ");           // 監視装置ＩＤ
        bf.append   ("A_CHIKI_TERM_NO, ");     // 地気端子番号
        bf.append   ("A_KEIHOU_CD, ");         // 警報内容ＣＤ
        bf.append   ("A_KEIHOUSBT_CD, ");      // 警報種別ＣＤ
        bf.append   ("A_TIKITANSISBT_CD, ");   // 地気端子種別ＣＤ
        bf.append   ("A_TAIOUBUNRUI_CD, ");    // 対応分類ＣＤ
        bf.append   ("A_TIDENMSK_FLG, ");      // 停電マスクフラグ
        bf.append   ("A_KEIHO_MSK_FLG, ");     // 警報マスクフラグ
        bf.append   ("A_AUTO_DELIV_FLG, ");    // 自動配信対象フラグ
        bf.append   ("A_AUTO_TAIO_FLG, ");     // 自動対応管理フラグ
        bf.append   ("A_TM1_FLG, ");           // 時間しきい値１対象フラグ
        bf.append   ("A_TM1_VALUE, ");         // 時間しきい値１設定値
        bf.append   ("A_TM1_KHSBT_CD, ");      // 時間しきい値１警報種別ＣＤ
        bf.append   ("A_TM1_THBRI_CD, ");      // 時間しきい値１対応分類ＣＤ
        bf.append   ("A_TM1_TMASK_FLG, ");     // 時間しきい値１停電マスクフラグ
        bf.append   ("A_TM1_MASK_FLG, ");      // 時間しきい値１作業警報マスクフラグ
        bf.append   ("A_TM1_DELIV_FLG, ");     // 時間しきい値１自動配信対象フラグ
        bf.append   ("A_TM1_TAIO_FLG, ");      // 時間しきい値１自動対応管理フラグ
        bf.append   ("A_TM1_MACRO_FLG, ");     // 時間しきい値１マクロ警報対象フラグ
        bf.append   ("A_TM2_FLG, ");           // 時間しきい値２対象フラグ
        bf.append   ("A_TM2_VALUE, ");         // 時間しきい値２設定値
        bf.append   ("A_TM2_KHSBT_CD, ");      // 時間しきい値２警報種別ＣＤ
        bf.append   ("A_TM2_THBRI_CD, ");      // 時間しきい値２対応分類ＣＤ
        bf.append   ("A_TM2_TMASK_FLG, ");     // 時間しきい値２停電マスクフラグ
        bf.append   ("A_TM2_MASK_FLG, ");      // 時間しきい値２作業警報マスクフラグ
        bf.append   ("A_TM2_DELIV_FLG, ");     // 時間しきい値２自動配信対象フラグ
        bf.append   ("A_TM2_TAIO_FLG, ");      // 時間しきい値２自動対応管理フラグ
        bf.append   ("A_TM2_MACRO_FLG, ");     // 時間しきい値２マクロ警報対象フラグ
        bf.append   ("A_MACRO_FLG, ");         // マクロ警報対象フラグ
        bf.append   ("A_OID, ");               // ＯＩＤ
        bf.append   ("A_MIB_TYPE, ");          // ＭＩＢ種別
        bf.append   ("A_HASSEI_ID, ");         // 発生ID
        bf.append   ("A_HA_FU_KBN, ");         // 発生／復旧区分
        bf.append   ("A_DATA_TIMESTANP, ");    // データ作成日時
        bf.append   ("A_REC_TIMESTAMP, ");     // レコード更新日時
        bf.append   ("A_REC_UPDATE_ID, ");     // レコード更新者
        bf.append   ("A_DATA_SA_ID, ");        // データ作成要求ＩＤ
        bf.append   ("A_KANSI_IRAI_ID, ");     // 監視依頼ＩＤ
        bf.append   ("A_DATA_SA_FLG, ");       // データ作成フラグ
        bf.append   ("A_DATA_SAKUSEI_ID ) ");  // データ作成要求管理ID
        bf.append("SELECT ");
        bf.append   ("B.A_CHIKI_ID, ");             // 地気ＩＤ
        bf.append   ("B.A_XFER_ID, ");              // 情報転送装置ＩＤ
        bf.append   ("B.A_SOTI_ID, ");              // 監視装置ＩＤ
        bf.append   ("B.A_CHIKI_TERM_NO, ");        // 地気端子番号
        bf.append   ("B.A_KEIHOU_CD, ");            // 警報内容ＣＤ
        bf.append   ("B.A_KEIHOUSBT_CD, ");         // 警報種別ＣＤ
        bf.append   ("B.A_TIKITANSISBT_CD, ");      // 地気端子種別ＣＤ
        bf.append   ("B.A_TAIOUBUNRUI_CD, ");       // 対応分類ＣＤ
        bf.append   ("B.A_TIDENMSK_FLG, ");         // 停電マスクフラグ
        bf.append   ("B.A_KEIHO_MSK_FLG, ");        // 警報マスクフラグ
        bf.append   ("B.A_AUTO_DELIV_FLG, ");       // 自動配信対象フラグ
        bf.append   ("B.A_AUTO_TAIO_FLG, ");        // 自動対応管理フラグ
        bf.append   ("B.A_TM1_FLG, ");              // 時間しきい値１対象フラグ
        bf.append   ("B.A_TM1_VALUE, ");            // 時間しきい値１設定値
        bf.append   ("B.A_TM1_KHSBT_CD, ");         // 時間しきい値１警報種別ＣＤ
        bf.append   ("B.A_TM1_THBRI_CD, ");         // 時間しきい値１対応分類ＣＤ
        bf.append   ("B.A_TM1_TMASK_FLG, ");        // 時間しきい値１停電マスクフラグ
        bf.append   ("B.A_TM1_MASK_FLG, ");         // 時間しきい値１作業警報マスクフラグ
        bf.append   ("B.A_TM1_DELIV_FLG , ");       // 時間しきい値１自動配信対象フラグ
        bf.append   ("B.A_TM1_TAIO_FLG, ");         // 時間しきい値１自動対応管理フラグ
        bf.append   ("B.A_TM1_MACRO_FLG, ");        // 時間しきい値１マクロ警報対象フラグ
        bf.append   ("B.A_TM2_FLG, ");              // 時間しきい値２対象フラグ
        bf.append   ("B.A_TM2_VALUE, ");            // 時間しきい値２設定値
        bf.append   ("B.A_TM2_KHSBT_CD, ");         // 時間しきい値２警報種別ＣＤ
        bf.append   ("B.A_TM2_THBRI_CD, ");         // 時間しきい値２対応分類ＣＤ
        bf.append   ("B.A_TM2_TMASK_FLG, ");        // 時間しきい値２停電マスクフラグ
        bf.append   ("B.A_TM2_MASK_FLG, ");         // 時間しきい値２作業警報マスクフラグ
        bf.append   ("B.A_TM2_DELIV_FLG, ");        // 時間しきい値２自動配信対象フラグ
        bf.append   ("B.A_TM2_TAIO_FLG, ");         // 時間しきい値２自動対応管理フラグ
        bf.append   ("B.A_TM2_MACRO_FLG, ");        // 時間しきい値２マクロ警報対象フラグ
        bf.append   ("B.A_MACRO_FLG, ");            // マクロ警報対象フラグ
        bf.append   ("B.A_OID, ");                  // ＯＩＤ
        bf.append   ("B.A_MIB_TYPE, ");             // ＭＩＢ種別
        bf.append   ("B.A_HASSEI_ID, ");            // 発生ＩＤ
        bf.append   ("B.A_HA_FU_KBN, ");            // 発生／復旧区分
        bf.append   ("B.A_DATA_TIMESTANP, ");       // データ作成日時
        bf.append   ("SYSDATE, ");                  // レコード更新日時
        bf.append   ("'").append(EquipConstants.REC_UPDATE_ID).append("', ");  // レコード更新者
        bf.append   ("?, ");                        // 地気・データ作成要求ＩＤ
        bf.append   ("?, ");                        // 地気・監視依頼ＩＤ
        // CWK2-0139 SI4 修正行
//        bf.append   (DataSaFlgConstants.DELETE).append(", ");  // データ作成フラグ
        bf.append   (DataSaFlgConstants.BEFORE_UPDATE).append(", ");  // データ作成フラグ
        bf.append   ("? ");                         // データ作成要求管理ID
        bf.append("FROM ");
        bf.append   (concatWkSchemaNm("TW_TIKIINFO_KS A, "));  // 地気
        bf.append   (concatKanshiSchemaNm("E_CHIKI B "));
        bf.append("WHERE ");
        bf.append   ("A.C_DATA_SAKUSEI_ID = ? ");
        bf.append   ("AND ");
        bf.append   ("A.C_KANSI_ID = HEXTORAW(?) ");
        bf.append   ("AND ");
        bf.append   ("B.A_CHIKI_ID = RAWTOHEX(A.C_REC_ID) ");
        bf.append   ("AND ");
        bf.append   ("( ");
        bf.append       ("B.A_CHIKI_TERM_NO IS NOT NULL AND A.C_TIKI_NO IS NULL ").append("OR ");
        bf.append       ("B.A_CHIKI_TERM_NO IS NULL AND A.C_TIKI_NO IS NOT NULL ").append("OR ");
        bf.append       ("(B.A_CHIKI_TERM_NO IS NOT NULL AND A.C_TIKI_NO IS NOT NULL AND ");
        bf.append           ("B.A_CHIKI_TERM_NO <> A.C_TIKI_NO) ").append("OR ");
        bf.append       ("B.A_MIB_TYPE IS NOT NULL AND A.C_MIB_TYPE IS NULL ").append("OR ");
        bf.append       ("B.A_MIB_TYPE IS NULL AND A.C_MIB_TYPE IS NOT NULL ").append("OR ");
        bf.append       ("(B.A_MIB_TYPE IS NOT NULL AND A.C_MIB_TYPE IS NOT NULL AND ");
        bf.append           ("B.A_MIB_TYPE <> A.C_MIB_TYPE) ").append("OR ");
        bf.append       ("B.A_HASSEI_ID IS NOT NULL AND A.C_VALUE IS NULL ").append("OR ");
        bf.append       ("B.A_HASSEI_ID IS NULL AND A.C_VALUE IS NOT NULL ").append("OR ");
        bf.append       ("(B.A_HASSEI_ID IS NOT NULL AND A.C_VALUE IS NOT NULL AND ");
        bf.append           ("B.A_HASSEI_ID <> A.C_VALUE) ").append("OR ");
        bf.append       ("B.A_HA_FU_KBN IS NOT NULL AND A.C_JOTAISBT_CD IS NULL ").append("OR ");
        bf.append       ("B.A_HA_FU_KBN IS NULL AND A.C_JOTAISBT_CD IS NOT NULL ").append("OR ");
        bf.append       ("(B.A_HA_FU_KBN IS NOT NULL AND A.C_JOTAISBT_CD IS NOT NULL AND ");
        bf.append           ("B.A_HA_FU_KBN <> A.C_JOTAISBT_CD) ").append("OR ");
        bf.append       ("B.A_KEIHOU_CD <> A.C_KEIHO_CD ").append("OR ");
        bf.append       ("B.A_KEIHOUSBT_CD <> ");
        bf.append           ("DECODE(NVL(A.C_TIKISBT_CD, 0), 7, 3, A.C_KEIHOSBT_CD) ").append("OR ");
        bf.append       ("(B.A_TIKITANSISBT_CD <> ");
        bf.append           ("DECODE(A.C_KEIHOSBT_CD, ");
        bf.append               ("3, 0, 4, 0, ");
        bf.append               ("7, 0, 8, 0, A.C_TIKISBT_CD) OR DECODE(A.C_KEIHOSBT_CD, ");
        bf.append                   ("3, 0, 4, 0, ");
        bf.append                   ("7, 0, 8, 0, A.C_TIKISBT_CD) IS NULL) ").append("OR ");
        bf.append       ("B.A_TAIOUBUNRUI_CD IS NOT NULL AND A.C_TAIOBUNRUI_CD IS NULL ").append("OR ");
        bf.append       ("B.A_TAIOUBUNRUI_CD IS NULL AND A.C_TAIOBUNRUI_CD IS NOT NULL ").append("OR ");
        bf.append       ("(B.A_TAIOUBUNRUI_CD IS NOT NULL AND A.C_TAIOBUNRUI_CD IS NOT NULL AND ");
        bf.append           ("B.A_TAIOUBUNRUI_CD <> A.C_TAIOBUNRUI_CD) ").append("OR ");
        bf.append       ("B.A_TIDENMSK_FLG <> A.C_YOKUSI_FLG ").append("OR ");
        bf.append       ("B.A_KEIHO_MSK_FLG <> A.C_MASK_FLG ").append("OR ");
        bf.append       ("B.A_AUTO_DELIV_FLG <> A.C_HAISIN_FLG ").append("OR ");
        bf.append       ("B.A_AUTO_TAIO_FLG <> A.C_TAIO_FLG ").append("OR ");
        bf.append       ("B.A_TM1_FLG <> NVL(A.C_SIKI1_TAISYO_FLG, 0) ").append("OR ");
        bf.append       ("B.A_TM1_VALUE IS NOT NULL AND A.C_SIKI1_VALUE IS NULL ").append("OR ");
        bf.append       ("B.A_TM1_VALUE IS NULL AND A.C_SIKI1_VALUE IS NOT NULL ").append("OR ");
        bf.append       ("(B.A_TM1_VALUE IS NOT NULL AND A.C_SIKI1_VALUE IS NOT NULL AND ");
        bf.append           ("B.A_TM1_VALUE <> A.C_SIKI1_VALUE) ").append("OR ");
        bf.append       ("B.A_TM1_KHSBT_CD IS NOT NULL AND A.C_SIKI1_KEIHOSBT_CD IS NULL ").append("OR ");
        bf.append       ("B.A_TM1_KHSBT_CD IS NULL AND A.C_SIKI1_KEIHOSBT_CD IS NOT NULL ").append("OR ");
        bf.append       ("(B.A_TM1_KHSBT_CD IS NOT NULL AND A.C_SIKI1_KEIHOSBT_CD IS NOT NULL AND ");
        bf.append           ("B.A_TM1_KHSBT_CD <> A.C_SIKI1_KEIHOSBT_CD) ").append("OR ");
        bf.append       ("B.A_TM1_THBRI_CD IS NOT NULL AND A.C_SIKI1_TAIBUN_CD IS NULL ").append("OR ");
        bf.append       ("B.A_TM1_THBRI_CD IS NULL AND A.C_SIKI1_TAIBUN_CD IS NOT NULL ").append("OR ");
        bf.append       ("(B.A_TM1_THBRI_CD IS NOT NULL AND A.C_SIKI1_TAIBUN_CD IS NOT NULL AND ");
        bf.append           ("B.A_TM1_THBRI_CD <> A.C_SIKI1_TAIBUN_CD) ").append("OR ");
        bf.append       ("B.A_TM1_TMASK_FLG IS NOT NULL AND A.C_SIKI1_YOKUSI_FLG IS NULL ").append("OR ");
        bf.append       ("B.A_TM1_TMASK_FLG IS NULL AND A.C_SIKI1_YOKUSI_FLG IS NOT NULL ").append("OR ");
        bf.append       ("(B.A_TM1_TMASK_FLG IS NOT NULL AND A.C_SIKI1_YOKUSI_FLG IS NOT NULL AND ");
        bf.append           ("B.A_TM1_TMASK_FLG <> A.C_SIKI1_YOKUSI_FLG) ").append("OR ");
        bf.append       ("B.A_TM1_MASK_FLG IS NOT NULL AND A.C_SIKI1_MASK_FLG IS NULL ").append("OR ");
        bf.append       ("B.A_TM1_MASK_FLG IS NULL AND A.C_SIKI1_MASK_FLG IS NOT NULL ").append("OR ");
        bf.append       ("(B.A_TM1_MASK_FLG IS NOT NULL AND A.C_SIKI1_MASK_FLG IS NOT NULL AND ");
        bf.append           ("B.A_TM1_MASK_FLG <> A.C_SIKI1_MASK_FLG) ").append("OR ");
        bf.append       ("B.A_TM1_DELIV_FLG IS NOT NULL AND A.C_SIKI1_HAISIN_FLG IS NULL ").append("OR ");
        bf.append       ("B.A_TM1_DELIV_FLG IS NULL AND A.C_SIKI1_HAISIN_FLG IS NOT NULL ").append("OR ");
        bf.append       ("(B.A_TM1_DELIV_FLG IS NOT NULL AND A.C_SIKI1_HAISIN_FLG IS NOT NULL AND ");
        bf.append           ("B.A_TM1_DELIV_FLG <> A.C_SIKI1_HAISIN_FLG) ").append("OR ");
        bf.append       ("B.A_TM1_TAIO_FLG IS NOT NULL AND A.C_SIKI1_KANRI_FLG IS NULL ").append("OR ");
        bf.append       ("B.A_TM1_TAIO_FLG IS NULL AND A.C_SIKI1_KANRI_FLG IS NOT NULL ").append("OR ");
        bf.append       ("(B.A_TM1_TAIO_FLG IS NOT NULL AND A.C_SIKI1_KANRI_FLG IS NOT NULL AND ");
        bf.append           ("B.A_TM1_TAIO_FLG <> A.C_SIKI1_KANRI_FLG) ").append("OR ");
        bf.append       ("B.A_TM2_FLG <> NVL(A.C_SIKI2_TAISYO_FLG, 0) ").append("OR ");
        bf.append       ("B.A_TM2_VALUE IS NOT NULL AND A.C_SIKI2_VALUE IS NULL ").append("OR ");
        bf.append       ("B.A_TM2_VALUE IS NULL AND A.C_SIKI2_VALUE IS NOT NULL ").append("OR ");
        bf.append       ("(B.A_TM2_VALUE IS NOT NULL AND A.C_SIKI2_VALUE IS NOT NULL AND ");
        bf.append           ("B.A_TM2_VALUE <> A.C_SIKI2_VALUE) ").append("OR ");
        bf.append       ("B.A_TM2_KHSBT_CD IS NOT NULL AND A.C_SIKI2_KEIHOSBT_CD IS NULL ").append("OR ");
        bf.append       ("B.A_TM2_KHSBT_CD IS NULL AND A.C_SIKI2_KEIHOSBT_CD IS NOT NULL ").append("OR ");
        bf.append       ("(B.A_TM2_KHSBT_CD IS NOT NULL AND A.C_SIKI2_KEIHOSBT_CD IS NOT NULL AND ");
        bf.append           ("B.A_TM2_KHSBT_CD <> A.C_SIKI2_KEIHOSBT_CD) ").append("OR ");
        bf.append       ("B.A_TM2_THBRI_CD IS NOT NULL AND A.C_SIKI2_TAIBUN_CD IS NULL ").append("OR ");
        bf.append       ("B.A_TM2_THBRI_CD IS NULL AND A.C_SIKI2_TAIBUN_CD IS NOT NULL ").append("OR ");
        bf.append       ("(B.A_TM2_THBRI_CD IS NOT NULL AND A.C_SIKI2_TAIBUN_CD IS NOT NULL AND ");
        bf.append           ("B.A_TM2_THBRI_CD <> A.C_SIKI2_TAIBUN_CD) ").append("OR ");
        bf.append       ("B.A_TM2_TMASK_FLG IS NOT NULL AND A.C_SIKI2_YOKUSI_FLG IS NULL ").append("OR ");
        bf.append       ("B.A_TM2_TMASK_FLG IS NULL AND A.C_SIKI2_YOKUSI_FLG IS NOT NULL ").append("OR ");
        bf.append       ("(B.A_TM2_TMASK_FLG IS NOT NULL AND A.C_SIKI2_YOKUSI_FLG IS NOT NULL AND ");
        bf.append           ("B.A_TM2_TMASK_FLG <> A.C_SIKI2_YOKUSI_FLG) ").append("OR ");
        bf.append       ("B.A_TM2_MASK_FLG IS NOT NULL AND A.C_SIKI2_MASK_FLG IS NULL ").append("OR ");
        bf.append       ("B.A_TM2_MASK_FLG IS NULL AND A.C_SIKI2_MASK_FLG IS NOT NULL ").append("OR ");
        bf.append       ("(B.A_TM2_MASK_FLG IS NOT NULL AND A.C_SIKI2_MASK_FLG IS NOT NULL AND ");
        bf.append           ("B.A_TM2_MASK_FLG <> A.C_SIKI2_MASK_FLG) ").append("OR ");
        bf.append       ("B.A_TM2_DELIV_FLG IS NOT NULL AND A.C_SIKI2_HAISIN_FLG IS NULL ").append("OR ");
        bf.append       ("B.A_TM2_DELIV_FLG IS NULL AND A.C_SIKI2_HAISIN_FLG IS NOT NULL ").append("OR ");
        bf.append       ("(B.A_TM2_DELIV_FLG IS NOT NULL AND A.C_SIKI2_HAISIN_FLG IS NOT NULL AND ");
        bf.append           ("B.A_TM2_DELIV_FLG <> A.C_SIKI2_HAISIN_FLG) ").append("OR ");
        bf.append       ("B.A_TM2_TAIO_FLG IS NOT NULL AND A.C_SIKI2_KANRI_FLG IS NULL ").append("OR ");
        bf.append       ("B.A_TM2_TAIO_FLG IS NULL AND A.C_SIKI2_KANRI_FLG IS NOT NULL ").append("OR ");
        bf.append       ("(B.A_TM2_TAIO_FLG IS NOT NULL AND A.C_SIKI2_KANRI_FLG IS NOT NULL AND ");
        // CWK2-0139 SI4 修正開始
//        bf.append           ("B.A_TM2_TAIO_FLG <> A.C_SIKI2_KANRI_FLG) ");
        bf.append           ("B.A_TM2_TAIO_FLG <> A.C_SIKI2_KANRI_FLG) ").append("OR ");
        bf.append           ("B.A_XFER_ID <> ? ");
        // CWK2-0139 SI4 修正終了
        bf.append   (") ");
        insertSQL = bf.toString();
    }

    /**
     * <p>[概 要] 登録処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/04/05 CWK2-0139 SI4 対応。
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 登録件数
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int insert(DBConnection conn, IBusinessObject bo)
            throws SQLException {
        PreparedStatement pstmt = null;
        int index = 0;
        int count = 0;

        EsSotiBO sotiBo = (EsSotiBO)bo;

        try {
            pstmt = conn.prepareStatement(insertSQL);
            pstmt.setLong(++index, sotiBo.getDataSaId());
            pstmt.setLong(++index, sotiBo.getKansiIraiId());
            pstmt.setLong(++index, sotiBo.getDataSakuseiId());
            pstmt.setLong(++index, sotiBo.getDataSakuseiId());
            pstmt.setString(++index, sotiBo.getSotiId());
            // CWK2-0139 SI4 追加行
            pstmt.setString(++index, sotiBo.getDataSatblId());

            // 処理実行
            count = pstmt.executeUpdate();
        } finally {
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
        }
        return count;
    }

}

/*
 * $Log: EsChikiUpdateBeforeReDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
