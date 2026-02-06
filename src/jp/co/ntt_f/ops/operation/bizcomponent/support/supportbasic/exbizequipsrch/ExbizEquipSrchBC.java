package jp.co.ntt_f.ops.operation.bizcomponent.support.supportbasic.exbizequipsrch;

import java.rmi.RemoteException;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.exbizequipsrch.ExbizEquipSrchBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.exbizequipsrch.ExbizEquipSrchListBO;
import jp.co.ntt_f.ops.sophia.operation.rmi.support.ExbizEquipSrchSophiaResBO;
import jp.co.ntt_f.ops.sophia.operation.rmi.support.ExbizEquipSrchSophiaReqBO;
import jp.co.ntt_f.ops.sophia.operation.rmi.support.IExbizEquipSrchRMI;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.base.message.sophia.AbstractSophiaResponseMessage;

/**
 * <p>[概 要] 業拡設備検索処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 松丸 政明
 */
public class ExbizEquipSrchBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ExbizEquipSrchBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名を格納し、返却します。
     */
    private static final String FUNCTION_NAME = "業拡設備検索処理BC";

    /**
     * 検索結果がゼロ件だった場合のメッセージIDです。
     */
    private static final String SEARCH_RESULT_ZERO = "CZ00013";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(ExbizEquipSrchBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     */
    public ExbizEquipSrchBC(BusinessComponentContext componentContext) {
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
        IExbizEquipSrchRMI obj = null;
        //リモートオブジェクトのメソッドの実行結果
        AbstractSophiaResponseMessage result;

        // CS間リクエストメッセージ
        ExbizEquipSrchBO req = (ExbizEquipSrchBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // SOPHIAへのリクエストメッセージ
        ExbizEquipSrchSophiaReqBO sreq = new ExbizEquipSrchSophiaReqBO();

        // CS間リクエストをSOPHIAへのリクエストへ設定する。

        sreq.setKkkId(req.getKkkId());
        sreq.setSitenCd(req.getSitenCd());
        sreq.setEigyoCd(req.getEigyoCd());
        sreq.setScCd(req.getScCd());
        sreq.setBillId(req.getBillId());
        sreq.setBillNm(req.getBillNm());

        sreq.setOpcSbtCd(req.getOpcSbtCd());
        sreq.setUserId(req.getUserId());

        // CS間レスポンスメッセージ (共通ヘッダをリクエストからコピー)
        ExbizEquipSrchListBO res = new ExbizEquipSrchListBO(req);
        // SOPHIAからのレスポンス
        ExbizEquipSrchSophiaResBO sres = new ExbizEquipSrchSophiaResBO();

        try {
            // リモートインターフェースを取得
            obj = (IExbizEquipSrchRMI)getRemoteObject(IExbizEquipSrchRMI.BIND_NAME);

            // リモートからデータを取得
            result = obj.getData(sreq, sres);

        } catch (RemoteException e2) {
            throw new BusinessComponentException(e2.getMessage(), e2);
        }
        sres = (ExbizEquipSrchSophiaResBO)result;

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
 * $Log: ExbizEquipSrchBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */