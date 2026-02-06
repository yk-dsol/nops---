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
 * <p>[概 要] 簡易ＲＥテーブルに追加するクラスです。</p>
 * <p>[詳 細] E_KANNIREテーブル登録クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class EKannireInsertBilDAO extends AbstractSchemaDAO implements IInsertDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EKannireInsertBilDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "簡易ＲＥテーブル追加機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "EKannireInsertBilDAO");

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
    public EKannireInsertBilDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("INSERT ");
        bf.append(HINT + " ");
        bf.append("INTO ");
        bf.append   (concatKanshiSchemaNm("E_KANNIRE "));
        bf.append("( ");
        bf.append   ("A_KANNIRE_RID, ");                 // 簡易ＲＥ履歴ＩＤ
        bf.append   ("A_KANNIRE_ID, ");                  // 簡易ＲＥＩＤ
        bf.append   ("A_BILL_ID, ");                     // ビルＩＤ
        bf.append   ("A_FLOOR_CD, ");                    // 設置フロアＣＤ
        bf.append   ("A_KANNIRE_CNM, ");                 // 簡易ＲＥ名称（共有）
        bf.append   ("A_KANNIRE_KNM, ");                 // 簡易ＲＥ名称（個別）
        bf.append   ("A_GOKI, ");                        // 号器
        bf.append   ("A_IP_ADDRESS, ");                  // ＩＰアドレス
        bf.append   ("A_KIKI_CD, ");                     // 機器品名ＣＤ
        bf.append   ("A_SISNKAI_CD, ");                  // 資産管理会社ＣＤ
        bf.append   ("A_SISNJGHB_CD, ");                 // 資産管理事業本部ＣＤ
        bf.append   ("A_SISNJGBU_CD, ");                 // 資産管理事業部ＣＤ
        bf.append   ("A_SISNJGSH_CD, ");                 // 資産管理事業所ＣＤ
        bf.append   ("A_SETUBI_ID, ");                   // 設備ＩＤ
        bf.append   ("A_GENYOU_FLG, ");                  // 現用フラグ
        bf.append   ("A_YUKO_FROM_DT, ");                // 有効開始日時
        bf.append   ("A_YUKO_END_DT, ");                 // 有効終了日時
        bf.append   ("A_DATA_TIMESTANP, ");              // データ作成日時
        bf.append   ("A_REC_TIMESTAMP, ");               // レコード更新日時
        bf.append   ("A_REC_UPDATE_ID) ");               // レコード更新者
        bf.append("SELECT ");
        bf.append   ("A_KANNIRE_RID, ");                 // 簡易ＲＥ履歴ＩＤ
        bf.append   ("A_KANNIRE_ID, ");                  // 簡易ＲＥＩＤ
        bf.append   ("A_BILL_ID, ");                     // ビルＩＤ
        bf.append   ("A_FLOOR_CD, ");                    // 設置フロアＣＤ
        bf.append   ("A_KANNIRE_CNM, ");                 // 簡易ＲＥ名称（共有）
        bf.append   ("A_KANNIRE_KNM, ");                 // 簡易ＲＥ名称（個別）
        bf.append   ("A_GOKI, ");                        // 号器
        bf.append   ("A_IP_ADDRESS, ");                  // ＩＰアドレス
        bf.append   ("A_KIKI_CD, ");                     // 機器品名ＣＤ
        bf.append   ("A_SISNKAI_CD, ");                  // 資産管理会社ＣＤ
        bf.append   ("A_SISNJGHB_CD, ");                 // 資産管理事業本部ＣＤ
        bf.append   ("A_SISNJGBU_CD, ");                 // 資産管理事業部ＣＤ
        bf.append   ("A_SISNJGSH_CD, ");                 // 資産管理事業所ＣＤ
        bf.append   ("A_SETUBI_ID, ");                   // 設備ＩＤ
        bf.append   ("A_GENYOU_FLG, ");                  // 現用フラグ
        bf.append   ("A_YUKO_FROM_DT, ");                // 有効開始日時
        bf.append   ("A_YUKO_END_DT, ");                 // 有効終了日時
        bf.append   ("A_DATA_TIMESTANP, ");              // データ作成日時
        bf.append   ("A_REC_TIMESTAMP, ");               // レコード更新日時
        bf.append   ("'").append(FunctionConstants.DATA_REFLECT_ID).append("' ");                // レコード更新者
        bf.append("FROM ");
        bf.append   (concatWkSchemaNm("ES_KANNIRE "));
        bf.append("WHERE ");
        bf.append   ("A_DATA_SAKUSEI_ID = ? ");          // データ作成要求管理ＩＤ
        bf.append   ("AND ");
        bf.append   ("A_DATA_SA_FLG IN (").append(DataSaFlgConstants.INSERT).append(",");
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
 * $Log: EKannireInsertBilDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
