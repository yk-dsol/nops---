package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.mediationnodetrbl.mediationnodetrbl;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ServerSbtConstants;
import jp.co.ntt_f.ops.common.constants.SvrJotaiFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 先頭通信サーバ取得処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伴 宏瑛
 */
final class FirstMediationServerGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FirstMediationServerGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "先頭通信サーバ取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "FirstMediationServerGetDAO");

    /**
     * サーバ管理テーブル検索ＳＱＬ文です。
     */
    private static final String SELECT_SQL =

        "select" + HINT + " A_SERVERM_ID, A_IP_ADDRESS"
        + " from E_SERVER"
        + " where A_SERVERM_ID ="

            + " (select min(A_SERVERM_ID)"
            + " from E_SERVER"
            + " where A_OPSSBT_CD = ?"
              + " and A_SERVER_SBT = '" + ServerSbtConstants.MEDIATION + "'"    //1:通信ＳＶ
              + " and A_CONCT_FLG = ?"
              + " and A_SVR_JOTAI_FLG = " + SvrJotaiFlgConstants.NORMAL         //0:正常
              + " and A_SERVER_GRP_NO ="

                + " (select min(A_SERVER_GRP_NO)"
                + " from E_SERVER"
                + " where A_OPSSBT_CD = ?"
                  + " and A_SERVER_SBT = '" + ServerSbtConstants.MEDIATION + "'"    //1:通信ＳＶ
                  + " and A_CONCT_FLG = ?"
                  + " and A_SVR_JOTAI_FLG = " + SvrJotaiFlgConstants.NORMAL         //0:正常
                + ")"

            + ")";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(FirstMediationServerGetDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public FirstMediationServerGetDAO() {
        this(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 実行機能名を登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザＩＤ（null）
     */
    public FirstMediationServerGetDAO(String newFunctionName, String newUserId) {
        super(newFunctionName, newUserId);
    }

    /**
     * <p>[概 要] サーバ管理情報を取得するＳＱＬ文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBo ビジネスオブジェクト
     * @return SELECT_SQL サーバ管理テーブル検索ＳＱＬ文
     */
    protected String createSql(IBusinessObject newBo) {
        return SELECT_SQL;
    }

    /**
     * <p>[概 要] ＳＱＬ文にパラメタを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPs パラメタを設定するプリペアドステートメント
     * @param newBo パラメタ設定用ビジネスオブジェクト
     * @return パラメタ設定済みのプリペアドステートメント
     * @throws SQLException ＤＢアクセスエラー発生時
     */
    protected PreparedStatement setParameter(PreparedStatement newPs, IBusinessObject newBo) throws SQLException {

        FirstMediationServerGetBO bo = (FirstMediationServerGetBO)newBo;

        newPs.setInt(1, bo.getOpcSbtCd());
        newPs.setString(2, bo.getConctFlg());
        newPs.setInt(3, bo.getOpcSbtCd());
        newPs.setString(4, bo.getConctFlg());

        return newPs;
    }

    /**
     * <p>[概 要] ＳＱＬ実行結果を取得します。</p>
     * <p>[詳 細] サーバ管理情報を取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRs ＳＱＬ実行結果
     * @return 検索結果
     * @throws SQLException ＢＤアクセスエラー発生時
     */
    protected List getResult(ResultSet newRs) throws SQLException {

        List list = new ArrayList();

        ResultSetWrap rsW =  new ResultSetWrap(newRs);

        // レコードが取得できた場合のみ設定
        if (newRs.next()) {
            ServerInfoBO servermIdBO = new ServerInfoBO();
            servermIdBO.setServermId(rsW.getLong("A_SERVERM_ID"));
            servermIdBO.setIpAddress(rsW.getString("A_IP_ADDRESS"));
            list.add(servermIdBO);
        }

        return list;
    }

}

/*
 * $Log: FirstMediationServerGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
