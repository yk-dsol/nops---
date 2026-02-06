package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.monitorcomm;

import java.util.ArrayList;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.AbstractMonitorMediationBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 対監視サーバ電文送信開始処理クラスです。</p>
 * <p>[詳 細] 電文送信依頼処理により蓄積された電文を監視サーバに送信します。
 *            電文の送信は蓄積された順に実行されます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/01/26 CWK2-0018 SI3 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
public final class MsgSendStartBC extends AbstractMonitorMediationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MsgSendStartBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(MsgSendStartBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "電文送信開始処理";

    /**
     * 蓄積されている送信電文のキーです。
     */
    static final String MSG_REQ_KEY = MsgSendReqBC.MSG_REQ_KEY;


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MsgSendStartBC(BusinessComponentContext context) {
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

        // 電文リスト中の各電文送信依頼を格納します。
        MsgSendReqBO messageSendRequest = null;
        // 各電文の送信元IPアドレスを格納します。
        String senderIpAddress = null;
        // 送信する各電文を格納します。
        AbstractNodeMessage sendMessage = null;

        // 蓄積されている電文リストを取得します。
        ArrayList messageSendRequestList = (ArrayList)context.get(MSG_REQ_KEY);
        // 電文リストがセットされていない、もしくは空だった場合は処理をしません。
        if (messageSendRequestList == null || messageSendRequestList.isEmpty()) {
            MHH.debug("電文送信依頼がセットされていません。");
            return;
        }
        // 電文リスト中の電文を順番に送信します。
        for (int i = 0; i < messageSendRequestList.size(); i++) {
            messageSendRequest = (MsgSendReqBO)messageSendRequestList.get(i);
            senderIpAddress = messageSendRequest.getSenderIpAddress();
            sendMessage = messageSendRequest.getNodeMessage();
            if (sendMessage == null) {
                MHH.debug("電文がNULLのため、送信はされません。");
                continue;
            }

            // スーパークラスのメソッドを使用して送信します。例外は返ってきません。
            sendToMonitoringServer(senderIpAddress, sendMessage);

        }
        // 送信したので電文リストを空にします。
        messageSendRequestList.clear();
        context.put(MSG_REQ_KEY, messageSendRequestList);
    }

}

/*
 * $Log: MsgSendStartBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
