package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IInsertDataAccessObject;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSaFlgConstants;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.bizcomponent.data.EquipConstants;
import jp.co.ntt_f.ops.common.constants.EngineFlgConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 差分のビルテーブルに更新後分（ビル）を登録するクラスです。</p>
 * <p>[詳 細] ES_KIKIBILL_KSテーブル登録クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class EsKikibillUpdateAfterBilDAO extends AbstractSchemaDAO implements IInsertDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsKikibillUpdateAfterBilDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ビルテーブル更新後機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "EsKikibillUpdateAfterBilDAO");

    /**
     * 登録用の SQL 文です。
     */
    private String insertSql;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param userId ユーザID
     */
    public EsKikibillUpdateAfterBilDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("INSERT ");
        bf.append(HINT + " ");
        bf.append("INTO ");
        bf.append   (concatWkSchemaNm("ES_KIKIBILL_KS "));
        bf.append("( ");
        bf.append   ("A_BILL_RID, ");                           // ビル履歴ＩＤ
        bf.append   ("A_BILL_ID, ");                            // ビルＩＤ
        bf.append   ("A_SITEN_CD, ");                           // ブロック支店ＣＤ
        bf.append   ("A_EIGYO_CD, ");                           // 県域支店ＣＤ
        bf.append   ("A_SC_CD, ");                              // サービスセンタＣＤ
        bf.append   ("A_BILL_NM, ");                            // ビル名称
        bf.append   ("A_BILL_KNM, ");                           // ビル読み仮名称
        bf.append   ("A_SYOZAI_NM, ");                          // 所在地
        bf.append   ("A_SYOZAI_KNM, ");                         // 所在地読み仮名
        bf.append   ("A_SISNKAI_CD, ");                         // 資産管理会社ＣＤ
        bf.append   ("A_SISNJGSH_CD, ");                        // 資産管理事業所ＣＤ
        bf.append   ("A_BLRANK_CD, ");                          // ビルランクＣＤ
        bf.append   ("A_LAT, ");                                // ビル所在地緯度
        bf.append   ("A_LNG, ");                                // ビル所在地経度
        bf.append   ("A_GYOUKAKU_FLG, ");                       // 業拡装置有無フラグ
        bf.append   ("A_TOKUTEI_ON_FLG, ");                     // 特定作業中フラグ
        bf.append   ("A_ENGINE_FLG, ");                         // エンジン有無
        bf.append   ("A_GENYOU_FLG, ");                         // 現用フラグ
        bf.append   ("A_YUKO_FROM_DT, ");                       // 有効開始日時
        bf.append   ("A_YUKO_END_DT, ");                        // 有効終了日時
        bf.append   ("A_DATA_TIMESTANP, ");                     // データ作成日時
        bf.append   ("A_REC_TIMESTAMP, ");                      // レコード更新日時
        bf.append   ("A_REC_UPDATE_ID, ");                      // レコード更新者
        bf.append   ("A_DATA_SA_ID, ");                         // データ作成要求ＩＤ
        bf.append   ("A_KANSI_IRAI_ID, ");                      // 監視依頼ＩＤ
        bf.append   ("A_DATA_SA_FLG, ");                        // データ作成フラグ
        bf.append   ("A_DATA_SAKUSEI_ID) ");                    // データ作成要求管理ＩＤ
        bf.append("SELECT ");
        bf.append   ("A_BILL_RID_SEQ.NEXTVAL, ");               // ビル履歴ＩＤ
        bf.append   ("RAWTOHEX(A.C_REC_ID) AS REC_ID, ");       // ビルＩＤ
        bf.append   ("A.C_SITEN_CD, ");                         // ブロック支店ＣＤ
        bf.append   ("A.C_EIGYO_CD, ");                         // 県域支店ＣＤ
        bf.append   ("A.C_SC_CD, ");                            // サービスセンタＣＤ
        bf.append   ("A.C_BILL_NM, ");                          // ビル名称
        bf.append   ("A.C_YOMIGANA_NM, ");                      // ビル読み仮名称
        bf.append   ("A.C_SYOZAI_NM, ");                        // 所在地
        bf.append   ("A.C_SYOZAI_KANA, ");                      // 所在地読み仮名
        bf.append   ("A.C_SISNKAI_CD, ");                       // 資産管理会社ＣＤ
        bf.append   ("A.C_SISNJGSH_CD, ");                      // 資産管理事業所ＣＤ
        bf.append   ("NVL(TO_NUMBER(SUBSTR(TO_CHAR(A.C_BLRANK_CD - 1), -1, 1)), 2) C_BLRANK_CD, ");    // ビルランクＣＤ
        bf.append   ("A.C_IDO, ");                              // ビル所在地緯度
        bf.append   ("A.C_KEIDO, ");                            // ビル所在地経度
        bf.append   ("B.A_GYOUKAKU_FLG, ");                     // 業拡装置有無フラグ
        bf.append   ("B.A_TOKUTEI_ON_FLG, ");                   // 特定作業中フラグ
        bf.append   (EngineFlgConstants.NONE).append(" ,");      // エンジン有無
        bf.append   ("B.A_GENYOU_FLG, ");                       // 現用フラグ
        bf.append   ("?, ");                                    // 有効開始日時
        bf.append   ("B.A_YUKO_END_DT, ");                      // 有効終了日時
        bf.append   ("A.C_TIMESTAMP, ");                        // データ作成日時
        bf.append   ("SYSDATE, ");                              // レコード更新日時
        bf.append   ("'").append(EquipConstants.REC_UPDATE_ID).append("', ");  // レコード更新者
        bf.append   ("A.C_DATA_SA_ID, ");                       // データ作成要求ＩＤ
        bf.append   ("A.C_KANSI_IRAI_ID, ");                    // 監視依頼ＩＤ
        bf.append   (DataSaFlgConstants.AFTER_UPDATE).append(", ");  // データ作成フラグ（更新後）
        bf.append   ("C_DATA_SAKUSEI_ID ");                  // データ作成要求管理ＩＤ
        bf.append("FROM ");
        bf.append   (concatWkSchemaNm("TW_KIKIBILL A, "));
        bf.append   (concatKanshiSchemaNm("E_KIKIBILL B "));
        bf.append("WHERE ");
        bf.append   ("C_DATA_SAKUSEI_ID = ? AND ");
        bf.append   ("A.C_REC_ID = HEXTORAW(?) ");
        bf.append   ("AND ");
        bf.append   ("B.A_BILL_ID = ? ");
        bf.append   ("AND ");
        bf.append   ("B.A_GENYOU_FLG = ").append(GenyouFlgConstants.FLAG_ON).append(" ");
        bf.append   ("AND ");
        bf.append   ("( ");
        bf.append       ("(B.A_SITEN_CD <> A.C_SITEN_CD OR B.A_SITEN_CD IS NULL) ");
        bf.append       ("OR ");
        bf.append       ("(B.A_EIGYO_CD <> A.C_EIGYO_CD OR B.A_EIGYO_CD IS NULL) ");
        bf.append       ("OR ");
        bf.append       ("(B.A_SC_CD <> A.C_SC_CD OR B.A_SC_CD IS NULL) ");
        bf.append       ("OR ");
        bf.append       ("B.A_BILL_NM <> A.C_BILL_NM ");
        bf.append       ("OR ");
        bf.append       ("B.A_BILL_KNM IS NOT NULL AND A.C_YOMIGANA_NM IS NULL ");
        bf.append       ("OR ");
        bf.append       ("B.A_BILL_KNM IS NULL AND A.C_YOMIGANA_NM IS NOT NULL ");
        bf.append       ("OR ");
        bf.append       ("(B.A_BILL_KNM IS NOT NULL AND A.C_YOMIGANA_NM IS NOT NULL AND ");
        bf.append           ("B.A_BILL_KNM <> A.C_YOMIGANA_NM) ");
        bf.append       ("OR ");
        bf.append       ("B.A_SYOZAI_NM IS NOT NULL AND A.C_SYOZAI_NM IS NULL ");
        bf.append       ("OR ");
        bf.append       ("B.A_SYOZAI_NM IS NULL AND A.C_SYOZAI_NM IS NOT NULL ");
        bf.append       ("OR ");
        bf.append       ("(B.A_SYOZAI_NM IS NOT NULL AND A.C_SYOZAI_NM IS NOT NULL AND ");
        bf.append           ("B.A_SYOZAI_NM <> A.C_SYOZAI_NM) ");
        bf.append       ("OR ");
        bf.append       ("B.A_SYOZAI_KNM IS NOT NULL AND A.C_SYOZAI_KANA IS NULL ");
        bf.append       ("OR ");
        bf.append       ("B.A_SYOZAI_KNM IS NULL AND A.C_SYOZAI_KANA IS NOT NULL ");
        bf.append       ("OR ");
        bf.append       ("(B.A_SYOZAI_KNM IS NOT NULL AND A.C_SYOZAI_KANA IS NOT NULL AND ");
        bf.append           ("B.A_SYOZAI_KNM <> A.C_SYOZAI_KANA) ");
        bf.append       ("OR ");
        bf.append       ("B.A_LNG IS NOT NULL AND A.C_KEIDO IS NULL ");
        bf.append       ("OR ");
        bf.append       ("B.A_LNG IS NULL AND A.C_KEIDO IS NOT NULL ");
        bf.append       ("OR ");
        bf.append       ("(B.A_LNG IS NOT NULL AND A.C_KEIDO IS NOT NULL AND ");
        bf.append           ("B.A_LNG <> A.C_KEIDO) ");
        bf.append       ("OR ");
        bf.append       ("B.A_LAT IS NOT NULL AND A.C_IDO IS NULL ");
        bf.append       ("OR ");
        bf.append       ("B.A_LAT IS NULL AND A.C_IDO IS NOT NULL ");
        bf.append       ("OR ");
        bf.append       ("(B.A_LAT IS NOT NULL AND A.C_IDO IS NOT NULL AND ");
        bf.append           ("B.A_LAT <> A.C_IDO) ");
        bf.append       ("OR ");
        bf.append       ("(B.A_BLRANK_CD <> NVL(TO_NUMBER(SUBSTR(TO_CHAR(A.C_BLRANK_CD - 1), -1, 1)), 2) ");
        bf.append           ("OR B.A_BLRANK_CD IS NULL) ");
        bf.append       ("OR ");
        bf.append       ("(B.A_SISNKAI_CD <> A.C_SISNKAI_CD OR B.A_SISNKAI_CD IS NULL)");
        bf.append       ("OR ");
        bf.append       ("(B.A_SISNJGSH_CD <> A.C_SISNJGSH_CD OR B.A_SISNJGSH_CD IS NULL)");
        bf.append   (") ");
        insertSql = bf.toString();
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

        DataSakuseiBO reqBo = (DataSakuseiBO)bo;

        try {
            pstmt = conn.prepareStatement(insertSql);

            pstmt.setTimestamp(++index, (Timestamp)reqBo.getKansiIraiDt());
            pstmt.setLong(++index, reqBo.getDataSakuseiId());   // データ作成要求管理ＩＤ
            pstmt.setString(++index, reqBo.getDataSatblId());
            pstmt.setString(++index, reqBo.getDataSatblId());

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
 * $Log: EsKikibillUpdateAfterBilDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
