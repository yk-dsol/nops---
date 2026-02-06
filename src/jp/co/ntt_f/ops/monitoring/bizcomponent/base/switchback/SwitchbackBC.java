package jp.co.ntt_f.ops.monitoring.bizcomponent.base.switchback;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderIpAddress;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.services.event.NoSuchEventException;
import jp.co.ntt_f.ops.base.services.event.SystemEventManager;
import jp.co.ntt_f.ops.base.services.rmi.switchback.MonitoringSwitchbackContextConstants;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.message.eis.base.SwitchbackBO;
import jp.co.ntt_f.ops.message.eis.base.SwitchbackFinishBO;
import jp.co.ntt_f.ops.message.eis.base.items.SwitchBackTarget;
import jp.co.ntt_f.ops.monitoring.bizcomponent.base.AbstractMonitoringBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] サーバ切戻しのシステムイベントを実行するビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 */
public final class SwitchbackBC extends AbstractMonitoringBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SwitchbackBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視サーバ切戻イベント実行機能";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SwitchbackBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public SwitchbackBC(BusinessComponentContext context) {
        super(context);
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
     * <p>[概 要] サーバ切戻しのシステムイベントを実行を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中止する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        SwitchbackBO switchbackBO = (SwitchbackBO) context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // グループリーダのみシステムイベント実行
        if (switchbackBO.getSwitchBackGroupLeaderFlag().isGroupLeader()) {
            // システムイベントを実行するコンテキスト生成
            BusinessComponentContext eventContext = createBusinessComponentContext(switchbackBO);

            SystemEventManager seManager = SystemEventManager.getInstance();
            boolean result = false;

            // システムイベント実行
            try {
                result = seManager.executeEventFlow(getEventId(), eventContext);
            } catch (NoSuchEventException e) {
                writeFatalErrorLog(e);
                throw new EscapeBusinessComponentException();
            }
            if (!result) {
                throw new EscapeBusinessComponentException();
            }
        }
        // 切戻しイベント終了通知
        SwitchbackFinishBO switchbackFinishBO = new SwitchbackFinishBO();
        switchbackFinishBO.setEisMessageId(SwitchbackFinishBO.MESSAGE_ID);
        switchbackFinishBO.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));
        switchbackFinishBO.setSwitchBackGroupLeaderFlag(switchbackBO.getSwitchBackGroupLeaderFlag());

        sendToMediationServer(switchbackBO.getSenderIpAddress().getValue(),  switchbackFinishBO);
    }

    /**
     * <p>[概 要] ビジネスコンポーネントのコンテキストに値をセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param switchbackBO 切戻し電文
     * @return 生成したコンテキスト
     */
    private BusinessComponentContext createBusinessComponentContext(SwitchbackBO switchbackBO) {

        BusinessComponentContext context = new BusinessComponentContext();

        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        Integer opcSbtCd = new Integer(dscProxy.getPrimaryOpcSbtCd());

        SwitchBackTarget switchBackTarget = switchbackBO.getSwitchBackTarget();
        String hostAddress = switchBackTarget.getValue();
        String serverSbt = AdhocConfigMap.get(AdhocConfigMapKeys.SERVER_SBT);
        SenderIpAddress senderIpAddress = switchbackBO.getSenderIpAddress();
        String mediationIpAddress = senderIpAddress.getValue();

        context.put(IBusinessComponent.OPC_SBT_CD_KEY, opcSbtCd);
        context.put(IBusinessComponent.HOST_ADDRESS_KEY, hostAddress);
        context.put(IBusinessComponent.SERVER_SBT_KEY, serverSbt);
        context.put(MonitoringSwitchbackContextConstants.MEDIATION_IP_ADDRESS_KEY, mediationIpAddress);

        return context;
    }

    /**
     * <p>[概 要] システム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param t システム異常ログの出力原因となった例外
     */
    private void writeFatalErrorLog(Throwable t) {

        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();

        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));

        logHelper.setMessageId("LZ00104");
        logHelper.setException(t);

        logHelper.writeLog();

    }

    /**
     * <p>[概 要] イベントIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return イベントID
     */
    private String getEventId() {
        return "EKNS11";
    }

}

/*
 * $Log: SwitchbackBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
