package jp.co.ntt_f.ops.operation.bizcomponent.support.makeropen.allmakerlist;

import java.rmi.RemoteException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.message.sophia.AbstractSophiaResponseMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.support.makeropen.allmakerlist.AllMakerListBO;
import jp.co.ntt_f.ops.message.cs.support.makeropen.allmakerlist.AllMakerListReqBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.sophia.operation.rmi.support.AllMakerListSophiaBO;
import jp.co.ntt_f.ops.sophia.operation.rmi.support.AllMakerListSophiaReqBO;
import jp.co.ntt_f.ops.sophia.operation.rmi.support.IAllMakerListRMI;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 全メーカ検索一覧のビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩
 */
public class AllMakerListTranceBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AllMakerListTranceBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名を格納し、返却します。
     */
    private static final String FUNCTION_NAME = "全メーカ検索一覧BC";

    /**
     * 検索結果がゼロ件だった場合のメッセージIDです。
     */
    private static final String SEARCH_RESULT_ZERO = "CZ00013";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(AllMakerListTranceBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     */
    public AllMakerListTranceBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] RMIの機能を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context リクエストオブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    protected void doMain(BusinessComponentContext context)
    throws BusinessComponentException, EscapeBusinessComponentException {

        // リモートオブジェクトの取得
        IAllMakerListRMI obj = null;
        // リモートオブジェクトのメソッドの実行結果
        AbstractSophiaResponseMessage result;

        // CS間リクエストメッセージ
        AllMakerListReqBO req = (AllMakerListReqBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // SOPHIAへのリクエストメッセージ
        AllMakerListSophiaReqBO sreq = new AllMakerListSophiaReqBO();

        // CS間リクエストをSOPHIAへのリクエストへ設定する。
        sreq.setMakerCd(req.getMakerCd());
        sreq.setMakerNm(req.getMakerNm());
        sreq.setOpcSbtCd(req.getOpcSbtCd());
        sreq.setUserId(req.getUserId());

        // CS間レスポンスメッセージ (共通ヘッダをリクエストからコピー)
        AllMakerListBO res = new AllMakerListBO(req);
        // SOPHIAからのレスポンス
        AllMakerListSophiaBO sres = new AllMakerListSophiaBO();

        try {
            // リモートインターフェースを取得
            obj = (IAllMakerListRMI)getRemoteObject(IAllMakerListRMI.BIND_NAME);

            // リモートからデータを取得
            result = obj.getData(sreq, sres);

        } catch (RemoteException e2) {
            throw new BusinessComponentException(e2.getMessage(), e2);
        }
        sres = (AllMakerListSophiaBO)result;

        if (sres.getDialogMessageId() == null &&  sres.getDialogMessage() == null) {
            // エラーメッセージが設定されていなければ、リモート側は正常終了
            if (sres.getResultCount() > 0) {
                // 検索結果が存在すれば、正常
                res.setProcessResult(ProcessResultConstants.NORMAL);
                res.setResult(sres.getResult());
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);

            } else {
                // 検索結果が0件だったら、エラー
                // エラー電文
                res.setDialogMessageId(SEARCH_RESULT_ZERO);
                res.setProcessResult(ProcessResultConstants.ERROR);

                // エラー電文セット(コンポーネントコンテキスト)
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
                throw new EscapeBusinessComponentException();
            }
        } else {
            // リモート側でエラーの場合
            // エラー電文
            res.setDialogMessageId(sres.getDialogMessageId());
            res.setDialogMessage(sres.getDialogMessage());
            res.setProcessResult(ProcessResultConstants.ERROR);
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
            throw new EscapeBusinessComponentException();
        }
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
 * $Log: AllMakerListTranceBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
