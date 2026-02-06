package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdisp;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
//CWK2-0333PT 削除開始
//import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
//import jp.co.ntt_f.ops.common.constants.TidenEngSbtConstants;
//CWK2-0333PT 削除終了
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.BilStatPowerfailMaskExistGetRsltBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.IComAlarmBilStatGetBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] ビル状態（特定作業・停電マスク中）有無取得永続化データアクセスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/03/31 CWK2-0333PT 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2006/03/31 伊藤正顕 CWK2-0333PT 故障改修
 */
public class BilStatPowerfailMaskExistGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BilStatPowerfailMaskExistGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ビル状態（特定作業・停電マスク中）有無取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
                                                "BilStatPowerfailMaskExistGetDAO");

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(BilStatPowerfailMaskExistGetDAO.class);


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public BilStatPowerfailMaskExistGetDAO(String newUserId) {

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

        IComAlarmBilStatGetBO paramBO = (IComAlarmBilStatGetBO) bo;

        StringBuffer sql = new StringBuffer();
        sql.append("SELECT ");
        sql.append(HINT);
        sql.append(" BP.A_TIDENMSK_POS_FLG");
        sql.append(" FROM");
        sql.append(" E_BLPOS BP");
        sql.append(" WHERE");
        sql.append(" BP.A_BILL_ID = ?");
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            sql.append(" AND");
            sql.append(" (");

            sql.append(" EXISTS");
            sql.append(" (");
            sql.append(" SELECT 1");
            sql.append(" FROM ");
            //CWK2-0333PT 修正開始
            sql.append(" E_KANSI_KEIHOSBT KKS");
            sql.append(" WHERE");
            sql.append(" KKS.A_TERM_ID = ?");
            sql.append(" AND KKS.A_USERKBN_CD = ");
            sql.append(UserDivCdConstants.CUSTOMER_USER);
            sql.append(" AND KKS.A_KEIHOUSBT_CD = ");
            sql.append(KeihouSbtCdConstants.POWER_FAILURE);
            sql.append("))");

//            sql.append(" E_KEIHO K");
//            sql.append(" ,E_KANSI_KEIHOSBT KKS");
//            sql.append(" ,E_SOTI S");
//            sql.append(" WHERE");
//            sql.append(" K.A_BILL_ID = BP.A_BILL_ID");
//            sql.append(" AND K.A_KEIHOUSBT_CD = ");
//            sql.append(KeihouSbtCdConstants.POWER_FAILURE);
//            sql.append(" AND KKS.A_TERM_ID = ?");
//            sql.append(" AND KKS.A_USERKBN_CD = ");
//            sql.append(UserDivCdConstants.CUSTOMER_USER);
//            sql.append(" AND KKS.A_KEIHOUSBT_CD = K.A_KEIHOUSBT_CD");
//            sql.append(" AND S.A_SOTI_ID = K.A_SOTI_ID");
//            sql.append(" AND S.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
//
//            if (paramBO.isNeededSisnkai()) {
//                // 資産管理会社条件要の場合
//
//                sql.append(" AND");
//
//                sql.append("(");
//                sql.append(" EXISTS");
//                sql.append(" (");
//                sql.append(" SELECT 1");
//                sql.append(" FROM ");
//                sql.append(" E_OK_KAN_SET_SISN CK");
//                sql.append(" WHERE");
//                sql.append(" CK.A_TERM_ID = ?");
//                sql.append(" AND CK.A_SISNKAI_CD = S.A_SISNKAI_CD");
//                sql.append(")");
//                sql.append(" OR ");
//                sql.append(" EXISTS");
//                sql.append(" (");
//                sql.append(" SELECT 1");
//                sql.append(" FROM ");
//                sql.append(" E_TAS_SIS TS");
//                sql.append(" WHERE");
//                sql.append(" TS.A_TERM_ID = ?");
//                sql.append(" AND TS.A_TIDEN_ENG_SBT = ");
//                sql.append(TidenEngSbtConstants.POWER_FAILURE);// 停電
//                sql.append(" AND TS.A_SISNKAI_CD = S.A_SISNKAI_CD");
//                sql.append(")");
//                sql.append(")");
//            }
//
//            sql.append(") OR");
//
//            sql.append(" EXISTS");
//            sql.append(" (");
//            sql.append(" SELECT 1");
//            sql.append(" FROM ");
//            sql.append(" E_KEIHO_KANREN KK");
//            sql.append(" ,E_KANSI_KEIHOSBT KKS");
//            sql.append(" ,E_SOTI S");
//            sql.append(" WHERE");
//            sql.append(" KK.A_BILL_ID = BP.A_BILL_ID");
//            sql.append(" AND KK.A_KEIHOUSBT_CD = ");
//            sql.append(KeihouSbtCdConstants.POWER_FAILURE);
//            sql.append(" AND KKS.A_TERM_ID = ?");
//            sql.append(" AND KKS.A_USERKBN_CD = ");
//            sql.append(UserDivCdConstants.CUSTOMER_USER);
//            sql.append(" AND KKS.A_KEIHOUSBT_CD = KK.A_KEIHOUSBT_CD");
//            sql.append(" AND S.A_SOTI_ID = KK.A_SOTI_ID");
//            sql.append(" AND S.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
//
//            if (paramBO.isNeededSisnkai()) {
//                // 資産管理会社条件要の場合
//                sql.append(" AND");
//
//                sql.append("(");
//                sql.append(" EXISTS");
//                sql.append(" (");
//                sql.append(" SELECT 1");
//                sql.append(" FROM ");
//                sql.append(" E_OK_KAN_SET_SISN CK");
//                sql.append(" WHERE");
//                sql.append(" CK.A_TERM_ID = ?");
//                sql.append(" AND CK.A_SISNKAI_CD = S.A_SISNKAI_CD");
//                sql.append(" )");
//                sql.append(" OR ");
//                sql.append(" EXISTS");
//                sql.append(" (");
//                sql.append(" SELECT 1");
//                sql.append(" FROM ");
//                sql.append(" E_TAS_SIS TS");
//                sql.append(" WHERE");
//                sql.append(" TS.A_TERM_ID = ?");
//                sql.append(" AND TS.A_TIDEN_ENG_SBT = ");
//                sql.append(TidenEngSbtConstants.POWER_FAILURE);// 停電
//                sql.append(" AND TS.A_SISNKAI_CD = S.A_SISNKAI_CD");
//                sql.append(")");
//                sql.append(")");
//            }
//
//            sql.append(")");
//
//            sql.append(")");
            //CWK2-0333PT 修正終了
        }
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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo) throws SQLException {

        IComAlarmBilStatGetBO paramBO = (IComAlarmBilStatGetBO) bo;

        int index = 1;

        // パターン 1
        ps.setString(index++, paramBO.getBillId());
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            ps.setString(index++, paramBO.getTermId());
            //CWK2-0333PT 削除開始
//            if (paramBO.isNeededSisnkai()) {
//                // 資産管理会社条件要の場合
//                ps.setString(index++, paramBO.getTermId());
//                ps.setString(index++, paramBO.getTermId());
//            }
//            ps.setString(index++, paramBO.getTermId());
//
//            if (paramBO.isNeededSisnkai()) {
//                // 資産管理会社条件要の場合
//                ps.setString(index++, paramBO.getTermId());
//                ps.setString(index++, paramBO.getTermId());
//            }
            //CWK2-0333PT 削除終了
        }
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

            // ビル状態（特定作業・停電マスク中）有無取得結果
            BilStatPowerfailMaskExistGetRsltBO rsltBO = new BilStatPowerfailMaskExistGetRsltBO();

            // 停電マスク状態フラグ
            rsltBO.setTidenmskPosFlg(rsw.getIntNull("A_TIDENMSK_POS_FLG"));
            list.add(rsltBO);

        }

        return list;
    }
}


/*
 * $Log: BilStatPowerfailMaskExistGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */