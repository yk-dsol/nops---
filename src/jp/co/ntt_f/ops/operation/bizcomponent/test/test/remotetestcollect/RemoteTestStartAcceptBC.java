package jp.co.ntt_f.ops.operation.bizcomponent.test.test.remotetestcollect;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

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
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.HWebFlgConstants;
import jp.co.ntt_f.ops.common.constants.PathFlgConstants;
import jp.co.ntt_f.ops.common.constants.SknJisCdConstants;
import jp.co.ntt_f.ops.common.constants.SotiIfCdConstants;
import jp.co.ntt_f.ops.common.constants.UsKbnConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.common.util.db.MediationServerResolver;
import jp.co.ntt_f.ops.message.eis.common.items.ShoriNo;
import jp.co.ntt_f.ops.message.eis.node.RemoteTestCollectStartReqBO;
import jp.co.ntt_f.ops.message.eis.node.items.EnsknId;
import jp.co.ntt_f.ops.message.eis.node.items.SotiId;
import jp.co.ntt_f.ops.message.eis.node.items.XferId;
import jp.co.ntt_f.ops.message.eis.node.items.XferuaNo;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.AbstractEquipStatManageBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.EquipStatManageDistrbBC;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.RemoteTestManageIdExpenReplyBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.RemoteTestManageIdExpenReqBO;
import jp.co.ntt_f.ops.operation.soap.remotetestcollect.ReqRemoteTestStart;
import jp.co.ntt_f.ops.operation.soap.remotetestcollect.ResRemoteTestStart;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;

/**
 * <p>[概 要] 遠隔試験開始受付処理を実行するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/6/26 CWK2-0248 PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/6/26 野崎 啓史 CWK2-0248 PT2 故障対応
 */
public final class RemoteTestStartAcceptBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemoteTestStartAcceptBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名(処理名)です。
     */
    private static final String FUNCTION_NAME = RemoteTestCollectConstants.FUNCTION_NAME_START;

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "RemoteTestStartAcceptBC";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(RemoteTestStartAcceptBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RemoteTestStartAcceptBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public RemoteTestStartAcceptBC(BusinessComponentContext context) {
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
     * <p>[概 要] 遠隔試験開始受付処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        try {

            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // 遠隔試験開始要求電文を取得
            ReqRemoteTestStart reqMsg = (ReqRemoteTestStart)context.get(ISoapMessage.REQUEST_MESSAGE_KEY);
            // 遠隔試験開始応答電文を取得
            ResRemoteTestStart resMsg = (ResRemoteTestStart)context.get(ISoapMessage.RESPONSE_MESSAGE_KEY);

            // 激甚状態を取得
            if (RemoteTestCollectUtil.isChangeGekijin(conn, Integer.parseInt(reqMsg.getOpcSbtCd()))) {
                // 激甚切替／切戻中の場合
                // システム異常
                RemoteTestCollectLogUtil.writeErrorGekijin(FUNCTION_NAME, reqMsg.getUserId());
                resMsg.setStat(ResRemoteTestStart.STAT_ABORTED);
                throw new EscapeBusinessComponentException();
            }

            // 実行可否チェック
            if (!isExecutable(conn, reqMsg.getSotiId())) {
                // 対象装置なし
                resMsg.setStat(ResRemoteTestStart.STAT_NO_TARGET);
                return;
            }

            // 処理番号の存在チェック
            if (!checkShoriNo(conn, reqMsg)) {
                // 処理番号が存在しない
                resMsg.setStat(ResRemoteTestStart.STAT_NO_TEST_ITEM);
                return;
            }

            // 設備状態管理機能に遠隔試験管理ID払出を依頼
            RemoteTestManageIdExpenReplyBO replyBO = requestManageIdExpen(context, reqMsg);

            // 遠隔試験開始応答電文編集
            // ステータス設定
            if (replyBO.getProcResult() == RemoteTestManageIdExpenReplyBO.PROCRESULT_DI_UDGEN) {
                // 処理結果が「DI発生中」の場合
                resMsg.setStat(ResRemoteTestStart.STAT_DI);

            } else if (replyBO.getProcResult() == RemoteTestManageIdExpenReplyBO.PROCRESULT_OPE_STAT_INFO_GET) {
                // 処理結果が「運転状態情報採取中」の場合
                resMsg.setStat(ResRemoteTestStart.STAT_EXTRACTING);

            } else {
                // 上記以外は処理結果をそのまま設定
                resMsg.setStat(String.valueOf(replyBO.getProcResult()));
            }

            // 遠隔試験管理ID設定
            if (replyBO.getProcResult() != RemoteTestManageIdExpenReplyBO.PROCRESULT_INCORRECT) {
                // 処理結果が「監視装置ID不正」以外の場合
                resMsg.setEnsknId(formatEnsknId(replyBO.getEnsknId()));
            }

            if (replyBO.getProcResult() != RemoteTestManageIdExpenReplyBO.PROCRESULT_NORMAL) {
                // 処理結果が「正常」以外の場合
                // 処理終了
                return;
            }

            // センタ接続装置情報取得
            RemoteTestMonitorEquipInfoGetBO condBO = new RemoteTestMonitorEquipInfoGetBO();
            condBO.setSotiId(reqMsg.getSotiId());
            condBO.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
            CenterConnectEquipInfoGetDAO getDAO = new CenterConnectEquipInfoGetDAO(reqMsg.getUserId());
            RemoteTestMonitorEquipInfoGetBO equipBO = (RemoteTestMonitorEquipInfoGetBO)
                                                      ((List)getDAO.select(conn, condBO)).get(0);
            if (MHH.isDebug()) {
                MHH.debug("センタ接続装置情報：" + equipBO);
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
                    // 遠隔試験収集開始要求電文送信
                    RemoteTestCollectStartReqBO sendBO = createRemoteTestCollectStartReqBO
                                                         (reqMsg, replyBO.getEnsknId(), equipBO);
                    sendMessage(ipAddress, sendBO);

                } catch (ComwareEisConnectionException e) {
                    // 送信異常の場合
                    // 遠隔試験管理更新
                    UpdateClause updClause = new UpdateClause();
                    updClause.intColumn("A_SKNJIS_CD").setValue(SknJisCdConstants.TEST_ERROR);
                    updClause.stringColumn("A_ERROR_CD").setValue(ErrorCdConstants.SERVER_RES_NONE);
                    updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
                    updClause.stringColumn("A_REC_UPDATE_ID").setValue(reqMsg.getUserId());
                    WhereClause where = new WhereClause();
                    where.longColumn("A_ENSKN_ID").equal(replyBO.getEnsknId());
                    HintClause hint = new HintClause();
                    hint.setComment(DBUtil.createUpdHintComment(PG_NAME));
                    // CWK2-0248PT2 修正開始
                    // SimpleSQLExecuter.update(conn, "E_REMSIKEN", updClause, where, hint, true);
                    SimpleSQLExecuter.updateWait(conn, "E_REMSIKEN", updClause, where, hint);
                    // CWK2-0248PT2 修正終了

                    // 致命的エラーログ出力
                    RemoteTestCollectLogUtil.writeFatalLogComm(FUNCTION_NAME, reqMsg.getUserId(), e);

                    // 遠隔試験収集実行タイムアウト通知依頼
                    RemoteTestCollectUtil.reqRemoteTestCollectActTimeout
                            (conn, Integer.parseInt(reqMsg.getOpcSbtCd()), reqMsg.getUserId(), replyBO.getEnsknId());

                    // 遠隔試験開始応答電文編集
                    resMsg.setStat(ResRemoteTestStart.STAT_ABORTED);
                    // ロールバックは行わないため、例外はスローしない
                    return;
                }

            } else {
                // IPアドレスを取得できなかった場合
                // 遠隔試験管理更新
                UpdateClause updClause = new UpdateClause();
                updClause.intColumn("A_SKNJIS_CD").setValue(SknJisCdConstants.TEST_ERROR);
                updClause.stringColumn("A_ERROR_CD").setValue(ErrorCdConstants.MURE_COMM_ERROR);
                updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
                updClause.stringColumn("A_REC_UPDATE_ID").setValue(reqMsg.getUserId());
                WhereClause where = new WhereClause();
                where.longColumn("A_ENSKN_ID").equal(replyBO.getEnsknId());
                HintClause hint = new HintClause();
                hint.setComment(DBUtil.createUpdHintComment(PG_NAME));
                // CWK2-0248PT2 修正開始
                // SimpleSQLExecuter.update(conn, "E_REMSIKEN", updClause, where, hint, true);
                SimpleSQLExecuter.updateWait(conn, "E_REMSIKEN", updClause, where, hint);
                // CWK2-0248PT2 修正終了

                // 遠隔試験収集実行タイムアウト通知依頼
                RemoteTestCollectUtil.reqRemoteTestCollectActTimeout
                        (conn, Integer.parseInt(reqMsg.getOpcSbtCd()), reqMsg.getUserId(), replyBO.getEnsknId());

                // 遠隔試験開始応答電文編集
                resMsg.setStat(ResRemoteTestStart.STAT_ABORTED);
                // ロールバックは行わないため、例外はスローしない
                return;
            }

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);

        }
    }

    /**
     * <p>[概 要] 実行可否チェックを行います。</p>
     * <p>[詳 細] 指定された監視装置がSNMP装置以外であれば実行可能、SNMP装置であれば
     *            実行不可能と判定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param sotiId 監視装置ID
     * @return 実行可能な場合はtrue、不可能な場合はfalse
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private boolean isExecutable(DBConnection conn, String sotiId) throws SQLException {

        // 監視装置検索
        WhereClause where = new WhereClause();
        where.stringColumn("A_SOTI_ID").equal(sotiId);                      // 監視装置ID
        where.intColumn("A_GENYOU_FLG").equal(GenyouFlgConstants.FLAG_ON);  // 現用フラグ
        where.intColumn("A_SOTI_IF_CD").notEqual(SotiIfCdConstants.SNMP);   // 設備I/F種別
        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));
        int count = SimpleSQLExecuter.selectCount(conn, "E_SOTI", where, hint);

        return (count > 0);

    }

    /**
     * <p>[概 要] 処理番号の存在チェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param reqMsg 遠隔試験開始要求電文
     * @return 処理番号が存在する場合はtrue、存在しない場合はfalse
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private boolean checkShoriNo(DBConnection conn, ReqRemoteTestStart reqMsg) throws SQLException {

        TestItemCountBO condBO = new TestItemCountBO();
        condBO.setSotiId(reqMsg.getSotiId());
        condBO.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
        condBO.setUsKbn(new int[]{UsKbnConstants.REMOTE_TEST, UsKbnConstants.REMOTE_ALARM_TEST});
        condBO.setShoriNo(reqMsg.getShoriNo());
        int count = ((BigDecimal)((List)new TestItemCountDAO
                      (reqMsg.getUserId()).select(conn, condBO)).get(0)).intValue();

        return (count > 0);
    }

    /**
     * <p>[概 要] 設備状態管理機能へ遠隔試験管理ID払出を依頼します。</p>
     * <p>[詳 細] 設備状態管理機能へ遠隔試験管理ID払出要求電文を送信し、遠隔試験管理ID
     *            払出応答電文を受信します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @param reqMsg 遠隔試験開始要求電文
     * @return 遠隔試験管理ID払出応答電文
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    private RemoteTestManageIdExpenReplyBO requestManageIdExpen
                                (BusinessComponentContext context, ReqRemoteTestStart reqMsg)
                                throws BusinessComponentException, EscapeBusinessComponentException {

        // 遠隔試験管理ID払出要求電文
        RemoteTestManageIdExpenReqBO reqBO = new RemoteTestManageIdExpenReqBO();

        reqBO.setOpcSbtCd(Integer.parseInt(reqMsg.getOpcSbtCd()));
        reqBO.setUserId(reqMsg.getUserId());
        reqBO.setPersonalUserId(reqMsg.getUserId());
        reqBO.setPersonalUserName(reqMsg.getUserName());
        reqBO.setCompanyNm(reqMsg.getCompanyNm());
        reqBO.setBusyoNm(reqMsg.getBusyoNm());
        reqBO.setSenderIpAddress(reqMsg.getIpAddress());

        reqBO.setYoukyuSbt(YoukyuSbtConstants.REMOTE_TEST);
        reqBO.setProcSbt(AbstractEquipStatManageBO.PROCSBT_ENTRY);
        reqBO.setGamenId(reqMsg.getFrameId());
        reqBO.setSessionId(reqMsg.getSessionId());
        reqBO.setHwebFlg(HWebFlgConstants.FLAG_ON);
        reqBO.setShoriNo(reqMsg.getShoriNo());
        reqBO.setSotiId(reqMsg.getSotiId());
        if (MHH.isDebug()) {
            MHH.debug("遠隔試験管理ID払出要求電文：" + reqBO);
        }
        context.put(RemoteTestManageIdExpenReqBO.PARAM_KEY, reqBO);

        // 設備状態管理振分処理実行
        EquipStatManageDistrbBC bc = new EquipStatManageDistrbBC(context);
        bc.action();

        RemoteTestManageIdExpenReplyBO resBO = (RemoteTestManageIdExpenReplyBO)
                                                context.get(RemoteTestManageIdExpenReplyBO.PARAM_KEY);
        if (MHH.isDebug()) {
            MHH.debug("遠隔試験管理ID払出応答電文：" + resBO);
        }

        return resBO;

    }

    /**
     * <p>[概 要] 遠隔試験収集開始要求電文を作成して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMsg 遠隔試験開始要求電文
     * @param equipBO 遠隔試験監視装置情報
     * @param ensknId 遠隔試験管理ID
     * @return 遠隔試験収集開始要求電文
     */
    private RemoteTestCollectStartReqBO createRemoteTestCollectStartReqBO
            (ReqRemoteTestStart reqMsg, long ensknId, RemoteTestMonitorEquipInfoGetBO equipBO) {

        RemoteTestCollectStartReqBO reqBO = new RemoteTestCollectStartReqBO();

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
        reqBO.setSotiId(new SotiId(reqMsg.getSotiId()));
        // チャネル番号
        reqBO.setChNo(RemoteTestCollectUtil.newChNo(equipBO.getSerialChNo()));
        // 処理番号
        reqBO.setShoriNo(new ShoriNo(reqMsg.getShoriNo()));
        // 遠隔試験管理ID
        reqBO.setEnsknId(new EnsknId(ensknId));

        return reqBO;
    }

    /**
     * <p>[概 要] 遠隔試験開始応答電文の遠隔試験管理IDの形式にフォーマットします。</p>
     * <p>[詳 細] 指定された遠隔試験管理IDを16桁まで左に0埋めします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ensknId 遠隔試験管理ID
     * @return フォーマットした遠隔試験管理ID
     */
    private String formatEnsknId(long ensknId) {

        return StringUtil.leftPadding(String.valueOf(ensknId), "0", 16);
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
 * $Log: RemoteTestStartAcceptBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
