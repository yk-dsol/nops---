package jp.co.ntt_f.ops.publishing.common.services.db;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalBO;
import jp.co.ntt_f.ops.common.constants.InitLoadKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 監視端末ユーザ、統制措置者端末ユーザの端末管理テーブルの初期ロード区分を更新します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 * @see AbstractDblinkUpdateDAO
 */
public final class UpdateInitLoadKbnMonitorTermDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UpdateInitLoadKbnMonitorTermDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "初期ロード区分更新処理（監視端末ユーザ、統制措置者端末ユーザ）";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
     public UpdateInitLoadKbnMonitorTermDAO(String newFunctionName, String newUserId) {
         super(newFunctionName, newUserId);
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

        sb.append("UPDATE ");
        sb.append(DBUtil.createUpdHint("", "UpdateInitLoadKbnMonitorTermDAO"));

        sb.append("E_TERM");
        sb.append(" SET ");
        sb.append("A_INIT_LOAD_KBN_CD = " + InitLoadKbnCdConstants.ALL + ", ");
        sb.append("A_REC_TIMESTAMP = SYSDATE, ");
        sb.append("A_REC_UPDATE_ID = ? ");

        sb.append("WHERE ");
        sb.append("A_TERM_ID = ? AND ");
        sb.append("(A_USERKBN_CD = " + UserDivCdConstants.MONITORING_TERMINAL_USER + " OR ");
        sb.append("A_USERKBN_CD = " + UserDivCdConstants.REGULATION_TERMINAL_USER + ") ");

        return sb.toString();
    }

    /**
     * <p>[概 要] 実行するテーブルロック用のSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必要に応じて実装して下さい。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createLockSql(IBusinessObject bo) {

        StringBuffer sb = new StringBuffer();

        sb.append("SELECT ");
        sb.append(DBUtil.createSelHint("", "UpdateInitLoadKbnMonitorTermDAO"));

        sb.append("A_TERM_ID ");
        sb.append("FROM E_TERM ");
        sb.append("WHERE ");
        sb.append("A_TERM_ID = ? AND ");
        sb.append("(A_USERKBN_CD = " + UserDivCdConstants.MONITORING_TERMINAL_USER + " OR ");
        sb.append("A_USERKBN_CD = " + UserDivCdConstants.REGULATION_TERMINAL_USER + ") FOR UPDATE NOWAIT");

        return sb.toString();
    }

    /**
     * <p>[概 要] テーブルロック用のSQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必要に応じて実装して下さい。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param ibo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setLockParameter(PreparedStatement ps,
            IBusinessObject ibo) throws SQLException {

        TerminalBO param = (TerminalBO)ibo;

        int index = 1;

        ps.setString(index++, param.getTermId());

        return ps;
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

        TerminalBO param = (TerminalBO)ibo;

        int index = 1;

        ps.setString(index++, param.getRecUpdateId());
        ps.setString(index++, param.getTermId());

        return ps;
    }
}

/*
 * $Log: UpdateInitLoadKbnMonitorTermDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */