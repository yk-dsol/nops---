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
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 差分の簡易ＲＥテーブルに更新後分（ビル）を登録するクラスです。</p>
 * <p>[詳 細] ES_KANNIREテーブル登録クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class EsKannireUpdateAfterBilDAO extends AbstractSchemaDAO implements IInsertDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsKannireUpdateAfterBilDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "簡易ＲＥテーブル更新後機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "EsKannireUpdateAfterBilDAO");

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
    public EsKannireUpdateAfterBilDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("INSERT ");
        bf.append(HINT + " ");
        bf.append("INTO ");
        bf.append   (concatWkSchemaNm("ES_KANNIRE "));
        bf.append("(");
        bf.append   ("A_KANNIRE_RID, ");                                        // 簡易ＲＥ履歴ＩＤ
        bf.append   ("A_KANNIRE_ID, ");                                         // 簡易ＲＥＩＤ
        bf.append   ("A_BILL_ID, ");                                            // ビルＩＤ
        bf.append   ("A_FLOOR_CD, ");                                           // 設置フロアＣＤ
        bf.append   ("A_KANNIRE_CNM, ");                                        // 簡易ＲＥ名称（共有）
        bf.append   ("A_KANNIRE_KNM, ");                                        // 簡易ＲＥ名称（個別）
        bf.append   ("A_GOKI, ");                                               // 号器
        bf.append   ("A_IP_ADDRESS, ");                                         // ＩＰアドレス
        bf.append   ("A_KIKI_CD, ");                                            // 機器品名ＣＤ
        bf.append   ("A_SISNKAI_CD, ");                                         // 資産管理会社ＣＤ
        bf.append   ("A_SISNJGHB_CD, ");                                        // 資産管理事業本部ＣＤ
        bf.append   ("A_SISNJGBU_CD, ");                                        // 資産管理事業部ＣＤ
        bf.append   ("A_SISNJGSH_CD, ");                                        // 資産管理事業所ＣＤ
        bf.append   ("A_SETUBI_ID, ");                                          // 設備ＩＤ
        bf.append   ("A_GENYOU_FLG, ");                                         // 現用フラグ
        bf.append   ("A_YUKO_FROM_DT, ");                                       // 有効開始日時
        bf.append   ("A_YUKO_END_DT, ");                                        // 有効終了日時
        bf.append   ("A_DATA_TIMESTANP, ");                                     // データ作成日時
        bf.append   ("A_REC_TIMESTAMP, ");                                      // レコード更新日時
        bf.append   ("A_REC_UPDATE_ID, ");                                      // レコード更新者
        bf.append   ("A_DATA_SA_ID, ");                                         // データ作成要求ＩＤ
        bf.append   ("A_KANSI_IRAI_ID, ");                                      // 監視依頼ＩＤ
        bf.append   ("A_DATA_SA_FLG, ");                        // データ作成フラグ
        bf.append   ("A_DATA_SAKUSEI_ID) ");                    // データ作成要求管理ＩＤ
        bf.append("SELECT ");
        bf.append   ("A_KANNIRE_RID_SEQ.NEXTVAL, ");                            // 簡易ＲＥ履歴ＩＤ
        bf.append   ("RAWTOHEX(A.C_REC_ID), ");                                 // 簡易ＲＥＩＤ
        bf.append   ("RAWTOHEX(A.C_BILL_ID), ");                                // ビルＩＤ
        bf.append   ("A.C_FLOOR_CD, ");                                         // 設置フロアＣＤ
        bf.append   ("A.C_KANRE_NM1, ");                                        // 簡易ＲＥ名称（共有）
        bf.append   ("A.C_KANRE_NM2, ");                                        // 簡易ＲＥ名称（個別）
        bf.append   ("A.C_GOKI, ");                                             // 号器
        bf.append   ("NVL(A.C_IP_ADDRESS, ' '), ");                             // ＩＰアドレス
        bf.append   ("A.C_KIKI_CD, ");                                          // 機器品名ＣＤ
        bf.append   ("NVL((SELECT C_SISNKAI_CD ");
        bf.append       ("FROM ");
        bf.append           (concatWkSchemaNm("TW_SOTI_H_KS "));
        bf.append       ("WHERE ");
        bf.append           ("C_DATA_SAKUSEI_ID = ? AND ");
        bf.append           ("( ");
        bf.append           ("C_REC_ID = C_SETUBI_ID ");
        bf.append           ("OR ");
        bf.append           ("C_REC_ID = ");
        bf.append               ("(SELECT C_HONKIKI_ID ");
        bf.append               ("FROM " + concatWkSchemaNm("TW_SOTI_U "));
        bf.append               ("WHERE ");
        bf.append                   ("C_DATA_SAKUSEI_ID = ? AND ");
        bf.append                   ("C_REC_ID = C_SETUBI_ID ");
        bf.append               ("UNION ");
        bf.append               ("SELECT C_HONKIKI_ID ");
        bf.append               ("FROM " + concatWkSchemaNm("TW_SOTI_K "));
        bf.append               ("WHERE ");
        bf.append                   ("C_DATA_SAKUSEI_ID = ? AND ");
        bf.append                   ("C_REC_ID = C_SETUBI_ID) ");
        bf.append           (") ");
        bf.append   ("), ").append(EquipConstants.DEFAULT.SISNKAI_CD).append("), "); // 資産管理会社ＣＤ
        bf.append   ("NVL((SELECT C_SISNJGHB_CD ");
        bf.append       ("FROM ");
        bf.append           (concatWkSchemaNm("TW_SOTI_H_KS "));
        bf.append       ("WHERE ");
        bf.append           ("C_DATA_SAKUSEI_ID = ? AND ");
        bf.append           ("( ");
        bf.append           ("C_REC_ID = C_SETUBI_ID ");
        bf.append           ("OR ");
        bf.append           ("C_REC_ID = ");
        bf.append               ("(SELECT C_HONKIKI_ID ");
        bf.append               ("FROM " + concatWkSchemaNm("TW_SOTI_U "));
        bf.append               ("WHERE ");
        bf.append                   ("C_DATA_SAKUSEI_ID = ? AND ");
        bf.append                   ("C_REC_ID = C_SETUBI_ID ");
        bf.append               ("UNION ");
        bf.append               ("SELECT C_HONKIKI_ID ");
        bf.append               ("FROM " + concatWkSchemaNm("TW_SOTI_K "));
        bf.append               ("WHERE ");
        bf.append                   ("C_DATA_SAKUSEI_ID = ? AND ");
        bf.append                   ("C_REC_ID = C_SETUBI_ID) ");
        bf.append           (") ");
        bf.append   ("), ").append(EquipConstants.DEFAULT.SISNJGHB_CD).append("), "); // 資産管理事業本部ＣＤ
        bf.append   ("NVL((SELECT C_SISNJGBU_CD ");
        bf.append       ("FROM ");
        bf.append           (concatWkSchemaNm("TW_SOTI_H_KS "));
        bf.append       ("WHERE ");
        bf.append           ("C_DATA_SAKUSEI_ID = ? AND ");
        bf.append           ("( ");
        bf.append           ("C_REC_ID = C_SETUBI_ID ");
        bf.append           ("OR ");
        bf.append           ("C_REC_ID = ");
        bf.append               ("(SELECT C_HONKIKI_ID ");
        bf.append               ("FROM " + concatWkSchemaNm("TW_SOTI_U "));
        bf.append               ("WHERE ");
        bf.append                   ("C_DATA_SAKUSEI_ID = ? AND ");
        bf.append                   ("C_REC_ID = C_SETUBI_ID ");
        bf.append               ("UNION ");
        bf.append               ("SELECT C_HONKIKI_ID ");
        bf.append               ("FROM " + concatWkSchemaNm("TW_SOTI_K "));
        bf.append               ("WHERE ");
        bf.append                   ("C_DATA_SAKUSEI_ID = ? AND ");
        bf.append                   ("C_REC_ID = C_SETUBI_ID) ");
        bf.append           (") ");
        bf.append   ("), ").append(EquipConstants.DEFAULT.SISNJGBU_CD).append("), "); // 資産管理事業部ＣＤ
        bf.append   ("NVL((SELECT C_SISNJGSH_CD  ");
        bf.append       ("FROM ");
        bf.append           (concatWkSchemaNm("TW_SOTI_H_KS "));
        bf.append       ("WHERE ");
        bf.append           ("C_DATA_SAKUSEI_ID = ? AND ");
        bf.append           ("( ");
        bf.append           ("C_REC_ID = C_SETUBI_ID ");
        bf.append           ("OR ");
        bf.append           ("C_REC_ID = ");
        bf.append               ("(SELECT C_HONKIKI_ID ");
        bf.append               ("FROM " + concatWkSchemaNm("TW_SOTI_U "));
        bf.append               ("WHERE ");
        bf.append                   ("C_DATA_SAKUSEI_ID = ? AND ");
        bf.append                   ("C_REC_ID = C_SETUBI_ID ");
        bf.append               ("UNION ");
        bf.append               ("SELECT C_HONKIKI_ID ");
        bf.append               ("FROM " + concatWkSchemaNm("TW_SOTI_K "));
        bf.append               ("WHERE ");
        bf.append                   ("C_DATA_SAKUSEI_ID = ? AND ");
        bf.append                   ("C_REC_ID = C_SETUBI_ID) ");
        bf.append           (") ");
        bf.append   ("), ").append(EquipConstants.DEFAULT.SISNJGSH_CD).append("), "); // 資産管理事業所ＣＤ
        bf.append   ("A.C_SETUBI_ID, ");                                        // 設備ＩＤ
        bf.append   ("B.A_GENYOU_FLG, ");                                       // 現用フラグ
        bf.append   ("?, ");                                                    // 有効開始日時
        bf.append   ("B.A_YUKO_END_DT, ");                                      // 有効終了日時
        bf.append   ("A.C_TIMESTAMP, ");                                        // データ作成日時
        bf.append   ("SYSDATE, ");                                              // レコード更新日時
        bf.append   ("'").append(EquipConstants.REC_UPDATE_ID).append("', ");   // レコード更新者
        bf.append   ("A.C_DATA_SA_ID, ");                                       // データ作成要求ＩＤ
        bf.append   ("A.C_KANSI_IRAI_ID, ");                                    // 監視依頼ＩＤ
        bf.append   (DataSaFlgConstants.AFTER_UPDATE).append(", ");             // データ作成フラグ（更新後）
        bf.append   ("A.C_DATA_SAKUSEI_ID ");                                   // データ作成要求管理ＩＤ
        bf.append("FROM ");
        bf.append   (concatWkSchemaNm("TW_KANIRE A, "));
        bf.append   (concatKanshiSchemaNm("E_KANNIRE B, "));
        bf.append   (concatWkSchemaNm("TW_SOTI_H_KS C "));
        bf.append("WHERE ");
        bf.append   ("A.C_DATA_SAKUSEI_ID = ? AND ");
        bf.append   ("C.C_DATA_SAKUSEI_ID = ? AND ");
        bf.append   ("A.C_BILL_ID = HEXTORAW(?) ");
        bf.append   ("AND ");
        bf.append   ("B.A_KANNIRE_ID = RAWTOHEX(A.C_REC_ID) ");
        bf.append   ("AND ");
        bf.append   ("(");
        bf.append       ("C.C_REC_ID = A.C_SETUBI_ID ");
        bf.append       ("OR ");
        bf.append       ("C.C_REC_ID = ");
        bf.append           ("(SELECT C_HONKIKI_ID ");
        bf.append           ("FROM " + concatWkSchemaNm("TW_SOTI_U D "));
        bf.append           ("WHERE ");
        bf.append               ("D.C_DATA_SAKUSEI_ID = ? AND ");
        bf.append               ("D.C_REC_ID = A.C_SETUBI_ID ");
        bf.append           ("UNION ");
        bf.append           ("SELECT C_HONKIKI_ID ");
        bf.append           ("FROM " + concatWkSchemaNm("TW_SOTI_K E "));
        bf.append           ("WHERE ");
        bf.append               ("E.C_DATA_SAKUSEI_ID = ? AND ");
        bf.append               ("E.C_REC_ID = A.C_SETUBI_ID) ");
        bf.append   (") ");
        bf.append   ("AND ");
        bf.append   ("B.A_GENYOU_FLG = ").append(GenyouFlgConstants.FLAG_ON).append(" ");
        bf.append   ("AND ");
        bf.append   ("(");
        bf.append       ("B.A_FLOOR_CD <> A.C_FLOOR_CD ").append("OR ");
        bf.append       ("B.A_KANNIRE_CNM <> A.C_KANRE_NM1 ").append("OR ");
        bf.append       ("B.A_KANNIRE_KNM IS NOT NULL AND A.C_KANRE_NM2 IS NULL ").append("OR ");
        bf.append       ("B.A_KANNIRE_KNM IS NULL AND A.C_KANRE_NM2 IS NOT NULL ").append("OR ");
        bf.append       ("(B.A_KANNIRE_KNM IS NOT NULL AND A.C_KANRE_NM2 IS NOT NULL AND ");
        bf.append           ("B.A_KANNIRE_KNM <> A.C_KANRE_NM2) ").append("OR ");
        bf.append       ("B.A_GOKI <> A.C_GOKI ").append("OR ");
        bf.append       ("B.A_IP_ADDRESS <> NVL(A.C_IP_ADDRESS, ' ') ").append("OR ");
        bf.append       ("B.A_KIKI_CD <> A.C_KIKI_CD ").append("OR ");
        bf.append       ("B.A_SISNKAI_CD <> C.C_SISNKAI_CD ").append("OR ");
        bf.append       ("B.A_SISNJGHB_CD <> C.C_SISNJGHB_CD ").append("OR ");
        bf.append       ("B.A_SISNJGBU_CD <> C.C_SISNJGBU_CD ").append("OR ");
        bf.append       ("B.A_SISNJGSH_CD <> C.C_SISNJGSH_CD ");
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
            pstmt.setLong(++index, reqBo.getDataSakuseiId());   // データ作成要求管理ＩＤ
            pstmt.setLong(++index, reqBo.getDataSakuseiId());   // データ作成要求管理ＩＤ
            pstmt.setLong(++index, reqBo.getDataSakuseiId());   // データ作成要求管理ＩＤ
            pstmt.setLong(++index, reqBo.getDataSakuseiId());   // データ作成要求管理ＩＤ
            pstmt.setLong(++index, reqBo.getDataSakuseiId());   // データ作成要求管理ＩＤ
            pstmt.setLong(++index, reqBo.getDataSakuseiId());   // データ作成要求管理ＩＤ
            pstmt.setLong(++index, reqBo.getDataSakuseiId());   // データ作成要求管理ＩＤ
            pstmt.setLong(++index, reqBo.getDataSakuseiId());   // データ作成要求管理ＩＤ
            pstmt.setLong(++index, reqBo.getDataSakuseiId());   // データ作成要求管理ＩＤ
            pstmt.setLong(++index, reqBo.getDataSakuseiId());   // データ作成要求管理ＩＤ
            pstmt.setLong(++index, reqBo.getDataSakuseiId());   // データ作成要求管理ＩＤ
            pstmt.setLong(++index, reqBo.getDataSakuseiId());   // データ作成要求管理ＩＤ
            pstmt.setTimestamp(++index, (Timestamp) reqBo.getKansiIraiDt());  // 監視依頼日時
            pstmt.setLong(++index, reqBo.getDataSakuseiId());   // データ作成要求管理ＩＤ
            pstmt.setLong(++index, reqBo.getDataSakuseiId());   // データ作成要求管理ＩＤ
            pstmt.setString(++index, reqBo.getDataSatblId());                 // データ作成対象ＩＤ
            pstmt.setLong(++index, reqBo.getDataSakuseiId());   // データ作成要求管理ＩＤ
            pstmt.setLong(++index, reqBo.getDataSakuseiId());   // データ作成要求管理ＩＤ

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
 * $Log: EsKannireUpdateAfterBilDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
