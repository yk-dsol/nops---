package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.mediationnodetrbl.mediationnodetrbl;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.ServerSbtConstants;
import jp.co.ntt_f.ops.common.constants.SotiIfCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.mediation.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ＳＮＭＰ装置・通信サーバ管理更新処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/17 CWK2-0311 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伴 宏瑛
 */
final class SNMPServerMngUpdDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SNMPServerMngUpdDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＳＮＭＰ装置・通信サーバ管理更新処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createUpdHint("", "SNMPServerMngUpdDAO");

    /**
     * 更新用の SQL 文です。
     */
    private static final String UPDATE_SQL =

        "update " + HINT + " E_SNMP_MED set A_SERVERM_ID = ("
            + "select A_SERVERM_ID from E_SERVER where A_IP_ADDRESS = ?"                // to
                + " and A_SERVER_SBT = '" + ServerSbtConstants.MEDIATION + "'"
            + ")"
            + ", A_REC_TIMESTAMP = sysdate"
            + ", A_REC_UPDATE_ID = '" + FunctionConstants.TRBL_SUPPORT_ID + "'"
            + " where A_SOTI_ID in ("

            + "select es.A_SOTI_ID from ("

                // 通信サーバ配下すべてのＳＮＭＰの所属するビル抽出
                + "select /*+ INDEX_SS(esm E_SNMP_MED_U1) */ distinct es.A_BILL_ID from E_SERVER esvr"
                + " inner join E_SNMP_MED esm on esm.A_SERVERM_ID = esvr.A_SERVERM_ID"
                + " inner join E_SOTI es on es.A_SOTI_ID = esm.A_SOTI_ID"
                    + " and es.A_SOTI_IF_CD = " + SotiIfCdConstants.SNMP
                    + " and es.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
                + " where esvr.A_IP_ADDRESS = ?"                                        // from
                    + " and esvr.A_SERVER_SBT = '" + ServerSbtConstants.MEDIATION + "'"

                + " minus"

                // 通信サーバ配下のＭＵＲＥおよびその配下装置を保有するビル抽出
                + " select mline.A_BILL_ID from E_CENT_TUSIN ect inner join ("
                    // ＭＵＲＥの階層
                    + "select /*+ ORDERED INDEX(ec E_CENTER_DIV_N5) INDEX(ex E_XFER_N1) */"
                    + " ec.A_CENTER_DIV_ID, ec.A_BILL_ID from E_CENTER_DIV ec"
                    + " where ec.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
                    + " union"
                    // ＲＥの階層
                    + " select /*+ ORDERED INDEX(ec E_CENTER_DIV_N5) INDEX(ex E_XFER_N4) INDEX(exu E_XFERUNIT_N5) */"
                    + " ec.A_CENTER_DIV_ID, ex.A_BILL_ID from E_CENTER_DIV ec"
                    + " inner join E_XFER ex on ex.A_CENTER_DIV_ID = ec.A_CENTER_DIV_ID"
                        + " and ex.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
                    + " where ec.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
                    + " union"
                    // ＵＮＩＴの階層
                    + " select /*+ ORDERED INDEX(ec E_CENTER_DIV_N5) INDEX(ex E_XFER_N4) INDEX(exu E_XFERUNIT_N5) */"
                    + " ec.A_CENTER_DIV_ID, exu.A_BILL_ID from E_CENTER_DIV ec"
                    + " inner join E_XFER ex on ex.A_CENTER_DIV_ID = ec.A_CENTER_DIV_ID"
                        + " and ex.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
                    + " inner join E_XFERUNIT exu on exu.A_XFER_ID = ex.A_XFER_ID"
                        + " and exu.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
                    + " where ec.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
                    + " union"
                    // 装置の階層
                    + " select /*+ ORDERED INDEX(ec E_CENTER_DIV_N5) INDEX(ex E_XFER_N4) INDEX(es E_SOTI_N14) */"
                    + " ec.A_CENTER_DIV_ID, es.A_BILL_ID from E_CENTER_DIV ec"
                    + " inner join E_XFER ex on ex.A_CENTER_DIV_ID = ec.A_CENTER_DIV_ID"
                        + " and ex.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
                    + " inner join E_SOTI es on es.A_XFER_ID = ex.A_XFER_ID"
                        + " and es.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
                        + " and es.A_SOTI_IF_CD != " + SotiIfCdConstants.SNMP
                    + " where ec.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
                + ") mline on mline.A_CENTER_DIV_ID = ect.A_CENTER_DIV_ID"
                + " where ect.A_IP_ADDRESS = ?"                                         // from

            + ") snmponly"
            + " inner join E_SOTI es on es.A_BILL_ID = snmponly.A_BILL_ID"
                + " and es.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
                + " and es.A_SOTI_IF_CD = " + SotiIfCdConstants.SNMP
            + ")";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public SNMPServerMngUpdDAO(String newUserId) {
        super(FUNCTION_NAME, newUserId);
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

        MediationServerSwitchBO mediationServerSwitchBO = (MediationServerSwitchBO)bo;

        ps.setString(1, mediationServerSwitchBO.getToIpAddress());
        ps.setString(2, mediationServerSwitchBO.getFromIpAddress());
        ps.setString(3, mediationServerSwitchBO.getFromIpAddress());

        return ps;
    }

}

/*
 * $Log: SNMPServerMngUpdDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
