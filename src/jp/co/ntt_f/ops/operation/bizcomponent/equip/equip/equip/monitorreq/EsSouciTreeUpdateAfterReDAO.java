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
 * <p>[概 要] 差分の装置階層情報管理テーブルに更新後分（RE）を登録するクラスです。</p>
 * <p>[詳 細] ES_SOUCI_TREEテーブル登録クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/06/25 故障管理ID:0000347 対応。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 * @author 2007/06/25 山田 直樹 故障管理ID:0000347 対応
 */
public final class EsSouciTreeUpdateAfterReDAO extends AbstractSchemaDAO implements IInsertDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsSouciTreeUpdateAfterReDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "装置階層情報管理更新後機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "EsSouciTreeUpdateAfterReDAO");
    
    // 故障管理ID:0000347変更開始
    /**
     * ヒント句です。
     */
    private static final String HINT_TW_E = DBUtil.createInsHint("LEADING(A) INDEX(A TW_KANSIKAISO_PK ) INDEX(B E_SOUCI_TREE_P) USE_NL(B) ", "EsSouciTreeUpdateAfterReDAO");
    
    /**
     * ヒント句です。
     */
    private static final String HINT_ES = DBUtil.createInsHint("INDEX(ES_SOUCI_TREE PK_ES_SOUCI_TREE) ", "EsSouciTreeUpdateAfterReDAO");
    // 故障管理ID:0000347変更終了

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
    public EsSouciTreeUpdateAfterReDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("INSERT ");
        bf.append(HINT + " ");
        bf.append("INTO ");
        bf.append   (concatWkSchemaNm("ES_SOUCI_TREE "));
        bf.append("( ");
        bf.append   ("A_SOCHI_TREE_ID, ");               // 装置階層情報管理ＩＤ
        bf.append   ("A_SOTI_ID, ");                     // 監視装置ＩＤ
        bf.append   ("A_KO_SOTI_ID, ");                  // 子監視装置ＩＤ
        bf.append   ("A_SOUCHI_NO, ");                   // 装置番号
        bf.append   ("A_DATA_TIMESTANP, ");              // データ作成日時
        bf.append   ("A_REC_TIMESTAMP, ");               // レコード更新日時
        bf.append   ("A_REC_UPDATE_ID, ");               // レコード更新者
        bf.append   ("A_DATA_SA_ID, ");                  // データ作成要求ID
        bf.append   ("A_KANSI_IRAI_ID, ");               // 監視依頼ID
        bf.append   ("A_DATA_SA_FLG, ");                 // データ作成フラグ
        bf.append   ("A_DATA_SAKUSEI_ID ) ");            // データ作成要求管理ID
        bf.append("SELECT ");
        // 故障管理ID:0000347変更行
        bf.append(HINT_TW_E + " ");
        bf.append   ("A.C_REC_ID, ");                    // レコードID
        bf.append   ("A.C_OYA_KANSI_ID, ");              // 親監視設備ID
        bf.append   ("A.C_KO_KANSI_ID, ");               // 子監視設備ID
        bf.append   ("TO_CHAR(LPAD(NVL(A.C_SOTI_NO, ");
        bf.append   (EquipConstants.DEFAULT.SOTI_NO).append("), 2, 0)), ");    // 子装置番号
        bf.append   ("A.C_TIMESTAMP, ");                // タイムスタンプ
        bf.append   ("SYSDATE, ");                      // レコード更新日時
        bf.append   ("'").append(EquipConstants.REC_UPDATE_ID).append("', ");    // レコード更新者
        bf.append   ("A.C_DATA_SA_ID, ");               // データ作成要求ID
        bf.append   ("A.C_KANSI_IRAI_ID, ");            // 監視依頼ID
        bf.append   (DataSaFlgConstants.AFTER_UPDATE).append(", ");    // データ作成フラグ
        bf.append   ("? ");                             // データ作成要求管理ID
        bf.append("FROM ");
        bf.append   (concatWkSchemaNm("TW_KANSIKAISO A, "));
        bf.append   (concatKanshiSchemaNm("E_SOUCI_TREE B "));
        bf.append("WHERE ");
        bf.append   ("A.C_DATA_SAKUSEI_ID = ? ");
        bf.append   ("AND ");
        bf.append   ("( ");
        bf.append       ("A.C_OYA_KANSI_ID = HEXTORAW(?) ");
        bf.append       ("OR ");
        bf.append       ("A.C_KO_KANSI_ID = HEXTORAW(?) ");
        bf.append   (") ");
        bf.append   ("AND ");
        bf.append   ("B.A_SOCHI_TREE_ID = RAWTOHEX(A.C_REC_ID) ");
        bf.append   ("AND ");
        bf.append   ("( ");
        bf.append       ("B.A_SOTI_ID <> RAWTOHEX(A.C_OYA_KANSI_ID) ");
        bf.append       ("OR ");
        bf.append       ("B.A_KO_SOTI_ID <> RAWTOHEX(A.C_KO_KANSI_ID) ");
        bf.append       ("OR ");
        bf.append       ("B.A_SOUCHI_NO <> DECODE(A.C_SOTI_NO, ");
        bf.append           ("NULL , '00', ");
        bf.append           ("0 , '00', ");
        bf.append           ("1 , '01', ");
        bf.append           ("2 , '02', ");
        bf.append           ("3 , '03', ");
        bf.append           ("4 , '04', ");
        bf.append           ("5 , '05', ");
        bf.append           ("6 , '06', ");
        bf.append           ("7 , '07', ");
        bf.append           ("8 , '08', ");
        bf.append           ("9 , '09', ");
        bf.append           ("A.C_SOTI_NO) ");
        bf.append   (") ");
        bf.append   ("AND ");
        bf.append   ("A.C_REC_ID NOT IN ( ");
        bf.append       ("SELECT ");
        // 故障管理ID:0000347変更行
        bf.append       (HINT_ES + " ");
        bf.append           ("HEXTORAW(A_SOCHI_TREE_ID) ");
        bf.append       ("FROM ");
        bf.append           (concatWkSchemaNm("ES_SOUCI_TREE "));
        bf.append       ("WHERE ");
        bf.append           ("A_DATA_SAKUSEI_ID = ? ");
        // 故障管理ID:0000347変更開始
        //bf.append           ("AND ");
        //bf.append           ("A_DATA_SA_FLG = ").append(DataSaFlgConstants.AFTER_UPDATE).append(" ) ");
        bf.append           ("AND ( ");
        bf.append           ("A_DATA_SA_FLG = ").append(DataSaFlgConstants.AFTER_UPDATE).append(" ");
        bf.append           ("OR ");
        bf.append           ("A_DATA_SA_FLG = ").append(DataSaFlgConstants.INSERT).append(" ) ");
        bf.append           (") ");       
        // 故障管理ID:0000347変更終了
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
        EsSotiBO sotiBo = (EsSotiBO)bo;

        try {
            pstmt = conn.prepareStatement(insertSQL);
            pstmt.setLong(++index, sotiBo.getDataSakuseiId());
            pstmt.setLong(++index, sotiBo.getDataSakuseiId());
            pstmt.setString(++index, sotiBo.getSotiId());
            pstmt.setString(++index, sotiBo.getSotiId());
            pstmt.setLong(++index, sotiBo.getDataSakuseiId());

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
 * $Log: EsSouciTreeUpdateAfterReDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
