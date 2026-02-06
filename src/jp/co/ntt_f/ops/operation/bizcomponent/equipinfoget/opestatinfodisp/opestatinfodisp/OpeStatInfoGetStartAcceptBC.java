package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfodisp;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.rmi.IRmiMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfodispoutsdconnect.OpeStatInfoGetStartReqMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfodispoutsdconnect.OpeStatInfoGetStartReplyMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfodispoutsdconnect.OpeStatInfoGetStartReqBC;
import jp.co.ntt_f.ops.operation.rmi.equipinfoget.ReqStartOpeStatGet;
import jp.co.ntt_f.ops.operation.rmi.equipinfoget.ResStartOpeStatGet;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 運転状態情報取得開始受付処理ビジネスコンポネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 */
public class OpeStatInfoGetStartAcceptBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatInfoGetStartAcceptBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(OpeStatInfoGetStartAcceptBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "運転状態情報取得開始受付処理ビジネスコンポネント";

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
    public OpeStatInfoGetStartAcceptBC(BusinessComponentContext componentContext) {

        super(componentContext);
    }


    /**
     * <p>[概 要] 運転状態情報取得開始受付処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException,
                    EscapeBusinessComponentException {


        MHH.debug("運転状態情報取得開始受付処理ビジネスコンポネント開始");

        try {
            // 運転状態取得開始要求電文取得
            ReqStartOpeStatGet reqStartOpeStatGet = (ReqStartOpeStatGet) context
                            .get(IRmiMessage.REQUEST_MESSAGE_KEY);

            // 運転状態取得開始応答電文取得
            ResStartOpeStatGet resStartOpeStatGet = (ResStartOpeStatGet) context
                            .get(IRmiMessage.RESPONSE_MESSAGE_KEY);


            // 運転状態情報取得開始要求電文
            OpeStatInfoGetStartReqMsgBO requestBO = new OpeStatInfoGetStartReqMsgBO();

            // 電文ＩＤを設定
            requestBO.setMessageId(null);
            // 東西ＯＰＣ識別ＣＤを設定
            requestBO.setOpcSbtCd(Integer.parseInt(reqStartOpeStatGet.getOpcSbtCd()));
            // ユーザＩＤを設定
            requestBO.setUserId(reqStartOpeStatGet.getUserId());
            // 個人ユーザＩＤを設定
            requestBO.setPersonalUserId(reqStartOpeStatGet.getUserId());
            // 個人氏名（漢字）を設定
            requestBO.setPersonalUserName(reqStartOpeStatGet.getUserName());
            // 会社を設定
            requestBO.setCompanyNm(reqStartOpeStatGet.getCompanyNm());
            // 部署を設定
            requestBO.setBusyoNm(reqStartOpeStatGet.getBusyoNm());
            // 送信元機能名を設定
            requestBO.setSenderFunctionName(reqStartOpeStatGet.getFrameId());
            // 送信元ＩＰアドレスを設定
            requestBO.setSenderIpAddress(reqStartOpeStatGet.getIpAddress());
            // 送信元機能ID
            requestBO.setSenderFunctionId(FUNCTION_ID);

            // 運転状態グループＩＤを設定
            requestBO.setUntngId(Long.parseLong(resStartOpeStatGet.getUntngId()));
            // 監視装置ＩＤを設定
            requestBO.setSotiId(reqStartOpeStatGet.getSotiId());

            context.put(OpeStatInfoGetStartReqMsgBO.PARAM_KEY, requestBO);

            // 運転状態情報取得開始応答電文
            OpeStatInfoGetStartReplyMsgBO responseBO
                            = new OpeStatInfoGetStartReplyMsgBO(requestBO);
            responseBO.setSenderFunctionId(FUNCTION_ID);
            responseBO.setSenderFunctionName(FUNCTION_NAME);
            context.put(OpeStatInfoGetStartReplyMsgBO.PARAM_KEY, responseBO);


            // 運転状態情報取得開始要求処理(運転状態情報表示(外部接続)機能)ビジネスコンポネント
            OpeStatInfoGetStartReqBC bc = new OpeStatInfoGetStartReqBC(context);
            bc.action();


        } catch (BusinessComponentException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (EscapeBusinessComponentException e) {
            // 運転状態取得開始応答電文取得
            ResStartOpeStatGet resStartOpeStatGet = (ResStartOpeStatGet) context
                            .get(IRmiMessage.RESPONSE_MESSAGE_KEY);
            resStartOpeStatGet.editAsFatalErrorMessage();
            context.put(IRmiMessage.RESPONSE_MESSAGE_KEY, resStartOpeStatGet);

            throw e;
        }
        MHH.debug("運転状態情報取得開始受付処理ビジネスコンポネント終了");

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
 * $Log: OpeStatInfoGetStartAcceptBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */