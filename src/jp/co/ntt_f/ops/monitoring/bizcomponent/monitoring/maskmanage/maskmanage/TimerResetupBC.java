package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.SQLException;
import java.util.ArrayList;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.monitortimermanage.monitortimermanage.MonitorTimerSetupBC;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.MaskManageMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.TimerSetupInfoBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] タイマ再設定処理のビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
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
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public TimerResetupBC(BusinessComponentContext context) {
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

        MHH.debug(FUNCTION_NAME + " 開始");


        // コンテキストからDB接続を取り出します。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // コンテキストからタイムアウト判定情報を取り出します。
        TimeoutJudgeInfoBO judgeInfo
            = (TimeoutJudgeInfoBO)context.get(MaskManageMsgKeyConstants.TIMEOUT_KEY);


        // 次回タイムアウト日時を取得します。

        AbstractSelectDAO nextGetDAO = new NextTimeoutGetDAO();
        ArrayList ret = null;

        // タイムアウト判定情報をパラメータに設定します。
        // DAOを他の処理と共有できるようにリストにして渡しています。
        SrchKeyListBO param = new SrchKeyListBO();
        param.getKeyList().add(judgeInfo);

        try {
            ret = (ArrayList)nextGetDAO.select(conn, param);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        if (MHH.isDebug()) {
            if (!ret.isEmpty()) {
                MHH.debug("取得タイムアウト日時: " + ret.toString());
            }
        }

        // コンテキストから東西OPC識別CDを取得します。
        Integer opcSbtCd = (Integer)context.get(MaskManageMsgKeyConstants.OPC_KEY);

        // タイムアウト日時が取得できたビルについて、タイマを設定します。
        for (int i = 0; i < ret.size(); i++) {

            NextTimeoutInfoBO row = (NextTimeoutInfoBO)ret.get(i);

            // タイムアウト日時が設定されていた場合:
            if (row.getTimeoutDt() != null) {

                // タイマ設定電文を生成します。
                TimerSetupInfoBO timer = new TimerSetupInfoBO();

                timer.setFuncId(FunctionConstants.MSK_MANAGE_ID);  // 機能ID
                timer.setBillId(row.getBillId());                  // ビルID
                timer.setTimeoutDt(row.getTimeoutDt());            // タイマ設定日時
                timer.setStartBC(new MaskManageTimeoutBT());       // 起動用BT
                timer.setOpcSbtCd(opcSbtCd.intValue());            // 東西OPC識別CD

                // コンテキストにタイマ設定電文をセットして、監視タイマ管理機能の処理を実行します。
                context.put(MonitoringMsgKeyConstants.MONITOR_TIMER_SETUP_KEY, timer);
                IBusinessComponent bc = new MonitorTimerSetupBC(context);
                bc.action();
            }
        }

        MHH.debug(FUNCTION_NAME + " 終了");
    }

}

/*
 * $Log: TimerResetupBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
