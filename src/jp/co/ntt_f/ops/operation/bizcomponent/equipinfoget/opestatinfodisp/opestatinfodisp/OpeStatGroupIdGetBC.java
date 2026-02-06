package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfodisp;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.OpeStatGroupIdGetReqCSMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.OpeStatGroupIdGetReplyCSMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfodispoutsdconnect.OpeStatGroupIdGetReqMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfodispoutsdconnect.OpeStatGroupIdGetReplyMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfodispoutsdconnect.OpeStatGroupIdGetReqBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 運転状態グループＩＤ取得処理ビジネスコンポネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/10 伊藤 正顕 CWK2-0009 SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 * @author 2006/04/10 伊藤 正顕 CWK2-0009 SP 故障対応
 */
public class OpeStatGroupIdGetBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatGroupIdGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(OpeStatGroupIdGetBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "運転状態グループＩＤ取得処理ビジネスコンポネント";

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
    public OpeStatGroupIdGetBC(BusinessComponentContext componentContext) {

        super(componentContext);
    }


    /**
     * <p>[概 要] 運転状態グループＩＤ取得処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException,
                    EscapeBusinessComponentException {

        MHH.debug("運転状態グループＩＤ取得処理ビジネスコンポネント開始");

        try {
            // 運転状態グループＩＤ取得要求CS間電文取得
            OpeStatGroupIdGetReqCSMsgBO requestBO = (OpeStatGroupIdGetReqCSMsgBO) context
                            .get(ICsMessage.REQUEST_MESSAGE_KEY);

            // 運転状態グループＩＤ取得応答CS間電文取得
            OpeStatGroupIdGetReplyCSMsgBO responseBO = (OpeStatGroupIdGetReplyCSMsgBO) context
                            .get(ICsMessage.RESPONSE_MESSAGE_KEY);


            // 運転状態グループＩＤ取得要求電文を生成
            OpeStatGroupIdGetReqMsgBO opeStatGroupIdGetReqMsgBO
                                            = new OpeStatGroupIdGetReqMsgBO(requestBO);
            // 送信元機能ID
            opeStatGroupIdGetReqMsgBO.setSenderFunctionId(FUNCTION_ID);
            // 送信元機能名
            opeStatGroupIdGetReqMsgBO.setSenderFunctionName(FUNCTION_NAME);
            // 画面ＩＤ
            opeStatGroupIdGetReqMsgBO.setGamenId(requestBO.getGamenId());
            // 保守Ｗｅｂ識別フラグ
            opeStatGroupIdGetReqMsgBO.setHwebFlg(requestBO.getHwebFlg());
            // 処理番号
            opeStatGroupIdGetReqMsgBO.setShoriNo(requestBO.getShoriNo());
            // 監視装置ＩＤ
            opeStatGroupIdGetReqMsgBO.setSotiId(requestBO.getSotiId());
            //CWK2-0009SP 追加開始
            // 上限値チェック要否フラグ
            opeStatGroupIdGetReqMsgBO.setLimitCheckFlg(requestBO.isLimitCheckFlg());
            //CWK2-0009SP 追加終了

            if (MHH.isDebug()) {
                MHH.debug("運転状態グループＩＤ取得要求電文 ["
                        + opeStatGroupIdGetReqMsgBO.toString() + "]");
            }

            // 要求電文をコンポーネントコンテキストに格納
            context.put(OpeStatGroupIdGetReqMsgBO.PARAM_KEY, opeStatGroupIdGetReqMsgBO);

            // 運転状態グループＩＤ取得処理(運転状態情報表示(外部接続)機能)ビジネスコンポネント
            OpeStatGroupIdGetReqBC bc = new OpeStatGroupIdGetReqBC(context);
            bc.action();


            // 運転状態グループＩＤ取得応答CS間電文を設定
            responseBO = getOpeStatGroupIdGetReplyCSMsg(context);

            // 応答電文をコンポーネントコンテキストに格納
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, responseBO);

        } catch (BusinessComponentException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (EscapeBusinessComponentException e) {
            // 運転状態グループＩＤ取得応答CS間電文を設定
            OpeStatGroupIdGetReplyCSMsgBO responseBO = getOpeStatGroupIdGetReplyCSMsg(context);

            // 応答電文をコンポーネントコンテキストに格納
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, responseBO);

            throw e;
        }

        MHH.debug("運転状態グループＩＤ取得処理ビジネスコンポネント終了");

    }


    /**
     * <p>[概 要] 運転状態グループＩＤ取得応答CS間電文を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @return 運転状態グループＩＤ取得応答CS間電文
     */
    private OpeStatGroupIdGetReplyCSMsgBO getOpeStatGroupIdGetReplyCSMsg(
                    BusinessComponentContext context) {

        // 運転状態グループＩＤ取得応答電文取得
        OpeStatGroupIdGetReplyMsgBO opeStatGroupIdGetReplyMsgBO = (OpeStatGroupIdGetReplyMsgBO) context
                        .get(OpeStatGroupIdGetReplyMsgBO.PARAM_KEY);

        if (MHH.isDebug()) {
            MHH.debug("運転状態グループＩＤ取得応答電文 ["
                    + opeStatGroupIdGetReplyMsgBO.toString() + "]");
        }

        // 運転状態グループＩＤ取得応答CS間電文取得
        OpeStatGroupIdGetReplyCSMsgBO responseBO = (OpeStatGroupIdGetReplyCSMsgBO) context
                        .get(ICsMessage.RESPONSE_MESSAGE_KEY);

        // 運転状態グループＩＤ取得応答CS間電文を設定
        // (共通部)処理結果
        responseBO.setProcessResult(opeStatGroupIdGetReplyMsgBO.getProcessResult());
        // (共通部)メッセージＩＤ
        responseBO.setDialogMessageId(opeStatGroupIdGetReplyMsgBO.getDialogMessageId());
        // (共通部)メッセージ
        responseBO.setDialogMessage(opeStatGroupIdGetReplyMsgBO.getDialogMessage());
        // 送信元機能ID
        responseBO.setSenderFunctionId(FUNCTION_ID);
        // 送信元機能名
        responseBO.setSenderFunctionName(FUNCTION_NAME);

        // 処理結果
        responseBO.setShoriKekka(opeStatGroupIdGetReplyMsgBO.getShoriKekka());
        // 運転状態グループＩＤ
        responseBO.setUntngId(opeStatGroupIdGetReplyMsgBO.getUntngId());
        // 要求管理ＩＤ
        responseBO.setYoukyukId(opeStatGroupIdGetReplyMsgBO.getYoukyukId());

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
 * $Log: OpeStatGroupIdGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */