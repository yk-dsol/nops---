package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.commtrblmanage.commtrblmanage;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.monitortimermanage.monitortimermanage.MonitorTimerSetupBC;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.EditMsgAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.TimerSetupInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] タイマ再設定処理クラスです。</p>
 * <p>[詳 細] タイマ設定電文を生成し、監視タイマ管理機能に送信します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 貞祥
 */
final class TimerResetupBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TimerResetupBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "タイマ再設定処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(TimerResetupBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public TimerResetupBC(BusinessComponentContext context) {
        super(context);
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

        try {
            // コネクションの取得を行います。
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // 編集用警報情報電文の取得
            EditMsgAlarmInfoBO editMsgAlarmInfoBO
                = (EditMsgAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);

            // 編集用警報情報を取得
            AbstractEditAlarmInfoGroup editAlarmInfoGroup =
                    (AbstractEditAlarmInfoGroup)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_GROUP_KEY);

            String billId = editAlarmInfoGroup.getAlarmInfoGroup().getBillId().toString();

            // BO取得
            NextActSetupTimeBO nextActSetupTimeBO = new NextActSetupTimeBO();

            // DBの作成
            NextActSetupTimeGetDAO nextActSetupTimeGetDAO = new NextActSetupTimeGetDAO(null);

            // 次回実行設定日時検索条件を格納します。
            nextActSetupTimeBO.setBillId(billId);

            // マスク終了日時取得
            List nextActSetupTimeLst = (List)nextActSetupTimeGetDAO.select(conn, nextActSetupTimeBO);

            if (nextActSetupTimeLst.size() > 0) {
                // 取得した次回実行設定日時を格納します。
                NextActSetupTimeBO rowNextActSetup = (NextActSetupTimeBO)nextActSetupTimeLst.get(0);

                TimerSetupInfoBO timerSetupInfoBO = new TimerSetupInfoBO();

                timerSetupInfoBO.setStartBC(new TimeoutMsgBT());
                timerSetupInfoBO.setFuncId(FunctionConstants.COMM_TRBL_MANAGE_ID);
                timerSetupInfoBO.setBillId(nextActSetupTimeBO.getBillId());
                timerSetupInfoBO.setTimeoutDt(rowNextActSetup.getMskEndDt());
                timerSetupInfoBO.setOpcSbtCd(editMsgAlarmInfoBO.getOpcSbtCd());

                context.put(MonitoringMsgKeyConstants.MONITOR_TIMER_SETUP_KEY, timerSetupInfoBO);

                // 監視タイマ管理機能を実装する
                IBusinessComponent bc = new MonitorTimerSetupBC(context);
                bc.action();

            }
        } catch (SQLException e) {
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
 * $Log: TimerResetupBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
