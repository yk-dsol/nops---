package jp.co.ntt_f.ops.mediation.bizcomponent.datareflect.messagecontrol.initinfogetrequest;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.MureTushinCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.eis.node.InitInfoGetReqRequestBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ユニット初期情報取得中ＲＥ取得処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西田 淳
 */
final class UnitInitInfoReGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UnitInitInfoReGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ユニット初期情報取得中ＲＥ取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT
        = DBUtil.createSelHint("", "UnitInitInfoReGetDAO");

    /**
     * 検索用のSQL文です。
     */
    private static final String SQL =
          "SELECT " + HINT + " COUNT(A.A_XFER_ID) RE_COUNT "
        + "  FROM E_XFER_POS A, "
        + "       E_XFER B, "
        + "       E_XFER C "
        + " WHERE A.A_XFER_ID = B.A_XFER_ID "
        + "   AND B.A_CENTER_DIV_ID = C.A_CENTER_DIV_ID "
        + "   AND C.A_XFER_ID = ? "
        + "   AND A.A_MURE_TUSHIN_CD = " + MureTushinCdConstants.REQUEST
        + "   AND B.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        + "   AND C.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        + "";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public UnitInitInfoReGetDAO() {
        super(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public UnitInitInfoReGetDAO(String newUserId) {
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
        return SQL;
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
            PreparedStatement ps, IBusinessObject bo) throws SQLException {
        InitInfoGetReqRequestBO param = (InitInfoGetReqRequestBO)bo;
        PreparedStatementWrap psWrap = new PreparedStatementWrap(ps);
        psWrap.setString(1, param.getXferId().getValue());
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
        if (rsWrap.next()) {
            ret.add(rsWrap.getIntegerClass("RE_COUNT"));
        }
        return ret;
    }

}

/*
 * $Log: UnitInitInfoReGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
