package jp.co.ntt_f.ops.operation.bizcomponent.support.supportbasic.common;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportInfoReqBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 対応基本情報エリア取得です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0105 SP, CWK2-0107 SP, CWK2-0108 SP 対応により追加。
 *            2006/07/26 CWK2-0027MA 対応。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/5/23 山中 泉 初版
 * @author 2006/07/26 内海 淳 CWK2-0027MA 対応
 */
public class SupportBasicAreaDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: SupportBasicAreaDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "対応基本情報エリア取得";

    /**
     * メッセージハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(SupportBasicAreaDAO.class);

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "SupportBasicAreaDAO");

    //CWK2-0027MA 追加開始
    /**
     * ヒント句です。
     */
    private static final String HINT_SELECT2
            = DBUtil.createSelHint("LEADING(SC) USE_NL(SITEN) INDEX(SITEN E_SITEN_N1)", "SupportBasicAreaDAO");
    //CWK2-0027MA 追加終了

    //CWK2-0027MA 追加開始
    /**
     * ヒント句です。(E_USER)
     */
    private static final String HINT_USER = DBUtil.createSelHint("INDEX(E_USER E_USER_N1)", "SupportBasicAreaDAO");
    //CWK2-0027MA 追加終了

    //CWK2-0027MA 追加開始
    /**
     * ヒント句です。(E_TS_KOAREA)
     */
    private static final String HINT_TS_KOAREA
            = DBUtil.createSelHint("INDEX(E_TS_KOAREA E_TS_KOAREA_N1)", "SupportBasicAreaDAO");
    //CWK2-0027MA 追加終了

    //CWK2-0027MA 追加開始
    /**
     * ヒント句です。(E_E_KTERM_KOAREA)
     */
    private static final String HINT_KTERM_KOAREA
            = DBUtil.createSelHint("INDEX(E_KTERM_KOAREA E_KTERM_KOAREA_N1)", "SupportBasicAreaDAO");
    //CWK2-0027MA 追加終了

    //CWK2-0027MA 削除開始
    ///**
    // * 検索用のSQL文です。
    // */
    //private static final String SELECT_SQL =
    //                "SELECT "
    //                + HINT
    //                + " SC.A_SITEN_CD"
    //                + ", SC.A_EIGYO_CD"
    //                + ", SC.A_SC_CD"
    //                + " FROM"
    //                + " E_SC SC ";
    //CWK2-0027MA 削除終了

    //CWK2-0027MA 追加開始
    /**
     * 検索用のSQL文です。
     */
    private static final String SELECT_SQL1 =
                    "SELECT "
                    + HINT
                    + " SC.A_SITEN_CD"
                    + ", SC.A_EIGYO_CD"
                    + ", SC.A_SC_CD"
                    + " FROM"
                    + " E_SC SC ";
    //CWK2-0027MA 追加終了

    //CWK2-0027MA 追加開始
    /**
     * 検索用のSQL文です。
     */
    private static final String SELECT_SQL2 =
                    "SELECT "
                    + HINT_SELECT2
                    + " SC.A_SITEN_CD"
                    + ", SC.A_EIGYO_CD"
                    + ", SC.A_SC_CD"
                    + " FROM"
                    + " E_SC SC ";
    //CWK2-0027MA 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public SupportBasicAreaDAO(String newUserId) {
        super(FUNCTION_NAME, newUserId);
    }

    /**
     * <p>[概 要] エリア情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo 検索条件オブジェクト
     * @return 検索結果
     */
    public String createSql(IBusinessObject bo) {

        SupportBasicAreaBO reqBO = (SupportBasicAreaBO) bo;
        //CWK2-0027MA 修正開始
        //StringBuffer sb = new StringBuffer(SELECT_SQL);
        StringBuffer sb = null;
        if (reqBO.getGekijinFlg() != GekijinFlgConstants.SEVERE_OPERATION) {
            sb = new StringBuffer(SELECT_SQL2);
        } else {
            sb = new StringBuffer(SELECT_SQL1);
        }
        //CWK2-0027MA 修正終了

        //監視エリア条件追加（基本監視エリア）
        if (reqBO.getKansiFlg() == KansiFlagConstants.BASIC) {
            if ((reqBO.getUserKbnCd() == UserDivCdConstants.RESCUE_TERMINAL_USER
                    || reqBO.getUserKbnCd() == UserDivCdConstants.INFO_TERMINAL_USER
                    || reqBO.getUserKbnCd() == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER)
                    && reqBO.getSitenFlg() == 1) {

                sb.append(" WHERE ");
                sb.append("SC.A_SITEN_CD IN ");
                //CWK2-0027MA 修正開始
                //sb.append("(SELECT A_SITEN_CD FROM E_USER ");
                sb.append("(SELECT " + HINT_USER + " A_SITEN_CD FROM E_USER ");
                //CWK2-0027MA 修正終了
                sb.append("WHERE A_TERM_ID = ? ");
                sb.append("AND A_USERKBN_CD = ? ");
                sb.append("AND A_EIGYO_CD = 0 ");
                sb.append("AND A_SC_CD = 0) ");
                sb.append("OR SC.A_EIGYO_CD IN ");
                //CWK2-0027MA 修正開始
                //sb.append("(SELECT A_EIGYO_CD FROM E_USER ");
                sb.append("(SELECT " + HINT_USER + " A_EIGYO_CD FROM E_USER ");
                //CWK2-0027MA 修正終了
                sb.append("WHERE A_TERM_ID = ? ");
                sb.append("AND A_USERKBN_CD = ? ");
                sb.append("AND A_EIGYO_CD > 0 ");
                sb.append("AND A_SC_CD = 0) ");
                sb.append("OR SC.A_SC_CD IN ");
                //CWK2-0027MA 修正開始
                //sb.append("(SELECT A_SC_CD FROM E_USER ");
                sb.append("(SELECT " + HINT_USER + " A_SC_CD FROM E_USER ");
                //CWK2-0027MA 修正終了
                sb.append("WHERE A_TERM_ID = ? ");
                sb.append("AND A_USERKBN_CD = ? ");
                sb.append("AND A_EIGYO_CD > 0 ");
                sb.append("AND A_SC_CD > 0) ");

            }

        } else {
            if (reqBO.getGekijinFlg() != GekijinFlgConstants.SEVERE_OPERATION) {
                sb.append(", E_SITEN SITEN ");
            }

            if (reqBO.getSearchMode() == SupportInfoReqBO.SEARCH_COUNT_BASIC) {
                sb.append("WHERE ");
                sb.append("(SC.A_SITEN_CD, SC.A_EIGYO_CD, SC.A_SC_CD) IN ");
            } else if (reqBO.getSearchMode() == SupportInfoReqBO.SEARCH_COUNT_OUTAREA) {
                sb.append("WHERE ");
                sb.append("(SC.A_SITEN_CD, SC.A_EIGYO_CD, SC.A_SC_CD) NOT IN ");
            }

            if (reqBO.getUserKbnCd() == UserDivCdConstants.MONITORING_TERMINAL_USER
                    || reqBO.getUserKbnCd() == UserDivCdConstants.REGULATION_TERMINAL_USER) {

                sb.append("(SELECT ");
                //CWK2-0027MA 追加開始
                sb.append(HINT_KTERM_KOAREA);
                //CWK2-0027MA 追加終了
                sb.append(" A_SITEN_CD, A_EIGYO_CD, A_SC_CD FROM E_KTERM_KOAREA ");
                sb.append("WHERE A_TERM_ID = ?) ");

                if (reqBO.getGekijinFlg() != GekijinFlgConstants.SEVERE_OPERATION) {
                    sb.append("AND SITEN.A_OPSSBT_CD = ? ");
                    sb.append("AND SC.A_SITEN_CD = SITEN.A_SITEN_CD");
                }

            } else if (reqBO.getUserKbnCd() == UserDivCdConstants.RESCUE_TERMINAL_USER
                    || reqBO.getUserKbnCd() == UserDivCdConstants.INFO_TERMINAL_USER
                    || reqBO.getUserKbnCd() == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER) {

                sb.append("(SELECT ");
                //CWK2-0027MA 追加開始
                sb.append(HINT_TS_KOAREA);
                //CWK2-0027MA 追加終了
                sb.append(" A_SITEN_CD, A_EIGYO_CD, A_SC_CD FROM E_TS_KOAREA ");
                sb.append("WHERE A_TERM_ID = ? ");
                sb.append("AND A_USERKBN_CD = ?) ");
            }
        }

        return sb.toString();
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps PreparedStatementオブジェクト
     * @param bo ビジネスオブジェクト
     * @return PreparedStatementオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo)
                    throws SQLException {

        SupportBasicAreaBO paramBO = (SupportBasicAreaBO) bo;

        int index = 0;

        //監視エリア条件追加（基本監視エリア）
        if (paramBO.getKansiFlg() == KansiFlagConstants.BASIC) {
            if ((paramBO.getUserKbnCd() == UserDivCdConstants.RESCUE_TERMINAL_USER
                    || paramBO.getUserKbnCd() == UserDivCdConstants.INFO_TERMINAL_USER
                    || paramBO.getUserKbnCd() == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER)
                    && paramBO.getSitenFlg() == 1) {

                ps.setString(++index, paramBO.getTermId());
                ps.setInt(++index, paramBO.getUserKbnCd());
                ps.setString(++index, paramBO.getTermId());
                ps.setInt(++index, paramBO.getUserKbnCd());
                ps.setString(++index, paramBO.getTermId());
                ps.setInt(++index, paramBO.getUserKbnCd());
            }

        //監視エリア条件追加（個別監視エリア）
        } else {

            if (paramBO.getUserKbnCd() == UserDivCdConstants.MONITORING_TERMINAL_USER
                    || paramBO.getUserKbnCd() == UserDivCdConstants.REGULATION_TERMINAL_USER) {

                ps.setString(++index, paramBO.getTermId());

                if (paramBO.getGekijinFlg() != GekijinFlgConstants.SEVERE_OPERATION) {
                    ps.setInt(++index, paramBO.getOpcSbtCd());
                }

            } else if (paramBO.getUserKbnCd() == UserDivCdConstants.RESCUE_TERMINAL_USER
                    || paramBO.getUserKbnCd() == UserDivCdConstants.INFO_TERMINAL_USER
                    || paramBO.getUserKbnCd() == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER) {

                ps.setString(++index, paramBO.getTermId());
                ps.setInt(++index, paramBO.getUserKbnCd());
            }
        }

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs ResultSetオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {
        List list = new ArrayList();
        while (rs.next()) {
            SupportBasicAreaBO row = new SupportBasicAreaBO();
            row.setSitenCd(rs.getInt("A_SITEN_CD"));
            row.setEigyoCd(rs.getInt("A_EIGYO_CD"));
            row.setScCd(rs.getInt("A_SC_CD"));
            list.add(row);
        }
        return list;
    }
}

/*
 * $Log: SupportBasicAreaDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
