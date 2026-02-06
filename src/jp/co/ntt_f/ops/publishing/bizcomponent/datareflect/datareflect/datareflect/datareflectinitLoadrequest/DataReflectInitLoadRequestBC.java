package jp.co.ntt_f.ops.publishing.bizcomponent.datareflect.datareflect.datareflect.datareflectinitLoadrequest;

import java.util.List;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
// CWK2-0050SP 修正開始
//import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
//import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
//import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
//import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction.InitialLoadingBO;
//import jp.co.ntt_f.ops.publishing.common.constants.InitialLoadingModeConstants;
//import jp.co.ntt_f.ops.publishing.common.services.station.AlarmPublisherManager;
//import jp.co.ntt_f.ops.publishing.common.services.station.InitialLoadingManager;
//import jp.co.ntt_f.ops.message.cs.datareflect.datareflect.datareflect.InitLoadReqBO;
//import jp.co.ntt_f.ops.message.cs.datareflect.datareflect.datareflect.InitLoadTermBO;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalBO;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingCommunicationBC;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction.InitialLoadingBO;
import jp.co.ntt_f.ops.publishing.common.constants.InitialLoadingModeConstants;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingFunctionIdConstants;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingFunctionNameConstants;
import jp.co.ntt_f.ops.publishing.common.services.station.AlarmPublisherManager;
import jp.co.ntt_f.ops.publishing.common.services.station.InitialLoadingManager;
import jp.co.ntt_f.ops.message.cs.datareflect.datareflect.datareflect.InitLoadReqBO;
import jp.co.ntt_f.ops.message.cs.datareflect.datareflect.datareflect.InitLoadTermBO;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.initialloadingaction.InitialLoadingStartBO;
// CWK2-0050SP 修正終了

/**
 * <p>[概 要] データ反映初期ロード要求処理のビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2006/04/06 CWK2-0050SP 対応。<br>
 *            2017/06/23 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 戸谷 孝太郎
 * @author 2006/4/6 西田 淳 CWK2-0050SP 性能改善
 * @author 2017/06/23 陳 ろ III-V1-5-1 変更
 * @see AbstractPublishingCommunicationBC
 */
// CWK2-0050SP 修正行
//public final class DataReflectInitLoadRequestBC extends AbstractPublishingBC {
public final class DataReflectInitLoadRequestBC extends AbstractPublishingCommunicationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DataReflectInitLoadRequestBC.java,v 1.2 2017/06/23 11:21:08 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "データ反映初期ロード要求処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(DataReflectInitLoadRequestBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public DataReflectInitLoadRequestBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] データ反映初期ロード要求処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/23 III-V1-5-1 変更。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(getFunctionName() + " 開始");
        }

// CWK2-0050SP 追加開始
        // コネクションを取得します。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // III-V1-5-1 削除行
        //DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
// CWK2-0050SP 追加終了

        // 初期ロード対象端末リストを取得
        InitLoadReqBO reqMessage = (InitLoadReqBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
        List initLoadTermList = reqMessage.getInitLoadTermList();

        // 端末配信管理機能を取得
        AlarmPublisherManager publishManager = AlarmPublisherManager.getInstance();
        // 初期ロード管理機能を取得
        InitialLoadingManager initLoadManager = InitialLoadingManager.getInstance();

        int initLoadTermSize = initLoadTermList.size();
        for (int i = 0; i < initLoadTermSize; i++) {
            InitLoadTermBO initLoadTerm = (InitLoadTermBO)initLoadTermList.get(i);

            if (MHH.isDebug()) {
                MHH.debug(initLoadTerm.toString());
            }

            // 初期ロード対象端末が接続されている場合
            if (publishManager.containsKey(initLoadTerm.getTermId())) {
                if (initLoadTerm.getUserkbnCd() == UserDivCdConstants.MONITORING_TERMINAL_USER) {
                    if (!(publishManager.getUserkbnCd(initLoadTerm.getTermId())
                            == UserDivCdConstants.MONITORING_TERMINAL_USER
                        || publishManager.getUserkbnCd(initLoadTerm.getTermId())
                            == UserDivCdConstants.REGULATION_TERMINAL_USER)) {
                        continue;
                    }

                } else {
                    if (!(publishManager.getUserkbnCd(initLoadTerm.getTermId()) == initLoadTerm.getUserkbnCd())) {
                        continue;
                    }
                }

// CWK2-0050SP 追加開始
                // 端末情報を取得します。
                TerminalBO termInfo = getTermInfo(
                        conn, initLoadTerm.getTermId(), initLoadTerm.getUserkbnCd());
                try {
                    // 初期ロード開始通知電文を送信します。
                    InitialLoadingStartBO message = new InitialLoadingStartBO();
                    message.setClientId(initLoadTerm.getTermId());
                    // III-V1-5-1 変更行
                    //message.setOpcSbtCd(dscProxy.getPrimaryOpcSbtCd());
                    message.setOpcSbtCd(reqMessage.getOpcSbtCd());
                    message.setSenderFunctionId(PublishingFunctionIdConstants.DATA_REFLECT_INIT_LOAD_REQUEST);
                    message.setSenderFunctionName(PublishingFunctionNameConstants.DATA_REFLECT_INIT_LOAD_REQUEST);
                    message.setSenderIpAddress(AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS));
                    message.setKansiFlg(termInfo.getKansiFlg());

                    sendSpecificTerminal(initLoadTerm.getTermId(), message);
                    if (MHH.isDebug()) {
                        MHH.debug("初期ロード開始通知電文：" + message);
                    }
                } catch (EscapeBusinessComponentException e) {
                    // 処理なし
                }
// CWK2-0050SP 追加終了

                // 初期ロード管理機能に初期ロードを依頼
                InitialLoadingBO initLoadInfo = new InitialLoadingBO();
                initLoadInfo.setLoadMode(InitialLoadingModeConstants.DATA_REFLECT);
                initLoadInfo.setTermId(initLoadTerm.getTermId());
                initLoadInfo.setDataRefBuildList(reqMessage.getInitLoadBillIdList());
// CWK2-0050SP 追加行
                initLoadInfo.setKansiFlg(termInfo.getKansiFlg());
                context.put(InitialLoadingManager.LOAD_BO, initLoadInfo);

// CWK2-0050SP 追加開始
                if (MHH.isDebug()) {
                    MHH.debug(getFunctionName() + ":初期ロード情報：" + initLoadInfo);
                }
// CWK2-0050SP 追加終了
                try {
                    initLoadManager.startInitialLoading(context);

                } catch (EscapeBusinessComponentException escEx) {

                }
            }
        }

        if (MHH.isDebug()) {
            MHH.debug(getFunctionName() + " 終了");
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
 * $Log: DataReflectInitLoadRequestBC.java,v $
 * Revision 1.2  2017/06/23 11:21:08  chin
 * III-V1-5-1 変更 コーディング完了
 *
 */
