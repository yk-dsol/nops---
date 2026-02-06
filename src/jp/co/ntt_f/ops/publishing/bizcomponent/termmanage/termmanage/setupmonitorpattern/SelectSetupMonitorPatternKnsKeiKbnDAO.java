package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setupmonitorpattern;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupmonitorpattern.SetupMonitorPatternBO;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;

/**
 * <p>[概 要] 監視警報区分Enより監視警報区分情報を取得するDAOクラスです。</p>
 * <p>[詳 細] 特にありません。
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 木下 章子
 */
public final class SelectSetupMonitorPatternKnsKeiKbnDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectSetupMonitorPatternKnsKeiKbnDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SELECT_SETUP_MONITOR_PATTERN_KNS_KEI_KBN_DAO";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SelectSetupMonitorPatternKnsKeiKbnDAO.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     */
    public SelectSetupMonitorPatternKnsKeiKbnDAO(String userId) {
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
            MHH.debug(FUNCTION_NAME + " createSql START");
        }

        StringBuffer sb = new StringBuffer();
        sb.append("SELECT ");
        sb.append(DBUtil.createSelHint("", this.getClass().getName()) + " ");
        sb.append("      A_TERM_GID       A_TERM_GID   ");            // 端末グループID
        sb.append("     ,RTRIM(A_TERM_ID) A_TERM_ID    ");            // 端末管理ID
        sb.append("     ,A_KEIHOU_KBN     A_KEIHOU_KBN ");            // 警報区分CD
        sb.append("     ,A_KEIHO_KAKUNIN_FLG  A_KEIHO_KAKUNIN_FLG "); // 警報確認FLG
        sb.append("FROM  E_KNS_KEI_KBN     ");                        // 監視警報区分
        sb.append("WHERE A_KANSIP_CD = ? ");                          // 監視パターンCD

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
        // 監視パターンCDをセット
        SetupMonitorPatternBO bo = (SetupMonitorPatternBO)ibo;
        // 監視パターンCD
        ps.setString(1, bo.getKansipCd());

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
            List row = new ArrayList();
            row.add(Long.toString(rs.getLong("A_TERM_GID")));            // 端末グループID
            row.add(rs.getString("A_TERM_ID"));                            // 端末管理ID
            row.add(Integer.toString(rs.getInt("A_KEIHOU_KBN")));          // 警報区分CD
            row.add(Integer.toString(rs.getInt("A_KEIHO_KAKUNIN_FLG")));   // 警報確認FLG
            list.add(row);
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " getResult END");
        }

        return list;
    }
}

/*
 * $Log: SelectSetupMonitorPatternKnsKeiKbnDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
