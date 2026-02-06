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
 * <p>[概 要] マクロ警報条件の削除分を差分テーブルに登録するクラスです。</p>
 * <p>[詳 細] ES_MACRO_KEIHJテーブル登録クラスです。</p>
 * <p>[備 考] 全しきい値警報区分が対象です。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坪井 誠
 */
public final class EsMacroKeihjRefCkAndKskDeleteReDAO
        extends AbstractSchemaDAO implements IInsertDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsMacroKeihjRefCkAndKskDeleteReDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "マクロ警報条件削除分(地気＆計測参照)機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "EsMacroKeihjRefCkAndKskDeleteReDAO");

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
    public EsMacroKeihjRefCkAndKskDeleteReDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("INSERT ");
        bf.append(HINT + " ");
        bf.append("INTO ");
        bf.append   (concatWkSchemaNm("ES_MACRO_KEIHJ "));
        bf.append("( ");
        bf.append   ("A_MACRO_KEIHC_ID, ");     // マクロ警報条件ＩＤ
        bf.append   ("A_MACRO_KEIHO_ID, ");     // マクロ警報ＩＤ
        bf.append   ("A_HE_HU_FLG, ");          // 発生・復旧フラグ
        bf.append   ("A_BILL_ID, ");            // ビルＩＤ
        bf.append   ("A_SOTI_ID, ");            // 監視装置ＩＤ
        bf.append   ("A_CHIKI_ID, ");           // 地気ＩＤ
        bf.append   ("A_KEISOKU_ID, ");         // 計測ＩＤ
        bf.append   ("A_KEIHOUSBT_CD, ");       // 警報種別ＣＤ
        bf.append   ("A_KEIHOU_CD, ");          // 警報内容ＣＤ
        bf.append   ("A_SIKIKH_KBN, ");         // しきい値警報区分
        bf.append   ("A_DATA_TIMESTANP, ");     // データ作成日時
        bf.append   ("A_REC_TIMESTAMP, ");      // レコード更新日時
        bf.append   ("A_REC_UPDATE_ID, ");      // レコード更新者
        bf.append   ("A_DATA_SA_ID, ");         // データ作成要求ＩＤ
        bf.append   ("A_KANSI_IRAI_ID, ");      // 監視依頼ＩＤ
        bf.append   ("A_DATA_SA_FLG, ");        // データ作成フラグ
        bf.append   ("A_DATA_SAKUSEI_ID) ");    // データ作成要求管理ID
        bf.append("SELECT ");
        bf.append   ("A_MACRO_KEIHC_ID, ");     // マクロ警報条件ＩＤ
        bf.append   ("A_MACRO_KEIHO_ID, ");     // マクロ警報ＩＤ
        bf.append   ("A_HE_HU_FLG, ");          // 発生・復旧フラグ
        bf.append   ("A_BILL_ID, ");            // ビルＩＤ
        bf.append   ("A_SOTI_ID, ");            // 監視装置ＩＤ
        bf.append   ("A_CHIKI_ID, ");           // 地気ＩＤ
        bf.append   ("A_KEISOKU_ID, ");         // 計測ＩＤ
        bf.append   ("A_KEIHOUSBT_CD, ");       // 警報種別ＣＤ
        bf.append   ("A_KEIHOU_CD, ");          // 警報内容ＣＤ
        bf.append   ("A_SIKIKH_KBN, ");         // しきい値警報区分
        bf.append   ("A_DATA_TIMESTANP, ");     // データ作成日時
        bf.append   ("SYSDATE, ");              // レコード更新日時
        bf.append   ("'").append(EquipConstants.REC_UPDATE_ID).append("', "); // レコード更新者
        bf.append   ("?, ");                    // データ作成要求ＩＤ
        bf.append   ("?, ");                    // 監視依頼ＩＤ
        bf.append   (DataSaFlgConstants.DELETE).append(", "); // データ作成フラグ
        bf.append   ("? ");                     // データ作成要求管理ID
        bf.append("FROM ");
        bf.append   (concatKanshiSchemaNm("E_MACRO_KEIHJ "));
        bf.append("WHERE ");
        bf.append   ("A_MACRO_KEIHC_ID IN ( ");
        bf.append        ("SELECT ");
        bf.append           ("A_MACRO_KEIHC_ID ");
        bf.append        ("FROM ");
        bf.append           (concatKanshiSchemaNm("E_MACRO_KEIHJ "));
        bf.append        ("WHERE ");
        bf.append           ("A_MACRO_KEIHO_ID IN ( ");
        bf.append               ("SELECT ");
        bf.append                   ("A_MACRO_KEIHO_ID ");
        bf.append               ("FROM ");
        bf.append                   (concatKanshiSchemaNm("E_MACRO_KEIHO "));
        bf.append               ("WHERE ");
        bf.append                   ("A_SOTI_ID = ? ");
        bf.append           (") ");
        bf.append        ("MINUS ");
        bf.append        ("SELECT ");
        bf.append           ("RAWTOHEX(C_REC_ID) ");
        bf.append        ("FROM ");
        bf.append           (concatWkSchemaNm("TW_MACROJYOKEN "));
        bf.append        ("WHERE ");
        bf.append           ("C_DATA_SAKUSEI_ID = ? ");    // データ作成要求管理ＩＤ
        bf.append           ("AND ");
        bf.append           ("C_MACRO_ID IN ( ");
        bf.append               ("SELECT ");
        bf.append                   ("C_REC_ID ");
        bf.append               ("FROM ");
        bf.append                   (concatWkSchemaNm("TW_MACRO "));
        bf.append               ("WHERE ");
        bf.append                   ("C_DATA_SAKUSEI_ID = ? ");    // データ作成要求管理ＩＤ
        bf.append                   ("AND ");
        bf.append                   ("C_KANSI_ID = HEXTORAW(?) ");
        bf.append           (") ");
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
            pstmt.setLong(++index, esSotiBO.getDataSaId());
            pstmt.setLong(++index, esSotiBO.getKansiIraiId());
            pstmt.setLong(++index, esSotiBO.getDataSakuseiId()); // データ作成要求管理ID
            pstmt.setString(++index, esSotiBO.getSotiId());
            pstmt.setLong(++index, esSotiBO.getDataSakuseiId()); // データ作成要求管理ID
            pstmt.setLong(++index, esSotiBO.getDataSakuseiId()); // データ作成要求管理ID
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
 * $Log: EsMacroKeihjRefCkAndKskDeleteReDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
