package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.monitornodetrbl.monitornodetrbl;

import java.sql.SQLException;
import java.util.ArrayList;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.services.timer.AbstractSchedulerTask;
import jp.co.ntt_f.ops.base.services.timer.BusinessComponentRunner;
import jp.co.ntt_f.ops.base.services.timer.IScheduleIterator;
import jp.co.ntt_f.ops.base.services.timer.SpecificTimeScheduleIterator;
import jp.co.ntt_f.ops.base.services.timer.TimerService;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ServerSbtConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.timethrhld.TimeThrhldTimeoutBT;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.commtrblmanage.commtrblmanage.TimeoutMsgBT;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage.MaskManageTimeoutBT;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.monitoring.common.message.TimeoutInfoBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 監視SV引継/復旧イベントにおける監視タイマ再構築処理を実行します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
final class MonitorTimerRebuildBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorTimerRebuildBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(MonitorTimerRebuildBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視タイマ再構築処理";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MonitorTimerRebuildBC(BusinessComponentContext context) {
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


        // コンテキストからDB接続を取り出します。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // コンテキストから対象通信サーバのリストを取り出します。
        ArrayList mediationList = (ArrayList)context.get(TrblNodeInfoBO.NODE_BO_LIST_KEY);
        if (MHH.isDebug()) {
            MHH.debug("mediationList = " + mediationList.toString());
        }


        // 検索用のDAOです。
        AbstractSelectDAO getDAO = null;
        // 検索結果の一時格納用です。
        ArrayList ret = null;

        try {
            // 1) 自監視サーバのサーバ管理IDを取得します。
            getDAO = new ServermIdGetDAO();

            TrblNodeInfoBO thisNode = new TrblNodeInfoBO();
            thisNode.setIpAddress(AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS));  // *自サーバの*IPアドレス
            thisNode.setServerSbt(ServerSbtConstants.MONITORING);   // *自サーバの*サーバ種別("監視サーバ")

            // 取得できないことはないはずです。
            ret = (ArrayList)getDAO.select(conn, thisNode);
            long thisSrvId = ((Long)ret.get(0)).longValue();


            // 2) 再構築対象のタイマ情報を取得します。
            getDAO = new RebuildTimerGetDAO();
            ArrayList timerList = new ArrayList();

            for (int i = 0; i < mediationList.size(); i++) {

                TrblNodeInfoBO param = (TrblNodeInfoBO)mediationList.get(i);
                ret = (ArrayList)getDAO.select(conn, param);

                timerList.addAll(ret);
            }

            if (MHH.isDebug()) {
                MHH.debug("再構築対象タイマ情報: " + timerList.toString());
            }


            // 3) 取得したタイマ情報ごとに、タイマを再設定していきます。

            // コンテキストから東西OPC識別CDを取り出しておきます。
            TrblNodeInfoBO nodeInfo
                = (TrblNodeInfoBO)context.get(TrblNodeInfoBO.NODE_BO_KEY);
            int opcSbtCd = nodeInfo.getOpcSbtCd();
            // タイマ管理機能のインスタンスを取得します。
            TimerService timer = TimerService.getInstance();
            // 更新用DAOのインスタンスを生成しておきます。
            AbstractUpdateDAO reflectDAO = new TimerRebuildReflectDAO();
            // 監視タイマ管理E更新件数です。(デバッグ用)
            int updCnt = 0;

            for (int i = 0; i < timerList.size(); i++) {

                RebuildTimerInfoBO bo = (RebuildTimerInfoBO)timerList.get(i);
                String kinouCd = bo.getKinouCd();   // 機能CD

                // 機能CDから、タイムアウト後に起動するコンポーネントを決めます。
                IBusinessComponent startBC = null;

                if (kinouCd.equals(FunctionConstants.COMM_TRBL_MANAGE_ID)) {
                    // 通信異常管理機能
                    startBC = new TimeoutMsgBT();

                } else if (kinouCd.equals(FunctionConstants.TIMER_THRHLD_MANAGE_ID)) {
                    // 時間しきい値管理機能
                    startBC = new TimeThrhldTimeoutBT();

                } else if (kinouCd.equals(FunctionConstants.MSK_MANAGE_ID)) {
                    // マスク管理機能
                    startBC = new MaskManageTimeoutBT();

                } else {
                    // ありえないが
                    MHH.debug("不正な機能IDのため、タイマ設定しません。: " + bo.toString());
                    continue;
                }

                // タイムアウト電文をつくります。
                TimeoutInfoBO timeoutMsg = new TimeoutInfoBO();
                timeoutMsg.setOpcSbtCd(opcSbtCd);        // 東西OPC識別CD
                timeoutMsg.setFuncId(kinouCd);           // 機能ID <- 機能CD
                timeoutMsg.setBillId(bo.getBillId());    // ビルID


                // ビジネスコンポーネント起動タスクを作成します。
                AbstractSchedulerTask schedulerTask
                    = new BusinessComponentRunner(startBC, timeoutMsg);
                IScheduleIterator iteratorB
                    = new SpecificTimeScheduleIterator(bo.getTimeOut());

                // タイマを登録して、そのタスクIDを受け取ります。
                String taskId = timer.schedule(opcSbtCd, schedulerTask, iteratorB, conn);


                // 監視タイマ管理Eを、引継後のサーバタスクに更新します。
                bo.setTaskId(taskId);         // タスクID
                bo.setServermId(thisSrvId);   // サーバ管理ID

                updCnt += reflectDAO.update(conn, bo);
            }

            MHH.debug("監視タイマ管理E: " + updCnt + "件更新しました。");

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }


        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 終了");
        }
    }

}

/*
 * $Log: MonitorTimerRebuildBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
