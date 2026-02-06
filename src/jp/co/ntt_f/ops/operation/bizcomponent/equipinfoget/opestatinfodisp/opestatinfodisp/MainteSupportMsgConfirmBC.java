package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfodisp;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.rmi.AbstractRmiRequestMessage;
import jp.co.ntt_f.ops.base.message.rmi.AbstractRmiResponseMessage;
import jp.co.ntt_f.ops.base.message.rmi.IRmiMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.rmi.AbstractRmiCheckBusinessComponent;
import jp.co.ntt_f.ops.operation.rmi.equipinfoget.ReqStartOpeStatGet;
import jp.co.ntt_f.ops.operation.rmi.equipinfoget.ReqEndOpeStatGet;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 保守支援Ｗｅｂ電文確認処理ビジネスコンポネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 */
final class MainteSupportMsgConfirmBC extends AbstractRmiCheckBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MainteSupportMsgConfirmBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(MainteSupportMsgConfirmBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "保守支援Ｗｅｂ電文確認処理ビジネスコンポネント";


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MainteSupportMsgConfirmBC(BusinessComponentContext context) {

        super(context);
    }


    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 入力電文個チェックを行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        // RMI要求電文の取得
        AbstractRmiRequestMessage message = (AbstractRmiRequestMessage) context
                        .get(IRmiMessage.REQUEST_MESSAGE_KEY);

        if (message instanceof ReqStartOpeStatGet) {

            // 運転状態取得開始要求電文の場合
            ReqStartOpeStatGet req = (ReqStartOpeStatGet) message;
            String userId = req.getUserId();

            // 監視装置ＩＤチェック
            if ((req.getSotiId() == null)
                            || ((req.getSotiId().getBytes()).length != OpeStatGetLogUtil.LENGTH_SOTIID)) {

                writeErrorLogParam(FUNCTION_NAME, userId, new String[]
                    {OpeStatGetLogUtil.MSGVALUES_REQSTARTOPESTATGET,
                                    "sotiId = " + req.getSotiId()});
                // 応答電文がシステム異常発生を示すよう編集する
                AbstractRmiResponseMessage resMsg = (AbstractRmiResponseMessage) context
                                .get(IRmiMessage.RESPONSE_MESSAGE_KEY);
                resMsg.editAsFatalErrorMessage();
                throw new EscapeBusinessComponentException();
            }

            // 処理番号チェック
            if ((req.getShoriNo() == null)
                            || ((req.getShoriNo().getBytes()).length != OpeStatGetLogUtil.LENGTH_SHORINO)) {

                writeErrorLogParam(FUNCTION_NAME, userId, new String[]
                    {OpeStatGetLogUtil.MSGVALUES_REQSTARTOPESTATGET,
                                    "shoriNo = " + req.getShoriNo()});
                // 応答電文がシステム異常発生を示すよう編集する
                AbstractRmiResponseMessage resMsg = (AbstractRmiResponseMessage) context
                                .get(IRmiMessage.RESPONSE_MESSAGE_KEY);
                resMsg.editAsFatalErrorMessage();
                throw new EscapeBusinessComponentException();
            }

        } else if (message instanceof ReqEndOpeStatGet) {

            // 運転状態取得終了要求電文の場合
            ReqEndOpeStatGet req = (ReqEndOpeStatGet) message;
            String userId = req.getUserId();

            // 要求管理ＩＤチェック
            if ((req.getYoukyukId() == null)
                            || ((req.getYoukyukId().getBytes()).length != OpeStatGetLogUtil.LENGTH_YOUKYUKID)) {

                writeErrorLogParam(FUNCTION_NAME, userId, new String[]
                    {OpeStatGetLogUtil.MSGVALUES_REQENDOPESTATGET,
                                    "youkyukId = " + req.getYoukyukId()});
                // 応答電文がシステム異常発生を示すよう編集する
                AbstractRmiResponseMessage resMsg = (AbstractRmiResponseMessage) context
                                .get(IRmiMessage.RESPONSE_MESSAGE_KEY);
                resMsg.editAsFatalErrorMessage();
                throw new EscapeBusinessComponentException();
            }

            // 運転状態グループＩＤチェック
            if ((req.getUntngId() == null)
                            || ((req.getUntngId().getBytes()).length != OpeStatGetLogUtil.LENGTH_UNTNGID)) {

                writeErrorLogParam(FUNCTION_NAME, userId, new String[]
                    {OpeStatGetLogUtil.MSGVALUES_REQENDOPESTATGET,
                                    "untngId = " + req.getUntngId()});
                // 応答電文がシステム異常発生を示すよう編集する
                AbstractRmiResponseMessage resMsg = (AbstractRmiResponseMessage) context
                                .get(IRmiMessage.RESPONSE_MESSAGE_KEY);
                resMsg.editAsFatalErrorMessage();
                throw new EscapeBusinessComponentException();
            }

        } else {

            String userId = message.getUserId();
            OpeStatGetLogUtil.writeErrorLog(FUNCTION_NAME, userId,
                            OpeStatGetLogUtil.MESSAGE_ERROR);
            throw new EscapeBusinessComponentException();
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
 * $Log: MainteSupportMsgConfirmBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
