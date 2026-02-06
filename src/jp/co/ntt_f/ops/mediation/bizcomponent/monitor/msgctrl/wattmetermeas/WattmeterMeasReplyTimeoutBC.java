package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.wattmetermeas;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.items.common.OpcSbtCd;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.message.timer.ITimeoutMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KeisokuErrCdConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.replyrecv.ReplyRecvTimeoutNoticeBO;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.util.AbstractSendToMesurement;
import jp.co.ntt_f.ops.message.eis.common.items.ClockInfo;
import jp.co.ntt_f.ops.message.eis.common.items.ErrCd;
import jp.co.ntt_f.ops.message.eis.common.items.ProcResult;
import jp.co.ntt_f.ops.message.eis.node.WattmeterMeasReplyResultInfoBO;
import jp.co.ntt_f.ops.message.eis.node.items.SotiId;
import jp.co.ntt_f.ops.message.eis.node.items.XferId;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;

/**
 * <p>[概 要] 電力量計測応答タイムアウト処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7</p>
 * <p>[履 歴] 2006/09/12 CWK2-0108FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫 初版
 * @author 2006/09/12 内海 淳 CWK2-0108FC2 対応
 */
public final class WattmeterMeasReplyTimeoutBC extends AbstractSendToMesurement {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: WattmeterMeasReplyTimeoutBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "電力量計測応答タイムアウト処理";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "WattmeterMeasReplyTimeoutBC";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "A1854";

    /**
     * 各処理の開始時に出力するログのメッセージIDです。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 各処理の終了時に出力するログのメッセージIDです。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * 通信異常（接続異常）のメッセージＩＤです。
     */
    private static final String ERR_COMMUNICATION = "LZ00102";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(WattmeterMeasReplyTimeoutBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public WattmeterMeasReplyTimeoutBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public WattmeterMeasReplyTimeoutBC(BusinessComponentContext context) {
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

        ITimeoutMessage message = (ITimeoutMessage)context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);

        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(message.getUserId());
        infoLogHelper.setMessageId(INFO_START);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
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

        ITimeoutMessage message = (ITimeoutMessage)context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);

        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(message.getUserId());
        infoLogHelper.setMessageId(INFO_END);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] 自動遠隔試験応答タイムアウト処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        ReplyRecvTimeoutNoticeBO timeoutBO = (ReplyRecvTimeoutNoticeBO)
                                              context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);

        try {

            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // 汎用コードマスタから電力量計測採取起動開始時刻を取得
            String startTime = MultipurpCodeManager.getMultipurpCode
                               (conn, MultipurpCodeManager.WATTMETER_MEAS_SCHEDULE,
                                String.valueOf(timeoutBO.getOpcSbtCd()), MultipurpCodeManager.CODE_PROP1);
            if (startTime == null) {
                startTime = "0930";
            }

            // 電力量計測応答チェック
            WattmeterInfoRecUpdBO condBO = new WattmeterInfoRecUpdBO();
            condBO.setSotiId(timeoutBO.getSotiId());
            condBO.setDenKeiMdt(startTime + "00");
            condBO.setKeisokuErrCd(KeisokuErrCdConstants.INITIAL_VALUE);
            condBO.setRecUpdateId(timeoutBO.getUserId() != null ? timeoutBO.getUserId() : FUNCTION_ID);
            WattmeterInfoRecCountDAO countDAO = new WattmeterInfoRecCountDAO(timeoutBO.getUserId());
            int count = ((BigDecimal)((List)countDAO.select(conn, condBO)).get(0)).intValue();
            if (count > 0) {
                // 未取得が存在する場合
                // 電力量計測応答結果情報(異常)
                WattmeterMeasReplyResultInfoBO sendBO = new WattmeterMeasReplyResultInfoBO();
                sendBO.setOpcSbtCd(new OpcSbtCd(timeoutBO.getOpcSbtCd()));
                sendBO.setSenderFunctionId(new SenderFunctionId(FUNCTION_ID));
                sendBO.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));
                sendBO.setXferId(new XferId(timeoutBO.getXferId()));
                sendBO.setSotiId(new SotiId(timeoutBO.getSotiId()));
                sendBO.setClockInfo(new ClockInfo(new Timestamp(System.currentTimeMillis())));
                sendBO.setProcResult(ProcResult.ABNORMAL);
                sendBO.setErrCd(ErrCd.EQUIPMENT_COMMUNICATION_ERROR);

                // 電力量採取応答受付処理へ送信
                sendToMeasurementServerIndirectly(timeoutBO.getCenterDivId(), sendBO);
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (ComwareEisConnectionException e) {
            //CWK2-0108FC2 修正開始
            //writeFatalErrorLog(timeoutBO.getUserId(), ERR_COMMUNICATION, new String[] {"通信サーバ～計測情報収集サーバ"}, e);
            writeErrorLog(timeoutBO.getUserId(), ERR_COMMUNICATION, new String[] {"通信サーバ～計測情報収集サーバ"}, e);
            //CWK2-0108FC2 修正終了
            throw new EscapeBusinessComponentException();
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
 * $Log: WattmeterMeasReplyTimeoutBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
