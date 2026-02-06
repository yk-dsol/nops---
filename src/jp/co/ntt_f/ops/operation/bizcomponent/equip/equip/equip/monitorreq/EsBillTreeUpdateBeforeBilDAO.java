package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IInsertDataAccessObject;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSaFlgConstants;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 差分のビル階層テーブルに更新前分（ビル）を登録するクラスです。</p>
 * <p>[詳 細] ES_BILL_TREEテーブル登録クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class EsBillTreeUpdateBeforeBilDAO extends AbstractSchemaDAO implements IInsertDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsBillTreeUpdateBeforeBilDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ビル階層テーブル更新削除分機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "EsBillTreeUpdateBeforeBilDAO");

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
    public EsBillTreeUpdateBeforeBilDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("INSERT ");
        bf.append(HINT + " ");
        bf.append("INTO ");
        bf.append   (concatWkSchemaNm("ES_BILL_TREE "));
        bf.append("( ");
        bf.append   ("A_BILLTREE_ID, ");                                   // ビル階層ＩＤ
        bf.append   ("A_BILL_OYA_ID, ");                                   // 親ビルＩＤ
        bf.append   ("A_SITEN_KO_CD, ");                                   // ブロック支店ＣＤ（子ビル）
        bf.append   ("A_EIGYO_KO_CD, ");                                   // 県域支店ＣＤ（子ビル）
        bf.append   ("A_SC_KO_CD, ");                                      // サービスセンタＣＤ（子ビル）
        bf.append   ("A_BILL_KO_ID, ");                                    // 子ビルＩＤ
        bf.append   ("A_MOKTKI_KBN, ");                                    // 目的区分
        bf.append   ("A_DATA_TIMESTANP, ");                                // データ作成日時
        bf.append   ("A_REC_TIMESTAMP, ");                                 // レコード更新日時
        bf.append   ("A_REC_UPDATE_ID, ");                                 // レコード更新者
        bf.append   ("A_DATA_SA_ID, ");                                    // データ作成要求ＩＤ
        bf.append   ("A_KANSI_IRAI_ID, ");                                 // 監視依頼ＩＤ
        bf.append   ("A_DATA_SA_FLG, ");                        // データ作成フラグ
        bf.append   ("A_DATA_SAKUSEI_ID) ");                    // データ作成要求管理ＩＤ
        bf.append("SELECT ");
        bf.append   ("B.A_BILLTREE_ID, ");                                 // ビル階層ＩＤ
        bf.append   ("B.A_BILL_OYA_ID, ");                                 // 親ビルＩＤ
        bf.append   ("B.A_SITEN_KO_CD, ");                                 // ブロック支店ＣＤ（子ビル）
        bf.append   ("B.A_EIGYO_KO_CD, ");                                 // 県域支店ＣＤ（子ビル）
        bf.append   ("B.A_SC_KO_CD, ");                                    // サービスセンタＣＤ（子ビル）
        bf.append   ("B.A_BILL_KO_ID, ");                                  // 子ビルＩＤ
        bf.append   ("B.A_MOKTKI_KBN, ");                                  // 目的区分
        bf.append   ("B.A_DATA_TIMESTANP, ");                              // データ作成日時
        bf.append   ("B.A_REC_TIMESTAMP, ");                               // レコード更新日時
        bf.append   ("B.A_REC_UPDATE_ID, ");                               // レコード更新者
        bf.append   ("A.C_DATA_SA_ID, ");                                  // データ作成要求ＩＤ
        bf.append   ("A.C_KANSI_IRAI_ID, ");                               // 監視依頼ＩＤ
        bf.append   (DataSaFlgConstants.DELETE).append(", ");              // データ作成フラグ（更新の削除分）
        bf.append   ("A.C_DATA_SAKUSEI_ID ");                              // データ作成要求管理ＩＤ
        bf.append("FROM ");
        bf.append   (concatWkSchemaNm("TW_SHAREBILL A, "));
        bf.append   (concatKanshiSchemaNm("E_BILL_TREE B "));
        bf.append("WHERE ");
        bf.append   ("A.C_DATA_SAKUSEI_ID = ? AND ");             // データ作成要求管理ID
        bf.append   ("( ");
        bf.append       ("( ");
        bf.append           ("A.C_OYA_BILL_ID = HEXTORAW(?) ");
        bf.append           ("AND ");
        bf.append           ("B.A_BILLTREE_ID = RAWTOHEX(A.C_REC_ID) ");
        bf.append       (") ");
        bf.append       ("OR ");
        bf.append       ("( ");
        bf.append           ("A.C_KO_BILL_ID = HEXTORAW(?) ");
        bf.append           ("AND ");
        bf.append           ("B.A_BILLTREE_ID = RAWTOHEX(A.C_REC_ID) ");
        bf.append       (") ");
        bf.append   (") ");
        bf.append   ("AND ");
        bf.append   ("( ");
        bf.append       ("RAWTOHEX(A.C_OYA_BILL_ID) <> B.A_BILL_OYA_ID ");
        bf.append       ("OR ");
        bf.append       ("RAWTOHEX(A.C_KO_BILL_ID) <> B.A_BILL_KO_ID ");
        bf.append       ("OR ");
        bf.append       ("A.C_MOKUTEKI_KBN <> B.A_MOKTKI_KBN ");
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
            // データ作成対象ＩＤ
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
 * $Log: EsBillTreeUpdateBeforeBilDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
