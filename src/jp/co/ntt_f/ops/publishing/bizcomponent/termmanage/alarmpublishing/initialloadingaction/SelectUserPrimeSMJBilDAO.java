package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ユーザ内自OPCのSMJ発生中ビルを検索します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 自スキーマの発生中警報を検索することで、自OPC内のビルIDだけを取得します。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2005/12/13 CWK2-0290PT 対応。
 *            2006/01/23 CWK2-0009SI3 対応。
 *            2017/12/26 CWIII-0561SI 修正</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大藪 有理
 * @author 2017/12/26 鈴木 蒼也 CWIII-0561SI 修正
 * @see AbstractSelectDAO
 */
public final class SelectUserPrimeSMJBilDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectUserPrimeSMJBilDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ユーザ内自OPCSMJ発生中ビル検索処理";

    /**
     * ヒント句です。
     */
    private static final String WHOLE_HINT =
        DBUtil.createSelHint("USE_NL(UKBN KEIHO) INDEX(KEIHO E_KEIHO_N6)", "SelectUserPrimeSMJBilDAO");

    /**
     * ヒント句です。
     */
    private static final String NOT_WHOLE_HINT =
        DBUtil.createSelHint("INDEX(KEIHO E_KEIHO_N4) INDEX(UKBN E_USER_N1)", "SelectUserPrimeSMJBilDAO");

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(SelectUserPrimeSMJBilDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
     public SelectUserPrimeSMJBilDAO(String newUserId) {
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

        InitialLoadingBO bo = (InitialLoadingBO)ibo;

        StringBuffer sb = new StringBuffer();

        sb.append("SELECT ");
        sb.append(WHOLE_HINT + " ");
        sb.append("KEIHO.A_BILL_ID ");
        sb.append("FROM ");
        // CWIII-0561SI 追加行
        sb.append(bo.getUseSchemaName());
        sb.append("E_USER UKBN, ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_KEIHO KEIHO ");
        sb.append("WHERE ");
        sb.append("UKBN.A_TERM_ID = ? AND ");
        sb.append("UKBN.A_USERKBN_CD = ? AND ");
        sb.append("UKBN.A_SITEN_CD = " + PublishingConstants.DB_INT_NULL + " AND ");
        sb.append("KEIHO.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.SMJ);

        sb.append(" UNION ");

        sb.append("SELECT ");
        sb.append(NOT_WHOLE_HINT + " ");
        sb.append("KEIHO.A_BILL_ID ");
        sb.append("FROM ");
        // CWIII-0561SI 追加行
        sb.append(bo.getUseSchemaName());
        sb.append("E_USER UKBN, ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_KEIHO KEIHO ");
        sb.append("WHERE ");
        sb.append("UKBN.A_TERM_ID = ? AND ");
        sb.append("UKBN.A_USERKBN_CD = ? AND ");
        sb.append("UKBN.A_SITEN_CD <> " + PublishingConstants.DB_INT_NULL + " AND ");
        sb.append("UKBN.A_EIGYO_CD = " + PublishingConstants.DB_INT_NULL + " AND ");
        sb.append("UKBN.A_SITEN_CD = KEIHO.A_SITEN_CD AND ");
        sb.append("KEIHO.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.SMJ);

        sb.append(" UNION ");

        sb.append("SELECT ");
        sb.append(NOT_WHOLE_HINT + " ");
        sb.append("KEIHO.A_BILL_ID ");
        sb.append("FROM ");
        // CWIII-0561SI 追加行
        sb.append(bo.getUseSchemaName());
        sb.append("E_USER UKBN, ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_KEIHO KEIHO ");
        sb.append("WHERE ");
        sb.append("UKBN.A_TERM_ID = ? AND ");
        sb.append("UKBN.A_USERKBN_CD = ? AND ");
        sb.append("UKBN.A_SITEN_CD <> " + PublishingConstants.DB_INT_NULL + " AND ");
        sb.append("UKBN.A_EIGYO_CD <> " + PublishingConstants.DB_INT_NULL + " AND ");
        sb.append("UKBN.A_SC_CD = " + PublishingConstants.DB_INT_NULL + " AND ");
        sb.append("UKBN.A_SITEN_CD = KEIHO.A_SITEN_CD AND ");
        sb.append("UKBN.A_EIGYO_CD = KEIHO.A_EIGYO_CD AND ");
        sb.append("KEIHO.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.SMJ);

        sb.append(" UNION ");

        sb.append("SELECT ");
        sb.append(NOT_WHOLE_HINT + " ");
        sb.append("KEIHO.A_BILL_ID ");
        sb.append("FROM ");
        // CWIII-0561SI 追加行
        sb.append(bo.getUseSchemaName());
        sb.append("E_USER UKBN, ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_KEIHO KEIHO ");
        sb.append("WHERE ");
        sb.append("UKBN.A_TERM_ID = ? AND ");
        sb.append("UKBN.A_USERKBN_CD = ? AND ");
        sb.append("UKBN.A_SITEN_CD <> " + PublishingConstants.DB_INT_NULL + " AND ");
        sb.append("UKBN.A_EIGYO_CD <> " + PublishingConstants.DB_INT_NULL + " AND ");
        sb.append("UKBN.A_SC_CD <> " + PublishingConstants.DB_INT_NULL + " AND ");
        sb.append("UKBN.A_SITEN_CD = KEIHO.A_SITEN_CD AND ");
        sb.append("UKBN.A_EIGYO_CD = KEIHO.A_EIGYO_CD AND ");
        sb.append("UKBN.A_SC_CD = KEIHO.A_SC_CD AND ");
        sb.append("KEIHO.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.SMJ);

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

        InitialLoadingBO bo = (InitialLoadingBO)ibo;

        int index = 1;
        ps.setString(index++, bo.getTermId());
        ps.setInt(index++, bo.getUserkbnCd());
        ps.setString(index++, bo.getTermId());
        ps.setInt(index++, bo.getUserkbnCd());
        ps.setString(index++, bo.getTermId());
        ps.setInt(index++, bo.getUserkbnCd());
        ps.setString(index++, bo.getTermId());
        ps.setInt(index++, bo.getUserkbnCd());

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
 * $Log: SelectUserPrimeSMJBilDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
