package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.messagenotice;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.base.message.eis.items.common.OpcSbtCd;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingCommunicationBC;
import jp.co.ntt_f.ops.message.eis.node.MessageNoticeEisBO;
import jp.co.ntt_f.ops.message.eis.node.items.ReplacementCharacter;
import jp.co.ntt_f.ops.message.eis.node.items.SendMsgId;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingFunctionIdConstants;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingFunctionNameConstants;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.publishing.common.services.station.AlarmPublisherManager;

/**
 * <p>[概 要] 配信SVメッセージ通知要求処理のコンポーネントクラスです。</p>
 * <p>[詳 細] 初動時に配信サーバにマルチキャストし、
 *            受信後対象端末を検索、メッセージを送信します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2017/06/09 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.4 $</p>
 * @author 笹本 雅也
 * @author 2017/06/09 陳 ろ III-V1-5-1 変更。
 * @see AbstractPublishingCommunicationBC
 */
public final class MessageNoticeRequestBC extends AbstractPublishingCommunicationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MessageNoticeRequestBC.java,v 1.4 2017/06/27 08:17:30 chin Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(MessageNoticeRequestBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "配信SVメッセージ通知要求処理";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MessageNoticeRequestBC() {
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public MessageNoticeRequestBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] 配信SVメッセージ通知要求処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/09 III-V1-5-1 変更。</p>
     * @param  context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("Start " + this.getClass().getName());
        }

        // 通知メッセージを取得
        MessageNoticeBO messageInfo = (MessageNoticeBO)context.get(MessageNoticeBO.NOTICE_MESSAGE_KEY);

        // 通知メッセージをEIS電文に設定
        MessageNoticeEisBO message = new MessageNoticeEisBO();

        message.setSendMesId(new SendMsgId(messageInfo.getNoticeMessageId()));
        String[] messageValues = messageInfo.getNoticeMessageValues();
        for (int i = 0; i < messageValues.length; i++) {
            message.setNodeAddItemList(new ReplacementCharacter(messageValues[i]));
        }

        // 共通ヘッダ項目を設定
        createPublishingEisMessage(message);
        // III-V1-5-1 追加開始
        // IPアドレスで東西OPC識別CDを取得する
        Integer opcSbtCd = (Integer)context.get(OPC_SBT_CD_KEY);
        if(opcSbtCd == null) {
            // 通知メッセージ置換文字列から端末のIPアドレスを取得する
            String ipAddress = messageValues[1];
            AlarmPublisherManager publishManager = AlarmPublisherManager.getInstance();
            opcSbtCd = new Integer(publishManager.getOpcSbtCd(ipAddress));
        }
        message.setOpcSbtCd(new OpcSbtCd(opcSbtCd.intValue()));
        // III-V1-5-1 追加終了
        message.setSenderFunctionId(new SenderFunctionId(PublishingFunctionIdConstants.MESSAGE_NOTICE));
        message.setSenderFunctionName(new SenderFunctionName(PublishingFunctionNameConstants.MESSAGE_NOTICE));

        // EIS電文をブロードキャスト
        try {
            eisBroadcast(context, message);
        } catch (EscapeBusinessComponentException e) {
            // 通信エラーの際は何もしない
        }

        if (MHH.isDebug()) {
            MHH.debug("End " + this.getClass().getName());
        }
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
 * $Log: MessageNoticeRequestBC.java,v $
 * Revision 1.4  2017/06/27 08:17:30  chin
 * III-V1-5-1 変更 CDレビュー反映（コンテキストから東西OPCを取得する処理と判定を追加）
 *
 */