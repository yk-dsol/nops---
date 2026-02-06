package jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.common.renhaisn;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.epccontactlist.EPCContactListResBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 連絡情報配信情報取得用データアクセスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/03/28 CWK2-0229 SI3 対応。
 *            2006/04/29 CWK2-0216 SI4 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩
 * @author 2006/03/28 辻本 雅章 CWK2-0229SI3 対応
 * @author 2006/04/29 辻本 雅章 CWK2-0216 SI4 対応
 */
public class RenHaisnInfoGetDAO
        extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RenHaisnInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "連絡情報配信情報取得DAO";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(
            RenHaisnInfoGetDAO.class);

    // CWK2-0229SI3 修正開始
//    /**
//     * ヒント句です。
//     */
//    private static final String HINT = DBUtil.createSelHint("INDEX(F) INDEX(D)",
//            "RenHaisnInfoGetDAO");
    /**
     * ヒント句 ( 01 ) です。
     */
    private static final String HINT_01 = DBUtil.createSelHint(
            "INDEX(BILL E_KIKIBILL_P)"
            + " INDEX(GAIN E_TIDEN_GAIN_P)"
            + " INDEX(HAISN_S E_REN_HAISN_S_N1)"
            + " INDEX(TAIOU E_TAIOU_P)"
            + " INDEX(HAISN E_REN_HAISN_U2)"
            + " USE_CONCAT"
            + " USE_NL(TAIOU HAISN HAISN_S GAIN BILL MASTER_BILLRANK"
            + " MASTER_CONTACT_RESULT MASTER_SEND_MEANS MASTER_MOVEMENT)"
            , "RenHaisnInfoGetDAO");

    /**
     * ヒント句 ( 02 ) です。
     */
    private static final String HINT_02 = "/*+ INDEX(E_MULTIPURP_CODE E_MULTIPURP_CODE_N1) */";

    /**
     * ヒント句 ( 03 ) です。
     */
    private static final String HINT_03 = "/*+ INDEX(E_MULTIPURP_CODE E_MULTIPURP_CODE_N1) */";

    /**
     * ヒント句 ( 04 ) です。
     */
    private static final String HINT_04 = "/*+ INDEX(E_MULTIPURP_CODE E_MULTIPURP_CODE_N1) */";

    /**
     * ヒント句 ( 05 ) です。
     */
    private static final String HINT_05 = "/*+ INDEX(E_MULTIPURP_CODE E_MULTIPURP_CODE_N1) */";
    // CWK2-0229SI3 修正終了
    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL = "SELECT "
            // CWK2-0229SI3 修正開始
//            + HINT
            + HINT_01
            // CWK2-0229SI3 修正終了
            + " "
            + "TAIOU.A_TAIOU_ID,"
            + "TAIOU.A_BILL_ID,"
            + "TAIOU.A_KEIHO_ID,"
            + "TAIOU.A_BILL_TA_NM, "
            + "TAIOU.A_REN_DEN_CD,"
            + "TAIOU.A_KEIZOKU_FLG,"
            + "TAIOU.A_HATU_DT,"
            + "TAIOU.A_HUKU_DT, "
            + "HAISN.A_REN_HAISN_ID,"
            + "HAISN.A_RENRAKU_ID, "
            + "HAISN_S.A_REN_HAISN_S_ID, "

            + "HAISN_S.A_RENRAKU_COMP_NM, "
            + "HAISN_S.A_RENRAKU_BUMN_NM, "
            + "HAISN_S.A_RENRAKU_AITE_NM, "

            + "HAISN_S.A_TAIOU_COMP_NM, "
            + "HAISN_S.A_TAIOU_BUMN_NM, "
            + "HAISN_S.A_TAIOUMOTO_NM, "

            + "HAISN_S.A_JIKKOU_NM, "
            + "HAISN_S.A_RENRAKU_DT, "
            + "HAISN_S.A_REN_HAISN_SBT,"

            + "TAIOU.A_TIDEN_GEIN_CD,"
            + "GAIN.A_TIDEN_GEIN_CD As A_TIDEN_GEIN_CD_EX,"
            + "GAIN.A_TIDEN_GEIN,"

            + "BILL.A_BILL_NM,"
            + "BILL.A_BLRANK_CD,"
            + "MASTER_BILLRANK.A_BLRANK_CD As A_BLRANK_CD_EX, "
            + "MASTER_BILLRANK.A_BLRANK_NM, "

            + "HAISN_S.A_RENRAKU_KEKA, "
            + "MASTER_CONTACT_RESULT.A_RENRAKU_KEKA As A_RENRAKU_KEKA_EX, "
            + "MASTER_CONTACT_RESULT.A_RENRAKU_KEKA_NM, "

            + "HAISN_S.A_NG_YOUIN, "

            + "HAISN_S.A_SOSHIN_CD, "
            + "MASTER_SEND_MEANS.A_SOSHIN_CD As A_SOSHIN_CD_EX, "
            + "MASTER_SEND_MEANS.A_SOSHIN_NM, "

            + "HAISN_S.A_AUTO_KBN_CD, "
            + "MASTER_MOVEMENT.A_AUTO_KBN_CD As A_AUTO_KBN_CD_EX, "
            + "MASTER_MOVEMENT.A_AUTO_KBN_NM, "

            + "HAISN_S.A_RENRAKU_NAIYO "
            + "FROM E_TAIOU TAIOU,"
            + "     E_REN_HAISN HAISN,"
            + "     E_REN_HAISN_S HAISN_S,"
            + "     E_TIDEN_GAIN GAIN,"
            + "     E_KIKIBILL BILL, "
            // CWK2-0229SI3 修正開始
//            + "     (SELECT TO_NUMBER(A_CODE_PROP) As A_BLRANK_CD, "
            + "     (SELECT " + HINT_02 + " TO_NUMBER(A_CODE_PROP) As A_BLRANK_CD, "
            // CWK2-0229SI3 修正終了
            + "             A_CODE_PROP_NM As A_BLRANK_NM "
            + "      FROM E_MULTIPURP_CODE "
            + "      WHERE A_MULTCODE_ID = '" + MultipurpCodeManager.BILL_RANK + "' "

            + "      AND A_YUKO_FROM_DT <= SYSDATE  AND A_YUKO_END_DT > SYSDATE) MASTER_BILLRANK, "
            // CWK2-0229SI3 修正開始
//            + "     (SELECT TO_NUMBER(A_CODE_PROP) As A_RENRAKU_KEKA, "
            + "     (SELECT " + HINT_03 + " TO_NUMBER(A_CODE_PROP) As A_RENRAKU_KEKA, "
            // CWK2-0229SI3 修正終了
            + "             A_CODE_PROP_NM As A_RENRAKU_KEKA_NM "
            + "      FROM E_MULTIPURP_CODE "
            + "      WHERE A_MULTCODE_ID = '" + MultipurpCodeManager.CONTACT_RESULT + "' "
            + "      AND A_YUKO_FROM_DT <= SYSDATE  AND A_YUKO_END_DT > SYSDATE) MASTER_CONTACT_RESULT, "

            // CWK2-0229SI3 修正開始
//            + "     (SELECT TO_NUMBER(A_CODE_PROP) As A_SOSHIN_CD, "
            + "     (SELECT " + HINT_04 + " TO_NUMBER(A_CODE_PROP) As A_SOSHIN_CD, "
            // CWK2-0229SI3 修正終了
            + "             A_CODE_PROP_NM As A_SOSHIN_NM "
            + "      FROM E_MULTIPURP_CODE "
            + "      WHERE A_MULTCODE_ID = '" + MultipurpCodeManager.SEND_MEANS + "' "
            + "      AND A_YUKO_FROM_DT <= SYSDATE  AND A_YUKO_END_DT > SYSDATE) MASTER_SEND_MEANS, "

            // CWK2-0229SI3 修正開始
//            + "     (SELECT TO_NUMBER(A_CODE_PROP) As A_AUTO_KBN_CD, "
            + "     (SELECT " + HINT_05 + " TO_NUMBER(A_CODE_PROP) As A_AUTO_KBN_CD, "
            // CWK2-0229SI3 修正終了
            + "             A_CODE_PROP_NM As A_AUTO_KBN_NM "
            + "      FROM E_MULTIPURP_CODE "
            + "      WHERE A_MULTCODE_ID = '" + MultipurpCodeManager.MOVEMENT_DIV + "' "
            + "      AND A_YUKO_FROM_DT <= SYSDATE  AND A_YUKO_END_DT > SYSDATE) MASTER_MOVEMENT "

            + "WHERE TAIOU.A_BILL_ID(+) IS NOT NULL "
            + "AND TAIOU.A_BILL_RID(+) IS NOT NULL "
            + "AND TAIOU.A_TAIOU_ID(+) = HAISN.A_TAIOU_ID "
            // CWK2-0229SI3 修正開始
            // コメントアウト部を修正し直している。
            // NVL関数を外している。
//            + "AND NVL(HAISN.A_RENRAKU_KBN,-1) = ? "
//
//            + "AND NVL(HAISN.A_REN_HAISN_ID,-1) = NVL(HAISN_S.A_REN_HAISN_ID,-1) "
//            + "AND NVL(HAISN_S.A_REN_HAISN_SBT,-1) = ? "
            + "AND HAISN.A_RENRAKU_KBN = ? "

            + "AND HAISN.A_REN_HAISN_ID = HAISN_S.A_REN_HAISN_ID "
            + "AND HAISN_S.A_REN_HAISN_SBT = ? "
            // CWK2-0229SI3 修正終了
            + "AND NVL(TAIOU.A_TIDEN_GEIN_CD,-1) = GAIN.A_TIDEN_GEIN_CD(+) "
            + "AND TAIOU.A_BILL_RID = BILL.A_BILL_RID(+) "
            + "AND BILL.A_BLRANK_CD = MASTER_BILLRANK.A_BLRANK_CD(+) "
            // CWK2-0229SI3 修正開始
            // コメントアウト部を修正し直している。
            // NVL関数を外している。
//            + "AND NVL(HAISN_S.A_RENRAKU_KEKA,-1) = MASTER_CONTACT_RESULT.A_RENRAKU_KEKA(+) "
//            + "AND NVL(HAISN_S.A_SOSHIN_CD,-1) = MASTER_SEND_MEANS.A_SOSHIN_CD(+) "
//            + "AND NVL(HAISN_S.A_AUTO_KBN_CD,-1) = MASTER_MOVEMENT.A_AUTO_KBN_CD(+) ";
            + "AND HAISN_S.A_RENRAKU_KEKA = MASTER_CONTACT_RESULT.A_RENRAKU_KEKA(+) "
            + "AND HAISN_S.A_SOSHIN_CD = MASTER_SEND_MEANS.A_SOSHIN_CD(+) "
            + "AND HAISN_S.A_AUTO_KBN_CD = MASTER_MOVEMENT.A_AUTO_KBN_CD(+) ";
            // CWK2-0229SI3 修正終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public RenHaisnInfoGetDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        RenHaisnInfoGetBO original = (RenHaisnInfoGetBO) bo;
        StringBuffer sql = new StringBuffer(SELECT_SQL);

        // 検索条件を追加します。
        // 対応基本ＩＤ、連絡先ＩＤをキーにしての絞込み
        if (checkConditions(original)) {
            // CWK2-0216 SI4 修正開始
            // 検索条件を追加した数を保持する変数。
            int count = 0;
            // CWK2-0216 SI4 修正終了
            List conditionsList = original.getConditions();
            sql.append("AND (");
            for (int i = 0; i < conditionsList.size(); i++) {
                // CWK2-0216 SI4 修正開始
//                Object[] conditions = (Object[])conditionsList.get(i);
//                if (i != 0) {
//                    sql.append(" OR ");
//                }
//
//                // 対応基本IDを検索条件に追加
//                Long taiouId = (Long)conditions[RenHaisnInfoGetBO.INDEX_TAIOU_ID];
//                if (taiouId.longValue() != NullValueConstants.LONG_NULL) {
//                    sql.append("(HAISN.A_TAIOU_ID = ")
//                       .append(taiouId);
//                } else {
//                    sql.append("(HAISN.A_TAIOU_ID IS NULL ");
//                }
//                sql.append(" AND ");
//
//                // 連絡先IDを検索条件に追加
//                sql.append("HAISN.A_RENRAKU_ID = '")
//                // 対応基本IDを検索条件に追加
//                .append((String) conditions[RenHaisnInfoGetBO.INDEX_RENRAKU_ID])
//                .append("') ");
                Object[] conditions = (Object[]) conditionsList.get(i);
                // 対応基本IDを検索条件に追加
                Long taiouId = (Long) conditions[RenHaisnInfoGetBO.INDEX_TAIOU_ID];
                String renrakuId = (String) conditions[RenHaisnInfoGetBO.INDEX_RENRAKU_ID];
                if (checkCondition(taiouId, renrakuId)) {
                    if (count != 0) {
                        sql.append(" OR ");
                    }

                    // 対応基本IDを検索条件に追加する。
                    sql.append("(HAISN.A_TAIOU_ID = ").append(taiouId);
                    sql.append(" AND ");
                    // 連絡先IDを検索条件に追加
                    sql.append("HAISN.A_RENRAKU_ID = '")
                    // 対応基本IDを検索条件に追加
                    .append(renrakuId)
                    .append("') ");

                    // 検索条件追加
                    count++;
                }
                // CWK2-0216 SI4 修正終了
            }
            sql.append(") ");
        }
        sql.append("ORDER BY HAISN.A_RENRAKU_ID DESC, TAIOU.A_TAIOU_ID DESC, HAISN_S.A_RENRAKU_DT DESC");
        return sql.toString();
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter (PreparedStatement ps, IBusinessObject bo)
            throws SQLException {
        int bind = 0;
        RenHaisnInfoGetBO original = (RenHaisnInfoGetBO) bo;
        ps.setInt(++bind, original.getRenrakuKbn());
        ps.setLong(++bind, original.getRenHaisnSbtCd());
        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        ResultSetWrap rsWrap = new ResultSetWrap(rs);
        // 検索結果格納リスト
        List lst = new ArrayList();

        String taiouId = null;
        String renrakuId = null;
        //検索結果をBOに格納
        while (rsWrap.next()) {

            if (rsWrap.getString("A_RENRAKU_ID").equals(renrakuId)
                    && ((rsWrap.getString("A_TAIOU_ID") == null && taiouId == null)
                            || (rsWrap.getString("A_TAIOU_ID") != null
                                && rsWrap.getString("A_TAIOU_ID").equals(taiouId)))) {
                continue;
            }

            taiouId = rsWrap.getString("A_TAIOU_ID");
            renrakuId = rsWrap.getString("A_RENRAKU_ID");
            Map record = new HashMap();
            // ビルID
            record.put(EPCContactListResBO.BILL_ID, rsWrap.getString("A_BILL_ID"));

            // 対応基本ID
            record.put(EPCContactListResBO.TAIOU_ID, rsWrap.getString("A_TAIOU_ID"));

            // 警報識別CD
            record.put(EPCContactListResBO.REN_HAISN_SBT, new Integer(rsWrap.getIntNull("A_REN_HAISN_SBT")));

            // 連絡先ID
            record.put(EPCContactListResBO.RENRAKU_KEY, rsWrap.getString("A_RENRAKU_ID"));

            // 連絡日時
            record.put(EPCContactListResBO.RENRAKU_DT, rsWrap.getTimestamp("A_RENRAKU_DT"));

            // 連絡先会社
            String wkStr = rsWrap.getString("A_RENRAKU_COMP_NM") == null ? "－" : rsWrap.getString("A_RENRAKU_COMP_NM");
            record.put(EPCContactListResBO.RENRAKU_COMP_NM, wkStr);

            // 連絡先部署
            wkStr = rsWrap.getString("A_RENRAKU_BUMN_NM") == null ? "－" : rsWrap.getString("A_RENRAKU_BUMN_NM");
            record.put(EPCContactListResBO.RENRAKU_BUMN_NM, wkStr);

            // 連絡先相手名称
            wkStr = rsWrap.getString("A_RENRAKU_AITE_NM") == null ? "－" : rsWrap.getString("A_RENRAKU_AITE_NM");
            record.put(EPCContactListResBO.RENRAKU_AITE_NM, wkStr);

            // 対応元会社
            wkStr = rsWrap.getString("A_TAIOU_COMP_NM") == null ? "－" : rsWrap.getString("A_TAIOU_COMP_NM");
            record.put(EPCContactListResBO.TAIOU_COMP_NM, wkStr);

            // 対応元部署
            wkStr = rsWrap.getString("A_TAIOU_BUMN_NM") == null ? "－" : rsWrap.getString("A_TAIOU_BUMN_NM");
            record.put(EPCContactListResBO.TAIOU_BUMN_NM, wkStr);

            // 対応元担当者
            wkStr = rsWrap.getString("A_TAIOUMOTO_NM") == null ? "－" : rsWrap.getString("A_TAIOUMOTO_NM");
            record.put(EPCContactListResBO.TAIOUMOTO_NM, wkStr);

            // 連絡内容
            wkStr = rsWrap.getString("A_RENRAKU_NAIYO") == null ? "－" : rsWrap.getString("A_RENRAKU_NAIYO");
            record.put(EPCContactListResBO.RENRAKU_NAIYO, wkStr);

            // 連絡結果
            record.put(EPCContactListResBO.RENRAKU_KEKA, new Integer(rsWrap.getIntNull("A_RENRAKU_KEKA")));

            // 連絡結果名称
            wkStr = rsWrap.getString("A_RENRAKU_KEKA_NM");
            if (wkStr == null) {
                if (rsWrap.getString("A_RENRAKU_KEKA") != null && rsWrap.getString("A_RENRAKU_KEKA_EX") == null) {
                    wkStr = "？";
                } else {
                    wkStr = "－";
                }
            }
            record.put(EPCContactListResBO.RENRAKU_KEKA_NM, wkStr);

            // 配信手段CD
            record.put(EPCContactListResBO.SOSHIN_CD, new Integer(rsWrap.getIntNull("A_SOSHIN_CD")));

            // 配信手段名称
            wkStr = rsWrap.getString("A_SOSHIN_NM");
            if (wkStr == null) {
                if (rsWrap.getString("A_SOSHIN_CD") != null && rsWrap.getString("A_SOSHIN_CD_EX") == null) {
                    wkStr = "？？？";
                } else {
                    wkStr = "－";
                }
            }
            record.put(EPCContactListResBO.SOSHIN_NM, wkStr);

            // NG要因名称
            record.put(EPCContactListResBO.NG_YOUIN_NM, rsWrap.getString("A_NG_YOUIN"));

            // 自動手動区分
            record.put(EPCContactListResBO.AUTO_KBN_CD, new Integer(rsWrap.getIntNull("A_AUTO_KBN_CD")));

            // 自動手動区分名称
            wkStr = rsWrap.getString("A_AUTO_KBN_NM");
            if (wkStr == null) {
                if (rsWrap.getString("AUTO_KBN_CD") != null && rsWrap.getString("AUTO_KBN_CD_EX") == null) {
                    wkStr = "？？";
                } else {
                    wkStr = "－";
                }
            }
            record.put(EPCContactListResBO.AUTO_KBN_NM, wkStr);

            // 停電原因CD
            record.put(EPCContactListResBO.TIDEN_GEIN_CD, new Integer(rsWrap.getIntNull("A_TIDEN_GEIN_CD")));

            // 停電原因名称
            wkStr = rsWrap.getString("A_TIDEN_GEIN");
            if (wkStr == null) {
                if (rsWrap.getString("A_TIDEN_GEIN_CD") != null && rsWrap.getString("A_TIDEN_GEIN_CD_EX") == null) {
                    wkStr = "？？？？？？？？？？";
                } else {
                    wkStr = "－";
                }
            }
            record.put(EPCContactListResBO.TIDEN_GEIN, wkStr);

            //リストに検索結果を1件追加します。
            lst.add(record);
        }
        if (MHH.isDebug()) {
            MHH.debug("電力会社連絡配信情報取得結果" + lst);
        }
        return lst;
    }

    /**
     * <p>[概 要] 連絡・配信情報の検索条件の存在チェックを行います。</p>
     * <p>[詳 細] 対応基本ＩＤと連絡先ＩＤが両方ＮＵＬＬの場合は適切な条件と判定しません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0216 SI4 バグ修正により追加。</p>
     * @param bo 連絡情報配信検索情報
     * @return チェック結果
     */
    private boolean checkConditions(RenHaisnInfoGetBO bo) {
        // 初期値 : false
        boolean chkFlg = false;

        // 検索条件が存在するかをチェックする。
        if (bo.hasConditions()) {
            // BOより検索条件List
            List conditionsList = bo.getConditions();
            Object[] conditions = null;
            for (int i = 0; i < conditionsList.size(); i++) {
                // 検索条件を取得する。
                conditions = (Object[]) conditionsList.get(i);
                // 対応基本IDを検索条件に追加

                // 対応ＩＤ
                Long taiouId = (Long) conditions[RenHaisnInfoGetBO.INDEX_TAIOU_ID];
                // 連絡ＩＤ
                String renrakuId = (String) conditions[RenHaisnInfoGetBO.INDEX_RENRAKU_ID];
                // 対応基本ＩＤ、連絡ＩＤの判定を行う。
                // 一度でも検索条件として成立すればTRUE
                chkFlg |= checkCondition(taiouId, renrakuId);

                if (chkFlg) {
                    // チェックＯＫならばチェックループをブレイクする。
                    break;
                }
            }
        }
        return chkFlg;
    }

    /**
     * <p>[概 要] 検索条件.対応基本ＩＤ、連絡ＩＤを判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0216 SI4 バグ修正により追加。</p>
     * @param taiouId 対応基本ＩＤ
     * @param renrakuId 連絡ＩＤ
     * @return 判定結果
     */
    private boolean checkCondition(Long taiouId, String renrakuId) {
        // １．連絡ＩＤがNULLでない
        // ２．対応基本ＩＤがNULLでない
        return renrakuId != null
                && (taiouId != null && taiouId.longValue() != NullValueConstants.LONG_NULL);
    }
}

/*
 * $Log: RenHaisnInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */