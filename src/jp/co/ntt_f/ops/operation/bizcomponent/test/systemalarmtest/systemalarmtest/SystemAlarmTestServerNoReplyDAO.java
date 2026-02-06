package jp.co.ntt_f.ops.operation.bizcomponent.test.systemalarmtest.systemalarmtest;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.JyotaiSbtFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] システム警報試験管理更新永続化データアクセスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/25 CWK2-0131 SI4 対応。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 梅崎 聡
 */
public class SystemAlarmTestServerNoReplyDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SystemAlarmTestServerNoReplyDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "システム警報試験管理更新";

    /**
     * SELECT のヒント句です。
     */
    private static final String HINT_LOCK = DBUtil.createSelHint("",
                    "SystemAlarmTestServerNoReplyDAO");

    /**
     * UPDATE のヒント句です。
     */
    private static final String HINT = DBUtil.createUpdHint("",
                    "SystemAlarmTestServerNoReplyDAO");

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(SystemAlarmTestServerNoReplyDAO.class);

    /**
     * SQL(SELECT)です。
     */
    private static final String LOCK_SQL =
        "SELECT "
        + HINT_LOCK
        + " A_SYTSK_ID"
        + " FROM"
        +   " E_SYS_SIKEN"
        + " WHERE"
        +   " A_SYTSK_ID = ?"
        +   " AND"
        +   " A_JYOTAISBT_FLG = " + JyotaiSbtFlgConstants.MID;

    /**
     * SQL(UPDATE)です。
     */
    private static final String SQL =
        "UPDATE "
        + HINT
        +   " E_SYS_SIKEN"
        + " SET"
        +   " A_JYOTAISBT_FLG = " + JyotaiSbtFlgConstants.FIN
        +   ", A_ERROR_CD = '" + ErrorCdConstants.SERVER_RES_NONE + "'"
        +   ", A_REC_TIMESTAMP = SYSDATE"
        +   ", A_REC_UPDATE_ID = ?"
        + " WHERE"
        +   " A_SYTSK_ID = ?"
        +   " AND"
        +   " A_JYOTAISBT_FLG = " + JyotaiSbtFlgConstants.MID;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザ ID
     */
    public SystemAlarmTestServerNoReplyDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行するテーブルロック用の SQL を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行する SQL
     */
    protected String createLockSql(IBusinessObject bo) {
        return LOCK_SQL;
    }

    /**
     * <p>[概 要] テーブルロック用の SQL のパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setLockParameter
                    (PreparedStatement ps, IBusinessObject bo) throws SQLException {

        SystemAlarmTestServerNoReplyBO paramBO = (SystemAlarmTestServerNoReplyBO) bo;

        int paramNum = 1;
        ps.setLong(paramNum++, paramBO.getSytskId());

        return ps;
    }

    /**
     * <p>[概 要] 実行する SQL を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL 実行する SQL
     */
    protected String createSql(IBusinessObject bo) {
        return SQL;
    }

    /**
     * <p>[概 要] SQL のパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
      */
    protected PreparedStatement setParameter(PreparedStatement ps,
                    IBusinessObject bo) throws SQLException {

        SystemAlarmTestServerNoReplyBO paramBO = (SystemAlarmTestServerNoReplyBO) bo;

        int paramNum = 1;
        ps.setString(paramNum++, paramBO.getRecUpdateId());
        ps.setLong(paramNum++, paramBO.getSytskId());

        return ps;
    }
}

/*
 * $Log: SystemAlarmTestServerNoReplyDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */