package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termdisconnect;

import java.sql.SQLException;
import java.util.ArrayList;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
//CWK2-0093SI4 修正開始
//import jp.co.ntt_f.ops.base.message.eis.items.node.TermId;
//CWK2-0093SI4 修正終了
import jp.co.ntt_f.ops.base.message.eis.items.node.UserKbnCd;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
// CWK2-0135SP 削除行
//import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalBO;
// CWK2-0135SP 削除行
//import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.KansipCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoKakuninFlgConstants;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.TermPosCdConstants;
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
import jp.co.ntt_f.ops.common.constants.KTermSbtConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.publishingdisconnect.PublishingDisconnectBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.healthcheck.HealthCheckManager;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing.AlarmPublisherBC;
import jp.co.ntt_f.ops.publishing.common.bizcomponent.updatepublishinginfo.RemakeKtermKoAreaBC;
import jp.co.ntt_f.ops.publishing.common.services.station.AlarmPublisherManager;
import jp.co.ntt_f.ops.publishing.common.services.station.InitialLoadingManager;
import jp.co.ntt_f.ops.publishing.common.services.station.InitialLoadingTermInfo;
// CWK2-0135SP 削除行
//import jp.co.ntt_f.ops.publishing.common.services.db.SelectManyMaskHistoryDAO;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.publishing.common.services.db.SelectTermDAO;
import jp.co.ntt_f.ops.publishing.common.services.db.SelectTermNoLockDAO;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.ctrlexclus.CtrlExclusBC;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.ctrlexclus.CtrlExclusBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.messagenotice.MessageNoticeRequestBC;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.messagenotice.MessageNoticeBO;
// CWK2-0135SP 削除行
//import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.severedestruction.SevereDestructionManager;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.sparetermchangerequest.SpareTermChangeRequestBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.sparetermchangerequest.SpareTermChangeRequestBC;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing.InitLoadBilAlarmAccumulaterManager;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingrequest.InitialLoadingRequestBC;
// CWK2-0135SP 削除開始
//import jp.co.ntt_f.ops.publishing.bizcomponent.support.supporthistory.supporthistory.ManyMaskInfoBO;
//import jp.co.ntt_f.ops.publishing.bizcomponent.support.supporthistory.supporthistory.ManyMaskInfoListBO;
// CWK2-0135SP 削除終了

/**
 * <p>[概 要] 端末切断処理のコンポーネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2006/04/05 CWK2-0093SI4 対応。
 *            2006/04/21 CWK2-0135SP 対応。
 *            2006/12/13 CWK2-0025 S後 対応。
 *            2006/12/20 v2_2-31 変更
 *            2010/07/15 故障管理ID：0001193 対応
 *            2017/06/07 III-V1-5-1 変更</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.5 $</p>
 * @author 戸谷 孝太郎
 * @author 2006/4/5 大藪 有理 CWK2-0093SI4 バグ修正
 * @author 2006/4/21 西田 淳 CWK2-0135SP 性能改善
 * @author 2006/12/13 野崎 啓史 CWK2-0025 S後 故障対応
 * @author 2006/12/20 山田 直樹 v2_2-31変更
 * @author 2010/07/15 方  頴慧 故障管理ID：0001193 修正
 * @author 2017/06/07 田頭 翼 III-V1-5-1 変更
 * @see AbstractPublishingBC
 */
public final class TermDisconnectBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TermDisconnectBC.java,v 1.5 2017/07/06 07:19:02 t.tagashira Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "端末切断処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(TermDisconnectBC.class);

    /**
     * コネクションです。
     */
    //CWK2-0093SI4 修正開始
    //private DBConnection conn;
    private DBConnection conn = null;
    //CWK2-0093SI4 修正終了

    // III-V1-5-1 追加開始
    /**
     * プライマリコネクションです。
     */
    private DBConnection eastConn = null;

    /**
     * セカンダリコネクションです。
     */
    private DBConnection westConn = null;
    
    /**
     * 東西OPC識別コードです。
     */
    private int opcSbtCd;
    // III-V1-5-1 追加終了

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "TermDisconnectBC";

    /**
     * ヒント句 (DELETE) です。
     */
    private static final String HINT_DEL =
        DBUtil.createDelHintComment(PGNAME);

// CWK2-0135SP 削除開始
//    /**
//     * 多発警報設定の解除情報を取得するキーです。
//     */
//    public static final String CANCEL_CHATTERING_INFO_DISCONNECT = "CANCEL_CHATTERING_INFO_DISCONNECT";
// CWK2-0135SP 削除終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public TermDisconnectBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] 端末切断処理を実行します。</p>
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

        // コネクションの取得
        conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        // III-V1-5-1 追加開始
        eastConn = (DBConnection)context.get(EAST_DB_CONNECTION_KEY);
        westConn = (DBConnection)context.get(WEST_DB_CONNECTION_KEY);
        // III-V1-5-1 追加終了

        // 電文を解析
        PublishingDisconnectBO reqMessage = (PublishingDisconnectBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        // 端末管理を検索
        TerminalBO termInfo = selectTerm(reqMessage);

        // 端末配信機能を削除
        AlarmPublisherManager publishManager = AlarmPublisherManager.getInstance();
        AlarmPublisherBC publisher = publishManager.getAlarmPublisher(reqMessage.getTermId());
        // III-V1-5-1 追加開始
        // 端末配信機能を削除する前に端末の東西OPC識別コードを取得
        AlarmPublisherManager publisherManager = AlarmPublisherManager.getInstance();
        opcSbtCd = publisherManager.getOpcSbtCd(reqMessage.getTermId());
        // III-V1-5-1 追加終了
        publishManager.removeAlarmPublisher(reqMessage.getTermId());
        publisher = null;

        // 実行待ちの初期ロード要求がない場合は、初期ロード管理機能を削除
        InitialLoadingManager pallarelloaderManager = InitialLoadingManager.getInstance();
        InitialLoadingTermInfo info = pallarelloaderManager.getInitialLoadingTermInfo(reqMessage.getTermId());
        if (!info.getDuringLoadFlag()) {
            pallarelloaderManager.removeTermId(reqMessage.getTermId());
        }

        // ヘルスチェック機能を削除
        HealthCheckManager healthCheckManager = HealthCheckManager.getInstance();
        healthCheckManager.removeHealthCheckClient(reqMessage.getTermId());

        // 初期ロード中ビル警報蓄積機能を削除
        InitLoadBilAlarmAccumulaterManager accumulaterManager = InitLoadBilAlarmAccumulaterManager.getInstance();
        accumulaterManager.remove(reqMessage.getTermId());


        // 統制端末の場合
        if (termInfo.getTermSbt() == UserDivCdConstants.REGULATION_TERMINAL_USER) {
            if (MHH.isDebug()) {
                MHH.debug(getFunctionName() + "排他制御を解除");
            }
            // 排他制御を解除
            cancelCtrl(context, reqMessage, termInfo);
        }

// CWK2-0135SP 削除開始
//        // 多発警報設定の解除情報を検索
//        SevereDestructionManager manager = SevereDestructionManager.getInstance();
//        if (manager.getGekijinFlg() == GekijinFlgConstants.USUALLY_OPERATION) {
//            getChattering(reqMessage);
//        }
// CWK2-0135SP 削除終了

        // 多発警報設定を削除
        deleteChattering(reqMessage);

        // 端末管理を更新
        updateTerm(reqMessage, termInfo);

        // CWK2-0025S後 追加開始
        // 予備端末の場合
        if (termInfo.getKtermSbt() == KTermSbtConstants.SPARE) {
            updateSpareTermCd(conn, termInfo.getTermId());
        }
        // CWK2-0025S後 追加終了

        // 配信サーバ・接続管理を削除
        deleteDelyTerm(reqMessage);

        // 監視端末種別が「監視端末」で且つ、個別監視端末の場合
        if (termInfo.getKtermSbt() == KTermSbtConstants.MONITORING
                && termInfo.getKansiFlg() == KansiFlagConstants.INDIVIDUAL) {
            if (MHH.isDebug()) {
                MHH.debug(getFunctionName() + " 業務統合チェック");
            }

            SelectClause selClause = new SelectClause();
            HintClause hintClause = new HintClause();
            WhereClause where = new WhereClause();

            //故障端末が業務統合端末かどうかのチェック
            int kakuninCount = 0;
            // 項目
            selClause.column("A_KEIHO_KAKUNIN_FLG");
            // 検索条件
            where.intColumn("A_KEIHO_KAKUNIN_FLG").equal(KeihoKakuninFlgConstants.FLAG_ON);
            where.stringColumn("A_TERM_ID").equal(termInfo.getTermId());
            where.stringColumn("A_KANSIP_CD").equal(KansipCdConstants.USINGPATTERN);
            // 業務統合端末チェック検索処理
            try {
                kakuninCount = SimpleSQLExecuter.select(conn, "E_KNS_KEI_KBN", selClause,
                            where, hintClause).size();
            } catch (SQLException e) {
                throw new BusinessComponentException(e.getMessage(), e);
            }

            if (kakuninCount > 0) {
                if (MHH.isDebug()) {
                    MHH.debug(getFunctionName() + " 予備端末切替機能 起動");
                }
                // 予備端末切替要求
                spareTermChangeRequest(termInfo);
            }
        }

        // 監視端末種別が「ピンポイント」で且つ、個別監視端末の場合
        if (termInfo.getKtermSbt() == KTermSbtConstants.PINPOINT
                && termInfo.getKansiFlg() == KansiFlagConstants.INDIVIDUAL) {

            //v2_2-31追加開始
            //メッセージを通知する
            MessageNoticeBO bo = new MessageNoticeBO();
            bo.setNoticeMessageId("CB23009");

            String[] messageValues = {termInfo.getTermNm(), termInfo.getIpAddress()};
            bo.setNoticeMessageValues(messageValues);
            context.put(MessageNoticeBO.NOTICE_MESSAGE_KEY, bo);
            // III-V1-5-1 追加行
            context.put(OPC_SBT_CD_KEY, new Integer(opcSbtCd));

            MessageNoticeRequestBC messagebc = new MessageNoticeRequestBC(context);
            messagebc.action();
            //v2_2-31追加終了

            // 監視端末用配信情報更新機能
            RemakeKtermKoAreaBC initKobetuArea = new RemakeKtermKoAreaBC(context);
            initKobetuArea.action();

            // 初期ロード要求機能
            //CWK2-0093SI4 修正開始
            //context.put(InitialLoadingRequestBC.LOAD_REQ_TERM_ID, new TermId(reqMessage.getTermId()));
            //context.put(InitialLoadingRequestBC.LOAD_REQ_USERKBN_CD,
            //        new UserKbnCd(UserDivCdConstants.REGULATION_TERMINAL_USER));
            context.put(InitialLoadingRequestBC.LOAD_REQ_USERKBN_CD,
                    new UserKbnCd(reqMessage.getUserKbnCd()));
            //CWK2-0093SI4 修正終了
            InitialLoadingRequestBC initLoadRequest = new InitialLoadingRequestBC(context);
            initLoadRequest.action();
        }

        // お客様監視端末、もしくはお客様端末の場合
        if (termInfo.getTermSbt() == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER
                || termInfo.getTermSbt() == UserDivCdConstants.CUSTOMER_USER) {

            // 通知メッセージを設定
            MessageNoticeBO bo = new MessageNoticeBO();
            if (termInfo.getTermSbt() == UserDivCdConstants.CUSTOMER_USER) {
                bo.setNoticeMessageId("CB23006");

            } else {
                bo.setNoticeMessageId("CB23007");
            }
            String[] messageValues = {termInfo.getTermNm(), termInfo.getIpAddress()};
            bo.setNoticeMessageValues(messageValues);

            // 配信SVメッセージ通知機能
            context.put(MessageNoticeBO.NOTICE_MESSAGE_KEY, bo);
            // III-V1-5-1 追加行
            context.put(OPC_SBT_CD_KEY, new Integer(opcSbtCd));
            MessageNoticeRequestBC noticeReq = new MessageNoticeRequestBC(context);
            noticeReq.action();
        }

        //v2_2-31追加開始
        //監視端末種別が予備端末の場合
        if (termInfo.getKtermSbt() == KTermSbtConstants.SPARE) {
            //メッセージを通知する。
            MessageNoticeBO bo = new MessageNoticeBO();

            //端末状態(監視中、非監視中)によってメッセージを振り分け
            if (termInfo.getTermPosCd() == TermPosCdConstants.INDIVIDUAL) {
                bo.setNoticeMessageId("CB23010");
            } else if (termInfo.getTermPosCd() == TermPosCdConstants.BASIC) {
                bo.setNoticeMessageId("CB23011");
            }

            String[] messageValues = {termInfo.getTermNm(), termInfo.getIpAddress()};
            bo.setNoticeMessageValues(messageValues);
            context.put(MessageNoticeBO.NOTICE_MESSAGE_KEY, bo);
            // III-V1-5-1 追加行
            context.put(OPC_SBT_CD_KEY, new Integer(opcSbtCd));

            MessageNoticeRequestBC messagebc = new MessageNoticeRequestBC(context);
            messagebc.action();

        }
        //v2_2-31追加終了

        if (MHH.isDebug()) {
            MHH.debug("End " + this.getClass().getName());
        }
    }

    /**
     * <p>[概 要] 端末管理を検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMessage 要求電文
     * @return 端末情報
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private TerminalBO selectTerm(PublishingDisconnectBO reqMessage)
            throws BusinessComponentException {

        // 検索パラメータを設定
        TerminalBO param = new TerminalBO();

        param.setTermId(reqMessage.getTermId());
        param.setTermSbt(reqMessage.getUserKbnCd());

        ArrayList resultAl = null;
        TerminalBO termInfo = null;

        // 端末管理を検索
        AbstractSelectDAO selTerm = null;
        // 故障管理ID：0001193 修正開始
        //int userKbn = reqMessage.getUserKbnCd();
        // 監視端末、もしくは統制端末の場合行ロックは行わない。
        //if (userKbn == UserDivCdConstants.MONITORING_TERMINAL_USER
        //        || userKbn == UserDivCdConstants.REGULATION_TERMINAL_USER) {
        //    selTerm = new SelectTermNoLockDAO(FUNCTION_NAME, reqMessage.getPersonalUserName());
        //} else {
        //    selTerm = new SelectTermDAO(FUNCTION_NAME, reqMessage.getPersonalUserName());
        //}

        // 端末管理検索の行ロックは行わない。
        selTerm = new SelectTermNoLockDAO(FUNCTION_NAME, reqMessage.getPersonalUserName());
        // 故障管理ID：0001193 修正終了
        try {
            resultAl = (ArrayList)selTerm.select(conn, param);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        if (resultAl.size() > 0) {
            termInfo = (TerminalBO)resultAl.get(0);

        } else {
            throw new BusinessComponentException(null);
        }

        return termInfo;
    }

    /**
     * <p>[概 要] 排他制御を解除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共通コンテキスト
     * @param reqMessage 要求電文
     * @param termInfo 端末情報
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void cancelCtrl(BusinessComponentContext context, PublishingDisconnectBO reqMessage, TerminalBO termInfo)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // 排他制御情報を設定
        CtrlExclusBO ctrlExclusInfo = new CtrlExclusBO();
        ctrlExclusInfo.setProcCd(CtrlExclusBO.CANCELPROC);
        ctrlExclusInfo.setTermId(termInfo.getTermId());
        ctrlExclusInfo.setOpcSbtCd(reqMessage.getOpcSbtCd());
        ctrlExclusInfo.setRecUpdateId(reqMessage.getPersonalUserId());

        CtrlExclusBC ctrlExclusctrlExclusRegulationBC = new CtrlExclusBC(context);

        // 監視端末の排他を解除
        ctrlExclusInfo.setGamenCd(CtrlExclusBC.CTRLEXCLUS);
        context.put(CtrlExclusBO.CTRLEXCLUS, ctrlExclusInfo);

        ctrlExclusctrlExclusRegulationBC.action();


        // 監視端末の排他を解除
        ctrlExclusInfo.setGamenCd(CtrlExclusBC.CTRLEXCLUSCUST);
        context.put(CtrlExclusBO.CTRLEXCLUS, ctrlExclusInfo);

        ctrlExclusctrlExclusRegulationBC.action();
    }

    /**
     * <p>[概 要] 対応履歴に多発警報設定解除情報を登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0135SP対応により削除。</p>
     * @param reqMessage 要求電文
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
//    private void getChattering(PublishingDisconnectBO reqMessage)
//            throws BusinessComponentException {
//
//        // 多発警報設定を検索
//        TerminalBO param = new TerminalBO();
//        param.setTermId(reqMessage.getTermId());
//        param.setTermSbt(reqMessage.getUserKbnCd());
//
//        ArrayList resultAl;
//        SelectManyMaskHistoryDAO selManyMaskHistory
//                = new SelectManyMaskHistoryDAO(FUNCTION_NAME, reqMessage.getPersonalUserId());
//        try {
//            resultAl = (ArrayList)selManyMaskHistory.select(conn, param);
//
//        } catch (SQLException sqlEx) {
//            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
//        }
//
//        // 多発警報設定の解除情報を編集
//        int size = resultAl.size();
//
//        if (size > 0) {
//            ManyMaskInfoListBO manyMaskInfoList = new ManyMaskInfoListBO();
//            ManyMaskInfoBO manyMaskInfo;
//
//            for (int i = 0; i < size; i++) {
//                manyMaskInfo = (ManyMaskInfoBO)resultAl.get(i);
//
//                manyMaskInfo.setUserId(reqMessage.getPersonalUserId());
//                manyMaskInfo.setUserKbnCd(reqMessage.getUserKbnCd());
//                manyMaskInfo.setSetKaiFlg(0);
//
//                manyMaskInfoList.addList(manyMaskInfo);
//            }
//
//            DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
//            manyMaskInfoList.setOpcSbtCd(dscProxy.getPrimaryOpcSbtCd());
//
//            getBusinessComponentContext().put(
//                    CANCEL_CHATTERING_INFO_DISCONNECT, manyMaskInfoList);
//        }
//    }
    /**
     * <p>[概 要] 多発警報設定を削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMessage 要求電文
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void deleteChattering(PublishingDisconnectBO reqMessage) throws BusinessComponentException {

        HintClause hintClause = new HintClause();
        hintClause.setComment(HINT_DEL);

        WhereClause where = new WhereClause();
        where.stringColumn("A_TERM_ID").equal(reqMessage.getTermId());

        try {
            // III-V1-5-1 修正開始
            // SimpleSQLExecuter.delete(conn, "E_CHATTERING", where, hintClause);
            if (opcSbtCd == OpsSbtCdConstants.OTHERS) {
                SimpleSQLExecuter.delete(eastConn, "E_CHATTERING", where, hintClause);
                SimpleSQLExecuter.delete(westConn, "E_CHATTERING", where, hintClause);
            } else {
                SimpleSQLExecuter.delete(conn, "E_CHATTERING", where, hintClause);
            }
            // III-V1-5-1 修正終了

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 端末管理を更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMessage 要求電文
     * @param termInfo 端末情報
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void updateTerm(PublishingDisconnectBO reqMessage, TerminalBO termInfo)
            throws BusinessComponentException {

        TerminalBO updateTermInfo = new TerminalBO();

        updateTermInfo.setTermId(reqMessage.getTermId());
        updateTermInfo.setTermSbt(reqMessage.getUserKbnCd());
        if (termInfo.getKansiFlg() == KansiFlagConstants.INDIVIDUAL) {
            updateTermInfo.setTermPosCd(TermPosCdConstants.TROUBLE);

        } else {
            updateTermInfo.setTermPosCd(TermPosCdConstants.SUSPENSION);
        }
        updateTermInfo.setRecUpdateId(reqMessage.getPersonalUserId());

        UpdateTermDAO updTerm = new UpdateTermDAO(FUNCTION_NAME, reqMessage.getPersonalUserId());
        try {
            // III-V1-5-1 修正開始
            // updTerm.update(conn, updateTermInfo);
          if (opcSbtCd == OpsSbtCdConstants.OTHERS) {
              updTerm.update(eastConn, updateTermInfo);
              updTerm.update(westConn, updateTermInfo);
          } else {
              updTerm.update(conn, updateTermInfo);
          }
          // III-V1-5-1 修正終了

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }
    }

    /**
     * <p>[概 要] 配信サーバ・接続管理より、端末を削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMessage 要求電文
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void deleteDelyTerm(PublishingDisconnectBO reqMessage)
            throws BusinessComponentException {

        HintClause hintClause = new HintClause();
        WhereClause where = new WhereClause();

        where.clear();
        hintClause.clear();
        hintClause.setComment(HINT_DEL);

        where.stringColumn("A_TERM_ID").equal(reqMessage.getTermId());

        try {
            // III-V1-5-1 修正開始
            // SimpleSQLExecuter.delete(conn, "E_DELY_TERM", where, hintClause);
            if (opcSbtCd == OpsSbtCdConstants.OTHERS) {
                SimpleSQLExecuter.delete(eastConn, "E_DELY_TERM", where, hintClause);
                SimpleSQLExecuter.delete(westConn, "E_DELY_TERM", where, hintClause);
            } else {
                SimpleSQLExecuter.delete(conn, "E_DELY_TERM", where, hintClause);
            }
            // III-V1-5-1 修正終了
        } catch (SQLException e) {
                throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 予備端末切替要求を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param termInfo 端末情報
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void spareTermChangeRequest(TerminalBO termInfo)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // 予備端末切替要求情報を設定
        SpareTermChangeRequestBO spareTermChangeInfo = new SpareTermChangeRequestBO();

        spareTermChangeInfo.setSpareChangeTermId(termInfo.getTermId());
        spareTermChangeInfo.setSpareChangeUserKbnCd(termInfo.getTermSbt());
        spareTermChangeInfo.setSpareChangeIpAddress(termInfo.getIpAddress());
        spareTermChangeInfo.setSpareChangeTermNm(termInfo.getTermNm());

        getBusinessComponentContext().put(SpareTermChangeRequestBO.SPARE_TERM_CHANGE_KEY, spareTermChangeInfo);

        // III-V1-5-1 追加行
        getBusinessComponentContext().put(OPC_SBT_CD_KEY, new Integer(opcSbtCd));

        // 予備端末切替要求
        SpareTermChangeRequestBC spareTermChangeRequest = new SpareTermChangeRequestBC(getBusinessComponentContext());
        spareTermChangeRequest.action();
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
 * $Log: TermDisconnectBC.java,v $
 * Revision 1.5  2017/07/06 07:19:02  t.tagashira
 * コネクション固定箇所を修正
 *
 */
