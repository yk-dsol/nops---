package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.alarmmask;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
//CWK2-0172PT2 削除行
//import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.operation.soap.monitoring.AlarmMaskSetupReqBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 接続済み装置件数取得クラスです。</p>
 * <p>[詳 細] 検索キー(監視装置ＩＤ:sotiId)です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE21.0.8, Raspberry 1.4.2, WebLogic 14.1.2, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2006/03/14 CWK2-0194 SI3 対応。
 *            2006/07/20 CWK2-0172 PT2 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>[履 歴] IV-V1-2-1 対応。</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 大介
 * @author 2006/07/20 広瀬 直之 CWK2-0172PT2 故障対応
 * @author 2026/03/17 市川 伸悟 IV-V1-2-1 対応
 */
public class MonitoringConnectCountSelectDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitoringConnectCountSelectDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "接続済み装置件数取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "MonitoringConnectCountSelectDAO");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MonitoringConnectCountSelectDAO() {
        super(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public MonitoringConnectCountSelectDAO(String newUserId) {
        super(FUNCTION_NAME, newUserId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        // BOから検索対象となる監視装置の件数を取得します。
        int sotiCnt = Integer.valueOf(((AlarmMaskSetupReqBO)bo).getRepeatSotiId().trim()).intValue();

        StringBuffer sotiCond = new StringBuffer();
        for (int i = 0; i < sotiCnt; i++) {
            sotiCond.append("?");
            if (i < (sotiCnt - 1)) {
                sotiCond.append(",");
            }
        }

        String selectSQL =
            "SELECT " + HINT
            + "       (CENT_TUSIN.CNT + SNMP_MED.CNT) AS CONNECT_CNT"
            // CWK2-0194 SI3 修正開始
            //+ "  FROM (SELECT COUNT(E_CENT_TUSIN.A_CENTER_DIV_ID) AS CNT"
            + "  FROM (SELECT /*+ INDEX(E_SOTI E_SOTI_N13) INDEX(E_XFER E_XFER_N2)"
            + "               INDEX(E_CENTER_DIV E_CENTER_DIV_N1) INDEX(E_CENT_TUSIN E_CENT_TUSIN_U1)"
            + "               USE_NL(E_CENT_TUSIN E_CENTER_DIV E_XFER E_SOTI) USE_CONCAT */"
            + "               COUNT(E_CENT_TUSIN.A_CENTER_DIV_ID) AS CNT"
            // CWK2-0194 SI3 修正終了
            + "          FROM E_CENT_TUSIN,"
            + "               E_CENTER_DIV,"
            + "               E_XFER,"
            + "               E_SOTI"
            + "  WHERE E_SOTI.A_SOTI_ID IN (" + sotiCond.toString() + ")"
            + "           AND E_SOTI.A_XFER_ID IS NOT NULL"
            + "           AND E_SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
            + "           AND E_XFER.A_XFER_ID = E_SOTI.A_XFER_ID"
            // CWK2-0172PT2 削除開始
            //+ "           AND E_XFER.A_BILL_ID = E_SOTI.A_BILL_ID"
            // CWK2-0172PT2 削除終了
            + "           AND E_XFER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
            + "           AND E_CENTER_DIV.A_CENTER_DIV_ID = E_XFER.A_CENTER_DIV_ID"
            + "           AND E_CENTER_DIV.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
            + "           AND E_CENT_TUSIN.A_CENTER_DIV_ID = E_XFER.A_CENTER_DIV_ID) CENT_TUSIN,"
            // CWK2-0194 SI3 修正開始
            //+ "       (SELECT COUNT(E_SNMP_MED.A_SOTI_ID) AS CNT"
            + "       (SELECT /*+ INDEX(E_SOTI E_SOTI_N13) INDEX(E_SNMP_MED E_SNMP_MED_U1)"
            + "               USE_NL(E_SOTI E_SNMP_MED) USE_CONCAT */"
            + "               COUNT(E_SNMP_MED.A_SOTI_ID) AS CNT"
            // CWK2-0194 SI3 修正終了
            + "          FROM E_SNMP_MED,"
            + "               E_SOTI"
            + "  WHERE E_SOTI.A_SOTI_ID IN (" + sotiCond.toString() + ")"
            + "           AND E_SOTI.A_XFER_ID IS NULL"
            + "           AND E_SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
            + "           AND E_SNMP_MED.A_SOTI_ID = E_SOTI.A_SOTI_ID) SNMP_MED";

        return selectSQL;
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
    protected PreparedStatement setParameter(PreparedStatement ps,
                                              IBusinessObject bo) throws SQLException {

        AlarmMaskSetupReqBO alarmMaskSetupReqBO = (AlarmMaskSetupReqBO)bo;
        // CWK2-0172PT2 削除開始
        //PreparedStatementWrap psWrap = new PreparedStatementWrap(ps);
        // CWK2-0172PT2 削除終了

        // 監視装置ＩＤを配列に格納します。
        // IV-V1-2-1 変更開始　String[]→SotiIdArrayBO
        // String[] sotiId = alarmMaskSetupReqBO.getSotiId();
        String[] sotiId = new String[alarmMaskSetupReqBO.getSotiId().getSotiId().size()];
        for (int i = 0; i < alarmMaskSetupReqBO.getSotiId().getSotiId().size(); i++) {
            sotiId[i] = alarmMaskSetupReqBO.getSotiId().getSotiId().get(i);
        }
        // IV-V1-2-1 変更終了　String[]→SotiIdArrayBO
        // 監視装置ＩＤの繰返し件数を取得します。
        int sotiCnt = Integer.valueOf(((AlarmMaskSetupReqBO)bo).getRepeatSotiId().trim()).intValue();

        for (int i = 0; i < sotiCnt; i++) {
            ps.setString(i + 1, sotiId[i]);
            ps.setString(sotiCnt + i + 1, sotiId[i]);
        }

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        List list = new ArrayList();
        ResultSetWrap rsWrap = new ResultSetWrap(rs);

        // COUNT文なので必ず1行だけが返されます。
        rsWrap.next();
        list.add(rsWrap.getIntegerClass("CONNECT_CNT"));

        return list;
    }
}

/*
 * $Log: MonitoringConnectCountSelectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
