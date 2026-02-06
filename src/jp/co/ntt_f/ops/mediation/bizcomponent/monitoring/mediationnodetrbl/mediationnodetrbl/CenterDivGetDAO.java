package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.mediationnodetrbl.mediationnodetrbl;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CWK2-0004 SP 追加行
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.PathFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] センタ接続装置情報取得処理クラスです。</p>
 * <p>[詳 細] 検索キーは IPアドレス：ipAddress です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/17 CWK2-0128 対応。
 *            2006/05/15 CWK2-0004 SP 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伴 宏瑛
 * @author 2006/05/15 伴 宏瑛 CWK2-0004 SP バグ修正
 */
final class CenterDivGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CenterDivGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "センタ接続装置情報取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "CenterDivGetDAO");

    /**
     * センタ接続装置情報検索ＳＱＬ文です。
     */
    private static final String SELECT_SQL =
        // CWK2-0004 SP 修正開始
        //"select" + HINT + " A_CENTER_DIV_ID from E_CENT_TUSIN"
        //    + " where A_IP_ADDRESS = ? and A_PATH_FLG = " + PathFlgConstants.CONNECT;
        "select " + HINT + " E_CENTER_DIV.A_IP_ADDRESS from E_CENT_TUSIN"
            + " inner join E_CENTER_DIV on E_CENTER_DIV.A_CENTER_DIV_ID = E_CENT_TUSIN.A_CENTER_DIV_ID"
            + " and E_CENTER_DIV.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
            + " where E_CENT_TUSIN.A_IP_ADDRESS = ? and E_CENT_TUSIN.A_PATH_FLG = " + PathFlgConstants.CONNECT;
        // CWK2-0004 SP 修正終了

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(CenterDivGetDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CenterDivGetDAO() {
        this(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 実行機能名を登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザＩＤ（null）
     */
    public CenterDivGetDAO(String newFunctionName, String newUserId) {
        super(newFunctionName, newUserId);
    }

    /**
     * <p>[概 要] センタ接続装置情報を取得するＳＱＬ文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBo センタ接続装置情報検索ビジネスオブジェクト
     * @return SELECT_SQL センタ接続装置情報検索ＳＱＬ文
     */
    protected String createSql(IBusinessObject newBo) {
        return SELECT_SQL;
    }

    /**
     * <p>[概 要] ＳＱＬ文にパラメタを設定します。</p>
     * <p>[詳 細] センタ接続装置情報のキーは IPアドレス：ipAddress です。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPs パラメタを設定するプリペアドステートメント
     * @param newBo パラメタ設定用ビジネスオブジェクト（CenterDivGetBO）
     * @return パラメタ設定済みのプリペアドステートメント
     * @throws SQLException ＤＢアクセスエラー発生時
     */
    protected PreparedStatement setParameter(PreparedStatement newPs, IBusinessObject newBo) throws SQLException {

        CenterDivGetBO commTrblInfo = (CenterDivGetBO) newBo;

        newPs.setString(1, commTrblInfo.getIpAddress());

        return newPs;
    }

    /**
     * <p>[概 要] ＳＱＬ実行結果を取得します。</p>
     * <p>[詳 細] センタ接続装置情報を取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRs ＳＱＬ実行結果
     * @return 検索結果
     * @throws SQLException ＤＢアクセスエラー発生時
     */
    protected List getResult(ResultSet newRs) throws SQLException {

        List list = new ArrayList();

        while (newRs.next()) {
            list.add(newRs.getString("A_IP_ADDRESS"));
        }

        return list;
    }

}

/*
 * $Log: CenterDivGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
