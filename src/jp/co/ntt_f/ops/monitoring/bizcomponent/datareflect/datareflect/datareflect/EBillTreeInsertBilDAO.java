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
 * <p>[概 要] ビル階層テーブルに追加するクラスです。</p>
 * <p>[詳 細] E_BILL_TREEテーブル登録クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class EBillTreeInsertBilDAO extends AbstractSchemaDAO implements IInsertDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EBillTreeInsertBilDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ビル階層テーブル追加機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "EBillTreeInsertBilDAO");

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
    public EBillTreeInsertBilDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("INSERT ");
        bf.append(HINT + " ");
        bf.append("INTO ");
        bf.append   (concatKanshiSchemaNm("E_BILL_TREE "));
        bf.append("( ");
        bf.append   ("A_BILLTREE_ID, ");              // ビル階層ＩＤ
        bf.append   ("A_BILL_OYA_ID, ");              // 親ビルＩＤ
        bf.append   ("A_SITEN_KO_CD, ");              // ブロック支店ＣＤ（子ビル）
        bf.append   ("A_EIGYO_KO_CD, ");              // 県域支店ＣＤ（子ビル）
        bf.append   ("A_SC_KO_CD, ");                 // サービスセンタＣＤ（子ビル）
        bf.append   ("A_BILL_KO_ID, ");               // 子ビルＩＤ
        bf.append   ("A_MOKTKI_KBN, ");               // 目的区分
        bf.append   ("A_DATA_TIMESTANP, ");           // データ作成日時
        bf.append   ("A_REC_TIMESTAMP, ");            // レコード更新日時
        bf.append   ("A_REC_UPDATE_ID) ");            // レコード更新者
        bf.append("SELECT ");
        bf.append   ("A_BILLTREE_ID, ");              // ビル階層ＩＤ
        bf.append   ("A_BILL_OYA_ID, ");              // 親ビルＩＤ
        bf.append   ("A_SITEN_KO_CD, ");              // ブロック支店ＣＤ（子ビル）
        bf.append   ("A_EIGYO_KO_CD, ");              // 県域支店ＣＤ（子ビル）
        bf.append   ("A_SC_KO_CD, ");                 // サービスセンタＣＤ（子ビル）
        bf.append   ("A_BILL_KO_ID, ");               // 子ビルＩＤ
        bf.append   ("A_MOKTKI_KBN, ");               // 目的区分
        bf.append   ("A_DATA_TIMESTANP, ");           // データ作成日時
        bf.append   ("A_REC_TIMESTAMP, ");            // レコード更新日時
        bf.append   ("'").append(FunctionConstants.DATA_REFLECT_ID).append("' ");             // レコード更新者
        bf.append("FROM ");
        bf.append   (concatWkSchemaNm("ES_BILL_TREE "));
        bf.append("WHERE ");
        bf.append   ("A_DATA_SAKUSEI_ID = ? ");       // データ作成要求管理ＩＤ
        bf.append   ("AND ");
        bf.append   ("A_DATA_SA_FLG IN (").append(DataSaFlgConstants.INSERT).append(", ");
        bf.append                                (DataSaFlgConstants.AFTER_UPDATE).append(") "); // データ作成フラグ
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
        int count = 0;

        DataSakuseiBO reqBo = (DataSakuseiBO)bo;

        try {
            pstmt = conn.prepareStatement(insertSql);
            pstmt.setLong(1, reqBo.getDataSakuseiId());      // データ作成要求管理ＩＤ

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
 * $Log: EBillTreeInsertBilDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

