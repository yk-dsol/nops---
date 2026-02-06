package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.unittotal;

import javax.jms.JMSException;
import java.util.List;
import javax.naming.NamingException;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.JmsConnectionFactoryConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.mdb.equipinfoget.opestatinfochg.opestatinfochg.OpeStatInfoReqBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
// CWK2-0179MA 追加行
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;

/**
 * <p>[概 要] ユニット運転状態情報要求送信処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/12/08 CWK2-0097 PT 対応。
 *            2006/09/29 CWK2-0179 MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 * @author 2006/09/29 野崎 啓史 CWK2-0179 MA 故障対応
 */
public class UnitOpeStatInfoReqSendBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UnitOpeStatInfoReqSendBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行処理名です。
     */
    private static final String FUNCTION_NAME = "ユニット運転状態情報要求送信処理";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "C0502";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(UnitOpeStatInfoReqSendBC.class);

    /**
     * 処理開始時のメッセージ ID です。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 処理終了時のメッセージ ID です。
     */
    private static final String INFO_END = "LZ00107";

    // CWK2-0179MA 追加開始
    /**
     * JMSException時のメッセージIDです。
     */
    private static final String WARN_JMS = "LZ00123";
    // CWK2-0179MA 追加終了

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public UnitOpeStatInfoReqSendBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public UnitOpeStatInfoReqSendBC(BusinessComponentContext context) {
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
        infoLogHelper.setUserId(null);
        infoLogHelper.setMessageId(INFO_START);
        infoLogHelper.setMessageValues(new Object[]
            {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] ユニット運転状態情報要求送信処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException ユニット運転状態情報要求送信処理に失敗した場合
     * @throws EscapeBusinessComponentException ユニット運転状態情報要求送信処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {
        try {

            if (context.get(UnitOpeStatInfoReqSendBO.PARAM_KEY) != null) {
                // ユニット運転状態情報要求送信電文を受信
                UnitOpeStatInfoReqSendBO recvBo = (UnitOpeStatInfoReqSendBO) context
                                .get(UnitOpeStatInfoReqSendBO.PARAM_KEY);
                // 運転状態グループID格納リスト
                List untngIdList = recvBo.getUntngIdList();
                // 監視装置ID格納リスト
                List sotiIdList = recvBo.getSotiIdList();
                for (int i = 0; i < untngIdList.size(); i++) {
                    //              運転状態グループID
                    long untngId = Long.parseLong(untngIdList.get(i).toString());
                    //              監視装置ID
                    String sotiId = sotiIdList.get(i).toString();
                    OpeStatInfoReqBO sendBo = new OpeStatInfoReqBO(recvBo);
                    sendBo.setSenderFunctionId(FUNCTION_ID);
                    sendBo.setSenderFunctionName(FUNCTION_NAME);
                    sendBo.setUntngId(untngId);
                    sendBo.setSotiId(sotiId);
                    // 運転状態情報変換機能に運転状態情報要求電文を送信
                    sendJmsQueueMessage(JmsConnectionFactoryConstants.JMS_CONNECTION_FACTORY,
                                    OpeStatInfoReqBO.QUEUE, sendBo);
                }

            } else if (context.get(OpeStatInfoReqBO.MESSAGE_ID) != null) {
                // ユニット集計完了受付処理からの処理
                // 運転状態情報変換機能に運転状態情報要求電文を送信
                OpeStatInfoReqBO sendBo = (OpeStatInfoReqBO)context.get(OpeStatInfoReqBO.MESSAGE_ID);
                sendJmsQueueMessage(JmsConnectionFactoryConstants.JMS_CONNECTION_FACTORY,
                                OpeStatInfoReqBO.QUEUE, sendBo);
            }

        } catch (NamingException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (JMSException e) {
            // CWK2-0179MA 追加開始
            WarningLogHelper warnLogHelper = new WarningLogHelper();
            warnLogHelper.setExecutorName(FUNCTION_NAME);
            warnLogHelper.setUserId(null);
            warnLogHelper.setMessageId(WARN_JMS);
            warnLogHelper.setMessageValues(new Object[]{FUNCTION_NAME});
            warnLogHelper.writeLog();
            // CWK2-0179MA 追加終了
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
        infoLogHelper.setUserId(null);
        infoLogHelper.setMessageId(INFO_END);
        infoLogHelper.setMessageValues(new Object[]
            {FUNCTION_NAME});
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
 * $Log: UnitOpeStatInfoReqSendBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */