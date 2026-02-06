package jp.co.ntt_f.ops.operation.bizcomponent.support.makeropen.makeropensetuplist;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComMakerOpenCancelBC;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComMakerOpenCancelReqBO;
// CWK2-0154 PT2 追加行
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComMakerOpenCancelResBO;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComMakerOpenEntryBC;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComMakerOpenEntryReqBO;
//CWK2-0154 PT2 追加行
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComMakerOpenEntryResBO;
import jp.co.ntt_f.ops.message.cs.support.makeropen.makeropensetuplist.MakerOpenSetupChangeBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] メーカ公開設定情報変更のビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/15 CWK2-0154 PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩 初版
 * @author 2006/06/15 武正 貴嗣 CWK2-0154 PT2 処理結果の設定修正
 */
public class MakerOpenSetupChangeBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MakerOpenSetupChangeBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名を格納し、返却します。
     */
    private static final String FUNCTION_NAME = "メーカ公開設定情報変更ビジネスコンポーネント";

    /**
     * 実行機能IDです。
     */
    private static final String FUNCTION_ID = "F050100";

    /**
     * <p>[概 要] 実行機能名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(MakerOpenSetupChangeBC.class);

    /**
     * ヒント句
     */
    private static final String HINT = DBUtil.createInsHintComment("MakerOpenSetupListBC");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     */
    public MakerOpenSetupChangeBC(BusinessComponentContext componentContext) {
            super(componentContext);
    }

    /**
     * <p>[概 要] ビジネスロジックを実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context リクエストオブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    protected void doMain(BusinessComponentContext context)
    throws BusinessComponentException, EscapeBusinessComponentException {
        // CS間メッセージ(要求／応答)
        MakerOpenSetupChangeBO bo = (MakerOpenSetupChangeBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        if (bo.getChangeDiv() == MakerOpenSetupChangeBO.ENTRY) {
            SComMakerOpenEntryReqBO scomBo = new SComMakerOpenEntryReqBO(bo);
            scomBo.setRecordList(bo.getRecordList());
            scomBo.setTaiouId(bo.getTaiouId());
            context.put(ICsMessage.REQUEST_MESSAGE_KEY, scomBo);
            SComMakerOpenEntryBC scomBc = new SComMakerOpenEntryBC(context);
            scomBc.action();
            // CWK2-0154 PT2 追加開始
            // 処理結果を設定します。
            SComMakerOpenEntryResBO entryRes =
                (SComMakerOpenEntryResBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
            bo.setProcessResult(entryRes.getProcessResult());
            bo.setDialogMessage(entryRes.getDialogMessage());
            bo.setDialogMessageId(entryRes.getDialogMessageId());
            // CWK2-0154 PT2 追加終了
        } else {
            SComMakerOpenCancelReqBO scomBo = new SComMakerOpenCancelReqBO(bo);
            scomBo.setRecordList(bo.getRecordList());
            scomBo.setTaiouId(bo.getTaiouId());
            context.put(ICsMessage.REQUEST_MESSAGE_KEY, scomBo);
            SComMakerOpenCancelBC scomBc = new SComMakerOpenCancelBC(context);
            scomBc.action();
            // CWK2-0154 PT2 追加開始
            // 処理結果を設定します。
            SComMakerOpenCancelResBO cancelRes =
                (SComMakerOpenCancelResBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
            bo.setProcessResult(cancelRes.getProcessResult());
            bo.setDialogMessage(cancelRes.getDialogMessage());
            bo.setDialogMessageId(cancelRes.getDialogMessageId());
            // CWK2-0154 PT2 追加終了
        }

        // CWK2-0154 PT2 削除開始
//        // 正常終了
//        bo.setProcessResult(ProcessResultConstants.NORMAL);
        // CWK2-0154 PT2 削除終了
        // レスポンスをコンテキストに登録
        context.put(ICsMessage.RESPONSE_MESSAGE_KEY, bo);
    }
}

/*
 * $Log: MakerOpenSetupChangeBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */