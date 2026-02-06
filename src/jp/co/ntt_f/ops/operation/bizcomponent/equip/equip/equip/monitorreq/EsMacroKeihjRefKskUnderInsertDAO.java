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
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.SikikhKbnConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.CHasseiFlgConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] マクロ警報条件の追加分を差分テーブルに登録するクラスです。</p>
 * <p>[詳 細] 監視依頼された情報転送装置『配下』の監視装置に対するマクロ警報条件(しきい値警報区分が4～7)を追加します。
 *            警報種別CD、警報内容CDは『WK計測テーブル』より取得します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/05/16 CWK2-0108SI4 対応。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/05/16 広瀬 直之 初版
 */
public final class EsMacroKeihjRefKskUnderInsertDAO extends AbstractSchemaDAO implements IInsertDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsMacroKeihjRefKskUnderInsertDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "マクロ警報条件追加レコード（配下分/計測）追加処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "EsMacroKeihjRefKskUnderInsertDAO");

    /**
     * 登録用の SQL 文です。
     */
    private String insertSQL = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param userId ユーザID
     */
    public EsMacroKeihjRefKskUnderInsertDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("INSERT ");
        bf.append(HINT + " ");
        bf.append("INTO ");
        bf.append   (concatWkSchemaNm("ES_MACRO_KEIHJ "));
        bf.append("( ");
        bf.append   ("A_MACRO_KEIHC_ID, ");                     // マクロ警報条件ID
        bf.append   ("A_MACRO_KEIHO_ID, ");                     // マクロ警報ID
        bf.append   ("A_HE_HU_FLG, ");                          // 発生・復旧フラグ
        bf.append   ("A_BILL_ID, ");                            // ビルID
        bf.append   ("A_SOTI_ID, ");                            // 監視装置ID
        bf.append   ("A_CHIKI_ID, ");                           // 地気ID
        bf.append   ("A_KEISOKU_ID, ");                         // 計測ID
        bf.append   ("A_KEIHOUSBT_CD, ");                       // 警報種別CD
        bf.append   ("A_KEIHOU_CD, ");                          // 警報内容CD
        bf.append   ("A_SIKIKH_KBN, ");                         // しきい値警報区分
        bf.append   ("A_DATA_TIMESTANP, ");                     // データ作成日時
        bf.append   ("A_REC_TIMESTAMP, ");                      // レコード更新日時
        bf.append   ("A_REC_UPDATE_ID, ");                      // レコード更新者
        bf.append   ("A_DATA_SA_ID, ");                         // データ作成要求ID
        bf.append   ("A_KANSI_IRAI_ID, ");                      // 監視依頼ID
        bf.append   ("A_DATA_SA_FLG, ");                        // データ作成フラグ
        bf.append   ("A_DATA_SAKUSEI_ID) ");                    // データ作成要求管理ID
        bf.append("SELECT ");
        bf.append   ("RAWTOHEX(A.C_REC_ID), ");                 // レコードID
        bf.append   ("RAWTOHEX(A.C_MACRO_ID), ");               // マクロ警報ID
        bf.append   ("DECODE(A.C_HASSEI_FLG, ");
        bf.append      (CHasseiFlgConstants.FLAG_OFF);
        bf.append       (", ").append(HeHuFlgConstants.RESTORATION);
        bf.append       (", A.C_HASSEI_FLG),");                 // 発生／復旧フラグ
        bf.append   ("RAWTOHEX(A.C_BILL_ID), ");                // ビルID
        bf.append   ("RAWTOHEX(A.C_KANSI_ID), ");               // 監視設備ID
        bf.append   ("RAWTOHEX(A.C_TIKI_ID), ");                // 地気ID
        bf.append   ("RAWTOHEX(A.C_KEISOKU_ID), ");             // 計測ID
        bf.append   (EsMacroKeihjSQLUtil.kskUnderColumnSQL());
        bf.append   ("A.C_KEIHO_KBN, ");                        // しきい値警報区分
        bf.append   ("A.C_TIMESTAMP, ");                        // タイムスタンプ
        bf.append   ("SYSDATE, ");                              // レコード更新日時
        bf.append   ("'").append(EquipConstants.REC_UPDATE_ID).append("', "); // レコード更新者
        bf.append   ("A.C_DATA_SA_ID, ");                       // データ作成要求ID
        bf.append   ("A.C_KANSI_IRAI_ID, ");                    // 監視依頼ID
        bf.append   (DataSaFlgConstants.INSERT).append(", ");   // データ作成フラグ
        bf.append   ("A.C_DATA_SAKUSEI_ID ");                   // データ作成要求ID
        bf.append("FROM ");
        bf.append   (concatWkSchemaNm("TW_MACROJYOKEN A, "));   // マクロ警報条件
        bf.append   (concatWkSchemaNm("TW_KEISOKUINFO B "));    // 計測
        bf.append("WHERE ");
        bf.append   ("A.C_DATA_SAKUSEI_ID = ? ");               // データ作成要求管理ID
        bf.append   ("AND ");
        bf.append   ("B.C_DATA_SAKUSEI_ID(+) = ? ");            // データ作成要求管理ID
        bf.append   ("AND ");
        bf.append   ("A.C_REC_ID IN ( ");
        bf.append       ("SELECT ");
        bf.append           ("C_REC_ID ");
        bf.append       ("FROM ");
        bf.append           (concatWkSchemaNm("TW_MACROJYOKEN "));
        bf.append       ("WHERE ");
        bf.append           ("C_DATA_SAKUSEI_ID = ? ");         // データ作成要求管理ID
        bf.append           ("AND ");
        bf.append           ("C_KANSI_ID = ? ");                // 監視設備ID
        bf.append           ("AND ");
        bf.append           ("C_KEIHO_KBN IN ( ");                              // しきい値警報区分
        bf.append               (SikikhKbnConstants.MONITOR_MAX + ", ");        // 4：監視上限しきい値
        bf.append               (SikikhKbnConstants.MONITOR_MIN + ", ");        // 5：監視下限しきい値
        bf.append               (SikikhKbnConstants.MAINTENANCE_MAX + ", ");    // 6：保全上限しきい値
        bf.append               (SikikhKbnConstants.MAINTENANCE_MIN);           // 7：保全下限しきい値
        bf.append               (") ");
        bf.append       ("MINUS ");
        bf.append       ("SELECT ");
        bf.append           ("HEXTORAW(A_MACRO_KEIHC_ID) ");
        bf.append       ("FROM ");
        bf.append           (concatKanshiSchemaNm("E_MACRO_KEIHJ "));
        bf.append       ("WHERE ");
        bf.append           ("A_SOTI_ID = ? ");                 // 監視装置ID
        bf.append       (") ");
        bf.append   ("AND ");
        bf.append   ("A.C_KEISOKU_ID = B.C_REC_ID(+) ");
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
        EsSotiBO eSotiBO = (EsSotiBO)bo;
        try {
            pstmt = conn.prepareStatement(insertSQL);
            int index = 0;
            pstmt.setLong(++index, eSotiBO.getDataSakuseiId());
            pstmt.setLong(++index, eSotiBO.getDataSakuseiId());
            pstmt.setLong(++index, eSotiBO.getDataSakuseiId());
            pstmt.setString(++index, eSotiBO.getSotiId());
            pstmt.setString(++index, eSotiBO.getSotiId());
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
 * $Log: EsMacroKeihjRefKskUnderInsertDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
