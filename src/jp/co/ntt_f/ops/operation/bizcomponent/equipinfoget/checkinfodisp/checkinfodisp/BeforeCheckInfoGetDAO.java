package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.checkinfodisp.checkinfodisp;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.SetteiCdConstants;
import jp.co.ntt_f.ops.common.constants.SikibetuFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.checkinfodisp.checkinfodisp.BeforeAfterCheckInfoGetReqMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 前診断情報取得永続化データアクセスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/03/30 CWK2-0245 SI3 対応</p>
 * <p>[履 歴] 2006/05/29 CWK2-0309 SI4 対応</p>
 * <p>[履 歴] 2006/08/30 CWK2-0013 MA 対応</p>
 * <p>[履 歴] 2007/01/22 v2_2-22 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆 初版
 * @author 2006/03/30 野崎 啓史 CWK2-0245 SI3 SQL改善
 * @author 2006/05/29 伊藤 正顕 CWK2-0309 SI4 故障改修
 * @author 2006/08/29 野崎 啓史 CWK2-0013 MA 故障改修
 * @author 2007/01/22 野崎 啓史 v2_2-22 変更
 */
public class BeforeCheckInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BeforeCheckInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "前診断情報取得";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "BeforeCheckInfoGetDAO";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(BeforeCheckInfoGetDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public BeforeCheckInfoGetDAO(String newUserId) {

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

        BeforeAfterCheckInfoGetReqMsgBO reqBO = (BeforeAfterCheckInfoGetReqMsgBO) bo;

        String accessPath = null;
        String targetTable = null;

        if (reqBO.isCustomerUser()) {
            // 前診断パラメータ・ユーザ区分CD＝21：お客様端末の場合
            accessPath = "LEADING(C) INDEX(C E_SINDAN_N1) INDEX(D E_SISNKAI_P) INDEX(E E_OK_KOAREA_N1) USE_NL(D E)";
            targetTable = " E_SINDAN C, E_SISNKAI D, E_OK_KOAREA E";
        } else {
            accessPath = "INDEX(C E_SINDAN_N1)";
            targetTable = " E_SINDAN C";
        }

        StringBuffer sb = new StringBuffer();
        sb.append("SELECT ");
        sb.append(DBUtil.createSelHint(accessPath, CLASS_NAME));
        sb.append(" MAX(C.A_SHINDAN_G) A_SHINDAN_G");
        sb.append(" FROM");
        sb.append(targetTable);
        sb.append(" WHERE");
        sb.append(" C.A_SOTI_ID = ?");
        sb.append(" AND");
        sb.append(" C.A_SHINDAN_G < ?");
        if (reqBO.getCheckInfoUnit() != null) {
            // 前診断パラメータ・診断情報単位が設定有り
            sb.append(" AND");
            sb.append(" C.A_KO_SOTI_ID = ?");
        }
        sb.append(" AND");
        sb.append(" C.A_SIKIBETU_FLG = ").append(SikibetuFlgConstants.TROUBLE_CHECK);
        sb.append(" AND");
        sb.append(" ((C.A_ERROR_CD = '").append(ErrorCdConstants.NORMAL).append("'");
        sb.append(" AND");
        sb.append(" C.A_SINDAN2 IS NOT NULL)");
        sb.append(" OR");
        sb.append(" C.A_ERROR_CD <> '").append(ErrorCdConstants.NORMAL).append("'");
        sb.append(")");
        if (reqBO.isCustomerUser()) {
            sb.append(" AND");
            sb.append(" C.A_SISNKAI_SO_RID = D.A_SISNKAI_RID");
            sb.append(" AND");
            sb.append(" E.A_TERM_ID = ?");
            sb.append(" AND");
            sb.append(" C.A_BILL_ID = E.A_BILL_ID ");
            sb.append(" AND");
            sb.append(" (");
            sb.append(" (EXISTS (");
            sb.append("SELECT ");
            sb.append("/*+ INDEX(F E_OK_KAN_SET_SISN_N1) */");
            sb.append(" 1");
            sb.append(" FROM");
            sb.append(" E_OK_KAN_SET_SISN F");
            sb.append(" WHERE");
            sb.append(" F.A_TERM_ID = ?");
            sb.append(" AND");
            sb.append(" F.A_SETTEI_CD != ").append(SetteiCdConstants.ALL);
            sb.append(" AND");
            sb.append(" F.A_SISNKAI_CD = D.A_SISNKAI_CD))");
            sb.append(" OR");
            sb.append(" (EXISTS (");
            sb.append("SELECT ");
            sb.append("/*+ INDEX(G E_OK_KAN_SET_SISN_N1) */");
            sb.append(" 1");
            sb.append(" FROM");
            sb.append(" E_OK_KAN_SET_SISN G");
            sb.append(" WHERE");
            sb.append(" G.A_TERM_ID = ?");
            sb.append(" AND");
            sb.append(" G.A_SETTEI_CD = ").append(SetteiCdConstants.ALL);
            sb.append("))");
            sb.append(")");
        }

        return sb.toString();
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
            list.add(rs.getString("A_SHINDAN_G"));
        }
        return list;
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

        BeforeAfterCheckInfoGetReqMsgBO paramBO = (BeforeAfterCheckInfoGetReqMsgBO) bo;

        int index = 0;

        ps.setString(++index, paramBO.getSotiId());
        ps.setString(++index, paramBO.getShindanG());
        if (paramBO.getCheckInfoUnit() != null) {
            ps.setString(++index, paramBO.getCheckInfoUnit());
        }
        if (paramBO.isCustomerUser()) {
            ps.setString(++index, paramBO.getTermId());
            ps.setString(++index, paramBO.getTermId());
            ps.setString(++index, paramBO.getTermId());
        }
        return ps;
    }
}

/*
 * $Log: BeforeCheckInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */