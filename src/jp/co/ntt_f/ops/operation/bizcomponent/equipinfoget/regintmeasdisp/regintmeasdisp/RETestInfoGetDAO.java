package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdisp;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.IComAlarmBilStatGetBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.ReTestBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] ＲＥ試験中情報取得永続化データアクセスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/02 CWK2-0044PT3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2006/08/02 伊藤正顕 CWK2-0044PT3 故障改修
 */
public class RETestInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RETestInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＲＥ試験中情報取得";

    //CWK2-0044PT3 修正開始
//    /**
//     * ヒント句です。
//     */
//    private static final String HINT = DBUtil.createSelHint("",
//        "RETestInfoGetDAO");

    /**
     * ヒント句1です。
     */
    private static final String HINT1 = DBUtil.createSelHint(
            "ORDERED INDEX(K E_KEIHO_N6) INDEX(X E_XFER_N7) USE_NL(X)", "RETestInfoGetDAO");

    /**
     * ヒント句2です。
     */
    private static final String HINT2 = DBUtil.createSelHint(
            "INDEX(XX E_XFER_N3)", "RETestInfoGetDAO");

    /**
     * ヒント句3です。
     */
    private static final String HINT3 = DBUtil.createSelHint(
            "INDEX(S E_SOTI_N2)", "RETestInfoGetDAO");

    /**
     * ヒント句4です。
     */
    private static final String HINT4 = DBUtil.createSelHint(
            "INDEX(U E_XFERUNIT_N2)", "RETestInfoGetDAO");
    //CWK2-0044PT3 修正終了

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(RETestInfoGetDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public RETestInfoGetDAO(String newUserId) {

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

        //CWK2-0044PT3 修正開始
        createSqlStep2(paramBO, sql);

//        // 【パターン 1】RE試験中警報が発生中の、自ビル情報転送装置ID
//        createPattern1(paramBO, sql);
//        sql.append(" UNION ");
//
//        // 【パターン 2】RE試験中警報が発生中の、自ビル（子）が影響を受ける親ビルの情報転送装置ID
//        createPattern2(paramBO, sql);
        //CWK2-0044PT3 修正終了

        sql.append(" ORDER BY A_XFER_ID");


        return sql.toString();
    }


    /**
     * <p>[概 要] 【ステップ 1】自ビル配下の情報転送装置、及び自ビル配下の監視装置、情報転送装置ユニットが
     *            収容される情報転送装置のＩＤを取得する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0044PT3対応により追加。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createSqlStep1(IComAlarmBilStatGetBO paramBO, StringBuffer sql) {

        // 【パターン 1】
        createPattern1(sql);
        sql.append(" UNION ");
        // 【パターン 2】
        createPattern2(sql);
        sql.append(" UNION ");
        // 【パターン 3】
        createPattern3(sql);
    }


    /**
     * <p>[概 要] 【ステップ 2】ステップ１の抽出結果を基に、ＲＥ試験中警報が発生中の情報転送装置ＩＤを取得する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0044PT3対応により追加。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createSqlStep2(IComAlarmBilStatGetBO paramBO, StringBuffer sql) {

        sql.append("SELECT");
        sql.append(HINT1);
        sql.append(" X.A_XFER_ID");
        sql.append(" FROM");
        sql.append(" E_KEIHO K");
        sql.append(" ,E_XFER X");

        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" ,E_OK_KAN_SET_SISN CK");
        }
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            sql.append(" ,E_KANSI_KEIHOSBT KKS");
        }
        sql.append(" WHERE");
        sql.append(" K.A_SOTI_ID IN (");
        createSqlStep1(paramBO, sql);
        sql.append(")");
        sql.append(" AND K.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.RE_TESTING);
        sql.append(" AND X.A_XFER_ID = K.A_SOTI_ID");
        sql.append(" AND X.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);

        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND CK.A_TERM_ID = ?");
            sql.append(" AND CK.A_SISNKAI_CD = X.A_SISNKAI_CD");
        }
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            sql.append(" AND KKS.A_TERM_ID = ?");
            sql.append(" AND KKS.A_USERKBN_CD = " + UserDivCdConstants.CUSTOMER_USER);
            sql.append(" AND KKS.A_KEIHOUSBT_CD = K.A_KEIHOUSBT_CD");
        }
    }


    /**
     * <p>[概 要] 【パターン 1】自ビル配下の情報転送装置のＩＤを取得する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0044PT3対応により追加。</p>
     * @param sql SQL文
     */
    private void createPattern1(StringBuffer sql) {

        sql.append("SELECT");
        sql.append(HINT2);
        sql.append(" XX.A_XFER_ID");
        sql.append(" FROM");
        sql.append(" E_XFER XX");
        sql.append(" WHERE");
        sql.append(" XX.A_BILL_ID = ?");
        sql.append(" AND XX.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
    }


    /**
     * <p>[概 要] 【パターン 2】自ビル配下の監視装置が収容される情報転送装置のＩＤを取得する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0044PT3対応により追加。</p>
     * @param sql SQL文
     */
    private void createPattern2(StringBuffer sql) {

        sql.append("SELECT");
        sql.append(HINT3);
        sql.append(" S.A_XFER_ID");
        sql.append(" FROM");
        sql.append(" E_SOTI S");
        sql.append(" WHERE");
        sql.append(" S.A_BILL_ID = ?");
        sql.append(" AND S.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
    }


    /**
     * <p>[概 要] 【パターン 3】自ビル配下の情報転送装置ユニットが収容される情報転送装置のＩＤを取得する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0044PT3対応により追加。</p>
     * @param sql SQL文
     */
    private void createPattern3(StringBuffer sql) {

        sql.append("SELECT");
        sql.append(HINT4);
        sql.append(" U.A_XFER_ID");
        sql.append(" FROM");
        sql.append(" E_XFERUNIT U");
        sql.append(" WHERE");
        sql.append(" U.A_BILL_ID = ?");
        sql.append(" AND U.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
    }


    /**
     * <p>[概 要] 【パターン 1】RE試験中警報が発生中の、自ビル情報転送装置IDのSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0044PT3対応により削除。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
//    private void createPattern1(IComAlarmBilStatGetBO paramBO, StringBuffer sql) {
//
//        sql.append("SELECT");
//        sql.append(HINT);
//        sql.append(" X.A_XFER_ID");
//        sql.append(" FROM");
//        sql.append(" E_KEIHO K");
//        sql.append(" ,E_XFER X");
//
//        if (paramBO.isNeededSisnkai()) {
//            // 資産管理会社条件要の場合
//            sql.append(" ,E_OK_KAN_SET_SISN CK");
//        }
//        if (paramBO.isCustomerUser()) {
//            // お客様ユーザの場合
//            sql.append(" ,E_KANSI_KEIHOSBT KKS");
//        }
//
//        sql.append(" WHERE");
//        sql.append(" K.A_BILL_ID = ?");
//        sql.append(" AND K.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.RE_TESTING);
//        sql.append(" AND X.A_XFER_ID = K.A_SOTI_ID");
//        sql.append(" AND X.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
//
//        if (paramBO.isNeededSisnkai()) {
//            // 資産管理会社条件要の場合
//            sql.append(" AND CK.A_TERM_ID = ?");
//            sql.append(" AND CK.A_SISNKAI_CD = X.A_SISNKAI_CD");
//        }
//        if (paramBO.isCustomerUser()) {
//            // お客様ユーザの場合
//            sql.append(" AND KKS.A_TERM_ID = ?");
//            sql.append(" AND KKS.A_USERKBN_CD = " + UserDivCdConstants.CUSTOMER_USER);
//            sql.append(" AND KKS.A_KEIHOUSBT_CD = K.A_KEIHOUSBT_CD");
//        }
//    }


    /**
     * <p>[概 要] 【パターン 2】RE試験中警報が発生中の、自ビル（子）が影響を受ける
     *            親ビルの情報転送装置IDのSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0044PT3対応により削除。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
//    private void createPattern2(IComAlarmBilStatGetBO paramBO, StringBuffer sql) {
//
//        sql.append(" SELECT");
//        sql.append(HINT);
//        sql.append(" X.A_XFER_ID");
//        sql.append(" FROM");
//        sql.append(" E_KEIHO_KANREN KK");
//        sql.append(" ,E_XFER X");
//        if (paramBO.isNeededSisnkai()) {
//            // 資産管理会社条件要の場合
//            sql.append(" ,E_OK_KAN_SET_SISN CK");
//        }
//        if (paramBO.isCustomerUser()) {
//            // お客様ユーザの場合
//            sql.append(" ,E_KANSI_KEIHOSBT KKS");
//        }
//        sql.append(" WHERE ");
//        sql.append(" KK.A_BILL_ID = ?");
//        sql.append(" AND KK.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.RE_TESTING);
//        sql.append(" AND X.A_XFER_ID = KK.A_SOTI_ID");
//        sql.append(" AND X.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
//        if (paramBO.isNeededSisnkai()) {
//            // 資産管理会社条件要の場合
//            sql.append(" AND CK.A_TERM_ID = ?");
//            sql.append(" AND CK.A_SISNKAI_CD = X.A_SISNKAI_CD");
//        }
//        if (paramBO.isCustomerUser()) {
//            // お客様ユーザの場合
//            sql.append(" AND KKS.A_TERM_ID = ?");
//            sql.append(" AND KKS.A_USERKBN_CD = " + UserDivCdConstants.CUSTOMER_USER);
//            sql.append(" AND KKS.A_KEIHOUSBT_CD = KK.A_KEIHOUSBT_CD");
//        }
//
//    }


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
        //CWK2-0044PT3 追加開始
        // パターン 2
        ps.setString(index++, paramBO.getBillId());
        // パターン 3
        ps.setString(index++, paramBO.getBillId());
        //CWK2-0044PT3 追加終了

        // ステップ 2
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            ps.setString(index++, paramBO.getTermId());
        }
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            ps.setString(index++, paramBO.getTermId());
        }

        //CWK2-0044PT3 削除開始
//        // パターン 2
//        ps.setString(index++, paramBO.getBillId());
//        if (paramBO.isNeededSisnkai()) {
//            // 資産管理会社条件要の場合
//            ps.setString(index++, paramBO.getTermId());
//        }
//        if (paramBO.isCustomerUser()) {
//            // お客様ユーザの場合
//            ps.setString(index++, paramBO.getTermId());
//        }
        //CWK2-0044PT3 削除終了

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

            // RE試験中情報取得結果
            ReTestBO rsltBO = new ReTestBO();

            // 情報転送装置ID
            rsltBO.setDivId(rsw.getString("A_XFER_ID"));

            list.add(rsltBO);

        }

        return list;
    }
}


/*
 * $Log: RETestInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */