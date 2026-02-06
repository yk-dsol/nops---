package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.monitornodetrbl.monitornodetrbl;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.ConctFlgConstants;
import jp.co.ntt_f.ops.common.constants.SvrJotaiFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 引継対象となる監視サーバに接続する、通信サーバの情報を取得します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
final class SwitchoverMediationGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SwitchoverMediationGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "引継通信サーバ取得クラス";

    /**
     * ヒント句です。
     */
    private static final String HINT
        = DBUtil.createSelHint("", "SwitchoverMediationGetDAO");

    /**
     * 検索用のSQL文です。
     */
    private StringBuffer selectSQL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SwitchoverMediationGetDAO() {
        super(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public SwitchoverMediationGetDAO(String newUserId) {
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

        // 接続装置識別の定数です。
        final String mureSnmp = "'" + ConctFlgConstants.MURE_SNMP + "'";   // "MURE/SNMP"
        // サーバ状態フラグの定数です。
        final int normal = SvrJotaiFlgConstants.NORMAL;   // "正常"


        // 1) 障害が発生した監視SVに接続している通信SVのIPアドレスを、重複を省いて取得します。
        selectSQL = new StringBuffer();
        selectSQL.append("SELECT ").append(HINT);
        selectSQL.append(      " DISTINCT MED_SRV.A_IP_ADDRESS");
        selectSQL.append( " FROM E_SERVER THIS_MON_SRV,");
        selectSQL.append(      " E_SERVER MED_SRV");
        selectSQL.append(" WHERE THIS_MON_SRV.A_IP_ADDRESS = ?");  // パラメータ1: IPアドレス
        selectSQL.append(  " AND THIS_MON_SRV.A_SERVER_SBT = ?");  // パラメータ2: サーバ種別
        selectSQL.append(  " AND MED_SRV.A_SETUZOKU_ID = THIS_MON_SRV.A_SERVERM_ID");
        selectSQL.append(  " AND MED_SRV.A_CONCT_FLG   = ").append(mureSnmp);

        // 2) 障害が発生していた監視SVを代替として接続している通信SVのIPアドレスを、重複を省いて取得します。
        selectSQL.append(" UNION");
        selectSQL.append(" SELECT DISTINCT MED_SRV.A_IP_ADDRESS");
        selectSQL.append( " FROM E_SERVER THIS_MON_SRV,");
        selectSQL.append(      " E_SERVER PREV_MON_SRV,");
        selectSQL.append(      " E_SERVER MED_SRV");
        selectSQL.append(" WHERE THIS_MON_SRV.A_IP_ADDRESS = ?");  // パラメータ3: IPアドレス
        selectSQL.append(  " AND THIS_MON_SRV.A_SERVER_SBT = ?");  // パラメータ4: サーバ種別
        selectSQL.append(  " AND PREV_MON_SRV.A_SUB_ID     = THIS_MON_SRV.A_SERVERM_ID");
        selectSQL.append(  " AND PREV_MON_SRV.A_SERVER_SBT = THIS_MON_SRV.A_SERVER_SBT");
        selectSQL.append(  " AND PREV_MON_SRV.A_SVR_JOTAI_FLG != ").append(normal);
        selectSQL.append(  " AND MED_SRV.A_SETUZOKU_ID = PREV_MON_SRV.A_SERVERM_ID");
        selectSQL.append(  " AND MED_SRV.A_CONCT_FLG   = ").append(mureSnmp);


        return selectSQL.toString();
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
    protected PreparedStatement setParameter(
            PreparedStatement ps,
            IBusinessObject bo
    ) throws SQLException {

        // 受け取るのは障害ノード情報です。
        TrblNodeInfoBO param = (TrblNodeInfoBO)bo;
        PreparedStatementWrap psWrap = new PreparedStatementWrap(ps);

        int paramIndex = 1;

        // 1) 障害発生SVぶん
        psWrap.setString(paramIndex, param.getIpAddress());   // IPアドレス
        paramIndex++;
        psWrap.setString(paramIndex, param.getServerSbt());   // サーバ種別
        paramIndex++;

        // 2) 障害発生代替ぶん
        psWrap.setString(paramIndex, param.getIpAddress());   // IPアドレス
        paramIndex++;
        psWrap.setString(paramIndex, param.getServerSbt());   // サーバ種別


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

        List ret = new ArrayList();
        ResultSetWrap rsWrap = new ResultSetWrap(rs);

        // 取得したIPアドレスをセットして返します。
        while (rsWrap.next()) {

            TrblNodeInfoBO row = new TrblNodeInfoBO();
            row.setIpAddress(rsWrap.getString("A_IP_ADDRESS"));

            ret.add(row);
        }


        return ret;
    }

}

/*
 * $Log: SwitchoverMediationGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
