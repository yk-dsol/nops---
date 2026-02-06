package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.comreq;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IInsertDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.bizcomponent.data.EquipConstants;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.common.constants.DataCreateConstants;
import jp.co.ntt_f.ops.common.constants.OracleDataFormatConstants;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.common.util.db.AbstractGetWKSchemaNameDAO;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.CDeleteFlgConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.CHaisinFlgConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.CMacroUseFlgConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.CMaskFlgConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.CSiki1TaisyoFlg;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.CSiki2TaisyoFlg;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.CTaioFlgConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.CYokusiFlgConstants;
import jp.co.ntt_f.ops.operation.mdb.equip.equip.equip.comreq.ComDataCreateMdbMessageBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 警報内容WKテーブルにデータを登録するクラスです。</p>
 * <p>[詳 細] TW_KEIHONAIYOテーブル登録クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2017/06/22 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 松田 哲郎
 * @author 2017/06/22 陳 ろ III-V1-5-1 変更
 */
// III-V1-5-1 変更行
//public final class TwKeihonaiyoInsertDAO implements IInsertDataAccessObject {
public final class TwKeihonaiyoInsertDAO extends AbstractGetWKSchemaNameDAO
        implements IInsertDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TwKeihonaiyoInsertDAO.java,v 1.2 2017/06/22 07:32:06 chin Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(TwKeihonaiyoInsertDAO.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報内容WKテーブル登録機能";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "TwKeihonaiyoInsertDAO");

    /**
     * 登録用の SQL 文です。
     */
    private static final String INSERT_SQL =
        "INSERT "
            + HINT + " "
            + "INTO "
            // III-V1-5-1 変更行
            //+    DataCreateConstants.WK_SCHEMA_NM + ".TW_KEIHONAIYO "
            +    "@@@WK_SCHEMA@@@TW_KEIHONAIYO "
            +  "(C_KEIHONAIYO_CD, "      // 警報内容ＣＤ
            +   "C_KEIHONAIYO_NM, "      // 警報内容名称
            +   "C_KEIHOSBT_CD, "        // 警報種別ＣＤ
            +   "C_TIKITANSISBT_CD, "    // 地気端子種別ＣＤ
            +   "C_TAIOBUNRUI_CD, "      // 対応分類コード
            +   "C_YOKUSI_FLG, "         // 停電時警報抑止フラグ
            +   "C_MASK_FLG, "           // 警報マスクフラグ
            +   "C_HAISIN_FLG, "         // 自動配信対象フラグ
            +   "C_TAIO_FLG, "           // 自動対応管理フラグ
            +   "C_SIKI1_TAISYO_FLG, "   // 時間しきい値1対象フラグ
            +   "C_SIKI1_VALUE, "        // 時間しきい値1設定値
            +   "C_SIKI1_TAIBUN_CD, "    // 時間しきい値1対応分類コード
            +   "C_SIKI2_TAISYO_FLG, "   // 時間しきい値2対象フラグ
            +   "C_SIKI2_VALUE, "        // 時間しきい値2設定値
            +   "C_SIKI2_TAIBUN_CD, "    // 時間しきい値2対応分類コード
            +   "C_MACRO_USE_FLG, "      // マクロ警報利用可能フラグ
            +   "C_DELETE, "             // 削除フラグ
            +   "C_TIMESTAMP, "          // 更新日時
            +   "C_DATA_SA_ID, "         // データ作成要求ＩＤ
            +   "C_KANSI_IRAI_ID, "      // 監視依頼ＩＤ
            +   "C_DATA_SA_FLG) "        // データ作成フラグ
            + "VALUES( "
            +   "?, "                                          // NUMBER(5)
            +   "?, "                                          // VARCHAR2(20)
            +   "?, "                                          // NUMBER(3)
            +   EquipConstants.DEFAULT.TIKISBT_CD + ", "       // NUMBER(2)
            +   EquipConstants.DEFAULT.TAIOBUNRUI_CD + ", "    // NUMBER(3)
            +   CYokusiFlgConstants.FLAG_OFF + ", "            // NUMBER(1)
            +   CMaskFlgConstants.FLAG_OFF + ", "              // NUMBER(1)
            +   CHaisinFlgConstants.FLAG_OFF + ", "            // NUMBER(1)
            +   CTaioFlgConstants.FLAG_OFF + ", "              // NUMBER(1)
            +   CSiki1TaisyoFlg.FLAG_OFF + ", "                // NUMBER(1)
            +   EquipConstants.DEFAULT.SIKI1_VALUE + ", "      // NUMBER(5)
            +   EquipConstants.DEFAULT.SIKI1_TAIBUN_CD + ", "  // NUMBER(3)
            +   CSiki2TaisyoFlg.FLAG_OFF + ", "                // NUMBER(1)
            +   EquipConstants.DEFAULT.SIKI2_VALUE + ", "      // NUMBER(5)
            +   EquipConstants.DEFAULT.SIKI2_TAIBUN_CD + ", "  // NUMBER(3)
            +   CMacroUseFlgConstants.BOTH + ", "              // NUMBER(1)
            +   CDeleteFlgConstants.NON_DELETE + ", "              // NUMBER(1)
            +   "TO_DATE(? ,'" + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "'), "  // DATE
            +   "?, "                                          // NUMBER(16)
            +   "?, "                                          // NUMBER(16)
            +   "? ) ";                                        // NUMBER(1)

    /**
     * <p>[概 要] 登録処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/22 III-V1-5-1 変更。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 登録件数
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int insert(DBConnection conn, IBusinessObject bo) throws SQLException {

        PreparedStatement pstmt = null;

        int count = 0;
        int i = 0;
        int index = 0;
        ComDataCreateMdbMessageBO dataBo = (ComDataCreateMdbMessageBO)bo;
        String[] row = dataBo.getCsvRowData();
        if (MHH.isDebug()) {
            MHH.debug("End TwKeihonaiyoInsertDAO.rowSize" + row.length);
        }

        // III-V1-5-1 追加行
        // WK差分スキーマ名を取得する
        getWKSchemaName(conn);
        try {
            // III-V1-5-1 変更行
            //pstmt = conn.prepareStatement(INSERT_SQL);
            pstmt = conn.prepareStatement(
                    INSERT_SQL.replaceAll("@@@WK_SCHEMA@@@", wkSchemaNm.concat(".")));

            pstmt.setString(++index , row[i++]);
            pstmt.setString(++index , row[i++]);
            pstmt.setString(++index , row[i++]);
            pstmt.setString(++index , row[i++]);
            pstmt.setString(++index , row[i++]);
            pstmt.setString(++index , row[i++]);
            pstmt.setString(++index , row[i++]);

            // 追加処理実行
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
 * $Log: TwKeihonaiyoInsertDAO.java,v $
 * Revision 1.2  2017/06/22 07:32:06  chin
 * III-V1-5-1 変更 コーディング完了
 *
 */
