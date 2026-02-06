package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdisp;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.TidenEngSbtConstants;
import jp.co.ntt_f.ops.common.constants.TikiTansiSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.ComAlarmEngInfoGetRsltBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.IComAlarmBilStatGetBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 共有警報（ＥＮＧ）情報取得永続化データアクセスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public class ComAlarmEngInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ComAlarmEngInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "共有警報（ＥＮＧ）情報取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
        "ComAlarmEngInfoGetDAO");

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(ComAlarmEngInfoGetDAO.class);


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public ComAlarmEngInfoGetDAO(String newUserId) {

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

        // 【パターン 1】自ビルに発生中のエンジン運転・故障警報
        createPattern1(paramBO, sql);
        sql.append(" UNION ");

        // 【パターン 2】自ビル(子)が影響を受ける親ビルに発生中のエンジン運転・故障警報
        createPattern2(paramBO, sql);

        sql.append(" ORDER BY TIKITANSISBT_CD DESC");

        return sql.toString();
    }

    /**
     * <p>[概 要] 【パターン 1】自ビルに発生中のエンジン運転・故障警報のSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createPattern1(IComAlarmBilStatGetBO paramBO, StringBuffer sql) {

        sql.append("SELECT ");
        sql.append(HINT);
        sql.append(" K.A_TIKITANSISBT_CD TIKITANSISBT_CD");
        sql.append(" FROM E_KEIHO K");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" ,E_SOTI S");
        }
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            sql.append(" ,E_KANSI_TIKISBT KTS");
        }
        sql.append(" WHERE K.A_BILL_ID = ?");
        sql.append(" AND K.A_TIKITANSISBT_CD IN (" + TikiTansiSbtCdConstants.ENGINE_OPERATION
                        + ", " + TikiTansiSbtCdConstants.ENGINE_TROUBLE + ")");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND S.A_SOTI_ID = K.A_SOTI_ID");
            sql.append(" AND S.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
            sql.append(" AND");
            sql.append(" ((");
            sql.append(" EXISTS");
            sql.append("(");
            sql.append(" SELECT 1");
            sql.append(" FROM E_OK_KAN_SET_SISN CK");
            sql.append(" WHERE");
            sql.append(" CK.A_TERM_ID = ?");
            sql.append(" AND CK.A_SISNKAI_CD = S.A_SISNKAI_CD");
            sql.append("))");
            sql.append(" OR");
            sql.append("((");
            sql.append(" EXISTS");
            sql.append("(");
            sql.append(" SELECT 1");
            sql.append(" FROM E_TAS_SIS TS");
            sql.append(" WHERE");
            sql.append(" TS.A_TERM_ID = ?");
            sql.append(" AND TS.A_TIDEN_ENG_SBT = " + TidenEngSbtConstants.ENGINE);
            sql.append(" AND TS.A_SISNKAI_CD = S.A_SISNKAI_CD");
            sql.append(" ))");
            sql.append(" AND");
            sql.append(" (");
            sql.append(" NOT EXISTS");
            sql.append("(");
            sql.append(" SELECT 1");
            sql.append(" FROM E_TAS_SISENG_KAI TSK");
            sql.append(" WHERE");
            sql.append(" TSK.A_TERM_ID = ?");
            sql.append(" AND TSK.A_BILL_ID = S.A_BILL_ID");
            sql.append(" AND TSK.A_SOTI_ID = S.A_SOTI_ID");
            sql.append("))))");
        }
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            sql.append(" AND KTS.A_TERM_ID = ?");
            sql.append(" AND KTS.A_USERKBN_CD = " + UserDivCdConstants.CUSTOMER_USER);
            sql.append(" AND KTS.A_TIKITANSISBT_CD = K.A_TIKITANSISBT_CD");
        }

    }

    /**
     * <p>[概 要] 【パターン 2】自ビル(子)が影響を受ける親ビルに発生中のエンジン運転・故障警報のSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createPattern2(IComAlarmBilStatGetBO paramBO, StringBuffer sql) {

        sql.append("SELECT ");
        sql.append(HINT);
        sql.append(" KK.A_TIKITANSISBT_CD TIKITANSISBT_CD");
        sql.append(" FROM E_KEIHO_KANREN KK");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(", E_SOTI S");
        }
        sql.append(" WHERE KK.A_BILL_ID = ?");
        sql.append(" AND KK.A_TIKITANSISBT_CD IN (" + TikiTansiSbtCdConstants.ENGINE_OPERATION
                                                    + ", " + TikiTansiSbtCdConstants.ENGINE_TROUBLE + ")");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND S.A_SOTI_ID = KK.A_SOTI_ID");
            sql.append(" AND S.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
            sql.append(" AND");
            sql.append(" ((");
            sql.append(" EXISTS");
            sql.append("(");
            sql.append(" SELECT 1");
            sql.append(" FROM E_OK_KAN_SET_SISN CKKS");
            sql.append(" WHERE");
            sql.append(" CKKS.A_TERM_ID = ?");
            sql.append(" AND CKKS.A_SISNKAI_CD = S.A_SISNKAI_CD");
            sql.append(")");
        }
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            sql.append(" AND");
            sql.append(" (");
            sql.append(" EXISTS");
            sql.append(" (");
            sql.append(" SELECT 1");
            sql.append(" FROM");
            sql.append(" E_KANSI_TIKISBT KTS");
            sql.append(" WHERE");
            sql.append(" KTS.A_TERM_ID = ?");
            sql.append(" AND KTS.A_USERKBN_CD = "
                + UserDivCdConstants.CUSTOMER_USER);
            sql.append(" AND KTS.A_TIKITANSISBT_CD = KK.A_TIKITANSISBT_CD");
            sql.append(" ))");
        }
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(")");
            sql.append(" OR");
            sql.append("((");
            sql.append(" EXISTS");
            sql.append("(");
            sql.append(" SELECT 1");
            sql.append(" FROM E_TAS_SIS TS");
            sql.append(" WHERE");
            sql.append(" TS.A_TERM_ID = ?");
            sql.append(" AND TS.A_TIDEN_ENG_SBT = "
                + TidenEngSbtConstants.ENGINE);
            sql.append(" AND TS.A_SISNKAI_CD = S.A_SISNKAI_CD");
            sql.append(" ))");
            sql.append(" AND");
            sql.append(" (");
            sql.append(" NOT EXISTS");
            sql.append("(");
            sql.append(" SELECT 1");
            sql.append(" FROM E_TAS_SISENG_KAI TSK");
            sql.append(" WHERE");
            sql.append(" TSK.A_TERM_ID = ?");
            sql.append(" AND TSK.A_BILL_ID = S.A_BILL_ID");
            sql.append(" AND TSK.A_SOTI_ID = S.A_SOTI_ID");
            sql.append("))))");
        }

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

        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            ps.setString(index++, paramBO.getTermId());
            ps.setString(index++, paramBO.getTermId());
            ps.setString(index++, paramBO.getTermId());
        }
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            ps.setString(index++, paramBO.getTermId());
        }

        // パターン 2
        ps.setString(index++, paramBO.getBillId());
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            ps.setString(index++, paramBO.getTermId());
        }
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            ps.setString(index++, paramBO.getTermId());
        }
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            ps.setString(index++, paramBO.getTermId());
            ps.setString(index++, paramBO.getTermId());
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

            // 共有警報（ＥＮＧ）情報取得結果
            ComAlarmEngInfoGetRsltBO rsltBO = new ComAlarmEngInfoGetRsltBO();

            // 地気端子種別CD
            rsltBO.setTikitansisbtCd(rsw.getIntNull("TIKITANSISBT_CD"));

            list.add(rsltBO);

        }

        return list;
    }

}

/*
 * $Log: ComAlarmEngInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */