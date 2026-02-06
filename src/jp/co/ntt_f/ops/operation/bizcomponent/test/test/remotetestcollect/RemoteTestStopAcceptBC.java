package jp.co.ntt_f.ops.operation.bizcomponent.test.test.remotetestcollect;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.items.common.CenterDivId;
import jp.co.ntt_f.ops.base.message.eis.items.common.OpcSbtCd;
import jp.co.ntt_f.ops.base.message.eis.items.node.BusyoNm;
import jp.co.ntt_f.ops.base.message.eis.items.node.CompanyNm;
import jp.co.ntt_f.ops.base.message.eis.items.node.EisUserId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.message.eis.items.node.UserName;
import jp.co.ntt_f.ops.base.message.soap.AbstractSoapRequestMessage;
import jp.co.ntt_f.ops.base.message.soap.ISoapMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.PathFlgConstants;
import jp.co.ntt_f.ops.common.constants.SknJisCdConstants;
import jp.co.ntt_f.ops.common.util.db.MediationServerResolver;
import jp.co.ntt_f.ops.message.eis.common.items.ShoriNo;
import jp.co.ntt_f.ops.message.eis.node.RemoteTestCollectEndReqBO;
import jp.co.ntt_f.ops.message.eis.node.items.EnsknId;
import jp.co.ntt_f.ops.message.eis.node.items.SotiId;
import jp.co.ntt_f.ops.message.eis.node.items.XferId;
import jp.co.ntt_f.ops.message.eis.node.items.XferuaNo;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.soap.remotetestcollect.ReqRemoteTestStop;
import jp.co.ntt_f.ops.operation.soap.remotetestcollect.ResRemoteTestStop;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;
// CWK2-0113MA 追加開始
import jp.co.ntt_f.ops.common.constants.JyotaiSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
// CWK2-0113MA 追加終了

/**
 * <p>[概 要] 遠隔試験中止受付処理を実行するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/6/26 CWK2-0248 PT2 対応。
 *            2006/08/30 CWK2-0113 MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/6/26 野崎 啓史 CWK2-0248 PT2 故障対応
 * @author 2006/08/30 野崎 啓史 CWK2-0113 MA 故障対応
 */
public final class RemoteTestStopAcceptBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemoteTestStopAcceptBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名(処理名)です。
     */
    private static final String FUNCTION_NAME = RemoteTestCollectConstants.FUNCTION_NAME_STOP;

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "RemoteTestStopAcceptBC";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(RemoteTestStopAcceptBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RemoteTestStopAcceptBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public RemoteTestStopAcceptBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 開始ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        AbstractSoapRequestMessage reqMsg
            = (AbstractSoapRequestMessage)context.get(ISoapMessage.REQUEST_MESSAGE_KEY);

        RemoteTestCollectLogUtil.writeStartLog(FUNCTION_NAME, reqMsg.getUserId());
    }

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

         AbstractSoapRequestMessage reqMsg
            = (AbstractSoapRequestMessage)context.get(ISoapMessage.REQUEST_MESSAGE_KEY);

        RemoteTestCollectLogUtil.writeEndLog(FUNCTION_NAME, reqMsg.getUserId());
    }

    /**
     * <p>[概 要] 遠隔試験中止受付処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // 遠隔試験中止要求電文を取得
        ReqRemoteTestStop reqMsg = (ReqRemoteTestStop)context.get(ISoapMessage.REQUEST_MESSAGE_KEY);
        // 遠隔試験中止応答電文を取得
        ResRemoteTestStop resMsg = (ResRemoteTestStop)context.get(ISoapMessage.RESPONSE_MESSAGE_KEY);

        try {

            // 激甚状態を取得
            if (RemoteTestCollectUtil.isChangeGekijin(conn, Integer.parseInt(reqMsg.getOpcSbtCd()))) {
                // 激甚切替／切戻中の場合
                // システム異常
                RemoteTestCollectLogUtil.writeErrorGekijin(FUNCTION_NAME, reqMsg.getUserId());
                resMsg.setStat(ResRemoteTestStop.STAT_ABORTED);
                throw new EscapeBusinessComponentException();
            }

            long ensknId = Long.parseLong(reqMsg.getEnsknId());
            // 中止要求チェック
            // 試験状態CD取得
            int sknjisCd = getSknjisCd(conn, ensknId);
            switch (sknjisCd) {
            case SknJisCdConstants.REQ_ON:
            case SknJisCdConstants.TEST_ON:
                // 「試験要求中」「試験中」の場合
                break;
            case SknJisCdConstants.END:
                // 「試験終了」の場合
                resMsg.setStat(ResRemoteTestStop.STAT_NORMAL);
                // 処理終了
                return;
            default:
                // 上記以外の場合
                // 中止要求チェックエラー
                resMsg.setStat(ResRemoteTestStop.STAT_CHECK_ERROR);
                return;
            }

            // 監視装置情報取得
            RemoteTestMonitorEquipInfoGetBO condBO = new RemoteTestMonitorEquipInfoGetBO();
            condBO.setEnsknId(ensknId);
            condBO.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
            Iterator it = new RemoteTestMonitorEquipInfoGetDAO(reqMsg.getUserId()).select(conn, condBO).iterator();
            if (!it.hasNext()) {
                // 対象監視装置なし
                resMsg.setStat(ResRemoteTestStop.STAT_NO_TARGET);
                return;
            }
            RemoteTestMonitorEquipInfoGetBO equipBO = (RemoteTestMonitorEquipInfoGetBO)it.next();
            if (MHH.isDebug()) {
                MHH.debug("遠隔試験監視装置情報：" + equipBO);
            }

            // 通信サーバのIPアドレスを取得
            String ipAddress = MediationServerResolver.resolveByCenterDivId
                               (conn, equipBO.getCenterDivId(), PathFlgConstants.CONNECT);
            if (MHH.isDebug()) {
                MHH.debug("通信サーバのIPアドレス：" + ipAddress);
            }

            if (ipAddress != null) {
                // IPアドレスを取得できた場合
                try {
                    // 遠隔試験収集終了要求電文送信
                    RemoteTestCollectEndReqBO sendBO = createRemoteTestCollectEndReqBO(reqMsg, equipBO);
                    sendMessage(ipAddress, sendBO);

                    // 送信正常
                    // 遠隔試験管理更新
                    updateRemoteTestManage(conn, reqMsg, SknJisCdConstants.STOP_REQ_ON, null);

                    // CWK2-0113MA 追加行
                    // 要求管理更新
                    updateRequestJyotaiFlg(conn, ensknId, reqMsg.getUserId());

                } catch (ComwareEisConnectionException e) {
                    // 送信異常
                    // 致命的エラーログ出力
                    RemoteTestCollectLogUtil.writeFatalLogComm(FUNCTION_NAME, reqMsg.getUserId(), e);
                    // 遠隔試験管理異常更新
                    updateRemoteTestManage(conn, reqMsg, SknJisCdConstants.TEST_ERROR,
                                           ErrorCdConstants.SERVER_RES_NONE);

                    // 遠隔試験収集実行タイムアウト通知依頼
                    RemoteTestCollectUtil.reqRemoteTestCollectActTimeout
                         (conn, Integer.parseInt(reqMsg.getOpcSbtCd()), reqMsg.getUserId(),
                          Long.parseLong(reqMsg.getEnsknId()));

                    // 遠隔試験開始応答電文編集
                    resMsg.setStat(ResRemoteTestStop.STAT_ABORTED);
                    // ロールバックは行わないため、例外はスローしない
                    return;
                }

            } else {
                // IPアドレスを取得できなかった場合
                // 遠隔試験管理異常更新
                updateRemoteTestManage(conn, reqMsg, SknJisCdConstants.TEST_ERROR,
                                       ErrorCdConstants.MURE_COMM_ERROR);

                // 遠隔試験収集実行タイムアウト通知依頼
                RemoteTestCollectUtil.reqRemoteTestCollectActTimeout
                     (conn, Integer.parseInt(reqMsg.getOpcSbtCd()), reqMsg.getUserId(),
                      Long.parseLong(reqMsg.getEnsknId()));

                // 遠隔試験開始応答電文編集
                resMsg.setStat(ResRemoteTestStop.STAT_ABORTED);
                // ロールバックは行わないため、例外はスローしない
                return;
            }

            // 遠隔試験中止応答電文編集
            resMsg.setStat(ResRemoteTestStop.STAT_NORMAL);

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        }

    }

    /**
     * <p>[概 要] 試験状態CDを取得して返します。</p>
     * <p>[詳 細] 遠隔試験管理テーブルを検索します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param ensknId 遠隔試験管理ID
     * @return 試験状態CD
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int getSknjisCd(DBConnection conn, long ensknId) throws SQLException {

        // 遠隔試験管理検索
        SelectClause selClause = new SelectClause();
        selClause.column("A_SKNJIS_CD");
        WhereClause where = new WhereClause();
        where.longColumn("A_ENSKN_ID").equal(ensknId);   // 遠隔試験管理ID
        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));
        Iterator it = SimpleSQLExecuter.select(conn, "E_REMSIKEN", selClause, where, hint).iterator();

        int sknjisCd;
        if (!it.hasNext()) {
            // 対象の遠隔試験管理が存在しない
            sknjisCd = NullValueConstants.INT_NULL;
        } else {
            // 検索結果は１件のみ
            sknjisCd = ((BigDecimal)((HashMap)it.next()).get("A_SKNJIS_CD")).intValue();
            if (MHH.isDebug()) {
                MHH.debug("試験状態CD：" + sknjisCd);
            }
        }

        return sknjisCd;

    }

    /**
     * <p>[概 要] 遠隔試験収集終了要求電文を作成して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMsg 遠隔試験中止要求電文
     * @param equipBO 遠隔試験監視装置情報
     * @return 遠隔試験収集終了要求電文
     */
    private RemoteTestCollectEndReqBO createRemoteTestCollectEndReqBO
                    (ReqRemoteTestStop reqMsg, RemoteTestMonitorEquipInfoGetBO equipBO) {

        RemoteTestCollectEndReqBO reqBO = new RemoteTestCollectEndReqBO();

        // ヘッダ部(保持している情報のみ設定)
        // ※クライアントID、送信元IPアドレス、総電文長は、基盤側で設定
        reqBO.setOpcSbtCd(new OpcSbtCd(Integer.parseInt(reqMsg.getOpcSbtCd())));
        reqBO.setEisUserId(new EisUserId(reqMsg.getUserId()));
        reqBO.setPersonalUserId(new EisUserId(reqMsg.getUserId()));
        reqBO.setPersonalUserName(new UserName(reqMsg.getUserName()));
        reqBO.setCompanyNm(new CompanyNm(reqMsg.getCompanyNm()));
        reqBO.setBusyoNm(new BusyoNm(reqMsg.getBusyoNm()));
        reqBO.setSenderFunctionId(new SenderFunctionId(RemoteTestCollectConstants.FUNCTION_ID));
        reqBO.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));

        // センタ接続装置ID
        reqBO.setCenterDivId(new CenterDivId(equipBO.getCenterDivId()));
        // 情報転送装置ID
        reqBO.setXferId(new XferId(equipBO.getXferId()));
        // 情報転送装置UA
        reqBO.setXferuaNo(new XferuaNo((short)equipBO.getXferuaNo()));
        // 監視装置ID
        reqBO.setSotiId(new SotiId(equipBO.getSotiId()));
        // チャネル番号
        reqBO.setChNo(RemoteTestCollectUtil.newChNo(equipBO.getSerialChNo()));
        // 処理番号
        reqBO.setShoriNo(new ShoriNo((byte)0x39));
        // 遠隔試験管理ID
        reqBO.setEnsknId(new EnsknId(Long.parseLong(reqMsg.getEnsknId())));

        return reqBO;
    }

    /**
     * <p>[概 要] 遠隔試験管理を更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param reqMsg 遠隔試験中止要求電文
     * @param sknJisCd 試験状態CD
     * @param errorCd エラーCD
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void updateRemoteTestManage(DBConnection conn, ReqRemoteTestStop reqMsg, int sknJisCd,
                                          String errorCd) throws SQLException  {

        UpdateClause updClause = new UpdateClause();
        updClause.intColumn("A_SKNJIS_CD").setValue(sknJisCd);
        if (errorCd != null) {
            updClause.stringColumn("A_ERROR_CD").setValue(errorCd);
        }
        updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        updClause.stringColumn("A_REC_UPDATE_ID").setValue(reqMsg.getUserId());
        WhereClause where = new WhereClause();
        where.longColumn("A_ENSKN_ID").equal(Long.parseLong(reqMsg.getEnsknId()));
        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createUpdHintComment(PG_NAME));
        // CWK2-0248PT2 修正開始
        // SimpleSQLExecuter.update(conn, "E_REMSIKEN", updClause, where, hint, true);
        SimpleSQLExecuter.updateWait(conn, "E_REMSIKEN", updClause, where, hint);
        // CWK2-0248PT2 修正終了

    }

    /**
     * <p>[概 要] 要求管理の状態フラグ更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0113 MA 対応により追加。</p>
     * @param conn DBコネクション
     * @param ensknId 遠隔試験管理ID
     * @param userId ユーザID
     * @return 更新件数
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int updateRequestJyotaiFlg(DBConnection conn, long ensknId, String userId) throws SQLException {

        UpdateClause updClause = new UpdateClause();
        updClause.intColumn("A_JYOTAISBT_FLG").setValue(JyotaiSbtFlgConstants.FIN);
        updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        updClause.stringColumn("A_REC_UPDATE_ID").setValue(userId);

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createUpdHintComment(PG_NAME));

        WhereClause where = new WhereClause();
        where.intColumn("A_YOUKYU_SBT").equal(YoukyuSbtConstants.REMOTE_TEST);
        where.longColumn("A_ENSKN_ID").equal(ensknId);

        int updCnt = SimpleSQLExecuter.update(conn, "E_REQUEST", updClause, where, hint, false);

        if (MHH.isDebug()) {
            MHH.debug("要求管理更新件数 : " + updCnt);
        }

        return updCnt;
    }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }

}

/*
 * $Log: RemoteTestStopAcceptBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
