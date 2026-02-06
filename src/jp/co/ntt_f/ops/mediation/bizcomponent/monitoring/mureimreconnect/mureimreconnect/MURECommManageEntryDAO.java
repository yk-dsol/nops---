package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.mureimreconnect.mureimreconnect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.PathFlgConstants;
// CWK2-0187 PT2 追加行
import jp.co.ntt_f.ops.common.constants.TusinFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.mediation.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] センタ接続装置・通信サーバ管理登録処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <P>[履 歴] 2006/06/22 CWK2-0187 PT2 対応。
 * <p>Copyright(c) 2005, 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 * @author 2006/06/22 鈴木 加奈 CWK2-0187 PT2 故障対応
 */
final class MURECommManageEntryDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MURECommManageEntryDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "センタ接続装置・通信サーバ管理登録処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "MURECommManageEntryDAO");

    /**
     * 登録用の SQL 文です。
     */
    private static final String INSERT_SQL =

          " insert " + HINT + " into"
        + " E_CENT_TUSIN"
        + "     (A_CENDIV_MEDI_ID,"
        + "     A_CENTER_DIV_ID,"
        + "     A_IP_ADDRESS,"
        // CWK2-0187 PT2 追加開始
        + "     A_PRIM_IP_ADDRESS,"
        + "     A_SCND_IP_ADDRESS,"
        + "     A_PRIM_TUSIN_FLG,"
        + "     A_SCND_TUSIN_FLG,"
        // CWK2-0187 PT2 追加終了
        + "     A_TUSHIN_HOST_NM,"
        + "     A_PATH_FLG,"
        + "     A_REC_TIMESTAMP,"
        + "     A_REC_UPDATE_ID)"
        + " values"
        // CWK2-0187 PT2 修正開始
//        + "     (A_CENDIV_MEDI_ID_SEQ.nextval, ?, ?, ?, " + PathFlgConstants.CONNECT + ", SYSDATE, ?)";
        + "     (A_CENDIV_MEDI_ID_SEQ.nextval, ?, ?, ?, ?, ?, ?, ?, " + PathFlgConstants.CONNECT + ", SYSDATE, ?)";
        // CWK2-0187 PT2 修正終了


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public MURECommManageEntryDAO(String newUserId) {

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
        return INSERT_SQL;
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

        MURECommManageEntryBO entryBo = (MURECommManageEntryBO)bo;

        PreparedStatementWrap psW = new PreparedStatementWrap(ps);

        // CWK2-0187 PT2 修正開始
//        psW.setString(1, entryBo.getCenterDivId());     // センタ接続装置ＩＤ
//        psW.setString(2, entryBo.getIpAddress());       // ＩＰアドレス
//        psW.setString(3, entryBo.getTushinHostNm());    // 通信サーバホスト名
//        psW.setString(4, FunctionConstants.MURE_CONNECT_ID);     // レコード更新者

        int index = 0;
        psW.setString(++index, entryBo.getCenterDivId());     // センタ接続装置ＩＤ
        psW.setString(++index, entryBo.getIpAddress());       // ＩＰアドレス
        psW.setString(++index, entryBo.getPrimIpAdress());    // ＩＰアドレス（プライマリ通信サーバ）
        psW.setString(++index, entryBo.getScndIpAdress());    // ＩＰアドレス（セカンダリ通信サーバ）
        psW.setInt(++index, TusinFlgConstants.MONITOR_WAIT);  // 通信サーバ状態（プライマリ通信サーバ）
        psW.setInt(++index, TusinFlgConstants.MONITOR_WAIT);  // 通信サーバ状態（セカンダリ通信サーバ）
        psW.setString(++index, entryBo.getTushinHostNm());    // 通信サーバホスト名
        psW.setString(++index, FunctionConstants.MURE_CONNECT_ID);     // レコード更新者
        // CWK2-0187 PT2 修正終了

        return ps;
    }

}

/*
 * $Log: MURECommManageEntryDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
