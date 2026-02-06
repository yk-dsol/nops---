package jp.co.ntt_f.ops.operation.soap.remotetestcollect;

//CWIII-0261 追加行
import javax.jws.WebResult;
import javax.jws.WebService;
//CWIII-0261 追加行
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
import jp.co.ntt_f.ops.operation.bizcomponent.test.test.remotetestcollect.RemoteTestStopAcceptBT;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * RemoteTestStopAcceptWEBPortImpl class implements web service endpoint interface RemoteTestStopAcceptWEBPort */

/**
 * <p>[概 要] 遠隔試験中止受付処理のWebサービスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] wscldのAntタスクで自動生成後に修正。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2017/10/22 CWIII-0225 対応。<br>
 *           2017/11/14 CWIII-0261 対応</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 藤本 薫
 * @author 2017/10/22 土屋 裕児 CWIII-0225 対応
 * @author 2017/11/14 田頭 翼 CWIII-0261 対応
 */
@WebService(
  serviceName="RemoteTestStopAcceptWEB",
//CWIII-0261 修正開始
//  targetNamespace="http://tempuri.org/",
//  endpointInterface="jp.co.ntt_f.ops.operation.soap.remotetestcollect.RemoteTestStopAcceptWEBPort")
  targetNamespace="http://tempuri.org/")
@WLHttpTransport(contextPath="web_services",serviceUri="RemoteTestStop",portName="RemoteTestStopAcceptWEBPort")
//public class RemoteTestStopAcceptWEBPortImpl implements RemoteTestStopAcceptWEBPort {
@SOAPBinding(style=SOAPBinding.Style.DOCUMENT, use=SOAPBinding.Use.LITERAL, parameterStyle=SOAPBinding.ParameterStyle.WRAPPED)
public class RemoteTestStopAcceptWEBPortImpl {
//CWIII-0261 修正終了

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    //CWIII-0225 修正行
    //private static final MessageHandlingHelper MHH
    //    = MessageHandlerUtil.getMessageHandlingHelper(RemoteTestStopAcceptWEB.class);
    private static final MessageHandlingHelper MHH
    = MessageHandlerUtil.getMessageHandlingHelper(RemoteTestStopAcceptWEBPortImpl.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "遠隔試験中止受付処理";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RemoteTestStopAcceptWEBPortImpl() {

    }

    /**
     * <p>[概 要] 遠隔試験中止受付処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req 遠隔試験中止要求電文
     * @return 遠隔試験中止応答電文
     */
    // CWIII-0261 追加行
    @WebResult(name="resRemoteTestStop", targetNamespace="http://tempuri.org/")
    public jp.co.ntt_f.ops.operation.soap.remotetestcollect.ResRemoteTestStop remoteTestStopWeb(jp.co.ntt_f.ops.operation.soap.remotetestcollect.ReqRemoteTestStop req)

    {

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
        ResRemoteTestStop res = new ResRemoteTestStop();
        ctx.put(ISoapMessage.RESPONSE_MESSAGE_KEY, res);

        RemoteTestStopAcceptBT bt = new RemoteTestStopAcceptBT(ctx);

        try {
            bt.action();
        } catch (EscapeBusinessComponentException e) {
            // 何もしない
        } catch (BusinessComponentException e) {
            //エラーログ
            FatalErrorLogHelper logHelper = LogUtil.createFatalErrorLogHelper(FUNCTION_NAME, req.getUserId(), e);
            logHelper.writeLog();
            //エラー電文
            ResRemoteTestStop errRes = new ResRemoteTestStop();
            errRes.setStat(ResRemoteTestStop.STAT_ABORTED);
            ctx.put(ISoapMessage.RESPONSE_MESSAGE_KEY, errRes);
        }

        // サーバ実行ログ（応答）
        execLogHelper.setRequestOrResponse(false);
        execLogHelper.setMessageTrace
                (((ResRemoteTestStop)ctx.get(ISoapMessage.RESPONSE_MESSAGE_KEY)).toString());
        execLogHelper.writeLog();

        return (ResRemoteTestStop) ctx.get(ISoapMessage.RESPONSE_MESSAGE_KEY);
    }
}
