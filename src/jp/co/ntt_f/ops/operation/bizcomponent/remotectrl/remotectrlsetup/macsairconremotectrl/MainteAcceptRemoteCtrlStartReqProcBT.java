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
//CWK2-0228PT2 追加開始
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.IOpeStatGetInfo;
//CWK2-0228PT2 追加終了
import jp.co.ntt_f.ops.operation.rmi.remotoctrl.ReqStartRemoteCtrl;
import jp.co.ntt_f.ops.operation.rmi.remotoctrl.ResStartRemoteCtrl;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 保守受付遠隔制御開始要求処理ビジネストランザクションクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/10 伊藤 正顕 CWK2-0011 SP 対応。
 *            2006/08/22 瀧宮 善正 CWK2-0228 PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 * @author 2006/04/10 伊藤 正顕 CWK2-0011 SP 故障対応
 * @author 2006/08/22 瀧宮 善正 CWK2-0228 PT2 故障対応
 */
public final class MainteAcceptRemoteCtrlStartReqProcBT
        extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MainteAcceptRemoteCtrlStartReqProcBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(MainteAcceptRemoteCtrlStartReqProcBT.class);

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
    public MainteAcceptRemoteCtrlStartReqProcBT() {

        super();
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext ビジネスコンポネントコンテキスト
     */
    public MainteAcceptRemoteCtrlStartReqProcBT(BusinessComponentContext componentContext) {

        super(componentContext);
    }


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] 保守受付遠隔制御開始要求処理を実行します。</p>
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
        ReqStartRemoteCtrl req = (ReqStartRemoteCtrl) context.get(IRmiMessage.REQUEST_MESSAGE_KEY);
        // RMI応答電文
        ResStartRemoteCtrl reply = (ResStartRemoteCtrl) context.get(IRmiMessage.RESPONSE_MESSAGE_KEY);

        if (MHH.isDebug()) {
            MHH.debug("保守受付遠隔制御開始要求処理（開始）");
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
                // 個別パラメータ
                MACSAirconMainteSupportMsgConfirmProcBC macsAirconMainteSupportMsgConfirmProcBC
                        = new MACSAirconMainteSupportMsgConfirmProcBC(context);
                macsAirconMainteSupportMsgConfirmProcBC.action();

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
                if (MHH.isDebug()) {
                    reply.toString();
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
                if (MHH.isDebug()) {
                    reply.toString();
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

        //CWK2-0011SP 追加開始
        if (retryPoint <= 1) {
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
                 * 運転状態グループID取得処理
                 */
                // 要求パラメータ
                ReqMACSAirconOpeStatGroupIdGetParamBO reqMACSAirconOpeStatGroupIdGetParamBO
                        = new ReqMACSAirconOpeStatGroupIdGetParamBO(req);
                context.put(ReqMACSAirconOpeStatGroupIdGetParamBO.PARAM_KEY,
                        reqMACSAirconOpeStatGroupIdGetParamBO);
                // 応答パラメータ
                ReplyMACSAirconOpeStatGroupIdGetParamBO replyMACSAirconOpeStatGroupIdGetParamBO
                        = new ReplyMACSAirconOpeStatGroupIdGetParamBO();
                context.put(ReplyMACSAirconOpeStatGroupIdGetParamBO.PARAM_KEY,
                        replyMACSAirconOpeStatGroupIdGetParamBO);
                // コンポーネント実行
                doMACSAirconOpeStatGroupIdGet(reqMACSAirconOpeStatGroupIdGetParamBO,
                        replyMACSAirconOpeStatGroupIdGetParamBO, context);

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
                if (MHH.isDebug()) {
                    reply.toString();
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
                if (MHH.isDebug()) {
                    reply.toString();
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
            retryPoint = 2;
            //ビジネスコンポーネントコンテキスト退避
            businessComponentContextStock = (BusinessComponentContext) context.clone();
        }
        //CWK2-0011SP 追加終了

        //CWK2-0011SP 行修正
//      if (retryPoint == 1) {
        if (retryPoint <= 2) {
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
                 * 運転状態取得開始要求処理
                 */
                // 要求パラメータ
                ReqMACSAirconOpeStatGetStartReqParamBO reqMACSAirconOpeStatGetStartReqParamBO
                        = new ReqMACSAirconOpeStatGetStartReqParamBO(req);
                context.put(ReqMACSAirconOpeStatGetStartReqParamBO.PARAM_KEY,
                        reqMACSAirconOpeStatGetStartReqParamBO);
                // 応答パラメータ
                ReplyMACSAirconOpeStatGetStartReqParamBO replyMACSAirconOpeStatGetStartReqParamBO
                        = new ReplyMACSAirconOpeStatGetStartReqParamBO();
                context.put(ReplyMACSAirconOpeStatGetStartReqParamBO.PARAM_KEY,
                        replyMACSAirconOpeStatGetStartReqParamBO);
                // コンポーネント実行
                doMACSAirconOpeStatGetStartReq(reqMACSAirconOpeStatGetStartReqParamBO,
                        replyMACSAirconOpeStatGetStartReqParamBO, context);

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
                if (MHH.isDebug()) {
                    reply.toString();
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
                if (MHH.isDebug()) {
                    reply.toString();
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
            MHH.debug("保守受付遠隔制御開始要求処理（終了）");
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
        ReqStartRemoteCtrl reqMsg = (ReqStartRemoteCtrl) context.get(IRmiMessage.REQUEST_MESSAGE_KEY);
        // RMI応答電文
        ResStartRemoteCtrl replyMsg = (ResStartRemoteCtrl) context.get(IRmiMessage.RESPONSE_MESSAGE_KEY);

        // 要求パラメータ
        // 送信元機能ID
        reqParamBO.setSenderFunctionId(FUNCTION_ID);
        // 送信元機能名
        reqParamBO.setSenderFunctionName(FUNCTION_NAME);
        // 制御用ユーザＩＤ
        reqParamBO.setCtrlUserId(reqMsg.getUserId());
        // 制御用担当者名
        reqParamBO.setCtrlTantouNm(reqMsg.getUserName());
        // 制御用会社名称
        reqParamBO.setCtrlKaiNm(reqMsg.getCompanyNm());
        // 制御用部署名称
        reqParamBO.setCtrlBunmNm(reqMsg.getBusyoNm());
        // 保守Web識別フラグ（保守支援Ｗｅｂ）
        reqParamBO.setHwebFlg(HWebFlgConstants.FLAG_ON);
        // 起動元区分（保守支援開始）
        reqParamBO.setStartKbn(AbstractMACSAirconRemoteCtrlRequestMsgBO.STARTKBN_MAINTESUPPORTSTART);
        // 監視装置ID
        reqParamBO.setSotiId(reqMsg.getSotiId());
        // 端末種別名称（未設定）
        reqParamBO.setTermSbtNm(null);
        // 要求管理ID（未設定）
        reqParamBO.setYoukyukId(NullValueConstants.INT_NULL);

        try {
            // コンポーネント
            MACSAirconRemoteCtrlStartBC bc = new MACSAirconRemoteCtrlStartBC(context);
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
     * <p>[概 要] 運転状態グループID取得処理を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0011SP 対応により追加。</p>
     * @param reqParamBO 運転状態グループID取得処理（要求）パラメータ
     * @param replyParamBO 運転状態グループID取得処理（応答）パラメータ
     * @param context ビジネスコンポネントコンテキスト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void doMACSAirconOpeStatGroupIdGet(ReqMACSAirconOpeStatGroupIdGetParamBO reqParamBO,
            ReplyMACSAirconOpeStatGroupIdGetParamBO replyParamBO,
            BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        // RMI要求電文
        ReqStartRemoteCtrl reqMsg = (ReqStartRemoteCtrl) context.get(IRmiMessage.REQUEST_MESSAGE_KEY);
        // RMI応答電文
        ResStartRemoteCtrl replyMsg = (ResStartRemoteCtrl) context.get(IRmiMessage.RESPONSE_MESSAGE_KEY);

        // 遠隔制御開始処理（応答）パラメータ
        ReplyMACSAirconRemoteCtrlStartParamBO remoteCtrlStartBO
                = (ReplyMACSAirconRemoteCtrlStartParamBO) context.get(ReplyMACSAirconRemoteCtrlStartParamBO.PARAM_KEY);

        // 要求パラメータ
        // 送信元機能ID
        reqParamBO.setSenderFunctionId(FUNCTION_ID);
        // 送信元機能名
        reqParamBO.setSenderFunctionName(FUNCTION_NAME);
        // 保守Web識別フラグ（保守支援Ｗｅｂ）
        reqParamBO.setHwebFlg(HWebFlgConstants.FLAG_ON);
        // 監視装置ID
        reqParamBO.setSotiId(reqMsg.getSotiId());
        // 要求管理ID
        reqParamBO.setYoukyukId(remoteCtrlStartBO.getYoukyukId());

        try {
            // コンポーネント
            MACSAirconOpeStatGroupIdGetBC bc = new MACSAirconOpeStatGroupIdGetBC(context);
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
     * <p>[概 要] 運転状態取得開始要求処理を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqParamBO 運転状態取得開始要求処理（要求）パラメータ
     * @param replyParamBO 運転状態取得開始要求処理（応答）パラメータ
     * @param context ビジネスコンポネントコンテキスト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void doMACSAirconOpeStatGetStartReq(ReqMACSAirconOpeStatGetStartReqParamBO reqParamBO,
            ReplyMACSAirconOpeStatGetStartReqParamBO replyParamBO,
            BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        // RMI要求電文
        ReqStartRemoteCtrl reqMsg
                = (ReqStartRemoteCtrl) context.get(IRmiMessage.REQUEST_MESSAGE_KEY);
        // RMI応答電文
        ResStartRemoteCtrl replyMsg
                = (ResStartRemoteCtrl) context.get(IRmiMessage.RESPONSE_MESSAGE_KEY);

        //CWK2-0011SP 修正開始
//      // 遠隔制御開始処理（応答）パラメータ
//      ReplyMACSAirconRemoteCtrlStartParamBO remoteCtrlStartBO
//              = (ReplyMACSAirconRemoteCtrlStartParamBO) context.get(ReplyMACSAirconRemoteCtrlStartParamBO.PARAM_KEY);

        // 運転状態グループID取得処理（応答）パラメータ
        ReplyMACSAirconOpeStatGroupIdGetParamBO opeStatGroupIdGet
                = (ReplyMACSAirconOpeStatGroupIdGetParamBO)
                context.get(ReplyMACSAirconOpeStatGroupIdGetParamBO.PARAM_KEY);
        //CWK2-0011SP 修正終了

        //CWK2-0011SP 追加開始
        String status = opeStatGroupIdGet.getStatus();

        if (ResStartRemoteCtrl.STAT_ERROR.equals(status)) {
            // 処理結果が「異常」の場合
            return;
        }
        //CWK2-0011SP 追加終了

        // 要求パラメータ
        // 送信元機能ID
        reqParamBO.setSenderFunctionId(FUNCTION_ID);
        // 送信元機能名
        reqParamBO.setSenderFunctionName(FUNCTION_NAME);
        // 保守Web識別フラグ（保守支援Ｗｅｂ）
        reqParamBO.setHwebFlg(HWebFlgConstants.FLAG_ON);
        // 監視装置ID
        reqParamBO.setSotiId(reqMsg.getSotiId());
        //CWK2-0011SP 修正開始
//      // 要求管理ID
//      reqParamBO.setYoukyukId(remoteCtrlStartBO.getYoukyukId());
        // 運転状態グループID
        reqParamBO.setUntngId(opeStatGroupIdGet.getUntngId());
        //CWK2-0011SP 修正終了

        try {
            // コンポーネント
            MACSAirconOpeStatGetStartReqBC bc = new MACSAirconOpeStatGetStartReqBC(context);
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
    private void setResult(ResStartRemoteCtrl replyMsg,
            BusinessComponentContext context) {

        // 遠隔制御開始処理（応答）パラメータ
        ReplyMACSAirconRemoteCtrlStartParamBO remoteCtrlStartBO
                = (ReplyMACSAirconRemoteCtrlStartParamBO)
                context.get(ReplyMACSAirconRemoteCtrlStartParamBO.PARAM_KEY);
        //CWK2-0011SP 追加開始
        // 運転状態グループID取得処理（応答）パラメータ
        ReplyMACSAirconOpeStatGroupIdGetParamBO opeStatGroupIdGetBO
                = (ReplyMACSAirconOpeStatGroupIdGetParamBO)
                context.get(ReplyMACSAirconOpeStatGroupIdGetParamBO.PARAM_KEY);
        //CWK2-0011SP 追加終了
        // 運転状態取得開始要求処理（応答）パラメータ
        ReplyMACSAirconOpeStatGetStartReqParamBO opeStatGetStartReqBO
                = (ReplyMACSAirconOpeStatGetStartReqParamBO)
                context.get(ReplyMACSAirconOpeStatGetStartReqParamBO.PARAM_KEY);

        //CWK2-0011SP 修正開始
//      // ステータス（正常）
//      replyMsg.setStat(ResStartRemoteCtrl.STAT_SUCCESS);
        // ステータス
        if (ResStartRemoteCtrl.STAT_SUCCESS.equals(remoteCtrlStartBO.getStatus())
            && ResStartRemoteCtrl.STAT_SUCCESS.equals(opeStatGroupIdGetBO.getStatus())
            && (opeStatGetStartReqBO.getStatus() == null
                || ResStartRemoteCtrl.STAT_SUCCESS.equals(opeStatGetStartReqBO.getStatus()))) {
            // 正常
            replyMsg.setStat(ResStartRemoteCtrl.STAT_SUCCESS);

        } else {
            //CWK2-0228PT2 修正開始
//            if (opeStatGroupIdGetBO.isRequestLimitFlg()) {
            if (opeStatGroupIdGetBO.isRequestLimitFlg()
                    || opeStatGroupIdGetBO.getOpeStatKomokuKekka() == IOpeStatGetInfo.OPESTATKOMOKU_KEKKA_NASHI) {
            //CWK2-0228PT2 修正終了
                // 正常
                replyMsg.setStat(ResStartRemoteCtrl.STAT_SUCCESS);

            } else {
                // 異常
                replyMsg.setStat(ResStartRemoteCtrl.STAT_ERROR);
            }
        }
        //CWK2-0011SP 修正終了
        // エラー内容
        // 遠隔制御開始処理（応答）パラメータ
        //CWK2-0228PT2 修正開始
//        setErrorNaiyo(replyMsg, remoteCtrlStartBO);
        if (opeStatGroupIdGetBO.getOpeStatKomokuKekka() == IOpeStatGetInfo.OPESTATKOMOKU_KEKKA_NASHI) {
            remoteCtrlStartBO.setErrorNaiyo(ResStartRemoteCtrl.ERRORNAIYO_REQUEST_OVER_MACS);
            setErrorNaiyo(replyMsg, remoteCtrlStartBO);
        } else {
            setErrorNaiyo(replyMsg, remoteCtrlStartBO);
        }
        //CWK2-0228PT2 修正終了
        //CWK2-0011SP 追加開始
        // 運転状態グループID取得処理（応答）パラメータ
        setErrorNaiyo(replyMsg, opeStatGroupIdGetBO);
        //CWK2-0011SP 追加終了
        // 運転状態取得開始要求処理（応答）パラメータ
        setErrorNaiyo(replyMsg, opeStatGetStartReqBO);
        if (replyMsg.getErrorNaiyo() == null) {
            // エラー内容（正常）
            replyMsg.setErrorNaiyo(ResStartRemoteCtrl.ERRORNAIYO_SUCCESS);
        }

        // 要求管理ID
        if (remoteCtrlStartBO.getYoukyukId() != NullValueConstants.LONG_NULL) {
            replyMsg.setYoukyukId(StringUtil.leftPadding(
                Long.toString(remoteCtrlStartBO.getYoukyukId()), "0", 16));
        } else {
            replyMsg.setYoukyukId(null);
        }
        // 定間隔計測管理ID（未設定）
        // 運転状態グループID
        //CWK2-0011SP 修正開始
//      if (opeStatGetStartReqBO.getUntngId() != NullValueConstants.LONG_NULL) {
//          replyMsg.setUntngId(StringUtil.leftPadding(
//              Long.toString(opeStatGetStartReqBO.getUntngId()), "0", 16));
        if (opeStatGroupIdGetBO.getUntngId() != NullValueConstants.LONG_NULL) {
            replyMsg.setUntngId(StringUtil.leftPadding(
                Long.toString(opeStatGroupIdGetBO.getUntngId()), "0", 16));
        //CWK2-0011SP 修正終了
        } else {
            replyMsg.setUntngId(null);
        }
        // 遠隔制御設定ID
        if (remoteCtrlStartBO.getEnkseId() != NullValueConstants.LONG_NULL) {
            replyMsg.setEnkseId(StringUtil.leftPadding(
                Long.toString(remoteCtrlStartBO.getEnkseId()), "0", 16));
        } else {
            replyMsg.setEnkseId(null);
        }
    }


    /**
     * <p>[概 要] クライアント応答電文にエラー内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param replyMsg RMI応答電文
     * @param replayParam コンポーネントパラメータ応答電文
     */
    private void setErrorNaiyo(ResStartRemoteCtrl replyMsg,
            AbstractMACSAirconRemoteCtrlComponentReplyParamBO replayParam) {

        if (replayParam.getErrorNaiyo() != null
                && replayParam.getErrorNaiyo() != ResStartRemoteCtrl.ERRORNAIYO_SUCCESS) {
            // エラー内容
            replyMsg.setErrorNaiyo(replayParam.getErrorNaiyo());
        }
    }
}
/*
 * $Log: MainteAcceptRemoteCtrlStartReqProcBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
