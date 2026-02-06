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
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.SupportRenrakuKbnCdConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.epccontactlist.EPCContactListReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.epccontactlist.EPCContactListResBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 電力連絡先一覧表示連絡先情報取得永続化データアクセスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/11 CWK2-0118PT 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝
 */
public class EPCContactListGetContactInfoDAO
        implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EPCContactListGetContactInfoDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "電力連絡先一覧表示連絡先情報取得永続化DAO";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(
            EPCContactListGetContactInfoDAO.class);

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("INDEX(F) INDEX(D)",
            "EPCContactListGetContactInfoDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL = "SELECT "
            + HINT
            + " "
            + "A.A_TAIOU_ID,A.A_BILL_ID,A.A_KEIHO_ID,A.A_BILL_TA_NM, "
            + "A.A_REN_DEN_CD,"
            + "A.A_KEIZOKU_FLG,A.A_HATU_DT,A.A_HUKU_DT, "
            + "C.A_REN_HAISN_ID,"
            + "C.A_RENRAKU_ID, "
            + "D.A_REN_HAISN_S_ID, "

            + "D.A_RENRAKU_COMP_NM, "
            + "D.A_RENRAKU_BUMN_NM, "
            + "D.A_RENRAKU_AITE_NM, "

            + "D.A_TAIOU_COMP_NM, "
            + "D.A_TAIOU_BUMN_NM, "
            + "D.A_TAIOUMOTO_NM, "

            + "D.A_JIKKOU_NM, "
            + "D.A_RENRAKU_DT, "
            + "D.A_REN_HAISN_SBT,"

            + "A.A_TIDEN_GEIN_CD,"
            + "E.A_TIDEN_GEIN_CD As A_TIDEN_GEIN_CD_EX,"
            + "E.A_TIDEN_GEIN,"

            + "F.A_BILL_NM,F.A_BLRANK_CD,"
            + "G.A_BLRANK_CD As A_BLRANK_CD_EX, "
            + "G.A_BLRANK_NM, "

            + "D.A_RENRAKU_KEKA, "
            + "H.A_RENRAKU_KEKA As A_RENRAKU_KEKA_EX, "
            + "H.A_RENRAKU_KEKA_NM, "

            + "D.A_NG_YOUIN, "

            + "D.A_SOSHIN_CD, "
            + "V.A_SOSHIN_CD As A_SOSHIN_CD_EX, "
            + "V.A_SOSHIN_NM, "

            + "D.A_AUTO_KBN_CD, "
            + "W.A_AUTO_KBN_CD As A_AUTO_KBN_CD_EX, "
            + "W.A_AUTO_KBN_NM, "

            + "D.A_RENRAKU_NAIYO "
            + "FROM E_TAIOU A,E_REN_HAISN C,E_REN_HAISN_S D,E_TIDEN_GAIN E,E_KIKIBILL F, "
            + "(SELECT TO_NUMBER(A_CODE_PROP) As A_BLRANK_CD, A_CODE_PROP_NM As A_BLRANK_NM "
            + " FROM E_MULTIPURP_CODE WHERE A_MULTCODE_ID = '" + MultipurpCodeManager.BILL_RANK + "' "
            + " AND A_YUKO_FROM_DT <= SYSDATE  AND A_YUKO_END_DT > SYSDATE) G, "
            + "(SELECT TO_NUMBER(A_CODE_PROP) As A_RENRAKU_KEKA, A_CODE_PROP_NM As A_RENRAKU_KEKA_NM "
            + " FROM E_MULTIPURP_CODE WHERE A_MULTCODE_ID = '" + MultipurpCodeManager.CONTACT_RESULT + "' "
            + " AND A_YUKO_FROM_DT <= SYSDATE  AND A_YUKO_END_DT > SYSDATE) H, "
            + "(SELECT TO_NUMBER(A_CODE_PROP) As A_SOSHIN_CD, A_CODE_PROP_NM As A_SOSHIN_NM "
            + " FROM E_MULTIPURP_CODE WHERE A_MULTCODE_ID = '" + MultipurpCodeManager.SEND_MEANS + "' "
            + " AND A_YUKO_FROM_DT <= SYSDATE  AND A_YUKO_END_DT > SYSDATE) V, "
            + "(SELECT TO_NUMBER(A_CODE_PROP) As A_AUTO_KBN_CD, A_CODE_PROP_NM As A_AUTO_KBN_NM "
            + " FROM E_MULTIPURP_CODE WHERE A_MULTCODE_ID = '" + MultipurpCodeManager.MOVEMENT_DIV + "' "
            + " AND A_YUKO_FROM_DT <= SYSDATE  AND A_YUKO_END_DT > SYSDATE) W "
            + "WHERE A.A_BILL_ID IS NOT NULL "
            + "AND A.A_BILL_RID IS NOT NULL "
            + "AND A.A_TAIOU_ID = C.A_TAIOU_ID(+) "
            + "AND NVL(C.A_RENRAKU_KBN,-1) = " + SupportRenrakuKbnCdConstants.EPC
            + " "

            + "AND NVL(C.A_REN_HAISN_ID,-1) = NVL(D.A_REN_HAISN_ID,-1) "
            + "AND NVL(D.A_REN_HAISN_SBT,-1) = ? " + " "
            + "AND NVL(A.A_TIDEN_GEIN_CD,-1) = E.A_TIDEN_GEIN_CD(+) "
            + "AND A.A_BILL_RID = F.A_BILL_RID "
            + "AND F.A_BLRANK_CD = G.A_BLRANK_CD(+) "
            + "AND NVL(D.A_RENRAKU_KEKA,-1) = H.A_RENRAKU_KEKA(+) "
            + "AND NVL(D.A_SOSHIN_CD,-1) = V.A_SOSHIN_CD(+) "
            + "AND NVL(D.A_AUTO_KBN_CD,-1) = W.A_AUTO_KBN_CD(+) ";

    /**
     * <p>[概 要] 検索処理を行うメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public Collection select(DBConnection conn, IBusinessObject bo) throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("Start [" + FUNCTION_NAME + "] " + FUNCTION_NAME);
            MHH.debug("bo:" + bo);
        }

        PreparedStatement pstmt = null;
        ResultSet rsBase = null;
        ResultSetWrap rs = null;
        List lst = new ArrayList();

        //リクエストを取得
        if (bo == null) {
            return null;
        }
        EPCContactListReqBO req = (EPCContactListReqBO) bo;

        try {
            //SQLを実行します。
            StringBuffer sql = new StringBuffer(SELECT_SQL);

            List contactList = req.getContactList();

            // 検索条件を追加します。
            if (contactList != null && contactList.size() > 0) {
                sql.append("AND ((A.A_BILL_ID, C.A_RENRAKU_ID) IN  (");
                for (int i = 0; i < contactList.size(); i++) {
                    List srchInfo = (List) contactList.get(i);
                    if (i != 0 && i % 249 != 0) {
                        sql.append(", ");
                    }
                    // ビルIDを検索条件に追加します。
                    sql.append("('")
                            .append((String) srchInfo.get(0))
                            .append("', '");
                    // 連絡先IDを検索条件に追加します。
                    sql.append((String) srchInfo.get(1)).append("') ");
                    //249個以上の場合、orで繋ぐ
                    if (i != 0 && i % 248 == 0 && i != (contactList.size() - 1)) {
                        sql.append(") OR (A.A_BILL_ID, C.A_RENRAKU_ID) IN  (");
                    }
                }
                sql.append(")) ");
            }

            sql.append("ORDER BY A.A_BILL_ID,A.A_HATU_DT DESC,D.A_RENRAKU_DT DESC, D.A_REC_TIMESTAMP DESC ");

            pstmt = conn.prepareStatement(sql.toString());
            pstmt.setLong(1, req.getKeihoSibtCd());

            // 検索を実行
            rsBase = pstmt.executeQuery();
            rs = new ResultSetWrap(rsBase);

            String taiouId = null;
            String renrakuId = null;
            //検索結果をBOに格納
            while (rs.next()) {

                if (rs.getString("A_TAIOU_ID").equals(taiouId)
                        && rs.getString("A_RENRAKU_ID").equals(renrakuId)) {
                    continue;
                }

                taiouId = rs.getString("A_TAIOU_ID");
                renrakuId = rs.getString("A_RENRAKU_ID");
                Map record = new HashMap();
                // ビルID
                record.put(EPCContactListResBO.BILL_ID, rs.getString("A_BILL_ID"));

                // 対応基本ID
                record.put(EPCContactListResBO.TAIOU_ID, rs.getString("A_TAIOU_ID"));

                // 警報識別CD
                record.put(EPCContactListResBO.REN_HAISN_SBT, new Integer(rs.getIntNull("A_REN_HAISN_SBT")));

                // 連絡先ID
                record.put(EPCContactListResBO.RENRAKU_KEY, rs.getString("A_RENRAKU_ID"));

                // 連絡日時
                record.put(EPCContactListResBO.RENRAKU_DT, rs.getTimestamp("A_RENRAKU_DT"));

                // 連絡先会社
                String wkStr = rs.getString("A_RENRAKU_COMP_NM") == null ? "－" : rs.getString("A_RENRAKU_COMP_NM");
                record.put(EPCContactListResBO.RENRAKU_COMP_NM, wkStr);

                // 連絡先部署
                wkStr = rs.getString("A_RENRAKU_BUMN_NM") == null ? "－" : rs.getString("A_RENRAKU_BUMN_NM");
                record.put(EPCContactListResBO.RENRAKU_BUMN_NM, wkStr);

                // 連絡先相手名称
                wkStr = rs.getString("A_RENRAKU_AITE_NM") == null ? "－" : rs.getString("A_RENRAKU_AITE_NM");
                record.put(EPCContactListResBO.RENRAKU_AITE_NM, wkStr);

                // 対応元会社
                wkStr = rs.getString("A_TAIOU_COMP_NM") == null ? "－" : rs.getString("A_TAIOU_COMP_NM");
                record.put(EPCContactListResBO.TAIOU_COMP_NM, wkStr);

                // 対応元部署
                wkStr = rs.getString("A_TAIOU_BUMN_NM") == null ? "－" : rs.getString("A_TAIOU_BUMN_NM");
                record.put(EPCContactListResBO.TAIOU_BUMN_NM, wkStr);

                // 対応元担当者
                wkStr = rs.getString("A_TAIOUMOTO_NM") == null ? "－" : rs.getString("A_TAIOUMOTO_NM");
                record.put(EPCContactListResBO.TAIOUMOTO_NM, wkStr);

                // 連絡内容
                wkStr = rs.getString("A_RENRAKU_NAIYO") == null ? "－" : rs.getString("A_RENRAKU_NAIYO");
                record.put(EPCContactListResBO.RENRAKU_NAIYO, wkStr);

                // 連絡結果
                record.put(EPCContactListResBO.RENRAKU_KEKA, new Integer(rs.getIntNull("A_RENRAKU_KEKA")));

                // 連絡結果名称
                wkStr = rs.getString("A_RENRAKU_KEKA_NM");
                if (wkStr == null) {
                    if (rs.getString("A_RENRAKU_KEKA") != null && rs.getString("A_RENRAKU_KEKA_EX") == null) {
                        wkStr = "？";
                    } else {
                        wkStr = "－";
                    }
                }
                record.put(EPCContactListResBO.RENRAKU_KEKA_NM, wkStr);

                // 配信手段CD
                record.put(EPCContactListResBO.SOSHIN_CD, new Integer(rs.getIntNull("A_SOSHIN_CD")));

                // 配信手段名称
                wkStr = rs.getString("A_SOSHIN_NM");
                if (wkStr == null) {
                    if (rs.getString("A_SOSHIN_CD") != null && rs.getString("A_SOSHIN_CD_EX") == null) {
                        wkStr = "？？？";
                    } else {
                        wkStr = "－";
                    }
                }
                record.put(EPCContactListResBO.SOSHIN_NM, wkStr);

                // NG要因名称
                record.put(EPCContactListResBO.NG_YOUIN_NM, rs.getString("A_NG_YOUIN"));

                // 自動手動区分
                record.put(EPCContactListResBO.AUTO_KBN_CD, new Integer(rs.getIntNull("A_AUTO_KBN_CD")));

                // 自動手動区分名称
                wkStr = rs.getString("A_AUTO_KBN_NM");
                if (wkStr == null) {
                    if (rs.getString("AUTO_KBN_CD") != null && rs.getString("AUTO_KBN_CD_EX") == null) {
                        wkStr = "？？";
                    } else {
                        wkStr = "－";
                    }
                }
                record.put(EPCContactListResBO.AUTO_KBN_NM, wkStr);

                // 停電原因CD
                record.put(EPCContactListResBO.TIDEN_GEIN_CD, new Integer(rs.getIntNull("A_TIDEN_GEIN_CD")));

                // 停電原因名称
                wkStr = rs.getString("A_TIDEN_GEIN");
                if (wkStr == null) {
                    if (rs.getString("A_TIDEN_GEIN_CD") != null && rs.getString("A_TIDEN_GEIN_CD_EX") == null) {
                        wkStr = "？？？？？？？？？？";
                    } else {
                        wkStr = "－";
                    }
                }
                record.put(EPCContactListResBO.TIDEN_GEIN, wkStr);

                //リストに検索結果を1件追加します。
                lst.add(record);
            }
        } catch (SQLException e) {
            writeWarningLog(req.getUserId(), e);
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
 * $Log: EPCContactListGetContactInfoDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */