package jp.co.ntt_f.ops.operation.soap.equip;

// CWIII-0261 追加行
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
import jp.co.ntt_f.ops.base.util.log.ServerExecutionLogHelper;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.startreq.DataCreateStartBT;

/**
 * DataCreateStartWEBPortImpl class implements web service endpoint interface DataCreateStartWEBPort */

/**
 * <p>[概 要] データ作成開始要求のWebServiceです。</p>
 * <p>[詳 細] 特にありません</p>
 * <p>[備 考] wscldのAntタスクで自動生成後に修正。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2017/10/22 CWIII-0225 対応。<br>
 *           2017/11/14 CWIII-0261 対応</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 松村 康右
 * @author 2017/10/22 土屋 裕児 CWIII-0225 対応
 * @author 2017/11/14 田頭 翼 CWIII-0261 対応
 */
@WebService(
  serviceName="DataCreateStartWEB",
//CWIII-0261 修正開始
//  targetNamespace="http://tempuri.org/",
//  endpointInterface="jp.co.ntt_f.ops.operation.soap.equip.DataCreateStartWEBPort")
  targetNamespace="http://tempuri.org/")
@WLHttpTransport(contextPath="web_services",serviceUri="DataCreateStartService",portName="DataCreateStartWEBPort")
//public class DataCreateStartWEBPortImpl implements DataCreateStartWEBPort {
@SOAPBinding(style=SOAPBinding.Style.DOCUMENT, use=SOAPBinding.Use.LITERAL, parameterStyle=SOAPBinding.ParameterStyle.WRAPPED)
public class DataCreateStartWEBPortImpl {
//CWIII-0261 修正終了
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "データ作成開始要求WebService機能";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public DataCreateStartWEBPortImpl() {

    }

    /**
     * <p>[概 要] WebServiceのメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req 依頼電文
     * @return 応答電文
     */
    // CWIII-0261 追加行
    @WebResult(name="dataCreateStartResponseBO", targetNamespace="http://tempuri.org/")
    public jp.co.ntt_f.ops.operation.soap.equip.DataCreateStartResponseBO startReqStart(jp.co.ntt_f.ops.operation.soap.equip.DataCreateStartRequestBO req)

    {

        ServerExecutionLogHelper execLogHelper = new ServerExecutionLogHelper();
        execLogHelper.setRequestOrResponse(true);
        execLogHelper.setUserId(req.getUserId());
        execLogHelper.setRequesterName(req.getFrameId());
        execLogHelper.setExecutorName(FUNCTION_NAME);
        execLogHelper.setMessageTrace(req.toString());
        execLogHelper.writeLog();

        // 要求電文の格納
        BusinessComponentContext context = new BusinessComponentContext();
        context.put(ISoapMessage.REQUEST_MESSAGE_KEY, req);

        // 応答電文の格納
        DataCreateStartResponseBO res = new DataCreateStartResponseBO();
        context.put(ISoapMessage.RESPONSE_MESSAGE_KEY, res);


        try {
            DataCreateStartBT bt = new DataCreateStartBT(context);
            bt.action();
        } catch (EscapeBusinessComponentException e) {
            // なにもしない
        } catch (BusinessComponentException e) {
            FatalErrorLogHelper logHelper =
                    LogUtil.createFatalErrorLogHelper(FUNCTION_NAME, req.getUserId(), e);
            logHelper.writeLog();

            DataCreateStartResponseBO errRes = (DataCreateStartResponseBO)
                    context.get(ISoapMessage.RESPONSE_MESSAGE_KEY);
            context.put(ISoapMessage.RESPONSE_MESSAGE_KEY, errRes);
            return errRes;
        }

        // サーバ実行ログ（応答）
        execLogHelper.setRequestOrResponse(false);
        execLogHelper.setMessageTrace((
                        (DataCreateStartResponseBO) context.get(ISoapMessage.RESPONSE_MESSAGE_KEY)).toString());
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
