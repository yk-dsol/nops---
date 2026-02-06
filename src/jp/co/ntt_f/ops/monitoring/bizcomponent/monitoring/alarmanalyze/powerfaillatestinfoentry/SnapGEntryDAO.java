package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.powerfaillatestinfoentry;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.DelTaishoFlgConstants;
import jp.co.ntt_f.ops.common.constants.SnapSbtConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] スナップグループ管理登録処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 */
final class SnapGEntryDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SnapGEntryDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "スナップグループ管理登録処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "SnapGEntryDAO");

    /**
     * 登録用の SQL 文です。
     */
    private static final String INSERT_SQL =
        " insert " + HINT
        + "into E_SNAP_G"
        + " ("
        + "     A_SNAP_GID,"
        + "     A_BILL_ID,"
        + "     A_SNAP_SBT,"
        + "     A_STR_NM,"
        + "     A_USER_NM,"
        + "     A_KIROKU_MDT,"
        + "     A_DEL_TAISHO_FLG,"
        + "     A_REC_TIMESTAMP,"
        + "     A_REC_UPDATE_ID"
        + " )"
        + " values"
        + " ("
        + "     ?,"
        + "     ?,"
        + "     " + SnapSbtConstants.POWER_FAIL + ","
        + "     ?,"
        + "     ?,"
        + "     ?,"
        + "     " + DelTaishoFlgConstants.FLAG_ON + ","
        + "     sysdate,"
        + "     ?"
        + " )";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public SnapGEntryDAO(String newUserId) {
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
        return INSERT_SQL;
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
                PreparedStatement ps, IBusinessObject bo) throws SQLException {

        PreparedStatementWrap psw = new PreparedStatementWrap(ps);

        SnapGEntryBO entryBO
            = (SnapGEntryBO)bo;
        psw.setLong(1, entryBO.getSnapGid());
        psw.setString(2, entryBO.getBillId());
        psw.setString(3, entryBO.getStrNm());
        psw.setString(4, entryBO.getUserNm());
        psw.setTimestamp(5, entryBO.getKirokuMdt());
        psw.setString(6, FunctionConstants.POWERFAIL_LATEST_INFO_ENTRY_ID);

        return ps;
    }

}

/*
 * $Log: SnapGEntryDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
