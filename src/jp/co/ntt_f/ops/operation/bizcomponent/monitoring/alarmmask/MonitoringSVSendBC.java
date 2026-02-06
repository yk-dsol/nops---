package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.alarmmask;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.items.common.OpcSbtCd;
import jp.co.ntt_f.ops.base.message.eis.items.node.BusyoNm;
import jp.co.ntt_f.ops.base.message.eis.items.node.CompanyNm;
import jp.co.ntt_f.ops.base.message.eis.items.node.EisUserId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.message.eis.items.node.UserName;
import jp.co.ntt_f.ops.base.message.soap.ISoapMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.message.eis.node.AlarmMaskChgNoticeBO;
import jp.co.ntt_f.ops.message.eis.node.items.AlarmMaskManageMdt;
import jp.co.ntt_f.ops.message.eis.node.items.BillId;
import jp.co.ntt_f.ops.message.eis.node.items.MsgKind;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.operation.soap.monitoring.AlarmMaskSetupReqBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;

/**
 * <p>[概 要] 監視ＳＶ送信処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 貞祥
 */
final class MonitoringSVSendBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitoringSVSendBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(MonitoringSVSendBC.class);

    /**
     * 実行機能名。
     */
    private static final String FUNCTION_NAME = "監視ＳＶ送信処理";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MonitoringSVSendBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("[MSVBC_Start] " + this.getClass().getName());
        }

        // BOの作成
        AlarmMaskSetupReqBO alarmMaskSetupReqBO
        = (AlarmMaskSetupReqBO)context.get(ISoapMessage.REQUEST_MESSAGE_KEY);
        MonitoringSVSendBO monitoringSVSendBO
        = (MonitoringSVSendBO)context.get(MonitoringSVSendBO.MESSAGE_KEY);
        AlarmMaskChgNoticeBO alarmMaskChgNoticeBO = new AlarmMaskChgNoticeBO();

        try {

            //電文共通ヘッダの設定
            alarmMaskChgNoticeBO.setOpcSbtCd(new OpcSbtCd(Integer.valueOf(
                    alarmMaskSetupReqBO.getOpcSbtCd()).intValue()));                                    //東西ＯＰＣ識別ＣＤ
            alarmMaskChgNoticeBO.setEisUserId(new EisUserId(alarmMaskSetupReqBO.getUserId()));          //ユーザーＩＤ
            alarmMaskChgNoticeBO.setPersonalUserId(new EisUserId(alarmMaskSetupReqBO.getUserId()));     //個人ユーザーＩＤ
            alarmMaskChgNoticeBO.setPersonalUserName(new UserName(alarmMaskSetupReqBO.getUserName()));  //個人氏名
            alarmMaskChgNoticeBO.setCompanyNm(new CompanyNm(alarmMaskSetupReqBO.getCompanyNm()));       //会社
            alarmMaskChgNoticeBO.setBusyoNm(new BusyoNm(alarmMaskSetupReqBO.getBusyoNm()));             //部署
            alarmMaskChgNoticeBO.setSenderFunctionId(
                    new SenderFunctionId(FunctionConstants.ALARMMSK_MANAGE_ID));                        //送信元機能ＩＤ
            alarmMaskChgNoticeBO.setSenderFunctionName(
                    new SenderFunctionName(FunctionConstants.ALARMMSK_MANAGE_NM));                      //送信元機能名

            //電文種別の設定
            alarmMaskChgNoticeBO.setMsgKind(MsgKind.ALARM_MASK_CHG_NOTICE_KIND);

            //ビルIDの設定
            alarmMaskChgNoticeBO.setBillId(new BillId(monitoringSVSendBO.getBillId()));

            //警報マスク管理基準日時の設定
            alarmMaskChgNoticeBO.setManageMdt(
                    new AlarmMaskManageMdt(monitoringSVSendBO.getProcBaseDt().getTime()));

            //警報マスク変更通知電文編集内容送信
            sendMessage(monitoringSVSendBO.getConnectIpAddress(), alarmMaskChgNoticeBO);

        } catch (ComwareEisConnectionException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug("[MSVBC_End]   " + this.getClass().getName());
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
 * $Log: MonitoringSVSendBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
