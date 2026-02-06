package jp.co.ntt_f.ops.snmp.bizcomponent.mline.monitoring.msgctrl.snmpinfocollect;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ＳＮＭＰ日報情報一時記録検索クラスです。</p>
 * <p>[詳 細] 検索キー(監視装置ＩＤ:sotiId)です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 兼子 英明
 */
public class SNMPDayReptInfoSrchDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SNMPDayReptInfoSrchDAO.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＳＮＭＰ日報情報一時記録検索";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "SNMPDayReptInfoSrchDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =

    " SELECT " + HINT
    + "     A_SOTI_ID,"
    + "     A_OID,"
    + "     A_MAX,"
    + "     A_MAX_HM,"
    + "     A_MIN,"
    + "     A_MIN_HM"
    + " FROM"
    + "     E_SNMP_NIPPO"
    + " WHERE"
    + "     A_SOTI_ID = ? and"
    + "     to_char(A_REC_TIMESTAMP, 'yyyy/mm/dd') = to_char(sysdate, 'yyyy/mm/dd')";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public SNMPDayReptInfoSrchDAO(String newUserId) {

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

        SNMPDayReptInfoBO selectBO = (SNMPDayReptInfoBO)bo;

        ps.setString(1, selectBO.getSotiId().toString());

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
            SNMPDayReptInfoBO row = new SNMPDayReptInfoBO();

            row.setSotiId(rsW.getString("A_SOTI_ID")); // 監視装置ID
            row.setOid(rsW.getString("A_OID")); // OID
            row.setMax(rsW.getBigDecimal("A_MAX")); // 最大値
            row.setMaxHm(rsW.getString("A_MAX_HM")); // 最大値時分
            row.setMin(rsW.getBigDecimal("A_MIN")); // 最小値
            row.setMinHm(rsW.getString("A_MIN_HM")); // 最小値時分
            lst.add(row);
        }

        return lst;
    }
}

/*
 * $Log: SNMPDayReptInfoSrchDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
