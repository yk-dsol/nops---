package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.msgctrl.bizrglt;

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
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 指定されたMURE配下のすべてのREについて、情報転送装置UAを取得します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
final class XferuaNoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: XferuaNoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "情報転送装置UA取得クラス";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "XferuaNoGetDAO");

    /**
     * 検索用のSQL文です。
     */
    private StringBuffer selectSQL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public XferuaNoGetDAO() {
        super(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public XferuaNoGetDAO(String newUserId) {
        super(FUNCTION_NAME, newUserId);
    }


    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        selectSQL = new StringBuffer();
        selectSQL.append("SELECT ").append(HINT);
        selectSQL.append(      " A_XFERUA_NO");  // 情報転送装置UA
        selectSQL.append( " FROM E_XFER");       // 情報転送装置E
        selectSQL.append(" WHERE A_CENTER_DIV_ID = ?");  // パラメータ1: センタ接続装置ID
        selectSQL.append(  " AND A_GENYOU_FLG    = ?");  // パラメータ2: 現用フラグ


        return selectSQL.toString();
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(
            PreparedStatement ps,
            IBusinessObject bo
    ) throws SQLException {

        // 受け取るのは業務規制対象装置情報です。
        RgltREInfoBO param = (RgltREInfoBO)bo;
        PreparedStatementWrap psWrap = new PreparedStatementWrap(ps);

        psWrap.setString(1, param.getCenterDivId());    // パラメータ1: センタ接続装置ID
        psWrap.setInt(2, GenyouFlgConstants.FLAG_ON);   // パラメータ2: "現用データ"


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

        ResultSetWrap rsWrap = new ResultSetWrap(rs);
        List ret = new ArrayList();

        while (rsWrap.next()) {

            ret.add(rsWrap.getShortClass("A_XFERUA_NO"));   // 情報転送装置UA
        }


        return ret;
    }

}

/*
 * $Log: XferuaNoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
