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
import jp.co.ntt_f.ops.common.constants.GyoukakuFlgConstants;
import jp.co.ntt_f.ops.common.constants.OracleDataFormatConstants;
import jp.co.ntt_f.ops.common.constants.TokuteiOnFlgConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 差分のビルテーブルに追加分（ビル）を登録するクラスです。</p>
 * <p>[詳 細] ES_KIKIBILL_KSテーブル登録クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class EsKikibillInsertBilDAO extends AbstractSchemaDAO implements IInsertDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsKikibillInsertBilDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ビルテーブル追加分機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "EsKikibillInsertBilDAO");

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
    public EsKikibillInsertBilDAO(BusinessComponentContext context, String userId) {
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
        bf.append   ("RAWTOHEX(C_REC_ID) AS REC_ID, ");         // ビルＩＤ
        bf.append   ("C_SITEN_CD, ");                           // ブロック支店ＣＤ
        bf.append   ("C_EIGYO_CD, ");                           // 県域支店ＣＤ
        bf.append   ("C_SC_CD, ");                              // サービスセンタＣＤ
        bf.append   ("C_BILL_NM, ");                            // ビル名称
        bf.append   ("C_YOMIGANA_NM, ");                        // ビル読み仮名称
        bf.append   ("C_SYOZAI_NM, ");                          // 所在地
        bf.append   ("C_SYOZAI_KANA, ");                        // 所在地読み仮名
        bf.append   ("C_SISNKAI_CD, ");                         // 資産管理会社ＣＤ
        bf.append   ("C_SISNJGSH_CD, ");                        // 資産管理事業所ＣＤ
        bf.append   ("NVL(TO_NUMBER(SUBSTR(TO_CHAR(C_BLRANK_CD - 1), -1, 1)), 2) C_BLRANK_CD, "); // ビルランクＣＤ
        bf.append   ("C_IDO, ");                                // ビル所在地緯度
        bf.append   ("C_KEIDO, ");                              // ビル所在地経度
        bf.append   (GyoukakuFlgConstants.FLAG_OFF).append(", "); // 業拡装置有無フラグ
        bf.append   (TokuteiOnFlgConstants.FLAG_OFF).append(", "); // 特定作業中フラグ
        bf.append   (EngineFlgConstants.NONE).append(", ");     // エンジン有無
        bf.append   (GenyouFlgConstants.FLAG_ON).append(", ");  // 現用フラグ
        bf.append   ("?, ");                                    // 有効開始日付
        bf.append   ("TO_DATE('").append(EquipConstants.END_BASIC_DATE).append("', '");
        bf.append       (OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP);
        bf.append   ("'), ");                                   // 有効終了日時
        bf.append   ("C_TIMESTAMP, ");                          // データ作成日時
        bf.append   ("SYSDATE, ");                              // レコード更新日時
        bf.append   ("'DATA-SAKUSEI', ");                       // レコード更新者
        bf.append   ("C_DATA_SA_ID, ");                         // データ作成要求ＩＤ
        bf.append   ("C_KANSI_IRAI_ID, ");                      // 監視依頼ＩＤ
        bf.append   (DataSaFlgConstants.INSERT).append(", ");   // データ作成フラグ（追加分）
        bf.append   ("C_DATA_SAKUSEI_ID ");                     // データ作成要求管理ＩＤ
        bf.append("FROM ");
        bf.append   (concatWkSchemaNm("TW_KIKIBILL "));
        bf.append("WHERE ");
        bf.append   ("C_DATA_SAKUSEI_ID = ? AND ");             // データ作成要求管理ID
        bf.append   ("C_REC_ID = ( ");
        bf.append       ("SELECT ");
        bf.append           ("C_REC_ID ");
        bf.append       ("FROM ");
        bf.append           (concatWkSchemaNm("TW_KIKIBILL "));
        bf.append       ("WHERE ");
        bf.append           ("C_REC_ID = HEXTORAW(?) ");
        bf.append           ("AND ");
        bf.append           ("C_DATA_SAKUSEI_ID = ? ");         // データ作成要求管理ID
        bf.append       ("MINUS ");
        bf.append       ("SELECT ");
        bf.append           ("HEXTORAW(A_BILL_ID) ");
        bf.append       ("FROM ");
        bf.append           (concatKanshiSchemaNm("E_KIKIBILL "));
        bf.append       ("WHERE ");
        bf.append           ("A_BILL_ID = ? ");
        bf.append           ("AND ");
        bf.append           ("A_GENYOU_FLG = ").append(GenyouFlgConstants.FLAG_ON).append(" ) ");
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

            pstmt.setTimestamp(++index, (Timestamp) reqBo.getKansiIraiDt());
            pstmt.setLong(++index, reqBo.getDataSakuseiId());
            pstmt.setString(++index, reqBo.getDataSatblId());
            pstmt.setLong(++index, reqBo.getDataSakuseiId());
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
 * $Log: EsKikibillInsertBilDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
