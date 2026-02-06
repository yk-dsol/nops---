package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.mureimreconnect.mureimreconnect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.message.eis.items.common.CenterDivId;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.TusinFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.mediation.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] センタ接続装置・通信サーバ管理[通信SV状態]更新処理クラスです。</p>
 * <p>[詳 細] 対象となるセンタ接続装置の通信サーバ状態フラグを監視待機に更新します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <P>[履 歴] 2006/06/22 CWK2-0187 PT2 対応により追加。
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/06/20 津崎 真一 初版
 */
public class CentTusinFlgMonitorWaitUpdateDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CentTusinFlgMonitorWaitUpdateDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "センタ接続装置・通信サーバ管理[通信SV状態]更新処理";

    /**
     * 更新用ヒント句です。
     */
    private static final String HINT = DBUtil.createUpdHint("", "CentTusinFlgMonitorWaitUpdateDAO");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CentTusinFlgMonitorWaitUpdateDAO() {
        super (FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        StringBuffer sb = new StringBuffer();
        sb.append("UPDATE ").append(HINT);
        sb.append (" E_CENT_TUSIN");
        sb.append(" SET");
        sb.append  (" A_PRIM_TUSIN_FLG = DECODE(A_IP_ADDRESS, A_PRIM_IP_ADDRESS, ");
        sb.append                            (TusinFlgConstants.MONITOR_WAIT).append(", A_PRIM_TUSIN_FLG),");
        sb.append  (" A_SCND_TUSIN_FLG = DECODE(A_IP_ADDRESS, A_PRIM_IP_ADDRESS, ");
        sb.append                            ("A_SCND_TUSIN_FLG, ").append(TusinFlgConstants.MONITOR_WAIT).append("),");
        sb.append  (" A_REC_TIMESTAMP = SYSDATE,");
        sb.append  (" A_REC_UPDATE_ID = '").append(FunctionConstants.MURE_CONNECT_ID).append("'");
        sb.append(" WHERE");
        sb.append  (" A_CENTER_DIV_ID = ?");

        return sb.toString();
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

        CenterDivId cent = (CenterDivId)bo;
        PreparedStatementWrap psW = new PreparedStatementWrap(ps);

        int index = 0;
        psW.setString(++index, cent.getValue());                      // センタ接続装置ID

        return ps;
    }

}

/*
 * $Log: CentTusinFlgMonitorWaitUpdateDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
