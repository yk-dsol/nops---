package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfodisp;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.OpeStatInfoGetStartReqCSMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.OpeStatInfoGetStartReplyCSMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfodispoutsdconnect.OpeStatInfoGetStartReqMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfodispoutsdconnect.OpeStatInfoGetStartReplyMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfodispoutsdconnect.OpeStatInfoGetStartReqBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 運転状態情報取得開始処理ビジネスコンポネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 */
public class OpeStatInfoGetStartBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatInfoGetStartBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(OpeStatInfoGetStartBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "運転状態情報取得開始処理ビジネスコンポネント";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "C0902";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext ビジネスコンポネントコンテキスト
     */
    public OpeStatInfoGetStartBC(BusinessComponentContext componentContext) {

        super(componentContext);
    }


    /**
     * <p>[概 要] 運転状態情報取得開始処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException,
                    EscapeBusinessComponentException {

        try {
            MHH.debug("運転状態情報取得開始処理ビジネスコンポネント開始");

            // 運転状態情報取得開始要求CS間電文取得
            OpeStatInfoGetStartReqCSMsgBO requestBO = (OpeStatInfoGetStartReqCSMsgBO) context
                            .get(ICsMessage.REQUEST_MESSAGE_KEY);

            // 運転状態情報取得開始応答CS間電文取得
            OpeStatInfoGetStartReplyCSMsgBO responseBO = (OpeStatInfoGetStartReplyCSMsgBO) context
                            .get(ICsMessage.RESPONSE_MESSAGE_KEY);


            // 運転状態情報取得開始要求電文を生成
            OpeStatInfoGetStartReqMsgBO opeStatInfoGetStartReqMsgBO
                                = new OpeStatInfoGetStartReqMsgBO(requestBO);

            // 送信元機能ID
            opeStatInfoGetStartReqMsgBO.setSenderFunctionId(FUNCTION_ID);
            // 送信元機能名
            opeStatInfoGetStartReqMsgBO.setSenderFunctionName(FUNCTION_NAME);
            // 運転状態グループＩＤ
            opeStatInfoGetStartReqMsgBO.setUntngId(requestBO.getUntngId());
            // 監視装置ＩＤ
            opeStatInfoGetStartReqMsgBO.setSotiId(requestBO.getSotiId());

            // 要求電文をコンポーネントコンテキストに格納
            context.put(OpeStatInfoGetStartReqMsgBO.PARAM_KEY, opeStatInfoGetStartReqMsgBO);

            // 運転状態情報取得開始要求処理(運転状態情報表示(外部接続)機能)ビジネスコンポネント
            OpeStatInfoGetStartReqBC bc = new OpeStatInfoGetStartReqBC(context);
            bc.action();

            // 処理結果(正常)を設定
            responseBO.setProcessResult(ProcessResultConstants.NORMAL);
            responseBO.setSenderFunctionId(FUNCTION_ID);
            responseBO.setSenderFunctionName(FUNCTION_NAME);

            // 結果電文をコンポーネントコンテキストに格納
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, responseBO);

        } catch (BusinessComponentException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (EscapeBusinessComponentException e) {
            // 運転状態情報取得開始応答CS間電文取得
            OpeStatInfoGetStartReplyCSMsgBO responseBO = (OpeStatInfoGetStartReplyCSMsgBO) context
                            .get(ICsMessage.RESPONSE_MESSAGE_KEY);

            if (responseBO.getProcessResult() == null) {

                // 運転状態情報取得開始応答電文取得
                OpeStatInfoGetStartReplyMsgBO opeStatInfoGetStartReplyMsgBO = (OpeStatInfoGetStartReplyMsgBO) context
                                .get(OpeStatInfoGetStartReqMsgBO.PARAM_KEY);

                // 運転状態情報取得開始応答CS間電文へ格納
                responseBO.setDialogMessageId(opeStatInfoGetStartReplyMsgBO.getDialogMessageId());
                responseBO.setDialogMessage(opeStatInfoGetStartReplyMsgBO.getDialogMessage());
                responseBO.setProcessResult(opeStatInfoGetStartReplyMsgBO.getProcessResult());
                responseBO.setSenderFunctionId(FUNCTION_ID);
                responseBO.setSenderFunctionName(FUNCTION_NAME);

                // 応答電文をコンポーネントコンテキストに格納
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, responseBO);
            }

            throw e;
        }

        MHH.debug("運転状態情報取得開始処理ビジネスコンポネント終了");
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
 * $Log: OpeStatInfoGetStartBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */