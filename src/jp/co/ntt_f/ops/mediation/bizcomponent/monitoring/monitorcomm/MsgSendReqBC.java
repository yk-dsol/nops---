package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.monitorcomm;

import java.util.ArrayList;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.AbstractMureMessage;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.AbstractMonitorMediationBC;
import jp.co.ntt_f.ops.mediation.common.constants.SendMessageKeyConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 対監視サーバ電文送信依頼処理クラスです。</p>
 * <p>[詳 細] 通信サーバの関連機能より送信依頼された電文を受け取って
 *            蓄積します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
public final class MsgSendReqBC extends AbstractMonitorMediationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MsgSendReqBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(MsgSendReqBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "電文送信依頼処理";

    /**
     * 送信依頼されている電文のキーです。
     */
    static final String MSG_REQ_KEY = "MSG_REQ_KEY";

    /**
     * 電文送信依頼を蓄積するリストです。
     */
    private ArrayList messageSendRequestList = null;


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MsgSendReqBC(BusinessComponentContext context) {
        super(context);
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

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        // コンテキストから送信電文リストを取得します。
        messageSendRequestList = (ArrayList)context.get(MSG_REQ_KEY);
        // 送信電文リストが存在しない場合は新しく作ります。
        if (messageSendRequestList == null) {
            messageSendRequestList = new ArrayList();
        }

        // 送信依頼された電文を取得します。
        AbstractNodeMessage receivedMessage
            = (AbstractNodeMessage)context.get(SendMessageKeyConstants.SEND_MSG_KEY);
        // 電文がない(NULL)の場合は処理をしません。
        if (receivedMessage == null) {
            MHH.debug("電文がNULLのため、送信依頼はされません。");
            return;
        }
        // MURE電文から送信元IPアドレスを取得します。
        // IPアドレスが取得できないことはないはずです。
        AbstractMureMessage mureMessage
            = (AbstractMureMessage)context.get(IEisMessage.RECEIVED_MESSAGE_KEY);
        String ipAddress = mureMessage.getIpAddress();
        // 送信依頼電文BOに送信元IPアドレスと電文を格納します。
        MsgSendReqBO messageSendRequest = new MsgSendReqBO();
        messageSendRequest.setSenderIpAddress(ipAddress);
        messageSendRequest.setNodeMessage(receivedMessage);

        // 送信電文リストに追加して、コンテキストにマッピングします。
        messageSendRequestList.add(messageSendRequest);
        context.put(MSG_REQ_KEY, messageSendRequestList);
    }

}

/*
 * $Log: MsgSendReqBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
