package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setupmonitorpattern;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KansipCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoKakuninFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupmonitorpattern.SetupMonitorPatternBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 監視警報区分より、パターン切替前と、パターン切替後の差分をを取得するDAOクラスです。</p>
 * <p>[詳 細] 特にありません。
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 木下 章子
 */
public final class SelectSetupMonitorPatternKnsKeiKbnOffDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectSetupMonitorPatternKnsKeiKbnOffDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 機能名です。
     */
    private static final String FUNCTION_NAME = "SELECT_SETUP_MONITOR_PATTERN_KNS_KEI_KBN_OFF_DAO";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SelectSetupMonitorPatternKnsKeiKbnOffDAO.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     */
    public SelectSetupMonitorPatternKnsKeiKbnOffDAO(String userId) {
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
            MHH.debug(FUNCTION_NAME +  " createSql START");
        }

        StringBuffer sb = new StringBuffer();
        sb.append("SELECT ");
        sb.append(DBUtil.createSelHint("", this.getClass().getName()) + " ");
        sb.append("       A_TERM_ID                         ");   //端末管理ID
        sb.append("       ,A_KEIHOU_KBN                     ");   //警報区分ＣＤ
        sb.append("  FROM E_KNS_KEI_KBN                     ");   //監視警報区分
        sb.append(" WHERE A_KANSIP_CD = ?                   ");   //監視パターンCD(パターン切替前)
        sb.append("   AND A_KEIHO_KAKUNIN_FLG = ?           ");   //警報確認FLG
        sb.append(" MINUS                                   ");
        sb.append("SELECT ");
        sb.append(DBUtil.createSelHint("", this.getClass().getName()) + " ");
        sb.append("       A_TERM_ID                         ");   //端末管理ID
        sb.append("       ,A_KEIHOU_KBN                     ");   //警報区分ＣＤ
        sb.append("  FROM E_KNS_KEI_KBN                     ");   //監視警報区分
        sb.append(" WHERE A_KANSIP_CD = ?                   ");   //監視パターンCD(パターン切替後)
        sb.append("   AND A_KEIHO_KAKUNIN_FLG = ?           ");   //警報確認FLG

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " createSql END");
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
        SetupMonitorPatternBO bo = (SetupMonitorPatternBO)ibo;
        int i = 1;
        ps.setString(i++, KansipCdConstants.USINGPATTERN);       //監視パターンCD(運用中)
        ps.setInt(i++, KeihoKakuninFlgConstants.FLAG_OFF);       //警報確認フラグ
        ps.setString(i++, bo.getKansipCd());                     //監視パターンCD(パターン切替後)
        ps.setInt(i++, KeihoKakuninFlgConstants.FLAG_OFF);       //警報確認フラグ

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

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " getResult START");
        }

        while (rs.next()) {
            list.add(rs.getString("A_TERM_ID"));  //端末管理ID
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " getResult END");
        }

        return list;
    }
}

/*
 * $Log: SelectSetupMonitorPatternKnsKeiKbnOffDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
