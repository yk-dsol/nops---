package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.mureimreconnect.snmpconnectinfoupd;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.SotiIfCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ＳＮＭＰ管理対象装置取得処理クラスです。</p>
 * <p>[詳 細] 検索キーはセンタ接続装置ＩＤです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/11 CWK2-0121 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 */
final class SNMPManageTargetGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SNMPManageTargetGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＳＮＭＰ管理対象装置取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "SNMPManageTargetGetDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =

        // パターン１ センタ接続装置のビル内収容ＳＮＭＰ装置
        " select" + HINT
      + "     E_SOTI.A_SOTI_ID"
      + " from"
      + "     E_SOTI"
      + " where"
      + "     E_SOTI.A_BILL_ID = ? and"                                     // センタ接続装置のビルＩＤ
      + "     E_SOTI.A_SOTI_IF_CD  = " + SotiIfCdConstants.SNMP + " and"    // 設備Ｉ／ＦＣＤ
      + "     E_SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
      + " union "
       // パターン２ 情報転送装置のビル内収容ＳＮＭＰ装置
      + " select"
      + "     E_SOTI.A_SOTI_ID"
      + " from"
      + "     E_SOTI"
      + " inner join"
      + "     ("
      + "     select /*+ INDEX(E_XFER E_XFER_N1) */"
      + "         distinct(E_XFER.A_BILL_ID) as BILL_ID"
      + "     from"
      + "         E_XFER"
      + "     where"
      + "         E_XFER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " and"
      + "         E_XFER.A_CENTER_DIV_ID = ?"
      + "     ) XFER on"
      + " E_SOTI.A_BILL_ID = XFER.BILL_ID and"
      + " E_SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " and"
      + " E_SOTI.A_SOTI_IF_CD = " + SotiIfCdConstants.SNMP                      // 設備Ｉ／ＦＣＤ"
      + " union "
      // パターン２ 情報転送装置配下の監視装置のビル内収容ＳＮＭＰ装置"
      + " select /*+ INDEX(E_SOTI E_SOTI_N9) */"
      + "     E_SOTI.A_SOTI_ID"
      + " from"
      + "     E_SOTI"
      + " inner join"
      + "     ("
      + "     select /*+ INDEX(E_XFER E_XFER_N1) */"
      + "         distinct(E_SOTI.A_BILL_ID) as BILL_ID"
      + "     from"
      + "         E_SOTI"
      + "     inner join E_XFER on"
      + "         E_SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " and"
      + "         E_SOTI.A_XFER_ID = E_XFER.A_XFER_ID and"
      + "         E_XFER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " and"
      + "         E_XFER.A_CENTER_DIV_ID = ?"
      + "     )RE_ENTRY_SOTI_BILL on"
      + "     E_SOTI.A_SOTI_IF_CD = " + SotiIfCdConstants.SNMP + " and "        // 設備Ｉ／ＦＣＤ"
      + "     E_SOTI.A_BILL_ID = RE_ENTRY_SOTI_BILL.BILL_ID and "               // 情報転送装置のビルＩＤ"
      + "     E_SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
      + " order by A_SOTI_ID";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public SNMPManageTargetGetDAO(String newUserId) {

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

        MUREEntryCommCommonBO selectBo = (MUREEntryCommCommonBO)bo;

        ps.setString(1, selectBo.getBillId());
        ps.setString(2, selectBo.getCenterDivId());
        ps.setString(3, selectBo.getCenterDivId());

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
            SNMPBO row = new SNMPBO();

            row.setSnmpSotiId(rsW.getString("A_SOTI_ID"));

            lst.add(row);
        }
        return lst;
    }
}

/*
 * $Log: SNMPManageTargetGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
