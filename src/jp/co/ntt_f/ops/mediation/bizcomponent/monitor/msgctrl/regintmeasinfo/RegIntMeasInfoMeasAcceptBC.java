package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.regintmeasinfo;

import java.sql.SQLException;
import java.util.List;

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
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.measinfogetchg.MeasInfoGetChgBC;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.measinfogetchg.MeasInfoGetChgReplyBO;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.measinfogetchg.MeasInfoGetChgReplyGroup;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.measinfogetchg.MeasInfoGetChgReqBO;
import jp.co.ntt_f.ops.message.eis.common.items.MeasInterval;
import jp.co.ntt_f.ops.message.eis.common.items.ProcResult;
import jp.co.ntt_f.ops.message.eis.mure.RegIntMeasEndReqBO;
import jp.co.ntt_f.ops.message.eis.mure.RegIntMeasInfoBO;
import jp.co.ntt_f.ops.message.eis.node.RegIntMeasExtrInfoBO;
import jp.co.ntt_f.ops.message.eis.node.group.RegIntMeasExtrInfoGroup;
import jp.co.ntt_f.ops.message.eis.node.group.RegIntMeasExtrInfoGroupList;
import jp.co.ntt_f.ops.message.eis.node.items.BillId;
import jp.co.ntt_f.ops.message.eis.node.items.XferId;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;

/**
 * <p>[概 要] 定間隔計測情報計測受付処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 定間隔計測情報計測受付処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/09/13 CWK2-0103 FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長野 初美
 * @author 2006/09/13 山口 優 CWK2-0103 FC2 ログ改善
 */
final class RegIntMeasInfoMeasAcceptBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasInfoMeasAcceptBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 機能 ID です。
     */
    public static final String FUNCTION_ID = "A1851";

    /**
     * 実行機能名（処理名）：定間隔計測情報計測受付処理
     */
    private static final String FUNCTION_NAME = "定間隔計測情報計測受付処理";

    /**
     * 処理開始時のメッセージ ID です。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 処理終了時のメッセージ ID です。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * 不正電文受信のメッセージ ID です。
     */
    private static final String ERR_ABNORMAL_MSG_RECEIPT = "LZ00105";

    /**
     * 通信異常（接続異常）のメッセージ ID です。
     */
    private static final String ERR_COMMUNICATION = "LZ00102";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(RegIntMeasInfoMeasAcceptBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "RegIntMeasInfoMeasAcceptBC";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RegIntMeasInfoMeasAcceptBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public RegIntMeasInfoMeasAcceptBC(BusinessComponentContext componentContext) {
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

        AbstractMureMessage req = (AbstractMureMessage) context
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
     * <p>[概 要] 入力チェックを行います。</p>
     * <p>[詳 細] 定間隔計測情報電文の項目チェックを行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 入力チェック実行に失敗した場合
     * @throws EscapeBusinessComponentException 入力チェック実行に失敗した場合
     */
    protected void validate(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        IValidatable receivedMessage =
            (IValidatable) context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        RegIntMeasInfoBO recvBO = (RegIntMeasInfoBO) receivedMessage;
        ProcResult result = recvBO.getProcResult();

        if (result.isNormal()) {

            // 定間隔計測情報電文（正常）
            if (!receivedMessage.isValid()) {
                //不正電文の場合は処理異常ログを出力し処理終了
                writeErrorLogMsg(FUNCTION_NAME, recvBO.getUserId());
                throw new EscapeBusinessComponentException();
            }
        } else {

            // 定間隔計測情報電文（ＮＧ）
            if (!recvBO.getCommonHeader().isValid()
                            || !recvBO.getYoukyuId().isValid()
                            || !recvBO.getReUaNo().isValid()
                            || !recvBO.getClockInfo().isValid()
                            || !recvBO.getProcResult().isValid()
                            || !recvBO.getErrCd().isValid()) {
                writeErrorLogMsg(FUNCTION_NAME, recvBO.getUserId());
                throw new EscapeBusinessComponentException();
            }
        }
    }


    /**
     * <p>[概 要] 定間隔計測情報計測受付処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 定間隔計測情報計測受付処理に失敗した場合
     * @throws EscapeBusinessComponentException 定間隔計測情報計測受付処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        // 定間隔計測情報電文取得
        RegIntMeasInfoBO recvBO = (RegIntMeasInfoBO) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);
        if (MHH.isDebug()) {
            MHH.debug("定間隔計測情報電文：" + recvBO.toString());
        }

        try {

            // DB コネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            String centerDivId = recvBO.getCenterDivId().getValue(); // センタ接続装置 ID を取得
            int reUaNo = recvBO.getReUaNo().getValue(); // RE・UA 番号を取得

            // 定間隔計測中のチェックを行い、情報転送装置 ID を取得する
            RegIntMeasInfoTransEquipIdGetBO equipIdGetBO = new RegIntMeasInfoTransEquipIdGetBO();
            equipIdGetBO.setCenterDivId(centerDivId);
            equipIdGetBO.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
            equipIdGetBO.setReUaNo(reUaNo);
            equipIdGetBO.setYoukyuSbt(YoukyuSbtConstants.REG_INT_MEASUREMENT);

            RegIntMeasInfoTransEquipIdGetDAO equipIdGetDAO
                         = new RegIntMeasInfoTransEquipIdGetDAO(recvBO.getUserId());
            if (MHH.isDebug()) {
                MHH.debug("情報転送装置 ID 取得条件：" + equipIdGetBO.toString());
            }

            // 検索結果は1レコードのみ
            List equipIdGetList = (List) equipIdGetDAO.select(conn, equipIdGetBO);

            if (equipIdGetList.isEmpty()) {

                // 対象レコード無しの場合
                if (MHH.isDebug()) {
                    MHH.debug("対象レコード無し");
                }

                // 定間隔計測終了要求電文作成
                RegIntMeasEndReqBO sendMureBO = new RegIntMeasEndReqBO();

                // 要求 ID
                sendMureBO.setYoukyuId(recvBO.getYoukyuId());
                if (MHH.isDebug()) {
                    MHH.debug("定間隔計測終了要求電文：" + sendMureBO.toString());
                }

                try {

                    // MURE/IMRE へ電文を送信
                    sendToMureDirectly(recvBO.getIpAddress(), sendMureBO);

                } catch (ComwareEisConnectionException connEx) {

                    // CWK2-0103 FC2 修正開始
//                    writeFatalErrorLog(recvBO.getUserId(),
//                                    ERR_COMMUNICATION,
//                                    new String[] {"通信サーバ～ＭＵＲＥ"},
//                                    connEx);
                    writeWarningLog(recvBO.getUserId(),
                                    ERR_COMMUNICATION,
                                    new String[] {"通信サーバ～ＭＵＲＥ"},
                                    connEx);
                    // CWK2-0103 FC2 修正終了
                    throw new EscapeBusinessComponentException();

                }
            } else {

                // 対象レコードありの場合

                String xferId = ((RegIntMeasInfoTransEquipIdGetBO) equipIdGetList.get(0))
                                .getXferId();
                String billId = ((RegIntMeasInfoTransEquipIdGetBO) equipIdGetList.get(0))
                                .getBillId();
                if (MHH.isDebug()) {
                    MHH.debug("対象レコードあり");
                    MHH.debug("情報転送装置 ID ：xferId = " + xferId);
                    MHH.debug("ビル ID ：billId = " + billId);
                }

                // 計測情報取得変換要求電文に項目を設定
                MeasInfoGetChgReqBO measInfoGetChgReqBO = new MeasInfoGetChgReqBO();
                measInfoGetChgReqBO.setXferId(xferId);
                measInfoGetChgReqBO.setMeasInfoList(recvBO.getMeasInfoList());
                measInfoGetChgReqBO.setProcResult(recvBO.getProcResult());
                measInfoGetChgReqBO.setUserId(recvBO.getUserId());
                if (MHH.isDebug()) {
                    MHH.debug("計測情報取得変換要求："
                                    + measInfoGetChgReqBO.toString());
                }

                // コンテキストにセット
                context.put(MeasInfoGetChgReqBO.PARAM_KEY, measInfoGetChgReqBO);

                // 計測情報取得変換処理
                MeasInfoGetChgBC bc = new MeasInfoGetChgBC(context);
                bc.action();

                // 計測情報取得変換応答電文を受信
                MeasInfoGetChgReplyBO measInfoGetChgReplyBO = (MeasInfoGetChgReplyBO) context
                                    .get(MeasInfoGetChgReplyBO.PARAM_KEY);
                if (MHH.isDebug()) {
                    MHH.debug("計測情報取得変換応答："
                                    + measInfoGetChgReplyBO.toString());
                }

                // 定間隔計測採取情報電文
                RegIntMeasExtrInfoBO sendMeasSvBO = new RegIntMeasExtrInfoBO();

                // 定間隔計測採取情報電文編集
                // 計測間隔
                if (recvBO.getProcResult().isNormal()) {
                    sendMeasSvBO.setMeasInterval(recvBO.getMeasInterval());
                } else if (recvBO.getProcResult().isAbnormal()) {
                    sendMeasSvBO.setMeasInterval(MeasInterval.NULL);
                }
                // 計測内容
                RegIntMeasExtrInfoGroupList sendMeasSvGroupList = new RegIntMeasExtrInfoGroupList();
                for (int i = 0; i < measInfoGetChgReplyBO.getGroupList().size(); i++) {
                    MeasInfoGetChgReplyGroup replyGroup
                                    = (MeasInfoGetChgReplyGroup) measInfoGetChgReplyBO
                                    .getGroupList().get(i);
                    RegIntMeasExtrInfoGroup sendMeasSvGroup = new RegIntMeasExtrInfoGroup();
                    // 監視装置 ID
                    sendMeasSvGroup.setSotiId(replyGroup.getSotiId());
                    // 計測内容 CD
                    sendMeasSvGroup.setKeisokuCd(replyGroup.getKeisokuCd());
                    // 計測単位 CD
                    sendMeasSvGroup.setKeisokutaniCd(replyGroup.getKeisokutaniCd());
                    // 計測端子種別 CD
                    sendMeasSvGroup.setKeisokutansisbtCd(replyGroup.getKeisokutansisbtCd());
                    // 計測値
                    sendMeasSvGroup.setKeisoku(replyGroup.getKeisoku());
                    // 計測値エラーコード
                    sendMeasSvGroup.setKeisokuErrCd(replyGroup.getKeisokuErrCd());
                    // 極性
                    sendMeasSvGroup.setKyokusei(replyGroup.getKyokusei());

                    sendMeasSvGroupList.add(sendMeasSvGroup);
                }
                sendMeasSvBO.setGroupList(sendMeasSvGroupList);

                // ビル ID
                sendMeasSvBO.setBillId(new BillId(billId));
                // センタ接続装置 ID
                sendMeasSvBO.setCenterDivId(recvBO.getCenterDivId());
                // 情報転送装置 ID
                sendMeasSvBO.setXferId(new XferId(xferId));
                // 採取時刻
                sendMeasSvBO.setClockInfo(recvBO.getClockInfo());
                // エラーコード
                sendMeasSvBO.setErrCd(recvBO.getErrCd());

                // 東西 OPC 識別 CD は MURE/IMRE から受信した電文から (ヘルパーメソッド経由で)
                // 取得します。
                sendMeasSvBO.setOpcSbtCd(recvBO.getOpcSbtCd());

                // 送信元機能 ID、送信元機能名には定数化した電文項目オブジェクトを設定します。
                sendMeasSvBO.setSenderFunctionId(new SenderFunctionId(FUNCTION_ID));
                sendMeasSvBO.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));

                if (MHH.isDebug()) {
                    MHH.debug("定間隔計測採取情報電文：" + sendMeasSvBO.toString());
                }
                // 計測情報収集サーバへ電文を送信
                sendToMeasurementServer(recvBO.getIpAddress(), sendMeasSvBO);
            }

        } catch (SQLException e) {
            // データベース異常
            // ※ログは基盤で出力
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "終了");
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

        AbstractMureMessage req = (AbstractMureMessage) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);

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
     * @param userId ユーザ ID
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
 * $Log: RegIntMeasInfoMeasAcceptBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
