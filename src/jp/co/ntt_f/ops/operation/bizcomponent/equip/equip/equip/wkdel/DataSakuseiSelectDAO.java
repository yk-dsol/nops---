package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.wkdel;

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
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSaFlgConstants;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.common.constants.DataCreateConstants;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;

/**
 * <p>[概 要] データ作成要求管理テーブルにデータを検索する永続化クラスです。</p>
 * <p>[詳 細] E_DATA_SAKUSEIテーブル検索(キー:A_DATA_SA_FLG)クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/09/15 CWK2-0150 MA 対応。<br>
 *            2012/09/04 CWII-1567 SIバグ修正<br>
 *            2017/06/23 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005, 2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 胡 震鈺
 * @author 2006/09/15 鈴木 加奈 CWK2-0150 MA 故障対応
 * @author 2012/09/04 尹 喜眞 CWII-1567 SIバグ修正
 * @author 2017/06/23 陳 ろ III-V1-5-1 変更
 */
public final class DataSakuseiSelectDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DataSakuseiSelectDAO.java,v 1.2 2017/06/23 10:23:42 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "データ作成要求管理検索機能";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(DataSakuseiSelectDAO.class);

    /**
     * DBアクセス警告場合に出力するFATALログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "DataSakuseiSelectDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
        "SELECT "
            + HINT + " "
            +   "DISTINCT A_DATA_SA_ID, "
            +   "A_KANSI_IRAI_ID "
            + "FROM "
            // III-V1-5-1 変更行
            //+    DataCreateConstants.KANSHI_SCHEMA_NM + ".E_DATA_SAKUSEI "
            +    "E_DATA_SAKUSEI "
            + "WHERE "
            // CWK2-0150 MA 修正開始
            //+   "A_DATA_SA_FLG = " + DataSaFlgConstants.NOTICE_END + " ";
            +   "A_DATA_SA_FLG = " + DataSaFlgConstants.NOTICE_END + " "
            + "AND "
            +   "A_REC_TIMESTAMP <= ? - ? / 24 ";
            // CWK2-0150 MA 修正終了

    /**
     * <p>[概 要] 検索処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public Collection select(DBConnection conn, IBusinessObject bo)
            throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("Start " + this.getClass().getName());
        }

        PreparedStatement pstmt = null;
        ResultSet rs = null;
        ArrayList lst = new ArrayList();
        // CWK2-0150 MA 追加行
        int index = 0;
        DataSakuseiBO dataSakBO = (DataSakuseiBO)bo;

        try {
            pstmt = conn.prepareStatement(SELECT_SQL);
            // CWK2-0150 MA 追加開始
            pstmt.setTimestamp(++index, dataSakBO.getSysDate());
            pstmt.setInt(++index, dataSakBO.getPreservPeriod());
            // CWK2-0150 MA 追加終了
            rs = pstmt.executeQuery();
            ResultSetWrap wrap = new ResultSetWrap(rs);
            while (rs.next()) {
                DataSakuseiBO row = new DataSakuseiBO();
                // CWII-1567 SI 修正行
                // row.setDataSaId(rs.getInt("A_DATA_SA_ID"));
                row.setDataSaId(rs.getLong("A_DATA_SA_ID"));
                // CWII-1567 SI 修正行
                // row.setKansiIraiId(wrap.getIntNull("A_KANSI_IRAI_ID"));
                row.setKansiIraiId(wrap.getLongNull("A_KANSI_IRAI_ID"));
                // CWII-1567 SI 修正行
                // MHH.debug("A_KANSI_IRAI_ID =====>" + wrap.getIntNull("A_KANSI_IRAI_ID"));
                MHH.debug("A_KANSI_IRAI_ID =====>" + wrap.getLongNull("A_KANSI_IRAI_ID"));
                lst.add(row);
            }
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(dataSakBO.getUserId(), e);
                }
            }
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(dataSakBO.getUserId(), e);
                }
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("End " + this.getClass().getName());
        }

        return lst;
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

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }
}

/*
 * $Log: DataSakuseiSelectDAO.java,v $
 * Revision 1.2  2017/06/23 10:23:42  chin
 * III-V1-5-1 変更 コーディング完了
 *
 */
