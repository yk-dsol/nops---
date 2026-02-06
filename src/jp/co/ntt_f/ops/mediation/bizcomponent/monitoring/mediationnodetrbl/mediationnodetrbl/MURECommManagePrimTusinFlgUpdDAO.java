package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.mediationnodetrbl.mediationnodetrbl;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.PathFlgConstants;
import jp.co.ntt_f.ops.common.constants.TusinFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.mediation.common.constants.FunctionConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] センタ接続装置・通信サーバ管理[通信SV状態]更新処理クラスです。(プライマリ接続用)</p>
 * <p>[詳 細] 通信SV状態を更新します。(プライマリ接続用)</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <P>[履 歴] 2006/06/20 CWK2-0187 PT2 対応により追加。
 * <P>[履 歴] 2006/07/27 CWK2-0187 PT2 バグ対応。
 * <P>[履 歴] 2013/07/09 N045 対応。
 * <p>Copyright(c) 2006, 2013 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 津崎 真一
 * @author 2013/07/09 林 範そく N045 対応
 */
public class MURECommManagePrimTusinFlgUpdDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MURECommManagePrimTusinFlgUpdDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "センタ接続装置・通信サーバ管理[通信SV状態]更新処理(プライマリ)";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(MURECommManagePrimTusinFlgUpdDAO.class);

    /**
     * 更新用ヒント句です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHint("", "MURECommManagePrimTusinFlgUpdDAO");

    // N045 削除開始
    ///**
    // * 更新用の SQL 文です。
    // */
    //private static final String UPDATE_SQL =

    //      " UPDATE" + HINT_UPD
    //    + "    E_CENT_TUSIN"
    //    + " SET "
    //    + "     A_PRIM_TUSIN_FLG = " + TusinFlgConstants.CLOSE + ","
    //    + "     A_SCND_TUSIN_FLG = DECODE(A_PATH_FLG," + PathFlgConstants.CONNECT + ","
    //    + "                        " + TusinFlgConstants.CONNECT_WAIT + ",A_SCND_TUSIN_FLG),"
    //    + "     A_REC_TIMESTAMP = SYSDATE,"
    //    + "     A_REC_UPDATE_ID = ?"
    //    + " WHERE "
// CWK2-0187 PT2 修正開始
    //    //+ "     A_PRIM_IP_ADDRESS = ?";
    //    + "     A_PRIM_IP_ADDRESS = ?"
    //    + "   AND"
    //    + "     A_IP_ADDRESS = A_PRIM_IP_ADDRESS";
// CWK2-0187 PT2 修正終了
    // N045 削除終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public MURECommManagePrimTusinFlgUpdDAO(String newUserId) {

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

        // N045 追加開始
        MediationServerSwitchBO updateBO = (MediationServerSwitchBO)bo;
        String fromIpAddress = updateBO.getFromIpAddress();
        String toIpAddress = updateBO.getToIpAddress();

        StringBuffer updateSQL = new StringBuffer();
        updateSQL.append("UPDATE ").append(HINT_UPD).append(" E_CENT_TUSIN");
        updateSQL.append("  SET A_PRIM_TUSIN_FLG = ").append(TusinFlgConstants.CLOSE);
        updateSQL.append("     , A_SCND_TUSIN_FLG = DECODE(A_PATH_FLG, ").append(PathFlgConstants.CONNECT);

        if (!fromIpAddress.equals(toIpAddress)) {
            // サーバ間ヘルスチェック異常時の場合、「監視待機」に更新
            updateSQL.append("                    , ").append(TusinFlgConstants.MONITOR_WAIT);
        } else {
            // 通信サーバ停止時の場合、「接続待機」に更新
            updateSQL.append("                    , ").append(TusinFlgConstants.CONNECT_WAIT);
        }
        updateSQL.append("                    , A_SCND_TUSIN_FLG)");
        updateSQL.append("     , A_REC_TIMESTAMP  = SYSDATE");                   // レコード更新日時
        updateSQL.append("     , A_REC_UPDATE_ID  = ?");
        updateSQL.append(" WHERE A_PRIM_IP_ADDRESS = ?");
        updateSQL.append("   AND A_IP_ADDRESS = A_PRIM_IP_ADDRESS");
        // N045 追加終了

        // N045 変更行
        //return UPDATE_SQL;
        return updateSQL.toString();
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

        MediationServerSwitchBO updateBO = (MediationServerSwitchBO)bo;
        PreparedStatementWrap psW = new PreparedStatementWrap(ps);

        psW.setString(1, FunctionConstants.TRBL_SUPPORT_ID);     // レコード更新者
        psW.setString(2, updateBO.getFromIpAddress());  // 通信サーバのIPアドレス

        return ps;
    }

}

/*
 * $Log: MURECommManagePrimTusinFlgUpdDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
