package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdisp;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.IComAlarmBilStatGetBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] ビル状態（入局中）有無取得永続化データアクセスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public class BilStatEnterExistGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BilStatEnterExistGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ビル状態（入局中）有無取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
        "BilStatEnterExistGetDAO");

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(BilStatEnterExistGetDAO.class);


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public BilStatEnterExistGetDAO(String newUserId) {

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
        sql.append(" DUMMY");
        sql.append(" FROM");
        sql.append(" DUAL");
        sql.append(" WHERE");
        sql.append(" EXISTS");
        sql.append(" (SELECT 1");
        sql.append(" FROM");
        sql.append(" E_XFER X");
        sql.append(", E_KEIHO K");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(", E_OK_KAN_SET_SISN CK");
        }
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            sql.append(", E_KANSI_KEIHOSBT KKS");
        }
        sql.append(" WHERE");
        sql.append(" X.A_BILL_ID = ?");
        sql.append(" AND X.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND K.A_SOTI_ID = X.A_XFER_ID");
        sql.append(" AND K.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.RE_TESTING);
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
        sql.append(")");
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
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            ps.setString(index++, paramBO.getTermId());
        }
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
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

        if (rs.next()) {
            list.add(rs.getString("DUMMY"));
        }

        return list;
    }
}


/*
 * $Log: BilStatEnterExistGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */