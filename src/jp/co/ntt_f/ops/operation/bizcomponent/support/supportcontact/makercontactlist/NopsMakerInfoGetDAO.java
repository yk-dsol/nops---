package jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.makercontactlist;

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
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.RenHaisnSbtConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.makercontactlist.MakerContactListReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.makercontactlist.MakerContactListResBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] メーカ連絡先一覧表示情報取得のためのデータアクセスクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[履 歴] 2006/05/02 CWK2-0220 SI4。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝
 * @author 2006/5/2  森 美也子 CWK2-0220 SI4
 */
public class NopsMakerInfoGetDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NopsMakerInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "メーカ連絡先一覧表示情報取得DAO";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.
            getMessageHandlingHelper(NopsMakerInfoGetDAO.class);

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
            "NopsMakerInfoGetDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL = "SELECT "
            + HINT
            + " DISTINCT "
            + " A.A_RENRAKU_DT,"
            + " A.A_RENRAKU_COMP_NM,"
            + " A.A_RENRAKU_BUMN_NM,"
            + " A.A_RENRAKU_AITE_NM,"

            + " A.A_TAIOU_COMP_NM,"
            + " A.A_TAIOU_BUMN_NM,"
            + " A.A_TAIOUMOTO_NM,"

            + " A.A_RENRAKU_NAIYO,"
            + " A.A_REN_HAISN_SBT,"

            + " A.A_NG_YOUIN, "

            + "A.A_RENRAKU_KEKA, "
            + "F.A_RENRAKU_KEKA As A_RENRAKU_KEKA_EX, "
            + "F.A_RENRAKU_KEKA_NM, "

            + "A.A_SOSHIN_CD, "
            + "V.A_SOSHIN_CD As A_SOSHIN_CD_EX, "
            + "V.A_SOSHIN_NM, "

            + "A.A_AUTO_KBN_CD, "
            + "W.A_AUTO_KBN_CD As A_AUTO_KBN_CD_EX, "
            + "W.A_AUTO_KBN_NM "

            + " FROM E_REN_HAISN_S A," //連絡・情報配信履歴
            + " E_REN_HAISN B, " //連絡先表示管理

            + " (SELECT TO_NUMBER(A_CODE_PROP) As A_RENRAKU_KEKA, A_CODE_PROP_NM As A_RENRAKU_KEKA_NM "
            + "  FROM E_MULTIPURP_CODE WHERE A_MULTCODE_ID = '" + MultipurpCodeManager.CONTACT_RESULT + "' "
            + "  AND A_YUKO_FROM_DT <= SYSDATE  AND A_YUKO_END_DT > SYSDATE) F,"

            + " (SELECT TO_NUMBER(A_CODE_PROP) As A_SOSHIN_CD, A_CODE_PROP_NM As A_SOSHIN_NM "
            + "  FROM E_MULTIPURP_CODE WHERE A_MULTCODE_ID = '" + MultipurpCodeManager.SEND_MEANS + "' "
            + "  AND A_YUKO_FROM_DT <= SYSDATE  AND A_YUKO_END_DT > SYSDATE) V,"

            + " (SELECT TO_NUMBER(A_CODE_PROP) As A_AUTO_KBN_CD, A_CODE_PROP_NM As A_AUTO_KBN_NM "
            + "  FROM E_MULTIPURP_CODE WHERE A_MULTCODE_ID = '" + MultipurpCodeManager.MOVEMENT_DIV + "' "
            + "  AND A_YUKO_FROM_DT <= SYSDATE  AND A_YUKO_END_DT > SYSDATE) W "

            + " WHERE" + " B.A_REN_HAISN_ID(+) = A.A_REN_HAISN_ID"
            + " AND F.A_RENRAKU_KEKA(+) = A.A_RENRAKU_KEKA "
            + " AND V.A_SOSHIN_CD(+) = A.A_SOSHIN_CD "
            + " AND W.A_AUTO_KBN_CD(+) = A.A_AUTO_KBN_CD "

            + " AND (A.A_REN_HAISN_SBT = " + RenHaisnSbtConstants.MAKERREN
            + " OR  A.A_REN_HAISN_SBT = " + RenHaisnSbtConstants.INFO_PUBLISH + ") "
            + " AND B.A_MAKER_CD = ?" 
            + " AND B.A_RENRAKU_KBN = ?";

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
        List lst = new ArrayList();

        //リクエストを取得
        MakerContactListReqBO req = (MakerContactListReqBO) bo;

        try {
            // SQLを作成します。
            StringBuffer sql = new StringBuffer();
            sql.append(SELECT_SQL);
            // 検索条件：対応基本IDの設定
            if (req.getTaiouId() != NullValueConstants.LONG_NULL) {
                sql.append(" AND B.A_TAIOU_ID = ?");
            // CWK2-0220 SI4 削除開始
//            } else {
//                sql.append(" AND B.A_TAIOU_ID IS NULL");
            // CWK2-0220 SI4 削除終了
            }
            // 検索条件：連絡先IDの設定
            if (req.getRenrakuId() != NullValueConstants.INT_NULL) {
                sql.append(" AND B.A_MAKERREN_CD = ?");
            } else {
                sql.append(" AND B.A_MAKERREN_CD IS NULL");
            }
            sql.append(" ORDER BY A.A_RENRAKU_DT ASC");
            
            //SQLを実行します。
            pstmt = conn.prepareStatement(sql.toString());
            
            // PreparedIndex
            int index = 0;
            
            pstmt.setInt(++index, req.getMakerCd());
            pstmt.setInt(++index, req.getRenrakuKbn());
            if (req.getTaiouId() != NullValueConstants.LONG_NULL) {
                pstmt.setLong(++index, req.getTaiouId());
            }
            if (req.getRenrakuId() != NullValueConstants.LONG_NULL) {
                pstmt.setInt(++index, req.getRenrakuId());
            }

            //検索を実行
            rsBase = pstmt.executeQuery();
            rs = new ResultSetWrap(rsBase);

            //検索結果をBOに格納
            while (rs.next()) {

                Map record = new HashMap();
                // 連絡・情報配信種別コード
                record.put(MakerContactListResBO.REN_HAISN_SBT, new Integer(rs.getInt("A_REN_HAISN_SBT")));
                // 連絡日時
                record.put(MakerContactListResBO.RENRAKU_DT, rs.getTimestamp("A_RENRAKU_DT"));

                // 連絡先会社
                String wkStr = rs.getString("A_RENRAKU_COMP_NM") == null ? "－" : rs.getString("A_RENRAKU_COMP_NM");
                record.put(MakerContactListResBO.RENRAKU_COMP_NM, wkStr);

                // 連絡先部署
                wkStr = rs.getString("A_RENRAKU_BUMN_NM") == null ? "－" : rs.getString("A_RENRAKU_BUMN_NM");
                record.put(MakerContactListResBO.RENRAKU_BUMN_NM, wkStr);

                // 連絡先相手名称
                wkStr = rs.getString("A_RENRAKU_AITE_NM") == null ? "－" : rs.getString("A_RENRAKU_AITE_NM");
                record.put(MakerContactListResBO.RENRAKU_AITE_NM, wkStr);

                // 対応元会社
                wkStr = rs.getString("A_TAIOU_COMP_NM") == null ? "－" : rs.getString("A_TAIOU_COMP_NM");
                record.put(MakerContactListResBO.TAIOU_COMP_NM, wkStr);

                // 対応元部署
                wkStr = rs.getString("A_TAIOU_BUMN_NM") == null ? "－" : rs.getString("A_TAIOU_BUMN_NM");
                record.put(MakerContactListResBO.TAIOU_BUMN_NM, wkStr);

                // 対応元担当者
                wkStr = rs.getString("A_TAIOUMOTO_NM") == null ? "－" : rs.getString("A_TAIOUMOTO_NM");
                record.put(MakerContactListResBO.TAIOUMOTO_NM, wkStr);

                // 連絡内容
                wkStr = rs.getString("A_RENRAKU_NAIYO") == null ? "－" : rs.getString("A_RENRAKU_NAIYO");
                record.put(MakerContactListResBO.RENRAKU_NAIYO, wkStr);

                // 連絡結果名称
                wkStr = rs.getString("A_RENRAKU_KEKA_NM");
                if (wkStr == null) {
                    if (rs.getString("A_RENRAKU_KEKA") != null && rs.getString("A_RENRAKU_KEKA_EX") == null) {
                        wkStr = "？";
                    } else {
                        wkStr = "－";
                    }
                }
                record.put(MakerContactListResBO.RENRAKU_KEKA, wkStr);

                // 配信手段名称
                wkStr = rs.getString("A_SOSHIN_NM");
                if (wkStr == null) {
                    if (rs.getString("A_SOSHIN_CD") != null && rs.getString("A_SOSHIN_CD_EX") == null) {
                        wkStr = "？？？";
                    } else {
                        wkStr = "－";
                    }
                }
                record.put(MakerContactListResBO.SOSHIN_CD, wkStr);

                // NG要因名称
                record.put(MakerContactListResBO.NG_YOUIN, rs.getString("A_NG_YOUIN"));

                // 自動手動区分名称
                wkStr = rs.getString("A_AUTO_KBN_NM");
                if (wkStr == null) {
                    if (rs.getString("AUTO_KBN_CD") != null && rs.getString("AUTO_KBN_CD_EX") == null) {
                        wkStr = "？？";
                    } else {
                        wkStr = "－";
                    }
                }
                record.put(MakerContactListResBO.AUTO_KBN_CD, wkStr);

                //リストに検索結果を1件追加します。
                lst.add(record);
            }
        } finally {
            if (rs != null) {
                try {
                    rsBase.close();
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
 * $Log: NopsMakerInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */