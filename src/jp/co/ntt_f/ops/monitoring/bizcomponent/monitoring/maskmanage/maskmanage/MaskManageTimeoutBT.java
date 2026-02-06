package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.SQLException;
import java.sql.Timestamp;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.timer.AbstractTimeoutMessage;
import jp.co.ntt_f.ops.base.message.timer.ITimeoutMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.publishcomm.MsgSendStartPublishingBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.monitortimermanage.monitortimermanage.MonitorTimeoutInitBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.monitortimermanage.monitortimermanage.MonitorTimerResetupBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.synchroctrl.synchroctrl.TimerSynchroCtrlBC;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.MaskManageMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.TimeoutInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.TimerSetupInfoBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] マスク管理タイムアウト制御ビジネストランザクションです。</p>
 * <p>[詳 細] タイムアウト電文受信時のデータベース接続を管理します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/04/19 CWK2-0120 SP 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 * @author 2006/04/19 伴 宏瑛 CWK2-0120 SP バグ修正
 */
public final class MaskManageTimeoutBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MaskManageTimeoutBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME
        = FunctionConstants.MSK_MANAGE_NM + "(タイムアウト電文マスク処理)";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(MaskManageTimeoutBT.class);

    /**
     * コミット済みフラグです。
     */
    private boolean blnCommitted = false;

    /**
     * タイムアウトエラーフラグです。
     */
    private boolean blnTimeoutErrorFlg = true;


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MaskManageTimeoutBT() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public MaskManageTimeoutBT(BusinessComponentContext context) {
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


        // DB障害によるリトライ時の場合
        if (dbProblemRetryFlg) {
            // リトライ不可の場合
            if (blnCommitted) {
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

        // データソースコントローラの取得
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        // データコネクション
        DBConnection conn = null;


        // 監視タイマ設定電文を生成して、コンテキストにセットします。
        TimerSetupInfoBO timer = new TimerSetupInfoBO();
        context.put(MonitoringMsgKeyConstants.MONITOR_TIMER_SETUP_KEY, timer);


        // 受信したタイムアウト電文です。
        AbstractTimeoutMessage recvMsg
            = (AbstractTimeoutMessage)context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);

        try {
            // コネクションの取得
            conn = dscProxy.getDBConnection(recvMsg.getOpcSbtCd());

            // データベース接続の取得に失敗することはまずありえないのですが
            // 念のため、取得できたかどうかをチェックします。
            if (conn == null) {
                FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setMessageId("LZ00112");
                logHelper.writeLog();
                throw new EscapeBusinessComponentException();
            }

            // コネクションの格納
            context.put(DB_CONNECTION_KEY, conn);

            // ビジネスコンポーネント
            IBusinessComponent bc;

            // 監視処理同期制御機能の実行
            bc = new TimerSynchroCtrlBC(context);
            bc.action();

            // リトライ中ではない場合:
            if (!dbProblemRetryFlg) {
                // 監視タイマ初期処理を実行します。
                bc = new MonitorTimeoutInitBC(context);
                bc.action();
                // 自監視SVではなかった場合、EscapeBusinessComponentExceptionを受けます
                //  -> finallyにて監視タイマ再設定処理を実行
            }


            // タイムアウト処理を実行します。
            doTimeout(context);


            // トランザクションをコミット
            conn.commit();

            // コミット済みフラグを設定
            blnCommitted = true;


            // サーバ間通信機能（監視・対配信）・電文送信開始処理を実行します。
            // *コミットしてから*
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

                // 監視タイマ再設定処理を実行します。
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
     * <p>[概 要] タイムアウト処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    private void doTimeout(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // コンテキストからタイムアウト電文を取り出します。
        TimeoutInfoBO msg
            = (TimeoutInfoBO)context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);

        if (MHH.isDebug()) {
            MHH.debug("受信電文: " + msg.toString());
        }


        // タイムアウト電文から東西OPC識別CDを抜いてコンテキストに再マップします。
        //   -> 警報マスク設定情報通知処理、フラグ状態変更通知処理で使います。
        int opcSbtCd = msg.getOpcSbtCd();
        context.put(MaskManageMsgKeyConstants.OPC_KEY, new Integer(opcSbtCd));

        // タイムアウト処理実行の判定基準となるシステム日時です。
        Timestamp timeoutSysDt = new Timestamp(System.currentTimeMillis());

        // タイムアウト判定情報BOを生成して、コンテキストにセットします。
        TimeoutJudgeInfoBO judgeInfo = new TimeoutJudgeInfoBO();
        judgeInfo.setBillId(msg.getBillId());      // ビルID
        judgeInfo.setTimeoutSysDt(timeoutSysDt);   // システム日時

        if (MHH.isDebug()) {
            MHH.debug(judgeInfo.toString());
        }

        context.put(MaskManageMsgKeyConstants.TIMEOUT_KEY, judgeInfo);

        // 空のワークエリアを生成してコンテキストにセットします。
        MaskManageWorkAreaBO workArea = new MaskManageWorkAreaBO();
        context.put(MaskManageWorkAreaBO.MESSAGE_KEY, workArea);


        // 実行するビジネスコンポーネントを格納します。
        IBusinessComponent bc = null;

        // 各タイムアウト処理を順次実行していきます。

        // タイマ設定電文編集処理
        bc = new TimerSetupMsgEditBC(context);
        bc.action();

        // 放電・停電待ちタイムアウト処理
        bc = new WaitingTimeoutBC(context);
        bc.action();

        // 停電マスクタイムアウト処理
        bc = new PowerfailMaskTimeoutBC(context);
        bc.action();

        // 復電マスクタイムアウト処理
        bc = new PowerfailRestTimeoutBC(context);
        bc.action();

        // CWK2-0120 SP 削除開始
        //// 警報マスク設定情報通知処理
        //bc = new AlarmMaskSetupInfoNoticeBC(context);
        //bc.action();
        // CWK2-0120 SP 削除終了

        // 警報マスク開始処理
        bc = new AlarmMaskStartBC(context);
        bc.action();

        // 警報マスク終了処理
        bc = new AlarmMaskEndBC(context);
        bc.action();

        // 複合フラグ判定結果反映処理
        bc = new MultiFlagJudgeResultRefrectBC(context);
        bc.action();

        // フラグ状態変化情報通知処理
        bc = new FlagStatChgNoticeBC(context);
        bc.action();
    }

    /**
     * <p>[概 要] 監視タイマ設定処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] (以下を参照)</p>
     * <ol type="1">
     * <li>正常時（blnCommitted = true）の場合、監視タイマ設定処理を実行します。</li>
     * <li>異常時（blnCommitted = false）の場合、異常時用監視タイマ設定処理を実行します。</li>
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
 * $Log: MaskManageTimeoutBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
