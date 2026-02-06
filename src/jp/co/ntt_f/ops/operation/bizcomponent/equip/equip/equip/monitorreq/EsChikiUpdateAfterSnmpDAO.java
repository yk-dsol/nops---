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
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.CTaisyoFlgConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 差分の地気テーブルに更新後分（SNMP）を登録するクラスです。</p>
 * <p>[詳 細] ES_CHIKIテーブル登録クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class EsChikiUpdateAfterSnmpDAO extends AbstractSchemaDAO implements IInsertDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsChikiUpdateAfterSnmpDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "差分地気テーブル更新後機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "EsChikiUpdateAfterSnmpDAO");

    /**
     * 登録用の SQL 文です。
     */
    private String insertSQL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param userId ユーザID
     */
    public EsChikiUpdateAfterSnmpDAO(BusinessComponentContext context, String userId) {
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
        bf.append   ("A_DATA_SA_FLG, ");                        // データ作成フラグ
        bf.append   ("A_DATA_SAKUSEI_ID) ");                    // データ作成要求管理ＩＤ
        bf.append("SELECT ");
        bf.append   ("RAWTOHEX(A.C_REC_ID), ");        // 地気・レコードID
        bf.append   ("RPAD(' ',32,' '), ");            // 情報転送装置ＩＤ
        bf.append   ("RAWTOHEX(A.C_KANSI_ID), ");      // 地気・監視設備ID
        bf.append   ("A.C_TIKI_NO, ");                 // 地気・地気端子番号
        bf.append   ("A.C_KEIHO_CD, ");                // 地気・警報内容コード
        bf.append   ("A.C_KEIHOSBT_CD, ");             // 地気・警報種別コード
        bf.append   ("NVL(A.C_TIKISBT_CD,").append(EquipConstants.DEFAULT.TIKISBT_CD);
        bf.append   ("), ");                           // 地気・地気端子種別コード
        bf.append   ("A.C_TAIOBUNRUI_CD, ");           // 地気・対応分類コード
        bf.append   ("A.C_YOKUSI_FLG, ");              // 地気・停電時警報抑止フラグ
        bf.append   ("A.C_MASK_FLG, ");                // 地気・警報マスクフラグ
        bf.append   ("A.C_HAISIN_FLG, ");              // 地気・自動配信対象フラグ
        bf.append   ("A.C_TAIO_FLG, ");                // 地気・自動対応管理フラグ
        bf.append   ("NVL(A.C_SIKI1_TAISYO_FLG,").append(CTaisyoFlgConstants.FLAG_OFF);
        bf.append   ("), ");                           // 地気・時間しきい値1対象フラグ
        bf.append   ("A.C_SIKI1_VALUE, ");             // 地気・時間しきい値1設定値
        bf.append   ("A.C_SIKI1_KEIHOSBT_CD, ");       // 地気・時間しきい値1警報種別コード
        bf.append   ("A.C_SIKI1_TAIBUN_CD, ");         // 地気・時間しきい値1対応分類コード
        bf.append   ("A.C_SIKI1_YOKUSI_FLG, ");        // 地気・時間しきい値1停電時警報抑止フラグ
        bf.append   ("A.C_SIKI1_MASK_FLG, ");          // 地気・時間しきい値1警報マスクフラグ
        bf.append   ("A.C_SIKI1_HAISIN_FLG, ");        // 地気・時間しきい値1自動配信対象フラグ
        bf.append   ("A.C_SIKI1_KANRI_FLG, ");         // 地気・時間しきい値1自動対応管理フラグ
        bf.append   ("B.A_TM1_MACRO_FLG, ");           // 時間しきい値１マクロ警報対象フラグ
        bf.append   ("NVL(A.C_SIKI2_TAISYO_FLG,").append(CTaisyoFlgConstants.FLAG_OFF);
        bf.append   ("), ");                           // 地気・時間しきい値2対象フラグ
        bf.append   ("A.C_SIKI2_VALUE, ");             // 地気・時間しきい値2設定値
        bf.append   ("A.C_SIKI2_KEIHOSBT_CD, ");       // 地気・時間しきい値2警報種別コード
        bf.append   ("A.C_SIKI2_TAIBUN_CD, ");         // 地気・時間しきい値2対応分類コード
        bf.append   ("A.C_SIKI2_YOKUSI_FLG, ");        // 地気・時間しきい値2停電時警報抑止フラグ
        bf.append   ("A.C_SIKI2_MASK_FLG, ");          // 地気・時間しきい値2警報マスクフラグ
        bf.append   ("A.C_SIKI2_HAISIN_FLG, ");        // 地気・時間しきい値2自動配信対象フラグ
        bf.append   ("A.C_SIKI2_KANRI_FLG, ");         // 地気・時間しきい値2自動対応管理フラグ
        bf.append   ("B.A_TM2_MACRO_FLG, ");           // 時間しきい値２マクロ警報対象フラグ
        bf.append   ("B.A_MACRO_FLG, ");               // マクロ警報対象フラグ
        bf.append   ("DECODE(A.C_OID, NULL, NULL, ");
        bf.append       ("D.C_ENTERPRISE_OID ");       // ＳＮＭＰ－ＭＩＢ管理・ＭＩＢエンタープライズＯＩＤ
        bf.append       ("|| '.' || D.C_VENDOR_OID "); // ＳＮＭＰ－ＭＩＢ管理・ＭＩＢベンダＯＩＤ
        bf.append       ("|| '.' || A.C_OID), ");      // 地気・オブジェクトＩＤ
        bf.append   ("A.C_MIB_TYPE, ");                // 地気・MIB種別
        bf.append   ("A.C_VALUE, ");                   // 地気・ＳＮＭＰ警報値
        bf.append   ("A.C_JOTAISBT_CD, ");             // 地気・状態識別コード
        bf.append   ("A.C_TIMESTAMP, ");               // 地気・更新日時
        bf.append   ("SYSDATE, ");                     // レコード更新日時
        bf.append   ("'DATA-SAKUSEI', ");              // レコード更新者
        bf.append   ("A.C_DATA_SA_ID, ");              // 地気・データ作成要求ＩＤ
        bf.append   ("A.C_KANSI_IRAI_ID, ");           // 地気・監視依頼ＩＤ
        bf.append   (DataSaFlgConstants.AFTER_UPDATE).append(", ");     // データ作成フラグ
        bf.append   ("A.C_DATA_SAKUSEI_ID ");                  // データ作成要求管理ＩＤ
        bf.append("FROM ");
        bf.append   (concatWkSchemaNm("TW_TIKIINFO_KS A, "));   // 設備管理・地気
        bf.append   (concatKanshiSchemaNm("E_CHIKI B, "));   // 設備監視・地気
        bf.append   (concatWkSchemaNm("TW_KANSI_KS C, "));
        bf.append   (concatWkSchemaNm("TW_SNMP_MNG D "));
        bf.append("WHERE ");
        bf.append   ("A.C_DATA_SAKUSEI_ID = ? AND ");             // データ作成要求管理ID
        bf.append   ("C.C_DATA_SAKUSEI_ID = ? AND ");             // データ作成要求管理ID
        bf.append   ("D.C_DATA_SAKUSEI_ID(+) = ? AND ");             // データ作成要求管理ID
        bf.append   ("A.C_KANSI_ID = HEXTORAW(?) ");  // データ作成対象ＩＤ
        bf.append   ("AND ");
        bf.append   ("A.C_KANSI_ID = C.C_REC_ID ");
        bf.append   ("AND ");
        bf.append   ("C.C_SNMP_MIB_ID = D.C_REC_ID(+) ");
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
        bf.append       ("B.A_OID IS NOT NULL AND DECODE(A.C_OID, NULL, NULL, ");
        bf.append           ("D.C_ENTERPRISE_OID || '.' || D.C_VENDOR_OID || '.' || A.C_OID) IS NULL ").append("OR ");
        bf.append       ("B.A_OID IS NULL AND DECODE(A.C_OID, NULL, NULL, ");
        bf.append           ("D.C_ENTERPRISE_OID || '.' || D.C_VENDOR_OID || '.' || A.C_OID) IS NOT NULL ");
        bf.append       ("OR ");
        bf.append       ("(B.A_OID IS NOT NULL AND DECODE(A.C_OID, NULL, NULL, ");
        bf.append           ("D.C_ENTERPRISE_OID || '.' || D.C_VENDOR_OID || '.' || A.C_OID) IS NOT NULL AND ");
        bf.append               ("B.A_OID <> DECODE(A.C_OID, NULL, NULL, ");
        bf.append               ("D.C_ENTERPRISE_OID || '.' || D.C_VENDOR_OID || '.' || A.C_OID)) ").append("OR ");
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
        bf.append           ("B.A_TM2_TAIO_FLG <> A.C_SIKI2_KANRI_FLG) ");
        bf.append   (") ");
        insertSQL = bf.toString();
    }

    /**
     * <p>[概 要] 登録処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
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

        EsSotiBO esSotiBO = (EsSotiBO)bo;

        try {
            pstmt = conn.prepareStatement(insertSQL);
            pstmt.setLong(++index, esSotiBO.getDataSakuseiId());   // データ作成要求管理ＩＤ
            pstmt.setLong(++index, esSotiBO.getDataSakuseiId());   // データ作成要求管理ＩＤ
            pstmt.setLong(++index, esSotiBO.getDataSakuseiId());   // データ作成要求管理ＩＤ
            pstmt.setString(++index, esSotiBO.getSotiId());   // 監視装置ＩＤ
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
 * $Log: EsChikiUpdateAfterSnmpDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
