package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdisp;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.TikiTansiSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.IEngStrgbatInfoGetBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 運転時間情報取得永続化データアクセスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/12/13 CWK2-0268PT 対応。
 *            2006/04/05 CWK2-0123SI4, CWK2-0125SI4 対応。
 *            2006/06/19 CWK2-0136PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2006/04/05 伊藤正顕 CWK2-0123SI4 故障改修
 * @author 2006/06/19 伊藤正顕 CWK2-0136PT2 故障改修
 */
public class OpeTimeInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeTimeInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "運転時間情報取得";

    /**
     * ヒント句です。
     */
    //CWK2-0123SI4, CWK2-0125SI4 行修正
    //private static final String HINT = DBUtil.createSelHint("", "OpeTimeInfoGetDAO");
    private static final String HINT = DBUtil.createSelHint(
            "USE_NL(U C)  INDEX(U E_UNTEN_TM_N1)  INDEX(C E_MULTIPURP_CODE_P )", "OpeTimeInfoGetDAO");

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(OpeTimeInfoGetDAO.class);

    /**
     * 「エンジン」を表すエンジン・蓄電池CDの上1桁です。
     */
    private static final String ENGBATSBTCD_ENGINE = "E";

    /**
     * 「蓄電池」を表すエンジン・蓄電池CDの上1桁です。
     */
    private static final String ENGBATSBTCD_BATTERY = "B";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public OpeTimeInfoGetDAO(String newUserId) {

        super(FUNCTION_NAME, newUserId);

    }


    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        // エンジン・蓄電池情報取得実行パラメータ
        IEngStrgbatInfoGetBO paramBO = (IEngStrgbatInfoGetBO) bo;

        StringBuffer sql = new StringBuffer();

        //CWK2-0123SI4, CWK2-0125SI4 修正開始
//        sql.append("SELECT ");
//        sql.append(HINT);
//        sql.append(" U.A_SOTI_ID SOTI_ID");
//        sql.append(", SUBSTR(U.A_ENGBATSBT_CD, 1, 1) ENGBATSBT_CD");
//        sql.append(", U.A_SOUCHI_COND SOUCHI_COND");
//        sql.append(", U.A_UNTEN_DT UNTEN_DT");
//        sql.append(", U.A_UNTEN_IM_TM UNTEN_IM_TM");
//        sql.append(", NVL(C.A_CODE_PROP1, '？？？？？？？？？？') CODE_PROP1");
//        sql.append(", NVL(C.A_CODE_PROP2, '？？？？') CODE_PROP2");
//        sql.append(" FROM");
//        sql.append(" E_UNTEN_TM U");
//        sql.append(", E_MULTIPURP_CODE C");
//
//        if (paramBO.isNeededSisnkai()) {
//            // 資産管理会社条件要の場合
//            sql.append(", E_SOTI S");
//        }
//        sql.append(" WHERE");
//        sql.append(" U.A_BILL_ID = ?");
//        sql.append(" AND (U.A_ENGBATSBT_CD LIKE '" + ENGBATSBTCD_ENGINE + "%'");
//        sql.append("      OR U.A_ENGBATSBT_CD LIKE '" + ENGBATSBTCD_BATTERY + "%')");
//        if (paramBO.getDivId() != null && paramBO.getDivId().length > 0) {
//            // 監視装置IDが設定されている場合
//            sql.append(" AND U.A_SOTI_ID IN (");
//            for (int i = 0; i < paramBO.getDivId().length; i++) {
//                if (i > 0) {
//                    sql.append(", ");
//                }
//                sql.append("?");
//            }
//            sql.append(")");
//        }
//        sql.append(" AND C.A_MULTCODE_ID(+) = " + MultipurpCodeManager.ENGINE_BATTERY_TIME);
//        sql.append(" AND C.A_CODE_PROP(+) = SUBSTR(U.A_ENGBATSBT_CD, 1, 1)");
//        sql.append(" AND C.A_YUKO_FROM_DT(+) <= SYSDATE");
//        sql.append(" AND C.A_YUKO_END_DT(+) > SYSDATE");
//        if (paramBO.isCustomerUser()) {
//            // お客様ユーザの場合
//            sql.append(" AND EXISTS(");
//            sql.append(" SELECT 1 FROM E_KANSI_TIKISBT KT");
//            sql.append(" WHERE KT.A_TERM_ID = ?");
//            sql.append(" AND KT.A_USERKBN_CD = "
//                + UserDivCdConstants.CUSTOMER_USER);
//            sql.append(" AND KT.A_TIKITANSISBT_CD = "
//                + TikiTansiSbtCdConstants.ENGINE_OPERATION);
//            sql.append(")");
//        }
//        if (paramBO.isNeededSisnkai()) {
//            // 資産管理会社条件要の場合
//            sql.append(" AND S.A_SOTI_ID = U.A_SOTI_ID");
//            sql.append(" AND S.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
//
//            sql.append(" AND EXISTS(");
//            sql.append(" SELECT 1 FROM E_OK_KAN_SET_SISN CK");
//            sql.append(" WHERE CK.A_TERM_ID = ?");
//            sql.append(" AND CK.A_SISNKAI_CD = S.A_SISNKAI_CD");
//            sql.append(")");
//        }

        // 【パターン 1】ビル配下のエンジン運転時間情報
        createPattern1(paramBO, sql);
        //CWK2-0123SI4, CWK2-0125SI4 行修正
        //sql.append(" UNION ");
        sql.append(" UNION ALL ");

        // 【パターン 2】ビル配下の蓄電池放電時間情報
        createPattern2(paramBO, sql);
        //CWK2-0123SI4, CWK2-0125SI4 修正終了

        sql.append(" ORDER BY SOTI_ID, ENGBATSBT_CD DESC");

        return sql.toString();
    }


    /**
     * <p>[概 要] 【パターン 1】ビル配下のエンジン運転時間情報のSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0123SI4, CWK2-0125SI4対応により追加。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createPattern1(IEngStrgbatInfoGetBO paramBO, StringBuffer sql) {

        sql.append("SELECT ");
        sql.append(HINT);
        sql.append(" U.A_SOTI_ID SOTI_ID");
        sql.append(", SUBSTR(U.A_ENGBATSBT_CD, 1, 1) ENGBATSBT_CD");
        sql.append(", U.A_SOUCHI_COND SOUCHI_COND");
        sql.append(", U.A_UNTEN_DT UNTEN_DT");
        sql.append(", U.A_UNTEN_IM_TM UNTEN_IM_TM");
        sql.append(", NVL(C.A_CODE_PROP1, '？？？？？？？？？？') CODE_PROP1");
        sql.append(", NVL(C.A_CODE_PROP2, '？？？？') CODE_PROP2");
        //CWK2-0136PT2 追加開始
        sql.append(", K.A_KEIHO_ID KEIHO_ID");
        //CWK2-0136PT2 追加終了
        sql.append(" FROM");
        sql.append(" E_UNTEN_TM U");
        sql.append(", E_MULTIPURP_CODE C");
        //CWK2-0136PT2 追加開始
        sql.append(", E_KEIHO K");
        //CWK2-0136PT2 追加終了

        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(", E_SOTI S");
        }
        sql.append(" WHERE");
        sql.append(" U.A_BILL_ID = ?");
        sql.append(" AND U.A_ENGBATSBT_CD like '" + ENGBATSBTCD_ENGINE + "%'");
        if (paramBO.getDivId() != null && paramBO.getDivId().length > 0) {
            // 監視装置IDが設定されている場合
            sql.append(" AND U.A_SOTI_ID IN (");
            for (int i = 0; i < paramBO.getDivId().length; i++) {
                if (i > 0) {
                    sql.append(", ");
                }
                sql.append("?");
            }
            sql.append(")");
        }
        sql.append(" AND C.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.ENGINE_BATTERY_TIME + "'");
        sql.append(" AND C.A_CODE_PROP(+) = SUBSTR(U.A_ENGBATSBT_CD, 1, 1)");
        sql.append(" AND C.A_YUKO_FROM_DT(+) <= SYSDATE");
        sql.append(" AND C.A_YUKO_END_DT(+) > SYSDATE");
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            sql.append(" AND EXISTS(");
            sql.append(" SELECT 1 FROM E_KANSI_TIKISBT KT");
            sql.append(" WHERE KT.A_TERM_ID = ?");
            sql.append(" AND KT.A_USERKBN_CD = "
                + UserDivCdConstants.CUSTOMER_USER);
            sql.append(" AND KT.A_TIKITANSISBT_CD = "
                + TikiTansiSbtCdConstants.ENGINE_OPERATION);
            sql.append(")");
        }
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND S.A_SOTI_ID = U.A_SOTI_ID");
            sql.append(" AND S.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);

            sql.append(" AND EXISTS(");
            sql.append(" SELECT 1 FROM E_OK_KAN_SET_SISN CK");
            sql.append(" WHERE CK.A_TERM_ID = ?");
            sql.append(" AND CK.A_SISNKAI_CD = S.A_SISNKAI_CD");
            sql.append(")");
        }
        //CWK2-0136PT2 追加開始
        sql.append(" AND K.A_SOTI_ID (+) = U.A_SOTI_ID ");
        sql.append(" AND K.A_TIKITANSISBT_CD (+) = " + TikiTansiSbtCdConstants.ENGINE_OPERATION);
        //CWK2-0136PT2 追加終了
    }


    /**
     * <p>[概 要] 【パターン 2】ビル配下の蓄電池放電時間情報のSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0123SI4, CWK2-0125SI4対応により追加。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createPattern2(IEngStrgbatInfoGetBO paramBO, StringBuffer sql) {

        sql.append("SELECT ");
        sql.append(HINT);
        sql.append(" U.A_SOTI_ID SOTI_ID");
        sql.append(", SUBSTR(U.A_ENGBATSBT_CD, 1, 1) ENGBATSBT_CD");
        sql.append(", U.A_SOUCHI_COND SOUCHI_COND");
        sql.append(", U.A_UNTEN_DT UNTEN_DT");
        sql.append(", U.A_UNTEN_IM_TM UNTEN_IM_TM");
        sql.append(", NVL(C.A_CODE_PROP1, '？？？？？？？？？？') CODE_PROP1");
        sql.append(", NVL(C.A_CODE_PROP2, '？？？？') CODE_PROP2");
        //CWK2-0136PT2 追加開始
        sql.append(", K.A_KEIHO_ID KEIHO_ID");
        //CWK2-0136PT2 追加終了
        sql.append(" FROM");
        sql.append(" E_UNTEN_TM U");
        sql.append(", E_MULTIPURP_CODE C");
        //CWK2-0136PT2 追加開始
        sql.append(", E_KEIHO K");
        //CWK2-0136PT2 追加終了

        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(", E_SOTI S");
        }
        sql.append(" WHERE");
        sql.append(" U.A_BILL_ID = ?");
        sql.append(" AND U.A_ENGBATSBT_CD like '" + ENGBATSBTCD_BATTERY + "%'");
        if (paramBO.getDivId() != null && paramBO.getDivId().length > 0) {
            // 監視装置IDが設定されている場合
            sql.append(" AND U.A_SOTI_ID IN (");
            for (int i = 0; i < paramBO.getDivId().length; i++) {
                if (i > 0) {
                    sql.append(", ");
                }
                sql.append("?");
            }
            sql.append(")");
        }
        sql.append(" AND C.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.ENGINE_BATTERY_TIME + "'");
        sql.append(" AND C.A_CODE_PROP(+) = SUBSTR(U.A_ENGBATSBT_CD, 1, 1)");
        sql.append(" AND C.A_YUKO_FROM_DT(+) <= SYSDATE");
        sql.append(" AND C.A_YUKO_END_DT(+) > SYSDATE");
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            sql.append(" AND EXISTS(");
            sql.append(" SELECT 1 FROM E_KANSI_TIKISBT KT");
            sql.append(" WHERE KT.A_TERM_ID = ?");
            sql.append(" AND KT.A_USERKBN_CD = "
                + UserDivCdConstants.CUSTOMER_USER);
            sql.append(" AND KT.A_TIKITANSISBT_CD = "
                + TikiTansiSbtCdConstants.BATTERY_DISCHARGE);
            sql.append(")");
        }
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND S.A_SOTI_ID = U.A_SOTI_ID");
            sql.append(" AND S.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);

            sql.append(" AND EXISTS(");
            sql.append(" SELECT 1 FROM E_OK_KAN_SET_SISN CK");
            sql.append(" WHERE CK.A_TERM_ID = ?");
            sql.append(" AND CK.A_SISNKAI_CD = S.A_SISNKAI_CD");
            sql.append(")");
        }
        //CWK2-0136PT2 追加開始
        sql.append(" AND K.A_SOTI_ID (+) = U.A_SOTI_ID ");
        sql.append(" AND K.A_TIKITANSISBT_CD (+) = " + TikiTansiSbtCdConstants.BATTERY_DISCHARGE);
        //CWK2-0136PT2 追加終了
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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo) throws SQLException {

        IEngStrgbatInfoGetBO paramBO = (IEngStrgbatInfoGetBO) bo;

        int index = 1;

        //CWK2-0123SI4, CWK2-0125SI4 修正開始
//        ps.setString(index++, paramBO.getBillId());
//        if (paramBO.getDivId() != null && paramBO.getDivId().length > 0) {
//            // 監視装置IDが設定されている場合
//            for (int i = 0; i < paramBO.getDivId().length; i++) {
//                ps.setString(index++, paramBO.getDivId()[i]);
//            }
//        }
//        if (paramBO.isCustomerUser()) {
//            // お客様ユーザの場合
//            ps.setString(index++, paramBO.getTermId());
//        }
//        if (paramBO.isNeededSisnkai()) {
//            // 資産管理会社条件要の場合
//            ps.setString(index++, paramBO.getTermId());
//        }

        // パターン 1
        ps.setString(index++, paramBO.getBillId());
        if (paramBO.getDivId() != null && paramBO.getDivId().length > 0) {
            // 監視装置IDが設定されている場合
            for (int i = 0; i < paramBO.getDivId().length; i++) {
                ps.setString(index++, paramBO.getDivId()[i]);
            }
        }
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            ps.setString(index++, paramBO.getTermId());
        }
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            ps.setString(index++, paramBO.getTermId());
        }

        // パターン 2
        ps.setString(index++, paramBO.getBillId());
        if (paramBO.getDivId() != null && paramBO.getDivId().length > 0) {
            // 監視装置IDが設定されている場合
            for (int i = 0; i < paramBO.getDivId().length; i++) {
                ps.setString(index++, paramBO.getDivId()[i]);
            }
        }
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            ps.setString(index++, paramBO.getTermId());
        }
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            ps.setString(index++, paramBO.getTermId());
        }
        //CWK2-0123SI4, CWK2-0125SI4 修正終了

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 返す java.util.List の各エレメントは警報情報
     *            (EngStrgbatInfoBO) のみ設定されています。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        ArrayList list = new ArrayList();
        ResultSetWrap rsw = new ResultSetWrap(rs);

        while (rsw.next()) {

            OpeTimeInfoGetRsltBO opeTimeInfoBO = new OpeTimeInfoGetRsltBO();
            // 監視装置ID
            opeTimeInfoBO.setSotiId(rsw.getString("SOTI_ID"));
            // エンジン･蓄電池CD
            opeTimeInfoBO.setEngbatsbtCd(rsw.getString("ENGBATSBT_CD"));
            // 装置状態
            opeTimeInfoBO.setSouchiCond(rsw.getInt("SOUCHI_COND"));
            // 運転可能日時
            opeTimeInfoBO.setUntenDt(rsw.getTimestamp("UNTEN_DT"));
            // 運転可能初期時間(分)
            opeTimeInfoBO.setUntenImTm(rsw.getIntNull("UNTEN_IM_TM"));
            // 時間名称
            opeTimeInfoBO.setTimeNm(rsw.getString("CODE_PROP1"));
            // 算出不能名称
            opeTimeInfoBO.setNotComputableNm(rsw.getString("CODE_PROP2"));
            //CWK2-0136PT2 追加開始
            // 警報ID
            opeTimeInfoBO.setKeihoId(rsw.getLongNull("KEIHO_ID"));
            //CWK2-0136PT2 追加終了
            list.add(opeTimeInfoBO);
        }

        return list;
    }

}

/*
 * $Log: OpeTimeInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */