package jp.co.ntt_f.ops.mediation.common.bizcomponent.replyrecv;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.timer.ITimeoutMessage;
import jp.co.ntt_f.ops.base.services.timer.AbstractSchedulerTask;
import jp.co.ntt_f.ops.base.services.timer.BusinessComponentRunner;
import jp.co.ntt_f.ops.base.services.timer.DelayScheduleIterator;
import jp.co.ntt_f.ops.base.services.timer.IScheduleIterator;
import jp.co.ntt_f.ops.base.services.timer.ITimeSpan;
import jp.co.ntt_f.ops.base.services.timer.SimpleTimeSpan;
import jp.co.ntt_f.ops.base.services.timer.TimerService;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 応答受信タイマ依頼処理を実行するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
public final class ReplyRecvTimerReqBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ReplyRecvTimerReqBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "応答受信タイマ依頼処理";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "ReplyRecvTimerReqBC";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(ReplyRecvTimerReqBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ReplyRecvTimerReqBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public ReplyRecvTimerReqBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 開始ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        ITimeoutMessage message = (ITimeoutMessage)context.get(ReplyRecvTimeoutNoticeBO.PARAM_KEY);

        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(message.getUserId());
        infoLogHelper.setMessageId(ReplyRecvConstants.MSG_ID_START);
        infoLogHelper.setMessageValues(new Object[]{FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        ITimeoutMessage message = (ITimeoutMessage)context.get(ReplyRecvTimeoutNoticeBO.PARAM_KEY);

        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(message.getUserId());
        infoLogHelper.setMessageId(ReplyRecvConstants.MSG_ID_END);
        infoLogHelper.setMessageValues(new Object[]{FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] 応答受信タイマ依頼処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        try {

            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // 応答受信タイムアウト通知電文取得
            ReplyRecvTimeoutNoticeBO timeoutBO = (ReplyRecvTimeoutNoticeBO)
                                                  context.get(ReplyRecvTimeoutNoticeBO.PARAM_KEY);

            if (MHH.isDebug()) {
                MHH.debug("応答受信タイムアウト通知電文：" + timeoutBO);
            }

            // デフォルトのタイムアウト時間を設定
            int defaultTime = NullValueConstants.INT_NULL;
            String oprtCd = timeoutBO.getOprtCd();
            if (oprtCd.equals(ReplyRecvConstants.OPRT_CD_WATTMETER)
               || oprtCd.equals(ReplyRecvConstants.OPRT_CD_REMOTE_DT_GEN)
               || oprtCd.equals(ReplyRecvConstants.OPRT_CD_AIRCON_TEMPT_GET)) {
                // 電力量計測応答タイムアウト
                // 遠隔試験DT発生タイムアウト
                // 空調温度設定取得タイムアウトの場合
                defaultTime = 150;
            } else if (oprtCd.equals(ReplyRecvConstants.OPRT_CD_REMOTE_DT_REST)) {
                // 遠隔試験DT復旧タイムアウトの場合
                defaultTime = 300;
            } else if (oprtCd.equals(ReplyRecvConstants.OPRT_CD_SYSTEM_ALARM)) {
                // システム警報試験タイムアウトの場合
                defaultTime = 15;
            } else {
                // 上記以外の場合
                defaultTime = 30;
            }

            // 汎用コードマスタからタイムアウト時間を取得
            int timeoutSec = MultipurpCodeManager.getTimerProperty
                                (conn, MultipurpCodeManager.REPLY_RECV_TIMER_VALUE,
                                 oprtCd, MultipurpCodeManager.CODE_PROP1, defaultTime);

            ITimeSpan timeSpan = new SimpleTimeSpan(0, 0, 0, timeoutSec);
            IScheduleIterator iterator;
            // 現在の時間から一定の間隔遅延した時間に一度だけ実行
            iterator = new DelayScheduleIterator(timeSpan);

            if (MHH.isDebug()) {
                MHH.debug("タスク実行時間の反復子：" + iterator);
            }

            // タスク生成
            AbstractSchedulerTask task = new BusinessComponentRunner(new ReplyTimeoutBT(), timeoutBO);

            // 永続化しない
            task.setPersistable(false);

            TimerService timer = TimerService.getInstance();
            String taskId = timer.schedule(timeoutBO.getOpcSbtCd(), task, iterator, conn);

            // 戻り値設定
            timeoutBO.setTaskId(taskId);

        } catch (SQLException e) {
            // データベースアクセスエラー
            throw new BusinessComponentException(e.getMessage(), e);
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
 * $Log: ReplyRecvTimerReqBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
