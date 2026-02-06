package jp.co.ntt_f.ops.snmp.bizcomponent.bline.monitoring.msgctrl.backupreinfocollect;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.SikenKBCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] システム警報試験管理検索クラスです。</p>
 * <p>[詳 細] 検索キー(簡易ＲＥＩＤ:KannireId)です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 兼子 英明
 */
public class SystemAlarmTestManageSrchDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SystemAlarmTestManageSrchDAO.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "システム警報試験管理検索";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "SystemAlarmTestManageSrchDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =

    " SELECT " + HINT
    + "     A_SYTSK_ID,"
    + "     A_SIKENKM_CD,"
    + "     A_SIKENKB_CD,"
    + "     A_SIKEN_END_DT,"
    + "     A_JYOTAISBT_FLG"
    + " FROM"
    + "     E_SYS_SIKEN"
    + " WHERE"
    + "     A_KANNIRE_ID = ? AND"
    + "     A_SIKEN_YOKYU_DT <= ? AND"
    + "     A_SIKEN_END_DT >= ? AND"
    + "     A_SIKENKB_CD != " + SikenKBCdConstants.NOMAL + " AND"
    + "     A_SIKENKB_CD != " + SikenKBCdConstants.ORDER;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public SystemAlarmTestManageSrchDAO(String newUserId) {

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

        SystemAlarmTestManageBO selectBO = (SystemAlarmTestManageBO)bo;

        ps.setString(1, selectBO.getKannireId());
        ps.setTimestamp(2, selectBO.getGetdate());
        ps.setTimestamp(3, selectBO.getGetdate());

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
            SystemAlarmTestManageBO row = new SystemAlarmTestManageBO();

            row.setSytskId(rsW.getLong("A_SYTSK_ID")); // システム警報試験管理ID
            row.setSikenkmCd(rsW.getInt("A_SIKENKM_CD")); // 試験結果(M系)CD
            row.setSikenkbCd(rsW.getInt("A_SIKENKB_CD")); // 試験結果(B系)CD
            row.setSikenEndDt(rsW.getTimestamp("A_SIKEN_END_DT")); // 試験終了(タイムアウト)日時
            row.setJyotaiSbtFlg(rsW.getInt("A_JYOTAISBT_FLG")); // 状態種別フラグ
            lst.add(row);
        }

        return lst;
    }
}

/*
 * $Log: SystemAlarmTestManageSrchDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
