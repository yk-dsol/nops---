package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.AbstractMACSAirconRemoteCtrlRequestMsgBO;
//CWK2-0228PT2 追加開始
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.IOpeStatGetInfo;
//CWK2-0228PT2 追加終了
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.MACSAirconRemoteCtrlInitScrDispReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.MACSAirconRemoteCtrlInitScrDispReqMsgBO;
import jp.co.ntt_f.ops.message.mdb.equipinfoget.regintmeasreq.regintmeasreq.EndReqBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasreq.regintmeasreq.EndReqAcceptBC;
import jp.co.ntt_f.ops.operation.common.bizcomponent.util.SendJmsQueueBC;
import jp.co.ntt_f.ops.operation.common.bizcomponent.util.SendJmsQueueBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 画面初期表示処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/10 CWK2-0011 SP 対応。</p>
 * <p>[履 歴] 2006/08/22 CWK2-0228 PT2 対応。</p>
 * <p>[履 歴] 2007/12/10 v3_2-365 変更。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 * @author 2006/04/10 伊藤 正顕 CWK2-0011 SP 故障対応
 * @author 2006/08/22 瀧宮 善正 CWK2-0228 PT2 故障対応
 * @author 2007/12/10 原口 雅則 v3_2-365 変更
 */
public final class MACASAirconRemoteCtrlScrInitDispCtrlBT
        extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MACASAirconRemoteCtrlScrInitDispCtrlBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(MACASAirconRemoteCtrlScrInitDispCtrlBT.class);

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
     * 接続の取得に失敗した場合に出力する画面用のメッセージ ID です。
     */
    private static final String C_CONNECTION_TIMEOUT_ERROR = "CZ00108";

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
    public MACASAirconRemoteCtrlScrInitDispCtrlBT() {

        super();
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext ビジネスコンポネントコンテキスト
     */
    public MACASAirconRemoteCtrlScrInitDispCtrlBT(BusinessComponentContext componentContext) {

        super(componentContext);
    }


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] 画面初期表示処理を実行します。</p>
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
        // クライアント要求電文
        MACSAirconRemoteCtrlInitScrDispReqMsgBO req
                = (MACSAirconRemoteCtrlInitScrDispReqMsgBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // クライアント応答電文
        MACSAirconRemoteCtrlInitScrDispReplyMsgBO reply
                = (MACSAirconRemoteCtrlInitScrDispReplyMsgBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

        if (MHH.isDebug()) {
            MHH.debug("画面初期表示処理（開始）");
        }

        // リトライポイント０
        //CWK2-0011SP 修正開始
//      if (retryPoint == 0) {
        if (retryPoint <= 0) {
        //CWK2-0011SP 修正終了
            try {
                // ＤＢコネクション
                conn = dscProxy.getDBConnection(req.getOpcSbtCd());
                if (conn == null) {
                    // システム異常ログ
                    writeFatalLog(context);

                    // 応答電文
                    reply.setDialogMessageId(C_CONNECTION_TIMEOUT_ERROR);
                    reply.setDialogMessage(MessageHandlerUtil.getMessage(C_CONNECTION_TIMEOUT_ERROR));
                    // 処理ステータス「異常」
                    reply.setProcessResult(ProcessResultConstants.ERROR);
                    context.put(ICsMessage.RESPONSE_MESSAGE_KEY, reply);

                    throw new EscapeBusinessComponentException();
                }
                context.put(DB_CONNECTION_KEY, conn);

                /*
                 * 要求管理レコード等の削除処理
                 */
                requestDelReq(req, conn, context);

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

                /*
                 * 画面初期表示処理
                 */
                // 要求パラメータ
                ReqMACSAirconScrInitDispParamBO reqMACSAirconScrInitDispParamBO
                        = new ReqMACSAirconScrInitDispParamBO(req);
                context.put(ReqMACSAirconScrInitDispParamBO.PARAM_KEY,
                        reqMACSAirconScrInitDispParamBO);
                // 応答パラメータ
                ReplyMACSAirconScrInitDispParamBO replyMACSAirconScrInitDispParamBO
                        = new ReplyMACSAirconScrInitDispParamBO();
                context.put(ReplyMACSAirconScrInitDispParamBO.PARAM_KEY,
                        replyMACSAirconScrInitDispParamBO);
                // コンポーネント実行
                doMACSAirconScrInitDisp(reqMACSAirconScrInitDispParamBO,
                        replyMACSAirconScrInitDispParamBO, context);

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

                if (MHH.isDebug()) {
                    MHH.debug("画面初期表示処理（終了）");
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
        // リトライポイント１
        if (retryPoint <= 1) {
            try {
                // ＤＢコネクション
                conn = dscProxy.getDBConnection(req.getOpcSbtCd());
                if (conn == null) {
                    // システム異常ログ
                    writeFatalLog(context);

                    // 応答電文
                    reply.setDialogMessageId(C_CONNECTION_TIMEOUT_ERROR);
                    reply.setDialogMessage(MessageHandlerUtil.getMessage(C_CONNECTION_TIMEOUT_ERROR));
                    // 処理ステータス「異常」
                    reply.setProcessResult(ProcessResultConstants.ERROR);
                    context.put(ICsMessage.RESPONSE_MESSAGE_KEY, reply);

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

                if (MHH.isDebug()) {
                    MHH.debug("画面初期表示処理（終了）");
                }
            }
        }

        if (!dbProblemRetryFlg) {
            //リトライポイント
            retryPoint = 2;
            //ビジネスコンポーネントコンテキスト退避
            businessComponentContextStock = (BusinessComponentContext) context.clone();
        }
        //CWK2-0011SP 修正終了

        //CWK2-0011SP 修正開始
        //// リトライポイント１
        //if (retryPoint == 1) {
        // リトライポイント２
        if (retryPoint <= 2) {
        //CWK2-0011SP 修正終了
            try {
                // ＤＢコネクション
                conn = dscProxy.getDBConnection(req.getOpcSbtCd());
                if (conn == null) {
                    // システム異常ログ
                    writeFatalLog(context);

                    // 応答電文
                    reply.setDialogMessageId(C_CONNECTION_TIMEOUT_ERROR);
                    reply.setDialogMessage(MessageHandlerUtil.getMessage(C_CONNECTION_TIMEOUT_ERROR));
                    // 処理ステータス「異常」
                    reply.setProcessResult(ProcessResultConstants.ERROR);
                    context.put(ICsMessage.RESPONSE_MESSAGE_KEY, reply);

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

                //CWK2-0011SP 修正開始
                /*
                 * 運転状態取得処理
                 */
                // 要求パラメータ
                ReqMACSAirconOpeStatGetParamBO reqMACSAirconOpeStatGetParamBO
                        = new ReqMACSAirconOpeStatGetParamBO(req);
                context.put(ReqMACSAirconOpeStatGetParamBO.PARAM_KEY,
                        reqMACSAirconOpeStatGetParamBO);
                // 応答パラメータ
                ReplyMACSAirconOpeStatGetParamBO replyMACSAirconOpeStatGetParamBO
                        = new ReplyMACSAirconOpeStatGetParamBO();
                context.put(ReplyMACSAirconOpeStatGetParamBO.PARAM_KEY,
                        replyMACSAirconOpeStatGetParamBO);
                // コンポーネント実行
                doMACSAirconOpeStatGet(reqMACSAirconOpeStatGetParamBO,
                        replyMACSAirconOpeStatGetParamBO, context);
                //CWK2-0011SP 修正終了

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

                if (MHH.isDebug()) {
                    MHH.debug("画面初期表示処理（終了）");
                }
            }
        }

        if (!dbProblemRetryFlg) {
            //リトライポイント
            //CWK2-0011SP 行修正
            //retryPoint = 2;
            retryPoint = 3;
            //ビジネスコンポーネントコンテキスト退避
            businessComponentContextStock = (BusinessComponentContext) context.clone();
        }

        //CWK2-0011SP 修正開始
        //// リトライポイント２
        //if (retryPoint == 2) {
        // リトライポイント３
        if (retryPoint <= 3) {
        //CWK2-0011SP 修正終了
            try {
                // ＤＢコネクション
                conn = dscProxy.getDBConnection(req.getOpcSbtCd());
                if (conn == null) {
                    // システム異常ログ
                    writeFatalLog(context);

                    // 応答電文
                    reply.setDialogMessageId(C_CONNECTION_TIMEOUT_ERROR);
                    reply.setDialogMessage(MessageHandlerUtil.getMessage(C_CONNECTION_TIMEOUT_ERROR));
                    // 処理ステータス「異常」
                    reply.setProcessResult(ProcessResultConstants.ERROR);
                    context.put(ICsMessage.RESPONSE_MESSAGE_KEY, reply);

                    throw new EscapeBusinessComponentException();
                }
                context.put(DB_CONNECTION_KEY, conn);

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

                if (MHH.isDebug()) {
                    MHH.debug("画面初期表示処理（終了）");
                }
            }
        }

        if (!dbProblemRetryFlg) {
            //リトライポイント
            //CWK2-0011SP 行修正
            //retryPoint = 3;
            retryPoint = 4;
            //ビジネスコンポーネントコンテキスト退避
            businessComponentContextStock = (BusinessComponentContext) context.clone();
        }

        //CWK2-0011SP 修正開始
        //// リトライポイント３
        //if (retryPoint == 3) {
        // リトライポイント４
        if (retryPoint <= 4) {
        //CWK2-0011SP 修正終了
            try {
                // ＤＢコネクション
                conn = dscProxy.getDBConnection(req.getOpcSbtCd());
                if (conn == null) {
                    // システム異常ログ
                    writeFatalLog(context);

                    // 応答電文
                    reply.setDialogMessageId(C_CONNECTION_TIMEOUT_ERROR);
                    reply.setDialogMessage(MessageHandlerUtil.getMessage(C_CONNECTION_TIMEOUT_ERROR));
                    // 処理ステータス「異常」
                    reply.setProcessResult(ProcessResultConstants.ERROR);
                    context.put(ICsMessage.RESPONSE_MESSAGE_KEY, reply);

                    throw new EscapeBusinessComponentException();
                }
                context.put(DB_CONNECTION_KEY, conn);

                //CWK2-0011SP 修正開始
//              /*
//               * 運転状態取得処理
//               */
//              // 要求パラメータ
//              ReqMACSAirconOpeStatGetParamBO reqMACSAirconOpeStatGetParamBO
//                      = new ReqMACSAirconOpeStatGetParamBO(req);
//              context.put(ReqMACSAirconOpeStatGetParamBO.PARAM_KEY,
//                      reqMACSAirconOpeStatGetParamBO);
//              // 応答パラメータ
//              ReplyMACSAirconOpeStatGetParamBO replyMACSAirconOpeStatGetParamBO
//                      = new ReplyMACSAirconOpeStatGetParamBO();
//              context.put(ReplyMACSAirconOpeStatGetParamBO.PARAM_KEY,
//                      replyMACSAirconOpeStatGetParamBO);
//              // コンポーネント実行
//              doMACSAirconOpeStatGet(reqMACSAirconOpeStatGetParamBO,
//                      replyMACSAirconOpeStatGetParamBO, context);
                //CWK2-0011SP 修正終了

                /*
                 * ＭＡＣＳ空調温度設定値取得処理
                 */
                // 要求パラメータ
                ReqMACSAirconTemptSetupValGetParamBO reqMACSAirconTemptSetupValGetParamBO
                        = new ReqMACSAirconTemptSetupValGetParamBO(req);
                context.put(ReqMACSAirconTemptSetupValGetParamBO.PARAM_KEY,
                        reqMACSAirconTemptSetupValGetParamBO);
                // 応答パラメータ
                ReplyMACSAirconTemptSetupValGetParamBO replyMACSAirconTemptSetupValGetParamBO
                        = new ReplyMACSAirconTemptSetupValGetParamBO();
                context.put(ReplyMACSAirconTemptSetupValGetParamBO.PARAM_KEY,
                        replyMACSAirconTemptSetupValGetParamBO);
                // コンポーネント実行
                doMACSAirconTemptSetupValGet(reqMACSAirconTemptSetupValGetParamBO,
                        replyMACSAirconTemptSetupValGetParamBO, context);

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

                if (MHH.isDebug()) {
                    MHH.debug("画面初期表示処理（終了）");
                }
            }
        }

        // 結果を設定
        setResult(reply, context);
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

        AbstractCsMessage req
                = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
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

        AbstractCsMessage req
                = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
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

        // クライアント要求電文
        MACSAirconRemoteCtrlInitScrDispReqMsgBO reqMsg
                = (MACSAirconRemoteCtrlInitScrDispReqMsgBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // クライアント応答電文
        MACSAirconRemoteCtrlInitScrDispReplyMsgBO replyMsg
                = (MACSAirconRemoteCtrlInitScrDispReplyMsgBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

        // 要求パラメータ
        // 画面ID
        reqParamBO.setGamenId(reqMsg.getGamenId());
        // セッションID
        reqParamBO.setSessId(reqMsg.getSessionId());
        // 制御用ユーザＩＤ
        reqParamBO.setCtrlUserId(reqMsg.getCtrlUserId());
        // 制御用担当者名
        reqParamBO.setCtrlTantouNm(reqMsg.getCtrlUserNm());
        // 制御用会社名称
        reqParamBO.setCtrlKaiNm(reqMsg.getCtrlCompNm());
        // 制御用部署名称
        reqParamBO.setCtrlBunmNm(reqMsg.getCtrlUserBumnNm());
        // 保守Web識別フラグ
        reqParamBO.setHwebFlg(reqMsg.getHwebFlg());
        // 起動元区分（画面初期表示処理）
        reqParamBO.setStartKbn(AbstractMACSAirconRemoteCtrlRequestMsgBO.STARTKBN_INITSCRDISP);
        // 監視装置ID
        reqParamBO.setSotiId(reqMsg.getSotiId());
        // 端末種別名称
        reqParamBO.setTermSbtNm(reqMsg.getTermKindName());
        // 要求管理ID（未設定）

        try {
            // コンポーネント
            MACSAirconRemoteCtrlStartBC bc = new MACSAirconRemoteCtrlStartBC(context);
            bc.action();
        } catch (EscapeBusinessComponentException e) {
            // 処理結果（異常）
            replyMsg.setProcessResult(ProcessResultConstants.ERROR);
            // ダイアログメッセージID
            replyMsg.setDialogMessageId(replyParamBO.getDialogMessageId());
            // メッセージ
            replyMsg.setDialogMessage(replyParamBO.getDialogMessage());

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

        // クライアント要求電文
        MACSAirconRemoteCtrlInitScrDispReqMsgBO reqMsg
                = (MACSAirconRemoteCtrlInitScrDispReqMsgBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // クライアント応答電文
        MACSAirconRemoteCtrlInitScrDispReplyMsgBO replyMsg
                = (MACSAirconRemoteCtrlInitScrDispReplyMsgBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
        // 遠隔制御開始処理（応答）パラメータ
        ReplyMACSAirconRemoteCtrlStartParamBO remoteCtrlStartBO
                = (ReplyMACSAirconRemoteCtrlStartParamBO) context.get(ReplyMACSAirconRemoteCtrlStartParamBO.PARAM_KEY);

        // 要求パラメータ
        // 画面ID
        reqParamBO.setGamenId(reqMsg.getGamenId());
        // セッションID
        reqParamBO.setSessId(reqMsg.getSessionId());
        // 保守Web識別フラグ
        reqParamBO.setHwebFlg(reqMsg.getHwebFlg());
        // 監視装置ID
        reqParamBO.setSotiId(reqMsg.getSotiId());
        // 要求管理ID
        reqParamBO.setYoukyukId(remoteCtrlStartBO.getYoukyukId());

        try {
            // コンポーネント
            MACSAirconOpeStatGroupIdGetBC bc = new MACSAirconOpeStatGroupIdGetBC(context);
            bc.action();

            // 要求数制限有無フラグ
            replyMsg.setRequestLimitFlg(replyParamBO.isRequestLimitFlg());
            //CWK2-0228PT2 追加開始
            replyMsg.setOpeStatKomokuKekka(replyParamBO.getOpeStatKomokuKekka());
            //CWK2-0228PT2 追加終了

        } catch (EscapeBusinessComponentException e) {
            // 処理結果（異常）
            replyMsg.setProcessResult(ProcessResultConstants.ERROR);
            // ダイアログメッセージID
            replyMsg.setDialogMessageId(replyParamBO.getDialogMessageId());
            // メッセージ
            replyMsg.setDialogMessage(replyParamBO.getDialogMessage());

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

        // クライアント要求電文
        MACSAirconRemoteCtrlInitScrDispReqMsgBO reqMsg
                = (MACSAirconRemoteCtrlInitScrDispReqMsgBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // クライアント応答電文
        MACSAirconRemoteCtrlInitScrDispReplyMsgBO replyMsg
                = (MACSAirconRemoteCtrlInitScrDispReplyMsgBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

        //CWK2-0011SP 修正開始
        //// 遠隔制御開始処理（応答）パラメータ
        //ReplyMACSAirconRemoteCtrlStartParamBO remoteCtrlStartBO
        //       = (ReplyMACSAirconRemoteCtrlStartParamBO) context.get(ReplyMACSAirconRemoteCtrlStartParamBO.PARAM_KEY);

        // 運転状態グループID取得処理（応答）パラメータ
        ReplyMACSAirconOpeStatGroupIdGetParamBO opeStatGroupIdGet
                = (ReplyMACSAirconOpeStatGroupIdGetParamBO)
                context.get(ReplyMACSAirconOpeStatGroupIdGetParamBO.PARAM_KEY);
        //CWK2-0011SP 修正終了

        //CWK2-0011SP 修正開始
//        // 要求パラメータ
//        // 画面ID
//        reqParamBO.setGamenId(reqMsg.getGamenId());
//        // セッションID
//        reqParamBO.setSessId(reqMsg.getSessionId());
//        // 保守Web識別フラグ
//        reqParamBO.setHwebFlg(reqMsg.getHwebFlg());
//        // 監視装置ID
//        reqParamBO.setSotiId(reqMsg.getSotiId());
//        // 要求管理ID
//        reqParamBO.setYoukyukId(remoteCtrlStartBO.getYoukyukId());
//
//        try {
//            // コンポーネント
//            MACSAirconOpeStatGetStartReqBC bc = new MACSAirconOpeStatGetStartReqBC(context);
//            bc.action();
//        } catch (EscapeBusinessComponentException e) {
//            // 処理結果（異常）
//            replyMsg.setProcessResult(ProcessResultConstants.ERROR);
//            // ダイアログメッセージID
//            replyMsg.setDialogMessageId(replyParamBO.getDialogMessageId());
//            // メッセージ
//            replyMsg.setDialogMessage(replyParamBO.getDialogMessage());
//
//            throw e;
//        }

        //CWK2-0228PT2 修正開始
//        if (ProcessResultConstants.NORMAL.equals(opeStatGroupIdGet.getProcessResult())
//            && !opeStatGroupIdGet.isRequestLimitFlg()) {
//        // 処理結果が正常かつ装置要求数制限無の場合
        if (ProcessResultConstants.NORMAL.equals(opeStatGroupIdGet.getProcessResult())
                && !opeStatGroupIdGet.isRequestLimitFlg()
                && opeStatGroupIdGet.getOpeStatKomokuKekka() == IOpeStatGetInfo.OPESTATKOMOKU_KEKKA_ARI) {
        // 処理結果が正常かつ装置要求数制限無かつ運転状態有の場合
        //CWK2-0228PT2 修正終了

            // 要求パラメータ
            // 画面ID
            reqParamBO.setGamenId(reqMsg.getGamenId());
            // セッションID
            reqParamBO.setSessId(reqMsg.getSessionId());
            // 保守Web識別フラグ
            reqParamBO.setHwebFlg(reqMsg.getHwebFlg());
            // 監視装置ID
            reqParamBO.setSotiId(reqMsg.getSotiId());
            // 運転状態グループID
            reqParamBO.setUntngId(opeStatGroupIdGet.getUntngId());

            try {
                // コンポーネント
                MACSAirconOpeStatGetStartReqBC bc = new MACSAirconOpeStatGetStartReqBC(context);
                bc.action();
            } catch (EscapeBusinessComponentException e) {
                // 処理結果（異常）
                replyMsg.setProcessResult(ProcessResultConstants.ERROR);
                // ダイアログメッセージID
                replyMsg.setDialogMessageId(replyParamBO.getDialogMessageId());
                // メッセージ
                replyMsg.setDialogMessage(replyParamBO.getDialogMessage());

                throw e;
            }
        }
        //CWK2-0011SP 修正終了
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

        // クライアント要求電文
        MACSAirconRemoteCtrlInitScrDispReqMsgBO reqMsg
                = (MACSAirconRemoteCtrlInitScrDispReqMsgBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // クライアント応答電文
        MACSAirconRemoteCtrlInitScrDispReplyMsgBO replyMsg
                = (MACSAirconRemoteCtrlInitScrDispReplyMsgBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
        // 遠隔制御開始処理（応答）パラメータ
        ReplyMACSAirconRemoteCtrlStartParamBO remoteCtrlStartBO
                = (ReplyMACSAirconRemoteCtrlStartParamBO) context.get(ReplyMACSAirconRemoteCtrlStartParamBO.PARAM_KEY);

        // 要求パラメータ
        // 画面ID
        reqParamBO.setGamenId(reqMsg.getGamenId());
        // セッションID
        reqParamBO.setSessId(reqMsg.getSessionId());
        // 要求管理ID
        reqParamBO.setYoukyukId(remoteCtrlStartBO.getYoukyukId());
        // 監視装置ID
        reqParamBO.setSotiId(reqMsg.getSotiId());
        // ゾーン番号
        reqParamBO.setZoneNo(reqMsg.getZoneNo());
        // 保守Web識別フラグ
        reqParamBO.setHwebFlg(reqMsg.getHwebFlg());
        // 装置区分CD
        reqParamBO.setSotikbnCd(reqMsg.getSotikbnCd());

        try {
            // コンポーネント
            MACSAirconTemptSetupValGetStartReqBC bc
                    = new MACSAirconTemptSetupValGetStartReqBC(context);
            bc.action();
        } catch (EscapeBusinessComponentException e) {
            // 処理結果（異常）
            replyMsg.setProcessResult(ProcessResultConstants.ERROR);
            // ダイアログメッセージID
            replyMsg.setDialogMessageId(replyParamBO.getDialogMessageId());
            // メッセージ
            replyMsg.setDialogMessage(replyParamBO.getDialogMessage());

            throw e;
        }
    }


    /**
     * <p>[概 要] 運転状態取得処理を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqParamBO 運転状態取得処理（要求）パラメータ
     * @param replyParamBO 運転状態取得処理（応答）パラメータ
     * @param context ビジネスコンポネントコンテキスト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void doMACSAirconOpeStatGet(ReqMACSAirconOpeStatGetParamBO reqParamBO,
            ReplyMACSAirconOpeStatGetParamBO replyParamBO,
            BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        // クライアント要求電文
        MACSAirconRemoteCtrlInitScrDispReqMsgBO reqMsg
                = (MACSAirconRemoteCtrlInitScrDispReqMsgBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // クライアント応答電文
        MACSAirconRemoteCtrlInitScrDispReplyMsgBO replyMsg
                = (MACSAirconRemoteCtrlInitScrDispReplyMsgBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
        //CWK2-0011SP 修正開始
//        // 運転状態取得開始要求処理（応答）パラメータ
//        ReplyMACSAirconOpeStatGetStartReqParamBO opeStatGetStartReq
//                = (ReplyMACSAirconOpeStatGetStartReqParamBO)
//                context.get(ReplyMACSAirconOpeStatGetStartReqParamBO.PARAM_KEY);

        // 運転状態グループID取得処理（応答）パラメータ
        ReplyMACSAirconOpeStatGroupIdGetParamBO opeStatGroupIdGet
                = (ReplyMACSAirconOpeStatGroupIdGetParamBO)
                context.get(ReplyMACSAirconOpeStatGroupIdGetParamBO.PARAM_KEY);
        //CWK2-0011SP 修正終了

        //CWK2-0011SP 修正開始
//        // 要求パラメータ
//        // 画面ID
//        reqParamBO.setGamenId(reqMsg.getGamenId());
//        // セッションID
//        reqParamBO.setSessId(reqMsg.getSessionId());
//        // 監視装置ID
//        reqParamBO.setSotiId(reqMsg.getSotiId());
//        // 運転状態グループID
//        //CWK2-0011SP 行修正
//        //reqParamBO.setUntngId(opeStatGetStartReq.getUntngId());
//        reqParamBO.setUntngId(opeStatGroupIdGet.getUntngId());
//
//        try {
//            // コンポーネント
//            MACSAirconOpeStatGetBC bc = new MACSAirconOpeStatGetBC(context);
//            bc.action();
//        } catch (EscapeBusinessComponentException e) {
//            // 処理結果（異常）
//            replyMsg.setProcessResult(ProcessResultConstants.ERROR);
//            // ダイアログメッセージID
//            replyMsg.setDialogMessageId(replyParamBO.getDialogMessageId());
//            // メッセージ
//            replyMsg.setDialogMessage(replyParamBO.getDialogMessage());
//
//            throw e;
//        }

        //CWK2-0228PT2 修正開始
//        if (ProcessResultConstants.NORMAL.equals(opeStatGroupIdGet.getProcessResult())
//            && !opeStatGroupIdGet.isRequestLimitFlg()) {
//            // 処理結果が正常かつ装置要求数制限無の場合
        if (ProcessResultConstants.NORMAL.equals(opeStatGroupIdGet.getProcessResult())
                && !opeStatGroupIdGet.isRequestLimitFlg()
                && opeStatGroupIdGet.getOpeStatKomokuKekka() == IOpeStatGetInfo.OPESTATKOMOKU_KEKKA_ARI) {
        // 処理結果が正常かつ装置要求数制限無かつ運転状態有の場合
        //CWK2-0228PT2 修正終了

            // 要求パラメータ
            // 画面ID
            reqParamBO.setGamenId(reqMsg.getGamenId());
            // セッションID
            reqParamBO.setSessId(reqMsg.getSessionId());
            // 監視装置ID
            reqParamBO.setSotiId(reqMsg.getSotiId());
            // 運転状態グループID
            //CWK2-0011SP 行修正
            //reqParamBO.setUntngId(opeStatGetStartReq.getUntngId());
            reqParamBO.setUntngId(opeStatGroupIdGet.getUntngId());

            try {
                // コンポーネント
                MACSAirconOpeStatGetBC bc = new MACSAirconOpeStatGetBC(context);
                bc.action();
            } catch (EscapeBusinessComponentException e) {
                // 処理結果（異常）
                replyMsg.setProcessResult(ProcessResultConstants.ERROR);
                // ダイアログメッセージID
                replyMsg.setDialogMessageId(replyParamBO.getDialogMessageId());
                // メッセージ
                replyMsg.setDialogMessage(replyParamBO.getDialogMessage());

                throw e;
            }
        }
        //CWK2-0011SP 修正終了
    }


    /**
     * <p>[概 要] ＭＡＣＳ空調温度設定値取得処理を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqParamBO ＭＡＣＳ空調温度設定値取得処理（要求）パラメータ
     * @param replyParamBO ＭＡＣＳ空調温度設定値取得処理（応答）パラメータ
     * @param context ビジネスコンポネントコンテキスト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void doMACSAirconTemptSetupValGet(
            ReqMACSAirconTemptSetupValGetParamBO reqParamBO,
            ReplyMACSAirconTemptSetupValGetParamBO replyParamBO,
            BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        // クライアント要求電文
        MACSAirconRemoteCtrlInitScrDispReqMsgBO reqMsg
                = (MACSAirconRemoteCtrlInitScrDispReqMsgBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // クライアント応答電文
        MACSAirconRemoteCtrlInitScrDispReplyMsgBO replyMsg
                = (MACSAirconRemoteCtrlInitScrDispReplyMsgBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
        // ＭＡＣＳ空調温度設定値取得開始要求処理（応答）パラメータ
        ReplyMACSAirconTemptSetupValGetStartReqParamBO temptSetupValGetStartReqBO
                = (ReplyMACSAirconTemptSetupValGetStartReqParamBO)
                context.get(ReplyMACSAirconTemptSetupValGetStartReqParamBO.PARAM_KEY);

        // 要求パラメータ
        // 画面ID
        reqParamBO.setGamenId(reqMsg.getGamenId());
        // セッションID
        reqParamBO.setSessId(reqMsg.getSessionId());
        // 温度情報グループID
        reqParamBO.setOndgId(temptSetupValGetStartReqBO.getOndgId());

        try {
            // コンポーネント
            MACSAirconTemptSetupValGetBC bc
                    = new MACSAirconTemptSetupValGetBC(context);
            bc.action();
        } catch (EscapeBusinessComponentException e) {
            // 処理結果（異常）
            replyMsg.setProcessResult(ProcessResultConstants.ERROR);
            // ダイアログメッセージID
            replyMsg.setDialogMessageId(replyParamBO.getDialogMessageId());
            // メッセージ
            replyMsg.setDialogMessage(replyParamBO.getDialogMessage());

            throw e;
        }
    }


    /**
     * <p>[概 要] 画面初期表示処理を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqParamBO 画面初期表示処理（要求）パラメータ
     * @param replyParamBO 画面初期表示処理（応答）パラメータ
     * @param context ビジネスコンポネントコンテキスト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void doMACSAirconScrInitDisp(
            ReqMACSAirconScrInitDispParamBO reqParamBO,
            ReplyMACSAirconScrInitDispParamBO replyParamBO,
            BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        // クライアント要求電文
        MACSAirconRemoteCtrlInitScrDispReqMsgBO reqMsg
                = (MACSAirconRemoteCtrlInitScrDispReqMsgBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // クライアント応答電文
        MACSAirconRemoteCtrlInitScrDispReplyMsgBO replyMsg
                = (MACSAirconRemoteCtrlInitScrDispReplyMsgBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
        // 遠隔制御開始処理（応答）パラメータ
        ReplyMACSAirconRemoteCtrlStartParamBO remoteCtrlStartBO
                = (ReplyMACSAirconRemoteCtrlStartParamBO) context.get(ReplyMACSAirconRemoteCtrlStartParamBO.PARAM_KEY);

        // 要求パラメータ
        // 画面ID
        reqParamBO.setGamenId(reqMsg.getGamenId());
        // セッションID
        reqParamBO.setSessId(reqMsg.getSessionId());
        // 要求管理ID
        reqParamBO.setYoukyukId(remoteCtrlStartBO.getYoukyukId());
        // 監視装置ID
        reqParamBO.setSotiId(reqMsg.getSotiId());
        // 起動元区分（画面初期表示処理）
        reqParamBO.setStartKbn(AbstractMACSAirconRemoteCtrlRequestMsgBO.STARTKBN_INITSCRDISP);

        try {
            // コンポーネント
            MACSAirconScrInitDispBC bc
                    = new MACSAirconScrInitDispBC(context);
            bc.action();
        } catch (EscapeBusinessComponentException e) {
            // 処理結果（異常）
            replyMsg.setProcessResult(ProcessResultConstants.ERROR);
            // ダイアログメッセージID
            replyMsg.setDialogMessageId(replyParamBO.getDialogMessageId());
            // メッセージ
            replyMsg.setDialogMessage(replyParamBO.getDialogMessage());

            throw e;
        }
    }


    /**
     * <p>[概 要] 結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param replyMsg クライアント応答電文
     * @param context コンテキスト
     */
    private void setResult(MACSAirconRemoteCtrlInitScrDispReplyMsgBO replyMsg,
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
        // ＭＡＣＳ空調温度設定値取得開始要求処理（応答）パラメータ
        ReplyMACSAirconTemptSetupValGetStartReqParamBO temptSetupValGetStartReqBO
                = (ReplyMACSAirconTemptSetupValGetStartReqParamBO)
                context.get(ReplyMACSAirconTemptSetupValGetStartReqParamBO.PARAM_KEY);
        // 運転状態取得処理（応答）パラメータ
        ReplyMACSAirconOpeStatGetParamBO opeStatGetBO
                = (ReplyMACSAirconOpeStatGetParamBO)
                context.get(ReplyMACSAirconOpeStatGetParamBO.PARAM_KEY);
        // ＭＡＣＳ空調温度設定値取得処理（応答）パラメータ
        ReplyMACSAirconTemptSetupValGetParamBO temptSetupValGetBO
                = (ReplyMACSAirconTemptSetupValGetParamBO)
                context.get(ReplyMACSAirconTemptSetupValGetParamBO.PARAM_KEY);
        // 画面初期表示処理（応答）パラメータ
        ReplyMACSAirconScrInitDispParamBO scrInitDispBO
                = (ReplyMACSAirconScrInitDispParamBO)
                context.get(ReplyMACSAirconScrInitDispParamBO.PARAM_KEY);

        // 処理結果（正常）
        replyMsg.setProcessResult(ProcessResultConstants.NORMAL);
        // ダイアログメッセージID、ダイアログメッセージ
        // 遠隔制御開始処理（応答）パラメータ
        setDialogMessage(replyMsg, remoteCtrlStartBO);
        //CWK2-0011SP 追加開始
        // 運転状態グループID取得処理（応答）パラメータ
        setDialogMessage(replyMsg, opeStatGroupIdGetBO);
        //CWK2-0011SP 追加終了
        // 運転状態取得開始要求処理（応答）パラメータ
        setDialogMessage(replyMsg, opeStatGetStartReqBO);
        // ＭＡＣＳ空調温度設定値取得開始要求処理（応答）パラメータ
        setDialogMessage(replyMsg, temptSetupValGetStartReqBO);
        // 運転状態取得処理（応答）パラメータ
        setDialogMessage(replyMsg, opeStatGetBO);
        // ＭＡＣＳ空調温度設定値取得処理（応答）パラメータ
        setDialogMessage(replyMsg, temptSetupValGetBO);
        // 画面初期表示処理（応答）パラメータ
        setDialogMessage(replyMsg, scrInitDispBO);

        // 要求管理ID
        replyMsg.setYoukyukId(remoteCtrlStartBO.getYoukyukId());
        // 遠隔制御設定ID
        replyMsg.setEnkseId(remoteCtrlStartBO.getEnkseId());
        //CWK2-0011SP 修正開始
//        //要求管理ID（運転状態情報収集）
//        replyMsg.setOpeYoukyukId(opeStatGetStartReqBO.getYoukyukId());
//        // 運転状態グループID
//        replyMsg.setUntngId(opeStatGetStartReqBO.getUntngId());
        // 要求管理ID（運転状態情報収集）
        replyMsg.setOpeYoukyukId(opeStatGroupIdGetBO.getYoukyukId());
        // 運転状態グループID
        replyMsg.setUntngId(opeStatGroupIdGetBO.getUntngId());
        //CWK2-0011SP 修正終了
        // 運転状態取得結果
        replyMsg.setUntnKekka(opeStatGetBO.getUntnKekka());
        // 運転状態取得状況
        replyMsg.setUntnJyokyo(opeStatGetBO.getUntnJyokyo());
        // 運転状態取得状況メッセージ
        replyMsg.setUntnJyokyoMsg(opeStatGetBO.getUntnJyokyoMsg());
        // 採取時刻
        replyMsg.setTime(temptSetupValGetBO.getTime());
        // 運転状態情報繰り返し数
        replyMsg.setOpeStatGetGroupNum(opeStatGetBO.getOpeStatGetGroupNum());
        // 運転状態情報
        replyMsg.setOpeStatGetGroup(opeStatGetBO.getOpeStatGetGroup());
        // 運転状態項目取得結果
        replyMsg.setOpeStatKomokuKekka(opeStatGetBO.getOpeStatKomokuKekka());
        // 試験項目名称
        replyMsg.setSknkomokuNm(opeStatGetBO.getSknkomokuNm());
        // 処理番号
        replyMsg.setShoriNo(opeStatGetBO.getShoriNo());
        // 温度情報グループID
        replyMsg.setOndgId(temptSetupValGetStartReqBO.getOndgId());
        // 空調温度設定取得結果
        replyMsg.setOndoKekka(temptSetupValGetBO.getOndoKekka());
        // 代表点温度情報件数
        replyMsg.setDaihyoOndoGroupNum(temptSetupValGetBO.getDaihyoOndoGroupNum());
        // 代表点温度情報
        replyMsg.setDaihyoOndoGroup(temptSetupValGetBO.getDaihyoOndoGroup());
        // ユニット設定値情報件数
        replyMsg.setUnitSetupStatGroupNum(temptSetupValGetBO.getUnitSetupStatGroupNum());
        // ユニット設定値情報
        replyMsg.setUnitSetupStatGroup(temptSetupValGetBO.getUnitSetupStatGroup());
        // ビル表示1
        replyMsg.setBillDisp1(scrInitDispBO.getBillDisp1());
        // ビル表示2
        replyMsg.setBillDisp2(scrInitDispBO.getBillDisp2());
        // ブロック支店CD
        replyMsg.setSitenCd(scrInitDispBO.getSitenCd());
        // 県域支店CD
        replyMsg.setEigyoCd(scrInitDispBO.getEigyoCd());
        // サービスセンタCD
        replyMsg.setScCd(scrInitDispBO.getScCd());
        // ビルID
        replyMsg.setBillId(scrInitDispBO.getBillId());
        // ビル名称
        replyMsg.setBillNm(scrInitDispBO.getBillNm());
        // ビル読み仮名称
        replyMsg.setBillKnm(scrInitDispBO.getBillKnm());
        // ビルランクCD
        replyMsg.setBlrankCd(scrInitDispBO.getBlrankCd());
        // 資産管理会社CD(ビル)
        replyMsg.setSisnkaiBiCd(scrInitDispBO.getSisnkaiBiCd());
        // ブロック支店名称
        replyMsg.setSitenNm(scrInitDispBO.getSitenNm());
        // 県域支店名称
        replyMsg.setEigyoNm(scrInitDispBO.getEigyoNm());
        // サービスセンタ名称
        replyMsg.setScNm(scrInitDispBO.getScNm());
        // 資産管理会社名称(ビル)
        replyMsg.setSisnkaiBiNm(scrInitDispBO.getSisnkaiBiNm());
        // ビルランク
        replyMsg.setBlrank(scrInitDispBO.getBlrank());
        // 監視装置ID
        replyMsg.setSotiId(scrInitDispBO.getSotiId());
        // 監視装置名称(共有)
        replyMsg.setSotNm1(scrInitDispBO.getSotNm1());
        // 監視装置名称(個別)
        replyMsg.setSotNm2(scrInitDispBO.getSotNm2());
        // 号器
        replyMsg.setGoki(scrInitDispBO.getGoki());
        // 機器品名CD
        replyMsg.setKikiCd(scrInitDispBO.getKikiCd());
        // 装置区分CD
        replyMsg.setSotikbnCd(scrInitDispBO.getSotikbnCd());
        // 設置フロアCD
        replyMsg.setFloorCd(scrInitDispBO.getFloorCd());
        // 装置群CD
        replyMsg.setSotignCd(scrInitDispBO.getSotignCd());
        // 資産管理会社CD(設備)
        replyMsg.setSisnkaiSoCd(scrInitDispBO.getSisnkaiSoCd());
        // 資産管理事業所CD
        replyMsg.setSisnjgshCd(scrInitDispBO.getSisnjgshCd());
        // 設置フロア名称
        replyMsg.setFloorNm(scrInitDispBO.getFloorNm());
        // 装置群名称
        replyMsg.setSotignNm(scrInitDispBO.getSotignNm());
        // 資産管理会社名称(設備)
        replyMsg.setSisnkaiSoNm(scrInitDispBO.getSisnkaiSoNm());
        // 資産管理事業所名称
        replyMsg.setSisnjgshNm(scrInitDispBO.getSisnjgshNm());
        // ＭＡＣＳ装置判定区分
        replyMsg.setMacsSotiKbn(scrInitDispBO.getMacsSotiKbn());
        // 温度設定値繰り返し数
        replyMsg.setTemptSetupManageGroupNum(scrInitDispBO.getTemptSetupManageGroupNum());
        // 温度設定値情報
        replyMsg.setTemptSetupManageGroup(scrInitDispBO.getTemptSetupManageGroup());
        // 運転状態取得タイマ間隔
        replyMsg.setUntnJyotaiSyutokuTimer(scrInitDispBO.getUntnJyotaiSyutokuTimer());
        // 温度情報取得タイマ間隔
        replyMsg.setOndoJyohoSyutokuTimer(scrInitDispBO.getOndoJyohoSyutoku());
        // 遠隔制御項目情報
        replyMsg.setSeigyoKomokuGroup(scrInitDispBO.getSeigyoKomokuGroup());
        // 運転状態項目情報
        replyMsg.setOpeStatKomokuGroup(scrInitDispBO.getOpeStatKomokuGroup());
        //CWK2-0228PT2 追加開始
        replyMsg.setOpeStatKomokuKekka(opeStatGroupIdGetBO.getOpeStatKomokuKekka());
        //CWK2-0228PT2 追加終了

        // v3_2-365 追加開始
        // ビル特異情報有無
        replyMsg.setBillTokuiUmFlg(scrInitDispBO.getBillTokuiUmFlg());
        // 設備特異情報有無
        replyMsg.setSotiTokuiUmFlg(scrInitDispBO.getSotiTokuiUmFlg());
        // v3_2-365 追加終了
    }

    /**
     * <p>[概 要] 要求管理レコード等の削除処理を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req クライアント要求電文
     * @param conn DBコネクション
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void requestDelReq(MACSAirconRemoteCtrlInitScrDispReqMsgBO req,
            DBConnection conn, BusinessComponentContext context)
                throws BusinessComponentException, EscapeBusinessComponentException {

        BusinessComponentContext reqContext = new BusinessComponentContext();
        // コネクションの格納
        reqContext.put(DB_CONNECTION_KEY, conn);

        // 要求電文の作成
        EndReqBO bo = new EndReqBO();
        bo.setClientId(req.getClientId());
        bo.setOpcSbtCd(req.getOpcSbtCd());
        bo.setTermId(req.getTermId());
        bo.setSenderFunctionId(req.getSenderFunctionId());
        bo.setSenderFunctionName(FUNCTION_NAME);
        bo.setSenderIpAddress(req.getSenderIpAddress());
        bo.setSotiId(req.getSotiId());
        reqContext.put(ICsMessage.REQUEST_MESSAGE_KEY, bo);

        // 要求管理レコード等の削除処理を呼び出し
        EndReqAcceptBC bc = new EndReqAcceptBC(reqContext);
        bc.action();
    }

    /**
     * <p>[概 要] クライアント応答電文にダイアログメッセージを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param replyMsg クライアント応答電文
     * @param replayParam コンポーネントパラメータ応答電文
     */
    private void setDialogMessage(MACSAirconRemoteCtrlInitScrDispReplyMsgBO replyMsg,
            AbstractMACSAirconRemoteCtrlComponentReplyParamBO replayParam) {

        if (replayParam.getDialogMessageId() != null
                || replayParam.getDialogMessage() != null) {
            // メッセージID
            replyMsg.setDialogMessageId(replayParam.getDialogMessageId());
            // メッセージ
            replyMsg.setDialogMessage(replayParam.getDialogMessage());
        }
    }
}
/*
 * $Log: MACASAirconRemoteCtrlScrInitDispCtrlBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
