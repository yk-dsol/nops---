package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.commtrblmanage.commtrblmanage;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Calendar;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.message.eis.node.MsgAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 共通通信異常管理情報更新処理（復旧）クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 貞祥
 */
public final class CommonCommTrblUpdRestBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CommonCommTrblUpdRestBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "共通通信異常管理情報更新処理（復旧）";

    /**
     * コード値です。
     */
    private static final String CODE_PROP = "01";

    /**
     * 通信異常マスクタイマ値のデフォルト値です。
     */
    private static final int COMM_ERROR_MASKTIMER_DEFAULT = 120;

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(CommonCommTrblUpdRestBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public CommonCommTrblUpdRestBC(BusinessComponentContext context) {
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

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        // コネクションの取得
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // 警報情報電文の取得
        MsgAlarmInfoBO msgAlarmInfoBO = (MsgAlarmInfoBO)context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // 警報情報電文の取得します。
        AbstractEditAlarmInfoGroup editAlarmInfoGroup
            = (AbstractEditAlarmInfoGroup)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_GROUP_KEY);

        // 通信異常管理情報取得
        CommTrblAlarmGetBO commTrblAlarmGetBO
            = (CommTrblAlarmGetBO)context.get(CommTrblAlarmGetBO.COMM_TRBL_ALARM_MSG_KEY);

        // 更新処理
        int count = 0;
        try {

            // 通信異常マスクタイマ値取得
            int mskTimer = MultipurpCodeManager.getTimerProperty(
                                conn,
                                MultipurpCodeManager.COMM_ERROR_MASKTIMER,
                                CODE_PROP,
                                MultipurpCodeManager.CODE_PROP1,
                                COMM_ERROR_MASKTIMER_DEFAULT);

            // 設定時間取得処理
            Timestamp mskEndDt = getSetupTimer(msgAlarmInfoBO, mskTimer);

            if (MHH.isDebug()) {
                MHH.debug("通信異常マスクタイマ値のデフォルト値:" + COMM_ERROR_MASKTIMER_DEFAULT);
                MHH.debug("getTimerPropertyの戻り値:" + mskTimer);
                MHH.debug("設定時間取得処理の戻り値:" + mskEndDt);
            }

            // BO作成
            CommTrblManageInfoUpdBO commTrblManageInfoUpdBO = new CommTrblManageInfoUpdBO();
            // DBの作成
            CommTrblManageInfoUpdRestDAO commTrblManageInfoUpdRestDAO = new CommTrblManageInfoUpdRestDAO(null);
            // データセット
            commTrblManageInfoUpdBO.setKeihoId(editAlarmInfoGroup.getKeihoId());
            commTrblManageInfoUpdBO.setHAKeihoId(commTrblAlarmGetBO.getKeihoId());
            commTrblManageInfoUpdBO.setMskEndDt(mskEndDt);

            count = commTrblManageInfoUpdRestDAO.update(conn, commTrblManageInfoUpdBO);
            if (count != 1) {
                writeMsgValidLog();
                throw new EscapeBusinessComponentException();
            }
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "終了");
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
     * <p>[概 要] 設定時間を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param msgAlarmInfoBO 電文情報
     * @param addTimer 加算時間
     * @return 設定時間
     */
    public Timestamp getSetupTimer(MsgAlarmInfoBO msgAlarmInfoBO, int addTimer) {

        SimpleDateFormat format = new SimpleDateFormat("yyyyMMddHHmmss");

        format.parse(msgAlarmInfoBO.getClockInfo().getValue(), new ParsePosition(0));

        Calendar calendar = format.getCalendar();
        calendar.add(Calendar.SECOND, addTimer);

        Timestamp setupTime = new Timestamp(calendar.getTimeInMillis());

        return setupTime;
    }


}

/*
 * $Log: CommonCommTrblUpdRestBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
