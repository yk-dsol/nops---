
package jp.co.ntt_f.ops.operation.soap.monitoring;

import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebResult;
import javax.jws.WebService;
import javax.jws.soap.SOAPBinding;

import weblogic.jws.*;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.soap.ISoapMessage;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.LogUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.ServerExecutionLogHelper;
import jp.co.ntt_f.ops.operation.bizcomponent.monitoring.alarmmask.AlarmMaskBT;
import jp.co.ntt_f.ops.operation.common.constants.AlarmMaskResultConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * AlarmMaskManageWEBPortImpl class implements web service endpoint interface AlarmMaskManageWEBPort */

/**
 * <p>[概 要] WEBサービスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] wscldのAntタスクで自動生成後に修正。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2017/10/22 CWIII-0225 対応。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 鈴木 貞祥
 * @author 2017/10/22 土屋 裕児 CWIII-0225 対応
 */
@WebService(
  serviceName="AlarmMaskManageWEB",
  targetNamespace="http://tempuri.org/" )//,
//  endpointInterface="jp.co.ntt_f.ops.operation.soap.monitoring.AlarmMaskManageWEBPort")
@WLHttpTransport(contextPath="web_services",serviceUri="AlarmMaskManage",portName="AlarmMaskManageWEBPort")
@SOAPBinding(style=SOAPBinding.Style.DOCUMENT, use=SOAPBinding.Use.LITERAL, parameterStyle=SOAPBinding.ParameterStyle.WRAPPED)
public class AlarmMaskManageWEBPortImpl { //implements AlarmMaskManageWEBPort {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    //CWIII-0225 修正行
    //private static final MessageHandlingHelper MHH
    //    = MessageHandlerUtil.getMessageHandlingHelper(AlarmMaskManageWEB.class);
    private static final MessageHandlingHelper MHH
    = MessageHandlerUtil.getMessageHandlingHelper(AlarmMaskManageWEBPortImpl.class);

    /**
     * 実行機能名。
     */
    private static final String FUNCTION_NAME = "AlarmMaskManageWEB";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AlarmMaskManageWEBPortImpl() {

    }

    /**
     * <p>[概 要] WebServiceのメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req 依頼電文
     * @return 応答電文
     */
    @WebMethod
    @WebResult(name="AlarmMaskSetupReplyBO", targetNamespace="http://tempuri.org/")
     public jp.co.ntt_f.ops.operation.soap.monitoring.AlarmMaskSetupReplyBO startAlarmMaskManage(
        @WebParam(name="request") jp.co.ntt_f.ops.operation.soap.monitoring.AlarmMaskSetupReqBO req) 
    
    {

        System.out.println("startAlarmMaskManage start");
        System.out.println("req=" + req);
        if (MHH.isDebug()) {
            MHH.debug("[WEBSOAP_Start] " + this.getClass().getName());
        }

        // サーバ実行ログ（依頼）
        ServerExecutionLogHelper execLogHelper = new ServerExecutionLogHelper();
        execLogHelper.setRequestOrResponse(true);
        execLogHelper.setUserId(req.getUserId());
        execLogHelper.setRequesterName(req.getFrameId());
        execLogHelper.setExecutorName(FUNCTION_NAME);
        execLogHelper.setMessageTrace(req.toString());
        execLogHelper.writeLog();

        BusinessComponentContext ctx = new BusinessComponentContext();
        ctx.put(ISoapMessage.REQUEST_MESSAGE_KEY, req);

        //応答電文
        AlarmMaskSetupReplyBO res = new AlarmMaskSetupReplyBO();
        res.setIpAddress(req.getIpAddress());
        res.setSessIdFrameId(req.getSessIdFrameId());
        res.setUserId(req.getUserId());
        res.setProcResult(AlarmMaskResultConstants.NORMAL);
        ctx.put(ISoapMessage.RESPONSE_MESSAGE_KEY, res);

        // Business Transaction の実行
        AlarmMaskBT bt = new AlarmMaskBT(ctx);
        try {
            bt.action();

        } catch (EscapeBusinessComponentException e) {
            // 業務側でエラー処理を行っている為、ここでは何もしない

        } catch (BusinessComponentException e) {
            //エラーログ
            FatalErrorLogHelper logHelper =
                LogUtil.createFatalErrorLogHelper(FUNCTION_NAME, req.getUserId(), e);
            logHelper.writeLog();
        }

        // サーバ実行ログ（応答）
        execLogHelper.setRequestOrResponse(false);
        execLogHelper.setMessageTrace(((AlarmMaskSetupReplyBO)
                ctx.get(ISoapMessage.RESPONSE_MESSAGE_KEY)).toString());
        execLogHelper.writeLog();

        if (MHH.isDebug()) {
            MHH.debug("[WEBSOAP_End]   " + this.getClass().getName());
        }
        return (AlarmMaskSetupReplyBO) ctx.get(ISoapMessage.RESPONSE_MESSAGE_KEY);
    }
}
