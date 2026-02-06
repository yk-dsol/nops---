package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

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
import jp.co.ntt_f.ops.operation.rmi.remotoctrl.ReqDoAirconEquipRemoteCtrl;
import jp.co.ntt_f.ops.operation.rmi.remotoctrl.ResDoAirconEquipRemoteCtrl;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 保守受付ＭＡＣＳIV空調設備用遠隔制御要求処理ビジネストランザクションクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/28 梅崎 聡 CWK2-0011 SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 * @author 2006/04/28 梅崎 聡 CWK2-0011 SP 故障対応
 */
public final class MainteAcceptMACS4AirconEquipRemoteCtrlReqProcBT
        extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MainteAcceptMACS4AirconEquipRemoteCtrlReqProcBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(MainteAcceptMACS4AirconEquipRemoteCtrlReqProcBT.class);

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
    public MainteAcceptMACS4AirconEquipRemoteCtrlReqProcBT() {

        super();
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext ビジネスコンポネントコンテキスト
     */
    public MainteAcceptMACS4AirconEquipRemoteCtrlReqProcBT(BusinessComponentContext componentContext) {

        super(componentContext);
    }


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] 保守受付ＭＡＣＳIV空調設備用遠隔制御要求処理を実行します。</p>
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
        ReqDoAirconEquipRemoteCtrl req = (ReqDoAirconEquipRemoteCtrl) context.get(IRmiMessage.REQUEST_MESSAGE_KEY);
        // RMI応答電文
        ResDoAirconEquipRemoteCtrl reply = (ResDoAirconEquipRemoteCtrl) context.get(IRmiMessage.RESPONSE_MESSAGE_KEY);

        if (MHH.isDebug()) {
            MHH.debug("保守受付ＭＡＣＳIV空調設備用遠隔制御要求処理（開始）");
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
                doMACSAirconEquipDivGetProc(
                        reqMACSAirconEquipDivGetProcParamBO,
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
                doMACSAirconMainteSupportWebConnectItemGetProc(
                        reqMACSAirconMainteSupportWebConnectItemGetProcParamBO,
                        replyMACSAirconMainteSupportWebConnectItemGetProcParamBO, context);

                /*
                 * ＭＡＣＳ空調設備状態チェック処理
                 */
                // 要求パラメータ
                ReqMACSAirconEquipStatConfirmParamBO
                        reqMACSAirconEquipStatConfirmParamBO
                        = new ReqMACSAirconEquipStatConfirmParamBO(req);
                context.put(ReqMACSAirconEquipStatConfirmParamBO.PARAM_KEY,
                        reqMACSAirconEquipStatConfirmParamBO);
                // 応答パラメータ
                ReplyMACSAirconEquipStatConfirmParamBO
                        replyMACSAirconEquipStatConfirmParamBO
                        = new ReplyMACSAirconEquipStatConfirmParamBO();
                context.put(ReplyMACSAirconEquipStatConfirmParamBO.PARAM_KEY,
                        replyMACSAirconEquipStatConfirmParamBO);
                // コンポーネント実行
                doMACSAirconEquipStatConfirm(
                        reqMACSAirconEquipStatConfirmParamBO,
                        replyMACSAirconEquipStatConfirmParamBO, context);

                /*
                 * 設備状態取得要求処理
                 */
                // 要求パラメータ
                ReqMACSAirconEquipStatGetParamBO
                        reqMACSAirconEquipStatGetParamBO
                        = new ReqMACSAirconEquipStatGetParamBO(req);
                context.put(ReqMACSAirconEquipStatGetParamBO.PARAM_KEY,
                        reqMACSAirconEquipStatGetParamBO);
                // 応答パラメータ
                ReplyMACSAirconEquipStatGetParamBO
                        replyMACSAirconEquipStatGetParamBO
                        = new ReplyMACSAirconEquipStatGetParamBO();
                context.put(ReplyMACSAirconEquipStatGetParamBO.PARAM_KEY,
                        replyMACSAirconEquipStatGetParamBO);
                // 強制実行の場合は処理を行わない
                if (!ReqDoAirconEquipRemoteCtrl.COMPULACTFLAG_COMPUL
                        .equals(req.getCompulActFlag())) {
                    // コンポーネント実行
                    doMACSAirconEquipStatGet(
                            reqMACSAirconEquipStatGetParamBO,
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
                ReqMACSAirconRemoteCtrlStartParamBO
                        reqMACSAirconRemoteCtrlStartParamBO
                        = new ReqMACSAirconRemoteCtrlStartParamBO(req);
                context.put(ReqMACSAirconRemoteCtrlStartParamBO.PARAM_KEY,
                        reqMACSAirconRemoteCtrlStartParamBO);
                // 応答パラメータ
                ReplyMACSAirconRemoteCtrlStartParamBO
                        replyMACSAirconRemoteCtrlStartParamBO
                        = new ReplyMACSAirconRemoteCtrlStartParamBO();
                context.put(ReplyMACSAirconRemoteCtrlStartParamBO.PARAM_KEY,
                        replyMACSAirconRemoteCtrlStartParamBO);
                // コンポーネント実行
                doMACSAirconRemoteCtrlStart(
                        reqMACSAirconRemoteCtrlStartParamBO,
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
                 * 空調運転状態変更要求処理
                 */
                // 要求パラメータ
                ReqMACSAirconOpeStatChgReqParamBO reqMACSAirconOpeStatChgReqParamBO
                        = new ReqMACSAirconOpeStatChgReqParamBO(req);
                context.put(ReqMACSAirconOpeStatChgReqParamBO.PARAM_KEY,
                        reqMACSAirconOpeStatChgReqParamBO);
                // 応答パラメータ
                ReplyMACSAirconOpeStatChgReqParamBO
                        replyMACSAirconOpeStatChgReqParamBO
                        = new ReplyMACSAirconOpeStatChgReqParamBO();
                context.put(ReplyMACSAirconOpeStatChgReqParamBO.PARAM_KEY,
                        replyMACSAirconOpeStatChgReqParamBO);
                // コンポーネント実行
                doMACSAirconOpeStatChgReq(
                        reqMACSAirconOpeStatChgReqParamBO,
                        replyMACSAirconOpeStatChgReqParamBO, context);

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
            MHH.debug("保守受付ＭＡＣＳIV空調設備用遠隔制御要求処理（終了）");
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
        ReqDoAirconEquipRemoteCtrl reqMsg
                = (ReqDoAirconEquipRemoteCtrl) context.get(IRmiMessage.REQUEST_MESSAGE_KEY);
        // RMI応答電文
        ResDoAirconEquipRemoteCtrl replyMsg
                = (ResDoAirconEquipRemoteCtrl) context.get(IRmiMessage.RESPONSE_MESSAGE_KEY);

        // 要求パラメータ
        // 送信元機能ID
        reqParamBO.setSenderFunctionId(FUNCTION_ID);
        // 送信元機能名
        reqParamBO.setSenderFunctionName(FUNCTION_NAME);
        // 監視装置ID
        reqParamBO.setSotiId(reqMsg.getSotiId());

        try {
            // コンポーネント
            MACSAirconEquipDivGetProcBC bc = new MACSAirconEquipDivGetProcBC(context);
            bc.action();
        } catch (EscapeBusinessComponentException e) {
            // ステータス
            replyMsg.setStat(replyParamBO.getStatus());
            // エラー内容
            replyMsg.setErrorNaiyo(replyParamBO.getErrorNaiyo());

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
        ReqDoAirconEquipRemoteCtrl reqMsg
                = (ReqDoAirconEquipRemoteCtrl) context.get(IRmiMessage.REQUEST_MESSAGE_KEY);
        // RMI応答電文
        ResDoAirconEquipRemoteCtrl replyMsg
                = (ResDoAirconEquipRemoteCtrl) context.get(IRmiMessage.RESPONSE_MESSAGE_KEY);

        // 要求パラメータ
        // 送信元機能ID
        reqParamBO.setSenderFunctionId(FUNCTION_ID);
        // 送信元機能名
        reqParamBO.setSenderFunctionName(FUNCTION_NAME);
        // 監視装置ID
        reqParamBO.setSotiId(reqMsg.getSotiId());
        // 要求管理ID（未設定）
        // 温度情報グループID（未設定）
        // 起動元区分（ＭＡＣＳIV空調設備用遠隔制御）
        reqParamBO.setStartKbn(AbstractMACSAirconRemoteCtrlRequestMsgBO.STARTKBN_AIRCONEQUIPREMOTECTRL);

        try {
            // コンポーネント
            MACSAirconMainteSupportWebConnectItemGetProcBC bc
                    = new MACSAirconMainteSupportWebConnectItemGetProcBC(context);
            bc.action();
        } catch (EscapeBusinessComponentException e) {
            // ステータス
            replyMsg.setStat(replyParamBO.getStatus());
            // エラー内容
            replyMsg.setErrorNaiyo(replyParamBO.getErrorNaiyo());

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

        // 保守支援Ｗｅｂ接続項目取得処理（応答）パラメータ
        ReplyMACSAirconMainteSupportWebConnectItemGetProcParamBO webConnectItemBO
                = (ReplyMACSAirconMainteSupportWebConnectItemGetProcParamBO)
                context.get(ReplyMACSAirconMainteSupportWebConnectItemGetProcParamBO.PARAM_KEY);
        // 装置区分取得処理（応答）パラメータ
        ReplyMACSAirconEquipDivGetProcParamBO equipDivParamBO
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
        reqParamBO.setSotikbnCd(equipDivParamBO.getSotikbnCd());
        //  監視装置ID
        reqParamBO.setSotiId(webConnectItemBO.getSotiId());
        // 保守Web識別フラグ（保守支援Ｗｅｂ）
        reqParamBO.setHwebFlg(HWebFlgConstants.FLAG_ON);

        // コンポーネント
        MACSAirconEquipStatGetBC bc = new MACSAirconEquipStatGetBC(context);
        bc.action();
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

        // RMI応答電文
        ResDoAirconEquipRemoteCtrl replyMsg
                = (ResDoAirconEquipRemoteCtrl) context.get(IRmiMessage.RESPONSE_MESSAGE_KEY);
        // 保守支援Ｗｅｂ接続項目取得処理（応答）パラメータ
        ReplyMACSAirconMainteSupportWebConnectItemGetProcParamBO webConnectItemBO
                = (ReplyMACSAirconMainteSupportWebConnectItemGetProcParamBO)
                context.get(ReplyMACSAirconMainteSupportWebConnectItemGetProcParamBO.PARAM_KEY);

        // 要求パラメータ
        // 送信元機能ID
        reqParamBO.setSenderFunctionId(FUNCTION_ID);
        // 送信元機能名
        reqParamBO.setSenderFunctionName(FUNCTION_NAME);
        // 監視装置ID
        reqParamBO.setSotiId(webConnectItemBO.getSotiId());
        // 遠隔制御設定ID
        reqParamBO.setEnkseId(webConnectItemBO.getEnkseId());
        // 保守Web識別フラグ（保守支援Ｗｅｂ）
        reqParamBO.setHwebFlg(HWebFlgConstants.FLAG_ON);

        try {
            // コンポーネント
            MACSAirconEquipStatConfirmBC bc = new MACSAirconEquipStatConfirmBC(context);
            bc.action();
        } catch (EscapeBusinessComponentException e) {
            // RMI応答電文
            // ステータス
            replyMsg.setStat(replyParamBO.getStatus());
            // エラー内容
            replyMsg.setErrorNaiyo(replyParamBO.getErrorNaiyo());
            throw e;
        }
    }


    /**
     * <p>[概 要] 遠隔制御開始処理を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqParamBO 遠隔制御開始処理（要求）パラメータ
     * @param replyParamBO 遠隔制御開始処理（応答）パラメータ
     * @param context ビジネスコンポネントコンテキスト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void doMACSAirconRemoteCtrlStart(ReqMACSAirconRemoteCtrlStartParamBO reqParamBO,
            ReplyMACSAirconRemoteCtrlStartParamBO replyParamBO,
            BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        // RMI要求電文
        ReqDoAirconEquipRemoteCtrl reqMsg
                = (ReqDoAirconEquipRemoteCtrl) context.get(IRmiMessage.REQUEST_MESSAGE_KEY);
        // RMI応答電文
        ResDoAirconEquipRemoteCtrl replyMsg
                = (ResDoAirconEquipRemoteCtrl) context.get(IRmiMessage.RESPONSE_MESSAGE_KEY);
        // 保守支援Ｗｅｂ接続項目取得処理（応答）パラメータ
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
        // 要求管理ID
        reqParamBO.setYoukyukId(webConnectItemBO.getYoukyukId());

        try {
            // コンポーネント
            MACSAirconRemoteCtrlStartBC bc = new MACSAirconRemoteCtrlStartBC(context);
            bc.action();
        } catch (EscapeBusinessComponentException e) {
            // RMI応答電文
            // ステータス
            replyMsg.setStat(replyParamBO.getStatus());
            // エラー内容
            replyMsg.setErrorNaiyo(replyParamBO.getErrorNaiyo());

            throw e;
        }
    }


    /**
     * <p>[概 要] 空調運転状態変更要求処理を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqParamBO 空調運転状態変更要求処理（要求）パラメータ
     * @param replyParamBO 空調運転状態変更要求処理（応答）パラメータ
     * @param context ビジネスコンポネントコンテキスト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void doMACSAirconOpeStatChgReq(ReqMACSAirconOpeStatChgReqParamBO reqParamBO,
            ReplyMACSAirconOpeStatChgReqParamBO replyParamBO,
            BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        // RMI要求電文
        ReqDoAirconEquipRemoteCtrl reqMsg
                = (ReqDoAirconEquipRemoteCtrl) context.get(IRmiMessage.REQUEST_MESSAGE_KEY);
        // RMI応答電文
        ResDoAirconEquipRemoteCtrl replyMsg
                = (ResDoAirconEquipRemoteCtrl) context.get(IRmiMessage.RESPONSE_MESSAGE_KEY);
        // 装置区分取得処理（応答）パラメータ
        ReplyMACSAirconEquipDivGetProcParamBO equipDivParamBO
                = (ReplyMACSAirconEquipDivGetProcParamBO)
                context.get(ReplyMACSAirconEquipDivGetProcParamBO.PARAM_KEY);
        // 保守支援Ｗｅｂ接続項目取得処理（応答）パラメータ
        ReplyMACSAirconMainteSupportWebConnectItemGetProcParamBO webConnectItemBO
                = (ReplyMACSAirconMainteSupportWebConnectItemGetProcParamBO)
                context.get(ReplyMACSAirconMainteSupportWebConnectItemGetProcParamBO.PARAM_KEY);
        // 遠隔制御開始処理（応答）パラメータ
        ReplyMACSAirconRemoteCtrlStartParamBO remoteCtrlStartBO
                = (ReplyMACSAirconRemoteCtrlStartParamBO)
                context.get(ReplyMACSAirconRemoteCtrlStartParamBO.PARAM_KEY);

        // 要求パラメータ
        // 送信元機能ID
        reqParamBO.setSenderFunctionId(FUNCTION_ID);
        // 送信元機能名
        reqParamBO.setSenderFunctionName(FUNCTION_NAME);
        // 要求管理ID
        reqParamBO.setYoukyukId(remoteCtrlStartBO.getYoukyukId());
        // 監視装置ID
        reqParamBO.setSotiId(webConnectItemBO.getSotiId());
        // 装置区分CD
        reqParamBO.setSotikbnCd(equipDivParamBO.getSotikbnCd());
        // 保守Web識別フラグ（保守支援Ｗｅｂ）
        reqParamBO.setHwebFlg(HWebFlgConstants.FLAG_ON);
        // デバイス識別フラグ
        reqParamBO.setDivSbtFlag(reqMsg.getDivSbtFlag());
        // 運転状態制御情報繰り返し数
        reqParamBO.setOpeStatCtrlGroupNum(Integer.parseInt(reqMsg.getRoopCount()));
        // 運転状態制御情報
        reqParamBO.setOpeStatCtrlGroup(getOpeStatCtrlGroup(reqMsg));

        try {
            // コンポーネント
            MACSAirconOpeStatChgReqBC macsAirconOpeStatChgReqBC
                    = new MACSAirconOpeStatChgReqBC(context);
            macsAirconOpeStatChgReqBC.action();
        } catch (EscapeBusinessComponentException e) {
            // RMI応答電文
            // ステータス
            replyMsg.setStat(replyParamBO.getStatus());
            // エラー内容
            replyMsg.setErrorNaiyo(replyParamBO.getErrorNaiyo());

            throw e;
        }
    }


    /**
     * <p>[概 要] 運転状態制御情報繰り返しを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMsg RMI要求電文
     * @return 運転状態制御情報繰り返し
     */
    private OpeStatCtrlGroup[] getOpeStatCtrlGroup(ReqDoAirconEquipRemoteCtrl reqMsg) {

        List resultList = new ArrayList();

        int roopCount = Integer.parseInt(reqMsg.getRoopCount());
        for (int i = 0; i < roopCount && i < reqMsg.getZoneNo().length; i++) {
            OpeStatCtrlGroup group = new OpeStatCtrlGroup();
            // ゾーン番号
            group.setZoneNo(reqMsg.getZoneNo()[i]);
            // ユニット番号
            group.setUnitNo(StringUtil.leftPadding(reqMsg.getUnitNo()[i], "0", 2));
            // 遠隔制御項目（未設定）
            // 制御項目CD
            group.setSeigyokomokuCd(Integer.parseInt(reqMsg.getSeigyoNaiyo()[i]));

            resultList.add(group);
        }

        return (OpeStatCtrlGroup[]) resultList.toArray(new OpeStatCtrlGroup[0]);
    }


    /**
     * <p>[概 要] 結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param replyMsg RMI応答電文
     * @param context コンテキスト
     */
    private void setResult(ResDoAirconEquipRemoteCtrl replyMsg,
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
        // 空調運転状態変更要求処理（応答）パラメータ
        ReplyMACSAirconOpeStatChgReqParamBO opeStatChgBO
                = (ReplyMACSAirconOpeStatChgReqParamBO)
                context.get(ReplyMACSAirconOpeStatChgReqParamBO.PARAM_KEY);


        // ステータス（正常）
        replyMsg.setStat(ResDoAirconEquipRemoteCtrl.STAT_SUCCESS);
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
        // 空調運転状態変更要求処理（応答）パラメータ
        setErrorNaiyo(replyMsg, opeStatChgBO);
        if (replyMsg.getErrorNaiyo() == null) {
            // エラー内容（正常）
            replyMsg.setErrorNaiyo(ResDoAirconEquipRemoteCtrl.ERRORNAIYO_SUCCESS);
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
    private void setErrorNaiyo(ResDoAirconEquipRemoteCtrl replyMsg,
            AbstractMACSAirconRemoteCtrlComponentReplyParamBO replayParam) {

        if (replayParam.getErrorNaiyo() != null
                && replayParam.getErrorNaiyo() != ResDoAirconEquipRemoteCtrl.ERRORNAIYO_SUCCESS) {
            // エラー内容
            replyMsg.setErrorNaiyo(replayParam.getErrorNaiyo());
        }
    }
}
/*
 * $Log: MainteAcceptMACS4AirconEquipRemoteCtrlReqProcBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
