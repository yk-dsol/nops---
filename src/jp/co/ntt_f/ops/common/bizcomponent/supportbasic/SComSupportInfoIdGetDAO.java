package jp.co.ntt_f.ops.common.bizcomponent.supportbasic;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
//v2_2-23削除行
//import jp.co.ntt_f.ops.common.constants.TaiouJyoutaiCdConstants;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportInfoReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportInfoSearchBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 対応基本ID検索のDAOクラスです。</p>
 * <p>[詳 細] 指定ビル又は設備の最新対応基本IDを検索します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/4/20  CWK2-0053 SI4 対応。</p>
 * <p>[履 歴] 2007/02/02 v2_2-23 変更</p>
 * <p>[履 歴] 2007/03/01 CW22-7019SI 対応</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 宋 万発
 * @author 2006/4/20 山中 泉 CWK2-0053 SI4 バグ修正
 * @author 2007/02/02 小西仁志 v2_2-23変更
 * @author 2007/03/01 小西仁志 CW22-7019SI 対応
 */
public class SComSupportInfoIdGetDAO
        implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComSupportInfoIdGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "対応基本ID検索DAO";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "SComSupportInfoIdGetDAO";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.
            getMessageHandlingHelper(SComSupportInfoIdGetDAO.class);

    /**
     * ヒント句です。
     */
    //CW22-7019SI修正開始
    //private static final String HINT = DBUtil.createSelHint("",
    //        "SComSupportInfoIdGetDAO");
    private static final String HINT = DBUtil.createSelHint("INDEX(E_TAIOU E_TAIOU_N6)",
            "SComSupportInfoIdGetDAO");
    //CW22-7019SI修正終了

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL = "SELECT " + HINT + "A_TAIOU_ID "
            + "FROM E_TAIOU "
            //v2_2-23変更開始
            //+ "WHERE "
            //+ "A_TAIOU_JYOUTAI <> " + TaiouJyoutaiCdConstants.FIN + " ";
            + "WHERE ";
            //v2_2-23変更終了

    /**
     * <p>[概 要] 検索処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public Collection select(DBConnection conn, IBusinessObject bo) throws SQLException {
        if (MHH.isDebug()) {
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
            MHH.debug("bo:" + bo);
        }

        PreparedStatement pstmt = null;
        ResultSet rs = null;
        List result = null;

        try {
            SupportInfoReqBO reqBO = (SupportInfoReqBO) bo;
            SupportInfoSearchBO req = reqBO.getSearchBO();
            //v2_2-23削除開始
            // 対応基本ＩＤを取得
            //long[] taiouIdList = reqBO.getTaiouIdList();
            //long taiouId = NullValueConstants.LONG_NULL;
            //if (taiouIdList != null && taiouIdList.length > 0) {
            //    taiouId = taiouIdList[0];
            //}
            //v2_2-23削除終了

            String sql = SELECT_SQL;
            //v2_2-23変更開始
            //int sitenCd = req.getSitenCd();
            //int eigyoCd = req.getEigyoCd();
            //int scCd = req.getScCd();
            //String billId = req.getBillId();
            //String sotiId = req.getSotiId();
            // CWK2-0053 SI4 追加開始
            // 管理単位ＣＤを取得する
            //int mngunitCd = reqBO.getMngunitCd();
            // CWK2-0053 SI4 追加終了
            //if (taiouId != NullValueConstants.LONG_NULL) {
            //    sql = sql + "AND A_TAIOU_ID = " + taiouId + " ";
            //}
            //
            //if (sitenCd != NullValueConstants.INT_NULL) {
            //    sql = sql + "AND A_SITEN_CD = " + sitenCd + " ";
            //}
            //
            //if (eigyoCd != NullValueConstants.INT_NULL) {
            //    sql = sql + "AND A_EIGYO_CD = " + eigyoCd + " ";
            //}
            //
            //if (scCd != NullValueConstants.INT_NULL) {
            //    sql = sql + "AND A_SC_CD = " + scCd + " ";
            //}
            //
            //if (billId != null && billId.trim().length() > 0) {
            //    sql = sql + "AND A_BILL_ID = '" + billId + "' ";
            //}
            //
            //if (sotiId != null && sotiId.trim().length() > 0) {
            //    sql = sql + "AND A_SOTI_ID = '" + sotiId + "' ";
            //}
            //
            // CWK2-0053 SI4 追加開始
            //if (mngunitCd != NullValueConstants.INT_NULL) {
            //    sql = sql + " AND A_MNGUNIT_CD = " + mngunitCd + " ";
            //}
            // CWK2-0053 SI4 追加終了
            long keihoId = req.getKeihoId();
            //CW22-7019SI修正行
            sql = sql + " A_KEIHO_ID = " + keihoId + " ";
            //v2_2-23変更終了
            if (sql.equals(SELECT_SQL)) {
                return result;
            }

            sql = sql + "ORDER BY A_TAIOU_HAKKOU_MDT DESC ";

            pstmt = conn.prepareStatement(sql);

            rs = pstmt.executeQuery();
            result = new ArrayList();
            if (rs.next()) {
                result.add(new Long(rs.getLong("A_TAIOU_ID")));
            }
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(e.toString(), e);
                }
            }
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(e.toString(), e);
                }
            }
            if (MHH.isDebug()) {
                MHH.debug("result:" + result);
                MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
            }
        }

        return result;
    }

    /**
     * <p>[概 要] 検索結果を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param req ビジネスオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public long getTaiouId(DBConnection conn, SupportInfoReqBO req) throws SQLException {
        long[] taiouIdList = req.getTaiouIdList();
        long taiouId = NullValueConstants.LONG_NULL;

        if (taiouIdList == null || taiouIdList.length <= 0
                || taiouIdList[0] == NullValueConstants.LONG_NULL) {
            Collection list = select(conn, req);
            if (list != null) {
                for (Iterator it = list.iterator(); it.hasNext();) {
                    Long val = (Long) it.next();
                    if (val != null) {
                        taiouId = val.longValue();
                    }
                    break;
                }
            }
        } else {
            taiouId = taiouIdList[0];
        }
        return taiouId;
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
 * $Log: SComSupportInfoIdGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */