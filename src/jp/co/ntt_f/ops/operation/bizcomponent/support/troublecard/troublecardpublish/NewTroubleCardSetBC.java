package jp.co.ntt_f.ops.operation.bizcomponent.support.troublecard.troublecardpublish;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
//CWK2-0281PT2 追加
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComTroubleCardEntryBC;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComTroubleCardEntryReqBO;
//CWK2-0281PT2 追加
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComTroubleCardEntryResBO;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.support.troublecard.troublecardpublish.TroubleCardPublishInsBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 新規故障カード設定ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/07/13 CWK2-0281PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩 初版
 * @author 2006/07/13 内海 淳 CWK2-0281PT2 対応
 */
public class NewTroubleCardSetBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NewTroubleCardSetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "新規故障カード設定ビジネスコンポーネント";

    //CWK2-0281PT2 追加開始
    /**
     * 対応基本ＩＤが存在しない状態で登録・更新しようとした場合のメッセージＩＤ
     */
    private static final String NO_TAIOUID_ERR_MESSAGE = "CZ00121";
    //CWK2-0281PT2 追加終了

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(NewTroubleCardSetBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     */
    public NewTroubleCardSetBC(BusinessComponentContext componentContext) {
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
        TroubleCardPublishInsBO bo = (TroubleCardPublishInsBO)newContext.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // 共通部品用リクエストBO
        SComTroubleCardEntryReqBO scomReqBo = new SComTroubleCardEntryReqBO(bo);
        //CWK2-0281PT2 追加開始
        // 共通部品用レスポンスBO
        SComTroubleCardEntryResBO scomResBo = null;
        //CWK2-0281PT2 追加終了
        // 故障カード登録用BC
        SComTroubleCardEntryBC bc = new SComTroubleCardEntryBC(newContext);

        // CS間リクエストを共通部品ようBOに設定する。
        scomReqBo.setTaiouId(bo.getTaiouId());
        scomReqBo.setSophiaCardNo(bo.getSophiaTroubleCardId());
        scomReqBo.setCardNo(bo.getFdcNo());

        // リクエストをコンテキストに登録
        newContext.put(ICsMessage.REQUEST_MESSAGE_KEY, scomReqBo);
        // BCを実行
        bc.action();

        //CWK2-0281PT2 修正開始
        ////レスポンスBOを設定
        //bo.setProcessResult(ProcessResultConstants.NORMAL);
        scomResBo = (SComTroubleCardEntryResBO)newContext.get(ICsMessage.RESPONSE_MESSAGE_KEY);
        if (ProcessResultConstants.ERROR.equals(scomResBo.getProcessResult())) {
            bo.setProcessResult(scomResBo.getProcessResult());
            bo.setDialogMessageId(scomResBo.getDialogMessageId());
            bo.setDialogMessage(scomResBo.getDialogMessage());
            if (NO_TAIOUID_ERR_MESSAGE.equals(scomResBo.getDialogMessageId())) {
                bo.setMessageKind(DialogConstants.MESSAGE_KIND_WARNING);
            }
            // レスポンスをコンテキストに登録
            newContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, bo);

            throw new EscapeBusinessComponentException();
        } else {
            //レスポンスBOを設定
            bo.setProcessResult(ProcessResultConstants.NORMAL);
        }
        //CWK2-0281PT2 修正終了

        // レスポンスをコンテキストに登録
        newContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, bo);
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
 * $Log: NewTroubleCardSetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
