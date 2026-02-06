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
 * <p>[概 要] 蓄電池名称テーブルの差分更新クラスです。</p>
 * <p>[詳 細] E_BATT_NMテーブル差分更新クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/03/16 CWK2-0036S後 対応。</p>
 * <p>Copyright(c) 2005, 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 * @author 2007/03/22 中村 哲也 CWK2-0036S後 対応
 */
public final class EBattNmUpdateReDAO extends AbstractSchemaDAO implements IUpdateDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EBattNmUpdateReDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "蓄電池名称テーブル差分更新機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createUpdHint("", "EBattNmUpdateReDAO");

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
    public EBattNmUpdateReDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("MERGE ");
        bf.append(HINT + " ");
        bf.append("INTO ");
        bf.append   (concatKanshiSchemaNm("E_BATT_NM S "));
        bf.append("USING ( ");
        bf.append    ("SELECT ");
        bf.append        ("A_BATT_NM_ID, ");
        bf.append        ("A_SOTI_ID, ");
        bf.append        ("A_BATT_ID, ");
        bf.append        ("A_BATT_NM, ");
        bf.append        ("A_BATT_GOKI, ");
        bf.append        ("A_REC_TIMESTAMP, ");
        bf.append        ("A_REC_UPDATE_ID ");
        bf.append    ("FROM ");
        bf.append        ("ES_BATT_NM_KS ");
        bf.append    ("WHERE ");
        bf.append        ("A_DATA_SAKUSEI_ID = ?) M ");          // データ作成要求管理ＩＤ
        // CWK2-0036S後 修正開始
        bf.append("ON (M.A_SOTI_ID || ',' || M.A_BATT_ID ");
        bf.append  ("= S.A_SOTI_ID || ',' || S.A_BATT_ID ) ");
        //bf.append("ON (M.A_BATT_NM_ID || ',' || M.A_BATT_ID ");
        //bf.append  ("= S.A_BATT_NM_ID || ',' || S.A_BATT_ID ) ");
        // CWK2-0036S後 修正終了
        bf.append("WHEN MATCHED THEN UPDATE SET ");
        // CWK2-0036S後 削除開始
        //bf.append    ("S.A_SOTI_ID = M.A_SOTI_ID, ");
        // CWK2-0036S後 削除終了
        bf.append    ("S.A_BATT_NM = M.A_BATT_NM, ");
        bf.append    ("S.A_BATT_GOKI = M.A_BATT_GOKI, ");
        bf.append    ("S.A_REC_TIMESTAMP = M.A_REC_TIMESTAMP, ");
        bf.append    ("S.A_REC_UPDATE_ID = '" + FunctionConstants.DATA_REFLECT_ID + "' ");
        bf.append("WHEN NOT MATCHED THEN INSERT( ");
        bf.append    ("S.A_BATT_NM_ID, ");
        bf.append    ("S.A_SOTI_ID, ");
        bf.append    ("S.A_BATT_ID, ");
        bf.append    ("S.A_BATT_NM, ");
        bf.append    ("S.A_BATT_GOKI, ");
        bf.append    ("S.A_REC_TIMESTAMP, ");
        bf.append    ("S.A_REC_UPDATE_ID) ");
        bf.append("VALUES( ");
        bf.append    ("M.A_BATT_NM_ID, ");
        bf.append    ("M.A_SOTI_ID, ");
        bf.append    ("M.A_BATT_ID, ");
        bf.append    ("M.A_BATT_NM, ");
        bf.append    ("M.A_BATT_GOKI, ");
        bf.append    ("M.A_REC_TIMESTAMP, ");
        bf.append    ("'" + FunctionConstants.DATA_REFLECT_ID + "') ");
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

            pstmt.setLong(1, reqBo.getDataSakuseiId());     // データ作成要求管理ID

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
 * $Log: EBattNmUpdateReDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

