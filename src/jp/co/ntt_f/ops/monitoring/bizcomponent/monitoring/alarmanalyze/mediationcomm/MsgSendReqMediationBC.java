package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.mediationcomm;

import java.util.ArrayList;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.SendMessageKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.SendMessageRequestConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 対通信サーバ電文送信依頼処理クラスです。</p>
 * <p>[詳 細] 監視サーバの関連機能より送信依頼された電文を受け取って
 *            蓄積します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
public final class MsgSendReqMediationBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MsgSendReqMediationBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(MsgSendReqMediationBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "電文送信依頼処理";

    /**
     * 送信依頼されている電文のキーです。
     */
    static final String MSG_REQ_KEY = SendMessageRequestConstants.MEDIATION_MSG_REQ_KEY;

    /**
     * 電文送信依頼を蓄積するリストです。
     */
    private ArrayList msgSendReqList = null;


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MsgSendReqMediationBC(BusinessComponentContext context) {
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
        msgSendReqList = (ArrayList)context.get(MSG_REQ_KEY);
        // 送信電文リストが存在しない場合は新しく作ります。
        if (msgSendReqList == null) {
            msgSendReqList = new ArrayList();
        }

        // 送信依頼された電文を取得します。電文内容のチェックは呼び出し元でしているため、ここではしません。
        AbstractNodeMessage receivedMessage
            = (AbstractNodeMessage)context.get(SendMessageKeyConstants.MEDIATION_SEND_MSG_KEY);
        // 電文がない(NULL)の場合は処理をしません。
        if (receivedMessage == null) {
            MHH.debug("電文がNULLのため、送信依頼はされません。");
            return;
        }

        // 送信電文リストに追加して、コンテキストにマッピングします。
        msgSendReqList.add(receivedMessage);
        context.put(MSG_REQ_KEY, msgSendReqList);
    }

}

/*
 * $Log: MsgSendReqMediationBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
