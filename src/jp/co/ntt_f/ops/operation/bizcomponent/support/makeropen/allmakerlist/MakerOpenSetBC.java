package jp.co.ntt_f.ops.operation.bizcomponent.support.makeropen.allmakerlist;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComMakerOpenEntryBC;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComMakerOpenEntryReqBO;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComMakerOpenEntryResBO;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.support.makeropen.allmakerlist.MakerOpenSetBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 全メーカ検索のビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/15 CWK2-0154 PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩 初版
 * @author 2006/06/15 武正 貴嗣 CWK2-0154 PT2 処理結果の設定修正
 */
public class MakerOpenSetBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MakerOpenSetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名を格納し、返却します。
     */
    private static final String FUNCTION_NAME = "全メーカ検索BC";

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
        MessageHandlerUtil.getMessageHandlingHelper(MakerOpenSetBC.class);

    /**
     * ヒント句
     */
    private static final String HINT = DBUtil.createInsHintComment("MakerOpenSetBC");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     */
    public MakerOpenSetBC(BusinessComponentContext componentContext) {
            super(componentContext);
    }

    /**
     * <p>[概 要] メーカ検索を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context リクエストオブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    protected void doMain(BusinessComponentContext context)
    throws BusinessComponentException, EscapeBusinessComponentException {

        // リクエストBO
        MakerOpenSetBO req = (MakerOpenSetBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // レスポンスBO
        MakerOpenSetBO res = null;
        // 共通部品用リクエストBO
        SComMakerOpenEntryReqBO scomReqBo = null;
        // 共通部品用レスポンスBO
        SComMakerOpenEntryResBO scomResBo = null;
        // BC
        SComMakerOpenEntryBC bc = new SComMakerOpenEntryBC(context);

        // CSでメッセージから共通部品用BOにデータをコピー
        scomReqBo = new SComMakerOpenEntryReqBO(req);
        scomReqBo.setTaiouId(req.getTaiouId());

        scomReqBo.setRecordList(req.getRecordList());
        context.put(ICsMessage.REQUEST_MESSAGE_KEY, scomReqBo);

        // 登録を実行
        bc.action();

        //レスポンスBOを設定
        scomResBo = (SComMakerOpenEntryResBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
        res = new MakerOpenSetBO(req);
        res.setResultCount(scomResBo.getResult());
        // CWK2-0154 PT2 修正開始
//        res.setProcessResult(ProcessResultConstants.NORMAL);
        res.setProcessResult(scomResBo.getProcessResult());
        res.setDialogMessage(scomResBo.getDialogMessage());
        res.setDialogMessageId(scomResBo.getDialogMessageId());
        // CWK2-0154 PT2 修正終了

        // コンテキストに登録
        context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
    }
}

/*
 * $Log: MakerOpenSetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */