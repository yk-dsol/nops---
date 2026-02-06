package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.comreq;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IUpdateDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.bizcomponent.data.EquipConstants;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.common.constants.DataCreateConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.OracleDataFormatConstants;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.common.util.db.AbstractGetWKSchemaNameDAO;
import jp.co.ntt_f.ops.operation.mdb.equip.equip.equip.comreq.ComDataCreateMdbMessageBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 設備監視のサービスセンタテーブルのデータを更新するクラスです。</p>
 * <p>[詳 細] E_SCテーブル更新クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2017/06/22 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 松田 哲郎
 * @author 2017/06/22 陳 ろ III-V1-5-1 変更
 */
//III-V1-5-1 変更行
//public final class EScUpdateDAO implements IUpdateDataAccessObject {
public final class EScUpdateDAO extends AbstractGetWKSchemaNameDAO
        implements IUpdateDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EScUpdateDAO.java,v 1.2 2017/06/22 05:20:49 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "サービスセンタテーブル更新機能";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createUpdHint("", "EScUpdateDAO");

    /**
     * 更新と追加用の SQL 文です。
     */
    private static final String UPDATE_SQL =
        "MERGE "
            + HINT + " "
            + "INTO "
            +   "E_SC S "// 設備監視．サービスセンタテーブル
            + "USING "
            // III-V1-5-1 変更行
            //+    DataCreateConstants.WK_SCHEMA_NM + ".TW_SC_HIS M " // ＷＫ設備管理．サービスセンタテーブル
            +    "@@@WK_SCHEMA@@@TW_SC_HIS M " // ＷＫ設備管理．サービスセンタテーブル
            + "ON (M.C_REC_ID = S.A_SC_RID) "                  // サービスセンタ履歴ＩＤ
            + "WHEN MATCHED THEN "
            + "UPDATE SET "
            +   "S.A_SITEN_CD = M.C_SITEN_CD, "                // ブロック支店コード
            +   "S.A_EIGYO_CD = M.C_EIGYO_CD, "                // 県域支店コード
            +   "S.A_SC_CD = M.C_SC_CD, "                      // サービスセンタコード
            +   "S.A_SC_NM = M.C_SC_NM, "                      // サービスセンタ名称
            +   "S.A_GYK_FLG = M.C_GYK_FLG, "                  // 業拡用組織フラグ
            +   "S.A_GYKKNS_FLG = M.C_GYKKNS_FLG, "            // 業拡用監視フラグ
            +   "S.A_GENYOU_FLG = M.C_GENYOU_FLG, "            // 現用フラグ
            +   "S.A_DATA_TIMESTANP = M.C_TIMESTAMP, "         // データ作成日時
            +   "S.A_REC_TIMESTAMP =  SYSDATE, "               // レコード更新日時
            +   "S.A_REC_UPDATE_ID = '" + EquipConstants.REC_UPDATE_ID + "', " // レコード更新者
            +   "S.A_YUKO_END_DT = "
            +       "CASE WHEN "
            +           "S.A_YUKO_END_DT > SYSDATE "
            +           "AND "
            +           "M.C_GENYOU_FLG = " + GenyouFlgConstants.FLAG_OFF + " "
            +       "THEN "
            +           "SYSDATE "
            +       "ELSE "
            +           "S.A_YUKO_END_DT "
            +       "END "
            + "WHEN NOT MATCHED THEN "
            + "INSERT "
            +  "(S.A_SC_RID, "                                 // サービスセンタ履歴ＩＤ
            +   "S.A_SITEN_CD, "                               // ブロック支店ＣＤ
            +   "S.A_EIGYO_CD, "                               // 県域支店ＣＤ
            +   "S.A_SC_CD, "                                  // サービスセンタＣＤ
            +   "S.A_SC_NM, "                                  // サービスセンタ名称
            +   "S.A_GYK_FLG, "                                // 業拡用組織フラグ
            +   "S.A_GYKKNS_FLG, "                             // 業拡用監視フラグ
            +   "S.A_GENYOU_FLG, "                             // 現用フラグ
            +   "S.A_YUKO_FROM_DT, "                           // 有効開始日時
            +   "S.A_YUKO_END_DT, "                            // 有効終了日時
            +   "S.A_DATA_TIMESTANP, "                         // データ作成日時
            +   "S.A_REC_TIMESTAMP, "                          // レコード更新日時
            +   "S.A_REC_UPDATE_ID) "                          // レコード更新者
            + "VALUES ( "
            +   "M.C_REC_ID, "                                 // レコードＩＤ
            +   "M.C_SITEN_CD, "                               // ブロック支店コード
            +   "M.C_EIGYO_CD, "                               // 県域支店コード
            +   "M.C_SC_CD, "                                  // サービスセンタコード
            +   "M.C_SC_NM, "                                  // サービスセンタ名称
            +   "M.C_GYK_FLG, "                                // 業拡用組織フラグ
            +   "M.C_GYKKNS_FLG, "                             // 業拡用監視フラグ
            +   "M.C_GENYOU_FLG, "                             // 現用フラグ
            +   "SYSDATE, "
            +   "TO_DATE('" + EquipConstants.END_BASIC_DATE + "' ,'"
            +       OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "'), "
            +   "M.C_TIMESTAMP, "                              // データ作成日時
            +   "SYSDATE, "
            +   "'" + EquipConstants.REC_UPDATE_ID + "') ";

    /**
     * <p>[概 要] 更新処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/22 III-V1-5-1 変更。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 更新件数
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int update(DBConnection conn, IBusinessObject bo)
            throws SQLException {
        PreparedStatement pstmt = null;
        int count = 0;

        ComDataCreateMdbMessageBO dataBo = (ComDataCreateMdbMessageBO)bo;

        // III-V1-5-1 追加行
        // WK差分スキーマ名を取得する
        getWKSchemaName(conn);
        try {
            // III-V1-5-1 変更行
            //pstmt = conn.prepareStatement(UPDATE_SQL);
            pstmt = conn.prepareStatement(
                    UPDATE_SQL.replaceAll("@@@WK_SCHEMA@@@", wkSchemaNm.concat(".")));

            // 更新処理実行
            count = pstmt.executeUpdate();

        } finally {
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(dataBo.getUserId(), e);
                }
            }
        }
        return count;
    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザーＩＤ
     * @param e 警告ログの出力原因となった例外
     */
    private void writeWarningLog(String userId, Exception e) {
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(userId);
        logHelper.setMessageId(RELEASE_ERROR);
        logHelper.setException(e);
        logHelper.writeLog();
    }

}

/*
 * $Log: EScUpdateDAO.java,v $
 * Revision 1.2  2017/06/22 05:20:49  chin
 * III-V1-5-1 変更 コーディング完了
 *
 */
