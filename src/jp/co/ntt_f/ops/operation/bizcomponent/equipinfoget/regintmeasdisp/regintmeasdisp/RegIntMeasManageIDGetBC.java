package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdisp;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.ActButtonPushReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.ActButtonPushReqMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdispoutsdconnect.RegIntMeasManageIdGetReplyMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdispoutsdconnect.RegIntMeasManageIdGetReplyMsgGroup;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdispoutsdconnect.RegIntMeasManageIdGetReqBC;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdispoutsdconnect.RegIntMeasManageIdGetReqMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 定間隔計測管理ＩＤ取得処理ビジネスコンポネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/01 伊藤正顕 CWK2-0023SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2006/05/01 伊藤正顕 CWK2-0023SP 故障改修
 */
public class RegIntMeasManageIDGetBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasManageIDGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(RegIntMeasManageIDGetBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "定間隔計測管理ＩＤ取得処理ビジネスコンポネント";

    /**
     * 定間隔計測管理ＩＤ取得処理結果のバインドキーです。
     * <code>RegIntMeasManageIDGetBC</code> を実行する際は <code>BusinessComponentContext</code>
     * にこのバインドキーで必ず設定する必要があります。
     */
    static final String RESPONSE_BO_KEY = "RegIntMeasManageIDGetRsltBO";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext ビジネスコンポネントコンテキスト
     */
    public RegIntMeasManageIDGetBC(BusinessComponentContext componentContext) {

        super(componentContext);
    }


    /**
     * <p>[概 要] 定間隔計測管理ＩＤ取得処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException,
                    EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        // 実行ボタン押下要求電文取得
        ActButtonPushReqMsgBO requestBO = (ActButtonPushReqMsgBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        // 定間隔計測管理ＩＤ取得処理結果を取得
        RegIntMeasManageIDGetRsltBO responseBO = (RegIntMeasManageIDGetRsltBO)context.get(RESPONSE_BO_KEY);

        // 定間隔計測管理ID取得要求電文
        RegIntMeasManageIdGetReqMsgBO idReqBO = new RegIntMeasManageIdGetReqMsgBO(requestBO);
        idReqBO.setSessionId(requestBO.getSessionId());
        idReqBO.setGamenId(requestBO.getGamenId());
        idReqBO.setHwebFlg(requestBO.getHwebFlg());
        idReqBO.setBillId(requestBO.getBillId());
        if (MHH.isDebug()) {
            MHH.debug("定間隔計測管理ID取得要求電文：" + idReqBO);
        }
        context.put(RegIntMeasManageIdGetReqMsgBO.PARAM_KEY, idReqBO);

        // 定間隔計測管理ID取得要求処理
        IBusinessComponent bc = new RegIntMeasManageIdGetReqBC(context);
        bc.action();

        // 定間隔計測管理ID取得応答電文
        RegIntMeasManageIdGetReplyMsgBO idResBO = (RegIntMeasManageIdGetReplyMsgBO)
                                                   context.get(RegIntMeasManageIdGetReplyMsgBO.PARAM_KEY);
        if (MHH.isDebug()) {
            MHH.debug("定間隔計測管理ID取得応答電文：" + idResBO);
        }

        // 実行ボタン押下応答電文取得
        ActButtonPushReplyMsgBO csResponseBO = (ActButtonPushReplyMsgBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

        // 返却パラメータ設定
        csResponseBO.setProcessResult(idResBO.getProcessResult());
        csResponseBO.setStat(idResBO.getStatus());
        csResponseBO.setErrorNaiyo(idResBO.getErrorNaiyo());
        responseBO.setStat(idResBO.getStatus());
        responseBO.setErrorNaiyo(idResBO.getErrorNaiyo());
        responseBO.setNum(idResBO.getGroupNum());

        //CWK2-0023SP 修正開始
//        if (idResBO.getProcessResult().equals(ProcessResultConstants.ERROR)) {
//            // 処理結果が異常の場合
//            csResponseBO.setDialogMessageId(idResBO.getDialogMessageId());
//            csResponseBO.setDialogMessage(idResBO.getDialogMessage());
//
//            // 処理終了
//            throw new EscapeBusinessComponentException();
//        }
//
//        // 繰り返し部取得
//        int[] idGetRslt = new int[idResBO.getGroupNum()];
//        long[] teikankId = new long[idResBO.getGroupNum()];
//        String[] xferId = new String[idResBO.getGroupNum()];
//        String[] sotiId = new String[idResBO.getGroupNum()];
//        for (int i = 0; i < idResBO.getGroupNum(); i++) {
//            RegIntMeasManageIdGetReplyMsgGroup group = idResBO.getGroupList()[i];
//            idGetRslt[i] = group.getIdExpenProcResult();
//            teikankId[i] = group.getTeikanKid();
//            xferId[i] = group.getXferId();
//            sotiId[i] = group.getSotiId();
//        }
//        responseBO.setIdGetRslt(idGetRslt);
//        responseBO.setTeikanKid(teikankId);
//        responseBO.setXferId(xferId);
//        responseBO.setSotiId(sotiId);

        if (idResBO.getProcessResult().equals(ProcessResultConstants.ERROR)) {
            // 処理結果が異常の場合
            csResponseBO.setDialogMessageId(idResBO.getDialogMessageId());
            csResponseBO.setDialogMessage(idResBO.getDialogMessage());

            if (idResBO.getErrorNaiyo() != RegIntMeasManageIdGetReplyMsgBO.PROCRESULT_REQUEST_LIMIT) {
                // 要求数上限エラー以外の場合

                // 処理終了
                throw new EscapeBusinessComponentException();
            }
        } else {
            // 繰り返し部取得
            int[] idGetRslt = new int[idResBO.getGroupNum()];
            long[] teikankId = new long[idResBO.getGroupNum()];
            String[] xferId = new String[idResBO.getGroupNum()];
            String[] sotiId = new String[idResBO.getGroupNum()];
            for (int i = 0; i < idResBO.getGroupNum(); i++) {
                RegIntMeasManageIdGetReplyMsgGroup group = idResBO.getGroupList()[i];
                idGetRslt[i] = group.getIdExpenProcResult();
                teikankId[i] = group.getTeikanKid();
                xferId[i] = group.getXferId();
                sotiId[i] = group.getSotiId();
            }
            responseBO.setIdGetRslt(idGetRslt);
            responseBO.setTeikanKid(teikankId);
            responseBO.setXferId(xferId);
            responseBO.setSotiId(sotiId);
        }
        //CWK2-0023SP 修正終了

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "終了");
        }
    }


    /**
     * <p>[概 要] 機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機能名
     */
    public String getFunctionName() {

        return FUNCTION_NAME;
    }
}

/*
 * $Log: RegIntMeasManageIDGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */