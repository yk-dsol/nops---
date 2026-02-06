package jp.co.ntt_f.ops.operation.soap.equip;

//CWIII-0261 追加行
import javax.jws.WebResult;
import javax.jws.WebService;
//CWIII-0261 追加行
import javax.jws.soap.SOAPBinding;

import weblogic.jws.*;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.soap.ISoapMessage;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.LogUtil;
import jp.co.ntt_f.ops.base.util.log.ServerExecutionLogHelper;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.EWOpcCdGetBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.EWOpcCdGetBT;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq.MonitorDataCreateBT;

/**
 * MonitorDataCreateWEBPortImpl class implements web service endpoint interface MonitorDataCreateWEBPort */

/**
 * <p>[概 要] 監視依頼要求のWebServiceです。</p>
 * <p>[詳 細] 特にありません</p>
 * <p>[備 考] wscldのAntタスクで自動生成後に修正。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2012/08/20 CWII-1532SIバグ修正<br>
 *           2017/10/22 CWIII-0225 対応。<br>
 *           2017/11/14 CWIII-0261 対応</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 坂田 一弘
 * @author 2006/07/03 広瀬 直之 CWK2-0237PT2
 * @author 2012/08/20 水野 陽一 CWII-1532SI修正
 * @author 2017/10/22 土屋 裕児 CWIII-0225 対応
 * @author 2017/11/14 田頭 翼 CWIII-0261 対応
 */
@WebService(
  serviceName="MonitorDataCreateWEB",
//CWIII-0261 修正開始
//  targetNamespace="http://tempuri.org/",
//  endpointInterface="jp.co.ntt_f.ops.operation.soap.equip.MonitorDataCreateWEBPort")
  targetNamespace="http://tempuri.org/")
@WLHttpTransport(contextPath="web_services",serviceUri="MonitorDataCreateService",portName="MonitorDataCreateWEBPort")
//public class MonitorDataCreateWEBPortImpl implements MonitorDataCreateWEBPort {
@SOAPBinding(style=SOAPBinding.Style.DOCUMENT, use=SOAPBinding.Use.LITERAL, parameterStyle=SOAPBinding.ParameterStyle.WRAPPED)
public class MonitorDataCreateWEBPortImpl {
//CWIII-0261 修正終了

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視依頼要求WebService機能";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MonitorDataCreateWEBPortImpl() {

    }

    /**
     * <p>[概 要] WebServiceのメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[履 歴] 2012/08/20 CWII-1532SIバグ修正。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req 依頼電文
     * @return 応答電文
     */
    // CWIII-0261 追加行
    @WebResult(name="monitorDataCreateResponseBO", targetNamespace="http://tempuri.org/")
    public jp.co.ntt_f.ops.operation.soap.equip.MonitorDataCreateResponseBO monitorReqStart(jp.co.ntt_f.ops.operation.soap.equip.MonitorDataCreateRequestBO req)

    {

        ServerExecutionLogHelper execLogHelper = new ServerExecutionLogHelper();
        execLogHelper.setRequestOrResponse(true);
        execLogHelper.setUserId(req.getUserId());
        execLogHelper.setRequesterName(req.getFrameId());
        execLogHelper.setExecutorName(FUNCTION_NAME);
        execLogHelper.setMessageTrace(req.toString());
        execLogHelper.writeLog();

        // 要求電文の格納
        BusinessComponentContext pContext = new BusinessComponentContext();
        EWOpcCdGetBO bo = new EWOpcCdGetBO();
        MonitorDataCreateRequestDetailBO[] details = req.getDetailBO();
        // CWII-1532 SI 修正行
        // bo.setDataSaId(Integer.parseInt(req.getRequestId()));
        bo.setDataSaId(Long.parseLong(req.getRequestId()));
        bo.setDataSasbtCd(Integer.parseInt(details[0].getDataDistingCd()));
        bo.setDataSatblId(details[0].getDataTargetId());
        pContext.put(ISoapMessage.REQUEST_MESSAGE_KEY, bo);

        try {
            IBusinessComponent bt = new EWOpcCdGetBT(pContext);
            bt.action();
        } catch (EscapeBusinessComponentException e) {
            // なにもしない
        } catch (BusinessComponentException e) {
            FatalErrorLogHelper logHelper =
                    LogUtil.createFatalErrorLogHelper(FUNCTION_NAME, req.getUserId(), e);
            logHelper.writeLog();

            MonitorDataCreateResponseBO errRes = new MonitorDataCreateResponseBO();
            errRes.setReturnCd(MonitorDataCreateResponseBO.STATUS_1);
            pContext.put(ISoapMessage.RESPONSE_MESSAGE_KEY, errRes);
            return errRes;
        }

        // 接続先東西OPC識別CDを設定
        EWOpcCdGetBO resBo = (EWOpcCdGetBO) pContext.get(ISoapMessage.RESPONSE_MESSAGE_KEY);
        // 東西識別コードの取得に失敗した場合
        if (resBo.getOpcSbtCd() == NullValueConstants.INT_NULL) {
            MonitorDataCreateResponseBO errRes = new MonitorDataCreateResponseBO();
            // CWK2-0237PT2 修正開始
            //errRes.setReturnCd(MonitorDataCreateResponseBO.STATUS_9);
            errRes.setReturnCd(MonitorDataCreateResponseBO.STATUS_1);
            // CWK2-0237PT2 修正開始
            pContext.put(ISoapMessage.RESPONSE_MESSAGE_KEY, errRes);
            return errRes;
        }
        req.setOpcSbtCd(Integer.toString(resBo.getOpcSbtCd()));

        // 要求電文の格納
        BusinessComponentContext context = new BusinessComponentContext();
        context.put(ISoapMessage.REQUEST_MESSAGE_KEY, req);

        // 応答電文の格納
        MonitorDataCreateResponseBO res = new MonitorDataCreateResponseBO();
        context.put(ISoapMessage.RESPONSE_MESSAGE_KEY, res);


        try {
            MonitorDataCreateBT bt = new MonitorDataCreateBT(context);
            bt.action();
        } catch (EscapeBusinessComponentException e) {
            // なにもしない
        } catch (BusinessComponentException e) {
            FatalErrorLogHelper logHelper =
                    LogUtil.createFatalErrorLogHelper(FUNCTION_NAME, req.getUserId(), e);
            logHelper.writeLog();

            MonitorDataCreateResponseBO errRes = new MonitorDataCreateResponseBO();
            errRes.setReturnCd(MonitorDataCreateResponseBO.STATUS_1);
            context.put(ISoapMessage.RESPONSE_MESSAGE_KEY, errRes);
            return errRes;
        }

        // サーバ実行ログ（応答）
        execLogHelper.setRequestOrResponse(false);
        execLogHelper.setMessageTrace(((MonitorDataCreateResponseBO)
                context.get(ISoapMessage.RESPONSE_MESSAGE_KEY)).toString());
        execLogHelper.writeLog();

        return res;
    }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public java.lang.String getFunctionName()

    {
        return FUNCTION_NAME;
    }

}
