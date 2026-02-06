package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfodisp;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.OpeStatInfoGetEndReplyCSMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.OpeStatInfoGetEndReqCSMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfodispoutsdconnect.OpeStatInfoGetEndReplyMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfodispoutsdconnect.OpeStatInfoGetEndReqMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfodispoutsdconnect.OpeStatInfoGetEndReqBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 運転状態情報取得終了処理ビジネスコンポネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 */
public class OpeStatInfoGetEndBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatInfoGetEndBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(OpeStatInfoGetEndBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "運転状態情報取得終了処理ビジネスコンポネント";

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
    public OpeStatInfoGetEndBC(BusinessComponentContext componentContext) {

        super(componentContext);
    }


    /**
     * <p>[概 要] 運転状態情報取得終了処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException,
                    EscapeBusinessComponentException {


        MHH.debug("運転状態情報取得終了処理ビジネスコンポネント開始");

        try {
            // 運転状態情報取得終了要求CS間電文取得
            OpeStatInfoGetEndReqCSMsgBO requestBO = (OpeStatInfoGetEndReqCSMsgBO) context
                            .get(ICsMessage.REQUEST_MESSAGE_KEY);

            // 運転状態情報取得終了応答CS間電文取得
            OpeStatInfoGetEndReplyCSMsgBO responseBO = (OpeStatInfoGetEndReplyCSMsgBO) context
                            .get(ICsMessage.RESPONSE_MESSAGE_KEY);

            // 運転状態情報取得終了要求電文を生成
            OpeStatInfoGetEndReqMsgBO opeStatInfoGetEndReqMsgBO
                            = new OpeStatInfoGetEndReqMsgBO(requestBO);
            // 送信元機能ID
            opeStatInfoGetEndReqMsgBO.setSenderFunctionId(FUNCTION_ID);
            // 送信元機能名
            opeStatInfoGetEndReqMsgBO.setSenderFunctionName(FUNCTION_NAME);
            // 運転状態グループＩＤ
            opeStatInfoGetEndReqMsgBO.setUntngId(requestBO.getUntngId());
            // 要求管理ＩＤ
            opeStatInfoGetEndReqMsgBO.setYoukyukId(requestBO.getYoukyukId());

            if (MHH.isDebug()) {
                MHH.debug("運転状態情報取得終了要求電文[" + opeStatInfoGetEndReqMsgBO + "]");
            }

            // 要求電文をコンポーネントコンテキストに格納
            context.put(OpeStatInfoGetEndReqMsgBO.PARAM_KEY, opeStatInfoGetEndReqMsgBO);

            // 運転状態情報取得終了要求処理(運転状態情報表示(外部接続)機能)ビジネスコンポネント
            OpeStatInfoGetEndReqBC bc = new OpeStatInfoGetEndReqBC(context);
            bc.action();

            // 運転状態情報取得終了応答CS間電文を設定
            responseBO = getOpeStatInfoGetEndReplyCSMsg(context);

            // 応答電文をコンポーネントコンテキストに格納
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, responseBO);

        } catch (BusinessComponentException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (EscapeBusinessComponentException e) {
            // 運転状態情報取得終了応答CS間電文を設定
            OpeStatInfoGetEndReplyCSMsgBO responseBO = getOpeStatInfoGetEndReplyCSMsg(context);

            // 応答電文をコンポーネントコンテキストに格納
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, responseBO);

            throw e;
        }

        MHH.debug("運転状態情報取得終了処理ビジネスコンポネント終了");

    }


    /**
     * <p>[概 要] 運転状態情報取得終了応答CS間電文を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @return 運転状態情報取得終了応答CS間電文
     */
    private OpeStatInfoGetEndReplyCSMsgBO getOpeStatInfoGetEndReplyCSMsg(
                    BusinessComponentContext context) {

        // 運転状態情報取得終了応答電文取得
        OpeStatInfoGetEndReplyMsgBO opeStatInfoGetEndReplyMsgBO = (OpeStatInfoGetEndReplyMsgBO) context
                        .get(OpeStatInfoGetEndReplyMsgBO.PARAM_KEY);

        if (MHH.isDebug()) {
            MHH.debug("運転状態情報取得終了応答電文取得[" + opeStatInfoGetEndReplyMsgBO + "]");
        }

        // 運転状態情報取得終了応答CS間電文取得
        OpeStatInfoGetEndReplyCSMsgBO responseBO = (OpeStatInfoGetEndReplyCSMsgBO) context
                        .get(ICsMessage.RESPONSE_MESSAGE_KEY);

        // 運転状態情報取得終了応答CS間電文を設定
        // (共通部)処理結果
        responseBO.setProcessResult(opeStatInfoGetEndReplyMsgBO.getProcessResult());
        // (共通部)メッセージＩＤ
        responseBO.setDialogMessageId(opeStatInfoGetEndReplyMsgBO.getDialogMessageId());
        // (共通部)メッセージ
        responseBO.setDialogMessage(opeStatInfoGetEndReplyMsgBO.getDialogMessage());
        // 送信元機能ID
        responseBO.setSenderFunctionId(FUNCTION_ID);
        // 送信元機能名
        responseBO.setSenderFunctionName(FUNCTION_NAME);

        // 処理結果
        responseBO.setShoriKekka(opeStatInfoGetEndReplyMsgBO.getShoriKekka());

        return responseBO;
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
 * $Log: OpeStatInfoGetEndBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */