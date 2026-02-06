package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.fixtimemeasinfo;

import java.sql.SQLException;
import java.util.Collection;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.AbstractMureMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.message.eis.IValidatable;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.JyotaiSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.StatusFlgConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.measinfogetchg.MeasInfoGetChgBC;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.measinfogetchg.MeasInfoGetChgReplyBO;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.measinfogetchg.MeasInfoGetChgReplyGroup;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.measinfogetchg.MeasInfoGetChgReqBO;
import jp.co.ntt_f.ops.message.eis.common.items.MeasInterval;
import jp.co.ntt_f.ops.message.eis.mure.FixtimeMeasEndReqBO;
import jp.co.ntt_f.ops.message.eis.mure.FixtimeMeasInfoBO;
import jp.co.ntt_f.ops.message.eis.node.FixtimeMeasExtrInfoBO;
import jp.co.ntt_f.ops.message.eis.node.group.FixtimeMeasExtrInfoGroup;
import jp.co.ntt_f.ops.message.eis.node.group.FixtimeMeasExtrInfoGroupList;
import jp.co.ntt_f.ops.message.eis.node.items.BillId;
import jp.co.ntt_f.ops.message.eis.node.items.TeijiYoukyuId;
import jp.co.ntt_f.ops.message.eis.node.items.XferId;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;

/**
 * <p>[概 要] 定時計測情報定時計測受付処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 定時計測情報定時計測受付処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/09/13 CWK2-0101 FC2 対応。</p>
 * <p>[履 歴] 2007/05/30 故障管理ID:0000351 対応。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 * @author 2006/09/13 山口 優 CWK2-0101 FC2 ログ改善
 * @author 2007/05/30 原口 雅則 故障管理ID:0000351 対応
 */
public final class FixtimeMeasInfoFixtimeMeasAcceptBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasInfoFixtimeMeasAcceptBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "定時計測情報定時計測受付処理";

    /**
     * 各処理の開始時に出力するログのメッセージIDです。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 各処理の終了時に出力するログのメッセージIDです。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * 不正電文受信のメッセージIDです。
     */
    private static final String ERR_ABNORMAL_MSG_RECEIPT = "LZ00105";

    /**
     * 通信異常（接続異常）のメッセージＩＤです。
     */
    private static final String ERR_COMMUNICATION = "LZ00102";

    /**
     * 計測値のデフォルト値です。
     */
    public static final String DEFAULT_KEISOKU = "0";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(FixtimeMeasInfoFixtimeMeasAcceptBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public FixtimeMeasInfoFixtimeMeasAcceptBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public FixtimeMeasInfoFixtimeMeasAcceptBC(BusinessComponentContext context) {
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
    protected void init(BusinessComponentContext context) throws BusinessComponentException,
                    EscapeBusinessComponentException {

        AbstractMureMessage req = (AbstractMureMessage) context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // 開始ログ
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_START);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();

    }

    /**
     * <p>[概 要] 入力チェックを行います。</p>
     * <p>[詳 細] 定間隔計測情報電文の項目チェックを行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 入力チェック実行に失敗した場合
     * @throws EscapeBusinessComponentException 入力チェック実行に失敗した場合
     */
    protected void validate(BusinessComponentContext context) throws BusinessComponentException,
                    EscapeBusinessComponentException {
        IValidatable receivedMessage =
            (IValidatable) context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        if (!receivedMessage.isValid()) {
            writeErrorLogMsg(FUNCTION_NAME, ((FixtimeMeasInfoBO)receivedMessage).getUserId());
            throw new EscapeBusinessComponentException();
        }
    }

    /**
     * <p>[概 要] 定時計測情報定時計測受付処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 定時計測情報定時計測受付処理に失敗した場合
     * @throws EscapeBusinessComponentException 定時計測情報定時計測受付処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context) throws BusinessComponentException,
                    EscapeBusinessComponentException {

        // 定時計測情報電文取得
        FixtimeMeasInfoBO recvBo = (FixtimeMeasInfoBO) context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // 定時計測情報採集電文
        FixtimeMeasExtrInfoBO sendBo = new FixtimeMeasExtrInfoBO();
        FixtimeMeasExtrInfoGroupList sendGrpList = new FixtimeMeasExtrInfoGroupList();

        try {
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // 定時計測スケジュール件数取得
            FixtimeMeasScdulGetBO scntBo = new FixtimeMeasScdulGetBO();
            FixtimeMeasScdulGetDAO scntDao = new FixtimeMeasScdulGetDAO(recvBo.getUserId());
            scntBo.setCenterDivId(recvBo.getCenterDivId().getValue());
            scntBo.setXferuaNo(recvBo.getReUaNo().getValue());
            scntBo.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
            scntBo.setStatus(StatusFlgConstants.MID);
            scntBo.setJyotaisbtFlg(JyotaiSbtFlgConstants.MID);

            int cnt = 0;
            Collection ret = scntDao.select(conn, scntBo);
            if (ret.size() == 1) {
                Iterator it = ret.iterator();
                FixtimeMeasScdulGetBO row = (FixtimeMeasScdulGetBO) it.next();
                cnt = row.getCount();
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("想定外！");
                }
            }

            // 対象スケジュール有り
            if (cnt == 0) {
                FixtimeMeasEndReqBO sendMureBo = new FixtimeMeasEndReqBO();
                sendMureBo.setYoukyuId(recvBo.getYoukyuId());

                try {
                    // 定時計測終了要求電文を送信
                    sendToMureDirectly(recvBo.getIpAddress(), sendMureBo);
                    return;

                } catch (ComwareEisConnectionException e) {
                    // CWK2-0101 FC2 修正行
//                    writeFatalErrorLog(recvBo.getUserId(), ERR_COMMUNICATION, new String[] {"通信サーバ～ＭＵＲＥ"}, e);
                    writeWarningLog(recvBo.getUserId(), ERR_COMMUNICATION, new String[] {"通信サーバ～ＭＵＲＥ"}, e);
                    throw new EscapeBusinessComponentException();
                }
            }

            String billId = null;
            String xferId = null;
            String centerDivId = recvBo.getCenterDivId().getValue();

            // 情報転送装置ID取得
            FixtimeMeasInfoInfoTransEquipIdGetBO xfBo = new FixtimeMeasInfoInfoTransEquipIdGetBO();
            FixtimeMeasInfoInfoTransEquipIdGetDAO xfDao = new FixtimeMeasInfoInfoTransEquipIdGetDAO(recvBo.getUserId());
            xfBo.setCenterDivId(centerDivId);
            xfBo.setXferuaNo(recvBo.getReUaNo().getValue());

            ret = xfDao.select(conn, xfBo);
            if (ret.size() == 1) {
                Iterator it = ret.iterator();
                FixtimeMeasInfoInfoTransEquipIdGetBO row = (FixtimeMeasInfoInfoTransEquipIdGetBO) it.next();
                billId = row.getBillId();
                xferId = row.getXferId();
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("想定外！");
                }
                return;
            }

            // 計測情報取得変換要求電文に項目を設定
            MeasInfoGetChgReqBO measInfoGetChgReqBO = new MeasInfoGetChgReqBO();
            measInfoGetChgReqBO.setXferId(xferId);
            measInfoGetChgReqBO.setMeasInfoList(recvBo.getMeasInfoList());
            measInfoGetChgReqBO.setProcResult(recvBo.getProcResult());
            measInfoGetChgReqBO.setUserId(recvBo.getUserId());
            if (MHH.isDebug()) {
                MHH.debug("計測情報取得変換要求："
                                + measInfoGetChgReqBO.toString());
            }

            // コンテキストにセット
            context.put(MeasInfoGetChgReqBO.PARAM_KEY, measInfoGetChgReqBO);

            // 計測情報取得変換処理
            MeasInfoGetChgBC bc = new MeasInfoGetChgBC(context);
            bc.action();

            // 計測情報取得変換応答電文を取得
            MeasInfoGetChgReplyBO measInfoGetChgReplyBO = (MeasInfoGetChgReplyBO) context
                                .get(MeasInfoGetChgReplyBO.PARAM_KEY);
            if (MHH.isDebug()) {
                MHH.debug("計測情報取得変換応答：" + measInfoGetChgReplyBO.toString());
            }

            // 故障管理ID:0000351 追加開始
            // 対象計測情報が存在しない場合
            if (measInfoGetChgReplyBO.getGroupList().isEmpty()) {
                if (MHH.isDebug()) {
                    MHH.debug("計測内容が存在しないため、電文の送信は行わない");
                }
                return;
            }
            // 故障管理ID:0000351 追加終了

            sendBo.setBillId(new BillId(billId));
            sendBo.setCenterDivId(recvBo.getCenterDivId());
            sendBo.setXferId(new XferId(xferId));
            long teijiYoukyuId = recvBo.getYoukyuId().getValue();
            sendBo.setTeijiYoukyuId(new TeijiYoukyuId(teijiYoukyuId));
            sendBo.setClockInfo(recvBo.getClockInfo());
            sendBo.setErrCd(recvBo.getErrCode());

            if (recvBo.getProcResult().isNormal()) {
                sendBo.setMeasInterval(recvBo.getMeasInterval());
            } else if (recvBo.getProcResult().isAbnormal()) {
                sendBo.setMeasInterval(MeasInterval.NULL);
            }
            for (int i = 0; i < measInfoGetChgReplyBO.getGroupList().size(); i++) {
                MeasInfoGetChgReplyGroup replyGroup = (MeasInfoGetChgReplyGroup)
                                measInfoGetChgReplyBO.getGroupList().get(i);
                FixtimeMeasExtrInfoGroup sendGrp = new FixtimeMeasExtrInfoGroup();
                sendGrp.setSotiId(replyGroup.getSotiId());
                sendGrp.setKeisokuCd(replyGroup.getKeisokuCd());
                sendGrp.setKeisokutaniCd(replyGroup.getKeisokutaniCd());
                sendGrp.setKeisokutansisbtCd(replyGroup.getKeisokutansisbtCd());
                sendGrp.setKeisoku(replyGroup.getKeisoku());
                sendGrp.setKeisokuErrCd(replyGroup.getKeisokuErrCd());
                sendGrp.setHosei(replyGroup.getHosei());
                sendGrp.setKyokusei(replyGroup.getKyokusei());

                sendGrpList.add(sendGrp);
            }

            sendBo.setGroupList(sendGrpList);

            sendBo.setOpcSbtCd(recvBo.getOpcSbtCd());
            sendBo.setSenderFunctionId(new SenderFunctionId(FixtimeMeasInfoConstants.FUNCTION_ID));
            sendBo.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));

            // 定時計測採集応答受付処理へ送信
            sendToMeasurementServer(recvBo.getIpAddress(), sendBo);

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
    protected void fin(BusinessComponentContext context) throws BusinessComponentException,
                    EscapeBusinessComponentException {

        AbstractMureMessage req = (AbstractMureMessage) context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // 終了ログ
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

    /**
     * <p>[概 要] 不正電文受信時のエラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     */
    private static void writeErrorLogMsg(String functionName, String userId) {

        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(ERR_ABNORMAL_MSG_RECEIPT);
        logHelper.writeLog();

    }
}

/*
 * $Log: FixtimeMeasInfoFixtimeMeasAcceptBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
