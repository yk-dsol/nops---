package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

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
 * <p>[概 要] ビルEnからエンジン有無を取得します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/02/07 CWK2-0036 SI3 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
final class EngineFlgGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EngineFlgGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "エンジン有無取得クラス";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "EngineFlgGetDAO");

    /**
     * 検索用のSQL文です。
     */
    private static final String SELECT_SQL =
        "SELECT " + HINT
        +       " A_ENGINE_FLG"
        +  " FROM E_KIKIBILL"    // ビルE
        +  " WHERE A_BILL_ID    = ?"   // パラメータ: ビルID
        +    " AND A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON; // "現用データ"

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EngineFlgGetDAO() {
        this(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザＩＤ（null）
     */
    public EngineFlgGetDAO(String newFunctionName, String newUserId) {
        super(newFunctionName, newUserId);
    }


    /**
     * <p>[概 要] 実行するSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        return SELECT_SQL;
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

        // 受け取るのは電力共有子ビル情報グループです。
        ComElecChildBilInfoGroupBO param = (ComElecChildBilInfoGroupBO)bo;
        PreparedStatementWrap psWrap = new PreparedStatementWrap(ps);

        psWrap.setString(1, param.getChildBilId());  // ビルID(電力共有子ビル)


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

        List ret = new ArrayList();
        ResultSetWrap rsWrap = new ResultSetWrap(rs);

        while (rsWrap.next()) {
            // null許可項目です。
            // 1件だけが返されるはずです。
            ret.add(rsWrap.getIntegerClass("A_ENGINE_FLG"));
        }


        return ret;
    }

}

/*
 * $Log: EngineFlgGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
