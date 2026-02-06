package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.fixtimemeasinfo;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 定時計測スケジュール回復更新永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 廣瀬 直之
 */
final class FixtimeMeasScdulRecovSnmpUpdDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasScdulRecovSnmpUpdDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
    private static final String HINT_SEL = DBUtil.createSelHint("", "FixtimeMeasScdulRecovSnmpUpdDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHint("", "FixtimeMeasScdulRecovSnmpUpdDAO");

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "定時計測スケジュール回復更新(SNMP)";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public FixtimeMeasScdulRecovSnmpUpdDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行するテーブルロック用のSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createLockSql(IBusinessObject bo) {

        StringBuffer sql = new StringBuffer();
        sql.append("SELECT ");
        sql.append(HINT_SEL);
        sql.append(" A_TEIJI_SCHE_ID");
        sql.append(" FROM E_TEIIJ_TIME_LINE");
        sql.append(createWhere(bo));
        sql.append(" FOR UPDATE NOWAIT");

        return sql.toString();
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        StringBuffer sql = new StringBuffer();
        sql.append("UPDATE ");
        sql.append(HINT_UPD);
        sql.append(" E_TEIIJ_TIME_LINE");
        sql.append(" SET");
        sql.append(" A_STATUS = ?");
        sql.append(", A_REC_TIMESTAMP = SYSDATE");
        sql.append(", A_REC_UPDATE_ID = ?");
        sql.append(createWhere(bo));

        return sql.toString();
    }

    /**
     * <p>[概 要] WHERE条件を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return WHERE句
     */
    private String createWhere(IBusinessObject bo) {

        StringBuffer sql = new StringBuffer();
        sql.append(" WHERE A_TEIJI_SCHE_ID IN");
        sql.append(" (");
        sql.append(" SELECT");
        sql.append(" TTL.A_TEIJI_SCHE_ID");
        sql.append(" FROM E_TEIIJ_TIME_LINE_S TTLS");
        sql.append(", E_TEIIJ_TIME_LINE TTL");
        sql.append(" WHERE TTLS.A_SOTI_ID = ?");
        sql.append(" AND TTLS.A_YOKYU_POS_FLG = ?");
        sql.append(" AND TTL.A_TEIJI_SCHE_ID = TTLS.A_TEIJI_SCHE_ID");
        sql.append(" AND TTL.A_SCHE_END_MDT <= SYSDATE");
        sql.append(" )");
        return sql.toString();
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

        FixtimeMeasScdulRecovSnmpUpdBO paramBO = (FixtimeMeasScdulRecovSnmpUpdBO) bo;

        int index = 0;
        ps.setInt(++index, paramBO.getStatus()); // 状態フラグ
        ps.setString(++index, paramBO.getRecUpdateId()); // レコード更新者
        ps.setString(++index, paramBO.getSotiId()); // 監視装置ID
        ps.setInt(++index, paramBO.getYokyuPosFlg()); // 要求状態フラグ

        return ps;
    }

    /**
     * <p>[概 要] テーブルロック用のSQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setLockParameter(PreparedStatement ps, IBusinessObject bo) throws SQLException {

        FixtimeMeasScdulRecovSnmpUpdBO paramBO = (FixtimeMeasScdulRecovSnmpUpdBO) bo;

        int index = 0;
        ps.setString(++index, paramBO.getSotiId()); // 監視装置ID
        ps.setInt(++index, paramBO.getYokyuPosFlg()); // 要求状態フラグ

        return ps;
    }
}

/*
 * $Log: FixtimeMeasScdulRecovSnmpUpdDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
