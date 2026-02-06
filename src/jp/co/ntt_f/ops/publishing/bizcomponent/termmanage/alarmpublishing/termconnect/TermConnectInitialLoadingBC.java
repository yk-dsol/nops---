package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termconnect;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CWK2-0047SP 追加行
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalBO;
// III-V1-5-1 削除開始
//import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
//import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
// III-V1-5-1 削除終了
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.initialloadingaction.InitialLoadingStartBO;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.publishingconnect.PublishingConnectReqBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingCommunicationBC;
import jp.co.ntt_f.ops.publishing.common.services.station.InitialLoadingManager;
//CWK2-0136SI3 修正開始
import jp.co.ntt_f.ops.publishing.common.services.station.InitialLoadingTermInfo;
//CWK2-0136SI3 修正終了
import jp.co.ntt_f.ops.publishing.common.constants.InitialLoadingModeConstants;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingFunctionIdConstants;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingFunctionNameConstants;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction.InitialLoadingBO;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.severedestruction.SevereDestructionManager;

/**
 * <p>[概 要] 端末接続初期ロード処理のコンポーネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2006/02/27 CWK2-0136SI3 対応。
 *            2006/04/06 CWK2-0047SP 対応。
 *            2006/4/11 CWK2-0054SI4 対応。
 *            2017/05/23 III-V1-5-1 変更</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.8 $</p>
 * @author 笹本 雅也
 * @author 2006/2/27 大藪 有理 CWK2-0136SI3 バグ修正
 * @author 2006/4/6 西田 淳 CWK2-0047SP 性能改善
 * @author 2006/4/11 戸谷 孝太郎 CWK2-0054SI4 バグ修正
 * @author 2017/06/05 田頭 翼 III-V1-5-1 変更
 * @see AbstractPublishingCommunicationBC
 */
public final class TermConnectInitialLoadingBC extends AbstractPublishingCommunicationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TermConnectInitialLoadingBC.java,v 1.8 2017/06/19 01:24:41 t.tagashira Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "端末接続初期ロード処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(TermConnectInitialLoadingBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public TermConnectInitialLoadingBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] 全端末共通の端末接続処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context) throws BusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("Start " + this.getClass().getName());
        }

        PublishingConnectReqBO reqMessage = (PublishingConnectReqBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // III-V1-5-1 削除行
        // int userKbnCd = reqMessage.getUserKbnCd();

        // 初期ロード機能に端末を登録
        InitialLoadingManager initLoadManager = InitialLoadingManager.getInstance();
        //CWK2-0136SI3 修正開始
        //initLoadManager.addTermId(reqMessage.getTermId());
        boolean addInitLoadManagerFlag = initLoadManager.addTermId(reqMessage.getTermId());
        //CWK2-0136SI3 修正終了

        try {
            // III-V1-5-1 削除開始
            // // 激甚状態が「切り戻し・引き取り中」以外の場合
            // SevereDestructionManager destructionManager = SevereDestructionManager.getInstance();
            // if (!(destructionManager.getGekijinFlg() == GekijinFlgConstants.RETURN_RECEIPT
            //         && !(userKbnCd == UserDivCdConstants.MONITORING_TERMINAL_USER
            //         || userKbnCd == UserDivCdConstants.REGULATION_TERMINAL_USER))) {
            // III-V1-5-1 削除終了

// CWK2-0047SP 追加開始
            TerminalBO termBO = (TerminalBO)context.get(TerminalBO.TERM_INFO);
            if (MHH.isDebug()) {
                MHH.debug(getFunctionName() + "：端末情報取得：" + termBO);
            }
            // 初期ロード開始通知を送信
            DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();

            InitialLoadingStartBO message = new InitialLoadingStartBO();
            message.setClientId(reqMessage.getTermId());
            message.setOpcSbtCd(dscProxy.getPrimaryOpcSbtCd());
            message.setSenderFunctionId(PublishingFunctionIdConstants.TERMINAL_CONNECT);
            message.setSenderFunctionName(PublishingFunctionNameConstants.TERMINAL_CONNECT);
            message.setSenderIpAddress(AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS));
            message.setUserKbnCd(reqMessage.getUserKbnCd());
            message.setKansiFlg(termBO.getKansiFlg());

            sendSpecificTerminal(reqMessage.getTermId(), message);
            if (MHH.isDebug()) {
                MHH.debug("初期ロード開始通知電文：" + message);
            }
// CWK2-0047SP 追加終了

            // 初期ロードを要求
            InitialLoadingBO initLoad = new InitialLoadingBO();
            initLoad.setLoadMode(InitialLoadingModeConstants.NORMAL);
            initLoad.setTermId(reqMessage.getTermId());
            initLoad.setUserkbnCd(reqMessage.getUserKbnCd());
// CWK2-0047SP 追加行
            initLoad.setKansiFlg(termBO.getKansiFlg());

            //CWK2-0136SI3 修正開始
            // 再接続で初期ロード管理に新規登録した場合
            if (reqMessage.getReconnectFlg() && addInitLoadManagerFlag) {

                String termId = reqMessage.getTermId();
                InitialLoadingTermInfo initLoadTermInfo = initLoadManager.getInitialLoadingTermInfo(termId);
                initLoadTermInfo.setReconnectFlg(true);

                if (MHH.isDebug()) {
                    MHH.debug(termId + "がヘルスチェックタイムアウト後に再接続されたため、初期ロード要求に再接続フラグを設定しました。");
                }

            }
            //CWK2-0136SI3 修正終了

            context.put(InitialLoadingManager.LOAD_BO, initLoad);
// CWK2-0047SP 追加開始
            if (MHH.isDebug()) {
                MHH.debug(getFunctionName() + "：初期ロード情報:" + initLoad);
            }
// CWK2-0047SP 追加終了
            initLoadManager.startInitialLoading(context);
                
// CWK2-0047SP 削除開始
//                // 初期ロード開始通知を送信
//                DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
//
//                InitialLoadingStartBO message = new InitialLoadingStartBO();
//                message.setClientId(reqMessage.getTermId());
//                message.setOpcSbtCd(dscProxy.getPrimaryOpcSbtCd());
//                message.setSenderFunctionId(PublishingFunctionIdConstants.TERMINAL_CONNECT);
//                message.setSenderFunctionName(PublishingFunctionNameConstants.TERMINAL_CONNECT);
//                message.setSenderIpAddress(AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS));
//
//                sendSpecificTerminal(reqMessage.getTermId(), message);
// CWK2-0047SP 削除終了

            //CWK2-0054SI4 修正開始
//            }
            // III-V1-5-1 削除開始
            // // 激甚状態が「切り戻し・引き取り中」で対象設定端末、もしくはお客様端末の場合
            // } else {
            //     // 再接続で無い場合
            //     if (!reqMessage.getReconnectFlg()) {
            //         if (MHH.isDebug()) {
            //             MHH.debug("切り戻し・引き取り中接続フラグを設定");
            //         }
            //         // 初期ロード開始通知を送信
            //         TerminalBO termBO = (TerminalBO)context.get(TerminalBO.TERM_INFO);
            //         DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
            // 
            //         InitialLoadingStartBO message = new InitialLoadingStartBO();
            //         message.setClientId(reqMessage.getTermId());
            //         message.setOpcSbtCd(dscProxy.getPrimaryOpcSbtCd());
            //         message.setSenderFunctionId(PublishingFunctionIdConstants.TERMINAL_CONNECT);
            //         message.setSenderFunctionName(PublishingFunctionNameConstants.TERMINAL_CONNECT);
            //         message.setSenderIpAddress(AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS));
            //         message.setUserKbnCd(reqMessage.getUserKbnCd());
            //         message.setKansiFlg(termBO.getKansiFlg());
            // 
            //         if (MHH.isDebug()) {
            //             MHH.debug("初期ロード開始通知 = " + message.toString());
            //         }
            //         sendSpecificTerminal(reqMessage.getTermId(), message);
            // 
            //         // 切り戻し・引き取り中接続フラグを設定
            //         InitialLoadingTermInfo initLoadTermInfo
            //                 = initLoadManager.getInitialLoadingTermInfo(reqMessage.getTermId());
            //         initLoadTermInfo.setReturnReceiptConnectFlg(true);
            //     }
            // }
            //CWK2-0054SI4 修正終了
            // III-V1-5-1 削除終了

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
 * $Log: TermConnectInitialLoadingBC.java,v $
 * Revision 1.8  2017/06/19 01:24:41  t.tagashira
 * 製造レビュー＿コメント票（様式）V4 - 初期ロード関連.xlsのNo.32-33の反映
 *
 */
