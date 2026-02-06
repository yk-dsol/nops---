package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.powerfaillatestinfoentry;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.SouchiCondConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 運転時間スナップ登録処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 */
final class UntenTmSnapEntryDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UntenTmSnapEntryDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "運転時間スナップ登録処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "UntenTmSnapEntryDAO");

    /**
     * 登録用の SQL 文です。
     */
    private static final String INSERT_SQL =

        " insert " + HINT
        + "into"
        + " E_UNTEN_TM_SNAP("
        + "     A_SNAP_GID,"
        + "     A_BILL_ID,"
        + "     A_SOTI_ID,"
        + "     A_ENGBATSBT_CD,"
        + "     A_SOUCHI_COND,"
        + "     A_UNTEN_TM,"
        + "     A_UNTEN_IM_TM,"
        + "     A_REC_TIMESTAMP,"
        + "     A_REC_UPDATE_ID"
        + " )"
        + " select"
        + "     ?,"                  // スナップグループ管理ＩＤ
        + "     A_BILL_ID,"
        + "     A_SOTI_ID,"
        + "     A_ENGBATSBT_CD,"
        + "     A_SOUCHI_COND,"
        + "     case A_SOUCHI_COND"
        + "         when " + SouchiCondConstants.STOP + " then A_UNTEN_IM_TM"
        + "         when " + SouchiCondConstants.RUNNING + " then"
        + "             case"
        + "                 when A_UNTEN_DT <= sysdate then 0"
        + "                 else trunc((A_UNTEN_DT - sysdate) * 1440)"
        + "             end"
        + "     end as A_UNTEN_TM,"
        + "     A_UNTEN_IM_TM,"
        + "     sysdate,"
        + "     ?"
        + " from"
        + "     E_UNTEN_TM"
        + " where"
        + "     E_UNTEN_TM.A_BILL_ID = ?";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public UntenTmSnapEntryDAO(String newUserId) {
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
        psw.setString(2, FunctionConstants.POWERFAIL_LATEST_INFO_ENTRY_ID);
        psw.setString(3, entryBO.getBillId());

        return ps;
    }

}

/*
 * $Log: UntenTmSnapEntryDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
