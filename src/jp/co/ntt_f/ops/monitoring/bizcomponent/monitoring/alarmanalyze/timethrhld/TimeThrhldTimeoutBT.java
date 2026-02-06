package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.timethrhld;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.timer.ITimeoutMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.mediationcomm.MsgSendStartMediationBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.publishcomm.MsgSendStartPublishingBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.monitortimermanage.monitortimermanage.MonitorTimeoutInitBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.monitortimermanage.monitortimermanage.MonitorTimerResetupBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.synchroctrl.synchroctrl.TimerSynchroCtrlBC;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.TimeoutInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.TimerSetupInfoBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] タイムアウト制御ビジネストランザクションです。</p>
 * <p>[詳 細] データベース接続の取得と警報分析登録処理を実行するためのクラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/5/29 CWK2-0155 SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 大介
 * @author 2006/05/29 鈴木 加奈 CWK2-0155 SP 機能改善
 */
public class TimeThrhldTimeoutBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TimeThrhldTimeoutBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = FunctionConstants.TIMER_THRHLD_MANAGE_NM;

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(TimeThrhldTimeoutBT.class);

    /**
     * コミット済みフラグ
     */
    private boolean blnCommitted = false;

    /**
     * タイムアウトエラーフラグ
     */
    private boolean blnTimeoutErrorFlg = true;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TimeThrhldTimeoutBT() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public TimeThrhldTimeoutBT(BusinessComponentContext context) {
        super(context);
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
     * <p>[概 要] 業務処理を実行します。</p>
     * <p>[詳 細] データベース接続の取得とビジネスコンポーネントの実行を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // 開始ログを出力します。
        InformationLogHelper infoLogHelper = new InformationLogHelper();

        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setMessageId("LZ00106");
        infoLogHelper.setMessageValues(new Object[]{FUNCTION_NAME});
        infoLogHelper.writeLog();

        // ＤＢ障害によりリトライ時の場合の処理です。
        if (dbProblemRetryFlg) {
            // リトライが不可能な場合の処理です。
            if (blnCommitted) {
                ErrorLogHelper logHelper = new ErrorLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                // CWK2-0155 SP 修正行
//                logHelper.setMessageId("LZ00114");
                logHelper.setMessageId("LA00014");
                logHelper.writeLog();
                throw new EscapeBusinessComponentException();
            }
            InformationLogHelper logHelper = new InformationLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            // CWK2-0155 SP 修正行
//            logHelper.setMessageId("LZ00113");
            logHelper.setMessageId("LA00013");
            logHelper.writeLog();
        }

        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        DBConnection conn = null;

        // コンテキストからタイムアウト電文を取得します。
        TimeoutInfoBO message
            = (TimeoutInfoBO)context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);

        // 監視タイマ設定電文の生成を行います
        TimerSetupInfoBO timerSetupInfoBO = new TimerSetupInfoBO();
        context.put(MonitoringMsgKeyConstants.MONITOR_TIMER_SETUP_KEY, timerSetupInfoBO);

        try {
            // データベース接続を取得します。
            conn = dscProxy.getDBConnection(message.getOpcSbtCd());

            // データベース接続の取得できたかどうかをチェックします。
            if (conn == null) {
                // データベース接続の取得に失敗した場合はログを出力します。
                FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                logHelper.setExecutorName(getFunctionName());
                logHelper.setMessageId("LZ00112");
                logHelper.writeLog();
                throw new EscapeBusinessComponentException();
            }

            context.put(DB_CONNECTION_KEY, conn);

            IBusinessComponent bc;

            // 監視処理同期制御機能の実行
            bc = new TimerSynchroCtrlBC(context);
            bc.action();

            if (!dbProblemRetryFlg) {
                // 監視タイマの初期処理を実行します。
                bc = new MonitorTimeoutInitBC(context);
                bc.action();
            }

            // 時間しきい値タイムアウト処理を実行します。
            bc = new TimeThrhldTimeoutBC(context);
            bc.action();

            conn.commit();

            // コミット済みフラグの設定です。
            blnCommitted = true;

            // サーバ間通信機能（監視・対通信）・電文送信開始処理の実行
            bc = new MsgSendStartMediationBC(context);
            bc.action();

            // サーバ間通信機能（監視・対配信）・電文送信開始処理の実行
            bc = new MsgSendStartPublishingBC(context);
            bc.action();

        } catch (SQLException sqlEx) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rbEx) {
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        } catch (BusinessComponentException bcEx) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rbEx) {
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            throw bcEx;
        } catch (EscapeBusinessComponentException escEx) {
            blnTimeoutErrorFlg = false;

            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rbEx) {
                    throw new EscapeBusinessComponentException();
                }
            }
            throw escEx;
        } finally {

            if (conn != null) {

                // 監視タイマ再設定用のタイマ設定情報をコンテキストへ設定
                context.put(MonitoringMsgKeyConstants.MONITOR_TIMER_SETUP_KEY, timerSetupInfoBO);

                // 監視タイマ再設定処理の実行
                monitorTimerResetup(context);

            }

            // 終了ログを出力します。
            infoLogHelper.setExecutorName(FUNCTION_NAME);
            infoLogHelper.setMessageId("LZ00107");
            infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
            infoLogHelper.writeLog();
        }
    }

    /**
     * <p>[概 要] 監視タイマ再設定処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] (以下を参照)</p>
     * <ol type="1">
     * <li>正常時の場合、監視タイマ再設定処理を実行します。</li>
     * <li>異常時の場合、エラーログを出力後、監視タイマ再設定処理を実行します。</li>
     * </ol>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    private void monitorTimerResetup(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException  {

        // データベース接続を取得します。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        try {

            IBusinessComponent bc;

            if (!blnCommitted && blnTimeoutErrorFlg) {

                // コンテキストからタイムアウト電文を取得します。
                TimeoutInfoBO message
                    = (TimeoutInfoBO)context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);

                // ログ出力「タイムアウト処理に失敗しました。」");
                ErrorLogHelper logHelper = new ErrorLogHelper();
                logHelper.setExecutorName(getFunctionName());
                logHelper.setMessageValues(
                        new String[]{message.getFuncId(), message.getBillId(), message.getCurrentTaskId()});
                logHelper.setMessageId("LA00021");
                logHelper.writeLog();
            }

            // 監視タイマ再設定処理の実行
            bc = new MonitorTimerResetupBC(context);
            bc.action();

            conn.commit();

        } catch (SQLException sqlEx) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rbEx) {
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        } catch (BusinessComponentException bcEx) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rbEx) {
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            throw bcEx;
        } catch (EscapeBusinessComponentException escEx) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rbEx) {
                    throw new EscapeBusinessComponentException();
                }
            }
            throw escEx;
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException closeEx) {
                    WarningLogHelper logHelper = new WarningLogHelper();
                    logHelper.setExecutorName(getFunctionName());
                    logHelper.setMessageId("LZ00110");
                    logHelper.setException(closeEx);
                    logHelper.writeLog();
                }
            }
        }

    }

}

/*
 * $Log: TimeThrhldTimeoutBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
