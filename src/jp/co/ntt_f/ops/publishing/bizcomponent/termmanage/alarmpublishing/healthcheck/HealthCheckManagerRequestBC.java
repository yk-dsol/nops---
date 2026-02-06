package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.healthcheck;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.healthcheckmanager.HealthCheckRequestBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingCommunicationBC;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingFunctionIdConstants;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingFunctionNameConstants;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.publishing.common.services.station.AlarmPublisherManager;

/**
 * <p>[概 要] ヘルスチェック管理機能応答のコンポーネントクラスです。</p>
 * <p>[詳 細] 初期ロード配信するサーバを検索し、対象サーバにマルチキャストします。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1</p>
 * <p>[履 歴] 2017/06/01 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 笹本 雅也
 * @author 2017/06/01 陳 ろ III-V1-5-1 変更。
 * @see AbstractPublishingCommunicationBC
 */
public final class HealthCheckManagerRequestBC extends AbstractPublishingCommunicationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: HealthCheckManagerRequestBC.java,v 1.2 2017/06/01 01:53:59 chin Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(HealthCheckManagerRequestBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "端末接続確認要求処理";

    /**
     * 端末管理IDコンテキスト格納用定義です。
     */
    private static final String CONTEXT_TERMID = "CONTEXT_TERMID";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public HealthCheckManagerRequestBC() {
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public HealthCheckManagerRequestBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理。</p>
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
            MHH.debug("Start " + getFunctionName());
        }

        // 端末異常監視タイマー初期化処理
        HealthCheckManager healthCheckManager = HealthCheckManager.getInstance();
        healthCheckManager.startTroubleCheck((String)context.get(CONTEXT_TERMID));

        //電文設定
        HealthCheckRequestBO csmessage = new HealthCheckRequestBO();

        //非同期CS電文初期設定処理
        createAsynchroMessage((String)context.get(CONTEXT_TERMID), csmessage);
        // III-V1-5-1 変更開始
        //DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        // 東西OPC識別CDを取得
        //csmessage.setOpcSbtCd(dscProxy.getPrimaryOpcSbtCd());
        AlarmPublisherManager publishManager = AlarmPublisherManager.getInstance();
        int opcSbtCd = publishManager.getOpcSbtCd((String)context.get(CONTEXT_TERMID));
        csmessage.setOpcSbtCd(opcSbtCd);
        // III-V1-5-1 変更終了
        csmessage.setSenderFunctionId(PublishingFunctionIdConstants.HEALTHCHECK_MANAGER);
        csmessage.setSenderFunctionName(PublishingFunctionNameConstants.HEALTHCHECK_MANAGER);

        if (MHH.isDebug()) {
            MHH.debug("ヘルスチェック応答要求電文：" + csmessage.toString());
        }

        //非同期CS電文送信
        sendSpecificTerminal((String)context.get(CONTEXT_TERMID), csmessage);

        if (MHH.isDebug()) {
            MHH.debug("End " + getFunctionName());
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
 * $Log: HealthCheckManagerRequestBC.java,v $
 * Revision 1.2  2017/06/01 01:53:59  chin
 * III-V1-5-1 変更 コーディング完了
 *
 */
