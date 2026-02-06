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
import jp.co.ntt_f.ops.base.message.eis.items.common.CenterDivId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.ntt_f.ops.message.eis.common.items.ErrCd;
import jp.co.ntt_f.ops.message.eis.mure.FixtimeMeasStartReplyBO;
import jp.co.ntt_f.ops.message.eis.mure.group.FixtimeMeasStartReplyGroup;
import jp.co.ntt_f.ops.message.eis.node.FixtimeMeasExtrStartReplyBO;
import jp.co.ntt_f.ops.message.eis.node.group.FixtimeMeasExtrStartReplyGroup;
import jp.co.ntt_f.ops.message.eis.node.group.FixtimeMeasExtrStartReplyGroupList;
import jp.co.ntt_f.ops.message.eis.node.items.BillId;
import jp.co.ntt_f.ops.message.eis.node.items.TeijiYoukyuId;
import jp.co.ntt_f.ops.message.eis.node.items.XferId;
import jp.co.ntt_f.ops.message.eis.node.items.XferuaNo;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 定時計測情報応答受付処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 定時計測情報応答受付処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 廣瀬 直之
 */
public final class FixtimeMeasInfoReplyAcceptBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasInfoReplyAcceptBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "定時計測情報応答受付処理";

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
    public static final String ERR_ABNORMAL_MSG_RECEIPT = "LZ00105";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(FixtimeMeasInfoReplyAcceptBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public FixtimeMeasInfoReplyAcceptBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public FixtimeMeasInfoReplyAcceptBC(BusinessComponentContext context) {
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
     * <p>[詳 細] 定間隔計測開始応答電文の項目チェックを行います。</p>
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
            writeErrorLogMsg(FUNCTION_NAME, ((AbstractMureMessage)receivedMessage).getUserId());
            throw new EscapeBusinessComponentException();
        }
    }

    /**
     * <p>[概 要] 定時計測情報応答受付処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 定時計測情報応答受付処理に失敗した場合
     * @throws EscapeBusinessComponentException 定時計測情報応答受付処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context) throws BusinessComponentException,
                    EscapeBusinessComponentException {

        // 定時計測開始応答電文取得
        FixtimeMeasStartReplyBO recvBo = (FixtimeMeasStartReplyBO) context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // 定時計測採取開始応答電文
        FixtimeMeasExtrStartReplyBO sendBo = new FixtimeMeasExtrStartReplyBO();
        FixtimeMeasExtrStartReplyGroupList replyGryList = new FixtimeMeasExtrStartReplyGroupList();

        try {

            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // 定時計測採取開始応答編集
            String centerDivId = recvBo.getCenterDivId().getValue();
            sendBo.setCenterDivId(new CenterDivId(centerDivId));
            long teijiYoukyuId = recvBo.getYoukyuId().getValue();
            sendBo.setTeijiYoukyuId(new TeijiYoukyuId(teijiYoukyuId));

            for (int i = 0; i < recvBo.getGroupList().size(); i++) {

                FixtimeMeasExtrStartReplyGroup replyGrp = new FixtimeMeasExtrStartReplyGroup();

                short reUaNo = ((FixtimeMeasStartReplyGroup) recvBo.getGroupList().get(i)).getReUaNo().getValue();
                short errCd = ((FixtimeMeasStartReplyGroup) recvBo.getGroupList().get(i)).getErrCd().getValue();
                short xferuaNo = ((FixtimeMeasStartReplyGroup) recvBo.getGroupList().get(i)).getReUaNo().getValue();

                // 情報転送装置ID取得
                FixtimeMeasInfoInfoTransEquipIdGetBO ftmBo = new FixtimeMeasInfoInfoTransEquipIdGetBO();
                FixtimeMeasInfoInfoTransEquipIdGetDAO ftmDao = new FixtimeMeasInfoInfoTransEquipIdGetDAO(recvBo
                                .getUserId());
                ftmBo.setCenterDivId(centerDivId);
                ftmBo.setXferuaNo(reUaNo);

                Collection ret = ftmDao.select(conn, ftmBo);
                if (ret.size() == 1) {
                    Iterator it = ret.iterator();
                    FixtimeMeasInfoInfoTransEquipIdGetBO row = (FixtimeMeasInfoInfoTransEquipIdGetBO) it.next();
                    if (i == 0) {
                        sendBo.setBillId(new BillId(row.getBillId()));
                    }
                    String xferId = row.getXferId();
                    replyGrp.setXferId(new XferId(xferId));
                    replyGrp.setErrCd(new ErrCd(errCd));
                    replyGrp.setXferuaNo(new XferuaNo(xferuaNo));

                } else {
                    if (MHH.isDebug()) {
                        MHH.debug("想定外！");
                    }
                }
                replyGryList.add(replyGrp);

            }
            sendBo.setGroupList(replyGryList);
            sendBo.setOpcSbtCd(recvBo.getOpcSbtCd());
            sendBo.setSenderFunctionId(new SenderFunctionId(FixtimeMeasInfoConstants.FUNCTION_ID));
            sendBo.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));

            // 定時計測採取応答受付処理へ送信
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
 * $Log: FixtimeMeasInfoReplyAcceptBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
