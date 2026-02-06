package jp.co.ntt_f.ops.monitoring.bizcomponent.support.checkgrouphistoryupd.checkgrouphistoryupd;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.TaiouKbnConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 対応履歴情報から該当レコードを取得するクラスです。</p>
 * <p>[詳 細] 診断情報からわたってきたパラメータを元に、対応履歴情報を検索するデータアクセスオブジェクトです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1</p>
 * <p>[履 歴] 2006/3/28 前田 淳子 CWK2-0190 SI3 対応。
 *            2017/06/15 III-V1-4 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 武正 貴嗣
 * @author 2006/3/28 前田 淳子 CWK2-0190 SI3 SQL改善
 * @author 2017/06/15 小池 弘幸 III-V1-4 変更
 */
public class CheckGroupHistoryUpdDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CheckGroupHistoryUpdDAO.java,v 1.2 2017/06/20 04:33:10 h-koike Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(CheckGroupHistoryUpdDAO.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "対応履歴情報取得処理ＤＡＯ";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    private static final String HINT =
        // CWK2-0190 SI3 修正開始
        //DBUtil.createSelHint("", "CheckGroupHistoryUpdDAO");
        DBUtil.createSelHint("INDEX(E_TAIOUR_N2)", "CheckGroupHistoryUpdDAO");
        // CWK2-0190 SI3 修正終了

    /**
     * 対応履歴情報取得処理用ＳＱＬ文です。
     */
    private static final String SEL_SQL_HISTORY =
        "SELECT " + HINT + " "
            + "A_TAIOU_RID, "       // 対応履歴ＩＤ
            + "A_SHINDAN_G "        // 診断グループ識別
        + "FROM "
            + "E_TAIOUR "           // 対応履歴Ｅｎ
        + "WHERE "
            + "A_TAIOU_KBN = " + TaiouKbnConstants.ALARM_GEN + " AND "              // 対応区分（０：発生警報）
            // CWK2-0190 SI3 修正開始
            //+ "TO_CHAR( A_TAIOU_MDT, 'YYYYMMDDHH24MISS' ) >= TO_CHAR( ( ? - ? / 1440 ), 'YYYYMMDDHH24MISS') AND "
            + "A_TAIOU_MDT >= ( ? - ( ? / 1440 )) AND "
                                                                                    // 対応日時（パラメータの日時 －１０分）
            //+ "TO_CHAR( A_TAIOU_MDT, 'YYYYMMDDHH24MISS' ) <= TO_CHAR( ?, 'YYYYMMDDHH24MISS')  AND "
            + "A_TAIOU_MDT <= ? AND "
                                                                                    // 対応日時（パラメータの日時）
            // CWK2-0190 SI3 修正終了
            + "A_SOTI_ID = ? AND "                                                  // 監視装置ＩＤ
            + "A_KEIHOUSBT_CD <= " + KeihouSbtCdConstants.ST + " AND "              // 警報種別ＣＤ＜＝６（ＳＴ）
            + "A_KEIHOUSBT_CD != " + KeihouSbtCdConstants.COMM_TROUBLE + " AND "    // 警報種別ＣＤ≠３（通信異常）
            + "A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.CHANGE_GROUND + " "       // 警報識別ＣＤ＝１（地気変化通知）
        + "FOR UPDATE NOWAIT ";

    /**
     * <p>[概 要] 対応履歴情報を取得するメソッドです。</p>
     * <p>[詳 細] 警報分析情報の監視装置ＩＤを監視装置Ｅｎの情報転送装置ＩＤとして検索します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/15 III-V1-4 変更</p>
     * @param conn DBConnection オブジェクト
     * @param ibo ビジネスオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public Collection select(DBConnection conn, IBusinessObject ibo)
            throws SQLException {

        PreparedStatement pstmt = null;
        ArrayList lst = new ArrayList();
        ResultSet rs = null;

        // リクエスト情報を取得
        CheckGroupHistoryUpdBO req = (CheckGroupHistoryUpdBO)ibo;

        try {
            pstmt = conn.prepareStatement(SEL_SQL_HISTORY);

            // SQLのパラメータ
            int index = 1;

            // 対応履歴Ｅｎの対応日時
            pstmt.setTimestamp(index++, new Timestamp(req.getDiHatuDt().getValue()));   // 日時（ＤＩ発生日時）
            pstmt.setInt(index++, Integer.parseInt(req.getAlarmBoundTime()));           // 警報括り付け時間（分）
            pstmt.setTimestamp(index++, new Timestamp(req.getDiHatuDt().getValue()));   // 日時（ＤＩ発生日時）
            pstmt.setString(index++, req.getSotiId().getValue());                       // 監視装置ＩＤ

            // 処理実行
            rs = pstmt.executeQuery();

            // 取得データをレスポンス情報に設定する。
            while (rs.next()) {
                Map rsMap = new HashMap();

                rsMap.put("A_TAIOU_RID", rs.getString("A_TAIOU_RID"));  // 対応履歴ＩＤ
                rsMap.put("A_SHINDAN_G", rs.getString("A_SHINDAN_G"));  // 診断グループ識別

                lst.add(rsMap);
            }

        } finally {
            //III-V1-4 対応 追加開始
            if(rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(req.getUserId(), e);
                }
            }
            //III-V1-4 対応 追加終了
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(req.getUserId(), e);
                }
            }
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
}

/*
 * $Log: CheckGroupHistoryUpdDAO.java,v $
 * Revision 1.2  2017/06/20 04:33:10  h-koike
 * III-V1-4 APポーティング：コーディング完了
 *
 */
