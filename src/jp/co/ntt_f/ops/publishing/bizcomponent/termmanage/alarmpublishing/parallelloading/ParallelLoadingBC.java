package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.parallelloading;

import java.util.Set;
import java.util.Iterator;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
// CWK2-0048SP 追加行
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.InputChecker;
// CWK2-0048SP 追加行
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalBO;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.initialloadingaction.InitialLoadingStartBO;
import jp.co.ntt_f.ops.message.eis.node.InitialLoadingEisBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingCommunicationBC;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction.InitialLoadingBO;
import jp.co.ntt_f.ops.publishing.common.constants.InitialLoadingModeConstants;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingFunctionIdConstants;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingFunctionNameConstants;
import jp.co.ntt_f.ops.publishing.common.services.station.AlarmPublisherManager;
import jp.co.ntt_f.ops.publishing.common.services.station.InitialLoadingManager;

/**
 * <p>[概 要] 初期ロード並列処理機能のコンポーネントクラスです。</p>
 * <p>[詳 細] 初期ロード配信するサーバを検索し、対象サーバにマルチキャストします。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2006/04/06 CWK2-0048SP 対応。<br>
 *            2006/04/10 CWK2-0093SI4 対応。<br>
 *            2017/12/13 CWIII-0524SI 対応。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 笹本 雅也
 * @author 2006/4/6 西田 淳 CWK2-0048SP 性能改善
 * @author 2006/4/10 大藪 有理 CWK2-0093SI4 バグ修正
 * @author 2017/12/13 飯島 健一 CWIII-0524SI 対応
 * @see AbstractPublishingCommunicationBC
 */
public final class ParallelLoadingBC extends AbstractPublishingCommunicationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(ParallelLoadingBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "初期ロード並列処理";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ParallelLoadingBC() {
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public ParallelLoadingBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(getFunctionName() + "開始");
        }

        // 初期ロード要求電文を取得
        InitialLoadingEisBO message = (InitialLoadingEisBO)context.get(IEisMessage.RECEIVED_MESSAGE_KEY);
        int loadUserKbnCd = message.getLoadUserKbnCd().getValue();
        String loadTermId = message.getLoadTermId().getValue();

        AlarmPublisherManager publishManager = AlarmPublisherManager.getInstance();
        // CWIII-0524SI 修正行
        //Set hashset = publishManager.keySet();
        Set hashset = publishManager.keySet(message.getOpcSbtCd().getValue());
        Iterator iterator = hashset.iterator();

        String termId;
        int userKbnCd = 0;

// CWK2-0048SP 追加開始
        // コネクションを取得します。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
// CWK2-0048SP 追加終了

//        // 初期ロード要求端末のユーザ区分ＣＤが統制措置者端末の場合
//        if (loadUserKbnCd == UserDivCdConstants.REGULATION_TERMINAL_USER) {
//
//            while (iterator.hasNext()) {
//
//                termId = (String)iterator.next();
//                userKbnCd = publishManager.getUserkbnCd(termId);
//
//                // 統制措置者端末の対象設定の場合、対象統制端末のみ初期ロードする。
//                if (InputChecker.necessityCheck(loadTermId)) {
//
//                    if (termId.equals(loadTermId) && userKbnCd == loadUserKbnCd) {
//// CWK2-0048SP 修正開始
////                        addInitLoadRequest(context, termId);
//                        TerminalBO termBO = getTermInfo(conn, termId, userKbnCd);
//                        addInitLoadRequest(context, termBO);
//// CWK2-0048SP 修正終了
//                        break;
//                    }
//
//                // 上記以外の場合、全監視・統制措置者を初期ロードする
//                } else {
//
//                    if (userKbnCd == UserDivCdConstants.MONITORING_TERMINAL_USER
//                            || userKbnCd == UserDivCdConstants.REGULATION_TERMINAL_USER) {
//// CWK2-0048SP 修正開始
////                      addInitLoadRequest(context, termId);
//                        TerminalBO termBO = getTermInfo(conn, termId, userKbnCd);
//                        addInitLoadRequest(context, termBO);
//// CWK2-0048SP 修正終了
//                    }
//
//                }
//
//            }
//
//        // 初期ロード要求端末のユーザ区分ＣＤが災対・情報表示・お客様監視かお客様端末の場合、
//        // 端末管理ＩＤとユーザ区分ＣＤに該当する端末のみを初期ロードする
//        } else {
//
//            while (iterator.hasNext()) {
//
//                termId = (String)iterator.next();
//                userKbnCd = publishManager.getUserkbnCd(termId);
//
//                if (termId.equals(loadTermId) && userKbnCd == loadUserKbnCd) {
//// CWK2-0048SP 修正開始
////                    addInitLoadRequest(context, termId);
//                    TerminalBO termBO =  getTermInfo(conn, termId, userKbnCd);
//                    addInitLoadRequest(context, termBO);
//// CWK2-0048SP 修正終了
//                    break;
//                }
//            }
//
//        }

// CWK2-0093SI4 修正開始
        // 端末管理IDが設定されている場合、端末管理ＩＤとユーザ区分ＣＤに該当する端末のみを初期ロードする。
        if (InputChecker.necessityCheck(loadTermId)) {

            if (MHH.isDebug()) {
                MHH.debug("端末管理ＩＤ：" + loadTermId + "、ユーザ区分ＣＤ：" + loadUserKbnCd +  "の端末に対して初期ロードします。");
            }

            while (iterator.hasNext()) {

                termId = (String)iterator.next();
                userKbnCd = publishManager.getUserkbnCd(termId);

                if (termId.equals(loadTermId) && userKbnCd == loadUserKbnCd) {

                    TerminalBO termBO =  getTermInfo(conn, termId, userKbnCd);
                    addInitLoadRequest(context, termBO);
                    break;

                }
            }
        // 端末管理IDが設定されていない場合、全ての監視端末と統制措置者端末を初期ロードする。
        } else {

            if (MHH.isDebug()) {
                MHH.debug("全ての監視端末と統制措置者端末に対して初期ロードします。");
            }

            while (iterator.hasNext()) {

                termId = (String)iterator.next();
                userKbnCd = publishManager.getUserkbnCd(termId);

                if (userKbnCd == UserDivCdConstants.MONITORING_TERMINAL_USER
                        || userKbnCd == UserDivCdConstants.REGULATION_TERMINAL_USER) {

                    TerminalBO termBO = getTermInfo(conn, termId, userKbnCd);
                    addInitLoadRequest(context, termBO);

                }
            }
        }
// CWK2-0093SI4 修正終了

        if (MHH.isDebug()) {
            MHH.debug(getFunctionName() + "終了");
        }

    }

    /**
     * <p>[概 要] 初期ロード管理機能に要求を追加し、初期ロード開始通知を送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  context 共有オブジェクト格納オブジェクト
     * @param termInfo 端末情報
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
// CWK2-0048SP 修正開始
//    private void addInitLoadRequest(BusinessComponentContext context, TerminalBO termId)
//        throws BusinessComponentException {
    private void addInitLoadRequest(BusinessComponentContext context, TerminalBO termInfo)
        throws BusinessComponentException {
// CWK2-0048SP 修正終了

// CWK2-0048SP 追加行
        String termId = termInfo.getTermId();

        InitialLoadingManager pallarelloaderManager = InitialLoadingManager.getInstance();

        InitialLoadingBO bo = new InitialLoadingBO();
        bo.setLoadMode(InitialLoadingModeConstants.NORMAL);
        bo.setTermId(termId);
// CWK2-0048SP 追加行
        bo.setKansiFlg(termInfo.getKansiFlg());
        context.put(InitialLoadingManager.LOAD_BO, bo);

// CWK2-0048SP 追加開始
        if (MHH.isDebug()) {
            MHH.debug(getFunctionName() + "：初期ロード情報:" + bo);
        }
// CWK2-0048SP 追加終了

        try {
// CWK2-0048SP 削除行
//            pallarelloaderManager.startInitialLoading(context);

            // 初期ロード開始通知を送信します。
            DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();

            InitialLoadingStartBO message = new InitialLoadingStartBO();
            message.setClientId(termId);
            message.setOpcSbtCd(dscProxy.getPrimaryOpcSbtCd());
            message.setSenderFunctionId(PublishingFunctionIdConstants.PARALLEL_LOADER);
            message.setSenderFunctionName(PublishingFunctionNameConstants.PARALLEL_LOADER);
            message.setSenderIpAddress(AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS));
// CWK2-0048SP 追加行
            message.setKansiFlg(termInfo.getKansiFlg());

            sendSpecificTerminal(termId, message);

// CWK2-0048SP 追加開始
            if (MHH.isDebug()) {
                MHH.debug("初期ロード開始通知電文：" + message);
            }
            pallarelloaderManager.startInitialLoading(context);
// CWK2-0048SP 追加終了

        } catch (EscapeBusinessComponentException escEx) {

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
 * $Log$
 */
