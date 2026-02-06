package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.mureimreconnect.snmpconnectinfoupd;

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
 * <p>[概 要] 簡易ＲＥ管理対象装置取得処理クラスです。</p>
 * <p>[詳 細] 検索キーはセンタ接続装置ＩＤです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/10 CWK2-0110 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 */
final class BkupREManageTargetGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BkupREManageTargetGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "簡易ＲＥ管理対象装置取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "BkupREManageTargetGetDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =

        // パターン１ センタ接続装置のビル内収容ＳＮＭＰ装置
          " SELECT " + HINT
        + "        DISTINCT(E_KANNIRE.A_KANNIRE_ID)"
        + "   FROM E_KANNIRE"
        + "  WHERE E_KANNIRE.A_BILL_ID = ?"
        + "    AND E_KANNIRE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        + " UNION"
        // パターン２ 情報転送装置のビル内収容ＳＮＭＰ装置
        + " SELECT /*+ INDEX(E_KANNIRE E_KANNIRE_N2) */"
        + "        DISTINCT(E_KANNIRE.A_KANNIRE_ID)"
        + "   FROM E_KANNIRE,"
        + "        E_XFER"
        + "  WHERE E_XFER.A_CENTER_DIV_ID = ?"
        + "    AND E_XFER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        + "    AND E_KANNIRE.A_BILL_ID = E_XFER.A_BILL_ID"
        + "    AND E_KANNIRE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        + " UNION"
        // パターン３ 情報転送装置配下の監視装置のビル内収容ＳＮＭＰ装置"
        + " SELECT /*+ INDEX(E_KANNIRE E_KANNIRE_N3) */"
        + "        DISTINCT(E_KANNIRE.A_KANNIRE_ID)"
        + "   FROM E_KANNIRE,"
        + "        E_XFER,"
        + "        E_SOTI"
        + "  WHERE E_XFER.A_CENTER_DIV_ID = ?"
        + "    AND E_XFER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        + "    AND E_XFER.A_XFER_ID = E_SOTI.A_XFER_ID"
        + "    AND E_SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        + "    AND E_KANNIRE.A_BILL_ID = E_SOTI.A_BILL_ID"
        + "    AND E_KANNIRE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public BkupREManageTargetGetDAO(String newUserId) {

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
            BkupREBO row = new BkupREBO();

            row.setKannireId(rsW.getString("A_KANNIRE_ID"));

            lst.add(row);
        }
        return lst;
    }
}

/*
 * $Log: BkupREManageTargetGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
