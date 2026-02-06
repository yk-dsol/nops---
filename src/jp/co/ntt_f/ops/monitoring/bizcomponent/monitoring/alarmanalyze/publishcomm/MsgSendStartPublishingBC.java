package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.publishcomm;

import java.util.ArrayList;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.SendMessageRequestConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 対配信サーバ電文送信開始処理クラスです。</p>
 * <p>[詳 細] 電文送信依頼処理により蓄積された電文を配信サーバに送信します。
 *            電文の送信は蓄積された順に実行されます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
public final class MsgSendStartPublishingBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MsgSendStartPublishingBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(MsgSendStartPublishingBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "電文送信開始処理";

    /**
     * 蓄積されている送信電文のキーです。
     */
    static final String MSG_REQ_KEY = SendMessageRequestConstants.PUBLISHING_MSG_REQ_KEY;


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MsgSendStartPublishingBC(BusinessComponentContext context) {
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

        // 送信する各電文を格納します。
        AbstractCsMessage sendMessage = null;

        // 蓄積されている電文リストを取得します。
        ArrayList msgSendReqList = (ArrayList)context.get(MSG_REQ_KEY);
        // 電文リストがセットされていない、もしくは空だった場合は処理をしません。
        if (msgSendReqList == null || msgSendReqList.isEmpty()) {
            MHH.debug("電文送信依頼がセットされていません。");
            return;
        }

        // 電文リスト中の電文を順番に送信します。
        for (int i = 0; i < msgSendReqList.size(); i++) {
            // 電文リストから電文を取り出します。
            sendMessage = (AbstractCsMessage)msgSendReqList.get(i);
            if (sendMessage == null) {
                MHH.debug("電文がNULLのため、送信はされません。");
                continue;
            }
            // スーパークラスのメソッドを使用して送信します。例外は返ってきません。
            sendToPublishingServer(sendMessage);
        }
        // 送信したので電文リストを空にします。
        msgSendReqList.clear();
        context.put(MSG_REQ_KEY, msgSendReqList);
    }

}

/*
 * $Log: MsgSendStartPublishingBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
