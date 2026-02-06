package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.datareflect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IInsertDataAccessObject;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSaFlgConstants;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.TikiTansiSbtCdConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 監視の地気テーブルに追加分クラスです。</p>
 * <p>[詳 細] E_CHIKIテーブル登録クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class EChikiInsertSnmpDAO extends AbstractSchemaDAO implements IInsertDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EChikiInsertSnmpDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視地気テーブル追加分機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "EChikiInsertSnmpDAO");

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
    public EChikiInsertSnmpDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("INSERT ");
        bf.append(HINT).append(" ");
        bf.append("INTO ");
        bf.append   (concatKanshiSchemaNm("E_CHIKI"));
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
        bf.append   ("A_REC_UPDATE_ID) ");     // レコード更新者
        bf.append("SELECT ");
        bf.append   ("A_CHIKI_ID, ");          // 地気ＩＤ
        bf.append   ("A_XFER_ID, ");           // 情報転送装置ＩＤ
        bf.append   ("A_SOTI_ID, ");           // 監視装置ＩＤ
        bf.append   ("A_CHIKI_TERM_NO, ");     // 地気端子番号
        bf.append   ("A_KEIHOU_CD, ");         // 警報内容ＣＤ
        bf.append   ("DECODE(A_TIKITANSISBT_CD, ");
        bf.append       (TikiTansiSbtCdConstants.REU_ERROR);
        bf.append       (", 3, A_KEIHOUSBT_CD) A_KEIHOUSBT_CD, ");        // 警報種別ＣＤ
        bf.append   ("DECODE(A_KEIHOUSBT_CD, ");
        bf.append       (KeihouSbtCdConstants.COMM_TROUBLE).append(", 0, ");
        bf.append       (KeihouSbtCdConstants.POWER_FAILURE).append(", 0, ");
        bf.append       (KeihouSbtCdConstants.DT).append(", 0, ");
        bf.append       (KeihouSbtCdConstants.DI).append(", 0, A_TIKITANSISBT_CD) A_TIKITANSISBT_CD, ");  // 地気端子種別ＣＤ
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
        bf.append   ("'").append(FunctionConstants.DATA_REFLECT_ID).append("' ");      // レコード更新者
        bf.append("FROM ");
        bf.append   (concatWkSchemaNm("ES_CHIKI ")); // 地気
        bf.append("WHERE ");
        bf.append   ("A_DATA_SAKUSEI_ID = ? ");      // データ作成要求管理ＩＤ
        bf.append   ("AND ");
        bf.append   ("A_DATA_SA_FLG IN (").append(DataSaFlgConstants.INSERT).append(", ");
        bf.append                                (DataSaFlgConstants.AFTER_UPDATE).append(") ");  // データ作成フラグ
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
        int count = 0;

        DataSakuseiBO reqBo = (DataSakuseiBO)bo;

        try {
            pstmt = conn.prepareStatement(insertSQL);
            pstmt.setLong(1, reqBo.getDataSakuseiId()); // データ作成要求管理ＩＤ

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
 * $Log: EChikiInsertSnmpDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
