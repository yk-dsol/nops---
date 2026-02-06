package jp.co.ntt_f.ops.publishing.common.bizcomponent.updatepublishinginfo;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
// CWIII-0657 行修正
//import jp.co.ntt_f.ops.publishing.common.services.db.AbstractDblinkSelectDAO;
import jp.co.ntt_f.ops.common.util.db.AbstractDblinkSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ユーザを検索します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] CWK2-0169MA 対応により追加。</p>
 * <p>Copyright(c) 2006,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 2006/09/07 西田 淳 初版
 * @author 2017/01/23 飯島 健一 CWIII-0657 変更
 * @see AbstractDblinkSelectDAO
 */
public final class SelectUserDAO extends AbstractDblinkSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ユーザ検索";

    /**
     * DAO名です。
     */
    private static final String DAO_NAME = "SelectUserDAO";

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SelectUserDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
     public SelectUserDAO(String newFunctionName, String newUserId) {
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

        UserBO param = (UserBO)bo;

        StringBuffer sb = new StringBuffer();

        sb.append("SELECT ");
        sb.append(DBUtil.createSelHint("", DAO_NAME));
        sb.append(" A_USER_KAN_ID, ");
        sb.append(" A_USER_ID, ");
        sb.append(" A_USER_NM, ");
        sb.append(" A_USERKBN_CD, ");
        sb.append(" A_SITEN_CD, ");
        sb.append(" A_EIGYO_CD, ");
        sb.append(" A_SC_CD, ");
        sb.append(" A_TERM_ID, ");
        sb.append(" A_REC_TIMESTAMP, ");
        sb.append(" A_REC_UPDATE_ID ");
        sb.append(" FROM ");
        sb.append(" E_USER ");

        sb.append(" WHERE A_TERM_ID = ? AND ");
        // 監視端末、もしくは統制端末の場合
        if (param.getUserkbnCd() == UserDivCdConstants.MONITORING_TERMINAL_USER
                || param.getUserkbnCd() == UserDivCdConstants.REGULATION_TERMINAL_USER) {
            sb.append(" (A_USERKBN_CD = " + UserDivCdConstants.MONITORING_TERMINAL_USER + " OR ");
            sb.append(" A_USERKBN_CD = " + UserDivCdConstants.REGULATION_TERMINAL_USER + ") ");

        } else {
            sb.append(" A_USERKBN_CD = ? ");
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
    protected PreparedStatement setParameter(PreparedStatement ps,
            IBusinessObject ibo) throws SQLException {
        UserBO param = (UserBO)ibo;
        int index = 1;
        ps.setString(index++, param.getTermId());
        // 監視端末でも統制端末でもない場合
        if (param.getUserkbnCd() != UserDivCdConstants.MONITORING_TERMINAL_USER
                && param.getUserkbnCd() != UserDivCdConstants.REGULATION_TERMINAL_USER) {
            ps.setInt(index++, param.getUserkbnCd());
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
        List list = new ArrayList();
        while (rs.next()) {
            UserBO bo = new UserBO();
            bo.setUserKanId(rs.getLong("A_USER_KAN_ID"));
            bo.setUserId(rs.getString("A_USER_ID"));
            bo.setUserNm(rs.getString("A_USER_NM"));
            bo.setUserkbnCd(rs.getInt("A_USERKBN_CD"));
            bo.setSitenCd(rs.getInt("A_SITEN_CD"));
            bo.setEigyoCd(rs.getInt("A_EIGYO_CD"));
            bo.setScCd(rs.getInt("A_SC_CD"));
            bo.setTermId(rs.getString("A_TERM_ID"));
            bo.setRecTimestamp(rs.getTimestamp("A_REC_TIMESTAMP"));
            bo.setRecUpdateId(rs.getString("A_REC_UPDATE_ID"));
            list.add(bo);
        }
        return list;
    }
}

/*
 * $Log$
 */