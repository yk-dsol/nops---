package jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.epccontactlist;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
//CWK2-0343PT 追加
//CW22-0171SI 削除行
//import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.epccontactlist.EPCContactListReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.epccontactlist.EPCContactListResBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 電力連絡先一覧表示警報情報取得永続化データアクセスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/03/31 CWK2-0343PT 対応。
 *            2007/03/15 CW22-0171SI 修正。
 *            2007/04/10 CW22-0289SI 修正。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝 初版
 * @author 2006/03/31 内海 淳 CWK2-0343PT 対応
 * @author 2006/04/26 辻本 雅章 CWK2-0193 SI4 バグ改修
 * @author 2007/03/15 寺下 真理子 CW22-0171SI 修正
 * @author 2007/04/10 寺下 真理子 CW22-0289SI 修正
 */
public class EPCContactListGetAlarmInfoDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EPCContactListGetAlarmInfoDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "電力連絡先一覧表示警報情報取得DAO";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
            "EPCContactListGetAlarmInfoDAO");

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(EPCContactListGetAlarmInfoDAO.class);

    /**
     * 対応基本IDが存在しない場合に、発生情報を検索する為のSQL文です。
     */
    private static final String SELECT_GEN = "SELECT "
            + HINT
            // CWK2-0193 SI4 修正開始
            + " KEIHOR.A_KEIHO_ID, "            // 警報ＩＤ
            // CWK2-0193 SI4 修正終了
            + " KEIHOR.A_SITEN_RID, "           // ブロック支店履歴ID
            + " KEIHOR.A_EIGYO_RID, "           // 県域支店履歴ID
            + " KEIHOR.A_SC_RID, "              // サービスセンタ履歴ＩＤ
            + " KEIHOR.A_BILL_RID, "            // ビル履歴ＩＤ
            + " KEIHOR.A_KSOUCHI_RID, "         // 監視装置履歴ＩＤ
            + " KEIHOR.A_SISNKAI_BK_RID, "      // 資産管理会社履歴ＩＤ（ビル）

            + " KEIHOR.A_BILL_ID, "             // ビルＩＤ
            + " KEIHOR.A_SOTI_ID, "             // 監視装置ＩＤ

            + " EIGYO.A_EIGYO_NM, "
            + " EIGYO.A_EIGYO_CD As A_EIGYO_CD_EX, "
            + " KEIHOR.A_EIGYO_CD, "

            + " SC.A_SC_NM, "
            + " SC.A_SC_CD As A_A_SC_CD_EX, "
            + " KEIHOR.A_SC_CD, "

            + " BILL.A_BILL_NM, "

            + " MASTER_BILLRANK.A_BLRANK_NM, "
            + " MASTER_BILLRANK.A_BLRANK_CD As A_BLRANK_CD_EX, "
            + " KEIHOR.A_BLRANK_CD, "

            + " KEIHOR.A_HE_HU_FLG, "           // 発生・復旧フラグ
            // CW22-0171SI 修正開始
            //+ " TO_CHAR(KEIHOR.A_KHAFU_DT,'YYYY/MM/DD HH24:MI') AS A_KHAFU_DT, " // 警報発生・復旧日時
            + " TO_CHAR(TEIDEN.A_SAI_TKEIHO_HAT_DT,'YYYY/MM/DD HH24:MI:SS') AS A_SAI_TKEIHO_HAT_DT, "
            + " TO_CHAR(TEIDEN.A_SAI_TKEIHO_FUK_DT,'YYYY/MM/DD HH24:MI:SS') AS A_SAI_TKEIHO_FUK_DT, "
            + " TEIDEN.A_SAI_TKEIHO_HAT_DT_SBT, "
            + " TEIDEN.A_SAI_TKEIHO_FUK_DT_SBT, "
            // CW22-0171SI 修正終了
            // CWK2-0343PT 追加開始
            + " KEIHOR.A_KEIHODT_SBT, "         // 警報日時識別
            // CWK2-0343PT 追加終了
            + " KEIHOR.A_GEN_ID, "              // 発生警報ＩＤ
            + " KEIHOR.A_RECV_ID, "             // 復旧警報ＩＤ
            + " KEIHOR.A_KEIHO_SIST_CD, "       // 警報識別詳細ＣＤ
            + " KEIHOR.A_KEIHOUSBT_CD "         // 警報種別ＣＤ

            + " FROM E_KEIHOR KEIHOR, E_KIKIBILL BILL, E_EIGYO EIGYO,  E_SC SC, " // 警報履歴
            + " (SELECT TO_NUMBER(A_CODE_PROP) As A_BLRANK_CD, A_CODE_PROP_NM As A_BLRANK_NM "
            + " FROM E_MULTIPURP_CODE WHERE A_MULTCODE_ID = '" + MultipurpCodeManager.BILL_RANK + "' "
            + " AND A_YUKO_FROM_DT <= SYSDATE  AND A_YUKO_END_DT > SYSDATE) MASTER_BILLRANK "
            // CW22-0171SI 追加行
            + " , E_BILTEIDEN_MNG TEIDEN "

            + " WHERE KEIHOR.A_KEIHO_ID = ? "
            + " AND EIGYO.A_EIGYO_CD(+) = KEIHOR.A_EIGYO_CD "
            + " AND EIGYO.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON
            + " AND SC.A_SC_CD(+) = KEIHOR.A_SC_CD "
            + " AND SC.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON
            //CW22-0289SI 修正開始
            //+ " AND BILL.A_BILL_ID = KEIHOR.A_BILL_ID "
            + " AND BILL.A_BILL_RID = KEIHOR.A_BILL_RID "
            //CW22-0289SI 修正終了
            // CW22-0171SI 追加開始
            //+ " AND KEIHOR.A_BLRANK_CD = MASTER_BILLRANK.A_BLRANK_CD(+)";
            + " AND KEIHOR.A_BLRANK_CD = MASTER_BILLRANK.A_BLRANK_CD(+)"
            + " AND KEIHOR.A_KEIHO_ID = TEIDEN.A_SYO_TKEIHO_HAT_ID(+)";
            // CW22-0171SI 追加終了

    /**
     * 対応基本IDが存在しない場合に、復旧情報を検索する為のSQL文です。
     */
    private static final String SELECT_REC = "SELECT "
            + HINT
            + " KEIHOR.A_HE_HU_FLG, "           // 発生・復旧フラグ
            + " TO_CHAR(KEIHOR.A_KHAFU_DT,'YYYY/MM/DD HH:MI') AS A_KHAFU_DT, " // 警報発生・復旧日時
            + " KEIHOR.A_KEIHODT_SBT "          // 警報日時識別
            + " FROM E_KEIHOR KEIHOR "          // 警報履歴
            + " WHERE KEIHOR.A_KEIHO_ID = ? ";

    /**
     * <p>[概 要] 検索処理を行うメソッドです。</p>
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
            MHH.debug("Start [" + FUNCTION_NAME + "] " + FUNCTION_NAME);
            MHH.debug("bo:" + bo);
        }

        PreparedStatement pstmt = null;
        ResultSet rsBase = null;
        ResultSetWrap rs = null;
        List lst = null;
        //CW22-0171SI 削除行
        //long huKeihoId = NullValueConstants.LONG_NULL;
        //CWK2-0343PT 追加
        // CW22-0171SI 削除行
        //int hehuFlg = NullValueConstants.INT_NULL;

        //リクエストを取得
        EPCContactListReqBO req = (EPCContactListReqBO) bo;

        try {
            //発生情報を取得します。
            pstmt = conn.prepareStatement(SELECT_GEN);
            pstmt.setLong(1, req.getKeihoId());

            //検索を実行
            rsBase = pstmt.executeQuery();
            rs = new ResultSetWrap(rsBase);
            Map record = new HashMap();

            //検索結果をBOに格納
            if (rs.next()) {

                lst = new ArrayList();
                //警報IDを取得します。
                // CWK2-0193 SI4 修正開始
                record.put(EPCContactListResBO.KEIHO_ID, rs.getString("A_KEIHO_ID"));
                // CWK2-0193 SI4 修正終了
                record.put(EPCContactListResBO.SITEN_RID, rs.getString("A_SITEN_RID"));
                record.put(EPCContactListResBO.EIGYO_RID, rs.getString("A_EIGYO_RID"));
                record.put(EPCContactListResBO.BILL_ID, rs.getString("A_BILL_ID"));
                record.put(EPCContactListResBO.BLRANK_CD, new Integer(rs.getIntNull("A_BLRANK_CD")));
                //CWK2-0343PT 修正開始
                //record.put(EPCContactListResBO.HATU_DT, rs.getString("A_KHAFU_DT"));
                //record.put(EPCContactListResBO.KEIHODT_SBT, new Integer(rs.getIntNull("A_KEIHODT_SBT")));

                // CW22-0171SI 修正開始
                //hehuFlg = rs.getIntNull("A_HE_HU_FLG");
                //if (hehuFlg == HeHuFlgConstants.GENERATING) {
                //    record.put(EPCContactListResBO.HATU_DT, rs.getString("A_KHAFU_DT"));
                //    record.put(EPCContactListResBO.KEIHODT_HA_SBT, new Integer(rs.getIntNull("A_KEIHODT_SBT")));
                //} else if (hehuFlg == HeHuFlgConstants.RESTORATION) {
                //    record.put(EPCContactListResBO.HUKU_DT, rs.getString("A_KHAFU_DT"));
                //    record.put(EPCContactListResBO.KEIHODT_FU_SBT, new Integer(rs.getIntNull("A_KEIHODT_SBT")));
                //}
                record.put(EPCContactListResBO.SAI_HAT_DAT, rs.getString("A_SAI_TKEIHO_HAT_DT"));
                record.put(EPCContactListResBO.SAI_HAT_DAT_SBT,
                        new Integer(rs.getIntNull("A_SAI_TKEIHO_HAT_DT_SBT")));
                record.put(EPCContactListResBO.SAI_FUK_DAT, rs.getString("A_SAI_TKEIHO_FUK_DT"));
                record.put(EPCContactListResBO.SAI_FUK_DAT_SBT,
                        new Integer(rs.getIntNull("A_SAI_TKEIHO_FUK_DT_SBT")));
                // CW22-0171SI 修正終了

                //CWK2-0343PT 修正終了
                record.put(EPCContactListResBO.SOTI_ID, rs.getString("A_SOTI_ID"));
                record.put(EPCContactListResBO.KEIHO_SIST_CD, new Integer(rs.getIntNull("A_KEIHO_SIST_CD")));
                record.put(EPCContactListResBO.KEIHOUSBT_CD, new Integer(rs.getIntNull("A_KEIHOUSBT_CD")));
                // 県域名称
                String wkStr = rs.getString("A_EIGYO_NM");
                if (wkStr == null) {
                    if (rs.getString("A_EIGYO_CD") != null && rs.getString("A_EIGYO_CD_EX") == null) {
                        wkStr = "？？？？？";
                    } else {
                        wkStr = "－";
                    }
                }
                record.put(EPCContactListResBO.EIGYO_NM, wkStr);

                // サービスセンタ名称
                wkStr = rs.getString("A_SC_NM");
                if (wkStr == null) {
                    if (rs.getString("A_SC_CD") != null && rs.getString("A_SC_CD_EX") == null) {
                        wkStr = "？？？？？？？？？？";
                    } else {
                        wkStr = "－";
                    }
                }
                record.put(EPCContactListResBO.SC_NM, wkStr);

                // ビル名称
                wkStr = rs.getString("A_BILL_NM");
                if (wkStr == null) {
                    wkStr = "－";
                }
                record.put(EPCContactListResBO.BILL_NM, wkStr);

                //CW22-0289SI 追加開始
                // ビルランク名称
                wkStr = rs.getString("A_BLRANK_NM");
                if (wkStr == null) {
                    if (rs.getString("A_BLRANK_CD") != null && rs.getString("A_BLRANK_CD_EX") == null) {
                        wkStr = "？";
                    } else {
                        wkStr = "";
                    }
                }
                record.put(EPCContactListResBO.BLRANK_NM, wkStr);
                //CW22-0289SI 追加終了

                // CW22-0171SI 修正開始
                //CWK2-0343PT 修正開始
                //huKeihoId = rs.getLongNull("A_RECV_ID");
                //if (hehuFlg == HeHuFlgConstants.GENERATING) {
                //    huKeihoId = rs.getLongNull("A_RECV_ID");
                //} else if (hehuFlg == HeHuFlgConstants.RESTORATION) {
                //    huKeihoId = rs.getLongNull("A_GEN_ID");
                //}
                //CWK2-0343PT 修正終了

                //if (MHH.isDebug()) {
                //    MHH.debug("復旧の警報ID = " + huKeihoId);
                //}

                //発生情報が取得できた場合、復旧日時を取得します。
                //if (huKeihoId != NullValueConstants.LONG_NULL) {
                //    //復旧日時を取得します。
                //    pstmt = conn.prepareStatement(SELECT_REC);
                //    pstmt.setLong(1, huKeihoId);

                //    //検索を実行
                //    rsBase = pstmt.executeQuery();
                //    rs = new ResultSetWrap(rsBase);

                //    //検索結果をBOに格納
                //    if (rs.next()) {
                //        //CWK2-0343PT 修正開始
                //        //record.put(EPCContactListResBO.HUKU_DT, rs.getString("A_KHAFU_DT"));
                //        hehuFlg = rs.getIntNull("A_HE_HU_FLG");
                //        if (hehuFlg == HeHuFlgConstants.GENERATING) {
                //            record.put(EPCContactListResBO.HATU_DT, rs.getString("A_KHAFU_DT"));
                //            record.put(EPCContactListResBO.KEIHODT_HA_SBT, new Integer(rs.getIntNull("A_KEIHODT_SBT")));
                //        } else if (hehuFlg == HeHuFlgConstants.RESTORATION) {
                //            record.put(EPCContactListResBO.HUKU_DT, rs.getString("A_KHAFU_DT"));
                //            record.put(EPCContactListResBO.KEIHODT_FU_SBT, new Integer(rs.getIntNull("A_KEIHODT_SBT")));
                //        }
                //        //CWK2-0343PT 修正終了
                //    }
                //    // 返却値に設定します。
                //    lst.add(record);
                //} else {
                //    // 返却値に設定します。
                //    lst.add(record);
                //}
                lst.add(record);
                // CW22-0171SI 修正終了
            }

        } catch (SQLException e) {
            throw (e);
        } finally {
            if (rs != null) {
                try {
                    rsBase.close();
                } catch (SQLException e) {
                    writeWarningLog(req.getUserId(), e);
                }
            }
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(req.getUserId(), e);
                }
            }
            if (MHH.isDebug()) {
                MHH.debug("result:" + lst);
                MHH.debug("End [" + FUNCTION_NAME + "] " + FUNCTION_NAME);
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
 * $Log: EPCContactListGetAlarmInfoDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */