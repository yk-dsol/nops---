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
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 計測に追加クラスです。</p>
 * <p>[詳 細] テーブル登録クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class EKeiSokuInsertReDAO extends AbstractSchemaDAO implements IInsertDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EKeiSokuInsertReDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "計測追加機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "EKeiSokuInsertReDAO");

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
    public EKeiSokuInsertReDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("INSERT ");
        bf.append(HINT + " ");
        bf.append("INTO ");
        bf.append   (concatKanshiSchemaNm("E_KEISOKU "));
        bf.append("( ");
        bf.append   ("A_KEISOKU_ID, ");            // 計測ＩＤ
        bf.append   ("A_XFER_ID, ");               // 情報転送装置ＩＤ
        bf.append   ("A_SOTI_ID, ");               // 監視装置ＩＤ
        bf.append   ("A_KEISOKU_NO, ");            // 計測端子番号
        bf.append   ("A_KEISOKU_CD , ");           // 計測内容ＣＤ
        bf.append   ("A_KEISOKUTANSISBT_CD, ");    // 計測端子種別ＣＤ
        bf.append   ("A_KEISOKUTANI_CD, ");        // 計測単位ＣＤ
        bf.append   ("A_BAIRITU, ");               // 倍率
        bf.append   ("A_HOSEI, ");                 // 補正値
        bf.append   ("A_TEIKAKU, ");               // 定格容量値
        bf.append   ("A_KN_UP_FLG , ");            // 監視上限しきい値対象フラグ
        bf.append   ("A_KN_UP_VALUE, ");           // 監視上限しきい値設定値
        bf.append   ("A_KN_UP_KHSBT_CD, ");        // 監視上限しきい値警報種別ＣＤ
        bf.append   ("A_KN_UP_THBRI_CD, ");        // 監視上限しきい値対応分類ＣＤ
        bf.append   ("A_KN_UP_TMASK_FLG, ");       // 監視上限しきい値停電マスクフラグ
        bf.append   ("A_KN_UP_MASK_FLG, ");        // 監視上限しきい値作業警報マスクフラグ
        bf.append   ("A_KN_UP_DELIV_FLG, ");       // 監視上限しきい値自動配信対象フラグ
        bf.append   ("A_KN_UP_TAIO_FLG, ");        // 監視上限しきい値自動対応管理フラグ
        bf.append   ("A_KN_UP_MACRO_FLG, ");       // 監視上限しきい値マクロ警報対象フラグ
        bf.append   ("A_KN_DN_FLG, ");             // 監視下限しきい値対象フラグ
        bf.append   ("A_KN_DN_VALUE, ");           // 監視下限しきい値設定値
        bf.append   ("A_KN_DN_KHSBT_CD, ");        // 監視下限しきい値警報種別ＣＤ
        bf.append   ("A_KN_DN_THBRI_CD, ");        // 監視下限しきい値対応分類ＣＤ
        bf.append   ("A_KN_DN_TMASK_FLG, ");       // 監視下限しきい値停電マスクフラグ
        bf.append   ("A_KN_DN_MASK_FLG, ");        // 監視下限しきい値作業警報マスクフラグ
        bf.append   ("A_KN_DN_DELIV_FLG, ");       // 監視下限しきい値自動配信対象フラグ
        bf.append   ("A_KN_DN_TAIO_FLG, ");        // 監視下限しきい値自動対応管理フラグ
        bf.append   ("A_KN_DN_MACRO_FLG, ");       // 監視下限しきい値マクロ警報対象フラグ
        bf.append   ("A_HZ_UP_FLG, ");             // 保全上限しきい値対象フラグ
        bf.append   ("A_HZ_UP_VALUE, ");           // 保全上限しきい値設定値
        bf.append   ("A_HZ_UP_KHSBT_CD, ");        // 保全上限しきい値警報種別ＣＤ
        bf.append   ("A_HZ_UP_THBRI_CD, ");        // 保全上限しきい値対応分類ＣＤ
        bf.append   ("A_HZ_UP_TMASK_FLG, ");       // 保全上限しきい値停電マスクフラグ
        bf.append   ("A_HZ_UP_MASK_FLG, ");        // 保全上限しきい値作業警報マスクフラグ
        bf.append   ("A_HZ_UP_DELIV_FLG, ");       // 保全上限しきい値自動配信対象フラグ
        bf.append   ("A_HZ_UP_TAIO_FLG, ");        // 保全上限しきい値自動対応管理フラグ
        bf.append   ("A_HZ_UP_MACRO_FLG, ");       // 保全上限しきい値マクロ警報対象フラグ
        bf.append   ("A_HZ_DN_FLG, ");             // 保全下限しきい値対象フラグ
        bf.append   ("A_HZ_DN_VALUE, ");           // 保全下限しきい値設定値
        bf.append   ("A_HZ_DN_KHSBT_CD, ");        // 保全下限しきい値警報種別ＣＤ
        bf.append   ("A_HZ_DN_THBRI_CD, ");        // 保全下限しきい値対応分類ＣＤ
        bf.append   ("A_HZ_DN_TMASK_FLG, ");       // 保全下限しきい値停電マスクフラグ
        bf.append   ("A_HZ_DN_MASK_FLG, ");        // 保全下限しきい値作業警報マスクフラグ
        bf.append   ("A_HZ_DN_DELIV_FLG, ");       // 保全下限しきい値自動配信対象フラグ
        bf.append   ("A_HZ_DN_TAIO_FLG, ");        // 保全下限しきい値自動対応管理フラグ
        bf.append   ("A_HZ_DN_MACRO_FLG, ");       // 保全下限しきい値マクロ警報対象フラグ
        bf.append   ("A_OID, ");                   // ＯＩＤ
        bf.append   ("A_DATA_TIMESTANP, ");        // データ作成日時
        bf.append   ("A_REC_TIMESTAMP, ");         // レコード更新日時
        bf.append   ("A_REC_UPDATE_ID) ");         // レコード更新者
        bf.append("SELECT ");
        bf.append   ("A_KEISOKU_ID, ");            // 計測ＩＤ
        bf.append   ("A_XFER_ID, ");               // 情報転送装置ＩＤ
        bf.append   ("A_SOTI_ID, ");               // 監視装置ＩＤ
        bf.append   ("A_KEISOKU_NO, ");            // 計測端子番号
        bf.append   ("A_KEISOKU_CD , ");           // 計測内容ＣＤ
        bf.append   ("A_KEISOKUTANSISBT_CD, ");    // 計測端子種別ＣＤ
        bf.append   ("A_KEISOKUTANI_CD, ");        // 計測単位ＣＤ
        bf.append   ("A_BAIRITU, ");               // 倍率
        bf.append   ("A_HOSEI, ");                 // 補正値
        bf.append   ("A_TEIKAKU, ");               // 定格容量値
        bf.append   ("A_KN_UP_FLG , ");            // 監視上限しきい値対象フラグ
        bf.append   ("A_KN_UP_VALUE, ");           // 監視上限しきい値設定値
        bf.append   ("DECODE(A_KN_UP_FLG, 0, 2, A_KN_UP_KHSBT_CD ");
        bf.append       (") A_KN_UP_KHSBT_CD, ");  // 監視上限しきい値警報種別ＣＤ
        bf.append   ("DECODE(A_KN_UP_FLG, 0, NULL, A_KN_UP_THBRI_CD ");
        bf.append       (") A_KN_UP_THBRI_CD, ");  // 監視上限しきい値対応分類ＣＤ
        bf.append   ("DECODE(A_KN_UP_FLG, 0, 0, A_KN_UP_TMASK_FLG ");
        bf.append       (") A_KN_UP_TMASK_FLG, "); // 監視上限しきい値停電マスクフラグ
        bf.append   ("DECODE(A_KN_UP_FLG, 0, 0, A_KN_UP_MASK_FLG ");
        bf.append       (") A_KN_UP_MASK_FLG, ");  // 監視上限しきい値作業警報マスクフラグ
        bf.append   ("DECODE(A_KN_UP_FLG, 0, 0, A_KN_UP_DELIV_FLG ");
        bf.append       (") A_KN_UP_DELIV_FLG, "); // 監視上限しきい値自動配信対象フラグ
        bf.append   ("DECODE(A_KN_UP_FLG, 0, 0, A_KN_UP_TAIO_FLG ");
        bf.append       (") A_KN_UP_TAIO_FLG, ");  // 監視上限しきい値自動対応管理フラグ
        bf.append   ("DECODE(A_KN_UP_FLG, 0, 0, A_KN_UP_MACRO_FLG ");
        bf.append       (") A_KN_UP_MACRO_FLG, "); // 監視上限しきい値マクロ警報対象フラグ
        bf.append   ("A_KN_DN_FLG, ");             // 監視下限しきい値対象フラグ
        bf.append   ("A_KN_DN_VALUE, ");           // 監視下限しきい値設定値
        bf.append   ("DECODE(A_KN_DN_FLG, 0, 2, A_KN_DN_KHSBT_CD ");
        bf.append       (") A_KN_DN_KHSBT_CD, ");  // 監視下限しきい値警報種別ＣＤ
        bf.append   ("DECODE(A_KN_DN_FLG, 0, NULL, A_KN_DN_THBRI_CD ");
        bf.append       (") A_KN_DN_THBRI_CD, ");  // 監視下限しきい値対応分類ＣＤ
        bf.append   ("DECODE(A_KN_DN_FLG, 0, 0, A_KN_DN_TMASK_FLG ");
        bf.append       (") A_KN_DN_TMASK_FLG, "); // 監視下限しきい値停電マスクフラグ
        bf.append   ("DECODE(A_KN_DN_FLG, 0, 0, A_KN_DN_MASK_FLG ");
        bf.append       (") A_KN_DN_MASK_FLG, ");  // 監視下限しきい値作業警報マスクフラグ
        bf.append   ("DECODE(A_KN_DN_FLG, 0, 0, A_KN_DN_DELIV_FLG ");
        bf.append       (") A_KN_DN_DELIV_FLG, "); // 監視下限しきい値自動配信対象フラグ
        bf.append   ("DECODE(A_KN_DN_FLG, 0, 0, A_KN_DN_TAIO_FLG ");
        bf.append       (") A_KN_DN_TAIO_FLG, ");  // 監視下限しきい値自動対応管理フラグ
        bf.append   ("DECODE(A_KN_DN_FLG, 0, 0, A_KN_DN_MACRO_FLG ");
        bf.append       (") A_KN_DN_MACRO_FLG, "); // 監視下限しきい値マクロ警報対象フラグ
        bf.append   ("A_HZ_UP_FLG, ");             // 保全上限しきい値対象フラグ
        bf.append   ("A_HZ_UP_VALUE, ");           // 保全上限しきい値設定値
        bf.append   ("DECODE(A_HZ_UP_FLG, 0, 9, A_HZ_UP_KHSBT_CD ");
        bf.append       (") A_HZ_UP_KHSBT_CD, ");  // 保全上限しきい値警報種別ＣＤ
        bf.append   ("DECODE(A_HZ_UP_FLG, 0, NULL, A_HZ_UP_THBRI_CD ");
        bf.append       (") A_HZ_UP_THBRI_CD, ");  // 保全上限しきい値対応分類ＣＤ
        bf.append   ("DECODE(A_HZ_UP_FLG, 0, 0, A_HZ_UP_TMASK_FLG ");
        bf.append       (") A_HZ_UP_TMASK_FLG, "); // 保全上限しきい値停電マスクフラグ
        bf.append   ("DECODE(A_HZ_UP_FLG, 0, 0, A_HZ_UP_MASK_FLG ");
        bf.append       (") A_HZ_UP_MASK_FLG, ");  // 保全上限しきい値作業警報マスクフラグ
        bf.append   ("DECODE(A_HZ_UP_FLG, 0, 0, A_HZ_UP_DELIV_FLG ");
        bf.append       (") A_HZ_UP_DELIV_FLG, "); // 保全上限しきい値自動配信対象フラグ
        bf.append   ("DECODE(A_HZ_UP_FLG, 0, 0, A_HZ_UP_TAIO_FLG ");
        bf.append       (") A_HZ_UP_TAIO_FLG, ");  // 保全上限しきい値自動対応管理フラグ
        bf.append   ("DECODE(A_HZ_UP_FLG, 0, 0, A_HZ_UP_MACRO_FLG ");
        bf.append       (") A_HZ_UP_MACRO_FLG, "); // 保全上限しきい値マクロ警報対象フラグ
        bf.append   ("A_HZ_DN_FLG, ");             // 保全下限しきい値対象フラグ
        bf.append   ("A_HZ_DN_VALUE, ");           // 保全下限しきい値設定値
        bf.append   ("DECODE(A_HZ_DN_FLG, 0, 9, A_HZ_DN_KHSBT_CD ");
        bf.append       (") A_HZ_DN_KHSBT_CD, ");  // 保全下限しきい値警報種別ＣＤ
        bf.append   ("DECODE(A_HZ_DN_FLG, 0, NULL, A_HZ_DN_THBRI_CD ");
        bf.append       (") A_HZ_DN_THBRI_CD, ");  // 保全下限しきい値対応分類ＣＤ
        bf.append   ("DECODE(A_HZ_DN_FLG, 0, 0, A_HZ_DN_TMASK_FLG ");
        bf.append       (") A_HZ_DN_TMASK_FLG, "); // 保全下限しきい値停電マスクフラグ
        bf.append   ("DECODE(A_HZ_DN_FLG, 0, 0, A_HZ_DN_MASK_FLG ");
        bf.append       (") A_HZ_DN_MASK_FLG, ");  // 保全下限しきい値作業警報マスクフラグ
        bf.append   ("DECODE(A_HZ_DN_FLG, 0, 0, A_HZ_DN_DELIV_FLG ");
        bf.append       (") A_HZ_DN_DELIV_FLG, "); // 保全下限しきい値自動配信対象フラグ
        bf.append   ("DECODE(A_HZ_DN_FLG, 0, 0, A_HZ_DN_TAIO_FLG ");
        bf.append       (") A_HZ_DN_TAIO_FLG, ");  // 保全下限しきい値自動対応管理フラグ
        bf.append   ("DECODE(A_HZ_DN_FLG, 0, 0, A_HZ_DN_MACRO_FLG ");
        bf.append       (") A_HZ_DN_MACRO_FLG, "); // 保全下限しきい値マクロ警報対象フラグ
        bf.append   ("A_OID, ");                   // ＯＩＤ
        bf.append   ("A_DATA_TIMESTANP, ");        // データ作成日時
        bf.append   ("A_REC_TIMESTAMP, ");         // レコード更新日時
        bf.append   ("'" + FunctionConstants.DATA_REFLECT_ID + "' ");                 // レコード更新者
        bf.append("FROM ");
        bf.append   (concatWkSchemaNm("ES_KEISOKU "));
        bf.append("WHERE ");
        bf.append   ("A_DATA_SAKUSEI_ID = ? AND ");                                         // データ作成要求管理ＩＤ
        bf.append   ("A_DATA_SA_FLG IN (" + DataSaFlgConstants.INSERT + ",");
        bf.append                            (DataSaFlgConstants.AFTER_UPDATE + " ) ");     // データ作成フラグ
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

            pstmt.setLong(1, reqBo.getDataSakuseiId());     // データ作成要求管理ＩＤ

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
 * $Log: EKeiSokuInsertReDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
