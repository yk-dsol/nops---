package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.regintmeasinfo;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IUpdateDataAccessObject;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 要求ＩＤ更新永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/01/18 CWK2-0385PT 対応。
 *            2017/06/15 III-V1-4 対応。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 長野 初美
 * @author 2017/06/15 小池 弘幸 III-V1-4 変更
 */
final class ReqIdUpdDAO implements IUpdateDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ReqIdUpdDAO.java,v 1.2 2017/06/20 04:33:10 h-koike Exp $";

    /**
     * SELECT のヒント句です。
     */
    private static final String HINT_LOCK = DBUtil.createSelHint("", "ReqIdUpdDAO");

    /**
     * UPDATE のヒント句です。
     */
    private static final String HINT = DBUtil.createUpdHint("", "ReqIdUpdDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH =
                        MessageHandlerUtil.getMessageHandlingHelper(ReqIdUpdDAO.class);

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "要求 ID 更新";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ログに出力するユーザ ID です。
     */
    private String userId;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId  ユーザ ID
     */
    public ReqIdUpdDAO(String newUserId) {
        userId = newUserId;
    }
    /**
     * <p>[概 要] 要求管理テーブルの要求 ID を更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/15 III-V1-4 変更</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 更新件数
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public int update(DBConnection conn, IBusinessObject bo) throws SQLException {

        // 更新条件取得
        ReqIdUpdBO paramBO = (ReqIdUpdBO) bo;
        // 情報転送装置数を取得
        int reqCnt = paramBO.getXferId().size();

        // SQL の作成(Select)
        StringBuffer sqls = new StringBuffer();
        sqls.append("SELECT ");
        sqls.append(HINT_LOCK);
        sqls.append("R.A_XFER_ID");             // 情報転送装置 ID
        sqls.append(" FROM");
        sqls.append(" E_REQUEST R");            // 要求管理
        sqls.append(" WHERE");
        sqls.append(" R.A_XFER_ID IN ( ?");     // 情報転送装置 ID
        for (int i = 2; i <= reqCnt; i++) {
            sqls.append(" , ?");
        }
        sqls.append(" )");
        sqls.append(" AND");
        sqls.append(" R.A_YOUKYU_SBT = ?");     // 要求種別 CD 「定間隔計測」
        sqls.append(" AND");
        sqls.append(" R.A_YOUKYU_ID IS NULL");  // 要求 ID 「未設定」
        sqls.append(" FOR UPDATE");             // ロック処理

        PreparedStatement pstmt1 = null;
        PreparedStatement pstmt2 = null;
        ResultSet rs = null;

        try {
            //
            // データを抽出(該当レコードがあるかどうか確認)
            //

            // カーソルのタイプを「移動可能」、「読み出し」に指定してprepareStatementを生成
            pstmt1 = conn.prepareStatement(sqls.toString(),
                                            ResultSet.TYPE_SCROLL_INSENSITIVE,
                                            ResultSet.CONCUR_READ_ONLY);
            // パラメータを設定
            String xferId;
            int paramNum = 1;
            for (int i = 0; i < reqCnt; i++) {
                xferId = (String) paramBO.getXferId().get(i);
                pstmt1.setString(paramNum++, xferId);
            }
            int youkyuSbt = paramBO.getYoukyuSbt();
            pstmt1.setInt(paramNum++, youkyuSbt);

            // SQL の実行
            rs = pstmt1.executeQuery();

            // 該当データ件数を取得
            int updCnt = 0;
            if (rs.last()) {
                updCnt = rs.getRow();
                rs.beforeFirst();
            } else {
                return updCnt;
            }

            // SQL の作成(Update)
            StringBuffer sql = new StringBuffer();
            sql.append("UPDATE ");
            sql.append(HINT);
            sql.append(" E_REQUEST R");             // 要求管理
            sql.append(" SET");
            sql.append(" R.A_YOUKYU_ID = ?");       // 要求 ID に採番した要求 ID を設定
            sql.append(", R.A_REC_UPDATE_ID = ?");  // レコード更新者を設定
            sql.append(", R.A_REC_TIMESTAMP = SYSDATE"); // レコード更新日時を設定
            sql.append(" WHERE");
            sql.append(" R.A_XFER_ID IN ( ?");      // 情報転送装置 ID
            for (int i = 2; i <= updCnt; i++) {
                sql.append(" , ?");
            }
            sql.append(" )");
            sql.append(" AND");
            sql.append(" R.A_YOUKYU_SBT = ?");     // 要求種別 CD 「定間隔計測」
            sql.append(" AND");
            sql.append(" R.A_YOUKYU_ID IS NULL");   // 要求 ID 「未設定」

            //
            // データを更新
            //
            paramNum = 3;
            String recUpdateId = paramBO.getRecUpdateId();
            long youkyuId = paramBO.getYoukyuId();
            while (rs.next()) {

                if (rs.isFirst()) {
                    pstmt2 = conn.prepareStatement(sql.toString());
                    // パラメータを設定
                    if (youkyuId == NullValueConstants.LONG_NULL) {

                        // 要求 ID がない場合
                        youkyuId = OracleSequenceGenerator.nextLongValue(conn,
                        "A_YOUKYU_ID_SEQ");     // 要求 ID をシーケンスから取得
                    }
                    pstmt2.setLong(1, youkyuId);
                    pstmt2.setString(2, recUpdateId);

                    // 要求 ID を返す
                    paramBO.setYoukyuId(youkyuId);
                }

                xferId = rs.getString("A_XFER_ID");
                pstmt2.setString(paramNum++, xferId);
            }

            // SQL の実行
            if (updCnt > 0) {
                pstmt2.setInt(paramNum++, youkyuSbt);
                pstmt2.executeUpdate();
            }

            return updCnt;
        } finally {
            //III-V1-4 対応 追加開始
            if(rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
            //III-V1-4 対応 追加終了
            if (pstmt1 != null) {
                try {

                    pstmt1.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
            if (pstmt2 != null) {
                try {

                    pstmt2.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
        }
    }


    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e 警告ログの出力原因となった例外
     */
    private void writeWarningLog(Exception e) {

        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(userId);
        logHelper.setMessageId(RELEASE_ERROR);
        logHelper.setException(e);
        logHelper.writeLog();
    }
}

/*
 * $Log: ReqIdUpdDAO.java,v $
 * Revision 1.2  2017/06/20 04:33:10  h-koike
 * III-V1-4 APポーティング：コーディング完了
 *
 */
