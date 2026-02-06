package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.datareflect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IUpdateDataAccessObject;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 設備運転状態テーブルの差分更新クラスです。</p>
 * <p>[詳 細] E_UNTEN_TMテーブル差分更新クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class EUntenTmUpdateReDAO extends AbstractSchemaDAO implements IUpdateDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EUntenTmUpdateReDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "設備運転状態テーブル差分更新機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createUpdHint("", "EUntenTmUpdateReDAO");

    /**
     * マージ用の SQL 文です。
     */
    private String mergeSql;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param userId ユーザID
     */
    public EUntenTmUpdateReDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("MERGE ");
        bf.append(HINT + " ");
        bf.append("INTO ");
        bf.append   (concatKanshiSchemaNm("E_UNTEN_TM S "));
        bf.append("USING ");
        bf.append   ("( ");
        bf.append       ("SELECT ");
        bf.append           ("A_SOTI_ID, ");
        bf.append           ("A_BILL_ID, ");
        bf.append           ("A_ENGBATSBT_CD, ");
        bf.append           ("A_SOUCHI_COND, ");
        bf.append           ("A_UNTEN_DT, ");
        bf.append           ("A_UNTEN_IM_TM, ");
        bf.append           ("A_REC_TIMESTAMP, ");
        bf.append           ("A_REC_UPDATE_ID ");
        bf.append       ("FROM ");
        bf.append           ("ES_UNTEN_TM_KS ");
        bf.append       ("WHERE ");
        bf.append           ("A_DATA_SAKUSEI_ID = ? ");
        bf.append   (") M ");       // データ作成要求管理ＩＤ

        bf.append("ON (M.A_SOTI_ID || ',' || M.A_ENGBATSBT_CD ");
        bf.append  ("= S.A_SOTI_ID || ',' || S.A_ENGBATSBT_CD) ");
        bf.append("WHEN MATCHED THEN ");
        bf.append("UPDATE SET ");
        bf.append   ("S.A_BILL_ID = M. A_BILL_ID, ");
        bf.append   ("S.A_UNTEN_IM_TM = M. A_UNTEN_IM_TM, ");
        bf.append   ("S.A_REC_TIMESTAMP = M.A_REC_TIMESTAMP, ");
        bf.append   ("S.A_REC_UPDATE_ID = '" + FunctionConstants.DATA_REFLECT_ID + "' ");
        bf.append("WHEN NOT MATCHED THEN ");
        bf.append("INSERT( ");
        bf.append   ("S.A_SOTI_ID, ");
        bf.append   ("S.A_BILL_ID, ");
        bf.append   ("S.A_ENGBATSBT_CD, ");
        bf.append   ("S.A_SOUCHI_COND, ");
        bf.append   ("S.A_UNTEN_DT, ");
        bf.append   ("S.A_UNTEN_IM_TM, ");
        bf.append   ("S.A_REC_TIMESTAMP, ");
        bf.append   ("S.A_REC_UPDATE_ID) ");
        bf.append("VALUES( ");
        bf.append   ("M.A_SOTI_ID, ");
        bf.append   ("M.A_BILL_ID, ");
        bf.append   ("M.A_ENGBATSBT_CD, ");
        bf.append   ("M.A_SOUCHI_COND, ");
        bf.append   ("M.A_UNTEN_DT, ");
        bf.append   ("M.A_UNTEN_IM_TM, ");
        bf.append   ("M.A_REC_TIMESTAMP, ");
        bf.append   ("'" + FunctionConstants.DATA_REFLECT_ID + "') ");
        mergeSql = bf.toString();
    }

    /**
     * <p>[概 要] マージ処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return マージ件数
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int update(DBConnection conn, IBusinessObject bo)
            throws SQLException {
        PreparedStatement pstmt = null;
        int count = 0;
        DataSakuseiBO reqBo = (DataSakuseiBO)bo;

        try {
            pstmt = conn.prepareStatement(mergeSql);

            pstmt.setLong(1, reqBo.getDataSakuseiId());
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
 * $Log: EUntenTmUpdateReDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
