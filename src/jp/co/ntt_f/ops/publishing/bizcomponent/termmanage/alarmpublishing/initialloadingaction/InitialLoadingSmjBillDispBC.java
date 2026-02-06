package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.initialloadingaction.InitialLoadingSmjBillDispBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingCommunicationBC;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingFunctionIdConstants;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingFunctionNameConstants;
import jp.co.ntt_f.ops.publishing.common.services.station.InitialLoadingManager;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] SMJ発生中ビル表示電文送信処理のコンポーネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大藪 有理
 * @see AbstractPublishingCommunicationBC
 */
public final class InitialLoadingSmjBillDispBC extends AbstractPublishingCommunicationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InitialLoadingSmjBillDispBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(InitialLoadingSmjBillDispBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SMJ発生中ビル表示電文送信処理";

    /**
     * プライマリ東西OPC識別CDです。
     */
    private final int primeOpcSbtCd;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    protected InitialLoadingSmjBillDispBC(BusinessComponentContext context) {
        super(context);
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        primeOpcSbtCd = dscProxy.getPrimaryOpcSbtCd();
    }

    /**
     * <p>[概 要] SMJ発生中ビル表示電文送信処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 開始<<<<<<<<");
        }

        // 初期ロード情報を取得
        InitialLoadingBO initLoadInfo = (InitialLoadingBO)context.get(InitialLoadingManager.LOAD_BO);

        InitialLoadingSmjBillDispBO message = new InitialLoadingSmjBillDispBO();

        message.setClientId(initLoadInfo.getTermId());
        message.setOpcSbtCd(primeOpcSbtCd);
        message.setSenderFunctionId(PublishingFunctionIdConstants.LOADER_ACTION);
        message.setSenderFunctionName(PublishingFunctionNameConstants.LOADER_ACTION);
        message.setSenderIpAddress(AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS));

        try {
            sendSpecificTerminal(initLoadInfo.getTermId(), message);

        } catch (EscapeBusinessComponentException e) {
            throw e;
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 終了>>>>>>>>");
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
 * $Log: InitialLoadingSmjBillDispBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */