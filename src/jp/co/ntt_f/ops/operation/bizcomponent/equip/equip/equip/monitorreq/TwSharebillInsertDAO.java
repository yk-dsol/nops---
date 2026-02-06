package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IInsertDataAccessObject;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.ntt_f.ops.common.constants.OracleDataFormatConstants;


/**
 * <p>[概 要] 停電／エンジン共有ビルテーブルにデータを追加する永続化クラスです。</p>
 * <p>[詳 細] TW_SHAREBILLテーブル登録クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class TwSharebillInsertDAO extends AbstractSchemaDAO implements IInsertDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TwSharebillInsertDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "停電／エンジン共有ビルテーブルデータ追加機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "TwSharebillInsertDAO");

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
    public TwSharebillInsertDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("INSERT ");
        bf.append(HINT + " ");
        bf.append("INTO ");
        bf.append   (concatWkSchemaNm("TW_SHAREBILL "));
        bf.append("( ");
        bf.append   ("C_REC_ID, ");                 // レコードID
        bf.append   ("C_TIMESTAMP, ");              // タイムスタンプ
        bf.append   ("C_EIGYO_CD, ");               // 県域支店コード
        bf.append   ("C_OYA_BILL_ID, ");            // 親ビルID
        bf.append   ("C_KO_BILL_ID, ");             // 子ビルID
        bf.append   ("C_MOKUTEKI_KBN, ");           // 目的区分
        bf.append   ("C_DATA_SA_ID, ");             // データ作成要求ＩＤ
        bf.append   ("C_KANSI_IRAI_ID, ");          // 監視依頼ＩＤ
        bf.append   ("C_DATA_SA_FLG, ");            // データ作成フラグ
        bf.append   ("C_DATA_SAKUSEI_ID ");         // データ作成要求管理ID
        bf.append(")VALUES( ");
        bf.append   ("HEXTORAW(?), ");
        bf.append   ("TO_DATE(? ,'" + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "'), ");
        bf.append   ("TO_NUMBER(?), ");
        bf.append   ("HEXTORAW(?), ");
        bf.append   ("HEXTORAW(?), ");
        bf.append   ("TO_NUMBER(?), ");
        bf.append   ("TO_NUMBER(?), ");
        bf.append   ("TO_NUMBER(?), ");
        bf.append   ("TO_NUMBER(?), ");
        bf.append   ("TO_NUMBER(?) ");
        bf.append(") ");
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

        TwSharebillBO sharebillBo = (TwSharebillBO)bo;
        try {
            pstmt = conn.prepareStatement(insertSql);

            pstmt.setString(1 , sharebillBo.getRecId());                // レコードID
            pstmt.setString(2 , sharebillBo.getTimestamp());            // タイムスタンプ
            pstmt.setString(3 , sharebillBo.getEigyoCd());              // 県域支店コード
            pstmt.setString(4 , sharebillBo.getOyaBillId());            // 親ビルID
            pstmt.setString(5 , sharebillBo.getKoBillId());             // 子ビルID
            pstmt.setString(6 , sharebillBo.getMokutekiKbn());          // 目的区分
            pstmt.setLong(7 , sharebillBo.getDataSaId());             // データ作成要求ＩＤ
            pstmt.setLong(8 , sharebillBo.getKansiIraiId());          // 監視依頼ＩＤ
            pstmt.setLong(9 , sharebillBo.getDataSaFlg());            // データ作成フラグ
            pstmt.setLong(10 , sharebillBo.getDataSakuseiId());       // データ作成要求管理ID

            // 追加処理実行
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
 * $Log: TwSharebillInsertDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
