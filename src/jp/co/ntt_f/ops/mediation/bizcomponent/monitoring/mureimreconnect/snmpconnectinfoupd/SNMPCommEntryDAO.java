package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.mureimreconnect.snmpconnectinfoupd;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.mediation.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ＳＮＭＰ装置・通信サーバ管理登録処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 */
final class SNMPCommEntryDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SNMPCommEntryDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＳＮＭＰ装置・通信サーバ管理登録処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "SNMPCommEntryDAO");

    /**
     * 登録用の SQL 文です。
     */
    private static final String INSERT_SQL =

        " insert " + HINT + " into E_SNMP_MED("
        + "     A_SNMP_MED_ID,"
        + "     A_SOTI_ID,"
        + "     A_SERVERM_ID,"
        + "     A_REC_TIMESTAMP,"
        + "     A_REC_UPDATE_ID"
        + " )"
        + " values("
        + "     A_SNMP_MED_ID_SEQ.nextval,"
        + "     ?,"
        + "     ?,"
        + "     sysdate,"
        + "     ?"
        + " )";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public SNMPCommEntryDAO(String newUserId) {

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
    protected PreparedStatement setParameter
                    (PreparedStatement ps, IBusinessObject bo) throws SQLException {

        SNMPCommEntryBO entryBo = (SNMPCommEntryBO)bo;

        PreparedStatementWrap psW = new PreparedStatementWrap(ps);

        psW.setString(1, entryBo.getSotiId());          // 監視装置ＩＤ
        psW.setLong(2, entryBo.getServermId());         // サーバ管理ＩＤ
        psW.setString(3, FunctionConstants.SNMP_COMM_ID);     // レコード更新者

        return ps;
    }

}

/*
 * $Log: SNMPCommEntryDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
