package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.mureimreconnect.snmpconnectinfoupd;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.common.constants.ConctFlgConstants;
import jp.co.ntt_f.ops.common.constants.ServerSbtConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 簡易ＲＥ通信サーバ取得処理クラスです。</p>
 * <p>[詳 細] 検索キーはサーバグループＩＤです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/12/25 CWK2-0043S後 対応。<br>
 *            2017/07/10 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 榎本 只広
 * @author 2006/12/25 広瀬 直之 CWK2-0043S後
 * @author 2017/07/10 陳 ろ III-V1-5-1 変更。
 */
final class BkupRECommGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BkupRECommGetDAO.java,v 1.2 2017/07/10 04:41:29 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "簡易ＲＥ通信サーバ取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "BkupRECommGetDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =

        " select" + HINT
        // CWK2-0043S後 修正開始
        //+ "     E_SERVER.A_SERVERM_ID"
        + "     E_SERVER.A_SERVERM_ID,"
        + "     E_SERVER.A_SVR_JOTAI_FLG,"
        + "     E_SERVER.A_SUB_ID"
        // CWK2-0043S後 修正終了
        + " from"
        + "     E_SERVER"
        + " where"
        + "     E_SERVER.A_OPSSBT_CD = ? and"
        + "     E_SERVER.A_SERVER_SBT = '" + ServerSbtConstants.MEDIATION + "' and"
        + "     E_SERVER.A_SERVER_GRP_NO = ? and"
        + "     E_SERVER.A_CONCT_FLG = '" + ConctFlgConstants.BKUP_RE + "'";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public BkupRECommGetDAO(String newUserId) {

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
     * <p>[履 歴] 2017/07/10 III-V1-5-1 変更。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter
                    (PreparedStatement ps, IBusinessObject bo) throws SQLException {

        MUREEntryCommBO selectBo = (MUREEntryCommBO)bo;

        // III-V1-5-1 変更開始
        //DataSourceControllerProxy proxy = DataSourceControllerProxy.getInstance();

        //ps.setInt(1, proxy.getPrimaryOpcSbtCd());
        ps.setInt(1, selectBo.getOpcSbtCd());
        // III-V1-5-1 変更終了
        ps.setInt(2, selectBo.getServerGrpNo());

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
            ServerManageBO row = new ServerManageBO();

            row.setServermId(rsW.getLong("A_SERVERM_ID"));
            // CWK2-0043S後 修正開始
            row.setSvrJotaiFlg(rsW.getInt("A_SVR_JOTAI_FLG"));
            row.setSubId(rsW.getLongNull("A_SUB_ID"));
            // CWK2-0043S後 修正終了

            lst.add(row);
        }
        return lst;
    }
}

/*
 * $Log: BkupRECommGetDAO.java,v $
 * Revision 1.2  2017/07/10 04:41:29  chin
 * III-V1-5-1 変更 コーディング完了
 *
 */
