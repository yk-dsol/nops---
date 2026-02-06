package jp.co.ntt_f.ops.operation.bizcomponent.datareflect.monitoringcomm.monitoringcomm;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
// CWK2-0259SI4 削除行
//import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.common.constants.ServerSbtConstants;
import jp.co.ntt_f.ops.common.constants.SvrJotaiFlgConstants;
// CWK2-0259SI4 削除行
//import jp.co.ntt_f.ops.message.eis.node.DataReflectRequestBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 監視サーバのIP取得クラスです。</p>
 * <p>[詳 細] 東西OPS種別CDを元に対象の監視サーバまでの接続パスを特定します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/22 CWK2-0259SI4 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 野崎 啓史
 * @author 2006/05/22 西田 淳 CWK2-0259SI4 バグ修正
 */

public class KoteiMonitoringServerIpSelectDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KoteiMonitoringServerIpSelectDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名格納変数です。
     */
    private static final String FUNCTION_NAME = "送信先監視サーバIPアドレス取得処理（固定監視サーバ）";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "KoteiMonitoringServerIpSelectDAO");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 実行機能名を登録しています。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public KoteiMonitoringServerIpSelectDAO(String newUserId) {
        super(FUNCTION_NAME, newUserId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject newBo) {
        StringBuffer sb = new StringBuffer();
        sb.append ("SELECT ");
        sb.append (HINT);
        sb.append     ("A_IP_ADDRESS, ");
        sb.append     ("A_SERVERM_ID ");
        sb.append ("FROM ");
        sb.append     ("E_SERVER ");
        sb.append ("WHERE ");
        sb.append     ("A_SVR_JOTAI_FLG = ");
        sb.append     (SvrJotaiFlgConstants.NORMAL);
        sb.append     (" ");
        sb.append     ("AND ");
        sb.append     ("A_OPSSBT_CD = ? ");
        sb.append     ("AND ");
        sb.append     ("A_SERVER_SBT = ");
        sb.append     (ServerSbtConstants.MONITORING);
        sb.append     (" ");
        sb.append ("ORDER BY ");
        sb.append     ("A_SERVERM_ID ");
        return sb.toString();
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPs パラメータを設定するプリペアドステートメント
     * @param newBo ビジネスオブジェクト
     * @return パラメータが設定されたプリペアドステートメント
     * @throws SQLException SQL例外
     */
    protected PreparedStatement setParameter(PreparedStatement newPs,
            IBusinessObject newBo) throws SQLException {
// CWK2-0259SI4 修正開始
//        DataReflectRequestBO bo = (DataReflectRequestBO)newBo;
//        String opcSbtCd = bo.getOpcSbtCd().toString();
//        PreparedStatementWrap psWrap = new PreparedStatementWrap(newPs);
//
//        psWrap.setString(1, opcSbtCd);
        OperationServerOpssbtBO bo = (OperationServerOpssbtBO)newBo;
        newPs.setInt(1, bo.getOpssbtCd());
// CWK2-0259SI4 修正終了
        return newPs;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRs 実行結果
     * @return 検索結果の監視サーバIP
     * @throws SQLException SQL例外
     */
    protected List getResult(ResultSet newRs) throws SQLException {

        ResultSetWrap rsWrap = new ResultSetWrap(newRs);
        ArrayList rsList = new ArrayList();

        while (rsWrap.next()) {
            MonitoringServerIpBO row = new MonitoringServerIpBO();

            row.setConnectIpAddress(rsWrap.getString("A_IP_ADDRESS"));
            rsList.add(row);
        }
        return rsList;
    }

}

/*
 * $Log: KoteiMonitoringServerIpSelectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
