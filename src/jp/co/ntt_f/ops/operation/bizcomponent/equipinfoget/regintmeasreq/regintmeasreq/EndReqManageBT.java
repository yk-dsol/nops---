package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasreq.regintmeasreq;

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
// CWIII-0053 SI 追加行
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
// CWIII-0053 SI 追加行
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
// CWIII-0053 SI 追加行
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 終了要求管理機能のトランザクションを管理します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2017/08/31 CWIII-0053 SI 修正。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 藤本 薫
 * @author 2017/04/28 陳 ろ CWIII-0053 SI 修正
 */
public final class EndReqManageBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "終了要求管理機能";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(EndReqManageBT.class);

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージ ID です。
     */
    private static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";

    // CWIII-0053 SI 追加開始
    /**
     * 東のコミット済みフラグ
     */
    private boolean eBlnCommitted = false;

    /**
     * 西のコミット済みフラグ
     */
    private boolean wBlnCommitted = false;
    // CWIII-0053 SI 追加終了

     /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EndReqManageBT() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public EndReqManageBT(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 終了要求受付処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/08/31 CWIII-0053 SI 修正</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // データソースコントローラの取得
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        DBConnection conn = null;
        AbstractCsMessage req = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        // CWIII-0053 SI 追加開始
        // 全国端末の場合、東西一回つつ処理する
        if (req.getOpcSbtCd() == OpsSbtCdConstants.OTHERS) {
            // DB障害によるリトライ時の場合
            if (dbProblemRetryFlg) {
                // リトライ不可の場合
                if (eBlnCommitted && wBlnCommitted) {
                    ErrorLogHelper logHelper = new ErrorLogHelper();
                    logHelper.setExecutorName(FUNCTION_NAME);
                    logHelper.setMessageId("LA00014");
                    logHelper.writeLog();
                    throw new EscapeBusinessComponentException();
                }
                InformationLogHelper logHelper = new InformationLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setMessageId("LA00013");
                logHelper.writeLog();
            }

            try {
                if(!eBlnCommitted) {
                    if (MHH.isDebug()) {
                        MHH.debug("東の処理を実行します。");
                    }

                    // 東のＤＢコネクションを取得
                    conn = dscProxy.getDBConnection(OpsSbtCdConstants.EAST);
                    if (conn == null) {
                        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                        logHelper.setExecutorName(FUNCTION_NAME);
                        logHelper.setUserId(req.getUserId());
                        logHelper.setMessageId(CONNECTION_TIMEOUT_ERROR);
                        logHelper.writeLog();
                        throw new EscapeBusinessComponentException();
                    }
                    context.put(DB_CONNECTION_KEY, conn);

                    // リクエストの東西OPC識別CDを東に書き換える
                    req.setOpcSbtCd(OpsSbtCdConstants.EAST);
                    context.put(ICsMessage.REQUEST_MESSAGE_KEY, req);

                    IBusinessComponent bc = new EndReqAcceptBC(context);
                    bc.action();

                    // コミット
                    conn.commit();

                    // コミット済みフラグを設定
                    eBlnCommitted = true;

                    conn.close();
                    conn = null;
                }

                if(!wBlnCommitted) {
                    if (MHH.isDebug()) {
                        MHH.debug("西の処理を実行します。");
                    }

                    // 西のＤＢコネクションを取得
                    conn = dscProxy.getDBConnection(OpsSbtCdConstants.WEST);
                    if (conn == null) {
                        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                        logHelper.setExecutorName(FUNCTION_NAME);
                        logHelper.setUserId(req.getUserId());
                        logHelper.setMessageId(CONNECTION_TIMEOUT_ERROR);
                        logHelper.writeLog();
                        throw new EscapeBusinessComponentException();
                    }
                    context.put(DB_CONNECTION_KEY, conn);

                    // リクエストの東西OPC識別CDを西に書き換える
                    req.setOpcSbtCd(OpsSbtCdConstants.WEST);
                    context.put(ICsMessage.REQUEST_MESSAGE_KEY, req);

                    IBusinessComponent bc = new EndReqAcceptBC(context);
                    bc.action();

                    // コミット
                    conn.commit();

                    // コミット済みフラグを設定
                    wBlnCommitted = true;

                    conn.close();
                    conn = null;
                }
            } catch (SQLException e) {
                // リトライ処理が正常に処理させるため、リクエストの東西OPC識別CDを全国に戻す
                req.setOpcSbtCd(OpsSbtCdConstants.OTHERS);
                context.put(ICsMessage.REQUEST_MESSAGE_KEY, req);
                if (conn != null) {
                    try {
                        conn.rollback();
                    } catch (SQLException es) {
                        throw new BusinessComponentException(es.getMessage(), es);
                    }
                }
                throw new BusinessComponentException(e.getMessage(), e);
            } catch (BusinessComponentException e) {
                // リトライ処理が正常に処理させるため、リクエストの東西OPC識別CDを全国に戻す
                req.setOpcSbtCd(OpsSbtCdConstants.OTHERS);
                context.put(ICsMessage.REQUEST_MESSAGE_KEY, req);
                if (conn != null) {
                    try {
                        conn.rollback();
                    } catch (SQLException es) {
                        throw new BusinessComponentException(es.getMessage(), es);
                    }
                }
                throw e;
            } catch (EscapeBusinessComponentException e) {
                // リトライ処理が正常に処理させるため、リクエストの東西OPC識別CDを全国に戻す
                req.setOpcSbtCd(OpsSbtCdConstants.OTHERS);
                context.put(ICsMessage.REQUEST_MESSAGE_KEY, req);
                if (conn != null) {
                    try {
                        conn.rollback();
                    } catch (SQLException es) {
                        throw new EscapeBusinessComponentException();
                    }
                }
                throw e;
            } finally {
                if (conn != null) {
                    try {
                        conn.close();
                    } catch (SQLException e) {
                        WarningLogHelper logHelper = new WarningLogHelper();
                        logHelper.setExecutorName(FUNCTION_NAME);
                        logHelper.setUserId(req.getUserId());
                        logHelper.setMessageId(RELEASE_ERROR);
                        logHelper.setException(e);
                        logHelper.writeLog();
                    }
                }
            }
        } else {
        // CWIII-0053 SI 追加終了
            try {
                // 東西OPC識別CDからコネクションを取得
                conn = dscProxy.getDBConnection(req.getOpcSbtCd());
                if (conn == null) {
                    FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                    logHelper.setExecutorName(FUNCTION_NAME);
                    logHelper.setUserId(req.getUserId());
                    logHelper.setMessageId(CONNECTION_TIMEOUT_ERROR);
                    logHelper.writeLog();
                    throw new EscapeBusinessComponentException();
                }

                context.put(DB_CONNECTION_KEY, conn);

                IBusinessComponent bc = new EndReqAcceptBC(context);
                bc.action();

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
            } catch (BusinessComponentException e) {
                if (conn != null) {
                    try {
                        conn.rollback();
                    } catch (SQLException es) {
                        throw new BusinessComponentException(es.getMessage(), es);
                    }
                }
                throw e;
            } catch (EscapeBusinessComponentException e) {
                if (conn != null) {
                    try {
                        conn.rollback();
                    } catch (SQLException es) {
                        throw new EscapeBusinessComponentException();
                    }
                }
                throw e;
            } finally {
                if (conn != null) {
                    try {
                        conn.close();
                    } catch (SQLException e) {
                        WarningLogHelper logHelper = new WarningLogHelper();
                        logHelper.setExecutorName(FUNCTION_NAME);
                        logHelper.setUserId(req.getUserId());
                        logHelper.setMessageId(RELEASE_ERROR);
                        logHelper.setException(e);
                        logHelper.writeLog();
                    }
                }
            }
        // CWIII-0053 SI 追加行
        }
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
 * $Log$
 */
