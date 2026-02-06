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
// v2_2-18 削除開始
//import jp.co.ntt_f.ops.common.constants.JohoKbnCdConstants;
//import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
//import jp.co.ntt_f.ops.common.constants.TaiouJyoutaiCdConstants;
//import jp.co.ntt_f.ops.common.constants.TaiouYusenCdConstants;
// v2_2-18 削除終了
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.epccontactlist.EPCContactListReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.epccontactlist.EPCContactListResBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 電力連絡先一覧表示ビル情報取得永続化データアクセスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/03/23 CWK2-0179SI3 対応。
 *            2006/04/11 CWK2-0343PT 対応。
 *            2006/07/05 CWK2-0264PT2 対応。
 *            2007/02/05 v2_2-18 変更。</p>
 *            2007/03/15 CW22-0171SI 修正。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝 初版
 * @author 2006/03/23 辻本 雅章 CWK2-0179 SI3 SQL改善
 * @author 2006/04/11 武正 貴嗣 CWK2-0343 PT 故障対応
 * @author 2006/07/05 武正 貴嗣 CWK2-0264 PT2 SQL改善
 * @author 2007/02/05 田中 正晃 v2_2-18 変更
 * @author 2007/03/15 寺下 真理子 CW22-0171SI 修正
 */
public class EPCContactListGetBillInfoDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EPCContactListGetBillInfoDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "電力連絡先一覧表示ビル情報取得永続化DAO";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    // CWK2-0179SI3 修正開始
    // CWK2-0264PT2 削除開始
////    /**
////     * ヒント句です。
////     */
////    private static final String HINT = DBUtil.createSelHint("",
////            "EPCContactListGetBillInfoDAO");
//    /**
//     * ヒント句 ( 01 ) です。
//     */
//    private static final String HINT_01
//            = DBUtil.createSelHint(
//                    "PUSH_SUBQ"
//                    + " INDEX(KEIHO E_KEIHO_N4)"
//                    + " INDEX(BILL E_KIKIBILL_N1)"
//                    + " INDEX(SC E_SC_N1)"
//                    + " INDEX(EIGYO E_EIGYO_N1)"
//                    + " USE_NL(KEIHO EIGYO SC BILL MASTER_BILLRANK TAIOU)"
//                    , "EPCContactListGetBillInfoDAO");
    // CWK2-0264PT2 削除終了

    /**
     * ヒント句 ( 02 ) です。
     */
    private static final String HINT_02 = "/*+ INDEX(E_MULTIPURP_CODE E_MULTIPURP_CODE_N1) */";

    // CWK2-0264PT2 削除開始
//    /**
//     * ヒント句 ( 03 ) です。
//     */
//    private static final String HINT_03 = "/*+ INDEX_SS(E_TAIOU E_TAIOU_N2) */";
    // CWK2-0264PT2 削除終了
    // CWK2-0179SI3 修正終了

    // CWK2-0264PT2 追加開始
    /**
     * ヒント句です。
     */
    private static final String HINT_NO_BILL_ID
            = DBUtil.createSelHint(
                    // v2_2-18 変更開始
                    " LEADING(AREA)"
                    + " INDEX(AREA E_BILTEIDEN_MNG_U1)"
                    //"INDEX(KEIHO E_KEIHO_N4)"
                    //+ " INDEX(TAIOU E_TAIOU_N5)"
                    + " INDEX(TAIOU E_TAIOU_N6)"
                    // v2_2-18 変更終了
                    + " INDEX(BILL E_KIKIBILL_N1)"
                    + " INDEX(SC E_SC_N1)"
                    + " INDEX(EIGYO E_EIGYO_N1)"
                    + " USE_NL(EIGYO SC BILL MASTER_BILLRANK TAIOU)"
                    , "EPCContactListGetBillInfoDAO");

    // v2_2-18 削除開始
    ///**
    // * ヒント句 (ビルIDが存在する場合) です。
    // */
    //private static final String HINT_BILL_ID
            //= DBUtil.createSelHint(
                    //"INDEX(KEIHO E_KEIHO_N5)"
                    //+ " INDEX(TAIOU E_TAIOU_N5)"
                    //+ " INDEX(BILL E_KIKIBILL_N1)"
                    //+ " INDEX(SC E_SC_N1)"
                    //+ " INDEX(EIGYO E_EIGYO_N1)"
                    //+ " USE_NL(EIGYO SC BILL MASTER_BILLRANK TAIOU)"
                    //, "EPCContactListGetBillInfoDAO");
    //// CWK2-0264PT2 追加終了
    // v2_2-18 削除終了
    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(EPCContactListGetBillInfoDAO.class);

    /**
     * 検索用の SQL 文です。
     */
    // CWK2-0264PT2 修正開始
//    private static final String SELECT_SQL = "SELECT "
    private static final String SELECT_SQL =
            // CWK2-0179SI3 修正開始
//            + HINT
//            + HINT_01
            // CWK2-0179SI3 修正終了
//            + " KEIHO.A_KEIHO_ID,"                      // 警報ＩＤ
            // v2_2-18 変更開始
              //" KEIHO.A_KEIHO_ID,"                      // 警報ＩＤ
    // CWK2-0264PT2 修正終了
            //+ " KEIHO.A_SITEN_CD,"                      // ブロック支店ＣＤ
            //+ " KEIHO.A_SC_CD,"                         // サービスセンタＣＤ
            //+ " KEIHO.A_BILL_ID,"                       // ビルID
            //+ " KEIHO.A_BLRANK_CD,"                     // ビルランクＣＤ
            " AREA.A_SYO_TKEIHO_HAT_ID,"                  // 初回停電警報ＩＤ
            + " BILL.A_SITEN_CD,"                         // ブロック支店ＣＤ
            + " BILL.A_EIGYO_CD,"                         // 県域支店ＣＤ
            + " BILL.A_SC_CD,"                            // サービスセンタＣＤ
            + " BILL.A_BLRANK_CD,"                        // ビルランクＣＤ
            // CWK2-0343PT 修正開始
            //+ " KEIHO.A_KEIHODT_SBT, "                  // 警報日時識別
            // CWK2-0343PT 修正終了
            //CW22-0171SI 削除行
            //+ " AREA.A_SYO_TKEIHO_HAT_DT_SBT,"          // 初回警報日時識別
            + " TO_CHAR(AREA.A_SAI_TKEIHO_HAT_DT,"
            + " 'YYYY/MM/DD HH24:MI:SS') "
            + " AS A_SAI_TKEIHO_HAT_DT,"                // 最新発生日時
            + " AREA.A_SAI_TKEIHO_HAT_DT_SBT,"          // 最新発生日時識別
            + " TO_CHAR(AREA.A_SAI_TKEIHO_FUK_DT,"
            + " 'YYYY/MM/DD HH24:MI:SS') "
            + " AS A_SAI_TKEIHO_FUK_DT,"                // 最新復旧日時
            + " AREA.A_SAI_TKEIHO_FUK_DT_SBT,"          // 最新復旧日時識別

            //+ " CASE WHEN TAIOU.A_HATU_DT IS NOT NULL"
            //+ "      THEN TO_CHAR(TAIOU.A_HATU_DT,  'YYYY/MM/DD HH24:MI')"
            //+ "      ELSE TO_CHAR(KEIHO.A_KHATU_DT, 'YYYY/MM/DD HH24:MI') "
            //+ "      END AS A_HATU_DT, "
            //CW22-0171SI 削除行
            //+ " TO_CHAR(AREA.A_SYO_TKEIHO_HAT_DT,'YYYY/MM/DD HH24:MI:SS') AS A_HATU_DT,"

            + " TAIOU.A_TAIOU_ID,"                      // 対応ID

            + " EIGYO.A_EIGYO_NM, "
            + " EIGYO.A_EIGYO_CD As A_EIGYO_CD_EX, "
            //+ " KEIHO.A_EIGYO_CD, "

            + " SC.A_SC_NM, "
            + " SC.A_SC_CD As A_A_SC_CD_EX, "
            //+ " KEIHO.A_SC_CD, "

            + " BILL.A_BILL_NM, "                     // ビル名称
            + " BILL.A_BILL_KNM,"                     // ビル読み仮名名称
            //+ " BILL.A_BILL_ID As A_BILL_ID_EX,"
            //+ " KEIHO.A_BILL_ID,"                       // ビルID
            + " BILL.A_BILL_ID,"                      // ビルＩＤ

            + " MASTER_BILLRANK.A_BLRANK_NM, "
            + " MASTER_BILLRANK.A_BLRANK_CD As A_BLRANK_CD_EX"
            //+ " KEIHO.A_BLRANK_CD "
            // v2_2-18 変更終了

            // v2_2-18 修正開始
            + " FROM"
            //+ " FROM E_KEIHO KEIHO,"                    // 発生中警報
            // v2_2-18 修正終了
            + " E_EIGYO EIGYO, "                        // 県域支店
            + " E_SC SC, "                              // サービスセンタ
            + " E_KIKIBILL BILL, "                      // ビル
            // CWK2-0264 PT2 追加開始
            + " E_TAIOU TAIOU,"
            // CWK2-0264 PT2 追加終了
            // v2_2-18 追加開始
            + " E_BILTEIDEN_MNG AREA,"
            // v2_2-18 追加終了

            // 汎用コードマスタ
            // CWK2-0179SI3 修正開始
//            + " (SELECT TO_NUMBER(A_CODE_PROP) As A_BLRANK_CD, A_CODE_PROP_NM As A_BLRANK_NM "
            + " (SELECT "
            + HINT_02
            + " TO_NUMBER(A_CODE_PROP) As A_BLRANK_CD, A_CODE_PROP_NM As A_BLRANK_NM "
            // CWK2-0179SI3 修正終了
            + " FROM E_MULTIPURP_CODE WHERE A_MULTCODE_ID = '" + MultipurpCodeManager.BILL_RANK + "' "
            + " AND A_YUKO_FROM_DT <= SYSDATE  AND A_YUKO_END_DT > SYSDATE) MASTER_BILLRANK "
            // CWK2-0264 PT2 削除開始
            // CWK2-0179SI3 修正開始
//            + " (SELECT A_TAIOU_ID, "
//            + " (SELECT "
//            + HINT_03
//            + " A_TAIOU_ID, "
//            // CWK2-0179SI3 修正終了
//            + "         A_HATU_DT, "
//            + "         A_BILL_ID "
//            + "  FROM   E_TAIOU "
//            + "  WHERE  A_TAIOU_YUSEN_CD IN (" + TaiouYusenCdConstants.IMPORTANT + ", "
//                                               + TaiouYusenCdConstants.GENERAL + ") "
//            + "  AND    A_JOHOKBN_CD IN (" + JohoKbnCdConstants.BL_MONITOR_ON + ", "
//                                           + JohoKbnCdConstants.EXBIZ_MONITOR_ON + ") "
//            + "  AND    A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.POWER_FAILURE
//            + "  AND    A_TAIOU_JYOUTAI <> " + TaiouJyoutaiCdConstants.FIN + ") TAIOU "
            // CWK2-0264 PT2 削除終了

            // v2_2-18 修正開始
            + " WHERE EIGYO.A_EIGYO_CD(+) = BILL.A_EIGYO_CD "
            + " AND   SC.A_SC_CD(+) = BILL.A_SC_CD"
            + " AND   BILL.A_BILL_ID = AREA.A_BILL_ID"
            + " AND   MASTER_BILLRANK.A_BLRANK_CD(+) = BILL.A_BLRANK_CD"
            + " AND   EIGYO.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON
            + " AND   SC.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON
            + " AND   BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
            + " AND   TAIOU.A_KEIHO_ID(+) = AREA.A_SYO_TKEIHO_HAT_ID";

            //+ " WHERE EIGYO.A_EIGYO_CD(+) = KEIHO.A_EIGYO_CD "
            //+ " AND   EIGYO.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON
            //+ " AND   SC.A_SC_CD(+) = KEIHO.A_SC_CD "
            //+ " AND   SC.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON
            //+ " AND   BILL.A_BILL_ID(+) = KEIHO.A_BILL_ID "
            //+ " AND   BILL.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON
            //+ " AND   MASTER_BILLRANK.A_BLRANK_CD(+) = KEIHO.A_BLRANK_CD "
            //+ " AND   KEIHO.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.POWER_FAILURE
            // CWK2-0264 PT2 修正開始
//            + " AND   TAIOU.A_BILL_ID(+) = KEIHO.A_BILL_ID "
            //+ " AND   TAIOU.A_TAIOU_YUSEN_CD(+) < " + TaiouYusenCdConstants.PRESERVATION
            //+ " AND  (TAIOU.A_JOHOKBN_CD(+) >= " + JohoKbnCdConstants.BL_MONITOR_ON
            //+ " AND   TAIOU.A_JOHOKBN_CD(+) <= " + JohoKbnCdConstants.EXBIZ_MONITOR_ON
            //+ " AND   TAIOU.A_JOHOKBN_CD(+) <> " + JohoKbnCdConstants.BL_MONITOR_OFF + ") "
            //+ " AND   TAIOU.A_KEIHOUSBT_CD(+) = " + KeihouSbtCdConstants.POWER_FAILURE
            //+ " AND   TAIOU.A_TAIOU_JYOUTAI(+) <> " + TaiouJyoutaiCdConstants.FIN
            //+ " AND   TAIOU.A_BILL_ID(+) = KEIHO.A_BILL_ID "
            //+ " AND   TAIOU.A_HATU_DT(+) >= TRUNC(KEIHO.A_KHATU_DT) "
            //+ " AND   TAIOU.A_HATU_DT(+) < TRUNC(KEIHO.A_KHATU_DT) + 1 ";
            //+ " AND   TAIOU.A_HATU_DT(+) >= TRUNC(AREA.A_SYO_TKEIHO_HAT_DT) "
            //+ " AND   TAIOU.A_HATU_DT(+) < TRUNC(AREA.A_SYO_TKEIHO_HAT_DT) + 1 ";
            // v2_2-18 修正終了
//            + " AND   TO_CHAR(TAIOU.A_HATU_DT(+), 'YYYY/MM/DD') = TO_CHAR(KEIHO.A_KHATU_DT, 'YYYY/MM/DD')";
            // CWK2-0264 PT2 修正終了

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
            //SQLを実行します。

            List srchInfo = req.getSrchInfo();

            // CWK2-0264PT2 修正開始
//            StringBuffer sql = new StringBuffer(SELECT_SQL);
            StringBuffer sql = new StringBuffer();
            sql.append("SELECT");
            // v2_2-18 変更開始
            sql.append(HINT_NO_BILL_ID);
            //if (srchInfo != null && srchInfo.size() > 0) {
                //Map wkmap = (Map) srchInfo.get(0);
                //String hintBill = (String) wkmap.get(EPCContactListResBO.BILL_ID);
                // ヒント句を設定します。
                //if (hintBill != null && !"".equals(hintBill)) {
                    //sql.append(HINT_BILL_ID);
                //} else {
                    //sql.append(HINT_NO_BILL_ID);
                //}
            //} else {
                //sql.append(HINT_NO_BILL_ID);
            //}
            // v2_2-18 変更終了
            sql.append(SELECT_SQL);

            // 検索条件を追加します。
            if (srchInfo != null && srchInfo.size() > 0) {
                sql.append(" AND  (");
                for (int i = 0; i < srchInfo.size(); i++) {
                    Map wkmap = (Map) srchInfo.get(i);
                    String sitenId = wkmap.get(EPCContactListResBO.SITEN_CD)
                            .toString();
                    String eigyoId = wkmap.get(EPCContactListResBO.EIGYO_CD)
                            .toString();
                    String scId = wkmap.get(EPCContactListResBO.SC_CD)
                            .toString();
                    String billId = (String) wkmap
                            .get(EPCContactListResBO.BILL_ID);

                    if (i == 0) {
                        sql.append(" (");
                    } else {
                        sql.append(" OR (");
                    }

                    boolean headFlg = true;
                    // ビルIDまで存在する場合：
                    if (billId != null && billId.trim().length() > 0) {
                        if (!headFlg) {
                            sql.append(" AND ");
                        }
                        headFlg = false;
                        // v2_2-18 変更開始
                        //sql.append(" KEIHO.A_BILL_ID = '").append(billId.trim() + "'");
                        sql.append(" BILL.A_BILL_ID = '").append(billId.trim() + "'");
                        // v2_2-18 変更終了
                    }

                    // サービスセンターIDまで存在する場合：
                    if (scId != null && scId.trim().length() > 0) {
                        if (!headFlg) {
                            sql.append(" AND ");
                        }
                        headFlg = false;
                        // v2_2-18 変更開始
                        //sql.append(" KEIHO.A_SC_CD = ").append(scId.trim());
                        sql.append(" BILL.A_SC_CD = ").append(scId.trim());
                        // v2_2-18 変更終了
                    }

                    // 県域IDまで存在する場合：
                    if (eigyoId != null && eigyoId.trim().length() > 0) {
                        if (!headFlg) {
                            sql.append(" AND ");
                        }
                        headFlg = false;
                        // v2_2-18 変更開始
                        //sql.append(" KEIHO.A_EIGYO_CD = ").append(eigyoId.trim());
                        sql.append(" BILL.A_EIGYO_CD = ").append(eigyoId.trim());
                        // v2_2-18 変更終了
                    }

                    // エリアまで存在する場合：
                    if (sitenId != null && sitenId.trim().length() > 0) {
                        if (!headFlg) {
                            sql.append(" AND ");
                        }
                        headFlg = false;
                        // v2_2-18 変更開始
                        //sql.append(" KEIHO.A_SITEN_CD = ").append(sitenId.trim());
                        sql.append(" BILL.A_SITEN_CD = ").append(sitenId.trim());
                        // v2_2-18 変更終了
                    }
                    sql.append(") ");
                }
                sql.append(") ");
            }

            pstmt = conn.prepareStatement(sql.toString());

            //検索を実行
            rsBase = pstmt.executeQuery();
            rs = new ResultSetWrap(rsBase);

            //検索結果をBOに格納
            while (rs.next()) {
                Map record = new HashMap();

                record.put(EPCContactListResBO.TAIOU_ID, rs.getString("A_TAIOU_ID"));
                // v2_2-18 変更開始
                //record.put(EPCContactListResBO.KEIHO_ID, rs.getString("A_KEIHO_ID"));
                record.put(EPCContactListResBO.KEIHO_ID, rs.getString("A_SYO_TKEIHO_HAT_ID"));
                record.put(EPCContactListResBO.SITEN_CD, new Integer(rs.getIntNull("A_SITEN_CD")));
                record.put(EPCContactListResBO.EIGYO_CD, new Integer(rs.getIntNull("A_EIGYO_CD")));
                record.put(EPCContactListResBO.SC_CD, new Integer(rs.getIntNull("A_SC_CD")));
                record.put(EPCContactListResBO.BILL_ID, rs.getString("A_BILL_ID"));
                record.put(EPCContactListResBO.BLRANK_CD, new Integer(rs.getIntNull("A_BLRANK_CD")));
                // CW22-0171SI 削除行
                //record.put(EPCContactListResBO.HATU_DT, rs.getString("A_HATU_DT"));
                // CWK2-0343PT 修正開始
                //record.put(EPCContactListResBO.KEIHODT_HA_SBT, new Integer(rs.getIntNull("A_KEIHODT_SBT")));
                                                                                            // 警報日時識別
                // CWK2-0343PT 修正終了

                // 初回警報日時識別をセット
                // CW22-0171SI 削除行
                //record.put(EPCContactListResBO.KEIHODT_HA_SBT, new Integer(rs.getIntNull("A_SYO_TKEIHO_HAT_DT_SBT")));

                // 最新発生日時をセット
                record.put(EPCContactListResBO.SAI_HAT_DAT, rs.getString("A_SAI_TKEIHO_HAT_DT"));
                // 最新発生日時識別をセット
                record.put(EPCContactListResBO.SAI_HAT_DAT_SBT, new Integer(rs.getIntNull("A_SAI_TKEIHO_HAT_DT_SBT")));
                // 最新復旧日時をセット
                record.put(EPCContactListResBO.SAI_FUK_DAT, rs.getString("A_SAI_TKEIHO_FUK_DT"));
                // 最新復旧日時識別をセット
                record.put(EPCContactListResBO.SAI_FUK_DAT_SBT, new Integer(rs.getIntNull("A_SAI_TKEIHO_FUK_DT_SBT")));
                // v2_2-18 変更終了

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
                    // v2_2-18 変更開始
                    if (rs.getString("A_BILL_ID") != null) {
                    //if (rs.getString("A_BILL_ID") != null && rs.getString("A_BILL_ID_EX") == null) {
                    // v2_2-18 変更終了
                        wkStr = "？？？？？？？？？？？？";
                    } else {
                        wkStr = "－";
                    }
                }
                record.put(EPCContactListResBO.BILL_NM, wkStr);

                // ビル仮名称
                wkStr = rs.getString("A_BILL_KNM");
                if (wkStr == null) {
                    if (rs.getString("A_BILL_NM") != null) {
                        if (rs.getString("A_BILL_ID") != null && rs.getString("A_BILL_ID_EX") == null) {
                            wkStr = "？？？？？？？？？？？？？？？？？？？？？？？？？？？？？？";
                        } else {
                            wkStr = "－";
                        }
                    }
                }
                record.put(EPCContactListResBO.BILL_KNM, wkStr);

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
 * $Log: EPCContactListGetBillInfoDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */