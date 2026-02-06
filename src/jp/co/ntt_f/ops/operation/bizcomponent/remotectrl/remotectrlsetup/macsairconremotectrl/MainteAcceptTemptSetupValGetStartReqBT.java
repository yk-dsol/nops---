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
import jp.co.ntt_f.ops.operation.rmi.remotoctrl.ReqStartTemptSetupValGet;
import jp.co.ntt_f.ops.operation.rmi.remotoctrl.ResStartTemptSetupValGet;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 保守受付温度設定値取得開始要求処理ビジネストランザクションクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 */
public final class MainteAcceptTemptSetupValGetStartReqBT
        extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MainteAcceptTemptSetupValGetStartReqBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(MainteAcceptTemptSetupValGetStartReqBT.class);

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


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MainteAcceptTemptSetupValGetStartReqBT() {

        super();
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext ビジネスコンポネントコンテキスト
     */
    public MainteAcceptTemptSetupValGetStartReqBT(BusinessComponentContext componentContext) {

        super(componentContext);
    }


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] 保守受付温度設定値取得開始要求処理を実行します。</p>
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
        ReqStartTemptSetupValGet req = (ReqStartTemptSetupValGet) context.get(IRmiMessage.REQUEST_MESSAGE_KEY);
        // RMI応答電文
        ResStartTemptSetupValGet reply = (ResStartTemptSetupValGet) context.get(IRmiMessage.RESPONSE_MESSAGE_KEY);

        if (MHH.isDebug()) {
            MHH.debug("保守受付温度設定値取得開始要求処理（開始）");
        }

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
             * ＭＡＣＳ空調温度設定値取得開始要求処理
             */
            // 要求パラメータ
            ReqMACSAirconTemptSetupValGetStartReqParamBO reqMACSAirconTemptSetupValGetStartReqParamBO
                    = new ReqMACSAirconTemptSetupValGetStartReqParamBO(req);
            context.put(ReqMACSAirconTemptSetupValGetStartReqParamBO.PARAM_KEY,
                    reqMACSAirconTemptSetupValGetStartReqParamBO);
            // 応答パラメータ
            ReplyMACSAirconTemptSetupValGetStartReqParamBO replyMACSAirconTemptSetupValGetStartReqParamBO
                    = new ReplyMACSAirconTemptSetupValGetStartReqParamBO();
            context.put(ReplyMACSAirconTemptSetupValGetStartReqParamBO.PARAM_KEY,
                    replyMACSAirconTemptSetupValGetStartReqParamBO);
            // コンポーネント実行
            doMACSAirconTemptSetupValGetStartReq(
                    reqMACSAirconTemptSetupValGetStartReqParamBO,
                    replyMACSAirconTemptSetupValGetStartReqParamBO, context);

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

        // 結果を設定
        setResult(reply, context);

        if (MHH.isDebug()) {
            MHH.debug("保守受付温度設定値取得開始要求処理（終了）");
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
        ReqStartTemptSetupValGet reqMsg = (ReqStartTemptSetupValGet) context.get(IRmiMessage.REQUEST_MESSAGE_KEY);
        // RMI応答電文
        ResStartTemptSetupValGet replyMsg = (ResStartTemptSetupValGet) context.get(IRmiMessage.RESPONSE_MESSAGE_KEY);

        // 要求パラメータ
        // 送信元機能ID
        reqParamBO.setSenderFunctionId(FUNCTION_ID);
        // 送信元機能名
        reqParamBO.setSenderFunctionName(FUNCTION_NAME);
        // 監視装置ID
        reqParamBO.setSotiId(reqMsg.getSotiId());
        // 要求管理ID（未設定）
        // 温度情報グループID（未設定）
        // 起動元区分（ＭＡＣＳ空調設備用温度設定値変更）
        reqParamBO.setStartKbn(AbstractMACSAirconRemoteCtrlRequestMsgBO.STARTKBN_AIRCONEQUIPTEMPTSETUPVALCHG);
        try {
            // コンポーネント
            MACSAirconMainteSupportWebConnectItemGetProcBC macsAirconMainteSupportWebConnectItemGetProcBC
                    = new MACSAirconMainteSupportWebConnectItemGetProcBC(context);
            macsAirconMainteSupportWebConnectItemGetProcBC.action();
        } catch (EscapeBusinessComponentException e) {
            // ステータス
            replyMsg.setStat(replyParamBO.getStatus());
            // エラー内容
            replyMsg.setErrorNaiyo(replyParamBO.getErrorNaiyo());

            throw e;
        }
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
        ReqStartTemptSetupValGet reqMsg = (ReqStartTemptSetupValGet) context.get(IRmiMessage.REQUEST_MESSAGE_KEY);
        // RMI応答電文
        ResStartTemptSetupValGet replyMsg = (ResStartTemptSetupValGet) context.get(IRmiMessage.RESPONSE_MESSAGE_KEY);

        // 要求パラメータ
        // 送信元機能ID
        reqParamBO.setSenderFunctionId(FUNCTION_ID);
        // 送信元機能名
        reqParamBO.setSenderFunctionName(FUNCTION_NAME);
        // 監視装置ID
        reqParamBO.setSotiId(reqMsg.getSotiId());

        try {
            // コンポーネント
            MACSAirconEquipDivGetProcBC macsAirconEquipDivGetProcBC
                    = new MACSAirconEquipDivGetProcBC(context);
            macsAirconEquipDivGetProcBC.action();
        } catch (EscapeBusinessComponentException e) {
            // ステータス
            replyMsg.setStat(replyParamBO.getStatus());
            // エラー内容
            replyMsg.setErrorNaiyo(replyParamBO.getErrorNaiyo());

            throw e;
        }
    }


    /**
     * <p>[概 要] ＭＡＣＳ空調温度設定値取得開始要求処理を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqParamBO ＭＡＣＳ空調温度設定値取得開始要求処理（要求）パラメータ
     * @param replyParamBO ＭＡＣＳ空調温度設定値取得開始要求処理（応答）パラメータ
     * @param context ビジネスコンポネントコンテキスト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void doMACSAirconTemptSetupValGetStartReq(
            ReqMACSAirconTemptSetupValGetStartReqParamBO reqParamBO,
            ReplyMACSAirconTemptSetupValGetStartReqParamBO replyParamBO,
            BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        // RMI要求電文
        ReqStartTemptSetupValGet reqMsg = (ReqStartTemptSetupValGet) context.get(IRmiMessage.REQUEST_MESSAGE_KEY);
        // RMI応答電文
        ResStartTemptSetupValGet replyMsg = (ResStartTemptSetupValGet) context.get(IRmiMessage.RESPONSE_MESSAGE_KEY);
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
        // 監視装置ID
        reqParamBO.setSotiId(webConnectItemBO.getSotiId());
        // ゾーン番号
        reqParamBO.setZoneNo(reqMsg.getZoneNo());
        // 保守Web識別フラグ（保守支援Ｗｅｂ）
        reqParamBO.setHwebFlg(HWebFlgConstants.FLAG_ON);
        // 装置区分
        reqParamBO.setSotikbnCd(equipDivParamBO.getSotikbnCd());

        try {
            // コンポーネント
            MACSAirconTemptSetupValGetStartReqBC bc
                    = new MACSAirconTemptSetupValGetStartReqBC(context);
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
     * <p>[概 要] 結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param replyMsg RMI応答電文
     * @param context コンテキスト
     */
    private void setResult(ResStartTemptSetupValGet replyMsg,
            BusinessComponentContext context) {

        // 保守支援Ｗｅｂ接続項目取得処理（応答）パラメータ
        ReplyMACSAirconMainteSupportWebConnectItemGetProcParamBO webConnectItemGetBO
                = (ReplyMACSAirconMainteSupportWebConnectItemGetProcParamBO)
                context.get(ReplyMACSAirconMainteSupportWebConnectItemGetProcParamBO.PARAM_KEY);
        // 装置区分取得処理（応答）パラメータ
        ReplyMACSAirconEquipDivGetProcParamBO equipDivBO
                = (ReplyMACSAirconEquipDivGetProcParamBO)
                context.get(ReplyMACSAirconEquipDivGetProcParamBO.PARAM_KEY);
        // ＭＡＣＳ空調温度設定値取得開始要求処理（応答）パラメータ
        ReplyMACSAirconTemptSetupValGetStartReqParamBO temptSetupValGetStartReqBO
                = (ReplyMACSAirconTemptSetupValGetStartReqParamBO)
                context.get(ReplyMACSAirconTemptSetupValGetStartReqParamBO.PARAM_KEY);

        // ステータス
        replyMsg.setStat(ResStartTemptSetupValGet.STAT_SUCCESS);
        // エラー内容
        // 保守支援Ｗｅｂ接続項目取得処理（応答）パラメータ
        setErrorNaiyo(replyMsg, webConnectItemGetBO);
        // 装置区分取得処理（応答）パラメータ
        setErrorNaiyo(replyMsg, equipDivBO);
        // ＭＡＣＳ空調温度設定値取得開始要求処理（応答）パラメータ
        setErrorNaiyo(replyMsg, temptSetupValGetStartReqBO);
        if (replyMsg.getErrorNaiyo() == null) {
            // エラー内容（正常）
            replyMsg.setErrorNaiyo(ResStartTemptSetupValGet.ERRORNAIYO_SUCCESS);
        }

        // 要求管理ID
        if (webConnectItemGetBO.getYoukyukId() != NullValueConstants.LONG_NULL) {
            replyMsg.setYoukyukId(StringUtil.leftPadding(
                Long.toString(webConnectItemGetBO.getYoukyukId()), "0", 16));
        } else {
            replyMsg.setYoukyukId(null);
        }
        // 温度情報グループID
        if (temptSetupValGetStartReqBO.getOndgId() != NullValueConstants.LONG_NULL) {
            replyMsg.setOndgId(StringUtil.leftPadding(
                Long.toString(temptSetupValGetStartReqBO.getOndgId()), "0", 16));
        }
    }


    /**
     * <p>[概 要] クライアント応答電文にエラー内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param replyMsg RMI応答電文
     * @param replayParam コンポーネントパラメータ応答電文
     */
    private void setErrorNaiyo(ResStartTemptSetupValGet replyMsg,
            AbstractMACSAirconRemoteCtrlComponentReplyParamBO replayParam) {

        if (replayParam.getErrorNaiyo() != null
                && replayParam.getErrorNaiyo() != ResStartTemptSetupValGet.ERRORNAIYO_SUCCESS) {
            // エラー内容
            replyMsg.setErrorNaiyo(replayParam.getErrorNaiyo());
        }
    }
}
/*
 * $Log: MainteAcceptTemptSetupValGetStartReqBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
