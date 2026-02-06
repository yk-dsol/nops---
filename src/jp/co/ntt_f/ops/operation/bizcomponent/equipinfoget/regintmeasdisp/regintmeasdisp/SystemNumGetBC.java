package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdisp;

import java.rmi.RemoteException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.ISystemNumGetBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.ISystemNumRsltBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.SystemNumInfoBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.sophia.operation.rmi.equipinfoget.ISystemNumGetRMI;
import jp.co.ntt_f.ops.sophia.operation.rmi.equipinfoget.SystemNumGetReqMsgBO;
import jp.co.ntt_f.ops.sophia.operation.rmi.equipinfoget.SystemNumGetRsltMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] システム番号取得処理ビジネスコンポネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public class SystemNumGetBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SystemNumGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(SystemNumGetBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "システム番号取得処理ビジネスコンポネント";

    /**
     * システム番号取得処理実行パラメータのバインドキーです。
     * <code>SystemNumGetBC</code> を実行する際は
     * <code>BusinessComponentContext</code> に
     * このバインドキーで必ず設定する必要があります。
     */
    static final String REQUEST_BO_KEY = "SystemNumGetBO";

    /**
     * システム番号取得処理結果のバインドキーです。
     * <code>SystemNumGetBC</code> を実行する際は <code>BusinessComponentContext</code>
     * にこのバインドキーで必ず設定する必要があります。
     */
    static final String RESPONSE_BO_KEY = "SystemNumGetRsltBO";

    /**
     * DB接続に失敗した場合の処理結果です。
     */
    private static final String ERROR_DB_CONNECT = "0003";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext ビジネスコンポネントコンテキスト
     */
    public SystemNumGetBC(BusinessComponentContext componentContext) {

        super(componentContext);
    }


    /**
     * <p>[概 要] システム番号取得処理を実行します。</p>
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

        // システム番号取得処理実行パラメータ取得
        ISystemNumGetBO requestBO = (ISystemNumGetBO)context.get(REQUEST_BO_KEY);

        // システム番号取得処理結果取得
        ISystemNumRsltBO responseBO = (ISystemNumRsltBO)context.get(RESPONSE_BO_KEY);

        // システム番号取得要求電文
        SystemNumGetReqMsgBO req = new SystemNumGetReqMsgBO();
        req.setOpcSbtCd(((AbstractCsMessage)requestBO).getOpcSbtCd());
        req.setUserId(((AbstractCsMessage)requestBO).getUserId());
        req.setBillId(requestBO.getBillId());
        req.setSotiId(requestBO.getDivId());

        // リモートオブジェクトの取得
        ISystemNumGetRMI obj = (ISystemNumGetRMI)getRemoteObject(ISystemNumGetRMI.SYSTEM_NUM_GET_RMI);

        // システム番号取得結果電文
        SystemNumGetRsltMsgBO reply;

        try {

            // システム番号取得処理実行
            reply = (SystemNumGetRsltMsgBO)obj.getData(req);

            if (MHH.isDebug()) {
                MHH.debug("システム番号取得結果電文：" + reply.toString());
            }

            if (reply.isProcessResultError() || reply.getProcessResult().equals(ERROR_DB_CONNECT)) {
                // 処理結果が「異常」または「設備管理DB接続不可」の場合
                AbstractCsMessage responseMessage = (AbstractCsMessage)responseBO;
                responseMessage.setProcessResult(reply.getProcessResult());
                responseMessage.setDialogMessageId(reply.getDialogMessageId());
                responseMessage.setDialogMessage(reply.getDialogMessage());

                // 処理終了
                throw new EscapeBusinessComponentException();
            }

        } catch (RemoteException e) {
            // SOPHIAサーバとの接続異常の場合
            AbstractCsMessage responseMessage = (AbstractCsMessage)responseBO;
            responseMessage.setProcessResult(SystemNumGetRsltMsgBO.ERROR_DB_CONNECT);
            responseMessage.setDialogMessageId(SystemNumGetRsltMsgBO.MESSAGE_ID_CC01012);
            responseMessage.setDialogMessage(MessageHandlerUtil.getMessage
                                             (SystemNumGetRsltMsgBO.MESSAGE_ID_CC01012));

            // 処理終了
            throw new EscapeBusinessComponentException();
        }

        // 処理結果設定
        AbstractCsMessage responseMessage = (AbstractCsMessage)responseBO;
        responseMessage.setProcessResult(ProcessResultConstants.NORMAL);

        // システム番号情報設定
        SystemNumInfoBO[] systemNumInfoBO = new SystemNumInfoBO[reply.getSystemNumInfoCnt()];
        for (int i = 0; i < reply.getSystemNumInfoCnt(); i++) {
            systemNumInfoBO[i] = new SystemNumInfoBO();
            systemNumInfoBO[i].setDivId(reply.getSystemNumInfo()[i].getSotiId());
            systemNumInfoBO[i].setSystemNo(reply.getSystemNumInfo()[i].getSystemNo());
        }
        responseBO.setSystemNumInfoBO(systemNumInfoBO);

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
 * $Log: SystemNumGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */