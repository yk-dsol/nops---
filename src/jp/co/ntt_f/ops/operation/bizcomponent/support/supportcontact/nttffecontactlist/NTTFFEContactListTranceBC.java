package jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.nttffecontactlist;

import java.rmi.RemoteException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.message.sophia.AbstractSophiaResponseMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.nttffecontactlist.NTTFFEContactListReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.nttffecontactlist.NTTFFEContactListResBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.sophia.operation.rmi.support.INTTFFEContactListRMI;
import jp.co.ntt_f.ops.sophia.operation.rmi.support.NTTFFEContactListSophiaReqBO;
import jp.co.ntt_f.ops.sophia.operation.rmi.support.NTTFFEContactListSophiaResBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] NTTFFE連絡先一覧のビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 白石 昌照
 */
public class NTTFFEContactListTranceBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NTTFFEContactListTranceBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名を格納し、返却します。
     */
    private static final String FUNCTION_NAME = "NTTFFE連絡先一覧BC";

    /**
     * 検索結果がゼロ件だった場合のメッセージIDです。
     */
    private static final String SEARCH_RESULT_ZERO = "CZ00013";

    /**
     * Sophiaデータがありません。
     */
    public static final String RESULT_NO_SOPHIA_DATA = "AE01";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(NTTFFEContactListTranceBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     */
    public NTTFFEContactListTranceBC(BusinessComponentContext componentContext) {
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
        INTTFFEContactListRMI obj = null;
        // リモートオブジェクトのメソッドの実行結果
        AbstractSophiaResponseMessage result;

        // CS間リクエストメッセージ
        NTTFFEContactListReqBO req = (NTTFFEContactListReqBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // SOPHIAへのリクエストメッセージ
        NTTFFEContactListSophiaReqBO sreq = new NTTFFEContactListSophiaReqBO();

        // CS間リクエストをSOPHIAへのリクエストへ設定します。
        sreq.setBlocSitenCD(req.getSitenCd());
        sreq.setKenikiSitenCD(req.getEigyoCd());
        sreq.setScCD(req.getScCd());
        sreq.setBillId(req.getBillId());
        sreq.setOpcSbtCd(req.getOpcSbtCd());
        sreq.setUserId(req.getUserId());

        // CS間レスポンスメッセージ (共通ヘッダをリクエストからコピー)
        NTTFFEContactListResBO res = new NTTFFEContactListResBO(req);
        // SOPHIAからのレスポンス
        NTTFFEContactListSophiaResBO sres = new NTTFFEContactListSophiaResBO();

        try {
            obj = (INTTFFEContactListRMI)getRemoteObject(INTTFFEContactListRMI.BIND_NAME);
            result = obj.getData(sreq, sres);

        } catch (RemoteException e2) {
            throw new BusinessComponentException(e2.getMessage(), e2);
        }
        sres = (NTTFFEContactListSophiaResBO)result;

        // エラーメッセージが設定されていなければ、リモート側は正常終了
        if (sres.getDialogMessageId() == null &&  sres.getDialogMessage() == null) {

            // 検索結果の存在に関わらず、正常
            res.setProcessResult(ProcessResultConstants.NORMAL);
            res.setResult(sres.getResult());
            context.put(NTTFFEContactListSophiaResBO.SOPHIA_RES_BO, res);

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
 * $Log: NTTFFEContactListTranceBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
