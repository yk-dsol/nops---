package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IInsertDataAccessObject;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.ntt_f.ops.common.bizcomponent.data.EquipConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.CTaisyoFlgConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 差分の計測テーブルに更新後分（SNMP）を登録するクラスです。</p>
 * <p>[詳 細] ES_KEISOKUテーブル登録クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class EsKeisokuUpdateAfterSnmpDAO extends AbstractSchemaDAO implements IInsertDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsKeisokuUpdateAfterSnmpDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "差分計測テーブル更新後機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "EsKeisokuUpdateAfterSnmpDAO");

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
    public EsKeisokuUpdateAfterSnmpDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("INSERT ");
        bf.append(HINT + " ");
        bf.append("INTO ");
        bf.append   (concatWkSchemaNm("ES_KEISOKU "));
        bf.append("( ");
        bf.append   ("A_KEISOKU_ID, ");          // 計測ＩＤ
        bf.append   ("A_XFER_ID, ");             // 情報転送装置ＩＤ
        bf.append   ("A_SOTI_ID, ");             // 監視装置ＩＤ
        bf.append   ("A_KEISOKU_NO, ");          // 計測端子番号
        bf.append   ("A_KEISOKU_CD, ");          // 計測内容ＣＤ
        bf.append   ("A_KEISOKUTANSISBT_CD, ");  // 計測端子種別ＣＤ
        bf.append   ("A_KEISOKUTANI_CD, ");      // 計測単位ＣＤ
        bf.append   ("A_BAIRITU, ");             // 倍率
        bf.append   ("A_HOSEI, ");               // 補正値
        bf.append   ("A_TEIKAKU, ");             // 定格容量値
        bf.append   ("A_KN_UP_FLG, ");           // 監視上限しきい値対象フラグ
        bf.append   ("A_KN_UP_VALUE, ");         // 監視上限しきい値設定値
        bf.append   ("A_KN_UP_KHSBT_CD, ");      // 監視上限しきい値警報種別ＣＤ
        bf.append   ("A_KN_UP_THBRI_CD, ");      // 監視上限しきい値対応分類ＣＤ
        bf.append   ("A_KN_UP_TMASK_FLG, ");     // 監視上限しきい値停電マスクフラグ
        bf.append   ("A_KN_UP_MASK_FLG, ");      // 監視上限しきい値作業警報マスクフラグ
        bf.append   ("A_KN_UP_DELIV_FLG, ");     // 監視上限しきい値自動配信対象フラグ
        bf.append   ("A_KN_UP_TAIO_FLG, ");      // 監視上限しきい値自動対応管理フラグ
        bf.append   ("A_KN_UP_MACRO_FLG, ");     // 監視上限しきい値マクロ警報対象フラグ
        bf.append   ("A_KN_DN_FLG, ");           // 監視下限しきい値対象フラグ
        bf.append   ("A_KN_DN_VALUE, ");         // 監視下限しきい値設定値
        bf.append   ("A_KN_DN_KHSBT_CD, ");      // 監視下限しきい値警報種別ＣＤ
        bf.append   ("A_KN_DN_THBRI_CD, ");      // 監視下限しきい値対応分類ＣＤ
        bf.append   ("A_KN_DN_TMASK_FLG, ");     // 監視下限しきい値停電マスクフラグ
        bf.append   ("A_KN_DN_MASK_FLG, ");      // 監視下限しきい値作業警報マスクフラグ
        bf.append   ("A_KN_DN_DELIV_FLG, ");     // 監視下限しきい値自動配信対象フラグ
        bf.append   ("A_KN_DN_TAIO_FLG, ");      // 監視下限しきい値自動対応管理フラグ
        bf.append   ("A_KN_DN_MACRO_FLG, ");     // 監視下限しきい値マクロ警報対象フラグ
        bf.append   ("A_HZ_UP_FLG, ");           // 保全上限しきい値対象フラグ
        bf.append   ("A_HZ_UP_VALUE, ");         // 保全上限しきい値設定値
        bf.append   ("A_HZ_UP_KHSBT_CD, ");      // 保全上限しきい値警報種別ＣＤ
        bf.append   ("A_HZ_UP_THBRI_CD, ");      // 保全上限しきい値対応分類ＣＤ
        bf.append   ("A_HZ_UP_TMASK_FLG, ");     // 保全上限しきい値停電マスクフラグ
        bf.append   ("A_HZ_UP_MASK_FLG, ");      // 保全上限しきい値作業警報マスクフラグ
        bf.append   ("A_HZ_UP_DELIV_FLG, ");     // 保全上限しきい値自動配信対象フラグ
        bf.append   ("A_HZ_UP_TAIO_FLG, ");      // 保全上限しきい値自動対応管理フラグ
        bf.append   ("A_HZ_UP_MACRO_FLG, ");     // 保全上限しきい値マクロ警報対象フラグ
        bf.append   ("A_HZ_DN_FLG, ");           // 保全下限しきい値対象フラグ
        bf.append   ("A_HZ_DN_VALUE, ");         // 保全下限しきい値設定値
        bf.append   ("A_HZ_DN_KHSBT_CD, ");      // 保全下限しきい値警報種別ＣＤ
        bf.append   ("A_HZ_DN_THBRI_CD, ");      // 保全下限しきい値対応分類ＣＤ
        bf.append   ("A_HZ_DN_TMASK_FLG, ");     // 保全下限しきい値停電マスクフラグ
        bf.append   ("A_HZ_DN_MASK_FLG, ");      // 保全下限しきい値作業警報マスクフラグ
        bf.append   ("A_HZ_DN_DELIV_FLG, ");     // 保全下限しきい値自動配信対象フラグ
        bf.append   ("A_HZ_DN_TAIO_FLG, ");      // 保全下限しきい値自動対応管理フラグ
        bf.append   ("A_HZ_DN_MACRO_FLG, ");     // 保全下限しきい値マクロ警報対象フラグ
        bf.append   ("A_OID, ");                 // ＯＩＤ
        bf.append   ("A_DATA_TIMESTANP, ");      // データ作成日時
        bf.append   ("A_REC_TIMESTAMP, ");       // レコード更新日時
        bf.append   ("A_REC_UPDATE_ID, ");       // レコード更新者
        bf.append   ("A_DATA_SA_ID, ");          // データ作成要求ＩＤ
        bf.append   ("A_KANSI_IRAI_ID, ");       // 監視依頼ＩＤ
        bf.append   ("A_DATA_SA_FLG, ");                        // データ作成フラグ
        bf.append   ("A_DATA_SAKUSEI_ID) ");                    // データ作成要求管理ＩＤ
        bf.append("SELECT ");
        bf.append   ("RAWTOHEX(A.C_REC_ID), ");         // 計測・レコードID
        bf.append   ("RPAD(' ',32,' '), ");             // 情報転送装置ＩＤ
        bf.append   ("RAWTOHEX(A.C_KANSI_ID), ");       // 計測・監視設備ID
        bf.append   ("A.C_KEISOKU_NO, ");               // 計測・計測端子番号
        bf.append   ("A.C_KEISOKU_CD, ");               // 計測・計測内容コード
        bf.append   ("NVL(A.C_KEISOKUSBT_CD,").append(EquipConstants.DEFAULT.KEISOKUSBT_CD);
        bf.append   ("), ");                            // 計測・計測端子種別コード
        bf.append   ("A.C_KEISOKUTANI_CD, ");           // 計測・計測単位コード
        bf.append   ("A.C_BAIRITU, ");                  // 計測・倍率
        bf.append   ("NVL(A.C_HOSEI,").append(EquipConstants.DEFAULT.HOSEI).append("), "); // 計測・補正値
        bf.append   ("A.C_TEIKAKU, ");                  // 計測・定格値
        bf.append   ("NVL(A.C_KANMAX_TAISYO_FLG,").append(CTaisyoFlgConstants.FLAG_OFF);
        bf.append   ("), ");                            // 計測・監視上限しきい値対象フラグ
        bf.append   ("A.C_KANMAX_VALUE, ");             // 計測・監視上限しきい値設定値
        bf.append   ("A.C_KANMAX_SBT_CD, ");            // 計測・監視上限しきい値警報種別コード
        bf.append   ("A.C_KANMAX_TAIBUN_CD, ");         // 計測・監視上限しきい値対応分類コード
        bf.append   ("A.C_KANMAX_YOKUSI_FLG, ");        // 計測・監視上限しきい値停電時警報抑止フラグ
        bf.append   ("A.C_KANMAX_MASK_FLG, ");          // 計測・監視上限しきい値警報マスクフラグ
        bf.append   ("A.C_KANMAX_HAISIN_FLG, ");        // 計測・監視上限しきい値自動配信対象フラグ
        bf.append   ("A.C_KANMAX_TAIO_FLG, ");          // 計測・監視上限しきい値自動対応管理フラグ
        bf.append   ("B.A_KN_UP_MACRO_FLG, ");          // 監視上限しきい値マクロ警報対象フラグ
        bf.append   ("NVL(A.C_KANMIN_TAISYO_FLG,").append(CTaisyoFlgConstants.FLAG_OFF);
        bf.append   ("), ");                            // 計測・監視下限しきい値対象フラグ
        bf.append   ("A.C_KANMIN_VALUE, ");             // 計測・監視下限しきい値設定値
        bf.append   ("A.C_KANMIN_SBT_CD, ");            // 計測・監視下限しきい値警報種別コード
        bf.append   ("A.C_KANMIN_TAIBUN_CD, ");         // 計測・監視下限しきい値対応分類コード
        bf.append   ("A.C_KANMIN_YOKUSI_FLG, ");        // 計測・監視下限しきい値停電時警報抑止フラグ
        bf.append   ("A.C_KANMIN_MASK_FLG, ");          // 計測・監視下限しきい値警報マスクフラグ
        bf.append   ("A.C_KANMIN_HAISIN_FLG, ");        // 計測・監視下限しきい値自動配信対象フラグ
        bf.append   ("A.C_KANMIN_TAIO_FLG, ");          // 計測・監視下限しきい値自動対応管理フラグ
        bf.append   ("B.A_KN_DN_MACRO_FLG, ");          // 監視下限しきい値マクロ警報対象フラグ
        bf.append   ("NVL(A.C_HOZMAX_TAISYO_FLG,").append(CTaisyoFlgConstants.FLAG_OFF);
        bf.append   ("), ");                            // 計測・保全上限しきい値対象フラグ
        bf.append   ("A.C_HOZMAX_VALUE, ");             // 計測・保全上限しきい値設定値
        bf.append   ("A.C_HOZMAX_SBT_CD, ");            // 計測・保全上限しきい値警報種別コード
        bf.append   ("A.C_HOZMAX_TAIBUN_CD, ");         // 計測・保全上限しきい値対応分類コード
        bf.append   ("A.C_HOZMAX_YOKUSI_FLG, ");        // 計測・保全上限しきい値停電時警報抑止フラグ
        bf.append   ("A.C_HOZMAX_MASK_FLG, ");          // 計測・保全上限しきい値警報マスクフラグ
        bf.append   ("A.C_HOZMAX_HAISIN_FLG, ");        // 計測・保全上限しきい値自動配信対象フラグ
        bf.append   ("A.C_HOZMAX_TAIO_FLG, ");          // 計測・保全上限しきい値自動対応管理フラグ
        bf.append   ("B.A_HZ_UP_MACRO_FLG, ");          // 保全上限しきい値マクロ警報対象フラグ
        bf.append   ("NVL(A.C_HOZMIN_TAISYO_FLG,").append(CTaisyoFlgConstants.FLAG_OFF);
        bf.append   ("), ");                            // 計測・保全下限しきい値対象フラグ
        bf.append   ("A.C_HOZMIN_VALUE, ");             // 計測・保全下限しきい値設定値
        bf.append   ("A.C_HOZMIN_SBT_CD, ");            // 計測・保全下限しきい値警報種別コード
        bf.append   ("A.C_HOZMIN_TAIBUN_CD, ");         // 計測・保全下限しきい値対応分類コード
        bf.append   ("A.C_HOZMIN_YOKUSI_FLG, ");        // 計測・保全下限しきい値停電時警報抑止フラグ
        bf.append   ("A.C_HOZMIN_MASK_FLG, ");          // 計測・保全下限しきい値警報マスクフラグ
        bf.append   ("A.C_HOZMIN_HAISIN_FLG, ");        // 計測・保全下限しきい値自動配信対象フラグ
        bf.append   ("A.C_HOZMIN_TAIO_FLG, ");          // 計測・保全下限しきい値自動対応管理フラグ
        bf.append   ("B.A_HZ_DN_MACRO_FLG, ");          // 保全下限しきい値マクロ警報対象フラグ
        bf.append   ("DECODE(A.C_OID, NULL, NULL, ");
        bf.append       ("D.C_ENTERPRISE_OID ");       // ＳＮＭＰ－ＭＩＢ管理・ＭＩＢエンタープライズＯＩＤ
        bf.append       ("|| '.' || D.C_VENDOR_OID "); // ＳＮＭＰ－ＭＩＢ管理・ＭＩＢベンダＯＩＤ
        bf.append       ("|| '.' || A.C_OID), ");      // 計測・オブジェクトＩＤ
        bf.append   ("A.C_TIMESTAMP, ");              // 計測・更新日時
        bf.append   ("SYSDATE, ");                    // レコード更新日時
        bf.append   ("'DATA-SAKUSEI', ");             // レコード更新者
        bf.append   ("A.C_DATA_SA_ID, ");             // 計測・データ作成要求ＩＤ
        bf.append   ("A.C_KANSI_IRAI_ID, ");          // 計測・監視依頼ＩＤ
        bf.append   ("6, ");                           // データ作成フラグ
        bf.append   ("A.C_DATA_SAKUSEI_ID ");          // データ作成要求管理ＩＤ
        bf.append("FROM ");
        bf.append   (concatWkSchemaNm("TW_KEISOKUINFO A, "));     // 設備管理・計測
        bf.append   (concatKanshiSchemaNm("E_KEISOKU B, "));      // 設備監視・計測
        bf.append   (concatWkSchemaNm("TW_KANSI_KS C, "));
        bf.append   (concatWkSchemaNm("TW_SNMP_MNG D "));
        bf.append("WHERE ");
        bf.append   ("A.C_DATA_SAKUSEI_ID = ? AND ");             // データ作成要求管理ID
        bf.append   ("C.C_DATA_SAKUSEI_ID = ? AND ");             // データ作成要求管理ID
        bf.append   ("D.C_DATA_SAKUSEI_ID(+) = ? AND ");             // データ作成要求管理ID
        bf.append   ("A.C_KANSI_ID = HEXTORAW(?) ");
        bf.append   ("AND ");
        bf.append   ("A.C_KANSI_ID = C.C_REC_ID ");
        bf.append   ("AND ");
        bf.append   ("C.C_SNMP_MIB_ID = D.C_REC_ID(+) ");
        bf.append   ("AND ");
        bf.append   ("B.A_KEISOKU_ID = RAWTOHEX(A.C_REC_ID) ");
        bf.append   ("AND ( ");
        bf.append       ("B.A_KEISOKU_NO IS NOT NULL AND A.C_KEISOKU_NO IS NULL ").append("OR ");
        bf.append       ("B.A_KEISOKU_NO IS NULL AND A.C_KEISOKU_NO IS NOT NULL ").append("OR ");
        bf.append       ("(B.A_KEISOKU_NO IS NOT NULL AND A.C_KEISOKU_NO IS NOT NULL AND ");
        bf.append           ("B.A_KEISOKU_NO <> A.C_KEISOKU_NO) ").append("OR ");
        bf.append       ("B.A_OID IS NOT NULL AND DECODE(A.C_OID, NULL, NULL, ");
        bf.append           ("D.C_ENTERPRISE_OID || '.' || D.C_VENDOR_OID || '.' || A.C_OID) IS NULL ").append("OR ");
        bf.append       ("B.A_OID IS NULL AND DECODE(A.C_OID, NULL, NULL, ");
        bf.append           ("D.C_ENTERPRISE_OID || '.' || D.C_VENDOR_OID || '.' || A.C_OID) IS NOT NULL ");
        bf.append       ("OR ");
        bf.append       ("(B.A_OID IS NOT NULL AND DECODE(A.C_OID, NULL, NULL, ");
        bf.append           ("D.C_ENTERPRISE_OID || '.' || D.C_VENDOR_OID || '.' || A.C_OID) IS NOT NULL AND ");
        bf.append           ("B.A_OID <> DECODE(A.C_OID, NULL, NULL, ");
        bf.append           ("D.C_ENTERPRISE_OID || '.' || D.C_VENDOR_OID || '.' || A.C_OID)) ").append("OR ");
        bf.append       ("B.A_KEISOKU_CD <> A.C_KEISOKU_CD ").append("OR ");
        bf.append       ("B.A_KEISOKUTANSISBT_CD <> NVL(A.C_KEISOKUSBT_CD, 0) ").append("OR ");
        bf.append       ("B.A_KEISOKUTANI_CD <> A.C_KEISOKUTANI_CD ").append("OR ");
        bf.append       ("B.A_BAIRITU <> A.C_BAIRITU ").append("OR ");
        bf.append       ("B.A_HOSEI <> NVL(A.C_HOSEI, 0) ").append("OR ");
        bf.append       ("B.A_TEIKAKU IS NOT NULL AND A.C_TEIKAKU IS NULL ").append("OR ");
        bf.append       ("B.A_TEIKAKU IS NULL AND A.C_TEIKAKU IS NOT NULL ").append("OR ");
        bf.append       ("(B.A_TEIKAKU IS NOT NULL AND A.C_TEIKAKU IS NOT NULL AND ");
        bf.append           ("B.A_TEIKAKU <> A.C_TEIKAKU) ").append("OR ");
        bf.append       ("B.A_KN_UP_FLG <> NVL(A.C_KANMAX_TAISYO_FLG, 0) ").append("OR ");
        bf.append       ("B.A_KN_UP_VALUE IS NOT NULL AND A.C_KANMAX_VALUE IS NULL ").append("OR ");
        bf.append       ("B.A_KN_UP_VALUE IS NULL AND A.C_KANMAX_VALUE IS NOT NULL ").append("OR ");
        bf.append       ("(B.A_KN_UP_VALUE IS NOT NULL AND A.C_KANMAX_VALUE IS NOT NULL AND ");
        bf.append           ("B.A_KN_UP_VALUE <> A.C_KANMAX_VALUE) ").append("OR ");
        bf.append       ("B.A_KN_UP_KHSBT_CD IS NOT NULL AND ");
        bf.append           ("DECODE(NVL(A.C_KANMAX_TAISYO_FLG, 0), 0, 2, A.C_KANMAX_SBT_CD) IS NULL ").append("OR ");
        bf.append       ("B.A_KN_UP_KHSBT_CD IS NULL AND ");
        bf.append           ("DECODE(NVL(A.C_KANMAX_TAISYO_FLG, 0), 0, 2, A.C_KANMAX_SBT_CD) IS NOT NULL ");
        bf.append       ("OR ");
        bf.append       ("(B.A_KN_UP_KHSBT_CD IS NOT NULL AND ");
        bf.append           ("DECODE(NVL(A.C_KANMAX_TAISYO_FLG, 0), 0, 2, A.C_KANMAX_SBT_CD) IS NOT NULL AND ");
        bf.append           ("B.A_KN_UP_KHSBT_CD <> DECODE(NVL(A.C_KANMAX_TAISYO_FLG, 0), 0, 2, A.C_KANMAX_SBT_CD)) ");
        bf.append       ("OR ");
        bf.append       ("B.A_KN_UP_THBRI_CD IS NOT NULL AND ");
        bf.append           ("DECODE(NVL(A.C_KANMAX_TAISYO_FLG, 0), 0, NULL, A.C_KANMAX_TAIBUN_CD) IS NULL ");
        bf.append       ("OR ");
        bf.append       ("B.A_KN_UP_THBRI_CD IS NULL AND ");
        bf.append           ("DECODE(NVL(A.C_KANMAX_TAISYO_FLG, 0), 0, NULL, A.C_KANMAX_TAIBUN_CD) IS NOT NULL ");
        bf.append       ("OR ");
        bf.append       ("(B.A_KN_UP_THBRI_CD IS NOT NULL AND ");
        bf.append           ("DECODE(NVL(A.C_KANMAX_TAISYO_FLG, 0), 0, NULL, A.C_KANMAX_TAIBUN_CD) IS NOT NULL AND ");
        bf.append           ("B.A_KN_UP_THBRI_CD <> ");
        bf.append           ("DECODE(NVL(A.C_KANMAX_TAISYO_FLG, 0), 0, NULL, A.C_KANMAX_TAIBUN_CD)) ");
        bf.append       ("OR ");
        bf.append       ("B.A_KN_UP_TMASK_FLG IS NOT NULL AND ");
        bf.append           ("DECODE(NVL(A.C_KANMAX_TAISYO_FLG, 0), 0, 0, A.C_KANMAX_YOKUSI_FLG) IS NULL ");
        bf.append       ("OR ");
        bf.append       ("B.A_KN_UP_TMASK_FLG IS NULL AND ");
        bf.append           ("DECODE(NVL(A.C_KANMAX_TAISYO_FLG, 0), 0, 0, A.C_KANMAX_YOKUSI_FLG) IS NOT NULL ");
        bf.append       ("OR ");
        bf.append       ("(B.A_KN_UP_TMASK_FLG IS NOT NULL AND ");
        bf.append           ("DECODE(NVL(A.C_KANMAX_TAISYO_FLG, 0), 0, 0, A.C_KANMAX_YOKUSI_FLG) IS NOT NULL AND ");
        bf.append           ("B.A_KN_UP_TMASK_FLG <> ");
        bf.append           ("DECODE(NVL(A.C_KANMAX_TAISYO_FLG, 0), 0, 0, A.C_KANMAX_YOKUSI_FLG)) ");
        bf.append       ("OR ");
        bf.append       ("B.A_KN_UP_MASK_FLG IS NOT NULL AND ");
        bf.append           ("DECODE(NVL(A.C_KANMAX_TAISYO_FLG, 0), 0, 0, A.C_KANMAX_MASK_FLG) IS NULL ");
        bf.append       ("OR ");
        bf.append       ("B.A_KN_UP_MASK_FLG IS NULL AND ");
        bf.append           ("DECODE(NVL(A.C_KANMAX_TAISYO_FLG, 0), 0, 0, A.C_KANMAX_MASK_FLG) IS NOT NULL ");
        bf.append       ("OR ");
        bf.append       ("(B.A_KN_UP_MASK_FLG IS NOT NULL AND ");
        bf.append           ("DECODE(NVL(A.C_KANMAX_TAISYO_FLG, 0), 0, 0, A.C_KANMAX_MASK_FLG) IS NOT NULL AND ");
        bf.append           ("B.A_KN_UP_MASK_FLG <> ");
        bf.append           ("DECODE(NVL(A.C_KANMAX_TAISYO_FLG, 0), 0, 0, A.C_KANMAX_MASK_FLG)) ");
        bf.append       ("OR ");
        bf.append       ("B.A_KN_UP_DELIV_FLG IS NOT NULL AND ");
        bf.append           ("DECODE(NVL(A.C_KANMAX_TAISYO_FLG, 0), 0, 0, A.C_KANMAX_HAISIN_FLG) IS NULL ");
        bf.append       ("OR ");
        bf.append       ("B.A_KN_UP_DELIV_FLG IS NULL AND ");
        bf.append           ("DECODE(NVL(A.C_KANMAX_TAISYO_FLG, 0), 0, 0, A.C_KANMAX_HAISIN_FLG) IS NOT NULL ");
        bf.append       ("OR ");
        bf.append       ("(B.A_KN_UP_DELIV_FLG IS NOT NULL AND ");
        bf.append           ("DECODE(NVL(A.C_KANMAX_TAISYO_FLG, 0), 0, 0, A.C_KANMAX_HAISIN_FLG) IS NOT NULL AND ");
        bf.append           ("B.A_KN_UP_DELIV_FLG <> ");
        bf.append           ("DECODE(NVL(A.C_KANMAX_TAISYO_FLG, 0), 0, 0, A.C_KANMAX_HAISIN_FLG)) ");
        bf.append       ("OR ");
        bf.append       ("B.A_KN_UP_TAIO_FLG IS NOT NULL AND ");
        bf.append           ("DECODE(NVL(A.C_KANMAX_TAISYO_FLG, 0), 0, 0, A.C_KANMAX_TAIO_FLG) IS NULL ");
        bf.append       ("OR ");
        bf.append       ("B.A_KN_UP_TAIO_FLG IS NULL AND ");
        bf.append           ("DECODE(NVL(A.C_KANMAX_TAISYO_FLG, 0), 0, 0, A.C_KANMAX_TAIO_FLG) IS NOT NULL ");
        bf.append       ("OR ");
        bf.append       ("(B.A_KN_UP_TAIO_FLG IS NOT NULL AND ");
        bf.append           ("DECODE(NVL(A.C_KANMAX_TAISYO_FLG, 0), 0, 0, A.C_KANMAX_TAIO_FLG) IS NOT NULL AND ");
        bf.append           ("B.A_KN_UP_TAIO_FLG <> ");
        bf.append           ("DECODE(NVL(A.C_KANMAX_TAISYO_FLG, 0), 0, 0, A.C_KANMAX_TAIO_FLG)) ");
        bf.append       ("OR ");
        bf.append       ("B.A_KN_DN_FLG <> NVL(A.C_KANMIN_TAISYO_FLG, 0) ").append("OR ");
        bf.append       ("B.A_KN_DN_VALUE IS NOT NULL AND A.C_KANMIN_VALUE IS NULL ").append("OR ");
        bf.append       ("B.A_KN_DN_VALUE IS NULL AND A.C_KANMIN_VALUE IS NOT NULL ").append("OR ");
        bf.append       ("(B.A_KN_DN_VALUE IS NOT NULL AND A.C_KANMIN_VALUE IS NOT NULL AND ");
        bf.append           ("B.A_KN_DN_VALUE <> A.C_KANMIN_VALUE) ").append("OR ");
        bf.append       ("B.A_KN_DN_KHSBT_CD IS NOT NULL AND ");
        bf.append           ("DECODE(NVL(A.C_KANMIN_TAISYO_FLG, 0), 0, 2, A.C_KANMIN_SBT_CD) IS NULL ");
        bf.append       ("OR ");
        bf.append       ("B.A_KN_DN_KHSBT_CD IS NULL AND ");
        bf.append           ("DECODE(NVL(A.C_KANMIN_TAISYO_FLG, 0), 0, 2, A.C_KANMIN_SBT_CD) IS NOT NULL ");
        bf.append       ("OR ");
        bf.append       ("(B.A_KN_DN_KHSBT_CD IS NOT NULL AND ");
        bf.append           ("DECODE(NVL(A.C_KANMIN_TAISYO_FLG, 0), 0, 2, A.C_KANMIN_SBT_CD) IS NOT NULL AND ");
        bf.append           ("B.A_KN_DN_KHSBT_CD <> DECODE(NVL(A.C_KANMIN_TAISYO_FLG, 0), 0, 2, A.C_KANMIN_SBT_CD)) ");
        bf.append       ("OR ");
        bf.append       ("B.A_KN_DN_THBRI_CD IS NOT NULL AND ");
        bf.append           ("DECODE(NVL(A.C_KANMIN_TAISYO_FLG, 0), 0, NULL, A.C_KANMIN_TAIBUN_CD) IS NULL ");
        bf.append       ("OR ");
        bf.append       ("B.A_KN_DN_THBRI_CD IS NULL AND ");
        bf.append           ("DECODE(NVL(A.C_KANMIN_TAISYO_FLG, 0), 0, NULL, A.C_KANMIN_TAIBUN_CD) IS NOT NULL ");
        bf.append       ("OR ");
        bf.append       ("(B.A_KN_DN_THBRI_CD IS NOT NULL AND ");
        bf.append           ("DECODE(NVL(A.C_KANMIN_TAISYO_FLG, 0), 0, NULL, A.C_KANMIN_TAIBUN_CD) IS NOT NULL AND ");
        bf.append           ("B.A_KN_DN_THBRI_CD <> ");
        bf.append           ("DECODE(NVL(A.C_KANMIN_TAISYO_FLG, 0), 0, NULL, A.C_KANMIN_TAIBUN_CD)) ");
        bf.append       ("OR ");
        bf.append       ("B.A_KN_DN_TMASK_FLG IS NOT NULL AND ");
        bf.append           ("DECODE(NVL(A.C_KANMIN_TAISYO_FLG, 0), 0, 0, A.C_KANMIN_YOKUSI_FLG) IS NULL ");
        bf.append       ("OR ");
        bf.append       ("B.A_KN_DN_TMASK_FLG IS NULL AND ");
        bf.append           ("DECODE(NVL(A.C_KANMIN_TAISYO_FLG, 0), 0, 0, A.C_KANMIN_YOKUSI_FLG) IS NOT NULL ");
        bf.append       ("OR ");
        bf.append       ("(B.A_KN_DN_TMASK_FLG IS NOT NULL AND ");
        bf.append           ("DECODE(NVL(A.C_KANMIN_TAISYO_FLG, 0), 0, 0, A.C_KANMIN_YOKUSI_FLG) IS NOT NULL AND ");
        bf.append           ("B.A_KN_DN_TMASK_FLG <> ");
        bf.append           ("DECODE(NVL(A.C_KANMIN_TAISYO_FLG, 0), 0, 0, A.C_KANMIN_YOKUSI_FLG)) ");
        bf.append       ("OR ");
        bf.append       ("B.A_KN_DN_MASK_FLG IS NOT NULL AND ");
        bf.append           ("DECODE(NVL(A.C_KANMIN_TAISYO_FLG, 0), 0, 0, A.C_KANMIN_MASK_FLG) IS NULL ");
        bf.append       ("OR ");
        bf.append       ("B.A_KN_DN_MASK_FLG IS NULL AND ");
        bf.append           ("DECODE(NVL(A.C_KANMIN_TAISYO_FLG, 0), 0, 0, A.C_KANMIN_MASK_FLG) IS NOT NULL ");
        bf.append       ("OR ");
        bf.append       ("(B.A_KN_DN_MASK_FLG IS NOT NULL AND ");
        bf.append           ("DECODE(NVL(A.C_KANMIN_TAISYO_FLG, 0), 0, 0, A.C_KANMIN_MASK_FLG) IS NOT NULL AND ");
        bf.append           ("B.A_KN_DN_MASK_FLG <> ");
        bf.append           ("DECODE(NVL(A.C_KANMIN_TAISYO_FLG, 0), 0, 0, A.C_KANMIN_MASK_FLG)) ");
        bf.append       ("OR ");
        bf.append       ("B.A_KN_DN_DELIV_FLG IS NOT NULL AND ");
        bf.append           ("DECODE(NVL(A.C_KANMIN_TAISYO_FLG, 0), 0, 0, A.C_KANMIN_HAISIN_FLG) IS NULL ");
        bf.append       ("OR ");
        bf.append       ("B.A_KN_DN_DELIV_FLG IS NULL AND ");
        bf.append           ("DECODE(NVL(A.C_KANMIN_TAISYO_FLG, 0), 0, 0, A.C_KANMIN_HAISIN_FLG) IS NOT NULL ");
        bf.append       ("OR ");
        bf.append       ("(B.A_KN_DN_DELIV_FLG IS NOT NULL AND ");
        bf.append           ("DECODE(NVL(A.C_KANMIN_TAISYO_FLG, 0), 0, 0, A.C_KANMIN_HAISIN_FLG) IS NOT NULL AND ");
        bf.append           ("B.A_KN_DN_DELIV_FLG <> ");
        bf.append           ("DECODE(NVL(A.C_KANMIN_TAISYO_FLG, 0), 0, 0, A.C_KANMIN_HAISIN_FLG)) ");
        bf.append       ("OR ");
        bf.append       ("B.A_KN_DN_TAIO_FLG IS NOT NULL AND ");
        bf.append           ("DECODE(NVL(A.C_KANMIN_TAISYO_FLG, 0), 0, 0, A.C_KANMIN_TAIO_FLG) IS NULL ");
        bf.append       ("OR ");
        bf.append       ("B.A_KN_DN_TAIO_FLG IS NULL AND ");
        bf.append           ("DECODE(NVL(A.C_KANMIN_TAISYO_FLG, 0), 0, 0, A.C_KANMIN_TAIO_FLG) IS NOT NULL ");
        bf.append       ("OR ");
        bf.append       ("(B.A_KN_DN_TAIO_FLG IS NOT NULL AND ");
        bf.append           ("DECODE(NVL(A.C_KANMIN_TAISYO_FLG, 0), 0, 0, A.C_KANMIN_TAIO_FLG) IS NOT NULL AND ");
        bf.append           ("B.A_KN_DN_TAIO_FLG <> ");
        bf.append           ("DECODE(NVL(A.C_KANMIN_TAISYO_FLG, 0), 0, 0, A.C_KANMIN_TAIO_FLG)) ");
        bf.append       ("OR ");
        bf.append       ("B.A_HZ_UP_FLG <> NVL(A.C_HOZMAX_TAISYO_FLG, 0) ").append("OR ");
        bf.append       ("B.A_HZ_UP_VALUE IS NOT NULL AND A.C_HOZMAX_VALUE IS NULL ").append("OR ");
        bf.append       ("B.A_HZ_UP_VALUE IS NULL AND A.C_HOZMAX_VALUE IS NOT NULL ").append("OR ");
        bf.append       ("(B.A_HZ_UP_VALUE IS NOT NULL AND A.C_HOZMAX_VALUE IS NOT NULL AND ");
        bf.append           ("B.A_HZ_UP_VALUE <> A.C_HOZMAX_VALUE) ").append("OR ");
        bf.append       ("B.A_HZ_UP_KHSBT_CD IS NOT NULL AND ");
        bf.append           ("DECODE(NVL(A.C_HOZMAX_TAISYO_FLG, 0), 0, 9, A.C_HOZMAX_SBT_CD) IS NULL ").append("OR ");
        bf.append       ("B.A_HZ_UP_KHSBT_CD IS NULL AND ");
        bf.append           ("DECODE(NVL(A.C_HOZMAX_TAISYO_FLG, 0), 0, 9, A.C_HOZMAX_SBT_CD) IS NOT NULL ");
        bf.append       ("OR ");
        bf.append       ("(B.A_HZ_UP_KHSBT_CD IS NOT NULL AND ");
        bf.append           ("DECODE(NVL(A.C_HOZMAX_TAISYO_FLG, 0), 0, 9, A.C_HOZMAX_SBT_CD) IS NOT NULL AND ");
        bf.append           ("B.A_HZ_UP_KHSBT_CD <> DECODE(NVL(A.C_HOZMAX_TAISYO_FLG, 0), 0, 9, A.C_HOZMAX_SBT_CD)) ");
        bf.append       ("OR ");
        bf.append       ("B.A_HZ_UP_THBRI_CD IS NOT NULL AND ");
        bf.append           ("DECODE(NVL(A.C_HOZMAX_TAISYO_FLG, 0), 0, NULL, A.C_HOZMAX_TAIBUN_CD) IS NULL ");
        bf.append       ("OR ");
        bf.append       ("B.A_HZ_UP_THBRI_CD IS NULL AND ");
        bf.append           ("DECODE(NVL(A.C_HOZMAX_TAISYO_FLG, 0), 0, NULL, A.C_HOZMAX_TAIBUN_CD) IS NOT NULL ");
        bf.append       ("OR ");
        bf.append       ("(B.A_HZ_UP_THBRI_CD IS NOT NULL AND ");
        bf.append           ("DECODE(NVL(A.C_HOZMAX_TAISYO_FLG, 0), 0, NULL, A.C_HOZMAX_TAIBUN_CD) IS NOT NULL AND ");
        bf.append           ("B.A_HZ_UP_THBRI_CD <> ");
        bf.append           ("DECODE(NVL(A.C_HOZMAX_TAISYO_FLG, 0), 0, NULL, A.C_HOZMAX_TAIBUN_CD)) ");
        bf.append       ("OR ");
        bf.append       ("B.A_HZ_UP_TMASK_FLG IS NOT NULL AND ");
        bf.append           ("DECODE(NVL(A.C_HOZMAX_TAISYO_FLG, 0), 0, 0, A.C_HOZMAX_YOKUSI_FLG) IS NULL ");
        bf.append       ("OR ");
        bf.append       ("B.A_HZ_UP_TMASK_FLG IS NULL AND ");
        bf.append           ("DECODE(NVL(A.C_HOZMAX_TAISYO_FLG, 0), 0, 0, A.C_HOZMAX_YOKUSI_FLG) IS NOT NULL ");
        bf.append       ("OR ");
        bf.append       ("(B.A_HZ_UP_TMASK_FLG IS NOT NULL AND ");
        bf.append           ("DECODE(NVL(A.C_HOZMAX_TAISYO_FLG, 0), 0, 0, A.C_HOZMAX_YOKUSI_FLG) IS NOT NULL AND ");
        bf.append           ("B.A_HZ_UP_TMASK_FLG <> ");
        bf.append           ("DECODE(NVL(A.C_HOZMAX_TAISYO_FLG, 0), 0, 0, A.C_HOZMAX_YOKUSI_FLG)) ");
        bf.append       ("OR ");
        bf.append       ("B.A_HZ_UP_MASK_FLG IS NOT NULL AND ");
        bf.append           ("DECODE(NVL(A.C_HOZMAX_TAISYO_FLG, 0), 0, 0, A.C_HOZMAX_MASK_FLG) IS NULL ");
        bf.append       ("OR ");
        bf.append       ("B.A_HZ_UP_MASK_FLG IS NULL AND ");
        bf.append           ("DECODE(NVL(A.C_HOZMAX_TAISYO_FLG, 0), 0, 0, A.C_HOZMAX_MASK_FLG) IS NOT NULL ");
        bf.append       ("OR ");
        bf.append       ("(B.A_HZ_UP_MASK_FLG IS NOT NULL AND ");
        bf.append           ("DECODE(NVL(A.C_HOZMAX_TAISYO_FLG, 0), 0, 0, A.C_HOZMAX_MASK_FLG) IS NOT NULL AND ");
        bf.append           ("B.A_HZ_UP_MASK_FLG <> ");
        bf.append           ("DECODE(NVL(A.C_HOZMAX_TAISYO_FLG, 0), 0, 0, A.C_HOZMAX_MASK_FLG)) ");
        bf.append       ("OR ");
        bf.append       ("B.A_HZ_UP_DELIV_FLG IS NOT NULL AND ");
        bf.append           ("DECODE(NVL(A.C_HOZMAX_TAISYO_FLG, 0), 0, 0, A.C_HOZMAX_HAISIN_FLG) IS NULL ");
        bf.append       ("OR ");
        bf.append       ("B.A_HZ_UP_DELIV_FLG IS NULL AND ");
        bf.append           ("DECODE(NVL(A.C_HOZMAX_TAISYO_FLG, 0), 0, 0, A.C_HOZMAX_HAISIN_FLG) IS NOT NULL ");
        bf.append       ("OR ");
        bf.append       ("(B.A_HZ_UP_DELIV_FLG IS NOT NULL AND ");
        bf.append           ("DECODE(NVL(A.C_HOZMAX_TAISYO_FLG, 0), 0, 0, A.C_HOZMAX_HAISIN_FLG) IS NOT NULL AND ");
        bf.append           ("B.A_HZ_UP_DELIV_FLG <> ");
        bf.append           ("DECODE(NVL(A.C_HOZMAX_TAISYO_FLG, 0), 0, 0, A.C_HOZMAX_HAISIN_FLG)) ");
        bf.append       ("OR ");
        bf.append       ("B.A_HZ_UP_TAIO_FLG IS NOT NULL AND ");
        bf.append           ("DECODE(NVL(A.C_HOZMAX_TAISYO_FLG, 0), 0, 0, A.C_HOZMAX_TAIO_FLG) IS NULL ");
        bf.append       ("OR ");
        bf.append       ("B.A_HZ_UP_TAIO_FLG IS NULL AND ");
        bf.append           ("DECODE(NVL(A.C_HOZMAX_TAISYO_FLG, 0), 0, 0, A.C_HOZMAX_TAIO_FLG) IS NOT NULL ");
        bf.append       ("OR ");
        bf.append       ("(B.A_HZ_UP_TAIO_FLG IS NOT NULL AND ");
        bf.append           ("DECODE(NVL(A.C_HOZMAX_TAISYO_FLG, 0), 0, 0, A.C_HOZMAX_TAIO_FLG) IS NOT NULL AND ");
        bf.append           ("B.A_HZ_UP_TAIO_FLG <> ");
        bf.append           ("DECODE(NVL(A.C_HOZMAX_TAISYO_FLG, 0), 0, 0, A.C_HOZMAX_TAIO_FLG)) ");
        bf.append       ("OR ");
        bf.append       ("B.A_HZ_DN_FLG <> NVL(A.C_HOZMIN_TAISYO_FLG, 0) ").append("OR ");
        bf.append       ("B.A_HZ_DN_VALUE IS NOT NULL AND A.C_HOZMIN_VALUE IS NULL ").append("OR ");
        bf.append       ("B.A_HZ_DN_VALUE IS NULL AND A.C_HOZMIN_VALUE IS NOT NULL ").append("OR ");
        bf.append       ("(B.A_HZ_DN_VALUE IS NOT NULL AND A.C_HOZMIN_VALUE IS NOT NULL AND ");
        bf.append           ("B.A_HZ_DN_VALUE <> A.C_HOZMIN_VALUE) ").append("OR ");
        bf.append       ("B.A_HZ_DN_KHSBT_CD IS NOT NULL AND ");
        bf.append           ("DECODE(NVL(A.C_HOZMIN_TAISYO_FLG, 0), 0, 9, A.C_HOZMIN_SBT_CD) IS NULL ");
        bf.append       ("OR ");
        bf.append       ("B.A_HZ_DN_KHSBT_CD IS NULL AND ");
        bf.append           ("DECODE(NVL(A.C_HOZMIN_TAISYO_FLG, 0), 0, 9, A.C_HOZMIN_SBT_CD) IS NOT NULL ");
        bf.append       ("OR ");
        bf.append       ("(B.A_HZ_DN_KHSBT_CD IS NOT NULL AND ");
        bf.append           ("DECODE(NVL(A.C_HOZMIN_TAISYO_FLG, 0), 0, 9, A.C_HOZMIN_SBT_CD) IS NOT NULL AND ");
        bf.append           ("B.A_HZ_DN_KHSBT_CD <> DECODE(NVL(A.C_HOZMIN_TAISYO_FLG, 0), 0, 9, A.C_HOZMIN_SBT_CD)) ");
        bf.append       ("OR ");
        bf.append       ("B.A_HZ_DN_THBRI_CD IS NOT NULL AND ");
        bf.append           ("DECODE(NVL(A.C_HOZMIN_TAISYO_FLG, 0), 0, NULL, A.C_HOZMIN_TAIBUN_CD) IS NULL ");
        bf.append       ("OR ");
        bf.append       ("B.A_HZ_DN_THBRI_CD IS NULL AND ");
        bf.append           ("DECODE(NVL(A.C_HOZMIN_TAISYO_FLG, 0), 0, NULL, A.C_HOZMIN_TAIBUN_CD) IS NOT NULL ");
        bf.append       ("OR ");
        bf.append       ("(B.A_HZ_DN_THBRI_CD IS NOT NULL AND ");
        bf.append           ("DECODE(NVL(A.C_HOZMIN_TAISYO_FLG, 0), 0, NULL, A.C_HOZMIN_TAIBUN_CD) IS NOT NULL AND ");
        bf.append           ("B.A_HZ_DN_THBRI_CD <> ");
        bf.append           ("DECODE(NVL(A.C_HOZMIN_TAISYO_FLG, 0), 0, NULL, A.C_HOZMIN_TAIBUN_CD)) ");
        bf.append       ("OR ");
        bf.append       ("B.A_HZ_DN_TMASK_FLG IS NOT NULL AND ");
        bf.append           ("DECODE(NVL(A.C_HOZMIN_TAISYO_FLG, 0), 0, 0, A.C_HOZMIN_YOKUSI_FLG) IS NULL ");
        bf.append       ("OR ");
        bf.append       ("B.A_HZ_DN_TMASK_FLG IS NULL AND ");
        bf.append           ("DECODE(NVL(A.C_HOZMIN_TAISYO_FLG, 0), 0, 0, A.C_HOZMIN_YOKUSI_FLG) IS NOT NULL ");
        bf.append       ("OR ");
        bf.append       ("(B.A_HZ_DN_TMASK_FLG IS NOT NULL AND ");
        bf.append           ("DECODE(NVL(A.C_HOZMIN_TAISYO_FLG, 0), 0, 0, A.C_HOZMIN_YOKUSI_FLG) IS NOT NULL AND ");
        bf.append           ("B.A_HZ_DN_TMASK_FLG <> ");
        bf.append           ("DECODE(NVL(A.C_HOZMIN_TAISYO_FLG, 0), 0, 0, A.C_HOZMIN_YOKUSI_FLG)) ");
        bf.append       ("OR ");
        bf.append       ("B.A_HZ_DN_MASK_FLG IS NOT NULL AND ");
        bf.append           ("DECODE(NVL(A.C_HOZMIN_TAISYO_FLG, 0), 0, 0, A.C_HOZMIN_MASK_FLG) IS NULL ");
        bf.append       ("OR ");
        bf.append       ("B.A_HZ_DN_MASK_FLG IS NULL AND ");
        bf.append           ("DECODE(NVL(A.C_HOZMIN_TAISYO_FLG, 0), 0, 0, A.C_HOZMIN_MASK_FLG) IS NOT NULL ");
        bf.append       ("OR ");
        bf.append       ("(B.A_HZ_DN_MASK_FLG IS NOT NULL AND ");
        bf.append           ("DECODE(NVL(A.C_HOZMIN_TAISYO_FLG, 0), 0, 0, A.C_HOZMIN_MASK_FLG) IS NOT NULL AND ");
        bf.append           ("B.A_HZ_DN_MASK_FLG <> ");
        bf.append           ("DECODE(NVL(A.C_HOZMIN_TAISYO_FLG, 0), 0, 0, A.C_HOZMIN_MASK_FLG)) ");
        bf.append       ("OR ");
        bf.append       ("B.A_HZ_DN_DELIV_FLG IS NOT NULL AND ");
        bf.append           ("DECODE(NVL(A.C_HOZMIN_TAISYO_FLG, 0), 0, 0, A.C_HOZMIN_HAISIN_FLG) IS NULL ");
        bf.append       ("OR ");
        bf.append       ("B.A_HZ_DN_DELIV_FLG IS NULL AND ");
        bf.append           ("DECODE(NVL(A.C_HOZMIN_TAISYO_FLG, 0), 0, 0, A.C_HOZMIN_HAISIN_FLG) IS NOT NULL ");
        bf.append       ("OR ");
        bf.append       ("(B.A_HZ_DN_DELIV_FLG IS NOT NULL AND ");
        bf.append           ("DECODE(NVL(A.C_HOZMIN_TAISYO_FLG, 0), 0, 0, A.C_HOZMIN_HAISIN_FLG) IS NOT NULL AND ");
        bf.append           ("B.A_HZ_DN_DELIV_FLG <> ");
        bf.append           ("DECODE(NVL(A.C_HOZMIN_TAISYO_FLG, 0), 0, 0, A.C_HOZMIN_HAISIN_FLG)) ");
        bf.append       ("OR ");
        bf.append       ("B.A_HZ_DN_TAIO_FLG IS NOT NULL AND ");
        bf.append           ("DECODE(NVL(A.C_HOZMIN_TAISYO_FLG, 0), 0, 0, A.C_HOZMIN_TAIO_FLG) IS NULL ");
        bf.append       ("OR ");
        bf.append       ("B.A_HZ_DN_TAIO_FLG IS NULL AND ");
        bf.append           ("DECODE(NVL(A.C_HOZMIN_TAISYO_FLG, 0), 0, 0, A.C_HOZMIN_TAIO_FLG) IS NOT NULL ");
        bf.append       ("OR ");
        bf.append       ("(B.A_HZ_DN_TAIO_FLG IS NOT NULL AND ");
        bf.append           ("DECODE(NVL(A.C_HOZMIN_TAISYO_FLG, 0), 0, 0, A.C_HOZMIN_TAIO_FLG) IS NOT NULL AND ");
        bf.append           ("B.A_HZ_DN_TAIO_FLG <> ");
        bf.append           ("DECODE(NVL(A.C_HOZMIN_TAISYO_FLG, 0), 0, 0, A.C_HOZMIN_TAIO_FLG)) ");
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
            pstmt.setString(++index, esSotiBO.getSotiId());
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
 * $Log: EsKeisokuUpdateAfterSnmpDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
