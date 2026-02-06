package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdisp;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMskPosFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
//CWK2-0105PT2 追加開始
import jp.co.ntt_f.ops.common.constants.SinsetuFlgConstants;
//CWK2-0105PT2 追加終了
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
//CWK2-0075SP 追加開始
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.EquipStatInfoBO;
//CWK2-0075SP 追加終了
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.IEquipInfoGetBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 設備状態情報取得永続化データアクセスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[履 歴] 2006/04/26 伊藤正顕 CWK2-0075SP対応。</p>
 *            2006/06/07 伊藤正顕 CWK2-0105PT2 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2006/04/26 伊藤正顕 CWK2-0075SP 故障改修
 * @author 2006/06/07 伊藤正顕 CWK2-0105PT2 故障改修
 */
public class EquipStatInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipStatInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "設備状態情報取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
        "EquipStatInfoGetDAO");


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public EquipStatInfoGetDAO(String newUserId) {

        super(FUNCTION_NAME, newUserId);

    }


    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBo 設備情報取得実行パラメータ
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject newBo) {

        IEquipInfoGetBO paramBO = (IEquipInfoGetBO) newBo;
        StringBuffer sql = new StringBuffer();

        sql.append("SELECT ");
        sql.append(HINT);
        sql.append(" SOTI_ID SOTI_ID");
        sql.append(" ,SUM(ALARM_MASK_NUM) ALARM_MASK_NUM");
        sql.append(" ,SUM(EQUIP_TEST_NUM) EQUIP_TEST_NUM");
        //CWK2-0105PT2 追加開始
        sql.append(" ,SUM(EQUIP_STAT_NEW) EQUIP_STAT_NEW");
        //CWK2-0105PT2 追加終了
        sql.append(" FROM");
        sql.append(" (");

        // （ア）警報マスク情報取得
        //     ビル配下の警報マスクが設定されている設備の監視装置ＩＤを取得する SQL を発行する。
        createPattern1(paramBO, sql);
        sql.append(" UNION ");

        // （イ）装置試験中情報取得
        //    ビル配下の試験中（ＤＴ）警報が発生している監視装置のＩＤを取得する SQL を発行する。
        createPattern2(paramBO, sql);

        //CWK2-0105PT2 追加開始
        // （ウ）装置試験中情報取得
        //    ビル配下の新設中試験モードフラグが”新設中”の監視装置のＩＤを取得する SQL を発行する。
        sql.append(" UNION ");
        createPattern3(paramBO, sql);
        //CWK2-0105PT2 追加終了

        sql.append(" ) S1 ");
        sql.append(" GROUP BY SOTI_ID");
        sql.append(" ORDER BY SOTI_ID");

        return sql.toString();
    }


    /**
     * <p>[概 要] 【パターン 1】ビル配下の警報マスク中の警報が発生している監視装置のSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createPattern1(IEquipInfoGetBO paramBO, StringBuffer sql) {

        sql.append(" SELECT");
        sql.append(HINT);
        sql.append(" SPM.A_SOTI_ID SOTI_ID");
        sql.append(" ,COUNT(SPM.A_SOTI_ID) ALARM_MASK_NUM");
        sql.append(" ,0 EQUIP_TEST_NUM");
        //CWK2-0105PT2 追加開始
        sql.append(" ,0 EQUIP_STAT_NEW");
        //CWK2-0105PT2 追加終了
        sql.append(" FROM");
        sql.append(" E_SOTI_POS_MNG SPM");
        sql.append(" WHERE");
        sql.append(" SPM.A_BILL_ID = ?");
        if (paramBO.getDivId() != null && paramBO.getDivId().length > 0) {
            // 監視装置IDが設定されている場合
            sql.append(" AND SPM.A_SOTI_ID IN (");
            for (int i = 0; i < paramBO.getDivId().length; i++) {
                if (i > 0) {
                    sql.append(", ");
                }
                sql.append("?");
            }
            sql.append(")");
        }
        sql.append(" AND SPM.A_KEIHO_MASK_POS_FLG = ");
        sql.append(KeihoMskPosFlgConstants.FLG_MSK);
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND");
            sql.append(" EXISTS(");
            sql.append(" SELECT 1 FROM ");
            sql.append(" E_SOTI S");
            sql.append(" ,E_OK_KAN_SET_SISN CK");
            sql.append(" WHERE");
            sql.append(" S.A_SOTI_ID = SPM.A_SOTI_ID");
            sql.append(" AND S.A_GENYOU_FLG = ");
            sql.append(GenyouFlgConstants.FLAG_ON);
            sql.append(" AND CK.A_TERM_ID = ?");
            sql.append(" AND CK.A_SISNKAI_CD = S.A_SISNKAI_CD");
            sql.append(" )");
        }
        sql.append(" GROUP BY SPM.A_SOTI_ID ");

    }

    /**
     * <p>[概 要] 【パターン 2】ビル配下の試験中（DT）警報が発生している監視装置のSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createPattern2(IEquipInfoGetBO paramBO, StringBuffer sql) {

        sql.append("SELECT ");
        sql.append(HINT);
        sql.append(" K.A_SOTI_ID SOTI_ID ");
        sql.append(" ,0 ALARM_MASK_NUM   ");
        sql.append(" ,COUNT(K.A_KEIHO_ID) EQUIP_TEST_NUM");
        //CWK2-0105PT2 追加開始
        sql.append(" ,0 EQUIP_STAT_NEW");
        //CWK2-0105PT2 追加終了
        sql.append(" FROM");
        sql.append(" E_KEIHO K");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" ,E_SOTI S");
            sql.append(" ,E_OK_KAN_SET_SISN CK");
        }
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            sql.append(" ,E_KANSI_KEIHOSBT KKS");
        }
        sql.append(" WHERE");
        sql.append(" K.A_BILL_ID = ?");
        if (paramBO.getDivId() != null && paramBO.getDivId().length > 0) {
            // 監視装置IDが設定されている場合
            sql.append(" AND K.A_SOTI_ID IN (");
            for (int i = 0; i < paramBO.getDivId().length; i++) {
                if (i > 0) {
                    sql.append(", ");
                }
                sql.append("?");
            }
            sql.append(")");
        }
        sql.append(" AND K.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.DT);
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND S.A_SOTI_ID = K.A_SOTI_ID");
            sql.append(" AND S.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
            sql.append(" AND CK.A_TERM_ID = ?");
            sql.append(" AND CK.A_SISNKAI_CD = S.A_SISNKAI_CD");
        }
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            sql.append(" AND KKS.A_TERM_ID = ?");
            sql.append(" AND KKS.A_USERKBN_CD = " + UserDivCdConstants.CUSTOMER_USER);
            sql.append(" AND KKS.A_KEIHOUSBT_CD = K.A_KEIHOUSBT_CD");
        }
        sql.append(" GROUP BY K.A_SOTI_ID");

    }

    /**
     * <p>[概 要] 【パターン 3】ビル配下の新設中試験モードフラグが”新設中”の監視装置のSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0105PT2対応により追加。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createPattern3(IEquipInfoGetBO paramBO, StringBuffer sql) {

        sql.append("SELECT ");
        sql.append(HINT);
        sql.append(" SO.A_SOTI_ID SOTI_ID ");
        sql.append(" ,0 ALARM_MASK_NUM   ");
        sql.append(" ,0 EQUIP_TEST_NUM");
        sql.append(" ,COUNT(SO.A_SOTI_ID) EQUIP_STAT_NEW");

        sql.append(" FROM");
        sql.append(" E_SOTI SO");

        sql.append(" WHERE");
        sql.append(" SO.A_BILL_ID = ?");
        if (paramBO.getDivId() != null && paramBO.getDivId().length > 0) {
            // 監視装置IDが設定されている場合
            sql.append(" AND SO.A_SOTI_ID IN (");
            for (int i = 0; i < paramBO.getDivId().length; i++) {
                if (i > 0) {
                    sql.append(", ");
                }
                sql.append("?");
            }
            sql.append(")");
        }
        sql.append(" AND SO.A_SINSETU_FLG = " + SinsetuFlgConstants.FLAG_ON);
        sql.append(" AND SO.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND");
            sql.append(" EXISTS(");
            sql.append(" SELECT 1 FROM ");
            sql.append(" E_OK_KAN_SET_SISN CK");
            sql.append(" WHERE");
            sql.append(" CK.A_TERM_ID = ?");
            sql.append(" AND CK.A_SISNKAI_CD = SO.A_SISNKAI_CD");
            sql.append(" )");
        }
        sql.append(" GROUP BY SO.A_SOTI_ID");

    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] static フィールド SQL の "?" を bo から設定します。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps,
        IBusinessObject bo) throws SQLException {

        IEquipInfoGetBO paramBO = (IEquipInfoGetBO) bo;

        int index = 1;

        // パターン 1
        ps.setString(index++, paramBO.getBillId());

        if (paramBO.getDivId() != null && paramBO.getDivId().length > 0) {
            // 監視装置IDが設定されている場合
            for (int i = 0; i < paramBO.getDivId().length; i++) {
                ps.setString(index++, paramBO.getDivId()[i]);
            }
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
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            ps.setString(index++, paramBO.getTermId());
        }
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            ps.setString(index++, paramBO.getTermId());
        }

        //CWK2-0105PT2 追加開始
        // パターン 3
        ps.setString(index++, paramBO.getBillId());
        if (paramBO.getDivId() != null && paramBO.getDivId().length > 0) {
            // 監視装置IDが設定されている場合
            for (int i = 0; i < paramBO.getDivId().length; i++) {
                ps.setString(index++, paramBO.getDivId()[i]);
            }
        }
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            ps.setString(index++, paramBO.getTermId());
        }
        //CWK2-0105PT2 追加終了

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

        ArrayList list = new ArrayList();
        ResultSetWrap rsw = new ResultSetWrap(rs);

        while (rsw.next()) {
            //CWK2-0075SP 修正開始
//            EquipStatInfoGetRsltBO equipStatInfoGetRsltBO = new EquipStatInfoGetRsltBO();
//            // 監視装置ＩＤ
//            equipStatInfoGetRsltBO.setSotiId(rsw.getString("SOTI_ID"));
//            // 合計（警報マスク中件数）
//            equipStatInfoGetRsltBO.setAlarmMaskNum(rsw.getIntNull("ALARM_MASK_NUM"));
//            // 合計（装置試験中件数）
//            equipStatInfoGetRsltBO.setEquipTestNum(rsw.getIntNull("EQUIP_TEST_NUM"));
//            list.add(equipStatInfoGetRsltBO);

            EquipStatInfoBO equipStatInfoBO = new EquipStatInfoBO();
            // 監視装置ＩＤ
            equipStatInfoBO.setSotiId(rsw.getString("SOTI_ID"));
            // 合計（警報マスク中件数）
            equipStatInfoBO.setAlarmMaskNum(rsw.getIntNull("ALARM_MASK_NUM") == 0
                    ? EquipStatInfoBO.FLG_OFF : EquipStatInfoBO.FLG_ON);
            // 合計（装置試験中件数）
            equipStatInfoBO.setEquipTestNum(rsw.getIntNull("EQUIP_TEST_NUM") == 0
                    ? EquipStatInfoBO.FLG_OFF : EquipStatInfoBO.FLG_ON);

            //CWK2-0105PT2 追加開始
            // 設備状態(新設中)
            equipStatInfoBO.setEquipStatNew(rsw.getIntNull("EQUIP_STAT_NEW") == 0
                    ? EquipStatInfoBO.FLG_OFF : EquipStatInfoBO.FLG_ON);
            //CWK2-0105PT2 追加終了

            list.add(equipStatInfoBO);
            //CWK2-0075SP 修正終了
        }
        return list;
    }



}

/*
 * $Log: EquipStatInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */