package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.mediationnodetrbl.mediationnodetrbl;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 通信サーバ計画・故障停止時センタ接続装置・通信サーバ管理ロック処理クラスです。</p>
 * <p>[詳 細] 切断時のパス接続状態を更新します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <P>[履 歴] 2006/06/22 CWK2-0187 PT2 対応により追加。
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 津崎 真一
 */
public class TrblSupportSynchroCtrlProcDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TrblSupportSynchroCtrlProcDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "通信サーバ計画・故障停止時センタ接続装置・通信サーバ管理ロック処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "TrblSupportSynchroCtrlProcDAO");

    /**
     * ロックＳＱＬ文です。
     */
    private static final String SELECT_SQL =

        "select" + HINT + " A_CENTER_DIV_ID"
            + " from E_CENT_TUSIN"
            + " where A_IP_ADDRESS = ?"     // from
            + " for update";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(TrblSupportSynchroCtrlProcDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TrblSupportSynchroCtrlProcDAO() {
        this(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 実行機能名を登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザＩＤ（null）
     */
    public TrblSupportSynchroCtrlProcDAO(String newFunctionName, String newUserId) {
        super(newFunctionName, newUserId);
    }

    /**
     * <p>[概 要] ロックするＳＱＬ文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBo センタ接続装置情報検索ビジネスオブジェクト
     * @return SELECT_SQL ロックＳＱＬ文
     */
    protected String createSql(IBusinessObject newBo) {
        return SELECT_SQL;
    }

    /**
     * <p>[概 要] ＳＱＬ文にパラメタを設定します。</p>
     * <p>[詳 細] キーは IPアドレス：ipAddress です。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPs パラメタを設定するプリペアドステートメント
     * @param newBo パラメタ設定用ビジネスオブジェクト
     * @return パラメタ設定済みのプリペアドステートメント
     * @throws SQLException ＤＢアクセスエラー発生時
     */
    protected PreparedStatement setParameter(PreparedStatement newPs, IBusinessObject newBo) throws SQLException {

        MediationServerSwitchBO mediationServerSwitchBO = (MediationServerSwitchBO)newBo;

        newPs.setString(1, mediationServerSwitchBO.getFromIpAddress());

        return newPs;
    }

    /**
     * <p>[概 要] ＳＱＬ実行結果を取得します。</p>
     * <p>[詳 細] センタ接続装置情報を取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRs ＳＱＬ実行結果
     * @return 検索結果
     * @throws SQLException ＢＤアクセスエラー発生時
     */
    protected List getResult(ResultSet newRs) throws SQLException {
        return null;
    }

}

/*
 * $Log: TrblSupportSynchroCtrlProcDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
