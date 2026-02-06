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
import jp.co.ntt_f.ops.common.constants.PowerfailWaitingJudgeFlagConstants;
import jp.co.ntt_f.ops.common.constants.TidenMskPosFlgConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ビル状態管理テーブルに追加するクラスです。</p>
 * <p>[詳 細] E_BLPOSテーブル登録クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/12 CWK2-0226 SI3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 石川 知恵子
 * @author 2006/04/12 前田 淳子 CWK2-0226 SI3 SQL改善
 */
public final class EBlposInsertBilDAO extends AbstractSchemaDAO implements IInsertDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EBlposInsertBilDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ビル状態管理テーブル追加機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "EBlposInsertBilDAO");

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
    public EBlposInsertBilDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("INSERT ");
        bf.append(HINT).append(" ");
        bf.append("INTO ");
        bf.append   (concatKanshiSchemaNm("E_BLPOS "));
        bf.append("( ");
        bf.append   ("A_BILL_ID, ");                  // ビルＩＤ
        bf.append   ("A_TIDENMACHI_FLG, ");           // 停電待ち判定フラグ
        bf.append   ("A_TIDENMSK_POS_FLG, ");         // 停電マスク状態フラグ
        bf.append   ("A_TIDENTM_DT, ");               // 停電タイマ日時
        bf.append   ("A_HUDENMSK_DT, ");              // 復電タイマ日時
        bf.append   ("A_REC_TIMESTAMP, ");            // レコード更新日時
        bf.append   ("A_REC_UPDATE_ID) ");            // レコード更新者
        bf.append("SELECT ");
        bf.append   ("A_BILL_ID, ");                  // ビルＩＤ
        bf.append   (PowerfailWaitingJudgeFlagConstants.EXEC).append(", "); // 停電待ち判定フラグ
        bf.append   (TidenMskPosFlgConstants.FLAG_OFF).append(", ");        // 停電マスク状態フラグ
        bf.append   ("NULL, ");                       // 停電タイマ日時
        bf.append   ("NULL, ");                       // 復電タイマ日時
        bf.append   ("SYSDATE, ");                    // レコード更新日時
        bf.append   ("'").append(FunctionConstants.DATA_REFLECT_ID).append("' "); // レコード更新者
        bf.append("FROM ");
        bf.append   ("(SELECT ");
        bf.append       ("A_BILL_ID ");
        bf.append   ("FROM ");
        bf.append       ("(SELECT ");
        // CWK2-0226 SI3 追加行
        bf.append           ("/*+ INDEX(ES_KIKIBILL_KS PK_ES_KIKIBILL_KS) */ ");
        bf.append           ("A_BILL_ID ");
        bf.append       ("FROM ");
        bf.append           (concatWkSchemaNm("ES_KIKIBILL_KS "));
        bf.append       ("WHERE ");
        bf.append           ("A_DATA_SA_FLG = ").append(DataSaFlgConstants.INSERT); // データ作成フラグ
        bf.append           (" AND ");
        bf.append           ("A_DATA_SAKUSEI_ID = ? ");
        bf.append       ("MINUS ");
        bf.append       ("SELECT ");
        bf.append           ("A_BILL_ID ");
        bf.append       ("FROM ");
        bf.append           (concatKanshiSchemaNm("E_BLPOS "));
        bf.append       (") ");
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
 * $Log: EBlposInsertBilDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
