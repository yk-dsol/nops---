package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.sparetermchange;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingCommunicationBC;
import jp.co.ntt_f.ops.publishing.common.services.station.InitialLoadingManager;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.message.cs.common.MessageNoticeCsBO;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.initialloadingaction.InitialLoadingStartBO;
import jp.co.ntt_f.ops.message.eis.node.SpareTermChangeRequestMessageBO;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
// CWK2-0049SP 追加行
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalBO;
import jp.co.ntt_f.ops.publishing.common.constants.InitialLoadingModeConstants;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingFunctionIdConstants;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingFunctionNameConstants;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction.InitialLoadingBO;

/**
 * <p>[概 要] 予備端末切替機能のコンポーネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/04/06 CWK2-0049SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 * @author 2006/4/6 西田 淳 CWK2-0049SP 性能改善
 * @see AbstractPublishingCommunicationBC
 */
public final class SpareTermChangeBC extends AbstractPublishingCommunicationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SpareTermChangeBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "予備端末切替処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SpareTermChangeBC.class);

    /**
     * コネクションです。
     */
// CWK2-0049SP 修正行
//    private DBConnection conn;
    private DBConnection conn = null;

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "SpareTermChangeBC";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public SpareTermChangeBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] 予備端末切替処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("Start " + this.getClass().getName());
        }

        // 予備端末切替要求電文を取得
        SpareTermChangeRequestMessageBO reqMessage
                = (SpareTermChangeRequestMessageBO)context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        if (MHH.isDebug()) {
            MHH.debug("reqMessage=" + reqMessage.toString());
        }

// CWK2-0049SP 追加開始
        // コネクションを取得します。
        conn = (DBConnection)context.get(DB_CONNECTION_KEY);
// CWK2-0049SP 追加終了

        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();

        // 予備端末に予備端末切替開始を通知
        MessageNoticeCsBO noticeMessage = new MessageNoticeCsBO();
        noticeMessage.setClientId(reqMessage.getSpareTermId().getValue());
        noticeMessage.setOpcSbtCd(dscProxy.getPrimaryOpcSbtCd());
        noticeMessage.setSenderFunctionId(PublishingFunctionIdConstants.SPARE_CHANGER);
        noticeMessage.setSenderFunctionName(PublishingFunctionNameConstants.SPARE_CHANGER);
        noticeMessage.setSenderIpAddress(AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS));
        noticeMessage.setDialogMessageId("CB23001");
        noticeMessage.setDialogMessage(MessageHandlerUtil.getMessage(
            "CB23001", new String[]{
            reqMessage.getSpareTermChangeTermNm().getValue(),
            reqMessage.getSpareTermChangeIpAddress().getValue()}));

        try {
            sendSpecificTerminal(reqMessage.getSpareTermId().getValue(), noticeMessage);

        } catch (EscapeBusinessComponentException escEx) {

        }

// CWK2-0049SP 追加開始
        // 端末情報を取得します。
        TerminalBO termInfo = getTermInfo(
                conn, reqMessage.getSpareTermId().getValue(), reqMessage.getSpareTermChangeUserKbnCd().getValue());
// CWK2-0049SP 追加終了

        // 初期ロード機能への引渡し項目を設定
        InitialLoadingBO initLoad = new InitialLoadingBO();

        initLoad.setLoadMode(InitialLoadingModeConstants.SPARE);
        initLoad.setTermId(reqMessage.getSpareTermId().getValue());
        initLoad.setTroubleTermId(reqMessage.getSpareTermChangeTermId().getValue());
        initLoad.setTroubleUserkbnCd(reqMessage.getSpareTermChangeUserKbnCd().getValue());
        initLoad.setTroubleTermNm(reqMessage.getSpareTermChangeTermNm().getValue());
        initLoad.setTroubleIpAddress(reqMessage.getSpareTermChangeIpAddress().getValue());
// CWK2-0049SP 追加行
        initLoad.setKansiFlg(termInfo.getKansiFlg());

        context.put(InitialLoadingManager.LOAD_BO, initLoad);
// CWK2-0049SP 追加開始
        if (MHH.isDebug()) {
            MHH.debug(getFunctionName() + ":初期ロード情報：" + initLoad);
        }
// CWK2-0049SP 追加終了

        // 初期ロードを要求
        InitialLoadingManager pallarelloaderManager = InitialLoadingManager.getInstance();
        try {
// CWK2-0049SP 削除行
//            pallarelloaderManager.startInitialLoading(context);

            // 初期ロード開始通知を送信
            InitialLoadingStartBO message = new InitialLoadingStartBO();
            message.setClientId(reqMessage.getSpareTermId().getValue());
            message.setOpcSbtCd(dscProxy.getPrimaryOpcSbtCd());
            message.setSenderFunctionId(PublishingFunctionIdConstants.SPARE_CHANGER);
            message.setSenderFunctionName(PublishingFunctionNameConstants.SPARE_CHANGER);
            message.setSenderIpAddress(AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS));

// CWK2-0049SP 追加行
            message.setKansiFlg(termInfo.getKansiFlg());

            sendSpecificTerminal(reqMessage.getSpareTermId().getValue(), message);

// CWK2-0049SP 追加開始
            if (MHH.isDebug()) {
                MHH.debug("初期ロード開始通知電文：" + message);
            }
            pallarelloaderManager.startInitialLoading(context);
// CWK2-0049SP 追加終了
        } catch (EscapeBusinessComponentException escEx) {

        }

        if (MHH.isDebug()) {
            MHH.debug("End " + this.getClass().getName());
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
 * $Log: SpareTermChangeBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
