package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setuptermcompose;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CWK2-0041 S後 追加行
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
import jp.co.ntt_f.ops.common.constants.KansipCdConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setuptermcompose.SetupTermComposeBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 端末グループに所属する端末の個別監視フラグの取得を行うDAOクラスです。</p>
 * <p>[詳 細] 特にありません。
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/12/25 CWK2-0041 S後 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 * @author 2006/12/25 鈴木 加奈 CWK2-0041 S後
 */
public final class SelectSetupTermComposeIndividualDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectSetupTermComposeIndividualDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SELECT_SETUP_TERM_COMPOSE_INDIVIDUAL_DAO";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SelectSetupTermComposeIndividualDAO.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     */
     public SelectSetupTermComposeIndividualDAO(String userId) {
         super(FUNCTION_NAME, userId);
     }

     /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        StringBuffer sb = new StringBuffer();
        sb.append("SELECT ");
        sb.append(DBUtil.createSelHint("", this.getClass().getName()) + " ");
        // CWK2-0041 S後 修正開始
        //sb.append(" E_TERM.A_KANSI_FLG ");
        //sb.append("FROM ");
        //sb.append(" E_TERM ");
        //sb.append("WHERE ");
        //sb.append(" E_TERM.A_TERM_ID = ");
        //sb.append(" ( ");
        //sb.append("    SELECT ");
        //sb.append("     MIN(E_KNS_KEI_KBN.A_TERM_ID) ");
        //sb.append("    FROM ");
        //sb.append("      E_KNS_KEI_KBN ");
        //sb.append("    WHERE ");
        //sb.append("        E_KNS_KEI_KBN.A_KANSIP_CD = " + KansipCdConstants.USINGPATTERN + " ");
        //sb.append("        AND E_KNS_KEI_KBN.A_TERM_GID = ? ");
        //sb.append(" ) AND ( ");
        //sb.append("    E_TERM.A_USERKBN_CD = " + UserDivCdConstants.MONITORING_TERMINAL_USER + " ");
        //sb.append("    OR E_TERM.A_USERKBN_CD = " + UserDivCdConstants.REGULATION_TERMINAL_USER + " ");
        //sb.append(" ) ");
        sb.append(" COUNT(A.A_TERM_SBT_ID) TERM_COUNT ");
        sb.append("FROM ");
        sb.append(" E_TERM A, E_KNS_KEI_KBN B ");
        sb.append("WHERE ");
        sb.append(" A.A_TERM_ID = B.A_TERM_ID ");
        sb.append("AND ");
        sb.append(" (A.A_USERKBN_CD = ").append(UserDivCdConstants.MONITORING_TERMINAL_USER).append(" ");
        sb.append    (" OR A.A_USERKBN_CD = ").append(UserDivCdConstants.REGULATION_TERMINAL_USER).append(") ");
        sb.append("AND ");
        sb.append(" A.A_KANSI_FLG = ").append(KansiFlagConstants.INDIVIDUAL).append(" ");
        sb.append("AND ");
        sb.append(" B.A_KANSIP_CD = ").append(KansipCdConstants.USINGPATTERN).append(" ");
        sb.append("AND ");
        sb.append(" B.A_TERM_GID = ?");
        // CWK2-0041 S後 修正終了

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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject ibo) throws SQLException {
        SetupTermComposeBO bo = (SetupTermComposeBO)ibo;
        int i = 1;
        ps.setLong(i++, bo.getTermGroupId());          //端末グループID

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

        if (rs.next()) {
            // CWK2-0041 S後 修正行
            //個別監視フラグ
            //list.add(new Integer(rs.getInt("A_KANSI_FLG")));
            // 個別端末件数
            list.add(new Integer(rs.getInt("TERM_COUNT")));
        }

        return list;
    }
}

/*
 * $Log: SelectSetupTermComposeIndividualDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
