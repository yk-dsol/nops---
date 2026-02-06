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
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.AbstractMACSAirconRemoteCtrlRequestMsgBO;
import jp.co.ntt_f.ops.operation.rmi.remotoctrl.ReqEndRemoteCtrl;
import jp.co.ntt_f.ops.operation.rmi.remotoctrl.ResEndRemoteCtrl;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 保守受付遠隔制御終了要求処理ビジネストランザクションクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[履 歴] 2006/04/15 梅崎 聡 CWK2-0011 SP 対応。
              2006/05/02 梅崎 聡 CWK2-0142 SI4 対応。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 * @author 2006/04/15 梅崎 聡 CWK2-0011 SP 故障対応
 * @author 2006/05/02 梅崎 聡 CWK2-0142 SI4 故障対応
 */
public final class MainteAcceptRemoteCtrlEndReqProcBT
        extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MainteAcceptRemoteCtrlEndReqProcBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(MainteAcceptRemoteCtrlEndReqProcBT.class);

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
    public MainteAcceptRemoteCtrlEndReqProcBT() {

        super();
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext ビジネスコンポネントコンテキスト
     */
    public MainteAcceptRemoteCtrlEndReqProcBT(BusinessComponentContext componentContext) {

        super(componentContext);
    }


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] 保守受付遠隔制御終了要求処理を実行します。</p>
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
        ReqEndRemoteCtrl req = (ReqEndRemoteCtrl) context.get(IRmiMessage.REQUEST_MESSAGE_KEY);
        // RMI応答電文
        ResEndRemoteCtrl reply = (ResEndRemoteCtrl) context.get(IRmiMessage.RESPONSE_MESSAGE_KEY);

        if (MHH.isDebug()) {
            MHH.debug("保守受付遠隔制御終了要求処理（開始）");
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
             * 制御依頼残削除処理
             */
            // 要求パラメータ
            ReqMACSAirconCtrlReqRemainderInfoDeleteParamBO
                    reqMACSAirconCtrlReqRemainderInfoDeleteParamBO
                    = new ReqMACSAirconCtrlReqRemainderInfoDeleteParamBO(req);
            context.put(ReqMACSAirconCtrlReqRemainderInfoDeleteParamBO.PARAM_KEY,
                    reqMACSAirconCtrlReqRemainderInfoDeleteParamBO);
            // 応答パラメータ
            ReplyMACSAirconCtrlReqRemainderInfoDeleteParamBO
                    replyMACSAirconCtrlReqRemainderInfoDeleteParamBO
                    = new ReplyMACSAirconCtrlReqRemainderInfoDeleteParamBO();
            context.put(ReplyMACSAirconCtrlReqRemainderInfoDeleteParamBO.PARAM_KEY,
                    replyMACSAirconCtrlReqRemainderInfoDeleteParamBO);
            // コンポーネント実行
            doMACSAirconCtrlReqRemainderInfoDelete(reqMACSAirconCtrlReqRemainderInfoDeleteParamBO,
                    replyMACSAirconCtrlReqRemainderInfoDeleteParamBO, context);

            // CWK2-0142 SI4 削除開始
//          // コミット
//          conn.commit();
            // CWK2-0142 SI4 削除終了

            // CWK2-0011SP 修正開始
//          /*
//           * 運転状態取得終了要求処理
//           */
//          // 要求パラメータ
//          ReqMACSAirconOpeStatGetEndReqParamBO
//                  reqMACSAirconOpeStatGetEndReqParamBO
//                  = new ReqMACSAirconOpeStatGetEndReqParamBO(req);
//          context.put(ReqMACSAirconOpeStatGetEndReqParamBO.PARAM_KEY,
//                  reqMACSAirconOpeStatGetEndReqParamBO);
//          // 応答パラメータ
//          ReplyMACSAirconOpeStatGetEndReqParamBO
//                  replyMACSAirconOpeStatGetEndReqParamBO
//                  = new ReplyMACSAirconOpeStatGetEndReqParamBO();
//          context.put(ReplyMACSAirconOpeStatGetEndReqParamBO.PARAM_KEY,
//                  replyMACSAirconOpeStatGetEndReqParamBO);
//          // コンポーネント実行
//          doMACSAirconOpeStatGetEndReq(reqMACSAirconOpeStatGetEndReqParamBO,
//                  replyMACSAirconOpeStatGetEndReqParamBO, context);
//
//          // コミット
//          conn.commit();
            // CWK2-0011SP 修正終了

            /*
             * 遠隔制御終了処理
             */
            // 要求パラメータ
            ReqMACSAirconRemoteCtrlEndParamBO reqMACSAirconRemoteCtrlEndParamBO
                    = new ReqMACSAirconRemoteCtrlEndParamBO(req);
            context.put(ReqMACSAirconRemoteCtrlEndParamBO.PARAM_KEY,
                    reqMACSAirconRemoteCtrlEndParamBO);
            // 応答パラメータ
            ReplyMACSAirconRemoteCtrlEndParamBO replyMACSAirconRemoteCtrlEndParamBO
                    = new ReplyMACSAirconRemoteCtrlEndParamBO();
            context.put(ReplyMACSAirconRemoteCtrlEndParamBO.PARAM_KEY,
                    replyMACSAirconRemoteCtrlEndParamBO);
            // コンポーネント実行
            doMACSAirconRemoteCtrlEnd(reqMACSAirconRemoteCtrlEndParamBO,
                    replyMACSAirconRemoteCtrlEndParamBO, context);

            // CWK2-0142 SI4 削除開始
//          // コミット
//          conn.commit();
            // CWK2-0142 SI4 削除終了

            // CWK2-0011SP 修正開始
            /*
             * 運転状態取得終了要求処理
             */
            // 要求パラメータ
            ReqMACSAirconOpeStatGetEndReqParamBO
                    reqMACSAirconOpeStatGetEndReqParamBO
                    = new ReqMACSAirconOpeStatGetEndReqParamBO(req);
            context.put(ReqMACSAirconOpeStatGetEndReqParamBO.PARAM_KEY,
                    reqMACSAirconOpeStatGetEndReqParamBO);
            // 応答パラメータ
            ReplyMACSAirconOpeStatGetEndReqParamBO
                    replyMACSAirconOpeStatGetEndReqParamBO
                    = new ReplyMACSAirconOpeStatGetEndReqParamBO();
            context.put(ReplyMACSAirconOpeStatGetEndReqParamBO.PARAM_KEY,
                    replyMACSAirconOpeStatGetEndReqParamBO);
            // コンポーネント実行
            doMACSAirconOpeStatGetEndReq(reqMACSAirconOpeStatGetEndReqParamBO,
                    replyMACSAirconOpeStatGetEndReqParamBO, context);

            // コミット
            conn.commit();
            // CWK2-0011SP 修正終了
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
            reply.setStat(ResEndRemoteCtrl.STAT_SUCCESS);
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
            MHH.debug("保守受付遠隔制御終了要求処理（終了）");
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
     * <p>[概 要] 遠制御依頼残情報削除処理を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqParamBO 遠制御依頼残情報削除処理（要求）パラメータ
     * @param replyParamBO 遠制御依頼残情報削除処理（応答）パラメータ
     * @param context ビジネスコンポネントコンテキスト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void doMACSAirconCtrlReqRemainderInfoDelete(
            ReqMACSAirconCtrlReqRemainderInfoDeleteParamBO reqParamBO,
            ReplyMACSAirconCtrlReqRemainderInfoDeleteParamBO replyParamBO,
            BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        // RMI要求電文
        ReqEndRemoteCtrl reqMsg = (ReqEndRemoteCtrl) context.get(IRmiMessage.REQUEST_MESSAGE_KEY);
        // RMI応答電文
        ResEndRemoteCtrl replyMsg = (ResEndRemoteCtrl) context.get(IRmiMessage.RESPONSE_MESSAGE_KEY);

        // 要求パラメータ
        // 送信元機能ID
        reqParamBO.setSenderFunctionId(FUNCTION_ID);
        // 送信元機能名
        reqParamBO.setSenderFunctionName(FUNCTION_NAME);
        // 起動元区分（画面終了処理）
        reqParamBO.setStartKbn(AbstractMACSAirconRemoteCtrlRequestMsgBO.STARTKBN_MAINTESUPPORTACCEPT);
        // 要求管理ID
        reqParamBO.setYoukyukId(Long.parseLong(reqMsg.getYoukyukId()));
        // 制御依頼グループID（未設定）
        // 保守Web識別（保守支援Ｗｅｂ）
        reqParamBO.setHwebFlg(HWebFlgConstants.FLAG_ON);
        // 再処理フラグ（１回目）
        reqParamBO.setReProcFlg(ReqMACSAirconRemoteCtrlEndParamBO.REPROC_FLG_FIRST);

        try {
            // コンポーネント
            MACSAirconCtrlReqRemainderInfoDeleteBC bc
                    = new MACSAirconCtrlReqRemainderInfoDeleteBC(context);
            bc.action();
        } catch (EscapeBusinessComponentException e) {
            // ステータス
            replyMsg.setStat(replyParamBO.getStatus());

            throw e;
        }
    }


    /**
     * <p>[概 要] 遠隔制御終了処理を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqParamBO 遠隔制御終了処理（要求）パラメータ
     * @param replyParamBO 遠隔制御終了処理（応答）パラメータ
     * @param context ビジネスコンポネントコンテキスト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void doMACSAirconRemoteCtrlEnd(ReqMACSAirconRemoteCtrlEndParamBO reqParamBO,
            ReplyMACSAirconRemoteCtrlEndParamBO replyParamBO,
            BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        // RMI要求電文
        ReqEndRemoteCtrl reqMsg = (ReqEndRemoteCtrl) context.get(IRmiMessage.REQUEST_MESSAGE_KEY);
        // RMI応答電文
        ResEndRemoteCtrl replyMsg = (ResEndRemoteCtrl) context.get(IRmiMessage.RESPONSE_MESSAGE_KEY);

        // 要求パラメータ
        // 送信元機能ID
        reqParamBO.setSenderFunctionId(FUNCTION_ID);
        // 送信元機能名
        reqParamBO.setSenderFunctionName(FUNCTION_NAME);
        // 起動元区分（保守支援Ｗｅｂ起動受付）
        reqParamBO.setStartKbn(AbstractMACSAirconRemoteCtrlRequestMsgBO.STARTKBN_MAINTESUPPORTACCEPT);
        // 要求管理ID
        reqParamBO.setYoukyukId(Long.parseLong(reqMsg.getYoukyukId()));
        // 遠隔制御設定ID
        reqParamBO.setEnkseId(Long.parseLong(reqMsg.getEnkseId()));
        // 保守Web識別（保守支援Ｗｅｂ）
        reqParamBO.setHwebFlg(HWebFlgConstants.FLAG_ON);
        // 再処理フラグ（１回目）
        reqParamBO.setReProcFlg(ReqMACSAirconRemoteCtrlEndParamBO.REPROC_FLG_FIRST);

        try {
            // コンポーネント
            MACSAirconRemoteCtrlEndBC bc = new MACSAirconRemoteCtrlEndBC(context);
            bc.action();
        } catch (EscapeBusinessComponentException e) {
            // ステータス
            replyMsg.setStat(replyParamBO.getStatus());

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
        ReqEndRemoteCtrl reqMsg = (ReqEndRemoteCtrl) context.get(IRmiMessage.REQUEST_MESSAGE_KEY);
        // RMI応答電文
        ResEndRemoteCtrl replyMsg = (ResEndRemoteCtrl) context.get(IRmiMessage.RESPONSE_MESSAGE_KEY);

        // 要求パラメータ
        // 送信元機能ID
        reqParamBO.setSenderFunctionId(FUNCTION_ID);
        // 送信元機能名
        reqParamBO.setSenderFunctionName(FUNCTION_NAME);
        // 監視装置ID（未設定）
        // 要求管理ID
        reqParamBO.setYoukyukId(Long.parseLong(reqMsg.getYoukyukId()));
        // 温度情報グループID（未設定）
        // 起動元区分（遠隔制御終了要求）
        reqParamBO.setStartKbn(AbstractMACSAirconRemoteCtrlRequestMsgBO.STARTKBN_REMOTECTRLEND);

        try {
            // コンポーネント
            MACSAirconMainteSupportWebConnectItemGetProcBC bc
                    = new MACSAirconMainteSupportWebConnectItemGetProcBC(context);
            bc.action();
        } catch (EscapeBusinessComponentException e) {
            // RMI応答電文
            // ステータス
            replyMsg.setStat(replyParamBO.getStatus());
        }
    }


    /**
     * <p>[概 要] 運転状態取得終了要求処理を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqParamBO 運転状態取得終了要求処理（要求）パラメータ
     * @param replyParamBO 運転状態取得終了要求処理（応答）パラメータ
     * @param context ビジネスコンポネントコンテキスト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void doMACSAirconOpeStatGetEndReq(ReqMACSAirconOpeStatGetEndReqParamBO reqParamBO,
            ReplyMACSAirconOpeStatGetEndReqParamBO replyParamBO,
            BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        // RMI応答電文
        ResEndRemoteCtrl replyMsg = (ResEndRemoteCtrl) context.get(IRmiMessage.RESPONSE_MESSAGE_KEY);
        // 保守支援Ｗｅｂ接続項目取得処理（応答）パラメータ
        ReplyMACSAirconMainteSupportWebConnectItemGetProcParamBO webConnectItemBO
                = (ReplyMACSAirconMainteSupportWebConnectItemGetProcParamBO)
                context.get(ReplyMACSAirconMainteSupportWebConnectItemGetProcParamBO.PARAM_KEY);

        // CWK2-0011SP 追加開始
        if (webConnectItemBO.getUntngId() == NullValueConstants.LONG_NULL) {
            // 運転グループＩＤが設定されていない場合
            return;
        }
        // CWK2-0011SP 追加終了

        // 要求パラメータ
        // 送信元機能ID
        reqParamBO.setSenderFunctionId(FUNCTION_ID);
        // 送信元機能名
        reqParamBO.setSenderFunctionName(FUNCTION_NAME);
        // 要求管理ID（運転状態情報収集）
        reqParamBO.setYoukyukId(
                webConnectItemBO.getOpeYoukyukId());
        // 運転状態グループID
        reqParamBO.setUntngId(
                webConnectItemBO.getUntngId());
        // 保守Web識別フラグ（保守支援Ｗｅｂ）
        reqParamBO.setHwebFlg(HWebFlgConstants.FLAG_ON);

        try {
            // コンポーネント
            MACSAirconOpeStatGetEndReqBC bc = new MACSAirconOpeStatGetEndReqBC(context);
            bc.action();
        } catch (EscapeBusinessComponentException e) {
            // ステータス
            replyMsg.setStat(replyParamBO.getStatus());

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
    private void setResult(ResEndRemoteCtrl replyMsg,
            BusinessComponentContext context) {

        // ステータス（正常）
        replyMsg.setStat(ResEndRemoteCtrl.STAT_SUCCESS);
    }
}
/*
 * $Log: MainteAcceptRemoteCtrlEndReqProcBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
