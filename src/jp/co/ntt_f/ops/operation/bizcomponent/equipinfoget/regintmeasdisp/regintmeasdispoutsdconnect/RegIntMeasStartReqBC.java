package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdispoutsdconnect;

import java.util.ArrayList;

import javax.jms.JMSException;
import javax.naming.NamingException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.JmsConnectionFactoryConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.operation.mdb.equipinfoget.regintmeasreq.regintmeasreq.RegIntMeasStartReqBO;
import jp.co.ntt_f.ops.operation.mdb.equipinfoget.regintmeasreq.regintmeasreq.RegIntMeasStartReqGroup;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 定間隔計測開始要求処理コンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福島 徹
 */
public final class RegIntMeasStartReqBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasStartReqBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "定間隔計測開始要求処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(RegIntMeasStartReqBC.class);


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public RegIntMeasStartReqBC(BusinessComponentContext context) {

        super(context);
    }


    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 開始ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        AbstractCsMessage req = (AbstractCsMessage) context
                        .get(RegIntMeasDispStartReqMsgBO.PARAM_KEY);

        // サーバ実行ログ（要求）
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setMessageId(RegIntMeasDispOutsdConnectConstants.INFO_START);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();

    }

    /**
     * <p>[概 要] 定間隔計測開始要求処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        // クライアント要求電文の取得
        AbstractCsMessage req = (AbstractCsMessage) context
                        .get(RegIntMeasDispStartReqMsgBO.PARAM_KEY);

        // 定間隔計測表示開始要求電文の取得
        RegIntMeasDispStartReqMsgBO msgBO = (RegIntMeasDispStartReqMsgBO)context.get(
                        RegIntMeasDispStartReqMsgBO.PARAM_KEY);

        // 定間隔計測開始要求電文編集
        RegIntMeasStartReqBO reqBO = new RegIntMeasStartReqBO(req);
        RegIntMeasDispOutsdConnectUtil.setInformation(reqBO, this);

        reqBO.setBillId(msgBO.getBillId());
        RegIntMeasDispStartReqMsgGroup[] msgGroup = msgBO.getGroupList();
        ArrayList groupList = new ArrayList();

        for (int count = 0; count < msgBO.getGroupNum(); count++) {
            // 対象情報転送装置数分繰返す
            RegIntMeasStartReqGroup reqGroup = new RegIntMeasStartReqGroup();
            reqGroup.setStatKind(msgGroup[count].getStatKind());
            reqGroup.setTeikanKid(msgGroup[count].getTeikanKid());
            reqGroup.setXferId(msgGroup[count].getXferId());
            reqGroup.setSotiId(msgGroup[count].getSotiId());
            groupList.add(reqGroup);
        }
        reqBO.setGroupList((RegIntMeasStartReqGroup[])groupList.toArray(
                        new RegIntMeasStartReqGroup[groupList.size()]));

        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("定間隔計測開始要求電文[ " + reqBO.toString() + " ]");
        }

        try {
            // 定間隔計測開始要求受付処理にメッセージを送信
            sendJmsQueueMessage(JmsConnectionFactoryConstants.JMS_CONNECTION_FACTORY,
                                                    RegIntMeasStartReqBO.QUEUE, reqBO);
        } catch (NamingException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (JMSException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        // 定間隔計測表示開始応答電文を設定
        RegIntMeasDispStartReplyMsgBO replyMsgBO = new RegIntMeasDispStartReplyMsgBO(req);
        // 処理結果に「正常」を設定
        replyMsgBO.setProcessResult(ProcessResultConstants.NORMAL);

        RegIntMeasDispOutsdConnectUtil.setInformation(replyMsgBO, this);

        // コンポーネントコンテキストへ定間隔計開始応答電文を設定
        context.put(RegIntMeasDispStartReplyMsgBO.PARAM_KEY, replyMsgBO);

    }


    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        AbstractCsMessage req = (AbstractCsMessage) context
                        .get(RegIntMeasDispStartReqMsgBO.PARAM_KEY);

        // サーバ実行ログ（結果）
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setMessageId(RegIntMeasDispOutsdConnectConstants.INFO_END);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();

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
 * $Log: RegIntMeasStartReqBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
