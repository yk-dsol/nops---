package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.regintmeasinfo;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IInsertDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 定間隔計測要求管理登録永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長野 初美
 */
final class RegIntMeasReqManageEntryDAO implements IInsertDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasReqManageEntryDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "RegIntMeasReqManageEntryDAO";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(RegIntMeasReqManageEntryDAO.class);

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "定間隔計測要求管理登録";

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
    public RegIntMeasReqManageEntryDAO(String newUserId) {
        userId = newUserId;
    }
    /**
     * <p>[概 要] 追加された情報転送装置の要求管理情報を要求管理テーブルに登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 更新件数
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public int insert(DBConnection conn, IBusinessObject bo) throws SQLException {

        RegIntMeasReqManageEntryBO rec = (RegIntMeasReqManageEntryBO) bo;


        // SQL の作成
        StringBuffer sql = new StringBuffer();
        sql.append("INSERT ");
        sql.append(DBUtil.createInsHint("", PG_NAME));
        sql.append("INTO ");
        sql.append(" E_REQUEST");             // 要求管理
        sql.append(" (");
        sql.append(" A_YOUKYUK_ID");
        sql.append(", A_YOKYUP_ID");
        sql.append(", A_BILL_ID");
        sql.append(", A_TERM_ID");
        sql.append(", A_GAMEN_ID");
        sql.append(", A_SESSION_ID");
        sql.append(", A_IP_ADDRESS");
        sql.append(", A_HWEB_FLG");
        sql.append(", A_JYOTAISBT_FLG");
        sql.append(", A_YOUKYU_SBT");
        sql.append(", A_TEIKAN_KID");
        sql.append(", A_YOUKYU_ID");
        sql.append(", A_USER_ID");
        sql.append(", A_XFER_ID");
        sql.append(", A_SOTI_ID");
        sql.append(", A_REC_TIMESTAMP");
        sql.append(", A_REC_UPDATE_ID");
        sql.append(" )");
        sql.append(" SELECT");
        sql.append(" A_YOUKYUK_ID_SEQ.NEXTVAL");
        sql.append(", R.A_YOKYUP_ID");
        sql.append(", R.A_BILL_ID");
        sql.append(", R.A_TERM_ID");
        sql.append(", R.A_GAMEN_ID");
        sql.append(", R.A_SESSION_ID");
        sql.append(", R.A_IP_ADDRESS");
        sql.append(", R.A_HWEB_FLG");
        sql.append(", R.A_JYOTAISBT_FLG");
        sql.append(", R.A_YOUKYU_SBT");
        sql.append(", A_TEIKAN_KID_SEQ.NEXTVAL");
        sql.append(", R.A_YOUKYU_ID");
        sql.append(", R.A_USER_ID");
        sql.append(", ?");                   // パラメータ1：追加された情報転送装置 ID
        sql.append(", R.A_SOTI_ID");
        sql.append(", SYSDATE");
        sql.append(", ?");                   // パラメータ2：レコード更新者
        sql.append(" FROM");
        sql.append(" E_REQUEST R");
        sql.append(" WHERE");
        sql.append(" R.A_XFER_ID = ?");      // パラメータ3：変更がない情報転送装置 ID
        sql.append(" AND");
        sql.append(" R.A_YOUKYU_SBT = ?");   // パラメータ4：要求種別 CD 「定間隔計測」

        PreparedStatement pstmt = null;
        int count = 0;

        try {

            pstmt = conn.prepareStatement(sql.toString());
            // パラメータを設定
            for (int i = 0; i < rec.getAddXferId().size(); i++) {
                pstmt.setString(2, rec.getRecUpdateId());
                pstmt.setString(3, rec.getXferId());
                pstmt.setInt(4, rec.getYoukyuSbt());
                pstmt.setString(1, (String) rec.getAddXferId().get(i));
                // SQL の実行
                count = 0;
                count = pstmt.executeUpdate();
            }

            return count;
        } finally {
            if (pstmt != null) {
                try {
                    pstmt.close();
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
 * $Log: RegIntMeasReqManageEntryDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
