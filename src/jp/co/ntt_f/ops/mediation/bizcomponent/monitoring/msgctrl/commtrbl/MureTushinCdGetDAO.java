package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.msgctrl.commtrbl;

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
 * <p>[概 要] 対象REのMURE通信状態判定CDを取得します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7, Oracle JDBC Driver 11.2.0</p>
 * <p>[履 歴] 2012/04/02 II-V1-5-3 変更</p>
 * <p>Copyright(c) 2005,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 * @author 2012/04/02 京谷 和浩 II-V1-5-3 変更
 */
final class MureTushinCdGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MureTushinCdGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "MURE通信状態判定CD取得クラス";

    /**
     * ヒント句です。
     */
    // II-V1-5-3 更新開始
    //private static final String HINT = DBUtil.createSelHint("", "MureTushinCdGetDAO");
    private static final String HINT = DBUtil.createSelHint("INDEX(E_XFER_POS E_XFER_POS_P)", "MureTushinCdGetDAO");
    // II-V1-5-3 更新終了

    // II-V1-5-3 追加開始
    /**
     * ヒント句です。
     */
    private static final String HINT_XFER = DBUtil.createSelHint("INDEX(E_XFER E_XFER_N1)", "MureTushinCdGetDAO");
    // II-V1-5-3 追加終了

    /**
     * 検索用のSQL文です。
     */
    private StringBuffer selectSQL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MureTushinCdGetDAO() {
        super(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public MureTushinCdGetDAO(String newUserId) {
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

        // 現用フラグの定数です。
        final int genyou = GenyouFlgConstants.FLAG_ON;  // "現用データ"

        selectSQL = new StringBuffer();
        selectSQL.append("SELECT ").append(HINT);
        selectSQL.append      (" A_MURE_TUSHIN_CD");    // MURE通信状態判定CD
        // II-V1-5-3 追加開始
        selectSQL.append      (" ,A_RE_TUSHIN_CD");    // ＲＥ通信状態判定ＣＤ
        // II-V1-5-3 追加終了
        selectSQL.append (" FROM E_XFER_POS");       // 情報転送装置状態管理E
        selectSQL.append(" WHERE A_XFER_ID = ");
        // II-V1-5-3 更新開始
        //selectSQL.append      (" ( SELECT A_XFER_ID FROM E_XFER");
        selectSQL.append      (" ( SELECT ").append(HINT_XFER);
        selectSQL.append      ("   A_XFER_ID FROM E_XFER");
        // II-V1-5-3 更新終了
        selectSQL.append         (" WHERE A_CENTER_DIV_ID = ?");    // 1 センタ接続装置ID
        selectSQL.append           (" AND A_XFERUA_NO     = ?");    // 2 情報転送装置UA
        selectSQL.append           (" AND A_GENYOU_FLG    = ").append(genyou);
        selectSQL.append      (" )");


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

        MureTushinCdGetBO param = (MureTushinCdGetBO)bo;
        PreparedStatementWrap psWrap = new PreparedStatementWrap(ps);

        psWrap.setString(1, param.getCenterDivId().getValue());   // 1 センタ接続装置ID
        psWrap.setIntNull(2, param.getReUaNo().getValue());       // 2 情報転送装置UA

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

        // ユニークキー検索なので必ず1行だけが返されます。
        rsWrap.next();
        ret.add(rsWrap.getIntegerClass("A_MURE_TUSHIN_CD"));  // MURE通信状態判定CD
        // II-V1-5-3 追加開始
        ret.add(rsWrap.getIntegerClass("A_RE_TUSHIN_CD"));    // ＲＥ通信状態判定ＣＤ
        // II-V1-5-3 追加終了

        return ret;
    }

}

/*
 * $Log: MureTushinCdGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
