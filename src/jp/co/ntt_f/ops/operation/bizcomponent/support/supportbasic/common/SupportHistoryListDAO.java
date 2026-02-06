package jp.co.ntt_f.ops.operation.bizcomponent.support.supportbasic.common;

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
// CWK2-0180 PT2 追加行
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportHistoryOutputBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportInfoReqBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 対応履歴情報検索のDAOクラスです。</p>
 * <p>[詳 細] 指定対応基本IDの対応履歴情報を検索します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/03/29 CWK2-0197 SI3 SQL改善対応。
 *            2006/05/31 CWK2-0083PT2 対応。
 *            2006/06/29 CWK2-0180PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 宋 万発 初版
 * @author 2006/03/29 中村 哲也 CWK2-0197 SI3 SQL改善
 * @author 2006/05/31 内海 淳 CWK2-0083PT2 対応
 * @author 2006/06/29 山口 優 CWK2-0180PT2 ＤＢタイムアウト値
 */
public class SupportHistoryListDAO
        implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportHistoryListDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "対応履歴情報検索DAO";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "SupportHistoryListDAO";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.
            getMessageHandlingHelper(SupportHistoryListDAO.class);

// CWK2-0197 修正開始
//    /**
//     * ヒント句です。
//     */
//    private static final String HINT = DBUtil.createSelHint("",
//            "SupportHistoryListDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT_HEAD =
        DBUtil.createSelHint(
                  "PUSH_SUBQ INDEX(A E_TAIOUR_N1) "
                + "INDEX(B E_TAIO_KBN_P) "
                + "INDEX(C E_SITEN_P) "
                + "INDEX(D E_EIGYO_P) "
                + "INDEX(E E_SC_P) "
                + "INDEX(F E_KIKIBILL_P) "
                + "INDEX(G E_SISNKAI_P) "
                + "INDEX(L E_REN_HAISN_S_P) "
                + "INDEX(O E_ENGINE_P) "
                + "INDEX(P E_SOTI_P) "
                + "INDEX(Q E_SOTIGN_P) "
                + "INDEX(R E_SOTISBT_P) "
                + "USE_NL(A B C D E F G H I J L M N O P Q R) ",
            "SupportHistoryListDAO");

    /**
     * ヒント句（INDEX:E_MULTIPURP_CODE）です。
     */
    private static final String HINT_INDEX1 =
            "/*+ INDEX(E_MULTIPURP_CODE E_MULTIPURP_CODE_P) */";

    /**
     * ヒント句（INDEX:E_TAIOUR_P,E_TAIO_TENP）です。
     */
    private static final String HINT_INDEX2 =
            "/*+ INDEX(B E_TAIOUR_P) INDEX(A E_TAIO_TENP_N1) USE_NL(A B) */";
//  CWK2-0197 修正終了

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL = "SELECT "
//      CWK2-0197 修正開始
//            + HINT
            + HINT_HEAD + " "
//      CWK2-0197 修正終了
            + "A.A_TAIOU_RID,A.A_TAIOU_ID,A.A_TAIOU_MDT, "
            + "A.A_TAIOU_KBN,A.A_TAIOU_NAIYO,A.A_RENRAKUS_CD, "
            + "A.A_RENRAKU_DOM,A.A_RENRAKU_KEKA,A.A_HA_SITEN_CD, "
            + "A.A_JISYA,A.A_JIBMN,A.A_USER_ID, "
            + "A.A_TAIOU_NM,A.A_HA_USERKBN_CD,A.A_AUDI_COMP_NM, "
            + "A.A_AUDI_BUMN_NM,A.A_AUDI_TAIO_TA_NM,A.A_AUDI_TEL, "
            + "A.A_SITEN_CD,A.A_SITEN_RID,A.A_EIGYO_CD, "
            + "A.A_EIGYO_RID,A.A_SC_CD,A.A_SC_RID, "
            + "A.A_BILL_ID,A.A_BILL_RID,A.A_BILL_TA_NM, "
            + "A.A_FLOOR_CD,A.A_FLOOR_TA_NM,A.A_TAIOU_SOTISBT_CD, "
            + "A.A_SOTI_ID,A.A_KSOUCHI_RID,A.A_TAIOU_SOT_NM, "
            + "A.A_SOT_NM2,A.A_GOKI,A.A_SISNKAI_BK_RID, "
            + "A.A_SISNKAI_SOTA_CD,A.A_SISNKAI_SO_RID,A.A_SISNKAI_TA_NM, "
            + "A.A_SISNJGSH_CD,A.A_SISNJGSH_RID,A.A_SISNJGSH_NM, "
            + "A.A_UNIT_SU,A.A_HE_HU_FLG,A.A_KEIHOU_CD, "
            + "A.A_KEIHOU_TA_NM,A.A_KEIHOUSBT_CD,A.A_KEIHOUSBT_NM, "
            + "A.A_KEIHODT_SBT,A.A_KEIHO_SIBT_CD,A.A_KEIHO_SIST_CD, "
            + "A.A_TAIOUBUNRUI_CD,A.A_TAIOUBUNRUI_NM,A.A_TIDENMSK_FLG, "
            + "A.A_TIDENMSKC_FLG,A.A_KEIHO_MSK_FLG,A.A_KEIHO_MSKC_FLG, "
            + "A.A_BKEI_FLG,A.A_SINSETU_FLG,A.A_RESIKEN_FLG, "
            + "A.A_SIKEN_FLG,A.A_ENSIKEN_FLG,A.A_TUSHINC_FLG, "
            + "A.A_HOUDEN_FLG,A.A_SHINDAN_G,A.A_KEISOKU_GID, "
            + "A.A_REN_HAISN_S_ID,A.A_NG_YOUIN,A.A_KYOYU_FLG, "
            + "A.A_REC_TIMESTAMP,A.A_REC_UPDATE_ID, "
            + "B.A_TAIOU_KBN As A_TAIOU_KBN_EX,B.A_TAIOU_KBN_NM, "
            + "C.A_OPSSBT_CD, "
            + "A.A_SITEN_RID,C.A_SITEN_RID As A_SITEN_RID_EX, C.A_SITEN_NM, "
            + "A.A_EIGYO_RID,D.A_EIGYO_RID As A_EIGYO_RID_EX, D.A_EIGYO_NM, "
            + "A.A_SC_RID,E.A_SC_RID As A_SC_RID_EX, E.A_SC_NM, "
            + "A.A_BILL_RID,F.A_BILL_RID As A_BILL_RID_EX, "
            + "F.A_BILL_KNM,F.A_BLRANK_CD,H.A_BLRANK_CD As A_BLRANK_CD_EX,H.A_BLRANK_NM, "
            + "F.A_TOKUTEI_ON_FLG,F.A_ENGINE_FLG, "
            + "G.A_SISNKAI_RID As A_SISNKAI_BK_RID_EX, "
            + "G.A_SISNKAI_CD As A_SISNKAI_BK_CD,G.A_SISNKAI_NM As A_SISNKAI_BK_NM, "
            + "I.A_RENRAKUS_CD As A_RENRAKUS_CD_EX,I.A_RENRAKUS_NM, "
            + "J.A_RENRAKU_KEKA As A_RENRAKU_KEKA_EX,J.A_RENRAKU_KEKA_NM, "
            + "L.A_AUDI_JRYO_DT, M.A_RELATED_FILE_CNT, "
            + "N.A_KYOYU_FLG As A_KYOYU_FLG_EX,N.A_KYOYU_FLG_NM, "
            + "O.A_ENGINE_FLG As A_ENGINE_FLG_EX,O.A_ENGINE_NM, "
            + "P.A_SOTIGN_CD,Q.A_SOTIGN_CD As A_SOTIGN_CD_EX, Q.A_SOTIGN_NM, "
            + "P.A_SOTISBT_CD,R.A_SOTISBT_CD As A_SOTISBT_CD_EX,R.A_SOTISBT_NM "
            + "FROM E_TAIOUR A,E_TAIO_KBN B,E_SITEN C, "
            + "E_EIGYO D,E_SC E,E_KIKIBILL F,E_SISNKAI G, "
//          CWK2-0197 修正開始
//            + " (SELECT TO_NUMBER(A_CODE_PROP) As A_BLRANK_CD, A_CODE_PROP_NM As A_BLRANK_NM "
            + " (SELECT "
            + HINT_INDEX1
            + " TO_NUMBER(A_CODE_PROP) As A_BLRANK_CD, A_CODE_PROP_NM As A_BLRANK_NM "
//          CWK2-0197 修正終了
            + "  FROM E_MULTIPURP_CODE WHERE A_MULTCODE_ID = '" + MultipurpCodeManager.BILL_RANK + "') H, "
//          CWK2-0197 修正開始
//            + " (SELECT TO_NUMBER(A_CODE_PROP) As A_RENRAKUS_CD, A_CODE_PROP_NM As A_RENRAKUS_NM "
            + " (SELECT "
            + HINT_INDEX1
            + " TO_NUMBER(A_CODE_PROP) As A_RENRAKUS_CD, A_CODE_PROP_NM As A_RENRAKUS_NM "
//          CWK2-0197 修正終了
            + "  FROM E_MULTIPURP_CODE WHERE A_MULTCODE_ID = '" + MultipurpCodeManager.SEND_MEANS + "') I, "
//          CWK2-0197 修正開始
//            + " (SELECT TO_NUMBER(A_CODE_PROP) As A_RENRAKU_KEKA, A_CODE_PROP_NM As A_RENRAKU_KEKA_NM "
            + " (SELECT "
            + HINT_INDEX1
            + " TO_NUMBER(A_CODE_PROP) As A_RENRAKU_KEKA, A_CODE_PROP_NM As A_RENRAKU_KEKA_NM "
//          CWK2-0197 修正終了
            + "  FROM E_MULTIPURP_CODE WHERE A_MULTCODE_ID = '" + MultipurpCodeManager.CONTACT_RESULT + "') J, "
            + "E_REN_HAISN_S L, "
//          CWK2-0197 修正開始
//            + "(SELECT COUNT(A.A_TAIOU_TENP_RID) As A_RELATED_FILE_CNT,B.A_TAIOU_RID "
            + " (SELECT "
            + HINT_INDEX2
            + " COUNT(A.A_TAIOU_TENP_RID) As A_RELATED_FILE_CNT,B.A_TAIOU_RID "
//          CWK2-0197 修正終了
            + " FROM E_TAIO_TENP A,E_TAIOUR B "
            + " WHERE A.A_TAIOU_RID(+) = B.A_TAIOU_RID "
            + " AND (@@@B_TAIOU_ID_LIST@@@) " + " GROUP BY B.A_TAIOU_RID) M, "
//          CWK2-0197 修正開始
//            + " (SELECT TO_NUMBER(A_CODE_PROP) As A_KYOYU_FLG, A_CODE_PROP1 As A_KYOYU_FLG_NM "
            + " (SELECT "
            + HINT_INDEX1
            + "TO_NUMBER(A_CODE_PROP) As A_KYOYU_FLG, A_CODE_PROP1 As A_KYOYU_FLG_NM "
//          CWK2-0197 修正終了
            + "  FROM E_MULTIPURP_CODE WHERE A_MULTCODE_ID = '" + MultipurpCodeManager.COMMON_ALARM + "') N, "
            + " E_ENGINE O, E_SOTI P, E_SOTIGN Q, E_SOTISBT R "
            + "WHERE "
            + "A.A_TAIOU_KBN = B.A_TAIOU_KBN(+) "
            + "AND NVL(A.A_SITEN_RID,-1) = C.A_SITEN_RID(+) "
            + "AND NVL(A.A_EIGYO_RID,-1) = D.A_EIGYO_RID(+) "
            + "AND NVL(A.A_SC_RID,-1) = E.A_SC_RID(+) "
            + "AND NVL(A.A_BILL_RID,-1) = F.A_BILL_RID(+) "
            + "AND NVL(A.A_SISNKAI_BK_RID,-1) = G.A_SISNKAI_RID(+) "
            + "AND NVL(F.A_BLRANK_CD,-1) = H.A_BLRANK_CD(+) "
            + "AND NVL(A.A_RENRAKUS_CD,-1) = I.A_RENRAKUS_CD(+) "
            + "AND NVL(A.A_RENRAKU_KEKA,-1) = J.A_RENRAKU_KEKA(+) "
            + "AND NVL(A.A_REN_HAISN_S_ID,-1) = L.A_REN_HAISN_S_ID(+) "
            + "AND NVL(A.A_KYOYU_FLG,-1) = N.A_KYOYU_FLG(+) "
            + "AND NVL(F.A_ENGINE_FLG,-1) = O.A_ENGINE_FLG(+) "
            + "AND A.A_TAIOU_RID = M.A_TAIOU_RID "
            + "AND NVL(A.A_KSOUCHI_RID, -1) = P.A_KSOUCHI_RID(+) "
            + "AND NVL(P.A_SOTIGN_CD, -1) = Q.A_SOTIGN_CD(+) "
            + "AND NVL(P.A_SOTISBT_CD, -1) = R.A_SOTISBT_CD(+) "
            + "AND (@@@A_TAIOU_ID_LIST@@@) "
            + "ORDER BY A_TAIOU_ID,A.A_TAIOU_MDT,A.A_TAIOU_RID ";

    // CWK2-0180 PT2 追加開始
    /**
     * DBタイムアウト値です。
     */
    private int queryTimeOut = NullValueConstants.INT_NULL;
    // CWK2-0180 PT2 追加終了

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
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
            MHH.debug("bo:" + bo);
        }

        PreparedStatement pstmt = null;
        ResultSet rsBase = null;
        ResultSetWrap rs = null;
        List result = null;

        try {
            SupportInfoReqBO req = (SupportInfoReqBO) bo;

            long[] idList = req.getTaiouIdList();
            String idsA = appendListCondition("A.A_TAIOU_ID", idList);
            String idsB = appendListCondition("B.A_TAIOU_ID", idList);

            String sql = SELECT_SQL.replaceAll("@@@A_TAIOU_ID_LIST@@@", idsA).replaceAll("@@@B_TAIOU_ID_LIST@@@", idsB);

            pstmt = conn.prepareStatement(sql);

            // CWK2-0180 PT2 追加開始
            if (queryTimeOut != NullValueConstants.INT_NULL) {
                pstmt.setQueryTimeout(queryTimeOut);
            }
            // CWK2-0180 PT2 追加終了

            rsBase = pstmt.executeQuery();
            rs = new ResultSetWrap(rsBase);

            result = new ArrayList();
            while (rs.next()) {
                SupportHistoryOutputBO historyBO = new SupportHistoryOutputBO();

                historyBO.setTaiouRid(rs.getLongNull("A_TAIOU_RID"));
                historyBO.setTaiouId(rs.getLongNull("A_TAIOU_ID"));
                historyBO.setTaiouMdt(rs.getTimestamp("A_TAIOU_MDT"));
                historyBO.setTaiouKbn(rs.getIntNull("A_TAIOU_KBN"));
                historyBO.setTaiouNaiyo(rs.getString("A_TAIOU_NAIYO"));
                historyBO.setRenrakusCd(rs.getIntNull("A_RENRAKUS_CD"));
                historyBO.setRenrakuDom(rs.getIntNull("A_RENRAKU_DOM"));
                historyBO.setRenrakuKeka(rs.getIntNull("A_RENRAKU_KEKA"));
                historyBO.setHaSitenCd(rs.getIntNull("A_HA_SITEN_CD"));
                historyBO.setJisya(rs.getString("A_JISYA"));
                historyBO.setJibmn(rs.getString("A_JIBMN"));
                historyBO.setUserId(rs.getString("A_USER_ID"));
                historyBO.setTaiouNm(rs.getString("A_TAIOU_NM"));
                historyBO.setHaUserkbnCd(rs.getIntNull("A_HA_USERKBN_CD"));
                historyBO.setAudiCompNm(rs.getString("A_AUDI_COMP_NM"));
                historyBO.setAudiBumnNm(rs.getString("A_AUDI_BUMN_NM"));
                historyBO.setAudiTaioTaNm(rs.getString("A_AUDI_TAIO_TA_NM"));
                historyBO.setAudiTel(rs.getString("A_AUDI_TEL"));
                historyBO.setSitenCd(rs.getIntNull("A_SITEN_CD"));
                historyBO.setSitenRid(rs.getLongNull("A_SITEN_RID"));
                historyBO.setEigyoCd(rs.getIntNull("A_EIGYO_CD"));
                historyBO.setEigyoRid(rs.getLongNull("A_EIGYO_RID"));
                historyBO.setScCd(rs.getIntNull("A_SC_CD"));
                historyBO.setScRid(rs.getLongNull("A_SC_RID"));
                historyBO.setBillId(rs.getString("A_BILL_ID"));
                historyBO.setBillRid(rs.getLongNull("A_BILL_RID"));
                historyBO.setBillTaNm(rs.getString("A_BILL_TA_NM"));
                historyBO.setFloorCd(rs.getIntNull("A_FLOOR_CD"));
                historyBO.setFloorTaNm(rs.getString("A_FLOOR_TA_NM"));
                historyBO.setTaiouSotisbtCd(rs.getIntNull("A_TAIOU_SOTISBT_CD"));
                historyBO.setSotiId(rs.getString("A_SOTI_ID"));
                historyBO.setKsouchiRid(rs.getLongNull("A_KSOUCHI_RID"));
                historyBO.setTaiouSotNm(rs.getString("A_TAIOU_SOT_NM"));
                historyBO.setSotNm2(rs.getString("A_SOT_NM2"));
                historyBO.setGoki(rs.getIntNull("A_GOKI"));
                historyBO.setSisnkaiBkRid(rs.getLongNull("A_SISNKAI_BK_RID"));
                historyBO.setSisnkaiSotaCd(rs.getIntNull("A_SISNKAI_SOTA_CD"));
                historyBO.setSisnkaiSoRid(rs.getLongNull("A_SISNKAI_SO_RID"));
                historyBO.setSisnkaiTaNm(rs.getString("A_SISNKAI_TA_NM"));
                historyBO.setSisnjgshCd(rs.getIntNull("A_SISNJGSH_CD"));
                historyBO.setSisnjgshRid(rs.getLongNull("A_SISNJGSH_RID"));
                historyBO.setSisnjgshNm(rs.getString("A_SISNJGSH_NM"));
                historyBO.setUnitSu(rs.getIntNull("A_UNIT_SU"));
                historyBO.setHeHuFlg(rs.getIntNull("A_HE_HU_FLG"));
                historyBO.setKeihouCd(rs.getIntNull("A_KEIHOU_CD"));
                historyBO.setKeihouTaNm(rs.getString("A_KEIHOU_TA_NM"));
                historyBO.setKeihousbtCd(rs.getIntNull("A_KEIHOUSBT_CD"));
                historyBO.setKeihousbtNm(rs.getString("A_KEIHOUSBT_NM"));
                historyBO.setKeihodtSbt(rs.getIntNull("A_KEIHODT_SBT"));
                historyBO.setKeihoSibtCd(rs.getIntNull("A_KEIHO_SIBT_CD"));
                historyBO.setKeihoSistCd(rs.getIntNull("A_KEIHO_SIST_CD"));
                historyBO.setTaioubunruiCd(rs.getIntNull("A_TAIOUBUNRUI_CD"));
                historyBO.setTaioubunruiNm(rs.getString("A_TAIOUBUNRUI_NM"));
                historyBO.setTidenmskFlg(rs.getIntNull("A_TIDENMSK_FLG"));
                historyBO.setTidenmskcFlg(rs.getIntNull("A_TIDENMSKC_FLG"));
                historyBO.setKeihoMskFlg(rs.getIntNull("A_KEIHO_MSK_FLG"));
                historyBO.setKeihoMskcFlg(rs.getIntNull("A_KEIHO_MSKC_FLG"));
                historyBO.setBkeiFlg(rs.getIntNull("A_BKEI_FLG"));
                historyBO.setSinsetuFlg(rs.getIntNull("A_SINSETU_FLG"));
                historyBO.setResikenFlg(rs.getIntNull("A_RESIKEN_FLG"));
                historyBO.setSikenFlg(rs.getIntNull("A_SIKEN_FLG"));
                historyBO.setEnsikenFlg(rs.getIntNull("A_ENSIKEN_FLG"));
                historyBO.setTushincFlg(rs.getIntNull("A_TUSHINC_FLG"));
                historyBO.setHoudenFlg(rs.getIntNull("A_HOUDEN_FLG"));
                historyBO.setShindanG(rs.getString("A_SHINDAN_G"));
                historyBO.setKeisokuGid(rs.getLongNull("A_KEISOKU_GID"));
                historyBO.setRenHaisnSId(rs.getLongNull("A_REN_HAISN_S_ID"));
                historyBO.setNgYouin(rs.getString("A_NG_YOUIN"));
                historyBO.setKyoyuFlg(rs.getIntNull("A_KYOYU_FLG"));
                historyBO.setKyoyuFlgNm(rs.getString("A_KYOYU_FLG_NM"));
                historyBO.setTaiouKbnNm(rs.getString("A_TAIOU_KBN_NM"));
                historyBO.setOpssbtCd(rs.getIntNull("A_OPSSBT_CD"));
                historyBO.setSitenNm(rs.getString("A_SITEN_NM"));
                historyBO.setEigyoNm(rs.getString("A_EIGYO_NM"));
                historyBO.setScNm(rs.getString("A_SC_NM"));
                historyBO.setBillKnm(rs.getString("A_BILL_KNM"));
                historyBO.setBlrankCd(rs.getIntNull("A_BLRANK_CD"));
                historyBO.setTokuteiOnFlg(rs.getIntNull("A_TOKUTEI_ON_FLG"));
                historyBO.setEngineFlg(rs.getIntNull("A_ENGINE_FLG"));
                historyBO.setSisnkaiBkCd(rs.getIntNull("A_SISNKAI_BK_CD"));
                historyBO.setSisnkaiBkNm(rs.getString("A_SISNKAI_BK_NM"));
                historyBO.setBlrankNm(rs.getString("A_BLRANK_NM"));
                historyBO.setRenrakusNm(rs.getString("A_RENRAKUS_NM"));
                historyBO.setRenrakuKekaNm(rs.getString("A_RENRAKU_KEKA_NM"));
                historyBO.setAudiJryoDt(rs.getTimestamp("A_AUDI_JRYO_DT"));
                historyBO.setRelatedFileCnt(rs.getIntNull("A_RELATED_FILE_CNT"));
                historyBO.setSotignCd(rs.getIntNull("A_SOTIGN_CD"));
                historyBO.setSotignNm(rs.getString("A_SOTIGN_NM"));
                historyBO.setSotisbtCd(rs.getIntNull("A_SOTISBT_CD"));
                historyBO.setSotisbtNm(rs.getString("A_SOTISBT_NM"));

                if (historyBO.getTaiouKbnNm() == null) {
                    if (rs.getString("A_TAIOU_KBN") != null && rs.getString("A_TAIOU_KBN_EX") == null) {
                        historyBO.setTaiouKbnNm("？？？？？？");
                    } else  {
                        historyBO.setTaiouKbnNm("－");
                    }
                }
                if (historyBO.getTaiouNaiyo() == null) {
                    historyBO.setTaiouNaiyo("－");
                }
                if (historyBO.getRenrakusNm() == null) {
                    if (rs.getString("A_RENRAKUS_CD") != null && rs.getString("A_RENRAKUS_CD_EX") == null) {
                        historyBO.setRenrakusNm("？？？");
                    } else  {
                        historyBO.setRenrakusNm("－");
                    }
                }

                if (historyBO.getRenrakuKekaNm() == null) {
                    if (rs.getString("A_RENRAKU_KEKA") != null && rs.getString("A_RENRAKU_KEKA_EX") == null) {
                        historyBO.setRenrakuKekaNm("？");
                    } else  {
                        historyBO.setRenrakuKekaNm("－");
                    }
                }
                if (historyBO.getJisya() == null) {
                    historyBO.setJisya("－");
                }
                if (historyBO.getJibmn() == null) {
                    historyBO.setJibmn("－");
                }
                if (historyBO.getTaiouNm() == null) {
                    historyBO.setTaiouNm("－");
                }
                if (historyBO.getAudiCompNm() == null) {
                    historyBO.setAudiCompNm("－");
                }
                if (historyBO.getAudiBumnNm() == null) {
                    historyBO.setAudiBumnNm("－");
                }
                if (historyBO.getAudiTaioTaNm() == null) {
                    historyBO.setAudiTaioTaNm("－");
                }
                if (historyBO.getAudiTel() == null) {
                    historyBO.setAudiTel("－");
                }

                if (historyBO.getSitenNm() == null) {
                    if (rs.getString("A_SITEN_RID") != null && rs.getString("A_SITEN_RID_EX") == null) {
                        historyBO.setSitenNm("？？？？？");
                    } else  {
                        historyBO.setSitenNm("－");
                    }
                }
                if (historyBO.getEigyoNm() == null) {
                    if (rs.getString("A_EIGYO_RID") != null && rs.getString("A_EIGYO_RID_EX") == null) {
                        historyBO.setEigyoNm("？？？？？");
                    } else  {
                        historyBO.setEigyoNm("－");
                    }
                }
                if (historyBO.getScNm() == null) {
                    if (rs.getString("A_SC_RID") != null && rs.getString("A_SC_RID_EX") == null) {
                        historyBO.setScNm("？？？？？？？？？？");
                    } else  {
                        historyBO.setScNm("－");
                    }
                }
                if (historyBO.getBillTaNm() != null) {
                    if (historyBO.getBillKnm() == null) {
                        if (rs.getString("A_BILL_RID") != null && rs.getString("A_BILL_RID_EX") == null) {
                            historyBO.setBillKnm("？？？？？？？？？？？？？？？？？？？？？？？？？？？？？？");
                        } else  {
                            historyBO.setBillKnm("－");
                        }
                    }
                }
                if (historyBO.getBillTaNm() != null) {
                    if (historyBO.getSisnkaiBkNm() == null) {
                        if (rs.getString("A_SISNKAI_BK_CD") != null && rs.getString("A_SISNKAI_BK_CD_EX") == null) {
                            historyBO.setSisnkaiBkNm("？？？？？？？？？？？？？？？？？？？？");
                        } else  {
                            historyBO.setSisnkaiBkNm("－");
                        }
                    }
                }
                if (historyBO.getBillTaNm() == null) {
                    historyBO.setBillTaNm("－");
                }
                if (historyBO.getFloorTaNm() == null) {
                    historyBO.setFloorTaNm("－");
                }
                if (historyBO.getTaiouSotNm() == null) {
                    historyBO.setTaiouSotNm("－");
                }
                if (historyBO.getSotNm2() == null) {
                    historyBO.setSotNm2("");
                }
                if (historyBO.getSisnkaiTaNm() == null) {
                    historyBO.setSisnkaiTaNm("－");
                }
                if (historyBO.getSisnjgshNm() == null) {
                    historyBO.setSisnjgshNm("－");
                }
                if (historyBO.getKeihouTaNm() == null) {
                    historyBO.setKeihouTaNm("－");
                }
                if (historyBO.getKeihousbtNm() == null) {
                    historyBO.setKeihousbtNm("－");
                }
                if (historyBO.getTaioubunruiNm() == null) {
                    historyBO.setTaioubunruiNm("－");
                }
                if (historyBO.getSotignNm() == null) {
                    if (rs.getString("A_SOTIGN_CD") != null && rs.getString("A_SOTIGN_CD_EX") == null) {
                        historyBO.setSotignNm("？？？？？？？？？？？？");
                    } else  {
                        historyBO.setSotignNm("－");
                    }
                }
                if (historyBO.getSotisbtNm() == null) {
                    if (rs.getString("A_SOTISBT_CD") != null && rs.getString("A_SOTISBT_CD_EX") == null) {
                        historyBO.setSotisbtNm("？？？？？？？？？？？？？？？？？？？？？？？？");
                    } else  {
                        historyBO.setSotisbtNm("－");
                    }
                }
                if (historyBO.getBlrankNm() == null) {
                    if (rs.getString("A_BLRANK_CD") != null && rs.getString("A_BLRANK_CD_EX") == null) {
                        historyBO.setBlrankNm("？");
                    } else  {
                        historyBO.setBlrankNm("");
                    }
                }
                if (historyBO.getKyoyuFlgNm() == null) {
                    if (rs.getString("A_KYOYU_FLG") != null && rs.getString("A_KYOYU_FLG_EX") == null) {
                        historyBO.setKyoyuFlgNm("？");
                    } else  {
                        historyBO.setKyoyuFlgNm("");
                    }
                }

                result.add(historyBO);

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
                // CWK2-0180 PT2 追加開始
                if (queryTimeOut != NullValueConstants.INT_NULL) {
                    pstmt.setQueryTimeout(0);
                    if (MHH.isDebug()) {
                        MHH.debug("ＤＢタイムアウト値クリア：" + pstmt.getQueryTimeout());
                    }
                }
                // CWK2-0180 PT2 追加終了
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(e.toString(), e);
                }
            }
            if (MHH.isDebug()) {
                //CWK2-0083PT2 削除開始
                //MHH.debug("result:" + result);
                //CWK2-0083PT2 削除終了
                MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
            }
        }

        return result;
    }

    // CWK2-0180 PT2 追加開始
    /**
     * <p>[概 要] DBタイムアウト値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] CWK2-0180 PT2対応により追加。</p>
     * @param newQueryTimeOut DBタイムアウト値
     */
    public void setQueryTimeOut(int newQueryTimeOut) {
        queryTimeOut = newQueryTimeOut;
    }
    // CWK2-0180 PT2 追加終了

    /**
     * <p>[概 要] リストで渡って来た条件をIN句の中に追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName 条件をセットするカラム名
     * @param list 追加する条件
     * @return リストに追加する条件
     */
    private String appendListCondition(String columnName, long[] list) {

        if (list == null || list.length < 1) {
            return "";
        }

        // リストの内容が250件以上あった場合はORでつなぎます。
        StringBuffer buf = new StringBuffer();
        buf.append(columnName + " IN (");

        for (int i = 0; i < list.length; i++) {

            buf.append(list[i]);

            if (i != 0 && i % 248 == 0 && i != (list.length - 1)) {
                buf.append(") OR " + columnName + " IN (");
            } else if (i == (list.length - 1)) {
                buf.append(")");
            } else {
                buf.append(", ");
            }
        }

        return buf.toString();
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
 * $Log: SupportHistoryListDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
