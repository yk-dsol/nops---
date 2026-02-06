package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.dispmonitorarea;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.dispmonitorarea.DispMonitorAreaBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 端末管理1情報取得DAOクラスです。</p>
 * <p>[詳 細] 端末管理ID(画面間パラメータまたは端末共通情報)をキーに個別監視フラグとユーザ区分CDを取得します。</p>
 * <p>[備 考] OR句を使用するためSimpleSQLExecuterクラスを使用できないため、DAOで情報を取得します。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 後藤 正樹
 */
public final class DispMonitorAreaTermInfoDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DispMonitorAreaTermInfoDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SELECT_DISP_MONITOR_AREA_TERM_INFO_DAO";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "DispMonitorAreaTermInfoDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(DispMonitorAreaTermInfoDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     */
    public DispMonitorAreaTermInfoDAO(String userId) {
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

        DispMonitorAreaBO param = (DispMonitorAreaBO)bo;

        StringBuffer sb = new StringBuffer();

        sb.append(" SELECT ");
        sb.append(HINT); //ヒント句
        //取得項目
        sb.append("    A_KANSI_FLG ");
        sb.append("  , A_USERKBN_CD ");
        sb.append(" FROM ");
        //エンティティ
        sb.append("  E_TERM ");
        //抽出条件
        sb.append(" WHERE ");
        sb.append("      A_TERM_ID    = ? ");

        //監視端末ユーザの場合
        if (param.getUserKbnCd() == UserDivCdConstants.MONITORING_TERMINAL_USER) {
            sb.append("  AND A_USERKBN_CD = ? ");
        //統制監視端末ユーザの場合
        } else if (param.getUserKbnCd() == UserDivCdConstants.REGULATION_TERMINAL_USER) {
            sb.append("  AND (   A_USERKBN_CD = ?  OR A_USERKBN_CD = ?) ");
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

        List result = new ArrayList();

        while (rs.next()) {
            DispMonitorAreaBO row = new DispMonitorAreaBO();
            row.setKansiFlg(rs.getInt("A_KANSI_FLG"));
            row.setSelectedUserKbnCd(rs.getInt("A_USERKBN_CD"));
            result.add(row);
        }

        return result;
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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject ibo)
    throws SQLException {

        int index = 1;
        DispMonitorAreaBO param = (DispMonitorAreaBO)ibo;

        //埋め込み文字設定
        //監視端末ユーザの場合
        if (param.getUserKbnCd() == UserDivCdConstants.MONITORING_TERMINAL_USER) {
            ps.setString(index++, param.getTermId());
            ps.setInt(index++, UserDivCdConstants.MONITORING_TERMINAL_USER);
        //統制監視端末ユーザの場合
        } else if (param.getUserKbnCd() == UserDivCdConstants.REGULATION_TERMINAL_USER) {
            ps.setString(index++, param.getSelectedTermId());
            ps.setInt(index++, UserDivCdConstants.MONITORING_TERMINAL_USER);
            ps.setInt(index++, UserDivCdConstants.REGULATION_TERMINAL_USER);
        }
        return ps;
    }
}

/*
 * $Log: DispMonitorAreaTermInfoDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
