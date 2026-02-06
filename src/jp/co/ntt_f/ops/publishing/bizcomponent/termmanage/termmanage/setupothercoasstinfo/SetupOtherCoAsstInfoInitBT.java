package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setupothercoasstinfo;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupothercoasstinfo.SetupOtherCoAsstInfoBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractTermManageBT;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 他社資産情報設定の初期表示情報取得ビジネストランザクションクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 平田 幸士
 */
public final class SetupOtherCoAsstInfoInitBT extends AbstractTermManageBT {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupOtherCoAsstInfoInitBT.java,v 1.3 2017/06/26 09:42:47 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SETUP_OTHER_CO_ASST_INFO_INIT_BT";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージ ID です。
     */
    private static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";

    /**
     * 接続の取得に失敗した場合に出力する画面用のメッセージ ID です。
     */
    private static final String C_CONNECTION_TIMEOUT_ERROR = "CZ00108";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SetupOtherCoAsstInfoInitBT.class);

    /**
     * リトライポイントです。
     */
    private int retryPoint = 0;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public SetupOtherCoAsstInfoInitBT(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] メイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
           throws BusinessComponentException, EscapeBusinessComponentException {
        // データソースコントローラの取得
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        // データコネクション
        DBConnection conn = null;
        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        if (MHH.isDebug()) {
            SetupOtherCoAsstInfoBO testBo = new SetupOtherCoAsstInfoBO();
            testBo = (SetupOtherCoAsstInfoBO)req;
            MHH.debug("BC:" + testBo + " ,processID = " + testBo.getProcessId());
        }

        if (retryPoint == 0) {
            try {
                // コネクションの取得
                conn = dscProxy.getDBConnection(req.getOpcSbtCd());
                if (conn == null) {
                    writeFatalLog(context);
                    //エラー電文
                    SetupOtherCoAsstInfoBO setupOtherCoAsstInfoResMessage = new SetupOtherCoAsstInfoBO(req);
                    setupOtherCoAsstInfoResMessage.setDialogMessageId(C_CONNECTION_TIMEOUT_ERROR);
                    setupOtherCoAsstInfoResMessage.
                         setDialogMessage(MessageHandlerUtil.getMessage(C_CONNECTION_TIMEOUT_ERROR));
                    setupOtherCoAsstInfoResMessage.setProcessResult(ProcessResultConstants.ERROR);
                    context.put(ICsMessage.RESPONSE_MESSAGE_KEY, setupOtherCoAsstInfoResMessage);
                    throw new EscapeBusinessComponentException();
                }

                // トランザクション開始
                conn.setAutoCommit(false);
                // コネクションの格納
                context.put(DB_CONNECTION_KEY, conn);

                // 検索処理実行
                SetupOtherCoAsstInfoInitBC component = new SetupOtherCoAsstInfoInitBC(context);
                component.action();

                //コミット
                conn.commit();

            } catch (SQLException e) {
                if (conn != null) {
                    try {
                        // ロールバック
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
                        closeDblinkCursor(context);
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
    }

    /**
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    private void writeFatalLog(BusinessComponentContext context) {
        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getPersonalUserId());
        logHelper.setMessageId(CONNECTION_TIMEOUT_ERROR);
        logHelper.writeLog();
    }
    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param e 警告ログの出力原因となった例外
     */
    private void writeWarningLog(BusinessComponentContext context, Exception e) {
        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getPersonalUserId());
        logHelper.setMessageId(RELEASE_ERROR);
        logHelper.setException(e);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 機能名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }
}

/*
 * $Log: SetupOtherCoAsstInfoInitBT.java,v $
 * Revision 1.3  2017/06/26 09:42:47  chin
 * III-V1-5-1 変更 コーディング完了(DBLink復元)
 *
 */