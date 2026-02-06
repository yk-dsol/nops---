package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IInsertDataAccessObject;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.bizcomponent.data.EquipConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 差分蓄電池名称テーブルの追加クラスです。</p>
 * <p>[詳 細] ES_BATT_NMテーブル登録クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/02/28 CWK2-0036S後 対応。
 * <p>Copyright(c) 2005, 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 * @author 2007/02/28 中村 哲也 CWK2-0036S後 対応
 */
public final class EsBattNmInsertReDAO extends AbstractSchemaDAO implements IInsertDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsBattNmInsertReDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "差分蓄電池名称テーブル追加機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "EsBattNmInsertReDAO");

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
    public EsBattNmInsertReDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("INSERT ");
        bf.append(HINT + " ");
        bf.append("INTO ");
        bf.append   (concatWkSchemaNm("ES_BATT_NM_KS "));
        bf.append("( ");
        bf.append   ("A_BATT_NM_ID, ");                     // 蓄電池名称ＩＤ
        bf.append   ("A_SOTI_ID, ");                        // 監視装置ＩＤ
        bf.append   ("A_BATT_ID, ");                        // 蓄電池設備ＩＤ
        bf.append   ("A_BATT_NM, ");                        // 蓄電池名称
        bf.append   ("A_BATT_GOKI, ");                      // 蓄電池号器
        bf.append   ("A_REC_TIMESTAMP, ");                  // レコード更新日時
        bf.append   ("A_REC_UPDATE_ID, ");                  // レコード更新者
        bf.append   ("A_DATA_SA_ID, ");                     // データ作成要求ＩＤ
        bf.append   ("A_KANSI_IRAI_ID, ");                  // 監視依頼ＩＤ
        bf.append   ("A_DATA_SA_FLG, ");                    // データ作成フラグ
        bf.append   ("A_DATA_SAKUSEI_ID) ");                // データ作成要求管理ID
        // CWK2-0036S後 修正開始
        bf.append   ("SELECT ");
        bf.append       ("A_BATT_NM_ID_SEQ.NEXTVAL, ");       // 蓄電池名称ＩＤ
        bf.append       ("RAWTOHEX(C.C_REC_ID), ");           // 監視装置ＩＤ
        bf.append       ("RAWTOHEX(A.C_SETUBI_ID), ");        // 蓄電池設備ＩＤ
        bf.append       ("A.C_STBSOTI_NM, ");                 // 蓄電池名称
        bf.append       ("A.C_STBGOKI, ");                    // 蓄電池号器
        bf.append       ("SYSDATE, ");                        // レコード更新日時
        bf.append       ("'" + EquipConstants.REC_UPDATE_ID + "', "); // レコード更新者
        bf.append       ("C.C_DATA_SA_ID, ");                 // データ作成要求ＩＤ
        bf.append       ("C.C_KANSI_IRAI_ID, ");              // 監視依頼ＩＤ
        bf.append       ("C.C_DATA_SA_FLG, ");                // データ作成フラグ
        bf.append       ("C.C_DATA_SAKUSEI_ID ");             // データ作成要求管理ID
        bf.append   ("FROM ");
        bf.append       (concatWkSchemaNm("TW_BATT_INFO_KS A, "));     // 蓄電池情報
        bf.append       (concatWkSchemaNm("TW_HOJI_KANRI_KS B, "));    // 耐用保持時間管理
        bf.append       (concatWkSchemaNm("TW_KANSI_KS C "));          // 監視設備
        bf.append   ("WHERE ");
        bf.append       ("A.C_DATA_SAKUSEI_ID = ? ");              // データ作成要求管理ID
        bf.append       ("AND ");
        bf.append       ("B.C_DATA_SAKUSEI_ID = ? ");              // データ作成要求管理ID
        bf.append       ("AND ");
        bf.append       ("C.C_DATA_SAKUSEI_ID = ? ");              // データ作成要求管理ID
        bf.append       ("AND ");
        bf.append       ("A.C_SOTI_ID = B.C_SOTI_ID ");
        bf.append       ("AND ");
        bf.append       ("A.C_KSKREC_ID = B.C_KSKREC_ID ");
        bf.append       ("AND ");
        bf.append       ("B.C_SOTI_ID = C.C_REC_ID ");
        bf.append       ("AND ");
        bf.append       ("C.C_RE_ID = HEXTORAW(?) ");
        //bf.append("SELECT ");
        //bf.append   ("A_BATT_NM_ID_SEQ.NEXTVAL, ");         // 蓄電池名称ＩＤ
        //bf.append   ("SUB.C_REC_ID, ");                     // 監視装置ＩＤ
        //bf.append   ("RAWTOHEX(SOT.C_REC_ID), ");           // 蓄電池設備ＩＤ
        //bf.append   ("C_KIKI_NM, ");                        // 蓄電池名称
        //bf.append   ("C_GOKI, ");                           // 蓄電池号器
        //bf.append   ("SYSDATE, ");                          // レコード更新日時
        //bf.append   ("'" + EquipConstants.REC_UPDATE_ID + "', "); // レコード更新者
        //bf.append   ("C_DATA_SA_ID, ");                     // データ作成要求ＩＤ
        //bf.append   ("C_KANSI_IRAI_ID, ");                  // 監視依頼ＩＤ
        //bf.append   ("C_DATA_SA_FLG, ");                     // データ作成フラグ
        //bf.append   ("C_DATA_SAKUSEI_ID ");                 // データ作成要求管理ID
        //bf.append("FROM ");
        //bf.append   (concatWkSchemaNm("TW_SOTI_H_KS SOT, "));
        //bf.append ("(SELECT ");
        //bf.append       ("A.C_SETUBI_ID AS C_SETUBI_ID, ");
        //bf.append       ("C.C_REC_ID AS C_REC_ID ");
        //bf.append   ("FROM ");
        //bf.append       (concatWkSchemaNm("TW_BATT_INFO_KS A, "));     // 蓄電池情報
        //bf.append       (concatWkSchemaNm("TW_HOJI_KANRI_KS B, "));    // 耐用保持時間管理
        //bf.append       (concatWkSchemaNm("TW_KANSI_KS C "));          // 監視設備
        //bf.append   ("WHERE ");
        //bf.append       ("A.C_DATA_SAKUSEI_ID = ? ");              // データ作成要求管理ID
        //bf.append       ("AND ");
        //bf.append       ("B.C_DATA_SAKUSEI_ID = ? ");              // データ作成要求管理ID
        //bf.append       ("AND ");
        //bf.append       ("C.C_DATA_SAKUSEI_ID = ? ");              // データ作成要求管理ID
        //bf.append       ("AND ");
        //bf.append       ("A.C_SOTI_ID = B.C_SOTI_ID ");
        //bf.append       ("AND ");
        //bf.append       ("B.C_SOTI_ID = C.C_REC_ID ");
        //bf.append       ("AND ");
        //bf.append       ("C.C_RE_ID = HEXTORAW(?) ");
        //bf.append   ("UNION ");
        //bf.append   ("SELECT ");
        //bf.append       ("DISTINCT A.C_SETUBI_ID AS C_SETUBI_ID, ");
        //bf.append       ("C.C_REC_ID AS C_REC_ID ");
        //bf.append   ("FROM ");
        //bf.append       (concatWkSchemaNm("TW_BATT_INFO_KS A, "));     // 蓄電池情報
        //bf.append       (concatWkSchemaNm("TW_KSK_SETTEI_KS B, "));    // 計測対象収容管理
        //bf.append       (concatWkSchemaNm("TW_KANSI_KS C "));          // 監視設備
        //bf.append   ("WHERE ");
        //bf.append       ("A.C_DATA_SAKUSEI_ID = ? ");              // データ作成要求管理ID
        //bf.append       ("AND ");
        //bf.append       ("B.C_DATA_SAKUSEI_ID = ? ");              // データ作成要求管理ID
        //bf.append       ("AND ");
        //bf.append       ("C.C_DATA_SAKUSEI_ID = ? ");              // データ作成要求管理ID
        //bf.append       ("AND ");
        //bf.append       ("A.C_KSKREC_ID = B.C_REC_ID ");
        //bf.append       ("AND ");
        //bf.append       ("B.C_SOTI_ID = C.C_REC_ID ");
        //bf.append       ("AND ");
        //bf.append       ("C.C_RE_ID = HEXTORAW(?) ");
        //bf.append   (") SUB ");
        //bf.append("WHERE ");
        //bf.append   ("SOT.C_REC_ID = SUB.C_SETUBI_ID ");
        //bf.append   ("AND ");
        //bf.append   ("SOT.C_DATA_SAKUSEI_ID = ? ");           // データ作成要求管理ID
        // CWK2-0036S後 修正終了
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

        DataSakuseiBO reqBo = (DataSakuseiBO)bo;

        try {
            pstmt = conn.prepareStatement(insertSQL);

            pstmt.setLong(++index, reqBo.getDataSakuseiId()); // データ作成要求管理ID
            pstmt.setLong(++index, reqBo.getDataSakuseiId()); // データ作成要求管理ID
            pstmt.setLong(++index, reqBo.getDataSakuseiId()); // データ作成要求管理ID
            pstmt.setString(++index, reqBo.getDataSatblId());
            // CWK2-0036S後 削除開始
            //pstmt.setLong(++index, reqBo.getDataSakuseiId()); // データ作成要求管理ID
            //pstmt.setLong(++index, reqBo.getDataSakuseiId()); // データ作成要求管理ID
            //pstmt.setLong(++index, reqBo.getDataSakuseiId()); // データ作成要求管理ID
            //pstmt.setString(++index, reqBo.getDataSatblId());
            //pstmt.setLong(++index, reqBo.getDataSakuseiId()); // データ作成要求管理ID
            // CWK2-0036S後 削除終了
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
 * $Log: EsBattNmInsertReDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
