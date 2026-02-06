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
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.common.util.db.AbstractGetWKSchemaNameDAO;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.CSerialFlgConstants;
import jp.co.ntt_f.ops.operation.mdb.equip.equip.equip.comreq.ComDataCreateMdbMessageBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 装置区分WKテーブルにデータを登録するクラスです。</p>
 * <p>[詳 細] TW_SOTIKBNテーブル登録クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2017/06/22 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 松田 哲郎
 * @author 2017/06/22 陳 ろ III-V1-5-1 変更
 */
// III-V1-5-1 変更行
//public final class TwSotikbnInsertDAO implements IInsertDataAccessObject {
public final class TwSotikbnInsertDAO extends AbstractGetWKSchemaNameDAO
        implements IInsertDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TwSotikbnInsertDAO.java,v 1.2 2017/06/23 01:04:52 chin Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(TwSotikbnInsertDAO.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "装置区分WKテーブル登録機能";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "TwSotikbnInsertDAO");

    /**
     * 登録用の SQL 文です。
     */
    private static final String INSERT_SQL =
        "INSERT "
            + HINT + " "
            + "INTO "
            // III-V1-5-1 変更行
            //+    DataCreateConstants.WK_SCHEMA_NM + ".TW_SOTIKBN "
            +    "@@@WK_SCHEMA@@@TW_SOTIKBN "
            +  "(C_SOTIKBN_CD, "           // 装置区分コード
            +   "C_SOTIKBN_NM, "           // 装置区分名称
            +   "C_SERIAL_FLG, "           // シリアル制御可能フラグ
            +   "C_PSOTIKBN_CD, "          // 親装置区分コード
            +   "C_DATA_SA_ID, "           // データ作成要求ＩＤ
            +   "C_KANSI_IRAI_ID, "        // 監視依頼ＩＤ
            +   "C_DATA_SA_FLG) "          // データ作成フラグ
            + "VALUES( "
            +   "?, "                      // NUMBER(2)
            +   "?, "                      // VARCHAR2(20)
            +   CSerialFlgConstants.IMPOSSIBLE + ", " // NUMBER(1)
            +   EquipConstants.DEFAULT.PSOTIKBN_CD + ", " // NUMBER(2)
            +   "?, "                      // NUMBER(16)
            +   "?, "                      // NUMBER(16)
            +   "? ) ";                    // NUMBER(1)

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
            MHH.debug("TwSotikbnInsertDAO.rowSize :" + row.length);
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
 * $Log: TwSotikbnInsertDAO.java,v $
 * Revision 1.2  2017/06/23 01:04:52  chin
 * III-V1-5-1 変更 コーディング完了
 *
 */
