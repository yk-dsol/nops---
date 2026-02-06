package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.severedestruction;

import javax.jms.JMSException;
import javax.naming.NamingException;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.services.rmi.severe.SevereDestructionContextConstants;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.JmsConnectionFactoryConstants;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingFunctionIdConstants;
import jp.co.ntt_f.ops.publishing.mdb.termmanage.alarmpublishing.severedestruction.SevereDestructionSevereOperationBO;

/**
 * <p>[概 要] 激甚処理機能コンポーネントクラスです。</p>
 * <p>[詳 細] 前状態激甚フラグの値が２でかつ激甚フラグ更新要求の値が１の場合に
 *            このコンポーネントクラスが呼び出されます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] CWK2-0230PT 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/4/10 戸谷 孝太郎 初版
 * @see AbstractSevereDestructionBC
 */
public final class SevereDestructionSevereOperationStartBC extends AbstractSevereDestructionBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SevereDestructionSevereOperationStartBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SevereDestructionSevereOperationStartBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "激甚切替処理（激甚運用中）要求処理";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public SevereDestructionSevereOperationStartBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // ループカウントチェック
        if (!checkLoopCount(context)) {
            throw new EscapeBusinessComponentException();
        }

        // 激甚切替処理（激甚運用中）要求電文を送信
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        int opcSbtCd = dscProxy.getPrimaryOpcSbtCd();

        SevereDestructionSevereOperationBO severeOperationBO = new SevereDestructionSevereOperationBO();
        severeOperationBO.setOpcSbtCd(opcSbtCd);
        severeOperationBO.setSenderFunctionId(PublishingFunctionIdConstants.SVRE_CHANGE_MANAGER);
        severeOperationBO.setSenderFunctionName(FUNCTION_NAME);
        severeOperationBO.setUserId((String)context.get(SevereDestructionContextConstants.USER_ID_KEY));
        severeOperationBO.setSvreFlag(((Integer)context.get(IBusinessComponent.GEKIJIN_FLG_KEY)).intValue());

        try {
            sendJmsQueueMessage(
                    JmsConnectionFactoryConstants.JMS_CONNECTION_FACTORY,
                    SevereDestructionSevereOperationBO.QUEUE, severeOperationBO);

        } catch (NamingException e) {
            throw new BusinessComponentException(e.getMessage(), e);

        } catch (JMSException e) {
            throw new BusinessComponentException(e.getMessage(), e);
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
 * $Log: SevereDestructionSevereOperationStartBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
