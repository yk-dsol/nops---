package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.synchroctrl.synchroctrl;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.message.eis.node.AlarmMaskChgNoticeBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 警報マスク処理同期制御処理クラスです。</p>
 * <p>[詳 細] 警報マスクの処理において、同期制御を行います。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伴 宏瑛
 */
public final class AlarmMaskSynchroCtrlBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmMaskSynchroCtrlBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報マスク処理同期制御処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(AlarmMaskSynchroCtrlBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public AlarmMaskSynchroCtrlBC(BusinessComponentContext context) {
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

        // コネクションの取得
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // 警報マスク変更通知電文の取得
        AlarmMaskChgNoticeBO alarmMaskChgNoticeBO
            = (AlarmMaskChgNoticeBO)context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        if (MHH.isDebug()) {
            MHH.debug("警報マスク処理同期制御処理が受信した電文: " + alarmMaskChgNoticeBO);
        }

        SynchroCtrlLockGetBO synchroCtrlLockGetBO = new SynchroCtrlLockGetBO();
        SynchroCtrlLockGetDAO synchroCtrlLockGetDAO = new SynchroCtrlLockGetDAO(null);
        SynchroCtrlBillLockGetDAO synchroCtrlBillLockGetDAO = new SynchroCtrlBillLockGetDAO(null);

        // 【ロックパフォーマンス測定用】
        String strThisThreadName = null;
        long lngCurrTime = 0;
        if (MHH.isDebug()) {
            strThisThreadName = Thread.currentThread().getName();
            lngCurrTime = System.currentTimeMillis();
            MHH.debug("▲SynchroCtrl開始-3[" + strThisThreadName + "]");
        }

        synchroCtrlLockGetBO.setBillId(alarmMaskChgNoticeBO.getBillId().getValue());
        try {
            synchroCtrlLockGetDAO.select(conn, synchroCtrlLockGetBO);
            synchroCtrlBillLockGetDAO.select(conn, synchroCtrlLockGetBO);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        // 【ロックパフォーマンス測定用】
        if (MHH.isDebug()) {
            MHH.debug("▲SynchroCtrl終了-3[" + strThisThreadName + "] "
                    + (System.currentTimeMillis() - lngCurrTime) + "mSec");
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
 * $Log: AlarmMaskSynchroCtrlBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
