package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingConstants;
import jp.co.ntt_f.ops.publishing.common.services.bizobject.PublisherParameterBO;

/**
 * <p>[概 要] ユーザ内自OPCの端末の基本監視ビルを検索します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2005/12/13 CWK2-0290PT 対応。
 *            2006/3/31 CWK2-0219SI3 対応。
 *            2017/12/26 CWIII-0561SI 修正</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 * @author 2006/3/31 戸谷 孝太郎 CWK2-0219SI3 性能改善
 * @author 2017/12/26 鈴木 蒼也 CWIII-0561SI 修正
 * @see AbstractSelectDAO
 */
public final class SelectUserPrimeBilDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectUserPrimeBilDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ユーザ内自ビル検索処理";

    /**
     * ヒント句です。
     */
    //CWK2-0219SI3 修正開始
    //private static final String HINT = DBUtil.createSelHint("", "SelectUserPrimeBilDAO");
    private static final String HINT = DBUtil.createSelHint(
            "INDEX(BILL E_KIKIBILL_N8) INDEX(UKBN E_USER_N1) USE_NL(UKBN BILL)", "SelectUserPrimeBilDAO");
    //CWK2-0219SI3 修正終了

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(SelectUserPrimeBilDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
     public SelectUserPrimeBilDAO(String newUserId) {
         super(FUNCTION_NAME, null);
     }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ibo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject ibo) {

        PublisherParameterBO bo = (PublisherParameterBO)ibo;

        StringBuffer sb = new StringBuffer();

        sb.append("SELECT ");
        sb.append(HINT + " ");
        sb.append("BILL.A_BILL_ID ");
        sb.append("FROM ");
        // CWIII-0561SI 追加行
        sb.append(bo.getUseSchemaName());
        sb.append("E_USER UKBN, ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_KIKIBILL BILL ");
        sb.append("WHERE ");
        sb.append("UKBN.A_TERM_ID = ? AND ");
        sb.append("UKBN.A_USERKBN_CD = ? AND ");
        sb.append("UKBN.A_SITEN_CD = " + PublishingConstants.DB_INT_NULL + " AND ");
        sb.append("BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);

        sb.append(" UNION ");

        sb.append("SELECT ");
        //CWK2-0219SI3 修正開始
        sb.append("/*+ INDEX(BILL E_KIKIBILL_N7) INDEX(UKBN E_USER_N1) USE_NL(UKBN BILL) */ ");
        //CWK2-0219SI3 修正終了
        sb.append("BILL.A_BILL_ID ");
        sb.append("FROM ");
        // CWIII-0561SI 追加行
        sb.append(bo.getUseSchemaName());
        sb.append("E_USER UKBN, ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_KIKIBILL BILL ");
        sb.append("WHERE ");
        sb.append("UKBN.A_TERM_ID = ? AND ");
        sb.append("UKBN.A_USERKBN_CD = ? AND ");
        sb.append("UKBN.A_SITEN_CD <> " + PublishingConstants.DB_INT_NULL + " AND ");
        sb.append("UKBN.A_EIGYO_CD = " + PublishingConstants.DB_INT_NULL + " AND ");
        sb.append("UKBN.A_SITEN_CD = BILL.A_SITEN_CD AND ");
        sb.append("BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);

        sb.append(" UNION ");

        sb.append("SELECT ");
        //CWK2-0219SI3 修正開始
        sb.append("/*+ INDEX(BILL E_KIKIBILL_N7) INDEX(UKBN E_USER_N1) USE_NL(UKBN BILL) */ ");
        //CWK2-0219SI3 修正終了
        sb.append("BILL.A_BILL_ID ");
        sb.append("FROM ");
        // CWIII-0561SI 追加行
        sb.append(bo.getUseSchemaName());
        sb.append("E_USER UKBN, ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_KIKIBILL BILL ");
        sb.append("WHERE ");
        sb.append("UKBN.A_TERM_ID = ? AND ");
        sb.append("UKBN.A_USERKBN_CD = ? AND ");
        sb.append("UKBN.A_SITEN_CD <> " + PublishingConstants.DB_INT_NULL + " AND ");
        sb.append("UKBN.A_EIGYO_CD <> " + PublishingConstants.DB_INT_NULL + " AND ");
        sb.append("UKBN.A_SC_CD = " + PublishingConstants.DB_INT_NULL + " AND ");
        sb.append("UKBN.A_EIGYO_CD = BILL.A_EIGYO_CD AND ");
        sb.append("BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);

        sb.append(" UNION ");

        sb.append("SELECT ");
        //CWK2-0219SI3 修正開始
        sb.append("/*+ INDEX(BILL E_KIKIBILL_N6) INDEX(UKBN E_USER_N1) USE_NL(UKBN BILL) */ ");
        //CWK2-0219SI3 修正終了
        sb.append("BILL.A_BILL_ID ");
        sb.append("FROM ");
        // CWIII-0561SI 追加行
        sb.append(bo.getUseSchemaName());
        sb.append("E_USER UKBN, ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_KIKIBILL BILL ");
        sb.append("WHERE ");
        sb.append("UKBN.A_TERM_ID = ? AND ");
        sb.append("UKBN.A_USERKBN_CD = ? AND ");
        sb.append("UKBN.A_SITEN_CD <> " + PublishingConstants.DB_INT_NULL + " AND ");
        sb.append("UKBN.A_EIGYO_CD <> " + PublishingConstants.DB_INT_NULL + " AND ");
        sb.append("UKBN.A_SC_CD <> " + PublishingConstants.DB_INT_NULL + " AND ");
        sb.append("UKBN.A_SC_CD = BILL.A_SC_CD AND ");
        sb.append("BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);

        return sb.toString();
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param ibo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps,
            IBusinessObject ibo) throws SQLException {

        PublisherParameterBO param = (PublisherParameterBO)ibo;

        int index = 1;
        ps.setString(index++, param.getTermId());
        ps.setInt(index++, param.getTermSbt());
        ps.setString(index++, param.getTermId());
        ps.setInt(index++, param.getTermSbt());
        ps.setString(index++, param.getTermId());
        ps.setInt(index++, param.getTermSbt());
        ps.setString(index++, param.getTermId());
        ps.setInt(index++, param.getTermSbt());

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

        List billIdList = new ArrayList();

        while (rs.next()) {
            billIdList.add(rs.getString("A_BILL_ID"));
            if (MHH.isDebug()) {
                MHH.debug("A_BILL_ID=" + rs.getString("A_BILL_ID"));
            }
        }

        return billIdList;
    }
}

/*
 * $Log: SelectUserPrimeBilDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */