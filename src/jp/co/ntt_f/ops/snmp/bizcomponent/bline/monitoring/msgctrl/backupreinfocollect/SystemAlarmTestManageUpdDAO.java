package jp.co.ntt_f.ops.snmp.bizcomponent.bline.monitoring.msgctrl.backupreinfocollect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] システム警報試験管理更新クラスです。</p>
 * <p>[詳 細] 検索キー(監視装置ＩＤ:sotiId ＯＩＤ：oid)です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 兼子 英明
 */
public class SystemAlarmTestManageUpdDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SystemAlarmTestManageUpdDAO.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "システム警報試験管理更新";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createUpdHint("", "SystemAlarmTestManageUpdDAO");

    /**
     * 更新用の SQL 文です。
     */
    private static final String UPDATE_SQL =

        "UPDATE " + HINT
        + "     E_SYS_SIKEN"
        + " SET"
        + "     A_SIKENKB_CD = ?,"
        + "     A_SIKEN_END_DT = ?,"
        + "     A_REC_TIMESTAMP = SYSDATE,"
        + "     A_REC_UPDATE_ID = ?"
        + " WHERE"
        + "     A_SYTSK_ID = ?";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public SystemAlarmTestManageUpdDAO(String newUserId) {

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
        return UPDATE_SQL;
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

        SystemAlarmTestManageBO selectBO = (SystemAlarmTestManageBO)bo;

        ps.setInt(1, selectBO.getSikenkbCd());
        ps.setTimestamp(2, selectBO.getSikenEndDt());
        ps.setString(3, selectBO.getRecUpdateId());
        ps.setLong(4, selectBO.getSytskId());

        return ps;
    }


}

/*
 * $Log: SystemAlarmTestManageUpdDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
