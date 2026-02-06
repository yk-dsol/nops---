package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrl.remotectrl;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.services.timer.AbstractSchedulerTask;
import jp.co.ntt_f.ops.base.services.timer.BusinessComponentRunner;
import jp.co.ntt_f.ops.base.services.timer.DelayScheduleIterator;
import jp.co.ntt_f.ops.base.services.timer.IScheduleIterator;
import jp.co.ntt_f.ops.base.services.timer.ITimeSpan;
import jp.co.ntt_f.ops.base.services.timer.SimpleTimeSpan;
import jp.co.ntt_f.ops.base.services.timer.TimerService;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 制御待ちタイムアウト依頼処理です。</p>
 * <p>[詳 細] タイマ管理機能に応答受信タイムアウト通知依頼を行います。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/5/26 CWK2-0083 SP 対応により追加。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 野崎 啓史
 */

public class CtrlWaitTimeoutReqBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CtrlWaitTimeoutReqBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "制御待ちタイムアウト依頼処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(CtrlWaitTimeoutReqBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public CtrlWaitTimeoutReqBC(BusinessComponentContext context) {
        super(context);

    }

    /**
     * <p>[概 要] 制御待ちタイムアウト通知依頼処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 制御待ちタイムアウト依頼処理に失敗した場合
     * @throws EscapeBusinessComponentException 制御待ちタイムアウト依頼処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        try {
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);
            CtrlWaitTimeoutBO timerBo = (CtrlWaitTimeoutBO) context.get(CtrlWaitTimeoutBO.PARAM_KEY);

            if (MHH.isDebug()) {
                MHH.debug(FUNCTION_NAME + " 開始");
                MHH.debug("制御待ちタイムアウト依頼電文 : " + timerBo);
            }

            // タイマ登録する
            // 運転状態取得の定間隔スケジュール
            ITimeSpan span = new SimpleTimeSpan(0, 0, 0, timerBo.getActInterval());

            // タイマ開始要求のスケジューラ
            IScheduleIterator scheduler = new DelayScheduleIterator(span);
            AbstractSchedulerTask schedulerTask = new BusinessComponentRunner(new CtrlWaitTimeoutBT(), timerBo);

            //タスクを永続化
            schedulerTask.setPersistable(true);

            // タイマ管理機能へタスクを登録
            TimerService timer = TimerService.getInstance();
            timer.schedule(timerBo.getOpcSbtCd(), schedulerTask, scheduler, conn);
            if (MHH.isDebug()) {
                MHH.debug(FUNCTION_NAME + " 終了");
            }
        } catch (SQLException e) {

            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 実行機能名です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }

}

/*
 * $Log: CtrlWaitTimeoutReqBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */