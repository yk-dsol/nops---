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
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.common.util.db.AbstractGetWKSchemaNameDAO;
import jp.co.ntt_f.ops.operation.mdb.equip.equip.equip.comreq.ComDataCreateMdbMessageBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 設備監視の診断計測テーブルのデータを更新するクラスです。</p>
 * <p>[詳 細] E_SINDAN_KEISOKUテーブル更新クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2017/06/22 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 松田 哲郎
 * @author 2017/06/22 陳 ろ III-V1-5-1 変更
 */
// III-V1-5-1 変更行
//public final class ESindanKeisokuUpdateDAO implements IUpdateDataAccessObject {
public final class ESindanKeisokuUpdateDAO extends AbstractGetWKSchemaNameDAO
        implements IUpdateDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ESindanKeisokuUpdateDAO.java,v 1.2 2017/06/22 05:55:45 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "診断計測テーブル更新機能";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createUpdHint("", "ESindanKeisokuUpdateDAO");

    /**
     * 更新と追加用の SQL 文です。
     */
    private static final String UPDATE_SQL =
        "MERGE "
            + HINT + " "
            + "INTO "
            +   "E_SINDAN_KEISOKU S "  // 設備監視．診断計測テーブル
            + "USING "
            // III-V1-5-1 変更行
            //+    DataCreateConstants.WK_SCHEMA_NM + ".TW_SINDANKEISOKU M " // ＷＫ設備管理．診断計測テーブル
            +    "@@@WK_SCHEMA@@@TW_SINDANKEISOKU M " // ＷＫ設備管理．診断計測テーブル
            + "ON ( "
            +   "M.C_SINDANGRP_CD || ',' || M.C_SINDANKEISOKU_CD "        // 診断設備グループＣＤ
            +     "= S.A_SINDANGRP_CD || ',' || S.A_SINDAN_KEISOKU_CD ) " // 診断計測ＣＤ
            + "WHEN MATCHED THEN "
            + "UPDATE SET "
            +   "S.A_SINDAN_KEISOKU_NM = M.C_SINDANKEISOKU_NM, "     // 診断計測内容名称
            +   "S.A_SINDAN_KEISOKU_TANI = M.C_SINDANKEISOKU_TANI, " // 診断計測単位名称
            +   "S.A_UNITGETTYPE_CD = M.C_UNITGETTYPE_CD, "          // ユニット取得形式ＣＤ
            +   "S.A_KETA = M.C_BEAM_POS, "                          // 桁位置
            +   "S.A_AUTOREKKAHANTEI_CD = M.C_REKKAHANTEISBT_CD, "   // 自動劣化判定結果種別ＣＤ
            +   "S.A_DATA_TIMESTANP = M.C_TIMESTAMP, "               // データ作成日時
            +   "S.A_REC_TIMESTAMP =  SYSDATE, "                     // レコード更新日時
            +   "S.A_REC_UPDATE_ID = '" + EquipConstants.REC_UPDATE_ID + "' " // レコード更新者
            + "WHEN NOT MATCHED THEN "
            + "INSERT "
            +  "(S.A_SINDANGRP_CD, "                                 // 診断設備グループＣＤ
            +   "S.A_SINDAN_KEISOKU_CD, "                            // 診断計測ＣＤ
            +   "S.A_SINDAN_KEISOKU_NM, "                            // 診断計測名称
            +   "S.A_SINDAN_KEISOKU_TANI, "                          // 診断計測単位
            +   "S.A_UNITGETTYPE_CD, "                               // ユニット取得形式ＣＤ
            +   "S.A_KETA, "                                         // 桁位置
            +   "S.A_AUTOREKKAHANTEI_CD, "                           // 自動劣化判定結果識別
            +   "S.A_DATA_TIMESTANP, "                               // データ作成日時
            +   "S.A_REC_TIMESTAMP, "                                // レコード更新日時
            +   "S.A_REC_UPDATE_ID) "                                // レコード更新者
            + "VALUES ( "
            +   "M.C_SINDANGRP_CD, "                                 // 診断設備グループＣＤ
            +   "M.C_SINDANKEISOKU_CD, "                             // 診断計測番号
            +   "M.C_SINDANKEISOKU_NM, "                             // 診断計測内容名称
            +   "M.C_SINDANKEISOKU_TANI, "                           // 診断計測単位名称
            +   "M.C_UNITGETTYPE_CD, "                               // ユニット取得形式ＣＤ
            +   "M.C_BEAM_POS, "                                     // 桁位置
            +   "M.C_REKKAHANTEISBT_CD, "                            // 自動劣化判定結果種別ＣＤ
            +   "M.C_TIMESTAMP, "                                    // 更新日時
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
 * $Log: ESindanKeisokuUpdateDAO.java,v $
 * Revision 1.2  2017/06/22 05:55:45  chin
 * III-V1-5-1 変更 コーディング完了
 *
 */
