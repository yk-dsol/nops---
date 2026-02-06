package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.mediationcomm;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.eis.node.items.XferunitId;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 通信SVのIPアドレス取得クラスです。</p>
 * <p>[詳 細] 検索キー(情報転送装置ユニットID:sotiId)です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 */
final class XferunitMediationIpSelectDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: XferunitMediationIpSelectDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "送信先通信サーバIPアドレス取得処理(情報転送装置ユニット)";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "XferunitMediationIpSelectDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
          "SELECT " + HINT
                + " A_IP_ADDRESS"
         + " FROM E_CENT_TUSIN"
        + " WHERE A_CENTER_DIV_ID"
              + " = ( SELECT A_CENTER_DIV_ID FROM E_XFER"
                   + " WHERE A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
                     + " AND A_XFER_ID"
                         + " = ( SELECT A_XFER_ID FROM E_XFERUNIT"
                              + " WHERE A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
                                + " AND A_XFERUNIT_ID = ? )"
                 + ")";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public XferunitMediationIpSelectDAO() {
        this(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 実行機能名を登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID(null)
     */
    public XferunitMediationIpSelectDAO(String newFunctionName, String newUserId) {
        super(newFunctionName, newUserId);
    }


    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        return SELECT_SQL;
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(
            PreparedStatement ps,
            IBusinessObject bo
    ) throws SQLException {

        // 受け取るのは情報転送装置ユニットＩＤです。
        XferunitId xferunitId = (XferunitId)bo;
        PreparedStatementWrap psWrap = new PreparedStatementWrap(ps);

        psWrap.setString(1, xferunitId.getValue());

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        ResultSetWrap rsWrap = new ResultSetWrap(rs);
        ArrayList rsList = new ArrayList();

        // 複数行は選択されないはずなので、ひとつだけ取得して返します。
        if (rsWrap.next()) {
            // NOT NULL項目なのでNULLは返ってきません。
            rsList.add(rsWrap.getString("A_IP_ADDRESS"));
            return rsList;
        } else {
            // 検索結果がなかった場合
            return null;
        }
    }

}

/*
 * $Log: XferunitMediationIpSelectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
