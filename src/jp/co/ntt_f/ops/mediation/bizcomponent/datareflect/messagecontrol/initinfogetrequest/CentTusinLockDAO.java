package jp.co.ntt_f.ops.mediation.bizcomponent.datareflect.messagecontrol.initinfogetrequest;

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
import jp.co.ntt_f.ops.message.eis.node.InitInfoGetReqRequestBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] センタ接続装置・通信サーバ管理排他制御処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] この処理では 同一キーでの他のトランザクションでの更新を
 *            待機させるために FOR UPDATE を使用しています。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西田 淳
 */
final class CentTusinLockDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CentTusinLockDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "センタ接続装置・通信サーバ管理排他制御処理";

    /**
     * ヒント句です。
     */
    private static final String HINT
        = DBUtil.createSelHint("", "CentTusinLockDAO");

    /**
     * 検索用のSQL文です。
     */
    private static final String SQL =
          "SELECT " + HINT + " A.A_CENTER_DIV_ID, A.A_PATH_FLG A_PATH_FLG "
        + "  FROM E_CENT_TUSIN A "
        + " WHERE EXISTS ( "
        + "    SELECT B.A_CENTER_DIV_ID "
        + "      FROM E_XFER B "
        + "     WHERE A.A_CENTER_DIV_ID = B.A_CENTER_DIV_ID "
        + "       AND B.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        + "       AND B.A_XFER_ID = ? "
        + " ) "
        + "   FOR UPDATE "
        + "";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CentTusinLockDAO() {
        super(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public CentTusinLockDAO(String newUserId) {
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
            ret.add(rsWrap.getIntegerClass("A_PATH_FLG"));
        }
        return ret;
    }

}

/*
 * $Log: CentTusinLockDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
