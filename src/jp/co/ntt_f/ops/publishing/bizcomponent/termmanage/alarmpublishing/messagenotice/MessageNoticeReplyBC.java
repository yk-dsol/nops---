package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.messagenotice;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
//CWK2-0089SI3 修正開始
//import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
//CWK2-0089SI3 修正終了
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingCommunicationBC;
import jp.co.ntt_f.ops.message.eis.node.MessageNoticeEisBO;
import jp.co.ntt_f.ops.message.cs.common.MessageNoticeCsBO;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingFunctionIdConstants;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingFunctionNameConstants;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalBO;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;

/**
 * <p>[概 要] 配信SVメッセージ通知機能のコンポーネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/02/15 CWK2-0089SI3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 笹本 雅也
 * @author 2006/2/15 大藪 有理 CWK2-0089SI3 リソース改善
 * @see AbstractPublishingCommunicationBC
 */
public final class MessageNoticeReplyBC extends AbstractPublishingCommunicationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MessageNoticeReplyBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(MessageNoticeReplyBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "配信SVメッセージ通知処理";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MessageNoticeReplyBC() {
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public MessageNoticeReplyBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] 配信SVメッセージ通知処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("Start " + this.getClass().getName());
        }

        // コネクションの取得
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // 通知メッセージを取得
        MessageNoticeEisBO recvMsg = (MessageNoticeEisBO)context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        List result = null;

        // 検索パラメータを設定
        TerminalBO param = new TerminalBO();
        param.setTermSbt(UserDivCdConstants.REGULATION_TERMINAL_USER);

        SelectDistingTermDAO selectCtrlTerm = new SelectDistingTermDAO();

        try {
            // 統制端末の接続有無をチェック
            result = (ArrayList)selectCtrlTerm.select(conn, param);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (result.size() == 0) {
            if (MHH.isDebug()) {
                MHH.debug("統制端末は接続されていません。");
            }
            return;
        }

        // 通知メッセージを設定
        List messageText = new ArrayList();
        for (int i = 0; i < result.size(); i++) {
            for (int s = 0; s < recvMsg.getNodeAddItemList().size(); s++) {
                messageText.add(recvMsg.getNodeAddItemList().get(s).toString());
            }

            MessageNoticeCsBO message = new MessageNoticeCsBO();
            message.setOpcSbtCd(Integer.parseInt(recvMsg.getOpcSbtCd().toString()));
            message.setSenderFunctionId(PublishingFunctionIdConstants.MESSAGE_NOTICE);
            message.setSenderFunctionName(PublishingFunctionNameConstants.MESSAGE_NOTICE);
            message.setSenderIpAddress((recvMsg.getSenderIpAddress()).toString());
            message.setDialogMessageId(recvMsg.getSendMesId().toString());
            message.setDialogMessage(MessageHandlerUtil.getMessage(recvMsg.
                    getSendMesId().toString(), messageText.toArray()));
            createAsynchroMessage((recvMsg.getClientId()).toString(), message);

            // 電文を送信
            try {
                sendSpecificTerminal(((TerminalBO)result.get(i)).getTermId(), message);
            // 他の統制措置者端末に送信するために送信に失敗しても何もしない。
            } catch (EscapeBusinessComponentException e) {
            }
        }
    }

    /**
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0089SI3対応により削除。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param messageId エラーメッセージID
     * @param e 例外
     * @param strList 置換文字列
     */
    //private void writeErrorLog(BusinessComponentContext context, String messageId, Throwable e, String[] strList) {

    //    ErrorLogHelper logHelper = new ErrorLogHelper();
    //    logHelper.setException(e);
    //    logHelper.setExecutorName(FUNCTION_NAME);
    //    logHelper.setMessageId(messageId);
    //    logHelper.setMessageValues(strList);
    //    logHelper.writeLog();
    //}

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
 * $Log: MessageNoticeReplyBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */