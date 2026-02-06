package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.fixedgetinforeflect;

import javax.jms.JMSException;
import javax.naming.NamingException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.timer.ITimeoutMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.EquipConstants;
import jp.co.ntt_f.ops.common.constants.DataCreateConstants;
import jp.co.ntt_f.ops.common.constants.JmsConnectionFactoryConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.mdb.equip.equip.equip.fixedgetinforeflect.GetDataReflectMdbMessageBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 定期取得データ反映処理として送信するビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上野 克彦
 */
public final class GetDataReflectBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GetDataReflectBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(GetDataReflectBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "定期取得データ反映処理";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public GetDataReflectBC() {
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public GetDataReflectBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 定期取得データ反映処理を開始します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("▲" + FUNCTION_NAME + " 開始▲");
        }

        GetDataReflectTimeoutMessageBO reqBo = (GetDataReflectTimeoutMessageBO)
                context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);

        int opcSbtCd = reqBo.getOpcSbtCd();
        String userId = reqBo.getUserId();

        GetDataReflectMdbMessageBO mdbBo = new  GetDataReflectMdbMessageBO();

        try {
            mdbBo.setSenderFunctionId(EquipConstants.FUNCTION_ID);      // 機能ID
            mdbBo.setSenderFunctionName(FUNCTION_NAME);                 // 機能名
            mdbBo.setKinouCd(reqBo.getKinouCd());                       // 機能CD(A1501～)
            mdbBo.setDataSaNm(DataCreateConstants.SOPHIA_SCHEMA_NM);    // 定期取得データ反映処理の設備管理のスキーマ名
            mdbBo.setOpcSbtCd(opcSbtCd);                                // 東西OPC識別CD
            mdbBo.setUserId(userId);                                    // ユーザID

            if (MHH.isDebug()) {
                MHH.debug("◇定期取得データ反映(JMS)⇒業務◇送信電文: " + mdbBo.toString());
            }

            sendJmsQueueMessage(
                    JmsConnectionFactoryConstants.JMS_CONNECTION_FACTORY,
                    GetDataReflectMdbMessageBO.REF_QUEUE,
                    mdbBo
            );
        } catch (NamingException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (JMSException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug("▲" + FUNCTION_NAME + " 終了▲");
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
 * $Log: GetDataReflectBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */

