package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.comreq;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.common.constants.DataCreateConstants;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.common.util.db.AbstractGetWKSchemaNameDAO;
import jp.co.ntt_f.ops.operation.mdb.equip.equip.equip.comreq.ComDataCreateMdbMessageBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 共通データバージョン情報テーブルのデータの差分を検索するクラスです。</p>
 * <p>[詳 細] E_COMN_VER・TW_COMN_VERテーブル検索クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2017/06/22 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 松田 哲郎
 * @author 2017/06/22 陳 ろ III-V1-5-1 変更
 */
//III-V1-5-1 変更行
//public final class VersionDataMergeDAO implements ISelectDataAccessObject {
public final class VersionDataMergeDAO extends AbstractGetWKSchemaNameDAO
        implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: VersionDataMergeDAO.java,v 1.3 2017/06/22 02:17:51 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "共通データバージョン情報データ差分検索機能";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(VersionDataMergeDAO.class);

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "VersionDataMergeDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
        "SELECT "
            + HINT + " "
            +   "DISTINCT(TW.C_TABLE_NM) AS TABLE_NM, " // テーブル名
            +   "TW.C_VERSION_NO AS VERSION_NO "        // バージョン番号
            + "FROM "
            // III-V1-5-1 変更行
            //+    DataCreateConstants.WK_SCHEMA_NM + ".TW_COMN_VER TW, "
            +    "@@@WK_SCHEMA@@@TW_COMN_VER TW, "
            +   "E_COMN_VER E "
            + "WHERE "
            +    "TW.C_TABLE_NM = E.A_SETUBI_TBL_NM "   // テーブル名
            +    "AND  "
            +    "TW.C_VERSION_NO <> E.A_VERSION_NO ";  // バージョン番号

    /**
     * <p>[概 要] 登録処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 登録件数
     * @throws SQLException データベースアクセスエラーの場合
     */
    public Collection select(DBConnection conn, IBusinessObject bo)
            throws SQLException {
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        ArrayList lst = new ArrayList();

        ComDataCreateMdbMessageBO cdmmBO = (ComDataCreateMdbMessageBO)bo;

        // III-V1-5-1 追加行
        // WK差分スキーマ名を取得する
        getWKSchemaName(conn);

        try {
            String userID = cdmmBO.getUserId();                       // ユーザＩＤ
            String dataSaFlg = String.valueOf(cdmmBO.getOpcSbtCd());  // 東西ＯＰＣ識別ＣＤ
            int n;
            n = 0;
            if (MHH.isDebug()) {
                MHH.debug("<<VersionDataMergeDAO.select start");
            }
            // III-V1-5-1 変更行
            //pstmt = conn.prepareStatement(SELECT_SQL);
            pstmt = conn.prepareStatement(
                    SELECT_SQL.replaceAll("@@@WK_SCHEMA@@@", wkSchemaNm.concat(".")));

            if (MHH.isDebug()) {
                MHH.debug("<<>>befor select excute");
            }
            rs = pstmt.executeQuery();

            if (MHH.isDebug()) {
                MHH.debug("<<>>after select excute");
            }

            if (rs == null) {
                if (MHH.isDebug()) {
                    MHH.debug(" 発生rs == null ");
                }
            }

            while (rs.next()) {

                String [] row = new String[5];
                row[0] = nullFormat(rs.getString("TABLE_NM"));
                row[1] = nullFormat(rs.getString("VERSION_NO"));
                row[2] = userID;
                row[3] = dataSaFlg;
                row[4] = String.valueOf(n);

                if (MHH.isDebug()) {
                    MHH.debug("  テーブル名------------>" + row[0]);
                    MHH.debug("  バージョン番号-------->" + row[1]);
                }

                lst.add(row);
            }

        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(cdmmBO.getUserId(), e);
                }
            }
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(cdmmBO.getUserId(), e);
                }
            }
        }
        return lst;
    }
    /**
     * <p>[概 要] DBからのデータのnullは""に変えます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value DB検索データ
     * @return 転換結果
     */
    private String nullFormat(String value) {
        if (value == null) {
            value = "";
        }

        return value;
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
 * $Log: VersionDataMergeDAO.java,v $
 * Revision 1.3  2017/06/22 02:17:51  chin
 * III-V1-5-1 変更 コーディング完了
 *
 */
