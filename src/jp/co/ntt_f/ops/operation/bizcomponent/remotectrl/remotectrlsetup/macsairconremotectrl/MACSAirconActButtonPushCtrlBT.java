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
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.AbstractMACSAirconRemoteCtrlRequestMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.ChgReqOpeStatInfoGroup;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.ChgReqTemptSetupValInfoGroup;
//CWK2-0228PT2 追加開始
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.IOpeStatGetInfo;
//CWK2-0228PT2 追加終了
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.MACSAirconActButtonPushReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.MACSAirconActButtonPushReqMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.MACSAirconCtrlRsltGroup;
// CWK2-0083 SP 追加開始
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.UnitSetupStatGroup;
// CWK2-0083 SP 追加終了
import jp.co.ntt_f.ops.operation.common.bizcomponent.util.SendJmsQueueBC;
import jp.co.ntt_f.ops.operation.common.bizcomponent.util.SendJmsQueueBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 実行ボタン押下処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/12 CWK2-0011 SP 対応。</p>
 * <p>[履 歴] 2006/05/09 CWK2-0168 SI4 対応。</p>
 * <p>[履 歴] 2006/05/19 CWK2-0083 SP 対応。</p>
 * <p>[履 歴] 2006/08/24 CWK2-0228 PT2 対応。</p>
 * <p>[履 歴] 2007/12/10 v3_2-365 変更。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 * @author 2006/04/12 梅崎 聡 CWK2-0011 SP 故障対応
 * @author 2006/05/09 梅崎 聡 CWK2-0168 SI4 故障対応
 * @author 2006/05/19 梅崎 聡 CWK2-0083 SP 故障対応
 * @author 2006/08/24 瀧宮 善正 CWK2-0228 PT2 故障対応
 * @author 2007/12/10 原口 雅則 v3_2-365 変更
 */
public class MACSAirconActButtonPushCtrlBT
        extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MACSAirconActButtonPushCtrlBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(MACSAirconActButtonPushCtrlBT.class);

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
     * 温度設定値変更フラグ（変更有）
     */
    public static final int OND_FLG_ON = 1;

    /**
     * 温度設定値変更フラグ（変更無）
     */
    public static final int OND_FLG_OFF = 0;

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
    public MACSAirconActButtonPushCtrlBT() {

        super();
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext ビジネスコンポネントコンテキスト
     */
    public MACSAirconActButtonPushCtrlBT(BusinessComponentContext componentContext) {

        super(componentContext);
    }


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] 実行ボタン押下処理を実行します。</p>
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
        MACSAirconActButtonPushReqMsgBO req
                = (MACSAirconActButtonPushReqMsgBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // クライアント応答電文
        MACSAirconActButtonPushReplyMsgBO reply
                = (MACSAirconActButtonPushReplyMsgBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

        if (MHH.isDebug()) {
            MHH.debug("実行ボタン押下処理（開始）");
        }

        // リトライポイント０
        //CWK2-0011SP 修正開始
//      if (retryPoint == 0) {
        if (retryPoint <= 0) {
        //CWK2-0011SP 修正終了
            // 強制実行フラグOFFの場合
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

                if (isChgOpeStat(req) || isChgTemptSetup(req)) {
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
                }

                if (!req.getCompleActFlg()) {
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
                    // コンポーネント実行
                    doMACSAirconEquipStatGet(reqMACSAirconEquipStatGetParamBO,
                            replyMACSAirconEquipStatGetParamBO, context);

                    // コミット
                    conn.commit();
                }

                // CWK2-0083 SP 追加開始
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
                // CWK2-0083 SP 追加終了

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
                    MHH.debug("実行ボタン押下処理（終了）");
                }
            }
        }

        if (!dbProblemRetryFlg) {
            //リトライポイント
            retryPoint = 1;
            //ビジネスコンポーネントコンテキスト退避
            businessComponentContextStock = (BusinessComponentContext) context.clone();
        }

        // 運転状態変更チェック
        if (isChgOpeStat(req)) {
            // 運転状態の制御に変更がある場合

            // リトライポイント１
            //CWK2-0011SP 修正開始
//          if (retryPoint == 1) {
            if (retryPoint <= 1) {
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

                    if (MHH.isDebug()) {
                        MHH.debug("実行ボタン押下処理（終了）");
                    }
                }

                if (!dbProblemRetryFlg) {
                    //リトライポイント
                    retryPoint = 2;
                    //ビジネスコンポーネントコンテキスト退避
                    businessComponentContextStock = (BusinessComponentContext) context.clone();
                }

                // リトライポイント２
                //CWK2-0011SP 修正開始
//              if (retryPoint == 2) {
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
                                replyMACSAirconOpeStatChgReqParamBO, context, reply);

                        if (replyMACSAirconOpeStatChgReqParamBO.getDialogMessageId() == null
                            && !MACSAirconOpeStatChgReqBC.CTRL_EXECUTE_UNABLE.
                                equals(replyMACSAirconOpeStatChgReqParamBO.getDialogMessageId())) {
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
                        } else {
                            if (conn != null) {
                                try {
                                    conn.rollback();
                                } catch (SQLException es) {
                                    throw new BusinessComponentException(es.getMessage(), es);
                                }
                            }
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
                            MHH.debug("実行ボタン押下処理（終了）");
                        }
                    }
                }

                if (!dbProblemRetryFlg) {
                    //リトライポイント
                    retryPoint = 3;
                    //ビジネスコンポーネントコンテキスト退避
                    businessComponentContextStock = (BusinessComponentContext) context.clone();
                }
            }
        } else {
            // 運転状態の制御に変更がない場合
            // リトライポイント
            retryPoint = 3;
        }

        // 温度設定変更チェック
        if (isChgTemptSetup(req)) {
            // 温度設定変更の制御に変更がある場合

            // リトライポイント３
            //CWK2-0011SP 修正開始
//          if (retryPoint == 3) {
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

                    if (MHH.isDebug()) {
                        MHH.debug("実行ボタン押下処理（終了）");
                    }
                }
            }

            if (!dbProblemRetryFlg) {
                //リトライポイント
                retryPoint = 4;
                //ビジネスコンポーネントコンテキスト退避
                businessComponentContextStock = (BusinessComponentContext) context.clone();
            }

            // リトライポイント４
            //CWK2-0011SP 修正開始
//          if (retryPoint == 4) {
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
                        MHH.debug("実行ボタン押下処理（終了）");
                    }
                }
            }

            if (!dbProblemRetryFlg) {
                //リトライポイント
                retryPoint = 5;
                //ビジネスコンポーネントコンテキスト退避
                businessComponentContextStock = (BusinessComponentContext) context.clone();
            }
        } else {
            // 温度設定変更の制御に変更がない場合
            retryPoint = 5;
        }

        // リトライポイント５
        //CWK2-0011SP 修正開始
//      if (retryPoint == 5) {
        if (retryPoint <= 5) {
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
                doMACSAirconTemptSetupValGet(
                        reqMACSAirconTemptSetupValGetParamBO,
                        replyMACSAirconTemptSetupValGetParamBO, context);

                // CWK2-0083 SP 削除開始
//              /*
//               * 画面初期表示処理
//               */
//              // 要求パラメータ
//              ReqMACSAirconScrInitDispParamBO reqMACSAirconScrInitDispParamBO
//                      = new ReqMACSAirconScrInitDispParamBO(req);
//              context.put(ReqMACSAirconScrInitDispParamBO.PARAM_KEY,
//                      reqMACSAirconScrInitDispParamBO);
//              // 応答パラメータ
//              ReplyMACSAirconScrInitDispParamBO replyMACSAirconScrInitDispParamBO
//                      = new ReplyMACSAirconScrInitDispParamBO();
//              context.put(ReplyMACSAirconScrInitDispParamBO.PARAM_KEY,
//                      replyMACSAirconScrInitDispParamBO);
//              // コンポーネント実行
//              doMACSAirconScrInitDisp(reqMACSAirconScrInitDispParamBO,
//                      replyMACSAirconScrInitDispParamBO, context);
                // CWK2-0083 SP 削除終了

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
                    MHH.debug("実行ボタン押下処理（終了）");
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

        // クライアント要求電文
        MACSAirconActButtonPushReqMsgBO reqMsg
                = (MACSAirconActButtonPushReqMsgBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // クライアント応答電文
        MACSAirconActButtonPushReplyMsgBO replyMsg
                = (MACSAirconActButtonPushReplyMsgBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

        // 要求パラメータ
        // 画面ID
        reqParamBO.setGamenId(reqMsg.getGamenId());
        // セッションID
        reqParamBO.setSessId(reqMsg.getSessionId());
        // 要求管理ID
        reqParamBO.setYoukyukId(reqMsg.getYoukyukId());
        // 遠隔制御設定ID
        reqParamBO.setEnkseId(reqMsg.getEnkseId());
        // 装置区分CD
        reqParamBO.setSotikbnCd(reqMsg.getSotikbnCd());
        // 監視装置ID
        reqParamBO.setSotiId(reqMsg.getSotiId());
        // 保守Web識別フラグ
        reqParamBO.setHwebFlg(reqMsg.getHwebFlg());

        try {
            // コンポーネント
            MACSAirconEquipStatGetBC comp
                    = new MACSAirconEquipStatGetBC(context);
            comp.action();
        } catch (EscapeBusinessComponentException e) {
            // 処理結果
            replyMsg.setProcessResult(replyParamBO.getProcessResult());
            // ダイアログメッセージID
            replyMsg.setDialogMessageId(replyParamBO.getDialogMessageId());
            // メッセージ
            replyMsg.setDialogMessage(replyParamBO.getDialogMessage());

            throw e;
        }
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

        // クライアント要求電文
        MACSAirconActButtonPushReqMsgBO reqMsg
                = (MACSAirconActButtonPushReqMsgBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // クライアント応答電文
        MACSAirconActButtonPushReplyMsgBO replyMsg
                = (MACSAirconActButtonPushReplyMsgBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

        // 要求パラメータ
        // 画面ID
        reqParamBO.setGamenId(reqMsg.getGamenId());
        // セッションID
        reqParamBO.setSessId(reqMsg.getSessionId());
        // 監視装置ID
        reqParamBO.setSotiId(reqMsg.getSotiId());
        // 遠隔制御設定ID
        reqParamBO.setEnkseId(reqMsg.getEnkseId());
        // 保守Web識別フラグ
        reqParamBO.setHwebFlg(reqMsg.getHwebFlg());

        try {
            // コンポーネント
            MACSAirconEquipStatConfirmBC comp
                    = new MACSAirconEquipStatConfirmBC(context);
            comp.action();
        } catch (EscapeBusinessComponentException e) {
            // 処理結果
            replyMsg.setProcessResult(replyParamBO.getProcessResult());
            // ダイアログメッセージID
            replyMsg.setDialogMessageId(replyParamBO.getDialogMessageId());
            // メッセージ
            replyMsg.setDialogMessage(replyParamBO.getDialogMessage());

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

        // クライアント要求電文
        MACSAirconActButtonPushReqMsgBO reqMsg
                = (MACSAirconActButtonPushReqMsgBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // クライアント応答電文
        MACSAirconActButtonPushReplyMsgBO replyMsg
                = (MACSAirconActButtonPushReplyMsgBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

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
        // 起動元区分（実行ボタン押下処理）
        reqParamBO.setStartKbn(AbstractMACSAirconRemoteCtrlRequestMsgBO.STARTKBN_ACTBUTTONPUSH);
        // 監視装置ID
        reqParamBO.setSotiId(reqMsg.getSotiId());
        // 端末種別名称
        reqParamBO.setTermSbtNm(reqMsg.getTermKindName());
        // 要求管理ID
        reqParamBO.setYoukyukId(reqMsg.getYoukyukId());

        try {
            // コンポーネント
            MACSAirconRemoteCtrlStartBC bc = new MACSAirconRemoteCtrlStartBC(context);
            bc.action();
        } catch (EscapeBusinessComponentException e) {
            // 処理結果
            replyMsg.setProcessResult(replyParamBO.getProcessResult());
            // ダイアログメッセージID
            replyMsg.setDialogMessageId(replyParamBO.getDialogMessageId());
            // メッセージ
            replyMsg.setDialogMessage(replyParamBO.getDialogMessage());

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
     * @param reply クライアント応答電文
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void doMACSAirconOpeStatChgReq(ReqMACSAirconOpeStatChgReqParamBO reqParamBO,
            ReplyMACSAirconOpeStatChgReqParamBO replyParamBO,
            BusinessComponentContext context,
            MACSAirconActButtonPushReplyMsgBO reply)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        // クライアント要求電文
        MACSAirconActButtonPushReqMsgBO reqMsg
                = (MACSAirconActButtonPushReqMsgBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // クライアント応答電文
        MACSAirconActButtonPushReplyMsgBO replyMsg
                = (MACSAirconActButtonPushReplyMsgBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

        // 遠隔制御開始処理パラメータ
        ReplyMACSAirconRemoteCtrlStartParamBO remoteCtrlStartBO
                = (ReplyMACSAirconRemoteCtrlStartParamBO)
                context.get(ReplyMACSAirconRemoteCtrlStartParamBO.PARAM_KEY);

        // 要求パラメータ
        // 画面ID
        reqParamBO.setGamenId(reqMsg.getGamenId());
        // セッションID
        reqParamBO.setSessId(reqMsg.getSessionId());
        // 要求管理ID
        reqParamBO.setYoukyukId(remoteCtrlStartBO.getYoukyukId());
        // 監視装置ID
        reqParamBO.setSotiId(reqMsg.getSotiId());
        // 装置区分CD
        reqParamBO.setSotikbnCd(reqMsg.getSotikbnCd());
        // 保守Web識別フラグ
        reqParamBO.setHwebFlg(reqMsg.getHwebFlg());
        // 運転状態制御情報繰り返し数
        reqParamBO.setOpeStatCtrlGroupNum(reqMsg.getChgReqOpeStatInfoGroupNum());
        // 運転状態制御情報
        reqParamBO.setOpeStatCtrlGroup(getOpeStatCtrlGroup(reqMsg));

        try {
            // コンポーネント
            MACSAirconOpeStatChgReqBC macsAirconOpeStatChgReqBC
                    = new MACSAirconOpeStatChgReqBC(context);
            macsAirconOpeStatChgReqBC.action();

            // 制御項目なしエラーの場合、ダイアログ表示の設定をするが処理は継続する
            if (!"0000".equals(replyParamBO.getProcessResult())
                    && replyParamBO.getDialogMessageId() != null
                    && !"".equals(replyParamBO.getDialogMessageId().trim())) {

                List groupList = new ArrayList();
                MACSAirconCtrlRsltGroup group = new MACSAirconCtrlRsltGroup();
                // MACS空調制御結果
                group.setMacsSeigyok(replyParamBO.getProcessResult());
                // メッセージ
                group.setMacsSeigyoErrorNaiyo(replyParamBO.getDialogMessage());
                groupList.add(group);

                // MACS空調制御結果情報
                reply.setMacsAirconCtrlRsltGroup((MACSAirconCtrlRsltGroup[])
                        groupList.toArray(new MACSAirconCtrlRsltGroup[0]));
                // MACS空調制御結果情報繰り返し数
                reply.setMacsAirconCtrlRsltGroupNum(groupList.size());
            }

        } catch (EscapeBusinessComponentException e) {

            // 処理結果
            replyMsg.setProcessResult(replyParamBO.getProcessResult());
            // ダイアログメッセージID
            replyMsg.setDialogMessageId(replyParamBO.getDialogMessageId());
            // メッセージ
            replyMsg.setDialogMessage(replyParamBO.getDialogMessage());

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

        // クライアント要求電文
        MACSAirconActButtonPushReqMsgBO reqMsg
                = (MACSAirconActButtonPushReqMsgBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // クライアント応答電文
        MACSAirconActButtonPushReplyMsgBO replyMsg
                = (MACSAirconActButtonPushReplyMsgBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

        // 遠隔制御開始処理パラメータ
        ReplyMACSAirconRemoteCtrlStartParamBO remoteCtrlStartBO
                = (ReplyMACSAirconRemoteCtrlStartParamBO)
                context.get(ReplyMACSAirconRemoteCtrlStartParamBO.PARAM_KEY);

        try {
            // 要求パラメータ
            // 画面ID
            reqParamBO.setGamenId(reqMsg.getGamenId());
            // セッションID
            reqParamBO.setSessId(reqMsg.getSessionId());
            // 要求管理ID
            reqParamBO.setYoukyukId(remoteCtrlStartBO.getYoukyukId());
            // 監視装置ID
            reqParamBO.setSotiId(reqMsg.getSotiId());
            // 装置区分CD
            reqParamBO.setSotikbnCd(reqMsg.getSotikbnCd());
            // 保守Web識別フラグ
            reqParamBO.setHwebFlg(reqMsg.getHwebFlg());
            // 温度設定値情報
            reqParamBO.setTemptSetupValGroup(getTemptSetupValGroup(reqMsg));
            // 温度設定値情報繰り返し数
            reqParamBO.setTemptSetupValInfoNum(reqParamBO.getTemptSetupValGroup().length);

            // コンポーネント
            MACSAirconTemptSetupValChgReqBC comp
                    = new MACSAirconTemptSetupValChgReqBC(context);
            comp.action();
        } catch (EscapeBusinessComponentException e) {
            // 処理結果
            replyMsg.setProcessResult(replyParamBO.getProcessResult());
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
        MACSAirconActButtonPushReqMsgBO reqMsg
                = (MACSAirconActButtonPushReqMsgBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // クライアント応答電文
        MACSAirconActButtonPushReplyMsgBO replyMsg
                = (MACSAirconActButtonPushReplyMsgBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

        //CWK2-0228PT2 修正開始
//        // CWK2-0011SP 修正開始
//        if (reqMsg.isRequestLimitFlg()) {
//            // 装置要求数制限オーバーの場合
//            return;
//        }
//        // CWK2-0011SP 修正終了
//        // 要求パラメータ
//        // 画面ID
//        reqParamBO.setGamenId(reqMsg.getGamenId());
//        // セッションID
//        reqParamBO.setSessId(reqMsg.getSessionId());
//        // 監視装置ID
//        reqParamBO.setSotiId(reqMsg.getSotiId());
//        // 運転状態グループID
//        reqParamBO.setUntngId(reqMsg.getUntngId());
//
//        try {
//            // コンポーネント
//            MACSAirconOpeStatGetBC bc = new MACSAirconOpeStatGetBC(context);
//            bc.action();
//        } catch (EscapeBusinessComponentException e) {
//            // 処理結果
//            replyMsg.setProcessResult(replyParamBO.getProcessResult());
//            // ダイアログメッセージID
//            replyMsg.setDialogMessageId(replyParamBO.getDialogMessageId());
//            // メッセージ
//            replyMsg.setDialogMessage(replyParamBO.getDialogMessage());
//
//            throw e;
//        }
        if (!reqMsg.isRequestLimitFlg()
                && reqMsg.getOpeStatKomokuKekka() == IOpeStatGetInfo.OPESTATKOMOKU_KEKKA_ARI) {
            // 装置要求数制限オーバーかつ運転状態項目取得無の場合

            // 要求パラメータ
            // 画面ID
            reqParamBO.setGamenId(reqMsg.getGamenId());
            // セッションID
            reqParamBO.setSessId(reqMsg.getSessionId());
            // 監視装置ID
            reqParamBO.setSotiId(reqMsg.getSotiId());
            // 運転状態グループID
            reqParamBO.setUntngId(reqMsg.getUntngId());

            try {
                // コンポーネント
                MACSAirconOpeStatGetBC bc = new MACSAirconOpeStatGetBC(context);
                bc.action();
            } catch (EscapeBusinessComponentException e) {
                // 処理結果
                replyMsg.setProcessResult(replyParamBO.getProcessResult());
                // ダイアログメッセージID
                replyMsg.setDialogMessageId(replyParamBO.getDialogMessageId());
                // メッセージ
                replyMsg.setDialogMessage(replyParamBO.getDialogMessage());

                throw e;
            }
        }
        //CWK2-0228PT2 修正終了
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
        MACSAirconActButtonPushReqMsgBO reqMsg
                = (MACSAirconActButtonPushReqMsgBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // クライアント応答電文
        MACSAirconActButtonPushReplyMsgBO replyMsg
                = (MACSAirconActButtonPushReplyMsgBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

        // 要求パラメータ
        // 画面ID
        reqParamBO.setGamenId(reqMsg.getGamenId());
        // セッションID
        reqParamBO.setSessId(reqMsg.getSessionId());
        // 温度情報グループID
        reqParamBO.setOndgId(reqMsg.getOndgId());

        try {
            // コンポーネント
            MACSAirconTemptSetupValGetBC bc
                    = new MACSAirconTemptSetupValGetBC(context);
            bc.action();
        } catch (EscapeBusinessComponentException e) {
            // 処理結果
            replyMsg.setProcessResult(replyParamBO.getProcessResult());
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
        MACSAirconActButtonPushReqMsgBO reqMsg
                = (MACSAirconActButtonPushReqMsgBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // クライアント応答電文
        MACSAirconActButtonPushReplyMsgBO replyMsg
                = (MACSAirconActButtonPushReplyMsgBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

        // 要求パラメータ
        // 画面ID
        reqParamBO.setGamenId(reqMsg.getGamenId());
        // セッションID
        reqParamBO.setSessId(reqMsg.getSessionId());
        // 要求管理ID
        reqParamBO.setYoukyukId(reqMsg.getYoukyukId());
        // 監視装置ID
        reqParamBO.setSotiId(reqMsg.getSotiId());
        // 起動元区分（実行ボタン押下処理）
        reqParamBO.setStartKbn(AbstractMACSAirconRemoteCtrlRequestMsgBO.STARTKBN_ACTBUTTONPUSH);
        // CWK2-0168 SI4 追加開始
        // 前回取得日時
        reqParamBO.setBeforeGetTime(reqMsg.getBeforeGetTime());
        // CWK2-0168 SI4 追加終了

        try {
            // コンポーネント
            MACSAirconScrInitDispBC bc
                    = new MACSAirconScrInitDispBC(context);
            bc.action();
        } catch (EscapeBusinessComponentException e) {
            // 処理結果
            replyMsg.setProcessResult(replyParamBO.getProcessResult());
            // ダイアログメッセージID
            replyMsg.setDialogMessageId(replyParamBO.getDialogMessageId());
            // メッセージ
            replyMsg.setDialogMessage(replyParamBO.getDialogMessage());

            throw e;
        }
    }


    /**
     * <p>[概 要] 運転状態変更チェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMsg クライアント要求電文
     * @return trueの場合運転状態の変更あり、falseの場合運転状態の変更なし
     */
    private boolean isChgOpeStat(MACSAirconActButtonPushReqMsgBO reqMsg) {

        boolean result = false;

        // 変更要求運転状態情報繰り返し数
        if (reqMsg.getChgReqOpeStatInfoGroupNum() > 0) {
            // 変更要求運転状態情報
            for (int i = 0; i < reqMsg.getChgReqOpeStatInfoGroupNum()
                    && i < reqMsg.getChgReqOpeStatInfoGroup().length; i++) {
                ChgReqOpeStatInfoGroup group = reqMsg.getChgReqOpeStatInfoGroup()[i];
                // 制御項目CD
                if (!group.getSeigyokomokuCd().equals("－")) {
                    // （－）以外の場合
                    return true;
                }
            }
        }

        return result;
    }


    /**
     * <p>[概 要] 温度設定変更チェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMsg クライアント要求電文
     * @return trueの場合温度設定の変更あり、falseの場合運転状態の変更なし
     */
    private boolean isChgTemptSetup(MACSAirconActButtonPushReqMsgBO reqMsg) {

        boolean result = false;

        // 変更要求温度設定値情報繰り返し数
        for (int i = 0; i < reqMsg.getChgReqTemptSetupValInfoGroupNum()
                && i < reqMsg.getChgReqTemptSetupValInfoGroup().length; i++) {
            ChgReqTemptSetupValInfoGroup group = reqMsg.getChgReqTemptSetupValInfoGroup()[i];
            // 温度設定値変更フラグ
            if (ChgReqTemptSetupValInfoGroup.ONDOSETFLG_ON == group.getOndoSetChgFlg()) {
                result = true;
                break;
            }
        }

        return result;
    }


    /**
     * <p>[概 要] 結果を設定を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param replyMsg クライアント応答電文
     * @param context コンテキスト
     */
    private void setResult(MACSAirconActButtonPushReplyMsgBO replyMsg,
            BusinessComponentContext context) {

        // クライアント要求電文
        MACSAirconActButtonPushReqMsgBO reqMsg
                = (MACSAirconActButtonPushReqMsgBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // 遠隔制御開始処理パラメータ
        ReplyMACSAirconRemoteCtrlStartParamBO remoteCtrlStartBO
                = (ReplyMACSAirconRemoteCtrlStartParamBO)
                context.get(ReplyMACSAirconRemoteCtrlStartParamBO.PARAM_KEY);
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
        // 運転状態取得処理（応答）パラメータ
        setDialogMessage(replyMsg, opeStatGetBO);
        // ＭＡＣＳ空調温度設定値取得処理（応答）パラメータ
        setDialogMessage(replyMsg, temptSetupValGetBO);
        // 画面初期表示処理（応答）パラメータ
        setDialogMessage(replyMsg, scrInitDispBO);

        // 遠隔制御開始処理パラメータ
        if (remoteCtrlStartBO != null) {
            // 応答がある（遠隔制御開始を実行していた）場合
            // 要求管理ID
            replyMsg.setYoukyukId(remoteCtrlStartBO.getYoukyukId());
            // 遠隔制御設定ID
            replyMsg.setEnkseId(remoteCtrlStartBO.getEnkseId());
        } else {
            // 上記以外（遠隔制御開始を実行していない）の場合
            // 要求管理ID
            replyMsg.setYoukyukId(reqMsg.getYoukyukId());
            // 遠隔制御設定ID
            replyMsg.setEnkseId(reqMsg.getEnkseId());
        }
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
        if (replyMsg.getMacsAirconCtrlRsltGroupNum() > 0
                && scrInitDispBO.getMacsAirconCtrlRsltGroupNum() > 0) {
            // 運転変更結果・温度変更結果ともにエラーダイアログありの場合

            // 運転制御結果ダイアログと温度変更結果ダイアログを結合します
            MACSAirconCtrlRsltGroup[] totalReslt = concat(replyMsg.getMacsAirconCtrlRsltGroup(),
                    scrInitDispBO.getMacsAirconCtrlRsltGroup());
            // MACS空調制御結果数
            replyMsg.setMacsAirconCtrlRsltGroupNum(totalReslt.length);
            // MACS空調制御結果情報
            replyMsg.setMacsAirconCtrlRsltGroup(totalReslt);

        } else if (scrInitDispBO.getMacsAirconCtrlRsltGroupNum() > 0) {
            // 温度変更結果がエラーダイアログありの場合

            // MACS空調制御結果数
            replyMsg.setMacsAirconCtrlRsltGroupNum(scrInitDispBO.getMacsAirconCtrlRsltGroupNum());
            // MACS空調制御結果情報
            replyMsg.setMacsAirconCtrlRsltGroup(scrInitDispBO.getMacsAirconCtrlRsltGroup());
        }
        // MACS空調制御結果数（運転状態）
        replyMsg.setMacsAirconCtrlOpeRsltGroupNum(
                opeStatGetBO.getMacsAirconCtrlOpeStatRsltGroupNum());
        // MACS空調制御結果情報（運転状態）
        replyMsg.setMacsAirconCtrlOpeRsltGroup(
                opeStatGetBO.getMacsAirconCtrlOpeStatRsltGroup());
        // MACS空調制御結果数（温度設定値）
        replyMsg.setMacsAirconCtrlTemptRsltGroupNum(
                temptSetupValGetBO.getMacsAirconCtrlOpeStatRsltGroupNum());
        // MACS空調制御結果情報（温度設定値）
        replyMsg.setMacsAirconCtrlTemptRsltGroup(
                temptSetupValGetBO.getMacsAirconCtrlOpeStatRsltGroup());
        // CWK2-0168 SI4 追加開始
        replyMsg.setBeforeGetTime(scrInitDispBO.getBeforeGetTime());
        // CWK2-0168 SI4 追加終了
        // CWK2-0083 SP 追加開始
        replyMsg.setCtrlReqStatGroup(scrInitDispBO.getCtrlReqStatGroup());
        // CWK2-0083 SP 追加終了
        //CWK2-0228PT2 追加開始
        replyMsg.setOpeStatKomokuKekka(opeStatGetBO.getOpeStatKomokuKekka());
        //CWK2-0228PT2 追加終了

        // v3_2-365 追加開始
        // ビル特異情報有無
        replyMsg.setBillTokuiUmFlg(scrInitDispBO.getBillTokuiUmFlg());
        // 設備特異情報有無
        replyMsg.setSotiTokuiUmFlg(scrInitDispBO.getSotiTokuiUmFlg());
        // v3_2-365 追加終了
    }

    /**
     * <p>[概 要] ＭＡＣＳ遠隔制御結果配列を結合します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param array1 結合前配列１
     * @param array2 結合前配列２
     * @return allReslt 結合後配列
     */
    public MACSAirconCtrlRsltGroup[] concat(MACSAirconCtrlRsltGroup[] array1, MACSAirconCtrlRsltGroup[] array2) {
        int totalLength = array1.length + array2.length;
        MACSAirconCtrlRsltGroup[] allReslt = new MACSAirconCtrlRsltGroup[totalLength];
        System.arraycopy(array1, 0, allReslt, 0, array1.length);
        System.arraycopy(array2, 0, allReslt, array1.length, array2.length);
        return allReslt;
    }

    /**
     * <p>[概 要] クライアント応答電文にダイアログメッセージを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param replyMsg クライアント応答電文
     * @param replayParam コンポーネントパラメータ応答電文
     */
    private void setDialogMessage(MACSAirconActButtonPushReplyMsgBO replyMsg,
            AbstractMACSAirconRemoteCtrlComponentReplyParamBO replayParam) {

        if (replayParam.getDialogMessageId() != null
                || replayParam.getDialogMessage() != null) {
            // メッセージID
            replyMsg.setDialogMessageId(replayParam.getDialogMessageId());
            // メッセージ
            replyMsg.setDialogMessage(replayParam.getDialogMessage());
        }
    }


    /**
     * <p>[概 要] 運転状態制御情報繰り返しを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMsg RMI要求電文
     * @return 運転状態制御情報繰り返し
     */
    private OpeStatCtrlGroup[] getOpeStatCtrlGroup(MACSAirconActButtonPushReqMsgBO reqMsg) {

        List resultList = new ArrayList();

        for (int i = 0; i < reqMsg.getChgReqOpeStatInfoGroupNum()
                && i < reqMsg.getChgReqOpeStatInfoGroup().length; i++) {
            ChgReqOpeStatInfoGroup group = reqMsg.getChgReqOpeStatInfoGroup()[i];
            // 制御項目CD
            if (!group.getSeigyokomokuCd().equals("－")) {
                //（－）以外の場合
                OpeStatCtrlGroup result = new OpeStatCtrlGroup();
                // ゾーン番号
                result.setZoneNo(group.getZoneNo());
                // ユニット番号
                result.setUnitNo(group.getUnitNo());
                // 遠隔制御項目
                result.setSeigyokomoku(group.getSeigyokomoku());
                // 制御項目CD
                result.setSeigyokomokuCd(Integer.parseInt(group.getSeigyokomokuCd()));

                resultList.add(result);
            }
        }

        return (OpeStatCtrlGroup[]) resultList.toArray(new OpeStatCtrlGroup[0]);
    }


    /**
     * <p>[概 要] 温度設定値情報繰り返しを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMsg RMI要求電文
     * @return 温度設定値情報繰り返し
     */
    private TemptSetupValGroup[] getTemptSetupValGroup(MACSAirconActButtonPushReqMsgBO reqMsg) {

        List resultList = new ArrayList();
        boolean chgFlg = false;
        String prevZoneNo = null;
        List tempList = null;

        // CWK2-0083 SP 追加開始
        UnitSetupStatGroup[] unitGroup = reqMsg.getUnitSetupStatGroup();
        // CWK2-0083 SP 追加終了

        for (int i = 0; i < reqMsg.getChgReqTemptSetupValInfoGroupNum()
                && i < reqMsg.getChgReqTemptSetupValInfoGroup().length; i++) {
            String zoneNo = reqMsg.getChgReqTemptSetupValInfoGroup()[i].getZoneNo();
            // CWK2-0083 SP 追加開始
            String unitNo = reqMsg.getChgReqTemptSetupValInfoGroup()[i].getUnitNo();
            // CWK2-0083 SP 追加終了

            // CWK2-0083 SP 追加開始
            if (unitGroup != null) {
                for (int j = 0; j < unitGroup.length; j++) {
                    if (zoneNo.equals(unitGroup[j].getZoneNo())
                        && unitNo.equals(unitGroup[j].getUnitNo())) {
            // CWK2-0083 SP 追加終了

            if (zoneNo != null) {

                if (!zoneNo.equals(prevZoneNo)) {
                    // ゾーン番号が変わった場合
                    if (chgFlg) {
                        // 温度設定値変更がある場合
                        resultList.addAll(tempList);
                    }
                    // 一時リストを作成
                    tempList = new ArrayList();
                    // ゾーン番号を保持
                    prevZoneNo = zoneNo;
                    // 変更フラグを初期化（変更なし）
                    chgFlg = false;
                }

                TemptSetupValGroup group = new TemptSetupValGroup();
                // 運転モードCD
                group.setUntnCd(reqMsg.getChgReqTemptSetupValInfoGroup()[i].getUntnCd());
                // ゾーン番号
                group.setZoneNo(zoneNo);
                // ユニット番号
                group.setUnitNo(reqMsg.getChgReqTemptSetupValInfoGroup()[i].getUnitNo());
                // 温度設定値変更フラグ
                group.setOndoFlg(reqMsg.getChgReqTemptSetupValInfoGroup()[i].getOndoSetChgFlg());

                if (reqMsg.getChgReqTemptSetupValInfoGroup()[i].getOndoSetChgFlg() == OND_FLG_ON) {
                    // 温度設定値変更フラグが（変更有）の場合
                    // 吸込温度設定値
                    group.setOndoSetS(reqMsg.getChgReqTemptSetupValInfoGroup()[i].getOndoSetS());
                    // 吹出温度設定値
                    group.setOndoSetH(reqMsg.getChgReqTemptSetupValInfoGroup()[i].getOndoSetH());
                    // 変更フラグ（変更あり）
                    chgFlg = true;
                }

                tempList.add(group);
            }

            // CWK2-0083 SP 追加開始
                    }
                }
            }
            // CWK2-0083 SP 追加終了

        }

        if (tempList != null && tempList.size() != 0 && chgFlg) {
            resultList.addAll(tempList);
        }

        return (TemptSetupValGroup[]) resultList.toArray(new TemptSetupValGroup[0]);
    }
}
/*
 * $Log: MACSAirconActButtonPushCtrlBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
