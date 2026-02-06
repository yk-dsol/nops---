package jp.co.ntt_f.ops.snmp.common.bizcomponent.monitoring.snmpconnect.snmptrap;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 親子関係ビル検索クラスです。</p>
 * <p>[詳 細] 検索キー(ビルＩＤ:billId)です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 兼子 英明
 */
public class SNMPManageTargetEquipProcMonitorServerSrchDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SNMPManageTargetEquipProcMonitorServerSrchDAO.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "親子関係ビル検索";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "SNMPManageTargetEquipProcMonitorServerSrchDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =

        " SELECT " + HINT
        + "        E_SERVER.A_SETUZOKU_ID"
        + "   FROM E_SERVER,"
        + "        E_CENT_TUSIN,"
        + "        E_CENTER_DIV"
        + "  WHERE E_CENTER_DIV.A_BILL_ID = ?"
        + "    AND E_CENTER_DIV.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        + "    AND E_CENTER_DIV.A_CENTER_DIV_ID = E_CENT_TUSIN.A_CENTER_DIV_ID"
        + "    AND E_CENT_TUSIN.A_IP_ADDRESS = E_SERVER.A_IP_ADDRESS"
        + " UNION "
        + " SELECT "
        + "        E_SERVER.A_SETUZOKU_ID"
        + "   FROM E_SERVER,"
        + "        E_CENT_TUSIN,"
        + "        E_XFER"
        + "  WHERE E_XFER.A_BILL_ID = ?"
        + "    AND E_XFER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        + "    AND E_XFER.A_CENTER_DIV_ID = E_CENT_TUSIN.A_CENTER_DIV_ID"
        + "    AND E_CENT_TUSIN.A_IP_ADDRESS = E_SERVER.A_IP_ADDRESS"
        + " UNION "
        + " SELECT "
        + "        E_SERVER.A_SETUZOKU_ID"
        + "   FROM E_SERVER,"
        + "        E_CENT_TUSIN,"
        + "        E_XFER,"
        + "        E_SOTI"
        + "  WHERE E_SOTI.A_BILL_ID = ?"
        + "    AND E_SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        + "    AND E_SOTI.A_XFER_ID = E_XFER.A_XFER_ID"
        + "    AND E_XFER.A_CENTER_DIV_ID = E_CENT_TUSIN.A_CENTER_DIV_ID"
        + "    AND E_XFER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        + "    AND E_CENT_TUSIN.A_IP_ADDRESS = E_SERVER.A_IP_ADDRESS";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public SNMPManageTargetEquipProcMonitorServerSrchDAO(String newUserId) {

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

        SNMPManageTargetEquipProcMonitorServerSrchBO
            selectBO = (SNMPManageTargetEquipProcMonitorServerSrchBO)bo;

        ps.setString(1, selectBO.getBillId());
        ps.setString(2, selectBO.getBillId());
        ps.setString(3, selectBO.getBillId());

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
            SNMPManageTargetEquipProcMonitorServerSrchBO
                row = new SNMPManageTargetEquipProcMonitorServerSrchBO();

            row.setSetuzokuId(rsW.getLong("A_SETUZOKU_ID"));

            lst.add(row);
        }

        return lst;
    }
}

/*
 * $Log: SNMPManageTargetEquipProcMonitorServerSrchDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
