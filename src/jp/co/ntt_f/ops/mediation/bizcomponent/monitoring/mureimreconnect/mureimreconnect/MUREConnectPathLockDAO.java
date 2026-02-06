package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.mureimreconnect.mureimreconnect;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.message.eis.items.common.CenterDivId;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ＭＵＲＥ／ＩＭＲＥ・通信サーバ間接続パス特定処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <P>[履 歴] 2006/06/27 CWK2-0187 PT2 対応により追加。
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/06/27 鈴木 加奈 初版
 */
public final class MUREConnectPathLockDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MUREConnectPathLockDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＭＵＲＥ／ＩＭＲＥ・通信サーバ間接続パス特定処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "MUREConnectPathLockDAO");

    /**
     * 検索用の SQL 文です。
     */
    private StringBuffer lockSQL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MUREConnectPathLockDAO() {
        super(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public MUREConnectPathLockDAO(String newUserId) {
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

        lockSQL = new StringBuffer();
        lockSQL.append("SELECT ").append(HINT);
        lockSQL.append    (" A_CENTER_DIV_ID, ");
        lockSQL.append    (" A_IP_ADDRESS, ");
        lockSQL.append    (" A_PRIM_IP_ADDRESS,");
        lockSQL.append    (" A_SCND_IP_ADDRESS,");
        lockSQL.append    (" A_PRIM_TUSIN_FLG,");
        lockSQL.append    (" A_SCND_TUSIN_FLG,");
        lockSQL.append    (" A_TUSHIN_HOST_NM");
        lockSQL.append(" FROM");
        lockSQL.append    (" E_CENT_TUSIN ");
        lockSQL.append(" WHERE");
        lockSQL.append    (" A_CENTER_DIV_ID = ? ");
        lockSQL.append(" FOR UPDATE ");

        return lockSQL.toString();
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

        CenterDivId selectBo = (CenterDivId)bo;
        int index = 0;
        // センタ接続装置ＩＤ
        ps.setString(++index, selectBo.getValue());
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
        ArrayList lst = new ArrayList();
        ResultSetWrap rsW =  new ResultSetWrap(rs);

        while (rsW.next()) {
            MURECommManageEntryBO row = new MURECommManageEntryBO();

            // センタ接続装置ＩＤ
            row.setCenterDivId(rsW.getString("A_CENTER_DIV_ID"));
            // ＩＰアドレス（接続中通信サーバ）
            row.setIpAddress(rsW.getString("A_IP_ADDRESS"));
            // ＩＰアドレス（プライマリ通信サーバ）
            row.setPrimIpAdress(rsW.getString("A_PRIM_IP_ADDRESS"));
            // ＩＰアドレス（セカンダリ通信サーバ）
            row.setScndIpAdress(rsW.getString("A_SCND_IP_ADDRESS"));
            // 通信サーバ状態フラグ（プライマリ通信サーバ）
            row.setPrimTusinFlg(rsW.getIntNull("A_PRIM_TUSIN_FLG"));
            // 通信サーバ状態フラグ（セカンダリ通信サーバ）
            row.setScndTusinFlg(rsW.getIntNull("A_SCND_TUSIN_FLG"));
            // 通信サーバホスト名称
            row.setTushinHostNm(rsW.getString("A_TUSHIN_HOST_NM"));

            lst.add(row);
        }
        return lst;
    }

}

/*
 * $Log: MUREConnectPathLockDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
