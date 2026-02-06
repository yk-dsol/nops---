package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setuptermcompose;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setuptermcompose.SetupTermComposeBO;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.constants.KeihoKakuninFlgConstants;

/**
 * <p>[概 要] 他パターンで設定されている監視警報区分を取得する処理を行うDAOクラスです。</p>
 * <p>[詳 細] 特にありません。
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 木下 章子
 */
public final class SelectSetupTermComposePtnInfoDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectSetupTermComposePtnInfoDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SELECT_SETUP_TERM_COMPOSE_PTN_INFO_DAO";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SelectSetupTermComposePtnInfoDAO.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     */
     public SelectSetupTermComposePtnInfoDAO(String userId) {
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
        if (MHH.isDebug()) {
            MHH.debug("SELECT_SETUP_TERM_COMPOSE_PTN_INFO createSql START");
        }
        StringBuffer sb = new StringBuffer();
        sb.append("SELECT ");
        sb.append(DBUtil.createSelHint("", this.getClass().getName()) + " ");
        sb.append(" RTRIM(A.A_KANSIP_CD) A_KANSIP_CD ");
        sb.append(",RTRIM(A.A_KANSIP_NM) A_KANSIP_NM ");
        sb.append("FROM ");
        sb.append("       E_KANSI_PTN   A ");
        sb.append("      ,E_KNS_KEI_KBN B ");
        sb.append("WHERE A.A_KANSIP_CD = B.A_KANSIP_CD ");
        sb.append("AND   B.A_TERM_ID = ? ");
        sb.append("AND   B.A_KEIHO_KAKUNIN_FLG = ? ");
        sb.append("ORDER BY  TO_NUMBER(A.A_KANSIP_CD) ");
        if (MHH.isDebug()) {
            MHH.debug("SELECT_SETUP_TERM_COMPOSE_PTN_INFO createSql END");
        }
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
        if (MHH.isDebug()) {
            MHH.debug("SELECT_SETUP_TERM_COMPOSE_PTN_INFO setParameter END");
        }
        SetupTermComposeBO bo = (SetupTermComposeBO)ibo;
        int i = 1;
        ps.setString(i++, bo.getTermManageId());          //端末グループID(監視警報区分(故障))
        ps.setInt(i++, KeihoKakuninFlgConstants.FLAG_ON); //警報確認フラグ(ON)

        if (MHH.isDebug()) {
            MHH.debug("SELECT_SETUP_TERM_COMPOSE_PTN_INFO setParameter END | TERM_ID = " + bo.getTermManageId());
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

        if (MHH.isDebug()) {
            MHH.debug("SELECT_SETUP_TERM_COMPOSE_PTN_INFO getResult START");
        }

        List list = new ArrayList();

        SetupTermComposeBO row = new SetupTermComposeBO();
        if (rs.next()) {
            //監視パターン名称をセット
            row.setMonitorPatternCd(rs.getString("A_KANSIP_CD"));
            row.setMonitorPatternName(rs.getString("A_KANSIP_NM"));
            list.add(row);
        }

        if (MHH.isDebug()) {
            MHH.debug("SELECT_SETUP_TERM_COMPOSE_PTN_INFO getResult END");
        }
        return list;
    }
}

/*
 * $Log: SelectSetupTermComposePtnInfoDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
