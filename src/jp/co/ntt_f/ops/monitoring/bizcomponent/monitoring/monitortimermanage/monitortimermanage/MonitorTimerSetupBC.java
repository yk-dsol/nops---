package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.monitortimermanage.monitortimermanage;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.services.timer.AbstractSchedulerTask;
import jp.co.ntt_f.ops.base.services.timer.BusinessComponentRunner;
import jp.co.ntt_f.ops.base.services.timer.IScheduleIterator;
import jp.co.ntt_f.ops.base.services.timer.SpecificTimeScheduleIterator;
import jp.co.ntt_f.ops.base.services.timer.TimerService;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.TimeoutInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.TimerSetupInfoBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 監視タイマ設定処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] (以下を参照)</p>
 * <ol type="1">
 * <li>タイマ設定電文より該当機能のタイマタスク情報を取得します。</li>
 * <li>タイマ管理機能に、該当機能のタイマタスクの登録・更新を依頼します。</li>
 * <li>監視タイマ管理テーブルに、該当機能のタイマタスク情報を登録・更新します。</li>
 * </ol>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 */
public final class MonitorTimerSetupBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorTimerSetupBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視タイマ設定処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(MonitorTimerSetupBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MonitorTimerSetupBC(BusinessComponentContext context) {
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
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 開始");
        }

        try {
            // コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // タイマ設定電文取得
            TimerSetupInfoBO timerSetupInfo =
                (TimerSetupInfoBO)context.get(MonitoringMsgKeyConstants.MONITOR_TIMER_SETUP_KEY);

            if (MHH.isDebug()) {
                MHH.debug("タイマ設定電文 timerSetupInfo " + timerSetupInfo.toString());
            }

            // タイムアウト日時
            Timestamp timeoutDt = timerSetupInfo.getTimeoutDt();

            int opcSbtCd = timerSetupInfo.getOpcSbtCd();   // 東西OPC識別CD
            String funcId = timerSetupInfo.getFuncId();     // 機能ID
            String billId = timerSetupInfo.getBillId();     // ビルID

            // タイムアウト電文生成
            TimeoutInfoBO timeoutInfo = new TimeoutInfoBO();
            timeoutInfo.setOpcSbtCd(opcSbtCd);
            timeoutInfo.setFuncId(funcId);
            timeoutInfo.setBillId(billId);
            if (MHH.isDebug()) {
                MHH.debug("タイムアウト電文 timeoutInfo " + timeoutInfo.toString());
            }

            // ビジネスコンポーネント起動タスクを作成します。
            AbstractSchedulerTask schedulerTask
                = new BusinessComponentRunner(timerSetupInfo.getStartBC(), timeoutInfo);

            // タイマ登録
            IScheduleIterator iteratorB = new SpecificTimeScheduleIterator(timeoutDt);

            // タイマ管理機能
            TimerService timer = TimerService.getInstance();

            // IPアドレス取得
            IpAddressBO ipAddress = new IpAddressBO();
            ipAddress.setIpAddress(AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS));

            if (MHH.isDebug()) {
                MHH.debug("IPアドレス ipAddress " + ipAddress.toString());
            }
            // 監視サーバ情報取得処理
            MonitorServerInfoGetDAO monitorServerInfoGetDAO = new MonitorServerInfoGetDAO(null);
            List lstMonitorSV = (List)monitorServerInfoGetDAO.select(conn, ipAddress);
            if (lstMonitorSV.isEmpty()) {
                writeNoDataLog(new String[]{"サーバ管理テーブル", "IPアドレス = " + ipAddress.getIpAddress()});
                throw new EscapeBusinessComponentException();
            }

            // サーバ管理ID取得
            ServermIdBO servermIdBO = (ServermIdBO)lstMonitorSV.get(0);
            if (MHH.isDebug()) {
                MHH.debug("サーバ管理ID servermId " + servermIdBO.toString());
            }
            // 監視タイマ管理情報（検索条件）
            KansiTimerInfoBO kansiTimerInfo = new KansiTimerInfoBO();
            kansiTimerInfo.setFuncId(funcId);
            kansiTimerInfo.setBillId(billId);
            kansiTimerInfo.setServermId(servermIdBO.getServermId());
            if (MHH.isDebug()) {
                MHH.debug("監視タイマ管理情報（検索条件） kansiTimerInfo " + kansiTimerInfo.toString());
            }

            // 監視タイマ管理情報取得処理
            KansiTimerInfoGetDAO kansiTimerInfoGetDAO = new KansiTimerInfoGetDAO(null);
            List lstKansiTimerInfo = (List)kansiTimerInfoGetDAO.select(conn, kansiTimerInfo);

            // 件数が０件の場合はタイマ登録処理を行う
            if (lstKansiTimerInfo.isEmpty()) {
                if (MHH.isDebug()) {
                    MHH.debug("▼▼▼ 件数が０件の場合はタイマ登録処理を行います。 ▼▼▼");
                }
                // タイマ管理機能へ登録
                String taskId = timer.schedule(opcSbtCd, schedulerTask, iteratorB, conn);

                kansiTimerInfo.setTaskId(taskId);
                kansiTimerInfo.setTimeoutDt(timeoutDt);

                if (MHH.isDebug()) {
                    MHH.debug("監視タイマ管理情報（登録情報） kansiTimerInfo " + kansiTimerInfo.toString());
                }
                // 監視サーバ管理登録処理
                KansiTimerEntryDAO kansiTimerEntryDAO = new KansiTimerEntryDAO(null);
                int ret = kansiTimerEntryDAO.insert(conn, kansiTimerInfo);
                if (ret == 0) {
                    MHH.debug("登録に失敗しました。");
                }

            // 件数が０件以上の場合はタイマ更新処理を行う
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("▼▼▼ 件数が０件以上の場合はタイマ更新処理を行います。 ▼▼▼");
                }
                // 監視タイマ管理情報（取得結果）
                KansiTimerInfoBO rowBO = (KansiTimerInfoBO)lstKansiTimerInfo.get(0);
                if (MHH.isDebug()) {
                    MHH.debug("監視タイマ管理情報（取得結果）rowBO " + rowBO.toString());
                }

                Timestamp nowTime = new Timestamp(System.currentTimeMillis());

                // タスクID設定
                String taskId = rowBO.getTaskId();

                // （システム日時＞監視タイマ管理Ｅ・タイムアウト日時、または、
                // 電文・タイムアウト日時＜監視タイマ管理・タイムアウト日時）かつ
                // タスクＩＤ≠空白の場合
                if ((nowTime.after(rowBO.getTimeoutDt())
                        || timeoutDt.before(rowBO.getTimeoutDt()))
                        && !taskId.trim().equals("")) {

                    // タイマ管理機能へ更新
                    boolean judge = timer.reschedule(taskId, iteratorB);

                    // 更新に失敗した場合
                    if (!judge) {
                        if (MHH.isDebug()) {
                            MHH.debug("▼▼▼ 更新に失敗した場合、タイマ管理機能へ登録します。 ▼▼▼");
                        }
                        // タイマ管理機能へ登録
                        iteratorB = new SpecificTimeScheduleIterator(timeoutDt);
                        taskId = timer.schedule(opcSbtCd, schedulerTask, iteratorB, conn);
                    }

                    kansiTimerInfo.setTaskId(taskId);
                    kansiTimerInfo.setTimeoutDt(timeoutDt);

                    if (MHH.isDebug()) {
                        MHH.debug("監視タイマ管理情報（更新情報） kansiTimerInfo " + kansiTimerInfo.toString());
                    }
                    // 監視タイマ管理更新処理
                    KansiTimerUpdDAO kansiTimerUpdDAO = new KansiTimerUpdDAO(null);
                    int ret =  kansiTimerUpdDAO.update(conn, kansiTimerInfo);
                    if (ret == 0) {
                        MHH.debug("監視タイマ管理Ｅの更新に失敗しました。");
                    }
                } else {
                    if (MHH.isDebug()) {
                        MHH.debug("（システム日時＞監視タイマ管理Ｅ・タイムアウト日時、または、"
                                + "電文・タイムアウト日時＜監視タイマ管理・タイムアウト日時）かつ、"
                                + "タスクＩＤ≠空白の条件が満たされなかったため、タイマの更新を行いません。");
                    }
                }


            }


        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 終了");
        }
    }

}

/*
 * $Log: MonitorTimerSetupBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
