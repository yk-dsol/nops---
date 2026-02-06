package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfodispoutsdconnect;

import javax.jms.JMSException;
import javax.naming.NamingException;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.JmsConnectionFactoryConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.mdb.equipinfoget.opestatinfochg.opestatinfochg.OpeStatInfoReqBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 運転状態情報取得開始要求処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public final class OpeStatInfoGetStartReqBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatInfoGetStartReqBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "運転状態情報取得開始要求処理";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "C0903";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(OpeStatInfoGetStartReqBC.class);


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public OpeStatInfoGetStartReqBC(BusinessComponentContext context) {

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

        // 運転状態情報取得開始要求電文の取得
        OpeStatInfoGetStartReqMsgBO opeStatInfoGetStartReqMsgBO =
            (OpeStatInfoGetStartReqMsgBO) context.get(OpeStatInfoGetStartReqMsgBO.PARAM_KEY);
        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("***** 運転状態情報取得開始要求電文 *****");
            MHH.debug(opeStatInfoGetStartReqMsgBO.toString());
        }

        // 運転状態情報要求電文の編集
        OpeStatInfoReqBO opeStatInfoReqBO = new OpeStatInfoReqBO(
                        opeStatInfoGetStartReqMsgBO);
        opeStatInfoReqBO.setSenderFunctionId(FUNCTION_ID);
        opeStatInfoReqBO.setSenderFunctionName(FUNCTION_NAME);
        opeStatInfoReqBO.setUntngId(opeStatInfoGetStartReqMsgBO.getUntngId());
        opeStatInfoReqBO.setSotiId(opeStatInfoGetStartReqMsgBO.getSotiId());
        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("***** 運転状態情報要求電文 *****");
            MHH.debug(opeStatInfoReqBO.toString());
        }
        try {
            // 運転状態情報変換機能 運転状態情報取得開始要求処理にメッセージを送信
            sendJmsQueueMessage(JmsConnectionFactoryConstants.JMS_CONNECTION_FACTORY,
                            OpeStatInfoReqBO.QUEUE, opeStatInfoReqBO);
        } catch (NamingException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (JMSException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        // 運転状態情報取得開始応答電文を設定
        OpeStatInfoGetStartReplyMsgBO opeStatInfoGetStartReplyMsgBO = new OpeStatInfoGetStartReplyMsgBO(
                        opeStatInfoGetStartReqMsgBO);
        opeStatInfoGetStartReplyMsgBO.setSenderFunctionId(FUNCTION_ID);
        opeStatInfoGetStartReplyMsgBO.setSenderFunctionName(FUNCTION_NAME);
        // 処理結果に「正常」を設定
        opeStatInfoGetStartReplyMsgBO.setProcessResult(ProcessResultConstants.NORMAL);

        // コンポーネントコンテキストへ運転状態情報取得開始応答電文を設定
        context.put(OpeStatInfoGetStartReplyMsgBO.PARAM_KEY,
                        opeStatInfoGetStartReplyMsgBO);

        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("***** 運転状態情報取得開始応答電文 *****");
            MHH.debug(opeStatInfoGetStartReplyMsgBO.toString());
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
 * $Log: OpeStatInfoGetStartReqBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
