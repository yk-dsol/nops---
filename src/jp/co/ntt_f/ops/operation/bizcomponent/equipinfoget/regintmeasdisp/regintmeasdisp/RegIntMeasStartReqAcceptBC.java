package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdisp;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.rmi.IRmiMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdispoutsdconnect.RegIntMeasDispStartReqMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdispoutsdconnect.RegIntMeasDispStartReqMsgGroup;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdispoutsdconnect.RegIntMeasManageIdGetReplyMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdispoutsdconnect.RegIntMeasManageIdGetReplyMsgGroup;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdispoutsdconnect.RegIntMeasStartReqBC;
import jp.co.ntt_f.ops.operation.rmi.equipinfoget.ReqStartRegIntMeas;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 定間隔計測開始要求受付処理を実行するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
public final class RegIntMeasStartReqAcceptBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasStartReqAcceptBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "定間隔計測開始要求受付処理";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "C0801";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
          = MessageHandlerUtil.getMessageHandlingHelper(RegIntMeasStartReqAcceptBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public RegIntMeasStartReqAcceptBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 定間隔計測開始要求受付処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // 定間隔計測開始要求パラメータ取得
        ReqStartRegIntMeas reqMsg = (ReqStartRegIntMeas)context.get(IRmiMessage.REQUEST_MESSAGE_KEY);

        // 定間隔計測管理ID取得応答電文取得
        RegIntMeasManageIdGetReplyMsgBO resBO = (RegIntMeasManageIdGetReplyMsgBO)
                                                 context.get(RegIntMeasManageIdGetReplyMsgBO.PARAM_KEY);

        // 定間隔計測表示開始要求電文
        RegIntMeasDispStartReqMsgBO reqBO = new RegIntMeasDispStartReqMsgBO();
        reqBO.setOpcSbtCd(Integer.parseInt(reqMsg.getOpcSbtCd()));
        reqBO.setUserId(reqMsg.getUserId());
        reqBO.setPersonalUserId(reqMsg.getUserId());
        reqBO.setPersonalUserName(reqMsg.getUserName());
        reqBO.setCompanyNm(reqMsg.getCompanyNm());
        reqBO.setBusyoNm(reqMsg.getBusyoNm());
        reqBO.setSenderFunctionName(reqMsg.getFrameId());
        reqBO.setSenderFunctionId(FUNCTION_ID);
        reqBO.setSenderIpAddress(reqMsg.getIpAddress());
        reqBO.setBillId(reqMsg.getBillId());
        // 繰り返し部
        RegIntMeasDispStartReqMsgGroup[] groupList = new RegIntMeasDispStartReqMsgGroup[resBO.getGroupNum()];
        for (int i = 0; i < resBO.getGroupNum(); i++) {
            RegIntMeasManageIdGetReplyMsgGroup group = resBO.getGroupList()[i];
            groupList[i] = new RegIntMeasDispStartReqMsgGroup();
            groupList[i].setStatKind(group.getIdExpenProcResult());
            groupList[i].setTeikanKid(group.getTeikanKid());
            groupList[i].setXferId(group.getXferId());
            groupList[i].setSotiId(group.getSotiId());
        }
        reqBO.setGroupList(groupList);

        if (MHH.isDebug()) {
            MHH.debug("定間隔計測表示開始要求電文：" + reqBO);
        }
        context.put(RegIntMeasDispStartReqMsgBO.PARAM_KEY, reqBO);

        // 定間隔計測開始要求処理実行
        IBusinessComponent bc = new RegIntMeasStartReqBC(context);
        bc.action();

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
 * $Log: RegIntMeasStartReqAcceptBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
