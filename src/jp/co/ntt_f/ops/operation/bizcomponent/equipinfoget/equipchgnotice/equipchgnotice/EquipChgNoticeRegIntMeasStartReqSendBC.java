package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipchgnotice.equipchgnotice;

import javax.jms.JMSException;
import javax.naming.NamingException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.JmsConnectionFactoryConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.mdb.equipinfoget.equipchgnotice.equipchgnotice.EquipChgNoticeBO;
import jp.co.ntt_f.ops.operation.mdb.equipinfoget.regintmeasreq.regintmeasreq.RegIntMeasStartReqBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 設備変更通知定間隔計測開始要求送信ビジネスコンポーネントです。</p>
 * <p>[詳 細] 設備変更通知定間隔計測開始要求送信処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長野 初美
 */
public final class EquipChgNoticeRegIntMeasStartReqSendBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipChgNoticeRegIntMeasStartReqSendBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = EquipChgNoticeConstants.FUNCTION_NAME_SEND;

    /**
     * 機能 ID です。
     */
    private static final String FUNCTION_ID = EquipChgNoticeConstants.FUNCTION_ID;

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(EquipChgNoticeRegIntMeasStartReqSendBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "EquipChgNoticeRegIntMeasStartReqSendBC";

    /**
     * 処理開始時のメッセージ ID です。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 処理終了時のメッセージ ID です。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EquipChgNoticeRegIntMeasStartReqSendBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public EquipChgNoticeRegIntMeasStartReqSendBC(BusinessComponentContext context) {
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
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setMessageId(INFO_START);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] 設備変更通知定間隔計測開始要求送信処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 設備変更通知定間隔計測開始要求送信処理に失敗した場合
     * @throws EscapeBusinessComponentException 設備変更通知定間隔計測開始要求送信処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        // 定間隔計測開始要求リストの取得
        RegIntMeasStartReqList sendBOList = (RegIntMeasStartReqList) context
                        .get(RegIntMeasStartReqList.PARAM_KEY);

        if (sendBOList == null) {
            // 定間隔計測開始要求が存在しない
            if (MHH.isDebug()) {
                MHH.debug("定間隔計測開始要求なし");
            }
            return;
        }

        // 設備変更通知電文取得
        EquipChgNoticeBO recvBO = (EquipChgNoticeBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        try {
            for (int i = 0; i < sendBOList.getReqNum(); i++) {
                RegIntMeasStartReqBO sendBO = sendBOList.getRegIntMeasStartReqList()[i];
                if (MHH.isDebug()) {
                    MHH.debug("繰り返し：" + (i + 1) + "回目");
                }
                // ヘッダ部
                // ※クライアントID、送信元IPアドレス、総電文長は、基盤側で設定
                sendBO.setOpcSbtCd(recvBO.getOpcSbtCd());
                sendBO.setUserId(recvBO.getUserId());
                sendBO.setPersonalUserId(recvBO.getPersonalUserId());
                sendBO.setPersonalUserName(recvBO.getPersonalUserName());
                sendBO.setCompanyNm(recvBO.getCompanyNm());
                sendBO.setBusyoNm(recvBO.getBusyoNm());
                sendBO.setTermId(recvBO.getTermId());
                sendBO.setUserKbnCd(recvBO.getUserKbnCd());
                sendBO.setSenderFunctionId(FUNCTION_ID);
                // 処理名ではなく、機能名を設定する
                sendBO.setSenderFunctionName(EquipChgNoticeConstants.FUNCTION_NAME);

                // ログ出力
                if (MHH.isDebug()) {
                    MHH.debug("定間隔計測開始要求電文： " + sendBO.toString());
                }

                // 定間隔計測開始要求受付処理にメッセージを送信
                sendJmsQueueMessage(JmsConnectionFactoryConstants.JMS_CONNECTION_FACTORY,
                                RegIntMeasStartReqBO.QUEUE, sendBO);
            }
        } catch (NamingException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (JMSException e) {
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

        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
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
 * $Log: EquipChgNoticeRegIntMeasStartReqSendBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
