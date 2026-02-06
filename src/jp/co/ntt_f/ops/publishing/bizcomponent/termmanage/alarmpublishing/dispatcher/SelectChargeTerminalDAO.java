package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.dispatcher;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.message.cs.common.AlarmBO;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalBO;
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
import jp.co.ntt_f.ops.common.constants.TermPosCdConstants;
// CWK2-0045SP 追加行
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingConstants;

/**
 * <p>[概 要] ユーザエンティティ、個別配信先エンティティより配信端末を検索します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2005/11/22 CWK2-0150PT 対応。
 *            2006/01/19 CWK2-0004SI3 対応。
 *            2006/04/06 CWK2-0045SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 * @author 2006/4/6 西田 淳 CWK2-0045SP 性能改善
 * @see AbstractSelectDAO
 */
public final class SelectChargeTerminalDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectChargeTerminalDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "配信先端末検索処理";

    /**
     * 警報配信先用ヒント句です。
     */
    private static final String HAISINSAKI_HINT =
        DBUtil.createSelHint("ORDERED USE_NL(S,D,T,K) INDEX(S E_SERVER_U1) INDEX(D E_DELY_TERM_N2) "
            + "INDEX(T E_TERM_U1) INDEX(K E_HAISINSAKI_N2)"
            , "SelectChargeTerminalDAO");

    /**
     * ユーザ用ヒント句です。
     */
    private static final String USER_HINT =
        DBUtil.createSelHint("ORDERED USE_NL(S,D,T,U) INDEX(S E_SERVER_U1) INDEX(D E_DELY_TERM_N2) "
            + "INDEX(T E_TERM_U1) INDEX(U E_USER_N1)"
            , "SelectChargeTerminalDAO");

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
     public SelectChargeTerminalDAO() {
         super(FUNCTION_NAME, null);
     }

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(SelectChargeTerminalDAO.class);

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        StringBuffer sb = new StringBuffer();

        // 個別監視端末
        sb.append("SELECT ");
        sb.append(HAISINSAKI_HINT + " ");
        sb.append("K.A_TERM_ID, ");
        sb.append("T.A_USERKBN_CD, ");
        sb.append("T.A_KTERM_SBT, ");
        sb.append("T.A_KANSI_FLG ");

        sb.append("FROM ");
        sb.append("E_SERVER  S, ");
        sb.append("E_DELY_TERM  D, ");
        sb.append("E_TERM  T, ");
        sb.append("E_HAISINSAKI  K ");

        sb.append("WHERE ");
        sb.append("S.A_IP_ADDRESS =  ? AND ");
        sb.append("S.A_SERVERM_ID = D.A_SERVERM_ID AND ");
        sb.append("D.A_TERM_ID = T.A_TERM_ID AND ");
        sb.append("T.A_KANSI_FLG = ? AND ");
        sb.append("T.A_TERM_POS_CD = ? AND ");
        sb.append("T.A_TERM_ID =  K.A_TERM_ID AND ");
        sb.append("T.A_USERKBN_CD =  K.A_USERKBN_CD AND ");
        sb.append("K.A_SC_CD = ? AND ");
        sb.append("K.A_EIGYO_CD = ? AND ");
        sb.append("K.A_SITEN_CD = ? ");

        sb.append("UNION ");

        // 基本監視の統制端末
        sb.append("SELECT ");
        sb.append(USER_HINT + " ");
// CWK2-0045SP 修正行
        sb.append("T.A_TERM_ID, ");
        sb.append("T.A_USERKBN_CD, ");
        sb.append("T.A_KTERM_SBT, ");
        sb.append("T.A_KANSI_FLG ");

        sb.append("FROM ");
        sb.append("E_SERVER  S, ");
        sb.append("E_DELY_TERM  D, ");
// CWK2-0045SP 修正開始
//        sb.append("E_TERM  T, ");
//        sb.append("E_USER  U ");
        sb.append("E_TERM  T ");
// CWK2-0045SP 修正終了

        sb.append("WHERE ");
        sb.append("S.A_IP_ADDRESS =  ? AND ");
        sb.append("S.A_SERVERM_ID = D.A_SERVERM_ID AND ");
        sb.append("D.A_TERM_ID = T.A_TERM_ID AND ");
        sb.append("T.A_KANSI_FLG = ? AND ");
        sb.append("T.A_TERM_POS_CD = ? AND ");
// CWK2-0045SP 修正開始
//        sb.append("T.A_TERM_ID =  U.A_TERM_ID AND ");
//        sb.append("T.A_USERKBN_CD =  U.A_USERKBN_CD AND ");
//        sb.append("U.A_SC_CD = ? AND ");
//        sb.append("U.A_EIGYO_CD = ? AND ");
//        sb.append("U.A_SITEN_CD = ? ");
        sb.append("T.A_USERKBN_CD = " + UserDivCdConstants.REGULATION_TERMINAL_USER);
// CWK2-0045SP 修正終了

        sb.append("UNION ");

        // ブロック支店のみ設定有
        sb.append("SELECT ");
        sb.append(USER_HINT + " ");
        sb.append("U.A_TERM_ID, ");
        sb.append("T.A_USERKBN_CD, ");
        sb.append("T.A_KTERM_SBT, ");
        sb.append("T.A_KANSI_FLG ");

        sb.append("FROM ");
        sb.append("E_SERVER  S, ");
        sb.append("E_DELY_TERM  D, ");
        sb.append("E_TERM  T, ");
        sb.append("E_USER  U ");

        sb.append("WHERE ");
        sb.append("S.A_IP_ADDRESS =  ? AND ");
        sb.append("S.A_SERVERM_ID = D.A_SERVERM_ID AND ");
        sb.append("D.A_TERM_ID = T.A_TERM_ID AND ");
        sb.append("T.A_KANSI_FLG = ? AND ");
        sb.append("T.A_TERM_POS_CD = ? AND ");
        sb.append("T.A_TERM_ID =  U.A_TERM_ID AND ");
        sb.append("T.A_USERKBN_CD =  U.A_USERKBN_CD AND ");
        sb.append("U.A_SC_CD = ? AND ");
        sb.append("U.A_EIGYO_CD = ? AND ");
        sb.append("U.A_SITEN_CD = ? ");

        sb.append("UNION ");

        // ブロック支店、県域支店のみ指定有
        sb.append("SELECT ");
        sb.append(USER_HINT + " ");
        sb.append("U.A_TERM_ID, ");
        sb.append("T.A_USERKBN_CD, ");
        sb.append("T.A_KTERM_SBT, ");
        sb.append("T.A_KANSI_FLG ");

        sb.append("FROM ");
        sb.append("E_SERVER  S, ");
        sb.append("E_DELY_TERM  D, ");
        sb.append("E_TERM  T, ");
        sb.append("E_USER  U ");

        sb.append("WHERE ");
        sb.append("S.A_IP_ADDRESS =  ? AND ");
        sb.append("S.A_SERVERM_ID = D.A_SERVERM_ID AND ");
        sb.append("D.A_TERM_ID = T.A_TERM_ID AND ");
        sb.append("T.A_KANSI_FLG = ? AND ");
        sb.append("T.A_TERM_POS_CD = ? AND ");
        sb.append("T.A_TERM_ID =  U.A_TERM_ID AND ");
        sb.append("T.A_USERKBN_CD =  U.A_USERKBN_CD AND ");
        sb.append("U.A_SC_CD = ? AND ");
        sb.append("U.A_EIGYO_CD = ? AND ");
        sb.append("U.A_SITEN_CD = ? ");

        sb.append("UNION ");

        // ブロック支店、県域支店、サービスセンタの設定有
        sb.append("SELECT ");
        sb.append(USER_HINT + " ");
        sb.append("U.A_TERM_ID, ");
        sb.append("T.A_USERKBN_CD, ");
        sb.append("T.A_KTERM_SBT, ");
        sb.append("T.A_KANSI_FLG ");

        sb.append("FROM ");
        sb.append("E_SERVER  S, ");
        sb.append("E_DELY_TERM  D, ");
        sb.append("E_TERM  T, ");
        sb.append("E_USER  U ");

        sb.append("WHERE ");
        sb.append("S.A_IP_ADDRESS =  ? AND ");
        sb.append("S.A_SERVERM_ID = D.A_SERVERM_ID AND ");
        sb.append("D.A_TERM_ID = T.A_TERM_ID AND ");
        sb.append("T.A_KANSI_FLG = ? AND ");
        sb.append("T.A_TERM_POS_CD = ? AND ");
        sb.append("T.A_TERM_ID =  U.A_TERM_ID AND ");
        sb.append("T.A_USERKBN_CD =  U.A_USERKBN_CD AND ");
        sb.append("U.A_SC_CD = ? AND ");
        sb.append("U.A_EIGYO_CD = ? AND ");
        sb.append("U.A_SITEN_CD = ? ");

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

        AlarmBO bo = (AlarmBO) ibo;

        int index = 1;

        ps.setString(index++, AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS));
        ps.setInt(index++, KansiFlagConstants.INDIVIDUAL);
        ps.setInt(index++, TermPosCdConstants.INDIVIDUAL);
        ps.setInt(index++, bo.getScCd());
        ps.setInt(index++, bo.getEigyoCd());
        ps.setInt(index++, bo.getSitenCd());

        ps.setString(index++, AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS));
        ps.setInt(index++, KansiFlagConstants.BASIC);
        ps.setInt(index++, TermPosCdConstants.BASIC);
// CWK2-0045SP 削除開始
//        ps.setInt(index++, PublishingConstants.DB_INT_NULL);
//        ps.setInt(index++, PublishingConstants.DB_INT_NULL);
//        ps.setInt(index++, PublishingConstants.DB_INT_NULL);
// CWK2-0045SP 削除終了

        ps.setString(index++, AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS));
        ps.setInt(index++, KansiFlagConstants.BASIC);
        ps.setInt(index++, TermPosCdConstants.BASIC);
        ps.setInt(index++, PublishingConstants.DB_INT_NULL);
        ps.setInt(index++, PublishingConstants.DB_INT_NULL);
        ps.setInt(index++, bo.getSitenCd());

        ps.setString(index++, AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS));
        ps.setInt(index++, KansiFlagConstants.BASIC);
        ps.setInt(index++, TermPosCdConstants.BASIC);
        ps.setInt(index++, PublishingConstants.DB_INT_NULL);
        ps.setInt(index++, bo.getEigyoCd());
        ps.setInt(index++, bo.getSitenCd());

        ps.setString(index++, AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS));
        ps.setInt(index++, KansiFlagConstants.BASIC);
        ps.setInt(index++, TermPosCdConstants.BASIC);
        ps.setInt(index++, bo.getScCd());
        ps.setInt(index++, bo.getEigyoCd());
        ps.setInt(index++, bo.getSitenCd());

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

        List list = new ArrayList();

        while (rs.next()) {
            TerminalBO bo = new TerminalBO();
            bo.setTermId(rs.getString("A_TERM_ID"));
            bo.setTermSbt(rs.getInt("A_USERKBN_CD"));
            bo.setKtermSbt(rs.getInt("A_KTERM_SBT"));
            bo.setKansiFlg(rs.getInt("A_KANSI_FLG"));
            list.add(bo);

            if (MHH.isDebug()) {
                MHH.debug("termId: " + rs.getString("A_TERM_ID")
                        + ", termSbt: " + rs.getInt("A_USERKBN_CD")
                        + ", kTermSbt: " + rs.getInt("A_KTERM_SBT")
                        + ", kansiFlg: " + rs.getInt("A_KANSI_FLG"));
            }
        }

        return list;
    }
}

/*
 * $Log: SelectChargeTerminalDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */