package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.SQLException;
import java.util.ArrayList;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.timer.ITimeoutMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.MaskManageMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.TimerResetupFlgConstants;
import jp.co.ntt_f.ops.monitoring.common.message.TimeoutInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.TimerSetupInfoBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] タイマ設定電文の項目をセットするビジネスコンポーネントです。</p>
 * <p>[詳 細] マスク管理機能内で使用します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
final class TimerSetupMsgEditBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TimerSetupMsgEditBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "タイマ設定電文編集処理";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(TimerSetupMsgEditBC.class);


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public TimerSetupMsgEditBC(BusinessComponentContext context) {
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


        // コンテキストから編集対象のタイマ設定電文を取り出します。
        TimerSetupInfoBO timer
            = (TimerSetupInfoBO)context.get(MonitoringMsgKeyConstants.MONITOR_TIMER_SETUP_KEY);

        // DB接続を取り出します。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        // タイムアウト電文を取り出します。
        TimeoutInfoBO msg
            = (TimeoutInfoBO)context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);
        // タイムアウト判定情報を取り出します。
        TimeoutJudgeInfoBO judgeInfo
            = (TimeoutJudgeInfoBO)context.get(MaskManageMsgKeyConstants.TIMEOUT_KEY);


        // 次回タイムアウト日時を取得します。

        AbstractSelectDAO nextGetDAO = new NextTimeoutGetDAO();
        ArrayList ret = null;

        // タイムアウト判定情報をリストにセットして渡します。(警報マスク管理変更処理とDAOを共用するため)
        SrchKeyListBO param = new SrchKeyListBO();
        param.getKeyList().add(judgeInfo);

        try {
            ret = (ArrayList)nextGetDAO.select(conn, param);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }


        // タイムアウト日時が取得できた場合:
        if (!ret.isEmpty()) {

            if (MHH.isDebug()) {
                MHH.debug("取得タイムアウト日時: " + ret.toString());
            }

            NextTimeoutInfoBO nextInfo = (NextTimeoutInfoBO)ret.get(0);

            if (nextInfo.getTimeoutDt() != null) {

                timer.setFuncId(FunctionConstants.MSK_MANAGE_ID);  // 機能ID
                timer.setBillId(nextInfo.getBillId());             // ビルID
                timer.setTimeoutDt(nextInfo.getTimeoutDt());       // タイムアウト日時
                timer.setStartBC(new MaskManageTimeoutBT());       // 起動用BT
                timer.setOpcSbtCd(msg.getOpcSbtCd());              // 東西OPC識別CD
                // タイマ再設定フラグ = "更新"
                timer.setTimerResetupFlg(TimerResetupFlgConstants.UPDATE_NORMAL);

                if (MHH.isDebug()) {
                    MHH.debug("タイマ設定電文: " + timer.toString());
                }

            } else {
                // 日時がセットされていない場合: タイマ再設定フラグ = "削除"
                timer.setTimerResetupFlg(TimerResetupFlgConstants.DELETE_NORMAL);
            }

        } else {
            // 日時が取得できない場合: タイマ再設定フラグ = "削除"
            timer.setTimerResetupFlg(TimerResetupFlgConstants.DELETE_NORMAL);
        }


        MHH.debug(FUNCTION_NAME + " 終了");
    }

}

/*
 * $Log: TimerSetupMsgEditBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
