package jp.co.ntt_f.ops.operation.bizcomponent.support.supportbasic.custsearch;

import java.rmi.RemoteException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.message.sophia.AbstractSophiaResponseMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.custsearch.CustSearchListGetResBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.custsearch.CustSearchListGetReqBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.sophia.operation.rmi.support.CustSearchListGetSophiaResBO;
import jp.co.ntt_f.ops.sophia.operation.rmi.support.CustSearchListGetSophiaReqBO;
import jp.co.ntt_f.ops.sophia.operation.rmi.support.ICustSearchRMI;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] お客様検索のビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 土屋 淳
 */
public class CustSearchBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CustSearchBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名を格納し、返却します。
     */
    private static final String FUNCTION_NAME = "お客様検索BC";

    /**
     * 検索結果がゼロ件だった場合のメッセージIDです。
     */
    private static final String SEARCH_RESULT_ZERO = "CZ00013";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(CustSearchBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     */
    public CustSearchBC(BusinessComponentContext componentContext) {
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

        //リモートオブジェクトの取得
        ICustSearchRMI obj = null;
        //リモートオブジェクトのメソッドの実行結果
        AbstractSophiaResponseMessage result;

        // CS間リクエストメッセージ
        CustSearchListGetReqBO req = (CustSearchListGetReqBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // SOPHIAへのリクエストメッセージ
        CustSearchListGetSophiaReqBO sreq = new CustSearchListGetSophiaReqBO();

        // CS間リクエストをSOPHIAへのリクエストへ設定する。
        sreq.setKokyakuKbn(req.getKokyakuKbn());
        sreq.setCustomerNm(req.getCustomerNm());
        sreq.setTelno(req.getTelno());
        sreq.setOpcSbtCd(req.getOpcSbtCd());

        // CS間レスポンスメッセージ (共通ヘッダをリクエストからコピー)
        CustSearchListGetResBO res = new CustSearchListGetResBO(req);
        // SOPHIAからのレスポンス
        CustSearchListGetSophiaResBO sres = new CustSearchListGetSophiaResBO();

        try {
            // リモートインターフェースを取得
            obj = (ICustSearchRMI)getRemoteObject(ICustSearchRMI.BIND_NAME);

            // リモートからデータを取得
            result = obj.getData(sreq, sres);

        } catch (RemoteException e2) {
            throw new BusinessComponentException(e2.getMessage(), e2);
        }
        sres = (CustSearchListGetSophiaResBO)result;

        if (sres.getDialogMessageId() == null &&  sres.getDialogMessage() == null) {
            // エラーメッセージが設定されていなければ、リモート側は正常終了
            if (sres.getResultCount() > 0) {
                // 検索結果が存在すれば、正常
                res.setProcessResult(ProcessResultConstants.NORMAL);
                res.setResult(sres.getResult());
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);

            } else {
                // 検索結果が0件だったら、エラー
                //エラー電文
                res.setDialogMessageId(SEARCH_RESULT_ZERO);
                res.setProcessResult(ProcessResultConstants.ERROR);

                //エラー電文セット(コンポーネントコンテキスト)
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
                throw new EscapeBusinessComponentException();
            }
        } else {
            //リモート側でエラーの場合
            //エラー電文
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
 * $Log: CustSearchBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
