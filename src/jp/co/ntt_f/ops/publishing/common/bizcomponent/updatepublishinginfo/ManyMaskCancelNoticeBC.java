package jp.co.ntt_f.ops.publishing.common.bizcomponent.updatepublishinginfo;

import java.util.ArrayList;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingCommunicationBC;
import jp.co.ntt_f.ops.message.eis.node.ChatteringCancelInfoReqBO;
import jp.co.ntt_f.ops.message.eis.node.group.ChatteringCancelInfoListEis;
import jp.co.ntt_f.ops.message.eis.node.group.ChatteringCancelInfoEis;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.updatepublishinginfo.ManyMaskCancelMessageBO;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.updatepublishinginfo.ManyMaskCancelBO;
import jp.co.ntt_f.ops.publishing.common.services.station.AlarmPublisherManager;

/**
 * <p>[概 要] 多発警報設定解除通知処理のコンポーネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2017/06/01 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 戸谷 孝太郎
 * @author 2017/06/01 陳 ろ III-V1-5-1 変更。
 * @see AbstractPublishingCommunicationBC
 */
public final class ManyMaskCancelNoticeBC extends AbstractPublishingCommunicationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ManyMaskCancelNoticeBC.java,v 1.3 2017/06/13 09:34:40 chin Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(ManyMaskCancelNoticeBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "多発警報設定解除通知処理";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ManyMaskCancelNoticeBC() {
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public ManyMaskCancelNoticeBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] 多発警報設定解除通知処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/01 III-V1-5-1 変更。</p>
     * @param  context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("Start " + this.getClass().getName());
        }

        // 多発警報設定解除要求電文を取得
        ChatteringCancelInfoReqBO reqMessage = (ChatteringCancelInfoReqBO)context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // 多発警報設定解除情報リストを取得
        ChatteringCancelInfoListEis infoListEis = reqMessage.getChatteringCancelInfoListEis();

        // 多発警報設定解除電文を作成
        ManyMaskCancelMessageBO message = new ManyMaskCancelMessageBO();

        // III-V1-5-1 削除開始
        //DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        //message.setOpcSbtCd(dscProxy.getPrimaryOpcSbtCd());
        // III-V1-5-1 削除終了
        message.setSenderFunctionId("B0136");
        message.setSenderFunctionName("監視端末用配信情報更新機能");
        message.setSenderIpAddress(AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS));

        AlarmPublisherManager publisherManager = AlarmPublisherManager.getInstance();

        int size = infoListEis.size();
        ChatteringCancelInfoEis infoEis;
        String currentTermId;
        String preTermId = "";
        ManyMaskCancelBO manyMaskCancel;
        // III-V1-5-1 追加行
        int opcSbtCd = NullValueConstants.INT_NULL;

        for (int i = 0; i < size; i++) {
            infoEis = (ChatteringCancelInfoEis)infoListEis.get(i);
            currentTermId = infoEis.getTermId().getValue();

            if (!publisherManager.containsKey(currentTermId)) {
                continue;
            }

            if (!currentTermId.equals(preTermId)) {
                if (message.getManyMaskCancelList().size() > 0) {
                    try {
                        message.setClientId(preTermId);
                        // III-V1-5-1 追加開始
                        // 東西OPC識別CDを取得
                        opcSbtCd = publisherManager.getOpcSbtCd(preTermId);
                        message.setOpcSbtCd(opcSbtCd);
                        // III-V1-5-1 追加終了
                        if (MHH.isDebug()) {
                            MHH.debug("多発警報解除電文 = " + message.toString());
                        }
                        sendSpecificTerminal(preTermId, message);

                    } catch (EscapeBusinessComponentException e) {

                    }

                    message.setDetailList(new ArrayList());
                }
            }

            manyMaskCancel = new ManyMaskCancelBO();
            manyMaskCancel.setBillId(infoEis.getBillId().getValue());
            manyMaskCancel.setGenId(infoEis.getGenId().getValue());

            message.addDetailList(manyMaskCancel);
            preTermId = currentTermId;
        }

        if (message.getManyMaskCancelList().size() > 0) {
            try {
                message.setClientId(preTermId);
                // III-V1-5-1 追加開始
                // 東西OPC識別CDを取得
                opcSbtCd = publisherManager.getOpcSbtCd(preTermId);
                message.setOpcSbtCd(opcSbtCd);
                // III-V1-5-1 追加終了
                if (MHH.isDebug()) {
                    MHH.debug("多発警報解除電文 = " + message.toString());
                }
                sendSpecificTerminal(preTermId, message);

            } catch (EscapeBusinessComponentException e) {

            }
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
 * $Log: ManyMaskCancelNoticeBC.java,v $
 * Revision 1.3  2017/06/13 09:34:40  chin
 * III-V1-5-1 変更 CDレビュー反映（東西OPC識別CDを取得する処理を修正）
 *
 */