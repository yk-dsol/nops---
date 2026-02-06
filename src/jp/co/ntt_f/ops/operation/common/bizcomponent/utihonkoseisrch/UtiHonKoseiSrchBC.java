package jp.co.ntt_f.ops.operation.common.bizcomponent.utihonkoseisrch;

import java.rmi.RemoteException;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
//CWK2-126PT 修正開始
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
//CWK2-126PT 修正終了
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.common.utihonkoseisrch.UtiHonKoseiInfoReqMsgBO;
import jp.co.ntt_f.ops.message.cs.common.utihonkoseisrch.UtiHonKoseiInfoRsltMsgBO;
import jp.co.ntt_f.ops.sophia.operation.common.rmi.utihonkoseisrch.IUtiHonKoseiSrchRMI;
import jp.co.ntt_f.ops.sophia.operation.common.rmi.utihonkoseisrch.UtiHonKoseiSrchSophiaReplyBO;
import jp.co.ntt_f.ops.sophia.operation.common.rmi.utihonkoseisrch.UtiHonKoseiSrchSophiaReqBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;


/**
 * <p>[概 要] 内訳本体／構成品検索処理コンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] 2006/3/23 伊藤正顕 CWK2-0126 PT対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 * @author 2006/3/23 伊藤正顕 CWK2-0126 PT 故障改修
 */
public final class UtiHonKoseiSrchBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UtiHonKoseiSrchBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "内訳本体／構成品検索処理";


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public UtiHonKoseiSrchBC(BusinessComponentContext context) {

        super(context);
    }


    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        // 要求電文の取得
        UtiHonKoseiInfoReqMsgBO req = (UtiHonKoseiInfoReqMsgBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        // SOPHIA接続のリモートオブジェクト取得
        IUtiHonKoseiSrchRMI obj = (IUtiHonKoseiSrchRMI) getRemoteObject(IUtiHonKoseiSrchRMI.UTIHONKOSEI_SRCH_RMI);

        // SOPHIA接続の依頼電文(BO)
        UtiHonKoseiSrchSophiaReqBO sophiaReqBO = new UtiHonKoseiSrchSophiaReqBO();
        sophiaReqBO.setUserId(req.getUserId());
        sophiaReqBO.setOpcSbtCd(req.getOpcSbtCd());
        sophiaReqBO.setBarcode(req.getBarcode());
        sophiaReqBO.setSenderFunctionId(req.getSenderFunctionId());

        // SOPHIA接続の応答電文(BO)
        UtiHonKoseiSrchSophiaReplyBO sophiaRsltBO = null;
        try {
            // リモートオブジェクトのメソッドの実行
            sophiaRsltBO = (UtiHonKoseiSrchSophiaReplyBO) obj.getData(sophiaReqBO);

        } catch (RemoteException e) {
            // SOPHIAサーバとの接続異常

            //CWK2-126PT 修正開始
            // 結果電文にエラーメッセージをセット
            UtiHonKoseiInfoRsltMsgBO rslt = new UtiHonKoseiInfoRsltMsgBO(req);
            rslt.setDialogMessageId(sophiaReqBO.getDataGetErrorDialogMessageId());
            rslt.setDialogMessage(MessageHandlerUtil.getMessage(sophiaReqBO.getDataGetErrorDialogMessageId()));
            rslt.setProcessResult(ProcessResultConstants.ERROR);
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, rslt);

            ///throw new BusinessComponentException(e.getMessage(), e);
            throw new EscapeBusinessComponentException();
            //CWK2-126PT 修正終了
        }

        if (sophiaRsltBO.isProcessResultNormal()) {
            // 正常ステータスの場合
            // 【内訳本体／構成品検索】→【東西ＯＰＣ識別ＣＤ検索】で使用するＢＯの生成
            UtiHonKoseiSrchRsltBO utiHonKoseiSrchRsltBO = new UtiHonKoseiSrchRsltBO();
            utiHonKoseiSrchRsltBO.setEigyoCd(sophiaRsltBO.getEigyoCd()); // 県域支店ＣＤ
            utiHonKoseiSrchRsltBO.setSotiIdCnt(sophiaRsltBO.getSotiIdCnt()); // 監視装置ＩＤ件数
            utiHonKoseiSrchRsltBO.setSotiId(sophiaRsltBO.getSotiId()); // 監視装置ＩＤ
            context.put(UtiHonKoseiSrchRsltBO.PARAM_KEY, utiHonKoseiSrchRsltBO);

        //CWK2-126PT 修正開始
        //} else if (sophiaRsltBO.isProcessResultError()) {
        } else {
        //CWK2-126PT 修正終了
            // 異常ステータスの場合（SOPHIAサーバ側の異常）
            // 結果電文にエラーメッセージをセット
            UtiHonKoseiInfoRsltMsgBO rslt = new UtiHonKoseiInfoRsltMsgBO(req);
            rslt.setDialogMessageId(sophiaRsltBO.getDialogMessageId());
            rslt.setDialogMessage(sophiaRsltBO.getDialogMessage());
            //CWK2-126PT 修正開始
            //rslt.setProcessResult(ProcessResultConstants.ERROR);
            rslt.setProcessResult(sophiaRsltBO.getProcessResult());
            //CWK2-126PT 修正終了
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, rslt);
            throw new EscapeBusinessComponentException();
        }
    }


    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {

        return FUNCTION_NAME;

    }
}

/*
 * $Log: UtiHonKoseiSrchBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
