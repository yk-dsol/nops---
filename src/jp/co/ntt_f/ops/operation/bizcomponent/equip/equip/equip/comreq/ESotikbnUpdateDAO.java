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
import jp.co.ntt_f.ops.common.constants.SotiKbnCdConstants;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.common.util.db.AbstractGetWKSchemaNameDAO;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.CSotiKbnCdConstants;
import jp.co.ntt_f.ops.operation.mdb.equip.equip.equip.comreq.ComDataCreateMdbMessageBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 設備監視の装置区分テーブルのデータを更新するクラスです。</p>
 * <p>[詳 細] E_SOTIKBNテーブル更新クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2017/06/22 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 松田 哲郎
 * @author 2017/06/22 陳 ろ III-V1-5-1 変更
 */
// III-V1-5-1 変更行
//public final class ESotikbnUpdateDAO implements IUpdateDataAccessObject {
public final class ESotikbnUpdateDAO extends AbstractGetWKSchemaNameDAO
        implements IUpdateDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ESotikbnUpdateDAO.java,v 1.2 2017/06/22 07:04:39 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "装置区分テーブル更新機能";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createUpdHint("", "ESotikbnUpdateDAO");

    /**
     * 更新と追加用の SQL 文です。
     */
    private static final String UPDATE_SQL =
        "MERGE "
            + HINT + " "
            + "INTO "
            +   "E_SOTIKBN S "                // 設備監視．装置区分テーブル
            + "USING "
            +   "(SELECT "
            +       "DECODE(C_SOTIKBN_CD,"
            +           CSotiKbnCdConstants.OLD_ELECTRIC_POWER + ","
            +           SotiKbnCdConstants.OLD_ELECTRIC_POWER + ","
            +           CSotiKbnCdConstants.WITH_CHECK + ","
            +           SotiKbnCdConstants.WITH_CHECK + ","
            +           CSotiKbnCdConstants.LEVEL_PARENT + ","
            +           SotiKbnCdConstants.LEVEL_PARENT + ","
            +           CSotiKbnCdConstants.LEVEL_CHILD + ","
            +           SotiKbnCdConstants.LEVEL_CHILD + ","
            +           CSotiKbnCdConstants.ADDITION_UNIT + ","
            +           SotiKbnCdConstants.ADDITION_UNIT + ","
            +           CSotiKbnCdConstants.TEMPT_UNIT + ","
            +           SotiKbnCdConstants.TEMPT_UNIT + ","
            +           CSotiKbnCdConstants.EACH_AIRCON_PARENT + ","
            +           SotiKbnCdConstants.EACH_AIRCON_PARENT + ","
            +           CSotiKbnCdConstants.EACH_AIRCON_CHILD + ","
            +           SotiKbnCdConstants.EACH_AIRCON_CHILD + ","
            +           CSotiKbnCdConstants.YEAR_AIRCON_PARENT + ","
            +           SotiKbnCdConstants.YEAR_AIRCON_PARENT + ","
            +           CSotiKbnCdConstants.YEAR_AIRCON_CHILD + ","
            +           SotiKbnCdConstants.YEAR_AIRCON_CHILD + ","
            +           CSotiKbnCdConstants.OTHER + ","
            +           SotiKbnCdConstants.OTHER + ", C_SOTIKBN_CD) "
            +       "C_SOTIKBN_CD, "
            +       "C_SOTIKBN_NM "
            +    "FROM  "
            // III-V1-5-1 変更行
            //+        DataCreateConstants.WK_SCHEMA_NM + ".TW_SOTIKBN M) " // ＷＫ設備管理．装置区分テーブル
            +        "@@@WK_SCHEMA@@@TW_SOTIKBN M) " // ＷＫ設備管理．装置区分テーブル
            + "ON(C_SOTIKBN_CD = S.A_SOTIKBN_CD) "                  // 装置区分ＣＤ
            + "WHEN MATCHED THEN "
            + "UPDATE SET "
            +   "S.A_SOTIKBN_NM = C_SOTIKBN_NM, "                   // 装置区分名称
            +   "S.A_REC_TIMESTAMP =  SYSDATE, "                    // レコード更新日時
            +   "S.A_REC_UPDATE_ID = "
            + "'" + EquipConstants.REC_UPDATE_ID + "' "             // レコード更新
            + "WHEN NOT MATCHED THEN INSERT "
            +  "(S.A_SOTIKBN_CD, "                                  // 装置区分ＣＤ
            +   "S.A_SOTIKBN_NM, "                                  // 装置区分名称
            +   "S.A_REC_TIMESTAMP, "                               // レコード更新日時
            +   "S.A_REC_UPDATE_ID) "                               // レコード更新者
            + "VALUES ( "
            +   "C_SOTIKBN_CD, "                                    // 装置区分コード
            +   "C_SOTIKBN_NM, "                                    // 装置区分名称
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
            throws  SQLException {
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
 * $Log: ESotikbnUpdateDAO.java,v $
 * Revision 1.2  2017/06/22 07:04:39  chin
 * III-V1-5-1 変更 コーディング完了
 *
 */
