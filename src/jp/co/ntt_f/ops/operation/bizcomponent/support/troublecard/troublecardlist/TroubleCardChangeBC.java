package jp.co.ntt_f.ops.operation.bizcomponent.support.troublecard.troublecardlist;

import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.message.sophia.AbstractSophiaResponseMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComTroubleCardCancelBC;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComTroubleCardCancelBO;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComTroubleCardEntryBC;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComTroubleCardEntryReqBO;
// CWK2-0154 PT2 追加行
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComTroubleCardEntryResBO;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.support.troublecard.troublecardlist.TroubleCardChangeBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 故障カード情報変更ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/15 CWK2-0154 PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩 初版
 * @author 2006/06/15 武正 貴嗣 CWK2-0154 PT2 処理結果の設定修正
 */
public class TroubleCardChangeBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TroubleCardChangeBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "故障カード情報変更ビジネスコンポーネント";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(TroubleCardChangeBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     */
    public TroubleCardChangeBC(BusinessComponentContext componentContext) {
            super(componentContext);
    }

    /**
     * <p>[概 要] ビジネスロジックを実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContext リクエストオブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    protected void doMain(BusinessComponentContext newContext)
            throws BusinessComponentException, EscapeBusinessComponentException {

        // CS間メッセージ
        TroubleCardChangeBO csMessage = (TroubleCardChangeBO)newContext.get(ICsMessage.REQUEST_MESSAGE_KEY);

        // 処理区分の判定
        if (csMessage.getProcessDiv() == TroubleCardChangeBO.ENTRY) {

            // 登録対象レコード保持リストを取得
            List reqList = csMessage.getResult();
            for (int i = 0; i < reqList.size(); i++) {
                // 登録の場合
                SComTroubleCardEntryBC bc = new SComTroubleCardEntryBC(newContext);
                SComTroubleCardEntryReqBO bo = new SComTroubleCardEntryReqBO(csMessage);
                Map record = (Map)reqList.get(i);

                bo.setTaiouId(csMessage.getTaiouId());
                bo.setSophiaCardNo((String)record.get(TroubleCardChangeBO.SOPHIA_CARD_NO_KEY));
                bo.setCardNo((String)record.get(TroubleCardChangeBO.CARD_NO_KEY));
                newContext.put(ICsMessage.REQUEST_MESSAGE_KEY, bo);
                bc.action();
                // CWK2-0154 PT2 追加開始
                // 処理結果を設定します。
                SComTroubleCardEntryResBO entryRes =
                    (SComTroubleCardEntryResBO) newContext.get(ICsMessage.RESPONSE_MESSAGE_KEY);
                csMessage.setProcessResult(entryRes.getProcessResult());
                csMessage.setDialogMessage(entryRes.getDialogMessage());
                csMessage.setDialogMessageId(entryRes.getDialogMessageId());
                // CWK2-0154 PT2 追加終了
            }
        } else {
            // 削除の場合
            SComTroubleCardCancelBC bc = new SComTroubleCardCancelBC(newContext);
            SComTroubleCardCancelBO bo = new SComTroubleCardCancelBO(csMessage);
            bo.setTaiouId(csMessage.getTaiouId());
            bo.setRecordList(csMessage.getResult());
            newContext.put(ICsMessage.REQUEST_MESSAGE_KEY, bo);
            bc.action();
            // CWK2-0154 PT2 追加開始
            // 処理結果を設定します。
            SComTroubleCardCancelBO cancelRes =
                (SComTroubleCardCancelBO) newContext.get(ICsMessage.RESPONSE_MESSAGE_KEY);
            csMessage.setProcessResult(cancelRes.getProcessResult());
            csMessage.setDialogMessage(cancelRes.getDialogMessage());
            csMessage.setDialogMessageId(cancelRes.getDialogMessageId());
            // CWK2-0154 PT2 追加終了
        }

        // CWK2-0154 PT2 削除開始
//        // 正常終了
//        csMessage.setProcessResult(ProcessResultConstants.NORMAL);
        // CWK2-0154 PT2 削除終了
        // レスポンスをコンテキストに登録
        newContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, csMessage);
    }

    /**
     * <p>[概 要] SOPHIA側処理の結果のエラーチェックを行います。</p>
     * <p>[詳 細] SOPHIA側のエラーを判定し、CS間メッセージに処理結果を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param csMessage CS間メッセージ
     * @param sophiaResponse SOPHIA応答メッセージ
     * @return CS間レスポンス
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    private AbstractCsMessage checkSophiaResponse(AbstractCsMessage csMessage,
                                                   AbstractSophiaResponseMessage sophiaResponse)
            throws EscapeBusinessComponentException {

        // SOPHIA側の結果のエラーチェック
        if (sophiaResponse.getDialogMessageId() == null &&  sophiaResponse.getDialogMessage() == null) {
            // エラーメッセージが設定されていなければ、リモート側は正常終了
            csMessage.setProcessResult(ProcessResultConstants.NORMAL);

        } else {
            //エラー電文
            csMessage.setDialogMessageId(sophiaResponse.getDialogMessageId());
            csMessage.setDialogMessage(sophiaResponse.getDialogMessage());
            csMessage.setProcessResult(ProcessResultConstants.ERROR);
            throw new EscapeBusinessComponentException();
        }

        return csMessage;
    }

    /**
     * <p>[概 要] 実行機能名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }
}

/*
 * $Log: TroubleCardChangeBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
