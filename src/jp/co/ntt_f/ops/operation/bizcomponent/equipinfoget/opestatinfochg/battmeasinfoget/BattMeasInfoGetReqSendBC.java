package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.battmeasinfoget;

import java.util.ArrayList;

import javax.jms.JMSException;
import javax.naming.NamingException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.common.constants.JmsConnectionFactoryConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.common.OpeChgUtil;
import jp.co.ntt_f.ops.operation.mdb.equipinfoget.opestatinfochg.opestatinfochg.OpeStatInfoReqBO;

/**
 * <p>[概 要] 蓄電池運転状態情報要求送信処理を実行するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/11/01 v3_1-437 新規。</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/11/01 野崎 啓史 初版
 */
final class BattMeasInfoGetReqSendBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BattMeasInfoGetReqSendBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "蓄電池運転状態情報要求送信処理";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共通オブジェクト格納オブジェクト
     */
    BattMeasInfoGetReqSendBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理を行います。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 取得依頼受付処理に失敗した場合
     * @throws EscapeBusinessComponentException 取得依頼受付処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        try {
            OpeStatInfoReqBO sendBO;
            ArrayList reqList = (ArrayList)context.get(OpeChgUtil.BATT_SENDLIST_KEY);
            if (reqList != null) {
                for (int i = 0; i < reqList.size(); i++) {
                    sendBO = (OpeStatInfoReqBO)reqList.get(i);
                    sendJmsQueueMessage(JmsConnectionFactoryConstants.JMS_CONNECTION_FACTORY,
                            OpeStatInfoReqBO.QUEUE, sendBO);
                }
            }
            sendBO = (OpeStatInfoReqBO)context.get(OpeStatInfoReqBO.MESSAGE_ID);
            if (sendBO != null) {
                sendJmsQueueMessage(JmsConnectionFactoryConstants.JMS_CONNECTION_FACTORY,
                        OpeStatInfoReqBO.QUEUE, sendBO);
            }
        } catch (NamingException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (JMSException e) {
            OpeChgUtil.writeJMSExceptionLog(FUNCTION_NAME, null);
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 初期処理を行います。 </p>
     * <p>[詳 細] 開始ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    protected void init(BusinessComponentContext context) {
        OpeChgUtil.writeStartLog(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] 終了処理を行います。 </p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    protected void fin(BusinessComponentContext context) {
        OpeChgUtil.writeEndLog(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] 実行機能名を返します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }
}

/*
 * $Log: BattMeasInfoGetReqSendBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
