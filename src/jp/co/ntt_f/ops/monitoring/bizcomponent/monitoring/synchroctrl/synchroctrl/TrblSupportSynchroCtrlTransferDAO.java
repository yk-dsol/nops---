package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.synchroctrl.synchroctrl;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.ConctFlgConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.ServerSbtConstants;
import jp.co.ntt_f.ops.common.constants.SvrJotaiFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 引継時ビルグループ単位ロック取得処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1</p>
 * <p>[履 歴] 2018/02/09 CWIII-0689 PT修正。</p>
 * <p>Copyright(c) 2006,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 津崎 真一
 * @author 2018/02/09 陳 ろ CWIII-0689 PT修正
 */
public class TrblSupportSynchroCtrlTransferDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TrblSupportSynchroCtrlTransferDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "引継時ビルグループ単位ロック取得処理";

    /**
     * ヒント句です。
     */
    // CWIII-0689 PT 修正行
    //private static final String HINT = DBUtil.createSelHint("PUSH_SUBQ USE_NL(E_BLPOS) INDEX(E_BLPOS)",
            //"TrblSupportSynchroCtrlTransferDAO");
    private static final String HINT =
            DBUtil.createSelHint("", "TrblSupportSynchroCtrlTransferDAO");

    /**
     * 検索用の SQL 文です。
     */
    private StringBuffer selectSQL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TrblSupportSynchroCtrlTransferDAO() {
        super (FUNCTION_NAME, null);
    }
    
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public TrblSupportSynchroCtrlTransferDAO(String newUserId) {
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
        // 接続装置識別の定数です。
        final String mureSnmp = "'" + ConctFlgConstants.MURE_SNMP + "'";   // "MURE/SNMP"
        // サーバ状態フラグの定数です。
        final int normal = SvrJotaiFlgConstants.NORMAL;   // "正常"
        // 現用フラグの定数定義です。
        final int genyou = GenyouFlgConstants.FLAG_ON;  // "現用データ"
        // サーバ種別の定数定義です。
        final String server = "'" + ServerSbtConstants.MEDIATION + "'";  // "通信サーバ"
        
        selectSQL = new StringBuffer();

        // 障害が発生した監視サーバをプライマリ監視サーバとする通信サーバのIPアドレスを取得します。
        selectSQL.append("SELECT "+ HINT + " 'X'");
        selectSQL.append( " FROM E_BLPOS");
        selectSQL.append(" WHERE E_BLPOS.A_BILL_ID IN (");
        selectSQL.append(  " SELECT E_BILLGRP_MNG.A_BILL_ID");
        selectSQL.append(    " FROM E_BILLGRP_MNG");
        selectSQL.append(   " WHERE E_BILLGRP_MNG.A_HAITAGRP_ID IN (");
        selectSQL.append(     " SELECT E_BILLGRP_MNG.A_HAITAGRP_ID");
        selectSQL.append(       " FROM E_BILLGRP_MNG");
        selectSQL.append(      " WHERE E_BILLGRP_MNG.A_BILL_ID IN (");
        selectSQL.append(         " SELECT ");
        // CWIII-0689 PT 修正行
        //selectSQL.append(DBUtil.createSelHint("INDEX(A E_SERVER_N1) INDEX(A E_SERVER_N3) USE_NL(B)",
                    //"TrblSupportSynchroCtrlTransferDAO"));
        selectSQL.append(DBUtil.createSelHint("", "TrblSupportSynchroCtrlTransferDAO"));
        selectSQL.append(               " ENIN.A_BILL_ID");
        selectSQL.append(           " FROM E_SERVER A INNER JOIN E_SERVER B ");
        selectSQL.append(           " ON B.A_SETUZOKU_ID = A.A_SERVERM_ID AND B.A_CONCT_FLG = ").append(mureSnmp);
        selectSQL.append(           " INNER JOIN (");
                // 1) 対象サーバ配下のセンタ接続装置が所属するビルです。
        selectSQL.append(            " SELECT ");
        // CWIII-0689 PT 修正行
        //selectSQL.append(DBUtil.createSelHint("LEADING(E_CENTER_DIV) INDEX(E_CENTER_DIV E_CENTER_DIV_N4)" +
                //" INDEX(E_CENT_TUSIN E_CENT_TUSIN_U1) USE_NL(E_CENT_TUSIN)", "TrblSupportSynchroCtrlTransferDAO"));
        selectSQL.append(DBUtil.createSelHint("", "TrblSupportSynchroCtrlTransferDAO"));
        selectSQL.append(             " E_CENTER_DIV.A_BILL_ID, E_CENT_TUSIN.A_IP_ADDRESS");
        selectSQL.append(            " FROM E_CENT_TUSIN INNER JOIN E_CENTER_DIV ");
        selectSQL.append(             " ON E_CENTER_DIV.A_CENTER_DIV_ID = E_CENT_TUSIN.A_CENTER_DIV_ID");
        selectSQL.append(             " AND E_CENTER_DIV.A_GENYOU_FLG = ").append(genyou);
        selectSQL.append(           " UNION");
                // 2) センタ接続装置配下の情報転送装置が所属するビルです。
        selectSQL.append(            " SELECT ");
        // CWIII-0689 PT 修正行
        //selectSQL.append(DBUtil.createSelHint("LEADING(E_XFER) INDEX(E_XFER E_XFER_N4)" +
                //" INDEX(E_CENT_TUSIN E_CENT_TUSIN_U1) USE_NL(E_CENT_TUSIN)", "TrblSupportSynchroCtrlTransferDAO"));
        selectSQL.append(DBUtil.createSelHint("", "TrblSupportSynchroCtrlTransferDAO"));
        selectSQL.append(                   " E_XFER.A_BILL_ID, E_CENT_TUSIN.A_IP_ADDRESS");
        selectSQL.append(              " FROM E_CENT_TUSIN INNER JOIN E_XFER ON E_XFER.A_CENTER_DIV_ID");
        selectSQL.append(                     " = E_CENT_TUSIN.A_CENTER_DIV_ID");
        selectSQL.append(               " AND E_XFER.A_GENYOU_FLG = ").append(genyou);
        selectSQL.append(           " UNION");
                // 3) センタ接続装置配下の情報転送装置ユニットが所属するビルです。
        selectSQL.append(            " SELECT ");
        // CWIII-0689 PT 修正行
        //selectSQL.append(DBUtil.createSelHint("LEADING(E_XFERUNIT) INDEX(E_XFERUNIT E_XFERUNIT_N4)" +
                //" INDEX(E_CENT_TUSIN E_CENT_TUSIN_U1) USE_NL(E_CENT_TUSIN)", "TrblSupportSynchroCtrlTransferDAO"));
        selectSQL.append(DBUtil.createSelHint("", "TrblSupportSynchroCtrlTransferDAO"));
        selectSQL.append(                   " E_XFERUNIT.A_BILL_ID, E_CENT_TUSIN.A_IP_ADDRESS");
        selectSQL.append(              " FROM E_CENT_TUSIN INNER JOIN E_XFERUNIT ON E_XFERUNIT.A_CENTER_DIV_ID");
        selectSQL.append(                    " = E_CENT_TUSIN.A_CENTER_DIV_ID");
        selectSQL.append(               " AND E_XFERUNIT.A_GENYOU_FLG = ").append(genyou);
        selectSQL.append(           " UNION");
                // 4) センタ接続装置配下の監視装置が所属するビルです。
        selectSQL.append(            " SELECT ");
        // CWIII-0689 PT 修正行
        //selectSQL.append(DBUtil.createSelHint("LEADING(E_XFER) INDEX(E_XFER E_XFER_N4) INDEX(E_SOTI E_SOTI_N14)" +
                //" INDEX(E_CENT_TUSIN E_CENT_TUSIN_U1) USE_NL(E_CENT_TUSIN)", "TrblSupportSynchroCtrlTransferDAO"));
        selectSQL.append(DBUtil.createSelHint("", "TrblSupportSynchroCtrlTransferDAO"));
        selectSQL.append(                   " E_SOTI.A_BILL_ID, E_CENT_TUSIN.A_IP_ADDRESS");
        selectSQL.append(              " FROM E_CENT_TUSIN INNER JOIN E_XFER ON E_XFER.A_CENTER_DIV_ID");
        selectSQL.append(                           " = E_CENT_TUSIN.A_CENTER_DIV_ID");
        selectSQL.append(               " AND E_XFER.A_GENYOU_FLG = ").append(genyou);
        selectSQL.append(             " INNER JOIN E_SOTI ON E_SOTI.A_XFER_ID = E_XFER.A_XFER_ID");
        selectSQL.append(               " AND E_SOTI.A_GENYOU_FLG = ").append(genyou);
        selectSQL.append(           " UNION");
                // 5) 対象通信サーバ配下のSNMP装置が所属するビルです。
        selectSQL.append(            " SELECT ");
        // CWIII-0689 PT 修正行
        //selectSQL.append(DBUtil.createSelHint("LEADING(E_SERVER) INDEX(E_SNMP_MED E_SNMP_MED_U2)" +
                //" INDEX(E_SOTI E_SOTI_N1) USE_NL(E_SNMP_MED E_SOTI )", "TrblSupportSynchroCtrlTransferDAO"));
        selectSQL.append(DBUtil.createSelHint("", "TrblSupportSynchroCtrlTransferDAO"));
        selectSQL.append(                   " E_SOTI.A_BILL_ID, E_SERVER.A_IP_ADDRESS");
        selectSQL.append(              " FROM E_SERVER INNER JOIN E_SNMP_MED ON E_SNMP_MED.A_SERVERM_ID");
        selectSQL.append(                  " = E_SERVER.A_SERVERM_ID INNER JOIN E_SOTI ON E_SOTI.A_SOTI_ID");
        selectSQL.append(                  " = E_SNMP_MED.A_SOTI_ID");
        selectSQL.append(                   " AND E_SOTI.A_GENYOU_FLG = ").append(genyou);
        selectSQL.append(              " WHERE E_SERVER.A_SERVER_SBT = ").append(server);
        selectSQL.append(             " ) ENIN on ENIN.A_IP_ADDRESS = B.A_IP_ADDRESS");
        selectSQL.append(              " WHERE A.A_IP_ADDRESS = ?");  // パラメータ1: IPアドレス
        selectSQL.append(                " AND A.A_SERVER_SBT = ?)"); // パラメータ2: サーバ種別
        selectSQL.append(    " UNION (");

        // 障害が発生した監視サーバをセカンダリ監視サーバとし、
        // セカンダリ監視サーバに接続している通信サーバのIPアドレスを取得します。
                
        selectSQL.append(        " SELECT ");
        // CWIII-0689 PT 修正行
        //selectSQL.append(DBUtil.createSelHint("INDEX(A E_SERVER_N1) INDEX(A E_SERVER_N3) USE_NL(B)",
        //"TrblSupportSynchroCtrlTransferDAO"));
        selectSQL.append(DBUtil.createSelHint("", "TrblSupportSynchroCtrlTransferDAO"));
        selectSQL.append(               " ENIN.A_BILL_ID");
        selectSQL.append(          " FROM (E_SERVER A INNER JOIN E_SERVER B");
        selectSQL.append(            " ON B.A_SETUZOKU_ID = A.A_SERVERM_ID");
        selectSQL.append(           " AND B.A_CONCT_FLG = ").append(mureSnmp);
        selectSQL.append(         " INNER JOIN (");
                // 1) 対象サーバ配下のセンタ接続装置が所属するビルです。
        selectSQL.append(            " SELECT ");
        // CWIII-0689 PT 修正行
        //selectSQL.append(DBUtil.createSelHint("LEADING(E_CENTER_DIV) INDEX(E_CENTER_DIV E_CENTER_DIV_N4)" +
                //" INDEX(E_CENT_TUSIN E_CENT_TUSIN_U1) USE_NL(E_CENT_TUSIN)", "TrblSupportSynchroCtrlTransferDAO"));
        selectSQL.append(DBUtil.createSelHint("", "TrblSupportSynchroCtrlTransferDAO"));
        selectSQL.append(             " E_CENTER_DIV.A_BILL_ID, E_CENT_TUSIN.A_IP_ADDRESS");
        selectSQL.append(                       " FROM E_CENT_TUSIN INNER JOIN E_CENTER_DIV");
        selectSQL.append(                            " ON E_CENTER_DIV.A_CENTER_DIV_ID");
        selectSQL.append(                            " = E_CENT_TUSIN.A_CENTER_DIV_ID");
        selectSQL.append(                            " AND E_CENTER_DIV.A_GENYOU_FLG = ").append(genyou);
        selectSQL.append(                     " UNION");
                // 2) センタ接続装置配下の情報転送装置が所属するビルです。
        selectSQL.append(            " SELECT ");
        // CWIII-0689 PT 修正行
        //selectSQL.append(DBUtil.createSelHint("LEADING(E_XFER) INDEX(E_XFER E_XFER_N4)" +
                //" INDEX(E_CENT_TUSIN E_CENT_TUSIN_U1) USE_NL(E_CENT_TUSIN)", "TrblSupportSynchroCtrlTransferDAO"));
        selectSQL.append(DBUtil.createSelHint("", "TrblSupportSynchroCtrlTransferDAO"));
        selectSQL.append(                   " E_XFER.A_BILL_ID, E_CENT_TUSIN.A_IP_ADDRESS");
        selectSQL.append(              " FROM E_CENT_TUSIN INNER JOIN E_XFER ON E_XFER.A_CENTER_DIV_ID");
        selectSQL.append(                     " = E_CENT_TUSIN.A_CENTER_DIV_ID");
        selectSQL.append(               " AND E_XFER.A_GENYOU_FLG = ").append(genyou);
        selectSQL.append(            " UNION");
                // 3) センタ接続装置配下の情報転送装置ユニットが所属するビルです。
        selectSQL.append(            " SELECT ");
        // CWIII-0689 PT 修正行
        //selectSQL.append(DBUtil.createSelHint("LEADING(E_XFERUNIT) INDEX(E_XFERUNIT E_XFERUNIT_N4)" +
                //" INDEX(E_CENT_TUSIN E_CENT_TUSIN_U1) USE_NL(E_CENT_TUSIN)", "TrblSupportSynchroCtrlTransferDAO"));
        selectSQL.append(DBUtil.createSelHint("", "TrblSupportSynchroCtrlTransferDAO"));
        selectSQL.append(                   " E_XFERUNIT.A_BILL_ID, E_CENT_TUSIN.A_IP_ADDRESS");
        selectSQL.append(              " FROM E_CENT_TUSIN INNER JOIN E_XFERUNIT ON E_XFERUNIT.A_CENTER_DIV_ID");
        selectSQL.append(                     " = E_CENT_TUSIN.A_CENTER_DIV_ID");
        selectSQL.append(               " AND E_XFERUNIT.A_GENYOU_FLG = ").append(genyou);
        selectSQL.append(            " UNION");
                // 4) センタ接続装置配下の監視装置が所属するビルです。
        selectSQL.append(            " SELECT ");
        // CWIII-0689 PT 修正行
        //selectSQL.append(DBUtil.createSelHint("LEADING(E_XFER) INDEX(E_XFER E_XFER_N4) INDEX(E_SOTI E_SOTI_N14)" +
                //" INDEX(E_CENT_TUSIN E_CENT_TUSIN_U1) USE_NL(E_CENT_TUSIN)", "TrblSupportSynchroCtrlTransferDAO"));
        selectSQL.append(DBUtil.createSelHint("", "TrblSupportSynchroCtrlTransferDAO"));
        selectSQL.append(                   " E_SOTI.A_BILL_ID, E_CENT_TUSIN.A_IP_ADDRESS");
        selectSQL.append(              " FROM E_CENT_TUSIN INNER JOIN E_XFER ON E_XFER.A_CENTER_DIV_ID");
        selectSQL.append(                    " = E_CENT_TUSIN.A_CENTER_DIV_ID");
        selectSQL.append(               " AND E_XFER.A_GENYOU_FLG = ").append(genyou);
        selectSQL.append(              " INNER JOIN E_SOTI ON E_SOTI.A_XFER_ID = E_XFER.A_XFER_ID");
        selectSQL.append(               " AND E_SOTI.A_GENYOU_FLG = ").append(genyou);
        selectSQL.append(            " UNION");
                // 5) 対象通信サーバ配下のSNMP装置が所属するビルです。
        selectSQL.append(            " SELECT ");
        // CWIII-0689 PT 修正行
        //selectSQL.append(DBUtil.createSelHint("LEADING(E_SERVER) INDEX(E_SNMP_MED E_SNMP_MED_U2)" +
                //" INDEX(E_SOTI E_SOTI_N1) USE_NL(E_SNMP_MED E_SOTI )", "TrblSupportSynchroCtrlTransferDAO"));
        selectSQL.append(DBUtil.createSelHint("", "TrblSupportSynchroCtrlTransferDAO"));
        selectSQL.append(                   " E_SOTI.A_BILL_ID, E_SERVER.A_IP_ADDRESS");
        selectSQL.append(              " FROM E_SERVER INNER JOIN E_SNMP_MED ON E_SNMP_MED.A_SERVERM_ID");
        selectSQL.append(                     " = E_SERVER.A_SERVERM_ID INNER JOIN E_SOTI ON E_SOTI.A_SOTI_ID");
        selectSQL.append(                     " = E_SNMP_MED.A_SOTI_ID");
        selectSQL.append(               " AND E_SOTI.A_GENYOU_FLG = ").append(genyou);
        selectSQL.append(             " WHERE E_SERVER.A_SERVER_SBT = ").append(server);
        selectSQL.append(            " ) ENIN on ENIN.A_IP_ADDRESS = B.A_IP_ADDRESS)");
        selectSQL.append(             " INNER JOIN E_SERVER C ON C.A_SETUZOKU_ID = B.A_SERVERM_ID");
        selectSQL.append(             " WHERE A.A_IP_ADDRESS = ?");  // パラメータ3: IPアドレス
        selectSQL.append(               " AND A.A_SERVER_SBT = ? "); // パラメータ4: サーバ種別
        selectSQL.append(               " AND B.A_SERVER_SBT = ? "); // パラメータ5: サーバ種別
        selectSQL.append(               " AND B.A_SVR_JOTAI_FLG != ").append(normal);
        selectSQL.append(           " ))) ");
        selectSQL.append(" FOR UPDATE");
        
        return selectSQL.toString();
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

        TrblSupportSynchroCtrlBO trblSupportSynchroCtrlBO = (TrblSupportSynchroCtrlBO)bo;

        ps.setString(1, trblSupportSynchroCtrlBO.getIpAddress());
        ps.setString(2, trblSupportSynchroCtrlBO.getServerSbt());
        ps.setString(3, trblSupportSynchroCtrlBO.getIpAddress());
        ps.setString(4, trblSupportSynchroCtrlBO.getServerSbt());
        ps.setString(5, trblSupportSynchroCtrlBO.getServerSbt());

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param rs 実行結果
     * @return null
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        return null;
    }

}

/*
 * $Log: TrblSupportSynchroCtrlTransferDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
