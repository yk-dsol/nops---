package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.wattmetermeas;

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
//CWK2-0127FC2 追加開始
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
//CWK2-0127FC2 追加終了
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.SotiKbnCdConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.ntt_f.ops.mediation.common.util.misc.MeasValChgGet;
import jp.co.ntt_f.ops.message.eis.common.items.ProcResult;
import jp.co.ntt_f.ops.message.eis.mure.WattmeterMeasReplyBO;
import jp.co.ntt_f.ops.message.eis.node.WattmeterMeasReplyResultInfoBO;
import jp.co.ntt_f.ops.message.eis.node.group.WattmeterMeasReplyResultInfoGroupList;
import jp.co.ntt_f.ops.message.eis.node.items.BillId;
import jp.co.ntt_f.ops.message.eis.node.items.SotiId;
import jp.co.ntt_f.ops.message.eis.node.items.XferId;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 電力量計測応答処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/09/12 CWK2-0127FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉 初版
 * @author 2006/09/12 内海 淳 CWK2-0127FC2 対応
 */
public final class WattmeterMeasReplyBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: WattmeterMeasReplyBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "電力量計測応答処理";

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
     * 不正電文受信のメッセージIDです。
     */
    private static final String ERR_ABNORMAL_MSG_RECEIPT = "LZ00105";

    /**
     * DB検索結果なしのメッセージIDです。
     */
    private static final String NO_DB = "LZ00108";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(WattmeterMeasReplyBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "WattmeterMeasReplyBC";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public WattmeterMeasReplyBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public WattmeterMeasReplyBC(BusinessComponentContext context) {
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
        AbstractMureMessage req = (AbstractMureMessage) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);
        // 開始ログ
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_START);
        infoLogHelper.setMessageValues(new Object[]
            {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] 入力チェックを行います。</p>
     * <p>[詳 細] 電力量計測応答電文の項目チェックを行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 入力チェック実行に失敗した場合
     * @throws EscapeBusinessComponentException 入力チェック実行に失敗した場合
     */
    protected void validate(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {
        IValidatable recvMsg = (IValidatable) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);
        if (recvMsg != null) {
            WattmeterMeasReplyBO recvBo = (WattmeterMeasReplyBO) recvMsg;
            // NG応答の場合の入力チェック
            if (recvBo.getProcResult().isAbnormal()) {
                if (!recvBo.getReUaNo().isValid()
                                || !recvBo.getClockInfo().isValid()
                                || !recvBo.getProcResult().isValid()
                                || !recvBo.getErrCd().isValid()
                                || !recvBo.getChNo().isValid()
                                || !recvBo.getShoriNo().isValid()) {
                    writeErrorLogMsg(FUNCTION_NAME, ((WattmeterMeasReplyBO) recvMsg)
                                    .getUserId());
                    throw new EscapeBusinessComponentException();
                }
            } else if (recvBo.getProcResult().isNormal()) {
                // 正常応答の場合の入力チェック
                if ((!recvBo.getReUaNo().isValid())
                                || (!recvBo.getClockInfo().isValid())
                                || (!recvBo.getProcResult().isValid())
                                || (!recvBo.getErrCd().isValid())
                                || (!recvBo.getChNo().isValid())
                                || (recvBo.getWattmeterMeasInfo() == null)) {
                    writeErrorLogMsg(FUNCTION_NAME, ((WattmeterMeasReplyBO) recvMsg)
                                    .getUserId());
                    throw new EscapeBusinessComponentException();
                }
            }
        }
    }

    /**
     * <p>[概 要] 電力量計測応答処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 電力量計測応答処理に失敗した場合
     * @throws EscapeBusinessComponentException 電力量計測応答処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {
        // 電力量計測応答電文受信
        WattmeterMeasReplyBO recvBo = (WattmeterMeasReplyBO) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);
        // 電力量計測応答結果情報
        WattmeterMeasReplyResultInfoBO sendBo = new WattmeterMeasReplyResultInfoBO();

        try {
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // 監視装置情報取得
            MonitorEquipInfoGetBO paramBo = new MonitorEquipInfoGetBO();
            MonitorEquipInfoGetDAO dao = new MonitorEquipInfoGetDAO(recvBo.getUserId());
            paramBo.setCenterDivId(recvBo.getCenterDivId().getValue());
            paramBo.setXferuaNo(recvBo.getReUaNo().getValue());
            paramBo.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
            paramBo.setSerialChNo(recvBo.getChNo().toDBValue());
            paramBo.setSotikbnCd(SotiKbnCdConstants.ADDITION_UNIT);
            Collection ret = dao.select(conn, paramBo);
            Iterator it = ret.iterator();
            if (it.hasNext()) {
                MonitorEquipInfoGetBO row = (MonitorEquipInfoGetBO) it.next();
                // 電力量計測応答・処理結果が"正常"の場合
                if (recvBo.getProcResult().isNormal()) {
                    // 電力計測値ビット変換
                    MeasValChgGet bitChg = new MeasValChgGet();
                    WattmeterMeasReplyResultInfoGroupList list = bitChg
                                    .chgWattmeterMeasVal(recvBo.getWattmeterMeasInfo()
                                                    .getValue());
                    if (MHH.isDebug()) {
                        MHH.debug("電力量計測情報:" + list);
                    }
                    // 電力量計測応答結果編集（正常時）
                    sendBo.setOpcSbtCd(recvBo.getOpcSbtCd());
                    sendBo.setSenderFunctionId(new SenderFunctionId(FUNCTION_ID));
                    sendBo.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));
                    sendBo.setBillId(new BillId(row.getBillId()));
                    sendBo.setXferId(new XferId(row.getXferId()));
                    sendBo.setSotiId(new SotiId(row.getSotiId()));
                    sendBo.setClockInfo(recvBo.getClockInfo());
                    sendBo.setProcResult(ProcResult.NORMAL);
                    sendBo.setErrCd(recvBo.getErrCd());
                    sendBo.setGroupList(list);
                } else if (recvBo.getProcResult().isAbnormal()) {
                    // 電力量計測応答結果編集（異常）
                    sendBo.setOpcSbtCd(recvBo.getOpcSbtCd());
                    sendBo.setSenderFunctionId(new SenderFunctionId(FUNCTION_ID));
                    sendBo.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));
                    sendBo.setBillId(new BillId(row.getBillId()));
                    sendBo.setXferId(new XferId(row.getXferId()));
                    sendBo.setSotiId(new SotiId(row.getSotiId()));
                    sendBo.setClockInfo(recvBo.getClockInfo());
                    sendBo.setProcResult(ProcResult.ABNORMAL);
                    sendBo.setErrCd(recvBo.getErrCd());
                }
            } else {
                // エラーログ出力(LZ00108)
                writeDBErrorLog(FUNCTION_NAME, recvBo.getUserId(), "E_XFER, E_SOTI",
                                "A_CENTER_DIV_ID = "
                                                + paramBo.getCenterDivId()
                                                + ", A_XFERUA_NO = "
                                                + paramBo.getXferuaNo()
                                                + ", A_GENYOU_FLG = "
                                                + paramBo.getGenyouFlg()
                                                + ", A_SERIAL_CH_NO = "
                                                + paramBo.getSerialChNo()
                                                + ", A_SOTIKBN_CD = "
                                                + paramBo.getSotikbnCd());
                // 処理終了
                return;
            }
            // 電力量採取応答受付処理へ電力量計測応答結果を送信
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
    protected void fin(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {
        AbstractMureMessage req = (AbstractMureMessage) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);
        // 終了ログ
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_END);
        infoLogHelper.setMessageValues(new Object[]
            {FUNCTION_NAME});
        infoLogHelper.writeLog();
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

    /**
     * <p>[概 要] DB検索結果がない場合の警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     * @param table テーブル名
     * @param key 検索キー
     */
    private static void writeDBErrorLog(String functionName, String userId, String table,
                    String key) {
        //CWK2-0127FC2 修正開始
        //ErrorLogHelper logHelper = new ErrorLogHelper();
        WarningLogHelper logHelper = new WarningLogHelper();
        //CWK2-0127FC2 修正終了
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(NO_DB);
        logHelper.setMessageValues(new Object[]
            {table, key});
        logHelper.writeLog();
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
 * $Log: WattmeterMeasReplyBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
