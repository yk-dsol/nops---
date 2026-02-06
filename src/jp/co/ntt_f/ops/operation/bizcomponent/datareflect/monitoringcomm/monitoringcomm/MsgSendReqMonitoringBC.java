package jp.co.ntt_f.ops.operation.bizcomponent.datareflect.monitoringcomm.monitoringcomm;

import java.util.ArrayList;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.message.eis.node.DataReflectRequestBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 対監視サーバ電文送信依頼処理クラスです。</p>
 * <p>[詳 細] 設備管理接続管理機能より送信依頼された電文を受け取って蓄積します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 野崎 啓史
 * @author 2006/05/31 広瀬 直之 CWK2-0110 FC 故障対応
 */
public final class MsgSendReqMonitoringBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MsgSendReqMonitoringBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(MsgSendReqMonitoringBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "電文送信依頼処理";

    /**
     * 送信依頼されている電文のキーです。
     */
    // CWK2-0110 FC 修正開始
    // static final String MSG_REQ_KEY = "MSG_SEND_MONITORING_MSG_KEY";
    public static final String MSG_REQ_KEY = "MSG_SEND_MONITORING_MSG_KEY";
    // CWK2-0110 FC 修正終了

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
    public MsgSendReqMonitoringBC(BusinessComponentContext context) {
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

        if (MHH.isDebug()) {
            MHH.debug("＿▲電文送信依頼処理開始▲＿");
            MHH.debug("■送信電文リスト取得");
        }

        // コンテキストから送信電文リストを取得します。
        msgSendReqList = (ArrayList)context.get(MSG_REQ_KEY);
        if (MHH.isDebug()) {
            MHH.debug("□送信電文リスト：" + msgSendReqList);
        }

        // 送信電文リストが存在しない場合は新しく作ります。
        if (msgSendReqList == null) {
            if (MHH.isDebug()) {
                MHH.debug("■送信電文リスト新規作成");
            }
            msgSendReqList = new ArrayList();
        }

        // 送信依頼された電文を取得します。
        if (MHH.isDebug()) {
            MHH.debug("■送信依頼電文取得");
        }
        AbstractNodeMessage receivedMessage
            = (AbstractNodeMessage)context.get(DataReflectRequestBO.MESSAGE_ID.toString());
        if (MHH.isDebug()) {
            MHH.debug("□送信依頼電文：" + receivedMessage);
        }
        // 電文がない(NULL)の場合は処理をしません。
        if (receivedMessage == null) {
            MHH.debug("◆電文がNULLのため、送信依頼はされません。");
            MHH.debug("□蓄積電文数：" + (msgSendReqList == null ? 0 : msgSendReqList.size()));
            MHH.debug("＿▼電文送信依頼処理終了▼＿");
            return;
        }

        // 送信電文リストに追加して、コンテキストにマッピングします。
        msgSendReqList.add(receivedMessage);
        context.put(MSG_REQ_KEY, msgSendReqList);

        if (MHH.isDebug()) {
            MHH.debug("□蓄積電文数：" + msgSendReqList.size());
            MHH.debug("□コンテキスト確認[ key:" + MSG_REQ_KEY + " value:" + context.get(MSG_REQ_KEY) + " ]");
            MHH.debug("＿▼電文送信依頼処理終了▼＿");
        }
    }
}

/*
 * $Log: MsgSendReqMonitoringBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
