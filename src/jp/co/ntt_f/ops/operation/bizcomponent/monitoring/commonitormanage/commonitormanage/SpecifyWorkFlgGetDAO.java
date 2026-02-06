package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.commonitormanage.commonitormanage;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.message.cs.monitoring.commonitormanage.commonitormanage.SpecifyWorkFlgGetReqListBO;
import jp.co.ntt_f.ops.message.cs.monitoring.commonitormanage.commonitormanage.SpecifyWorkFlgGetRsltListBO;

/**
 * <p>[概 要] ビル情報の特定作業中フラグ取得永続化クラスです。</p>
 * <p>[詳 細] ビルEnの特定作業中フラグ取得に利用します。</p>
 * <p>[備 考] このクラスにてデータベースアクセスを行います。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 久保 崇
 */
public class SpecifyWorkFlgGetDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SpecifyWorkFlgGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ビル情報の特定作業中フラグ取得処理";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "SpecifyWorkFlgGetDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
        "SELECT"
            + HINT
            + " RTRIM(A_BILL_ID)"     // ビルＩＤ
            + " ,A_EIGYO_CD"          // 県域支店ＣＤ
            + " ,A_SC_CD"             // サービスセンタＣＤ
            + " ,A_BILL_NM"           // ビル名称
            + " ,A_TOKUTEI_ON_FLG"    // 特定作業中フラグ
            + " FROM"
            + "     E_KIKIBILL"
            + " WHERE"
            + "     A_BILL_ID = ?"
            + "     AND"
            + "     A_SITEN_CD = ?"
            + "     AND"
            + "     A_EIGYO_CD = ?"
            + "     AND"
            + "     A_SC_CD = ?"
            + "     AND"
            + "     A_GENYOU_FLG = 1";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SpecifyWorkFlgGetDAO.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SpecifyWorkFlgGetDAO() {
    }

    /**
     * <p>[概 要] 検索処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクション
     * @param bo ビジネスオブジェクト
     * @return 検索結果
     * @throws SQLException SQL異常
     */
    public Collection select(DBConnection conn, IBusinessObject bo) throws SQLException {

        // 引継ぎ検索条件
        SpecifyWorkFlgGetReqListBO specifyReqBO = (SpecifyWorkFlgGetReqListBO) bo;
        String billID = specifyReqBO.getBillID();    // ビルＩＤ
        int sitenCD = specifyReqBO.getSitenCD();     // ブロック支店ＣＤ
        int eigyoCD = specifyReqBO.getEigyoCD();     // 県域支店ＣＤ
        int scCD = specifyReqBO.getScCD();           // サービスセンタＣＤ

        PreparedStatement pstmt = null;
        ResultSet rs = null;

        // 結果格納用Collection
        List list = new ArrayList();

        // 結果格納用BO
        SpecifyWorkFlgGetRsltListBO specifyRsltBO = new SpecifyWorkFlgGetRsltListBO();

        try {

            // SQLのプリコンパイル
            pstmt = conn.prepareStatement(SELECT_SQL);

            // SQLのパラメータ設定
            pstmt.setString(1, billID);
            pstmt.setInt(2, sitenCD);
            pstmt.setInt(3, eigyoCD);
            pstmt.setInt(4, scCD);
            if (MHH.isDebug()) {
                MHH.debug("KEY1:" + billID);
                MHH.debug("KEY2:" + sitenCD);
                MHH.debug("KEY3:" + eigyoCD);
                MHH.debug("KEY4:" + scCD);
            }

            // 処理実行
            rs = pstmt.executeQuery();

            // 検索結果より取得した特定作業中フラグがリクエストの特定作業中フラグと
            // 異なっている場合にのみ値を格納。
            if (rs.next()
                    && (specifyReqBO.getTokuteiOnFlg() != rs.getInt(5))) {
                specifyRsltBO.setBillID(rs.getString(1));        // ビルＩＤ
                specifyRsltBO.setEigyoCD(rs.getInt(2));          // 県域支店ＣＤ
                specifyRsltBO.setScCD(rs.getInt(3));             // サービスセンタＣＤ
                specifyRsltBO.setBillNM(rs.getString(4));        // ビル名称
                specifyRsltBO.setTokuteiOnFlg(rs.getInt(5));     // 特定作業中フラグ
            }

            // 結果格納用CollectionにＤＢ検索オブジェクトを格納
            list.add(specifyRsltBO);
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(specifyReqBO.getBillID(), e);
                    if (MHH.isDebug()) {
                        MHH.debug("SQL_EX: " + e.toString());
                    }
                }
            }
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(specifyReqBO.getBillID(), e);
                    if (MHH.isDebug()) {
                        MHH.debug("SQL_EX: " + e.toString());
                    }
                }
            }
        }
        return list;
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
 * $Log: SpecifyWorkFlgGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */