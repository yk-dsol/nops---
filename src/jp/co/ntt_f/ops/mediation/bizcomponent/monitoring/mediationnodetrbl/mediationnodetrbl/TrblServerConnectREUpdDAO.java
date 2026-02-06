package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.mediationnodetrbl.mediationnodetrbl;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.MureTushinCdConstants;
import jp.co.ntt_f.ops.common.constants.PathFlgConstants;
import jp.co.ntt_f.ops.common.constants.ReTushinCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.mediation.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 障害サーバ接続ＲＥ更新処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伴 宏瑛
 */
final class TrblServerConnectREUpdDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TrblServerConnectREUpdDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "障害サーバ接続ＲＥ更新処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createUpdHint("", "TrblServerConnectREUpdDAO");

    /**
     * 障害サーバ接続ＲＥ更新ＳＱＬ文です。
     */
    private static final String UPDATE_SQL =

        "update E_XFER_POS"
            + " set A_MURE_TUSHIN_CD = " + MureTushinCdConstants.DISCONNECT
            + ", A_RE_TUSHIN_CD = " + ReTushinCdConstants.DISCONNECT
            + ", A_REC_TIMESTAMP = sysdate"
            + ", A_REC_UPDATE_ID = '" + FunctionConstants.TRBL_SUPPORT_ID + "'"
            + " where A_XFER_ID in ("
                + " select A_XFER_ID from E_CENT_TUSIN ect"
                + " inner join E_XFER ex"
                + " on ect.A_CENTER_DIV_ID = ex.A_CENTER_DIV_ID"
                + " and ex.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
                + " where ect.A_IP_ADDRESS = ?"     // from
                + " and ect.A_PATH_FLG = " + PathFlgConstants.CONNECT + ")";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public TrblServerConnectREUpdDAO(String newUserId) {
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

        ps.setString(1, mediationServerSwitchBO.getFromIpAddress());

        return ps;
    }

}

/*
 * $Log: TrblServerConnectREUpdDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
