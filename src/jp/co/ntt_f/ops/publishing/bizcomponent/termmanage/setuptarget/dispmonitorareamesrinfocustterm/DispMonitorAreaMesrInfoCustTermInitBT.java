package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.setuptarget.dispmonitorareamesrinfocustterm;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.bizcomponent.eventhistory.EventHistoryManageBO;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.util.db.EventHistoryUtil;
import jp.co.ntt_f.ops.message.cs.termmanage.setuptarget.dispmonitorareamesrinfocustterm.DispMonitorAreaMesrInfoCustTermBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractTermManageBT;
// CWK2-0023S後 削除行
//import jp.co.ntt_f.ops.publishing.common.services.util.EditEventHistoryUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 監視区域表示(災対・情報表示・お客様監視) 初期処理のビジネストランザクションです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/12/01 CWK2-0023 S後 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 八木橋 学
 * @author 2006/12/01 野崎 啓史 CWK2-0023 S後 故障対応
 * @see AbstractTermManageBT
 */
public final class DispMonitorAreaMesrInfoCustTermInitBT extends AbstractTermManageBT {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DispMonitorAreaMesrInfoCustTermInitBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "DISP_MONITOR_AREA_MESR_INFO_CUST_TERM_INIT_BT";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージ ID です。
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

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * BOオブジェクトです。
     */
    private DispMonitorAreaMesrInfoCustTermBO bo = null;

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(DispMonitorAreaMesrInfoCustTermInitBT.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public DispMonitorAreaMesrInfoCustTermInitBT(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException       SQLエラー
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
    */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("スタート！！:" + FUNCTION_NAME);
            MHH.debug("Start:" + FUNCTION_NAME);
        }

        // データソースコントローラの取得
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        // データコネクション
        DBConnection conn = null;
        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        bo =  (DispMonitorAreaMesrInfoCustTermBO)req;

        if (retryPoint == 0) {
            try {
                // コネクションの取得
                conn = dscProxy.getDBConnection(req.getOpcSbtCd());

                if (conn == null) {

                    writeFatalLog(context);
                    //エラー電文
                    DispMonitorAreaMesrInfoCustTermBO dmasResMessage
                        = new DispMonitorAreaMesrInfoCustTermBO(req);

                    dmasResMessage.setDialogMessageId(C_CONNECTION_TIMEOUT_ERROR);

                    dmasResMessage.
                        setDialogMessage(MessageHandlerUtil.getMessage(C_CONNECTION_TIMEOUT_ERROR));

                    dmasResMessage.setProcessResult(ProcessResultConstants.ERROR);

                    context.put(ICsMessage.RESPONSE_MESSAGE_KEY, dmasResMessage);

                    throw new EscapeBusinessComponentException();
                }

                // トランザクション開始
                conn.setAutoCommit(false);
                // コネクションの格納
                context.put(DB_CONNECTION_KEY, conn);

                // 検索処理実行
                DispMonitorAreaMesrInfoCustTermInitBC component = new DispMonitorAreaMesrInfoCustTermInitBC(context);
                component.action();

                //コミット
                conn.commit();

            } catch (SQLException e) {
                //SQL異常の場合の処理
                if (conn != null) {
                    try {
                        conn.rollback();
                    } catch (SQLException es) {
                        throw new BusinessComponentException(es.getMessage(), es);
                    }
                }
                throw new BusinessComponentException(e.getMessage(), e);
            } catch (EscapeBusinessComponentException eb) {
                if (conn != null) {
                    try {
                        conn.rollback();
                    } catch (SQLException es) {
                        throw new BusinessComponentException(es.getMessage(), es);
                    }
                }
                throw eb;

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
                        //コネクションのクローズに失敗した場合に警告ログをだす
                        writeWarningLog(context, e);
                    }
                }
            }

            // イベント履歴登録機能
            EventHistoryManageBO eventHistory = new EventHistoryManageBO(bo);

            eventHistory.setItemNumId("0");
            eventHistory.setMessageId(bo.getMessageId());

            // CWK2-0023S後 削除開始
            //// 操作履歴登録パラメータの東西ＯＰＣ識別ＣＤを編集する。
            //EditEventHistoryUtil.editOpssbtCd(eventHistory);
            // CWK2-0023S後 削除終了
            // 操作履歴登録処理（イベント履歴登録機能）の実行
            EventHistoryUtil.addEventHistory(eventHistory);

        }

        if (!dbProblemRetryFlg) {
            //リトライポイント
            retryPoint = 1;
            //ビジネスコンポーネントコンテキスト退避
            businessComponentContextStock = (BusinessComponentContext) context.clone();
        }

        if (MHH.isDebug()) {
            MHH.debug("End:" + FUNCTION_NAME);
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
}

/*
 * $Log: DispMonitorAreaMesrInfoCustTermInitBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */