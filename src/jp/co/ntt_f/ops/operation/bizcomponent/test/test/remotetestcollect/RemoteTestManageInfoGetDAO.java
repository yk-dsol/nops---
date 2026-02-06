package jp.co.ntt_f.ops.operation.bizcomponent.test.test.remotetestcollect;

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

/**
 * <p>[概 要] 遠隔試験管理情報取得永続化クラスです。</p>
 * <p>[詳 細] 遠隔試験管理情報を取得するSQLを発行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/6/26 CWK2-0248 PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 井澤 基紹
 * @author 2006/6/26 野崎 啓史 CWK2-0248 PT2 故障対応
 */
final class RemoteTestManageInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemoteTestManageInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(RemoteTestManageInfoGetDAO.class);

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "遠隔試験管理情報取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "RemoteTestManageInfoGetDAO");

    /**
     * SQLです。
     */
    private static final String SQL =
                    "SELECT "
                    + HINT
// CWK2-0248PT2 修正開始
//                    +   " RE.A_ENSKN_ID"          // 遠隔試験管理ID
//                    +   ", RE.A_DT_HUKKYU_MDT"    // DT復旧日時
//                    +   ", RE.A_SKNJIS_CD"        // 試験状態CD
//                    + " FROM"
//                    +   " E_REQUEST R"           // 要求管理
//                    +   ", E_REMSIKEN RE"        // 遠隔試験管理
//                    + " WHERE"
//                    +   " R.A_YOUKYU_SBT = ?"
//                    +   " AND"
//                    +   " R.A_ENSKN_ID = ?"
//                    +   " AND"
//                    +   " R.A_ENSKN_ID = RE.A_ENSKN_ID";
                    +   " A_ENSKN_ID"          // 遠隔試験管理ID
                    +   ", A_DT_HUKKYU_MDT"    // DT復旧日時
                    +   ", A_SKNJIS_CD"        // 試験状態CD
                    + " FROM"
                    +   " E_REMSIKEN"        // 遠隔試験管理
                    + " WHERE"
                    +   " A_ENSKN_ID"
                    +   " IN ("
                    +     " SELECT"
                    +     " A_ENSKN_ID"
                    +     " FROM"
                    +     " E_REQUEST"
                    +     " WHERE"
                    +       " A_YOUKYU_SBT = ?"
                    +       " AND"
                    +       " A_ENSKN_ID = ?"
                    +   ")"
                    + " FOR UPDATE";
// CWK2-0248PT2 修正終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public RemoteTestManageInfoGetDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] SQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String createSql(IBusinessObject bo) {
        return SQL;
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps PreparedStatementオブジェクト
     * @param bo ビジネスオブジェクト
     * @return PreparedStatementオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo)
                                                            throws SQLException {

        // 格納オブジェクトを取得
        RemoteTestMonitorEquipInfoGetBO condBO
                                            = (RemoteTestMonitorEquipInfoGetBO)bo;

        int i = 1;
        ps.setInt(i++, condBO.getYoukyuSbt());
        ps.setLong(i++, condBO.getEnsknId());

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs ResultSetオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        List list = new ArrayList();
        if (rs.next()) {
            RemoteTestMonitorEquipInfoGetBO row = new RemoteTestMonitorEquipInfoGetBO();
            row.setEnsknId(rs.getLong("A_ENSKN_ID"));
            row.setDtHukkyuMdt(rs.getTimestamp("A_DT_HUKKYU_MDT"));
            row.setSknjisCd(rs.getInt("A_SKNJIS_CD"));
            list.add(row);
        }

        return list;
    }

}

/*
 * $Log: RemoteTestManageInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
