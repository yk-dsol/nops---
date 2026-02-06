package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.healthcheck;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

import javax.jms.JMSException;
import javax.naming.NamingException;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.services.clientnotification.socket.SocketCommunicationManagerController;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
//CWK2-0093SI4 修正開始
//import jp.co.ntt_f.ops.base.message.eis.items.node.TermId;
//CWK2-0093SI4 修正終了
import jp.co.ntt_f.ops.base.message.eis.items.node.UserKbnCd;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalBO;
// CWK2-0133SP 削除行
//import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.KTermSbtConstants;
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
import jp.co.ntt_f.ops.common.constants.KansipCdConstants;
//CWK2-0056FC2 追加行
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.TermPosCdConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoKakuninFlgConstants;
import jp.co.ntt_f.ops.common.constants.JmsConnectionFactoryConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
//CWK2-0056FC2 削除開始
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
//CWK2-0056FC2 削除終了
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.IDeleteDataAccessObject;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.message.mdb.equipinfoget.regintmeasreq.regintmeasreq.EndReqBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingCommunicationBC;
//CWK2-0133SP 削除開始
//import jp.co.ntt_f.ops.publishing.bizcomponent.support.supporthistory.supporthistory.ManyMaskInfoBO;
//import jp.co.ntt_f.ops.publishing.bizcomponent.support.supporthistory.supporthistory.ManyMaskInfoListBO;
//CWK2-0133SP 削除終了
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingrequest.InitialLoadingRequestBC;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.messagenotice.MessageNoticeBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.messagenotice.MessageNoticeRequestBC;
//CWK2-0133SP 削除行
//import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.severedestruction.SevereDestructionManager;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.sparetermchangerequest.SpareTermChangeRequestBC;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.sparetermchangerequest.SpareTermChangeRequestBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing.InitLoadBilAlarmAccumulaterManager;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.ctrlexclus.CtrlExclusBC;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.ctrlexclus.CtrlExclusBO;
//CWK2-0133SP 削除行
//import jp.co.ntt_f.ops.publishing.common.services.db.SelectManyMaskHistoryDAO;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.publishing.common.services.db.SelectTermDAO;
import jp.co.ntt_f.ops.publishing.common.services.db.SelectTermNoLockDAO;
import jp.co.ntt_f.ops.publishing.common.services.station.AlarmPublisherManager;
import jp.co.ntt_f.ops.publishing.common.services.station.InitialLoadingManager;
import jp.co.ntt_f.ops.publishing.common.services.station.InitialLoadingTermInfo;
import jp.co.ntt_f.ops.publishing.common.bizcomponent.updatepublishinginfo.RemakeKtermKoAreaBC;
import jp.co.ntt_f.ops.publishing.common.services.station.NotificationManager;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingFunctionIdConstants;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingFunctionNameConstants;

/**
 * <p>[概 要] ヘルスチェック管理機能端末異常監視のコンポーネントクラスです。</p>
 * <p>[詳 細] 各機能にて管理されている端末管理IDの削除、統制端末に対して予備端末切替要求報告
 *            メッセージの送信及び予備端末切替要求機能の実行をします。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2006/4/05 CWK2-0093SI4 対応。<br>
 *            2006/4/21 CWK2-0133SP 対応。<br>
 *            2006/6/13 CWK2-0126PT2 対応。<br>
 *            2006/6/26 CWK2-0185PT2 対応。<br>
 *            2006/8/7  CWK2-0056FC2 対応。<br>
 *            2006/12/13 CWK2-0025 S後 対応。<br>
 *            2006/12/20 v2_2-31 変更<br>
 *            2010/07/15 故障管理ID：0001193 対応<br>
 *            2017/06/13 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 笹本 雅也
 * @author 2006/4/5 大藪 有理 CWK2-0093SI4 バグ修正
 * @author 2006/4/21 西田 淳 CWK2-0133SP 性能改善
 * @author 2006/6/13 戸谷 孝太郎 CWK2-0126PT2 バグ修正
 * @author 2006/6/26 戸谷 孝太郎 CWK2-0185PT2 バグ修正
 * @author 2006/8/7  上間 祐芳 CWK2-0056FC2 メッセージ種別修正
 * @author 2006/12/13 野崎 啓史 CWK2-0025 S後 故障対応
 * @author 2006/12/20 山田 直樹 v2_2-31変更
 * @author 2010/07/15 方  頴慧 故障管理ID：0001193 修正
 * @author 2017/06/13 陳 ろ III-V1-5-1 変更。
 * @see AbstractPublishingCommunicationBC
 */
public final class HealthCheckManagerTroubleBC extends AbstractPublishingCommunicationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(HealthCheckManagerTroubleBC.class);

    /**
     * 実行機能IDです。
     */
    private static final String FUNCTION_ID = PublishingFunctionIdConstants.HEALTHCHECK_MANAGER;

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ヘルスチェック管理機能端末異常監視";

    /**
     * 端末管理IDコンテキスト格納用定義です。
     */
    public static final String CONTEXT_TERMID = "CONTEXT_TERMID";

    /**
     * SELECTヒント句です。
     */
    private String selectHintComment = DBUtil.createSelHintComment("HealthCheckManagerTroubleBC");

    /**
     * UPDATEヒント句です。
     */
    private String updateHintComment = DBUtil.createUpdHintComment("HealthCheckManagerTroubleBC");

    /**
     * DELETEヒント句です。
     */
    private String deleteHintComment = DBUtil.createDelHintComment("HealthCheckManagerTroubleBC");

// CWK2-0133SP 削除開始
//    /**
//     * 多発警報設定の解除情報を取得するキーです。
//     */
//    public static final String CANCEL_CHATTERING_INFO_HEALTH_CHECK_TROUBLE
//            = "CANCEL_CHATTERING_INFO_HEALTH_CHECK_TROUBLE";
// CWK2-0133SP 削除終了

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public HealthCheckManagerTroubleBC() {
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public HealthCheckManagerTroubleBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] ヘルスチェック管理機能端末異常監視を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/13 III-V1-5-1 変更。</p>
     * @param  context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // 端末を強制切断するために端末配信管理機能からＩＰアドレスを取得
        AlarmPublisherManager publishManager = AlarmPublisherManager.getInstance();
        String ipAddress = publishManager.getIpAddress((String)context.get(CONTEXT_TERMID));
        // CWK2-0056FC2 追加開始
        if (ipAddress == null) {
            if (MHH.isDebug()) {
                MHH.debug("ヘルスチェック管理機能端末異常監視実行時、IPアドレス取得失敗");
            }
            throw new EscapeBusinessComponentException();
        }
        // CWK2-0056FC2 追加終了
        SocketCommunicationManagerController scmc = new SocketCommunicationManagerController();
        scmc.disconnect(ipAddress);
        if (MHH.isDebug()) {
            MHH.debug(getFunctionName() + " 端末" + (String)context.get(CONTEXT_TERMID) + "をサーバから切断しました。");
        }

        // コネクションの取得
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        // III-V1-5-1 追加開始
        DBConnection eastConn = (DBConnection)context.get(EAST_DB_CONNECTION_KEY);
        DBConnection westConn = (DBConnection)context.get(WEST_DB_CONNECTION_KEY);
        // III-V1-5-1 追加終了

        // III-V1-5-1 変更開始
        //DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        //int opcSbtCd = dscProxy.getPrimaryOpcSbtCd();
        int opcSbtCd = ((Integer)context.get(OPC_SBT_CD_KEY)).intValue();
        // III-V1-5-1 変更終了

        // ヘルスチェック管理機能より端末情報を削除
        HealthCheckManager healthCheckManager = HealthCheckManager.getInstance();
        healthCheckManager.removeHealthCheckClient((String)context.get(CONTEXT_TERMID));

        // 実行待ちの初期ロード要求がない場合は、初期ロード管理機能を削除
        InitialLoadingManager pallarelloaderManager = InitialLoadingManager.getInstance();
        InitialLoadingTermInfo info =
            pallarelloaderManager.getInitialLoadingTermInfo((String)context.get(CONTEXT_TERMID));
        if (!info.getDuringLoadFlag()) {
            pallarelloaderManager.removeTermId((String)context.get(CONTEXT_TERMID));
        }

        // 端末配信管理機能よりユーザ区分を取得
        TerminalBO param = new TerminalBO();
        int userkbn = publishManager.getUserkbnCd((String)context.get(CONTEXT_TERMID));
        //CWK2-0056FC2 追加開始
        if (userkbn == NullValueConstants.INT_NULL) {
            if (MHH.isDebug()) {
                MHH.debug("ヘルスチェック管理機能端末異常監視実行時、ユーザ区分CD取得失敗");
            }
            throw new EscapeBusinessComponentException();
        }
        //CWK2-0056FC2 追加終了
        param.setTermId((String)context.get(CONTEXT_TERMID));
        param.setTermSbt(userkbn);

        // 端末配信管理機能より端末情報を削除
        publishManager.removeAlarmPublisher((String)context.get(CONTEXT_TERMID));

        // 初期ロード中ビル警報蓄積管理機能より端末情報を削除
        InitLoadBilAlarmAccumulaterManager accumulaterManager = InitLoadBilAlarmAccumulaterManager.getInstance();
        accumulaterManager.remove((String)context.get(CONTEXT_TERMID));


        ArrayList resultAl = new ArrayList();
        TerminalBO termInfo = null;

        // 端末管理を検索
        AbstractSelectDAO selTerm = null;
        // 故障管理ID：0001193 修正開始
        // 監視端末、もしくは統制端末の場合行ロックは行わない。
        //if (userkbn == UserDivCdConstants.MONITORING_TERMINAL_USER
        //        || userkbn == UserDivCdConstants.REGULATION_TERMINAL_USER) {
        //    selTerm = new SelectTermNoLockDAO(FUNCTION_NAME, null);
        //} else {
        //    selTerm = new SelectTermDAO(FUNCTION_NAME, null);
        //}

        // 端末管理検索の行ロックは行わない。
        selTerm = new SelectTermNoLockDAO(FUNCTION_NAME, null);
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

        // 配信サーバ・接続端末管理より、接続情報を削除
        IDeleteDataAccessObject deleteDAO = new DeleteDelyTermDAO(null);

        try {
            // III-V1-5-1 変更開始
            //deleteDAO.delete(conn, termInfo);
            if (userkbn == UserDivCdConstants.MONITORING_TERMINAL_USER
                    || userkbn == UserDivCdConstants.REGULATION_TERMINAL_USER) {
                deleteDAO.delete(conn, termInfo);
            } else {
                // 監視・統制措置端末以外の場合、東西両方の配信サーバ・接続端末管理の接続情報を削除
                deleteDAO.delete(eastConn, termInfo);
                deleteDAO.delete(westConn, termInfo);
            }
            // III-V1-5-1 変更終了
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        SelectClause selClause = new SelectClause();
        UpdateClause updClause = new UpdateClause();
        HintClause hintClause = new HintClause();
        WhereClause where = new WhereClause();

        // 他配信サーバとの接続有無を検索
        int resultcount = 0;
        hintClause.setComment(selectHintComment);

        selClause.clear();
        selClause.column("A_TERM_ID");

        where.clear();
        where.stringColumn("A_TERM_ID").equal((String)context.get(CONTEXT_TERMID));

        try {
            // III-V1-5-1 変更開始
            //resultcount = SimpleSQLExecuter.select(
                    //conn, "E_DELY_TERM", selClause, where, hintClause).size();
            if (userkbn == UserDivCdConstants.MONITORING_TERMINAL_USER
                    || userkbn == UserDivCdConstants.REGULATION_TERMINAL_USER) {
                resultcount = SimpleSQLExecuter
                        .select(conn, "E_DELY_TERM", selClause, where, hintClause).size();
            } else {
                resultcount = SimpleSQLExecuter
                        .select(eastConn, "E_DELY_TERM", selClause, where, hintClause)
                        .size();
            }
            // III-V1-5-1 変更終了
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (resultcount == 0) {
            // 終了要求電文を作成
            EndReqBO endReqMessage = new EndReqBO();

            endReqMessage.setClientId((String)context.get(CONTEXT_TERMID));
            endReqMessage.setOpcSbtCd(opcSbtCd);
            endReqMessage.setTermId((String)context.get(CONTEXT_TERMID));
            endReqMessage.setSenderFunctionId(PublishingFunctionIdConstants.HEALTHCHECK_MANAGER);
            endReqMessage.setSenderFunctionName(PublishingFunctionNameConstants.HEALTHCHECK_MANAGER);
            endReqMessage.setSenderIpAddress(AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS));

            // 個人ユーザIDを取得
            hintClause.clear();
            hintClause.setComment(selectHintComment);

            selClause.clear();
            selClause.column("A_KOJIN_USER_ID");

            where.clear();
            where.stringColumn("A_TERM_ID").equal((String)context.get(CONTEXT_TERMID));

            String userId = null;
            try {
                Iterator it = SimpleSQLExecuter.select(
                        conn, "E_KOJIN_USER", selClause, where, hintClause).iterator();

                if (it.hasNext()) {
                    userId = (String)(((HashMap)it.next()).get("A_KOJIN_USER_ID"));
                }

            } catch (SQLException sqlEx) {
                throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
            }

            // 個人ユーザIDが取得できなかった場合
            if (userId == null) {
                hintClause.clear();
                hintClause.setComment(selectHintComment);

                selClause.clear();
                selClause.column("A_USER_ID");

                where.clear();
                where.stringColumn("A_TERM_ID").equal((String)context.get(CONTEXT_TERMID));
                where.intColumn("A_USERKBN_CD").equal(userkbn);

                try {
                    Iterator it = SimpleSQLExecuter.select(
                            conn, "E_TERM", selClause, where, hintClause).iterator();

                    if (it.hasNext()) {
                        userId = (String)(((HashMap)it.next()).get("A_USER_ID"));
                    }
                } catch (SQLException sqlEx) {
                    throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
                }
            }

            endReqMessage.setUserId(userId);


            // 業務サーバに、終了要求電文を送信
            try {
                if (MHH.isDebug()) {
                    MHH.debug("終了要求電文=" + endReqMessage);
                }
                sendJmsQueueMessage(JmsConnectionFactoryConstants.JMS_CONNECTION_FACTORY,
                        EndReqBO.QUEUE,
                        endReqMessage,
                        NotificationManager.getInstance().getOperationIpAddress());

            } catch (NamingException nameEx) {
                //CWK2-0056FC2 修正開始
//                writeFatalErrorLog(
//                        "LB06001", new String[]{NotificationManager.getInstance().getOperationIpAddress()}, nameEx);
                if (MHH.isDebug()) {
                    MHH.debug("ヘルスチェック管理機能端末異常監視機能、 業務サーバに、終了要求電文を送信時、名前解決失敗");
                }
                writeErrorLog(
                        "LB06001", new String[]{NotificationManager.getInstance().getOperationIpAddress()}, nameEx);
                //CWK2-0056FC2 修正終了
            } catch (JMSException jmsEx) {
                //CWK2-0056FC2 修正開始
//                writeFatalErrorLog(
//                        "LB06001", new String[]{NotificationManager.getInstance().getOperationIpAddress()}, jmsEx);
                if (MHH.isDebug()) {
                    MHH.debug("ヘルスチェック管理機能端末異常監視機能、 業務サーバに、終了要求電文を送信時、JMS API例外が発生しました");
                }
                writeErrorLog(
                        "LB06001", new String[]{NotificationManager.getInstance().getOperationIpAddress()}, jmsEx);
                //CWK2-0056FC2 修正終了
            }

// CWK2-0133SP 削除開始
//            SevereDestructionManager manager = SevereDestructionManager.getInstance();
//            if (manager.getGekijinFlg() == GekijinFlgConstants.USUALLY_OPERATION) {
//                // 多発警報設定を検索
//                TerminalBO paramSelManyMask = new TerminalBO();
//                paramSelManyMask.setTermId((String)context.get(CONTEXT_TERMID));
//                paramSelManyMask.setTermSbt(userkbn);
//
//                ArrayList resultManyMaskAl;
//                SelectManyMaskHistoryDAO selManyMaskHistory
//                        = new SelectManyMaskHistoryDAO(FUNCTION_NAME, null);
//                try {
//                    resultManyMaskAl = (ArrayList)selManyMaskHistory.select(conn, paramSelManyMask);
//
//                } catch (SQLException sqlEx) {
//                    throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
//                }
//
//                // 多発警報情報対応履歴追加処理
//                int size = resultManyMaskAl.size();
//
//                if (size > 0) {
//                    ManyMaskInfoListBO manyMaskInfoList = new ManyMaskInfoListBO();
//                    ManyMaskInfoBO manyMaskInfo;
//
//                    for (int i = 0; i < size; i++) {
//                        manyMaskInfo = (ManyMaskInfoBO)resultManyMaskAl.get(i);
//
//                        manyMaskInfo.setUserId(userId);
//                        manyMaskInfo.setUserKbnCd(userkbn);
//                        manyMaskInfo.setSetKaiFlg(0);
//
//                        manyMaskInfoList.addList(manyMaskInfo);
//                    }
//
//                    manyMaskInfoList.setOpcSbtCd(opcSbtCd);
//                    getBusinessComponentContext().put(
//                            CANCEL_CHATTERING_INFO_HEALTH_CHECK_TROUBLE, manyMaskInfoList);
//                }
//            }
// CWK2-0133SP 削除終了

            //CWK2-0185PT2 修正開始
//            // 多発警報設定を削除
//            hintClause.clear();
//            hintClause.setComment(deleteHintComment);
//
//            where.clear();
//            where.stringColumn("A_TERM_ID").equal((String)context.get(CONTEXT_TERMID));
//
//            try {
//                SimpleSQLExecuter.delete(conn, "E_CHATTERING", where, hintClause);
//
//            } catch (SQLException e) {
//                throw new BusinessComponentException(e.getMessage(), e);
//            }
            //CWK2-0185PT2 修正終了

            // 端末管理を更新
            hintClause.setComment(updateHintComment);

            updClause.intColumn("A_TERM_POS_CD").setValue(TermPosCdConstants.TROUBLE);
            updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
            updClause.stringColumn("A_REC_UPDATE_ID").setValue(PublishingFunctionIdConstants.HEALTHCHECK_MANAGER);

            where.clear();
            where.stringColumn("A_TERM_ID").equal((String)context.get(CONTEXT_TERMID));
            where.intColumn("A_USERKBN_CD").equal(userkbn);

            try {
                // III-V1-5-1 変更開始
                //SimpleSQLExecuter.update(conn, "E_TERM", updClause, where, hintClause, true);
                if (userkbn == UserDivCdConstants.MONITORING_TERMINAL_USER
                        || userkbn == UserDivCdConstants.REGULATION_TERMINAL_USER) {
                    SimpleSQLExecuter.update(conn, "E_TERM", updClause, where, hintClause, true);
                } else {
                    // 監視・統制措置端末以外の場合、東西両方の端末管理を更新
                    SimpleSQLExecuter.update(eastConn, "E_TERM", updClause, where, hintClause, true);
                    SimpleSQLExecuter.update(westConn, "E_TERM", updClause, where, hintClause, true);
                }
                // III-V1-5-1 変更終了
            } catch (SQLException e) {
                throw new BusinessComponentException(e.getMessage(), e);
            }

            // CWK2-0025S後 追加開始
            // 予備端末の場合
            if (termInfo.getKtermSbt() == KTermSbtConstants.SPARE) {
                updateSpareTermCd(conn, termInfo.getTermId());
            }
            // CWK2-0025S後 追加終了

            // 故障端末がお客様監視端末、及びお客様ユーザ場合統制端末にメッセージを送信します
            if (userkbn == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER
                    || userkbn == UserDivCdConstants.CUSTOMER_USER) {
                if (MHH.isDebug()) {
                    MHH.debug(getFunctionName() + " メッセージ送信機能 起動");
                }

                MessageNoticeBO bo = new MessageNoticeBO();
                if (userkbn == UserDivCdConstants.CUSTOMER_USER) {
                    bo.setNoticeMessageId("CB23006");
                } else {
                    bo.setNoticeMessageId("CB23007");
                }
                String[] messageValues = {termInfo.getTermNm(), termInfo.getIpAddress()};
                bo.setNoticeMessageValues(messageValues);
                context.put(MessageNoticeBO.NOTICE_MESSAGE_KEY, bo);

                MessageNoticeRequestBC messagebc = new MessageNoticeRequestBC(context);
                messagebc.action();
            }

            // 故障端末が統制監視端末の場合、統制排他制御機能を用いてロック解除を行います
            if (userkbn == UserDivCdConstants.REGULATION_TERMINAL_USER) {
                if (MHH.isDebug()) {
                    MHH.debug(getFunctionName() + " 統制排他制御機能ロック解除処理 起動");
                }

                //統制排他制御 -- ロック解除
                CtrlExclusBO ctrlExclusBO = new CtrlExclusBO();
                ctrlExclusBO.setProcCd(2);                                   //処理CDを解除に設定
                ctrlExclusBO.setGamenCd(1);                                  //画面/機能CDを統制端末に設定
                ctrlExclusBO.setTermId((String)context.get(CONTEXT_TERMID)); //対象端末管理ID設定
                ctrlExclusBO.setOpcSbtCd(opcSbtCd);
                ctrlExclusBO.setRecUpdateId(PublishingFunctionIdConstants.HEALTHCHECK_MANAGER);
                context.put(CtrlExclusBO.CTRLEXCLUS, ctrlExclusBO);

                CtrlExclusBC ctrlExclusctrlExclusRegulationBC = new CtrlExclusBC(context);
                ctrlExclusctrlExclusRegulationBC.action();

                ctrlExclusBO = (CtrlExclusBO)context.get(CtrlExclusBO.CTRLEXCLUS);

                ctrlExclusBO.setProcCd(2);                                   //処理CDを解除に設定
                ctrlExclusBO.setGamenCd(2);                                  //画面/機能CDをお客様端末に設定
                ctrlExclusBO.setTermId((String)context.get(CONTEXT_TERMID)); //対象端末管理ID設定
                ctrlExclusBO.setOpcSbtCd(opcSbtCd);
                ctrlExclusBO.setRecUpdateId(PublishingFunctionIdConstants.HEALTHCHECK_MANAGER);
                context.put(CtrlExclusBO.CTRLEXCLUS, ctrlExclusBO);

                CtrlExclusBC ctrlExclusCustomerBC = new CtrlExclusBC(context);
                ctrlExclusCustomerBC.action();

                //CWK2-0126PT2 修正開始
//                ctrlExclusBO = (CtrlExclusBO)context.get(CtrlExclusBO.CTRLEXCLUS);
//
//                // 対象がロックされていた場合
//                if (ctrlExclusBO.getCtrlExclusFlg()) {
//                    writeFatalErrorLog("LZ00101", null, null);
//                }
                //CWK2-0126PT2 修正終了
            }

            // 監視端末種別が「監視端末」で且つ、個別監視端末の場合
            if (termInfo.getKtermSbt() == KTermSbtConstants.MONITORING
                    && termInfo.getKansiFlg() == KansiFlagConstants.INDIVIDUAL) {
                if (MHH.isDebug()) {
                    MHH.debug(getFunctionName() + " 業務統合チェック");
                }
                //故障端末が業務統合端末かどうかのチェック
                int kakuninCount = 0;

                hintClause.clear();
                hintClause.setComment(selectHintComment);

                selClause.clear();
                selClause.column("A_KEIHO_KAKUNIN_FLG");

                where.clear();
                where.intColumn("A_KEIHO_KAKUNIN_FLG").equal(KeihoKakuninFlgConstants.FLAG_ON);
                where.stringColumn("A_TERM_ID").equal((String)context.get(CONTEXT_TERMID));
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
                    // 予備端末切替要求情報を設定
                    SpareTermChangeRequestBO spareTermChangeInfo = new SpareTermChangeRequestBO();

                    spareTermChangeInfo.setSpareChangeTermId(termInfo.getTermId());
                    spareTermChangeInfo.setSpareChangeUserKbnCd(termInfo.getTermSbt());
                    spareTermChangeInfo.setSpareChangeIpAddress(termInfo.getIpAddress());
                    spareTermChangeInfo.setSpareChangeTermNm(termInfo.getTermNm());

                    context.put(SpareTermChangeRequestBO.SPARE_TERM_CHANGE_KEY, spareTermChangeInfo);

                    // 予備端末切替要求
                    SpareTermChangeRequestBC spareTermChangeRequest = new SpareTermChangeRequestBC(context);
                    spareTermChangeRequest.action();
                }
            }

            // 監視端末種別が「ピンポイント」で且つ、個別監視端末の場合
            if (termInfo.getKtermSbt() == KTermSbtConstants.PINPOINT
                    && termInfo.getKansiFlg() == KansiFlagConstants.INDIVIDUAL) {

                //v2_2-31追加開始
                //メッセージを通知する
                if (MHH.isDebug()) {
                    MHH.debug("メッセージ通知処理開始：ピンポイント");
                }
                MessageNoticeBO bo = new MessageNoticeBO();
                bo.setNoticeMessageId("CB23009");

                String[] messageValues = {termInfo.getTermNm(), termInfo.getIpAddress()};
                bo.setNoticeMessageValues(messageValues);
                context.put(MessageNoticeBO.NOTICE_MESSAGE_KEY, bo);

                MessageNoticeRequestBC messagebc = new MessageNoticeRequestBC(context);
                messagebc.action();

                if (MHH.isDebug()) {
                    MHH.debug("メッセージ通知処理終了：ピンポイント");
                }
                //v2_2-31追加終了

                // 監視端末用配信情報更新機能
                RemakeKtermKoAreaBC initKobetuArea = new RemakeKtermKoAreaBC(context);
                initKobetuArea.action();

                // 初期ロード要求機能
                //CWK2-0093SI4 修正開始
                //context.put(InitialLoadingRequestBC.LOAD_REQ_TERM_ID, new TermId(termInfo.getTermId()));
                //context.put(InitialLoadingRequestBC.LOAD_REQ_USERKBN_CD,
                //        new UserKbnCd(UserDivCdConstants.REGULATION_TERMINAL_USER));
                context.put(InitialLoadingRequestBC.LOAD_REQ_USERKBN_CD,
                        new UserKbnCd(termInfo.getTermSbt()));
                //CWK2-0093SI4 修正終了
                InitialLoadingRequestBC initLoadRequest = new InitialLoadingRequestBC(context);
                initLoadRequest.action();
            }

            //v2_2-31追加開始
            //監視端末種別が予備端末の場合
            if (termInfo.getKtermSbt() == KTermSbtConstants.SPARE) {

                if (MHH.isDebug()) {
                    MHH.debug("メッセージ通知処理開始：予備端末");
                }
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

                MessageNoticeRequestBC messagebc = new MessageNoticeRequestBC(context);
                messagebc.action();

                if (MHH.isDebug()) {
                    MHH.debug("メッセージ通知処理終了：予備端末");
                }

            }
            //v2_2-31追加終了
        }
    }

    /**
     * <p>[概 要] 処理異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0056FC2 修正により追加</p>
     * @param messageId メッセージID
     * @param messageValues メッセージ置換文字列
     * @param e 例外
     */
    public void writeErrorLog(String messageId, String[] messageValues, Throwable e) {

        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(messageValues);
        logHelper.setException(e);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] システム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージID
     * @param messageValues メッセージのプレースホルダに埋め込む値の配列
     * @param e 出力する例外
     */
    public void writeFatalErrorLog(String messageId, String[] messageValues, Throwable e) {
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(getFunctionName());
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(messageValues);
        logHelper.setException(e);
        logHelper.writeLog();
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
