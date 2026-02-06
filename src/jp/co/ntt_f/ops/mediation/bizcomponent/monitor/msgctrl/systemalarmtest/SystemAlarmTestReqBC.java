package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.systemalarmtest;

import java.sql.SQLException;
import java.sql.Timestamp;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
// CWK2-0131SI4 追加開始
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
// CWK2-0131SI4 追加終了
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.replyrecv.ReplyRecvConstants;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.replyrecv.ReplyRecvTimeoutNoticeBO;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.replyrecv.ReplyRecvTimerReqBC;
import jp.co.ntt_f.ops.message.eis.common.items.REUANo;
import jp.co.ntt_f.ops.message.eis.mure.SystemAlarmTestStartReqBO;
import jp.co.ntt_f.ops.message.eis.node.SystemAlarmTestReqBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;

/**
 * <p>[概 要] システム警報試験要求処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] システム警報試験要求処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/5/24 CWK2-0131 SI4 対応。
 *            2006/09/12 CWK2-0107FC2</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長野 初美 初版
 * @author 2006/5/24 野崎 啓史 CWK2-0131 SI4 バグ修正
 * @author 2006/09/12 内海 淳 CWK2-0107FC2 対応
 */
final class SystemAlarmTestReqBC extends
                AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SystemAlarmTestReqBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）：システム警報試験要求処理
     */
    private static final String FUNCTION_NAME = "システム警報試験要求処理";

    /**
     * 処理開始時のメッセージ ID です。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 処理終了時のメッセージ ID です。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * 通信異常（接続異常）のメッセージ ID です。
     */
    private static final String ERR_COMMUNICATION = "LZ00102";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(SystemAlarmTestReqBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "SystemAlarmTestReqBC";

    // CWK2-0131SI4 追加開始
    /**
     * コード値（旧Ｂ系結果確認待ち）です。
     */
    private static final String CODE_PROP = "53";

    /**
     * 旧Ｂ系結果確認待ち時間のデフォルト値です。
     */
    private static final int DEFAULT_WAIT_TIME = 15;
    // CWK2-0131SI4 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SystemAlarmTestReqBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public SystemAlarmTestReqBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 開始ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        AbstractNodeMessage req = (AbstractNodeMessage) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // 開始ログ
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_START);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] システム警報試験要求処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException システム警報試験要求処理に失敗した場合
     * @throws EscapeBusinessComponentException システム警報試験要求処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        // システム警報試験要求電文取得
        SystemAlarmTestReqBO recvBO = (SystemAlarmTestReqBO) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);
        if (MHH.isDebug()) {
            MHH.debug("システム警報試験要求電文：" + recvBO.toString());
        }

        // システム警報試験開始要求電文
        SystemAlarmTestStartReqBO sendBO = new SystemAlarmTestStartReqBO();

        try {

            // システム警報試験開始要求電文に RE・UA 番号を設定
            sendBO.setReUaNo(new REUANo(recvBO.getXferuaNo().getValue()));

            if (MHH.isDebug()) {
                MHH.debug("システム警報試験開始要求電文：" + sendBO.toString());
            }

            try {

                String centerDivId = recvBO.getCenterDivId().getValue(); // センタ接続装置 ID を取得

                // MURE/IMRE へ電文送信
                sendToMureIndirectly(centerDivId, sendBO);

                // 送信正常
                // 応答受信タイムアウト通知電文作成
                ReplyRecvTimeoutNoticeBO timeoutBO = new ReplyRecvTimeoutNoticeBO();
                timeoutBO.setUserId(recvBO.getUserId());
                timeoutBO.setOpcSbtCd(recvBO.getOpcSbtCd().getValue());
                timeoutBO.setOprtCd(ReplyRecvConstants.OPRT_CD_SYSTEM_ALARM);
                timeoutBO.setCenterDivId(recvBO.getCenterDivId().getValue());
                timeoutBO.setXferId(recvBO.getXferId().getValue());
                timeoutBO.setXferuaNo(recvBO.getXferuaNo().getValue());
                timeoutBO.setSytskId(recvBO.getSytskId().getValue());
                timeoutBO.setTimerReqTime(new Timestamp(System.currentTimeMillis()));
                timeoutBO.setPersonalUserId(recvBO.getPersonalUserId().getValue());
                timeoutBO.setTimeoutBC(new SystemAlarmTestReplyTimeoutBC());
                context.put(ReplyRecvTimeoutNoticeBO.PARAM_KEY, timeoutBO);

                // 応答受信タイマ依頼処理
                IBusinessComponent bc = new ReplyRecvTimerReqBC(context);
                bc.action();

            } catch (ComwareEisConnectionException connEx) {
                // EIS 通信異常
                //CWK2-0107FC2 修正開始
                //// 致命的エラーログ出力
                //writeFatalErrorLog(recvBO.getUserId(),
                //                ERR_COMMUNICATION,
                //                new String[] {"通信サーバ～ＭＵＲＥ"},
                //                connEx);
                writeWarningLog(recvBO.getUserId(),
                                ERR_COMMUNICATION,
                                new String[] {"通信サーバ～ＭＵＲＥ"},
                                connEx);
                //CWK2-0107FC2 修正終了
                // DB コネクションの取得
                DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

                // システム警報試験管理異常更新
                SystemAlarmTestManageTrblUpdBO updBO = new SystemAlarmTestManageTrblUpdBO();
                updBO.setSytskId(recvBO.getSytskId().getValue());
                updBO.setErrorCd(ErrorCdConstants.MURE_COMM_ERROR);
                updBO.setRecUpdateId(recvBO.getPersonalUserId().getValue());

                SystemAlarmTestManageTrblUpdDAO updDAO
                          = new SystemAlarmTestManageTrblUpdDAO(recvBO.getUserId());
                if (MHH.isDebug()) {
                    MHH.debug("システム警報試験管理異常更新条件：" + updBO);
                }

                // CWK2-0131SI4 追加開始
                updBO.setWaitTime(MultipurpCodeManager.getTimerProperty(conn,
                        MultipurpCodeManager.CONTROL_FUNC_GET_INTERVAL, CODE_PROP,
                        MultipurpCodeManager.CODE_PROP1, DEFAULT_WAIT_TIME));
                // CWK2-0131SI4 追加終了

                updDAO.update(conn, updBO, true);

                // 更新結果をコミットさせるため、EscapeBusinessComponentException
                // は、スローしません。処理を終了します。
            }

            if (MHH.isDebug()) {
                MHH.debug(FUNCTION_NAME + "終了");
            }
        } catch (SQLException e) {
            // データベース異常
            // ※ログは基盤で出力
            throw new BusinessComponentException(e.getMessage(), e);

        }
    }

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        AbstractNodeMessage req = (AbstractNodeMessage) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // 終了ログ
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_END);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME });
        infoLogHelper.writeLog();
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
 * $Log: SystemAlarmTestReqBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
