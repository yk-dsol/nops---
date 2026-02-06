package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IInsertDataAccessObject;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSaFlgConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 差分のマクロ警報テーブルに更新前分（SNMP）を登録するクラスです。</p>
 * <p>[詳 細] ES_MACRO_KEIHOテーブル登録クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class EsMacroKeihoUpdateBeforSnmpDAO extends AbstractSchemaDAO implements IInsertDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsMacroKeihoUpdateBeforSnmpDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "差分マクロ警報更新前機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "EsMacroKeihoUpdateBeforSnmpDAO");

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
    public EsMacroKeihoUpdateBeforSnmpDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("INSERT ");
        bf.append(HINT + " ");
        bf.append("INTO ");
        bf.append   (concatWkSchemaNm("ES_MACRO_KEIHO "));
        bf.append("( ");
        bf.append   ("A_MACRO_KEIHO_ID, ");     // マクロ警報ＩＤ
        bf.append   ("A_BILL_ID, ");            // ビルＩＤ
        bf.append   ("A_SOTI_ID, ");            // 監視装置ＩＤ
        bf.append   ("A_KEIHOU_CD, ");          // 警報内容ＣＤ
        bf.append   ("A_KEIHOUSBT_CD, ");       // 警報種別ＣＤ
        bf.append   ("A_TAIOUBUNRUI_CD, ");     // 対応分類ＣＤ
        bf.append   ("A_TIDENMSK_FLG, ");       // 停電マスクフラグ
        bf.append   ("A_KEIHO_MSK_FLG, ");      // 警報マスクフラグ
        bf.append   ("A_AUTO_DELIV_FLG, ");     // 自動配信対象フラグ
        bf.append   ("A_AUTO_TAIO_FLG, ");      // 自動対応管理フラグ
        bf.append   ("A_DATA_TIMESTANP, ");     // データ作成日時
        bf.append   ("A_REC_TIMESTAMP, ");      // レコード更新日時
        bf.append   ("A_REC_UPDATE_ID, ");      // レコード更新者
        bf.append   ("A_DATA_SA_ID, ");         // データ作成要求ＩＤ
        bf.append   ("A_KANSI_IRAI_ID, ");      // 監視依頼ＩＤ
        bf.append   ("A_DATA_SA_FLG, ");                        // データ作成フラグ
        bf.append   ("A_DATA_SAKUSEI_ID) ");                    // データ作成要求管理ＩＤ
        bf.append("SELECT ");
        bf.append   ("A_MACRO_KEIHO_ID, ");     // マクロ警報ＩＤ
        bf.append   ("A_BILL_ID, ");            // ビルＩＤ
        bf.append   ("A_SOTI_ID, ");            // 監視装置ＩＤ
        bf.append   ("A_KEIHOU_CD, ");          // 警報内容ＣＤ
        bf.append   ("A_KEIHOUSBT_CD, ");       // 警報種別ＣＤ
        bf.append   ("A_TAIOUBUNRUI_CD, ");     // 対応分類ＣＤ
        bf.append   ("A_TIDENMSK_FLG, ");       // 停電マスクフラグ
        bf.append   ("A_KEIHO_MSK_FLG, ");      // 警報マスクフラグ
        bf.append   ("A_AUTO_DELIV_FLG, ");     // 自動配信対象フラグ
        bf.append   ("A_AUTO_TAIO_FLG, ");      // 自動対応管理フラグ
        bf.append   ("A_DATA_TIMESTANP, ");     // データ作成日時
        bf.append   ("A_REC_TIMESTAMP, ");      // レコード更新日時
        bf.append   ("A_REC_UPDATE_ID, ");      // レコード更新者
        bf.append   ("?, ");                    // データ作成要求ＩＤ
        bf.append   ("?, ");                    // 監視依頼ＩＤ
        bf.append   (DataSaFlgConstants.DELETE).append(", ");    // データ作成フラグ
        bf.append   ("? ");                                      // データ作成要求管理ＩＤ
        bf.append("FROM ");
        bf.append   (concatWkSchemaNm("TW_MACRO A, "));            // 設備管理・マクロ警報
        bf.append   (concatKanshiSchemaNm("E_MACRO_KEIHO B "));    // 設備監視・マクロ警報
        bf.append("WHERE ");
        bf.append   ("A.C_DATA_SAKUSEI_ID = ? AND ");             // データ作成要求管理ID
        bf.append   ("A.C_KANSI_ID = HEXTORAW(?) ");   // 監視装置ＩＤ
        bf.append   ("AND ");
        bf.append   ("B.A_MACRO_KEIHO_ID = RAWTOHEX(A.C_REC_ID) ");
        bf.append   ("AND ");
        bf.append   ("( ");
        bf.append       ("B.A_SOTI_ID <> RAWTOHEX(A.C_KANSI_ID) ");
        bf.append       ("OR ");
        bf.append       ("B.A_KEIHOUSBT_CD <> A.C_KEIHOSBT_CD ");
        bf.append       ("OR ");
        bf.append       ("B.A_KEIHOU_CD <> A.C_KEIHO_CD ");
        bf.append       ("OR ");
        bf.append       ("B.A_TAIOUBUNRUI_CD IS NOT NULL AND A.C_TAIOBUNRUI_CD IS NULL ");
        bf.append       ("OR ");
        bf.append       ("B.A_TAIOUBUNRUI_CD IS NULL AND A.C_TAIOBUNRUI_CD IS NOT NULL ");
        bf.append       ("OR ");
        bf.append       ("(B.A_TAIOUBUNRUI_CD IS NOT NULL AND A.C_TAIOBUNRUI_CD IS NOT NULL AND ");
        bf.append           ("B.A_TAIOUBUNRUI_CD <> A.C_TAIOBUNRUI_CD) ");
        bf.append       ("OR ");
        bf.append       ("B.A_TIDENMSK_FLG <> A.C_YOKUSI_FLG ");
        bf.append       ("OR ");
        bf.append       ("B.A_KEIHO_MSK_FLG <> A.C_MASK_FLG ");
        bf.append       ("OR ");
        bf.append       ("B.A_AUTO_DELIV_FLG <> A.C_HAISIN_FLG ");
        bf.append       ("OR ");
        bf.append       ("B.A_AUTO_TAIO_FLG <> A.C_KANRI_FLG ");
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
        int count = 0;
        int index = 0;
        EsSotiBO esSotiBO = (EsSotiBO)bo;

        try {
            pstmt = conn.prepareStatement(insertSQL);
            pstmt.setLong(++index, esSotiBO.getDataSaId());     // データ作成要求ＩＤ
            pstmt.setLong(++index, esSotiBO.getKansiIraiId());  // 監視依頼ＩＤ
            pstmt.setLong(++index, esSotiBO.getDataSakuseiId());   // データ作成要求管理ＩＤ
            pstmt.setLong(++index, esSotiBO.getDataSakuseiId());   // データ作成要求管理ＩＤ
            pstmt.setString(++index, esSotiBO.getSotiId());           // 監視装置ＩＤ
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
 * $Log: EsMacroKeihoUpdateBeforSnmpDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
