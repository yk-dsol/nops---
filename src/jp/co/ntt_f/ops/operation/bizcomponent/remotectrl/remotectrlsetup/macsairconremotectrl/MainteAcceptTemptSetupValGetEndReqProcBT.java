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
import jp.co.ntt_f.ops.common.bizcomponent.rmi.RmiCommonHeaderCheckBC;
import jp.co.ntt_f.ops.common.constants.HWebFlgConstants;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.AbstractMACSAirconRemoteCtrlRequestMsgBO;
import jp.co.ntt_f.ops.operation.rmi.remotoctrl.ReqEndTemptSetupValGet;
import jp.co.ntt_f.ops.operation.rmi.remotoctrl.ResEndTemptSetupValGet;
import jp.co.ntt_f.ops.operation.rmi.remotoctrl.ResStartTemptSetupValGet;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 保守受付温度設定値取得終了要求処理ビジネストランザクションクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/21 CWK2-0079 PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 * @author 2006/06/21 梅崎 聡 CWK2-0079 PT2 故障対応
 */
public final class MainteAcceptTemptSetupValGetEndReqProcBT
        extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MainteAcceptTemptSetupValGetEndReqProcBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(MainteAcceptTemptSetupValGetEndReqProcBT.class);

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
    public MainteAcceptTemptSetupValGetEndReqProcBT() {

        super();
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext ビジネスコンポネントコンテキスト
     */
    public MainteAcceptTemptSetupValGetEndReqProcBT(BusinessComponentContext componentContext) {

        super(componentContext);
    }


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] 保守受付温度設定値取得取得終了処理を実行します。</p>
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
        ReqEndTemptSetupValGet req = (ReqEndTemptSetupValGet) context.get(IRmiMessage.REQUEST_MESSAGE_KEY);
        // RMI応答電文
        ResEndTemptSetupValGet reply = (ResEndTemptSetupValGet) context.get(IRmiMessage.RESPONSE_MESSAGE_KEY);

        if (MHH.isDebug()) {
            MHH.debug("保守受付温度設定値取得終了要求処理（開始）");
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

            // CWK2-0079 PT2 削除開始
//          /*
//           * 要求管理の温度グループIDクリア処理
//           */
//          // 要求パラメータ
//          ReqMACSAirconTemptSetupValGetEndParamBO reqMACSAirconOndGroupClearBO
//                  = new ReqMACSAirconTemptSetupValGetEndParamBO(req);
//          context.put(ReqMACSAirconTemptSetupValGetEndParamBO.PARAM_KEY, reqMACSAirconOndGroupClearBO);
//          // 応答パラメータ
//          ReplyMACSAirconTemptSetupValGetEndParamBO replyMACSAirconOndGroupClearBO
//                  = new ReplyMACSAirconTemptSetupValGetEndParamBO();
//          context.put(ReplyMACSAirconTemptSetupValGetEndParamBO.PARAM_KEY, replyMACSAirconOndGroupClearBO);
//          // コンポーネント実行
//          doMACSAirconOndoGroupClearReq(reqMACSAirconOndGroupClearBO, replyMACSAirconOndGroupClearBO, context);
            // CWK2-0079 PT2 削除終了

            // コミット
            conn.commit();

            /*
             * ＭＡＣＳ空調温度設定値取得終了要求処理
             */
            // 要求パラメータ
            ReqMACSAirconTemptSetupValGetEndParamBO
                    reqMACSAirconTemptSetupValGetEndParamBO
                    = new ReqMACSAirconTemptSetupValGetEndParamBO(req);
            context.put(ReqMACSAirconTemptSetupValGetEndParamBO.PARAM_KEY,
                    reqMACSAirconTemptSetupValGetEndParamBO);
            // 応答パラメータ
            ReplyMACSAirconTemptSetupValGetEndParamBO
                    replyMACSAirconTemptSetupValGetEndParamBO
                    = new ReplyMACSAirconTemptSetupValGetEndParamBO();
            context.put(ReplyMACSAirconTemptSetupValGetEndParamBO.PARAM_KEY,
                    replyMACSAirconTemptSetupValGetEndParamBO);
            // コンポーネント実行
            doMACSAirconTemptSetupValGetEndReq(
                    reqMACSAirconTemptSetupValGetEndParamBO,
                    replyMACSAirconTemptSetupValGetEndParamBO, context);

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
            // ステータス（正常）
            reply.setStat(ResEndTemptSetupValGet.STAT_SUCCESS);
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
            MHH.debug("保守受付温度設定値取得終了要求処理（終了）");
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
        ReqEndTemptSetupValGet reqMsg = (ReqEndTemptSetupValGet) context.get(IRmiMessage.REQUEST_MESSAGE_KEY);
        // RMI応答電文
        ResEndTemptSetupValGet replyMsg = (ResEndTemptSetupValGet) context.get(IRmiMessage.RESPONSE_MESSAGE_KEY);

        // 要求パラメータ
        // 送信元機能ID
        reqParamBO.setSenderFunctionId(FUNCTION_ID);
        // 送信元機能名
        reqParamBO.setSenderFunctionName(FUNCTION_NAME);
        // 監視装置ID（未設定）
        // 温度情報グループID（未設定）
        reqParamBO.setOndgId(Long.parseLong(reqMsg.getOndgId()));
        // 要求管理ID（未設定）

        // 起動元区分（保守受付温度設定値取得終了要求処理）
        reqParamBO.setStartKbn(AbstractMACSAirconRemoteCtrlRequestMsgBO.STARTKBN_MAINTE_TEMPTSETUP_END);
        try {
            // コンポーネント
            MACSAirconMainteSupportWebConnectItemGetProcBC macsAirconMainteSupportWebConnectItemGetProcBC
                    = new MACSAirconMainteSupportWebConnectItemGetProcBC(context);
            macsAirconMainteSupportWebConnectItemGetProcBC.action();
        } catch (EscapeBusinessComponentException e) {
            // ステータス
            replyMsg.setStat(replyParamBO.getStatus());

            throw e;
        }
    }

    // CWK2-0079 PT2 削除開始
//  /**
//   * <p>[概 要] 要求管理の温度グループIDクリア処理を呼び出します。</p>
//   * <p>[詳 細] 特にありません。</p>
//   * <p>[備 考] 特にありません。</p>
//   * @param reqParamBO 要求管理の温度グループIDクリア処理（要求）パラメータ
//   * @param replyParamBO 要求管理の温度グループIDクリア処理（応答）パラメータ
//   * @param context ビジネスコンポネントコンテキスト
//   * @throws BusinessComponentException 業務ロジック実行に失敗した場合
//   * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
//   * @throws SQLException データベースアクセスエラーが発生した場合
//   */
//  private void doMACSAirconOndoGroupClearReq(
//          ReqMACSAirconTemptSetupValGetEndParamBO reqParamBO,
//          ReplyMACSAirconTemptSetupValGetEndParamBO replyParamBO,
//          BusinessComponentContext context)
//          throws BusinessComponentException, EscapeBusinessComponentException, SQLException {
//
//      try {
//          // RMI要求電文
//          ReqEndTemptSetupValGet reqMsg = (ReqEndTemptSetupValGet) context.get(IRmiMessage.REQUEST_MESSAGE_KEY);
//          // 保守支援ｗｅｂ接続項目
//          ReplyMACSAirconMainteSupportWebConnectItemGetProcParamBO webConMsg
//                  = (ReplyMACSAirconMainteSupportWebConnectItemGetProcParamBO)
//                  context.get(ReplyMACSAirconMainteSupportWebConnectItemGetProcParamBO.PARAM_KEY);
//
//          // 要求パラメータ
//          // 要求管理ID
//          reqParamBO.setYoukyukId(webConMsg.getYoukyukId());
//          // 温度情報グループID
//          reqParamBO.setOndgId(Long.parseLong(reqMsg.getOndgId()));
//
//          // コンポーネント
//          MACSAirconOndoGroupClearBC bc = new MACSAirconOndoGroupClearBC(context);
//          bc.action();
//      } catch (EscapeBusinessComponentException e) {
//          // RMI応答電文
//          ResEndTemptSetupValGet replyMsg = (ResEndTemptSetupValGet) context.get(IRmiMessage.RESPONSE_MESSAGE_KEY);
//          // ステータス（正常）
//          replyMsg.setStat(ResStartTemptSetupValGet.STAT_SUCCESS);
//
//          throw e;
//      }
//  }
    // CWK2-0079 PT2 削除終了

    /**
     * <p>[概 要] ＭＡＣＳ空調温度設定値取得終了要求処理を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqParamBO ＭＡＣＳ空調温度設定値取得終了要求処理（要求）パラメータ
     * @param replyParamBO ＭＡＣＳ空調温度設定値取得終了要求処理（応答）パラメータ
     * @param context ビジネスコンポネントコンテキスト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void doMACSAirconTemptSetupValGetEndReq(
            ReqMACSAirconTemptSetupValGetEndParamBO reqParamBO,
            ReplyMACSAirconTemptSetupValGetEndParamBO replyParamBO,
            BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        // RMI要求電文
        ReqEndTemptSetupValGet reqMsg = (ReqEndTemptSetupValGet) context.get(IRmiMessage.REQUEST_MESSAGE_KEY);
        // RMI応答電文
        ResEndTemptSetupValGet replyMsg = (ResEndTemptSetupValGet) context.get(IRmiMessage.RESPONSE_MESSAGE_KEY);
        // 保守支援ｗｅｂ接続項目
        ReplyMACSAirconMainteSupportWebConnectItemGetProcParamBO webConMsg
                = (ReplyMACSAirconMainteSupportWebConnectItemGetProcParamBO)
                context.get(ReplyMACSAirconMainteSupportWebConnectItemGetProcParamBO.PARAM_KEY);

        // 要求パラメータ
        // 送信元機能ID
        reqParamBO.setSenderFunctionId(FUNCTION_ID);
        // 送信元機能名
        reqParamBO.setSenderFunctionName(FUNCTION_NAME);
        // 要求管理ID
        reqParamBO.setYoukyukId(webConMsg.getYoukyukId());
        // 温度情報グループID
        reqParamBO.setOndgId(Long.parseLong(reqMsg.getOndgId()));
        // 保守Web識別フラグ（保守支援Ｗｅｂ）
        reqParamBO.setHwebFlg(HWebFlgConstants.FLAG_ON);

        try {
            // コンポーネント
            MACSAirconTemptSetupValGetEndReqBC bc = new MACSAirconTemptSetupValGetEndReqBC(context);
            bc.action();
        } catch (EscapeBusinessComponentException e) {
            // ステータス（正常）
            replyMsg.setStat(ResStartTemptSetupValGet.STAT_SUCCESS);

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
    private void setResult(ResEndTemptSetupValGet replyMsg,
            BusinessComponentContext context) {

        // ステータス（正常）
        replyMsg.setStat(ResStartTemptSetupValGet.STAT_SUCCESS);
    }
}
/*
 * $Log: MainteAcceptTemptSetupValGetEndReqProcBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
