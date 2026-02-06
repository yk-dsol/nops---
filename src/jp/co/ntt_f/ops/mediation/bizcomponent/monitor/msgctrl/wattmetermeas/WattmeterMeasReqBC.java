package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.wattmetermeas;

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
import jp.co.ntt_f.ops.common.constants.KeisokuErrCdConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.replyrecv.ReplyRecvConstants;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.replyrecv.ReplyRecvTimeoutNoticeBO;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.replyrecv.ReplyRecvTimerReqBC;
import jp.co.ntt_f.ops.message.eis.common.items.ChNo;
import jp.co.ntt_f.ops.message.eis.common.items.REUANo;
import jp.co.ntt_f.ops.message.eis.common.items.ShoriNo;
import jp.co.ntt_f.ops.message.eis.mure.WattmeterMeasReqBO;
import jp.co.ntt_f.ops.message.eis.node.WattmeterMeasReqInfoBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;

/**
 * <p>[概 要] 電力量計測要求処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 電力量計測要求処理を実行します。</p>
 * <p>[備 考] 計測情報収集サーバー ⇒ 通信サーバー</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/09/12 CWK2-0108FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉 初版
 * @author 2006/09/12 内海 淳 CWK2-0108FC2 対応
 */
final class WattmeterMeasReqBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: WattmeterMeasReqBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "電力量計測要求処理";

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
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(WattmeterMeasReqBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public WattmeterMeasReqBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public WattmeterMeasReqBC(BusinessComponentContext context) {
        super(context);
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
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_START);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] 電力量計測要求処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 電力量計測要求処理に失敗した場合
     * @throws EscapeBusinessComponentException 電力量計測要求処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {
        // 電力量計測要求情報電文受信
        WattmeterMeasReqInfoBO recvBo = (WattmeterMeasReqInfoBO) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);
        try {
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);
            try {
                WattmeterMeasReqBO sendBo = new WattmeterMeasReqBO();
                sendBo.setReUaNo(new REUANo(recvBo.getXferuaNo().getValue()));
                sendBo.setChNo(new ChNo(recvBo.getSerialChNo().getValue()));
                sendBo.setShoriNo(new ShoriNo(WattmeterMeasReqBO.SHORI_NO));

                // タイマ依頼時間取得
                Timestamp timerReqTime = new Timestamp(System.currentTimeMillis());

                sendToMureIndirectly(recvBo.getCenterDivId().getValue(), sendBo);

                // 送信正常
                // 応答受信タイムアウト通知電文作成
                ReplyRecvTimeoutNoticeBO timeoutBO = new ReplyRecvTimeoutNoticeBO();
                timeoutBO.setUserId(recvBo.getUserId());
                timeoutBO.setOpcSbtCd(recvBo.getOpcSbtCd().getValue());
                timeoutBO.setOprtCd(ReplyRecvConstants.OPRT_CD_WATTMETER);
                timeoutBO.setCenterDivId(recvBo.getCenterDivId().getValue());
                timeoutBO.setXferId(recvBo.getXferId().getValue());
                timeoutBO.setXferuaNo(recvBo.getXferuaNo().getValue());
                timeoutBO.setSotiId(recvBo.getSotiId().getValue());
                timeoutBO.setSerialChNo(recvBo.getSerialChNo().getValue());
                timeoutBO.setTimerReqTime(timerReqTime);
                timeoutBO.setPersonalUserId(recvBo.getPersonalUserId().getValue());
                timeoutBO.setTimeoutBC(new WattmeterMeasReplyTimeoutBC());
                context.put(ReplyRecvTimeoutNoticeBO.PARAM_KEY, timeoutBO);

                // 応答受信タイマ依頼処理
                IBusinessComponent bc = new ReplyRecvTimerReqBC(context);
                bc.action();

            } catch (ComwareEisConnectionException e) {
                // 送信異常
                //CWK2-0108FC2 修正終了
                //writeFatalErrorLog(recvBo.getUserId(), ERR_COMMUNICATION,
                //                new String[] {"通信サーバ～ＭＵＲＥ"}, e);
                writeWarningLog(recvBo.getUserId(), ERR_COMMUNICATION,
                                new String[] {"通信サーバ～ＭＵＲＥ"}, e);
                //CWK2-0108FC2 修正終了
                // 電力量情報
                WattmeterInfoRecUpdBO paramBo = new WattmeterInfoRecUpdBO();
                WattmeterInfoRecTrblUpdDAO updDao =
                    new WattmeterInfoRecTrblUpdDAO(recvBo.getUserId());
                paramBo.setSotiId(recvBo.getSotiId().getValue());
                paramBo.setDenKeiMdt(recvBo.getDenKeiMdt().getValue());
                paramBo.setKeisokuErrCd(KeisokuErrCdConstants.COMMUNICATION_TROUBLE);
                paramBo.setRecUpdateId(FUNCTION_ID); // 個人ユーザIDが入らないので機能IDを入れる
                updDao.update(conn, paramBo, true);
            }
        } catch (SQLException e) {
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
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_END);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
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
 * $Log: WattmeterMeasReqBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
