package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.remotetest;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
// CWK2-0113MA 追加行
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;

/**
 * <p>[概 要] 遠隔試験管理情報取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7</p>
 * <p>[履 歴] 2006/06/26 CWK2-0248 PT2 対応。
 *            2006/08/30 CWK2-0113 MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/06/26 野崎 啓史 CWK2-0248 PT2 故障対応
 * @author 2006/08/30 野崎 啓史 CWK2-0113 MA 故障対応
 */
final class RemoteTestManageGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemoteTestManageGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "遠隔試験管理情報取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "RemoteTestManageGetDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(RemoteTestManageGetDAO.class);

    /**
     * SQLです。
     */
    private static final String SQL =
        "SELECT "
        + HINT
        // CWK2-0248PT2 修正開始
        //+ " RS.A_SKNJIS_CD"
        //+ ", RS.A_ERROR_CD"
        //+ ", RS.A_REC_TIMESTAMP"
        //+ ", R.A_ENSKN_ID"
        //+ " FROM"
        //+ " E_REMSIKEN RS"
        //+ ", E_REQUEST R"
        //+ " WHERE"
        //+ " R.A_YOUKYU_SBT = ?"
        //+ " AND"
        //+ " R.A_ENSKN_ID = ?"
        //+ " AND"
        //+ " R.A_ENSKN_ID = RS.A_ENSKN_ID";

        // CWK2-0113MA 修正開始
        //+ " A_SKNJIS_CD"
        //+ ", A_ERROR_CD"
        //+ ", A_REC_TIMESTAMP"
        //+ ", A_ENSKN_ID"
        //+ " FROM"
        //+ " E_REMSIKEN"
        //+ " WHERE"
        //+ " A_ENSKN_ID"
        //+ " IN ("
        //+     "SELECT "
        //+     " A_ENSKN_ID"
        //+     " FROM"
        //+     " E_REQUEST"
        //+     " WHERE"
        //+     " A_YOUKYU_SBT = ?"
        //+     " AND"
        //+     " A_ENSKN_ID = ?"
        //+ " )"
        + " RE.A_SKNJIS_CD"
        + ", RE.A_ERROR_CD"
        + ", R.A_JYOTAISBT_FLG"
        + ", R.A_ENSKN_ID "
        + " FROM"
        + " E_REMSIKEN RE"
        + ", E_REQUEST R"
        + " WHERE"
        + " R.A_YOUKYU_SBT = ?"
        + " AND"
        + " R.A_ENSKN_ID = ?"
        + " AND"
        + " R.A_ENSKN_ID = RE.A_ENSKN_ID"
        // CWK2-0113MA 修正終了

        + " FOR UPDATE";
        // CWK2-0248PT2 修正終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public RemoteTestManageGetDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }


    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL 実行するSQL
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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo) throws SQLException {

        RemoteTestManageBO condBO = (RemoteTestManageBO) bo;

        int i = 1;
        ps.setInt(i++, condBO.getYoukyuSbt());
        ps.setLong(i++, condBO.getEnsknId());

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

        ArrayList list = new ArrayList();

        // CWK2-0113MA 追加行
        ResultSetWrap rsw = new ResultSetWrap(rs);

        while (rs.next()) {
            RemoteTestManageBO record = new RemoteTestManageBO();
            record.setSknjisCd(rs.getInt("A_SKNJIS_CD"));
            record.setErrorCd(rs.getString("A_ERROR_CD"));
            // CWK2-0113MA 修正行
            //record.setRecTimestamp(rs.getTimestamp("A_REC_TIMESTAMP"));
            record.setJyotaiSbt(rsw.getIntNull("A_JYOTAISBT_FLG"));

            record.setEnsknId(rs.getLong("A_ENSKN_ID"));
            list.add(record);
        }
        return list;
    }
}

/*
 * $Log: RemoteTestManageGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
