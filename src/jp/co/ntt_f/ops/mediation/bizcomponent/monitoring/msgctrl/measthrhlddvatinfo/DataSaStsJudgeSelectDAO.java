package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.msgctrl.measthrhlddvatinfo;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.DataSaStsConstants;
import jp.co.ntt_f.ops.common.constants.DataSasbtCdConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] データ反映処理状態判定検索クラスです。</p>
 * <p>[詳 細] 検索キー(センタ接続装置ＩＤ、ＲＥＵＡ番号)です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 */
final class DataSaStsJudgeSelectDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DataSaStsJudgeSelectDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "データ反映処理状態判定処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "DataSaStsJudgeSelectDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
          " select" + HINT
        + "    count(A_DATA_SA_STS) as COUNT_VAL"
        + " from"
        + "    E_DATA_SAKUSEI"
        + " inner join E_XFER on"
        + "    (E_DATA_SAKUSEI.A_DATA_SATBL_ID = E_XFER.A_XFER_ID"
        + "    and E_XFER.A_CENTER_DIV_ID = ?"
        + "    and E_XFER.A_XFERUA_NO = ?"
        + "    and E_XFER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ")"
        + " where"
        + "     A_DATA_SASBT_CD = " + DataSasbtCdConstants.RE_EN + " and"
        + "     ("
        + "         A_DATA_SA_STS = " + DataSaStsConstants.DATA_MAKE_ACCEPT + " OR"
        + "         A_DATA_SA_STS = " + DataSaStsConstants.MONITOR_REQ_ACCEPT + " OR"
        + "         A_DATA_SA_STS = " + DataSaStsConstants.DATA_UPD_DURING
        + "     )";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public DataSaStsJudgeSelectDAO(String newUserId) {
        super (FUNCTION_NAME, newUserId);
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
    protected PreparedStatement setParameter
                    (PreparedStatement ps, IBusinessObject bo) throws SQLException {

        MeasRecvInfoBO selectBO = (MeasRecvInfoBO)bo;

        ps.setString(1, selectBO.getCenterDivId().getValue());
        ps.setShort(2, selectBO.getReuaNo().getValue());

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
        ArrayList lst = new ArrayList();
        ResultSetWrap rsW =  new ResultSetWrap(rs);

        while (rsW.next()) {
            lst.add(rsW.getIntegerClass("COUNT_VAL"));
        }

        return lst;
    }

}

/*
 * $Log: DataSaStsJudgeSelectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
