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
import jp.co.ntt_f.ops.base.message.soap.ISoapMessage;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.LogUtil;
import jp.co.ntt_f.ops.base.util.log.ServerExecutionLogHelper;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.reflectprocstat.DataCreateStateBT;

/**
 * DataCreateStateWEBPortImpl class implements web service endpoint interface DataCreateStateWEBPort */

/**
 * <p>[概 要] データ反映処理状態取得のWebServiceです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] wscldのAntタスクで自動生成後に修正。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2017/10/22 CWIII-0225 対応。<br>
 *           2017/11/14 CWIII-0261 対応</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 唐 智明
 * @author 2017/10/22 土屋 裕児 CWIII-0225 対応
 * @author 2017/11/14 田頭 翼 CWIII-0261 対応
 */
@WebService(
  serviceName="DataCreateStateWEB",
//CWIII-0261 修正開始
//  targetNamespace="http://tempuri.org/",
//  endpointInterface="jp.co.ntt_f.ops.operation.soap.equip.DataCreateStateWEBPort")
  targetNamespace="http://tempuri.org/")
@WLHttpTransport(contextPath="web_services",serviceUri="DataCreateStateService",portName="DataCreateStateWEBPort")
//public class DataCreateStateWEBPortImpl implements DataCreateStateWEBPort {
@SOAPBinding(style=SOAPBinding.Style.DOCUMENT, use=SOAPBinding.Use.LITERAL, parameterStyle=SOAPBinding.ParameterStyle.WRAPPED)
public class DataCreateStateWEBPortImpl {
//CWIII-0261 修正終了

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "データ反映処理状態取得WebService機能";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public DataCreateStateWEBPortImpl() {

    }

    /**
     * <p>[概 要] WebServiceのメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req 依頼電文
     * @return 応答電文
     */
    // CWIII-0261 追加行
    @WebResult(name="dataCreateStateResponseBO", targetNamespace="http://tempuri.org/")
    public jp.co.ntt_f.ops.operation.soap.equip.DataCreateStateResponseBO reflectProcStatStart(jp.co.ntt_f.ops.operation.soap.equip.DataCreateStateRequestBO req)

    {

        ServerExecutionLogHelper execLogHelper = new ServerExecutionLogHelper();
        execLogHelper.setRequestOrResponse(true);
        execLogHelper.setUserId(req.getUserId());
        execLogHelper.setRequesterName(req.getFrameId());
        execLogHelper.setExecutorName(FUNCTION_NAME);
        execLogHelper.setMessageTrace(req.toString());
        execLogHelper.writeLog();

        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        int opcSbtCd = dscProxy.getPrimaryOpcSbtCd();
        req.setOpcSbtCd(Integer.toString(opcSbtCd));

        // 要求電文の格納
        BusinessComponentContext context = new BusinessComponentContext();
        context.put(ISoapMessage.REQUEST_MESSAGE_KEY, req);

        // 応答電文の格納
        DataCreateStateResponseBO res = new DataCreateStateResponseBO();
        context.put(ISoapMessage.RESPONSE_MESSAGE_KEY, res);


        try {
            DataCreateStateBT bt = new DataCreateStateBT(context);
            bt.action();
        } catch (EscapeBusinessComponentException e) {
            // なにもしない
        } catch (BusinessComponentException e) {
            FatalErrorLogHelper logHelper =
                    LogUtil.createFatalErrorLogHelper(FUNCTION_NAME, req.getUserId(), e);
            logHelper.writeLog();

            DataCreateStateResponseBO errRes = new DataCreateStateResponseBO();
            errRes.setReturnCd(DataCreateStateResponseBO.ABNORMAL);
            context.put(ISoapMessage.RESPONSE_MESSAGE_KEY, errRes);
            return errRes;
        }

        // サーバ実行ログ（応答）
        execLogHelper.setRequestOrResponse(false);
        execLogHelper.setMessageTrace(((DataCreateStateResponseBO)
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
