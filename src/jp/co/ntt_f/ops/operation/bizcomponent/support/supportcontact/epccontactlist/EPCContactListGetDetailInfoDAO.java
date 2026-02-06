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
import jp.co.ntt_f.ops.common.constants.RenHaisnSbtConstants;
import jp.co.ntt_f.ops.common.constants.SupportRenrakuKbnCdConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.epccontactlist.EPCContactListReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.epccontactlist.EPCContactListResBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 電力連絡先一覧表示警報情報取得永続化データアクセスオブジェクトです。</p>
 * <p>[詳 細] パラメータで指定されたビルの詳細情報を取得します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/03/16 CWK2-0122 SI3 SQL改善対応。
 *            2006/03/31 CWK2-0343PT 対応。
 *            2006/12/21 v2_2-15 変更</p>
 *            2007/03/15 CW22-0171SI 修正。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩 初版
 * @author 2006/03/16 梅崎 聡 CWK2-0122 SI3 SQL改善対応
 * @author 2006/03/31 内海 淳 CWK2-0343PT 対応
 * @author 2006/12/21 松島 寿 v2_2-15 変更
 * @author 2007/03/15 寺下 真理子 CW22-0171SI 修正
 */
public class EPCContactListGetDetailInfoDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EPCContactListGetDetailInfoDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "電力連絡先一覧表示警報情報取得DAO";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    // CWK2-0122 SI3 修正開始
//  /**
//   * ヒント句です。
//   */
//  private static final String HINT = DBUtil.createSelHint("",
//          "EPCContactListGetDetailInfoDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint(
            "INDEX(SC E_SC_N1) INDEX(EIGYO E_EIGYO_N1) INDEX(BILL E_KIKIBILL_P) INDEX(TEIDEN E_TIDEN_GAIN_P) "
            + "INDEX(TAIOU E_TAIOU_P) USE_NL(TAIOU TEIDEN BILL EIGYO SC MASTER_BILLRANK SUB_RENRAKU)",
            "EPCContactListGetDetailInfoDAO");
    // CWK2-0122 SI3 修正終了

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(EPCContactListGetDetailInfoDAO.class);

    /**
     * 対応基本IDが存在する場合に実行する検索SQL文です。
     */
    private static final String SELECT_TAIOU = "SELECT "
            + HINT
            + "     TAIOU.A_TAIOU_ID, "
            + "     TAIOU.A_KEIHOUSBT_CD, "
            + "     TAIOU.A_BILL_ID, "
            + "     TAIOU.A_KEIHO_ID, "
            + "     TAIOU.A_BILL_TA_NM, "
            + "     TAIOU.A_REN_DEN_CD, "
            + "     TAIOU.A_TIDEN_GEIN_CD, "
            + "     TAIOU.A_KEIZOKU_FLG, "
            // CW22-0171SI 修正開始
            // v2_2-15 修正開始
            //+ "     TO_CHAR(TAIOU.A_HATU_DT,'YYYY/MM/DD HH24:MI') AS A_HATU_DT, "
            //+ "     TO_CHAR(TAIOU.A_HUKU_DT,'YYYY/MM/DD HH24:MI') AS A_HUKU_DT, "
            //+ "     TO_CHAR(TAIOU.A_HATU_DT,'YYYY/MM/DD HH24:MI:SS') AS A_HATU_DT, "
            //+ "     TO_CHAR(TAIOU.A_HUKU_DT,'YYYY/MM/DD HH24:MI:SS') AS A_HUKU_DT, "
            + "     TO_CHAR(TEIDEN.A_SAI_TKEIHO_HAT_DT,'YYYY/MM/DD HH24:MI:SS') AS A_SAI_TKEIHO_HAT_DT, "
            + "     TO_CHAR(TEIDEN.A_SAI_TKEIHO_FUK_DT,'YYYY/MM/DD HH24:MI:SS') AS A_SAI_TKEIHO_FUK_DT, "
            // v2_2-15 修正終了
            //CWK2-0343PT 追加開始
            //+ "     TAIOU.A_KEIHODT_HA_SBT, "
            //+ "     TAIOU.A_KEIHODT_FU_SBT, "
            + "     TEIDEN.A_SAI_TKEIHO_HAT_DT_SBT, "
            + "     TEIDEN.A_SAI_TKEIHO_FUK_DT_SBT, "
            // CW22-0171SI 修正終了
            //CWK2-0343PT 追加終了
            + "     TEIDEN.A_TIDEN_GEIN, "
            + "     TEIDEN.A_TIDEN_GEIN_CD As A_TIDEN_GEIN_CD_EX, "
            + "     BILL.A_BILL_KNM, "
            + "     BILL.A_BLRANK_CD, "
            + "     MASTER_BILLRANK.A_BLRANK_NM, "
            + "     MASTER_BILLRANK.A_BLRANK_CD As A_BLRANK_CD_EX, "
            + "     SUB_RENRAKU.*, "
            + "     EIGYO.A_EIGYO_NM, "
            + "     EIGYO.A_EIGYO_CD As A_EIGYO_CD_EX, "
            + "     SC.A_SC_NM,  "
            + "     SC.A_SC_CD As A_SC_CD_EX "

            + " FROM E_TAIOU TAIOU,E_TIDEN_GAIN TEIDEN,E_KIKIBILL BILL, E_EIGYO EIGYO,  E_SC SC, "
            // CWK2-0122 SI3 修正開始
//          + "     (SELECT TO_NUMBER(A_CODE_PROP) As A_BLRANK_CD, "
            + "     (SELECT "
            + "         /*+ INDEX(E_MULTIPURP_CODE E_MULTIPURP_CODE_N1) */ "
            + "         TO_NUMBER(A_CODE_PROP) As A_BLRANK_CD, "
            // CWK2-0122 SI3 修正終了
            + "         A_CODE_PROP_NM As A_BLRANK_NM "
            + "     FROM E_MULTIPURP_CODE "
            + "     WHERE A_MULTCODE_ID = '" + MultipurpCodeManager.BILL_RANK + "' "
            + "     AND A_YUKO_FROM_DT <= SYSDATE "
            + "     AND A_YUKO_END_DT > SYSDATE) MASTER_BILLRANK, "
            + " (SELECT "
            // CWK2-0122 SI3 修正開始
            + "     /*+ INDEX(REN_HAISN E_REN_HAISN_N1) INDEX(REN_HAISN_S E_REN_HAISN_S_N1) "
            +      "USE_NL(REN_HAISN REN_HAISN_S MASTER_RENRAKU MASTER_SOSHIN MASTER_MOVEMENT) */ "
            // CWK2-0122 SI3 修正終了
            + "     REN_HAISN.A_REN_HAISN_ID, "
            + "     REN_HAISN.A_RENRAKU_ID, "
            + "     REN_HAISN.A_TAIOU_ID, "
            + "     REN_HAISN_S.A_REN_HAISN_S_ID, "
            + "     REN_HAISN_S.A_RENRAKU_COMP_NM, "
            + "     REN_HAISN_S.A_RENRAKU_BUMN_NM, "
            + "     REN_HAISN_S.A_RENRAKU_AITE_NM, "
            + "     REN_HAISN_S.A_TAIOU_COMP_NM, "
            + "     REN_HAISN_S.A_TAIOU_BUMN_NM, "
            + "     REN_HAISN_S.A_TAIOUMOTO_NM, "
            + "     REN_HAISN_S.A_JIKKOU_NM, "
            + "     REN_HAISN_S.A_RENRAKU_DT, "
            + "     REN_HAISN_S.A_REN_HAISN_SBT, "
            + "     REN_HAISN_S.A_RENRAKU_KEKA, "
            + "     REN_HAISN_S.A_NG_YOUIN, "
            + "     REN_HAISN_S.A_SOSHIN_CD, "
            + "     REN_HAISN_S.A_AUTO_KBN_CD, "
            + "     REN_HAISN_S.A_RENRAKU_NAIYO, "
            + "     MASTER_RENRAKU.A_RENRAKU_KEKA_NM, "
            + "     MASTER_RENRAKU.A_RENRAKU_KEKA As A_RENRAKU_KEKA_EX, "
            + "     MASTER_SOSHIN.A_SOSHIN_NM, "
            + "     MASTER_SOSHIN.A_SOSHIN_CD As A_SOSHIN_CD_EX, "
            + "     MASTER_MOVEMENT.A_AUTO_KBN_NM, "
            + "     MASTER_MOVEMENT.A_AUTO_KBN_CD As A_AUTO_KBN_CD_EX "

            + " FROM E_REN_HAISN REN_HAISN, "
            + "      E_REN_HAISN_S REN_HAISN_S, "
            // CWK2-0122 SI3 修正開始
//          + "     (SELECT TO_NUMBER(A_CODE_PROP) As A_RENRAKU_KEKA, "
            + "     (SELECT "
            + "         /*+ INDEX(E_MULTIPURP_CODE E_MULTIPURP_CODE_N1) */ "
            + "         TO_NUMBER(A_CODE_PROP) As A_RENRAKU_KEKA, "
            // CWK2-0122 SI3 修正終了
            + "         A_CODE_PROP_NM As A_RENRAKU_KEKA_NM "
            + "     FROM E_MULTIPURP_CODE "
            + "     WHERE A_MULTCODE_ID = '" + MultipurpCodeManager.CONTACT_RESULT + "' "
            + "     AND A_YUKO_FROM_DT <= SYSDATE "
            + "     AND A_YUKO_END_DT > SYSDATE) MASTER_RENRAKU, "
            // CWK2-0122 SI3 修正開始
//          + "     (SELECT TO_NUMBER(A_CODE_PROP) As A_SOSHIN_CD, "
            + "     (SELECT "
            + "         /*+ INDEX(E_MULTIPURP_CODE E_MULTIPURP_CODE_N1) */ "
            + "         TO_NUMBER(A_CODE_PROP) As A_SOSHIN_CD, "
            // CWK2-0122 SI3 修正終了
            + "         A_CODE_PROP_NM As A_SOSHIN_NM "
            + "     FROM E_MULTIPURP_CODE "
            + "     WHERE A_MULTCODE_ID = '" + MultipurpCodeManager.SEND_MEANS + "' "
            + "     AND A_YUKO_FROM_DT <= SYSDATE "
            + "     AND A_YUKO_END_DT > SYSDATE) MASTER_SOSHIN, "
            // CWK2-0122 SI3 修正開始
//          + "     (SELECT TO_NUMBER(A_CODE_PROP) As A_AUTO_KBN_CD, "
            + "     (SELECT "
            + "         /*+ INDEX(E_MULTIPURP_CODE E_MULTIPURP_CODE_N1) */ "
            + "         TO_NUMBER(A_CODE_PROP) As A_AUTO_KBN_CD, "
            // CWK2-0122 SI3 修正終了
            + "         A_CODE_PROP_NM As A_AUTO_KBN_NM "
            + "     FROM E_MULTIPURP_CODE "
            + "     WHERE A_MULTCODE_ID = '" + MultipurpCodeManager.MOVEMENT_DIV + "' "
            + "     AND A_YUKO_FROM_DT <= SYSDATE "
            + "     AND A_YUKO_END_DT > SYSDATE) MASTER_MOVEMENT "
            + "      "
            + " WHERE REN_HAISN.A_RENRAKU_KBN = '" + SupportRenrakuKbnCdConstants.EPC + "' "
            + " AND   REN_HAISN.A_REN_HAISN_ID = REN_HAISN_S.A_REN_HAISN_ID "
            + " AND   REN_HAISN_S.A_REN_HAISN_SBT IN (" + RenHaisnSbtConstants.REN_DEN + ", "
                                                         + RenHaisnSbtConstants.INFO_PUBLISH + ") "
            + " AND   REN_HAISN_S.A_RENRAKU_KEKA = MASTER_RENRAKU.A_RENRAKU_KEKA(+) "
            + " AND   REN_HAISN_S.A_SOSHIN_CD = MASTER_SOSHIN.A_SOSHIN_CD(+) "
            + " AND   REN_HAISN_S.A_AUTO_KBN_CD = MASTER_MOVEMENT.A_AUTO_KBN_CD(+) "
            + " ) SUB_RENRAKU "
            // CW22-0171SI 追加行
            + " , E_BILTEIDEN_MNG TEIDEN "

            + " WHERE TAIOU.A_TAIOU_ID = ? "
            + " AND TAIOU.A_TAIOU_ID = SUB_RENRAKU.A_TAIOU_ID(+) "
            + " AND TAIOU.A_TIDEN_GEIN_CD = TEIDEN.A_TIDEN_GEIN_CD(+) "
            + " AND TAIOU.A_BILL_RID = BILL.A_BILL_RID "
            + " AND BILL.A_BLRANK_CD = MASTER_BILLRANK.A_BLRANK_CD(+) "
            + " AND EIGYO.A_EIGYO_CD(+) = TAIOU.A_EIGYO_CD "
            + " AND EIGYO.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON
            + " AND SC.A_SC_CD(+) = TAIOU.A_SC_CD "
            + " AND SC.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON
            // CW22-0171SI 追加行
            + " AND TAIOU.A_KEIHO_ID = TEIDEN.A_SYO_TKEIHO_HAT_ID(+)"

            // CW22-0171SI 修正開始
            //+ " ORDER BY TAIOU.A_BILL_ID, TAIOU.A_HATU_DT DESC, SUB_RENRAKU.A_RENRAKU_DT DESC ";
            + " ORDER BY TAIOU.A_BILL_ID, TEIDEN.A_SAI_TKEIHO_HAT_DT DESC, SUB_RENRAKU.A_RENRAKU_DT DESC ";
            // CW22-0171SI 修正終了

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
        EPCContactListReqBO req = (EPCContactListReqBO) bo;

        try {
            pstmt = conn.prepareStatement(SELECT_TAIOU);
            pstmt.setLong(1, req.getTaiouId());

            //検索を実行
            rsBase = pstmt.executeQuery();
            rs = new ResultSetWrap(rsBase);
            Map record = new HashMap();

            //検索結果をBOに格納
            if (rs.next()) {
                record.put(EPCContactListResBO.TAIOU_ID, rs.getString("A_TAIOU_ID"));
                record.put(EPCContactListResBO.KEIHOUSBT_CD,  new Integer(rs.getIntNull("A_KEIHOUSBT_CD")));
                record.put(EPCContactListResBO.BILL_ID, rs.getString("A_BILL_ID"));
                record.put(EPCContactListResBO.KEIHO_ID, rs.getString("A_KEIHO_ID"));
                record.put(EPCContactListResBO.REN_DEN_CD, new Integer(rs.getIntNull("A_REN_DEN_CD")));

                record.put(EPCContactListResBO.KEIZOKU_FLG, rs.getString("A_KEIZOKU_FLG"));

                // CW22-0171SI 修正開始
                //record.put(EPCContactListResBO.HATU_DT, rs.getString("A_HATU_DT"));
                //record.put(EPCContactListResBO.HUKU_DT, rs.getString("A_HUKU_DT"));
                //CWK2-0343PT 追加開始
                //record.put(EPCContactListResBO.KEIHODT_HA_SBT, new Integer(rs.getIntNull("A_KEIHODT_HA_SBT")));
                //record.put(EPCContactListResBO.KEIHODT_FU_SBT, new Integer(rs.getIntNull("A_KEIHODT_FU_SBT")));
                //CWK2-0343PT 追加終了
                record.put(EPCContactListResBO.SAI_HAT_DAT, rs.getString("A_SAI_TKEIHO_HAT_DT"));
                record.put(EPCContactListResBO.SAI_FUK_DAT, rs.getString("A_SAI_TKEIHO_FUK_DT"));
                record.put(EPCContactListResBO.SAI_HAT_DAT_SBT, new Integer(rs.getIntNull("A_SAI_TKEIHO_HAT_DT_SBT")));
                record.put(EPCContactListResBO.SAI_FUK_DAT_SBT, new Integer(rs.getIntNull("A_SAI_TKEIHO_FUK_DT_SBT")));
                // CW22-0171SI 修正開始
                record.put(EPCContactListResBO.REN_HAISN_ID, rs.getString("A_REN_HAISN_ID"));
                record.put(EPCContactListResBO.RENRAKU_KEY, rs.getString("A_RENRAKU_ID"));
                record.put(EPCContactListResBO.REN_HAISN_S_ID, rs.getString("A_REN_HAISN_S_ID"));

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

                // 実行者名称
                wkStr = rs.getString("A_JIKKOU_NM") == null ? "－" : rs.getString("A_JIKKOU_NM");
                record.put(EPCContactListResBO.JIKKOU_NM, wkStr);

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
                    if (rs.getString("A_AUTO_KBN_CD") != null && rs.getString("A_AUTO_KBN_CD_EX") == null) {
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

                // 県域名称
                wkStr = rs.getString("A_EIGYO_NM");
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
                wkStr = rs.getString("A_BILL_TA_NM") == null ? "－" : rs.getString("A_BILL_TA_NM");
                record.put(EPCContactListResBO.BILL_NM, wkStr);

                // ビル仮名称
                wkStr = rs.getString("A_BILL_KNM") == null ? "－" : rs.getString("A_BILL_KNM");
                record.put(EPCContactListResBO.BILL_KNM, wkStr);

                // ビルランクコード
                record.put(EPCContactListResBO.BLRANK_CD, new Integer(rs.getIntNull("A_BLRANK_CD")));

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

                //リストに検索結果を1件追加します。
                lst.add(record);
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
 * $Log: EPCContactListGetDetailInfoDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */