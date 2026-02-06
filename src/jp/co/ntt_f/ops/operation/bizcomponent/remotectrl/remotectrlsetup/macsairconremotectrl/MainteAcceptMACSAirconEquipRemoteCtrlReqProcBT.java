package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.rmi.IRmiMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.common.bizcomponent.rmi.RmiCommonHeaderCheckBC;
import jp.co.ntt_f.ops.common.constants.HWebFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.AbstractMACSAirconRemoteCtrlRequestMsgBO;
import jp.co.ntt_f.ops.operation.common.bizcomponent.util.SendJmsQueueBC;
import jp.co.ntt_f.ops.operation.common.bizcomponent.util.SendJmsQueueBO;
import jp.co.ntt_f.ops.operation.rmi.remotoctrl.ReqDoAirconEquipTemptSetupValChg;
import jp.co.ntt_f.ops.operation.rmi.remotoctrl.ResDoAirconEquipTemptSetupValChg;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 保守受付ＭＡＣＳ空調設備用温度設定値変更処理ビジネストランザクションクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/25 CWK2-0198PT 対応。
              2006/04/28 梅崎 聡 CWK2-0011 SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 * @author 2006/04/28 梅崎 聡 CWK2-0011 SP 故障対応
 */
public final class MainteAcceptMACSAirconEquipRemoteCtrlReqProcBT
        extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MainteAcceptMACSAirconEquipRemoteCtrlReqProcBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(MainteAcceptMACSAirconEquipRemoteCtrlReqProcBT.class);

    /**
     * 実行機能IDです。
     */
    private static final String FUNCTION_ID = "D0106";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＭＡＣＳ空調遠隔制御";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージＩＤです。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";

    /**
     * リトライポイントです。
     */
    private int retryPoint = 0;


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MainteAcceptMACSAirconEquipRemoteCtrlReqProcBT() {

        super();
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext ビジネスコンポネントコンテキスト
     */
    public MainteAcceptMACSAirconEquipRemoteCtrlReqProcBT(BusinessComponentContext componentContext) {

        super(componentContext);
    }


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] 保守受付ＭＡＣＳ空調設備用遠隔制御要求処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        // データソースコントローラ
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        DBConnection conn = null;
        // RMI要求電文
        ReqDoAirconEquipTemptSetupValChg req
                = (ReqDoAirconEquipTemptSetupValChg) context.get(IRmiMessage.REQUEST_MESSAGE_KEY);
        // RMI応答電文
        ResDoAirconEquipTemptSetupValChg reply
                = (ResDoAirconEquipTemptSetupValChg) context.get(IRmiMessage.RESPONSE_MESSAGE_KEY);

        if (MHH.isDebug()) {
            MHH.debug("保守受付ＭＡＣＳ空調設備用遠隔制御要求処理（開始）");
        }

        //CWK2-0011SP 修正開始
//      if (retryPoint == 0) {
        if (retryPoint <= 0) {
        //CWK2-0011SP 修正終了
            try {
                /*
                 * 保守支援電文チェック処理（共通パラメータ）
                 */
                IBusinessComponent bc = new RmiCommonHeaderCheckBC(context);
                bc.action();

                // ＤＢコネクション
                conn = dscProxy.getDBConnection(Integer.parseInt(req.getOpcSbtCd()));
                if (conn == null) {
                    // システム異常ログ
                    writeFatalLog(context);

                    // RMI応答電文
                    // ステータス（異常）
                    // エラー内容（システム異常）
                    reply.editAsFatalErrorMessage();

                    throw new EscapeBusinessComponentException();
                }
                context.put(DB_CONNECTION_KEY, conn);

                /*
                 * 保守支援電文チェック処理（個別パラメータ）
                 */
                MACSAirconMainteSupportMsgConfirmProcBC macsAirconMainteSupportMsgConfirmProcBC
                        = new MACSAirconMainteSupportMsgConfirmProcBC(context);
                macsAirconMainteSupportMsgConfirmProcBC.action();

                /*
                 * 装置区分取得処理
                 */
                // 要求パラメータ
                ReqMACSAirconEquipDivGetProcParamBO reqMACSAirconEquipDivGetProcParamBO
                        = new ReqMACSAirconEquipDivGetProcParamBO(req);
                context.put(ReqMACSAirconEquipDivGetProcParamBO.PARAM_KEY,
                        reqMACSAirconEquipDivGetProcParamBO);
                // 応答パラメータ
                ReplyMACSAirconEquipDivGetProcParamBO replyMACSAirconEquipDivGetProcParamBO
                        = new ReplyMACSAirconEquipDivGetProcParamBO();
                context.put(ReplyMACSAirconEquipDivGetProcParamBO.PARAM_KEY,
                        replyMACSAirconEquipDivGetProcParamBO);
                // コンポーネント実行
                doMACSAirconEquipDivGetProc(reqMACSAirconEquipDivGetProcParamBO,
                        replyMACSAirconEquipDivGetProcParamBO, context);

                /*
                 * 保守支援Ｗｅｂ接続項目取得処理
                 */
                // 要求パラメータ
                ReqMACSAirconMainteSupportWebConnectItemGetProcParamBO
                        reqMACSAirconMainteSupportWebConnectItemGetProcParamBO
                        = new ReqMACSAirconMainteSupportWebConnectItemGetProcParamBO(req);
                context.put(ReqMACSAirconMainteSupportWebConnectItemGetProcParamBO.PARAM_KEY,
                        reqMACSAirconMainteSupportWebConnectItemGetProcParamBO);
                // 応答パラメータ
                ReplyMACSAirconMainteSupportWebConnectItemGetProcParamBO
                        replyMACSAirconMainteSupportWebConnectItemGetProcParamBO
                        = new ReplyMACSAirconMainteSupportWebConnectItemGetProcParamBO();
                context.put(ReplyMACSAirconMainteSupportWebConnectItemGetProcParamBO.PARAM_KEY,
                        replyMACSAirconMainteSupportWebConnectItemGetProcParamBO);
                // コンポーネント実行
                doMACSAirconMainteSupportWebConnectItemGetProc(reqMACSAirconMainteSupportWebConnectItemGetProcParamBO,
                        replyMACSAirconMainteSupportWebConnectItemGetProcParamBO, context);

                /*
                 * ＭＡＣＳ空調設備状態チェック処理
                 */
                // 要求パラメータ
                ReqMACSAirconEquipStatConfirmParamBO reqMACSAirconEquipStatConfirmParamBO
                        = new ReqMACSAirconEquipStatConfirmParamBO(req);
                context.put(ReqMACSAirconEquipStatConfirmParamBO.PARAM_KEY,
                        reqMACSAirconEquipStatConfirmParamBO);
                // 応答パラメータ
                ReplyMACSAirconEquipStatConfirmParamBO replyMACSAirconEquipStatConfirmParamBO
                        = new ReplyMACSAirconEquipStatConfirmParamBO();
                context.put(ReplyMACSAirconEquipStatConfirmParamBO.PARAM_KEY,
                        replyMACSAirconEquipStatConfirmParamBO);
                // コンポーネント実行
                doMACSAirconEquipStatConfirm(reqMACSAirconEquipStatConfirmParamBO,
                        replyMACSAirconEquipStatConfirmParamBO, context);

                /*
                 * 設備状態取得要求処理
                 */
                // 要求パラメータ
                ReqMACSAirconEquipStatGetParamBO reqMACSAirconEquipStatGetParamBO
                        = new ReqMACSAirconEquipStatGetParamBO(req);
                context.put(ReqMACSAirconEquipStatGetParamBO.PARAM_KEY,
                        reqMACSAirconEquipStatGetParamBO);
                // 応答パラメータ
                ReplyMACSAirconEquipStatGetParamBO replyMACSAirconEquipStatGetParamBO
                        = new ReplyMACSAirconEquipStatGetParamBO();
                context.put(ReplyMACSAirconEquipStatGetParamBO.PARAM_KEY,
                        replyMACSAirconEquipStatGetParamBO);
                // 強制実行の場合は処理を行わない
                if (!ReqDoAirconEquipTemptSetupValChg.COMPULACTFLAG_COMPUL
                        .equals(req.getCompulActFlag())) {
                    // コンポーネント実行
                    doMACSAirconEquipStatGet(reqMACSAirconEquipStatGetParamBO,
                            replyMACSAirconEquipStatGetParamBO, context);
                    // 設備状態取得エラーの場合は応答電文を編集して処理を返す
                    if (replyMACSAirconEquipStatGetParamBO.getStatus().equals(
                            AbstractMACSAirconRemoteCtrlComponentReplyParamBO.STAT_ERROR)) {
                        // ステータス
                        reply.setStat(replyMACSAirconEquipStatGetParamBO.getStatus());
                        // エラー内容
                        reply.setErrorNaiyo(replyMACSAirconEquipStatGetParamBO.getErrorNaiyo());
                        // 要求管理ＩＤ
                        reply.setYoukyukId(null);
                        // 遠隔制御設定ＩＤ
                        reply.setSeigyosId(null);
                        throw new EscapeBusinessComponentException();
                    }
                }

                /*
                 * 遠隔制御開始処理
                 */
                // 要求パラメータ
                ReqMACSAirconRemoteCtrlStartParamBO reqMACSAirconRemoteCtrlStartParamBO
                        = new ReqMACSAirconRemoteCtrlStartParamBO(req);
                context.put(ReqMACSAirconRemoteCtrlStartParamBO.PARAM_KEY,
                        reqMACSAirconRemoteCtrlStartParamBO);
                // 応答パラメータ
                ReplyMACSAirconRemoteCtrlStartParamBO replyMACSAirconRemoteCtrlStartParamBO
                        = new ReplyMACSAirconRemoteCtrlStartParamBO();
                context.put(ReplyMACSAirconRemoteCtrlStartParamBO.PARAM_KEY,
                        replyMACSAirconRemoteCtrlStartParamBO);
                // コンポーネント実行
                doMACSAirconRemoteCtrlStart(reqMACSAirconRemoteCtrlStartParamBO,
                        replyMACSAirconRemoteCtrlStartParamBO, context);

                // コミット
                conn.commit();
            } catch (SQLException e) {
                if (conn != null) {
                    try {
                        conn.rollback();
                    } catch (SQLException es) {
                        throw new BusinessComponentException(es.getMessage(), es);
                    }
                }
                throw new BusinessComponentException(e.getMessage(), e);
            } catch (EscapeBusinessComponentException e) {
                if (conn != null) {
                    try {
                        conn.rollback();
                    } catch (SQLException es) {
                        throw new BusinessComponentException(es.getMessage(), es);
                    }
                }
                throw e;
            } catch (BusinessComponentException e) {
                if (conn != null) {
                    try {
                        conn.rollback();
                    } catch (SQLException es) {
                        throw new BusinessComponentException(es.getMessage(), es);
                    }
                }
                throw e;
            } finally {
                if (conn != null) {
                    try {
                        conn.close();
                    } catch (SQLException e) {
                        writeWarningLog(context, e);
                    }
                }
            }
        }

        if (!dbProblemRetryFlg) {
            //リトライポイント
            retryPoint = 1;
            //ビジネスコンポーネントコンテキスト退避
            businessComponentContextStock = (BusinessComponentContext) context.clone();
        }

        //CWK2-0011SP 修正開始
//      if (retryPoint == 1) {
        if (retryPoint <= 1) {
        //CWK2-0011SP 修正終了
            try {
                // ＤＢコネクション
                conn = dscProxy.getDBConnection(Integer.parseInt(req.getOpcSbtCd()));
                if (conn == null) {
                    // システム異常ログ
                    writeFatalLog(context);

                    // RMI応答電文
                    // ステータス（異常）
                    // エラー内容（システム異常）
                    reply.editAsFatalErrorMessage();

                    throw new EscapeBusinessComponentException();
                }
                context.put(DB_CONNECTION_KEY, conn);

                /*
                 * 温度設定値変更要求編集処理
                 */
                // 要求パラメータ
                ReqMACSAirconTemptSetupValChgReqEditParamBO
                        reqMACSAirconTemptSetupValChgReqEditParamBO
                        = new ReqMACSAirconTemptSetupValChgReqEditParamBO(req);
                context.put(ReqMACSAirconTemptSetupValChgReqEditParamBO.PARAM_KEY,
                        reqMACSAirconTemptSetupValChgReqEditParamBO);
                // 応答パラメータ
                ReplyMACSAirconTemptSetupValChgReqEditParamBO
                        replyMACSAirconTemptSetupValChgReqEditParamBO
                        = new ReplyMACSAirconTemptSetupValChgReqEditParamBO();
                context.put(ReplyMACSAirconTemptSetupValChgReqEditParamBO.PARAM_KEY,
                        replyMACSAirconTemptSetupValChgReqEditParamBO);
                // コンポーネント実行
                doMACSAirconTemptSetupValChgReqEdit(reqMACSAirconTemptSetupValChgReqEditParamBO,
                        replyMACSAirconTemptSetupValChgReqEditParamBO, context);

                /*
                 * 温度設定値変更要求処理
                 */
                // 要求パラメータ
                ReqMACSAirconTemptSetupValChgReqParamBO reqMACSAirconTemptSetupValChgReqParamBO
                        = new ReqMACSAirconTemptSetupValChgReqParamBO(req);
                context.put(ReqMACSAirconTemptSetupValChgReqParamBO.PARAM_KEY,
                        reqMACSAirconTemptSetupValChgReqParamBO);
                // 応答パラメータ
                ReplyMACSAirconTemptSetupValChgReqParamBO replyMACSAirconTemptSetupValChgReqParamBO
                        = new ReplyMACSAirconTemptSetupValChgReqParamBO();
                context.put(ReplyMACSAirconTemptSetupValChgReqParamBO.PARAM_KEY,
                        replyMACSAirconTemptSetupValChgReqParamBO);
                // コンポーネント実行
                doMACSAirconTemptSetupValChgReq(reqMACSAirconTemptSetupValChgReqParamBO,
                        replyMACSAirconTemptSetupValChgReqParamBO, context);

                // コミット
                conn.commit();

                if (MHH.isDebug()) {
                    MHH.debug("コミット終了");
                }

                // JMSキューへ送信処理実行
                SendJmsQueueBO msgBO = (SendJmsQueueBO) context.get(SendJmsQueueBO.PARAM_KEY);
                if (msgBO != null) {
                    IBusinessComponent sendBc = new SendJmsQueueBC(context);
                    sendBc.action();
                }

            } catch (SQLException e) {
                if (conn != null) {
                    try {
                        conn.rollback();
                    } catch (SQLException es) {
                        throw new BusinessComponentException(es.getMessage(), es);
                    }
                }
                throw new BusinessComponentException(e.getMessage(), e);
            } catch (EscapeBusinessComponentException e) {
                if (conn != null) {
                    try {
                        conn.rollback();
                    } catch (SQLException es) {
                        throw new BusinessComponentException(es.getMessage(), es);
                    }
                }
                throw e;
            } catch (BusinessComponentException e) {
                if (conn != null) {
                    try {
                        conn.rollback();
                    } catch (SQLException es) {
                        throw new BusinessComponentException(es.getMessage(), es);
                    }
                }
                throw e;
            } finally {
                if (conn != null) {
                    try {
                        conn.close();
                    } catch (SQLException e) {
                        writeWarningLog(context, e);
                    }
                }
            }
        }

        // 結果を設定
        setResult(reply, context);

        if (MHH.isDebug()) {
            MHH.debug("保守受付ＭＡＣＳ空調設備用遠隔制御要求処理（終了）");
        }
    }


    /**
     * <p>[概 要] 機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機能名
     */
    public String getFunctionName() {

        return FUNCTION_NAME;
    }


    /**
     * <p>[概 要] システム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    private void writeFatalLog(BusinessComponentContext context) {

        AbstractCsMessage requestBO
                = (AbstractCsMessage) context.get(IRmiMessage.REQUEST_MESSAGE_KEY);
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(requestBO.getUserId());
        logHelper.setMessageId(CONNECTION_TIMEOUT_ERROR);
        logHelper.writeLog();
    }


    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @param e 警告ログの出力原因となった例外
     */
    private void writeWarningLog(BusinessComponentContext context, Exception e) {

        AbstractCsMessage requestBO
                = (AbstractCsMessage) context.get(IRmiMessage.REQUEST_MESSAGE_KEY);
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(requestBO.getUserId());
        logHelper.setMessageId(RELEASE_ERROR);
        logHelper.setException(e);
        logHelper.writeLog();
    }


    /**
     * <p>[概 要] 装置区分取得処理を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqParamBO 装置区分取得処理（要求）パラメータ
     * @param replyParamBO 装置区分取得処理（応答）パラメータ
     * @param context ビジネスコンポネントコンテキスト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void doMACSAirconEquipDivGetProc(
            ReqMACSAirconEquipDivGetProcParamBO reqParamBO,
            ReplyMACSAirconEquipDivGetProcParamBO replyParamBO,
            BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        // RMI要求電文
        ReqDoAirconEquipTemptSetupValChg reqMsg
                = (ReqDoAirconEquipTemptSetupValChg) context.get(IRmiMessage.REQUEST_MESSAGE_KEY);
        // RMI応答電文
        ResDoAirconEquipTemptSetupValChg replyMsg
                = (ResDoAirconEquipTemptSetupValChg) context.get(IRmiMessage.RESPONSE_MESSAGE_KEY);

        try {
            // 要求パラメータ
            // 送信元機能ID
            reqParamBO.setSenderFunctionId(FUNCTION_ID);
            // 送信元機能名
            reqParamBO.setSenderFunctionName(FUNCTION_NAME);
            // 監視装置ID
            reqParamBO.setSotiId(reqMsg.getSotiId());

            // コンポーネント
            MACSAirconEquipDivGetProcBC comp
                    = new MACSAirconEquipDivGetProcBC(context);
            comp.action();
        } catch (EscapeBusinessComponentException e) {
            // 業務ロジック実行に失敗した場合
            // ステータス（異常）
            // エラー内容（システム異常）
            replyMsg.editAsFatalErrorMessage();

            throw e;
        }
    }


    /**
     * <p>[概 要] 保守支援Ｗｅｂ接続項目取得処理を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqParamBO 保守支援Ｗｅｂ接続項目取得処理（要求）パラメータ
     * @param replyParamBO 保守支援Ｗｅｂ接続項目取得処理（応答）パラメータ
     * @param context ビジネスコンポネントコンテキスト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void doMACSAirconMainteSupportWebConnectItemGetProc(
            ReqMACSAirconMainteSupportWebConnectItemGetProcParamBO reqParamBO,
            ReplyMACSAirconMainteSupportWebConnectItemGetProcParamBO replyParamBO,
            BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        // RMI要求電文
        ReqDoAirconEquipTemptSetupValChg reqMsg
                = (ReqDoAirconEquipTemptSetupValChg) context.get(IRmiMessage.REQUEST_MESSAGE_KEY);
        // RMI応答電文
        ResDoAirconEquipTemptSetupValChg replyMsg
                = (ResDoAirconEquipTemptSetupValChg) context.get(IRmiMessage.RESPONSE_MESSAGE_KEY);

        try {
            // 要求パラメータ
            // 送信元機能ID
            reqParamBO.setSenderFunctionId(FUNCTION_ID);
            // 送信元機能名
            reqParamBO.setSenderFunctionName(FUNCTION_NAME);
            // 監視装置ID
            reqParamBO.setSotiId(reqMsg.getSotiId());
            // 要求管理ID（未設定）
            reqParamBO.setYoukyukId(NullValueConstants.LONG_NULL);
            // 温度情報グループID（未設定）
            reqParamBO.setOndgId(NullValueConstants.LONG_NULL);
            // 起動元区分（ＭＡＣＳ空調設備用温度設定値変更要求）
            reqParamBO.setStartKbn(AbstractMACSAirconRemoteCtrlRequestMsgBO.STARTKBN_AIRCONEQUIPTEMPTSETUPVALCHG);

            // コンポーネント
            MACSAirconMainteSupportWebConnectItemGetProcBC comp
                    = new MACSAirconMainteSupportWebConnectItemGetProcBC(context);
            comp.action();
        } catch (EscapeBusinessComponentException e) {
            // 業務ロジック実行に失敗した場合
            // ステータス（異常）
            // エラー内容（システム異常）
            replyMsg.editAsFatalErrorMessage();

            throw e;
        }
    }


    /**
     * <p>[概 要] 設備状態取得要求処理を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqParamBO 設備状態取得要求処理（要求）パラメータ
     * @param replyParamBO 設備状態取得要求処理（応答）パラメータ
     * @param context ビジネスコンポネントコンテキスト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void doMACSAirconEquipStatGet(
            ReqMACSAirconEquipStatGetParamBO reqParamBO,
            ReplyMACSAirconEquipStatGetParamBO replyParamBO,
            BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        // 保守支援Ｗｅｂ接続項目取得パラメータ
        ReplyMACSAirconMainteSupportWebConnectItemGetProcParamBO webConnectItemBO
                = (ReplyMACSAirconMainteSupportWebConnectItemGetProcParamBO)
                context.get(ReplyMACSAirconMainteSupportWebConnectItemGetProcParamBO.PARAM_KEY);
        // 装置区分取得パラメータ
        ReplyMACSAirconEquipDivGetProcParamBO equipDivBO
                = (ReplyMACSAirconEquipDivGetProcParamBO)
                context.get(ReplyMACSAirconEquipDivGetProcParamBO.PARAM_KEY);

        // 要求パラメータ
        // 送信元機能ID
        reqParamBO.setSenderFunctionId(FUNCTION_ID);
        // 送信元機能名
        reqParamBO.setSenderFunctionName(FUNCTION_NAME);
        // 要求管理ID
        reqParamBO.setYoukyukId(webConnectItemBO.getYoukyukId());
        // 遠隔制御設定ID
        reqParamBO.setEnkseId(webConnectItemBO.getEnkseId());
        // 装置区分CD
        reqParamBO.setSotikbnCd(equipDivBO.getSotikbnCd());
        // 監視装置ID
        reqParamBO.setSotiId(webConnectItemBO.getSotiId());
        // 保守Web識別フラグ（保守支援Ｗｅｂ）
        reqParamBO.setHwebFlg(HWebFlgConstants.FLAG_ON);

        // コンポーネント
        MACSAirconEquipStatGetBC comp
                = new MACSAirconEquipStatGetBC(context);
        comp.action();
    }


    /**
     * <p>[概 要] ＭＡＣＳ空調設備状態チェック処理を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqParamBO ＭＡＣＳ空調設備状態チェック処理（要求）パラメータ
     * @param replyParamBO ＭＡＣＳ空調設備状態チェック処理（応答）パラメータ
     * @param context ビジネスコンポネントコンテキスト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void doMACSAirconEquipStatConfirm(
            ReqMACSAirconEquipStatConfirmParamBO reqParamBO,
            ReplyMACSAirconEquipStatConfirmParamBO replyParamBO,
            BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        // RMI要求電文
        ReqDoAirconEquipTemptSetupValChg reqMsg
                = (ReqDoAirconEquipTemptSetupValChg) context.get(IRmiMessage.REQUEST_MESSAGE_KEY);
        // RMI応答電文
        ResDoAirconEquipTemptSetupValChg replyMsg
                = (ResDoAirconEquipTemptSetupValChg) context.get(IRmiMessage.RESPONSE_MESSAGE_KEY);

        try {
            // 保守支援Ｗｅｂ接続項目取得パラメータ
            ReplyMACSAirconMainteSupportWebConnectItemGetProcParamBO webConnectItemBO
                    = (ReplyMACSAirconMainteSupportWebConnectItemGetProcParamBO)
                    context.get(ReplyMACSAirconMainteSupportWebConnectItemGetProcParamBO.PARAM_KEY);

            // 要求パラメータ
            // 送信元機能ID
            reqParamBO.setSenderFunctionId(FUNCTION_ID);
            // 送信元機能名
            reqParamBO.setSenderFunctionName(FUNCTION_NAME);
            // 監視装置ID
            reqParamBO.setSotiId(reqMsg.getSotiId());
            // 遠隔制御設定ID
            reqParamBO.setEnkseId(webConnectItemBO.getEnkseId());
            // 保守Web識別フラグ（保守支援Ｗｅｂ）
            reqParamBO.setHwebFlg(HWebFlgConstants.FLAG_ON);

            // コンポーネント
            MACSAirconEquipStatConfirmBC comp
                    = new MACSAirconEquipStatConfirmBC(context);
            comp.action();
        } catch (EscapeBusinessComponentException e) {
            // 業務ロジック実行に失敗した場合
            // ステータス（異常）
            // エラー内容（システム異常）
            replyMsg.editAsFatalErrorMessage();

            throw e;
        }
    }


    /**
     * <p>[概 要] 遠隔制御開始処理を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqParamBO 遠隔制御開始処理パラメータ（要求）
     * @param replyParamBO 遠隔制御開始処理パラメータ（応答）
     * @param context ビジネスコンポネントコンテキスト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void doMACSAirconRemoteCtrlStart(
            ReqMACSAirconRemoteCtrlStartParamBO reqParamBO,
            ReplyMACSAirconRemoteCtrlStartParamBO replyParamBO,
            BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        // RMI要求電文
        ReqDoAirconEquipTemptSetupValChg reqMsg
                = (ReqDoAirconEquipTemptSetupValChg) context.get(IRmiMessage.REQUEST_MESSAGE_KEY);
        // RMI応答電文
        ResDoAirconEquipTemptSetupValChg replyMsg
                = (ResDoAirconEquipTemptSetupValChg) context.get(IRmiMessage.RESPONSE_MESSAGE_KEY);

        try {
            // 保守支援Ｗｅｂ接続項目取得パラメータ
            ReplyMACSAirconMainteSupportWebConnectItemGetProcParamBO webConnectItemBO
                    = (ReplyMACSAirconMainteSupportWebConnectItemGetProcParamBO)
                    context.get(ReplyMACSAirconMainteSupportWebConnectItemGetProcParamBO.PARAM_KEY);

            // 要求パラメータ
            // 送信元機能ID
            reqParamBO.setSenderFunctionId(FUNCTION_ID);
            // 送信元機能名
            reqParamBO.setSenderFunctionName(FUNCTION_NAME);
            // 制御用ユーザID
            reqParamBO.setCtrlUserId(reqMsg.getUserId());
            // 制御用担当者名
            reqParamBO.setCtrlTantouNm(reqMsg.getUserName());
            // 制御用会社名称
            reqParamBO.setCtrlKaiNm(reqMsg.getCompanyNm());
            // 制御用部署名称
            reqParamBO.setCtrlBunmNm(reqMsg.getBusyoNm());
            // 保守Web識別フラグ（保守支援Ｗｅｂ）
            reqParamBO.setHwebFlg(HWebFlgConstants.FLAG_ON);
            // 起動元区分（保守支援開始以外）
            reqParamBO.setStartKbn(AbstractMACSAirconRemoteCtrlRequestMsgBO.STARTKBN_NOTMAINTESUPPORTSTART);
            // 監視装置ID
            reqParamBO.setSotiId(reqMsg.getSotiId());
            // 端末種別名称（未設定）
            reqParamBO.setTermSbtNm(null);
            // 要求管理ID
            reqParamBO.setYoukyukId(webConnectItemBO.getYoukyukId());

            // コンポーネント
            MACSAirconRemoteCtrlStartBC comp
                    = new MACSAirconRemoteCtrlStartBC(context);
            comp.action();
        } catch (EscapeBusinessComponentException e) {
            // 業務ロジック実行に失敗した場合
            // ステータス（異常）
            // エラー内容（システム異常）
            replyMsg.editAsFatalErrorMessage();

            throw e;
        }
    }


    /**
     * <p>[概 要] 温度設定値変更要求補完処理を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqParamBO 温度設定値変更要求補完処理（要求）パラメータ
     * @param replyParamBO 温度設定値変更要求補完処理（応答）パラメータ
     * @param context ビジネスコンポネントコンテキスト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void doMACSAirconTemptSetupValChgReqEdit(
            ReqMACSAirconTemptSetupValChgReqEditParamBO reqParamBO,
            ReplyMACSAirconTemptSetupValChgReqEditParamBO replyParamBO,
            BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        // RMI要求電文
        ReqDoAirconEquipTemptSetupValChg reqMsg
                = (ReqDoAirconEquipTemptSetupValChg) context.get(IRmiMessage.REQUEST_MESSAGE_KEY);
        // RMI応答電文
        ResDoAirconEquipTemptSetupValChg replyMsg
                = (ResDoAirconEquipTemptSetupValChg) context.get(IRmiMessage.RESPONSE_MESSAGE_KEY);

        try {
            // 保守支援Ｗｅｂ接続項目取得パラメータ
            ReplyMACSAirconMainteSupportWebConnectItemGetProcParamBO webConnectItemBO
                    = (ReplyMACSAirconMainteSupportWebConnectItemGetProcParamBO)
                    context.get(ReplyMACSAirconMainteSupportWebConnectItemGetProcParamBO.PARAM_KEY);

            // 要求パラメータ
            // 送信元機能ID
            reqParamBO.setSenderFunctionId(FUNCTION_ID);
            // 送信元機能名
            reqParamBO.setSenderFunctionName(FUNCTION_NAME);
            // 温度情報グループID
            reqParamBO.setOndgId(webConnectItemBO.getOndgId());
            // 装置ID
            reqParamBO.setSotiId(webConnectItemBO.getSotiId());
            // 繰り返し数
            reqParamBO.setRoopCount(reqMsg.getRoopCount());
            // ゾーン番号
            reqParamBO.setZoneNo(reqMsg.getZoneNo());
            // ユニット番号
            reqParamBO.setUnitNo(reqMsg.getUnitNo());
            // 温度設定値
            reqParamBO.setOndoSet(reqMsg.getOndoSet());

            // コンポーネント
            MACSAirconTemptSetupValChgReqEditBC comp
                    = new MACSAirconTemptSetupValChgReqEditBC(context);
            comp.action();
        } catch (EscapeBusinessComponentException e) {
            // 業務ロジック実行に失敗した場合
            // ステータス（異常）
            // エラー内容（システム異常）
            replyMsg.editAsFatalErrorMessage();

            throw e;
        }
    }


    /**
     * <p>[概 要] 温度設定値変更要求処理を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqParamBO 温度設定値変更要求処理（要求）パラメータ
     * @param replyParamBO 温度設定値変更要求処理（応答）パラメータ
     * @param context ビジネスコンポネントコンテキスト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void doMACSAirconTemptSetupValChgReq(
            ReqMACSAirconTemptSetupValChgReqParamBO reqParamBO,
            ReplyMACSAirconTemptSetupValChgReqParamBO replyParamBO,
            BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        // RMI要求電文
        ReqDoAirconEquipTemptSetupValChg reqMsg
                = (ReqDoAirconEquipTemptSetupValChg) context.get(IRmiMessage.REQUEST_MESSAGE_KEY);
        // RMI応答電文
        ResDoAirconEquipTemptSetupValChg replyMsg
                = (ResDoAirconEquipTemptSetupValChg) context.get(IRmiMessage.RESPONSE_MESSAGE_KEY);

        try {
            // 装置区分取得パラメータ
            ReplyMACSAirconEquipDivGetProcParamBO equipDivBO
                    = (ReplyMACSAirconEquipDivGetProcParamBO)
                    context.get(ReplyMACSAirconEquipDivGetProcParamBO.PARAM_KEY);
            // 遠隔制御開始処理パラメータ
            ReplyMACSAirconRemoteCtrlStartParamBO remoteCtrlStartBO
                    = (ReplyMACSAirconRemoteCtrlStartParamBO)
                    context.get(ReplyMACSAirconRemoteCtrlStartParamBO.PARAM_KEY);
            // 温度設定値変更要求編集処理パラメータ
            ReplyMACSAirconTemptSetupValChgReqEditParamBO temptSetupValChgReqEditBO
                    = (ReplyMACSAirconTemptSetupValChgReqEditParamBO)
                    context.get(ReplyMACSAirconTemptSetupValChgReqEditParamBO.PARAM_KEY);

            // 要求パラメータ
            // 送信元機能ID
            reqParamBO.setSenderFunctionId(FUNCTION_ID);
            // 送信元機能名
            reqParamBO.setSenderFunctionName(FUNCTION_NAME);
            // 要求管理ID
            reqParamBO.setYoukyukId(remoteCtrlStartBO.getYoukyukId());
            // 監視装置ID
            reqParamBO.setSotiId(reqMsg.getSotiId());
            // 装置区分CD
            reqParamBO.setSotikbnCd(equipDivBO.getSotikbnCd());
            // 保守Web識別フラグ（保守支援Ｗｅｂ）
            reqParamBO.setHwebFlg(HWebFlgConstants.FLAG_ON);
            // デバイス識別フラグ
            reqParamBO.setDivSbtFlag(reqMsg.getDivSbtFlag());
            // 温度設定値情報繰り返し数
            reqParamBO.setTemptSetupValInfoNum(temptSetupValChgReqEditBO.getTemptSetupValInfoNum());
            // 温度設定値情報
            reqParamBO.setTemptSetupValGroup(temptSetupValChgReqEditBO.getTemptSetupValGroup());

            // コンポーネント
            MACSAirconTemptSetupValChgReqBC comp
                    = new MACSAirconTemptSetupValChgReqBC(context);
            comp.action();
        } catch (EscapeBusinessComponentException e) {
            // 業務ロジック実行に失敗した場合
            // ステータス（異常）
            // エラー内容（システム異常）
            replyMsg.editAsFatalErrorMessage();

            throw e;
        }
    }

    /**
     * <p>[概 要] 結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param replyMsg RMI応答電文
     * @param context コンテキスト
     */
    private void setResult(ResDoAirconEquipTemptSetupValChg replyMsg,
            BusinessComponentContext context) {

        // 装置区分取得処理（応答）パラメータ
        ReplyMACSAirconEquipDivGetProcParamBO equipDivParamBO
                = (ReplyMACSAirconEquipDivGetProcParamBO)
                context.get(ReplyMACSAirconEquipDivGetProcParamBO.PARAM_KEY);
        // 保守支援Ｗｅｂ接続項目取得処理（応答）パラメータ
        ReplyMACSAirconMainteSupportWebConnectItemGetProcParamBO webConnectItemBO
                = (ReplyMACSAirconMainteSupportWebConnectItemGetProcParamBO)
                context.get(ReplyMACSAirconMainteSupportWebConnectItemGetProcParamBO.PARAM_KEY);
        // 設備状態取得要求処理（応答）パラメータ
        ReplyMACSAirconEquipStatGetParamBO equipStatGetBO
                = (ReplyMACSAirconEquipStatGetParamBO)
                context.get(ReplyMACSAirconEquipStatGetParamBO.PARAM_KEY);
        // ＭＡＣＳ空調設備状態チェック処理（応答）パラメータ
        ReplyMACSAirconEquipStatConfirmParamBO equipStatConfirmBO
                = (ReplyMACSAirconEquipStatConfirmParamBO)
                context.get(ReplyMACSAirconEquipStatConfirmParamBO.PARAM_KEY);
        // 遠隔制御開始処理（応答）パラメータ
        ReplyMACSAirconRemoteCtrlStartParamBO remoteCtrlStartBO
                = (ReplyMACSAirconRemoteCtrlStartParamBO)
                context.get(ReplyMACSAirconRemoteCtrlStartParamBO.PARAM_KEY);
        //温度設定値変更要求処理（応答）
        ReplyMACSAirconTemptSetupValChgReqParamBO temptSetupValChgBO
                = (ReplyMACSAirconTemptSetupValChgReqParamBO)
                context.get(ReplyMACSAirconTemptSetupValChgReqParamBO.PARAM_KEY);

        // ステータス（正常）
        replyMsg.setStat(ResDoAirconEquipTemptSetupValChg.STAT_SUCCESS);
        // エラー内容
        // 装置区分取得処理（応答）パラメータ
        setErrorNaiyo(replyMsg, equipDivParamBO);
        // 保守支援Ｗｅｂ接続項目取得処理（応答）パラメータ
        setErrorNaiyo(replyMsg, webConnectItemBO);
        // 設備状態取得要求処理（応答）パラメータ
        setErrorNaiyo(replyMsg, equipStatGetBO);
        // ＭＡＣＳ空調設備状態チェック処理（応答）パラメータ
        setErrorNaiyo(replyMsg, equipStatConfirmBO);
        // 遠隔制御開始処理（応答）パラメータ
        setErrorNaiyo(replyMsg, remoteCtrlStartBO);
        //温度設定値変更要求処理（応答）
        setErrorNaiyo(replyMsg, temptSetupValChgBO);
        if (replyMsg.getErrorNaiyo() == null) {
            // エラー内容（正常）
            replyMsg.setErrorNaiyo(ResDoAirconEquipTemptSetupValChg.ERRORNAIYO_SUCCESS);
        }

        // 要求管理ID
        if (remoteCtrlStartBO.getYoukyukId() != NullValueConstants.LONG_NULL) {
            replyMsg.setYoukyukId(StringUtil.leftPadding(
                Long.toString(remoteCtrlStartBO.getYoukyukId()), "0", 16));
        } else {
            replyMsg.setYoukyukId(null);
        }
        // 遠隔制御設定ID
        if (remoteCtrlStartBO.getEnkseId() != NullValueConstants.LONG_NULL) {
            replyMsg.setSeigyosId(StringUtil.leftPadding(
                Long.toString(remoteCtrlStartBO.getEnkseId()), "0", 16));
        } else {
            replyMsg.setSeigyosId(null);
        }
    }


    /**
     * <p>[概 要] クライアント応答電文にエラー内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param replyMsg RMI応答電文
     * @param replayParam コンポーネントパラメータ応答電文
     */
    private void setErrorNaiyo(ResDoAirconEquipTemptSetupValChg replyMsg,
            AbstractMACSAirconRemoteCtrlComponentReplyParamBO replayParam) {

        if (replayParam.getErrorNaiyo() != null
                && replayParam.getErrorNaiyo() != ResDoAirconEquipTemptSetupValChg.ERRORNAIYO_SUCCESS) {
            // エラー内容
            replyMsg.setErrorNaiyo(replayParam.getErrorNaiyo());
        }
    }
}
/*
 * $Log: MainteAcceptMACSAirconEquipRemoteCtrlReqProcBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
