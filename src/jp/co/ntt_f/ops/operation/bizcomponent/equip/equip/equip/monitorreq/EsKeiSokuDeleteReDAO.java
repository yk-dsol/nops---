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
 * <p>[概 要] 差分の計測テーブルに削除分（ＲＥ）を登録するクラスです。</p>
 * <p>[詳 細] ES_KEISOKUテーブル登録クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class EsKeiSokuDeleteReDAO extends AbstractSchemaDAO implements IInsertDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsKeiSokuDeleteReDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "計測削除分機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "EsKeiSokuDeleteReDAO");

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
    public EsKeiSokuDeleteReDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("INSERT ");
        bf.append(HINT + " ");
        bf.append("INTO ");
        bf.append   (concatWkSchemaNm("ES_KEISOKU "));
        bf.append("( ");
        bf.append   ("A_KEISOKU_ID, ");             // 計測ＩＤ
        bf.append   ("A_XFER_ID, ");                // 情報転送装置ＩＤ
        bf.append   ("A_SOTI_ID, ");                // 監視装置ＩＤ
        bf.append   ("A_KEISOKU_NO, ");             // 計測端子番号
        bf.append   ("A_KEISOKU_CD , ");            // 計測内容ＣＤ
        bf.append   ("A_KEISOKUTANSISBT_CD, ");     // 計測端子種別ＣＤ
        bf.append   ("A_KEISOKUTANI_CD, ");         // 計測単位ＣＤ
        bf.append   ("A_BAIRITU, ");                // 倍率
        bf.append   ("A_HOSEI, ");                  // 補正値
        bf.append   ("A_TEIKAKU, ");                // 定格容量値
        bf.append   ("A_KN_UP_FLG , ");             // 監視上限しきい値対象フラグ
        bf.append   ("A_KN_UP_VALUE, ");            // 監視上限しきい値設定値
        bf.append   ("A_KN_UP_KHSBT_CD, ");         // 監視上限しきい値警報種別ＣＤ
        bf.append   ("A_KN_UP_THBRI_CD, ");         // 監視上限しきい値対応分類ＣＤ
        bf.append   ("A_KN_UP_TMASK_FLG, ");        // 監視上限しきい値停電マスクフラグ
        bf.append   ("A_KN_UP_MASK_FLG, ");         // 監視上限しきい値作業警報マスクフラグ
        bf.append   ("A_KN_UP_DELIV_FLG, ");        // 監視上限しきい値自動配信対象フラグ
        bf.append   ("A_KN_UP_TAIO_FLG, ");         // 監視上限しきい値自動対応管理フラグ
        bf.append   ("A_KN_UP_MACRO_FLG, ");        // 監視上限しきい値マクロ警報対象フラグ
        bf.append   ("A_KN_DN_FLG, ");              // 監視下限しきい値対象フラグ
        bf.append   ("A_KN_DN_VALUE, ");            // 監視下限しきい値設定値
        bf.append   ("A_KN_DN_KHSBT_CD, ");         // 監視下限しきい値警報種別ＣＤ
        bf.append   ("A_KN_DN_THBRI_CD, ");         // 監視下限しきい値対応分類ＣＤ
        bf.append   ("A_KN_DN_TMASK_FLG, ");        // 監視下限しきい値停電マスクフラグ
        bf.append   ("A_KN_DN_MASK_FLG, ");         // 監視下限しきい値作業警報マスクフラグ
        bf.append   ("A_KN_DN_DELIV_FLG, ");        // 監視下限しきい値自動配信対象フラグ
        bf.append   ("A_KN_DN_TAIO_FLG, ");         // 監視下限しきい値自動対応管理フラグ
        bf.append   ("A_KN_DN_MACRO_FLG, ");        // 監視下限しきい値マクロ警報対象フラグ
        bf.append   ("A_HZ_UP_FLG, ");              // 保全上限しきい値対象フラグ
        bf.append   ("A_HZ_UP_VALUE, ");            // 保全上限しきい値設定値
        bf.append   ("A_HZ_UP_KHSBT_CD, ");         // 保全上限しきい値警報種別ＣＤ
        bf.append   ("A_HZ_UP_THBRI_CD  , ");       // 保全上限しきい値対応分類ＣＤ
        bf.append   ("A_HZ_UP_TMASK_FLG, ");        // 保全上限しきい値停電マスクフラグ
        bf.append   ("A_HZ_UP_MASK_FLG, ");         // 保全上限しきい値作業警報マスクフラグ
        bf.append   ("A_HZ_UP_DELIV_FLG, ");        // 保全上限しきい値自動配信対象フラグ
        bf.append   ("A_HZ_UP_TAIO_FLG, ");         // 保全上限しきい値自動対応管理フラグ
        bf.append   ("A_HZ_UP_MACRO_FLG, ");        // 保全上限しきい値マクロ警報対象フラグ
        bf.append   ("A_HZ_DN_FLG, ");              // 保全下限しきい値対象フラグ
        bf.append   ("A_HZ_DN_VALUE, ");            // 保全下限しきい値設定値
        bf.append   ("A_HZ_DN_KHSBT_CD, ");         // 保全下限しきい値警報種別ＣＤ
        bf.append   ("A_HZ_DN_THBRI_CD, ");         // 保全下限しきい値対応分類ＣＤ
        bf.append   ("A_HZ_DN_TMASK_FLG, ");        // 保全下限しきい値停電マスクフラグ
        bf.append   ("A_HZ_DN_MASK_FLG, ");         // 保全下限しきい値作業警報マスクフラグ
        bf.append   ("A_HZ_DN_DELIV_FLG, ");        // 保全下限しきい値自動配信対象フラグ
        bf.append   ("A_HZ_DN_TAIO_FLG, ");         // 保全下限しきい値自動対応管理フラグ
        bf.append   ("A_HZ_DN_MACRO_FLG, ");        // 保全下限しきい値マクロ警報対象フラグ
        bf.append   ("A_OID, ");                    // ＯＩＤ
        bf.append   ("A_DATA_TIMESTANP, ");         // データ作成日時
        bf.append   ("A_REC_TIMESTAMP, ");          // レコード更新日時
        bf.append   ("A_REC_UPDATE_ID, ");          // レコード更新者
        bf.append   ("A_DATA_SA_ID, ");             // データ作成要求ID
        bf.append   ("A_KANSI_IRAI_ID, ");          // 監視依頼ID
        bf.append   ("A_DATA_SA_FLG, ");            // データ作成フラグ
        bf.append   ("A_DATA_SAKUSEI_ID ) ");       // データ作成要求管理ID
        bf.append("SELECT ");
        bf.append   ("A_KEISOKU_ID, ");             // 計測ＩＤ
        bf.append   ("A_XFER_ID, ");                // 情報転送装置ＩＤ
        bf.append   ("A_SOTI_ID, ");                // 監視装置ＩＤ
        bf.append   ("A_KEISOKU_NO, ");             // 計測端子番号
        bf.append   ("A_KEISOKU_CD, ");             // 計測内容ＣＤ
        bf.append   ("A_KEISOKUTANSISBT_CD, ");     // 計測端子種別ＣＤ
        bf.append   ("A_KEISOKUTANI_CD, ");         // 計測単位ＣＤ
        bf.append   ("A_BAIRITU, ");                // 倍率
        bf.append   ("A_HOSEI, ");                  // 補正値
        bf.append   ("A_TEIKAKU, ");                // 定格容量値
        bf.append   ("A_KN_UP_FLG, ");              // 監視上限しきい値対象フラグ
        bf.append   ("A_KN_UP_VALUE, ");            // 監視上限しきい値設定値
        bf.append   ("A_KN_UP_KHSBT_CD, ");         // 監視上限しきい値警報種別ＣＤ
        bf.append   ("A_KN_UP_THBRI_CD, ");         // 監視上限しきい値対応分類ＣＤ
        bf.append   ("A_KN_UP_TMASK_FLG, ");        // 監視上限しきい値停電マスクフラグ
        bf.append   ("A_KN_UP_MASK_FLG, ");         // 監視上限しきい値作業警報マスクフラグ
        bf.append   ("A_KN_UP_DELIV_FLG, ");        // 監視上限しきい値自動配信対象フラグ
        bf.append   ("A_KN_UP_TAIO_FLG, ");         // 監視上限しきい値自動対応管理フラグ
        bf.append   ("A_KN_UP_MACRO_FLG, ");        // 監視上限しきい値マクロ警報対象フラグ
        bf.append   ("A_KN_DN_FLG, ");              // 監視下限しきい値対象フラグ
        bf.append   ("A_KN_DN_VALUE, ");            // 監視下限しきい値設定値
        bf.append   ("A_KN_DN_KHSBT_CD, ");         // 監視下限しきい値警報種別ＣＤ
        bf.append   ("A_KN_DN_THBRI_CD, ");         // 監視下限しきい値対応分類ＣＤ
        bf.append   ("A_KN_DN_TMASK_FLG, ");        // 監視下限しきい値停電マスクフラグ
        bf.append   ("A_KN_DN_MASK_FLG, ");         // 監視下限しきい値作業警報マスクフラグ
        bf.append   ("A_KN_DN_DELIV_FLG, ");        // 監視下限しきい値自動配信対象フラグ
        bf.append   ("A_KN_DN_TAIO_FLG, ");         // 監視下限しきい値自動対応管理フラグ
        bf.append   ("A_KN_DN_MACRO_FLG, ");        // 監視下限しきい値マクロ警報対象フラグ
        bf.append   ("A_HZ_UP_FLG, ");              // 保全上限しきい値対象フラグ
        bf.append   ("A_HZ_UP_VALUE, ");            // 保全上限しきい値設定値
        bf.append   ("A_HZ_UP_KHSBT_CD, ");         // 保全上限しきい値警報種別ＣＤ
        bf.append   ("A_HZ_UP_THBRI_CD, ");         // 保全上限しきい値対応分類ＣＤ
        bf.append   ("A_HZ_UP_TMASK_FLG, ");        // 保全上限しきい値停電マスクフラグ
        bf.append   ("A_HZ_UP_MASK_FLG, ");         // 保全上限しきい値作業警報マスクフラグ
        bf.append   ("A_HZ_UP_DELIV_FLG, ");        // 保全上限しきい値自動配信対象フラグ
        bf.append   ("A_HZ_UP_TAIO_FLG, ");         // 保全上限しきい値自動対応管理フラグ
        bf.append   ("A_HZ_UP_MACRO_FLG, ");        // 保全上限しきい値マクロ警報対象フラグ
        bf.append   ("A_HZ_DN_FLG, ");              // 保全下限しきい値対象フラグ
        bf.append   ("A_HZ_DN_VALUE, ");            // 保全下限しきい値設定値
        bf.append   ("A_HZ_DN_KHSBT_CD, ");         // 保全下限しきい値警報種別ＣＤ
        bf.append   ("A_HZ_DN_THBRI_CD, ");         // 保全下限しきい値対応分類ＣＤ
        bf.append   ("A_HZ_DN_TMASK_FLG, ");        // 保全下限しきい値停電マスクフラグ
        bf.append   ("A_HZ_DN_MASK_FLG, ");         // 保全下限しきい値作業警報マスクフラグ
        bf.append   ("A_HZ_DN_DELIV_FLG, ");        // 保全下限しきい値自動配信対象フラグ
        bf.append   ("A_HZ_DN_TAIO_FLG, ");         // 保全下限しきい値自動対応管理フラグ
        bf.append   ("A_HZ_DN_MACRO_FLG, ");        // 保全下限しきい値マクロ警報対象フラグ
        bf.append   ("A_OID, ");                    // ＯＩＤ
        bf.append   ("A_DATA_TIMESTANP, ");         // データ作成日時
        bf.append   ("SYSDATE, ");                  // レコード更新日時
        bf.append   ("'").append(EquipConstants.REC_UPDATE_ID).append("', "); // レコード更新者
        bf.append   ("?, ");                        // データ作成要求ID
        bf.append   ("?, ");                        // 監視依頼ID
        bf.append   (DataSaFlgConstants.DELETE).append(", "); // データ作成フラグ
        bf.append   ("? ");     // データ作成要求管理ID
        bf.append("FROM ");
        bf.append   (concatKanshiSchemaNm("E_KEISOKU "));
        bf.append("WHERE ");
        bf.append   ("A_KEISOKU_ID IN ( ");
        bf.append       ("SELECT ");
        bf.append           ("A_KEISOKU_ID ");
        bf.append       ("FROM ");
        bf.append           (concatKanshiSchemaNm("E_KEISOKU "));
        bf.append       ("WHERE ");
        bf.append           ("A_SOTI_ID = ? ");
        bf.append       ("MINUS ");
        bf.append       ("SELECT ");
        bf.append           ("RAWTOHEX(C_REC_ID) ");
        bf.append       ("FROM ");
        bf.append           (concatWkSchemaNm("TW_KEISOKUINFO "));
        bf.append       ("WHERE ");
        bf.append           ("C_DATA_SAKUSEI_ID = ? ");     // データ作成要求管理ID
        bf.append           ("AND ");
        bf.append           ("C_KANSI_ID = HEXTORAW(?)) ");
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

        EsSotiBO sotiBo = (EsSotiBO)bo;

        try {
            pstmt = conn.prepareStatement(insertSQL);
            pstmt.setLong(++index, sotiBo.getDataSaId());
            pstmt.setLong(++index, sotiBo.getKansiIraiId());
            pstmt.setLong(++index, sotiBo.getDataSakuseiId());
            pstmt.setString(++index, sotiBo.getSotiId());
            pstmt.setLong(++index, sotiBo.getDataSakuseiId());
            pstmt.setString(++index, sotiBo.getSotiId());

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
 * $Log: EsKeiSokuDeleteReDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
